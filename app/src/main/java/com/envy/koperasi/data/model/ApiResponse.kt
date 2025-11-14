package com.envy.koperasi.data.model

import com.google.gson.annotations.SerializedName

data class ApiResponse<T>(
    @SerializedName("success")
    val success: Boolean,

    @SerializedName("message")
    val message: String,

    @SerializedName("data")
    val data: T? = null
)

data class LoginResponse(
    @SerializedName("token")
    val token: String,

    @SerializedName("user")
    val user: User
)

data class User(
    @SerializedName("id")
    val id: Int,

    @SerializedName("no_anggota")
    val noAnggota: String,

    @SerializedName("nama")
    val nama: String,

    @SerializedName("email")
    val email: String,

    @SerializedName("no_hp")
    val noHp: String,

    @SerializedName("alamat")
    val alamat: String? = null,

    @SerializedName("foto")
    val foto: String? = null,

    @SerializedName("tanggal_daftar")
    val tanggalDaftar: String
)
