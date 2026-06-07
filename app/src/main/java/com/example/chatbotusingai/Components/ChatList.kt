package com.example.chatbotusingai.Components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chatbotusingai.ui.theme.ChatData
import com.example.chatbotusingai.ui.theme.ChatRoleEnum

@Composable
fun ChatList(
    list: List<ChatData> // Change to List instead of MutableList
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(list) { chatData ->
            Text(
                text = chatData.message,
                modifier = Modifier
                    .fillMaxSize()
                    .background(if (chatData.role == ChatRoleEnum.USER.role) Color.Black else Color.LightGray)
                    .padding(12.dp),
                color = if (chatData.role == ChatRoleEnum.USER.role) Color.Green else Color.Black,
                fontSize = 18.sp,
                fontWeight = if (chatData.role == ChatRoleEnum.USER.role) FontWeight.SemiBold else FontWeight.Normal,
            )
        }
    }
}

