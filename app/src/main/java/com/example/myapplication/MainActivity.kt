package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PremiumFeatureAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        loadMockData()

        binding.fab.setOnClickListener { view ->
            Snackbar.make(view, getString(R.string.upgrade_message), Snackbar.LENGTH_LONG)
                .setAction("Action", null).show()
        }
    }

    private fun setupRecyclerView() {
        adapter = PremiumFeatureAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun loadMockData() {
        val features = listOf(
            PremiumFeature(
                id = 1,
                title = "Advanced Security",
                description = "Get bank-grade encryption and two-factor authentication to secure your account.",
                iconRes = R.drawable.ic_security
            ),
            PremiumFeature(
                id = 2,
                title = "Lightning Fast Speeds",
                description = "Experience unthrottled bandwidth and prioritized processing on our servers.",
                iconRes = R.drawable.ic_speed
            ),
            PremiumFeature(
                id = 3,
                title = "Exclusive Content",
                description = "Gain access to our library of premium tutorials, guides, and priority support.",
                iconRes = R.drawable.ic_star
            )
        )
        adapter.submitList(features)
    }
}
