package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import com.example.data.OpenDiceRound
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.ElevatedSurface
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.EmeraldMutedBg
import com.example.ui.theme.IndigoMutedBg
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.RoseAccent
import com.example.ui.theme.RoseMutedBg
import com.example.ui.theme.StrongBorder
import com.example.ui.theme.SurfaceCard
import kotlin.math.min

@Composable
fun DiceNetCanvas(
    round: OpenDiceRound,
    revealed: Boolean,
    selectedCellId: Int?,
    onCellTapped: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val template = round.template

    Box(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(round, revealed) {
                    detectTapGestures { offset ->
                        if (revealed) return@detectTapGestures
                        val pad = size.width * 0.06f
                        val availW = size.width - pad * 2f
                        val availH = size.height - pad * 2f
                        val cellSize = min(availW / template.cols, availH / template.rows)
                        val gridW = cellSize * template.cols
                        val gridH = cellSize * template.rows
                        val originX = (size.width - gridW) / 2f
                        val originY = (size.height - gridH) / 2f

                        for (cell in template.cells) {
                            val left = originX + cell.col * cellSize
                            val top = originY + cell.row * cellSize
                            if (offset.x in left..(left + cellSize) &&
                                offset.y in top..(top + cellSize)
                            ) {
                                if (cell.id != round.targetCellId) {
                                    onCellTapped(cell.id)
                                }
                                break
                            }
                        }
                    }
                }
        ) {
            val pad = size.width * 0.06f
            val availW = size.width - pad * 2f
            val availH = size.height - pad * 2f
            val cellSize = min(availW / template.cols, availH / template.rows)
            val gridW = cellSize * template.cols
            val gridH = cellSize * template.rows
            val originX = (size.width - gridW) / 2f
            val originY = (size.height - gridH) / 2f
            val gap = cellSize * 0.06f
            val drawSize = cellSize - gap

            // Build lookup for dashed fold creases between adjacent faces
            val coordSet = template.cells.map { it.row to it.col }.toSet()

            template.cells.forEach { cell ->
                val left = originX + cell.col * cellSize + gap / 2f
                val top = originY + cell.row * cellSize + gap / 2f
                val isTarget = cell.id == round.targetCellId
                val isOpposite = cell.id == round.oppositeCellId
                val isSelectedWrong = revealed && selectedCellId == cell.id && !isOpposite

                val fillColor = when {
                    isTarget -> IndigoMutedBg.copy(alpha = 0.55f)
                    revealed && isOpposite -> EmeraldMutedBg.copy(alpha = 0.65f)
                    isSelectedWrong -> RoseMutedBg.copy(alpha = 0.65f)
                    else -> ElevatedSurface
                }

                val strokeColor = when {
                    isTarget -> ElectricIndigo
                    revealed && isOpposite -> EmeraldAccent
                    isSelectedWrong -> RoseAccent
                    else -> StrongBorder
                }

                val strokeWidth = if (isTarget || (revealed && (isOpposite || isSelectedWrong))) {
                    3.2f * density
                } else {
                    1.4f * density
                }

                drawRoundRect(
                    color = fillColor,
                    topLeft = Offset(left, top),
                    size = Size(drawSize, drawSize),
                    cornerRadius = CornerRadius(10f * density, 10f * density)
                )

                drawRoundRect(
                    color = strokeColor,
                    topLeft = Offset(left, top),
                    size = Size(drawSize, drawSize),
                    cornerRadius = CornerRadius(10f * density, 10f * density),
                    style = Stroke(width = strokeWidth)
                )

                // Draw label text centered in face
                val label = round.labels[cell.id]
                val textPaint = android.graphics.Paint().apply {
                    isAntiAlias = true
                    textAlign = android.graphics.Paint.Align.CENTER
                    textSize = drawSize * 0.42f
                    color = when {
                        isTarget -> PrimaryText.toArgb()
                        revealed && isOpposite -> EmeraldAccent.toArgb()
                        isSelectedWrong -> RoseAccent.toArgb()
                        else -> PrimaryText.toArgb()
                    }
                    typeface = android.graphics.Typeface.create(
                        android.graphics.Typeface.MONOSPACE,
                        android.graphics.Typeface.BOLD
                    )
                }
                val centerX = left + drawSize / 2f
                val baselineY = top + drawSize / 2f - (textPaint.descent() + textPaint.ascent()) / 2f
                drawContext.canvas.nativeCanvas.drawText(label, centerX, baselineY, textPaint)

                // Small "OPP" badge on reveal
                if (revealed && isOpposite) {
                    val tagPaint = android.graphics.Paint().apply {
                        isAntiAlias = true
                        textAlign = android.graphics.Paint.Align.CENTER
                        textSize = drawSize * 0.16f
                        color = EmeraldAccent.toArgb()
                        typeface = android.graphics.Typeface.create(
                            android.graphics.Typeface.MONOSPACE,
                            android.graphics.Typeface.BOLD
                        )
                    }
                    drawContext.canvas.nativeCanvas.drawText(
                        "OPP",
                        centerX,
                        top + drawSize - drawSize * 0.10f,
                        tagPaint
                    )
                }
            }

            // Subtle dashed fold lines between adjacent cells
            val dashEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f)
            template.cells.forEach { cell ->
                if ((cell.row to (cell.col + 1)) in coordSet) {
                    val x = originX + (cell.col + 1) * cellSize
                    val y1 = originY + cell.row * cellSize + gap * 1.8f
                    val y2 = originY + (cell.row + 1) * cellSize - gap * 1.8f
                    drawLine(
                        color = Color(0x5571717A),
                        start = Offset(x, y1),
                        end = Offset(x, y2),
                        strokeWidth = 1.2f * density,
                        pathEffect = dashEffect
                    )
                }
                if (((cell.row + 1) to cell.col) in coordSet) {
                    val y = originY + (cell.row + 1) * cellSize
                    val x1 = originX + cell.col * cellSize + gap * 1.8f
                    val x2 = originX + (cell.col + 1) * cellSize - gap * 1.8f
                    drawLine(
                        color = Color(0x5571717A),
                        start = Offset(x1, y),
                        end = Offset(x2, y),
                        strokeWidth = 1.2f * density,
                        pathEffect = dashEffect
                    )
                }
            }

            // Connecting dashed arc on reveal between target and opposite centers
            if (revealed) {
                val targetCell = template.cells.first { it.id == round.targetCellId }
                val oppCell = template.cells.first { it.id == round.oppositeCellId }
                val tCenter = Offset(
                    originX + targetCell.col * cellSize + cellSize / 2f,
                    originY + targetCell.row * cellSize + cellSize / 2f
                )
                val oCenter = Offset(
                    originX + oppCell.col * cellSize + cellSize / 2f,
                    originY + oppCell.row * cellSize + cellSize / 2f
                )
                drawLine(
                    color = EmeraldAccent.copy(alpha = 0.55f),
                    start = tCenter,
                    end = oCenter,
                    strokeWidth = 2.2f * density,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
                )
            }
        }
    }
}
