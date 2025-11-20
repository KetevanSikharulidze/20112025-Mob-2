package com.example.a20112025_mob_2.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.view.menu.ActionMenuItemView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.a20112025_mob_2.R
import com.example.a20112025_mob_2.databinding.ListItemBinding
import com.example.a20112025_mob_2.models.Email
import java.time.LocalDateTime

//https://developer.android.com/reference/androidx/recyclerview/widget/ListAdapter

class MyRecyclerViewAdapter : ListAdapter<Email,MyRecyclerViewAdapter.MyViewHolder>(MYDiffUtils()) {

    class MyViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        private val binding = ListItemBinding.bind(itemView)
        fun bind(item: Email) = with(binding){
            emailUserNameTV.text = item.userName
            emailSubjectTV.text = item.subject
            emailMainTextTV.text = item.mainText
            emailTimeTV.text = item.time

            Glide.with(root)
                .load(item.userAvatar)
                .into(emailUserAvatarIV)

        }
    }

    class MYDiffUtils: DiffUtil.ItemCallback<Email>() {
        override fun areItemsTheSame(oldItem: Email, newItem: Email): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Email, newItem: Email): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item,parent,false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}