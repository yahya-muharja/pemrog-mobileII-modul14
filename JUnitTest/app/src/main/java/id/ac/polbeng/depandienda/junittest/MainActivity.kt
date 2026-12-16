package id.ac.polbeng.depandienda.junittest

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.depandienda.junittest.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val mainViewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnVolume.setOnClickListener {
            if (readInput()) binding.tvResult.text = "Volume: ${mainViewModel.getVolume()}"
        }
        binding.btnSurfaceArea.setOnClickListener {
            if (readInput()) binding.tvResult.text = "Luas Permukaan: ${mainViewModel.getSurfaceArea()}"
        }
        binding.btnCircumference.setOnClickListener {
            if (readInput()) binding.tvResult.text = "Keliling: ${mainViewModel.getCircumference()}"
        }
    }

    private fun readInput(): Boolean {
        val w = binding.etWidth.text.toString()
        val l = binding.etLength.text.toString()
        val h = binding.etHeight.text.toString()
        if (w.isEmpty() || l.isEmpty() || h.isEmpty()) {
            Toast.makeText(this, "Isi lebar, panjang, dan tinggi terlebih dahulu", Toast.LENGTH_SHORT).show()
            return false
        }
        mainViewModel.setWidth(w.toDouble())
        mainViewModel.setLength(l.toDouble())
        mainViewModel.setHeight(h.toDouble())
        return true
    }
}
