package com.example.submissiondicodinggithub.ui

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.submissiondicodinggithub.data.respons.ItemsItem
import com.example.submissiondicodinggithub.databinding.AkunReviewBinding
import com.example.submissiondicodinggithub.ui.detail.UserDetailActivity

class AkunAdapter : ListAdapter<ItemsItem, AkunAdapter.MyViewHolder>(SimpleItemCallback()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = AkunReviewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val review = getItem(position)
        holder.bind(review)
    }
    class MyViewHolder(val binding: AkunReviewBinding) : RecyclerView.ViewHolder(binding.root){
        fun bind(review: ItemsItem){
            binding.apply {
                binding.tvAkunName.text = review.login
                Glide.with(itemView.context).load(review.avatarUrl).into(imageVIEW)
                }
            itemView.setOnClickListener{
                val intent = Intent(itemView.context, UserDetailActivity::class.java)
                intent.putExtra(UserDetailActivity.EXTRA_TAG, review.login)
                itemView.context.startActivity(intent)
            }
        }
    }
    companion object{
        class SimpleItemCallback : DiffUtil.ItemCallback<ItemsItem>(){
            override fun areItemsTheSame(oldItem: ItemsItem, newItem: ItemsItem): Boolean {
                return oldItem == newItem
            }

            override fun areContentsTheSame(oldItem: ItemsItem, newItem: ItemsItem): Boolean {
                return oldItem == newItem
            }
        }

    }
}