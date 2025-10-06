package com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.mapper

import com.fernandohbrasil.starlingbanksandbox.data.transactionfeed.model.response.NetworkTransactions
import com.fernandohbrasil.starlingbanksandbox.domain.transactionfeed.model.Transaction
import com.fernandohbrasil.starlingbanksandbox.util.StarlingApiResult
import com.fernandohbrasil.starlingbanksandbox.util.StarlingError

interface NetworkToDomainTransactionListResultMapper {
    fun map(result: StarlingApiResult<NetworkTransactions, StarlingError>): StarlingApiResult<List<Transaction>, StarlingError>
}
