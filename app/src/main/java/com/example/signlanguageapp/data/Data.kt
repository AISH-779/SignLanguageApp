package com.example.signlanguageapp.data

import com.example.signlanguageapp.R

// ----------------------------------------------------
// ENGLISH ALPHABETS
// ----------------------------------------------------

data class AlphabetItem(
    val letter: String,
    val image: Int
)

val englishAlphabets = listOf(

    AlphabetItem("A", R.drawable.a),
    AlphabetItem("B", R.drawable.b),
    AlphabetItem("C", R.drawable.c),
    AlphabetItem("D", R.drawable.d),
    AlphabetItem("E", R.drawable.e),
    AlphabetItem("F", R.drawable.f),
    AlphabetItem("G", R.drawable.g),
    AlphabetItem("H", R.drawable.h),
    AlphabetItem("I", R.drawable.i),
    AlphabetItem("J", R.drawable.j),
    AlphabetItem("K", R.drawable.k),
    AlphabetItem("L", R.drawable.l),
    AlphabetItem("M", R.drawable.m),
    AlphabetItem("N", R.drawable.n),
    AlphabetItem("O", R.drawable.o),
    AlphabetItem("P", R.drawable.p),
    AlphabetItem("Q", R.drawable.q),
    AlphabetItem("R", R.drawable.r),
    AlphabetItem("S", R.drawable.s),
    AlphabetItem("T", R.drawable.t),
    AlphabetItem("U", R.drawable.u),
    AlphabetItem("V", R.drawable.v),
    AlphabetItem("W", R.drawable.w),
    AlphabetItem("X", R.drawable.x),
    AlphabetItem("Y", R.drawable.y),
    AlphabetItem("Z", R.drawable.z)

)


// ----------------------------------------------------
// ENGLISH NUMBERS
// ----------------------------------------------------

data class NumberItem(
    val number: String,
    val image: Int
)

val englishNumbers = listOf(

    NumberItem("0", R.drawable.n0),
    NumberItem("1", R.drawable.n1),
    NumberItem("2", R.drawable.n2),
    NumberItem("3", R.drawable.n3),
    NumberItem("4", R.drawable.n4),
    NumberItem("5", R.drawable.n5),
    NumberItem("6", R.drawable.n6),
    NumberItem("7", R.drawable.n7),
    NumberItem("8", R.drawable.n8),
    NumberItem("9", R.drawable.n9)

)


// ----------------------------------------------------
// KANNADA VYANJANAGALU
// ----------------------------------------------------

data class KannadaLetterItem(
    val letter: String,
    val image: Int
)

val kannadaVyanjanagalu = listOf(

    KannadaLetterItem("ಕ", R.drawable.ka),
    KannadaLetterItem("ಖ", R.drawable.kha),
    KannadaLetterItem("ಗ", R.drawable.ga),
    KannadaLetterItem("ಘ", R.drawable.gha),
    KannadaLetterItem("ಙ", R.drawable.nga),

    KannadaLetterItem("ಚ", R.drawable.cha),
    KannadaLetterItem("ಛ", R.drawable.chha),
    KannadaLetterItem("ಜ", R.drawable.ja),
    KannadaLetterItem("ಝ", R.drawable.jha),
    KannadaLetterItem("ಞ", R.drawable.nya),

    KannadaLetterItem("ಟ", R.drawable.tta),
    KannadaLetterItem("ಠ", R.drawable.ttha),
    KannadaLetterItem("ಡ", R.drawable.dda),
    KannadaLetterItem("ಢ", R.drawable.ddha),
    KannadaLetterItem("ಣ", R.drawable.nna),

    KannadaLetterItem("ತ", R.drawable.ta),
    KannadaLetterItem("ಥ", R.drawable.tha),
    KannadaLetterItem("ದ", R.drawable.da),
    KannadaLetterItem("ಧ", R.drawable.dha),
    KannadaLetterItem("ನ", R.drawable.na),

    KannadaLetterItem("ಪ", R.drawable.pa),
    KannadaLetterItem("ಫ", R.drawable.pha),
    KannadaLetterItem("ಬ", R.drawable.ba),
    KannadaLetterItem("ಭ", R.drawable.bha),
    KannadaLetterItem("ಮ", R.drawable.ma),

    KannadaLetterItem("ಯ", R.drawable.ya),
    KannadaLetterItem("ರ", R.drawable.ra),
    KannadaLetterItem("ಲ", R.drawable.la),
    KannadaLetterItem("ವ", R.drawable.va),

    KannadaLetterItem("ಶ", R.drawable.sha),
    KannadaLetterItem("ಷ", R.drawable.ssha),
    KannadaLetterItem("ಸ", R.drawable.sa),
    KannadaLetterItem("ಹ", R.drawable.ha),
    KannadaLetterItem("ಳ", R.drawable.lla)

)


// ----------------------------------------------------
// KANNADA NUMBERS
// ----------------------------------------------------

data class KannadaNumberItem(
    val number: String,
    val image: Int
)

val kannadaNumbers = listOf(

    KannadaNumberItem("೦", R.drawable.n0),
    KannadaNumberItem("೧", R.drawable.n1),
    KannadaNumberItem("೨", R.drawable.n2),
    KannadaNumberItem("೩", R.drawable.n3),
    KannadaNumberItem("೪", R.drawable.n4),
    KannadaNumberItem("೫", R.drawable.n5),
    KannadaNumberItem("೬", R.drawable.n6),
    KannadaNumberItem("೭", R.drawable.n7),
    KannadaNumberItem("೮", R.drawable.n8),
    KannadaNumberItem("೯", R.drawable.n9)

)


// ----------------------------------------------------
// VIDEO ITEMS
// ----------------------------------------------------

data class SwaraItem(
    val title: String,
    val mediaRes: Int,
    val mediaType: String
)


// ----------------------------------------------------
// SWARAGALU VIDEOS
// ----------------------------------------------------

val swaragaluItems = listOf(

    // IMAGE

    SwaraItem(
        title = "ಅ",
        mediaRes = R.drawable.a1,
        mediaType = "image"
    ),

    // VIDEOS

    SwaraItem(
        title = "ಆ",
        mediaRes = R.raw.aa,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಇ",
        mediaRes = R.raw.i,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಈ",
        mediaRes = R.raw.ee,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಉ",
        mediaRes = R.raw.u,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಊ",
        mediaRes = R.raw.oo,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಋ",
        mediaRes = R.raw.ru,
        mediaType = "video"
    ),



    SwaraItem(
        title = "ಎ",
        mediaRes = R.raw.e,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಏ",
        mediaRes = R.raw.ae,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಐ",
        mediaRes = R.raw.ai,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಒ",
        mediaRes = R.raw.o,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಓ",
        mediaRes = R.raw.oh,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಔ",
        mediaRes = R.raw.ow,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಅಂ",
        mediaRes = R.raw.am,
        mediaType = "video"
    ),

    SwaraItem(
        title = "ಅಃ",
        mediaRes = R.raw.aha,
        mediaType = "video"
    )

)


// ----------------------------------------------------
// BASIC WORD VIDEOS
// ----------------------------------------------------

// ----------------------------------------------------
// BASIC WORD GROUPS
// ----------------------------------------------------

data class WordGroup(
    val title: String
)

val basicWordGroups = listOf(

    WordGroup("Actions"),
    WordGroup("Basic"),
    WordGroup("Emergency"),
    WordGroup("Family"),
    WordGroup("Feelings"),
    WordGroup("Greetings"),
    WordGroup("Questions")

)


// ----------------------------------------------------
// WORD VIDEO ITEM
// ----------------------------------------------------

data class WordVideoItem(
    val word: String,
    val videoRes: Int
)


// ----------------------------------------------------
// ACTIONS
// ----------------------------------------------------

val actionWords = listOf(

    WordVideoItem("Drink", R.raw.drink),
    WordVideoItem("Eat", R.raw.eat),
    WordVideoItem("Fast", R.raw.fast),
    WordVideoItem("Finished", R.raw.finished),
    WordVideoItem("Go", R.raw.go),
    WordVideoItem("Jump", R.raw.jump),
    WordVideoItem("Play", R.raw.play),
    WordVideoItem("Read", R.raw.read),
    WordVideoItem("Run", R.raw.run),
    WordVideoItem("Sleep", R.raw.sleep),
    WordVideoItem("Slow", R.raw.slow),
    WordVideoItem("Small", R.raw.small),
    WordVideoItem("Stand", R.raw.stand),
    WordVideoItem("Stop", R.raw.stop),
    WordVideoItem("Talk", R.raw.talk),
    WordVideoItem("Work", R.raw.work),
    WordVideoItem("Write", R.raw.write)

)


// ----------------------------------------------------
// BASIC
// ----------------------------------------------------

val basicWords = listOf(

    WordVideoItem("Bad", R.raw.bad),
    WordVideoItem("Big", R.raw.big),
    WordVideoItem("Close", R.raw.close),
    WordVideoItem("Come", R.raw.come),
    WordVideoItem("Good", R.raw.good),
    WordVideoItem("Home", R.raw.home),
    WordVideoItem("Me", R.raw.me),
    WordVideoItem("No", R.raw.no),
    WordVideoItem("Open", R.raw.open),
    WordVideoItem("Remember", R.raw.remember),
    WordVideoItem("Yes", R.raw.yes)

)


// ----------------------------------------------------
// EMERGENCY
// ----------------------------------------------------

val emergencyWords = listOf(

    WordVideoItem("Deaf", R.raw.deaf),
    WordVideoItem("Emergency", R.raw.emergency),
    WordVideoItem("Help", R.raw.help),
    WordVideoItem("Hospital", R.raw.hospital)

)


// ----------------------------------------------------
// FAMILY
// ----------------------------------------------------

val familyWords = listOf(

    WordVideoItem("Aunt", R.raw.aunt),
    WordVideoItem("Baby", R.raw.baby),
    WordVideoItem("Brother", R.raw.brother),
    WordVideoItem("Daughter", R.raw.daughter),
    WordVideoItem("Father", R.raw.father),
    WordVideoItem("Grandfather", R.raw.grandfather),
    WordVideoItem("Grandmother", R.raw.grandmother),
    WordVideoItem("Mother", R.raw.mother),
    WordVideoItem("Son", R.raw.son),
    WordVideoItem("Uncle", R.raw.uncle)

)


// ----------------------------------------------------
// FEELINGS
// ----------------------------------------------------

val feelingWords = listOf(

    WordVideoItem("Confused", R.raw.confused),
    WordVideoItem("Dont Understand", R.raw.dontunderstand),
    WordVideoItem("Excited", R.raw.excited),
    WordVideoItem("Hungry", R.raw.hungry),
    WordVideoItem("Sad", R.raw.sad),
    WordVideoItem("Sick", R.raw.sick),
    WordVideoItem("Thirsty", R.raw.thirsty),
    WordVideoItem("Tired", R.raw.tired),
    WordVideoItem("Understand", R.raw.understand),
    WordVideoItem("Upset", R.raw.upset)

)


// ----------------------------------------------------
// GREETINGS
// ----------------------------------------------------

val greetingWords = listOf(

    WordVideoItem("Excuse Me", R.raw.excuse),
    WordVideoItem("Hello", R.raw.hello),
    WordVideoItem("Please", R.raw.please),
    WordVideoItem("Sorry", R.raw.sorry),
    WordVideoItem("Thank You", R.raw.thankyou),
    WordVideoItem("Welcome", R.raw.welcome)

)


// ----------------------------------------------------
// QUESTIONS
// ----------------------------------------------------

val questionWords = listOf(

    WordVideoItem("How", R.raw.how),
    WordVideoItem("What", R.raw.what),
    WordVideoItem("Where", R.raw.where),
    WordVideoItem("Which", R.raw.which),
    WordVideoItem("Who", R.raw.who)

)