package com.certistep.core.database

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.certistep.core.database.entity.GrammarTopicEntity
import com.certistep.core.model.ContentLevel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34]) // SDK 36 shadows requieren JDK 21; el JVM de test de este entorno usa JDK 17 (ver docs/content-analysis).
class GrammarDaoTest {

    private lateinit var database: CertistepDatabase

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, CertistepDatabase::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @After
    fun tearDown() {
        database.close()
    }

    private fun topic(name: String, level: ContentLevel) = GrammarTopicEntity(
        name = name,
        level = level,
        usage = "usage of $name",
        sourceDocument = "Essential Grammar A1-C1",
        sourceSection = "test",
        sourcePage = "1"
    )

    @Test
    fun insertAll_and_observeAll_returnsInsertedTopics() = runTest {
        database.grammarDao().insertAll(listOf(topic("Present Simple", ContentLevel.A1), topic("Passive Voice", ContentLevel.B2C)))

        val all = database.grammarDao().observeAll().first()

        assertEquals(2, all.size)
        assertTrue(all.any { it.name == "Present Simple" && it.level == ContentLevel.A1 })
    }

    @Test
    fun observeByLevel_filtersCorrectly() = runTest {
        database.grammarDao().insertAll(
            listOf(
                topic("Present Simple", ContentLevel.A1),
                topic("Nouns", ContentLevel.A1),
                topic("Passive Voice", ContentLevel.B2C)
            )
        )

        val a1Topics = database.grammarDao().observeByLevel(ContentLevel.A1).first()

        assertEquals(2, a1Topics.size)
        assertTrue(a1Topics.all { it.level == ContentLevel.A1 })
    }

    @Test
    fun count_reflectsInsertedRows() = runTest {
        assertEquals(0, database.grammarDao().count())
        database.grammarDao().insertAll(listOf(topic("Present Simple", ContentLevel.A1)))
        assertEquals(1, database.grammarDao().count())
    }
}
