package data.scripts.campaign.econ.conditions.terrain.hyperspace

import com.fs.starfarer.api.impl.campaign.terrain.HyperspaceAutomaton
import com.fs.starfarer.api.util.IntervalUtil

class MPC_pausedHyperspaceAutomaton : HyperspaceAutomaton(1, 1, 1f, 1f) {

    private var realAutomaton: HyperspaceAutomaton? = null
    private var emptyCells: Array<IntArray> = arrayOf(IntArray(1))

    fun pause(automaton: HyperspaceAutomaton): MPC_pausedHyperspaceAutomaton {
        realAutomaton = automaton
        val realCells = automaton.cells
        if (emptyCells.size != realCells.size || emptyCells[0].size != realCells[0].size) {
            emptyCells = Array(realCells.size) { IntArray(realCells[0].size) }
        }
        return this
    }

    override fun advance(days: Float) {}

    override fun getCells(): Array<IntArray> = emptyCells

    override fun getInterval(): IntervalUtil = realAutomaton?.interval ?: super.getInterval()

    override fun setLive(fraction: Float) {}
}
