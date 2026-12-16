package id.ac.polbeng.depandienda.junittest

class CuboidModel {
    private var width = 0.0
    private var length = 0.0
    private var height = 0.0

    fun setWidth(width: Double) { this.width = width }
    fun setLength(length: Double) { this.length = length }
    fun setHeight(height: Double) { this.height = height }

    fun getVolume(): Double = width * length * height

    fun getSurfaceArea(): Double {
        val wl = width * length
        val wh = width * height
        val lh = length * height
        return 2 * (wl + wh + lh)
    }

    fun getCircumference(): Double = 4 * (width + length + height)
}
