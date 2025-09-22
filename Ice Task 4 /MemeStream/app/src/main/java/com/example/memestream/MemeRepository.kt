//package com.example.memestream
//
//import com.example.memestream.DAO.MemeDao
//import com.example.memestream.DataaClasses.Meme
//import com.example.memestream.api.MemeApi
//
//class MemeRepository(
//    private val memeDao: MemeDao,
//    private val memeApi: MemeApi // Retrofit API
//) {
//
//    suspend fun getMemes(online: Boolean): List<Meme> {
//        return if (online) {
//            val memes = memeApi.getMemes() // Fetch from API
//            memes.forEach { memeDao.insertMeme(it) } // Cache locally
//            memes
//        } else {
//            memeDao.getAllMemes()
//        }
//    }
//
//    suspend fun addMeme(meme: Meme, online: Boolean) {
//        if (online) {
//            memeApi.postMeme(meme)
//            memeDao.insertMeme(meme.copy(isSynced = true))
//        } else {
//            memeDao.insertMeme(meme) // Will sync later
//        }
//    }
//
//    suspend fun syncMemes() {
//        val unsynced = memeDao.getUnsyncedMemes()
//        unsynced.forEach {
//            memeApi.postMeme(it)
//            memeDao.updateMeme(it.copy(isSynced = true))
//        }
//    }
//}
package com.example.memestream

import com.example.memestream.api.MemeApi
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Query

class MemeRepository(
    private val memeApi: MemeApi // pass this from your ViewModel or DI
) {

    suspend fun getTrendingMemes(limit: Int): ApiResponse {
        val apiKey = "https://rendergithub-2.onrender.com/" // replace with your actual key
        return memeApi.getTrendingMemes(apiKey, limit)
    }
}

interface MemeApi {
    @GET("gifs/trending")
    suspend fun getTrendingMemes(
        @Query("api_key") apiKey: String,
        @Query("limit") limit: Int
    ): ApiResponse
}


object RetrofitInstance {
    private const val BASE_URL = "https://api.giphy.com/v1/"

    val api: MemeApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MemeApi::class.java)
    }
}