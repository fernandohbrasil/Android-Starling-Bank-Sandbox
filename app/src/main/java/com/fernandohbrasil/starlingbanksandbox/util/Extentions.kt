package com.fernandohbrasil.starlingbanksandbox.util

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

fun String?.parseDateTime(): LocalDateTime {
    return try {
        LocalDateTime.parse(this, DateTimeFormatter.ISO_DATE_TIME)
    } catch (_: Exception) {
        try {
            LocalDateTime.parse(this?.replace("Z", ""), DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        } catch (_: Exception) {
            LocalDateTime.now()
        }
    }
}
