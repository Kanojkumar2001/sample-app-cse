package kanoj.app1.data

import kotlinx.coroutines.delay

class AuthRepository {
    suspend fun login(email: String, password: String): Result<String> {
        // Simulate network delay
        delay(1500)
        return if (email == "admin@kanoj.com" && password == "123456") {
            Result.success("Login successful!")
        } else {
            Result.failure(Exception("Invalid email or password. Try admin@kanoj.com / 123456"))
        }
    }
}