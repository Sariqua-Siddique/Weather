package com.example.weather

class WeatherResponse {
    var main: Main? = null
    var weather: MutableList<Weather?>? = null
    var name: String? = null

    inner class Main {
        var temp: Double = 0.0
        var humidity: Int = 0
    }

    inner class Weather {
        var description: String? = null
    }
}
