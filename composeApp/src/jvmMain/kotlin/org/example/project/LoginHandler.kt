package org.example.project

class LoginHandler : Observable<User> {

    override val observers = mutableListOf<Observer<User>>()

    fun login(username: String, password: String) {
        if(username == "admin" && password == "admin") {
            val u = User("admin", admin = true)
            notifyAll(u)
        }
    }
}