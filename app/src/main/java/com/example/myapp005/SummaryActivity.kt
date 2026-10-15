package com.example.myapp005

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapp005.databinding.ActivitySummaryBinding

class SummaryActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySummaryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // enableEdgeToEdge()

        binding = ActivitySummaryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val bike = intent.getStringExtra("EXTRA_BIKE") ?: "Nespecifikováno"
        val price = intent.getIntExtra("EXTRA_PRICE", 0)
        val extrasList = intent.getStringArrayListExtra("EXTRA_EXTRAS")

        binding.tvSelectedBike.text = getString(R.string.selected_bike_format, bike)
        binding.tvFinalPrice.text = getString(R.string.price_label, price)

        val extrasText = if (!extrasList.isNullOrEmpty()) {
            extrasList.joinToString("\n") { "- $it" }
        } else {
            getString(R.string.no_extras)
        }
        binding.tvExtras.text = getString(R.string.extras_format, extrasText)

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}