package com.example.quanlynhatro

import android.R
import android.location.Address

data class Property(
    val id :Int,
    val title: String,
    val price :String ,
    val address: String,
    val imageResId: Int ,
    val isVip : Boolean

)
