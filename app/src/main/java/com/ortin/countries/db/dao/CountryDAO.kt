package com.ortin.countries.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ortin.countries.db.entity.CountryEntity

@Dao
interface CountryDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCountry(apods: List<CountryEntity>)

    @Delete
    suspend fun deleteCountry(translateEntity: CountryEntity)

    @Query("SELECT * FROM apod_table")
    suspend fun getAllCountries(): List<CountryEntity>

    @Query(
        """
    SELECT * FROM apod_table 
    WHERE (:name IS NULL OR :name = '' OR name LIKE '%' || :name || '%')
    COLLATE NOCASE
    """
    )
    suspend fun getCountriesByName(name: String?): List<CountryEntity>
}
