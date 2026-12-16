package id.ac.polbeng.depandienda.junittest

class MainViewModel {
    private val cuboidModel = CuboidModel()

    fun setWidth(width: Double) = cuboidModel.setWidth(width)
    fun setLength(length: Double) = cuboidModel.setLength(length)
    fun setHeight(height: Double) = cuboidModel.setHeight(height)

    fun getVolume(): Double = cuboidModel.getVolume()
    fun getSurfaceArea(): Double = cuboidModel.getSurfaceArea()
    fun getCircumference(): Double = cuboidModel.getCircumference()
}
