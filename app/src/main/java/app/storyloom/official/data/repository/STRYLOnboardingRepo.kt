package app.storyloom.official.data.repository

import app.storyloom.official.data.datastore.STRYLOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class STRYLOnboardingRepo(
    private val fttzkOnboardingStoreManager: STRYLOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return fttzkOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            fttzkOnboardingStoreManager.setOnboardedState(state)
        }
    }
}