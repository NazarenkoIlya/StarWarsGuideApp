package com.example.starwarsguideapp.manager

import android.annotation.SuppressLint
import android.content.Context
import androidx.annotation.StringRes
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class ResourcesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun getString(@StringRes id: Int): String {
        return context.resources.getString(id)
    }

    fun getString(
        @StringRes id: Int,
        vararg @SuppressLint("SupportAnnotationUsage") @StringRes s: String,

        ): String {
        return context.resources.getString(id, *s)
    }

}