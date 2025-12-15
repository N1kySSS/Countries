package com.ortin.countries.db

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import com.ortin.countries.db.dao.CountryDAO
import com.ortin.countries.db.dao.CountryDAO_Impl
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class MainDB_Impl : MainDB() {
  private val _countryDAO: Lazy<CountryDAO> = lazy {
    CountryDAO_Impl(this)
  }

  public override val countryDAO: CountryDAO
    get() = _countryDAO.value

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1, "4f802eca6d891ddb748f2767d1ffb362", "bde755be32cf95ce334a1b2d2405f0b0") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `apod_table` (`name` TEXT NOT NULL, `flag` TEXT NOT NULL, `startOfWeek` TEXT NOT NULL, `currencies` TEXT NOT NULL, `capital` TEXT NOT NULL, `region` TEXT NOT NULL, `language` TEXT NOT NULL, `area` REAL NOT NULL, `flagEmoji` TEXT NOT NULL, `population` INTEGER NOT NULL, PRIMARY KEY(`name`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '4f802eca6d891ddb748f2767d1ffb362')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `apod_table`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsApodTable: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsApodTable.put("name", TableInfo.Column("name", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsApodTable.put("flag", TableInfo.Column("flag", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsApodTable.put("startOfWeek", TableInfo.Column("startOfWeek", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsApodTable.put("currencies", TableInfo.Column("currencies", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsApodTable.put("capital", TableInfo.Column("capital", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsApodTable.put("region", TableInfo.Column("region", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsApodTable.put("language", TableInfo.Column("language", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsApodTable.put("area", TableInfo.Column("area", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsApodTable.put("flagEmoji", TableInfo.Column("flagEmoji", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsApodTable.put("population", TableInfo.Column("population", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysApodTable: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesApodTable: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoApodTable: TableInfo = TableInfo("apod_table", _columnsApodTable, _foreignKeysApodTable, _indicesApodTable)
        val _existingApodTable: TableInfo = read(connection, "apod_table")
        if (!_infoApodTable.equals(_existingApodTable)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |apod_table(com.ortin.countries.db.entity.CountryEntity).
              | Expected:
              |""".trimMargin() + _infoApodTable + """
              |
              | Found:
              |""".trimMargin() + _existingApodTable)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "apod_table")
  }

  public override fun clearAllTables() {
    super.performClear(false, "apod_table")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(CountryDAO::class, CountryDAO_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }
}
