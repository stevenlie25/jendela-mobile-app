package com.kelompok2.jendela.data.account

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale

class AccountRepository(
    private val dao: UserAccountDao
) {
    suspend fun register(
        email: String,
        password: String
    ): Result<UserAccount> = withContext(Dispatchers.IO) {
        runCatching {
            val normalizedEmail = email.trim().lowercase(Locale.ROOT)

            require(normalizedEmail.isNotBlank()) {
                "Email wajib diisi"
            }
            require(password.isNotBlank()) {
                "Kata sandi wajib diisi"
            }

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

    suspend fun login(
        email: String,
        password: String
    ): Result<UserAccount> = withContext(Dispatchers.IO) {
        runCatching {
            val normalizedEmail = email.trim().lowercase(Locale.ROOT)
            val account = dao.findByEmail(normalizedEmail)

            if (
                account == null ||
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

    suspend fun updateProfile(
        account: UserAccount,
        username: String,
        email: String,
        phone: String,
        birthDate: String,
        location: String,
        interests: String = account.interests
    ): Result<UserAccount> = withContext(Dispatchers.IO) {
        runCatching {
            val normalizedEmail = email.trim().lowercase(Locale.ROOT)
            val validEmail = Regex(
                "^[A-Za-z0-9._%+-]+@gmail\\.com$",
                RegexOption.IGNORE_CASE
            ).matches(normalizedEmail)

            require(username.isNotBlank()) {
                "Username wajib diisi"
            }
            require(validEmail) {
                "Gunakan alamat email @gmail.com"
            }

            val otherAccount = dao.findByEmail(normalizedEmail)
            require(
                otherAccount == null || otherAccount.id == account.id
            ) {
                "Email sudah digunakan akun lain"
            }

            val updatedAccount = account.copy(
                username = username.trim(),
                email = normalizedEmail,
                phone = phone.trim(),
                birthDate = birthDate.trim(),
                location = location.trim(),
                interests = interests
            )

            val changedRows = dao.update(updatedAccount)
            check(changedRows == 1) {
                "Profil gagal disimpan"
            }

            updatedAccount
        }
    }
}