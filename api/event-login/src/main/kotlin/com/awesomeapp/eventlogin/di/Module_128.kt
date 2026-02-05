package com.awesomeapp.eventlogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.eventlogin.Viewmodel128_1
import com.awesomeapp.eventlogin.Activity128_2
import com.awesomeapp.eventlogin.Activity128_3
import com.awesomeapp.eventlogin.Fragment128_4
import com.awesomeapp.eventlogin.Repository128_5
import com.awesomeapp.networklogin.Api112_6
import com.awesomeapp.eventlogin.Api128_6
import com.awesomeapp.eventlogin.Model128_8
import com.awesomeapp.eventlogin.Model128_9
import com.awesomeapp.eventlogin.Activity128_10
import com.awesomeapp.eventlogin.Model128_12
import com.awesomeapp.eventlogin.Activity128_13
import com.awesomeapp.eventlogin.Model128_15

@Module
@InstallIn(SingletonComponent::class)
object Module_128 {
    @Provides
    @Singleton
    fun provideRepository128_5(
        api0: Api112_6 = Api112_6()
    ): Repository128_5 {
        return Repository128_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi128_6(): Api128_6 {
        return Api128_6()
    }
}