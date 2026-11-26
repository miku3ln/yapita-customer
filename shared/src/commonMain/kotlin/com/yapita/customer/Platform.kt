package com.yapita.customer

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform