package com.example.memestream

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.gson.annotations.SerializedName

class MemeAdapter : RecyclerView.Adapter<MemeAdapter.MemeViewHolder>() {

    private var memes: List<GifData> = emptyList()

    fun setMemes(memes: List<GifData>) {
        this.memes = memes
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MemeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_meme, parent, false)
        return MemeViewHolder(view)
    }

    override fun onBindViewHolder(holder: MemeViewHolder, position: Int) {
        val meme = memes[position]

        // Load the GIF using Glide
        Glide.with(holder.itemView.context)
            .load(meme.images.fixedHeight.url) // ✅ Corrected reference
            .into(holder.memeImage)
    }

    override fun getItemCount(): Int = memes.size

    class MemeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val memeImage: ImageView = itemView.findViewById(R.id.memeImage)
    }
}

data class GifData(
    val id: String,
    val title: String,
    val images: GifImages
)

data class GifImages(
    @SerializedName("fixed_height") // ✅ Maps JSON key to Kotlin variable
    val fixedHeight: GifImageDetails
)

data class GifImageDetails(
    val url: String
)
