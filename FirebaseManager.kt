package com.nammahaadi.app.firebase

class FirebaseManager {

    fun uploadPathData(pathName: String) {
        println("Uploading: $pathName")
    }

    fun fetchCommunityPaths(): List<String> {
        return listOf("Temple Road", "Lake Shortcut", "Forest Trail")
    }
}