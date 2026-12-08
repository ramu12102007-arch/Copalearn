package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter4Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "Which hotkey is universally pressed during POST on most motherboards to enter the BIOS/UEFI Setup?",
                hi = "अधिकांश मदरबोर्ड पर BIOS/UEFI सेटअप में प्रवेश करने के लिए POST के दौरान कौन सी हॉटकी दबाई जाती है?",
                gu = "મોટાભાગના મધરબોર્ડ પર BIOS/UEFI સેટઅપમાં જવા માટે POST દરમિયાન કઈ કી દબાવવી જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Del or F2", "Del या F2", "Del અથવા F2"),
                LocalizedText("Ctrl + Alt + Del", "Ctrl + Alt + Del", "Ctrl + Alt + Del"),
                LocalizedText("Spacebar", "स्पेसबार", "સ્પેસબાર"),
                LocalizedText("Win + X", "Win + X", "Win + X")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The 'Del' (Delete) and 'F2' keys are the primary hardware keys used to enter motherboard BIOS/UEFI setup.",
                hi = "'Del' और 'F2' कुंजियाँ मदरबोर्ड BIOS/UEFI सेटअप में प्रवेश करने के लिए मुख्य हार्डवेयर कुंजियाँ हैं।",
                gu = "'Del' અને 'F2' કીઝ મધરબોર્ડ BIOS સેટઅપમાં પ્રવેશવા માટે વપરાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 2,
            question = LocalizedText(
                en = "Which type of installation should be selected in Windows Setup to perform a clean operating system installation?",
                hi = "स्वच्छ ऑपरेटिंग सिस्टम संस्थापन (Clean Install) के लिए विंडोज़ सेटअप में किस प्रकार का संस्थापन चुना जाना चाहिए?",
                gu = "ક્લીન વિન્ડોઝ ઇન્સ્ટોલેશન કરવા માટે સેટઅપમાં કયો વિકલ્પ પસંદ કરવો જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Upgrade: Install Windows and keep files", "अपग्रेड: फ़ाइलें सुरक्षित रखें", "Upgrade: ફાઇલો સાચવી રાખો"),
                LocalizedText("Custom: Install Windows only (advanced)", "कस्टम: केवल विंडोज़ स्थापित करें (Custom: Install Windows only)", "Custom: Install Windows only (advanced)"),
                LocalizedText("Fast Setup Wizard", "त्वरित सेटअप विज़ार्ड", "ઝડપી સેટઅપ વિઝાર્ડ"),
                LocalizedText("Repair Disc Creator", "मरम्मत डिस्क निर्माता", "રિપેર ડિસ્ક ક્રિએટર")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "'Custom: Install Windows only (advanced)' enables partition formatting and fresh clean deployment.",
                hi = "'Custom: Install Windows only (advanced)' स्वच्छ संस्थापन और विभाजन प्रबंधन को सक्षम बनाता है।",
                gu = "'Custom: Install Windows only' નવું ફ્રેશ ઇન્સ્ટોલેશન અને પાર્ટીશનિંગ કરવાની સુવિધા આપે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 3,
            question = LocalizedText(
                en = "What is the run command to directly open the Windows Disk Management console?",
                hi = "विंडोज़ डिस्क प्रबंधन कंसोल को सीधे खोलने का रन कमांड क्या है?",
                gu = "વિન્ડોઝ ડિસ્ક મેનેજમેન્ટ સીધું ખોલવા માટે કયો રન કમાન્ડ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("diskmgmt.msc", "diskmgmt.msc", "diskmgmt.msc"),
                LocalizedText("compmgmt.msc", "compmgmt.msc", "compmgmt.msc"),
                LocalizedText("calc.exe", "calc.exe", "calc.exe"),
                LocalizedText("services.msc", "services.msc", "services.msc")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "diskmgmt.msc directly opens the graphical Disk Management console in all modern Windows versions.",
                hi = "diskmgmt.msc सभी आधुनिक विंडोज़ संस्करणों में डिस्क प्रबंधन कंसोल सीधे खोलता है।",
                gu = "diskmgmt.msc સીધું ડિસ્ક મેનેજમેન્ટ ખોલે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 3,
            question = LocalizedText(
                en = "What is the maximum single partition disk capacity supported by the legacy MBR partition style?",
                hi = "पुराने MBR विभाजन शैली द्वारा समर्थित अधिकतम एकल डिस्क क्षमता क्या है?",
                gu = "જૂની MBR પાર્ટીશન સિસ્ટમ વધુમાં વધુ કેટલી સાઇઝની હાર્ડ ડ્રાઇવ સપોર્ટ કરે છે?"
            ),
            options = listOf(
                LocalizedText("500 GB", "500 GB", "500 GB"),
                LocalizedText("2 Terabytes (2 TB)", "2 टेराबाइट (2 TB)", "2 ટેરાબાઇટ (2 TB)"),
                LocalizedText("16 Terabytes", "16 टेराबाइट", "16 ટેરાબાઇટ"),
                LocalizedText("100 Megabytes", "100 मेगाबाइट", "100 મેગાબાઇટ")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "MBR uses 32-bit sector addressing, limiting total usable disk capacity to 2 Terabytes (2.2 TB).",
                hi = "MBR 32-बिट सेक्टर एड्रेसिंग का उपयोग करता है, जिससे कुल डिस्क क्षमता 2 TB तक सीमित हो जाती है।",
                gu = "MBR પાર્ટીશન સ્કીમ મહત્તમ 2 TB સુધીની ડ્રાઇવ સપોર્ટ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 5,
            topicId = 4,
            question = LocalizedText(
                en = "Which keyboard shortcut opens an administrative Command Prompt at any screen during Windows Setup?",
                hi = "विंडोज़ सेटअप के दौरान किसी भी स्क्रीन पर प्रशासनिक कमांड प्रॉम्प्ट खोलने के लिए कौन सा शॉर्टकट है?",
                gu = "વિન્ડોઝ સેટઅપ ચાલુ હોય ત્યારે ગમે તે સ્ક્રીન પર કમાન્ડ પ્રોમ્પ્ટ ખોલવાનો શોર્ટકટ કયો છે?"
            ),
            options = listOf(
                LocalizedText("Shift + F10", "Shift + F10", "Shift + F10"),
                LocalizedText("Ctrl + Alt + Del", "Ctrl + Alt + Del", "Ctrl + Alt + Del"),
                LocalizedText("Alt + F4", "Alt + F4", "Alt + F4"),
                LocalizedText("Win + R", "Win + R", "Win + R")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Shift + F10 summons Command Prompt directly during Windows Setup for running diskpart or diagnosing hardware.",
                hi = "Shift + F10 डिस्कपार्ट चलाने या निदान करने के लिए विंडोज़ सेटअप के दौरान कमांड प्रॉम्प्ट खोलता है।",
                gu = "Shift + F10 સેટઅપ દરમિયાન diskpart ચલાવવા માટે સીધું કમાન્ડ પ્રોમ્પ્ટ ખોલે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 5,
            question = LocalizedText(
                en = "What is the default file directory location where 64-bit applications install in Windows 64-bit?",
                hi = "64-बिट विंडोज़ में 64-बिट अनुप्रयोगों के स्थापित होने का डिफ़ॉल्ट फ़ोल्डर कौन सा है?",
                gu = "64-બીટ વિન્ડોઝમાં 64-બીટ પ્રોગ્રામ્સ કયા ફોલ્ડરમાં ઇન્સ્ટોલ થાય છે?"
            ),
            options = listOf(
                LocalizedText("C:\\Program Files", "C:\\Program Files", "C:\\Program Files"),
                LocalizedText("C:\\Program Files (x86)", "C:\\Program Files (x86)", "C:\\Program Files (x86)"),
                LocalizedText("C:\\Windows\\System32", "C:\\Windows\\System32", "C:\\Windows\\System32"),
                LocalizedText("C:\\Users\\Temp", "C:\\Users\\Temp", "C:\\Users\\Temp")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Native 64-bit applications install into 'C:\\Program Files', while 32-bit apps use 'Program Files (x86)'.",
                hi = "नेटिव 64-बिट ऐप 'C:\\Program Files' में और 32-बिट ऐप 'Program Files (x86)' में स्थापित होते हैं।",
                gu = "64-બીટ એપ્સ 'C:\\Program Files' માં જાય છે, જ્યારે 32-બીટ એપ્સ 'Program Files (x86)' માં જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 7,
            topicId = 6,
            question = LocalizedText(
                en = "Which Wi-Fi frequency band provides faster speeds and less interference over shorter distances?",
                hi = "कम दूरी पर कौन सा वाई-फाई फ्रीक्वेंसी बैंड तेज़ गति और कम व्यवधान प्रदान करता है?",
                gu = "ઓછા અંતરમાં કયો વાઇ-ફાઇ બેન્ડ વધુ સ્પીડ અને ઓછો અડચણ આપે છે?"
            ),
            options = listOf(
                LocalizedText("5 GHz band", "5 GHz बैंड", "5 GHz બેન્ડ"),
                LocalizedText("2.4 GHz band", "2.4 GHz बैंड", "2.4 GHz બેન્ડ"),
                LocalizedText("900 MHz band", "900 MHz बैंड", "900 MHz બેન્ડ"),
                LocalizedText("AM Radio band", "AM रेडियो बैंड", "AM રેડિયો બેન્ડ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The 5 GHz frequency band has more non-overlapping channels and higher bandwidth than 2.4 GHz.",
                hi = "5 GHz बैंड में 2.4 GHz की तुलना में अधिक चैनल और उच्च बैंडविड्थ होती है।",
                gu = "5 GHz ફ્રીક્વન્સી બેન્ડ વધુ ચેનલ્સ અને ઝડપી ડેટા સ્પીડ આપે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 6,
            question = LocalizedText(
                en = "Which keyboard shortcut opens the Quick Settings panel to toggle Wi-Fi and Bluetooth?",
                hi = "वाई-फाई और ब्लूटूथ को टॉगल करने के लिए कौन सा शॉर्टकट क्विक सेटिंग्स पैनल खोलता है?",
                gu = "વાઇ-ફાઇ અને બ્લૂટૂથ ચાલુ/બંધ કરવા માટેનું ક્વિક સેટિંગ્સ પેનલ કયા શોર્ટકટથી ખુલે છે?"
            ),
            options = listOf(
                LocalizedText("Win + A", "Win + A", "Win + A"),
                LocalizedText("Win + D", "Win + D", "Win + D"),
                LocalizedText("Win + L", "Win + L", "Win + L"),
                LocalizedText("Win + E", "Win + E", "Win + E")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Win + A brings up the Quick Settings flyout containing network, volume, and Bluetooth toggles.",
                hi = "Win + A त्वरित सेटिंग्स पैनल खोलता है जिसमें नेटवर्क और ब्लूटूथ टॉगल होते हैं।",
                gu = "Win + A દબાવવાથી ક્વિક સેટિંગ્સ પેનલ ખુલે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 9,
            topicId = 7,
            question = LocalizedText(
                en = "What does a yellow warning exclamation mark next to a component in Device Manager indicate?",
                hi = "डिवाइस मैनेजर में किसी घटक के आगे पीला विस्मयादिबोधक चिह्न क्या इंगित करता है?",
                gu = "ડિવાઇસ મેનેજરમાં પીળું એક્સક્લેમેશન ચિહ્ન શું દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("Missing, incorrect, or corrupted device driver", "गायब, गलत या दूषित डिवाइस ड्राइवर", "ડ્રાઇવર મિસિંગ છે અથવા ખામીયુક્ત છે"),
                LocalizedText("Hardware is working at 100% optimum speed", "हार्डवेयर 100% गति से काम कर रहा है", "હાર્ડવેર ૧૦૦% બરાબર ચાલે છે"),
                LocalizedText("The power cable is unplugged from the wall", "पावर केबल दीवार से निकली हुई है", "પાવર કેબલ છૂટી છે"),
                LocalizedText("The monitor requires cleaning", "मॉनिटर की सफाई की आवश्यकता है", "મોનિટર સાફ કરવું પડશે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "A yellow triangle indicates Windows cannot load a working driver or there is a hardware resource conflict.",
                hi = "पीला त्रिकोण इंगित करता है कि विंडोज़ एक कार्यशील ड्राइवर लोड नहीं कर सकता या ड्राइवर गायब है।",
                gu = "પીળું ચિહ્ન દર્શાવે છે કે આ સાધનનો ડ્રાઇવર ઇન્સ્ટોલ કરેલો નથી અથવા મેળ ખાતો નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 8,
            question = LocalizedText(
                en = "Which partition scheme should be selected in Rufus when creating a bootable USB for modern UEFI systems?",
                hi = "आधुनिक UEFI सिस्टम के लिए बूट करने योग्य USB बनाते समय Rufus में कौन सी विभाजन योजना चुनी जानी चाहिए?",
                gu = "આધુનિક UEFI કમ્પ્યુટર્સ માટે બૂટેબલ USB બનાવતી વખતે Rufus માં કઈ સ્કીમ પસંદ કરવી જોઈએ?"
            ),
            options = listOf(
                LocalizedText("GPT", "GPT (GUID Partition Table)", "GPT"),
                LocalizedText("MBR", "MBR (Master Boot Record)", "MBR"),
                LocalizedText("FAT16", "FAT16", "FAT16"),
                LocalizedText("EXT4", "EXT4", "EXT4")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "GPT is required by UEFI firmware for modern operating systems including Windows 11.",
                hi = "विंडोज़ 11 सहित आधुनिक ओएस के लिए UEFI फ़र्मवेयर को GPT की आवश्यकता होती है।",
                gu = "આધુનિક UEFI સિસ્ટમ માટે GPT સ્કીમ ફરજિયાત છે."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 8,
            question = LocalizedText(
                en = "What is the main file extension for optical disc image files used to distribute operating systems?",
                hi = "ऑपरेटिंग सिस्टम वितरित करने के लिए उपयोग की जाने वाली ऑप्टिकल डिस्क छवि फ़ाइलों का मुख्य एक्सटेंशन क्या है?",
                gu = "ઓપરેટિંગ સિસ્ટમ ડિસ્ટ્રિબ્યુશન માટે વપરાતી ડિસ્ક ઇમેજ ફાઇલનું એક્સટેન્શન શું હોય છે?"
            ),
            options = listOf(
                LocalizedText(".iso", ".iso", ".iso"),
                LocalizedText(".txt", ".txt", ".txt"),
                LocalizedText(".docx", ".docx", ".docx"),
                LocalizedText(".mp3", ".mp3", ".mp3")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = ".iso is the standard archive format representing an entire optical disc sector image.",
                hi = ".iso मानक संग्रह प्रारूप है जो पूरी डिस्क छवि का प्रतिनिधित्व करता है।",
                gu = ".iso એ આખી ઓપરેટિંગ સિસ્ટમ ડિસ્કની ઇમેજ ફાઇલ છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 1,
            question = LocalizedText(
                en = "Which component maintains the real-time clock and BIOS memory when the PC is disconnected from AC power?",
                hi = "जब पीसी एसी बिजली से अलग होता है, तो कौन सा घटक रीयल-टाइम घड़ी और BIOS मेमोरी बनाए रखता है?",
                gu = "જ્યારે કમ્પ્યુટર પાવર સપ્લાયથી અલગ હોય ત્યારે ડેટ અને ટાઇમ સાચવવાનું કામ કોણ કરે છે?"
            ),
            options = listOf(
                LocalizedText("CR2032 3V Lithium CMOS coin battery", "CR2032 3V लिथियम CMOS सिक्का बैटरी", "CR2032 3V લીથિયમ CMOS બેટરી"),
                LocalizedText("Heat sink fan", "हीट सिंक पंखा", "હીટ સિંક પંખો"),
                LocalizedText("SMPS 24-pin cable", "एसएमपीएस 24-पिन केबल", "SMPS 24-પીન કેબલ"),
                LocalizedText("Monitor power switch", "मॉनिटर पावर स्विच", "મોનિટર સ્વીચ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The CR2032 3V lithium coin cell provides standby power to keep the RTC clock running and BIOS parameters preserved.",
                hi = "CR2032 3V लिथियम बैटरी घड़ी चालू रखने और BIOS सेटिंग्स को सुरक्षित रखने के लिए बैकअप पावर देती है।",
                gu = "CR2032 3V સિક્કા જેવી બેટરી કમ્પ્યુટર બંધ હોય ત્યારે ઘડિયાળ અને સેટિંગ્સ ચાલુ રાખે છે."
            )
        )
    )

    fun getRandomQuiz(): List<PracticalQuizQuestion> =
        questionBank.shuffled().take(QUIZ_QUESTION_COUNT).withBalancedOptionDistribution()

    fun getRandomQuizSession(): List<PracticalQuizQuestion> = getRandomQuiz()
}
