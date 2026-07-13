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
    val squares = Array(5) { inx ->
        inx * inx
    }

    // index 0 1 2 3 4
    for (index in squares.indices) {
        println(" index :  $index")

        println("squares[index] : ${squares[index]}")
    }


    for (sq in squares) {
        println(sq)
    }

    val sayilar: List<Int> = listOf(10, 5, 9)
    // listOff ile olusturulan listeler readonly yapıdadır bu nedenle ekleme cıkartma yapılamaz

    val sayilar2 = listOf(1, 5, 10) // type interface



    println("sati list")
    for (sayi in sayilar) {
        println(sayi)
    }
    println()
    for (index in sayilar.indices) {
        println(" index :  $index")
        println("sayilar[index] : ${sayilar[index]} ")
    }

    val sayilarDynamic = mutableListOf(10,-45,202,36,-8)
    sayilarDynamic.add(5)

    sayilarDynamic.remove(80)

    sayilarDynamic.removeAt(0)

    val copyReversed = sayilar.reversed().toMutableList()
    copyReversed.add(99)

    copyReversed.getOrNull(5)


    for (index in sayilarDynamic.indices){
        if (sayilarDynamic[index]<0){
            sayilarDynamic.remove(index)
        }

        if (index==21){
            sayilarDynamic[index] = 44
        }
    }



}