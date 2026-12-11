package com.argonstone.otter.database.backup

import com.argonstone.otter.database.objects.CommandTemplate
import com.argonstone.otter.database.objects.DownloadedVideoInfo
import com.argonstone.otter.database.objects.OptionShortcut
import kotlinx.serialization.Serializable

@Serializable
data class Backup(
    val templates: List<CommandTemplate>? = null,
    val shortcuts: List<OptionShortcut>? = null,
    val downloadHistory: List<DownloadedVideoInfo>? = null,
)
