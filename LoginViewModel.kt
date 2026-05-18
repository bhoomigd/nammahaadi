package com.example.nammahaadi.viewmodel

import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    fun validateLogin(email: String, password: String): Boolean {
        return email.isNotEmpty() && password.length >= 6
    }
}