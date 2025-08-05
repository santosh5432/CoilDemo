package com.learningroots.coildemo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform