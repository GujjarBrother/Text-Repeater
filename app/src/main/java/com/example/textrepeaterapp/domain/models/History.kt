package com.example.textrepeaterapp.domain.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class History(
    val repeatText: Int? = null,
    val repeatCount: Int? = null
) : Parcelable