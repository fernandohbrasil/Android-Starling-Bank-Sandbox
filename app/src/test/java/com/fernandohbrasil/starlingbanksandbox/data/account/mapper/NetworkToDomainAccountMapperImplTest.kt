package com.fernandohbrasil.starlingbanksandbox.data.account.mapper

import com.google.common.truth.Truth.assertThat
import com.fernandohbrasil.starlingbanksandbox.data.account.model.NetworkAccount
import com.fernandohbrasil.starlingbanksandbox.domain.account.model.AccountType
import org.junit.Before
import org.junit.Test

class NetworkToDomainAccountMapperImplTest {

    private lateinit var sut: NetworkToDomainAccountMapperImpl

    @Before
    fun setUp() {
        sut = NetworkToDomainAccountMapperImpl()
    }

    @Test
    fun map_should_mapAccountSuccessfully() {
        val networkAccount = NetworkAccount(
            accountUid = "test-uid",
            accountType = "PRIMARY",
            defaultCategory = "test-category",
            currency = "GBP",
            createdAt = "2024-01-01T00:00:00Z",
            name = "Test Account"
        )

        val result = sut.map(networkAccount)

        assertThat(result.accountUid).isEqualTo("test-uid")
        assertThat(result.accountType).isEqualTo(AccountType.PRIMARY)
        assertThat(result.defaultCategory).isEqualTo("test-category")
        assertThat(result.currency).isEqualTo("GBP")
        assertThat(result.name).isEqualTo("Test Account")
    }

    @Test
    fun map_should_handleNullValuesAndUnknownTypes() {
        val networkAccount = NetworkAccount(
            accountUid = null,
            accountType = "UNKNOWN_TYPE",
            defaultCategory = null,
            currency = null,
            createdAt = "2024-01-01T00:00:00Z",
            name = null
        )

        val result = sut.map(networkAccount)

        assertThat(result.accountUid).isEmpty()
        assertThat(result.accountType).isEqualTo(AccountType.PRIMARY)
        assertThat(result.defaultCategory).isEmpty()
        assertThat(result.currency).isEmpty()
        assertThat(result.name).isEmpty()
    }
}