package com.awesomeapp.pushidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.pushidentity.Viewmodel148_1
import com.awesomeapp.pushidentity.Activity148_2
import com.awesomeapp.pushidentity.Activity148_3
import com.awesomeapp.pushidentity.Fragment148_4
import com.awesomeapp.pushidentity.Repository148_5
import com.awesomeapp.statuslogin.Api124_6
import com.awesomeapp.sessionlogin.Api120_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.eventlogin.Api128_6
import com.awesomeapp.pushidentity.Api148_6
import com.awesomeapp.pushidentity.Model148_8
import com.awesomeapp.pushidentity.Model148_9
import com.awesomeapp.pushidentity.Activity148_10
import com.awesomeapp.pushidentity.Model148_12
import com.awesomeapp.pushidentity.Activity148_13
import com.awesomeapp.pushidentity.Model148_15

@Module
@InstallIn(SingletonComponent::class)
object Module_148 {
    @Provides
    @Singleton
    fun provideRepository148_5(
        api0: Api124_6 = Api124_6(),
        api1: Api120_6 = Api120_6(),
        api2: Api132_6 = Api132_6(),
        api3: Api128_6 = Api128_6()
    ): Repository148_5 {
        return Repository148_5(api0, 
        api1, 
        api2, 
        api3)
    }

    @Provides
    @Singleton
    fun provideApi148_6(): Api148_6 {
        return Api148_6()
    }
}