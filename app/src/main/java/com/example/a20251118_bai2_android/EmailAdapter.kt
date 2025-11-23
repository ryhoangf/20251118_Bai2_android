package com.example.a20251118_bai2_android

import android.graphics.PorterDuff
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(private val emailList: List<EmailModel>) :
    RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAvatar: TextView = itemView.findViewById(R.id.tvAvatar)
        val tvSender: TextView = itemView.findViewById(R.id.tvSender)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvContent: TextView = itemView.findViewById(R.id.tvContent)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emailList[position]

        holder.tvSender.text = email.senderName
        holder.tvTitle.text = email.title
        holder.tvContent.text = email.content
        holder.tvTime.text = email.time

        // Set chữ cái đầu tiên cho Avatar
        holder.tvAvatar.text = email.senderName.first().toString()

        // Đổi màu nền cho hình tròn Avatar
        // Lưu ý: Cần lấy Drawable background ra và setTint
        val background: Drawable? = holder.tvAvatar.background
        background?.setTint(email.avatarColor) // Yêu cầu API 21+
        holder.tvAvatar.background = background
    }

    override fun getItemCount(): Int = emailList.size
}