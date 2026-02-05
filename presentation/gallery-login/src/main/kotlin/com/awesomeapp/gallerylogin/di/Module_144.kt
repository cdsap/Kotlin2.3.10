package com.awesomeapp.gallerylogin.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.gallerylogin.Viewmodel144_1
import com.awesomeapp.gallerylogin.Activity144_2
import com.awesomeapp.gallerylogin.Activity144_3
import com.awesomeapp.gallerylogin.Fragment144_4
import com.awesomeapp.gallerylogin.Repository144_5
import com.awesomeapp.sessionlogin.Api120_6
import com.awesomeapp.statuslogin.Api124_6
import com.awesomeapp.documentlogin.Api132_6
import com.awesomeapp.gallerylogin.Api144_6
import com.awesomeapp.gallerylogin.Usecase144_7
import com.awesomeapp.gallerylogin.Model144_9
import com.awesomeapp.gallerylogin.Model144_10
import com.awesomeapp.gallerylogin.Activity144_11
import com.awesomeapp.gallerylogin.Model144_13
import com.awesomeapp.gallerylogin.Activity144_14

@Module
@InstallIn(SingletonComponent::class)
object Module_144 {
    @Provides
    @Singleton
    fun provideRepository144_5(
        api0: Api120_6 = Api120_6(),
        api1: Api124_6 = Api124_6(),
        api2: Api132_6 = Api132_6()
    ): Repository144_5 {
        return Repository144_5(api0, 
        api1, 
        api2)
    }

    @Provides
    @Singleton
    fun provideApi144_6(): Api144_6 {
        return Api144_6()
    }
}