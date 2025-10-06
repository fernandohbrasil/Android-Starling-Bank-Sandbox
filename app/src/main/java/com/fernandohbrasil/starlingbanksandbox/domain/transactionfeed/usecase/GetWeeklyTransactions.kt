package com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.usecase

import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError
import java.time.LocalDateTime

interface GetWeeklyTransactions {

    suspend operator fun invoke(
        accountUid: String,
        startDateTime: LocalDateTime,
        endDateTime: LocalDateTime
    ): StarlingApiResult<List<Transaction>, StarlingError>
}
