package com.kelompok2.jendela.data.account

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale

class AccountRepository(private val dao: UserAccountDao) {

    suspend fun register(email: String, password: String): Result<UserAccount> =
        withContext(Dispatchers.IO) {
            runCatching {
                val normalizedEmail = email.trim().lowercase(Locale.ROOT)

                require(normalizedEmail.isNotBlank()) { "Email wajib diisi" }
                require(password.isNotBlank()) { "Kata sandi wajib diisi" }

                if (dao.findByEmail(normalizedEmail) != null) {
                    error("Email sudah terdaftar")
                }

                val salt = PasswordHasher.createSalt()
                val account = UserAccount(
                    email = normalizedEmail,
                    passwordHash = PasswordHasher.hash(password, salt),
                    passwordSalt = salt
                )

                val newId = dao.insert(account)
                if (newId == -1L) {
                    error("Email sudah terdaftar")
                }

                account.copy(id = newId)
            }
        }

    suspend fun login(email: String, password: String): Result<UserAccount> =
        withContext(Dispatchers.IO) {
            runCatching {
                val normalizedEmail = email.trim().lowercase(Locale.ROOT)
                val account = dao.findByEmail(normalizedEmail)

                if (account == null ||
                    !PasswordHasher.matches(
                        password,
                        account.passwordSalt,
                        account.passwordHash
                    )
                ) {
                    error("Email atau kata sandi salah")
                }

                account
            }
        }
}