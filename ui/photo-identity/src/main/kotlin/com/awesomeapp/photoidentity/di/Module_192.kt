package com.awesomeapp.photoidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.photoidentity.Viewmodel192_1
import com.awesomeapp.photoidentity.Activity192_2
import com.awesomeapp.photoidentity.Activity192_3
import com.awesomeapp.photoidentity.Fragment192_4
import com.awesomeapp.photoidentity.Repository192_5
import com.awesomeapp.articlelogin.Api140_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.checkoutidentity.Api152_6
import com.awesomeapp.photoidentity.Api192_6
import com.awesomeapp.photoidentity.Usecase192_7
import com.awesomeapp.photoidentity.Model192_9
import com.awesomeapp.photoidentity.Model192_10
import com.awesomeapp.photoidentity.Activity192_11
import com.awesomeapp.photoidentity.Model192_13
import com.awesomeapp.photoidentity.Activity192_14

@Module
@InstallIn(SingletonComponent::class)
object Module_192 {
    @Provides
    @Singleton
    fun provideRepository192_5(
        api0: Api140_6 = Api140_6(),
        api1: Api144_6 = Api144_6(),
        api2: Api152_6 = Api152_6()
    ): Repository192_5 {
        return Repository192_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi192_6(): Api192_6 {
        return Api192_6()
    }
}