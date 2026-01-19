package com.cooleymd.recipebox

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform