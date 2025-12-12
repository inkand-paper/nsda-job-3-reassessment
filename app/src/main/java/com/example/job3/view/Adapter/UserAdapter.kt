package com.example.job3.view.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.job3.databinding.ItemUserBinding
import com.example.job3.model.AppUser

class UserAdapter(private val users: List<AppUser>) :
    RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    inner class UserViewHolder(val binding: ItemUserBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(user: AppUser) {
            binding.tvUserName.text = user.displayName ?: "No Name"
            binding.tvUserEmail.text = user.userEmail
            binding.tvUserLocation.text = "Lat:${user.latitude},Long:${user.longitude}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(users[position])
    }

    override fun getItemCount() = users.size
}