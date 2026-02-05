package com.awesomeapp.timer.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.timer.Viewmodel32_1
import com.awesomeapp.timer.Activity32_2
import com.awesomeapp.timer.Activity32_3
import com.awesomeapp.timer.Fragment32_4
import com.awesomeapp.timer.Repository32_5
import com.awesomeapp.setting.Api20_6
import com.awesomeapp.share.Api16_6
import com.awesomeapp.report.Api24_6
import com.awesomeapp.search.Api12_6
import com.awesomeapp.timer.Api32_6
import com.awesomeapp.timer.Model32_8
import com.awesomeapp.timer.Model32_9
import com.awesomeapp.timer.Activity32_10
import com.awesomeapp.timer.Model32_12
import com.awesomeapp.timer.Activity32_13
import com.awesomeapp.timer.Model32_15

@Module
@InstallIn(SingletonComponent::class)
object Module_32 {
    @Provides
    @Singleton
    fun provideRepository32_5(
        api0: Api20_6 = Api20_6(),
        api1: Api16_6 = Api16_6(),
        api2: Api24_6 = Api24_6(),
        api3: Api12_6 = Api12_6()
    ): Repository32_5 {
        return Repository32_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi32_6(): Api32_6 {
        return Api32_6()
    }
}