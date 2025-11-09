package com.steave;

/**
 * Kelas {@code Calculator} digunakan untuk melakukan operasi matematika sederhana
 * seperti penjumlahan dan perkalian.
 *
 * <p>Contoh penggunaan:
 * <pre>
 *     Calculator c = new Calculator();
 *     int hasil = c.add(5, 3);
 * </pre>
 *
 * @author Steave
 * @since 2025-11-09
 */
public class Calculator {

    /**
     * Menjumlahkan dua bilangan bulat.
     *
     * @param a bilangan pertama
     * @param b bilangan kedua
     * @return hasil penjumlahan a dan b
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Mengalikan dua bilangan bulat.
     *
     * @param a bilangan pertama
     * @param b bilangan kedua
     * @return hasil perkalian a dan b
     */
    public int multiply(int a, int b) {
        return a * b;
    }
}
