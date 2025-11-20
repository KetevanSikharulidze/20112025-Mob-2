package com.example.a20112025_mob_2.models

import java.util.Calendar

data class Email (
    val userName : String,
    val subject: String ?= null,
    val mainText : String,
    val userAvatar : String ?= null,
    val time: String = "%02d:%02d".format(
        Calendar.getInstance().get(Calendar.HOUR_OF_DAY),
        Calendar.getInstance().get(Calendar.MINUTE)
    ),
    val recipientCounter : List<Recipient>? = null
)
