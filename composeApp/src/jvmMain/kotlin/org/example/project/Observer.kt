package org.example.project

fun interface Observer<T> {
    fun observe(data: T)
}
