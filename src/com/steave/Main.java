package com.steave;

/**
 * Kelas utama untuk menjalankan program kalkulator sederhana.
 *
 * @author Steave
 * @since 2025-11-09
 */
public class Main {

    /**
     * Metode utama program.
     * Menjalankan contoh penggunaan kelas {@link Calculator}.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Hasil 5 + 3 = " + c.add(5, 3));
        System.out.println("Hasil 4 x 2 = " + c.multiply(4, 2));
    }
}
