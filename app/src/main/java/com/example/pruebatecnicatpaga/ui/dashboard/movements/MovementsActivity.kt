package com.example.pruebatecnicatpaga.ui.dashboard.movements

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pruebatecnicatpaga.databinding.ActivityMovementsBinding
import com.example.pruebatecnicatpaga.ui.movements.MovementsViewModel
import com.example.pruebatecnicatpaga.utils.MovementsState

class MovementsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMovementsBinding

    private val viewModel: MovementsViewModel by viewModels()

    private val adapter = MovementAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMovementsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        observeViewModel()

        viewModel.loadMovements()
    }

    private fun setupRecyclerView() {

        binding.rvMovements.layoutManager =
            LinearLayoutManager(this)

        binding.rvMovements.adapter = adapter

    }

    private fun observeViewModel() {

        viewModel.state.observe(this) { state ->

            when (state) {

                is MovementsState.Loading -> {

                    binding.progressBar.visibility = View.VISIBLE

                }

                is MovementsState.Success -> {

                    binding.progressBar.visibility = View.GONE

                    adapter.submitList(state.movements)

                }

                is MovementsState.Error -> {

                    binding.progressBar.visibility = View.GONE

                    Toast.makeText(
                        this,
                        state.message,
                        Toast.LENGTH_LONG
                    ).show()

                }

            }

        }

    }

}