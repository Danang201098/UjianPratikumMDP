package com.example.mdpbooks.util

fun isEmailValid(email: String) = email.contains("@") && email.contains(".")
fun isNotBlank(vararg s: String) = s.all { it.trim().isNotEmpty() }

fun hash(raw: String) = raw.reversed() // dummy hash untuk lokal
