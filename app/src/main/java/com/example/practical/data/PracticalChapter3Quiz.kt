package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter3Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "Which keyboard shortcut displays the Windows Task View and allows virtual desktop management?",
                hi = "कौन सा कीबोर्ड शॉर्टकट विंडोज़ टास्क व्यू प्रदर्शित करता है और वर्चुअल डेस्कटॉप प्रबंधन की अनुमति देता है?",
                gu = "કયો કીબોર્ડ શોર્ટકટ વિન્ડોઝ ટાસ્ક વ્યૂ બતાવે છે અને વર્ચ્યુઅલ ડેસ્કટોપ મેનેજ કરવાની સુવિધા આપે છે?"
            ),
            options = listOf(
                LocalizedText("Win + Tab", "Win + Tab", "Win + Tab"),
                LocalizedText("Alt + F4", "Alt + F4", "Alt + F4"),
                LocalizedText("Ctrl + Shift + N", "Ctrl + Shift + N", "Ctrl + Shift + N"),
                LocalizedText("Win + P", "Win + P", "Win + P")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Win + Tab opens Task View, showing all open program thumbnails and virtual desktop controls.",
                hi = "Win + Tab टास्क व्यू खोलता है, जो सभी खुले प्रोग्राम थंबनेल और वर्चुअल डेस्कटॉप नियंत्रण दिखाता है।",
                gu = "Win + Tab ટાસ્ક વ્યૂ ખોલે છે જે તમામ ચાલુ પ્રોગ્રામ્સ અને વર્ચ્યુઅલ ડેસ્કટોપ્સ દર્શાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 2,
            question = LocalizedText(
                en = "Which action should always be taken before physically disconnecting a USB flash drive from a PC?",
                hi = "पीसी से USB फ्लैश ड्राइव को भौतिक रूप से अलग करने से पहले कौन सी क्रिया की जानी चाहिए?",
                gu = "પીસીમાંથી USB પેન ડ્રાઇવ કાઢતા પહેલા કઈ ક્રિયા હંમેશા કરવી જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Delete all files on desktop", "डेस्कटॉप पर सभी फ़ाइलें हटाएँ", "ડેસ્કટોપ પરની ફાઇલો કાઢી નાખો"),
                LocalizedText("Click 'Safely Remove Hardware and Eject Media'", "'Safely Remove Hardware and Eject Media' पर क्लिक करें", "'Safely Remove Hardware and Eject Media' પર ક્લિક કરો"),
                LocalizedText("Turn off the computer screen", "कंप्यूटर स्क्रीन बंद करें", "કમ્પ્યુટર સ્ક્રીન બંધ કરો"),
                LocalizedText("Press Ctrl + Alt + Delete twice", "दो बार Ctrl + Alt + Delete दबाएँ", "બે વાર Ctrl + Alt + Delete દબાવો")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Ejecting flushes cached write operations to the NAND flash chips, preventing file corruption.",
                hi = "इजेक्ट करने से कैश डेटा सुरक्षित रूप से फ्लैश चिप में लिखा जाता है और डेटा करप्शन रुकता है।",
                gu = "ઇજેક્ટ કરવાથી કેશ ડેટા સુરક્ષિત રીતે સ્ટોર થાય છે અને પેન ડ્રાઇવ બગડતી અટકે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 2,
            question = LocalizedText(
                en = "What is the key combination to permanently delete a file without sending it to the Recycle Bin?",
                hi = "फ़ाइल को रीसायकल बिन में भेजे बिना स्थायी रूप से हटाने के लिए कौन सा संयोजन है?",
                gu = "ફાઇલને રિસાઇકલ બિનમાં મોકલ્યા વગર કાયમી કાઢી નાખવા માટે કયું શોર્ટકટ છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Delete", "Ctrl + Delete", "Ctrl + Delete"),
                LocalizedText("Alt + Delete", "Alt + Delete", "Alt + Delete"),
                LocalizedText("Shift + Delete", "Shift + Delete", "Shift + Delete"),
                LocalizedText("Win + Delete", "Win + Delete", "Win + Delete")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "Shift + Delete permanently deletes a selected file immediately bypassing the Recycle Bin.",
                hi = "Shift + Delete चयनित फ़ाइल को रीसायकल बिन को बायपास करते हुए तुरंत स्थायी रूप से हटा देता है।",
                gu = "Shift + Delete સિલેક્ટ કરેલી ફાઇલને રિસાઇકલ બિનમાં મોકલ્યા વગર સીધી કાયમી ડિલીટ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 3,
            question = LocalizedText(
                en = "Where in Windows Settings can you toggle between Light Mode and Dark Mode?",
                hi = "विंडोज़ सेटिंग्स में आप लाइट मोड और डार्क मोड के बीच कहाँ टॉगल कर सकते हैं?",
                gu = "વિન્ડોઝ સેટિંગ્સમાં લાઇટ મોડ અને ડાર્ક મોડ ક્યાંથી બદલી શકાય છે?"
            ),
            options = listOf(
                LocalizedText("Settings > Personalization > Colors", "सेटिंग्स > निजीकरण > रंग (Settings > Personalization > Colors)", "Settings > Personalization > Colors"),
                LocalizedText("Settings > Network & Internet", "सेटिंग्स > नेटवर्क और इंटरनेट", "Settings > Network & Internet"),
                LocalizedText("Settings > Time & Language > Region", "सेटिंग्स > समय और भाषा", "Settings > Time & Language"),
                LocalizedText("Settings > Windows Update", "सेटिंग्स > विंडोज़ अपडेट", "Settings > Windows Update")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Windows Personalization under 'Colors' allows users to choose Light, Dark, or Custom mode.",
                hi = "रंग (Colors) के तहत विंडोज़ निजीकरण उपयोगकर्ताओं को लाइट, डार्क या कस्टम मोड चुनने की अनुमति देता है।",
                gu = "Personalization > Colors માંથી લાઇટ, ડાર્ક અથવા કસ્ટમ મોડ પસંદ કરી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 5,
            topicId = 4,
            question = LocalizedText(
                en = "What is the main security advantage of a Standard User account compared to an Administrator account?",
                hi = "व्यवस्थापक खाते की तुलना में मानक उपयोगकर्ता खाते का मुख्य सुरक्षा लाभ क्या है?",
                gu = "એડમિનિસ્ટ્રેટર એકાઉન્ટની સરખામણીમાં સ્ટાન્ડર્ડ યુઝર એકાઉન્ટનો મુખ્ય સુરક્ષા લાભ શું છે?"
            ),
            options = listOf(
                LocalizedText("It shuts down the computer 50% faster", "यह कंप्यूटर को 50% तेजी से बंद करता है", "તે કમ્પ્યુટર ઝડપથી બંધ કરે છે"),
                LocalizedText("It prevents unauthorized software installs and protects core system files", "यह अनधिकृत सॉफ़्टवेयर स्थापना रोकता है और सिस्टम फ़ाइलों की रक्षा करता है", "તે અનધિકૃત સોફ્ટવેર ઇન્સ્ટોલેશન અટકાવે છે અને સિસ્ટમ ફાઇલોનું રક્ષણ કરે છે"),
                LocalizedText("It enables free unlimited internet connection", "यह मुफ्त असीमित इंटरनेट सक्षम करता है", "તે અનલિમિટેડ ફ્રી ઇન્ટરનેટ આપે છે"),
                LocalizedText("It automatically formats external pen drives", "यह बाहरी पेन ड्राइव को स्वचालित रूप से प्रारूपित करता है", "તે પેન ડ્રાઇવ આપમેળે ફોર્મેટ કરે છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Standard user accounts lack rights to modify OS files or install kernel drivers, confining malware infections.",
                hi = "मानक उपयोगकर्ता खातों में ओएस फ़ाइलों को बदलने या कर्नेल ड्राइवर स्थापित करने के अधिकार नहीं होते हैं।",
                gu = "સ્ટાન્ડર્ડ એકાઉન્ટ સિસ્ટમ ફાઇલો બદલી શકતા નથી જેથી વાયરસ કે માલવેર સમગ્ર કમ્પ્યુટરમાં ફેલાતો નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 5,
            question = LocalizedText(
                en = "What run command directly opens the Device Manager management console in Windows?",
                hi = "विंडोज़ में कौन सा रन कमांड डिवाइस मैनेजर प्रबंधन कंसोल को सीधे खोलता है?",
                gu = "વિન્ડોઝમાં સીધું ડિવાઇસ મેનેજર ખોલવા માટે કયો રન કમાન્ડ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("devmgmt.msc", "devmgmt.msc", "devmgmt.msc"),
                LocalizedText("taskmgr.exe", "taskmgr.exe", "taskmgr.exe"),
                LocalizedText("notepad.exe", "notepad.exe", "notepad.exe"),
                LocalizedText("regedit.exe", "regedit.exe", "regedit.exe")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "devmgmt.msc directly launches the Device Manager MMC snap-in.",
                hi = "devmgmt.msc सीधे डिवाइस मैनेजर कंसोल लॉन्च करता है।",
                gu = "devmgmt.msc સીધું ડિવાઇસ મેનેજર કન્સોલ ખોલે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 7,
            topicId = 6,
            question = LocalizedText(
                en = "Which keys represent the left-hand home row on a standard QWERTY computer keyboard?",
                hi = "मानक QWERTY कीबोर्ड पर बाएं हाथ की होम रो कुंजियाँ कौन सी हैं?",
                gu = "સ્ટાન્ડર્ડ QWERTY કીબોર્ડ પર ડાબા હાથની હોમ રો કી કઈ છે?"
            ),
            options = listOf(
                LocalizedText("A, S, D, F", "A, S, D, F", "A, S, D, F"),
                LocalizedText("Q, W, E, R", "Q, W, E, R", "Q, W, E, R"),
                LocalizedText("Z, X, C, V", "Z, X, C, V", "Z, X, C, V"),
                LocalizedText("J, K, L, ;", "J, K, L, ;", "J, K, L, ;")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Left-hand fingers rest on A (pinky), S (ring), D (middle), and F (index with tactile bump).",
                hi = "बाएं हाथ की उंगलियां A, S, D और F (उभार वाली तर्जनी) पर टिकी होती हैं।",
                gu = "ડાબા હાથની આંગળીઓ અનુક્રમે A, S, D અને F પર રહે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 6,
            question = LocalizedText(
                en = "Which key combination toggles installed input languages (e.g. English, Hindi, Gujarati)?",
                hi = "कौन सा कुंजी संयोजन स्थापित इनपुट भाषाओं (जैसे अंग्रेजी, हिंदी, गुजराती) के बीच स्विच करता है?",
                gu = "કયો કીબોર્ડ શોર્ટકટ ટાઇપિંગ ભાષા (જેમ કે અંગ્રેજી, હિન્દી, ગુજરાતી) બદલે છે?"
            ),
            options = listOf(
                LocalizedText("Win + Spacebar (or Alt + Shift)", "Win + Spacebar (या Alt + Shift)", "Win + Spacebar (અથવા Alt + Shift)"),
                LocalizedText("Ctrl + Alt + Del", "Ctrl + Alt + Del", "Ctrl + Alt + Del"),
                LocalizedText("Ctrl + P", "Ctrl + P", "Ctrl + P"),
                LocalizedText("Win + L", "Win + L", "Win + L")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Win + Spacebar opens the language switcher bar to instantly toggle active keyboard layouts.",
                hi = "Win + Spacebar तुरंत सक्रिय कीबोर्ड लेआउट बदलने के लिए भाषा स्विचर खोलता है।",
                gu = "Win + Spacebar સક્રિય કીબોર્ડ લેઆઉટ વચ્ચે ઝડપથી સ્વિચ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 9,
            topicId = 7,
            question = LocalizedText(
                en = "Which shortcut key directly opens the Windows Task Manager without passing through the security menu?",
                hi = "कौन सी शॉर्टकट कुंजी सुरक्षा मेनू से गुजरे बिना सीधे विंडोज़ टास्क मैनेजर खोलती है?",
                gu = "સિક્યોરિટી મેનૂ વગર સીધું વિન્ડોઝ ટાસ્ક મેનેજર ખોલવા માટે કઈ કી દબાવવી જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Shift + Esc", "Ctrl + Shift + Esc", "Ctrl + Shift + Esc"),
                LocalizedText("Ctrl + C", "Ctrl + C", "Ctrl + C"),
                LocalizedText("Alt + F4", "Alt + F4", "Alt + F4"),
                LocalizedText("Win + E", "Win + E", "Win + E")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Shift + Esc directly opens Task Manager immediately.",
                hi = "Ctrl + Shift + Esc तुरंत सीधे टास्क मैनेजर खोलता है।",
                gu = "Ctrl + Shift + Esc સીધું ટાસ્ક મેનેજર ઓપન કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 8,
            question = LocalizedText(
                en = "What is the recommended scan resolution (DPI) for standard office and educational text documents?",
                hi = "मानक कार्यालय और शैक्षिक पाठ दस्तावेजों के लिए अनुशंसित स्कैन रिज़ॉल्यूशन (DPI) क्या है?",
                gu = "ઓફિસ અને શૈક્ષણિક લખાણ દસ્તાવેજો સ્કેન કરવા માટે ભલામણ કરેલ DPI કેટલી છે?"
            ),
            options = listOf(
                LocalizedText("50 DPI", "50 DPI", "50 DPI"),
                LocalizedText("300 DPI", "300 DPI", "300 DPI"),
                LocalizedText("2400 DPI", "2400 DPI", "2400 DPI"),
                LocalizedText("10 DPI", "10 DPI", "10 DPI")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "300 DPI delivers optimal clarity for text documents and OCR without creating excessively large file sizes.",
                hi = "300 DPI अत्यधिक बड़े फ़ाइल आकार के बिना पाठ दस्तावेजों के लिए सर्वोत्तम स्पष्टता प्रदान करता है।",
                gu = "300 DPI ટેક્સ્ટ દસ્તાવેજો માટે ઉત્તમ સ્પષ્ટતા અને યોગ્ય ફાઇલ સાઇઝ આપે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 9,
            question = LocalizedText(
                en = "Which shortcut triggers the modern Windows Snipping Tool screen capture overlay?",
                hi = "कौन सा शॉर्टकट आधुनिक विंडोज़ स्निपिंग टूल स्क्रीन कैप्चर ओवरले को ट्रिगर करता है?",
                gu = "આધુનિક વિન્ડોઝ સ્નિપિંગ ટૂલ સ્ક્રીનશોટ ઓવરલે ખોલવા માટે કયો શોર્ટકટ છે?"
            ),
            options = listOf(
                LocalizedText("Win + Shift + S", "Win + Shift + S", "Win + Shift + S"),
                LocalizedText("Ctrl + Shift + Esc", "Ctrl + Shift + Esc", "Ctrl + Shift + Esc"),
                LocalizedText("Alt + Tab", "Alt + Tab", "Alt + Tab"),
                LocalizedText("Win + R", "Win + R", "Win + R")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Win + Shift + S freezes the screen and presents rectangular, freeform, window, and full snip options.",
                hi = "Win + Shift + S स्क्रीन को फ़्रीज़ करता है और आयताकार, फ़्रीफ़ॉर्म या पूर्ण स्निप विकल्प देता है।",
                gu = "Win + Shift + S સ્ક્રીનશોટ લેવા માટેનું મુખ્ય વિન્ડોઝ શોર્ટકટ છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 7,
            question = LocalizedText(
                en = "Which Windows shortcut locks the workstation immediately when stepping away from the desk?",
                hi = "डेस्क से दूर जाते समय कौन सा विंडोज़ शॉर्टकट वर्कस्टेशन को तुरंत लॉक कर देता है?",
                gu = "જ્યારે સીટ પરથી દૂર જવું હોય ત્યારે કમ્પ્યુટર તરત લોક કરવા માટે કયું શોર્ટકટ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Win + L", "Win + L", "Win + L"),
                LocalizedText("Win + E", "Win + E", "Win + E"),
                LocalizedText("Win + D", "Win + D", "Win + D"),
                LocalizedText("Win + I", "Win + I", "Win + I")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Win + L instantly locks the Windows workstation, securing open user data.",
                hi = "Win + L विंडोज़ वर्कस्टेशन को तुरंत लॉक करता है, जिससे खुला उपयोगकर्ता डेटा सुरक्षित रहता है।",
                gu = "Win + L સીધું કમ્પ્યુટર લોક કરી ડેટા સુરક્ષિત રાખે છે."
            )
        )
    )

    fun getRandomQuiz(): List<PracticalQuizQuestion> =
        questionBank.shuffled().take(QUIZ_QUESTION_COUNT).withBalancedOptionDistribution()

    fun getRandomQuizSession(): List<PracticalQuizQuestion> = getRandomQuiz()
}
