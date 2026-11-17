/*
 * SPDX-FileCopyrightText: 2026 GameBar contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package com.android.gamebar

import android.app.Application

class GameBarApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Every entry point, including direct-boot services, needs hardware configuration.
        GameBarConfig.init(this)
    }
}
