package com.example.a1fit208134260080loongkangyew.data.GenAI

import android.content.Context
import com.example.a1fit208134260080loongkangyew.data.NutriTrackDatabase
import kotlinx.coroutines.flow.Flow

class NutriCoachTipsRepository(context: Context) {
    private val nutriCoachTipsDao = NutriTrackDatabase.getDatabase(context).nutriCoachTipDao()

    suspend fun insertTip(tip: NutriCoachTip) {
        nutriCoachTipsDao.insertTip(tip)
    }

    fun getAllTips(): Flow<List<NutriCoachTip>> = nutriCoachTipsDao.getAllTips()
}
