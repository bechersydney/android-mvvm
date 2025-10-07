package com.project.myproject.boilerplate.core.utils

import android.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

fun <T> LifecycleOwner.collectLatestFlow(
    flow: Flow<T>,
    collect: suspend (T) -> Unit
) {
    val lifecycleOwner = when (this) {
        is Fragment -> viewLifecycleOwner
        else -> this
    }

    lifecycleOwner.lifecycleScope.launch {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            flow.collectLatest(collect)
        }
    }
}

fun <T> LifecycleOwner.collectFlow(
    flow: Flow<T>,
    collect: suspend (T) -> Unit
) {
    val lifecycleOwner = when (this) {
        is Fragment -> viewLifecycleOwner
        else -> this
    }

    lifecycleOwner.lifecycleScope.launch {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            flow.collect(collect)
        }
    }
}