package ch1

class PlanningPoker {

    fun identifyExtremesOnBook(
        estimates: List<Estimate>
    ): List<String?> {
        var lowestEstimate: Estimate? = null
        var highestEstimate: Estimate? = null

        for (e in estimates) {
            if (highestEstimate == null || e.value > highestEstimate.value) {
                highestEstimate = e
            }
            else if (lowestEstimate == null || e.value < lowestEstimate.value) {
                lowestEstimate = e
            }
        }

        return listOf(lowestEstimate?.name, highestEstimate?.name)
    }

    fun identifyExtremes(
        estimates: List<Estimate>
    ): List<String> {
        val estimatesByAsc = estimates.sortedBy { it.value }
        return listOf(estimatesByAsc.first().name, estimatesByAsc.last().name)
    }
}