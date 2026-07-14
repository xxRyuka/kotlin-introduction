package com.coreJava

fun calculateSum(s1: Int, s2: Int): Int {

    return s1 + s2
}


fun calculateAverage(s1: Int, s2: Int): Double {
    return (s1 + s2) / 2.0
}

fun finMax(s1: Int, s2: Int): Int {

    return if (s1 > s2) s1 else s2
}

fun finMin(s1: Int, s2: Int): Int {

    return if (s1 > s2) s2 else s1 // if expression gibi davranıyor kotlinde deger dondurebiliyor !
}


fun isInRange(s1: Int, min: Int, max: Int): Boolean {

    return s1 in min..max  // intx in range
}

fun main() {
//    val squares = Array(5) { inx ->
//        inx * inx
//    }
//
//    // index 0 1 2 3 4
//    for (index in squares.indices) {
//        println(" index :  $index")
//
//        println("squares[index] : ${squares[index]}")
//    }
//
//
//    for (sq in squares) {
//        println(sq)
//    }
//
//    val sayilar: List<Int> = listOf(10, 5, 9)
//    // listOff ile olusturulan listeler readonly yapıdadır bu nedenle ekleme cıkartma yapılamaz
//
//    val sayilar2 = listOf(1, 5, 10) // type interface
//
//
//
//    println("sati list")
//    for (sayi in sayilar) {
//        println(sayi)
//    }
//    println()
//    for (index in sayilar.indices) {
//        println(" index :  $index")
//        println("sayilar[index] : ${sayilar[index]} ")
//    }
//
//    val sayilarDynamic = mutableListOf(10, -45, 202, 36, -8)
//    sayilarDynamic.add(5)
//
//    sayilarDynamic.remove(80)
//
//    sayilarDynamic.removeAt(0)
//
//    val copyReversed = sayilar.reversed().toMutableList()
//    copyReversed.add(99)
//
//    copyReversed.getOrNull(5)
//
//
//    for (index in sayilarDynamic.indices) {
//        if (sayilarDynamic[index] < 0) {
//            sayilarDynamic.remove(sayilarDynamic[index])
//        }
//
//        if (index == 21) {
//            sayilarDynamic[index] = 44
//        }
//    }

    // s4
    //Bir sayı listesinden yalnızca belirlenen alt ve üst sınır arasında kalan değerler seçilecek.
    //Seçilen değerler belirlenen katsayıyla dönüştürülecek.
    //Dönüştürülen değerlerde tekrar eden sonuçlar kaldırılacak.
    //Sonuçlar büyükten küçüğe sıralanacak.
    //En yüksek ilk üç sonuç alınacak.
    //En az bir sonucun belirlenen kritik eşiği geçip geçmediği kontrol edilecek.
    //Bütün sonuçların pozitif olup olmadığı kontrol edilecek.
    //Sonuçların toplamı hesaplanacak.
    //Koşulu sağlayan ve sağlamayan değerler iki ayrı gruba ayrılacak.

    val sayiListesi = listOf<Int>(
        1,
        12,
        122,
        147,
        158,
        4,
        56,
        80,
        25,
        31,
        18,
        13,
        74,
        127,
        122,
        123,
        123,
        49,
        21,
        8,
        12,
        4,
        30,
        25,
        28
    )
    val rangedList = mutableListOf<Int>()
    sayiListesi.forEach {
        if (isInRange(it, 80, 160)) {
            rangedList.add(it)
        }
    }

println("   -- ")
    rangedList.forEach {
        if (it > 5) {
            println("mevcut it : $it")
        }
    }


    println("   -- ")

    val filteredList = rangedList.map { number -> number * 2 }.distinct().sortedDescending().take(3)

    filteredList.any { sayi -> isInRange(sayi, 15, 180) }


    var allPositive: Boolean = filteredList.all {
        it < 0
    }

    var totalSum = filteredList.sum()


    val (criticalValues, normalValues) = filteredList.partition { number ->
        number > 0
    }
}