package academy.droid.jrnl.common.feed.factory

import academy.droid.firebase.authentication.model.TokenResult
import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.authentication.model.response.TokenResponse

object TokenResponseFactory {

    fun makeTokenResponse(): TokenResponse {
        return TokenResponse(
            tokenResult = TokenResult(
                id_token = DataFactory.randomString(),
                refresh_token = DataFactory.randomString(),
                expires_in = DataFactory.randomString()
            )
        )
    }
}