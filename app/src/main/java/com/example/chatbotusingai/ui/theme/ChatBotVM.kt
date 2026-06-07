package com.example.chatbotusingai.ui.theme

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.launch
import com.example.chatbotusingai.BuildConfig


class ChatBotVM : ViewModel() {
    // Use a mutableStateListOf to automatically observe changes
    val list = mutableStateListOf<ChatData>()

    private val genAI by lazy {
        GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = BuildConfig.GEMINI_API_KEY
        )
    }

    fun sendMessage(message: String) = viewModelScope.launch {
        try {
            val chat = genAI.startChat()

            list.add(ChatData(message, ChatRoleEnum.USER.role))

            chat.sendMessage(
                content(ChatRoleEnum.USER.role) { text(message) }
            ).text?.let {
                list.add(ChatData(it, ChatRoleEnum.MODEL.role))
            }
        } catch (e: Exception) {
            Log.e("ChatBotVM", "Error sending message: ${e.message}")
            // Handle error (show a message to the user, etc.)
        }
    }
}
