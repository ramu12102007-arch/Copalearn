package com.example.lesson.data

import com.example.lesson.model.LocalizedList
import com.example.lesson.model.LocalizedText
import com.example.lesson.model.Question

object Chapter4Questions {
    val allQuestions: List<Question> = listOf(
        // Topic 1: Introduction to Operating Systems (c4_q1 to c4_q3)
        Question(
            id = "c4_q1",
            chapterId = 4,
            question = LocalizedText(
                en = "What is the primary role of an Operating System (OS)?",
                hi = "ऑपरेटिंग सिस्टम (OS) का मुख्य कार्य क्या है?",
                gu = "ઓપરેટિંગ સિસ્ટમ (OS) નું મુખ્ય કાર્ય શું છે?"
            ),
            options = LocalizedList(
                en = listOf("Interface between user, software, and hardware", "Designing vector graphics", "Browsing websites only", "Translating High-Level to Low-Level language"),
                hi = listOf("यूजर, सॉफ्टवेयर और हार्डवेयर के बीच इंटरफेस प्रदान करना", "वेक्टर ग्राफिक्स डिजाइन करना", "केवल वेबसाइट ब्राउज़ करना", "हाई-लेवल को लो-लेवल भाषा में बदलना"),
                gu = listOf("વપરાશકર્તા, સોફ્ટવેર અને હાર્ડવેર વચ્ચે ઇન્ટરફેસ પૂરો પાડવો", "ગ્રાફિક્સ ડિઝાઇન કરવા", "માત્ર વેબસાઇટ્સ બ્રાઉઝ કરવી", "ભાષાંતર કરવું")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q2",
            chapterId = 4,
            question = LocalizedText(
                en = "Which type of user interface relies strictly on typed text commands rather than graphical icons?",
                hi = "कौन सा यूजर इंटरफेस ग्राफिकल आइकन के बजाय टाइप किए गए टेक्स्ट कमांड पर निर्भर करता है?",
                gu = "કયો યુઝર ઇન્ટરફેસ ગ્રાફિકલ આઇકોનને બદલે ટાઇપ કરેલા ટેક્સ્ટ કમાન્ડ પર આધાર રાખે છે?"
            ),
            options = LocalizedList(
                en = listOf("GUI (Graphical User Interface)", "CLI (Command Line Interface)", "NUI (Natural User Interface)", "VUI (Voice User Interface)"),
                hi = listOf("GUI (ग्राफिकल यूजर इंटरफेस)", "CLI (कमांड लाइन इंटरफेस)", "NUI (नेचुरल यूजर इंटरफेस)", "VUI (वॉयस यूजर इंटरफेस)"),
                gu = listOf("GUI (ગ્રાફિકલ યુઝર ઇન્ટરફેસ)", "CLI (કમાન્ડ લાઇન ઇન્ટરફેસ)", "NUI (નેચરલ યુઝર ઇન્ટરફેસ)", "VUI (વોઇસ યુઝર ઇન્ટરફેસ)")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q3",
            chapterId = 4,
            question = LocalizedText(
                en = "Which of the following functions is managed by an Operating System?",
                hi = "ऑपरेटिंग सिस्टम द्वारा निम्नलिखित में से कौन सा कार्य प्रबंधित किया जाता है?",
                gu = "નીચેનામાંથી કયું કાર્ય ઓપરેટિંગ સિસ્ટમ દ્વારા સંચાલિત થાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Processor management", "Memory management", "File and I/O device management", "All of the above"),
                hi = listOf("प्रोसेसर प्रबंधन", "मेमोरी प्रबंधन", "फाइल और I/O डिवाइस प्रबंधन", "उपरोक्त सभी"),
                gu = listOf("પ્રોસેસર મેનેજમેન્ટ", "મેમરી મેનેજમેન્ટ", "ફાઇલ અને I/O ડિવાઇસ મેનેજમેન્ટ", "આપેલ તમામ")
            ),
            correctOptionIndex = 3
        ),

        // Topic 2: Introduction to DOS (c4_q4 to c4_q6)
        Question(
            id = "c4_q4",
            chapterId = 4,
            question = LocalizedText(
                en = "What does the acronym DOS stand for?",
                hi = "DOS का पूर्ण रूप (Full Form) क्या है?",
                gu = "DOS નું પૂરું નામ શું છે?"
            ),
            options = LocalizedList(
                en = listOf("Data Operating System", "Disk Operating System", "Direct Output System", "Digital Operating Software"),
                hi = listOf("डेटा ऑपरेटिंग सिस्टम", "डिस्क ऑपरेटिंग सिस्टम (Disk Operating System)", "डायरेक्ट आउटपुट सिस्टम", "डिजिटल ऑपरेटिंग सॉफ्टवेयर"),
                gu = listOf("ડેટા ઓપરેટિંગ સિસ્ટમ", "ડિસ્ક ઓપરેટિંગ સિસ્ટમ (Disk Operating System)", "ડાયરેક્ટ આઉટપુટ સિસ્ટમ", "ડિજિટલ ઓપરેટિંગ સોફ્ટવેર")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q5",
            chapterId = 4,
            question = LocalizedText(
                en = "MS-DOS was originally acquired and released by Microsoft in which year?",
                hi = "माइक्रोसॉफ्ट द्वारा एमएस-डॉस (MS-DOS) मूल रूप से किस वर्ष जारी किया गया था?",
                gu = "માઈક્રોસોફ્ટ દ્વારા MS-DOS મૂળ કયા વર્ષમાં બહાર પાડવામાં આવ્યું હતું?"
            ),
            options = LocalizedList(
                en = listOf("1975", "1981", "1991", "1995"),
                hi = listOf("1975", "1981", "1991", "1995"),
                gu = listOf("1975", "1981", "1991", "1995")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q6",
            chapterId = 4,
            question = LocalizedText(
                en = "Which essential file interprets DOS commands typed by the user?",
                hi = "यूजर द्वारा टाइप किए गए डॉस कमांड को कौन सी महत्वपूर्ण फाइल इंटरप्रेट करती है?",
                gu = "વપરાશકર્તા દ્વારા ટાઇપ કરાયેલા DOS કમાન્ડનું અર્થઘટન કઈ ફાઇલ કરે છે?"
            ),
            options = LocalizedList(
                en = listOf("IO.SYS", "MSDOS.SYS", "COMMAND.COM", "AUTOEXEC.BAT"),
                hi = listOf("IO.SYS", "MSDOS.SYS", "COMMAND.COM", "AUTOEXEC.BAT"),
                gu = listOf("IO.SYS", "MSDOS.SYS", "COMMAND.COM", "AUTOEXEC.BAT")
            ),
            correctOptionIndex = 2
        ),

        // Topic 3: Features and Limitations of DOS (c4_q7 to c4_q9)
        Question(
            id = "c4_q7",
            chapterId = 4,
            question = LocalizedText(
                en = "Which of the following describes the operating nature of MS-DOS?",
                hi = "एमएस-डॉस की कार्य प्रणाली का सही वर्णन कौन सा है?",
                gu = "MS-DOS ની કાર્યપદ્ધતિનું સાચું વર્ણન કયું છે?"
            ),
            options = LocalizedList(
                en = listOf("Multi-user, Multitasking", "Single-user, Single-tasking", "Multi-user, Single-tasking", "Single-user, Multithreading"),
                hi = listOf("मल्टी-यूजर, मल्टीटास्किंग", "सिंगल-यूजर, सिंगल-टास्किंग (Single-user, Single-tasking)", "मल्टी-यूजर, सिंगल-टास्किंग", "सिंगल-यूजर, मल्टीथ्रेडिंग"),
                gu = listOf("મલ્ટી-યુઝર, મલ્ટીટાસ્કિંગ", "સિંગલ-યુઝર, સિંગલ-ટાસ્કિંગ (Single-user, Single-tasking)", "મલ્ટી-યુઝર, સિંગલ-ટાસ્કિંગ", "સિંગલ-યુઝર, મલ્ટીથ્રેડિંગ")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q8",
            chapterId = 4,
            question = LocalizedText(
                en = "What is the maximum file name length supported under traditional DOS FAT16 (8.3 convention)?",
                hi = "पारंपरिक डॉस (8.3 नियम) में अधिकतम फाइल नाम लंबाई कितनी होती है?",
                gu = "પરંપરાગત DOS માં (8.3 નિયમ) ફાઇલના નામની મહત્તમ લંબાઈ કેટલી હોય છે?"
            ),
            options = LocalizedList(
                en = listOf("8 characters name + 3 characters extension", "16 characters name + 4 characters extension", "255 characters", "Unlimited"),
                hi = listOf("8 अक्षर का नाम + 3 अक्षर का एक्सटेंशन (8.3)", "16 अक्षर का नाम + 4 अक्षर का एक्सटेंशन", "255 अक्षर", "असीमित"),
                gu = listOf("8 અક્ષરનું નામ + 3 અક્ષરનું એક્સટેન્શન (8.3)", "16 અક્ષરનું નામ + 4 અક્ષરનું એક્સટેન્શન", "255 અક્ષરો", "અમર્યાદિત")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q9",
            chapterId = 4,
            question = LocalizedText(
                en = "Which of the following is a major limitation of DOS?",
                hi = "डॉस (DOS) की एक प्रमुख सीमा (कमजोरी) कौन सी है?",
                gu = "DOS ની મુખ્ય મર્યાદા કઈ છે?"
            ),
            options = LocalizedList(
                en = listOf("No native GUI or mouse support", "Cannot run multiple applications simultaneously", "Commands must be memorized precisely", "All of the above"),
                hi = listOf("कोई देशी GUI या माउस सपोर्ट नहीं", "एक साथ कई एप्लिकेशन नहीं चला सकता", "कमांड्स को याद रखना पड़ता है", "उपरोक्त सभी"),
                gu = listOf("કોઈ GUI કે માઉસ સપોર્ટ નથી", "એક સાથે બહુવિધ એપ્લિકેશન્સ ચાલી શકતી નથી", "કમાન્ડ્સ યાદ રાખવા પડે છે", "આપેલ તમામ")
            ),
            correctOptionIndex = 3
        ),

        // Topic 4: DOS Command Prompt (c4_q10 to c4_q12)
        Question(
            id = "c4_q10",
            chapterId = 4,
            question = LocalizedText(
                en = "What does the typical prompt 'C:\\>' indicate in MS-DOS?",
                hi = "एमएस-डॉस में सामान्य प्रॉम्प्ट 'C:\\>' क्या दर्शाता है?",
                gu = "MS-DOS માં સામાન્ય પ્રોમ્પ્ટ 'C:\\>' શું દર્શાવે છે?"
            ),
            options = LocalizedList(
                en = listOf("System error on drive C", "Currently working in the root directory of drive C:", "Floppy disk required", "Network disconnected"),
                hi = listOf("ड्राइव C में सिस्टम एरर", "वर्तमान में ड्राइव C: की रूट डायरेक्टरी में कार्य कर रहे हैं", "फ्लॉपी डिस्क की आवश्यकता", "नेटवर्क डिस्कनेक्टेड"),
                gu = listOf("ડ્રાઇવ C માં એરર", "હાલમાં C: ડ્રાઇવની રૂટ ડિરેક્ટરીમાં કાર્યરત છો", "ફ્લોપી ડિસ્ક જરૂરી", "નેટવર્ક બંધ")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q11",
            chapterId = 4,
            question = LocalizedText(
                en = "How do you switch to drive D: from the command prompt?",
                hi = "कमांड प्रॉम्प्ट से ड्राइव D: पर जाने के लिए क्या टाइप किया जाता है?",
                gu = "કમાન્ડ પ્રોમ્પ્ટથી D: ડ્રાઇવ પર જવા માટે શું ટાઇપ કરશો?"
            ),
            options = LocalizedList(
                en = listOf("CD D", "D:", "GO D", "SWITCH D"),
                hi = listOf("CD D", "D:", "GO D", "SWITCH D"),
                gu = listOf("CD D", "D:", "GO D", "SWITCH D")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q12",
            chapterId = 4,
            question = LocalizedText(
                en = "Which command is used to customize or change the appearance of the DOS prompt?",
                hi = "डॉस प्रॉम्प्ट के रूप को बदलने या कस्टमाइज़ करने के लिए कौन सा कमांड उपयोग होता है?",
                gu = "DOS પ્રોમ્પ્ટનો દેખાવ બદલવા કયો કમાન્ડ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("PROMPT", "SETPROMPT", "CHANGE", "COLOR"),
                hi = listOf("PROMPT", "SETPROMPT", "CHANGE", "COLOR"),
                gu = listOf("PROMPT", "SETPROMPT", "CHANGE", "COLOR")
            ),
            correctOptionIndex = 0
        ),

        // Topic 5: Internal and External DOS Commands (c4_q13 to c4_q15)
        Question(
            id = "c4_q13",
            chapterId = 4,
            question = LocalizedText(
                en = "Where are internal DOS commands stored and loaded from?",
                hi = "इंटरनल (आंतरिक) डॉस कमांड कहाँ संग्रहित और लोड होते हैं?",
                gu = "ઇન્ટર્નલ DOS કમાન્ડ્સ ક્યાંથી લોડ થાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Stored in separate .EXE files on disk", "Loaded into RAM with COMMAND.COM", "Downloaded from the internet", "Stored on the BIOS ROM chip"),
                hi = listOf("डिस्क पर अलग .EXE फाइलों में", "COMMAND.COM के साथ रैम (RAM) में लोड रहते हैं", "इंटरनेट से डाउनलोड होते हैं", "BIOS ROM चिप में"),
                gu = listOf("ડિસ્ક પર અલગ ફાઇલોમાં", "COMMAND.COM સાથે RAM માં લોડ રહે છે", "ઇન્ટરનેટ પરથી", "BIOS ROM માં")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q14",
            chapterId = 4,
            question = LocalizedText(
                en = "Which of the following is an example of an INTERNAL DOS command?",
                hi = "निम्नलिखित में से कौन सा आंतरिक (INTERNAL) डॉस कमांड का उदाहरण है?",
                gu = "નીચેનામાંથી કયો ઇન્ટર્નલ (INTERNAL) DOS કમાન્ડ છે?"
            ),
            options = LocalizedList(
                en = listOf("CHKDSK", "FORMAT", "CLS", "ATTRIB"),
                hi = listOf("CHKDSK", "FORMAT", "CLS", "ATTRIB"),
                gu = listOf("CHKDSK", "FORMAT", "CLS", "ATTRIB")
            ),
            correctOptionIndex = 2
        ),
        Question(
            id = "c4_q15",
            chapterId = 4,
            question = LocalizedText(
                en = "External DOS commands exist on disk primarily with which file extensions?",
                hi = "एक्सटर्नल (बाहरी) डॉस कमांड मुख्य रूप से किन एक्सटेंशन वाली फाइलों के रूप में डिस्क पर होते हैं?",
                gu = "એક્સટર્નલ DOS કમાન્ડ્સ કયા એક્સટેન્શનવાળી ફાઇલો તરીકે હોય છે?"
            ),
            options = LocalizedList(
                en = listOf(".DOC and .TXT", ".COM, .EXE, or .BAT", ".SYS and .DLL", ".BMP and .PNG"),
                hi = listOf(".DOC और .TXT", ".COM, .EXE, या .BAT", ".SYS और .DLL", ".BMP और .PNG"),
                gu = listOf(".DOC અને .TXT", ".COM, .EXE, અથવા .BAT", ".SYS અને .DLL", ".BMP અને .PNG")
            ),
            correctOptionIndex = 1
        ),

        // Topic 6: Important DOS Commands and Their Uses (c4_q16 to c4_q18)
        Question(
            id = "c4_q16",
            chapterId = 4,
            question = LocalizedText(
                en = "Which DOS command creates a new directory (folder)?",
                hi = "नई डायरेक्टरी (फोल्डर) बनाने के लिए किस डॉस कमांड का उपयोग किया जाता है?",
                gu = "નવી ડિરેક્ટરી (ફોલ્ડર) બનાવવા કયો DOS કમાન્ડ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("MD or MKDIR", "CD or CHDIR", "RD or RMDIR", "DIR /NEW"),
                hi = listOf("MD या MKDIR (Make Directory)", "CD या CHDIR", "RD या RMDIR", "DIR /NEW"),
                gu = listOf("MD અથવા MKDIR (Make Directory)", "CD અથવા CHDIR", "RD અથવા RMDIR", "DIR /NEW")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q17",
            chapterId = 4,
            question = LocalizedText(
                en = "Which command displays the contents (files and subdirectories) of a directory in DOS?",
                hi = "डॉस में किसी डायरेक्टरी की फाइलों और सब-डायरेक्टरी की सूची देखने के लिए कौन सा कमांड प्रयोग होता है?",
                gu = "ડિરેક્ટરીની ફાઇલોની યાદી જોવા માટે કયો કમાન્ડ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("SHOW", "DIR", "LIST", "VIEW"),
                hi = listOf("SHOW", "DIR", "LIST", "VIEW"),
                gu = listOf("SHOW", "DIR", "LIST", "VIEW")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q18",
            chapterId = 4,
            question = LocalizedText(
                en = "Which external DOS command inspects a disk and reports its total space, used space, and errors?",
                hi = "कौन सा बाहरी डॉस कमांड डिस्क की जांच करके कुल स्पेस, प्रयुक्त स्पेस और त्रुटियों की रिपोर्ट देता है?",
                gu = "ડિસ્કની ચકાસણી કરીને એરર અને જગ્યા દર્શાવતો કમાન્ડ કયો છે?"
            ),
            options = LocalizedList(
                en = listOf("CHKDSK", "DISKCOPY", "FORMAT", "ATTRIB"),
                hi = listOf("CHKDSK (Check Disk)", "DISKCOPY", "FORMAT", "ATTRIB"),
                gu = listOf("CHKDSK (Check Disk)", "DISKCOPY", "FORMAT", "ATTRIB")
            ),
            correctOptionIndex = 0
        ),

        // Topic 7: Introduction to UNIX (c4_q19 to c4_q21)
        Question(
            id = "c4_q19",
            chapterId = 4,
            question = LocalizedText(
                en = "Where and when was the UNIX operating system originally developed?",
                hi = "यूनिक्स (UNIX) ऑपरेटिंग सिस्टम मूल रूप से कहाँ और कब विकसित किया गया था?",
                gu = "UNIX ઓપરેટિંગ સિસ્ટમ મૂળ ક્યાં અને ક્યારે વિકસાવવામાં આવી હતી?"
            ),
            options = LocalizedList(
                en = listOf("Microsoft Corporation in 1985", "AT&T Bell Laboratories around 1969", "Apple Computer in 1976", "IBM Research in 1990"),
                hi = listOf("माइक्रोसॉफ्ट में 1985", "AT&T बेल लैबोरेट्रीज (Bell Labs) में 1969 के आसपास", "एप्पल कंप्यूटर में 1976", "आईबीएम रिसर्च में 1990"),
                gu = listOf("માઈક્રોસોફ્ટમાં 1985", "AT&T બેલ લેબોરેટરીઝમાં 1969 આસપાસ", "એપલ કોમ્પ્યુટરમાં 1976", "IBM માં 1990")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q20",
            chapterId = 4,
            question = LocalizedText(
                en = "Who were the primary creators of the UNIX operating system?",
                hi = "यूनिक्स ऑपरेटिंग सिस्टम के मुख्य निर्माता कौन थे?",
                gu = "UNIX ઓપરેટિંગ સિસ્ટમના મુખ્ય સર્જકો કોણ હતા?"
            ),
            options = LocalizedList(
                en = listOf("Bill Gates and Paul Allen", "Ken Thompson and Dennis Ritchie", "Steve Jobs and Steve Wozniak", "Linus Torvalds and Richard Stallman"),
                hi = listOf("बिल गेट्स और पॉल एलन", "केन थॉम्पसन और डेनिस रिची (Ken Thompson & Dennis Ritchie)", "स्टीव जॉब्स और स्टीव वोज्नियाक", "लाइनस टॉर्वाल्ड्स और रिचर्ड स्टॉलमैन"),
                gu = listOf("બિલ ગેટ્સ અને પોલ એલન", "કેન થોમ્પસન અને ડેનિસ રિચી", "સ્ટીવ જોબ્સ", "લાઇનસ ટોર્વાલ્ડ્સ")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q21",
            chapterId = 4,
            question = LocalizedText(
                en = "UNIX was largely rewritten in which high-level programming language, making it exceptionally portable?",
                hi = "यूनिक्स को किस हाई-लेवल प्रोग्रामिंग भाषा में फिर से लिखा गया जिससे यह अत्यधिक पोर्टेबल बना?",
                gu = "UNIX ને કઈ પ્રોગ્રામિંગ ભાષામાં ફરીથી લખવામાં આવ્યું હતું જેથી તે પોર્ટેબલ બન્યું?"
            ),
            options = LocalizedList(
                en = listOf("COBOL", "C Language", "Pascal", "Assembly Language only"),
                hi = listOf("COBOL", "C भाषा (C Language)", "पास्कल", "केवल असेंबली भाषा"),
                gu = listOf("COBOL", "C ભાષા (C Language)", "પાસ્કલ", "માત્ર એસેમ્બલી")
            ),
            correctOptionIndex = 1
        ),

        // Topic 8: Features and Architecture of UNIX (c4_q22 to c4_q24)
        Question(
            id = "c4_q22",
            chapterId = 4,
            question = LocalizedText(
                en = "Which layer represents the core heart of the UNIX architecture interacting directly with hardware?",
                hi = "यूनिक्स आर्किटेक्चर का मूल केंद्र (हृदय) कौन सा है जो सीधे हार्डवेयर से बातचीत करता है?",
                gu = "UNIX આર્કિટેક્ચરનું મુખ્ય કેન્દ્ર (હાર્દ) કયું છે જે સીધું હાર્ડવેર સાથે જોડાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Shell", "Kernel", "User Application", "Compiler"),
                hi = listOf("शेल (Shell)", "कर्नेल (Kernel)", "यूजर एप्लिकेशन", "कंपाइलर"),
                gu = listOf("શેલ (Shell)", "કર્નલ (Kernel)", "યુઝર એપ્લિકેશન", "કમ્પાઇલર")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q23",
            chapterId = 4,
            question = LocalizedText(
                en = "What is the function of the UNIX Shell?",
                hi = "यूनिक्स में शेल (Shell) का क्या कार्य है?",
                gu = "UNIX માં શેલ (Shell) નું કાર્ય શું છે?"
            ),
            options = LocalizedList(
                en = listOf("Command interpreter bridging user and kernel", "Physical power management", "Manufacturing microchips", "Display driver hardware"),
                hi = listOf("कमांड इंटरप्रेटर जो यूजर और कर्नेल के बीच सेतु बनता है", "फिजिकल पावर मैनेजमेंट", "माइक्रोचिप निर्माण", "डिस्प्ले ड्राइवर हार्डवेयर"),
                gu = listOf("કમાન્ડ ઇન્ટરપ્રિટર જે યુઝર અને કર્નલ વચ્ચે સેતુરૂપ છે", "પાવર મેનેજમેન્ટ", "ચીપ ઉત્પાદન", "હાર્ડવેર")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q24",
            chapterId = 4,
            question = LocalizedText(
                en = "Which capability allows UNIX to run multiple programs for multiple people at the exact same time?",
                hi = "कौन सी क्षमता यूनिक्स को एक साथ कई व्यक्तियों के कई प्रोग्राम चलाने की अनुमति देती है?",
                gu = "કઈ ક્ષમતા UNIX ને એક સાથે ઘણા લોકોના ઘણા પ્રોગ્રામ્સ ચલાવવાની મંજૂરી આપે છે?"
            ),
            options = LocalizedList(
                en = listOf("Single-user system", "Multi-user, Multitasking", "Single-task batch processing", "Peer-to-peer file sharing only"),
                hi = listOf("सिंगल-यूजर सिस्टम", "मल्टी-यूजर, मल्टीटास्किंग (Multi-user, Multitasking)", "सिंगल-टास्क बैच प्रोसेसिंग", "केवल पीयर-टू-पीयर शेयरिंग"),
                gu = listOf("સિંગલ-યુઝર સિસ્ટમ", "મલ્ટી-યુઝર, મલ્ટીટાસ્કિંગ (Multi-user, Multitasking)", "સિંગલ ટાસ્ક", "માત્ર શેરિંગ")
            ),
            correctOptionIndex = 1
        ),

        // Topic 9: UNIX File System and Directory Structure (c4_q25 to c4_q27)
        Question(
            id = "c4_q25",
            chapterId = 4,
            question = LocalizedText(
                en = "What is the top-most root directory in the UNIX hierarchical file system represented by?",
                hi = "यूनिक्स पदानुक्रमित फाइल सिस्टम में शीर्ष-स्तरीय रूट (Root) डायरेक्टरी को किस प्रतीक से दर्शाया जाता है?",
                gu = "UNIX ફાઇલ સિસ્ટમમાં સૌથી ઉપરની રૂટ (Root) ડિરેક્ટરી કયા ચિહ્નથી દર્શાવાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Backslash (\\)", "Forward slash (/)", "Colon (:)", "Tilde (~)"),
                hi = listOf("बैकस्लैश (\\)", "फॉरवर्ड स्लैश (/)", "कॉलन (:)", "टिल्ड (~)"),
                gu = listOf("બેકસ્લેશ (\\)", "ફોરવર્ડ સ્લેશ (/)", "કોલન (:)", "ટિલ્ડ (~)")
            ),
            correctOptionIndex = 1
        ),
        Question(
            id = "c4_q26",
            chapterId = 4,
            question = LocalizedText(
                en = "In UNIX, which directory typically stores essential binary executable system commands (like ls, cp)?",
                hi = "यूनिक्स में आवश्यक बाइनरी एक्जीक्यूटेबल कमांड (जैसे ls, cp) आमतौर पर किस डायरेक्टरी में होते हैं?",
                gu = "UNIX માં મૂળભૂત કમાન્ડ્સ (જેમ કે ls, cp) કઈ ડિરેક્ટરીમાં સંગ્રહિત હોય છે?"
            ),
            options = LocalizedList(
                en = listOf("/etc", "/dev", "/bin", "/tmp"),
                hi = listOf("/etc", "/dev", "/bin", "/tmp"),
                gu = listOf("/etc", "/dev", "/bin", "/tmp")
            ),
            correctOptionIndex = 2
        ),
        Question(
            id = "c4_q27",
            chapterId = 4,
            question = LocalizedText(
                en = "Which directory holds configuration files in a UNIX/Linux system?",
                hi = "यूनिक्स/लिनक्स सिस्टम में सिस्टम कॉन्फ़िगरेशन फाइलें किस डायरेक्टरी में रखी जाती हैं?",
                gu = "UNIX/Linux માં સિસ્ટમ કન્ફિગરેશન ફાઇલો કઈ ડિરેક્ટરીમાં હોય છે?"
            ),
            options = LocalizedList(
                en = listOf("/etc", "/usr", "/home", "/var"),
                hi = listOf("/etc", "/usr", "/home", "/var"),
                gu = listOf("/etc", "/usr", "/home", "/var")
            ),
            correctOptionIndex = 0
        ),

        // Topic 10: Introduction to Linux (c4_q28 to c4_q30)
        Question(
            id = "c4_q28",
            chapterId = 4,
            question = LocalizedText(
                en = "Who created the original Linux Kernel in 1991 as a Finnish student?",
                hi = "1991 में मूल लिनक्स कर्नेल (Linux Kernel) का निर्माण किसने किया था?",
                gu = "1991 માં મૂળ લિનક્સ કર્નલ કોણે બનાવ્યું હતું?"
            ),
            options = LocalizedList(
                en = listOf("Linus Torvalds", "Richard Stallman", "Steve Ballmer", "Dennis Ritchie"),
                hi = listOf("लाइनस टॉर्वाल्ड्स (Linus Torvalds)", "रिचर्ड स्टॉलमैन", "स्टीव बाल्मर", "डेनिस रिची"),
                gu = listOf("લાઇનસ ટોર્વાલ્ડ્સ (Linus Torvalds)", "રિચાર્ડ સ્ટોલમેન", "સ્ટીવ બાલ્મર", "ડેનિસ રિચી")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q29",
            chapterId = 4,
            question = LocalizedText(
                en = "What mascot represents the Linux operating system?",
                hi = "लिनक्स ऑपरेटिंग सिस्टम का आधिकारिक शुभंकर (Mascot) कौन सा है?",
                gu = "Linux ઓપરેટિંગ સિસ્ટમનું મેસ્કોટ (પ્રતીક) કયું છે?"
            ),
            options = LocalizedList(
                en = listOf("A Tux Penguin", "A Bengal Tiger", "A Green Android", "A Blue Dolphin"),
                hi = listOf("टक्स पेंगुइन (Tux Penguin)", "रॉयल बंगाल टाइगर", "हरा एंड्रॉइड", "नीली डॉल्फ़िन"),
                gu = listOf("ટક્સ પેંગ્વિન (Tux Penguin)", "વાઘ", "એન્ડ્રોઇડ", "ડોલ્ફિન")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q30",
            chapterId = 4,
            question = LocalizedText(
                en = "Under which software license is Linux distributed, ensuring its source code remains free and open?",
                hi = "लिनक्स किस सॉफ्टवेयर लाइसेंस के तहत वितरित किया जाता है, जिससे इसका सोर्स कोड मुफ्त और खुला रहता है?",
                gu = "Linux કયા લાઇસન્સ હેઠળ ઉપલબ્ધ છે જેથી તેનો સોર્સ કોડ મુક્ત રહે છે?"
            ),
            options = LocalizedList(
                en = listOf("GNU General Public License (GPL)", "Proprietary Commercial License", "EULA Only", "Freemium Trial License"),
                hi = listOf("GNU जनरल पब्लिक लाइसेंस (GNU GPL)", "मालिकाना व्यावसायिक लाइसेंस", "EULA", "फ्रीमियम ट्रायल"),
                gu = listOf("GNU જનરલ પબ્લિક લાઇસન્સ (GPL)", "કોમર્શિયલ લાઇસન્સ", "EULA", "ટ્રાયલ")
            ),
            correctOptionIndex = 0
        ),

        // Topic 11: Features and Distributions of Linux (c4_q31 to c4_q33)
        Question(
            id = "c4_q31",
            chapterId = 4,
            question = LocalizedText(
                en = "What is a 'Linux Distribution' (Distro)?",
                hi = "लिनक्स डिस्ट्रिब्यूशन (Distro) क्या होता है?",
                gu = "Linux ડિસ્ટ્રિબ્યુશન (Distro) એટલે શું?"
            ),
            options = LocalizedList(
                en = listOf("Linux kernel bundled with GNU utilities, GUI, package manager, and applications", "Hardware motherboards for Linux", "A web browser plugin", "Commercial anti-virus package"),
                hi = listOf("लिनक्स कर्नेल के साथ GNU टूल्स, GUI, पैकेज मैनेजर और एप्लिकेशन्स का संपूर्ण पैकेज", "हार्डवेयर मदरबोर्ड", "वेब ब्राउज़र प्लगइन", "एंटी-वायरस पैकेज"),
                gu = listOf("Linux કર્નલ સાથે GNU ટૂલ્સ, GUI અને સોફ્ટવેરનું સંપૂર્ણ પેકેજ", "હાર્ડવેર", "બ્રાઉઝર પ્લગઇન", "એન્ટી-વાયરસ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q32",
            chapterId = 4,
            question = LocalizedText(
                en = "Which of the following is one of the most widely used beginner-friendly Linux distributions?",
                hi = "शुरुआती लोगों के लिए सबसे लोकप्रिय लिनक्स डिस्ट्रिब्यूशन में से कौन सा एक है?",
                gu = "નીચેનામાંથી કયું સૌથી લોકપ્રિય Linux ડિસ્ટ્રિબ્યુશન છે?"
            ),
            options = LocalizedList(
                en = listOf("Ubuntu", "MS-DOS 6.22", "Solaris 2.0", "Windows 98"),
                hi = listOf("Ubuntu (उबंटू)", "MS-DOS 6.22", "Solaris 2.0", "Windows 98"),
                gu = listOf("Ubuntu (ઉબુન્ટુ)", "MS-DOS 6.22", "Solaris 2.0", "Windows 98")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q33",
            chapterId = 4,
            question = LocalizedText(
                en = "Which Linux distribution family uses the RPM package management format?",
                hi = "कौन सा लिनक्स परिवार RPM पैकेज मैनेजमेंट प्रारूप का उपयोग करता है?",
                gu = "કયું Linux ફેમિલી RPM પેકેજ મેનેજમેન્ટ ફોર્મેટ વાપરે છે?"
            ),
            options = LocalizedList(
                en = listOf("Red Hat Enterprise Linux / Fedora", "Debian / Ubuntu", "Arch Linux", "Alpine Linux"),
                hi = listOf("रेड हैट (RHEL) / फेडोरा (Fedora)", "डेबियन / उबंटू (.deb)", "आर्क लिनक्स", "अल्पाइन लिनक्स"),
                gu = listOf("રેડ હેટ (RHEL) / ફેડોરા (Fedora)", "ડેબિયન / ઉબુન્ટુ", "આર્ક", "અલ્પાઇન")
            ),
            correctOptionIndex = 0
        ),

        // Topic 12: Linux Desktop Environment (c4_q34 to c4_q36)
        Question(
            id = "c4_q34",
            chapterId = 4,
            question = LocalizedText(
                en = "What are GNOME and KDE in the Linux world?",
                hi = "लिनक्स जगत में GNOME और KDE क्या हैं?",
                gu = "Linux માં GNOME અને KDE શું છે?"
            ),
            options = LocalizedList(
                en = listOf("Desktop Graphical Environments (GUIs)", "Linux kernel compilers", "Command-line shells", "File compression formats"),
                hi = listOf("डेस्कटॉप ग्राफिकल वातावरण (Desktop Environments)", "कर्नेल कंपाइलर", "कमांड-लाइन शेल", "फाइल कंप्रेशन फॉर्मेट"),
                gu = listOf("ડેસ્કટોપ ગ્રાફિકલ એન્વાયર્નમેન્ટ (GUIs)", "કમ્પાઇલર", "શેલ", "ફોર્મેટ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q35",
            chapterId = 4,
            question = LocalizedText(
                en = "Which component is the default application to run command-line inputs on a Linux desktop GUI?",
                hi = "लिनक्स डेस्कटॉप GUI पर कमांड लाइन चलाने वाला डिफ़ॉल्ट एप्लिकेशन कौन सा है?",
                gu = "Linux ડેસ્કટોપ પર કમાન્ડ લાઇન ચલાવવા માટેનું ડિફોલ્ટ ટૂલ કયું છે?"
            ),
            options = LocalizedList(
                en = listOf("Terminal Emulator", "Taskbar Settings", "File Archive Tool", "Web Browser"),
                hi = listOf("टर्मिनल (Terminal Emulator)", "टास्कबार सेटिंग्स", "फाइल आर्काइव टूल", "वेब ब्राउज़र"),
                gu = listOf("ટર્મિનલ (Terminal Emulator)", "ટાસ્કબાર", "આર્કાઇવ ટૂલ", "બ્રાઉઝર")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q36",
            chapterId = 4,
            question = LocalizedText(
                en = "What key combination commonly opens the Terminal in Ubuntu Linux?",
                hi = "उबंटू लिनक्स में टर्मिनल खोलने का सबसे आम कीबोर्ड शॉर्टकट क्या है?",
                gu = "Ubuntu Linux માં ટર્મિનલ ખોલવા માટે સામાન્ય શોર્ટકટ કયો છે?"
            ),
            options = LocalizedList(
                en = listOf("Ctrl + Alt + T", "Ctrl + Shift + Esc", "Alt + F4", "Win + D"),
                hi = listOf("Ctrl + Alt + T", "Ctrl + Shift + Esc", "Alt + F4", "Win + D"),
                gu = listOf("Ctrl + Alt + T", "Ctrl + Shift + Esc", "Alt + F4", "Win + D")
            ),
            correctOptionIndex = 0
        ),

        // Topic 13: Linux File System and Directory Structure (c4_q37 to c4_q39)
        Question(
            id = "c4_q37",
            chapterId = 4,
            question = LocalizedText(
                en = "In Linux, where are individual regular users' personal documents and files located by default?",
                hi = "लिनक्स में सामान्य यूजर के व्यक्तिगत दस्तावेज और फाइलें डिफ़ॉल्ट रूप से कहाँ होती हैं?",
                gu = "Linux માં સામાન્ય વપરાશકર્તાની વ્યક્તિગત ફાઇલો ક્યાં સંગ્રહાય છે?"
            ),
            options = LocalizedList(
                en = listOf("/home/username", "/root", "/var/log", "/boot"),
                hi = listOf("/home/username", "/root (सुपरयूजर हेतु)", "/var/log", "/boot"),
                gu = listOf("/home/username", "/root", "/var/log", "/boot")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q38",
            chapterId = 4,
            question = LocalizedText(
                en = "Which directory in Linux stores system logs and dynamically changing database files?",
                hi = "लिनक्स में सिस्टम लॉग्स और लगातार बदलने वाली फाइलें किस डायरेक्टरी में रखी जाती हैं?",
                gu = "Linux માં સિસ્ટમ લોગ્સ અને બદલાતી ફાઇલો કઈ ડિરેક્ટરીમાં સંગ્રહાય છે?"
            ),
            options = LocalizedList(
                en = listOf("/var", "/etc", "/sbin", "/lib"),
                hi = listOf("/var (Variable data / Logs)", "/etc", "/sbin", "/lib"),
                gu = listOf("/var (વેરિએબલ ડેટા)", "/etc", "/sbin", "/lib")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q39",
            chapterId = 4,
            question = LocalizedText(
                en = "Are file names in Linux case-sensitive?",
                hi = "क्या लिनक्स में फाइल नाम केस-सेंसिटिव (अक्षर के बड़े/छोटे होने के प्रति संवेदनशील) होते हैं?",
                gu = "શું Linux માં ફાઇલના નામ કેસ-સેન્સિટિવ (Case-Sensitive) હોય છે?"
            ),
            options = LocalizedList(
                en = listOf("Yes, 'file.txt' and 'File.txt' are two completely distinct files", "No, case is completely ignored like Windows", "Only when typing numbers", "Only in the root folder"),
                hi = listOf("हाँ, 'file.txt' और 'File.txt' दो अलग-अलग फाइलें मानी जाती हैं", "नहीं, विंडोज की तरह केस अनदेखा होता है", "केवल संख्याओं में", "केवल रूट फोल्डर में"),
                gu = listOf("હા, 'file.txt' અને 'File.txt' બે સંપૂર્ણ અલગ ફાઇલો છે", "ના, કેસ ધ્યાને લેવાતો નથી", "માત્ર આંકડાઓમાં", "માત્ર રૂટમાં")
            ),
            correctOptionIndex = 0
        ),

        // Topic 14: Basic Linux Commands (c4_q40 to c4_q42)
        Question(
            id = "c4_q40",
            chapterId = 4,
            question = LocalizedText(
                en = "Which Linux command displays the absolute path of the Current Working Directory?",
                hi = "वर्तमान वर्किंग डायरेक्टरी का पूरा पथ देखने के लिए किस लिनक्स कमांड का उपयोग किया जाता है?",
                gu = "હાલની વર્કિંગ ડિરેક્ટરીનો પાથ જોવા કયો Linux કમાન્ડ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("pwd (print working directory)", "whoami", "cd", "path"),
                hi = listOf("pwd (Print Working Directory)", "whoami", "cd", "path"),
                gu = listOf("pwd (Print Working Directory)", "whoami", "cd", "path")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q41",
            chapterId = 4,
            question = LocalizedText(
                en = "Which command is used to change file access permissions in Linux?",
                hi = "लिनक्स में फाइल की अनुमतियां (Permissions) बदलने के लिए किस कमांड का उपयोग होता है?",
                gu = "Linux માં ફાઇલની પરમિશન (પરવાનગીઓ) બદલવા કયો કમાન્ડ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("chmod", "chown", "touch", "grep"),
                hi = listOf("chmod (Change Mode)", "chown", "touch", "grep"),
                gu = listOf("chmod (Change Mode)", "chown", "touch", "grep")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q42",
            chapterId = 4,
            question = LocalizedText(
                en = "Which command searches for a specific pattern or text string within files in Linux?",
                hi = "लिनक्स में फाइलों के अंदर किसी विशिष्ट टेक्स्ट या पैटर्न को खोजने के लिए किस कमांड का उपयोग होता है?",
                gu = "ફાઇલોમાંથી ચોક્કસ લખાણ શોધવા માટે Linux માં કયો કમાન્ડ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("grep", "cat", "findtext", "search"),
                hi = listOf("grep (Global Regular Expression Print)", "cat", "findtext", "search"),
                gu = listOf("grep", "cat", "findtext", "search")
            ),
            correctOptionIndex = 0
        ),

        // Topic 15: Difference Between DOS, UNIX and Linux (c4_q43 to c4_q45)
        Question(
            id = "c4_q43",
            chapterId = 4,
            question = LocalizedText(
                en = "Which statement correctly compares the cost and source code availability of Linux vs MS-DOS?",
                hi = "लिनक्स और एमएस-डॉस के लागत और सोर्स कोड उपलब्धता की सही तुलना कौन सी है?",
                gu = "Linux અને MS-DOS વચ્ચે સોર્સ કોડ અને કિંમતની સાચી સરખામણી કઈ છે?"
            ),
            options = LocalizedList(
                en = listOf("Linux is open-source and free; MS-DOS was closed-source commercial software", "Both are proprietary closed-source", "MS-DOS is open-source; Linux is expensive proprietary software", "Both require compulsory monthly subscriptions"),
                hi = listOf("लिनक्स ओपन-सोर्स और मुफ्त है; एमएस-डॉस क्लोज्ड-सोर्स व्यावसायिक सॉफ्टवेयर था", "दोनों मालिकाना क्लोज्ड-सोर्स हैं", "एमएस-डॉस ओपन सोर्स है; लिनक्स महंगा है", "दोनों के लिए मासिक शुल्क लगता है"),
                gu = listOf("Linux ઓપન સોર્સ અને મફત છે; MS-DOS ક્લોઝ્ડ સોર્સ હતું", "બંને માલિકીના સોફ્ટવેર છે", "DOS ઓપન સોર્સ છે", "બંને પેઇડ છે")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q44",
            chapterId = 4,
            question = LocalizedText(
                en = "What is the primary architectural difference between DOS and UNIX/Linux?",
                hi = "डॉस और यूनिक्स/लिनक्स के बीच मुख्य आर्किटेक्चरल अंतर क्या है?",
                gu = "DOS અને UNIX/Linux વચ્ચે મુખ્ય આર્કિટેક્ચરલ તફાવત શું છે?"
            ),
            options = LocalizedList(
                en = listOf("DOS is single-user single-tasking; UNIX/Linux are true multi-user multitasking systems", "DOS has a microkernel; Linux has no kernel", "DOS requires a mainframe; Linux runs only on calculators", "UNIX does not support files"),
                hi = listOf("डॉस सिंगल-यूजर सिंगल-टास्किंग है; यूनिक्स/लिनक्स वास्तविक मल्टी-यूजर मल्टीटास्किंग सिस्टम हैं", "डॉस में माइक्रोकर्नेल है; लिनक्स में कोई कर्नेल नहीं", "डॉस मेनफ्रेम पर चलता है", "यूनिक्स में फाइलें नहीं होतीं"),
                gu = listOf("DOS સિંગલ-યુઝર છે; જ્યારે UNIX/Linux મલ્ટી-યુઝર અને મલ્ટીટાસ્કિંગ છે", "DOS માં કર્નલ છે", "DOS માત્ર સુપરકોમ્પ્યુટરમાં ચાલે", "UNIX માં ફાઇલ નથી હોતી")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c4_q45",
            chapterId = 4,
            question = LocalizedText(
                en = "How do directory path separator slashes differ between DOS and UNIX/Linux?",
                hi = "डॉस और यूनिक्स/लिनक्स में डायरेक्टरी पाथ सेपरेटर स्लैश में क्या अंतर है?",
                gu = "DOS અને UNIX/Linux વચ્ચે ડિરેક્ટરી પાથ સ્લેશમાં શું તફાવત છે?"
            ),
            options = LocalizedList(
                en = listOf("DOS uses backslash (\\); UNIX and Linux use forward slash (/)", "DOS uses forward slash (/); UNIX uses backslash (\\)", "Both use colon (:)", "Both use asterisk (*)"),
                hi = listOf("डॉस बैकस्लैश (\\) का उपयोग करता है; यूनिक्स और लिनक्स फॉरवर्ड स्लैश (/) का उपयोग करते हैं", "डॉस फॉरवर्ड स्लैश (/) का उपयोग करता है", "दोनों कॉलन (:) का उपयोग करते हैं", "दोनों स्टार (*) का उपयोग करते हैं"),
                gu = listOf("DOS બેકસ્લેશ (\\) વાપરે છે; UNIX અને Linux ફોરવર્ડ સ્લેશ (/) વાપરે છે", "DOS ફોરવર્ડ સ્લેશ વાપરે છે", "બંને કોલન વાપરે છે", "બંને સ્ટાર વાપરે છે")
            ),
            correctOptionIndex = 0
        )
    )
}
