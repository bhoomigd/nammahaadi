package com.nammahaadi.app.navigation

object NavigationHelper {

    fun calculateEstimatedTime(distance: Double): Double {
        return distance * 5
    }

    fun getShortestPath(): String {
        return "Village Shortcut Route"
    }
}