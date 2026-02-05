package com.awesomeapp.checkoutidentity.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.awesomeapp.checkoutidentity.Viewmodel152_1
import com.awesomeapp.checkoutidentity.Activity152_2
import com.awesomeapp.checkoutidentity.Activity152_3
import com.awesomeapp.checkoutidentity.Fragment152_4
import com.awesomeapp.checkoutidentity.Repository152_5
import com.awesomeapp.eventlogin.Api128_6
import com.awesomeapp.checkoutidentity.Api152_6
import com.awesomeapp.checkoutidentity.Model152_8
import com.awesomeapp.checkoutidentity.Model152_9
import com.awesomeapp.checkoutidentity.Activity152_10
import com.awesomeapp.checkoutidentity.Model152_12
import com.awesomeapp.checkoutidentity.Activity152_13
import com.awesomeapp.checkoutidentity.Model152_15

@Module
@InstallIn(SingletonComponent::class)
object Module_152 {
    @Provides
    @Singleton
    fun provideRepository152_5(
        api0: Api128_6 = Api128_6()
    ): Repository152_5 {
        return Repository152_5(api0)
    }

    @Provides
    @Singleton
    fun provideApi152_6(): Api152_6 {
        return Api152_6()
    }
}