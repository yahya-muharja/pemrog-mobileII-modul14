package id.ac.polbeng.depandienda.junittest

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CuboidModelTest {
    private lateinit var cuboidModel: CuboidModel

    @Before
    fun setUp() {
        cuboidModel = CuboidModel()
        cuboidModel.setWidth(7.0)
        cuboidModel.setLength(5.0)
        cuboidModel.setHeight(3.0)
    }

    @Test
    fun getVolume() {
        assertEquals(105.0, cuboidModel.getVolume(), 0.001)
    }

    @Test
    fun getSurfaceArea() {
        assertEquals(142.0, cuboidModel.getSurfaceArea(), 0.001)
    }

    @Test
    fun getCircumference() {
        assertEquals(60.0, cuboidModel.getCircumference(), 0.001)
    }
}
