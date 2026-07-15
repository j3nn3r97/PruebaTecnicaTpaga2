package com.example.pruebatecnicatpaga.ui.dashboard.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.pruebatecnicatpaga.databinding.ActivityDashboardBinding
import com.example.pruebatecnicatpaga.ui.dashboard.DashboardViewModel
import com.example.pruebatecnicatpaga.ui.dashboard.movements.MovementsActivity
import com.example.pruebatecnicatpaga.utils.DashboardState

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    private val viewModel: DashboardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityDashboardBinding.inflate(layoutInflater)

        setContentView(binding.root)

        observeViewModel()

        setupListeners()

        viewModel.loadUser()

    }
    private fun setupListeners() {

        binding.btnMovements.setOnClickListener {

            startActivity(

                Intent(
                    this,
                    MovementsActivity::class.java
                )

            )

        }

    }

    private fun observeViewModel() {

        viewModel.dashboardState.observe(this) { state ->

            when(state){

                is DashboardState.Loading -> {

                    binding.progressBar.visibility = View.VISIBLE

                }

                is DashboardState.Success -> {

                    binding.progressBar.visibility = View.GONE

                    binding.tvName.text =
                        state.user.name

                    val balance =
                        state.user.id * 250000

                    binding.tvBalance.text =
                        "$ ${"%,d".format(balance)}"

                }

                is DashboardState.Error -> {

                    binding.progressBar.visibility =
                        View.GONE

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