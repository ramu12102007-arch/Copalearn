package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter5Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "What type of DOS command is 'DIR'?",
                hi = "'DIR' किस प्रकार का डॉस कमांड है?",
                gu = "'DIR' કયા પ્રકારનો ડોસ કમાન્ડ છે?"
            ),
            options = listOf(
                LocalizedText("Internal command resident in cmd.exe", "cmd.exe में अंतर्निहित आंतरिक कमांड", "cmd.exe માં રહેલો ઇન્ટરનલ કમાન્ડ"),
                LocalizedText("External standalone executable command", "बाहरी स्टैंडअलोन निष्पादन योग्य कमांड", "એક્સટર્નલ એક્ઝિક્યુટેબલ કમાન્ડ"),
                LocalizedText("Network streaming protocol", "नेटवर्क स्ट्रीमिंग प्रोटोकॉल", "નેટવર્ક પ્રોટોકોલ"),
                LocalizedText("BIOS boot flag", "BIOS बूट फ्लैग", "BIOS બૂટ ફ્લેગ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "DIR is an internal command built directly into the command interpreter (cmd.exe / command.com).",
                hi = "DIR एक आंतरिक कमांड है जो सीधे कमांड इंटरप्रेटर (cmd.exe) में अंतर्निहित है।",
                gu = "DIR એ કમાન્ડ ઇન્ટરપ્રીટર (cmd.exe) ની અંદર જ રહેલો ઇન્ટરનલ કમાન્ડ છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 1,
            question = LocalizedText(
                en = "Which switch with the DIR command pauses the display after each screen of information?",
                hi = "DIR कमांड के साथ कौन सा स्विच जानकारी की प्रत्येक स्क्रीन के बाद रुकता है?",
                gu = "DIR કમાન્ડ સાથે કઈ સ્વિચ વાપરવાથી એક-એક સ્ક્રીન પછી પોઝ (pause) થાય છે?"
            ),
            options = listOf(
                LocalizedText("DIR /P", "DIR /P", "DIR /P"),
                LocalizedText("DIR /W", "DIR /W", "DIR /W"),
                LocalizedText("DIR /S", "DIR /S", "DIR /S"),
                LocalizedText("DIR /B", "DIR /B", "DIR /B")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "DIR /P pauses after each full page/screen, prompting user to press any key to continue.",
                hi = "DIR /P प्रत्येक पूर्ण स्क्रीन के बाद रुकता है और जारी रखने के लिए कोई कुंजी दबाने का संकेत देता है।",
                gu = "DIR /P આખી સ્ક્રીન ભરાય એટલે અટકી જાય છે જેથી લિસ્ટ આરામથી વાંચી શકાય."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 1,
            question = LocalizedText(
                en = "Which command in DOS returns immediately to the root directory of the current drive?",
                hi = "डॉस में कौन सा कमांड तुरंत वर्तमान ड्राइव की रूट डायरेक्टरी में लौटता है?",
                gu = "ડોસમાં કયો કમાન્ડ ડ્રાઇવની મુખ્ય રૂટ ડિરેક્ટરીમાં તરત લઈ જાય છે?"
            ),
            options = listOf(
                LocalizedText("CD \\", "CD \\", "CD \\"),
                LocalizedText("CD ..", "CD ..", "CD .."),
                LocalizedText("EXIT", "EXIT", "EXIT"),
                LocalizedText("MD \\", "MD \\", "MD \\")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "CD \\ changes the current folder directly to the root directory (e.g. C:\\).",
                hi = "CD \\ वर्तमान फ़ोल्डर को सीधे रूट डायरेक्टरी (जैसे C:\\) में बदलता है।",
                gu = "CD \\ સીધું રૂટ ડિરેક્ટરી (C:\\) પર લઈ જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 2,
            question = LocalizedText(
                en = "Which key combination is pressed to finish typing and save a text file created using 'COPY CON'?",
                hi = "'COPY CON' का उपयोग करके बनाई गई टेक्स्ट फ़ाइल को सहेजने और टाइपिंग समाप्त करने के लिए कौन सा संयोजन दबाया जाता है?",
                gu = "'COPY CON' થી બનાવેલી ફાઇલમાં લખાણ પૂરું કરી સેવ કરવા કઈ કી દબાવવી?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Z (followed by Enter)", "Ctrl + Z (उसके बाद एंटर)", "Ctrl + Z (પછી Enter)"),
                LocalizedText("Ctrl + Alt + Del", "Ctrl + Alt + Del", "Ctrl + Alt + Del"),
                LocalizedText("Alt + F4", "Alt + F4", "Alt + F4"),
                LocalizedText("Esc key", "Esc कुंजी", "Esc કી")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Z appends an End-Of-File (EOF) marker (^Z), prompting DOS to commit the file to disk.",
                hi = "Ctrl + Z एक एंड-ऑफ-फ़ाइल (EOF) मार्कर जोड़ता है जिससे डॉस फ़ाइल को डिस्क पर सहेजता है।",
                gu = "Ctrl + Z એન્ડ ઓફ ફાઇલ માર્ક કરી ફાઇલ ડિસ્ક પર સેવ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 5,
            topicId = 2,
            question = LocalizedText(
                en = "Which DOS command displays the raw contents of a text file onto the screen?",
                hi = "कौन सा डॉस कमांड स्क्रीन पर टेक्स्ट फ़ाइल की कच्ची सामग्री प्रदर्शित करता है?",
                gu = "કયો ડોસ કમાન્ડ ટેક્સ્ટ ફાઇલનું લખાણ સીધું સ્ક્રીન પર વાંચવા માટે વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("TYPE", "TYPE", "TYPE"),
                LocalizedText("SHOW", "SHOW", "SHOW"),
                LocalizedText("PRINTF", "PRINTF", "PRINTF"),
                LocalizedText("READ", "READ", "READ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The 'TYPE' command prints the contents of any ASCII text file directly to the console.",
                hi = "'TYPE' कमांड किसी भी ASCII टेक्स्ट फ़ाइल की सामग्री को सीधे कंसोल पर प्रिंट करता है।",
                gu = "TYPE કમાન્ડ કોઈપણ ટેક્સ્ટ ફાઇલનું લખાણ સ્ક્રીન પર બતાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 2,
            question = LocalizedText(
                en = "Which command sets a file as 'Hidden' in DOS?",
                hi = "डॉस में कौन सा कमांड किसी फ़ाइल को 'छिपी हुई' (Hidden) के रूप में सेट करता है?",
                gu = "ડોસમાં ફાઇલને હિડન (છુપાયેલી) કરવા માટે કયો કમાન્ડ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("ATTRIB +H filename", "ATTRIB +H filename", "ATTRIB +H filename"),
                LocalizedText("HIDE filename", "HIDE filename", "HIDE filename"),
                LocalizedText("DEL /H filename", "DEL /H filename", "DEL /H filename"),
                LocalizedText("MD +H filename", "MD +H filename", "MD +H filename")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "ATTRIB +H sets the Hidden attribute flag on a file.",
                hi = "ATTRIB +H फ़ाइल पर हिडन विशेषता ध्वज सेट करता है।",
                gu = "ATTRIB +H ફાઇલને હિડન એટ્રિબ્યુટ આપી છુપાવી દે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 7,
            topicId = 3,
            question = LocalizedText(
                en = "What structural naming convention do PowerShell cmdlets strictly adhere to?",
                hi = "पॉवरशेल cmdlets किस संरचनात्मक नामकरण परंपरा का कड़ाई से पालन करते हैं?",
                gu = "પાવરશેલ cmdlets કઈ ચોક્કસ નામકરણ પદ્ધતિ મુજબ બનેલા હોય છે?"
            ),
            options = listOf(
                LocalizedText("Verb-Noun (e.g. Get-Process, Stop-Service)", "Verb-Noun (जैसे Get-Process, Stop-Service)", "Verb-Noun (જેમ કે Get-Process, Stop-Service)"),
                LocalizedText("Noun_Verb (e.g. Process_Get)", "Noun_Verb", "Noun_Verb"),
                LocalizedText("CamelCaseOnly (e.g. getprocess)", "CamelCaseOnly", "CamelCaseOnly"),
                LocalizedText("Hexadecimal opcode", "हेक्साडेसिमल ऑपकोड", "હેક્સાડેસિમલ કોડ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "PowerShell cmdlets use approved verbs paired with singular nouns, separated by a hyphen (Verb-Noun).",
                hi = "पॉवरशेल cmdlets हाइफ़न द्वारा अलग किए गए क्रिया और संज्ञा (Verb-Noun) का उपयोग करते हैं।",
                gu = "પાવરશેલ cmdlets હંમેશા Verb-Noun ફોર્મેટમાં હોય છે જેમ કે Get-Process."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 3,
            question = LocalizedText(
                en = "Which PowerShell cmdlet retrieves the list of currently running system processes?",
                hi = "कौन सा पॉवरशेल cmdlet वर्तमान में चल रही सिस्टम प्रक्रियाओं की सूची प्राप्त करता है?",
                gu = "કયું પાવરશેલ cmdlet હાલમાં ચાલતી તમામ સિસ્ટમ પ્રોસેસની યાદી આપે છે?"
            ),
            options = listOf(
                LocalizedText("Get-Process", "Get-Process", "Get-Process"),
                LocalizedText("List-Tasks", "List-Tasks", "List-Tasks"),
                LocalizedText("Show-CPU", "Show-CPU", "Show-CPU"),
                LocalizedText("Find-Program", "Find-Program", "Find-Program")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Get-Process (alias: gps) retrieves all active processes running on the local system.",
                hi = "Get-Process स्थानीय कंप्यूटर पर चल रही सभी सक्रिय प्रक्रियाओं को पुनर्प्राप्त करता है।",
                gu = "Get-Process તમામ ચાલતી પ્રોસેસ અને તેનો મેમરી વપરાશ દર્શાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 9,
            topicId = 3,
            question = LocalizedText(
                en = "What fundamental difference distinguishes PowerShell from the traditional DOS Command Prompt?",
                hi = "पॉवरशेल को पारंपरिक डॉस कमांड प्रॉम्प्ट से क्या मौलिक अंतर अलग करता है?",
                gu = "પાવરશેલ અને જૂના ડોસ કમાન્ડ પ્રોમ્પ્ટ વચ્ચેનો મૂળભૂત તફાવત શું છે?"
            ),
            options = listOf(
                LocalizedText("PowerShell passes rich .NET objects through pipelines; DOS passes plain text", "पॉवरशेल पाइपलाइनों के माध्यम से .NET ऑब्जेक्ट पास करता है; डॉस सादा पाठ पास करता है", "પાવરશેલ પાઇપલાઇનમાં .NET ઓબ્જેક્ટ્સ પાસ કરે છે જ્યારે ડોસ ફક્ત પ્લેન ટેક્સ્ટ મોકલે છે"),
                LocalizedText("PowerShell cannot run on modern laptops", "पॉवरशेल आधुनिक लैपटॉप पर नहीं चल सकता", "પાવરશેલ લેપટોપ પર ચાલતું નથી"),
                LocalizedText("DOS requires a mouse; PowerShell does not", "डॉस को माउस की आवश्यकता होती है", "ડોસમાં માઉસ ફરજિયાત છે"),
                LocalizedText("PowerShell does not support file folders", "पॉवरशेल फ़ोल्डर का समर्थन नहीं करता", "પાવરશેલ ફોલ્ડર સપોર્ટ કરતું નથી")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "PowerShell commands emit and consume real .NET objects with properties and methods across the pipeline.",
                hi = "पॉवरशेल पाइपलाइन में गुणों और विधियों वाले वास्तविक .NET ऑब्जेक्ट उत्सर्जित करता है।",
                gu = "પાવરશેલ પાઇપલાઇનમાં સાચા .NET ઓબ્જેક્ટ્સ પર કામ કરે છે જેથી ફિલ્ટરિંગ ખૂબ સરળ બને છે."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 2,
            question = LocalizedText(
                en = "What does the command 'RD' do in MS-DOS?",
                hi = "MS-DOS में 'RD' कमांड क्या करता है?",
                gu = "MS-DOS માં 'RD' કમાન્ડ શું કાર્ય કરે છે?"
            ),
            options = listOf(
                LocalizedText("Removes / deletes an empty directory", "खाली डायरेक्टरी को हटाता है (Remove Directory)", "ખાલી ડિરેક્ટરી કાઢી નાખે છે (Remove Directory)"),
                LocalizedText("Reads floppy disk drive", "फ्लॉपी डिस्क पढ़ता है", "ફ્લોપી ડિસ્ક વાંચે છે"),
                LocalizedText("Restores deleted partitions", "हटाए गए विभाजन पुनर्स्थापित करता है", "પાર્ટીશન પાછું લાવે છે"),
                LocalizedText("Reboots display controller", "डिस्प्ले नियंत्रक को रीबूट करता है", "ડિસ્પ્લે રીબૂટ કરે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "RD (Remove Directory) deletes a directory; by default it only deletes empty directories.",
                hi = "RD (रिमूव डायरेक्टरी) एक डायरेक्टरी को हटाता है। डिफ़ॉल्ट रूप से यह केवल खाली डायरेक्टरी को हटाता है।",
                gu = "RD કમાન્ડ ખાલી ફોલ્ડરને ડિલીટ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 3,
            question = LocalizedText(
                en = "Which PowerShell cmdlet stops an active running application such as Notepad?",
                hi = "कौन सा पॉवरशेल cmdlet नोटपैड जैसे सक्रिय चल रहे एप्लिकेशन को बंद करता है?",
                gu = "નોટપેડ જેવા ચાલુ પ્રોગ્રામને બંધ કરવા માટે કયું પાવરશેલ cmdlet વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Stop-Process -Name notepad", "Stop-Process -Name notepad", "Stop-Process -Name notepad"),
                LocalizedText("Kill-All", "Kill-All", "Kill-All"),
                LocalizedText("End-Task -Force", "End-Task -Force", "End-Task -Force"),
                LocalizedText("Break-System", "Break-System", "Break-System")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Stop-Process -Name <processName> halts the named process immediately.",
                hi = "Stop-Process -Name प्रक्रिया को तुरंत समाप्त करता है।",
                gu = "Stop-Process -Name notepad ચાલુ નોટપેડને તરત બંધ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 1,
            question = LocalizedText(
                en = "Which command graphical displays the folder structure of a drive or directory path?",
                hi = "कौन सा कमांड किसी ड्राइव या पथ की फ़ोल्डर संरचना को ग्राफिकल रूप से प्रदर्शित करता है?",
                gu = "કયો કમાન્ડ ડિરેક્ટરીનું આખું વૃક્ષ માળખું ગ્રાફિકલ રીતે દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("TREE", "TREE", "TREE"),
                LocalizedText("ROOT", "ROOT", "ROOT"),
                LocalizedText("LEAF", "LEAF", "LEAF"),
                LocalizedText("MAP", "MAP", "MAP")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The 'TREE' command renders the folder and directory structure graphically as an ASCII tree.",
                hi = "'TREE' कमांड फ़ोल्डर संरचना को एक ग्राफिकल ट्री के रूप में प्रस्तुत करता है।",
                gu = "TREE કમાન્ડ ફોલ્ડર અને સબ-ફોલ્ડર્સનું આખું માળખું ટ્રી આકારે બતાવે છે."
            )
        )
    )

    fun getRandomQuiz(): List<PracticalQuizQuestion> =
        questionBank.shuffled().take(QUIZ_QUESTION_COUNT).withBalancedOptionDistribution()

    fun getRandomQuizSession(): List<PracticalQuizQuestion> = getRandomQuiz()
}
