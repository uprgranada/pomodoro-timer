package com.certistep.core.database

import com.certistep.core.database.dao.UserProfileDao
import com.certistep.core.database.entity.UserProfileEntity
import javax.inject.Inject

/** Otorga XP (regla 27) — cualquier feature que registre una acción de estudio puede sumar puntos. */
class XpAwarder @Inject constructor(
    private val userProfileDao: UserProfileDao
) {
    suspend fun award(amount: Int) {
        val profile = userProfileDao.getProfile() ?: UserProfileEntity(createdAt = System.currentTimeMillis())
        userProfileDao.upsert(profile.copy(totalXp = profile.totalXp + amount))
    }
}
