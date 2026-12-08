package com.example.lesson.data

import com.example.lesson.model.Chapter
import com.example.lesson.model.KeyTerm
import com.example.lesson.model.LessonTopic
import com.example.lesson.model.LocalizedList
import com.example.lesson.model.LocalizedText

object Chapter3Data {

    fun getChapter(): Chapter {
        val topics = listOf(
            // Topic 1
            LessonTopic(
                id = "c3_t1",
                chapterId = 3,
                topicNumber = 1,
                title = LocalizedText(
                    en = "1. Introduction to Windows Operating System",
                    hi = "1. विंडोज ऑपरेटिंग सिस्टम का परिचय",
                    gu = "1. વિન્ડોઝ ઓપરેટિંગ સિસ્ટમનો પરિચય"
                ),
                introduction = LocalizedText(
                    en = "Microsoft Windows is the world's most widely used Graphical User Interface (GUI) desktop operating system, powering over a billion computers worldwide.",
                    hi = "माइक्रोसॉफ्ट विंडोज विश्व का सर्वाधिक उपयोग किया जाने वाला ग्राफिकल यूजर इंटरफेस (GUI) डेस्कटॉप ऑपरेटिंग सिस्टम है, जो दुनिया भर में अरबों कंप्यूटरों पर चलता है।",
                    gu = "માઈક્રોસોફ્ટ વિન્ડોઝ વિશ્વમાં સૌથી વધુ ઉપયોગમાં લેવાતી GUI ડેસ્કટોપ ઓપરેટિંગ સિસ્ટમ છે."
                ),
                explanation = LocalizedText(
                    en = "Microsoft Windows was developed by Microsoft Corporation, founded by Bill Gates and Paul Allen. Windows bridges the human user with computer hardware using visual icons, windows, drop-down menus, and mouse pointers (the WIMP paradigm). Rather than remembering and typing cryptic commands, users point and click to run software, open files, and configure settings. It supports true 32-bit and 64-bit preemptive multitasking, multi-threading, and virtual memory management.",
                    hi = "माइक्रोसॉफ्ट विंडोज का विकास बिल गेट्स और पॉल एलन द्वारा स्थापित माइक्रोसॉफ्ट कंपनी ने किया। यह जटिल टेक्स्ट कमांड टाइप करने के बजाय ग्राफिकल इंटरफेस (WIMP: Windows, Icons, Menus, Pointer) का उपयोग करता है। उपयोगकर्ता माउस से क्लिक करके प्रोग्राम खोल सकते हैं, फाइलें व्यवस्थित कर सकते हैं और मल्टीटास्किंग कर सकते हैं।",
                    gu = "માઈક્રોસોફ્ટ વિન્ડોઝ બિલ ગેટ્સ અને પોલ એલન દ્વારા સ્થાપિત માઈક્રોસોફ્ટ કંપની દ્વારા તૈયાર કરવામાં આવી હતી. આ સિસ્ટમ WIMP (Windows, Icons, Menus, Pointer) પર આધારિત છે જે માઉસ ક્લિક દ્વારા સરળતાથી ઓપરેટ થાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("GUI", "GUI (ग्राफिकल यूजर इंटरफेस)", "GUI (ગ્રાફિકલ યુઝર ઇન્ટરફેસ)"),
                        definition = LocalizedText(
                            "An intuitive visual interface that allows users to interact with devices using graphical icons, buttons, and visual indicators.",
                            "एक दृश्यमान इंटरफेस जो आइकनों, बटनों और पॉइंटर की मदद से कंप्यूटर से संवाद स्थापित करता है।",
                            "ચિત્રો, આઇકન અને બટનો દ્વારા કોમ્પ્યુટર સાથે સંવાદ સાધવા માટેનું વિઝ્યુઅલ ઇન્ટરફેસ."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Multitasking", "मल्टीटास्किंग (Multitasking)", "મલ્ટીટાસ્કિંગ"),
                        definition = LocalizedText(
                            "The capability of an operating system to execute multiple application programs simultaneously on a single computer.",
                            "एक साथ कई एप्लिकेशन प्रोग्रामों (जैसे गाने सुनना और वर्ड में टाइप करना) को संचालित करने की क्षमता।",
                            "એક જ સમયે એક કરતાં વધુ એપ્લિકેશન ચલાવવાની ઓપરેટિંગ સિસ્ટમની ક્ષમતા."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Operates on the WIMP interface: Windows, Icons, Menus, and Pointers.",
                        "Supports preemptive multitasking and hardware resource management.",
                        "Provides native Plug and Play (PnP) support for external peripherals.",
                        "Default file systems include NTFS (New Technology File System) and FAT32."
                    ),
                    hi = listOf(
                        "WIMP इंटरफेस (Windows, Icons, Menus, Pointer) पर आधारित है।",
                        "प्रिएम्प्टिव मल्टीटास्किंग और सिस्टम मेमोरी का कुशल प्रबंधन करता है।",
                        "हार्डवेयर उपकरणों के लिए प्लग एंड प्ले (Plug and Play) सपोर्ट प्रदान करता है।",
                        "डिफ़ॉल्ट रूप से आधुनिक NTFS और FAT32 फाइल सिस्टम का समर्थन करता है।"
                    ),
                    gu = listOf(
                        "WIMP (Windows, Icons, Menus, Pointer) મોડેલ પર કાર્ય કરે છે.",
                        "એક સાથે ઘણા કાર્યો કરવાની (મલ્ટીટાસ્કિંગ) સુવિધા આપે છે.",
                        "પ્લગ એન્ડ પ્લે વડે હાર્ડવેર આપમેળે કનેક્ટ થઈ જાય છે.",
                        "NTFS અને FAT32 ફાઇલ સિસ્ટમ્સને સપોર્ટ કરે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Running Google Chrome to browse ITI COPA study notes while playing relaxing background music in Windows Media Player and having MS Word open for typing.",
                    hi = "एक ही स्क्रीन पर क्रोम में पढ़ाई के नोट्स देखना, बैकग्राउंड में म्यूजिक सुनना और साथ ही एमएस वर्ड में असाइनमेंट टाइप करना।",
                    gu = "કોમ્પ્યુટરમાં એક સાથે યુટ્યુબ પર ટ્યુટોરિયલ જોવું અને વર્ડમાં નોટ્સ ટાઇપ કરવી."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Windows transformed computing from complex CLI text to easy graphical point-and-click.",
                        "It is the baseline operating system taught in the ITI COPA vocational trade curriculum."
                    ),
                    hi = listOf(
                        "विंडोज ने कंप्यूटर को टेक्स्ट कमांड से बदलकर आसान ग्राफिकल क्लिक-आधारित मशीन बनाया।",
                        "यह ITI COPA पाठ्यक्रम का सबसे प्राथमिक और अनिवार्य ऑपरेटिंग सिस्टम है।"
                    ),
                    gu = listOf(
                        "વિન્ડોઝે કોમ્પ્યુટર ઓપરેટ કરવાનું ખૂબ જ સરળ અને લોકપ્રિય બનાવ્યું.",
                        "ITI COPA ટ્રેડ માટે વિન્ડોઝની સમજ સૌથી પાયાની જરૂરિયાત છે."
                    )
                ),
                visualBadge = "windows"
            ),

            // Topic 2
            LessonTopic(
                id = "c3_t2",
                chapterId = 3,
                topicNumber = 2,
                title = LocalizedText(
                    en = "2. Features and Versions of Windows",
                    hi = "2. विंडोज की विशेषताएं और संस्करण",
                    gu = "2. વિન્ડોઝની વિશેષતાઓ અને વર્ઝન"
                ),
                introduction = LocalizedText(
                    en = "Over four decades, Windows evolved from an MS-DOS graphical overlay in 1985 into a powerhouse cloud-connected operating system.",
                    hi = "1985 में MS-DOS के एक ग्राफिकल शेल से शुरू होकर विंडोज आज चार दशकों में एक शक्तिशाली, सुरक्षित क्लाउड-कनेक्टेड ऑपरेटिंग सिस्टम बन चुका है।",
                    gu = "1985 માં શરૂ થયેલ વિન્ડોઝ આજે ચાર દાયકામાં અદ્યતન ક્લાઉડ-સક્ષમ ઓપરેટિંગ સિસ્ટમ બની ગયું છે."
                ),
                explanation = LocalizedText(
                    en = "Key evolutionary milestones:\n- Windows 1.0 (1985): First graphical shell over DOS.\n- Windows 3.1 (1992): First massive commercial success with TrueType fonts and solitaire.\n- Windows 95 (1995): Introduced Start Button, Taskbar, Windows Explorer, and 32-bit architecture.\n- Windows 98 (1998): Added USB support and Internet Explorer integration.\n- Windows XP (2001): Legendary rock-solid NT-kernel stability with Luna visual theme.\n- Windows 7 (2009): Renowned for speed, Aero glass graphics, and pinned taskbar icons.\n- Windows 10 (2015): Unified platform for desktop/laptop with Cortana and Virtual Desktops.\n- Windows 11 (2021): Centered taskbar, rounded corners, DirectStorage, and Android app integration.",
                    hi = "प्रमुख संस्करण:\n- Windows 1.0 (1985): DOS पर पहला ग्राफिकल विस्तार।\n- Windows 95 (1995): पहली बार स्टार्ट मेन्यू, टास्कबार और 32-बिट सिस्टम आया।\n- Windows XP (2001): NT कर्नल पर आधारित बेहद स्थिर और लोकप्रिय संस्करण।\n- Windows 7 (2009): एरो ग्लास ग्राफिक्स, उच्च गति और सर्वाधिक लोकप्रिय।\n- Windows 10 (2015): स्टार्ट मेन्यू का नया रूप, वर्चुअल डेस्कटॉप और नियमित अपडेट्स।\n- Windows 11 (2021): स्क्रीन के बीच में टास्कबार, गोल कोने और आधुनिक सुरक्षा।",
                    gu = "મુખ્ય વર્ઝન:\n- Windows 1.0 (1985): પ્રથમ વર્ઝન.\n- Windows 95 (1995): સ્ટાર્ટ બટન અને ટાસ્કબાર ઉમેરાયા.\n- Windows XP (2001): અત્યંત લોકપ્રિય અને સ્થિર વર્ઝન.\n- Windows 7 (2009): ઝડપી અને સુંદર ઇન્ટરફેસ.\n- Windows 10 (2015): આધુનિક અને સુરક્ષિત.\n- Windows 11 (2021): સેન્ટર્ડ ટાસ્કબાર અને લેટેસ્ટ ફીચર્સ."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("NT Kernel", "NT कर्नल (New Technology Kernel)", "NT કર્નલ"),
                        definition = LocalizedText(
                            "The 32-bit and 64-bit core architecture of Windows providing memory protection, hardware abstraction, and high reliability.",
                            "विंडोज का आधुनिक कोर आर्किटेक्चर जो सिस्टम को क्रैश होने से बचाता है और हार्डवेयर को सुरक्षित रखता है।",
                            "વિન્ડોઝનું પાયાનું આર્કિટેક્ચર જે સિસ્ટમને સ્થિરતા અને સુરક્ષા પ્રદાન કરે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Plug and Play (PnP)", "प्लग एंड प्ले (Plug and Play)", "પ્લગ એન્ડ પ્લે"),
                        definition = LocalizedText(
                            "A hardware auto-detection standard that allows external devices to be connected and used without tedious manual driver configuration.",
                            "कंप्यूटर में कोई नया हार्डवेयर (जैसे माउस या पेन ड्राइव) लगाते ही उसे बिना जटिल सेटिंग्स के स्वतः चालू करने की तकनीक।",
                            "નવા સાધનોને કનેક્ટ કરતાં જ કોમ્પ્યુટર આપમેળે તેને વાપરવા માટે તૈયાર કરી દે છે."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Windows 95 revolutionized PC usage with the Start button and taskbar.",
                        "Windows XP unified home and corporate users on the NT architecture.",
                        "64-bit versions can address more than 4 GB of physical RAM, up to several terabytes.",
                        "Modern Windows 10 and 11 feature built-in virtual desktops and cloud sync with OneDrive."
                    ),
                    hi = listOf(
                        "विंडोज 95 ने पहली बार स्टार्ट बटन और टास्कबार पेश किया था।",
                        "विंडोज XP ने होम और प्रोफेशनल दोनों को NT कर्नल पर एकजुट किया।",
                        "64-बिट विंडोज 4 GB से अधिक (कई टेराबाइट तक) रैम का उपयोग कर सकता है।",
                        "विंडोज 10 और 11 में वर्चुअल डेस्कटॉप और वनड्राइव क्लाउड सिंक पहले से शामिल हैं।"
                    ),
                    gu = listOf(
                        "વિન્ડોઝ 95 એ સૌપ્રથમ સ્ટાર્ટ બટન અને ટાસ્કબારની શરૂઆત કરી.",
                        "64-બીટ વર્ઝન 4 GB થી વધુ રેમ વાપરી શકે છે.",
                        "વિન્ડોઝ 10 અને 11 માં ક્લાઉડ સપોર્ટ અને વર્ચ્યુઅલ ડેસ્કટોપ છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Plugging a new USB mouse into a Windows 11 laptop; the Plug and Play service immediately detects the device and it works within 2 seconds without inserting any driver CD.",
                    hi = "लैपटॉप में नई यूएसबी पेन ड्राइव या माउस लगाते ही 2 सेकंड में 'Device ready to use' का संदेश आना और तुरंत काम शुरू हो जाना।",
                    gu = "લેપટોપમાં નવું માઉસ જોડતાં જ તે આપમેળે કોઈપણ સીડી વગર 2 સેકન્ડમાં કામ કરવા લાગે છે."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Windows 1.0 (1985) was the genesis; Windows 95 introduced the modern UX; Windows 11 is the current standard.",
                        "64-bit OS editions are essential for modern computing hardware."
                    ),
                    hi = listOf(
                        "विंडोज 1.0 (1985) से शुरुआत हुई; विंडोज 95 ने आधुनिक इंटरफेस दिया; विंडोज 11 आज का मानक है।",
                        "आधुनिक हार्डवेयर के लिए 64-बिट विंडोज सबसे उपयुक्त है।"
                    ),
                    gu = listOf(
                        "વિન્ડોઝ 1.0 થી શરૂઆત થઈ અને આજે વિન્ડોઝ 11 વિશ્વભરમાં ચાલે છે.",
                        "64-બીટ વર્ઝન વધુ રેમ અને પ્રોસેસિંગ પાવર વાપરી શકે છે."
                    )
                ),
                visualBadge = "versions"
            ),

            // Topic 3
            LessonTopic(
                id = "c3_t3",
                chapterId = 3,
                topicNumber = 3,
                title = LocalizedText(
                    en = "3. Windows Desktop and Its Components",
                    hi = "3. विंडोज डेस्कटॉप और इसके घटक",
                    gu = "3. વિન્ડોઝ ડેસ્કટોપ અને તેના ઘટકો"
                ),
                introduction = LocalizedText(
                    en = "The Desktop is your digital worktable that appears on the monitor immediately after powering on and logging into Windows.",
                    hi = "डेस्कटॉप आपकी डिजिटल कार्यमेज है जो कंप्यूटर चालू होने और लॉगिन करने के ठीक बाद स्क्रीन पर दिखाई देती है।",
                    gu = "ડેસ્કટોપ એ ડિજિટલ વર્કટેબલ છે જે કોમ્પ્યુટર ઓન થતાં જ સ્ક્રીન પર દેખાય છે."
                ),
                explanation = LocalizedText(
                    en = "The Windows Desktop consists of four core building blocks:\n1. Desktop Background (Wallpaper): The full-screen canvas customizable with photographs, solid colors, or slideshows.\n2. Desktop Icons: Graphical shortcuts for applications, system locations (This PC, Recycle Bin), and user files.\n3. Taskbar: The anchor bar at the bottom containing Start, search, running apps, and notification tray.\n4. Mouse Pointer (Cursor): The on-screen pointer manipulated by the mouse to click, double-click, drag, and drop items.\nPressing Windows Key + D instantly minimizes all open windows to reveal the Desktop.",
                    hi = "विंडोज डेस्कटॉप के 4 मुख्य घटक होते हैं:\n1. वॉलपेपर (Background): पूरी स्क्रीन पर दिखने वाला चित्र या रंग।\n2. डेस्कटॉप आइकन: सॉफ्टवेयर, फाइलों और सिस्टम टूल्स (This PC, Recycle Bin) के छोटे ग्राफिकल प्रतीक।\n3. टास्कबार: स्क्रीन के सबसे नीचे की पट्टी जहां स्टार्ट मेन्यू और चल रहे प्रोग्राम होते हैं।\n4. माउस पॉइंटर: स्क्रीन पर तीर का निशान जो क्लिक और ड्रैग करने के काम आता है।\nकीबोर्ड पर Windows Key + D दबाने से सभी खुली खिड़कियां मिनिमाइज होकर डेस्कटॉप दिखने लगता है।",
                    gu = "ડેસ્કટોપના 4 મુખ્ય અંગો છે:\n1. બેકગ્રાઉન્ડ (વોલપેપર): મુખ્ય સ્ક્રીન ચિત્ર.\n2. આઇકન્સ: ફાઇલો, ફોલ્ડર્સ અને સોફ્ટવેરના નાના ચિત્રો.\n3. ટાસ્કબાર: નીચે આવેલી આડી પટ્ટી.\n4. માઉસ પોઇન્ટર: ક્લિક અને ડ્રેગ કરવા માટેનો એરો.\nWindows Key + D દબાવવાથી તમામ પ્રોગ્રામ મિનિમાઇઝ થઈને ડેસ્કટોપ દેખાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Desktop", "डेस्कटॉप (Desktop)", "ડેસ્કટોપ"),
                        definition = LocalizedText(
                            "The primary on-screen workspace representing a physical desk with documents and folders on top.",
                            "विंडोज की मुख्य कार्यक्षेत्र स्क्रीन जो भौतिक मेज की तरह फाइलों और प्रोग्रामों को रखती है।",
                            "કોમ્પ્યુટરની મુખ્ય કાર્યક્ષેત્ર સ્ક્રીન જે ફાઈલો અને ટૂલ્સ દર્શાવે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Wallpaper", "वॉलपेपर (Wallpaper)", "વોલપેપર"),
                        definition = LocalizedText(
                            "The decorative graphic background image displayed behind desktop icons and open windows.",
                            "डेस्कटॉप के बैकग्राउंड में दिखने वाली सजावटी तस्वीर या रंगीन पृष्ठभूमि।",
                            "ડેસ્કટોપના બેકગ્રાઉન્ડમાં રાખવામાં આવતું ચિત્ર."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Windows + D: Toggles showing and hiding the desktop instantly.",
                        "Right-clicking empty desktop space opens View, Sort By, and Display/Personalize settings.",
                        "Standard system icons include: This PC, Recycle Bin, Network, and User Files.",
                        "Icons can be sorted by Name, Size, Item type, and Date modified."
                    ),
                    hi = listOf(
                        "Windows + D: तुरंत डेस्कटॉप देखने और वापस जाने का शॉर्टकट है।",
                        "खाली जगह पर राइट-क्लिक करके View, Sort By और Personalize मेनू खुलता है।",
                        "डेस्कटॉप के मुख्य सिस्टम आइकन हैं: This PC, Recycle Bin, Network।",
                        "आइकनों को नाम, आकार, प्रकार और तिथि के अनुसार क्रमबद्ध (Sort) किया जा सकता है।"
                    ),
                    gu = listOf(
                        "Windows + D શોર્ટકટથી ડેસ્કટોપ સીધું જોઈ શકાય છે.",
                        "ખાલી જગ્યા પર રાઈટ-ક્લિકથી સોર્ટિંગ અને પર્સનલાઇઝ સેટિંગ્સ મળે છે.",
                        "મુખ્ય સિસ્ટમ આઇકન્સ: This PC, Recycle Bin, Network."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Arranging urgent project files on the left of your desktop and placing frequently used software like Tally and Chrome on the right for one-click access.",
                    hi = "अपनी जरूरी फाइलों को डेस्कटॉप पर सामने रखना ताकि बार-बार कंप्यूटर के अंदरूनी फोल्डर न खोलने पड़ें।",
                    gu = "રોજ વપરાતી ફાઇલોને ડેસ્કટોપ પર રાખવી જેથી તેને એક ક્લિકમાં ખોલી શકાય."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "The Desktop is your central launching pad in Windows.",
                        "Use Windows + D as an essential productivity shortcut."
                    ),
                    hi = listOf(
                        "डेस्कटॉप विंडोज में काम शुरू करने का मुख्य आधार है।",
                        "Windows + D एक अत्यंत उपयोगी शॉर्टकट है।"
                    ),
                    gu = listOf(
                        "ડેસ્કટોપ એ વિન્ડોઝનું મુખ્ય પ્રારંભિક સ્ટેશન છે.",
                        "Windows + D શોર્ટકટ ઝડપી કામ માટે ખૂબ જરૂરી છે."
                    )
                ),
                visualBadge = "desktop"
            ),

            // Topic 4
            LessonTopic(
                id = "c3_t4",
                chapterId = 3,
                topicNumber = 4,
                title = LocalizedText(
                    en = "4. Start Menu and Taskbar",
                    hi = "4. स्टार्ट मेन्यू और टास्कबार",
                    gu = "4. સ્ટાર્ટ મેનૂ અને ટાસ્કબાર"
                ),
                introduction = LocalizedText(
                    en = "The Start Menu and Taskbar form the operational command center of Windows, providing instant access to all installed software and ongoing tasks.",
                    hi = "स्टार्ट मेन्यू और टास्कबार विंडोज का कंट्रोल सेंटर हैं, जहाँ से सभी प्रोग्राम चालू किए जाते हैं और खुले हुए कार्यों को प्रबंधित किया जाता है।",
                    gu = "સ્ટાર્ટ મેનૂ અને ટાસ્કબાર વિન્ડોઝનું કમાન્ડ સેન્ટર છે જ્યાંથી તમામ એપ્લિકેશન્સ ઓપરેટ થાય છે."
                ),
                explanation = LocalizedText(
                    en = "The Taskbar is typically anchored across the bottom of the screen. Its major sections include:\n1. Start Button: Clicking it (or pressing Win Key) opens the Start Menu with pinned apps, recommended documents, and power controls (Shut Down, Restart, Sleep).\n2. Search Bar / Icon (Win + S): Fast search for apps, settings, and files.\n3. Task View (Win + Tab): Displays all open windows in virtual desktop spaces.\n4. Pinned & Running Apps: One-click launch and switching between open windows.\n5. System Tray / Notification Area: Clock, volume, Wi-Fi, battery status, and background utilities.",
                    hi = "टास्कबार के मुख्य भाग:\n1. स्टार्ट बटन: इस पर क्लिक करते ही स्टार्ट मेन्यू खुलता है जहाँ सभी ऐप्स और पावर विकल्प (Shut Down, Restart, Sleep) होते हैं।\n2. सर्च बार (Win + S): किसी भी फाइल या सॉफ्टवेयर को नाम लिखकर तुरंत ढूंढना।\n3. टास्क व्यू (Win + Tab): वर्चुअल डेस्कटॉप और खुली खिड़कियां देखना।\n4. पिन किए गए प्रोग्राम: पसंदीदा ऐप्स को एक क्लिक में चालू करना।\n5. सिस्टम ट्रे (Notification Area): घड़ी, वॉल्यूम, नेटवर्क और बैटरी की स्थिति देखना।",
                    gu = "ટાસ્કબારના મુખ્ય ભાગો:\n1. સ્ટાર્ટ બટન: તમામ પ્રોગ્રામ્સ અને શટડાઉન વિકલ્પો.\n2. સર્ચ બાર (Win + S): ફાઇલો અને એપ્સ શોધવા માટે.\n3. રનિંગ એપ્સ: હાલમાં ચાલતા સોફ્ટવેર વચ્ચે સ્વિચ કરવા.\n4. સિસ્ટમ ટ્રે: ઘડિયાળ, સાઉન્ડ અને વાઇ-ફાઇ સ્ટેટસ."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Taskbar", "टास्कबार (Taskbar)", "ટાસ્કબાર"),
                        definition = LocalizedText(
                            "The horizontal bar across the screen bottom displaying the Start button, running programs, and system tray clock.",
                            "स्क्रीन के निचले भाग में स्थित पट्टी जिस पर स्टार्ट बटन, चल रहे प्रोग्राम और घड़ी होती है।",
                            "સ્ક્રીન પર નીચે આવેલી આડી પટ્ટી જે સ્ટાર્ટ બટન અને ચાલતા પ્રોગ્રામ્સ દર્શાવે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("System Tray", "सिस्टम ट्रे (Notification Area)", "સિસ્ટમ ટ્રે"),
                        definition = LocalizedText(
                            "The right-hand section of the taskbar showing background system service icons, network status, audio volume, and clock.",
                            "टास्कबार का दायां भाग जो घड़ी, वॉल्यूम, इंटरनेट कनेक्शन और बैकग्राउंड सेवाओं को दिखाता है।",
                            "ટાસ્કબારનો જમણો ભાગ જે ઘડિયાળ, નેટવર્ક અને બેટરી દર્શાવે છે."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Windows Key or Ctrl + Esc opens the Start Menu directly.",
                        "Win + X opens the Power User 'Quick Link' administrative menu.",
                        "Right-clicking the Taskbar allows unlocking, changing behavior, and hiding badges.",
                        "Pinned taskbar apps can be launched with Win + 1, Win + 2, Win + 3 shortcuts."
                    ),
                    hi = listOf(
                        "Windows Key या Ctrl + Esc दबाकर स्टार्ट मेन्यू तुरंत खोला जा सकता है।",
                        "Win + X दबाने से सिस्टम के जरूरी एडमिनिस्ट्रेटिव टूल्स का मेनू खुलता है।",
                        "टास्कबार पर राइट-क्लिक करके Taskbar settings खोली जा सकती हैं।",
                        "टास्कबार पर पहले, दूसरे, तीसरे ऐप को Win + 1, Win + 2 से सीधे खोला जा सकता है।"
                    ),
                    gu = listOf(
                        "Windows Key અથવા Ctrl + Esc થી સ્ટાર્ટ મેનૂ ખુલે છે.",
                        "Win + X થી એડમિનિસ્ટ્રેટિવ પાવર મેનૂ ખુલે છે.",
                        "ટાસ્કબાર એપ્સને Win + 1, Win + 2 શોર્ટકટથી ખોલી શકાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Pinning the Calculator and MS Word to your Taskbar so you can open them with a single click every day without searching through the Start Menu.",
                    hi = "कैलकुलेटर और एमएस वर्ड को टास्कबार में पिन (Pin) करके रखना ताकि हर बार स्टार्ट मेन्यू में ढूंढे बिना एक क्लिक में खुल जाए।",
                    gu = "રોજિંદા ઉપયોગ માટે કેલ્ક્યુલેટર અને વર્ડને ટાસ્કબાર પર પિન કરી રાખવું."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "The Taskbar tracks multitasking applications.",
                        "The System Tray keeps you informed of battery, time, and connectivity."
                    ),
                    hi = listOf(
                        "टास्कबार पर खुले हुए सभी प्रोग्राम्स दिखाई देते हैं।",
                        "सिस्टम ट्रे समय, नेटवर्क और बैटरी की स्थिति बताता है।"
                    ),
                    gu = listOf(
                        "ટાસ્કબાર ચાલુ પ્રોગ્રામ્સનું સંચાલન કરે છે.",
                        "સિસ્ટમ ટ્રે નેટવર્ક અને સમયની સ્થિતિ આપે છે."
                    )
                ),
                visualBadge = "taskbar"
            ),

            // Topic 5
            LessonTopic(
                id = "c3_t5",
                chapterId = 3,
                topicNumber = 5,
                title = LocalizedText(
                    en = "5. Icons, Shortcuts and Desktop Customization",
                    hi = "5. आइकन, शॉर्टकट और डेस्कटॉप कस्टमाइजेशन",
                    gu = "5. આઇકન, શોર્ટકટ અને ડેસ્કટોપ કસ્ટમાઇઝેશન"
                ),
                introduction = LocalizedText(
                    en = "Personalizing your desktop and understanding the difference between original files and pointer shortcuts improves daily workflow speed.",
                    hi = "डेस्कटॉप को अपनी पसंद अनुसार सजाना और मूल फाइलों बनाम शॉर्टकट के बीच का अंतर समझना काम की गति बढ़ाता है।",
                    gu = "ડેસ્કટોપનું સેટિંગ અને ઓરિજિનલ ફાઇલ તથા શોર્ટકટ વચ્ચેનો તફાવત સમજવો જરૂરી છે."
                ),
                explanation = LocalizedText(
                    en = "Desktop items fall into three categories:\n1. System Icons: This PC, Recycle Bin, Network, Control Panel.\n2. Document & Folder Icons: Actual stored data directories.\n3. Shortcut Icons (.lnk): Small pointer links that point to the actual target executable stored deep inside C:\\Program Files. They are identifiable by a small curved arrow overlay in the bottom-left corner.\nDeleting a shortcut does NOT delete the original software; it merely removes the link.\nTo personalize: Right-click Desktop > Personalize to adjust Themes, Colors, Lock Screen, Dark/Light Mode, and Fonts.",
                    hi = "डेस्कटॉप पर तीन प्रकार के आइकन होते हैं:\n1. सिस्टम आइकन: This PC, Recycle Bin आदि।\n2. सामान्य फाइल/फोल्डर: जिसमें वास्तविक डेटा सुरक्षित होता है।\n3. शॉर्टकट आइकन (.lnk): यह केवल मूल सॉफ्टवेयर तक पहुंचने का सीधा रास्ता (लिंक) होता है। इसके निचले बाएं कोने में एक छोटा मुड़ा हुआ तीर (Arrow) बना होता है।\nयदि आप डेस्कटॉप से शॉर्टकट डिलीट कर देते हैं, तो मूल सॉफ्टवेयर डिलीट नहीं होता!\nडेस्कटॉप सजाने के लिए: खाली जगह पर राइट-क्लिक > Personalize पर जाकर वॉलपेपर, डार्क मोड और थीम बदल सकते हैं।",
                    gu = "ડેસ્કટોપ પર ત્રણ પ્રકારના આઇકન્સ હોય છે:\n1. સિસ્ટમ આઇકન્સ (This PC, Recycle Bin).\n2. ઓરિજિનલ ફાઇલ કે ફોલ્ડર.\n3. શોર્ટકટ આઇકન (.lnk): જેના ખૂણા પર નાનો એરો હોય છે. શોર્ટકટ કાઢી નાખવાથી મૂળ સોફ્ટવેર ડીલીટ થતો નથી.\nરાઇટ-ક્લિક > Personalize માંથી વોલપેપર, કલર અને ડાર્ક મોડ બદલી શકાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Shortcut", "शॉर्टकट (Shortcut .lnk)", "શોર્ટકટ"),
                        definition = LocalizedText(
                            "A small pointer file that provides a direct link to a file, folder, drive, or program stored elsewhere on the system.",
                            "एक छोटा लिंक जो कंप्यूटर में कहीं भी स्थित सॉफ्टवेयर या फाइल को सीधे खोलने का रास्ता देता है।",
                            "કોમ્પ્યુટરમાં ઊંડે સંગ્રહાયેલ ફાઇલ કે પ્રોગ્રામને સીધો ખોલવા માટેનો નાનો લિંક."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Personalization", "पर्सनलाइजेशन (Personalization)", "પર્સનલાઇઝેશન"),
                        definition = LocalizedText(
                            "The settings category in Windows used to modify visual appearance including wallpaper, accent colors, and dark mode.",
                            "विंडोज का वह भाग जहाँ से बैकग्राउंड फोटो, रंग, डार्क मोड और स्क्रीन सेवर बदले जाते हैं।",
                            "વોલપેપર, રંગો અને થીમ્સ બદલીને સ્ક્રીનને પોતાની પસંદ મુજબ ગોઠવવાની પ્રક્રિયા."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Shortcut icons always display a small curved arrow badge in their bottom-left corner.",
                        "Deleting a shortcut never deletes the original program or target file.",
                        "Dark Mode in Windows reduces eye strain in low-light environments.",
                        "To create a shortcut: Right-click target file > Show more options > Send to > Desktop (create shortcut)."
                    ),
                    hi = listOf(
                        "शॉर्टकट आइकन के निचले कोने पर हमेशा एक छोटा तीर (Arrow) होता है।",
                        "शॉर्टकट डिलीट करने से कंप्यूटर का मूल प्रोग्राम कभी नष्ट नहीं होता।",
                        "डार्क मोड (Dark Mode) आंखों को थकान से बचाता है।",
                        "शॉर्टकट बनाने के लिए: फाइल पर राइट-क्लिक > Send to > Desktop (create shortcut) करें।"
                    ),
                    gu = listOf(
                        "શોર્ટકટ આઇકન પર હંમેશા એરોનું નિશાન હોય છે.",
                        "શોર્ટકટ ડિલીટ કરવાથી મૂળ ફાઇલ સુરક્ષિત રહે છે.",
                        "Send to > Desktop દ્વારા સરળતાથી શોર્ટકટ બને છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Creating a desktop shortcut for an Excel marksheet located deep inside 'D:\\ITI_COPA\\Semester1\\Marksheets\\2026.xlsx' so it opens with a single double-click from the desktop.",
                    hi = "ड्राइव के अंदर कई फोल्डरों के भीतर रखी एक्सेल शीट का डेस्कटॉप पर शॉर्टकट बना लेना ताकि बार-बार अंदर न जाना पड़े।",
                    gu = "ઊંડા ફોલ્ડરમાં રહેલી એક્સેલ ફાઇલનો ડેસ્કટોપ શોર્ટકટ બનાવી સીધો ઉપયોગ કરવો."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Shortcuts are pointers, not the actual heavy data files.",
                        "Desktop personalization allows comfortable ergonomic viewing."
                    ),
                    hi = listOf(
                        "शॉर्टकट केवल रास्ता दिखाते हैं, वे मुख्य फाइल नहीं होते।",
                        "डेस्कटॉप सेटिंग्स से काम करने का माहौल अधिक आरामदायक बनता है।"
                    ),
                    gu = listOf(
                        "શોર્ટકટ માત્ર લિંક છે, સાચી ફાઇલ હાર્ડ ડિસ્કમાં સુરક્ષિત રહે છે."
                    )
                ),
                visualBadge = "customization"
            ),

            // Topic 6
            LessonTopic(
                id = "c3_t6",
                chapterId = 3,
                topicNumber = 6,
                title = LocalizedText(
                    en = "6. File and Folder Management",
                    hi = "6. फाइल और फोल्डर प्रबंधन",
                    gu = "6. ફાઇલ અને ફોલ્ડર મેનેજમેન્ટ"
                ),
                introduction = LocalizedText(
                    en = "Systematic file and folder organization is the hallmark of a professional IT technician and Computer Operator.",
                    hi = "फाइलों और फोल्डरों को सही तरीके से व्यवस्थित रखना एक कुशल कंप्यूटर ऑपरेटर (COPA) की सबसे महत्वपूर्ण योग्यता है।",
                    gu = "ફાઇલો અને ફોલ્ડર્સનું વ્યવસ્થિત સંચાલન એ ITI COPA ઓપરેટરનું પાયાનું કૌશલ્ય છે."
                ),
                explanation = LocalizedText(
                    en = "Concept:\n- File: The fundamental unit of data storage on a computer (document, image, video, program). Every file has a name, extension, size, and creation date.\n- Folder (Directory): A digital container used to group and organize related files and subfolders.\nNaming Rules in Windows:\n- A filename can be up to 255 characters long.\n- Reserved forbidden characters that CANNOT be used in names: < > : \" / \\ | ? *\nCommon Extensions:\n- Text: .txt, .docx, .pdf\n- Images: .jpg, .png, .bmp\n- Executables: .exe, .msi, .bat\n- Audio/Video: .mp3, .mp4",
                    hi = "मूल अवधारणा:\n- फाइल (File): कंप्यूटर में डेटा संग्रह की प्राथमिक इकाई (दस्तावेज, फोटो, गाना आदि)। प्रत्येक फाइल का नाम और एक्सटेंशन होता है।\n- फोल्डर (Folder/Directory): फाइलों और अन्य उप-फोल्डरों को एक साथ व्यवस्थित रखने वाला डिब्बा या कंटेनर।\nनामकरण के नियम:\n- फाइल का नाम अधिकतम 255 अक्षरों का हो सकता है।\n- फाइल नाम में इन 9 विशेष चिन्हों का उपयोग वर्जित है: < > : \" / \\ | ? *\nप्रमुख एक्सटेंशन:\n- .txt (टेक्स्ट), .docx (वर्ड), .pdf (दस्तावेज), .xlsx (एक्सेल), .jpg (फोटो), .exe (प्रोग्राम)।",
                    gu = "સમજણ:\n- ફાઇલ: ડેટા સંગ્રહનું પ્રાથમિક એકમ (ટેક્સ્ટ, ફોટો, વિડીયો).\n- ફોલ્ડર: સંબંધિત ફાઇલોને સંગ્રહવા માટેનું પાત્ર (ડિરેક્ટરી).\nનામકરણના નિયમો:\n- મહત્તમ 255 અક્ષરોનું નામ હોઈ શકે છે.\n- નીચેના 9 ચિહ્નો વાપરી શકાતા નથી: < > : \" / \\ | ? *"
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("File Extension", "फाइल एक्सटेंशन (File Extension)", "ફાઇલ એક્સટેન્શન"),
                        definition = LocalizedText(
                            "A suffix following a dot at the end of a filename indicating the file format and application association (e.g. .docx, .xlsx).",
                            "फाइल नाम के बाद डॉट (.) के आगे का भाग जो बताता है कि यह फाइल किस प्रकार की है और किस सॉफ्टवेयर में खुलेगी।",
                            "ફાઇલના નામ પાછળ ડોટ પછી આવતા અક્ષરો જે ફાઇલનો પ્રકાર દર્શાવે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Directory Tree", "डायरेक्टरी ट्री (Directory Tree)", "ડિરેક્ટરી ટ્રી"),
                        definition = LocalizedText(
                            "The hierarchical tree structure of folders inside drives and subfolders inside parent folders.",
                            "ड्राइव, मुख्य फोल्डर और उसके अंदर सब-फोल्डरों की शाखाओं वाली पदानुक्रमित संरचना।",
                            "ડ્રાઇવ, મુખ્ય ફોલ્ડર અને પેટા-ફોલ્ડર્સની વંશવેલા જેવી રચના."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Never use reserved characters: < > : \" / \\ | ? * in filenames.",
                        "Filename limit is 255 characters.",
                        "File extensions determine the default application that opens the file.",
                        "Always organize documents into logically named subfolders by subject and date."
                    ),
                    hi = listOf(
                        "फाइल नाम में कभी भी < > : \" / \\ | ? * का प्रयोग न करें।",
                        "फाइल नाम की अधिकतम लंबाई 255 अक्षर होती है।",
                        "फाइल एक्सटेंशन तय करता है कि फाइल किस प्रोग्राम में खुलेगी।",
                        "हमेशा फाइलों को विषय और तारीख के अनुसार सब-फोल्डर बनाकर रखें।"
                    ),
                    gu = listOf(
                        "નામમાં ખાસ ચિહ્નો વાપરી શકાતા નથી.",
                        "ફાઇલ એક્સટેન્શન સોફ્ટવેર નક્કી કરે છે.",
                        "વ્યવસ્થિત ફોલ્ડર્સ બનાવવાથી ફાઇલો ઝડપથી મળી જાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Creating a main folder 'ITI_COPA_2026', and subfolders 'Trade_Theory', 'Practical_Assignments', and 'Model_Papers' to maintain clean academic records.",
                    hi = "कंप्यूटर में 'ITI_COPA' नाम का मुख्य फोल्डर बनाकर उसके अंदर 'थ्योरी', 'प्रैक्टिकल' और 'ओल्ड_पेपर्स' के अलग-अलग फोल्डर बनाना।",
                    gu = "'ITI_COPA' નામના ફોલ્ડરમાં 'Theory' અને 'Practical' જેવા અલગ ફોલ્ડર બનાવી ફાઇલો ગોઠવવી."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Files store information; folders group and organize files.",
                        "Extensions dictate operating system behavior and file compatibility."
                    ),
                    hi = listOf(
                        "फाइल में जानकारी होती है, फोल्डर फाइलों को व्यवस्थित रखता है।",
                        "एक्सटेंशन से कंप्यूटर फाइल के स्वरूप को पहचानता है।"
                    ),
                    gu = listOf(
                        "ફાઇલ ડેટા સાચવે છે અને ફોલ્ડર તેને સુવ્યવસ્થિત રાખે છે."
                    )
                ),
                visualBadge = "file_mgmt"
            ),

            // Topic 7
            LessonTopic(
                id = "c3_t7",
                chapterId = 3,
                topicNumber = 7,
                title = LocalizedText(
                    en = "7. Windows File Explorer",
                    hi = "7. विंडोज फाइल एक्सप्लोरर",
                    gu = "7. વિન્ડોઝ ફાઇલ એક્સપ્લોરર"
                ),
                introduction = LocalizedText(
                    en = "File Explorer (formerly Windows Explorer) is the official file manager application bundled into all modern Microsoft Windows operating systems.",
                    hi = "फाइल एक्सप्लोरर (पूर्व नाम विंडोज एक्सप्लोरर) विंडोज का आधिकारिक फाइल मैनेजर टूल है जिसके जरिए डिस्क ड्राइव्स और फाइलों को देखा जाता है।",
                    gu = "ફાઇલ એક્સપ્લોરર એ વિન્ડોઝની સત્તાવાર ફાઇલ મેનેજમેન્ટ એપ્લિકેશન છે."
                ),
                explanation = LocalizedText(
                    en = "Launching File Explorer:\n- Press Windows Key + E (Fastest method).\n- Click the yellow folder icon on the taskbar.\nInterface Components:\n1. Title Bar & Tabs (Windows 11): Supports multi-tab browsing just like a web browser.\n2. Ribbon / Command Bar: Quick buttons for Cut, Copy, Paste, Rename, Share, and Delete.\n3. Address Bar: Shows breadcrumb folder path (e.g. This PC > Local Disk (D:) > Projects).\n4. Search Box: Instantly search files by keyword or wildcard (*.docx).\n5. Navigation Pane (Left): Tree view of Quick Access, OneDrive, This PC, and Network.\n6. Main Content Area: Displays folder contents as Extra Large Icons, Large Icons, List, or Detailed view (showing size and modification dates).\n7. Preview Pane (Alt + P) & Details Pane (Alt + Shift + P).",
                    hi = "खोलने का तरीका: Windows Key + E दबाएं।\nइंटरफेस के अंग:\n1. टैब बार: वेब ब्राउज़र की तरह एक ही विंडो में कई टैब खोलना।\n2. रिबन / कमांड बार: Cut, Copy, Paste, Rename और Delete के तुरंत बटन।\n3. एड्रेस बार: वर्तमान फोल्डर का रास्ता (Path) दिखाता है।\n4. सर्च बार: किसी भी फाइल को नाम से खोजना।\n5. नेविगेशन पेन (बायां भाग): This PC, डिस्क ड्राइव्स और फोल्डरों की ट्री लिस्ट।\n6. मुख्य भाग: फाइलों को Details (साइज, तारीख) या Large Icons के रूप में देखना।\n7. प्रिव्यू पेन (Alt + P): बिना फाइल खोले उसका पूर्वावलोकन देखना।",
                    gu = "ખોલવા માટે: Windows Key + E.\nમુખ્ય ભાગો:\n1. નેવિગેશન પેન: તમામ ડ્રાઇવ્સ અને સ્થાનો.\n2. એડ્રેસ બાર: ફાઇલનો પાથ.\n3. સર્ચ બોક્સ: ફાઇલ શોધવા.\n4. ડિટેલ્સ વ્યુ: ફાઇલનું કદ, પ્રકાર અને છેલ્લી તારીખ દર્શાવે છે.\n5. પ્રિવ્યૂ પેન (Alt + P): ફાઇલ ખોલ્યા વગર અંદરનું લખાણ કે ફોટો બતાવે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Navigation Pane", "नेविगेशन पेन (Navigation Pane)", "નેવિગેશન પેન"),
                        definition = LocalizedText(
                            "The vertical panel on the left side of File Explorer displaying the hierarchical tree of computer drives and favorite locations.",
                            "फाइल एक्सप्लोरर के बाईं ओर का पैनल जो कंप्यूटर के सभी ड्राइव्स और मुख्य फोल्डरों की ट्री-संरचना दिखाता है।",
                            "ડાબી બાજુ આવેલી પેનલ જે ડ્રાઇવ્સ અને ક્વિક એક્સેસ લિંક્સ દર્શાવે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Path", "फाइल पाथ (File Path)", "ફાઇલ પાથ"),
                        definition = LocalizedText(
                            "The exact address specifying the drive, directory, and subdirectories leading to a file (e.g., C:\\Users\\Student\\Notes.txt).",
                            "कंप्यूटर में किसी फाइल का पूरा पता जैसे ड्राइव का नाम और सभी फोल्डरों का क्रम।",
                            "કોમ્પ્યુટરમાં ફાઇલનું ચોક્કસ સરનામું (જેમ કે C:\\Users\\Student\\file.txt)."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Windows Key + E: Shortcut to open File Explorer instantly.",
                        "Alt + P: Toggles the file Preview Pane.",
                        "Alt + Enter: Displays the Properties dialog for the selected file/folder.",
                        "F4: Drops down the address bar path history."
                    ),
                    hi = listOf(
                        "Windows Key + E: फाइल एक्सप्लोरर तुरंत खोलने का शॉर्टकट।",
                        "Alt + P: प्रिव्यू पेन को चालू या बंद करता है।",
                        "Alt + Enter: चयनित फाइल की प्रॉपर्टीज (साइज, सुरक्षा) खोलता है।",
                        "F4: एड्रेस बार का पाथ इतिहास दिखाता है।"
                    ),
                    gu = listOf(
                        "Windows Key + E થી ફાઇલ એક્સપ્લોરર સીધું ખુલે છે.",
                        "Alt + P થી પ્રિવ્યૂ પેન ચાલુ/બંધ થાય છે.",
                        "Alt + Enter થી ફાઇલ પ્રોપર્ટીઝ ખુલે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Using File Explorer search box with '*.pdf' to instantly locate all PDF textbooks on your whole computer within seconds.",
                    hi = "फाइल एक्सप्लोरर के सर्च बॉक्स में '*.pdf' लिखकर कंप्यूटर की सभी पीडीएफ किताबों को एक झटके में ढूंढ लेना।",
                    gu = "સર્ચ બોક્સમાં '*.pdf' લખી કોમ્પ્યુટરની બધી પીડીએફ ફાઇલો એકસાથે શોધવી."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "File Explorer is your master navigation portal for all storage drives.",
                        "Mastering Windows + E and Details view accelerates administrative IT work."
                    ),
                    hi = listOf(
                        "फाइल एक्सप्लोरर कंप्यूटर के सभी स्टोरेज ड्राइव्स का मुख्य प्रवेश द्वार है।",
                        "Windows + E और डिटेल्स व्यू काम को अत्यंत तेज और व्यवस्थित बनाते हैं।"
                    ),
                    gu = listOf(
                        "ફાઇલ એક્સપ્લોરર એ કોમ્પ્યુટરની તમામ ફાઇલો મેનેજ કરવા માટેનું શ્રેષ્ઠ ટૂલ છે."
                    )
                ),
                visualBadge = "explorer"
            ),

            // Topic 8
            LessonTopic(
                id = "c3_t8",
                chapterId = 3,
                topicNumber = 8,
                title = LocalizedText(
                    en = "8. Creating, Copying, Moving, Renaming and Deleting Files",
                    hi = "8. फाइलें बनाना, कॉपी करना, मूव करना, नाम बदलना और डिलीट करना",
                    gu = "8. ફાઇલો બનાવવી, કોપી, મૂવ, નામ બદલવું અને ડિલીટ કરવું"
                ),
                introduction = LocalizedText(
                    en = "Mastering file manipulation keyboard shortcuts and clipboard operations is essential for everyday computer proficiency.",
                    hi = "फाइल संचालन जैसे कॉपी, कट, पेस्ट, नाम बदलना और डिलीट करने के शॉर्टकट जानना हर कंप्यूटर ऑपरेटर के लिए अनिवार्य है।",
                    gu = "ફાઇલોની કોપી, કટ, પેસ્ટ અને ડિલીટ જેવી મૂળભૂત ક્રિયાઓ ઝડપી કામ માટે ખૂબ જરૂરી છે."
                ),
                explanation = LocalizedText(
                    en = "Step-by-Step Operations:\n1. Create Folder: Press Ctrl + Shift + N or right-click > New > Folder.\n2. Copy (Ctrl + C): Duplicates selected files into clipboard memory; original stays intact.\n3. Cut / Move (Ctrl + X): Prepares selected files to be moved to a new destination.\n4. Paste (Ctrl + V): Places clipboard contents into the active target directory.\n5. Rename (F2): Activates name box to change filename without touching the extension.\n6. Delete (Delete Key): Moves files into Recycle Bin for safety.\n7. Select All (Ctrl + A): Selects every item in the active window.\n8. Non-contiguous selection: Hold Ctrl while clicking distinct items.\n9. Range selection: Click first item, hold Shift, and click last item.",
                    hi = "मुख्य संचालन विधि:\n1. नया फोल्डर बनाना: Ctrl + Shift + N दबाएं।\n2. कॉपी (Ctrl + C): मूल फाइल अपनी जगह रहती है और क्लिपबोर्ड में प्रतिलिपि बनती है।\n3. कट / मूव (Ctrl + X): फाइल को एक स्थान से हटाकर दूसरे स्थान ले जाने के लिए तैयार करना।\n4. पेस्ट (Ctrl + V): कॉपी या कट की गई फाइल को नए स्थान पर रखना।\n5. नाम बदलना (F2): चयनित फाइल का नाम तुरंत एडिट करना।\n6. डिलीट (Delete): फाइल को रीसाइकिल बिन में भेजना।\n7. सभी का चयन (Ctrl + A): फोल्डर की सभी फाइलों को एक साथ चुनना।\n8. अलग-अलग फाइलें चुनना: Ctrl दबाकर अलग-अलग फाइलों पर क्लिक करना।\n9. लगातार फाइलों का चयन: पहली फाइल चुनकर Shift दबाए रखते हुए अंतिम फाइल पर क्लिक करना।",
                    gu = "મુખ્ય ક્રિયાઓ:\n1. નવું ફોલ્ડર: Ctrl + Shift + N.\n2. કોપી: Ctrl + C (નકલ બનાવે છે).\n3. કટ/ખસેડવું: Ctrl + X (મૂળ જગ્યાએથી ખસેડે છે).\n4. પેસ્ટ: Ctrl + V.\n5. રીનેમ: F2.\n6. ડિલીટ: Delete કી.\n7. તમામ પસંદગી: Ctrl + A."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Clipboard", "क्लिपबोर्ड (Clipboard)", "ક્લિપબોર્ડ"),
                        definition = LocalizedText(
                            "A temporary RAM memory buffer that holds cut or copied data until it is pasted elsewhere.",
                            "कंप्यूटर की अस्थाई मेमोरी (RAM) का वह हिस्सा जो कॉपी या कट की गई सामग्री को पेस्ट होने तक सुरक्षित रखता है।",
                            "ટેમ્પરરી મેમરી જે કટ કે કોપી કરેલ ડેટા પેસ્ટ થાય ત્યાં સુધી સાચવે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Drag and Drop", "ड्रैग एंड ड्रॉप (Drag and Drop)", "ડ્રેગ એન્ડ ડ્રોપ"),
                        definition = LocalizedText(
                            "Pointing to an item, holding down the primary mouse button, moving it across the screen, and releasing to move or copy.",
                            "माउस का बायां बटन दबाकर किसी फाइल को खींचना और दूसरे फोल्डर में ले जाकर छोड़ देना।",
                            "માઉસથી ફાઇલને પકડીને ખેંચી બીજી જગ્યાએ મૂકવાની પ્રક્રિયા."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Ctrl + C (Copy) vs Ctrl + X (Cut): Copy keeps original; Cut moves original.",
                        "Ctrl + V pastes clipboard content.",
                        "F2 renames the selected item immediately.",
                        "Ctrl + Shift + N creates a new folder in one step."
                    ),
                    hi = listOf(
                        "Ctrl + C से प्रतिलिपि बनती है; Ctrl + X से मूल फाइल स्थानांतरित होती है।",
                        "Ctrl + V से कॉपी या कट की गई सामग्री पेस्ट होती है।",
                        "F2 की दबाने से नाम तुरंत बदला जा सकता है।",
                        "Ctrl + Shift + N नया फोल्डर बनाने का सबसे तेज शॉर्टकट है।"
                    ),
                    gu = listOf(
                        "Ctrl + C કોપી માટે, Ctrl + X કટ માટે વપરાય છે.",
                        "Ctrl + V થી પેસ્ટ થાય છે.",
                        "F2 થી ફાઇલનું નામ બદલી શકાય છે.",
                        "Ctrl + Shift + N થી નવું ફોલ્ડર બને છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Using Ctrl + A in your Downloads folder, then holding Ctrl and clicking 2 important files to deselect them, and pressing Delete to clear all other junk downloads in 3 seconds.",
                    hi = "डाउनलोड्स फोल्डर में Ctrl + A दबाकर सभी फाइलें चुनना और काम की दो फाइलें Ctrl दबाकर छोड़ते हुए बाकी सारा कचरा एक साथ डिलीट करना।",
                    gu = "ડાઉનલોડ્સ ફોલ્ડરમાંથી નકામી ફાઇલો શોર્ટકટ કી વડે ઝડપથી સાફ કરવી."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Keyboard shortcuts are 10x faster than mouse right-click menus.",
                        "The clipboard mediates all Copy/Paste operations in RAM."
                    ),
                    hi = listOf(
                        "कीबोर्ड शॉर्टकट माउस मेन्यू से 10 गुना तेज काम करते हैं।",
                        "क्लिपबोर्ड रैम में कॉपी किए गए डेटा को संभालता है।"
                    ),
                    gu = listOf(
                        "કીબોર્ડ શોર્ટકટ્સથી ફાઇલ મેનેજમેન્ટ ખૂબ ઝડપી બને છે."
                    )
                ),
                visualBadge = "file_actions"
            ),

            // Topic 9
            LessonTopic(
                id = "c3_t9",
                chapterId = 3,
                topicNumber = 9,
                title = LocalizedText(
                    en = "9. Recycle Bin and File Recovery",
                    hi = "9. रीसाइकिल बिन और फाइल रिकवरी",
                    gu = "9. રિસાઇકલ બિન અને ફાઇલ રિકવરી"
                ),
                introduction = LocalizedText(
                    en = "The Recycle Bin is the safety net of Windows, acting as a temporary holding area protecting users from accidental data loss.",
                    hi = "रीसाइकिल बिन विंडोज का एक सुरक्षा चक्र है, जो गलती से डिलीट हुई फाइलों को सुरक्षित रखकर डेटा नुकसान से बचाता है।",
                    gu = "રિસાઇકલ બિન વિન્ડોઝનું સેફ્ટી નેટ છે જે ભૂલથી ડીલીટ થયેલી ફાઇલોને બચાવે છે."
                ),
                explanation = LocalizedText(
                    en = "How the Recycle Bin Operates:\n- When you delete a file from internal hard drives (e.g., C: or D:), Windows does not physically wipe it immediately. It moves it to a hidden folder (\$Recycle.Bin) and displays it in the Recycle Bin on your desktop.\n- Restoring Files: Open Recycle Bin, select file, right-click and choose 'Restore'. The file returns to its exact original path.\n- Emptying Recycle Bin: Purges files permanently to reclaim disk space.\n- Shift + Delete (Permanent Delete): Completely bypasses the Recycle Bin! Use with extreme caution.\nCRITICAL RULE: Files deleted from removable USB Pen Drives or network shares NEVER go to the Recycle Bin! They are purged immediately.",
                    hi = "रीसाइकिल बिन की कार्यप्रणाली:\n- जब आप आंतरिक हार्ड डिस्क से कोई फाइल डिलीट करते हैं, तो वह हमेशा के लिए नष्ट नहीं होती, बल्कि डेस्कटॉप पर रीसाइकिल बिन में चली जाती है।\n- फाइल वापस पाना (Restore): रीसाइकिल बिन खोलें, फाइल पर राइट-क्लिक करें और 'Restore' चुनें। फाइल अपने पुराने फोल्डर में लौट जाएगी।\n- रीसाइकिल बिन खाली करना (Empty): फाइलों को हमेशा के लिए मिटाकर हार्ड डिस्क स्पेस खाली करना।\n- Shift + Delete (स्थायी डिलीट): फाइल को रीसाइकिल बिन में भेजे बिना सीधे हमेशा के लिए नष्ट करना।\nमहत्वपूर्ण नियम: यूएसबी पेन ड्राइव या नेटवर्क से डिलीट की गई फाइलें रीसाइकिल बिन में कभी नहीं जातीं! वे तुरंत नष्ट हो जाती हैं।",
                    gu = "કાર્યપદ્ધતિ:\n- હાર્ડ ડિસ્કમાંથી ડિલીટ કરેલી ફાઇલ રિસાઇકલ બિનમાં સંગ્રહાય છે.\n- Restore: ફાઇલને તેના મૂળ સ્થાને પાછી લાવે છે.\n- Empty Recycle Bin: તમામ ફાઇલો કાયમ માટે કાઢી જગ્યા ખાલી કરે છે.\n- Shift + Delete: ફાઇલને રિસાઇકલ બિનમાં મોકલ્યા વગર સીધી જ ડિલીટ કરે છે.\nધ્યાન રાખો: પેન ડ્રાઇવમાંથી ડિલીટ કરેલી ફાઇલ રિસાઇકલ બિનમાં જતી નથી!"
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Recycle Bin", "रीसाइकिल बिन (Recycle Bin)", "રિસાઇકલ બિન"),
                        definition = LocalizedText(
                            "A special system storage location where deleted files from local hard drives are held until permanently purged or restored.",
                            "विंडोज का एक विशेष फोल्डर जहाँ डिलीट की गई फाइलें तब तक सुरक्षित रहती हैं जब तक उन्हें पूरी तरह मिटाया या रिस्टोर न किया जाए।",
                            "વિન્ડોઝનું ખાસ ફોલ્ડર જ્યાં ડિલીટ કરેલી ફાઇલો હંગામી ધોરણે સંગ્રહાય છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Restore", "रिस्टोर (Restore)", "રિસ્ટોર"),
                        definition = LocalizedText(
                            "The process of recovering a deleted file from the Recycle Bin and placing it back into its exact original folder.",
                            "रीसाइकिल बिन से डिलीट की गई फाइल को उसके ठीक मूल स्थान पर वापस भेजने की प्रक्रिया।",
                            "ડિલીટ થયેલી ફાઇલને તેના જૂના ફોલ્ડરમાં પાછી મૂકવાની ક્રિયા."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Delete key moves files to Recycle Bin (recoverable).",
                        "Shift + Delete permanently erases files (cannot be restored from Recycle Bin).",
                        "Files deleted from USB Flash Drives do NOT enter the Recycle Bin.",
                        "Emptying the Recycle Bin permanently recovers storage capacity on disk."
                    ),
                    hi = listOf(
                        "Delete की दबाने पर फाइल रीसाइकिल बिन में जाती है (वापस आ सकती है)।",
                        "Shift + Delete दबाने पर फाइल स्थायी रूप से नष्ट होती है।",
                        "पेन ड्राइव से डिलीट की गई फाइलें रीसाइकिल बिन में नहीं जातीं।",
                        "Empty Recycle Bin करने पर डिस्क स्पेस खाली होता है।"
                    ),
                    gu = listOf(
                        "Delete કીથી ફાઇલ રિસાઇકલ બિનમાં જાય છે.",
                        "Shift + Delete થી કાયમ માટે ડિલીટ થાય છે.",
                        "USB પેન ડ્રાઇવની ફાઇલો રિસાઇકલ બિનમાં જતી નથી."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Accidentally pressing Delete on your COPA practical record file. You simply open the Recycle Bin on desktop, right-click the file, and click 'Restore'. It reappears instantly in your documents folder.",
                    hi = "गलती से डिलीट हो गई असाइनमेंट फाइल को रीसाइकिल बिन में जाकर राइट-क्लिक करके 'Restore' करना और उसे ठीक पुराने फोल्डर में वापस पाना।",
                    gu = "ભૂલથી ડિલીટ થયેલી અસાઇનમેન્ટ ફાઇલને રિસાઇકલ બિનમાંથી Restore કરી પાછી મેળવવી."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "The Recycle Bin saves you from mistakes.",
                        "Never use Shift + Delete unless you are 100% sure you will never need the data again."
                    ),
                    hi = listOf(
                        "रीसाइकिल बिन गलतियों से बचाता है।",
                        "जब तक पूरी तरह निश्चित न हों, कभी Shift + Delete न करें।"
                    ),
                    gu = listOf(
                        "રિસાઇકલ બિન આકસ્મિક ભૂલોથી બચાવે છે.",
                        "Shift + Delete નો ઉપયોગ સાવચેતીપૂર્વક કરવો."
                    )
                ),
                visualBadge = "recycle_bin"
            ),

            // Topic 10
            LessonTopic(
                id = "c3_t10",
                chapterId = 3,
                topicNumber = 10,
                title = LocalizedText(
                    en = "10. Control Panel and Windows Settings",
                    hi = "10. कंट्रोल पैनल और विंडोज सेटिंग्स",
                    gu = "10. કંટ્રોલ પેનલ અને વિન્ડોઝ સેટિંગ્સ"
                ),
                introduction = LocalizedText(
                    en = "Windows provides two configuration interfaces: the classic administrative Control Panel and the modern, touch-friendly Windows Settings app.",
                    hi = "विंडोज में कंप्यूटर की सेटिंग्स बदलने के दो मुख्य साधन होते हैं: पारंपरिक कंट्रोल पैनल और आधुनिक विंडोज सेटिंग्स ऐप।",
                    gu = "વિન્ડોઝમાં સિસ્ટમ રૂપરેખાંકિત કરવા માટે કંટ્રોલ પેનલ અને આધુનિક સેટિંગ્સ એપ્લિકેશન આવેલા છે."
                ),
                explanation = LocalizedText(
                    en = "Comparison:\n1. Windows Settings (Win + I):\n- Modern, clean, touch-friendly interface.\n- Categories: System, Devices, Network & Internet, Personalization, Apps, Accounts, Time & Language, Gaming, Accessibility, Privacy & Security, Windows Update.\n2. Control Panel (Run: 'control'):\n- Classic administrative hub with powerful legacy applets.\n- Views: Category view, Large icons, Small icons.\n- Core Applets: Programs and Features (Uninstall apps), Device Manager, Power Options, Administrative Tools, Sound, and File Explorer Options.\nMicrosoft is gradually porting all legacy Control Panel features into modern Windows Settings.",
                    hi = "तुलना:\n1. विंडोज सेटिंग्स (Win + I):\n- आधुनिक, टच-अनुकूल और सरल इंटरफेस।\n- श्रेणियां: सिस्टम, डिवाइसेस, नेटवर्क, पर्सनलाइजेशन, ऐप्स, अकाउंट्स, अपडेट्स।\n2. कंट्रोल पैनल (रन बॉक्स में 'control' टाइप करें):\n- क्लासिक और शक्तिशाली प्रशासनिक केंद्र।\n- मुख्य एप्लेट्स: Programs and Features (सॉफ्टवेयर अनइंस्टॉल करना), Device Manager, Sound, Power Options।\nमाइक्रोसॉफ्ट धीरे-धीरे कंट्रोल पैनल की सभी सुविधाओं को आधुनिक सेटिंग्स ऐप में स्थानांतरित कर रहा है।",
                    gu = "સરખામણી:\n1. વિન્ડોઝ સેટિંગ્સ (Win + I): આધુનિક, સરળ અને ટચ-ફ્રેન્ડલી ઇન્ટરફેસ.\n2. કંટ્રોલ પેનલ ('control' કમાન્ડ): વિન્ડોઝનું જૂનું પાવરફુલ એડમિનિસ્ટ્રેટિવ કેન્દ્ર જેમાં Programs and Features, Device Manager અને Sound વિકલ્પો છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Control Panel", "कंट्रोल पैनल (Control Panel)", "કંટ્રોલ પેનલ"),
                        definition = LocalizedText(
                            "The legacy centralized administrative console in Windows used to configure hardware drivers, system security, and user accounts.",
                            "विंडोज का केंद्रीय प्रशासनिक केंद्र जहाँ से हार्डवेयर, सॉफ्टवेयर और सुरक्षा की गहरी सेटिंग्स बदली जाती हैं।",
                            "વિન્ડોઝનું મુખ્ય વહીવટી કન્સોલ જે સિસ્ટમ હાર્ડવેર અને સોફ્ટવેરનું નિયંત્રણ કરે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Device Manager", "डिवाइस मैनेजर (Device Manager)", "ડિવાઇસ મેનેજર"),
                        definition = LocalizedText(
                            "An applet that lists all connected hardware components and driver installation statuses.",
                            "वह टूल जो कंप्यूटर से जुड़े सभी हार्डवेयर (कीबोर्ड, डिस्प्ले, साउंड) और उनके ड्राइवरों की सूची दिखाता है।",
                            "કમ્પ્યુટર સાથે જોડાયેલા તમામ હાર્ડવેર અને ડ્રાઇવર્સની સ્થિતિ દર્શાવતું ટૂલ."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Windows Key + I opens the Windows Settings app instantly.",
                        "Typing 'control' in the Run dialog (Win + R) launches the classic Control Panel.",
                        "Device Manager displays yellow warning triangles on missing or corrupt hardware drivers.",
                        "Programs and Features in Control Panel safely uninstalls desktop software."
                    ),
                    hi = listOf(
                        "Windows Key + I दबाने से आधुनिक सेटिंग्स ऐप तुरंत खुलता है।",
                        "Win + R में 'control' लिखकर Enter दबाने पर क्लासिक कंट्रोल पैनल खुलता है।",
                        "डिवाइस मैनेजर में ड्राइवर की खराबी होने पर पीला चेतावनी चिन्ह दिखाई देता है।",
                        "Programs and Features से सॉफ्टवेयर को सुरक्षित अनइंस्टॉल किया जाता है।"
                    ),
                    gu = listOf(
                        "Windows Key + I થી સેટિંગ્સ ખુલે છે.",
                        "રન બોક્સમાં 'control' લખવાથી કંટ્રોલ પેનલ ખુલે છે.",
                        "ડિવાઇસ મેનેજર હાર્ડવેર ડ્રાઇવર્સ તપાસવા માટે વપરાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Opening Control Panel > Programs and Features to safely uninstall an obsolete antivirus trial that is slowing down your laptop.",
                    hi = "कंट्रोल पैनल में Programs and Features खोलकर पुराने ट्रायल सॉफ्टवेयर को अनइंस्टॉल करना ताकि कंप्यूटर तेज चले।",
                    gu = "કંટ્રોલ પેનલમાંથી નકામા સોફ્ટવેરને અનીન્સ્ટોલ કરી લેપટોપ ઝડપી બનાવવું."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Use Settings for everyday personal tweaks; use Control Panel for deeper legacy administrative tasks.",
                        "Windows Key + I is the fastest route to settings."
                    ),
                    hi = listOf(
                        "दैनिक सेटिंग्स के लिए Settings ऐप और तकनीकी कार्यों के लिए Control Panel का उपयोग करें।",
                        "Windows Key + I सेटिंग्स खोलने का सबसे तेज तरीका है।"
                    ),
                    gu = listOf(
                        "સામાન્ય સેટિંગ્સ માટે Settings અને ટેકનિકલ કામ માટે Control Panel વપરાય છે."
                    )
                ),
                visualBadge = "settings"
            ),

            // Topic 11
            LessonTopic(
                id = "c3_t11",
                chapterId = 3,
                topicNumber = 11,
                title = LocalizedText(
                    en = "11. User Accounts and Account Management",
                    hi = "11. यूजर अकाउंट और अकाउंट प्रबंधन",
                    gu = "11. યુઝર એકાઉન્ટ અને એકાઉન્ટ મેનેજમેન્ટ"
                ),
                introduction = LocalizedText(
                    en = "Windows allows multiple people to share a single physical computer securely with isolated private documents and settings.",
                    hi = "विंडोज कई उपयोगकर्ताओं को अलग-अलग पासवर्ड, फाइलों और सेटिंग्स के साथ एक ही कंप्यूटर साझा करने की अनुमति देता है।",
                    gu = "વિન્ડોઝમાં એક જ કોમ્પ્યુટર પર અલગ અલગ લોકો પોતાના ખાનગી એકાઉન્ટ બનાવી કામ કરી શકે છે."
                ),
                explanation = LocalizedText(
                    en = "User Account Types:\n1. Administrator Account: Has unrestricted complete control over the system. Can install software, modify registry settings, access all files, and manage other accounts.\n2. Standard User Account: Can use installed apps and save personal documents in their own profile (C:\\Users\\Username), but CANNOT install system-wide software or modify system settings without admin credentials.\n3. Microsoft Account vs Local Account: A Microsoft account syncs settings, OneDrive, and store apps via email; a Local account operates purely offline on that specific PC.\n4. User Account Control (UAC): A security feature that dims the screen and prompts for confirmation whenever a program attempts to make system-level changes.\nShortcut: Windows Key + L locks the screen instantly.",
                    hi = "अकाउंट के प्रकार:\n1. एडमिनिस्ट्रेटर (Administrator): कंप्यूटर का मालिक या मुख्य प्रबंधक, जिसे सॉफ्टवेयर इनस्टॉल करने और सभी फाइलों को बदलने का पूर्ण अधिकार होता है।\n2. स्टैंडर्ड यूजर (Standard User): केवल अपने निजी फोल्डर में काम कर सकता है; सिस्टम सेटिंग्स बदलने या सॉफ्टवेयर इनस्टॉल करने के लिए एडमिनिस्ट्रेटर की अनुमति चाहिए।\n3. लोकल अकाउंट बनाम माइक्रोसॉफ्ट अकाउंट: लोकल अकाउंट बिना इंटरनेट केवल उसी पीसी पर काम करता है; माइक्रोसॉफ्ट अकाउंट ईमेल से क्लाउड सिंक करता है।\n4. User Account Control (UAC): स्क्रीन को हल्का काला करके अनुमति मांगने वाला सुरक्षा कवच।\nशॉर्टकट: Windows Key + L दबाकर स्क्रीन को तुरंत लॉक करें।",
                    gu = "યુઝર એકાઉન્ટના પ્રકાર:\n1. એડમિનિસ્ટ્રેટર: સર્વોચ્ચ સત્તા ધરાવતું એકાઉન્ટ જે તમામ સેટિંગ્સ અને સોફ્ટવેર ઇન્સ્ટોલેશન કરી શકે છે.\n2. સ્ટાન્ડર્ડ એકાઉન્ટ: માત્ર સામાન્ય ઉપયોગ માટેનું એકાઉન્ટ.\n3. UAC (User Account Control): સિસ્ટમમાં ફેરફાર કરતી વખતે મંજૂરી માંગતી સુરક્ષા.\nWindows Key + L થી પીસી તરત જ લોક થાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Administrator", "एडमिनिस्ट्रेटर (Administrator)", "એડમિનિસ્ટ્રેટર"),
                        definition = LocalizedText(
                            "A user account endowed with full system privileges, allowed to configure security, install drivers, and manage all user profiles.",
                            "सर्वोच्च अधिकारों वाला मुख्य अकाउंट जो सिस्टम की सुरक्षा, सॉफ्टवेयर इंस्टॉलेशन और अन्य अकाउंट्स का प्रबंधन करता है।",
                            "સંપૂર્ણ પરવાનગી ધરાવતું એકાઉન્ટ જે સિસ્ટમ સુરક્ષા અને એપ્લિકેશન્સનું સંચાલન કરે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("UAC", "UAC (User Account Control)", "UAC"),
                        definition = LocalizedText(
                            "A Windows security infrastructure that blocks unauthorized automatic installation of malware by requiring administrator authorization.",
                            "विंडोज का सुरक्षा तंत्र जो किसी भी अनधिकृत सॉफ्टवेयर को बिना एडमिन की अनुमति के सिस्टम बदलने से रोकता है।",
                            "અનધિકૃત સોફ્ટવેરને પરવાનગી વગર સિસ્ટમ બદલતા અટકાવતું સુરક્ષા ફીચર."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Standard user accounts prevent malware from silently installing without permission.",
                        "Windows Key + L locks the screen instantly when walking away.",
                        "User profiles store individual documents under C:\\Users\\<Username>\\.",
                        "UAC protects the system by requesting explicit confirmation before privileged actions."
                    ),
                    hi = listOf(
                        "स्टैंडर्ड अकाउंट वायरस और मैलवेयर को गुपचुप इनस्टॉल होने से रोकता है।",
                        "सीट से उठते समय Windows Key + L दबाकर कंप्यूटर तुरंत लॉक करें।",
                        "प्रत्येक यूजर का डेटा C:\\Users\\<Username>\\ फोल्डर में सुरक्षित रहता है।",
                        "UAC अनधिकृत बदलावों को रोकने के लिए अनुमति मांगता है।"
                    ),
                    gu = listOf(
                        "સ્ટાન્ડર્ડ એકાઉન્ટ સિસ્ટમને વાયરસથી સુરક્ષિત રાખે છે.",
                        "Windows Key + L થી પીસી લોક કરી શકાય છે.",
                        "દરેક યુઝરનો ડેટા C:\\Users\\ માં અલગ સંગ્રહાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "In an ITI computer lab, the instructor has the Administrator account password, while each student logs in using a Standard User Account so no student can accidentally delete system files or install unapproved games.",
                    hi = "आईटीआई कंप्यूटर लैब में इंस्ट्रक्टर के पास एडमिनिस्ट्रेटर पासवर्ड होता है, जबकि सभी छात्र स्टैंडर्ड अकाउंट से लॉगिन करते हैं ताकि कोई सिस्टम फाइल न बिगाड़ सके।",
                    gu = "કોલેજ કે લેબમાં વિદ્યાર્થીઓને સ્ટાન્ડર્ડ એકાઉન્ટ આપવામાં આવે છે જેથી તેઓ સિસ્ટમ સેટિંગ્સ બગાડી ન શકે."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Keep daily computing on Standard accounts for security.",
                        "Always lock your workstation with Win + L when leaving your desk."
                    ),
                    hi = listOf(
                        "सुरक्षा के लिए दैनिक काम स्टैंडर्ड अकाउंट से करना बेहतर है।",
                        "सीट छोड़ते ही Win + L से स्क्रीन लॉक करना एक पेशेवर आदत है।"
                    ),
                    gu = listOf(
                        "સુરક્ષા માટે Win + L થી પીસી લોક રાખવું જરૂરી છે."
                    )
                ),
                visualBadge = "accounts"
            ),

            // Topic 12
            LessonTopic(
                id = "c3_t12",
                chapterId = 3,
                topicNumber = 12,
                title = LocalizedText(
                    en = "12. Windows System Tools and Accessories",
                    hi = "12. विंडोज सिस्टम टूल्स और एक्सेसरीज",
                    gu = "12. વિન્ડોઝ સિસ્ટમ ટૂલ્સ અને એક્સેસરીઝ"
                ),
                introduction = LocalizedText(
                    en = "Windows comes pre-equipped with an array of powerful built-in utility programs for productivity, monitoring, and disk maintenance.",
                    hi = "विंडोज में रोजमर्रा के कार्यों, सिस्टम की निगरानी और हार्ड डिस्क के रखरखाव के लिए कई उपयोगी इनबिल्ट टूल्स पहले से मौजूद होते हैं।",
                    gu = "વિન્ડોઝમાં સિસ્ટમ મોનિટરિંગ અને રોજિંદા કામ માટે ઘણા ઉપયોગી ઇનબિલ્ટ ટૂલ્સ આપેલા છે."
                ),
                explanation = LocalizedText(
                    en = "Essential Windows Accessories & Tools:\n1. Task Manager (Ctrl + Shift + Esc): Real-time monitor of CPU, RAM, Disk, and Network usage. Allows forcibly ending frozen unresponsive applications.\n2. Snipping Tool / Snip & Sketch (Win + Shift + S): Captures rectangular, window, or full-screen screenshots.\n3. Notepad: Lightweight plain text editor (.txt) essential for writing raw text and code.\n4. Paint / Paint 3D: Basic raster graphics editing and image resizing.\n5. Calculator (calc): Standard, scientific, programmer (hex/bin), and unit converter.\n6. Character Map: Utility to insert special Unicode symbols and foreign letters.\n7. Disk Cleanup (cleanmgr): Deletes temporary cache files to reclaim disk space.\n8. Defragment and Optimize Drives: Reorganizes fragmented file clusters on HDDs for faster read performance.\n9. Remote Desktop Connection: Securely connects to and controls remote Windows computers across networks.",
                    hi = "प्रमुख इनबिल्ट टूल्स:\n1. टास्क मैनेजर (Ctrl + Shift + Esc): CPU, रैम और डिस्क का उपयोग दिखाता है और हैंग हुए प्रोग्राम को बंद करता है।\n2. स्निपिंग टूल (Win + Shift + S): स्क्रीन का स्क्रीनशॉट लेने का मुख्य साधन।\n3. नोटपैड (Notepad): साधारण टेक्स्ट (.txt) फाइलें बनाने और कोड लिखने का टूल।\n4. पेंट (Paint): फोटो एडिट और रिसाइज करने का ग्राफिक्स टूल।\n5. कैलकुलेटर (Calculator): सामान्य, वैज्ञानिक और प्रोग्रामर (Binary/Hex) गणना।\n6. डिस्क क्लीनअप (Disk Cleanup): अनावश्यक अस्थाई फाइलों को हटाकर मेमोरी खाली करना।\n7. डिस्क डीफ़्रेग्मेंटर: हार्ड डिस्क के टुकड़ों में बिखरे डेटा को व्यवस्थित कर गति बढ़ाना।",
                    gu = "મહત્વના ઇનબિલ્ટ સાધનો:\n1. ટાસ્ક મેનેજર (Ctrl + Shift + Esc): હેંગ થયેલા પ્રોગ્રામ્સ બંધ કરવા માટે.\n2. સ્નિપિંગ ટૂલ (Win + Shift + S): સ્ક્રીનશોટ લેવા માટે.\n3. નોટપેડ (Notepad): પ્લેન ટેક્સ્ટ એડિટર.\n4. પેઇન્ટ (Paint): સામાન્ય ડ્રોઇંગ અને ફોટો રીસાઇઝ.\n5. કેલ્ક્યુલેટર: વૈજ્ઞાનિક અને બાઈનરી ગણતરી માટે.\n6. ડિસ્ક ક્લીનઅપ: નકામી ફાઇલો સાફ કરવા."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Task Manager", "टास्क मैनेजर (Task Manager)", "ટાસ્ક મેનેજર"),
                        definition = LocalizedText(
                            "An advanced diagnostic utility showing running processes, performance graphs, startup apps, and allowing termination of frozen tasks.",
                            "कंप्यूटर की रैम, सीपीयू उपयोग और चल रहे प्रोग्रामों की सूची दिखाने वाला टूल जिससे हैंग हुए प्रोग्राम बंद किए जाते हैं।",
                            "હાલમાં ચાલતા તમામ પ્રોગ્રામ્સ અને સીપીયુ વપરાશ દર્શાવતું મેનેજમેન્ટ ટૂલ."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Disk Cleanup", "डिस्क क्लीनअप (cleanmgr)", "ડિસ્ક ક્લીનઅપ"),
                        definition = LocalizedText(
                            "A maintenance utility that scans drives for temporary files, thumbnails, and cache to safely free up storage.",
                            "अनावश्यक टेम्परेरी फाइलों, कैश और रीसाइकिल बिन को खाली करके हार्ड डिस्क स्पेस बढ़ाने वाला टूल।",
                            "ટેમ્પરરી ફાઇલો કાઢીને હાર્ડ ડિસ્કની જગ્યા મુક્ત કરતું સાધન."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Ctrl + Shift + Esc directly opens Task Manager without interrupts.",
                        "Win + Shift + S triggers modern screen snip mode instantly.",
                        "Disk Cleanup safely removes gigabytes of temporary update backups.",
                        "Notepad is zero-formatting plain text (.txt); WordPad supports Rich Text (.rtf)."
                    ),
                    hi = listOf(
                        "Ctrl + Shift + Esc दबाने से सीधे टास्क मैनेजर खुल जाता है।",
                        "Win + Shift + S स्क्रीनशॉट लेने का सबसे तेज आधुनिक शॉर्टकट है।",
                        "डिस्क क्लीनअप से बिना किसी नुकसान के कई जीबी स्पेस खाली किया जा सकता है।",
                        "नोटपैड केवल सादा टेक्स्ट (.txt) लिखता है, वर्डपैड में फॉर्मेटिंग (.rtf) होती है।"
                    ),
                    gu = listOf(
                        "Ctrl + Shift + Esc થી ટાસ્ક મેનેજર સીધું ખુલે છે.",
                        "Win + Shift + S થી સ્ક્રીનશોટ લેવાય છે.",
                        "ડિસ્ક ક્લીનઅપ મેમરી ખાલી કરે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "When your web browser freezes completely, pressing Ctrl + Shift + Esc to open Task Manager, selecting the frozen browser, and clicking 'End Task' restores computer speed without restarting.",
                    hi = "जब कोई प्रोग्राम पूरी तरह हैंग हो जाए, तो Ctrl + Shift + Esc दबाकर टास्क मैनेजर खोलना और 'End Task' करके उसे तुरंत बंद कर देना।",
                    gu = "કોઈ સોફ્ટવેર ચોંટી જાય ત્યારે Ctrl + Shift + Esc દબાવી End Task કરીને તેને બંધ કરવું."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Task Manager and Snipping Tool are daily essentials for every Computer Operator.",
                        "Regular Disk Cleanup keeps storage healthy."
                    ),
                    hi = listOf(
                        "टास्क मैनेजर और स्निपिंग टूल कंप्यूटर ऑपरेटर के दैनिक सबसे जरूरी हथियार हैं।",
                        "समय-समय पर डिस्क क्लीनअप करने से कंप्यूटर तेज चलता है।"
                    ),
                    gu = listOf(
                        "ટાસ્ક મેનેજર અને સ્નિપિંગ ટૂલ દૈનિક ઉપયોગ માટે અનિવાર્ય છે."
                    )
                ),
                visualBadge = "system_tools"
            ),

            // Topic 13
            LessonTopic(
                id = "c3_t13",
                chapterId = 3,
                topicNumber = 13,
                title = LocalizedText(
                    en = "13. Installing and Uninstalling Software",
                    hi = "13. सॉफ्टवेयर इनस्टॉल और अनइनस्टॉल करना",
                    gu = "13. સોફ્ટવેર ઇન્સ્ટોલ અને અનઇન્સ્ટોલ કરવું"
                ),
                introduction = LocalizedText(
                    en = "Properly adding and removing software ensures system stability, security, and peak computing performance.",
                    hi = "सॉफ्टवेयर को सही तरीके से इनस्टॉल और सुरक्षित तरीके से अनइनस्टॉल करना कंप्यूटर को तेज और स्थिर रखता है।",
                    gu = "સોફ્ટવેરને યોગ્ય રીતે ઇન્સ્ટોલ અને અનઇન્સ્ટોલ કરવાથી સિસ્ટમ ઝડપી અને સુરક્ષિત રહે છે."
                ),
                explanation = LocalizedText(
                    en = "Software Installation:\n- Installers are packaged as .exe (Executable Setup) or .msi (Microsoft Windows Installer) files.\n- Running an installer requires administrative permission via UAC.\n- Follow the Setup Wizard: Accept License Agreement (EULA), select installation directory (Default: C:\\Program Files), choose optional components, and complete the installation.\nSafe Uninstallation:\n- NEVER simply delete a program's folder in C:\\Program Files! That leaves orphaned registry keys and broken system links.\n- Correct Procedure: Settings > Apps > Installed apps (or Control Panel > Programs and Features), select the application, and click 'Uninstall'. This runs the application's built-in uninstaller script, safely purging files, shortcuts, and registry entries.\nMicrosoft Store: Provides verified, sandboxed apps installed with one click.",
                    hi = "सॉफ्टवेयर इंस्टॉलेशन:\n- इंस्टॉलर फाइलें आमतौर पर .exe या .msi एक्सटेंशन में होती हैं।\n- इंस्टॉलर पर डबल-क्लिक करें, UAC अनुमति दें, लाइसेंस अनुबंध (EULA) स्वीकार करें, और C:\\Program Files में इंस्टॉल करें।\nसुरक्षित अनइंस्टॉलेशन:\n- कभी भी C:\\Program Files में जाकर सीधे फोल्डर डिलीट न करें! इससे रजिस्ट्री खराब हो जाती है।\n- सही तरीका: Settings > Apps > Installed apps में जाएं, या Control Panel > Programs and Features खोलें, सॉफ्टवेयर चुनें और 'Uninstall' पर क्लिक करें।\nमाइक्रोसॉफ्ट स्टोर: वायरस मुक्त सुरक्षित ऐप्स का आधिकारिक स्टोर।",
                    gu = "સોફ્ટવેર ઇન્સ્ટોલેશન:\n- .exe અથવા .msi ફાઇલ રન કરી નેક્સ્ટ આપી ઇન્સ્ટોલ કરવું.\nઅનઇન્સ્ટોલ કરવાની સાચી રીત:\n- સીધું ફોલ્ડર ડિલીટ ક્યારેય ન કરવું!\n- Settings > Installed apps અથવા Control Panel > Programs and Features માં જઈને Uninstall કરવું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Setup Wizard", "सेटअप विज़ार्ड (Setup Wizard)", "સેટઅપ વિઝાર્ડ"),
                        definition = LocalizedText(
                            "A step-by-step guided graphical dialog that leads users through software licensing, configuration, and installation.",
                            "चरण-दर-चरण मार्गदर्शक स्क्रीन जो उपयोगकर्ता को सॉफ्टवेयर की शर्तों, फोल्डर और इंस्टॉलेशन की प्रक्रिया पूरी कराती है।",
                            "પગલે-પગલે માર્ગદર્શન આપી સોફ્ટવેર ઇન્સ્ટોલ કરાવતી વિન્ડો."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Uninstall", "अनइनस्टॉल (Uninstall)", "અનઇન્સ્ટોલ"),
                        definition = LocalizedText(
                            "The automated process of cleanly removing all program files, libraries, configuration entries, and shortcuts from the operating system.",
                            "सॉफ्टवेयर की सभी फाइलों, सेटिंग्स और रजिस्ट्री प्रविष्टियों को कंप्यूटर से पूरी तरह और सुरक्षित रूप से हटाने की प्रक्रिया।",
                            "સોફ્ટવેરને તેની તમામ ફાઇલો અને રજિસ્ટ્રી સાથે સુરક્ષિત રીતે દૂર કરવાની ક્રિયા."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Windows installers typically use .exe or .msi file formats.",
                        "Native 64-bit programs install into C:\\Program Files\\.",
                        "32-bit compatibility programs install into C:\\Program Files (x86)\\.",
                        "Always uninstall via Settings or Control Panel; never delete folders manually."
                    ),
                    hi = listOf(
                        "विंडोज में इंस्टॉलेशन फाइलें .exe या .msi होती हैं।",
                        "64-बिट प्रोग्राम C:\\Program Files\\ में इंस्टॉल होते हैं।",
                        "32-बिट प्रोग्राम C:\\Program Files (x86)\\ में इंस्टॉल होते हैं।",
                        "हमेशा सेटिंग्स या कंट्रोल पैनल के Uninstall विकल्प का ही प्रयोग करें।"
                    ),
                    gu = listOf(
                        "ઇન્સ્ટોલર ફાઇલ .exe કે .msi હોય છે.",
                        "64-બીટ સોફ્ટવેર C:\\Program Files માં જાય છે.",
                        "અનઇન્સ્ટોલ હંમેશા સેટિંગ્સમાંથી જ કરવું."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Downloading official Google Chrome (ChromeSetup.exe), launching it, allowing UAC, and letting the installer configure the browser automatically.",
                    hi = "गूगल से क्रोम इंस्टॉलर (ChromeSetup.exe) डाउनलोड करके रन करना और 2 मिनट में नया ब्राउज़र इंस्टॉल हो जाना।",
                    gu = "સત્તાવાર વેબસાઇટ પરથી સોફ્ટવેર ડાઉનલોડ કરી સેટઅપ રન કરવું."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Proper uninstallation maintains a clean Windows registry.",
                        "Only install software downloaded from verified authentic developers."
                    ),
                    hi = listOf(
                        "सही तरीके से अनइंस्टॉल करने से विंडोज रजिस्ट्री साफ और तेज रहती है।",
                        "हमेशा भरोसेमंद स्रोत से ही सॉफ्टवेयर डाउनलोड करें।"
                    ),
                    gu = listOf(
                        "વિશ્વસનીય સ્રોત પરથી જ સોફ્ટવેર ઇન્સ્ટોલ કરવા."
                    )
                ),
                visualBadge = "install"
            ),

            // Topic 14
            LessonTopic(
                id = "c3_t14",
                chapterId = 3,
                topicNumber = 14,
                title = LocalizedText(
                    en = "14. Windows Security and Basic Troubleshooting",
                    hi = "14. विंडोज सुरक्षा और बुनियादी ट्रबलशूटिंग",
                    gu = "14. વિન્ડોઝ સુરક્ષા અને બેઝિક ટ્રબલશૂટિંગ"
                ),
                introduction = LocalizedText(
                    en = "Protecting your Windows PC against cyber threats and knowing how to resolve routine system glitches keeps computing smooth and secure.",
                    hi = "विंडोज को वायरस और साइबर खतरों से सुरक्षित रखना तथा रोजमर्रा की तकनीकी समस्याओं को हल करना एक पेशेवर कंप्यूटर ऑपरेटर की मुख्य जिम्मेदारी है।",
                    gu = "વિન્ડોઝને વાયરસથી બચાવવું અને સામાન્ય ખામીઓનું નિવારણ (Troubleshooting) કરવું ખૂબ મહત્વનું છે."
                ),
                explanation = LocalizedText(
                    en = "Security Architecture:\n1. Microsoft Defender Antivirus: Built-in real-time antivirus, anti-ransomware, and cloud protection without requiring paid third-party tools.\n2. Windows Defender Firewall: Filters incoming and outgoing network traffic, preventing hacker probes and unauthorized connections.\n3. Windows Update: Regularly delivers security patches, bug fixes, and hardware driver updates.\nBasic Troubleshooting Procedures:\n- Program not responding: Open Task Manager (Ctrl + Shift + Esc) > select app > click 'End Task'.\n- Display or Driver glitch: Restart in Safe Mode (minimal drivers) to diagnose.\n- Disk errors: Open Command Prompt as Administrator and run 'chkdsk C: /f' or 'sfc /scannow' to verify system file integrity.\n- System Restore: Rolls back Windows system files to an earlier snapshot without touching personal documents.",
                    hi = "सुरक्षा व्यवस्था:\n1. माइक्रोसॉफ्ट डिफेंडर (Microsoft Defender): पहले से मौजूद शक्तिशाली मुफ्त एंटीवायरस जो वायरस और रैंसमवेयर से लगातार रक्षा करता है।\n2. विंडोज फायरवॉल (Firewall): इंटरनेट और नेटवर्क से आने-जाने वाले ट्रैफिक पर नजर रखने वाला सुरक्षा कवच।\n3. विंडोज अपडेट (Windows Update): नए सुरक्षा पैच और सुरक्षा सुधार प्राप्त करना।\nबुनियादी ट्रबलशूटिंग:\n- प्रोग्राम हैंग होना: Task Manager (Ctrl + Shift + Esc) खोलकर 'End Task' करें।\n- सेफ मोड (Safe Mode): समस्याओं की पहचान के लिए न्यूनतम आवश्यक ड्राइवरों के साथ कंप्यूटर शुरू करना।\n- सिस्टम फाइल सुधार: सीएमडी में 'sfc /scannow' कमांड चलाकर खराब विंडोज फाइलों को सुधारना।\n- सिस्टम रिस्टोर (System Restore): कंप्यूटर को किसी पुरानी ठीक काम करने वाली तारीख पर वापस ले जाना बिना किसी फाइल को खोए।",
                    gu = "સુરક્ષા વ્યવસ્થા:\n1. માઈક્રોસોફ્ટ ડિફેન્ડર: મફત ઇનબિલ્ટ એન્ટીવાયરસ.\n2. ફાયરવોલ: નેટવર્ક ઘૂસણખોરી રોકે છે.\n3. સેફ મોડ: લઘુત્તમ ડ્રાઇવર્સ સાથે બુટ કરી ફોલ્ટ શોધવા.\n4. System Restore: સિસ્ટમને અગાઉની સારી સ્થિતિમાં પાછી લઈ જવા."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Firewall", "फायरवॉल (Firewall)", "ફાયરવોલ"),
                        definition = LocalizedText(
                            "A network security system that monitors and controls incoming and outgoing network traffic based on predetermined security rules.",
                            "एक सुरक्षा प्रणाली जो नेटवर्क और इंटरनेट से कंप्यूटर में आने-जाने वाले डेटा की जांच करके अनधिकृत पहुंच को रोकती है।",
                            "નેટવર્ક ટ્રાફિકનું નિરીક્ષણ કરી અનધિકૃત ડેટા અટકાવતું સુરક્ષા કવચ."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Safe Mode", "सेफ मोड (Safe Mode)", "સેફ મોડ"),
                        definition = LocalizedText(
                            "A diagnostic startup mode that boots Windows with only essential drivers and services to isolate and fix crashes.",
                            "विंडोज का विशेष डायग्नोस्टिक बूट मोड जो केवल सबसे जरूरी ड्राइवरों के साथ शुरू होकर तकनीकी त्रुटियों को ठीक करने में मदद करता है।",
                            "માત્ર પાયાના ડ્રાઇવરો સાથે વિન્ડોઝ શરૂ કરતો ખાસ મોડ."
                        )
                    )
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Microsoft Defender provides enterprise-grade real-time antivirus protection for free.",
                        "Keep Windows Update enabled to receive critical security patches.",
                        "Safe Mode is the best environment to remove persistent malware or faulty drivers.",
                        "System Restore restores OS stability without deleting personal documents."
                    ),
                    hi = listOf(
                        "माइक्रोसॉफ्ट डिफेंडर मुफ्त में रियल-टाइम एंटीवायरस सुरक्षा प्रदान करता है।",
                        "विंडोज अपडेट को हमेशा चालू रखें ताकि नए सुरक्षा पैच मिलते रहें।",
                        "खराब ड्राइवर और वायरस हटाने के लिए सेफ मोड (Safe Mode) सबसे सुरक्षित जगह है।",
                        "सिस्टम रिस्टोर से आपकी निजी फाइलें डिलीट नहीं होती हैं।"
                    ),
                    gu = listOf(
                        "માઈક્રોસોફ્ટ ડિફેન્ડર વિનામૂલ્યે વાયરસ સુરક્ષા આપે છે.",
                        "સેફ મોડ સમસ્યાઓ ઉકેલવા માટે શ્રેષ્ઠ છે.",
                        "સિસ્ટમ રિસ્ટોરથી પર્સનલ ફાઇલો ડીલીટ થતી નથી."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "A newly installed graphic card driver causes a blue screen crash. You restart your PC into Safe Mode, roll back the faulty driver in Device Manager, and the computer boots up normally again.",
                    hi = "गलत ड्राइवर इंस्टॉल होने से कंप्यूटर क्रैश हो गया। आपने सेफ मोड में बूट करके खराब ड्राइवर हटा दिया और कंप्यूटर फिर से ठीक हो गया।",
                    gu = "સેફ મોડમાં જઈને ખરાબ ડ્રાઇવર કાઢી નાખવાથી કોમ્પ્યુટર ફરી બરાબર ચાલવા લાગે છે."
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Windows Defender and Firewall form the first line of cybersecurity.",
                        "Basic troubleshooting skills resolve 90% of routine PC issues."
                    ),
                    hi = listOf(
                        "डिफेंडर और फायरवॉल कंप्यूटर सुरक्षा की पहली दीवार हैं।",
                        "टास्क मैनेजर और सेफ मोड की समझ से 90% समस्याएं खुद सुलझाई जा सकती हैं।"
                    ),
                    gu = listOf(
                        "ફાયરવોલ અને એન્ટીવાયરસ સિસ્ટમને સુરક્ષિત રાખે છે."
                    )
                ),
                visualBadge = "security"
            )
        )

        return Chapter(
            id = 3,
            chapterNumber = 3,
            title = LocalizedText(
                en = "Windows Operating System",
                hi = "विंडोज ऑपरेटिंग सिस्टम (Windows Operating System)",
                gu = "વિન્ડોઝ ઓપરેટિંગ સિસ્ટમ (Windows Operating System)"
            ),
            description = LocalizedText(
                en = "Master the Windows GUI, Desktop, Start Menu, Taskbar, File Explorer, Control Panel, Settings, User Accounts, Tools, and System Security.",
                hi = "विंडोज GUI, डेस्कटॉप, स्टार्ट मेन्यू, टास्कबार, फाइल एक्सप्लोरर, कंट्रोल पैनल, सेटिंग्स, यूजर अकाउंट्स, सिस्टम टूल्स और सुरक्षा का संपूर्ण अध्ययन।",
                gu = "વિન્ડોઝ GUI, ડેસ્કટોપ, સ્ટાર્ટ મેનૂ, ટાસ્કબાર, ફાઇલ એક્સપ્લોરર, કંટ્રોલ પેનલ, સેટિંગ્સ અને સુરક્ષાનો સંપૂર્ણ અભ્યાસ."
            ),
            topics = topics,
            questionBank = Chapter3Questions.allQuestions,
            questions = Chapter3Questions.allQuestions.take(20)
        )
    }
}
