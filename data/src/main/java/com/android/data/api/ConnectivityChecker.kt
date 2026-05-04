package com.android.data.api

import android.net.ConnectivityManager
import android.net.NetworkCapabilities

class ConnectivityChecker(
    private val connectivityManager: ConnectivityManager,
) {
    fun checkConnectivity(): Boolean {
        val network = connectivityManager.activeNetwork ?: return false
        val networkCapabilities =
            connectivityManager.getNetworkCapabilities(network) ?: return false

        val hasTransport = networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
            networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
            networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) ||
            networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_VPN)

        return hasTransport && networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
}
