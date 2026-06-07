package com.example.chatbotusingai.ui.theme

import android.os.Message
import androidx.compose.ui.semantics.Role

data class ChatData(
     val message: String,
    val role: String ,

 )
enum class ChatRoleEnum(val role:String){
    USER("user"),
    MODEL("model")
}