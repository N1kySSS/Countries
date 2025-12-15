package com.ortin.countries.db.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.ortin.countries.db.entity.CountryEntity
import javax.`annotation`.processing.Generated
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class CountryDAO_Impl(
  __db: RoomDatabase,
) : CountryDAO {
  private val __db: RoomDatabase

  private val __insertAdapterOfCountryEntity: EntityInsertAdapter<CountryEntity>

  private val __deleteAdapterOfCountryEntity: EntityDeleteOrUpdateAdapter<CountryEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfCountryEntity = object : EntityInsertAdapter<CountryEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `apod_table` (`name`,`flag`,`startOfWeek`,`currencies`,`capital`,`region`,`language`,`area`,`flagEmoji`,`population`) VALUES (?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: CountryEntity) {
        statement.bindText(1, entity.name)
        statement.bindText(2, entity.flag)
        statement.bindText(3, entity.startOfWeek)
        statement.bindText(4, entity.currencies)
        statement.bindText(5, entity.capital)
        statement.bindText(6, entity.region)
        statement.bindText(7, entity.language)
        statement.bindDouble(8, entity.area)
        statement.bindText(9, entity.flagEmoji)
        statement.bindLong(10, entity.population)
      }
    }
    this.__deleteAdapterOfCountryEntity = object : EntityDeleteOrUpdateAdapter<CountryEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `apod_table` WHERE `name` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: CountryEntity) {
        statement.bindText(1, entity.name)
      }
    }
  }

  public override suspend fun insertCountry(apods: List<CountryEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfCountryEntity.insert(_connection, apods)
  }

  public override suspend fun deleteCountry(translateEntity: CountryEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfCountryEntity.handle(_connection, translateEntity)
  }

  public override suspend fun getAllCountries(): List<CountryEntity> {
    val _sql: String = "SELECT * FROM apod_table"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfFlag: Int = getColumnIndexOrThrow(_stmt, "flag")
        val _columnIndexOfStartOfWeek: Int = getColumnIndexOrThrow(_stmt, "startOfWeek")
        val _columnIndexOfCurrencies: Int = getColumnIndexOrThrow(_stmt, "currencies")
        val _columnIndexOfCapital: Int = getColumnIndexOrThrow(_stmt, "capital")
        val _columnIndexOfRegion: Int = getColumnIndexOrThrow(_stmt, "region")
        val _columnIndexOfLanguage: Int = getColumnIndexOrThrow(_stmt, "language")
        val _columnIndexOfArea: Int = getColumnIndexOrThrow(_stmt, "area")
        val _columnIndexOfFlagEmoji: Int = getColumnIndexOrThrow(_stmt, "flagEmoji")
        val _columnIndexOfPopulation: Int = getColumnIndexOrThrow(_stmt, "population")
        val _result: MutableList<CountryEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: CountryEntity
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpFlag: String
          _tmpFlag = _stmt.getText(_columnIndexOfFlag)
          val _tmpStartOfWeek: String
          _tmpStartOfWeek = _stmt.getText(_columnIndexOfStartOfWeek)
          val _tmpCurrencies: String
          _tmpCurrencies = _stmt.getText(_columnIndexOfCurrencies)
          val _tmpCapital: String
          _tmpCapital = _stmt.getText(_columnIndexOfCapital)
          val _tmpRegion: String
          _tmpRegion = _stmt.getText(_columnIndexOfRegion)
          val _tmpLanguage: String
          _tmpLanguage = _stmt.getText(_columnIndexOfLanguage)
          val _tmpArea: Double
          _tmpArea = _stmt.getDouble(_columnIndexOfArea)
          val _tmpFlagEmoji: String
          _tmpFlagEmoji = _stmt.getText(_columnIndexOfFlagEmoji)
          val _tmpPopulation: Long
          _tmpPopulation = _stmt.getLong(_columnIndexOfPopulation)
          _item = CountryEntity(_tmpName,_tmpFlag,_tmpStartOfWeek,_tmpCurrencies,_tmpCapital,_tmpRegion,_tmpLanguage,_tmpArea,_tmpFlagEmoji,_tmpPopulation)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getCountriesByName(name: String?): List<CountryEntity> {
    val _sql: String = """
        |
        |    SELECT * FROM apod_table 
        |    WHERE (? IS NULL OR ? = '' OR name LIKE '%' || ? || '%')
        |    COLLATE NOCASE
        |    
        """.trimMargin()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        if (name == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, name)
        }
        _argIndex = 2
        if (name == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, name)
        }
        _argIndex = 3
        if (name == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, name)
        }
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfFlag: Int = getColumnIndexOrThrow(_stmt, "flag")
        val _columnIndexOfStartOfWeek: Int = getColumnIndexOrThrow(_stmt, "startOfWeek")
        val _columnIndexOfCurrencies: Int = getColumnIndexOrThrow(_stmt, "currencies")
        val _columnIndexOfCapital: Int = getColumnIndexOrThrow(_stmt, "capital")
        val _columnIndexOfRegion: Int = getColumnIndexOrThrow(_stmt, "region")
        val _columnIndexOfLanguage: Int = getColumnIndexOrThrow(_stmt, "language")
        val _columnIndexOfArea: Int = getColumnIndexOrThrow(_stmt, "area")
        val _columnIndexOfFlagEmoji: Int = getColumnIndexOrThrow(_stmt, "flagEmoji")
        val _columnIndexOfPopulation: Int = getColumnIndexOrThrow(_stmt, "population")
        val _result: MutableList<CountryEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: CountryEntity
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpFlag: String
          _tmpFlag = _stmt.getText(_columnIndexOfFlag)
          val _tmpStartOfWeek: String
          _tmpStartOfWeek = _stmt.getText(_columnIndexOfStartOfWeek)
          val _tmpCurrencies: String
          _tmpCurrencies = _stmt.getText(_columnIndexOfCurrencies)
          val _tmpCapital: String
          _tmpCapital = _stmt.getText(_columnIndexOfCapital)
          val _tmpRegion: String
          _tmpRegion = _stmt.getText(_columnIndexOfRegion)
          val _tmpLanguage: String
          _tmpLanguage = _stmt.getText(_columnIndexOfLanguage)
          val _tmpArea: Double
          _tmpArea = _stmt.getDouble(_columnIndexOfArea)
          val _tmpFlagEmoji: String
          _tmpFlagEmoji = _stmt.getText(_columnIndexOfFlagEmoji)
          val _tmpPopulation: Long
          _tmpPopulation = _stmt.getLong(_columnIndexOfPopulation)
          _item = CountryEntity(_tmpName,_tmpFlag,_tmpStartOfWeek,_tmpCurrencies,_tmpCapital,_tmpRegion,_tmpLanguage,_tmpArea,_tmpFlagEmoji,_tmpPopulation)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
