package com.example.signlanguageapp.data

object Strings {

    fun title(language: Language) =
        if (language == Language.ENGLISH) "Namaskara 👋"
        else "ನಮಸ್ಕಾರ 👋"

    fun subtitle(language: Language) =
        if (language == Language.ENGLISH) "Let's learn Kannada Sign Language"
        else "ಕನ್ನಡ ಸಂಜ್ಞಾ ಭಾಷೆಯನ್ನು ಕಲಿಯೋಣ"

    fun alphabets(language: Language) =
        if (language == Language.ENGLISH) "Alphabets"
        else "ಅಕ್ಷರಗಳು"

    fun numbers(language: Language) =
        if (language == Language.ENGLISH) "Numbers"
        else "ಸಂಖ್ಯೆಗಳು"

    fun startLesson(language: Language) =
        if (language == Language.ENGLISH) "Start Lesson"
        else "ಪಾಠ ಪ್ರಾರಂಭಿಸಿ"
}