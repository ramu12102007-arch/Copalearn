package com.example.lesson.data

import com.example.lesson.model.*

object Chapter4Data {
    fun getChapter(): Chapter {
        val topics = listOf(
            LessonTopic(
                id = "c4_t1",
                chapterId = 4,
                topicNumber = 1,
                title = LocalizedText(
                    en = "1. Introduction to Operating Systems",
                    hi = "1. ऑपरेटिंग सिस्टम का परिचय (Introduction to Operating Systems)",
                    gu = "1. ઓપરેટિંગ સિસ્ટમનો પરિચય (Introduction to Operating Systems)"
                ),
                explanation = LocalizedText(
                    en = "An Operating System (OS) is the master system software that manages computer hardware, memory, central processing units (CPU), files, and peripheral devices while providing essential services for application software. Without an operating system, a computer is merely an inert collection of electronic components. The OS bridges the gap between hardware and user.",
                    hi = "ऑपरेटिंग सिस्टम (OS) वह मास्टर सिस्टम सॉफ्टवेयर है जो कंप्यूटर हार्डवेयर, रैम मेमोरी, सीपीयू प्रोसेसर, फाइलों और सभी इनपुट/आउटपुट उपकरणों का प्रबंधन करता है। यह यूजर और हार्डवेयर के बीच एक पुल (Interface) का कार्य करता है। बिना ऑपरेटिंग सिस्टम के कंप्यूटर केवल इलेक्ट्रॉनिक पुर्जों का ढांचा मात्र है।",
                    gu = "ઓપરેટિંગ સિસ્ટમ (OS) એ મુખ્ય સિસ્ટમ સોફ્ટવેર છે જે કોમ્પ્યુટર હાર્ડવેર, મેમરી, પ્રોસેસર અને ડિવાઇસિસનું સંચાલન કરે છે. તે વપરાશકર્તા અને હાર્ડવેર વચ્ચે સેતુરૂપ કાર્ય કરે છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Core roles: Process management, Memory management, File management, Device I/O control, and Security.",
                        "User interfaces: CLI (Command-Line Interface like DOS) vs GUI (Graphical User Interface like Windows/Linux Desktop).",
                        "Types of OS: Single-user, Multi-user, Multitasking, Real-Time (RTOS), and Distributed."
                    ),
                    hi = listOf(
                        "मुख्य कार्य: प्रोसेस प्रबंधन, मेमोरी आवंटन, फाइल सिस्टम नियंत्रण, इनपुट-आउटपुट प्रबंधन और सुरक्षा।",
                        "यूजर इंटरफेस: CLI (कमांड-लाइन जैसे DOS) और GUI (ग्राफिकल जैसे Windows और Linux Desktop)।",
                        "प्रकार: सिंगल-यूजर, मल्टी-यूजर, मल्टीटास्किंग, रीयल-टाइम (RTOS) और डिस्ट्रीब्यूटेड।"
                    ),
                    gu = listOf(
                        "મુખ્ય કાર્યો: પ્રોસેસ, મેમરી, ફાઇલ, સુરક્ષા અને ડિવાઇસ કંટ્રોલ.",
                        "ઇન્ટરફેસ: CLI (કમાન્ડ લાઇન) અને GUI (ગ્રાફિકલ).",
                        "પ્રકારો: સિંગલ-યુઝર, મલ્ટી-યુઝર, મલ્ટીટાસ્કિંગ વગેરે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "The OS acts like a school principal: coordinating classrooms (memory), allocating teachers and bells (CPU time), admitting students (processes), and keeping records (files).",
                    hi = "ऑपरेटिंग सिस्टम एक स्कूल प्रिंसिपल की तरह होता है जो कक्षाओं (मेमोरी), शिक्षकों के समय (CPU), छात्रों के प्रवेश (प्रोसेस) और रिकॉर्ड (फाइल सिस्टम) का सुचारू प्रबंधन करता है।",
                    gu = "OS એ શાળાના પ્રિન્સિપાલ જેવું છે જે તમામ વર્ગો, સમય અને સંસાધનોનું આયોજન કરે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Operating System (OS)", "ऑपरेटिंग सिस्टम (OS)", "ઓપરેટિંગ સિસ્ટમ (OS)"),
                        definition = LocalizedText(
                            "Master system software that controls all hardware and provides an execution environment for programs.",
                            "मास्टर सिस्टम सॉफ्टवेयर जो संपूर्ण हार्डवेयर को नियंत्रित करता है और प्रोग्रामों के चलने का माहौल बनाता है।",
                            "હાર્ડવેરનું સંચાલન કરતું અને એપ્લિકેશન્સ ચલાવતું મુખ્ય સિસ્ટમ સોફ્ટવેર."
                        )
                    )
                ),
                visualBadge = "settings_suggest"
            ),
            LessonTopic(
                id = "c4_t2",
                chapterId = 4,
                topicNumber = 2,
                title = LocalizedText(
                    en = "2. Introduction to DOS",
                    hi = "2. डॉस (DOS) का परिचय (Introduction to DOS)",
                    gu = "2. DOS નો પરિચય (Introduction to DOS)"
                ),
                explanation = LocalizedText(
                    en = "DOS stands for Disk Operating System. Developed and acquired by Microsoft as 86-DOS (QDOS) and branded as MS-DOS 1.0 in 1981 for the original IBM Personal Computer (IBM PC). DOS was a 16-bit, single-user, single-tasking character-mode operating system where the user commanded the computer solely by typing text instructions at the prompt.",
                    hi = "DOS का पूरा नाम डिस्क ऑपरेटिंग सिस्टम (Disk Operating System) है। माइक्रोसॉफ्ट ने 1981 में आईबीएम पीसी (IBM PC) के लिए एमएस-डॉस (MS-DOS) 1.0 लॉन्च किया था। यह 16-बिट का सिंगल-यूजर और सिंगल-टास्किंग ऑपरेटिंग सिस्टम था, जिसमें उपयोगकर्ता कीबोर्ड से टेक्स्ट कमांड टाइप करके कंप्यूटर को निर्देश देता था।",
                    gu = "DOS એટલે ડિસ્ક ઓપરેટિંગ સિસ્ટમ. માઈક્રોસોફ્ટે 1981 માં IBM PC માટે MS-DOS 1.0 રજૂ કર્યું હતું. તે સિંગલ-યુઝર અને કમાન્ડ-આધારિત સિસ્ટમ હતી."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "DOS runs on a pure Command Line Interface (CLI) without icons, windows, or compulsory mouse pointers.",
                        "Three core system startup files: IO.SYS (hardware routines), MSDOS.SYS (kernel services), and COMMAND.COM (command interpreter).",
                        "CONFIG.SYS and AUTOEXEC.BAT configured startup drivers and batch start commands."
                    ),
                    hi = listOf(
                        "डॉस पूरी तरह से कमांड लाइन इंटरफेस (CLI) पर आधारित था; इसमें कोई आइकन या विंडो नहीं थी।",
                        "तीन आवश्यक बूट फाइलें: IO.SYS (हार्डवेयर), MSDOS.SYS (कर्नेल), और COMMAND.COM (कमांड इंटरप्रेटर)।",
                        "CONFIG.SYS और AUTOEXEC.BAT सिस्टम चालू होते समय ड्राइवर और स्वचालित कमांड लोड करती थीं।"
                    ),
                    gu = listOf(
                        "DOS માં ગ્રાફિક્સ કે વિન્ડોઝ હોતી નથી, માત્ર કમાન્ડ લાઇન હોય છે.",
                        "3 મુખ્ય ફાઇલો: IO.SYS, MSDOS.SYS, અને COMMAND.COM.",
                        "CONFIG.SYS અને AUTOEXEC.BAT શરૂઆતના સેટિંગ્સ સંભાળે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "In early 1980s bank offices, accountants booted PCs with 5.25-inch floppy disks directly into the black screen 'A:\\>' DOS prompt to run spreadsheet software like Lotus 1-2-3.",
                    hi = "1980 के दशक में बैंक कर्मचारी फ्लॉपी डिस्क लगाकर कंप्यूटर चालू करते थे और काली स्क्रीन पर 'A:\\>' प्रॉम्प्ट पर कमांड लिखकर लोटस 1-2-3 सॉफ्टवेयर चलाते थे।",
                    gu = "જૂના જમાનામાં કાળી સ્ક્રીન પર ફ્લોપી ડિસ્ક વડે કમાન્ડ ટાઇપ કરીને કામ થતું હતું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("COMMAND.COM", "कमांड.कॉम (COMMAND.COM)", "COMMAND.COM"),
                        definition = LocalizedText(
                            "The default DOS command processor responsible for displaying the prompt and executing internal/external commands.",
                            "डॉस का डिफॉल्ट कमांड इंटरप्रेटर जो प्रॉम्प्ट प्रदर्शित करता है और टाइप किए गए कमांड्स को निष्पादित करता है।",
                            "DOS નો કમાન્ડ ઇન્ટરપ્રિટર જે કમાન્ડ સમજીને અમલમાં મૂકે છે."
                        )
                    )
                ),
                visualBadge = "terminal"
            ),
            LessonTopic(
                id = "c4_t3",
                chapterId = 4,
                topicNumber = 3,
                title = LocalizedText(
                    en = "3. Features and Limitations of DOS",
                    hi = "3. डॉस की विशेषताएं और सीमाएं (Features & Limitations of DOS)",
                    gu = "3. DOS ની વિશેષતાઓ અને મર્યાદાઓ (Features & Limitations)"
                ),
                explanation = LocalizedText(
                    en = "While DOS was lightweight, fast, and remarkably reliable on limited hardware, it had stark architectural limitations compared to modern operating systems. It allocated a maximum of 640 KB conventional RAM, supported only 8.3 file naming (maximum 8-character filename and 3-character extension), and could execute only one single program at a time.",
                    hi = "डॉस बहुत हल्का और कम क्षमता वाले कंप्यूटर पर भी तेज चलता था, लेकिन इसमें कई सीमाएं थीं। यह अधिकतम 640 KB पारंपरिक रैम का उपयोग कर सकता था, इसमें केवल 8.3 फाइल नेमिंग नियम था (अधिकतम 8 अक्षरों का नाम और 3 अक्षरों का एक्सटेंशन जैसे REPORT01.TXT), और यह एक समय में केवल एक ही प्रोग्राम चला सकता था।",
                    gu = "DOS ખૂબ હળવું અને ઝડપી હતું, પરંતુ તેમાં મર્યાદાઓ હતી: મહત્તમ 640 KB મેમરી, 8.3 ફાઇલ નેમિંગ નિયમ અને એક સમયે માત્ર એક જ પ્રોગ્રામ ચાલી શકતો હતો."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Single-user and Single-tasking: No true background multitasking.",
                        "640 KB conventional memory boundary restriction.",
                        "8.3 File Name format: e.g., 'STUDENT1.DAT'. No spaces or long descriptive names allowed.",
                        "No native memory protection: A crashing application could freeze the entire machine."
                    ),
                    hi = listOf(
                        "सिंगल-यूजर व सिंगल-टास्किंग: एक समय में सिर्फ एक व्यक्ति और एक ही कार्य संभव।",
                        "640 KB कन्वेंशनल मेमोरी की कड़ी सीमा।",
                        "8.3 फाइल नाम प्रारूप: जैसे 'STUDENT1.DAT'; फाइल नाम में स्पेस की अनुमति नहीं थी।",
                        "मेमोरी सुरक्षा का अभाव: किसी एक प्रोग्राम के क्रैश होने पर पूरा कंप्यूटर हैंग हो जाता था।"
                    ),
                    gu = listOf(
                        "સિંગલ-યુઝર અને સિંગલ-ટાસ્કિંગ.",
                        "640 KB મેમરીની મર્યાદા.",
                        "8.3 ફાઇલ નેમ ફોર્મેટ (જેમ કે MYFILE01.TXT).",
                        "મેમરી પ્રોટેક્શનનો અભાવ."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "In DOS, if you were printing a 50-page document, you had to wait idle until printing finished before you could type a single word in another program.",
                    hi = "डॉस में अगर आप 50 पेज का प्रिंट निकाल रहे होते थे, तो जब तक प्रिंटिंग पूरी न हो जाए, आप दूसरा कोई भी काम नहीं कर सकते थे।",
                    gu = "પ્રિન્ટિંગ ચાલુ હોય ત્યારે અન્ય કોઈપણ કામ થઈ શકતું નહોતું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("8.3 Filename Convention", "8.3 फाइल नेम नियम", "8.3 ફાઇલ નેમ નિયમ"),
                        definition = LocalizedText(
                            "Legacy file naming standard requiring a maximum 8 character base name and 3 character extension separated by a dot.",
                            "फाइल नामकरण का पुराना नियम जिसमें अधिकतम 8 अक्षर का नाम और 3 अक्षर का एक्सटेंशन बिंदु से अलग होता था।",
                            "ફાઇલ નામમાં વધુમાં વધુ 8 અક્ષરો અને 3 અક્ષરનું એક્સટેન્શન રાખવાનો નિયમ."
                        )
                    )
                ),
                visualBadge = "block"
            ),
            LessonTopic(
                id = "c4_t4",
                chapterId = 4,
                topicNumber = 4,
                title = LocalizedText(
                    en = "4. DOS Command Prompt",
                    hi = "4. डॉस कमांड प्रॉम्प्ट (DOS Command Prompt)",
                    gu = "4. DOS કમાન્ડ પ્રોમ્પ્ટ (DOS Command Prompt)"
                ),
                explanation = LocalizedText(
                    en = "The Command Prompt is the textual indicator on screen signaling that the command processor is ready to accept user input. A prompt like 'C:\\>' informs the user that Drive C: is active and the current location is the root directory '\\'. You type your instruction and press Enter to execute it.",
                    hi = "कमांड प्रॉम्प्ट स्क्रीन पर दिखने वाला वह टेक्स्ट सूचक है जो यह बताता है कि सिस्टम यूजर के निर्देश प्राप्त करने के लिए तैयार है। जैसे 'C:\\>' यह दर्शाता है कि सक्रिय ड्राइव C: है और वर्तमान डायरेक्टरी रूट डायरेक्टरी '\\' है। निर्देश लिखने के बाद Enter दबाया जाता है।",
                    gu = "કમાન્ડ પ્રોમ્પ્ટ એ સ્ક્રીન પર દેખાતી જગ્યા છે જ્યાં કમાન્ડ લખી શકાય છે. જેમ કે 'C:\\>' દર્શાવે છે કે C: ડ્રાઇવ ખુલેલી છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Drive letters: A: and B: were reserved for Floppy drives; C: for primary Hard Disk.",
                        "Drive switching: Type the target drive letter followed by colon and hit Enter (e.g., 'D:' moves to drive D).",
                        "Prompt customization: The command 'PROMPT \$P\$G' displays the current drive path followed by '>'."
                    ),
                    hi = listOf(
                        "ड्राइव अक्षर: A: और B: फ्लॉपी ड्राइव के लिए आरक्षित थे; C: मुख्य हार्ड डिस्क होती है।",
                        "ड्राइव बदलना: ड्राइव का अक्षर लिखकर कॉलन (:) लगाएं और Enter दबाएं (जैसे 'D:')।",
                        "'PROMPT \$P\$G' कमांड प्रॉम्प्ट को वर्तमान पाथ और ग्रेटर दैन चिह्न में बदलता है।"
                    ),
                    gu = listOf(
                        "A: અને B: ફ્લોપી માટે, C: હાર્ડ ડિસ્ક માટે.",
                        "ડ્રાઇવ બદલવા 'D:' લખી Enter દબાવો.",
                        "PROMPT કમાન્ડથી પ્રોમ્પ્ટ બદલી શકાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Typing 'cmd' into Windows Run box opens the modern Command Prompt window displaying 'C:\\Users\\Student> _' with a blinking underscore cursor.",
                    hi = "विंडोज में Win + R दबाकर 'cmd' टाइप करते ही काली विंडो खुलती है जिसमें 'C:\\Users\\Student>' प्रॉम्प्ट टिमटिमाता दिखता है।",
                    gu = "વિન્ડોઝમાં 'cmd' ટાઇપ કરવાથી કમાન્ડ પ્રોમ્પ્ટ ખુલે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Prompt", "प्रॉम्प्ट (Prompt)", "પ્રોમ્પ્ટ (Prompt)"),
                        definition = LocalizedText(
                            "A symbol or character sequence on a display screen that indicates the computer is waiting for input.",
                            "स्क्रीन पर दिखने वाला प्रतीक जो दर्शाता है कि कंप्यूटर निर्देश टाइप करने की प्रतीक्षा कर रहा है।",
                            "કમ્પ્યુટર ઇનપુટ સ્વીકારવા તૈયાર છે તે દર્શાવતું ચિહ્ન."
                        )
                    )
                ),
                visualBadge = "code"
            ),
            LessonTopic(
                id = "c4_t5",
                chapterId = 4,
                topicNumber = 5,
                title = LocalizedText(
                    en = "5. Internal and External DOS Commands",
                    hi = "5. इंटरनल और एक्सटर्नल डॉस कमांड (Internal & External Commands)",
                    gu = "5. ઇન્ટર્નલ અને એક્સટર્નલ કમાન્ડ્સ (Internal & External Commands)"
                ),
                explanation = LocalizedText(
                    en = "DOS commands are strictly classified into two categories: Internal and External. Internal commands are built into COMMAND.COM and loaded into RAM at boot time, executing instantly without disk access. External commands are standalone executable files (.COM, .EXE, .BAT) residing on disk that require loading into memory upon invocation.",
                    hi = "डॉस कमांड्स को दो श्रेणियों में बांटा गया है: 1. इंटरनल (आंतरिक) कमांड: ये COMMAND.COM के अंदर समाहित होते हैं और कंप्यूटर बूट होते ही सीधे रैम (RAM) में लोड हो जाते हैं। इन्हें चलाने के लिए डिस्क ढूंढने की जरूरत नहीं होती (जैसे CLS, DIR, DATE, TIME, COPY)। 2. एक्सटर्नल (बाहरी) कमांड: ये अलग फाइलों (.EXE, .COM) के रूप में डिस्क पर मौजूद होते हैं (जैसे FORMAT, CHKDSK, ATTRIB, XCOPY)।",
                    gu = "DOS કમાન્ડ્સ બે પ્રકારના હોય છે: 1. ઇન્ટર્નલ કમાન્ડ્સ: જે COMMAND.COM સાથે RAM માં લોડ થાય છે (જેમ કે CLS, DIR). 2. એક્સટર્નલ કમાન્ડ્સ: જે ડિસ્ક પર અલગ ફાઇલ તરીકે હોય છે (જેમ કે FORMAT, CHKDSK)."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Internal: Reside inside RAM (COMMAND.COM). Examples: CLS, DIR, DATE, TIME, MD, CD, RD, DEL, REN, COPY, TYPE, VOL, VER.",
                        "External: Reside on Disk as executable files. Examples: FORMAT.COM, CHKDSK.EXE, ATTRIB.EXE, DISKCOPY.COM, TREE.COM, XCOPY.EXE.",
                        "If COMMAND.COM is present in RAM, internal commands will work even if the hard drive is unplugged."
                    ),
                    hi = listOf(
                        "इंटरनल: सीधे रैम (RAM) में होते हैं। उदाहरण: CLS, DIR, DATE, TIME, MD, CD, RD, DEL, REN, COPY, TYPE।",
                        "एक्सटर्नल: डिस्क पर अलग फाइलों के रूप में होते हैं। उदाहरण: FORMAT, CHKDSK, ATTRIB, XCOPY, TREE।",
                        "इंटरनल कमांड हमेशा और तुरंत चलते हैं, जबकि एक्सटर्नल कमांड के लिए संबंधित फाइल का डिस्क पर होना आवश्यक है।"
                    ),
                    gu = listOf(
                        "ઇન્ટર્નલ: RAM માં COMMAND.COM સાથે સંગ્રહિત (CLS, DIR, DATE, COPY).",
                        "એક્સટર્નલ: ડિસ્ક પર અલગ ફાઇલો તરીકે (FORMAT, CHKDSK, ATTRIB).",
                        "ઇન્ટર્નલ કમાન્ડ્સ વધુ ઝડપી હોય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Typing 'CLS' clears the screen instantaneously because it's resident in memory. Typing 'CHKDSK' pauses for a fraction of a second while the hard disk spins up and reads CHKDSK.EXE.",
                    hi = "CLS टाइप करते ही स्क्रीन तुरंत साफ हो जाती है क्योंकि वह मेमोरी में पहले से है, जबकि CHKDSK चलाने पर डिस्क से फाइल लोड होने में एक क्षण लगता है।",
                    gu = "CLS તરત સ્ક્રીન સાફ કરે છે, જ્યારે CHKDSK ફાઇલ ડિસ્કમાંથી વાંચવામાં આવે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Internal Command", "इंटरनल कमांड (Internal Command)", "ઇન્ટર્નલ કમાન્ડ"),
                        definition = LocalizedText(
                            "A command built directly into the operating system's primary shell interpreter and retained in RAM.",
                            "ऑपरेटिंग सिस्टम के मुख्य शेल (COMMAND.COM) में अंतर्निहित कमांड जो सदैव रैम में उपलब्ध रहता है।",
                            "મુખ્ય ઇન્ટરપ્રિટરમાં રહેલો અને RAM માં રહેતો કમાન્ડ."
                        )
                    )
                ),
                visualBadge = "storage"
            ),
            LessonTopic(
                id = "c4_t6",
                chapterId = 4,
                topicNumber = 6,
                title = LocalizedText(
                    en = "6. Important DOS Commands and Their Uses",
                    hi = "6. महत्वपूर्ण डॉस कमांड और उनके उपयोग (Important DOS Commands)",
                    gu = "6. મહત્વપૂર્ણ DOS કમાન્ડ્સ અને ઉપયોગો (Important DOS Commands)"
                ),
                explanation = LocalizedText(
                    en = "ITI COPA students must master critical practical DOS commands: DIR (lists files and folders), CD/CHDIR (changes directory), MD/MKDIR (creates new directory), RD/RMDIR (removes empty directory), COPY (copies files), DEL/ERASE (deletes files), ATTRIB (modifies Read-Only, Hidden, System, Archive file attributes), CHKDSK (checks disk integrity), and FORMAT (formats a disk drive).",
                    hi = "आईटीआई कोपा के लिए आवश्यक प्रमुख डॉस कमांड: 1. DIR: फाइलों की सूची देखना। 2. MD / MKDIR: नया फोल्डर (डायरेक्टरी) बनाना। 3. CD: डायरेक्टरी बदलना। 4. RD: खाली डायरेक्टरी हटाना। 5. COPY: फाइल की प्रतिलिपि बनाना। 6. DEL: फाइल मिटाना। 7. ATTRIB: फाइल के गुण (Read-Only, Hidden, System, Archive) बदलना। 8. CHKDSK: डिस्क की जांच करना। 9. FORMAT: डिस्क को फॉर्मेट करना।",
                    gu = "મહત્વપૂર્ણ DOS કમાન્ડ્સ: DIR (યાદી જોવી), CD (ડિરેક્ટરી બદલવી), MD (નવું ફોલ્ડર), RD (ફોલ્ડર ડિલીટ), COPY (કોપી કરવી), DEL (ફાઇલ કાઢી નાખવી), ATTRIB (પરવાનગીઓ બદલવી), CHKDSK (ડિસ્ક તપાસવી), FORMAT (ફોર્મેટ કરવું)."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Syntax of MD: MD COPA creates directory named COPA.",
                        "Syntax of CD: CD COPA enters directory; CD.. moves up one parent level; CD\\ jumps to drive root.",
                        "Syntax of COPY: COPY CON filename.txt creates a file directly from keyboard (save with Ctrl+Z or F6).",
                        "Syntax of ATTRIB: ATTRIB +H +R myfile.txt sets Hidden and Read-Only; ATTRIB -H -R removes them.",
                        "Syntax of DEL: DEL filename.txt removes a file. DEL *.* deletes all files in directory."
                    ),
                    hi = listOf(
                        "MD COPA: COPA नाम की नई डायरेक्टरी बनाता है।",
                        "CD COPA: डायरेक्टरी में प्रवेश करता है; CD.. एक कदम पीछे आता है; CD\\ सीधे रूट डायरेक्टरी पर जाता है।",
                        "COPY CON demo.txt: कीबोर्ड से सीधे नई टेक्स्ट फाइल बनाने हेतु (Ctrl+Z या F6 से सहेजें)।",
                        "ATTRIB +R +H file.txt: फाइल को Read-Only और Hidden (छिपी हुई) बनाता है (-R -H से हटाते हैं)।",
                        "DEL file.txt: फाइल को हमेशा के लिए हटा देता है।"
                    ),
                    gu = listOf(
                        "MD: નવું ફોલ્ડર બનાવવા.",
                        "CD: ફોલ્ડરમાં જવા (CD.. પાછા આવવા).",
                        "COPY CON: નવી ફાઇલ બનાવવા (Ctrl+Z થી સેવ).",
                        "ATTRIB: ફાઇલ છુપાવવા કે રીડ-ઓન્લી કરવા.",
                        "DEL: ફાઇલ ડિલીટ કરવા."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Creating a test student file using 'COPY CON test.txt', typing two sentences, pressing F6 then Enter, and then protecting it from accidental deletion with 'ATTRIB +R test.txt'.",
                    hi = "'COPY CON test.txt' लिखकर दो लाइन टाइप करना, F6 दबाकर सेव करना, फिर 'ATTRIB +R test.txt' लगाकर उसे सुरक्षित करना ताकि कोई उसे डिलीट न कर सके।",
                    gu = "COPY CON થી ફાઇલ બનાવીને ATTRIB +R થી તેને સુરક્ષિત કરવી."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("ATTRIB", "एट्रिब (ATTRIB)", "ATTRIB"),
                        definition = LocalizedText(
                            "DOS utility command used to display or modify the Read-only, Archive, System, and Hidden attributes of files.",
                            "फाइलों के रीड-ओनली, हिडन, सिस्टम और आर्काइव गुणों को देखने या बदलने वाला कमांड।",
                            "ફાઇલના ગુણધર્મો (Hidden, Read-Only વગેરે) સેટ કરતો કમાન્ડ."
                        )
                    )
                ),
                visualBadge = "fact_check"
            ),
            LessonTopic(
                id = "c4_t7",
                chapterId = 4,
                topicNumber = 7,
                title = LocalizedText(
                    en = "7. Introduction to UNIX",
                    hi = "7. यूनिक्स (UNIX) का परिचय (Introduction to UNIX)",
                    gu = "7. UNIX નો પરિચય (Introduction to UNIX)"
                ),
                explanation = LocalizedText(
                    en = "UNIX is a robust, multi-user, multitasking operating system originally developed at AT&T Bell Laboratories in 1969 by legendary computer scientists Ken Thompson, Dennis Ritchie, Brian Kernighan, and Douglas McIlroy. Originally written in assembly language, it was rewritten in 1973 in the C programming language by Dennis Ritchie, making UNIX universally portable across diverse computer architectures.",
                    hi = "यूनिक्स (UNIX) एक शक्तिशाली, मल्टी-यूजर और मल्टीटास्किंग ऑपरेटिंग सिस्टम है, जिसे 1969 में AT&T बेल लैबोरेट्रीज में केन थॉम्पसन, डेनिस रिची और उनके साथियों द्वारा विकसित किया गया था। 1973 में डेनिस रिची ने इसे 'C भाषा' में दोबारा लिखा, जिसके कारण यूनिक्स किसी भी प्रकार के कंप्यूटर हार्डवेयर पर आसानी से चलने योग्य (Portable) बन गया।",
                    gu = "UNIX એ 1969 માં AT&T બેલ લેબ્સમાં કેન થોમ્પસન અને ડેનિસ રિચી દ્વારા વિકસાવવામાં આવેલી મલ્ટી-યુઝર અને મલ્ટીટાસ્કિંગ સિસ્ટમ છે. 1973 માં તેને C ભાષામાં ફરીથી લખવામાં આવી હતી."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Invented in 1969 at AT&T Bell Labs; rewritten in C in 1973.",
                        "True Multi-user: Multiple users access the central server simultaneously via terminals.",
                        "True Multitasking: Multiple processes execute concurrently with preemptive scheduling.",
                        "Core Unix Philosophy: 'Write programs that do one thing and do it well. Write programs to work together.'"
                    ),
                    hi = listOf(
                        "1969 में बेल लैब्स में आविष्कार; 1973 में डेनिस रिची द्वारा C भाषा में पुनर्लेखन।",
                        "मल्टी-यूजर: कई उपयोगकर्ता एक साथ टर्मिनलों के माध्यम से सर्वर से जुड़कर काम कर सकते हैं।",
                        "मल्टीटास्किंग: कई प्रोग्राम एक साथ सुरक्षित रूप से चलते हैं।",
                        "यूनिक्स दर्शन: 'ऐसा छोटा प्रोग्राम बनाएं जो केवल एक काम करे लेकिन श्रेष्ठ तरीके से करे, और दूसरे प्रोग्रामों से जुड़ सके।'"
                    ),
                    gu = listOf(
                        "1969 માં શોધ અને 1973 માં C ભાષામાં પુનર્લેખન.",
                        "મલ્ટી-યુઝર અને મલ્ટીટાસ્કિંગ ક્ષમતા.",
                        "દરેક કાર્ય માટે નાનો અને કાર્યક્ષમ પ્રોગ્રામ રાખવાનો સિદ્ધાંત."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Modern internet infrastructure, telecom networks, and university mainframes are founded directly on UNIX systems powering non-stop operations for decades.",
                    hi = "इंटरनेट के बड़े वेब सर्वर, दूरसंचार नेटवर्क और रेलवे आरक्षण प्रणाली दशकों से यूनिक्स सिस्टम की अटूट स्थिरता पर निर्भर हैं।",
                    gu = "બેંકો અને રેલવેના મોટા સર્વર્સ UNIX પર આધારિત હોય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Portability", "पोर्टेबिलिटी (Portability)", "પોર્ટેબિલિટી (Portability)"),
                        definition = LocalizedText(
                            "The capability of software to be compiled and executed across different hardware processor platforms without total rewrite.",
                            "सॉफ्टवेयर की वह क्षमता जिसके द्वारा वह बिना दोबारा लिखे विभिन्न कंपनियों के कंप्यूटरों पर चल सकता है।",
                            "કોઈપણ હાર્ડવેર પર સોફ્ટવેર સરળતાથી ચલાવી શકવાની ક્ષમતા."
                        )
                    )
                ),
                visualBadge = "lan"
            ),
            LessonTopic(
                id = "c4_t8",
                chapterId = 4,
                topicNumber = 8,
                title = LocalizedText(
                    en = "8. Features and Architecture of UNIX",
                    hi = "8. यूनिक्स की विशेषताएं और आर्किटेक्चर (UNIX Architecture)",
                    gu = "8. UNIX ની વિશેષતાઓ અને આર્કિટેક્ચર (UNIX Architecture)"
                ),
                explanation = LocalizedText(
                    en = "UNIX architecture is constructed in concentric layers: 1. Hardware at the center, 2. Kernel directly managing the hardware (CPU scheduler, virtual memory, device drivers), 3. Shell wrapping the kernel as an interactive command interpreter and scripting environment, and 4. Application Programs & Utilities (editors, compilers) used by end users.",
                    hi = "यूनिक्स का आर्किटेक्चर चार संकेंद्रित परतों (Concentric Layers) में बना है: 1. हार्डवेयर (सबसे अंदर), 2. कर्नेल (Kernel): ऑपरेटिंग सिस्टम का मुख्य हृदय जो हार्डवेयर, मेमोरी और प्रोसेस को सीधे नियंत्रित करता है, 3. शेल (Shell): यूजर और कर्नेल के बीच का कमांड इंटरप्रेटर (जैसे Bourne Shell 'sh', Bash, C Shell 'csh'), 4. एप्लिकेशन्स और यूटिलिटी टूल्स (बाहरी स्तर)।",
                    gu = "UNIX નું આર્કિટેક્ચર 4 લેયર્સમાં વહેંચાયેલું છે: 1. હાર્ડવેર, 2. કર્નલ (Kernel - મુખ્ય કેન્દ્ર), 3. શેલ (Shell - કમાન્ડ ઇન્ટરપ્રિટર), 4. એપ્લિકેશન્સ."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Kernel: The privileged master core running in system space, managing CPU scheduling, memory, and devices.",
                        "Shell: The command interpreter bridging the human user and the Kernel. Prompts include '$' (regular user) and '#' (root superuser).",
                        "Everything in UNIX is treated either as a File or as a Process (even hardware devices are treated as files in /dev).",
                        "Pipes (|) and Redirection (<, >) allow connecting the output of one tool into the input of another."
                    ),
                    hi = listOf(
                        "कर्नेल (Kernel): सिस्टम का मुख्य नियंत्रक जो सीधे हार्डवेयर और मेमोरी का प्रबंधन करता है।",
                        "शेल (Shell): कमांड इंटरप्रेटर जो यूजर से निर्देश लेकर कर्नेल तक पहुंचाता है। सामान्य यूजर के लिए '$' और सुपरयूजर (Root) के लिए '#' प्रॉम्प्ट होता है।",
                        "यूनिक्स में प्रत्येक वस्तु या तो एक 'फाइल' होती है या एक 'प्रोसेस' (हार्डवेयर भी /dev में फाइल माने जाते हैं)।",
                        "पाइप (|) के माध्यम से एक प्रोग्राम का आउटपुट दूसरे प्रोग्राम का इनपुट बन जाता है।"
                    ),
                    gu = listOf(
                        "કર્નલ: સિસ્ટમનું હૃદય જે હાર્ડવેરને કંટ્રોલ કરે છે.",
                        "શેલ: વપરાશકર્તા પાસેથી કમાન્ડ લઈને કર્નલને આપે છે (સામાન્ય વપરાશકર્તા માટે $, રૂટ માટે #).",
                        "UNIX માં બધું જ કાં તો ફાઇલ છે અથવા પ્રોસેસ છે.",
                        "પાઇપ (|) વડે કમાન્ડ્સને એકબીજા સાથે જોડી શકાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Using the UNIX pipe command 'cat names.txt | sort | uniq' takes a messy list, sorts it alphabetically, and filters out duplicates in a single unified stream.",
                    hi = "'cat names.txt | sort | uniq' कमांड चलाकर एक अव्यवस्थित फाइल को वर्णमाला क्रम में लगाना और उसमें से दोहरे नामों को एक सेकंड में हटा देना।",
                    gu = "પાઇપ લાઇન વડે એક ફાઇલને શોર્ટ કરીને ડુપ્લીકેટ નામ દૂર કરવા."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Kernel", "कर्नेल (Kernel)", "કર્નલ (Kernel)"),
                        definition = LocalizedText(
                            "The essential foundational core of an operating system responsible for direct hardware management, process control, and memory allocation.",
                            "ऑपरेटिंग सिस्टम का वह केंद्रीय भाग जो सीधे हार्डवेयर नियंत्रण, प्रोसेस शेड्यूलिंग और मेमोरी प्रबंधन के लिए उत्तरदायी होता है।",
                            "ઓપરેટિંગ સિસ્ટમનું મુખ્ય કેન્દ્ર જે મેમરી અને પ્રોસેસર સંભાળે છે."
                        )
                    )
                ),
                visualBadge = "layers"
            ),
            LessonTopic(
                id = "c4_t9",
                chapterId = 4,
                topicNumber = 9,
                title = LocalizedText(
                    en = "9. UNIX File System and Directory Structure",
                    hi = "9. यूनिक्स फाइल सिस्टम और डायरेक्टरी संरचना (UNIX File System)",
                    gu = "9. UNIX ફાઇલ સિસ્ટમ અને ડિરેક્ટરી માળખું (UNIX File System)"
                ),
                explanation = LocalizedText(
                    en = "UNIX uses a unified hierarchical, tree-structured directory system. Unlike Windows which uses drive letters like C: and D:, UNIX has a single master root directory denoted by a forward slash '/'. All storage devices, drives, and directories branch outward from this single root.",
                    hi = "यूनिक्स में एक पदानुक्रमित (Hierarchical) वृक्ष के समान डायरेक्टरी संरचना होती है। विंडोज की तरह इसमें C: या D: जैसे ड्राइव लेटर नहीं होते, बल्कि सभी फाइलों और स्टोरेज ड्राइव्स का शीर्ष बिंदु केवल एक फॉरवर्ड स्लैश '/' (रूट डायरेक्टरी) होता है।",
                    gu = "UNIX માં ઝાડ જેવું માળખું (Tree Structure) હોય છે. તેમાં C: કે D: ડ્રાઇવ નથી હોતી, પરંતુ સૌથી ઉપર મુખ્ય રૂટ ડિરેક્ટરી '/' (Forward Slash) હોય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Root directory is represented by a single forward slash: '/'.",
                        "/bin: Essential user binary command executables (ls, cp, rm, mv).",
                        "/sbin: System administrative binaries meant for superuser/root.",
                        "/etc: Host-specific system-wide configuration files.",
                        "/dev: Device special files representing disks, mice, terminals.",
                        "/home: User personal home directories (e.g., /home/student).",
                        "/tmp: Temporary files cleared upon reboot."
                    ),
                    hi = listOf(
                        "रूट (Root) डायरेक्टरी का प्रतीक केवल एक स्लैश '/' होता है।",
                        "/bin: सभी आवश्यक कमांड टूल्स (जैसे ls, cp, rm, cat)।",
                        "/sbin: सिस्टम प्रशासक (Root) के प्रबंधन टूल्स।",
                        "/etc: सिस्टम की समस्त सेटिंग्स व कॉन्फ़िगरेशन फाइलें।",
                        "/dev: हार्डवेयर उपकरणों (माउस, हार्ड डिस्क, स्क्रीन) की फाइलें।",
                        "/home: उपयोगकर्ताओं के निजी दस्तावेज (जैसे /home/student)।",
                        "/tmp: अस्थायी फाइलें जो सिस्टम रीस्टार्ट होने पर हट जाती हैं।"
                    ),
                    gu = listOf(
                        "રૂટ ડિરેક્ટરીનું ચિહ્ન: '/'.",
                        "/bin: સામાન્ય કમાન્ડ્સ (ls, cp).",
                        "/etc: સિસ્ટમ સેટિંગ્સ ફાઇલો.",
                        "/dev: ડિવાઇસ ફાઇલો.",
                        "/home: યુઝરનું અંગત ફોલ્ડર.",
                        "/tmp: કામચલાઉ ફાઇલો."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "When student 'amit' logs into a UNIX computer, his working directory is automatically set to '/home/amit' where he has complete read, write, and execute permissions.",
                    hi = "जब 'अमित' नाम का छात्र यूनिक्स कंप्यूटर में लॉगिन करता है, तो उसका कार्यक्षेत्र '/home/amit' होता है जहां वह अपनी फाइलें सुरक्षित रख सकता है।",
                    gu = "લૉગિન થતાં જ વપરાશકર્તા પોતાના '/home/username' ફોલ્ડરમાં પહોંચે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Root Directory (/)", "रूट डायरेक्टरी (/)", "રૂટ ડિરેક્ટરી (/)"),
                        definition = LocalizedText(
                            "The single top-level directory in the UNIX/Linux hierarchical file system from which all subdirectories originate.",
                            "यूनिक्स/लिनक्स फाइल सिस्टम की सर्वोच्च डायरेक्टरी जिससे सभी अन्य डायरेक्टरी और फाइलें निकलती हैं।",
                            "UNIX ની સૌથી મુખ્ય ટોચની ડિરેક્ટરી."
                        )
                    )
                ),
                visualBadge = "account_tree"
            ),
            LessonTopic(
                id = "c4_t10",
                chapterId = 4,
                topicNumber = 10,
                title = LocalizedText(
                    en = "10. Introduction to Linux",
                    hi = "10. लिनक्स (Linux) का परिचय (Introduction to Linux)",
                    gu = "10. Linux નો પરિચય (Introduction to Linux)"
                ),
                explanation = LocalizedText(
                    en = "Linux is a free, open-source, UNIX-like operating system kernel created in 1991 by Linus Torvalds, then a computer science student at the University of Helsinki, Finland. Linus wanted an affordable UNIX on his personal Intel 386 computer. Combined with the free GNU operating system tools created by Richard Stallman's Free Software Foundation, it became the complete GNU/Linux operating system.",
                    hi = "लिनक्स (Linux) एक स्वतंत्र, ओपन-सोर्स और यूनिक्स जैसा ऑपरेटिंग सिस्टम है, जिसे 1991 में फिनलैंड के 21 वर्षीय छात्र लाइनस टॉर्वाल्ड्स (Linus Torvalds) ने बनाया था। लाइनस अपने पर्सनल कंप्यूटर पर एक मुफ्त यूनिक्स जैसा सिस्टम चाहते थे। जब इस लिनक्स कर्नेल को रिचर्ड स्टॉलमैन के GNU प्रोजेक्ट के मुफ्त टूल्स के साथ जोड़ा गया, तो संपूर्ण GNU/Linux ऑपरेटिंग सिस्टम बना।",
                    gu = "Linux એ 1991 માં ફિનલેન્ડના વિદ્યાર્થી લાઇનસ ટોર્વાલ્ડ્સે બનાવેલું ઓપન-સોર્સ ઓપરેટિંગ સિસ્ટમ કર્નલ છે. તે યુનિક્સ જેવું જ છે અને સંપૂર્ણપણે મફત ઉપલબ્ધ છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Created by Linus Torvalds in September 1991.",
                        "Mascot: Tux the cheerful Penguin.",
                        "License: GNU General Public License (GPL) ensuring source code is publicly accessible and editable by anyone worldwide.",
                        "Powers 100% of the world's top 500 supercomputers, the majority of cloud servers, and Android smartphones."
                    ),
                    hi = listOf(
                        "सितंबर 1991 में लाइनस टॉर्वाल्ड्स द्वारा निर्माण।",
                        "आधिकारिक शुभंकर (Mascot): 'टक्स' (Tux) पेंगुइन।",
                        "लाइसेंस: GNU जनरल पब्लिक लाइसेंस (GPL) - इसका कोड दुनिया में कोई भी मुफ्त में देख और सुधार सकता है।",
                        "दुनिया के शीर्ष 500 सुपरकंप्यूटर, अधिकांश इंटरनेट वेब सर्वर और आपके हाथ का एंड्रॉइड फोन लिनक्स कर्नेल पर ही चलते हैं।"
                    ),
                    gu = listOf(
                        "1991 માં લાઇનસ ટોર્વાલ્ડ્સ દ્વારા નિર્માણ.",
                        "પ્રતીક: 'ટક્સ' પેંગ્વિન.",
                        "લાઇસન્સ: GNU GPL (ઓપન સોર્સ).",
                        "સુપરકોમ્પ્યુટર્સ અને એન્ડ્રોઇડ ફોનમાં Linux વપરાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Every time you use Google Search, stream YouTube, or use an Android phone, your requests are processed by high-performance Linux kernel servers.",
                    hi = "जब भी आप गूगल पर कुछ खोजते हैं, यूट्यूब वीडियो देखते हैं, या एंड्रॉइड फोन चलाते हैं, तो बैकग्राउंड में लिनक्स सिस्टम ही काम कर रहा होता है।",
                    gu = "ગૂગલ, યુટ્યુબ અને સ્માર્ટફોન બેકગ્રાઉન્ડમાં Linux પર ચાલે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Open Source", "ओपन सोर्स (Open Source)", "ઓપન સોર્સ (Open Source)"),
                        definition = LocalizedText(
                            "Software whose underlying programming source code is freely published, allowing anyone to study, modify, and distribute it.",
                            "वह सॉफ्टवेयर जिसका मूल प्रोग्रामिंग कोड सभी के लिए मुफ्त उपलब्ध होता है जिसे कोई भी देख, सुधार और बांट सकता है।",
                            "જે સોફ્ટવેરનો સોર્સ કોડ મુક્તપણે ઉપલબ્ધ હોય અને તેમાં સુધારો કરી શકાતો હોય."
                        )
                    )
                ),
                visualBadge = "public"
            ),
            LessonTopic(
                id = "c4_t11",
                chapterId = 4,
                topicNumber = 11,
                title = LocalizedText(
                    en = "11. Features and Distributions of Linux",
                    hi = "11. लिनक्स की विशेषताएं और डिस्ट्रिब्यूशन्स (Linux Features & Distros)",
                    gu = "11. Linux ની વિશેષતાઓ અને ડિસ્ટ્રિબ્યુશન્સ (Linux Distros)"
                ),
                explanation = LocalizedText(
                    en = "Because Linux is open source, various companies and communities bundle the Linux Kernel with distinct package managers, desktop GUIs, and software suites into complete ready-to-install packages called Distributions ('Distros'). Renowned distributions include Ubuntu, Linux Mint, Debian, Red Hat Enterprise Linux (RHEL), Fedora, CentOS, and Kali Linux.",
                    hi = "लिनक्स ओपन सोर्स होने के कारण विभिन्न कंपनियों और समुदायों ने लिनक्स कर्नेल के साथ अलग-अलग ग्राफिकल इंटरफेस और सॉफ्टवेयर मिलाकर पूर्ण ऑपरेटिंग सिस्टम पैकेज तैयार किए हैं, जिन्हें 'डिस्ट्रिब्यूशन' या 'डिस्ट्रो' (Distros) कहा जाता है। प्रमुख डिस्ट्रो: उबंटू (Ubuntu - सबसे लोकप्रिय), डेबियन (Debian), रेड हैट (RHEL), फेडोरा (Fedora), और काली लिनक्स (Kali - साइबर सुरक्षा हेतु)।",
                    gu = "Linux કર્નલ સાથે વિવિધ સોફ્ટવેર જોડીને બનાવેલા પેકેજને 'ડિસ્ટ્રિબ્યુશન' (Distro) કહેવાય છે. જેમ કે Ubuntu, Linux Mint, Red Hat, Debian અને Kali Linux."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Package Management formats: Debian-family uses .deb (managed by apt), Red Hat-family uses .rpm (managed by dnf/yum).",
                        "Ubuntu: Most popular beginner-friendly distro, developed by Canonical.",
                        "Kali Linux: Tailored specifically for IT security auditing and penetration testing.",
                        "High security: Robust user privilege isolation prevents widespread malware infection."
                    ),
                    hi = listOf(
                        "पैकेज मैनेजमेंट: उबंटू/डेबियन में .deb फाइलें (apt द्वारा), रेड हैट में .rpm फाइलें (dnf/yum द्वारा)।",
                        "उबंटू (Ubuntu): शुरुआती सीखने वालों के लिए सबसे सरल और सुंदर डिस्ट्रो।",
                        "काली लिनक्स (Kali Linux): साइबर सुरक्षा और हैकिंग सीखने के लिए विशेष रूप से तैयार।",
                        "उच्च सुरक्षा: लिनक्स में बिना पासवर्ड (root अनुमति) के कोई वायरस या मैलवेयर स्वतः इंस्टॉल नहीं हो सकता।"
                    ),
                    gu = listOf(
                        "પેકેજ ફોર્મેટ: .deb (Ubuntu માં) અને .rpm (Red Hat માં).",
                        "Ubuntu: શીખવા માટે સૌથી સરળ.",
                        "Kali Linux: સાયબર સિક્યોરિટી માટે.",
                        "ઉચ્ચ સુરક્ષા: વાયરસનો ભય નહિવત હોય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "ITI COPA computer labs across India install Ubuntu Linux dual-booted alongside Windows to teach free software and shell scripting.",
                    hi = "आईटीआई कोपा लैब में कंप्यूटरों पर विंडोज के साथ-साथ उबंटू लिनक्स इंस्टॉल किया जाता है ताकि छात्र फ्री सॉफ्टवेयर और कमांड सीख सकें।",
                    gu = "ITI લેબમાં ફ્રી સોફ્ટવેર શીખવા માટે Ubuntu ઇન્સ્ટોલ કરવામાં આવે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Distribution (Distro)", "डिस्ट्रिब्यूशन / डिस्ट्रो", "ડિસ્ટ્રિબ્યુશન (Distro)"),
                        definition = LocalizedText(
                            "A complete packaged operating system built on the Linux kernel with specific tools, utilities, and desktop interfaces.",
                            "लिनक्स कर्नेल पर आधारित संपूर्ण तैयार ऑपरेटिंग सिस्टम जिसमें टूल्स, यूटिलिटी और ग्राफिक्स शामिल होते हैं।",
                            "Linux કર્નલ આધારિત સોફ્ટવેર અને ટૂલ્સનું સંપૂર્ણ ઓપરેટિંગ સિસ્ટમ પેકેજ."
                        )
                    )
                ),
                visualBadge = "apps"
            ),
            LessonTopic(
                id = "c4_t12",
                chapterId = 4,
                topicNumber = 12,
                title = LocalizedText(
                    en = "12. Linux Desktop Environment",
                    hi = "12. लिनक्स डेस्कटॉप वातावरण (Linux Desktop Environment)",
                    gu = "12. Linux ડેસ્કટોપ એન્વાયર્નમેન્ટ (Linux Desktop Environment)"
                ),
                explanation = LocalizedText(
                    en = "Unlike Windows where the graphical interface is permanently fused to the OS, Linux completely separates the OS from the GUI. Users can choose among multiple Desktop Environments: GNOME (modern, elegant, default on Ubuntu), KDE Plasma (highly customizable, Windows-like layout), XFCE (ultra-lightweight for older PCs), and MATE.",
                    hi = "विंडोज में ग्राफिकल इंटरफेस सिस्टम से जुड़ा रहता है, लेकिन लिनक्स में आप अपनी पसंद का ग्राफिकल इंटरफेस (Desktop Environment) चुन सकते हैं। प्रमुख डेस्कटॉप वातावरण: 1. GNOME (उबंटू का डिफ़ॉल्ट, आधुनिक व सरल), 2. KDE Plasma (विंडोज जैसा दिखने वाला, अत्यधिक कस्टमाइजेबल), 3. XFCE (बहुत हल्का जो 15 साल पुराने कंप्यूटर पर भी तेज चलता है)।",
                    gu = "Linux માં ગ્રાફિકલ ઇન્ટરફેસ બદલી શકાય છે. તેમાં GNOME (આધુનિક), KDE (વિન્ડોઝ જેવું), અને XFCE (જૂના કોમ્પ્યુટર માટે ખૂબ હળવું) જેવા ડેસ્કટોપ એન્વાયર્નમેન્ટ હોય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "GNOME: Sleek, tablet-like top panel, 'Activities' overview, dock, and search-driven launcher.",
                        "KDE Plasma: Traditional bottom taskbar, start menu, system tray, and rich widget support.",
                        "Terminal Emulator (Ctrl+Alt+T on Ubuntu): Bridges desktop users to the powerful Linux Bash shell.",
                        "File Managers: Nautilus (GNOME), Dolphin (KDE), Thunar (XFCE)."
                    ),
                    hi = listOf(
                        "GNOME: उबंटू में ऊपर की पट्टी, 'Activities' बटन और साइड में पसंदीदा ऐप्स का डॉक होता है।",
                        "KDE Plasma: विंडोज की तरह नीचे टास्कबार, स्टार्ट मेन्यू और सिस्टम ट्रे प्रदान करता है।",
                        "टर्मिनल (शॉर्टकट: Ctrl + Alt + T): ग्राफिक्स के अंदर कमांड लाइन चलाने की खिड़की।",
                        "फाइल मैनेजर: नॉटिलस (GNOME) और डॉल्फ़िन (KDE)।"
                    ),
                    gu = listOf(
                        "GNOME: Ubuntu નું ડિફોલ્ટ ડેસ્કટોપ.",
                        "KDE: વિન્ડોઝ જેવી સ્ટાઇલ.",
                        "ટર્મિનલ શોર્ટકટ: Ctrl + Alt + T.",
                        "ફાઇલ મેનેજરથી ફાઇલો સરળતાથી જોઈ શકાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Reviving a very slow 12-year-old desktop PC by installing Lubuntu or Xubuntu with the lightweight XFCE desktop to run smoothly like new.",
                    hi = "एक 12 साल पुराने धीमे कंप्यूटर पर हल्का XFCE डेस्कटॉप (Xubuntu) डालकर उसे बिल्कुल नए जैसा तेज बना देना।",
                    gu = "જૂના કોમ્પ્યુટરમાં હળવું XFCE ડેસ્કટોપ નાખીને તેને ઝડપી બનાવવું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Desktop Environment", "डेस्कटॉप वातावरण", "ડેસ્કટોપ એન્વાયર્નમેન્ટ"),
                        definition = LocalizedText(
                            "The graphical user interface bundle comprising windows, panels, icons, menus, and wallpapers.",
                            "ग्राफिकल यूजर इंटरफेस का संपूर्ण समूह जिसमें विंडो, आइकन, मेन्यू, टास्कबार और वॉलपेपर शामिल होते हैं।",
                            "વિન્ડો, આઇકોન્સ અને મેનૂ ધરાવતો ગ્રાફિકલ યુઝર ઇન્ટરફેસ."
                        )
                    )
                ),
                visualBadge = "desktop_windows"
            ),
            LessonTopic(
                id = "c4_t13",
                chapterId = 4,
                topicNumber = 13,
                title = LocalizedText(
                    en = "13. Linux File System and Directory Structure",
                    hi = "13. लिनक्स फाइल सिस्टम और डायरेक्टरी संरचना (Linux Directory Structure)",
                    gu = "13. Linux ફાઇલ સિસ્ટમ અને ડિરેક્ટરી માળખું (Linux Directory Structure)"
                ),
                explanation = LocalizedText(
                    en = "The Linux file system adheres to the Filesystem Hierarchy Standard (FHS). It begins with the single root '/' directory. Crucially, Linux file systems are strictly CASE-SENSITIVE: 'Test.txt', 'test.txt', and 'TEST.TXT' are recognized as three completely distinct files within the exact same folder.",
                    hi = "लिनक्स फाइल सिस्टम FHS (Filesystem Hierarchy Standard) नियमों का पालन करता है। यह शीर्ष रूट '/' से शुरू होता है। सबसे महत्वपूर्ण बात: लिनक्स फाइल सिस्टम पूर्णतः केस-सेंसिटिव (Case-Sensitive) होता है। एक ही फोल्डर के अंदर 'Report.txt', 'report.txt' और 'REPORT.TXT' तीन अलग-अलग स्वतंत्र फाइलें मानी जाती हैं।",
                    gu = "Linux ફાઇલ સિસ્ટમ FHS નિયમોનું પાલન કરે છે અને તે કેસ-સેન્સિટિવ (Case-Sensitive) છે. 'file.txt' અને 'File.txt' બે અલગ ફાઇલો ગણાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Case sensitivity: Uppercase and lowercase letters represent strictly distinct files.",
                        "/home/username: Regular user personal data directory.",
                        "/root: Home directory for the superuser (root administrative user).",
                        "/var: Variable files such as system log files (/var/log), mail, and web server caches.",
                        "/boot: Static files of the boot loader and the compiled Linux kernel (vmlinuz)."
                    ),
                    hi = listOf(
                        "केस सेंसिटिविटी: बड़े और छोटे अक्षरों का अलग अर्थ होता है (file1 और File1 दो अलग फाइलें हैं)।",
                        "/home/username: सामान्य यूजर की फाइलों का फोल्डर।",
                        "/root: सिस्टम के सुपरयूजर (प्रशासक) की निजी डायरेक्टरी।",
                        "/var: सिस्टम के लॉग्स (/var/log) और लगातार बदलने वाला डेटा।",
                        "/boot: कंप्यूटर चालू (Boot) करने वाला कर्नेल (vmlinuz) और ग्रब लोडर।"
                    ),
                    gu = listOf(
                        "કેપિટલ અને સ્મોલ અક્ષરો અલગ ગણાય છે.",
                        "/home/user: યુઝરનું ફોલ્ડર.",
                        "/root: એડમિનિસ્ટ્રેટરનું ફોલ્ડર.",
                        "/var: લોગ ફાઇલો.",
                        "/boot: બૂટિંગ માટેની ફાઇલો."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "If you save a website file as 'Index.html' instead of 'index.html', Linux web servers will return a '404 File Not Found' error because of strict case matching.",
                    hi = "यदि आप वेबसाइट की मुख्य फाइल का नाम 'index.html' के बजाय 'Index.html' लिख देते हैं, तो लिनक्स सर्वर पर एरर आ जाएगी क्योंकि केस का मिलान नहीं होगा।",
                    gu = "કેસ-સેન્સિટિવ હોવાથી ફાઇલનું નામ યોગ્ય કેપિટલ/સ્મોલમાં લખવું પડે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Case Sensitive", "केस सेंसिटिव (Case Sensitive)", "કેસ સેન્સિટિવ (Case Sensitive)"),
                        definition = LocalizedText(
                            "Distinguishing strictly between uppercase and lowercase letters in file names and terminal commands.",
                            "फाइल नामों और कमांड्स में बड़े और छोटे अक्षरों में कड़ाई से भेद करने की विशेषता।",
                            "અક્ષરોના કેપિટલ કે સ્મોલ હોવાને ધ્યાનમાં લેવાની પદ્ધતિ."
                        )
                    )
                ),
                visualBadge = "folder_special"
            ),
            LessonTopic(
                id = "c4_t14",
                chapterId = 4,
                topicNumber = 14,
                title = LocalizedText(
                    en = "14. Basic Linux Commands",
                    hi = "14. बुनियादी लिनक्स कमांड (Basic Linux Commands)",
                    gu = "14. મૂળભૂત Linux કમાન્ડ્સ (Basic Linux Commands)"
                ),
                explanation = LocalizedText(
                    en = "Linux commands provide unmatched speed and precision for system operation: 1. pwd (print working directory), 2. ls (list files; ls -l for detailed permissions, ls -a for hidden files), 3. cd (change directory), 4. mkdir (make directory), 5. rm (remove file; rm -r removes directory recursively), 6. cp (copy file), 7. mv (move or rename file), 8. cat (concatenate and view text files), 9. chmod (change file permissions like 755 or 644), 10. grep (search text patterns), and 11. man (manual page help documentation).",
                    hi = "आईटीआई कोपा के लिए आवश्यक प्रमुख लिनक्स कमांड: 1. pwd: वर्तमान डायरेक्टरी का पूरा रास्ता देखना। 2. ls: फाइलों की सूची (ls -l विस्तृत सूची, ls -a छिपी फाइलें)। 3. cd: डायरेक्टरी बदलना (cd .. पीछे जाना)। 4. mkdir: नया फोल्डर बनाना। 5. rm: फाइल हटाना। 6. cp: फाइल कॉपी करना। 7. mv: फाइल को मूव करना या नाम बदलना। 8. cat: फाइल का टेक्स्ट स्क्रीन पर देखना। 9. chmod: फाइल अनुमतियां (Permissions) बदलना। 10. grep: फाइल में शब्द खोजना। 11. man: किसी कमांड की मदद (Manual) पढ़ना।",
                    gu = "મુખ્ય Linux કમાન્ડ્સ: pwd (પાથ જોવો), ls (ફાઇલોની યાદી), cd (ડિરેક્ટરી બદલવી), mkdir (નવું ફોલ્ડર), rm (ડિલીટ), cp (કોપી), mv (નામ બદલવું કે ખસેડવું), cat (ફાઇલ વાંચવી), chmod (પરમિશન), grep (શબ્દ શોધવો), man (મદદ)."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "pwd: Tells you exactly where you currently are in the directory tree.",
                        "ls -la: Displays detailed permissions (rwx), owners, file sizes, timestamps, and hidden files (starting with dot).",
                        "chmod 777 or chmod +x script.sh: Modifies read (4), write (2), and execute (1) permissions.",
                        "cat > myfile.txt: Creates a file directly; exit with Ctrl+D.",
                        "grep 'error' logfile.txt: Instantly filters lines containing 'error'."
                    ),
                    hi = listOf(
                        "pwd (Print Working Directory): बताता है कि आप अभी किस फोल्डर में हैं।",
                        "ls -la: फाइलों के अधिकार (rwx), आकार, तारीख और डॉट (.) से शुरू होने वाली गुप्त फाइलें दिखाता है।",
                        "chmod +x script.sh: किसी फाइल को चलाने (Execute) की अनुमति देता है।",
                        "cat > file.txt: नई फाइल बनाकर लिखने के लिए (बाहर आने हेतु Ctrl+D दबाएं)।",
                        "grep 'pass' result.txt: फाइल में 'pass' शब्द वाली लाइनें छांटकर दिखाता है।"
                    ),
                    gu = listOf(
                        "pwd: વર્કિંગ ડિરેક્ટરી દર્શાવે છે.",
                        "ls -la: પરમિશન અને છુપાયેલી ફાઇલો સહિત યાદી દર્શાવે છે.",
                        "chmod: Read (r), Write (w), Execute (x) પરમિશન બદલવા.",
                        "cat: ફાઇલ બનાવવા કે વાંચવા.",
                        "grep: લખાણ શોધવા માટે વપરાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "A system administrator running 'grep -i 'failed' /var/log/auth.log' to discover unauthorized login attempts across millions of server log entries in two seconds.",
                    hi = "सिस्टम एडमिनिस्ट्रेटर द्वारा 'grep -i 'failed' /var/log/auth.log' चलाकर सर्वर पर गलत पासवर्ड से लॉगिन करने की सभी कोशिशों को सेकंडों में पकड़ लेना।",
                    gu = "grep કમાન્ડથી હજારો લાઇનના લોગમાંથી એરર શોધવી."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("chmod", "chmod (Change Mode)", "chmod (Change Mode)"),
                        definition = LocalizedText(
                            "Command used to change access permissions (read, write, execute) for the file owner, group, and others.",
                            "फाइल के मालिक, ग्रुप और अन्य यूजर्स के पढ़ने (r), लिखने (w) और चलाने (x) के अधिकारों को बदलने वाला कमांड।",
                            "ફાઇલના રીડ, રાઇટ અને એક્ઝિક્યુટ અધિકારો બદલતો કમાન્ડ."
                        )
                    )
                ),
                visualBadge = "terminal"
            ),
            LessonTopic(
                id = "c4_t15",
                chapterId = 4,
                topicNumber = 15,
                title = LocalizedText(
                    en = "15. Difference Between DOS, UNIX and Linux",
                    hi = "15. डॉस, यूनिक्स और लिनक्स में अंतर (DOS vs UNIX vs Linux)",
                    gu = "15. DOS, UNIX અને Linux વચ્ચેનો તફાવત (Comparison)"
                ),
                explanation = LocalizedText(
                    en = "A comprehensive comparative breakdown of all three operating systems: 1. Architecture: DOS is single-user single-tasking; UNIX and Linux are true multi-user multitasking systems. 2. User Interface: DOS is purely CLI; UNIX is primarily CLI with optional X-Windows; Linux offers rich modern desktop GUIs (GNOME/KDE) alongside powerful CLI. 3. Source Code & Cost: DOS was proprietary commercial; UNIX is proprietary licensed; Linux is 100% Free and Open Source (GNU GPL). 4. Path separator: DOS uses backslash (\\), while UNIX and Linux use forward slash (/). 5. Case sensitivity: DOS is case-insensitive; UNIX and Linux are strictly case-sensitive.",
                    hi = "तीनों ऑपरेटिंग सिस्टमों की विस्तृत तुलना: 1. कार्यप्रणाली: डॉस सिंगल-यूजर, सिंगल-टास्किंग है; जबकि यूनिक्स और लिनक्स दोनों वास्तविक मल्टी-यूजर और मल्टीटास्किंग हैं। 2. इंटरफेस: डॉस केवल CLI है; यूनिक्स मुख्य रूप से CLI है; लिनक्स में शक्तिशाली CLI के साथ आधुनिक GUI भी उपलब्ध है। 3. सोर्स कोड व मूल्य: डॉस मालिकाना (Proprietary) था; यूनिक्स मालिकाना लाइसेंसी है; लिनक्स पूरी तरह मुफ्त और ओपन सोर्स (GPL) है। 4. पाथ स्लैश: डॉस बैकस्लैश (\\) का उपयोग करता है; यूनिक्स और लिनक्स फॉरवर्ड स्लैश (/) का उपयोग करते हैं। 5. केस संवेदनशीलता: डॉस केस-इंसेंसिटिव है; यूनिक्स और लिनक्स कड़ाई से केस-सेंसिटिव हैं।",
                    gu = "ત્રણેય સિસ્ટમ્સની સરખામણી: 1. DOS સિંગલ-યુઝર છે, જ્યારે UNIX અને Linux મલ્ટી-યુઝર અને મલ્ટીટાસ્કિંગ છે. 2. DOS ક્લોઝ્ડ સોર્સ હતું, UNIX લાઇસન્સ્ડ છે, અને Linux સંપૂર્ણ ફ્રી અને ઓપન સોર્સ છે. 3. DOS બેકસ્લેશ (\\) વાપરે છે, UNIX/Linux ફોરવર્ડ સ્લેશ (/) વાપરે છે. 4. UNIX અને Linux કેસ-સેન્સિટિવ છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Multi-User: DOS (No) vs UNIX (Yes) vs Linux (Yes).",
                        "Multitasking: DOS (No) vs UNIX (Preemptive) vs Linux (Preemptive).",
                        "License: DOS (Proprietary) vs UNIX (Proprietary/Commercial) vs Linux (Open Source GPL).",
                        "File Path: DOS (C:\\folder\\file) vs UNIX/Linux (/folder/file).",
                        "Case Sensitivity: DOS (Insensitive) vs UNIX/Linux (Strictly Sensitive)."
                    ),
                    hi = listOf(
                        "मल्टी-यूजर: डॉस (नहीं) vs यूनिक्स (हाँ) vs लिनक्स (हाँ)।",
                        "मल्टीटास्किंग: डॉस (नहीं) vs यूनिक्स (हाँ) vs लिनक्स (हाँ)।",
                        "लाइसेंस: डॉस (मालिकाना) vs यूनिक्स (कमर्शियल) vs लिनक्स (ओपन सोर्स GPL - मुफ्त)।",
                        "फाइल पाथ: डॉस (C:\\folder\\file) vs यूनिक्स/लिनक्स (/folder/file)।",
                        "केस सेंसिटिविटी: डॉस (असंवेदनशील) vs यूनिक्स/लिनक्स (पूर्ण संवेदनशील)।"
                    ),
                    gu = listOf(
                        "મલ્ટી-યુઝર: માત્ર UNIX અને Linux માં.",
                        "મલ્ટીટાસ્કિંગ: માત્ર UNIX અને Linux માં.",
                        "લાઇસન્સ: Linux ઓપન સોર્સ છે.",
                        "પાથ: DOS માં બેકસ્લેશ (\\), UNIX/Linux માં ફોરવર્ડ સ્લેશ (/)."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Comparing operating systems like vehicles: DOS is a single-seat bicycle; UNIX is a heavy-duty commercial cargo ship; Linux is an open-source electric sports car that anyone can customize for free.",
                    hi = "तुलना: डॉस एक साधारण साइकिल की तरह है जिस पर एक ही व्यक्ति बैठ सकता है; यूनिक्स एक विशाल मालवाहक जहाज जैसा है; और लिनक्स एक आधुनिक स्पोर्ट्स कार है जिसका इंजन कोई भी अपनी पसंद से मॉडिफाई कर सकता है।",
                    gu = "DOS સાયકલ જેવું છે, UNIX વિશાળ જહાજ જેવું છે, અને Linux આધુનિક કાર જેવું છે જેને ગમે તે મોડિફાય કરી શકે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Preemptive Multitasking", "प्रिएम्प्टिव मल्टीटास्किंग", "પ્રિએમ્પ્ટિવ મલ્ટીટાસ્કિંગ"),
                        definition = LocalizedText(
                            "Operating system architecture where the OS kernel controls CPU time slices, ensuring no single program can monopolize system resources.",
                            "ऑपरेटिंग सिस्टम की वह प्रणाली जिसमें कर्नेल विभिन्न प्रोग्रामों को सीपीयू का समय आवंटित करता है जिससे कोई भी प्रोग्राम सिस्टम हैंग नहीं कर सकता।",
                            "કર્નલ દ્વારા તમામ પ્રોગ્રામ્સને યોગ્ય સમય ફાળવીને સિસ્ટમ હેંગ થતી અટકાવવાની ક્ષમતા."
                        )
                    )
                ),
                visualBadge = "compare_arrows"
            )
        )

        return Chapter(
            id = 4,
            chapterNumber = 4,
            title = LocalizedText(
                en = "DOS, Unix, Linux",
                hi = "डॉस, यूनिक्स, लिनक्स (DOS, Unix, Linux)",
                gu = "DOS, Unix, Linux"
            ),
            description = LocalizedText(
                en = "Complete study of Command-Line Interfaces, MS-DOS commands, UNIX architecture, Linux kernel, distributions, and basic shell commands.",
                hi = "कमांड लाइन इंटरफेस, डॉस कमांड्स, यूनिक्स आर्किटेक्चर, लिनक्स कर्नेल, डिस्ट्रिब्यूशन्स और महत्वपूर्ण लिनक्स कमांड्स का संपूर्ण अध्ययन।",
                gu = "DOS કમાન્ડ્સ, UNIX આર્કિટેક્ચર, Linux કર્નલ અને શેલ કમાન્ડ્સનો સંપૂર્ણ અભ્યાસ."
            ),
            topics = topics,
            questionBank = Chapter4Questions.allQuestions,
            iconName = "terminal"
        )
    }
}
