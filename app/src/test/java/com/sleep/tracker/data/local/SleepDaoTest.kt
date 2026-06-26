package com.sleep.tracker.data.local

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import app.cash.turbine.test
import com.sleep.tracker.data.model.SleepSession
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [33])
class SleepDaoTest {

    private lateinit var database: AppDatabase
    private lateinit var sleepDao: SleepDao

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        sleepDao = database.sleepDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertSession_savesDataAndReturnsId() = runTest {
        val session = SleepSession(
            startTime = 1000L,
            endTime = 5000L,
            qualityScore = 80,
            sleepDebt = 0L,
            notes = "Slept well"
        )

        val id = sleepDao.insertSession(session)

        val retrievedSession = sleepDao.getSessionById(id)
        assertNotNull(retrievedSession)
        assertEquals(1000L, retrievedSession?.startTime)
        assertEquals(5000L, retrievedSession?.endTime)
        assertEquals(80, retrievedSession?.qualityScore)
        assertEquals("Slept well", retrievedSession?.notes)
    }

    @Test
    fun getSessionById_returnsNullIfNotFound() = runTest {
        val session = sleepDao.getSessionById(999L)
        assertNull(session)
    }

    @Test
    fun updateSession_updatesExistingData() = runTest {
        val session = SleepSession(
            startTime = 1000L,
            endTime = null,
            qualityScore = null,
            sleepDebt = 0L,
            notes = null
        )
        val id = sleepDao.insertSession(session)

        val updatedSession = session.copy(
            id = id,
            endTime = 5000L,
            qualityScore = 90,
            notes = "Updated notes"
        )
        sleepDao.updateSession(updatedSession)

        val retrievedSession = sleepDao.getSessionById(id)
        assertEquals(5000L, retrievedSession?.endTime)
        assertEquals(90, retrievedSession?.qualityScore)
        assertEquals("Updated notes", retrievedSession?.notes)
    }

    @Test
    fun getAllSessions_returnsSessionsOrderedByStartTimeDesc() = runTest {
        val session1 = SleepSession(startTime = 1000L, endTime = 2000L, qualityScore = 80, sleepDebt = 0, notes = "First")
        val session2 = SleepSession(startTime = 3000L, endTime = 4000L, qualityScore = 85, sleepDebt = 0, notes = "Second")
        val session3 = SleepSession(startTime = 2000L, endTime = 3000L, qualityScore = 90, sleepDebt = 0, notes = "Third")

        sleepDao.insertSession(session1)
        sleepDao.insertSession(session2)
        sleepDao.insertSession(session3)

        sleepDao.getAllSessions().test {
            val sessions = awaitItem()
            assertEquals(3, sessions.size)

            // Expected order: session2 (3000), session3 (2000), session1 (1000)
            assertEquals("Second", sessions[0].notes)
            assertEquals("Third", sessions[1].notes)
            assertEquals("First", sessions[2].notes)

            cancelAndIgnoreRemainingEvents()
        }
    }
}
