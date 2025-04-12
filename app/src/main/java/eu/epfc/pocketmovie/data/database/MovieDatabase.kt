package eu.epfc.pocketmovie.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import eu.epfc.pocketmovie.utils.Converters

@Database(entities = [MovieEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class MovieDatabase : RoomDatabase(){

    abstract fun movieDao() : MovieDao

    companion object {
        private const val DATABASE_NAME = "movies_db"
        private var sInstance: MovieDatabase? = null
        fun getInstance(context: Context): MovieDatabase {
            if (sInstance == null) {
                val dbBuilder = Room.databaseBuilder(
                    context.applicationContext,
                    MovieDatabase::class.java, DATABASE_NAME)
                sInstance = dbBuilder.build()
            }
            return sInstance!!
        }
    }
}