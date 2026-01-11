package com.example.exam99.data.dto

import android.media.session.MediaSession.Token
import android.provider.ContactsContract.CommonDataKinds.Identity

data class AuthResponseDto(

    val token: String,
    val record: UserDto)
