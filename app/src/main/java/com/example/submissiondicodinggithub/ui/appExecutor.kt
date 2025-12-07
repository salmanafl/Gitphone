package com.example.submissiondicodinggithub.ui

import java.util.concurrent.Executor
import java.util.concurrent.Executors

class appExecutor {
    val diskIO: Executor = Executors.newSingleThreadExecutor()
}