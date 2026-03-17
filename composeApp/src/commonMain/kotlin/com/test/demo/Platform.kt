package com.test.demo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform