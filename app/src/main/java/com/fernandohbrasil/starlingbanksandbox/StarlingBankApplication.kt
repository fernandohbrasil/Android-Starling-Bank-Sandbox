package com.fernandohbrasil.starlingbanksandbox

import android.app.Application
import com.fernandohbrasil.starlingbanksandbox.di.account.accountModule
import com.fernandohbrasil.starlingbanksandbox.di.networkModule
import com.fernandohbrasil.starlingbanksandbox.di.savinggoals.savingGoalsModule
import com.fernandohbrasil.starlingbanksandbox.di.shared.sharedModule
import com.fernandohbrasil.starlingbanksandbox.di.transactionfeed.transactionFeedModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class StarlingBankApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        setUpKoin()
    }

    private fun setUpKoin() {
        startKoin {
            androidLogger(Level.NONE)
            androidContext(this@StarlingBankApplication)
            modules(
                networkModule,
                accountModule,
                transactionFeedModule,
                savingGoalsModule,
                sharedModule,
            )
        }
    }
}
