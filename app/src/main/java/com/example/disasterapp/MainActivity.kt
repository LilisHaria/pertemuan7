package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapterDisaster = DisasterAdapter(generateDummy()) { disaster ->
            Toast.makeText(this, "You clicked on ${disaster.nameDisaster}", Toast.LENGTH_SHORT).show()
        }

        with(binding) {
            rvDisaster.apply {
                adapter = adapterDisaster
                layoutManager = GridLayoutManager(this@MainActivity, 2)
            }
        }
    }

    private fun generateDummy(): List<Disaster> {
        return listOf(
            Disaster("Tsunami", "Natural", R.drawable.baseline_local_fire_department_24),
            Disaster("Volcanic Eruption", "Natural", R.drawable.baseline_local_fire_department_24),
            Disaster("Earthquake", "Natural", R.drawable.baseline_local_fire_department_24),
            Disaster("Flood", "Natural", R.drawable.baseline_local_fire_department_24),
            Disaster("Fire", "Natural", R.drawable.baseline_local_fire_department_24),
            Disaster("Nuclear Accident", "Man-made", R.drawable.baseline_local_fire_department_24),
            Disaster("Terrorist Attack", "Man-made", R.drawable.baseline_local_fire_department_24),
            Disaster("War", "Man-made", R.drawable.baseline_local_fire_department_24)
        )
    }
}
