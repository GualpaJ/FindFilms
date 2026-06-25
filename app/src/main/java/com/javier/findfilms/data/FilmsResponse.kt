package com.javier.findfilms.data

import com.google.gson.annotations.SerializedName

data class FilmsResponse(
    @SerializedName("Search") val films: List<Film>
)

data class Film(
    @SerializedName("imdbID") val id: String,
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val year: String,
    @SerializedName("Poster") val poster: String,
    @SerializedName("Plot") val plot: String = "No plot available",
    @SerializedName("Runtime") val runtime: String = "N/A",
    @SerializedName("Director") val director: String = "N/A",
    @SerializedName("Genre") val genre: String = "N/A",
    @SerializedName("Country") val country: String = "N/A",
    // 🆕 NUEVOS CAMPOS
    @SerializedName("Rated") val rated: String = "N/A",
    @SerializedName("Released") val released: String = "N/A",
    @SerializedName("Actors") val actors: String = "N/A",
    @SerializedName("Writer") val writer: String = "N/A",
    @SerializedName("Awards") val awards: String = "N/A",
    @SerializedName("imdbRating") val imdbRating: String = "N/A",
    @SerializedName("imdbVotes") val imdbVotes: String = "N/A",
    @SerializedName("BoxOffice") val boxOffice: String = "N/A",
    @SerializedName("Language") val language: String = "N/A",
    @SerializedName("Type") val type: String = "movie",
    @SerializedName("Ratings") val ratings: List<Rating>? = emptyList()
)

data class Rating(
    @SerializedName("Source") val source: String,
    @SerializedName("Value") val value: String
)

/* EJEMPLO
"Title": "Guardians of the Galaxy: Vol. 2",
"Year": "2017",
"Rated": "PG-13",
"Released": "05 May 2017",
"Runtime": "136 min",
"Genre": "Action, Adventure, Comedy",
"Director": "James Gunn",
"Writer": "James Gunn, Dan Abnett, Andy Lanning",
"Actors": "Chris Pratt, Zoe Saldaña, Dave Bautista",
"Plot": "The Guardians struggle to keep together as a team while dealing with their personal family issues, notably Star-Lord's encounter with his father, the ambitious celestial being Ego.",
"Language": "English",
"Country": "United States",
"Awards": "Nominated for 1 Oscar. 15 wins & 62 nominations total",
"Poster": "https://m.media-amazon.com/images/M/MV5BNWE5MGI3MDctMmU5Ni00YzI2LWEzMTQtZGIyZDA5MzQzNDBhXkEyXkFqcGc@._V1_QL75_UX380_CR0,1,380,562_.jpg",
"Ratings": [
{
    "Source": "Internet Movie Database",
    "Value": "7.6/10"
},
{
    "Source": "Rotten Tomatoes",
    "Value": "85%"
},
{
    "Source": "Metacritic",
    "Value": "67/100"
}
],
"Metascore": "67",
"imdbRating": "7.6",
"imdbVotes": "828,114",
"imdbID": "tt3896198",
"Type": "movie",
"DVD": "N/A",
"BoxOffice": "$389,813,101",
"Production": "N/A",
"Website": "N/A",
"Response": "True"
}
*/