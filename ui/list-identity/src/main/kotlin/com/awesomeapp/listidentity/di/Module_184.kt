package com.awesomeapp.listidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.listidentity.Viewmodel184_1
import com.awesomeapp.listidentity.Activity184_2
import com.awesomeapp.listidentity.Activity184_3
import com.awesomeapp.listidentity.Fragment184_4
import com.awesomeapp.listidentity.Repository184_5
import com.awesomeapp.pushidentity.Api148_6
import com.awesomeapp.maplogin.Api136_6
import com.awesomeapp.listidentity.Api184_6
import com.awesomeapp.listidentity.Model184_8
import com.awesomeapp.listidentity.Model184_9
import com.awesomeapp.listidentity.Activity184_10
import com.awesomeapp.listidentity.Model184_12
import com.awesomeapp.listidentity.Activity184_13
import com.awesomeapp.listidentity.Model184_15

@Module
@InstallIn(SingletonComponent::class)
object Module_184 {
    @Provides
    @Singleton
    fun provideRepository184_5(
        api0: Api148_6 = Api148_6(),
        api1: Api136_6 = Api136_6()
    ): Repository184_5 {
        return Repository184_5(api0, 
        api1)
    }

    @Provides
    @Singleton
    fun provideApi184_6(): Api184_6 {
        return Api184_6()
    }
}