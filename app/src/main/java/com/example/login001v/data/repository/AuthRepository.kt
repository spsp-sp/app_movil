package com.example.login001v.data.repository

import com.example.login001v.data.model.Credential

class AuthRepository (
    private val ValidCredential: Credential = Credential.Admin
){
    fun login(username: String,password:String): Boolean{
        return username == ValidCredential.username &&
                password == ValidCredential.password
    }
}