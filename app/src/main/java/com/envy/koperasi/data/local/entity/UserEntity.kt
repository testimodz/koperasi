package com.envy.koperasi.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: Int,
    val noAnggota: String,
    val nama: String,
    val email: String,
    val noHp: String,
    val alamat: String?,
    val foto: String?,
    val tanggalDaftar: String
)
