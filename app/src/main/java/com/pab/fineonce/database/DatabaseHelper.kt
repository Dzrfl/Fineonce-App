package com.pab.fineonce.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.pab.fineonce.model.Transaksi

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "fineonce.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL(
            """
            CREATE TABLE user (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT,
                email TEXT UNIQUE,
                password TEXT
            )
        """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE transaksi (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                judul TEXT,
                jumlah INTEGER,
                tipe TEXT,
                tanggal TEXT
            )
        """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS user")
        db.execSQL("DROP TABLE IF EXISTS transaksi")
        onCreate(db)
    }

    // ================= AUTH =================

    fun registerUser(nama: String, email: String, password: String): Boolean {
        val db = writableDatabase
        return try {
            val values = ContentValues().apply {
                put("nama", nama)
                put("email", email)
                put("password", password)
            }
            db.insertOrThrow("user", null, values)
            true
        } catch (e: Exception) {
            false
        }
    }

    fun loginUser(email: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM user WHERE email=? AND password=?",
            arrayOf(email, password)
        )
        val ada = cursor.count > 0
        cursor.close()
        return ada
    }

    fun updateUser(
        nama: String,
        password: String?,
        email: String
    ): Boolean {
        val db = writableDatabase
        val cv = ContentValues().apply {
            put("nama", nama)
            if (password != null) {
                put("password", password)
            }
        }
        return db.update(
            "user",
            cv,
            "email=?",
            arrayOf(email)
        ) > 0
    }

    // ================= TRANSAKSI =================

    fun tambahTransaksi(
        judul: String,
        jumlah: Int,
        tipe: String,
        tanggal: String
    ): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("judul", judul)
            put("jumlah", jumlah)
            put("tipe", tipe)
            put("tanggal", tanggal)
        }
        return db.insert("transaksi", null, values) != -1L
    }

    fun getSemuaTransaksi(): ArrayList<Transaksi> {
        val list = ArrayList<Transaksi>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM transaksi", null)

        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Transaksi(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getInt(2),
                        cursor.getString(3),
                        cursor.getString(4)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun getTransaksiById(id: Int): Transaksi? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM transaksi WHERE id = ?",
            arrayOf(id.toString())
        )

        if (cursor.moveToFirst()) {
            val data = Transaksi(
                cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                cursor.getString(cursor.getColumnIndexOrThrow("judul")),
                cursor.getInt(cursor.getColumnIndexOrThrow("jumlah")),
                cursor.getString(cursor.getColumnIndexOrThrow("tipe")),
                cursor.getString(cursor.getColumnIndexOrThrow("tanggal"))
            )
            cursor.close()
            return data
        }

        cursor.close()
        return null
    }


    fun updateTransaksi(
        id: Int,
        judul: String,
        jumlah: Int,
        tipe: String,
        tanggal: String
    ): Boolean {
        val db = writableDatabase
        val cv = ContentValues().apply {
            put("judul", judul)
            put("jumlah", jumlah)
            put("tipe", tipe)
            put("tanggal", tanggal)
        }
        return db.update(
            "transaksi",
            cv,
            "id=?",
            arrayOf(id.toString())
        ) > 0
    }

    fun deleteTransaksi(id: Int): Boolean {
        val db = writableDatabase
        return db.delete(
            "transaksi",
            "id=?",
            arrayOf(id.toString())
        ) > 0
    }

    fun getTotalPemasukan(): Int {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT SUM(jumlah) FROM transaksi WHERE tipe='Pemasukan'",
            null
        )
        val total = if (cursor.moveToFirst()) cursor.getInt(0) else 0
        cursor.close()
        return total
    }

    fun getTotalPengeluaran(): Int {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT SUM(jumlah) FROM transaksi WHERE tipe='Pengeluaran'",
            null
        )
        val total = if (cursor.moveToFirst()) cursor.getInt(0) else 0
        cursor.close()
        return total
    }

    fun getTransaksiByTipe(tipe: String): ArrayList<Transaksi> {
        val list = ArrayList<Transaksi>()
        val db = readableDatabase

        val cursor = if (tipe == "Semua") {
            db.rawQuery("SELECT * FROM transaksi", null)
        } else {
            db.rawQuery(
                "SELECT * FROM transaksi WHERE tipe=?",
                arrayOf(tipe)
            )
        }

        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Transaksi(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getInt(2),
                        cursor.getString(3),
                        cursor.getString(4)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun getTotalSaldo(): Int {
        val db = readableDatabase
        var saldo = 0

        val cursor = db.rawQuery(
            """
        SELECT 
            SUM(
                CASE 
                    WHEN tipe = 'Pemasukan' THEN jumlah
                    WHEN tipe = 'Pengeluaran' THEN -jumlah
                END
            ) 
        FROM transaksi
        """.trimIndent(),
            null
        )

        if (cursor.moveToFirst() && !cursor.isNull(0)) {
            saldo = cursor.getInt(0)
        }

        cursor.close()
        return saldo
    }

    fun getRingkasanHariIni(): Pair<Int, Int> {
        val db = readableDatabase
        val today = java.time.LocalDate.now().toString() // format: yyyy-MM-dd

        val cursor = db.rawQuery(
            """
        SELECT tipe, SUM(jumlah)
        FROM transaksi
        WHERE tanggal = ?
        GROUP BY tipe
        """.trimIndent(),
            arrayOf(today)
        )

        var pemasukan = 0
        var pengeluaran = 0

        if (cursor.moveToFirst()) {
            do {
                val tipe = cursor.getString(0)
                val total = cursor.getInt(1)

                if (tipe == "Pemasukan") pemasukan = total
                if (tipe == "Pengeluaran") pengeluaran = total
            } while (cursor.moveToNext())
        }

        cursor.close()
        return Pair(pemasukan, pengeluaran)
    }

}
