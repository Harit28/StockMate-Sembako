
package com.harit.stockmatesembako.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        Barang::class,
        BarangMasuk::class,
        Penjualan::class
    ],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun barangDao(): BarangDao
    abstract fun barangMasukDao(): BarangMasukDao
    abstract fun penjualanDao(): PenjualanDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        // Migrasi database versi 1 ke versi 2
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE barang ADD COLUMN fotoUri TEXT"
                )
            }
        }

        // Migrasi database versi 2 ke versi 3
        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS barang_masuk (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        barangId INTEGER NOT NULL,
                        namaBarang TEXT NOT NULL,
                        jumlah REAL NOT NULL,
                        tanggal TEXT NOT NULL,
                        keterangan TEXT NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }


        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
            CREATE TABLE IF NOT EXISTS penjualan (
                id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                barangId INTEGER NOT NULL,
                namaBarang TEXT NOT NULL,
                jumlah REAL NOT NULL,
                hargaJual INTEGER NOT NULL,
                totalHarga INTEGER NOT NULL,
                tanggal TEXT NOT NULL
            )
            """.trimIndent()
                )
            }
        }


        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "stockmate_database"
                )
                    .addMigrations(
                        MIGRATION_1_2,
                        MIGRATION_2_3,
                        MIGRATION_3_4
                    )
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
