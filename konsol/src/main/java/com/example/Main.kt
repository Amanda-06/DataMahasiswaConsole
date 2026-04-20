package com.example

import java.util.Scanner

data class Mahasiswa(
    var nama: String,
    var nim: String,
    var nomorTelepon: String?
)

class AppConfig {
    var title: String = "SISTEM MANAJEMEN MAHASISWA"

    var apiKey: String = "dev-123"
        set(value) { field = value.uppercase() }

    var version: String = "1.0.0"
        get() = "V. $field"
}

val daftarMahasiswa: MutableList<Mahasiswa> = mutableListOf()
val config = AppConfig()

val infoKampus = mapOf(
    "Status" to "Aktif"
)

fun main() {
    val sc = Scanner(System.`in`)
    var menu: Int

    println("=========================================")
    println("${config.title} ${config.version}")
    println("=========================================")

    do {
        println("\n--- MENU UTAMA ---")
        println("1. Tambah Data")
        println("2. List Data")
        println("3. Edit Data")
        println("4. Hapus Data")
        println("5. Show Data (Key, Value)")
        println("6. Keluar")
        print("Pilih [1-6]: ")

        if (sc.hasNextInt()) {
            menu = sc.nextInt()
            sc.nextLine()
        } else {
            println("Peringatan: Masukkan angka saja!")
            sc.next()
            menu = 0
            continue
        }

        when (menu) {
            1 -> tambahMahasiswa(sc)
            2 -> listMahasiswa()
            3 -> editMahasiswa(sc)
            4 -> hapusMahasiswa(sc)
            5 -> showKeyValueData()
            6 -> println("Program selesai.")
            else -> println("Menu tidak tersedia.")
        }
    } while (menu != 6)
}

fun tambahMahasiswa(sc: Scanner) {
    println("\n[TAMBAH DATA]")
    print("Nama Mahasiswa : ")
    val nama = sc.nextLine()
    print("NIM            : ")
    val nim = sc.nextLine()

    if (daftarMahasiswa.any { it.nim == nim }) {
        println("Gagal: NIM $nim sudah ada!")
        return
    }

    print("Nomor Telepon  : ")
    val noTelpRaw = sc.nextLine()
    val noTelp = if (noTelpRaw.isBlank()) null else noTelpRaw

    daftarMahasiswa.add(Mahasiswa(nama, nim, noTelp))
    println("Berhasil menyimpan data.")
}

fun listMahasiswa() {
    println("\n[DAFTAR MAHASISWA]")
    if (daftarMahasiswa.isEmpty()) {
        println("Data masih kosong.")
    } else {
        println("------------------------------------------------------------")
        println(String.format("%-20s | %-15s | %-15s", "NAMA", "NIM", "NO TELEPON"))
        println("------------------------------------------------------------")
        for (mhs in daftarMahasiswa) {
            val telp = mhs.nomorTelepon ?: "-"
            println(String.format("%-20s | %-15s | %-15s", mhs.nama, mhs.nim, telp))
        }
    }
}

fun editMahasiswa(sc: Scanner) {
    println("\n[EDIT DATA]")
    print("Masukkan NIM mahasiswa yang akan diubah: ")
    val cariNim = sc.nextLine()

    val mhs = daftarMahasiswa.find { it.nim == cariNim }

    if (mhs != null) {
        println("Data ditemukan: ${mhs.nama} (${mhs.nim})")

        print("Nama Baru (kosongkan jika tetap): ")
        val namaBaru = sc.nextLine()
        if (namaBaru.isNotBlank()) mhs.nama = namaBaru

        print("NIM Baru (kosongkan jika tetap): ")
        val nimBaru = sc.nextLine()
        if (nimBaru.isNotBlank()) {
            if (daftarMahasiswa.any { it.nim == nimBaru && it != mhs }) {
                println("Peringatan: NIM baru sudah digunakan mahasiswa lain. NIM tidak diubah.")
            } else {
                mhs.nim = nimBaru
            }
        }

        print("No Telp Baru (kosongkan jika tetap): ")
        val telpBaru = sc.nextLine()
        if (telpBaru.isNotBlank()) mhs.nomorTelepon = telpBaru

        println("Data berhasil diperbarui!")
    } else {
        println("Mahasiswa dengan NIM $cariNim tidak ditemukan.")
    }
}

fun hapusMahasiswa(sc: Scanner) {
    println("\n[HAPUS DATA]")
    print("Masukkan NIM mahasiswa yang akan dihapus: ")
    val hapusNim = sc.nextLine()

    if (daftarMahasiswa.removeIf { it.nim == hapusNim }) {
        println("Data NIM $hapusNim berhasil dihapus.")
    } else {
        println("Data tidak ditemukan.")
    }
}

fun showKeyValueData() {
    println("\n[SHOW DATA]")
    println("Fungsi ini menampilkan data dari Map (infoKampus):")
    infoKampus.forEach { (key, value) ->
        println("  $key : $value")
    }
}