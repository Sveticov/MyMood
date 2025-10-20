package com.svetikov.mymood.ui_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.svetikov.mymood.view_model.EmojiData
import com.svetikov.mymood.view_model.EmojiViewModel

@Composable
fun ShowEmojis(modifier: Modifier = Modifier, viewModel: EmojiViewModel = viewModel()) {

    val listEmoji = viewModel.listEmoji.collectAsState()



    LazyRow(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 140.dp)
    ) {
        items(listEmoji.value) { emoji ->
            EmojiControl(emojiData = emoji, viewModel = viewModel)
        }

    }
    SaveCheckedEmoji(viewModel = viewModel)
}


@Composable
fun EmojiControl(
    modifier: Modifier = Modifier,
    emojiData: EmojiData = EmojiData(),
    viewModel: EmojiViewModel
) {
    TextButton(
        onClick = { viewModel.isCheckedEmoji(emojiData) },

        ) {
        Text(emojiData.emojiImage, fontSize = 48.sp)
    }
}

@Composable
fun SaveCheckedEmoji(modifier: Modifier = Modifier, viewModel: EmojiViewModel) {
    val emojiData = viewModel.emojiData.collectAsState()
    if (emojiData.value.emojiIsChecked)
        Text(emojiData.value.emojiImage, fontSize = 86.sp)
}

