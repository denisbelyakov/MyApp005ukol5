package com.example.myapp005

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapp005.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val updatePriceAndImage = {
            val selectedId = binding.rgBikes.checkedRadioButtonId
            var basePrice = 0

            when (selectedId) {
                R.id.rbM10 -> {
                    basePrice = 120000
                    binding.ivBike.setImageResource(R.drawable.bike_m10)
                }
                R.id.rbM20 -> {
                    basePrice = 95000
                    binding.ivBike.setImageResource(R.drawable.bike_m20)
                }
                R.id.rbM30 -> {
                    basePrice = 75000
                    binding.ivBike.setImageResource(R.drawable.bike_m30)
                }
            }

            if (binding.cbFork.isChecked) basePrice += 10000
            if (binding.cbSaddle.isChecked) basePrice += 3000
            if (binding.cbBars.isChecked) basePrice += 5000

            binding.tvLivePrice.text = getString(R.string.price_label, basePrice)
        }

        binding.rgBikes.setOnCheckedChangeListener { _, _ -> updatePriceAndImage() }
        binding.cbFork.setOnCheckedChangeListener { _, _ -> updatePriceAndImage() }
        binding.cbSaddle.setOnCheckedChangeListener { _, _ -> updatePriceAndImage() }
        binding.cbBars.setOnCheckedChangeListener { _, _ -> updatePriceAndImage() }

        updatePriceAndImage()

        binding.btnOrder.setOnClickListener {
            val selectedId = binding.rgBikes.checkedRadioButtonId
            if (selectedId != -1) {
                val bikeName = when (selectedId) {
                    R.id.rbM10 -> binding.rbM10.text.toString()
                    R.id.rbM20 -> binding.rbM20.text.toString()
                    R.id.rbM30 -> binding.rbM30.text.toString()
                    else -> ""
                }

                val extras = ArrayList<String>()
                var totalPrice = when (selectedId) {
                    R.id.rbM10 -> 120000
                    R.id.rbM20 -> 95000
                    R.id.rbM30 -> 75000
                    else -> 0
                }

                if (binding.cbFork.isChecked) {
                    extras.add(binding.cbFork.text.toString())
                    totalPrice += 10000
                }
                if (binding.cbSaddle.isChecked) {
                    extras.add(binding.cbSaddle.text.toString())
                    totalPrice += 3000
                }
                if (binding.cbBars.isChecked) {
                    extras.add(binding.cbBars.text.toString())
                    totalPrice += 5000
                }

                val intent = Intent(this, SummaryActivity::class.java).apply {
                    putExtra("EXTRA_BIKE", bikeName)
                    putStringArrayListExtra("EXTRA_EXTRAS", extras)
                    putExtra("EXTRA_PRICE", totalPrice)
                    putExtra("EXTRA_FORK", binding.cbFork.isChecked)
                    putExtra("EXTRA_SADDLE", binding.cbSaddle.isChecked)
                    putExtra("EXTRA_BARS", binding.cbBars.isChecked)
                }
                startActivity(intent)
            }
        }
    }
}