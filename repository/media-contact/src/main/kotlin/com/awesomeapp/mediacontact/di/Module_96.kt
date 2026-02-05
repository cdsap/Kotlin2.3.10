package com.awesomeapp.mediacontact.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.mediacontact.Viewmodel96_1
import com.awesomeapp.mediacontact.Activity96_2
import com.awesomeapp.mediacontact.Activity96_3
import com.awesomeapp.mediacontact.Fragment96_4
import com.awesomeapp.mediacontact.Repository96_5
import com.awesomeapp.task.Api28_6
import com.awesomeapp.audio.Api48_6
import com.awesomeapp.timer.Api32_6
import com.awesomeapp.video.Api44_6
import com.awesomeapp.todo.Api36_6
import com.awesomeapp.mediacontact.Api96_6
import com.awesomeapp.mediacontact.Usecase96_7
import com.awesomeapp.mediacontact.Model96_9
import com.awesomeapp.mediacontact.Model96_10
import com.awesomeapp.mediacontact.Activity96_11
import com.awesomeapp.mediacontact.Model96_13
import com.awesomeapp.mediacontact.Activity96_14

@Module
@InstallIn(SingletonComponent::class)
object Module_96 {
    @Provides
    @Singleton
    fun provideRepository96_5(
        api0: Api28_6 = Api28_6(),
        api1: Api48_6 = Api48_6(),
        api2: Api32_6 = Api32_6(),
        api3: Api44_6 = Api44_6(),
        api4: Api36_6 = Api36_6()
    ): Repository96_5 {
        return Repository96_5(api0, 
        api1, 
        api2, 
        api3, 
        api4)
    }

    @Provides
    @Singleton
    fun provideApi96_6(): Api96_6 {
        return Api96_6()
    }
}