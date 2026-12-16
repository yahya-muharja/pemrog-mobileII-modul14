package id.ac.polbeng.depandienda.junittest

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.Rule
import org.junit.Test

class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun inputWidthLengthHeight_clickVolume_volume105() {
        onView(withId(R.id.etWidth)).perform(typeText("7"))
        onView(withId(R.id.etLength)).perform(typeText("5"))
        onView(withId(R.id.etHeight)).perform(typeText("3"))
        onView(withId(R.id.btnVolume)).perform(click())
        onView(withId(R.id.tvResult)).check(matches(withText("Volume: 105.0")))
    }

    @Test
    fun input_clickSurfaceArea_surface142() {
        onView(withId(R.id.etWidth)).perform(typeText("7"))
        onView(withId(R.id.etLength)).perform(typeText("5"))
        onView(withId(R.id.etHeight)).perform(typeText("3"))
        onView(withId(R.id.btnSurfaceArea)).perform(click())
        onView(withId(R.id.tvResult)).check(matches(withText("Luas Permukaan: 142.0")))
    }
}
