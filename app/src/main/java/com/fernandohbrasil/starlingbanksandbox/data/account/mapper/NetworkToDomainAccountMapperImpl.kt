package com.fernandohbrasil.starlingbanksandbox.data.account.mapper

import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccount
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.Account
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.AccountType
import com.fernandohbrasil.starlingbanksandbox.util.parseDateTime

class NetworkToDomainAccountMapperImpl : NetworkToDomainAccountMapper {

    private companion object {
        const val PRIMARY_TYPE = "PRIMARY"
        const val ADDITIONAL_TYPE = "ADDITIONAL"
        const val LOAN_TYPE = "LOAN"
        const val FIXED_TERM_DEPOSIT_TYPE = "FIXED_TERM_DEPOSIT"
    }

    override fun map(networkAccount: NetworkAccount): Account {
        return Account(
            accountUid = networkAccount.accountUid.orEmpty(),
            accountType = mapAccountType(networkAccount.accountType.orEmpty()),
            defaultCategory = networkAccount.defaultCategory.orEmpty(),
            currency = networkAccount.currency.orEmpty(),
            createdAt = networkAccount.createdAt.parseDateTime(),
            name = networkAccount.name.orEmpty()
        )
    }

    private fun mapAccountType(networkType: String): AccountType {
        return when (networkType.uppercase()) {
            PRIMARY_TYPE -> AccountType.PRIMARY
            ADDITIONAL_TYPE -> AccountType.ADDITIONAL
            LOAN_TYPE -> AccountType.LOAN
            FIXED_TERM_DEPOSIT_TYPE -> AccountType.FIXED_TERM_DEPOSIT
            else -> AccountType.PRIMARY
        }
    }
}
