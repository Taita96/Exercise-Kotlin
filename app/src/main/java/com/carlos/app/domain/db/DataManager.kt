package com.carlos.app.domain.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import androidx.compose.runtime.mutableStateListOf
import com.carlos.app.domain.model.Product

class DataManager(context: Context) {

    private val db: SQLiteDatabase

    init {
        val helper = CustomSQLiteOpenHelper(context)
        db = helper.writableDatabase
    }

    companion object {
        const val DB_NAME = "productos_db"
        const val DB_VERSION = 1
        const val TABLE_PRODUCTOS = "productos"

        const val ID = "_id"
        const val NAME = "nombre"
        const val CANTIDAD = "cantidad"
        const val IMAGE_PATH = "image_path"
        const val IMAGE_SELECTOR = "image_selector"
    }

    fun insert(product: Product) {
        val values = ContentValues().apply {
            put(NAME, product.name)
            put(CANTIDAD, product.quantity)
            put(IMAGE_PATH, product.imagePath)
            put(IMAGE_SELECTOR, product.imageSelect)
        }
        db.insert(TABLE_PRODUCTOS, null, values)
    }

    fun delete(id: Int) {
        db.delete(TABLE_PRODUCTOS, "$ID=?", arrayOf(id.toString()))
    }

    fun getAll(): List<Product> {
        val cursor = db.query(
            TABLE_PRODUCTOS,
            arrayOf(ID, NAME, CANTIDAD, IMAGE_PATH, IMAGE_SELECTOR),
            null, null, null, null,
            null
        )
        val list = mutableStateListOf<Product>()
        while (cursor.moveToNext()) {
            val product = Product(
                id = cursor.getInt(0),
                name = cursor.getString(1),
                quantity = cursor.getDouble(2),
                imagePath = cursor.getString(3),
                imageSelect = cursor.getInt(4)
            )
            list.add(product)
        }
        cursor.close()
        return list
    }

    private inner class CustomSQLiteOpenHelper(context: Context) :
        SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

        override fun onCreate(db: SQLiteDatabase) {
            val query = """
                CREATE TABLE $TABLE_PRODUCTOS (
                    $ID INTEGER PRIMARY KEY AUTOINCREMENT,
                    $NAME TEXT,
                    $CANTIDAD REAL,
                    $IMAGE_PATH TEXT,
                    $IMAGE_SELECTOR INTEGER
                );
            """.trimIndent()
            db.execSQL(query)
        }

        override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            db.execSQL("DROP TABLE IF EXISTS $TABLE_PRODUCTOS")
            onCreate(db)
        }
    }
}