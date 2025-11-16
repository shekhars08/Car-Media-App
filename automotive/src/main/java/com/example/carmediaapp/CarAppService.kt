package com.example.carmediaapp


import androidx.car.app.CarAppService
import androidx.car.app.Session
import androidx.car.app.validation.HostValidator


class CarAppService : CarAppService() {
    override fun onCreateSession(): Session = MediaSession()
    override fun createHostValidator(): HostValidator =
        HostValidator.ALLOW_ALL_HOSTS_VALIDATOR
}