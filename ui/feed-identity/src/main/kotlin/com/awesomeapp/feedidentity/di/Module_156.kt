package com.awesomeapp.feedidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.feedidentity.Viewmodel156_1
import com.awesomeapp.feedidentity.Activity156_2
import com.awesomeapp.feedidentity.Activity156_3
import com.awesomeapp.feedidentity.Fragment156_4
import com.awesomeapp.feedidentity.Repository156_5
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.maplogin.Api136_6
import com.awesomeapp.checkoutidentity.Api152_6
import com.awesomeapp.feedidentity.Api156_6
import com.awesomeapp.feedidentity.Usecase156_7
import com.awesomeapp.feedidentity.Model156_9
import com.awesomeapp.feedidentity.Model156_10
import com.awesomeapp.feedidentity.Activity156_11
import com.awesomeapp.feedidentity.Model156_13
import com.awesomeapp.feedidentity.Activity156_14

@Module
@InstallIn(SingletonComponent::class)
object Module_156 {
    @Provides
    @Singleton
    fun provideRepository156_5(
        api0: Api144_6 = Api144_6(),
        api1: Api136_6 = Api136_6(),
        api2: Api152_6 = Api152_6()
    ): Repository156_5 {
        return Repository156_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi156_6(): Api156_6 {
        return Api156_6()
    }
}