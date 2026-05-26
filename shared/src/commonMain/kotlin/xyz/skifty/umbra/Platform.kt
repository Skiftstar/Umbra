package xyz.skifty.umbra

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform