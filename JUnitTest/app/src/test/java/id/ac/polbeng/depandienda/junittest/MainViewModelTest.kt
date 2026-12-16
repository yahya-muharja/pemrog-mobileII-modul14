package id.ac.polbeng.depandienda.junittest

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class MainViewModelTest {
    private lateinit var mainViewModel: MainViewModel

    @Before
    fun setUp() {
        mainViewModel = MainViewModel()
        mainViewModel.setWidth(7.0)
        mainViewModel.setLength(5.0)
        mainViewModel.setHeight(3.0)
    }

    @Test
    fun testGetVolume() {
        assertEquals(105.0, mainViewModel.getVolume(), 0.001)
    }

    @Test
    fun testGetSurfaceArea() {
        assertEquals(142.0, mainViewModel.getSurfaceArea(), 0.001)
    }

    @Test
    fun testGetCircumference() {
        assertEquals(60.0, mainViewModel.getCircumference(), 0.001)
    }
}
