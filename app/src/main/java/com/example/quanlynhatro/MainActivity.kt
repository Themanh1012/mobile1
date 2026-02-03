package com.example.quanlynhatro

import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private var propertyList = ArrayList<Property>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        createData()

        val rvPropertyList = findViewById<RecyclerView>(R.id.rvPropertyList)
        rvPropertyList.layoutManager = LinearLayoutManager(this)

        val adapter = PropertyAdapter(propertyList)
        rvPropertyList.adapter = adapter

        val nhomTrangChu = findViewById<LinearLayout>(R.id.edtHomee)
        val khungFragment = findViewById<FrameLayout>(R.id.khung_fragment)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_search -> {
                    nhomTrangChu.visibility = View.VISIBLE
                    khungFragment.visibility = View.GONE
                    true
                }


                R.id.nav_account -> {
                    nhomTrangChu.visibility = View.GONE
                    khungFragment.visibility = View.VISIBLE

                    supportFragmentManager.beginTransaction()
                        .replace(R.id.khung_fragment, AccountFragment())
                        .commit()
                    true
                }

                else -> false
            }
        }
    }

    private fun createData() {

        propertyList.add(Property(1, "Vinhomes Ocean Park", "2.5 Tỷ", "Hà Nội", R.drawable.text, true))
        propertyList.add(Property(2, "Căn hộ Hiyori", "5.3 Tỷ", "Đà Nẵng", R.drawable.text, true))
        propertyList.add(Property(3, "Nhà trọ giá rẻ", "3 Triệu", "Hồ Chí Minh", R.drawable.text, false))
    }
}