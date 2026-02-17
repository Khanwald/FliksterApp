package com.example.fliksterapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.fliksterapp.R.id

class MovieRecyclerViewAdapter(
    private val movies: List<Movie>,
    private val mListener: OnListFragmentInteractionListener?
): RecyclerView.Adapter<MovieRecyclerViewAdapter.MovieViewHolder>(){

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieRecyclerViewAdapter.MovieViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.fragment_movie, parent, false)
        return MovieViewHolder(view)
    }

    inner class MovieViewHolder(val mView: View) : RecyclerView.ViewHolder(mView){
        var mItem: Movie? = null

        val mMovieTitle: TextView = mView.findViewById(id.movie_title)
        val mMovieDescription: TextView = mView.findViewById(id.movie_description)
        val mMovieImage: ImageView = mView.findViewById(id.movie_image)

        override fun toString(): String {
            return mMovieTitle.toString() + " '" + mMovieDescription.text + "'"
        }
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movies[position]

        holder.mItem = movie
        holder.mMovieTitle.text = movie.title
        holder.mMovieDescription.text = movie.overview

        val imageUrl = movie.fullPosterUrl

        Glide.with(holder.mView).load(imageUrl).centerInside().into(holder.mMovieImage)

        // Sets up click listener for this park item
        holder.mView.setOnClickListener {
            holder.mItem?.let { movie ->
                mListener?.onItemClick(movie)
            }
        }

    }

    override fun getItemCount(): Int {
        return movies.size
    }
}