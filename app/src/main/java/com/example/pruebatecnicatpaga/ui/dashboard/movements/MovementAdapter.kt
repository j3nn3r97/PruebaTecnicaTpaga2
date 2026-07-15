package com.example.pruebatecnicatpaga.ui.dashboard.movements

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pruebatecnicatpaga.databinding.ItemMovementBinding
import com.example.pruebatecnicatpaga.model.Post

class MovementAdapter :
    RecyclerView.Adapter<MovementAdapter.ViewHolder>() {

    private val items = mutableListOf<Post>()

    fun submitList(list: List<Post>) {

        items.clear()
        items.addAll(list)
        notifyDataSetChanged()

    }

    inner class ViewHolder(
        private val binding: ItemMovementBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(post: Post) {

            binding.tvDescription.text = post.title

            val amount = post.id * 1000

            if (post.id % 2 == 0) {

                binding.tvAmount.text = "+ $amount"
                binding.tvAmount.setTextColor(Color.parseColor("#2E7D32"))

            } else {

                binding.tvAmount.text = "- $amount"
                binding.tvAmount.setTextColor(Color.RED)

            }

        }

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding = ItemMovementBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)

    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        holder.bind(items[position])

    }

    override fun getItemCount() = items.size

}