package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter6Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        // Topic 1: Ubuntu Installation
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "What is the primary role of the Linux Kernel in the Ubuntu operating system?",
                hi = "उबंटू ऑपरेटिंग सिस्टम में लिनक्स कर्नेल (Kernel) की प्राथमिक भूमिका क्या है?",
                gu = "ઉબુન્ટુ ઓપરેટિંગ સિસ્ટમમાં લિનક્સ કર્નલ (Kernel) નું મુખ્ય કાર્ય શું છે?"
            ),
            options = listOf(
                LocalizedText("Managing hardware drivers, CPU scheduling, and system memory", "हार्डवेयर ड्राइवर, सीपीयू शेड्यूलिंग और मेमोरी का प्रबंधन करना", "હાર્ડવેર ડ્રાઇવર, CPU શેડ્યુલિંગ અને મેમરીનું સંચાલન કરવું"),
                LocalizedText("Browsing internet web pages", "इंटरनेट वेब पेज ब्राउज़ करना", "વેબ પેજ બ્રાઉઝ કરવું"),
                LocalizedText("Writing word processing documents", "वर्ड प्रोसेसिंग दस्तावेज़ लिखना", "ડોક્યુમેન્ટ ટાઇપ કરવું"),
                LocalizedText("Designing vector graphics and presentations", "ग्राफिक्स और प्रेजेंटेशन डिजाइन करना", "ગ્રાફિક્સ ડિઝાઇન કરવું")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The Linux Kernel is the core engine that directly bridges software applications with physical computer hardware, RAM, and CPU.",
                hi = "लिनक्स कर्नेल ऑपरेटिंग सिस्टम का मुख्य कोर है जो हार्डवेयर और अनुप्रयोगों के बीच संचार का प्रबंधन करता है।",
                gu = "લિનક્સ કર્નલ એ સિસ્ટમનું મુખ્ય હાર્દ છે જે સોફ્ટવેર અને હાર્ડવેર વચ્ચે સંકલન સાધે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 1,
            question = LocalizedText(
                en = "Which option on the Ubuntu installer allows testing the operating system in RAM without modifying hard disk data?",
                hi = "उबंटू इंस्टॉलर पर कौन सा विकल्प हार्ड डिस्क डेटा बदले बिना रैम में ओएस का परीक्षण करने की अनुमति देता है?",
                gu = "ઉબુન્ટુ ઇન્સ્ટોલરમાં હાર્ડ ડિસ્કમાં ફેરફાર કર્યા વગર રેમમાંથી સીધું ટેસ્ટ કરવા કયો વિકલ્પ છે?"
            ),
            options = listOf(
                LocalizedText("Format Hard Disk", "हार्ड डिस्क प्रारूपित करें", "હાર્ડ ડિસ્ક ફોર્મેટ"),
                LocalizedText("Try Ubuntu (Live Environment)", "Try Ubuntu (लाइव वातावरण)", "Try Ubuntu (લાઇવ વાતાવરણ)"),
                LocalizedText("Erase Disk and Reinstall", "डिस्क मिटाएं और पुनर्स्थापित करें", "ડિસ્ક ઇરેઝ કરી રી-ઇન્સ્ટોલ"),
                LocalizedText("BIOS Flash Utility", "BIOS फ्लैश उपयोगिता", "BIOS ફ્લેશ યુટિલિટી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "'Try Ubuntu' boots the live distribution directly into RAM, enabling complete testing while keeping physical disk partitions safe.",
                hi = "'Try Ubuntu' हार्ड डिस्क को छुए बिना रैम में लाइव सिस्टम चलाता है जिससे डेटा पूरी तरह सुरक्षित रहता है।",
                gu = "'Try Ubuntu' હાર્ડ ડિસ્કને અડ્યા વગર રેમમાંથી લાઇવ ચલાવીને સલામત ટેસ્ટિંગની સુવિધા આપે છે."
            )
        ),

        // Topic 2: Software Installation
        PracticalQuizQuestion(
            id = 3,
            topicId = 2,
            question = LocalizedText(
                en = "Which command-line package management tool is used in Ubuntu Linux to install new software packages from repositories?",
                hi = "उबंटू लिनक्स में रिपॉजिटरी से नए सॉफ्टवेयर पैकेज स्थापित करने के लिए किस कमांड-लाइन टूल का उपयोग किया जाता है?",
                gu = "ઉબુન્ટુ લિનક્સમાં રિપોઝિટરીમાંથી નવા સોફ્ટવેર ઇન્સ્ટોલ કરવા કયો CLI ટૂલ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("setup.exe /install", "setup.exe /install", "setup.exe /install"),
                LocalizedText("diskpart.exe", "diskpart.exe", "diskpart.exe"),
                LocalizedText("sudo apt install <package-name>", "sudo apt install <पैकेज-नाम>", "sudo apt install <પેકેજ-નેમ>"),
                LocalizedText("regedit /add", "regedit /add", "regedit /add")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "'sudo apt install <package>' utilizes the Advanced Package Tool to download, resolve dependencies, and install software securely.",
                hi = "'sudo apt install' कमांड उन्नत पैकेज टूल (APT) के माध्यम से सॉफ्टवेयर सुरक्षित रूप से स्थापित करता है।",
                gu = "'sudo apt install' કમાન્ડ સત્તાવાર રિપોઝિટરીમાંથી સોફ્ટવેર પેકેજ સુરક્ષિત રીતે ડાઉનલોડ કરી ઇન્સ્ટોલ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 2,
            question = LocalizedText(
                en = "Which open-source word processor is part of the standard LibreOffice suite in Ubuntu Linux?",
                hi = "उबंटू लिनक्स में मानक लिब्रेऑफिस सूट का हिस्सा कौन सा ओपन-सोर्स वर्ड प्रोसेसर है?",
                gu = "ઉબુન્ટુ લિનક્સમાં લિબ્રેઓફિસ સ્યુટમાં વર્ડ પ્રોસેસર તરીકે કયું સોફ્ટવેર આવે છે?"
            ),
            options = listOf(
                LocalizedText("WordPad", "वर्डपैड", "વર્ડપેડ"),
                LocalizedText("Microsoft Word 2010", "माइक्रोसॉफ्ट वर्ड 2010", "માઇક્રોસોફ્ટ વર્ડ"),
                LocalizedText("Notepad++", "नोटपैड++", "નોટપેડ++"),
                LocalizedText("LibreOffice Writer", "लिब्रेऑफिस राइटर (LibreOffice Writer)", "લિબ્રેઓફિસ રાઇટર (LibreOffice Writer)")
            ),
            correctAnswerIndex = 3,
            explanation = LocalizedText(
                en = "LibreOffice Writer is the fully-featured open-source word processor pre-installed by default in Ubuntu.",
                hi = "LibreOffice Writer उबंटू में पहले से शामिल ओपन-सोर्स वर्ड प्रोसेसर है।",
                gu = "LibreOffice Writer એ ઉબુન્ટુમાં ડિફોલ્ટ મળતું પાવરફુલ ઓપન સોર્સ વર્ડ પ્રોસેસર છે."
            )
        ),

        // Topic 3: Basic Commands
        PracticalQuizQuestion(
            id = 5,
            topicId = 3,
            question = LocalizedText(
                en = "Which Linux command displays the current absolute working directory path?",
                hi = "कौन सा लिनक्स कमांड वर्तमान पूर्ण वर्किंग डायरेक्टरी पथ प्रदर्शित करता है?",
                gu = "હાલમાં કઈ ડિરેક્ટરીમાં છો તેનો પાથ દર્શાવવા કયો લિનક્સ કમાન્ડ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("pwd (print working directory)", "pwd (प्रिंट वर्किंग डायरेक्टरी)", "pwd (print working directory)"),
                LocalizedText("dir /all", "dir /all", "dir /all"),
                LocalizedText("show path", "show path", "show path"),
                LocalizedText("cd /now", "cd /now", "cd /now")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "'pwd' stands for 'print working directory' and outputs the absolute path starting from root '/'.",
                hi = "'pwd' वर्तमान डायरेक्टरी का पूरा पथ रूट ('/') से दिखाता है।",
                gu = "'pwd' કમાન્ડ રૂટ ('/') થી શરૂ થતો સંપૂર્ણ પાથ દર્શાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 3,
            question = LocalizedText(
                en = "Which command switch is added to 'ls' to reveal hidden files (files beginning with a dot)?",
                hi = "छिपी हुई फ़ाइलों (डॉट से शुरू होने वाली) को प्रकट करने के लिए 'ls' में कौन सा स्विच जोड़ा जाता है?",
                gu = "છુપાયેલી ફાઇલો (.dot થી શરૂ થતી) જોવા માટે 'ls' કમાન્ડ સાથે કઈ સ્વિચ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("-h", "-h", "-h"),
                LocalizedText("-a (all files)", "-a (सभी फ़ाइलें)", "-a (તમામ ફાઇલો)"),
                LocalizedText("/hide", "/hide", "/hide"),
                LocalizedText("--secret", "--secret", "--secret")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The '-a' flag instructs 'ls' to display all entries, including hidden dot files such as .bashrc and .profile.",
                hi = "'-a' स्विच डॉट (.) से शुरू होने वाली छिपी हुई सिस्टम कॉन्फ़िगरेशन फ़ाइलों को प्रदर्शित करता है।",
                gu = "'-a' સ્વિચ .bashrc જેવી તમામ હિડન ફાઇલો લિસ્ટમાં દર્શાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 7,
            topicId = 3,
            question = LocalizedText(
                en = "What is the command to securely update a user's login password in Linux?",
                hi = "लिनक्स में उपयोगकर्ता के लॉगिन पासवर्ड को सुरक्षित रूप से अपडेट करने का कमांड क्या है?",
                gu = "લિનક્સમાં યુઝર પાસવર્ડ બદલવા માટે કયો કમાન્ડ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("set password", "set password", "set password"),
                LocalizedText("change_pass", "change_pass", "change_pass"),
                LocalizedText("passwd", "passwd", "passwd"),
                LocalizedText("user /pwd", "user /pwd", "user /pwd")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "The 'passwd' utility modifies the user authentication token with zero-echo keystroke security.",
                hi = "'passwd' कमांड उपयोगकर्ता पासवर्ड को सुरक्षित रूप से बदलने के लिए उपयोग किया जाता है।",
                gu = "'passwd' કમાન્ડ દ્વારા યુઝર પાસવર્ડ સુરક્ષિત રીતે અપડેટ કરવામાં આવે છે."
            )
        ),

        // Topic 4: Graphical User Interface
        PracticalQuizQuestion(
            id = 8,
            topicId = 4,
            question = LocalizedText(
                en = "What is the name of the official default File Manager application in Ubuntu GNOME?",
                hi = "उबंटू GNOME में आधिकारिक डिफ़ॉल्ट फ़ाइल मैनेजर एप्लिकेशन का नाम क्या है?",
                gu = "ઉબુન્ટુ GNOME ડેસ્કટોપમાં ડિફોલ્ટ ફાઇલ મેનેજરનું નામ શું છે?"
            ),
            options = listOf(
                LocalizedText("Internet Explorer", "इंटरनेट एक्सप्लोरर", "ઇન્ટરનેટ એક્સપ્લોરર"),
                LocalizedText("Windows File Manager", "विंडोज़ फ़ाइल मैनेजर", "વિન્ડોઝ ફાઇલ મેનેજર"),
                LocalizedText("Finder Explorer", "फाइंडर एक्सप्लोरर", "ફાઇન્ડર"),
                LocalizedText("Nautilus (GNOME Files)", "नॉटिलस (GNOME Files)", "નોટિલસ (GNOME Files)")
            ),
            correctAnswerIndex = 3,
            explanation = LocalizedText(
                en = "Nautilus (labeled 'Files') is the official file manager for the GNOME desktop environment in Ubuntu.",
                hi = "नॉटिलस (Files) उबंटू के GNOME डेस्कटॉप का आधिकारिक फ़ाइल मैनेजर है।",
                gu = "Nautilus (Files) એ ઉબુન્ટુ GNOME નું સત્તાવાર ફાઇલ મેનેજર સોફ્ટવેર છે."
            )
        ),

        // Topic 5: Desktop Customization & User Accounts
        PracticalQuizQuestion(
            id = 9,
            topicId = 5,
            question = LocalizedText(
                en = "Which user account type in Ubuntu can perform daily tasks but is restricted from installing global software without administrator approval?",
                hi = "उबंटू में कौन सा खाता प्रकार दैनिक कार्य कर सकता है लेकिन व्यवस्थापक की स्वीकृति के बिना सॉफ़्टवेयर स्थापित नहीं कर सकता?",
                gu = "ઉબુન્ટુમાં કયું એકાઉન્ટ રોજિંદુ કામ કરી શકે છે પરંતુ એડમિનની મંજૂરી વગર સોફ્ટવેર ઇન્સ્ટોલ નથી કરી શકતું?"
            ),
            options = listOf(
                LocalizedText("Standard User Account", "मानक उपयोगकर्ता खाता (Standard User)", "સ્ટાન્ડર્ડ યુઝર એકાઉન્ટ (Standard User)"),
                LocalizedText("Root Superuser", "रूट सुपरयूज़र", "રૂટ સુપરયુઝર"),
                LocalizedText("Domain Controller", "डोमेन नियंत्रक", "ડોમેન કંટ્રોલર"),
                LocalizedText("System Daemon", "सिस्टम डेमॉन", "સિસ્ટમ ડેમન")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Standard user accounts are restricted from modifying system-wide settings or running sudo, protecting OS integrity.",
                hi = "मानक (Standard) खाता सिस्टम सेटिंग्स में बदलाव नहीं कर सकता जिससे सिस्टम सुरक्षित रहता है।",
                gu = "Standard એકાઉન્ટ માત્ર પોતાના કામ માટે વપરાય છે અને સિસ્ટમમાં ફેરફાર કરવાની છૂટ નથી આપતું."
            )
        ),

        // Topic 6: System Properties & Monitoring
        PracticalQuizQuestion(
            id = 10,
            topicId = 6,
            question = LocalizedText(
                en = "Which GUI tool in Ubuntu provides real-time multi-color graphs of CPU core utilization and memory footprint?",
                hi = "उबंटू में कौन सा GUI टूल सीपीयू कोर उपयोग और मेमोरी फुटप्रिंट का रीयल-टाइम रंगीन ग्राफ़ प्रदान करता है?",
                gu = "ઉબુન્ટુમાં CPU અને મેમરી વપરાશનો લાઈવ ગ્રાફ કયા GUI ટૂલ દ્વારા જોવા મળે છે?"
            ),
            options = listOf(
                LocalizedText("Ubuntu Software Updater", "उबंटू सॉफ्टवेयर अपडेटर", "ઉબુન્ટુ સોફ્ટવેર અપડેટર"),
                LocalizedText("Ubuntu System Monitor", "उबंटू सिस्टम मॉनिटर (System Monitor)", "ઉબુન્ટુ સિસ્ટમ મોનિટર (System Monitor)"),
                LocalizedText("Disk Partition Assistant", "डिस्क विभाजन सहायक", "ડિસ્ક પાર્ટીશન આસિસ્ટન્ટ"),
                LocalizedText("Gedit Text Editor", "जीएडिट टेक्स्ट एडिटर", "Gedit ટેક્સ્ટ એડિટર")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Ubuntu System Monitor displays real-time CPU history, memory and swap graphs, active processes, and network throughput.",
                hi = "उबंटू सिस्टम मॉनिटर रीयल-टाइम सीपीयू, रैम और नेटवर्क उपयोग का ग्राफिकल दृश्य दिखाता है।",
                gu = "System Monitor ટૂલ CPU, રેમ અને નેટવર્કનો રીઅલ-ટાઇમ ગ્રાફ દર્શાવે છે."
            )
        ),

        // Topic 7: Internet & Safety
        PracticalQuizQuestion(
            id = 11,
            topicId = 7,
            question = LocalizedText(
                en = "What does the padlock icon and 'https://' in a web browser's address bar signify?",
                hi = "वेब ब्राउज़र के एड्रेस बार में पैडलॉक आइकन और 'https://' क्या दर्शाता है?",
                gu = "વેબ બ્રાઉઝરના એડ્રેસ બારમાં તાળાનું નિશાન અને 'https://' શું દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("The website is blocked by firewall", "वेबसाइट फ़ायरवॉल द्वारा अवरुद्ध है", "વેબસાઇટ બ્લોક છે"),
                LocalizedText("Website downloads are strictly restricted", "वेबसाइट डाउनलोड प्रतिबंधित हैं", "ડાઉનલોડ્સ પ્રતિબંધિત છે"),
                LocalizedText("The connection is encrypted using SSL/TLS security", "कनेक्शन SSL/TLS सुरक्षा से एन्क्रिप्टेड है", "કનેક્શન SSL/TLS વડે એન્ક્રિપ્ટેડ અને સુરક્ષિત છે"),
                LocalizedText("The browser is running without internet", "ब्राउज़र बिना इंटरनेट के चल रहा है", "બ્રાઉઝર ઓફલાઇન છે")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "HTTPS encrypts communications between your browser and the server, protecting sensitive data against eavesdropping.",
                hi = "HTTPS ब्राउज़र और सर्वर के बीच संचार को एन्क्रिप्ट करके डेटा को सुरक्षित रखता है।",
                gu = "HTTPS કનેક્શનને એન્ક્રિપ્ટ કરીને પાસવર્ડ અને સંવેદનશીલ ડેટાનું રક્ષણ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 7,
            question = LocalizedText(
                en = "In an email client, what is the key difference between the 'Cc' and 'Bcc' recipient fields?",
                hi = "ईमेल क्लाइंट में, 'Cc' और 'Bcc' प्राप्तकर्ता फ़ील्ड में मुख्य अंतर क्या है?",
                gu = "ઇમેઇલમાં 'Cc' અને 'Bcc' વચ્ચેનો મુખ્ય તફાવત શો છે?"
            ),
            options = listOf(
                LocalizedText("Cc is for images while Bcc is for text", "Cc छवियों के लिए है जबकि Bcc टेक्स्ट के लिए है", "Cc ફોટા માટે છે અને Bcc લખાણ માટે"),
                LocalizedText("Bcc addresses can only receive emails after 24 hours", "Bcc पते केवल 24 घंटे बाद ईमेल प्राप्त कर सकते हैं", "Bcc ૨૪ કલાક પછી મેઇલ મેળવે છે"),
                LocalizedText("Bcc addresses send automated replies", "Bcc पते स्वचालित उत्तर भेजते हैं", "Bcc ઓટોમેટિક રિપ્લાય કરે છે"),
                LocalizedText("Cc recipients are visible to everyone, while Bcc recipients are hidden", "Cc प्राप्तकर्ता सभी को दिखाई देते हैं, जबकि Bcc प्राप्तकर्ता छिपे रहते हैं", "Cc એડ્રેસ બધાને દેખાય છે, જ્યારે Bcc એડ્રેસ ગુપ્ત રહે છે")
            ),
            correctAnswerIndex = 3,
            explanation = LocalizedText(
                en = "Blind Carbon Copy (Bcc) hides recipient email addresses from other message recipients, preserving confidentiality.",
                hi = "Bcc प्राप्तकर्ताओं के पते अन्य सभी प्राप्तकर्ताओं से पूरी तरह छिपे रहते हैं।",
                gu = "Bcc માં ઉમેરેલા ઇમેઇલ એડ્રેસ અન્ય કોઈને દેખાતા નથી અને ગુપ્ત રહે છે."
            )
        )
    )

    fun getRandomQuiz(): List<PracticalQuizQuestion> =
        questionBank.shuffled().take(QUIZ_QUESTION_COUNT).withBalancedOptionDistribution()

    fun getRandomQuizSession(): List<PracticalQuizQuestion> = getRandomQuiz()
}
