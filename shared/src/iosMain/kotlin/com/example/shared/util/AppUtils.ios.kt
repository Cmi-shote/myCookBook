package com.example.shared.util

import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import platform.SystemConfiguration.SCNetworkReachabilityGetFlags
import platform.SystemConfiguration.kSCNetworkReachabilityFlagsConnectionRequired
import platform.SystemConfiguration.kSCNetworkReachabilityFlagsReachable

actual class NetworkChecker {
    actual fun hasInternetConnection(): Boolean {
        memScoped {
            val zeroAddress = alloc<sockaddr_in>()
            zeroAddress.sin_len = sizeOf<sockaddr_in>().toUByte()
            zeroAddress.sin_family = AF_INET.toUByte()

            val reachability = SCNetworkReachabilityCreateWithAddress(
                null,
                zeroAddress.ptr.reinterpret()
            ) ?: return false

            val flags = alloc<SCNetworkReachabilityFlagsVar>()
            val success = SCNetworkReachabilityGetFlags(reachability, flags.ptr)

            val isReachable = success && (flags.value and kSCNetworkReachabilityFlagsReachable.toUInt()) != 0u
            val needsConnection = (flags.value and kSCNetworkReachabilityFlagsConnectionRequired.toUInt()) != 0u

            return isReachable && !needsConnection
        }
    }
}
