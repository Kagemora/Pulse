package com.kagemora.pulse

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
