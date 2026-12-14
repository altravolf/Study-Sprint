package com.example.data

import kotlin.random.Random

data class NetCell(
    val id: Int,
    val row: Int,
    val col: Int
)

data class DiceNetTemplate(
    val name: String,
    val rows: Int,
    val cols: Int,
    val cells: List<NetCell>,
    /** Maps cell index (0..5) -> opposite cell index (0..5) verified by 3D folding */
    val oppositeOf: Map<Int, Int>,
    val ruleHint: String
)

data class OpenDiceRound(
    val template: DiceNetTemplate,
    val labels: List<String>,          // length 6, indexed by cell.id
    val targetCellId: Int,             // highlighted in Indigo
    val oppositeCellId: Int,           // correct answer cell id
    val options: List<String>,         // 4 label options
    val correctLabel: String
)

object DiceNets {

    // All 8 classic SSC CGL / CHSL cube net layouts with 3D-folding-verified opposite pairs
    val templates: List<DiceNetTemplate> = listOf(
        // 1. Classic Cross (1-4-1 vertical)
        //   . [0] .
        // [1][2][3]
        //   . [4] .
        //   . [5] .
        DiceNetTemplate(
            name = "Cross (1-4-1)",
            rows = 4,
            cols = 3,
            cells = listOf(
                NetCell(0, 0, 1),
                NetCell(1, 1, 0), NetCell(2, 1, 1), NetCell(3, 1, 2),
                NetCell(4, 2, 1),
                NetCell(5, 3, 1)
            ),
            oppositeOf = mapOf(0 to 4, 4 to 0, 2 to 5, 5 to 2, 1 to 3, 3 to 1),
            ruleHint = "Alternate cells in a straight line are opposite: 0↔4, 2↔5, and wings 1↔3."
        ),
        // 2. Horizontal T-Cross (1-4-1)
        // [0][1][2][3]
        //   . [4] .  .
        //   .  . [5] . -> wait let's do pure T-shape:
        //   . [0] .  .
        // [1][2][3][4]
        //   . [5] .  .
        DiceNetTemplate(
            name = "Horizontal T-Net",
            rows = 3,
            cols = 4,
            cells = listOf(
                NetCell(0, 0, 1),
                NetCell(1, 1, 0), NetCell(2, 1, 1), NetCell(3, 1, 2), NetCell(4, 1, 3),
                NetCell(5, 2, 1)
            ),
            oppositeOf = mapOf(0 to 5, 5 to 0, 1 to 3, 3 to 1, 2 to 4, 4 to 2),
            ruleHint = "Straight row alternates (1↔3, 2↔4), and top/bottom flaps fold opposite (0↔5)."
        ),
        // 3. Offset-L (1-4-1 shifted flaps)
        // [0] .  .  .
        // [1][2][3][4]
        //  .  .  . [5]
        DiceNetTemplate(
            name = "Offset-L (1-4-1)",
            rows = 3,
            cols = 4,
            cells = listOf(
                NetCell(0, 0, 0),
                NetCell(1, 1, 0), NetCell(2, 1, 1), NetCell(3, 1, 2), NetCell(4, 1, 3),
                NetCell(5, 2, 3)
            ),
            oppositeOf = mapOf(1 to 3, 3 to 1, 2 to 4, 4 to 2, 0 to 5, 5 to 0),
            ruleHint = "In any 1-4-1 net, the middle strip alternates (1↔3, 2↔4) and the two outer flaps are ALWAYS opposite (0↔5)."
        ),
        // 4. Mid-Shift 1-4-1
        //  . [0] .  .
        // [1][2][3][4]
        //  .  . [5] .
        DiceNetTemplate(
            name = "Z-Flap (1-4-1)",
            rows = 3,
            cols = 4,
            cells = listOf(
                NetCell(0, 0, 1),
                NetCell(1, 1, 0), NetCell(2, 1, 1), NetCell(3, 1, 2), NetCell(4, 1, 3),
                NetCell(5, 2, 2)
            ),
            oppositeOf = mapOf(1 to 3, 3 to 1, 2 to 4, 4 to 2, 0 to 5, 5 to 0),
            ruleHint = "Alternate faces in the 4-cell spine are opposite (1↔3, 2↔4); the two opposite-side flaps pair up (0↔5)."
        ),
        // 5. Stair-Step / Zigzag (2-2-2) — super frequent SSC trap!
        // [0][1] .  .
        //  . [2][3] .
        //  .  . [4][5]
        DiceNetTemplate(
            name = "Stair-Step (2-2-2)",
            rows = 3,
            cols = 4,
            cells = listOf(
                NetCell(0, 0, 0), NetCell(1, 0, 1),
                NetCell(2, 1, 1), NetCell(3, 1, 2),
                NetCell(4, 2, 2), NetCell(5, 2, 3)
            ),
            // Verified 3D fold: fix 2 as bottom (0,0,-1):
            // 1 is North(0,1,0), 3 is East(1,0,0), 0 folds from 1 west -> West(-1,0,0) => 0 opp 3!
            // 4 folds from 3 south -> South(0,-1,0) => 1 opp 4!
            // 5 folds from 4 east -> Top(0,0,1) => 2 opp 5!
            oppositeOf = mapOf(0 to 3, 3 to 0, 1 to 4, 4 to 1, 2 to 5, 5 to 2),
            ruleHint = "Z-rule on stairs: every Z-shape's two ends are opposite! (0↔3, 1↔4, 2↔5)."
        ),
        // 6. Double-Row Offset (3-3)
        // [0][1][2] .  .
        //  .  . [3][4][5]
        DiceNetTemplate(
            name = "3-3 Offset Z-Net",
            rows = 2,
            cols = 5,
            cells = listOf(
                NetCell(0, 0, 0), NetCell(1, 0, 1), NetCell(2, 0, 2),
                NetCell(3, 1, 2), NetCell(4, 1, 3), NetCell(5, 1, 4)
            ),
            // Verified 3D fold: 0↔2 (alternate in top row), 3↔5 (alternate in bottom row), remaining 1↔4!
            oppositeOf = mapOf(0 to 2, 2 to 0, 3 to 5, 5 to 3, 1 to 4, 4 to 1),
            ruleHint = "Alternates in each 3-cell row pair up (0↔2, 3↔5), leaving the two center cells opposite (1↔4)."
        ),
        // 7. Classic 2-3-1 Net
        // [0][1] .  .
        //  . [2][3][4]
        //  .  .  . [5]
        DiceNetTemplate(
            name = "2-3-1 Step Net",
            rows = 3,
            cols = 4,
            cells = listOf(
                NetCell(0, 0, 0), NetCell(1, 0, 1),
                NetCell(2, 1, 1), NetCell(3, 1, 2), NetCell(4, 1, 3),
                NetCell(5, 2, 3)
            ),
            // Verified 3D fold: fix 3 as bottom:
            // 2=West, 4=East => 2↔4.
            // 1 folds north from 2 -> North; 5 folds south from 4 -> South => 1↔5.
            // 0 folds west from 1 -> Top => 0↔3!
            oppositeOf = mapOf(2 to 4, 4 to 2, 1 to 5, 5 to 1, 0 to 3, 3 to 0),
            ruleHint = "Middle row alternates (2↔4), Z-ends pair up (0↔3), leaving top & bottom wings opposite (1↔5)."
        ),
        // 8. Vertical 2-3-1 Mirrored
        //  . [0] .
        // [1][2] .
        //  . [3] .
        //  . [4][5]
        DiceNetTemplate(
            name = "Vertical Z-Spine",
            rows = 4,
            cols = 3,
            cells = listOf(
                NetCell(0, 0, 1),
                NetCell(1, 1, 0), NetCell(2, 1, 1),
                NetCell(3, 2, 1),
                NetCell(4, 3, 1), NetCell(5, 3, 2)
            ),
            // Verified 3D fold: vertical spine 0-2-3-4 has 0↔3 and 2↔4; wings on opposite sides 1↔5!
            oppositeOf = mapOf(0 to 3, 3 to 0, 2 to 4, 4 to 2, 1 to 5, 5 to 1),
            ruleHint = "Vertical 4-cell spine alternates (0↔3, 2↔4); the left and right wings fold opposite (1↔5)."
        )
    )

    private val labelPools = listOf(
        listOf("1", "2", "3", "4", "5", "6"),
        listOf("A", "B", "C", "D", "E", "F"),
        listOf("P", "Q", "R", "S", "T", "U"),
        listOf("★", "▲", "●", "■", "◆", "✚"),
        listOf("@", "#", "$", "%", "&", "Ω")
    )

    fun generateRound(): OpenDiceRound {
        val template = templates.random()
        val labels = labelPools.random().shuffled()
        val targetId = Random.nextInt(6)
        val oppositeId = template.oppositeOf.getValue(targetId)
        val correctLabel = labels[oppositeId]

        val otherLabels = labels.filterIndexed { idx, _ -> idx != targetId && idx != oppositeId }
            .shuffled()
            .take(3)
        val options = (otherLabels + correctLabel).shuffled()

        return OpenDiceRound(
            template = template,
            labels = labels,
            targetCellId = targetId,
            oppositeCellId = oppositeId,
            options = options,
            correctLabel = correctLabel
        )
    }
}
