package io.getstream.chat.android.groupedchannels

/**
 * A user that can be selected on the login screen.
 */
data class LoginUser(
    val id: String,
    val name: String,
    val token: String,
) {
    companion object {
        val member01 = LoginUser(
            id = "member_01",
            name = "member_01",
            token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyX2lkIjoibWVtYmVyXzAxIn0.eTw0NTaQsyYDbgOC1VDlzggfqPAualOCTMWcGS-vTpU",
        )

        val member02 = LoginUser(
            id = "member_02",
            name = "member_02",
            token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyX2lkIjoibWVtYmVyXzAyIn0.GTTJ1ix4AOcWeeZeTxKaYoxmo2y6tDN_letMPOKN76c",
        )

        val member03 = LoginUser(
            id = "member_03",
            name = "member_03",
            token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyX2lkIjoibWVtYmVyXzAzIn0.w0acVJryW93axJ7L3P-BDqY2vsSXKIDE0xhN21l_daQ",
        )

        val all: List<LoginUser> = listOf(member01, member02, member03)
    }
}
