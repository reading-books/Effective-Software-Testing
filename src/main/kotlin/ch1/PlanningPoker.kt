package ch1

class PlanningPoker {

    fun identifyExtremesOnBook(
        estimates: List<Estimate>
    ): List<String?> {
        if(estimates.isEmpty()) throw IllegalArgumentException("estimates cannot be null or empty")
        if(estimates.size == 1) throw IllegalArgumentException("there has to be more than 1 estimate in the list")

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