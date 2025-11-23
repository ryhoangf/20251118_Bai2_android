package com.example.a20251118_bai2_android

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        // Tạo dữ liệu giả giống ảnh mẫu
        val emails = arrayListOf(
            EmailModel(
                "Edurila.com",
                "$19 Only (First 10 spots)",
                "Are you looking to Learn Web Designing...",
                "12:34 PM",
                Color.parseColor("#4285F4") // Màu xanh dương
            ),
            EmailModel(
                "Chris Abad",
                "Help make Campaign Monitor better",
                "Let us know your thoughts! No Images...",
                "11:22 AM",
                Color.parseColor("#EF6C00") // Màu cam đậm
            ),
            EmailModel(
                "Tuto.com",
                "8h de formation gratuite et les nouvea...",
                "Photoshop, SEO, Blender, CSS, WordPre...",
                "11:04 AM",
                Color.parseColor("#689F38") // Màu xanh lá
            ),
            EmailModel(
                "support",
                "Société Ovh : suivi de vos services - hp...",
                "SAS OVH - http://www.ovh.com 2 rue K...",
                "10:26 AM",
                Color.parseColor("#607D8B") // Màu xám xanh
            ),
            EmailModel(
                "Matt from Ionic",
                "The New Ionic Creator Is Here!",
                "Announcing the all-new Creator, build...",
                "9:45 AM",
                Color.parseColor("#9CCC65") // Màu xanh lá nhạt
            ),
            EmailModel(
                "Figma Team",
                "New comments on your file",
                "John Doe commented on 'Mobile App UI'...",
                "9:00 AM",
                Color.parseColor("#F44336") // Màu đỏ
            )
        )

        val adapter = EmailAdapter(emails)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }
}