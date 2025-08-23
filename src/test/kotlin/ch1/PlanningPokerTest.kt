package ch1

import net.jqwik.api.Arbitraries
import net.jqwik.api.Combinators
import net.jqwik.api.ForAll
import net.jqwik.api.Property
import net.jqwik.api.Provide
import net.jqwik.api.arbitraries.ListArbitrary
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PlanningPokerTest {

    @Property
    fun inAnyOrder(@ForAll("estimates") estimates: MutableList<Estimate>) {
        estimates.add(Estimate("MrLow", 1))
        estimates.add(Estimate("MrHigh", 100))

        estimates.shuffle()

        val planningPoker = PlanningPoker()
        val developers = planningPoker.identifyExtremesOnBook(estimates)
        assertTrue {
            developers.contains("MrLow")
            developers.contains("MrHigh")
        }
    }

    @Provide
    fun estimates() : ListArbitrary<Estimate> {
        val names = Arbitraries.strings()
            .withCharRange('a', 'z').ofLength(5)

        val values = Arbitraries.longs().between(2, 99)
        return Combinators.combine(names, values)
            .`as` { name, value -> Estimate(name, value) }
            .list().ofMinSize(1)
    }

    @Test
    fun testEmptyList() {
        val planningPoker = PlanningPoker()
        val estimates = emptyList<Estimate>()
        assertThrows<IllegalArgumentException> {
            planningPoker.identifyExtremesOnBook(estimates)
        }
    }

    @Test
    fun testSingleList() {
        val planningPoker = PlanningPoker()
        val estimates = listOf(
            Estimate("kim", 12),
        )
        assertThrows<IllegalArgumentException> {
            planningPoker.identifyExtremesOnBook(estimates)
        }
    }

    @Test
    fun testIdentifyExtremesOnBookSorted() {
        val planningPoker = PlanningPoker()
        val estimates = listOf(
            Estimate("kim", 12),
            Estimate("dong", 22),
            Estimate("hun", 13),
            Estimate("john", 42),
            Estimate("doe", 2),
        ).sortedBy { it.value }

        val developers = planningPoker.identifyExtremesOnBook(estimates)
        assertEquals(developers[0], "doe")
        assertEquals(developers[1], "john")
    }

    @Test
    fun testIdentifyExtremesOnBook() {
        val planningPoker = PlanningPoker()
        val estimates = listOf(
            Estimate("kim", 12),
            Estimate("dong", 22),
            Estimate("hun", 13),
            Estimate("john", 42),
            Estimate("doe", 2),
        )

        val developers = planningPoker.identifyExtremesOnBook(estimates)
        assertEquals(developers[0], "doe")
        assertEquals(developers[1], "john")
    }


    @Test
    fun testIdentifyExtremes() {
        val planningPoker = PlanningPoker()
        val estimates = listOf(
            Estimate("kim", 12),
            Estimate("dong", 22),
            Estimate("hun", 13),
            Estimate("john", 42),
            Estimate("doe", 2),
        )

        val developers = planningPoker.identifyExtremes(estimates)
        assertEquals(developers[0], "doe")
        assertEquals(developers[1], "john")
    }
}