package com.deepspace.sleepmonitor.presentation.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.deepspace.sleepmonitor.data.repository.SleepRepository
import com.deepspace.sleepmonitor.domain.model.SleepDisplayData

class HomeViewModel : ViewModel() {

    private val repository = SleepRepository()

    private val _sleepData = MutableLiveData(SleepDisplayData.DUMMY)
    val sleepData: LiveData<SleepDisplayData> = _sleepData
}
