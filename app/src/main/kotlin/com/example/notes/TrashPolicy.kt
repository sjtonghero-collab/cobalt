package com.example.notes

import android.content.Context
import com.example.R

object TrashPolicy {
    const val RETENTION_DAYS = 30
    const val RETENTION_MS = RETENTION_DAYS * 24 * 60 * 60 * 1000L
    const val UNDO_GRACE_MS = 30_000L
    fun deletionAction(context: Context, enabled: Boolean): String =
        context.getString(if (enabled) R.string.trash_move_action else R.string.trash_delete_action)
    fun deletionMessage(context: Context, enabled: Boolean, plural: Boolean = false): String {
        val subject = context.getString(if (plural) R.string.trash_subject_many else R.string.trash_subject_one)
        return if (enabled) context.getString(R.string.trash_move_message, subject, RETENTION_DAYS)
        else context.getString(R.string.trash_delete_message, subject)
    }
    fun expiresAt(now: Long, enabled: Boolean): Long = Math.addExact(now, if (enabled) RETENTION_MS else UNDO_GRACE_MS)
    fun daysRemaining(now: Long, expiresAt: Long): Int =
        ((expiresAt - now).coerceIn(0, RETENTION_MS).let { (it + 86_399_999) / 86_400_000 }).toInt()
}
