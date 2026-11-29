package com.example.notes

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class TrashPolicyTest {
    @Test fun warningMatchesRetentionAndUndoOnlyDeletion() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("Move to Trash", TrashPolicy.deletionAction(context, true))
        assertEquals("Delete permanently", TrashPolicy.deletionAction(context, false))
        assertTrue(TrashPolicy.deletionMessage(context, true).contains("30 days"))
        assertFalse(TrashPolicy.deletionMessage(context, true).contains("cannot be undone"))
        assertTrue(TrashPolicy.deletionMessage(context, false).contains("Trash is off"))
        assertTrue(TrashPolicy.deletionMessage(context, false).contains("Undo is available briefly"))
        assertTrue(TrashPolicy.deletionMessage(context, true, true).contains("these items"))
    }
    @Test fun retentionAndRoundedDaysHaveExactBoundaries() {
        val start = 1_000_000L
        val end = TrashPolicy.expiresAt(start, true)
        assertEquals(30, TrashPolicy.daysRemaining(start, end))
        assertEquals(1, TrashPolicy.daysRemaining(end - 1, end))
        assertEquals(0, TrashPolicy.daysRemaining(end, end))
        assertEquals(0, TrashPolicy.daysRemaining(end + 1, end))
        assertEquals(start + 30_000, TrashPolicy.expiresAt(start, false))
        assertEquals(30, TrashPolicy.daysRemaining(0, Long.MAX_VALUE))
    }
}
