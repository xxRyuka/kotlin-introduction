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

//    val sayiListesi = listOf<Int>(
//        1,
//        12,
//        122,
//        147,
//        158,
//        4,
//        56,
//        80,
//        25,
//        31,
//        18,
//        13,
//        74,
//        127,
//        122,
//        123,
//        123,
//        49,
//        21,
//        8,
//        12,
//        4,
//        30,
//        25,
//        28
//    )
//    val rangedList = mutableListOf<Int>()
//    sayiListesi.forEach {
//        if (isInRange(it, 80, 160)) {
//            rangedList.add(it)
//        }
//    }
//
//println("   -- ")
//    rangedList.forEach {
//        if (it > 5) {
//            println("mevcut it : $it")
//        }
//    }
//
//
//    println("   -- ")
//
//    val filteredList = rangedList.map { number -> number * 2 }.distinct().sortedDescending().take(3)
//
//    filteredList.any { sayi -> isInRange(sayi, 15, 180) }
//
//
//    var allPositive: Boolean = filteredList.all {
//        it < 0
//    }
//
//    var totalSum = filteredList.sum()
//
//
//    val (criticalValues, normalValues) = filteredList.partition { number ->
//        number > 0
//    }


    val mixedValues: List<Any> = listOf(
        // Int → Double'a dönüştürülecek.
        10,

        // Double → doğrudan kullanılacak.
        24.5,

        // true → 1.0 olacak.
        true,

        // Sonuç dışı bırakılacak.
        "Kotlin",

        // Int → Double'a dönüştürülecek.
        -8,

        // false → 0.0 olacak.
        false,

        // Double → doğrudan kullanılacak.
        91.75,

        // Sonuç dışı bırakılacak.
        "Invalid value",

        // Int → Double'a dönüştürülecek.
        42,

        // Double → doğrudan kullanılacak.
        -15.25,

        // true → 1.0 olacak.
        true,

        // Sonuç dışı bırakılacak.
        "125",

        // Int → Double'a dönüştürülecek.
        0
    )


    val newList : List<Double> =mixedValues.mapNotNull { value ->
        when (value) {

            is Double -> value

            is Int -> value.toDouble()

            is Boolean -> if (value) 1.0 else 0.0


            else -> null
        }
    }
//    mixedValues.forEach { value ->
//
//        when (value) {
//
//            value as Double -> doubledList.add(value)
//
//            value as Boolean -> {
//                if (value) {
//                    doubledList.add(1.0)
//                } else doubledList.add(0.0)
//            }
//
//        }
//    }


    val measurementsBySensorId: Map<Int, Double?> = mapOf(
        // Anahtar var ve geçerli bir değer içeriyor.
        101 to 12.5,

        // Anahtar var fakat değer null.
        102 to null,

        // Anahtar var ve geçerli bir değer içeriyor.
        103 to 48.75,

        // Sıfır değer geçerli bir Double değeridir; null değildir.
        104 to 0.0,

        // Negatif değer var.
        105 to -14.5,

        // Anahtar var ve geçerli bir değer içeriyor.
        106 to 87.25,

        // Anahtar var fakat değer null.
        107 to null,

        // Anahtar var ve geçerli bir değer içeriyor.
        108 to 31.0
    )

    val sensorValues = measurementsBySensorId.values // neden hala double nullable ?

    val total = sensorValues.filterNotNull().filter { vals -> vals > 0 }.sum()


    println("map'deki null olmayan pozitif degerlerin toplamı ")

    val nullableDoubleList = listOf<Double?>(12.0, null, null, 12.4, null, 45.000, null, 87.2104, null, -50.00, -854.0)


    val average = calculateAverage(f1(nullableDoubleList))

    println("average : " + average)
}

fun f1(liste: List<Double?>): List<Double> {

// devamında pipe devam etmedi neden ?
    val newList = liste.filterNotNull()
        .filter { num -> num > 0 }

    return newList
}


fun calculateAverage(numbers: List<Double>): Double {

    if (numbers.isEmpty()) {
        return 0.0
    }

    var toplam = 0.0

    numbers.forEach { n -> toplam += n }

    return (toplam / numbers.size)
}