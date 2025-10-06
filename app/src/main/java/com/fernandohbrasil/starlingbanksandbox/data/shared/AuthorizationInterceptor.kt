package com.fernandohbrasil.starlingbanksandbox.data.shared

import okhttp3.Interceptor
import okhttp3.Response

class AuthorizationInterceptor : Interceptor {

    private companion object {
        const val TOKEN =
            "eyJhbGciOiJQUzI1NiIsInppcCI6IkdaSVAifQ.H4sIAAAAAAAA_21Ty46kMAz8lRHn8QjCm9vc9gf2A0zidEcDCUpCz45W--8bCDRNq29UlV22Y_M3Uc4lXYKTAkGj-XAe7aD0pUf99cHNmLwnbu5DBMtl2lY8A4GMQVH3HLAtepB932eilwyZDMH0Z0q6rC7bpmBl1b4nCn0k6rLKFgI5N7P2v8wgyP5WYvemTAKxPIeiDVWaspXQpKyqy6Zugnnw9uaLdMxo6rrEnJdQCF5BUaUIPZYp5H0uWUoiY2kdMsJYn5yTc0edpsgL4E3LQ2rdAlZUQs8yytK0YiJfshw3Ey2PEjuF69oqaByps4Ti7UnwP9OToARpr6Qie-YH5fyJ2YAQNjTZkVD-DqLiPfLrSPfIA39b5ekNZ381VrmwMlBaqJsSMw4xuMcBNd9a42gFcKO9NUMstDCbZrRUdkSvjAYjQc5abA3w2Xkz7nPQiGrLHlEL9NQJGij0scM1bCSPAWHHA1zEHa-ZE_4Q7VIEm0kERxCoES-bZ9SOT_AWtUO-9HynYTA8TH94RwLM8gzP7JZljVTDXirWPlFrlCVOavIn4M5S3IfDW1iFg4s5-jhx26gnbvV5ZOJwMjz7C4tDfOF1iNGUX0nMAwkIYx9n5Mj7MOA8bXDC_UzC_x-uKByTseKh_Jnd657ZF_lgvvWd97Q0ANzdnqlJyEg97nRdxfOSk3__AaxerVeyBAAA.0LNh-1QS_uOaPAY15bDiMWKryeduE0nTs8K_Jnvm-XtAJe_ox-899PgDx-92MbWozEZ8o8Z2y80QDX1rFEdUjFFkLja9ohhRBjTrji7d_u_7fmDKKb1V8VKRX3UhNwfa7OfvbVyahJ3bBe75oagxFIXZTCGFEfQu6BduoiR_jalxVQNStTnDL4xgstwDptD-Zf3T7ovWUosuZWSMuC0LSAWC6VIJhCvSwVzok1eyoQpfYeJSVwDJa87WPVdC-twUm_SdQ0VxYCb09_2qqDZGlTK4VbdgOxZKiNXb5DGVaR2hRAUjnIq4sPZK0SBtyqAUFtT15z_zRXIb58AzWQW2J2I3GNXyi1PgZvyDQ_74sr8ltRM9NGJIXhc87UjS89pfLdQNGA3_k9-aBDSN783gnM4mbuiqK1mNWaQl9amjUVaGmWLuycCfAxpXsPACqCF-KyOTnSTBgHgPDL7gYzmF5jTlUokKUJpHWodutAGJZrlZVKA6UCsWhVaIcCTl4GgvN-NlkB2ZOyvV6z-XH49FRjUhqlZggSasaXL_8t4LmgYnTuPKPJ8OGYIkKF7QWfsaYYyDgVxx-alP--AUmvIxCwm1zGF2AEdV5IzH-cLF_RDbvQ731CQ0YF0iUTv1e4edAhcahm_J37Zole4awKEOCgR2CDOPcV51hBcYtm4JoQ4"
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val requestWithAuth = originalRequest.newBuilder()
            .header("Authorization", "Bearer $TOKEN")
            .header("Accept", "application/json")
            .header("Content-Type", "application/json")
            .build()
        return chain.proceed(requestWithAuth)
    }
}
