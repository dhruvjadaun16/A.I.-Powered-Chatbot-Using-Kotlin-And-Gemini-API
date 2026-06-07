package com.example.chatbotusingai.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.view.ViewCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.chatbotusingai.Components.ChatFooter
import com.example.chatbotusingai.Components.ChatHeader
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.chatbotusingai.Components.ChatList

@Composable
fun Chatbot(
    viewModel: ChatBotVM = viewModel()
){
      Column(
          verticalArrangement = Arrangement.Center,
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier.fillMaxSize()
      ) {
          class KeyboardVisibilityViewModel : ViewModel() {
              private val _isKeyboardVisible = MutableLiveData(false)
              val isKeyboardVisible: LiveData<Boolean> get() = _isKeyboardVisible

              fun updateKeyboardVisibility(isVisible: Boolean) {
                  _isKeyboardVisible.value = isVisible
              }
          }
    ChatHeader()

          Box(
              modifier = Modifier.weight(1f),
              contentAlignment = Alignment.Center
          ) {
              if (viewModel.list.isEmpty()){
                  Text(text = "No Chat Available")
              }
               ChatList(list = viewModel.list)
          }

    ChatFooter {
        if (it.isNotEmpty()){

         viewModel.sendMessage(it)
        }
    }
    }
}