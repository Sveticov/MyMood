package com.svetikov.mymood.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EmojiData(
    val emojiId: Int = 0,
    val emojiImage: String = "",
    val emojiIsChecked: Boolean = false
)

class EmojiViewModel : ViewModel() {
    val scope = viewModelScope.coroutineContext

    private val _listEmoji = MutableStateFlow<MutableList<EmojiData>>(mutableListOf())
    val listEmoji = _listEmoji.asStateFlow()

    private val _emojiData = MutableStateFlow(EmojiData())
    val emojiData = _emojiData.asStateFlow()

    init {

        _listEmoji.value.add(EmojiData(emojiId = 1, emojiImage = "\uD83D\uDE00"))
        _listEmoji.value.add(EmojiData(emojiId = 2, emojiImage = "\uD83D\uDE0E"))
        _listEmoji.value.add(EmojiData(emojiId = 3, emojiImage = "\uD83E\uDD29"))
        _listEmoji.value.add(EmojiData(emojiId = 4, emojiImage = "\uD83E\uDD73"))
        _listEmoji.value.add(EmojiData(emojiId = 5, emojiImage = "\uD83E\uDD14"))
    }

    fun isCheckedEmoji(emojiData: EmojiData) {
        viewModelScope.launch {
            val newList = _listEmoji.value.map {
                if (it.emojiId == emojiData.emojiId) {
                    it.copy(emojiIsChecked = !it.emojiIsChecked)

                } else it
            }.toMutableList()
            _listEmoji.value = newList

            // LOG("list ${_listEmoji.value}")
        }
        saveCheckedEmoji()
    }

    fun saveCheckedEmoji() {
        viewModelScope.launch {
            _emojiData.value = _listEmoji.value.filter { it.emojiIsChecked }.first()
            LOG("_emojiData ${_emojiData.value}")
            val newList = _listEmoji.value.map {
                if (it.emojiIsChecked) {
                    it.copy(emojiIsChecked = false)
                } else it
            }.toMutableList()
            _listEmoji.value = newList

            delay(1500)
            _emojiData.value=EmojiData()
        }

    }
}

fun LOG(text: String = "") {
    println("AAAAA $text")
}