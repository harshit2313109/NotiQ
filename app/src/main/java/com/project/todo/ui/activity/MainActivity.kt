package com.project.todo.ui.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.project.todo.R
import com.project.todo.ui.fragment.NewsFragment
import com.project.todo.ui.fragment.TodoFragment
import com.project.todo.ui.fragment.BookmarkFragment

class MainActivity : AppCompatActivity() {

    private val todoFragment = TodoFragment()
    private val bookmarkFragment = BookmarkFragment()
    private val newsFragment = NewsFragment()

    private var activeFragment: Fragment = todoFragment


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 🔹 Add all fragments once
        supportFragmentManager.beginTransaction()
            .add(R.id.fragmentContainer, newsFragment, "NEWS")
            .hide(newsFragment)
            .add(R.id.fragmentContainer, bookmarkFragment, "BOOKMARK")
            .hide(bookmarkFragment)
            .add(R.id.fragmentContainer, todoFragment, "TODO")
            .commit()

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_todo -> switchFragment(todoFragment)
                R.id.nav_bookmark -> switchFragment(bookmarkFragment)
                R.id.nav_news -> switchFragment(newsFragment)
            }
            true
        }
    }

    private fun switchFragment(target: Fragment) {
        if (activeFragment == target) return

        supportFragmentManager.beginTransaction()
            .hide(activeFragment)
            .show(target)
            .commit()

        activeFragment = target
    }

}
