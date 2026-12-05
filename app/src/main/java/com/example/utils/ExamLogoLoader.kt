package com.example.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Handler
import android.os.Looper
import android.util.LruCache
import android.widget.ImageView
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.Executors

object ExamLogoLoader {

    private val executor = Executors.newFixedThreadPool(3)
    private val mainHandler = Handler(Looper.getMainLooper())

    private val memoryCache = object : LruCache<String, Bitmap>(16) {}

    fun isNetworkConnected(context: Context): Boolean {
        return try {
            val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
                ?: return false
            val network = cm.activeNetwork ?: return false
            val caps = cm.getNetworkCapabilities(network) ?: return false
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                (caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                    caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                    caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET))
        } catch (_: Exception) {
            false
        }
    }

    /**
     * Loads the exam logo from a list of fallback URLs ONLY when internet is connected.
     * If offline or if all URLs fail, immediately displays the local fallback vector icon.
     */
    fun loadExamLogoWithFallbacks(
        imageView: ImageView,
        examId: String,
        logoUrls: List<String>,
        fallbackDrawableRes: Int
    ) {
        val context = imageView.context
        imageView.tag = examId

        // Always set local vector icon immediately so UI never flickers or blocks
        imageView.setImageResource(fallbackDrawableRes)

        // If user's internet is OFF, keep only the local fallback icon
        if (!isNetworkConnected(context) || logoUrls.isEmpty()) {
            return
        }

        // Check in-memory cache first
        val cached = memoryCache.get(examId)
        if (cached != null) {
            imageView.imageTintList = null
            imageView.setImageBitmap(cached)
            return
        }

        executor.execute {
            var loadedBitmap: Bitmap? = null
            for (urlStr in logoUrls) {
                if (urlStr.isBlank()) continue
                loadedBitmap = fetchBitmapFromUrl(urlStr)
                if (loadedBitmap != null) {
                    memoryCache.put(examId, loadedBitmap)
                    break
                }
            }

            if (loadedBitmap != null) {
                mainHandler.post {
                    if (imageView.tag == examId) {
                        imageView.imageTintList = null
                        imageView.setImageBitmap(loadedBitmap)
                    }
                }
            }
        }
    }

    private fun fetchBitmapFromUrl(urlStr: String): Bitmap? {
        var connection: HttpURLConnection? = null
        return try {
            val url = URL(urlStr)
            connection = (url.openConnection() as HttpURLConnection).apply {
                connectTimeout = 3500
                readTimeout = 3500
                instanceFollowRedirects = true
                requestMethod = "GET"
                setRequestProperty("User-Agent", "Mozilla/5.0 (Android; Chanakya Exam App)")
            }
            connection.connect()
            if (connection.responseCode in 200..299) {
                connection.inputStream.use { input ->
                    BitmapFactory.decodeStream(input)
                }
            } else {
                null
            }
        } catch (_: Exception) {
            null
        } finally {
            connection?.disconnect()
        }
    }
}
