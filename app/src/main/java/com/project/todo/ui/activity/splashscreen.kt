package com.project.todo.ui.activity

import android.content.Intent
import android.graphics.Color
import android.graphics.Shader
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.project.todo.R
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator


class splashscreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splashscreen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val splash_name = findViewById<TextView>(R.id.taskzo)

        val shader = android.graphics.LinearGradient(
            0f, 0f,
            splash_name.paint.measureText(splash_name.text.toString()),
            splash_name.textSize,
            intArrayOf(
                Color.parseColor("#6A1B9A"), // Deep Purple
                Color.parseColor("#8E24AA"), // Amethyst
                Color.parseColor("#BA68C8"), // Orchid
                Color.parseColor("#D81B60") // 86%
            ),
            floatArrayOf(0f, 0.33f, 0.66f, 1f),
            Shader.TileMode.CLAMP
        )
        splash_name.paint.alpha=255
        splash_name.paint.shader = shader

// Add subtle drop shadow
        splash_name.setShadowLayer(
            10f,     // blur radius (softness)
            0f,    // dx: slightly left
            5f,    // dy: moves shadow upward
            Color.parseColor("#99000000")
        )

        splash_name.invalidate()


        val viewPager = findViewById<ViewPager>(R.id.viewPager)
        val wormDotsIndicator = findViewById<WormDotsIndicator>(R.id.worm_dots_indicator)

        val imageList = listOf(
            R.drawable.st1_c,
            R.drawable.nd2_c,
            R.drawable.rd3_c
        )

        val adapter = Viewpageractivity(imageList)
        viewPager.adapter = adapter
        wormDotsIndicator.attachTo(viewPager)

        val tagline = findViewById<TextView>(R.id.message)

        val taglines = listOf(
            "Get tasks turned into done",
            "Stay updated with the world",
            "No headache, enjoy offline"
        )

        viewPager.addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
            override fun onPageSelected(position: Int) {
                tagline.text = taglines[position]
            }

            override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
            override fun onPageScrollStateChanged(state: Int) {}
        })

        val getStartedBtn = findViewById<Button>(R.id.getstrated)

        getStartedBtn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // optional: closes splash so user can't go back
        }

    }
    }
