package com.example.login001v.data.model

data class Credential (val username:String, val password:String){
    companion object {
        val Admin = Credential(username="admin", password = "123")
    }
}