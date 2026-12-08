package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter3Data {

    fun getTopics(): List<PracticalTopic> = listOf(
        // Topic 1
        PracticalTopic(
            id = 1,
            topicNumber = "3.1",
            title = LocalizedText(
                "Practice on Windows interface and navigating windows",
                "विंडोज़ इंटरफ़ेस और विंडो नेविगेशन का अभ्यास",
                "વિન્ડોઝ ઇન્ટરફેસ અને વિન્ડો નેવિગેશનનો અભ્યાસ"
            ),
            shortDescription = LocalizedText(
                "Learn Start Menu, Taskbar, Notification Area, Desktop icons, window controls, and virtual desktops.",
                "स्टार्ट मेनू, टास्कबार, नोटिफिकेशन एरिया, डेस्कटॉप आइकन, विंडो नियंत्रण और वर्चुअल डेस्कटॉप का अध्ययन करें।",
                "સ્ટાર્ટ મેનૂ, ટાસ્કબાર, નોટિફિકેશન એરિયા, ડેસ્કટોપ આઇકોન અને વિન્ડો કંટ્રોલ્સ સમજો."
            ),
            aim = LocalizedText(
                "To understand and practice navigation on the graphical Windows Operating System interface including Start menu, Taskbar, Action Center, and multi-window management.",
                "ग्राफिकल विंडोज़ ऑपरेटिंग सिस्टम इंटरफ़ेस (स्टार्ट मेनू, टास्कबार, एक्शन सेंटर और मल्टी-विंडो प्रबंधन) को समझना और नेविगेट करने का अभ्यास करना।",
                "ગ્રાફિકલ વિન્ડોઝ ઓપરેટિંગ સિસ્ટમ ઇન્ટરફેસ (સ્ટાર્ટ મેનૂ, ટાસ્કબાર અને મલ્ટી-વિન્ડો મેનેજમેન્ટ) નેવિગેટ કરવાનો અભ્યાસ કરવો."
            ),
            learningObjectives = listOf(
                LocalizedText("Identify desktop components: Start button, Taskbar, System Tray, Action Center.", "डेस्कटॉप घटकों की पहचान करें: स्टार्ट बटन, टास्कबार, सिस्टम ट्रे, एक्शन सेंटर।", "ડેસ્કટોપ ઘટકો ઓળખો: સ્ટાર્ટ બટન, ટાસ્કબાર, સિસ્ટમ ટ્રે, એક્શન સેન્ટર."),
                LocalizedText("Master window controls: Minimize, Maximize/Restore, Close, and Snap Assist.", "विंडो नियंत्रणों में निपुणता: मिनिमाइज़, मैक्सिमाइज़/रिस्टोर, क्लोज़ और स्नैप असिस्ट।", "વિન્ડો કંટ્રોલ્સ શીખો: મિનિમાઇઝ, મેક્સિમાઇઝ/રિસ્ટોર, ક્લોઝ અને સ્નેપ આસિસ્ટ."),
                LocalizedText("Use Task View (Win + Tab) and manage multiple virtual desktops.", "टास्क व्यू (Win + Tab) और एकाधिक वर्चुअल डेस्कटॉप का उपयोग करें।", "ટાસ્ક વ્યૂ (Win + Tab) અને વર્ચ્યુઅલ ડેસ્કટોપનો ઉપયોગ કરો.")
            ),
            requirements = listOf(
                LocalizedText("Desktop or Laptop PC running Windows 10/11", "विंडोज़ 10/11 युक्त डेस्कटॉप या लैपटॉप", "વિન્ડોઝ 10/11 વાળું ડેસ્કટોપ અથવા લેપટોપ"),
                LocalizedText("Standard Keyboard and 2-button scroll Optical Mouse", "मानक कीबोर्ड और स्क्रॉल ऑप्टिकल माउस", "સ્ટાન્ડર્ડ કીબોર્ડ અને સ્ક્રોલ ઓપ્ટિકલ માઉસ")
            ),
            introduction = LocalizedText(
                "Windows is a Graphical User Interface (GUI) operating system developed by Microsoft. It uses icons, windows, menus, and pointers (WIMP) to allow users to interact intuitively with hardware and applications.",
                "विंडोज़ माइक्रोसॉफ्ट द्वारा विकसित एक ग्राफिकल यूजर इंटरफ़ेस (GUI) ऑपरेटिंग सिस्टम है। यह उपयोगकर्ताओं को हार्डवेयर और एप्लिकेशन के साथ सहज संवाद के लिए आइकन, विंडो, मेनू और पॉइंटर (WIMP) की सुविधा देता है।",
                "વિન્ડોઝ એ માઇક્રોસોફ્ટ દ્વારા વિકસાવવામાં આવેલ ગ્રાફિકલ યુઝર ઇન્ટરફેસ (GUI) ઓપરેટિંગ સિસ્ટમ છે જે આઇકોન, વિન્ડો અને મેનૂ દ્વારા ઉપયોગમાં સરળતા આપે છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Key Desktop Elements", "डेस्कटॉप के मुख्य घटक", "ડેસ્કટોપના મુખ્ય ઘટકો"),
                    content = LocalizedText(
                        "1. Start Menu: Launches installed programs, settings, and power options.\n2. Taskbar: Bottom bar holding pinned apps and running task buttons.\n3. Notification Area (System Tray): Displays clock, network, battery, and sound indicators.\n4. Snap Layouts: Drag window to screen edge to tile applications 50/50 or in quadrants.",
                        "1. स्टार्ट मेनू: स्थापित प्रोग्राम, सेटिंग्स और पावर विकल्प लॉन्च करता है।\n2. टास्कबार: पिन किए गए ऐप्स और चल रहे कार्यों को रखता है।\n3. सिस्टम ट्रे: घड़ी, नेटवर्क, बैटरी और ध्वनि संकेतक दिखाता है।\n4. स्नैप लेआउट: स्क्रीन के किनारे विंडो खींचकर टाइल में व्यवस्थित करें।",
                        "1. સ્ટાર્ટ મેનૂ: પ્રોગ્રામ્સ, સેટિંગ્સ અને પાવર વિકલ્પો ખોલે છે.\n2. ટાસ્કબાર: પિન કરેલ એપ્લિકેશન્સ અને ચાલતા કાર્યો દર્શાવે છે.\n3. સિસ્ટમ ટ્રે: ઘડિયાળ, નેટવર્ક, બેટરી અને અવાજ નિયંત્રણ દર્શાવે છે.\n4. સ્નેપ લેઆઉટ: એકસાથે બે કે ચાર વિન્ડો ગોઠવો."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t1_desktop_interface.jpg",
                    imageCaption = LocalizedText("Windows 11 Desktop Interface: Start Menu, Pinned Apps, Desktop Icons & System Tray", "विंडोज़ 11 डेस्कटॉप इंटरफ़ेस: स्टार्ट मेनू, पिन किए गए ऐप्स, आइकन एवं सिस्टम ट्रे", "વિન્ડોઝ 11 ડેસ્કટોપ ઇન્ટરફેસ: સ્ટાર્ટ મેનુ, પિન કરેલ એપ્સ, આઇકોન્સ અને સિસ્ટમ ટ્રે")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Power On PC", "पीसी चालू करें", "પીસી ચાલુ કરો"), LocalizedText("Boot the system and log in with your credentials to reach the Windows Desktop.", "सिस्टम बूट करें और क्रेडेंशियल दर्ज कर विंडोज़ डेस्कटॉप पर पहुँचें।", "સિસ્ટમ બૂટ કરીને લોગિન કરો.")),
                PracticalProcedureStep(2, LocalizedText("Explore Start Menu", "स्टार्ट मेनू देखें", "સ્ટાર્ટ મેનૂ તપાસો"), LocalizedText("Click the Start button or press the Windows key to open installed applications list and Settings.", "स्टार्ट बटन पर क्लिक करें या ऐप्स सूची और सेटिंग्स देखने के लिए विंडोज़ की दबाएँ।", "સ્ટાર્ટ બટન પર ક્લિક કરો અથવા વિન્ડોઝ કી દબાવો.")),
                PracticalProcedureStep(3, LocalizedText("Window Manipulation & Snap", "विंडो हेरफेर और स्नैप", "વિન્ડો હેન્ડલિંગ અને સ્નેપ"), LocalizedText("Open File Explorer and Notepad. Press Win + Left Arrow on one, and Win + Right Arrow on the other to work side-by-side.", "फ़ाइल एक्सप्लोरर और नोटपैड खोलें। दोनों को आमने-सामने रखने हेतु Win + Left और Win + Right तीर दबाएँ।", "ફાઇલ એક્સપ્લોરર અને નોટપેડ ખોલીને Win + Left અને Win + Right કી વડે બંને સાઇડ-બાય-સાઇડ ગોઠવો.")),
                PracticalProcedureStep(4, LocalizedText("Use Task View & Virtual Desktops", "टास्क व्यू और वर्चुअल डेस्कटॉप", "ટાસ્ક વ્યૂ અને વર્ચ્યુઅલ ડેસ્કટોપ"), LocalizedText("Press Win + Tab. Click '+ New Desktop' to separate work activities.", "Win + Tab दबाएँ। काम को अलग रखने के लिए '+ New Desktop' पर क्लिक करें।", "Win + Tab દબાવી નવું ડેસ્કટોપ બનાવો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch3/ch3_t1_window_navigation.jpg",
            imageCaption = LocalizedText("Windows 11 Snap Assist Multitasking (Win + Left / Win + Right) & Virtual Desktops", "विंडोज़ 11 स्नैप असिस्ट मल्टीटास्किंग (Win + Left / Right) एवं वर्चुअल डेस्कटॉप", "વિન્ડોઝ 11 સ્નેપ આસિસ્ટ મલ્ટીટાસ્કિંગ (Win + Left / Right) અને વર્ચ્યુઅલ ડેસ્કટોપ"),
            observationTable = PracticalObservationTable(
                title = LocalizedText("Windows Navigation Shortcut Observations", "विंडोज़ नेविगेशन शॉर्टकट अवलोकन", "વિન્ડોઝ નેવિગેશન શોર્ટકટ અવલોકન"),
                headers = listOf(
                    LocalizedText("Shortcut Key", "शॉर्टकट कुंजी", "શોર્ટકટ કી"),
                    LocalizedText("Action Performed", "किया गया कार्य", "થયેલ કાર્ય"),
                    LocalizedText("Status", "स्थिति", "સ્થિતિ")
                ),
                rows = listOf(
                    listOf(LocalizedText("Win + D", "Win + D", "Win + D"), LocalizedText("Show / Hide Desktop instantly", "तुरंत डेस्कटॉप दिखाएँ / छुपाएँ", "ડેસ્કટોપ તરત બતાવો / છુપાવો"), LocalizedText("Verified", "सत्यापित", "ચકાસાયેલ")),
                    listOf(LocalizedText("Win + E", "Win + E", "Win + E"), LocalizedText("Open File Explorer directly", "फ़ाइल एक्सप्लोरर सीधे खोलें", "ફાઇલ એક્સપ્લોરર સીધું ખોલો"), LocalizedText("Verified", "सत्यापित", "ચકાસાયેલ")),
                    listOf(LocalizedText("Alt + Tab", "Alt + Tab", "Alt + Tab"), LocalizedText("Switch between open windows", "खुली खिड़कियों के बीच स्विच करें", "ખુલ્લી વિન્ડોઝ વચ્ચે સ્વિચ કરો"), LocalizedText("Verified", "सत्यापित", "ચકાસાયેલ"))
                )
            ),
            precautions = listOf(
                LocalizedText("Always shut down Windows properly via Start > Power > Shut Down. Never switch off AC mains directly.", "हमेशा स्टार्ट > पावर > शट डाउन के माध्यम से सही ढंग से बंद करें। सीधे मेन स्विच बंद न करें।", "હંમેશા સ્ટાર્ટ > પાવર > શટ ડાઉન દ્વારા યોગ્ય રીતે બંધ કરો. સીધી સ્વિચ બંધ કરશો નહીં."),
                LocalizedText("Keep taskbar pinned items organized to avoid desktop clutter.", "डेस्कटॉप को अव्यवस्था से बचाने के लिए टास्कबार आइटम व्यवस्थित रखें।", "ટાસ્કબાર પર આઇકોન વ્યવસ્થિત રાખો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Use Snap Assist (Win + Arrow keys) for multitasking efficiently.", "मल्टीटास्किंग के लिए स्नैप असिस्ट (Win + Arrow) का उपयोग करें।", "મલ્ટીટાસ્કિંગ માટે સ્નેપ આસિસ્ટ (Win + Arrow) વાપરો."),
                    LocalizedText("Do not abruptly pull the power cord while Windows is running.", "विंडोज़ चलने के दौरान कभी भी पावर कॉर्ड न खींचे।", "વિન્ડોઝ ચાલુ હોય ત્યારે પાવર કેબલ ક્યારેય ખેંચશો નહીં.")
                )
            ),
            result = LocalizedText(
                "Successfully identified and practiced navigation across the Windows desktop interface, window management, and virtual desktops.",
                "विंडोज़ डेस्कटॉप इंटरफ़ेस, विंडो प्रबंधन और वर्चुअल डेस्कटॉप नेविगेशन का सफलतापूर्वक अभ्यास किया गया।",
                "વિન્ડોઝ ડેસ્કટોપ ઇન્ટરફેસ અને વિન્ડો મેનેજમેન્ટનો સફળતાપૂર્વક અભ્યાસ પૂર્ણ થયો."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the function of the Windows Taskbar?", "विंडोज़ टास्कबार का कार्य क्या है?", "ટાસ્કબારનું મુખ્ય કાર્ય શું છે?"), LocalizedText("It holds the Start button, quick launch apps, running application tabs, and the notification area / system clock.", "यह स्टार्ट बटन, त्वरित ऐप, चल रहे प्रोग्राम और नोटिफिकेशन एरिया/घड़ी रखता है।", "તે સ્ટાર્ટ બટન, રનિંગ પ્રોગ્રામ્સ અને સિસ્ટમ ટ્રે/ઘડિયાળ ધરાવે છે.")),
                PracticalVivaQuestion(2, LocalizedText("Which shortcut opens File Explorer in Windows?", "विंडोज़ में फ़ाइल एक्सप्लोरर खोलने का शॉर्टकट क्या है?", "ફાઇલ એક્સપ્લોરર ખોલવાનો શોર્ટકટ કયો છે?"), LocalizedText("Win + E opens File Explorer directly.", "Win + E सीधे फ़ाइल एक्सप्लोरर खोलता है।", "Win + E સીધું ફાઇલ એક્સપ્લોરર ખોલે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("Win + D minimizes all active windows and displays the desktop.", "Win + D सभी सक्रिय विंडो को छोटा करके डेस्कटॉप दिखाता है।", "Win + D તમામ વિન્ડો મિનિમાઇઝ કરી ડેસ્કટોપ બતાવે છે."),
                LocalizedText("Snap Layouts allow 2, 3, or 4 windows to be arranged simultaneously.", "स्नैप लेआउट से एक साथ 2, 3 या 4 विंडो व्यवस्थित की जा सकती हैं।", "સ્નેપ લેઆઉટ વડે એકસાથે ૨, ૩ કે ૪ વિન્ડો ગોઠવી શકાય છે.")
            )
        ),

        // Topic 2
        PracticalTopic(
            id = 2,
            topicNumber = "3.2",
            title = LocalizedText(
                "Practice on managing files and folders using removable drives",
                "रिमूवेबल ड्राइव का उपयोग करके फ़ाइलों और फ़ोल्डरों का प्रबंधन",
                "રીમુવેબલ ડ્રાઇવનો ઉપયોગ કરીને ફાઇલો અને ફોલ્ડર્સનું સંચાલન"
            ),
            shortDescription = LocalizedText(
                "Copy, move, rename, delete files, format USB pen drive safely, and safely remove hardware.",
                "फ़ाइलें कॉपी, मूव, रीनेम और डिलीट करें, पेन ड्राइव को सुरक्षित रूप से फॉर्मेट और इजेक्ट करें।",
                "ફાઇલો કોપી, મૂવ, રિનિમ અને ડિલીટ કરો તેમજ પેન ડ્રાઇવ સુરક્ષિત રીતે ઇજેક્ટ કરો."
            ),
            aim = LocalizedText(
                "To learn file management, folder creation, copying/moving data to USB flash drives, and safely removing external drives.",
                "फ़ाइल प्रबंधन, फ़ोल्डर निर्माण, USB फ्लैश ड्राइव में डेटा कॉपी/स्थानांतरित करना और सुरक्षित रूप से हटाना सीखना।",
                "ફાઇલ મેનેજમેન્ટ, ફોલ્ડર બનાવવું, પેન ડ્રાઇવમાં ડેટા કોપી કરવો અને સુરક્ષિત રીતે ઇજેક્ટ કરવું શીખવું."
            ),
            learningObjectives = listOf(
                LocalizedText("Create nested folder structures and understand path hierarchy.", "नेस्टेड फ़ोल्डर संरचनाएँ बनाएँ और पथ पदानुक्रम समझें।", "ફોલ્ડર અને સબ-ફોલ્ડર બનાવી પાથ સમજો."),
                LocalizedText("Understand Copy vs Cut operations (Ctrl + C vs Ctrl + X).", "कॉपी बनाम कट संचालन समझें (Ctrl + C बनाम Ctrl + X)।", "કોપી અને કટ વચ્ચેનો તફાવત સમજો (Ctrl + C vs Ctrl + X)."),
                LocalizedText("Use Safely Remove Hardware and Eject Media to prevent data corruption.", "डेटा करप्शन रोकने के लिए सेफ़ली रिमूव हार्डवेयर का उपयोग करें।", "ડેટા ખરાબ ન થાય તે માટે સેફ્લી રીમૂવ હાર્ડવેર વાપરો.")
            ),
            requirements = listOf(
                LocalizedText("Windows PC with working USB ports", "कार्यशील USB पोर्ट वाला विंडोज़ पीसी", "કાર્યરત USB પોર્ટ ધરાવતું વિન્ડોઝ પીસી"),
                LocalizedText("USB Flash Drive (Pen Drive 8GB or above)", "USB फ्लैश ड्राइव (पेन ड्राइव 8GB या अधिक)", "USB પેન ડ્રાઇવ (8GB કે તેથી વધુ)")
            ),
            introduction = LocalizedText(
                "File Explorer (Win + E) is the file management tool in Windows. Removable storage like USB pen drives and external hard disks allow convenient data backup and portable file sharing.",
                "फ़ाइल एक्सप्लोरर (Win + E) विंडोज़ में फ़ाइल प्रबंधन उपकरण है। USB पेन ड्राइव और बाहरी हार्ड डिस्क डेटा बैकअप और पोर्टेबल फ़ाइल शेयरिंग की सुविधा प्रदान करते हैं।",
                "ફાઇલ એક્સપ્લોરર (Win + E) વિન્ડોઝનું ફાઇલ મેનેજમેન્ટ ટૂલ છે. USB પેન ડ્રાઇવ વડે ડેટા બેકઅપ અને પોર્ટેબલ શેરિંગ સરળ બને છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("File Operations & Storage Systems", "फ़ाइल संचालन और भंडारण प्रणाली", "ફાઇલ ઓપરેશન્સ અને સ્ટોરેજ સિસ્ટમ"),
                    content = LocalizedText(
                        "• File Path: Absolute location such as D:\\COPA\\Practicals\\Report.docx.\n• File Extensions: Indicate file types (.docx for Word, .pdf for documents, .xlsx for Excel).\n• File Systems: FAT32 (universal compatibility, 4GB file limit), NTFS (Windows default, security permissions), exFAT (ideal for large portable media).",
                        "• फ़ाइल पथ: D:\\COPA\\Practicals\\Report.docx जैसी पूर्ण स्थिति।\n• फ़ाइल एक्सटेंशन: फ़ाइल प्रकार (.docx, .pdf, .xlsx) दर्शाते हैं।\n• फ़ाइल सिस्टम: FAT32 (4GB सीमा), NTFS (विंडोज़ डिफ़ॉल्ट, सुरक्षा अनुमतियाँ), exFAT (बड़े मीडिया के लिए आदर्श)।",
                        "• ફાઇલ પાથ: ફાઇલનું ચોક્કસ સરનામું જેમ કે D:\\COPA\\Practicals\\Report.docx.\n• ફાઇલ એક્સટેન્શન: ફાઇલનો પ્રકાર દર્શાવે છે (.docx, .pdf, .xlsx).\n• ફાઇલ સિસ્ટમ્સ: FAT32, NTFS અને exFAT."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t2_file_explorer_usb.jpg",
                    imageCaption = LocalizedText("Windows File Explorer (Win + E) showing Drives, Folder Hierarchy & Removable USB", "विंडोज़ फ़ाइल एक्सप्लोरर (Win + E): ड्राइव्स, फ़ोल्डर संरचना एवं यूएसबी फ्लैश ड्राइव", "વિન્ડોઝ ફાઇલ એક્સપ્લોરર (Win + E): ડ્રાઇવ્સ, ફોલ્ડર માળખું અને USB પેન ડ્રાઇવ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Insert USB Drive", "USB ड्राइव डालें", "USB ડ્રાઇવ જોડો"), LocalizedText("Plug the flash drive into the front or rear USB port. Note the assigned drive letter in File Explorer (e.g. E: or F:).", "फ्लैश ड्राइव को USB पोर्ट में प्लग करें। फ़ाइल एक्सप्लोरर में ड्राइव अक्षर (जैसे E: या F:) देखें।", "પેન ડ્રાઇવને USB પોર્ટમાં જોડી ફાઇલ એક્સપ્લોરરમાં ડ્રાઇવ લેટર જુઓ.")),
                PracticalProcedureStep(2, LocalizedText("Create New Folder", "नया फ़ोल्डर बनाएँ", "નવું ફોલ્ડર બનાવો"), LocalizedText("Press Ctrl + Shift + N or right-click > New > Folder. Name it 'COPA_2026'.", "Ctrl + Shift + N दबाएँ या राइट-क्लिक > New > Folder चुनें। इसका नाम 'COPA_2026' रखें।", "Ctrl + Shift + N દબાવો અથવા રાઇટ-ક્લિક કરી નવું ફોલ્ડર બનાવો.")),
                PracticalProcedureStep(3, LocalizedText("Copy & Paste Files", "फ़ाइलें कॉपी और पेस्ट करें", "ફાઇલો કોપી અને પેસ્ટ કરો"), LocalizedText("Select files on Desktop, press Ctrl + C, navigate to USB drive, and press Ctrl + V.", "डेस्कटॉप पर फ़ाइलें चुनें, Ctrl + C दबाएँ, USB ड्राइव पर जाएँ और Ctrl + V दबाएँ।", "ફાઇલો પસંદ કરી Ctrl + C કરો અને USB ડ્રાઇવમાં જઈ Ctrl + V કરો.")),
                PracticalProcedureStep(4, LocalizedText("Safely Eject Drive", "ड्राइव सुरक्षित रूप से निकालें", "ડ્રાઇવ સુરક્ષિત રીતે ઇજેક્ટ કરો"), LocalizedText("Right-click the USB drive icon in File Explorer or System Tray, and select 'Eject'. Wait for 'Safe to Remove Hardware' message.", "फ़ाइल एक्सप्लोरर में ड्राइव पर राइट-क्लिक कर 'Eject' चुनें। 'Safe to Remove' संदेश आने पर ही पेन ड्राइव निकालें।", "ડ્રાઇવ પર રાઇટ-ક્લિક કરી 'Eject' કરો. સંદેશ આવ્યા પછી જ પેન ડ્રાઇવ બહાર કાઢો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch3/ch3_t2_copy_eject_usb.jpg",
            imageCaption = LocalizedText("Copying Files to USB Pen Drive & Safely Remove Hardware Eject Confirmation", "यूएसबी पेन ड्राइव में फ़ाइल कॉपी करना एवं सुरक्षित हार्डवेयर इजेक्ट पुष्टि", "USB પેન ડ્રાઇવમાં ફાઇલ કોપી અને સેફ્લી રીમૂવ હાર્ડવેર ઇજેક્ટ પુષ્ટિ"),
            precautions = listOf(
                LocalizedText("Never yank out a USB drive while file transfer is in progress; it corrupts data.", "फ़ाइल ट्रांसफर के दौरान USB ड्राइव कभी न खींचें; इससे डेटा खराब हो जाता है।", "ફાઇલ ટ્રાન્સફર ચાલુ હોય ત્યારે પેન ડ્રાઇવ ખેંચશો નહીં; ડેટા બગડી જશે."),
                LocalizedText("Scan USB drives with Windows Defender antivirus before opening files from unknown PCs.", "अज्ञात पीसी की USB ड्राइव खोलने से पहले विंडोज़ डिफेंडर से स्कैन करें।", "પેન ડ્રાઇવને ખોલતા પહેલા એન્ટિવાયરસથી સ્કેન કરો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Always click 'Eject' before unplugging removable media.", "मीडिया निकालने से पहले हमेशा 'Eject' पर क्लिक करें।", "પેન ડ્રાઇવ કાઢતા પહેલા હંમેશા 'Eject' કરો."),
                    LocalizedText("Do not format USB drive without verifying backed up contents.", "बैकअप सामग्री सत्यापित किए बिना USB ड्राइव को कभी फॉर्मेट न करें।", "બેકઅપ લીધા વગર પેન ડ્રાઇવ ક્યારેય ફોર્મેટ ન કરો.")
                )
            ),
            result = LocalizedText(
                "Successfully managed files, created folders, transferred data to removable storage, and practiced safe drive ejection.",
                "फ़ाइल प्रबंधन, फ़ोल्डर निर्माण, रिमूवेबल स्टोरेज में डेटा ट्रांसफर और सुरक्षित इजेक्शन का सफलतापूर्वक अभ्यास किया गया।",
                "ફાઇલ સંચાલન, ફોલ્ડર બનાવવું, USB ડેટા ટ્રાન્સફર અને સુરક્ષિત ઇજેક્ટ કરવાની પદ્ધતિ સફળતાપૂર્વક શીખી."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the shortcut to create a new folder?", "नया फ़ोल्डर बनाने का शॉर्टकट क्या है?", "નવું ફોલ્ડર બનાવવાનો શોર્ટકટ કયો છે?"), LocalizedText("Ctrl + Shift + N creates a new folder immediately.", "Ctrl + Shift + N तुरंत नया फ़ोल्डर बनाता है।", "Ctrl + Shift + N તરત નવું ફોલ્ડર બનાવે છે.")),
                PracticalVivaQuestion(2, LocalizedText("Why is Safely Remove Hardware important?", "सेफ़ली रिमूव हार्डवेयर क्यों महत्वपूर्ण है?", "સેફ્લી રીમૂવ હાર્ડવેર કેમ મહત્વનું છે?"), LocalizedText("It flushes write cache to memory and prevents flash chip corruption.", "यह कैश डेटा को मेमोरी में लिखकर चिप करप्शन से बचाता है।", "તે કેશ ડેટા સેવ કરીને ચિપ ખરાબ થતી અટકાવે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("Ctrl + X moves a file (cuts), while Ctrl + C duplicates it.", "Ctrl + X फ़ाइल को स्थानांतरित (कट) करता है, जबकि Ctrl + C इसकी प्रतिलिपि बनाता है।", "Ctrl + X ફાઇલ ખસેડે છે (કટ), જ્યારે Ctrl + C તેની નકલ બનાવે છે."),
                LocalizedText("Shift + Delete deletes a file permanently without moving it to the Recycle Bin.", "Shift + Delete फ़ाइल को रीसायकल बिन में भेजे बिना स्थायी रूप से हटा देता है।", "Shift + Delete ફાઇલને રિસાઇકલ બિનમાં મોકલ્યા વગર કાયમી કાઢી નાખે છે.")
            )
        ),

        // Topic 3
        PracticalTopic(
            id = 3,
            topicNumber = "3.3",
            title = LocalizedText(
                "Customize the desktop",
                "डेस्कटॉप कस्टमाइज़ करना",
                "ડેસ્કટોપ કસ્ટમાઇઝ કરવું"
            ),
            shortDescription = LocalizedText(
                "Change wallpaper, screen resolution, themes, colors, screensaver, and desktop icon spacing.",
                "वॉलपेपर, स्क्रीन रिज़ॉल्यूशन, थीम, रंग, स्क्रीनसेवर और डेस्कटॉप आइकन स्पेसिंग बदलें।",
                "વોલપેપર, સ્ક્રીન રિઝોલ્યુશન, થીમ, કલર અને સ્ક્રીનસેવર બદલો."
            ),
            aim = LocalizedText(
                "To personalize the Windows desktop environment by setting background wallpapers, system themes, dark/light modes, display scaling, and taskbar behaviors.",
                "पृष्ठभूमि वॉलपेपर, सिस्टम थीम, डार्क/लाइट मोड, डिस्प्ले स्केलिंग और टास्कबार व्यवहार सेट करके विंडोज़ डेस्कटॉप वातावरण को वैयक्तिकृत करना।",
                "બેકગ્રાઉન્ડ વોલપેપર, સિસ્ટમ થીમ, ડાર્ક/લાઇટ મોડ અને ટાસ્કબાર સેટિંગ્સ બદલી ડેસ્કટોપ કસ્ટમાઇઝ કરવું."
            ),
            learningObjectives = listOf(
                LocalizedText("Apply custom wallpapers and slideshow backgrounds.", "कस्टम वॉलपेपर और स्लाइडशो बैकग्राउंड लागू करें।", "વોલપેપર અને સ્લાઇડશો લાગુ કરો."),
                LocalizedText("Switch between Light and Dark mode for visual comfort.", "आंखों के आराम के लिए लाइट और डार्क मोड में बदलें।", "લાઇટ અને ડાર્ક મોડ વચ્ચે સ્વિચ કરો."),
                LocalizedText("Adjust display resolution and scaling percentage (DPI).", "डिस्प्ले रिज़ॉल्यूशन और स्केलिंग प्रतिशत (DPI) समायोजित करें।", "સ્ક્રીન રિઝોલ્યુશન અને સ્કેલિંગ સેટ કરો.")
            ),
            requirements = listOf(
                LocalizedText("Windows 10/11 Operating System", "विंडोज़ 10/11 ऑपरेटिंग सिस्टम", "વિન્ડોઝ 10/11 ઓપરેટિંગ સિસ્ટમ"),
                LocalizedText("Sample high-resolution images for wallpaper testing", "वॉलपेपर परीक्षण के लिए नमूना चित्र", "સેમ્પલ ઇમેજ ફાઇલો")
            ),
            introduction = LocalizedText(
                "Customizing the desktop improves ergonomics, accessibility, and productivity. Windows Settings allows fine control over desktop colors, themes, screen resolutions, and icon arrangements.",
                "डेस्कटॉप को कस्टमाइज़ करने से कार्यक्षमता और उत्पादकता में सुधार होता है। विंडोज़ सेटिंग्स डेस्कटॉप रंगों, थीम, स्क्रीन रिज़ॉल्यूशन और आइकन व्यवस्था पर नियंत्रण देती है।",
                "ડેસ્કટોપ કસ્ટમાઇઝ કરવાથી કામ કરવાની સુવિધા અને ઉત્પાદકતા વધે છે. વિન્ડોઝ સેટિંગ્સ દ્વારા રંગ, થીમ અને રિઝોલ્યુશન બદલી શકાય છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Personalization Options", "निजीकरण विकल्प", "પર્સનલાઇઝેશન વિકલ્પો"),
                    content = LocalizedText(
                        "• Background: Picture, Solid color, or Slideshow.\n• Colors: Accent color, Transparency effects, and Light/Dark mode.\n• Themes: Bundled sound schemes, mouse cursors, and wallpapers.\n• Display Settings: Recommended native resolution (e.g. 1920x1080 Full HD) and scaling.",
                        "• बैकग्राउंड: चित्र, ठोस रंग या स्लाइडशो।\n• रंग: एक्सेंट रंग, पारदर्शिता प्रभाव, और लाइट/डार्क मोड।\n• थीम: ध्वनि योजना, माउस कर्सर और वॉलपेपर का संयोजन।\n• डिस्प्ले सेटिंग्स: अनुशंसित मूल रिज़ॉल्यूशन (जैसे 1920x1080) और स्केलिंग।",
                        "• બેકગ્રાઉન્ડ: પિક્ચર, સોલિડ કલર અથવા સ્લાઇડશો.\n• કલર્સ: લાઇટ/ડાર્ક મોડ અને ટ્રાન્સપરન્સી.\n• થીમ્સ: સાઉન્ડ સ્કીમ અને માઉસ કર્સર.\n• ડિસ્પ્લે સેટિંગ્સ: ભલામણ કરેલ સ્ક્રીન રિઝોલ્યુશન (1920x1080)."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t3_desktop_customization.jpg",
                    imageCaption = LocalizedText("Windows 11 Personalization Settings: Background Wallpaper, Themes & Dark/Light Mode", "विंडोज़ 11 वैयक्तिकरण सेटिंग्स: वॉलपेपर, थीम एवं डार्क/लाइट मोड", "વિન્ડોઝ 11 પર્સનલાઇઝેશન સેટિંગ્સ: વોલપેપર, થીમ અને ડાર્ક/લાઇટ મોડ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Open Personalization", "निजीकरण खोलें", "પર્સનલાઇઝેશન ખોલો"), LocalizedText("Right-click anywhere on empty desktop space and select 'Personalize'.", "खाली डेस्कटॉप पर राइट-क्लिक करें और 'Personalize' चुनें।", "ખાલી ડેસ્કટોપ પર રાઇટ-ક્લિક કરી 'Personalize' પસંદ કરો.")),
                PracticalProcedureStep(2, LocalizedText("Change Wallpaper", "वॉलपेपर बदलें", "વોલપેપર બદલો"), LocalizedText("Click 'Background', choose 'Picture' or 'Slideshow', and browse to select desired images.", "'Background' पर क्लिक करें, 'Picture' चुनें और पसंदीदा चित्र चुनें।", "'Background' પર ક્લિક કરી ગમતી ઇમેજ પસંદ કરો.")),
                PracticalProcedureStep(3, LocalizedText("Enable Dark Mode", "डार्क मोड सक्षम करें", "ડાર્ક મોડ ચાલુ કરો"), LocalizedText("Go to Colors > Choose your mode > Select 'Dark'. Observe immediate UI change.", "Colors > Choose your mode > 'Dark' चुनें। तुरंत परिवर्तन देखें।", "Colors માં જઈ 'Dark' મોડ પસંદ કરો.")),
                PracticalProcedureStep(4, LocalizedText("Set Display Resolution", "डिस्प्ले रिज़ॉल्यूशन सेट करें", "ડિસ્પ્લે રિઝોલ્યુશન સેટ કરો"), LocalizedText("Right-click Desktop > Display settings > Display resolution > Set to (Recommended).", "डेस्कटॉप पर राइट-क्लिक > Display settings > Display resolution > (Recommended) चुनें।", "Display settings માં જઈ Recommended રિઝોલ્યુશન પસંદ કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch3/ch3_t3_display_taskbar.jpg",
            imageCaption = LocalizedText("Display Settings (1920x1080 Resolution, DPI Scaling) & Taskbar Alignment Options", "डिस्प्ले सेटिंग्स (1920x1080 रिज़ॉल्यूशन, DPI स्केलिंग) एवं टास्कबार संरेखण", "ડિસ્પ્લે સેટિંગ્સ (1920x1080 રિઝોલ્યુશન, DPI સ્કેલિંગ) અને ટાસ્કબાર સેટિંગ્સ"),
            precautions = listOf(
                LocalizedText("Do not select unsupported resolution that causes 'Input Not Supported' on monitor.", "ऐसा रिज़ॉल्यूशन न चुनें जो मॉनिटर पर 'Input Not Supported' त्रुटि उत्पन्न करे।", "મોનિટર સપોર્ટ ન કરતું હોય તેવું રિઝોલ્યુશન પસંદ ન કરો."),
                LocalizedText("Use genuine high-contrast settings if assisting visually impaired students.", "दृष्टिबाधित विद्यार्थियों के लिए हाई-कंट्रास्ट सेटिंग्स का उपयोग करें।", "જરૂરિયાત મુજબ હાઇ-કોન્ટ્રાસ્ટ થીમનો ઉપયોગ કરો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Keep resolution set to the native recommended value.", "रिज़ॉल्यूशन को हमेशा मूल अनुशंसित मान पर रखें।", "રિઝોલ્યુશન હંમેશા નેટિવ રિકમેન્ડેડ પર રાખો."),
                    LocalizedText("Avoid extremely bright white themes in low-light laboratory environments.", "कम रोशनी वाली लैब में बहुत चमकीली सफ़ेद थीम से बचें।", "ઓછી લાઈટ વાળી લેબમાં વધુ પડતી બ્રાઈટ થીમ ન વાપરો.")
                )
            ),
            result = LocalizedText(
                "Successfully customized the Windows desktop wallpaper, color theme, dark mode, and optimized display resolution.",
                "विंडोज़ डेस्कटॉप वॉलपेपर, रंग थीम, डार्क मोड और डिस्प्ले रिज़ॉल्यूशन को सफलतापूर्वक अनुकूलित किया गया।",
                "વિન્ડોઝ ડેસ્કટોપ વોલપેપર, થીમ, ડાર્ક મોડ અને ડિસ્પ્લે રિઝોલ્યુશન સફળતાપૂર્વક કસ્ટમાઇઝ કર્યા."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("How do you open Personalize settings quickly?", "निजीकरण सेटिंग्स शीघ्र कैसे खोलते हैं?", "પર્સનલાઇઝ સેટિંગ્સ ઝડપથી કેવી રીતે ખોલાય?"), LocalizedText("Right-click empty desktop area and click 'Personalize', or press Win + I > Personalization.", "खाली डेस्कटॉप पर राइट-क्लिक करें या Win + I दबाकर Personalization चुनें।", "ડેસ્કટોપ પર રાઇટ-ક્લિક કરી Personalize પસંદ કરો અથવા Win + I દબાવો.")),
                PracticalVivaQuestion(2, LocalizedText("What is the benefit of Dark Mode in Windows?", "विंडोज़ में डार्क मोड का क्या लाभ है?", "વિન્ડોઝમાં ડાર્ક મોડનો ફાયદો શું છે?"), LocalizedText("It reduces eye strain in dim environments and saves battery power on OLED displays.", "यह आंखों के तनाव को कम करता है और OLED डिस्प्ले पर बैटरी बचाता है।", "તે આંખોનો થાક ઘટાડે છે અને OLED સ્ક્રીન પર બેટરી બચાવે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("Theme (.deskthemepack) bundles wallpapers, color accents, and system sounds.", "थीम में वॉलपेपर, रंग और सिस्टम ध्वनियाँ शामिल होती हैं।", "થીમમાં વોલપેપર, કલર અને સિસ્ટમ સાઉન્ડ્સ હોય છે."),
                LocalizedText("Display scaling (100%, 125%, 150%) resizes text and apps without reducing sharpness.", "डिस्प्ले स्केलिंग तीक्ष्णता खोए बिना टेक्स्ट और ऐप्स का आकार बदलती है।", "ડિસ્પ્લે સ્કેલિંગ વડે ટેક્સ્ટ અને આઇકોનનું કદ સ્પષ્ટ રીતે મોટું કરી શકાય છે.")
            )
        ),

        // Topic 4: Settings and manage user accounts
        PracticalTopic(
            id = 4,
            topicNumber = "3.4",
            title = LocalizedText(
                "Settings and manage user accounts",
                "सेटिंग्स और उपयोगकर्ता खातों का प्रबंधन",
                "સેટિંગ્સ અને યુઝર એકાઉન્ટ્સનું સંચાલન"
            ),
            shortDescription = LocalizedText(
                "Create Standard and Administrator accounts, set passwords, PIN, picture passwords, and UAC controls.",
                "मानक और व्यवस्थापक खाते बनाएँ, पासवर्ड, पिन सेट करें और UAC नियंत्रण प्रबंधित करें।",
                "સ્ટાન્ડર્ડ અને એડમિનિસ્ટ્રેટર એકાઉન્ટ્સ બનાવો, પાસવર્ડ/PIN સેટ કરો અને UAC સમજો."
            ),
            aim = LocalizedText(
                "To create, configure, and manage local user accounts, assign Administrator/Standard privileges, configure passwords/PINs, and understand User Account Control (UAC).",
                "स्थानीय उपयोगकर्ता खाते बनाना, व्यवस्थापक/मानक विशेषाधिकार सौंपना, पासवर्ड/पिन कॉन्फ़िगर करना और उपयोगकर्ता खाता नियंत्रण (UAC) को समझना।",
                "લોકલ યુઝર એકાઉન્ટ્સ બનાવવા, એડમિનિસ્ટ્રેટર/સ્ટાન્ડર્ડ પરવાનગી આપવી અને પાસવર્ડ સેટ કરવાનો અભ્યાસ કરવો."
            ),
            learningObjectives = listOf(
                LocalizedText("Differentiate Administrator vs Standard User account privileges.", "व्यवस्थापक बनाम मानक उपयोगकर्ता खाते के विशेषाधिकारों में अंतर समझें।", "એડમિનિસ્ટ્રેટર અને સ્ટાન્ડર્ડ એકાઉન્ટ વચ્ચેનો તફાવત સમજો."),
                LocalizedText("Create a new local user account without Microsoft Account.", "माइक्रोसॉफ्ट खाते के बिना नया स्थानीय खाता बनाएँ।", "માઇક્રોસોફ્ટ એકાઉન્ટ વગર નવું લોકલ એકાઉન્ટ બનાવો."),
                LocalizedText("Configure Windows Hello PIN, passwords, and security questions.", "विंडोज़ हैलो पिन, पासवर्ड और सुरक्षा प्रश्न सेट करें।", "વિન્ડોઝ હેલો PIN, પાસવર્ડ અને સિક્યુરિટી પ્રશ્નો સેટ કરો.")
            ),
            requirements = listOf(
                LocalizedText("Windows 10/11 system logged in with Administrator rights", "व्यवस्थापक अधिकारों के साथ लॉग इन विंडोज़ सिस्टम", "એડમિનિસ્ટ્રેટર હકો ધરાવતું વિન્ડોઝ સિસ્ટમ")
            ),
            introduction = LocalizedText(
                "User accounts in Windows isolate user files, preferences, and permissions. Standard accounts protect the computer from unauthorized software installs and malware, while Administrator accounts hold full system configuration authority.",
                "विंडोज़ में उपयोगकर्ता खाते फ़ाइलों और अनुमतियों को अलग रखते हैं। मानक खाते कंप्यूटर को अनधिकृत सॉफ़्टवेयर और मैलवेयर से बचाते हैं, जबकि व्यवस्थापक खाते पूर्ण प्रणाली अधिकार रखते हैं।",
                "યુઝર એકાઉન્ટ્સ દરેક વપરાશકર્તાની ફાઇલો અલગ રાખે છે. સ્ટાન્ડર્ડ એકાઉન્ટ્સ સુરક્ષા આપે છે જ્યારે એડમિન એકાઉન્ટ સમગ્ર સિસ્ટમનું નિયંત્રણ કરે છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Account Types & UAC", "खाते के प्रकार और UAC", "એકાઉન્ટના પ્રકાર અને UAC"),
                    content = LocalizedText(
                        "1. Administrator: Full control to install drivers, modify system files, and manage other users.\n2. Standard User: Can run everyday programs and save personal files but cannot alter system settings.\n3. UAC (User Account Control): Security prompt asking permission before programs make system-level changes.",
                        "1. व्यवस्थापक (Administrator): ड्राइवर स्थापित करने और सिस्टम बदलने का पूर्ण अधिकार।\n2. मानक (Standard): दैनिक प्रोग्राम चलाने का अधिकार, सिस्टम सेटिंग्स नहीं बदल सकता।\n3. UAC: सिस्टम स्तर के परिवर्तनों से पहले अनुमति मांगने वाला सुरक्षा संवाद।",
                        "1. એડમિનિસ્ટ્રેટર: સોફ્ટવેર ઇન્સ્ટોલ અને સેટિંગ્સ બદલવાની સંપૂર્ણ સત્તા.\n2. સ્ટાન્ડર્ડ યુઝર: રોજિંદા કામ માટે, સિસ્ટમ ફેરફાર કરી શકતા નથી.\n3. UAC: સિસ્ટમમાં ફેરફાર થતાં પહેલા પરવાનગી માંગતી સિક્યુરિટી સ્ક્રીન."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t4_user_accounts.jpg",
                    imageCaption = LocalizedText("Windows Accounts Settings: Local Accounts, Sign-In PIN & Privilege Management", "विंडोज़ खाता सेटिंग्स: स्थानीय खाते, साइन-इन पिन एवं विशेषाधिकार प्रबंधन", "વિન્ડોઝ એકાઉન્ટ સેટિંગ્સ: લોકલ એકાઉન્ટ્સ, સાઇન-ઇન PIN અને સત્તા નિયંત્રણ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Open Accounts Settings", "खाता सेटिंग्स खोलें", "એકાઉન્ટ સેટિંગ્સ ખોલો"), LocalizedText("Press Win + I to open Settings > click 'Accounts' > 'Family & other users'.", "Win + I दबाकर सेटिंग्स खोलें > 'Accounts' > 'Family & other users' चुनें।", "Win + I દબાવી Settings > Accounts > Family & other users ખોલો.")),
                PracticalProcedureStep(2, LocalizedText("Add Local Account", "स्थानीय खाता जोड़ें", "લોકલ એકાઉન્ટ ઉમેરો"), LocalizedText("Click 'Add account' > Choose 'I don't have this person's sign-in info' > 'Add user without a Microsoft account'.", "'Add account' > 'I don't have sign-in info' > 'Add user without Microsoft account' चुनें।", "'Add account' પર ક્લિક કરી માઇક્રોસોફ્ટ એકાઉન્ટ વગર નવો યુઝર ઉમેરો.")),
                PracticalProcedureStep(3, LocalizedText("Set Username and Password", "यूज़रनेम और पासवर्ड सेट करें", "યુઝરનેમ અને પાસવર્ડ સેટ કરો"), LocalizedText("Enter username 'Student_COPA', enter password, and answer 3 security questions.", "यूज़रनेम 'Student_COPA' दर्ज करें, पासवर्ड डालें और 3 सुरक्षा प्रश्नों के उत्तर दें।", "યુઝરનેમ 'Student_COPA' અને મજબૂત પાસવર્ડ સેટ કરો.")),
                PracticalProcedureStep(4, LocalizedText("Assign Account Type", "खाता प्रकार निर्दिष्ट करें", "એકાઉન્ટ પ્રકાર નક્કી કરો"), LocalizedText("Click created account > 'Change account type' > Toggle between Standard User and Administrator.", "बनाए गए खाते पर क्लिक करें > 'Change account type' > Standard या Administrator चुनें।", "એકાઉન્ટ પર ક્લિક કરી સ્ટાન્ડર્ડ અથવા એડમિનિસ્ટ્રેટર પસંદ કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch3/ch3_t4_uac_account_types.jpg",
            imageCaption = LocalizedText("User Account Control (UAC) Security Prompt & Administrator vs Standard Privileges", "यूजर अकाउंट कंट्रोल (UAC) सुरक्षा संवाद एवं व्यवस्थापक बनाम मानक अधिकार", "યુઝર એકાઉન્ટ કંટ્રોલ (UAC) સિક્યુરિટી પ્રોમ્પ્ટ અને એડમિન vs સ્ટાન્ડર્ડ હકો"),
            precautions = listOf(
                LocalizedText("Always maintain at least one active Administrator account with a known password.", "हमेशा ज्ञात पासवर्ड वाला कम से कम एक सक्रिय व्यवस्थापक खाता रखें।", "પાસવર્ડ યાદ હોય તેવું ઓછામાં ઓછું એક એડમિન એકાઉન્ટ હંમેશા રાખો."),
                LocalizedText("Do not operate as Administrator for daily web browsing to protect against drive-by downloads.", "इंटरनेट सर्फिंग के लिए नियमित रूप से व्यवस्थापक खाते का उपयोग न करें।", "રોજિંદા ઇન્ટરનેટ વપરાશ માટે એડમિન એકાઉન્ટ વાપરવાનું ટાળો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Create Standard user accounts for lab students to keep system settings safe.", "लैब सिस्टम सुरक्षित रखने के लिए छात्रों हेतु मानक खाते बनाएँ।", "લેબના વિદ્યાર્થીઓ માટે સ્ટાન્ડર્ડ એકાઉન્ટ બનાવો જેથી સિસ્ટમ સુરક્ષિત રહે."),
                    LocalizedText("Never leave an administrator account without a secure password.", "व्यवस्थापक खाते को कभी भी बिना पासवर्ड के न छोड़ें।", "એડમિનિસ્ટ્રેટર એકાઉન્ટને ક્યારેય પાસવર્ડ વગરનું ન રાખો.")
                )
            ),
            result = LocalizedText(
                "Successfully created local user accounts, set credentials, and managed administrator/standard privileges.",
                "स्थानीय उपयोगकर्ता खाते सफलतापूर्वक बनाए गए, क्रेडेंशियल सेट किए गए और विशेषाधिकार प्रबंधित किए गए।",
                "લોકલ યુઝર એકાઉન્ટ સફળતાપૂર્વક બનાવ્યું અને સુરક્ષા સેટિંગ્સ સંચાલિત કર્યા."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the difference between Administrator and Standard user?", "व्यवस्थापक और मानक उपयोगकर्ता में क्या अंतर है?", "એડમિનિસ્ટ્રેટર અને સ્ટાન્ડર્ડ યુઝરમાં શું તફાવત છે?"), LocalizedText("Administrator can install software and alter core system files; Standard user can only use apps and save own files.", "व्यवस्थापक सॉफ़्टवेयर इंस्टॉल और सिस्टम फ़ाइलें बदल सकता है; मानक उपयोगकर्ता केवल ऐप्स चला सकता है।", "એડમિન સોફ્ટવેર ઇન્સ્ટોલ અને સેટિંગ્સ બદલી શકે છે જ્યારે સ્ટાન્ડર્ડ ફક્ત પ્રોગ્રામ વાપરી શકે છે.")),
                PracticalVivaQuestion(2, LocalizedText("What is UAC in Windows?", "विंडोज़ में UAC क्या है?", "વિન્ડોઝમાં UAC શું છે?"), LocalizedText("User Account Control prompts for confirmation before changes requiring administrator rights are executed.", "यूजर अकाउंट कंट्रोल व्यवस्थापक अधिकारों वाले परिवर्तनों से पहले पुष्टि मांगता है।", "યુઝર એકાઉન્ટ કંટ્રોલ એડમિનિસ્ટ્રેટર હકો વાળા ફેરફારો પહેલા પુષ્ટિ માંગે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("Windows Hello supports PIN, Facial recognition, and Fingerprint logins.", "विंडोज़ हैलो पिन, फेशियल रिकॉग्निशन और फिंगरप्रिंट लॉगिन का समर्थन करता है।", "વિન્ડોઝ હેલો PIN, ફેસ અને ફિંગરપ્રિન્ટ લોગિન સપોર્ટ કરે છે."),
                LocalizedText("Control Panel > User Accounts provides legacy account management tools.", "कंट्रोल पैनल > यूजर एकाउंट्स क्लासिक खाता उपकरण प्रदान करता है।", "કંટ્રોલ પેનલમાંથી પણ યુઝર એકાઉન્ટ્સ મેનેજ કરી શકાય છે.")
            )
        ),

        // Topic 5: View system properties and control panel details
        PracticalTopic(
            id = 5,
            topicNumber = "3.5",
            title = LocalizedText(
                "View system properties and control panel details",
                "सिस्टम गुण और कंट्रोल पैनल विवरण देखना",
                "સિસ્ટમ પ્રોપર્ટીઝ અને કંટ્રોલ પેનલ વિગતો જોવી"
            ),
            shortDescription = LocalizedText(
                "Examine CPU model, installed RAM, Windows edition, Device Manager hardware, and Control Panel applets.",
                "सीपीयू मॉडल, स्थापित रैम, विंडोज़ संस्करण, डिवाइस मैनेजर हार्डवेयर और कंट्रोल पैनल देखें।",
                "CPU મોડેલ, RAM, વિન્ડોઝ એડિશન, ડિવાઇસ મેનેજર અને કંટ્રોલ પેનલ તપાસો."
            ),
            aim = LocalizedText(
                "To inspect computer system hardware specifications, Windows edition, 32-bit/64-bit architecture, Device Manager drivers, and Control Panel administrative utilities.",
                "कंप्यूटर सिस्टम हार्डवेयर विनिर्देशों, विंडोज़ संस्करण, 32-बिट/64-बिट आर्किटेक्चर, डिवाइस मैनेजर ड्राइवर और कंट्रोल पैनल उपयोगिताओं का निरीक्षण करना।",
                "કમ્પ્યુટર સિસ્ટમ સ્પેસિફિકેશન્સ, RAM, પ્રોસેસર, ડિવાઇસ મેનેજર અને કંટ્રોલ પેનલની વિગતો તપાસવી."
            ),
            learningObjectives = listOf(
                LocalizedText("Access System Properties via Win + Pause/Break or Settings > System > About.", "सिस्टम > अबाउट या Win + Pause/Break द्वारा सिस्टम गुण देखें।", "Settings > System > About દ્વારા સિસ્ટમ વિગતો જુઓ."),
                LocalizedText("Inspect installed processor speed, physical RAM, and OS build number.", "प्रोसेसर गति, स्थापित रैम और ओएस बिल्ड संख्या का निरीक्षण करें।", "પ્રોસેસર સ્પીડ, RAM અને OS બિલ્ડ નંબર તપાસો."),
                LocalizedText("Open Device Manager (devmgmt.msc) to verify hardware drivers.", "हार्डवेयर ड्राइवर सत्यापित करने के लिए डिवाइस मैनेजर (devmgmt.msc) खोलें।", "ડ્રાઇવર ચકાસવા ડિવાઇસ મેનેજર (devmgmt.msc) ખોલો.")
            ),
            requirements = listOf(
                LocalizedText("PC running Windows 10/11", "विंडोज़ 10/11 युक्त पीसी", "વિન્ડોઝ 10/11 ધરાવતું પીસી")
            ),
            introduction = LocalizedText(
                "System Properties and Control Panel provide comprehensive oversight of computer hardware, operating system licensing, peripheral drivers, and network configurations essential for IT support technicians.",
                "सिस्टम गुण और कंट्रोल पैनल कंप्यूटर हार्डवेयर, ऑपरेटिंग सिस्टम लाइसेंसिंग, पेरिफेरल ड्राइवर और नेटवर्क कॉन्फ़िगरेशन का व्यापक विवरण प्रदान करते हैं।",
                "સિસ્ટમ પ્રોપર્ટીઝ અને કંટ્રોલ પેનલ કમ્પ્યુટર હાર્ડવેર, વિન્ડોઝ લાયસન્સ અને ડ્રાઇવર્સની સંપૂર્ણ માહિતી આપે છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Core System Information Tools", "मुख्य सिस्टम सूचना उपकरण", "મુખ્ય સિસ્ટમ માહિતી સાધનો"),
                    content = LocalizedText(
                        "1. Settings > System > About: Device name, Processor, Installed RAM, System type (64-bit OS, x64-based processor), and Windows Edition (Home, Pro, Enterprise).\n2. msinfo32: Advanced System Information displaying BIOS version, motherboard manufacturer, and memory allocation.\n3. devmgmt.msc (Device Manager): Displays all attached hardware controllers, yellow exclamation marks indicate missing drivers.",
                        "1. सेटिंग्स > सिस्टम > अबाउट: डिवाइस का नाम, प्रोसेसर, रैम, सिस्टम प्रकार (64-बिट) और संस्करण।\n2. msinfo32: BIOS संस्करण, मदरबोर्ड निर्माता और मेमोरी आवंटन दिखाने वाली उन्नत सूचना।\n3. devmgmt.msc: सभी जुड़े हार्डवेयर नियंत्रक प्रदर्शित करता है, पीला विस्मयादिबोधक गायब ड्राइवर दर्शाता है।",
                        "1. System About: ડિવાઇસ નામ, પ્રોસેસર, RAM અને 64-બીટ OS.\n2. msinfo32: BIOS વર્ઝન અને મધરબોર્ડ વિગતો.\n3. Device Manager: તમામ કનેક્ટેડ હાર્ડવેર પાર્ટ્સ અને ડ્રાઇવર્સ દર્શાવે છે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t5_system_control_panel.jpg",
                    imageCaption = LocalizedText("Windows System > About Properties: Processor, Installed RAM, 64-bit OS & Build", "विंडोज़ सिस्टम > अबाउट गुण: प्रोसेसर, स्थापित रैम, 64-बिट ओएस एवं बिल्ड", "વિન્ડોઝ સિસ્ટમ > અબાઉટ: પ્રોસેસર, RAM, 64-બીટ OS અને બિલ્ડ વિગત")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Open About Settings", "अबाउट सेटिंग्स खोलें", "About સેટિંગ્સ ખોલો"), LocalizedText("Press Win + X > select 'System'. Read Device Name, Processor, and Installed RAM.", "Win + X दबाएँ > 'System' चुनें। डिवाइस नाम, प्रोसेसर और स्थापित रैम पढ़ें।", "Win + X દબાવી 'System' પસંદ કરો. પ્રોસેસર અને RAM ની વિગતો નોંધી લો.")),
                PracticalProcedureStep(2, LocalizedText("Launch Device Manager", "डिवाइस मैनेजर लॉन्च करें", "ડિવાઇસ મેનેજર ખોલો"), LocalizedText("Press Win + R, type 'devmgmt.msc', and press Enter. Expand 'Display adapters' and 'Network adapters'.", "Win + R दबाएँ, 'devmgmt.msc' टाइप करें और एंटर दबाएँ। 'Display adapters' का विस्तार करें।", "Win + R માં devmgmt.msc લખી એન્ટર કરો. ડિસ્પ્લે અને નેટવર્ક એડેપ્ટર્સ તપાસો.")),
                PracticalProcedureStep(3, LocalizedText("Open Classic Control Panel", "क्लासिक कंट्रोल पैनल खोलें", "ક્લાસિક કંટ્રોલ પેનલ ખોલો"), LocalizedText("Press Win + R, type 'control', and press Enter. Switch view to 'Large icons'.", "Win + R दबाएँ, 'control' टाइप करें। दृश्य को 'Large icons' में बदलें।", "Win + R માં control લખી કંટ્રોલ પેનલ ખોલો અને Large icons વ્યુ કરો.")),
                PracticalProcedureStep(4, LocalizedText("Run msinfo32", "msinfo32 चलाएँ", "msinfo32 રન કરો"), LocalizedText("Press Win + R, type 'msinfo32', and inspect BIOS Mode (UEFI / Legacy) and Motherboard model.", "Win + R दबाएँ, 'msinfo32' टाइप करें और BIOS मोड (UEFI/Legacy) का निरीक्षण करें।", "Win + R માં msinfo32 રન કરી BIOS મોડ (UEFI/Legacy) જુઓ."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch3/ch3_t5_control_panel.jpg",
            imageCaption = LocalizedText("Classic Windows Control Panel Categories, devmgmt.msc & msinfo32 Administrative Tools", "क्लासिक विंडोज़ कंट्रोल पैनल श्रेणियाँ, devmgmt.msc एवं msinfo32 प्रशासनिक उपकरण", "ક્લાસિક વિન્ડોઝ કંટ્રોલ પેનલ કેટેગરી, devmgmt.msc અને msinfo32 ટૂલ્સ"),
            precautions = listOf(
                LocalizedText("Never uninstall critical display or storage drivers without backup copies.", "बैकअप प्रतियों के बिना महत्वपूर्ण डिस्प्ले या स्टोरेज ड्राइवर को अनइंस्टॉल न करें।", "બેકઅપ વગર મહત્વપૂર્ણ ડિસ્પ્લે કે ચિપસેટ ડ્રાઇવર અનઇન્સ્ટોલ ન કરો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Verify 64-bit architecture before downloading application software.", "सॉफ़्टवेयर डाउनलोड करने से पहले 64-बिट आर्किटेक्चर सत्यापित करें।", "કોઈપણ સોફ્ટવેર ડાઉનલોડ કરતા પહેલા 64-બીટ સિસ્ટમ ચકાસો."),
                    LocalizedText("Do not ignore yellow warning exclamation marks in Device Manager.", "डिवाइस मैनेजर में पीले चेतावनी संकेतों को नजरअंदाज न करें।", "ડિવાઇસ મેનેજરમાં પીળા ત્રિકોણ વાળા એરર સિમ્બોલની અવગણના કરશો નહીં.")
                )
            ),
            result = LocalizedText(
                "Successfully inspected hardware specifications, operating system build, Device Manager drivers, and Control Panel utilities.",
                "हार्डवेयर विनिर्देशों, ऑपरेटिंग सिस्टम बिल्ड, डिवाइस मैनेजर और कंट्रोल पैनल का सफलतापूर्वक निरीक्षण किया गया।",
                "હાર્ડવેર વિગતો, OS બિલ્ડ, ડિવાઇસ મેનેજર અને કંટ્રોલ પેનલની માહિતી સફળતાપૂર્વક મેળવી."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the command to open Device Manager directly?", "डिवाइस मैनेजर सीधे खोलने की कमांड क्या है?", "ડિવાઇસ મેનેજર સીધું ખોલવાનો કમાન્ડ કયો છે?"), LocalizedText("devmgmt.msc opens Device Manager directly.", "devmgmt.msc डिवाइस मैनेजर सीधे खोलता है।", "devmgmt.msc સીધું ડિવાઇસ મેનેજર ખોલે છે.")),
                PracticalVivaQuestion(2, LocalizedText("How do you check if Windows is 32-bit or 64-bit?", "विंडोज़ 32-बिट है या 64-बिट यह कैसे जाँचते हैं?", "વિન્ડોઝ 32-બીટ છે કે 64-બીટ તે કેવી રીતે જોવાય?"), LocalizedText("Go to Settings > System > About, and look at 'System type'.", "सेटिंग्स > सिस्टम > अबाउट में 'System type' देखें।", "Settings > System > About માં System type તપાસો."))
            ),
            importantPoints = listOf(
                LocalizedText("64-bit Windows can utilize more than 4 GB of RAM, whereas 32-bit is limited to ~3.2 GB.", "64-बिट विंडोज़ 4 जीबी से अधिक रैम का उपयोग कर सकता है, जबकि 32-बिट लगभग 3.2 जीबी तक सीमित है।", "64-બીટ વિન્ડોઝ 4 GB થી વધુ RAM વાપરી શકે છે."),
                LocalizedText("UEFI BIOS provides Secure Boot and supports GPT partitions larger than 2 TB.", "UEFI BIOS सिक्योर बूट प्रदान करता है और 2 TB से बड़े GPT विभाजन का समर्थन करता है।", "UEFI BIOS સિક્યોર બૂટ અને GPT પાર્ટીશન સપોર્ટ કરે છે.")
            )
        ),

        // Topic 6: Practice typing using keyboard using English and any regional language
        PracticalTopic(
            id = 6,
            topicNumber = "3.6",
            title = LocalizedText(
                "Practice typing using keyboard using English and any regional language",
                "अंग्रेजी और क्षेत्रीय भाषा में कीबोर्ड टाइपिंग का अभ्यास",
                "અંગ્રેજી અને પ્રાદેશિક ભાષામાં કીબોર્ડ ટાઇપિંગનો અભ્યાસ"
            ),
            shortDescription = LocalizedText(
                "Home row touch typing in English, configure Indic language keyboard (Hindi / Gujarati), and switch layouts with Alt + Shift.",
                "अंग्रेजी टच टाइपिंग, भारतीय भाषा कीबोर्ड (हिंदी/गुजराती) कॉन्फ़िगरेशन और Alt + Shift द्वारा लेआउट स्विचिंग।",
                "હોમ રો ટચ ટાઇપિંગ, પ્રાદેશિક ભાષા (હિન્દી/ગુજરાતી) કીબોર્ડ ઉમેરવું અને Alt + Shift થી સ્વિચ કરવું."
            ),
            aim = LocalizedText(
                "To master touch typing fundamentals on the QWERTY keyboard in English, install Indic regional language keyboards (Hindi/Gujarati phonetic/inscript), and switch between typing languages smoothly.",
                "QWERTY कीबोर्ड पर अंग्रेजी टच टाइपिंग में निपुण होना, भारतीय क्षेत्रीय भाषा कीबोर्ड (हिंदी/गुजराती) स्थापित करना और टाइपिंग भाषाओं के बीच सुचारू रूप से स्विच करना।",
                "QWERTY કીબોર્ડ પર અંગ્રેજી ટચ ટાઇપિંગ શીખવું, પ્રાદેશિક ભાષા (હિન્દી/ગુજરાતી) કીબોર્ડ સેટ કરવું અને ભાષાઓ સ્વિચ કરવી."
            ),
            learningObjectives = listOf(
                LocalizedText("Adopt correct hand positioning on Home Row keys (ASDF - JKL;).", "होम रो कुंजियों (ASDF - JKL;) पर सही उंगली की स्थिति सीखें।", "હોમ રો કીઝ (ASDF - JKL;) પર આંગળીઓની યોગ્ય સ્થિતિ શીખો."),
                LocalizedText("Add Hindi / Gujarati Language Pack via Windows Language Settings.", "विंडोज़ भाषा सेटिंग्स के माध्यम से हिंदी/गुजराती भाषा पैक जोड़ें।", "વિન્ડોઝ લેંગ્વેજ સેટિંગ્સમાંથી હિન્દી/ગુજરાતી ભાષા ઉમેરો."),
                LocalizedText("Toggle input languages seamlessly using Alt + Shift or Win + Spacebar.", "Alt + Shift या Win + Spacebar का उपयोग करके इनपुट भाषाएँ बदलें।", "Alt + Shift અથવા Win + Spacebar વડે ભાષા સ્વિચ કરો.")
            ),
            requirements = listOf(
                LocalizedText("PC running Windows 10/11 with Internet connection for language pack download", "भाषा पैक डाउनलोड के लिए इंटरनेट युक्त विंडोज़ पीसी", "ઇન્ટરનેટ કનેક્શન વાળું વિન્ડોઝ પીસી"),
                LocalizedText("Wordpad, Notepad, or Microsoft Word software", "वर्डपैड, नोटपैड या एमएस वर्ड सॉफ़्टवेयर", "વર્ડપેડ, નોટપેડ અથવા એમએસ વર્ડ")
            ),
            introduction = LocalizedText(
                "Touch typing is typing without looking at the keys. Windows includes built-in multilingual input engines supporting Inscript and Phonetic layouts for regional Indian languages conforming to Unicode standards.",
                "टच टाइपिंग बिना कुंजियों को देखे टाइप करने की कला है। विंडोज़ में यूनिकोड मानकों के अनुरूप क्षेत्रीय भारतीय भाषाओं के लिए इनस्क्रिप्ट और फोनेटिक लेआउट उपलब्ध हैं।",
                "ટચ ટાઇપિંગ એટલે કીબોર્ડ સામે જોયા વગર ટાઇપ કરવું. વિન્ડોઝમાં યુનિકોડ મુજબ ગુજરાતી અને હિન્દી ટાઇપિંગ માટે ઇનસ્ક્રિપ્ટ અને ફોનેટિક લેઆઉટ ઇનબિલ્ટ હોય છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Typing Ergonomics & Multilingual Input", "टाइपिंग एर्गोनॉमिक्स और बहुभाषी इनपुट", "ટાઇપિંગ એર્ગોનોમિક્સ અને ભાષા ઇનપુટ"),
                    content = LocalizedText(
                        "• Home Row: Left fingers rest on A, S, D, F; Right fingers rest on J, K, L, ;. Note bumps on F and J.\n• Inscript Keyboard: Standard government standardized layout for Indian scripts.\n• Phonetic Keyboard: Type regional words phonetically in English letters (e.g. 'namaste' converts to 'नमस्ते').\n• Switch Language: Win + Spacebar or Alt + Shift.",
                        "• होम रो: बाएं हाथ की उंगलियां A, S, D, F पर; दाहिने हाथ की J, K, L, ; पर। F और J पर उभार देखें।\n• इनस्क्रिप्ट कीबोर्ड: भारतीय लिपियों के लिए मानकीकृत लेआउट।\n• फोनेटिक कीबोर्ड: अंग्रेजी में ध्वनि अनुसार टाइप करने पर क्षेत्रीय भाषा में रूपांतरण।\n• भाषा बदलें: Win + Spacebar या Alt + Shift।",
                        "• હોમ રો: ડાબો હાથ A, S, D, F પર; જમણો હાથ J, K, L, ; પર. F અને J પર નાના ટપકાં હોય છે.\n• ઇનસ્ક્રિપ્ટ: પ્રમાણિત લેઆઉટ.\n• ફોનેટિક: અંગ્રેજી સ્પેલિંગ લખતા ગુજરાતી શબ્દ બને છે.\n• ભાષા સ્વિચ: Win + Spacebar અથવા Alt + Shift."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t6_keyboard_typing.jpg",
                    imageCaption = LocalizedText("QWERTY Home Row Touch Typing Finger Placement (A-S-D-F and J-K-L-;)", "QWERTY होम रो टच टाइपिंग उंगली की स्थिति (A-S-D-F एवं J-K-L-;)", "QWERTY હોમ રો ટચ ટાઇપિંગ આંગળીઓની ગોઠવણી (A-S-D-F અને J-K-L-;)")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Open Typing Program", "टाइपिंग प्रोग्राम खोलें", "ટાઇપિંગ પ્રોગ્રામ ખોલો"), LocalizedText("Launch Notepad or Wordpad. Position fingers on the Home Row (ASDF JKL;).", "नोटपैड या वर्डपैड खोलें। उंगलियों को होम रो पर रखें।", "નોટપેડ અથવા વર્ડપેડ ખોલી આંગળીઓ હોમ રો પર ગોઠવો.")),
                PracticalProcedureStep(2, LocalizedText("Practice English Speed Test", "अंग्रेजी गति परीक्षण का अभ्यास", "અંગ્રેજી ટાઇપિંગ પ્રેક્ટિસ"), LocalizedText("Type: 'The quick brown fox jumps over the lazy dog' repeatedly maintaining posture.", "'The quick brown fox jumps over the lazy dog' बार-बार टाइप करें।", "'The quick brown fox jumps over the lazy dog' વાક્ય ટાઇપ કરો.")),
                PracticalProcedureStep(3, LocalizedText("Install Regional Language", "क्षेत्रीय भाषा स्थापित करें", "પ્રાદેશિક ભાષા ઉમેરો"), LocalizedText("Go to Settings > Time & Language > Language > Add a language > Select 'Hindi' or 'Gujarati'.", "Settings > Time & Language > Language > Add a language > 'Hindi' या 'Gujarati' चुनें।", "Settings > Language માં જઈ Hindi અથવા Gujarati ભાષા ઉમેરો.")),
                PracticalProcedureStep(4, LocalizedText("Switch and Type Regional Script", "स्विच करें और क्षेत्रीय लिपि में टाइप करें", "ભાષા સ્વિચ કરી ટાઇપ કરો"), LocalizedText("Press Win + Spacebar to switch input to Hindi/Gujarati. Type sample sentences in regional script.", "Win + Spacebar दबाकर इनपुट बदलें और क्षेत्रीय भाषा में वाक्य टाइप करें।", "Win + Spacebar દબાવી ગુજરાતી/હિન્દીમાં ટાઇપ કરવાનો અભ્યાસ કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch3/ch3_t6_regional_keyboard_input.jpg",
            imageCaption = LocalizedText("Windows Language & Region Settings: Adding Hindi/Gujarati InScript & Win+Spacebar Switch", "विंडोज़ भाषा और क्षेत्र सेटिंग्स: हिंदी/गुजराती इनस्क्रिप्ट और Win+Spacebar स्विच", "વિન્ડોઝ ભાષા સેટિંગ્સ: હિન્દી/ગુજરાતી ઇનસ્ક્રિપ્ટ અને Win+Spacebar સ્વિચિંગ"),
            precautions = listOf(
                LocalizedText("Maintain straight wrist posture to avoid repetitive strain injury (RSI).", "कलाई को सीधा रखें ताकि कार्पल टनल या दर्द से बचा जा सके।", "હાથના કાંડા સીધા રાખીને બેસો જેથી દુખાવો ન થાય."),
                LocalizedText("Do not look at the keyboard while typing; trust finger muscle memory.", "टाइप करते समय कीबोर्ड पर न देखें; मांसपेशियों की स्मृति पर भरोसा करें।", "ટાઇપ કરતી વખતે કીબોર્ડ સામે ન જોવાની ટેવ પાડો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Use thumbs exclusively for the Spacebar.", "स्पेसबार के लिए केवल अंगूठे का उपयोग करें।", "સ્પેસબાર દબાવવા ફક્ત અંગૂઠાનો ઉપયોગ કરો."),
                    LocalizedText("Do not hit keys with excessive force; a gentle stroke is sufficient.", "कुंजियों पर अत्यधिक जोर से प्रहार न करें।", "કીબોર્ડ પર જોરથી આંગળીઓ ન પછાડો.")
                )
            ),
            result = LocalizedText(
                "Successfully practiced English home-row touch typing and configured multilingual Indic keyboards for regional typing.",
                "अंग्रेजी होम-रो टच टाइपिंग और क्षेत्रीय भाषा कीबोर्ड इनपुट का सफलतापूर्वक अभ्यास किया गया।",
                "અંગ્રેજી ટચ ટાઇપિંગ અને પ્રાદેશિક ભાષા કીબોર્ડ ઇનપુટનો સફળતાપૂર્વક અભ્યાસ પૂર્ણ થયો."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What are the home row keys on a standard keyboard?", "मानक कीबोर्ड पर होम रो कुंजियाँ कौन सी हैं?", "સ્ટાન્ડર્ડ કીબોર્ડ પર હોમ રો કી કઈ છે?"), LocalizedText("Left hand: A, S, D, F; Right hand: J, K, L, ; (semicolon).", "बायां हाथ: A, S, D, F; दायां हाथ: J, K, L, ; (अर्धविराम)।", "ડાબો હાથ: A, S, D, F; જમણો હાથ: J, K, L, ;")),
                PracticalVivaQuestion(2, LocalizedText("Which shortcut switches typing languages in Windows?", "विंडोज़ में टाइपिंग भाषा बदलने का शॉर्टकट क्या है?", "વિન્ડોઝમાં ભાષા સ્વિચ કરવાનો શોર્ટકટ કયો છે?"), LocalizedText("Win + Spacebar or Left Alt + Shift toggles installed languages.", "Win + Spacebar या Alt + Shift स्थापित भाषाओं को बदलता है।", "Win + Spacebar અથવા Alt + Shift ભાષા બદલે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("Tactile bumps on 'F' and 'J' help index fingers find home position blindly.", "'F' और 'J' पर स्पर्श उभार तर्जनी उंगलियों को बिना देखे सही स्थान खोजने में मदद करते हैं।", "'F' અને 'J' પરના નાના ઉપસેલા ટપકાં આંગળીઓની સ્થિતિ નક્કી કરે છે."),
                LocalizedText("Unicode fonts (like Mangal or Shruti) ensure regional text renders correctly everywhere.", "यूनिकोड फॉन्ट सुनिश्चित करते हैं कि क्षेत्रीय पाठ हर जगह सही दिखे।", "યુનિકોડ ફોન્ટ્સ દરેક જગ્યાએ પ્રાદેશિક લખાણ યોગ્ય રીતે દર્શાવે છે.")
            )
        ),

        // Topic 7: Work with keyboard shortcut commands
        PracticalTopic(
            id = 7,
            topicNumber = "3.7",
            title = LocalizedText(
                "Work with keyboard shortcut commands",
                "कीबोर्ड शॉर्टकट कमांड के साथ कार्य करना",
                "કીબોર્ડ શોર્ટકટ કમાન્ડ્સ સાથે કામ કરવું"
            ),
            shortDescription = LocalizedText(
                "Master Windows navigation, text editing, basic shortcuts, and system hotkeys with a complete keyboard layout.",
                "पूर्ण कीबोर्ड लेआउट के साथ विंडोज़ नेविगेशन, टेक्स्ट एडिटिंग, बुनियादी शॉर्टकट और सिस्टम हॉटकीज़ में महारत हासिल करें।",
                "સંપૂર્ણ કીબોર્ડ લેઆઉટ સાથે વિન્ડોઝ નેવિગેશન, એડિટિંગ, બેઝિક શોર્ટકટ્સ અને સિસ્ટમ કીઝ શીખો."
            ),
            aim = LocalizedText(
                "To identify, practice, and master essential keyboard shortcut commands (Basic, Windows System, Navigation & Document) using a complete keyboard diagram to maximize speed, ergonomics, and productivity.",
                "गति, एर्गोनॉमिक्स और उत्पादकता को अधिकतम करने के लिए पूर्ण कीबोर्ड आरेख का उपयोग करके आवश्यक शॉर्टकट कमांड (बुनियादी, विंडोज़ सिस्टम, नेविगेशन और दस्तावेज़) का अभ्यास और महारत हासिल करना।",
                "કમ્પ્યુટર પર કામ ઝડપી અને સરળ બનાવવા માટે સંપૂર્ણ કીબોર્ડ ડાયાગ્રામ દ્વારા મહત્વપૂર્ણ શોર્ટકટ કમાન્ડ્સ (બેઝિક, વિન્ડોઝ સિસ્ટમ, નેવિગેશન અને ડોક્યુમેન્ટ) નો અભ્યાસ કરવો."
            ),
            learningObjectives = listOf(
                LocalizedText(
                    "Understand what keyboard shortcuts are, why they are beneficial, and how to press modifier keys (Ctrl, Alt, Shift, Win) together.",
                    "समझें कि कीबोर्ड शॉर्टकट क्या हैं, वे क्यों उपयोगी हैं, और मॉडिफायर कुंजियों (Ctrl, Alt, Shift, Win) को एक साथ कैसे दबाया जाता है।",
                    "કીબોર્ડ શોર્ટકટ્સ શું છે, તે કેમ ઉપયોગી છે અને મોડિફાયર કીઝ (Ctrl, Alt, Shift, Win) સાથે કેવી રીતે વાપરવી તે સમજવું."
                ),
                LocalizedText(
                    "Execute basic text editing and file shortcuts: Ctrl+C, Ctrl+X, Ctrl+V, Ctrl+Z, Ctrl+Y, Ctrl+A, Ctrl+S, Ctrl+P, Ctrl+F.",
                    "बुनियादी संपादन और फ़ाइल शॉर्टकट निष्पादित करें: Ctrl+C, Ctrl+X, Ctrl+V, Ctrl+Z, Ctrl+Y, Ctrl+A, Ctrl+S, Ctrl+P, Ctrl+F।",
                    "બેઝિક એડિટિંગ અને ફાઇલ શોર્ટકટ્સ ચલાવો: Ctrl+C, Ctrl+X, Ctrl+V, Ctrl+Z, Ctrl+Y, Ctrl+A, Ctrl+S, Ctrl+P, Ctrl+F."
                ),
                LocalizedText(
                    "Operate essential Windows system shortcuts: Alt+Tab, Alt+F4, Ctrl+Shift+Esc, Win+E, Win+D, Win+L, Win+R, Win+Shift+S, F2.",
                    "विंडोज़ सिस्टम शॉर्टकट का उपयोग करें: Alt+Tab, Alt+F4, Ctrl+Shift+Esc, Win+E, Win+D, Win+L, Win+R, Win+Shift+S, F2।",
                    "મહત્વપૂર્ણ વિન્ડોઝ સિસ્ટમ શોર્ટકટ્સ વાપરો: Alt+Tab, Alt+F4, Ctrl+Shift+Esc, Win+E, Win+D, Win+L, Win+R, Win+Shift+S, F2."
                ),
                LocalizedText(
                    "Navigate files and documents using Delete, Shift+Delete, Ctrl+Home, Ctrl+End, Ctrl+Left/Right, Ctrl+Up/Down, and understand zoom contexts.",
                    "Delete, Shift+Delete, Ctrl+Home, Ctrl+End, Ctrl+Arrow कुंजियों द्वारा नेविगेट करें और ज़ूम संदर्भों को समझें।",
                    "Delete, Shift+Delete, Ctrl+Home, Ctrl+End, Ctrl+Arrow કીઝ દ્વારા નેવિગેટ કરો અને ઝૂમ ફીચર્સ સમજો."
                )
            ),
            requirements = listOf(
                LocalizedText("PC or Laptop running Windows 10 or Windows 11", "विंडोज़ 10 या 11 युक्त पीसी या लैपटॉप", "વિન્ડોઝ 10 અથવા 11 ધરાવતું કમ્પ્યુટર અથવા લેપટોપ"),
                LocalizedText("Standard 104-key QWERTY keyboard with Function keys and Numpad", "फंक्शन कुंजियों और नंपैड वाला मानक 104-कुंजी QWERTY कीबोर्ड", "ફંક્શન કીઝ અને નમપેડ વાળું સ્ટાન્ડર્ડ 104-કી QWERTY કીબોર્ડ"),
                LocalizedText("Notepad, WordPad, File Explorer, and Web Browser for practical testing", "अभ्यास के लिए नोटपैड, वर्डपैड, फ़ाइल एक्सप्लोरर और वेब ब्राउज़र", "પ્રેક્ટિકલ ટેસ્ટ માટે નોટપેડ, વર્ડપેડ, ફાઇલ એક્સપ્લોરર અને વેબ બ્રાઉઝર")
            ),
            introduction = LocalizedText(
                "A keyboard shortcut is a key combination that performs a predefined task or command. Instead of moving your hand to the mouse, opening menus, and clicking multiple options, pressing two or three keys executes the action in a split second. Shortcuts significantly boost productivity, save valuable time, and reduce repetitive physical strain on fingers and wrists.\n\nTo execute a shortcut, press and HOLD the modifier key first (such as Ctrl, Alt, or Win), tap the secondary key with another finger, and then release both keys together.",
                "कीबोर्ड शॉर्टकट एक या अधिक कुंजियों का संयोजन है जो किसी पूर्व-निर्धारित कार्य या कमांड को निष्पादित करता है। माउस पकड़ने, मेनू खोलने और कई बार क्लिक करने के बजाय, दो या तीन कुंजियाँ दबाने से वही कार्य पलक झपकते ही हो जाता है। शॉर्टकट उत्पादकता बढ़ाते हैं, समय बचाते हैं और कलाई के तनाव को कम करते हैं।\n\nशॉर्टकट दबाने के लिए, पहले मॉडिफायर कुंजी (जैसे Ctrl, Alt, या Win) को दबाकर रखें, दूसरी उंगली से संबंधित अक्षर या कुंजी दबाएं, और फिर दोनों को छोड़ दें।",
                "કીબોર્ડ શોર્ટકટ એ બે કે તેથી વધુ કીનું સંયોજન છે જે કોઈ ચોક્કસ કામ કે કમાન્ડ તરત જ કરી આપે છે. વારંવાર માઉસ પકડવા, મેનૂ ખોલવા અને ક્લિક કરવાને બદલે શોર્ટકટ કી દબાવવાથી સેકન્ડના ભાગમાં કામ થઈ જાય છે. તે સમય બચાવે છે અને કામ કરવાની ક્ષમતા વધારે છે.\n\nશોર્ટકટ વાપરવા માટે પહેલા મોડિફાયર કી (Ctrl, Alt કે Win) દબાવી રાખો, બીજી કી દબાવો અને પછી બંને કી સાથે છોડી દો."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText(
                        "1. Understanding Keyboard Shortcuts and Modifier Keys",
                        "1. कीबोर्ड शॉर्टकट और मॉडिफायर कुंजियों को समझना",
                        "1. કીબોર્ડ શોર્ટકટ્સ અને મોડિફાયર કીઝની સમજૂતી"
                    ),
                    content = LocalizedText(
                        "• What are Keyboard Shortcuts?: Keyboard shortcuts are keystrokes that invoke software commands directly without navigating through nested visual menus.\n" +
                        "• Why Shortcuts are Useful: Studies show shortcuts save up to 8 days per year for daily computer operators. They eliminate unnecessary mouse movement and maintain focused workflow.\n" +
                        "• How to Press Multiple Keys Together: Never press keys one after the other like typing a word! Press and HOLD the primary modifier key (e.g., Ctrl), then TAP the action key (e.g., C), and finally RELEASE both.\n" +
                        "• Meaning of Modifier Keys:\n" +
                        "   - Ctrl (Control Key): Directs basic application control commands (e.g., Copy, Paste, Save, Undo).\n" +
                        "   - Alt (Alternate Key): Operates alternative window functions, application menu bars, and task switches.\n" +
                        "   - Shift Key: Modifies keys to uppercase letters, secondary punctuation symbols, or permanent deletion.\n" +
                        "   - Win (Windows Logo Key): Directly triggers Windows operating system features (Start, Explorer, Settings, Lock).",
                        "• कीबोर्ड शॉर्टकट क्या हैं?: कीबोर्ड शॉर्टकट कुंजियों के संयोजन हैं जो दृश्य मेनू से गुजरे बिना सीधे सॉफ़्टवेयर कमांड को लागू करते हैं।\n" +
                        "• शॉर्टकट क्यों उपयोगी हैं?: शॉर्टकट हर दिन काम करने वालों का काफी समय बचाते हैं, माउस की अतिरिक्त गतिविधियों को खत्म करते हैं और ध्यान केंद्रित रखते हैं।\n" +
                        "• एक साथ कई कुंजियाँ कैसे दबाएं?: कुंजियों को एक-एक करके न दबाएं! पहले मुख्य मॉडिफायर कुंजी (उदा. Ctrl) को दबाकर रखें, फिर क्रिया कुंजी (उदा. C) को एक बार दबाएं, और फिर दोनों को छोड़ दें।\n" +
                        "• मॉडिफायर कुंजियों का अर्थ:\n" +
                        "   - Ctrl (Control): बुनियादी एप्लिकेशन कमांड (कॉपी, पेस्ट, सेव, अनडू) संचालित करता है।\n" +
                        "   - Alt (Alternate): वैकल्पिक विंडो फ़ंक्शन, मेनू बार और टास्क स्विचिंग को सक्रिय करता है।\n" +
                        "   - Shift: अक्षरों को कैपिटल करने, सिंबल टाइप करने या स्थायी विलोपन के लिए उपयोग होता है।\n" +
                        "   - Win (Windows Key): विंडोज़ ओएस स्तर की सुविधाओं (स्टार्ट, एक्सप्लोरर, लॉक) को सीधे ट्रिगर करता है।",
                        "• કીબોર્ડ શોર્ટકટ્સ શું છે?: કીબોર્ડ શોર્ટકટ્સ કીઝનું એવું સંયોજન છે જે મેનૂ ખોલ્યા વિના સીધો જ કમાન્ડ એક્ઝિક્યુટ કરે છે.\n" +
                        "• શોર્ટકટ્સ કેમ ઉપયોગી છે?: તે માઉસનો બિનજરૂરી વપરાશ ઘટાડે છે, રોજિંદો સમય બચાવે છે અને કામ કરવાની સ્પીડ વધારે છે.\n" +
                        "• એકસાથે કી કેવી રીતે દબાવવી?: ક્યારેય એક પછી એક કી ન દબાવો! પહેલા મોડિફાયર કી (જેમ કે Ctrl) દબાવી રાખો, બીજી કી (જેમ કે C) દબાવો અને પછી બંને સાથે છોડો.\n" +
                        "• મોડિફાયર કીઝનો અર્થ:\n" +
                        "   - Ctrl (Control): સોફ્ટવેર કમાન્ડ્સ (કોપી, પેસ્ટ, સેવ, અન્ડૂ) માટે વપરાય છે.\n" +
                        "   - Alt (Alternate): વિન્ડો સ્વિચિંગ અને મેનૂ બાર એક્ટિવેટ કરવા વપરાય છે.\n" +
                        "   - Shift: કેપિટલ અક્ષરો, નંબર પરના ચિહ્નો અને કાયમી ડિલીટ કરવા માટે વપરાય છે.\n" +
                        "   - Win (Windows Key): વિન્ડોઝ ઓપરેટિંગ સિસ્ટમના ફીચર્સ (સ્ટાર્ટ, ફાઇલ એક્સપ્લોરર, લોક) માટે વપરાય છે."
                    )
                ),
                PracticalExplanationSection(
                    heading = LocalizedText(
                        "2. Basic Keyboard Shortcuts (Universal Editing & File Operations)",
                        "2. बुनियादी कीबोर्ड शॉर्टकट (सार्वभौमिक संपादन और फ़ाइल संचालन)",
                        "2. બેઝિક કીબોર્ડ શોર્ટકટ્સ (યુનિવર્સલ એડિટિંગ અને ફાઇલ ઓપરેશન્સ)"
                    ),
                    content = LocalizedText(
                        "These standard shortcuts work across almost all text editors, word processors, spreadsheets, and operating system windows:\n\n" +
                        "• Ctrl + C : Copy selected text or item to clipboard\n" +
                        "• Ctrl + X : Cut selected text or item (removes from original location)\n" +
                        "• Ctrl + V : Paste copied or cut content into current location\n" +
                        "• Ctrl + Z : Undo the last action performed\n" +
                        "• Ctrl + Y : Redo the last undone action\n" +
                        "• Ctrl + A : Select all text, files, or items in the active window\n" +
                        "• Ctrl + S : Save the current open file immediately\n" +
                        "• Ctrl + P : Open the Print configuration dialog\n" +
                        "• Ctrl + F : Open Find dialog to search for text or content",
                        "ये मानक शॉर्टकट लगभग सभी टेक्स्ट एडिटर, वर्ड प्रोसेसर, स्प्रेडशीट और विंडोज़ में काम करते हैं:\n\n" +
                        "• Ctrl + C : चयनित टेक्स्ट या आइटम को क्लिपबोर्ड पर कॉपी करें\n" +
                        "• Ctrl + X : चयनित टेक्स्ट या आइटम को कट करें\n" +
                        "• Ctrl + V : कॉपी या कट की गई सामग्री को पेस्ट करें\n" +
                        "• Ctrl + Z : पिछली क्रिया को पूर्ववत (Undo) करें\n" +
                        "• Ctrl + Y : पिछली पूर्ववत क्रिया को फिर से करें (Redo)\n" +
                        "• Ctrl + A : सभी सामग्री या फ़ाइलों का चयन करें (Select All)\n" +
                        "• Ctrl + S : वर्तमान खुली फ़ाइल को तुरंत सुरक्षित (Save) करें\n" +
                        "• Ctrl + P : प्रिंट संवाद विंडो खोलें\n" +
                        "• Ctrl + F : टेक्स्ट या सामग्री खोजने के लिए Find संवाद खोलें",
                        "આ પ્રમાણભૂત શોર્ટકટ્સ તમામ સોફ્ટવેર અને વિન્ડોઝમાં એકસરખી રીતે કામ કરે છે:\n\n" +
                        "• Ctrl + C : પસંદ કરેલ લખાણ કે ફાઇલની નકલ (Copy) કરો\n" +
                        "• Ctrl + X : પસંદ કરેલ લખાણ કે ફાઇલને કટ (Cut) કરો\n" +
                        "• Ctrl + V : કોપી કે કટ કરેલ સામગ્રી ચોંટાડો (Paste)\n" +
                        "• Ctrl + Z : છેલ્લી કરેલી ક્રિયા પાછી ખેંચો (Undo)\n" +
                        "• Ctrl + Y : અનડૂ કરેલી ક્રિયા ફરીથી કરો (Redo)\n" +
                        "• Ctrl + A : બધું એકસાથે પસંદ કરો (Select All)\n" +
                        "• Ctrl + S : હાલની ફાઇલ તરત સેવ (Save) કરો\n" +
                        "• Ctrl + P : પ્રિન્ટ વિન્ડો (Print Dialog) ખોલો\n" +
                        "• Ctrl + F : લખાણ કે શબ્દ શોધવા માટે Find ખોલો"
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t7_keyboard_shortcuts.jpg",
                    imageCaption = LocalizedText("Complete 104-Key Keyboard Zones & Universal Editing Shortcuts (Ctrl+C/X/V/Z/S/P/F)", "पूर्ण 104-की कीबोर्ड ज़ोन एवं सार्वभौमिक संपादन शॉर्टकट (Ctrl+C/X/V/Z/S/P/F)", "સંપૂર્ણ 104-કી કીબોર્ડ ઝોન અને યુનિવર્સલ એડિટિંગ શોર્ટકટ્સ (Ctrl+C/X/V/Z/S/P/F)")
                ),
                PracticalExplanationSection(
                    heading = LocalizedText(
                        "3. Windows Operating System Shortcuts",
                        "3. विंडोज़ ऑपरेटिंग सिस्टम शॉर्टकट",
                        "3. વિન્ડોઝ ઓપરેટિંગ સિસ્ટમ શોર્ટકટ્સ"
                    ),
                    content = LocalizedText(
                        "These system hotkeys control Windows multitasking, window management, and built-in utilities:\n\n" +
                        "• Alt + Tab : Switch between currently open applications\n" +
                        "• Alt + F4 : Close the active application or close the active window\n" +
                        "• Ctrl + Shift + Esc : Open Windows Task Manager directly without security menu\n" +
                        "• Win + E : Open File Explorer immediately\n" +
                        "• Win + D : Show or hide the Windows desktop (minimizes all windows)\n" +
                        "• Win + L : Lock the computer immediately for security\n" +
                        "• Win + R : Open the Run command dialog\n" +
                        "• Win + Shift + S : Open the screen snipping and screenshot interface\n" +
                        "• F2 : Rename the currently selected file or folder in File Explorer",
                        "ये सिस्टम कुंजियाँ विंडोज़ मल्टीटास्किंग और सिस्टम यूटिलिटीज को नियंत्रित करती हैं:\n\n" +
                        "• Alt + Tab : खुली हुई एप्लिकेशनों के बीच स्विच करें\n" +
                        "• Alt + F4 : सक्रिय एप्लिकेशन या विंडो को तुरंत बंद करें\n" +
                        "• Ctrl + Shift + Esc : बिना सुरक्षा मेनू के सीधे टास्क मैनेजर खोलें\n" +
                        "• Win + E : तुरंत फ़ाइल एक्सप्लोरर खोलें\n" +
                        "• Win + D : डेस्कटॉप दिखाएं या छुपाएं (सभी विंडो मिनिमाइज़ करें)\n" +
                        "• Win + L : सुरक्षा के लिए कंप्यूटर को तुरंत लॉक करें\n" +
                        "• Win + R : रन (Run) संवाद बॉक्स खोलें\n" +
                        "• Win + Shift + S : स्क्रीन स्निपिंग और स्क्रीनशॉट टूल खोलें\n" +
                        "• F2 : चयनित फ़ाइल या फ़ोल्डर का नाम बदलें (Rename)",
                        "આ સિસ્ટમ કીઝ વિન્ડોઝમાં એપ્લિકેશન મેનેજમેન્ટ અને યુટિલિટીઝ માટે વપરાય છે:\n\n" +
                        "• Alt + Tab : ચાલુ પ્રોગ્રામ્સ વચ્ચે ઝડપથી સ્વિચ કરો\n" +
                        "• Alt + F4 : હાલમાં ખુલ્લી એપ્લિકેશન કે વિન્ડો બંધ કરો\n" +
                        "• Ctrl + Shift + Esc : સીધું જ ટાસ્ક મેનેજર ઓપન કરો\n" +
                        "• Win + E : ફાઇલ એક્સપ્લોરર સીધું ઓપન કરો\n" +
                        "• Win + D : ડેસ્કટોપ બતાવો અથવા છુપાવો\n" +
                        "• Win + L : કમ્પ્યુટરને તરત જ લોક (Lock) કરો\n" +
                        "• Win + R : રન (Run) કમાન્ડ ડાયલોગ ખોલો\n" +
                        "• Win + Shift + S : સ્ક્રીનશોટ અને સ્ક્રીન સ્નિપિંગ ટૂલ ખોલો\n" +
                        "• F2 : પસંદ કરેલી ફાઇલ કે ફોલ્ડરનું નામ બદલો (Rename)"
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t7_windows_os_shortcuts.jpg",
                    imageCaption = LocalizedText("Windows Operating System Power Hotkeys (Win+E, Win+D, Win+L, Alt+Tab, Task Manager)", "विंडोज़ ऑपरेटिंग सिस्टम पावर हॉटकीज़ (Win+E, Win+D, Win+L, Alt+Tab, टास्क मैनेजर)", "વિન્ડોઝ સિસ્ટમ પાવર હોટકીઝ (Win+E, Win+D, Win+L, Alt+Tab, ટાસ્ક મેનેજર)")
                ),
                PracticalExplanationSection(
                    heading = LocalizedText(
                        "4. Navigation, File Handling and Document Shortcuts",
                        "4. नेविगेशन, फ़ाइल प्रबंधन और दस्तावेज़ शॉर्टकट",
                        "4. નેવિગેશન, ફાઇલ હેન્ડલિંગ અને ડોક્યુમેન્ટ શોર્ટકટ્સ"
                    ),
                    content = LocalizedText(
                        "These specialized keys control file deletion, cursor navigation, and word jumps:\n\n" +
                        "• Delete : Move the selected item to Recycle Bin in normal File Explorer use\n" +
                        "• Shift + Delete : Delete the selected item permanently without moving it to Recycle Bin\n" +
                        "• Ctrl + Home : Move cursor to the very beginning of a document (in supported apps)\n" +
                        "• Ctrl + End : Move cursor to the very end of a document (in supported apps)\n" +
                        "• Ctrl + Left Arrow : Move cursor one whole word to the left (in text editors)\n" +
                        "• Ctrl + Right Arrow : Move cursor one whole word to the right (in text editors)\n" +
                        "• Ctrl + Up Arrow : Move cursor to the beginning of the previous paragraph (in text editors)\n" +
                        "• Ctrl + Down Arrow : Move cursor to the beginning of the next paragraph (in text editors)",
                        "ये कुंजियाँ फ़ाइल विलोपन और दस्तावेज़ में कर्सर नेविगेशन को नियंत्रित करती हैं:\n\n" +
                        "• Delete : सामान्य फ़ाइल एक्सप्लोरर में चयनित आइटम को रीसायकल बिन में भेजें\n" +
                        "• Shift + Delete : रीसायकल बिन में भेजे बिना फ़ाइल को स्थायी रूप से हटाएं\n" +
                        "• Ctrl + Home : दस्तावेज़ के बिल्कुल प्रारंभ में जाएं\n" +
                        "• Ctrl + End : दस्तावेज़ के बिल्कुल अंत में जाएं\n" +
                        "• Ctrl + Left Arrow : कर्सर को एक पूरा शब्द बाईं ओर ले जाएं\n" +
                        "• Ctrl + Right Arrow : कर्सर को एक पूरा शब्द दाईं ओर ले जाएं\n" +
                        "• Ctrl + Up Arrow : कर्सर को पिछले पैराग्राफ की शुरुआत में ले जाएं\n" +
                        "• Ctrl + Down Arrow : कर्सर को अगले पैराग्राफ की शुरुआत में ले जाएं",
                        "આ કીઝ ફાઇલ ડિલીટ કરવા અને ડોક્યુમેન્ટમાં કર્સર ઝડપથી ખસેડવા વપરાય છે:\n\n" +
                        "• Delete : પસંદ કરેલી ફાઇલને રિસાઇકલ બિનમાં મોકલો\n" +
                        "• Shift + Delete : રિસાઇકલ બિનમાં મોકલ્યા વિના કાયમી માટે ડિલીટ કરો\n" +
                        "• Ctrl + Home : ડોક્યુમેન્ટના સૌથી પહેલા પાના/શરૂઆતમાં પહોંચો\n" +
                        "• Ctrl + End : ડોક્યુમેન્ટના સૌથી છેલ્લે પહોંચો\n" +
                        "• Ctrl + Left Arrow : કર્સરને એક આખો શબ્દ ડાબી બાજુ ખસેડો\n" +
                        "• Ctrl + Right Arrow : કર્સરને એક આખો શબ્દ જમણી બાજુ ખસેડો\n" +
                        "• Ctrl + Up Arrow : કર્સરને અગાઉના ફકરા (પેરેગ્રાફ) પર લઈ જાઓ\n" +
                        "• Ctrl + Down Arrow : કર્સરને પછીના ફકરા (પેરેગ્રાફ) પર લઈ જાઓ"
                    )
                ),
                PracticalExplanationSection(
                    heading = LocalizedText(
                        "5. Important Notice: Application-Specific Zoom Shortcuts",
                        "5. महत्वपूर्ण सूचना: एप्लिकेशन-विशिष्ट ज़ूम शॉर्टकट",
                        "5. મહત્વપૂર્ણ સૂચના: એપ્લિકેશન-આધારિત ઝૂમ શોર્ટકટ્સ"
                    ),
                    content = LocalizedText(
                        "IMPORTANT CLARIFICATION ON ZOOM SHORTCUTS:\n" +
                        "• Ctrl + Plus (+) and Ctrl + Minus (-) are NOT universal Windows desktop shortcuts. They do NOT zoom the operating system desktop itself.\n" +
                        "• Where Ctrl + Plus / Ctrl + Minus DO work:\n" +
                        "   - Web Browsers (Google Chrome, Microsoft Edge, Mozilla Firefox) to zoom webpage text and images in or out.\n" +
                        "   - PDF and Document Viewers (Adobe Acrobat Reader, Edge PDF viewer).\n" +
                        "   - Image Viewers and Graphic Editors (MS Paint, Photos app).\n" +
                        "• How to zoom the entire Windows Operating System:\n" +
                        "   - Windows uses the built-in Magnifier accessibility utility.\n" +
                        "   - Win + Plus (+): Turns on Windows Magnifier and zooms in on the entire screen.\n" +
                        "   - Win + Minus (-): Zooms out in Windows Magnifier.\n" +
                        "   - Win + Esc: Exits Windows Magnifier.",
                        "ज़ूम शॉर्टकट पर महत्वपूर्ण स्पष्टीकरण:\n" +
                        "• Ctrl + Plus (+) और Ctrl + Minus (-) सार्वभौमिक विंडोज़ शॉर्टकट नहीं हैं। ये विंडोज़ डेस्कटॉप को ज़ूम नहीं करते हैं।\n" +
                        "• Ctrl + Plus / Ctrl + Minus कहाँ काम करते हैं:\n" +
                        "   - वेब ब्राउज़र (Chrome, Edge, Firefox) में वेबपेज को बड़ा या छोटा करने के लिए।\n" +
                        "   - पीडीएफ और दस्तावेज़ व्यूअर में पृष्ठ को ज़ूम करने के लिए।\n" +
                        "   - इमेज व्यूअर और एमएस पेंट में चित्रों को ज़ूम करने के लिए।\n" +
                        "• पूरे विंडोज़ ऑपरेटिंग सिस्टम को ज़ूम कैसे करें:\n" +
                        "   - विंडोज़ इसके लिए मैग्निफ़ायर (Magnifier) टूल का उपयोग करता है।\n" +
                        "   - Win + Plus (+): विंडोज़ मैग्निफ़ायर चालू करता है और स्क्रीन को ज़ूम-इन करता है।\n" +
                        "   - Win + Minus (-): स्क्रीन को ज़ूम-आउट करता है।\n" +
                        "   - Win + Esc: मैग्निफ़ायर से बाहर निकलता है।",
                        "ઝૂમ શોર્ટકટ્સ અંગે મહત્વપૂર્ણ સ્પષ્ટતા:\n" +
                        "• Ctrl + Plus (+) અને Ctrl + Minus (-) સમગ્ર વિન્ડોઝ માટે યુનિવર્સલ શોર્ટકટ્સ નથી. તે ડેસ્કટોપને ઝૂમ કરતા નથી.\n" +
                        "• Ctrl + Plus / Ctrl + Minus ક્યાં કામ કરે છે:\n" +
                        "   - વેબ બ્રાઉઝર્સ (Google Chrome, Microsoft Edge) માં વેબપેજ મોટું કે નાનું કરવા.\n" +
                        "   - પીડીએફ અને ડોક્યુમેન્ટ રીડરમાં પાનું ઝૂમ કરવા.\n" +
                        "   - ફોટો વ્યુઅર અને પેઇન્ટ પ્રોગ્રામમાં ચિત્ર મોટું કરવા.\n" +
                        "• આખી વિન્ડોઝ સ્ક્રીનને ઝૂમ કેવી રીતે કરવી:\n" +
                        "   - વિન્ડોઝમાં આ માટે Magnifier ટૂલ વપરાય છે.\n" +
                        "   - Win + Plus (+): વિન્ડોઝ મેગ્નિફાયર શરૂ કરી સ્ક્રીન ઝૂમ-ઇન કરે છે.\n" +
                        "   - Win + Minus (-): સ્ક્રીન ઝૂમ-આઉટ કરે છે.\n" +
                        "   - Win + Esc: મેગ્નિફાયર બંધ કરે છે."
                    )
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(
                    1,
                    LocalizedText("Practice Modifier Key Technique", "मॉडिफायर कुंजी तकनीक का अभ्यास", "મોડિફાયર કી વાપરવાની પદ્ધતિ"),
                    LocalizedText(
                        "Open Notepad. Type a sentence. Place your left little finger on Ctrl, press and hold it down. Tap 'C' with your left index finger, then release both keys together. Verify that the keys were pressed simultaneously, not sequentially.",
                        "नोटपैड खोलें। एक वाक्य टाइप करें। बाएं हाथ की छोटी उंगली से Ctrl दबाकर रखें, तर्जनी से 'C' दबाएं और दोनों को एक साथ छोड़ें। अभ्यास करें कि कुंजियाँ एक साथ दबी हों।",
                        "નોટપેડ ખોલી વાક્ય લખો. ડાબા હાથથી Ctrl દબાવી રાખી C દબાવો અને બંને સાથે છોડો. બંને કી એકસાથે દબાવવાની પ્રેક્ટિસ કરો."
                    )
                ),
                PracticalProcedureStep(
                    2,
                    LocalizedText("Test Basic Editing Shortcuts", "बुनियादी संपादन शॉर्टकट का परीक्षण", "બેઝિક એડિટિંગ શોર્ટકટ્સ ટેસ્ટ કરો"),
                    LocalizedText(
                        "In Notepad: Select text with Ctrl + A. Copy it with Ctrl + C. Move to a new line and paste with Ctrl + V. Cut with Ctrl + X. Press Ctrl + Z to undo the cut, then Ctrl + Y to redo it. Press Ctrl + S to save the file.",
                        "नोटपैड में: Ctrl + A से सब चुनें, Ctrl + C से कॉपी करें, Ctrl + V से पेस्ट करें। Ctrl + X से कट करें, Ctrl + Z से अनडू करें और Ctrl + S से सेव करें।",
                        "નોટપેડમાં: Ctrl + A થી બધું સિલેક્ટ કરો, Ctrl + C થી કોપી, Ctrl + V થી પેસ્ટ, Ctrl + X થી કટ, Ctrl + Z થી અનડૂ અને Ctrl + S થી સેવ કરો."
                    )
                ),
                PracticalProcedureStep(
                    3,
                    LocalizedText("Test Windows System Shortcuts", "विंडोज़ सिस्टम शॉर्टकट का परीक्षण", "વિન્ડોઝ સિસ્ટમ શોર્ટકટ્સ ટેસ્ટ કરો"),
                    LocalizedText(
                        "Press Win + E to launch File Explorer. Press Win + D to instantly minimize all windows to the desktop. Press Win + D again to restore them. Press Win + R to open Run dialog, type 'calc', and press Enter. Hold Alt and tap Tab to switch between Notepad and Calculator.",
                        "Win + E दबाकर फ़ाइल एक्सप्लोरर खोलें। Win + D से डेस्कटॉप देखें। Win + R में 'calc' लिखकर कैलकुलेटर खोलें। Alt + Tab से ऐप्स के बीच स्विच करें।",
                        "Win + E થી ફાઇલ એક્સપ્લોરર ખોલો. Win + D થી ડેસ્કટોપ જુઓ. Win + R માં calc લખી કેલ્ક્યુલેટર ખોલો. Alt + Tab વડે એપ્સ સ્વિચ કરો."
                    )
                ),
                PracticalProcedureStep(
                    4,
                    LocalizedText("Practice File and Document Navigation", "फ़ाइल और दस्तावेज़ नेविगेशन का अभ्यास", "ફાઇલ અને ડોક્યુમેન્ટ નેવિગેશન પ્રેક્ટિસ"),
                    LocalizedText(
                        "In File Explorer: Select a dummy file, press F2 to rename it. Press Delete to send to Recycle Bin. In a multi-paragraph text document: Press Ctrl + Home to jump to document top, Ctrl + End for document end, and Ctrl + Left/Right Arrow to jump word-by-word.",
                        "फ़ाइल एक्सप्लोरर में: F2 दबाकर फ़ाइल का नाम बदलें। Delete दबाकर रीसायकल बिन में भेजें। दस्तावेज़ में: Ctrl + Home से शुरुआत में जाएं और Ctrl + End से अंत में जाएं।",
                        "ફાઇલ એક્સપ્લોરરમાં: F2 થી નામ બદલો, Delete થી રિસાઇકલ બિનમાં મોકલો. ડોક્યુમેન્ટમાં: Ctrl + Home થી સૌથી ઉપર અને Ctrl + End થી સૌથી નીચે પહોંચો."
                    )
                ),
                PracticalProcedureStep(
                    5,
                    LocalizedText("Test Task Manager and Workstation Lock", "टास्क मैनेजर और वर्कस्टेशन लॉक का परीक्षण", "ટાસ્ક મેનેજર અને પીસી લોક ટેસ્ટ કરો"),
                    LocalizedText(
                        "Press Ctrl + Shift + Esc directly with one hand to open Windows Task Manager. Review running apps. Finally, press Win + L to verify that Windows securely locks the workstation.",
                        "टास्क मैनेजर तुरंत खोलने के लिए Ctrl + Shift + Esc दबाएँ। अंत में, पीसी स्क्रीन को सुरक्षित रूप से लॉक करने के लिए Win + L दबाएँ।",
                        "Ctrl + Shift + Esc દબાવી સીધું ટાસ્ક મેનેજર ખોલો. અંતે પીસી લોક કરવા માટે Win + L દબાવો."
                    )
                )
            ),
            imageAssetPath = "file:///android_asset/practical/ch3/ch3_t7_zoom_nav_shortcuts.jpg",
            imageCaption = LocalizedText("Document Navigation Keys (Ctrl+Home/End/Arrows) & App Zoom vs Windows Magnifier (Win+Plus)", "दस्तावेज़ नेविगेशन कुंजियाँ एवं ऐप ज़ूम बनाम विंडोज़ मैग्निफ़ायर (Win + Plus)", "ડોક્યુમેન્ટ નેવિગેશન કીઝ અને એપ ઝૂમ વિરુદ્ધ વિન્ડોઝ મેગ્નિફાયર (Win + Plus)"),
            observationTable = PracticalObservationTable(
                title = LocalizedText(
                    "Standard Windows and Editing Keyboard Shortcuts Reference Guide",
                    "मानक विंडोज़ और संपादन कीबोर्ड शॉर्टकट संदर्भ मार्गदर्शिका",
                    "સ્ટાન્ડર્ડ વિન્ડોઝ અને એડિટિંગ કીબોર્ડ શોર્ટકટ્સ સંદર્ભ માર્ગદર્શિકા"
                ),
                headers = listOf(
                    LocalizedText("Shortcut Keys", "शॉर्टकट कुंजियाँ", "શોર્ટકટ કીઝ"),
                    LocalizedText("Category", "श्रेणी", "કેટેગરી"),
                    LocalizedText("Function Description", "कार्य विवरण", "કાર્યનું વર્ણન")
                ),
                rows = listOf(
                    listOf(LocalizedText("Ctrl + C", "Ctrl + C", "Ctrl + C"), LocalizedText("Basic Editing", "बुनियादी संपादन", "બેઝિક એડિટિંગ"), LocalizedText("Copy selected text or item", "चयनित टेक्स्ट या आइटम कॉपी करें", "પસંદ કરેલ લખાણ કે ફાઇલની નકલ કરો")),
                    listOf(LocalizedText("Ctrl + X", "Ctrl + X", "Ctrl + X"), LocalizedText("Basic Editing", "बुनियादी संपादन", "બેઝિક એડિટિંગ"), LocalizedText("Cut selected text or item", "चयनित टेक्स्ट या आइटम कट करें", "પસંદ કરેલ લખાણ કે ફાઇલ કટ કરો")),
                    listOf(LocalizedText("Ctrl + V", "Ctrl + V", "Ctrl + V"), LocalizedText("Basic Editing", "बुनियादी संपादन", "બેઝિક એડિટિંગ"), LocalizedText("Paste copied or cut content", "कॉपी या कट की गई सामग्री पेस्ट करें", "કોપી કે કટ કરેલ સામગ્રી પેસ્ટ કરો")),
                    listOf(LocalizedText("Ctrl + Z", "Ctrl + Z", "Ctrl + Z"), LocalizedText("Basic Editing", "बुनियादी संपादन", "બેઝિક એડિટિંગ"), LocalizedText("Undo the last action", "पिछली क्रिया पूर्ववत करें", "છેલ્લી કરેલી ક્રિયા પાછી ખેંચો (Undo)")),
                    listOf(LocalizedText("Ctrl + Y", "Ctrl + Y", "Ctrl + Y"), LocalizedText("Basic Editing", "बुनियादी संपादन", "બેઝિક એડિટિંગ"), LocalizedText("Redo the last action", "पिछली क्रिया को फिर से करें", "અનડૂ કરેલી ક્રિયા ફરીથી કરો (Redo)")),
                    listOf(LocalizedText("Ctrl + A", "Ctrl + A", "Ctrl + A"), LocalizedText("Basic Editing", "बुनियादी संपादन", "બેઝિક એડિટિંગ"), LocalizedText("Select all", "सभी सामग्री का चयन करें", "બધી સામગ્રી સિલેક્ટ કરો (Select All)")),
                    listOf(LocalizedText("Ctrl + S", "Ctrl + S", "Ctrl + S"), LocalizedText("Basic Editing", "बुनियादी संपादन", "બેઝિક એડિટિંગ"), LocalizedText("Save the current file", "वर्तमान खुली फ़ाइल सुरक्षित करें", "હાલની ફાઇલ સેવ કરો (Save)")),
                    listOf(LocalizedText("Ctrl + P", "Ctrl + P", "Ctrl + P"), LocalizedText("Basic Editing", "बुनियादी संपादन", "બેઝિક એડિટિંગ"), LocalizedText("Open Print dialog", "प्रिंट संवाद बॉक्स खोलें", "પ્રિન્ટ ડાયલોગ બોક્સ ખોલો")),
                    listOf(LocalizedText("Ctrl + F", "Ctrl + F", "Ctrl + F"), LocalizedText("Basic Editing", "बुनियादी संपादन", "બેઝિક એડિટિંગ"), LocalizedText("Find text or content", "टेक्स्ट या सामग्री खोजें", "લખાણ કે શબ્દ શોધો (Find)")),
                    listOf(LocalizedText("Alt + Tab", "Alt + Tab", "Alt + Tab"), LocalizedText("Windows System", "विंडोज़ सिस्टम", "વિન્ડોઝ સિસ્ટમ"), LocalizedText("Switch between open applications", "खुली हुई एप्लिकेशनों के बीच स्विच करें", "ખુલ્લા પ્રોગ્રામ્સ વચ્ચે સ્વિચ કરો")),
                    listOf(LocalizedText("Alt + F4", "Alt + F4", "Alt + F4"), LocalizedText("Windows System", "विंडोज़ सिस्टम", "વિન્ડોઝ સિસ્ટમ"), LocalizedText("Close the active application or window", "सक्रिय एप्लिकेशन या विंडो बंद करें", "ચાલુ પ્રોગ્રામ કે વિન્ડો બંધ કરો")),
                    listOf(LocalizedText("Ctrl + Shift + Esc", "Ctrl + Shift + Esc", "Ctrl + Shift + Esc"), LocalizedText("Windows System", "विंडोज़ सिस्टम", "વિન્ડોઝ સિસ્ટમ"), LocalizedText("Open Task Manager", "सीधे टास्क मैनेजर खोलें", "સીધું ટાસ્ક મેનેજર ઓપન કરો")),
                    listOf(LocalizedText("Win + E", "Win + E", "Win + E"), LocalizedText("Windows System", "विंडोज़ सिस्टम", "વિન્ડોઝ સિસ્ટમ"), LocalizedText("Open File Explorer", "फ़ाइल एक्सप्लोरर खोलें", "ફાઇલ એક્સપ્લોરર ઓપન કરો")),
                    listOf(LocalizedText("Win + D", "Win + D", "Win + D"), LocalizedText("Windows System", "विंडोज़ सिस्टम", "વિન્ડોઝ સિસ્ટમ"), LocalizedText("Show or hide the desktop", "डेस्कटॉप दिखाएं या छुपाएं", "ડેસ્કટોપ બતાવો અથવા છુપાવો")),
                    listOf(LocalizedText("Win + L", "Win + L", "Win + L"), LocalizedText("Windows System", "विंडोज़ सिस्टम", "વિન્ડોઝ સિસ્ટમ"), LocalizedText("Lock the computer", "कंप्यूटर को तुरंत लॉक करें", "કમ્પ્યુટરને તરત લોક કરો")),
                    listOf(LocalizedText("Win + R", "Win + R", "Win + R"), LocalizedText("Windows System", "विंडोज़ सिस्टम", "વિન્ડોઝ સિસ્ટમ"), LocalizedText("Open the Run dialog", "रन कमांड संवाद बॉक्स खोलें", "રન કમાન્ડ ડાયલોગ ખોલો")),
                    listOf(LocalizedText("Win + Shift + S", "Win + Shift + S", "Win + Shift + S"), LocalizedText("Windows System", "विंडोज़ सिस्टम", "વિન્ડોઝ સિસ્ટમ"), LocalizedText("Open the screen snipping interface", "स्क्रीन स्निपिंग टूल खोलें", "સ્ક્રીનશોટ અને સ્નિપિંગ ટૂલ ખોલો")),
                    listOf(LocalizedText("F2", "F2", "F2"), LocalizedText("Windows System", "विंडोज़ सिस्टम", "વિન્ડોઝ સિસ્ટમ"), LocalizedText("Rename the selected file or folder", "चयनित फ़ाइल या फ़ोल्डर का नाम बदलें", "પસંદ કરેલ ફાઇલ કે ફોલ્ડરનું નામ બદલો")),
                    listOf(LocalizedText("Delete", "Delete", "Delete"), LocalizedText("Navigation & File", "नेविगेशन एवं फ़ाइल", "નેવિગેશન અને ફાઇલ"), LocalizedText("Move the selected item to Recycle Bin in normal File Explorer use", "फ़ाइल एक्सप्लोरर में चयनित आइटम को रीसायकल बिन में भेजें", "ફાઇલને રિસાઇકલ બિનમાં મોકલો")),
                    listOf(LocalizedText("Shift + Delete", "Shift + Delete", "Shift + Delete"), LocalizedText("Navigation & File", "नेविगेशन एवं फ़ाइल", "નેવિગેશન અને ફાઇલ"), LocalizedText("Delete the selected item without moving it to Recycle Bin", "रीसायकल बिन में भेजे बिना स्थायी रूप से हटाएं", "રિસાઇકલ બિનમાં મોકલ્યા વિના કાયમી ડિલીટ કરો")),
                    listOf(LocalizedText("Ctrl + Home", "Ctrl + Home", "Ctrl + Home"), LocalizedText("Document Navigation", "दस्तावेज़ नेविगेशन", "ડોક્યુમેન્ટ નેવિગેશન"), LocalizedText("Move to the beginning of a document (in supported applications)", "दस्तावेज़ की शुरुआत में जाएं", "ડોક્યુમેન્ટની શરૂઆતમાં પહોંચો")),
                    listOf(LocalizedText("Ctrl + End", "Ctrl + End", "Ctrl + End"), LocalizedText("Document Navigation", "दस्तावेज़ नेविगेशन", "ડોક્યુમેન્ટ નેવિગેશન"), LocalizedText("Move to the end of a document (in supported applications)", "दस्तावेज़ के अंत में जाएं", "ડોક્યુમેન્ટના છેલ્લે પહોંચો")),
                    listOf(LocalizedText("Ctrl + Left Arrow", "Ctrl + Left Arrow", "Ctrl + Left Arrow"), LocalizedText("Document Navigation", "दस्तावेज़ नेविगेशन", "ડોક્યુમેન્ટ નેવિગેશન"), LocalizedText("Move one word to the left (in supported text editors)", "कर्सर को एक शब्द बाईं ओर ले जाएं", "કર્સરને એક શબ્દ ડાબી બાજુ ખસેડો")),
                    listOf(LocalizedText("Ctrl + Right Arrow", "Ctrl + Right Arrow", "Ctrl + Right Arrow"), LocalizedText("Document Navigation", "दस्तावेज़ नेविगेशन", "ડોક્યુમેન્ટ નેવિગેશન"), LocalizedText("Move one word to the right (in supported text editors)", "कर्सर को एक शब्द दाईं ओर ले जाएं", "કર્સરને એક શબ્દ જમણી બાજુ ખસેડો")),
                    listOf(LocalizedText("Ctrl + Up Arrow", "Ctrl + Up Arrow", "Ctrl + Up Arrow"), LocalizedText("Document Navigation", "दस्तावेज़ नेविगेशन", "ડોક્યુમેન્ટ નેવિગેશન"), LocalizedText("Move to the previous paragraph (in supported text editors)", "कर्सर को पिछले पैराग्राफ पर ले जाएं", "કર્સરને અગાઉના ફકરા પર લઈ જાઓ")),
                    listOf(LocalizedText("Ctrl + Down Arrow", "Ctrl + Down Arrow", "Ctrl + Down Arrow"), LocalizedText("Document Navigation", "दस्तावेज़ नेविगेशन", "ડોક્યુમેન્ટ નેવિગેશન"), LocalizedText("Move to the next paragraph (in supported text editors)", "कर्सर को अगले पैराग्राफ पर ले जाएं", "કર્સરને પછીના ફકરા પર લઈ જાઓ"))
                )
            ),
            precautions = listOf(
                LocalizedText("Exercise caution with Shift + Delete as items are erased permanently and cannot be restored from the Recycle Bin.", "Shift + Delete के साथ अत्यधिक सावधानी बरतें क्योंकि फ़ाइलें रीसायकल बिन में जाए बिना स्थायी रूप से मिट जाती हैं।", "Shift + Delete વાપરતી વખતે સાવચેતી રાખો કારણ કે ફાઇલ રિસાઇકલ બિનમાંથી પાછી મળતી નથી."),
                LocalizedText("Always lock your computer screen with Win + L whenever stepping away from your workspace to protect confidential data.", "गोपनीय डेटा की सुरक्षा के लिए अपनी डेस्क छोड़ते समय हमेशा Win + L से स्क्रीन लॉक करें।", "કોઈપણ સમયે કમ્પ્યુટરથી દૂર જાવ ત્યારે Win + L દબાવી પીસી સ્ક્રીન લોક કરો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Press and hold the modifier key (Ctrl, Alt, or Win) first, tap the second key, and release both together.", "पहले मॉडिफायर कुंजी दबाकर रखें, दूसरी कुंजी दबाएं और दोनों को साथ छोड़ें।", "પહેલા મોડિફાયર કી દબાવી રાખો, પછી બીજી કી દબાવો અને બંને સાથે છોડો."),
                    LocalizedText("Do not press shortcut keys sequentially like typing letters in a word; shortcuts require simultaneous combination.", "कुंजियों को एक-एक करके न दबाएं; शॉर्टकट एक साथ दबाने पर ही काम करते हैं।", "કીઝને વારાફરતી અલગ અલગ ન દબાવો; શોર્ટકટ કીઝ એકસાથે દબાવવી જરૂરી છે.")
                ),
                Pair(
                    LocalizedText("Remember that Ctrl + Plus and Ctrl + Minus are application-specific (browsers/viewers), not universal Windows desktop shortcuts.", "याद रखें कि Ctrl + Plus/Minus ब्राउज़र और व्यूअर के लिए विशिष्ट हैं, सार्वभौमिक विंडोज़ शॉर्टकट नहीं।", "યાદ રાખો કે Ctrl + Plus/Minus બ્રાઉઝર્સ અને વ્યુઅર્સ માટે છે, સમગ્ર વિન્ડોઝ ડેસ્કટોપ માટે નથી."),
                    LocalizedText("Do not attempt to zoom the Windows desktop with Ctrl + Plus; use Windows Magnifier (Win + Plus / Win + Minus) instead.", "Ctrl + Plus से विंडोज़ डेस्कटॉप को ज़ूम करने का प्रयास न करें; इसके लिए Win + Plus (Magnifier) का उपयोग करें।", "Ctrl + Plus વડે વિન્ડોઝ ડેસ્કટોપ ઝૂમ કરવાનો પ્રયાસ ન કરો; તેના બદલે Win + Plus (Magnifier) વાપરો.")
                )
            ),
            result = LocalizedText(
                "Successfully identified, executed, and mastered essential Basic, Windows System, Navigation, and Document keyboard shortcuts using the complete keyboard layout.",
                "पूर्ण कीबोर्ड लेआउट का उपयोग करके बुनियादी, विंडोज़ सिस्टम, नेविगेशन और दस्तावेज़ शॉर्टकट कुंजियों का सफलतापूर्वक अभ्यास और महारत हासिल की गई।",
                "સંપૂર્ણ કીબોર્ડ લેઆઉટની મદદથી બેઝિક, વિન્ડોઝ સિસ્ટમ, નેવિગેશન અને ડોક્યુમેન્ટ શોર્ટકટ્સ સફળતાપૂર્વક શીખી લીધા."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(
                    1,
                    LocalizedText("How do you correctly press multiple keys together in a keyboard shortcut?", "कीबोर्ड शॉर्टकट में एक साथ कई कुंजियों को सही तरीके से कैसे दबाया जाता है?", "કીબોર્ડ શોર્ટકટમાં એકસાથે કીઝ દબાવવાની સાચી રીત કઈ છે?"),
                    LocalizedText("Press and hold the primary modifier key (e.g. Ctrl, Alt, or Win), tap the second key with another finger, and release both together.", "पहले मुख्य मॉडिफायर कुंजी दबाकर रखें, दूसरी कुंजी दबाएं और दोनों को एक साथ छोड़ें।", "પહેલા મોડિફાયર કી (Ctrl, Alt કે Win) દબાવી રાખો, બીજી કી દબાવો અને પછી બંને સાથે છોડો.")
                ),
                PracticalVivaQuestion(
                    2,
                    LocalizedText("What is the difference between pressing Delete and Shift + Delete in File Explorer?", "फ़ाइल एक्सप्लोरर में Delete और Shift + Delete दबाने में क्या अंतर है?", "ફાઇલ એક્સપ્લોરરમાં Delete અને Shift + Delete વચ્ચે શો તફાવત છે?"),
                    LocalizedText("Delete moves the item to the Recycle Bin (recoverable); Shift + Delete bypasses Recycle Bin and permanently erases the file.", "Delete फ़ाइल को रीसायकल बिन में भेजता है; Shift + Delete रीसायकल बिन को बायपास करके स्थायी रूप से मिटा देता है।", "Delete ફાઇલને રિસાઇકલ બિનમાં મોકલે છે; Shift + Delete ફાઇલને કાયમી માટે ડિલીટ કરે છે.")
                ),
                PracticalVivaQuestion(
                    3,
                    LocalizedText("What do the modifier keys Ctrl, Alt, Shift, and Win stand for?", "मॉडिफायर कुंजियाँ Ctrl, Alt, Shift और Win किस लिए उपयोग की जाती हैं?", "મોડિફાયર કીઝ Ctrl, Alt, Shift અને Win નો અર્થ શું થાય છે?"),
                    LocalizedText("Ctrl = Control (application commands), Alt = Alternate (menus/window tasks), Shift = Shift (case/symbols/permanent), Win = Windows Logo (operating system functions).", "Ctrl = Control (कमांड), Alt = Alternate (मेनू/टास्क), Shift = Shift (कैपिटल/सिंबल), Win = Windows Logo (ओएस फ़ंक्शन)।", "Ctrl = Control (એપ્લિકેશન કમાન્ડ્સ), Alt = Alternate (મેનૂ/વિન્ડો), Shift = Shift (કેપિટલ/સિમ્બોલ), Win = Windows Key (સિસ્ટમ ફીચર્સ).")
                ),
                PracticalVivaQuestion(
                    4,
                    LocalizedText("Are Ctrl + Plus (+) and Ctrl + Minus (-) universal Windows zoom shortcuts?", "क्या Ctrl + Plus (+) और Ctrl + Minus (-) सार्वभौमिक विंडोज़ ज़ूम शॉर्टकट हैं?", "શું Ctrl + Plus (+) અને Ctrl + Minus (-) સમગ્ર વિન્ડોઝ માટે યુનિવર્સલ ઝૂમ શોર્ટકટ્સ છે?"),
                    LocalizedText("No, they are application-specific (work in browsers, PDFs, and image viewers). Windows system screen magnification uses Win + Plus (+) and Win + Minus (-) via Magnifier.", "नहीं, वे ब्राउज़र और व्यूअर के लिए विशिष्ट हैं। संपूर्ण विंडोज़ स्क्रीन ज़ूम के लिए Win + Plus/Minus (मैग्निफ़ायर) का उपयोग होता है।", "ના, તે માત્ર વેબ બ્રાઉઝર્સ અને વ્યુઅર્સ માટે છે. સમગ્ર વિન્ડોઝ સ્ક્રીન ઝૂમ કરવા માટે Win + Plus/Minus (મેગ્નિફાયર) વપરાય છે.")
                ),
                PracticalVivaQuestion(
                    5,
                    LocalizedText("Which keyboard shortcut directly opens Task Manager without passing through the Windows Security screen?", "कौन सा शॉर्टकट विंडोज़ सुरक्षा स्क्रीन से गुजरे बिना सीधे टास्क मैनेजर खोलता है?", "સિક્યોરિટી સ્ક્રીન વગર સીધું ટાસ્ક મેનેજર ખોલવાનો શોર્ટકટ કયો છે?"),
                    LocalizedText("Ctrl + Shift + Esc directly opens Task Manager instantly.", "Ctrl + Shift + Esc सीधे तुरंत टास्क मैनेजर खोलता है।", "Ctrl + Shift + Esc સીધું ટાસ્ક મેનેજર ઓપન કરે છે.")
                )
            ),
            importantPoints = listOf(
                LocalizedText("F2 is the quickest way to rename any highlighted file or folder in File Explorer without right-clicking.", "फ़ाइल एक्सप्लोरर में बिना राइट-क्लिक किए फ़ाइल का नाम बदलने का सबसे तेज़ तरीका F2 है।", "ફાઇલ એક્સપ્લોરરમાં રાઇટ-ક્લિક કર્યા વિના ફાઇલનું નામ બદલવા માટે F2 સૌથી ઝડપી રીત છે."),
                LocalizedText("Win + Shift + S opens the Snipping Tool overlay to capture rect, freeform, window, or fullscreen snips.", "Win + Shift + S स्क्रीनशॉट और स्निपिंग टूल ओवरले खोलता है।", "Win + Shift + S સ્નિપિંગ ટૂલ ખોલે છે જેનાથી સ્ક્રીનશોટ લઈ શકાય છે."),
                LocalizedText("Win + D instantly toggles minimizing and restoring all open windows on the desktop.", "Win + D डेस्कटॉप पर खुली सभी खिड़कियों को तुरंत मिनिमाइज़ और रीस्टोर करता है।", "Win + D ડેસ્કટોપ પરની તમામ વિન્ડોઝને એકસાથે મિનિમાઇઝ અથવા રિસ્ટોર કરે છે.")
            )
        ),

        // Topic 8: Print and scan document using different commands
        PracticalTopic(
            id = 8,
            topicNumber = "3.8",
            title = LocalizedText(
                "Print and scan document using different commands",
                "विभिन्न कमांड द्वारा दस्तावेज़ प्रिंट और स्कैन करना",
                "વિવિધ કમાન્ડ્સ દ્વારા દસ્તાવેજ પ્રિન્ટ અને સ્કેન કરવું"
            ),
            shortDescription = LocalizedText(
                "Configure default printer, print document via Ctrl+P, manage print queue, and scan using Windows Fax and Scan.",
                "डिफ़ॉल्ट प्रिंटर कॉन्फ़िगर करें, Ctrl+P से प्रिंट करें, प्रिंट कतार प्रबंधित करें और स्कैन करें।",
                "ડિફોલ્ટ પ્રિન્ટર સેટ કરો, Ctrl+P થી પ્રિન્ટ આપો, પ્રિન્ટ કતાર તપાસો અને સ્કેન કરો."
            ),
            aim = LocalizedText(
                "To connect and select printers, set print options (orientation, paper size, duplex, page ranges), manage print queues, and digitize documents using Windows Fax and Scan.",
                "प्रिंटर कनेक्ट करना, प्रिंट विकल्प सेट करना (ओरिएंटेशन, पेपर साइज़, डुप्लेक्स, पेज रेंज), प्रिंट कतार प्रबंधित करना और दस्तावेज़ स्कैन करना।",
                "પ્રિન્ટર કનેક્ટ કરવું, પ્રિન્ટ વિકલ્પો સેટ કરવા (પેજ સાઇઝ, ઓરિએન્ટેશન), પ્રિન્ટ કતાર સંભાળવી અને સ્કેનિંગ શીખવું."
            ),
            learningObjectives = listOf(
                LocalizedText("Select and set default printer in Settings > Bluetooth & devices > Printers & scanners.", "सेटिंग्स में डिफ़ॉल्ट प्रिंटर सेट करें।", "પ્રિન્ટર્સ સેટિંગ્સમાંથી ડિફોલ્ટ પ્રિન્ટર પસંદ કરો."),
                LocalizedText("Use universal Print dialog (Ctrl + P) to configure Portrait/Landscape and A4 paper size.", "Ctrl + P द्वारा पोर्ट्रेट/लैंडस्केप और A4 पेपर साइज़ कॉन्फ़िगर करें।", "Ctrl + P વડે પોર્ટ્રેટ/લેન્ડસ્કેપ અને A4 પેપર સાઇઝ સેટ કરો."),
                LocalizedText("Open Windows Fax and Scan (or Windows Scan App) to acquire 300 DPI color scans.", "300 DPI रंगीन स्कैन प्राप्त करने के लिए विंडोज़ स्कैन ऐप का उपयोग करें।", "300 DPI રંગીન સ્કેન કરવા માટે સ્કેનિંગ ટૂલ વાપરો.")
            ),
            requirements = listOf(
                LocalizedText("Multifunction Printer / Scanner connected via USB or Wi-Fi network", "USB या वाई-फाई से जुड़ा मल्टीफ़ंक्शन प्रिंटर/स्कैनर", "USB અથવા વાઇ-ફાઇ વાળું મલ્ટીફંક્શન પ્રિન્ટર/સ્કેનર"),
                LocalizedText("A4 paper sheets and sample printed document for scanning", "A4 पेपर शीट और स्कैनिंग के लिए नमूना दस्तावेज़", "A4 પેપર અને સ્કેન કરવા માટે દસ્તાવેજ")
            ),
            introduction = LocalizedText(
                "Printing produces hard copies of electronic files, while scanning converts physical paper documents into digital images or PDFs. Managing the Windows Print Spooler and print queue is an essential lab skill.",
                "प्रिंटिंग इलेक्ट्रॉनिक फ़ाइलों की हार्ड कॉपी बनाती है, जबकि स्कैनिंग कागजी दस्तावेज़ों को डिजिटल इमेज या पीडीएफ में बदलती है।",
                "પ્રિન્ટિંગ ફાઇલોની હાર્ડ કોપી આપે છે જ્યારે સ્કેનિંગ કાગળના દસ્તાવેજને ડિજિટલ ફાઇલમાં ફેરવે છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Print & Scan Parameters", "प्रिंट और स्कैन पैरामीटर", "પ્રિન્ટ અને સ્કેન પેરામીટર્સ"),
                    content = LocalizedText(
                        "• Page Orientation: Portrait (vertical, default for letters) vs Landscape (horizontal, ideal for wide spreadsheets).\n• Duplex Printing: Printing on both sides of a sheet automatically or manually.\n• Print Queue: List of pending print jobs spooled in memory; jobs can be paused or cancelled.\n• Scan DPI (Dots Per Inch): 150 DPI for text previews, 300 DPI standard for archival quality, 600+ DPI for high-detail photos.",
                        "• पेज ओरिएंटेशन: पोर्ट्रेट (लंबवत) बनाम लैंडस्केप (क्षैतिज)।\n• डुप्लेक्स प्रिंटिंग: दोनों तरफ प्रिंट करना।\n• प्रिंट कतार: स्पूल किए गए लंबित कार्यों की सूची।\n• स्कैन डीपीआई: सामान्य पाठ के लिए 150 DPI, मानक गुणवत्ता के लिए 300 DPI।",
                        "• પેજ ઓરિએન્ટેશન: પોર્ટ્રેટ (ઊભું) અને લેન્ડસ્કેપ (આડું).\n• ડુપ્લેક્સ: કાગળની બંને બાજુ પ્રિન્ટ કરવું.\n• પ્રિન્ટ કતાર: પેન્ડિંગ પ્રિન્ટ જોબ્સની યાદી.\n• સ્કેન DPI: સ્કેનિંગ રિઝોલ્યુશન (300 DPI સ્ટાન્ડર્ડ)."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t8_print_scan_workflow.jpg",
                    imageCaption = LocalizedText("Windows Print Dialog (Ctrl + P): Printer Selection, A4 Size, Duplex & Print Queue", "विंडोज़ प्रिंट संवाद (Ctrl + P): प्रिंटर चयन, A4 आकार, डुप्लेक्स एवं प्रिंट कतार", "વિન્ડોઝ પ્રિન્ટ ડાયલોગ (Ctrl + P): પ્રિન્ટર પસંદગી, A4 સાઇઝ, ડુપ્લેક્સ અને પ્રિન્ટ કતાર")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Prepare Document", "दस्तावेज़ तैयार करें", "દસ્તાવેજ તૈયાર કરો"), LocalizedText("Open Wordpad or a sample PDF file. Ensure formatting and margins look correct.", "वर्डपैड या नमूना पीडीएफ खोलें। फ़ॉर्मेटिंग और मार्जिन सही करें।", "નોટપેડ અથવા પીડીએફ ફાઇલ ખોલી ફોર્મેટિંગ ચકાસો.")),
                PracticalProcedureStep(2, LocalizedText("Trigger Print Dialog", "प्रिंट संवाद ट्रिगर करें", "પ્રિન્ટ ડાયલોગ ખોલો"), LocalizedText("Press Ctrl + P. Choose printer, select Paper size 'A4', orientation 'Portrait', and click Print.", "Ctrl + P दबाएँ। प्रिंटर चुनें, 'A4' साइज़, 'Portrait' ओरिएंटेशन चुनें और प्रिंट पर क्लिक करें।", "Ctrl + P દબાવી પ્રિન્ટર, A4 પેપર સાઇઝ અને પોર્ટ્રેટ પસંદ કરી પ્રિન્ટ આપો.")),
                PracticalProcedureStep(3, LocalizedText("Inspect Print Queue", "प्रिंट कतार का निरीक्षण करें", "પ્રિન્ટ કતાર તપાસો"), LocalizedText("Double click the printer icon in the Taskbar system tray to observe job status or cancel stuck jobs.", "कार्य स्थिति देखने या रद्द करने के लिए टास्कबार में प्रिंटर आइकन पर डबल क्लिक करें।", "ટાસ્કબારમાં પ્રિન્ટર આઇકોન પર ક્લિક કરી પ્રિન્ટ જોબ સ્ટેટસ જુઓ.")),
                PracticalProcedureStep(4, LocalizedText("Perform Scanning", "स्कैनिंग निष्पादित करें", "સ્કેનિંગ કરો"), LocalizedText("Place document face-down on flatbed glass. Open 'Windows Fax and Scan' (or Windows Scan) > New Scan > choose 300 DPI > click Scan.", "दस्तावेज़ को स्कैनर ग्लास पर रखें। 'Windows Fax and Scan' खोलें > New Scan > 300 DPI चुनें > Scan पर क्लिक करें।", "દસ્તાવેજને સ્કેનર ગ્લાસ પર મૂકી Windows Scan માંથી 300 DPI પર સ્કેન કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch3/ch3_t8_scan_document.jpg",
            imageCaption = LocalizedText("Windows Scan Utility: Flatbed Source, 300 DPI Resolution & PDF/JPG Export", "विंडोज़ स्कैन उपयोगिता: फ्लैटबेड स्रोत, 300 DPI रिज़ॉल्यूशन एवं PDF/JPG निर्यात", "વિન્ડોઝ સ્કેન યુટિલિટી: ફ્લેટબેડ સોર્સ, 300 DPI રિઝોલ્યુશન અને PDF/JPG સેવ"),
            precautions = listOf(
                LocalizedText("Remove paper clips and staples before placing sheets in an automatic document feeder (ADF) or on glass.", "स्कैनर ग्लास पर रखने से पहले स्टेपलर पिन और पेपर क्लिप अवश्य हटा लें।", "સ્કેનર ગ્લાસ પર મૂકતા પહેલા સ્ટેપલર પિન કે ક્લિપ દૂર કરો જેથી ગ્લાસ સ્ક્રેચ ન થાય."),
                LocalizedText("Never pull jammed paper forcibly against the roller gears; pull gently in paper-feed direction.", "फंसे हुए कागज को कभी जबरदस्ती न खींचें; रोलर की दिशा में धीरे से निकालें।", "જામ થયેલા કાગળને બળજબરીથી ખેંચશો નહીં; યોગ્ય દિશામાં ધીમેથી બહાર કાઢો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Always preview documents before printing to save paper and toner.", "कागज और टोनर बचाने के लिए प्रिंट करने से पहले हमेशा पूर्वावलोकन (Preview) देखें।", "કાગળ અને શાહી બચાવવા હંમેશા પ્રિન્ટ પ્રિવ્યુ તપાસો."),
                    LocalizedText("Do not use damp or wrinkled paper in laser printers.", "लेजर प्रिंटर में कभी भी नमीयुक्त या मुड़े हुए कागज का उपयोग न करें।", "લેસર પ્રિન્ટરમાં ભેજવાળા કે વળેલા કાગળ ન વાપરો.")
                )
            ),
            result = LocalizedText(
                "Successfully configured print properties, sent print jobs, managed print queue, and scanned documents to PDF/image files.",
                "प्रिंट गुणों को सफलतापूर्वक कॉन्फ़िगर किया गया, प्रिंट कार्य भेजे गए और दस्तावेज़ स्कैन किए गए।",
                "પ્રિન્ટ પ્રોપર્ટીઝ સેટ કરી પ્રિન્ટ કાઢી અને દસ્તાવેજ સફળતાપૂર્વક સ્કેન કર્યો."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the universal keyboard shortcut to print?", "प्रिंट करने का सार्वभौमिक शॉर्टकट क्या है?", "પ્રિન્ટ કરવાનો શોર્ટકટ કયો છે?"), LocalizedText("Ctrl + P opens the print dialog in almost all Windows software.", "Ctrl + P लगभग सभी विंडोज़ सॉफ़्टवेयर में प्रिंट संवाद खोलता है।", "Ctrl + P લગભગ દરેક સોફ્ટવેરમાં પ્રિન્ટ ડાયલોગ ખોલે છે.")),
                PracticalVivaQuestion(2, LocalizedText("What is the Windows service that manages print jobs?", "प्रिंट कार्यों का प्रबंधन करने वाली विंडोज़ सेवा कौन सी है?", "પ્રિન્ટ જોબ્સ સંભાળતી વિન્ડોઝ સર્વિસ કઈ છે?"), LocalizedText("Print Spooler (spoolsv.exe) manages the spooling and queue of all print jobs.", "प्रिंट स्पूलर सभी प्रिंट कार्यों की कतार का प्रबंधन करता है।", "પ્રિન્ટ સ્પૂલર (Print Spooler) તમામ પ્રિન્ટ જોબ્સનું સંચાલન કરે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("Microsoft Print to PDF allows any application to save output as an electronic PDF document.", "Microsoft Print to PDF किसी भी एप्लिकेशन को पीडीएफ के रूप में सहेजने की अनुमति देता है।", "Microsoft Print to PDF વડે કોઈપણ ફાઇલને સીધી પીડીએફ તરીકે સેવ કરી શકાય છે."),
                LocalizedText("Higher DPI increases scan file size dramatically; 300 DPI is the sweet spot for office documents.", "उच्च डीपीआई फ़ाइल का आकार बहुत बढ़ा देता है; कार्यालय दस्तावेजों के लिए 300 डीपीआई सर्वोत्तम है।", "300 DPI ઓફિસ દસ્તાવેજો માટે સૌથી ઉત્તમ રિઝોલ્યુશન છે.")
            )
        ),

        // Topic 9: Perform screen capturing and Recording
        PracticalTopic(
            id = 9,
            topicNumber = "3.9",
            title = LocalizedText(
                "Perform screen capturing and Recording",
                "स्क्रीन कैप्चरिंग और रिकॉर्डिंग करना",
                "સ્ક્રીન કેપ્ચરિંગ અને રેકોર્ડિંગ કરવું"
            ),
            shortDescription = LocalizedText(
                "Use Snipping Tool (Win + Shift + S), Print Screen, Xbox Game Bar (Win + G), and annotate captures.",
                "स्निपिंग टूल (Win + Shift + S), प्रिंट स्क्रीन, एक्सबॉक्स गेम बार (Win + G) और स्क्रीन रिकॉर्डिंग का उपयोग करें।",
                "સ્નિપિંગ ટૂલ (Win + Shift + S), પ્રિન્ટ સ્ક્રીન અને ગેમ બાર (Win + G) વડે સ્ક્રીનશોટ અને વિડિયો રેકોર્ડિંગ કરો."
            ),
            aim = LocalizedText(
                "To capture partial, window, and full-screen screenshots using Snipping Tool, annotate captures with highlighters, and record screen activity with audio.",
                "स्निपिंग टूल का उपयोग करके आंशिक, विंडो और पूर्ण-स्क्रीन स्क्रीनशॉट लेना, कैप्चर पर टिप्पणी करना और ऑडियो के साथ स्क्रीन गतिविधि रिकॉर्ड करना।",
                "સ્નિપિંગ ટૂલ વડે ફુલ સ્ક્રીન અથવા પસંદ કરેલ ભાગનો સ્ક્રીનશોટ લેવો, લખાણ ઉમેરવું અને વિડિયો રેકોર્ડ કરવો."
            ),
            learningObjectives = listOf(
                LocalizedText("Capture custom rectangular and freeform snips using Win + Shift + S.", "Win + Shift + S द्वारा कस्टम आयताकार और फ्रीफ़ॉर्म स्निप कैप्चर करें।", "Win + Shift + S દ્વારા સ્ક્રીનનો ચોક્કસ ભાગ કેપ્ચર કરો."),
                LocalizedText("Annotate captures in Snipping Tool with pen, highlighter, and crop tools.", "पेन, हाइलाइटर और क्रॉप टूल से स्निपिंग टूल में कैप्चर पर एनोटेशन करें।", "સ્નિપિંગ ટૂલમાં પેન અને હાઇલાઇટર વડે અગત્યના મુદ્દા માર્ક કરો."),
                LocalizedText("Record on-screen actions using Windows Snipping Tool Video mode or Xbox Game Bar (Win + Alt + R).", "स्निपिंग टूल वीडियो मोड या Xbox गेम बार (Win + Alt + R) से स्क्रीन रिकॉर्ड करें।", "Xbox Game Bar (Win + Alt + R) અથવા સ્નિપિંગ ટૂલથી સ્ક્રીન વિડિયો રેકોર્ડ કરો.")
            ),
            requirements = listOf(
                LocalizedText("PC running Windows 10/11", "विंडोज़ 10/11 युक्त पीसी", "વિન્ડોઝ 10/11 વાળું પીસી")
            ),
            introduction = LocalizedText(
                "Screen capture and video recording are vital tools for IT documentation, bug reporting, step-by-step tutorial creation, and technical support communication. Windows provides modern native tools without requiring third-party software.",
                "स्क्रीन कैप्चर और वीडियो रिकॉर्डिंग आईटी प्रलेखन, बग रिपोर्टिंग और ट्यूटोरियल निर्माण के लिए महत्वपूर्ण उपकरण हैं। विंडोज़ बिना किसी तीसरे पक्ष के सॉफ़्टवेयर के आधुनिक इन-बिल्ट उपकरण प्रदान करता है।",
                "સ્ક્રીનશોટ અને વિડિયો રેકોર્ડિંગ આઇટી સપોર્ટ, પ્રોજેક્ટ ડોક્યુમેન્ટેશન અને ટ્યુટોરિયલ્સ બનાવવા માટે ખૂબ ઉપયોગી છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Windows Screen Capture Tools", "विंडोज़ स्क्रीन कैप्चर उपकरण", "વિન્ડોઝ સ્ક્રીન કેપ્ચર ટૂલ્સ"),
                    content = LocalizedText(
                        "1. Win + Shift + S (Snipping Tool Overlay): Freeze screen to choose: Rectangular, Freeform, Window, or Full Screen snip. Saves instantly to clipboard.\n2. PrtScn (Print Screen Key): Copies full display to clipboard. Win + PrtScn saves instantly to Pictures\\Screenshots.\n3. Snipping Tool Video Recording: Click camera switch in Snipping Tool, drag area, and record MP4 video with microphone narration.\n4. Xbox Game Bar (Win + G / Win + Alt + R): Hardware-accelerated recording of active app windows.",
                        "1. Win + Shift + S: स्क्रीन फ्रीज करके आयताकार, फ्रीफ़ॉर्म, विंडो या पूर्ण स्क्रीन स्निप लें।\n2. Win + PrtScn: स्क्रीनशॉट सीधे Pictures\\Screenshots में सेव करता है।\n3. स्निपिंग टूल वीडियो रिकॉर्डिंग: कैमरा स्विच दबाएँ, क्षेत्र चुनें और MP4 रिकॉर्ड करें।\n4. Xbox गेम बार (Win + G): सक्रिय विंडो की स्क्रीन रिकॉर्डिंग।",
                        "1. Win + Shift + S: સ્ક્રીનશોટ લેવા માટેનું સૌથી શ્રેષ્ઠ શોર્ટકટ.\n2. Win + PrtScn: સીધો સ્ક્રીનશોટ Pictures\\Screenshots માં સેવ થાય છે.\n3. સ્નિપિંગ ટૂલ રેકોર્ડિંગ: સ્ક્રીનનો વિડિયો રેકોર્ડ કરી શકાય છે.\n4. Xbox Game Bar (Win + G): વિન્ડો રેકોર્ડિંગ માટે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch3/ch3_t9_screen_capture_recording.jpg",
                    imageCaption = LocalizedText("Windows Snipping Tool (Win + Shift + S): Rectangular, Window & Full-Screen Snip Overlay", "विंडोज़ स्निपिंग टूल (Win + Shift + S): आयताकार, विंडो एवं पूर्ण-स्क्रीन स्निप", "વિન્ડોઝ સ્નિપિંગ ટૂલ (Win + Shift + S): ચોરસ, વિન્ડો અને ફુલ-સ્ક્રીન સ્ક્રીનશોટ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Trigger Snipping Tool", "स्निपिंग टूल ट्रिगर करें", "સ્નિપિંગ ટૂલ ખોલો"), LocalizedText("Press Win + Shift + S. Notice screen dimming with top toolbar.", "Win + Shift + S दबाएँ। स्क्रीन धीमी होगी और शीर्ष टूलबार दिखाई देगा।", "Win + Shift + S દબાવો જેથી ઉપર ટૂલબાર દેખાશે.")),
                PracticalProcedureStep(2, LocalizedText("Capture Rectangular Area", "आयताकार क्षेत्र कैप्चर करें", "ચોરસ ભાગ સિલેક્ટ કરો"), LocalizedText("Click and drag around a dialog box or icon. Release mouse button to capture to clipboard.", "संवाद बॉक्स या आइकन के चारों ओर खींचें। क्लिपबोर्ड पर कैप्चर करने के लिए माउस बटन छोड़ें।", "માઉસ વડે ચોરસ ભાગ ખેંચીને સ્ક્રીનશોટ લો.")),
                PracticalProcedureStep(3, LocalizedText("Annotate and Save", "एनोटेट करें और सहेजें", "માર્ક કરી સેવ કરો"), LocalizedText("Click the desktop notification to open Snipping Tool. Use yellow highlighter to mark key areas, then click Save (Ctrl + S).", "स्निपिंग टूल में खोलने के लिए नोटिफिकेशन पर क्लिक करें। हाइलाइटर का उपयोग करें और सहेजें।", "નોટિફિકેશન પર ક્લિક કરી હાઇલાઇટરથી માર્ક કરો અને Ctrl + S વડે સેવ કરો.")),
                PracticalProcedureStep(4, LocalizedText("Record Screen Video", "स्क्रीन वीडियो रिकॉर्ड करें", "સ્ક્રીન વિડિયો રેકોર્ડ કરો"), LocalizedText("In Snipping Tool, switch toggle to Video camera icon > Click 'New' > Drag recording bounds > Click 'Start' > Perform actions > Click Stop to export MP4.", "स्निपिंग टूल में वीडियो आइकन चुनें > 'New' > क्षेत्र चुनें > 'Start' दबाएँ > क्रियाएँ करें > 'Stop' दबाकर MP4 सेव करें।", "વિડિયો આઇકોન પસંદ કરી ભાગ સિલેક્ટ કરો અને Start દબાવી વિડિયો રેકોર્ડ કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch3/ch3_t9_screen_recording.jpg",
            imageCaption = LocalizedText("Snipping Tool Video Recorder & Xbox Game Bar (Win + Alt + R) MP4 Recording", "स्निपिंग टूल वीडियो रिकॉर्डर एवं एक्सबॉक्स गेम बार (Win + Alt + R) MP4 रिकॉर्डिंग", "સ્નિપિંગ ટૂલ વિડિયો રેકોર્ડર અને Xbox Game Bar (Win + Alt + R) MP4 રેકોર્ડિંગ"),
            precautions = listOf(
                LocalizedText("Ensure no sensitive personal passwords, private messages, or banking details are visible on screen before recording.", "स्क्रीन रिकॉर्ड करने से पहले सुनिश्चित करें कि कोई संवेदनशील पासवर्ड या बैंकिंग विवरण दिखाई न दे।", "સ્ક્રીનશોટ લેતા પહેલા કોઈ અંગત પાસવર્ડ કે સંવેદનશીલ વિગતો ખુલ્લી નથી તેની ખાતરી કરો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Use Win + Shift + S for quick, clean partial screen grabs.", "त्वरित और साफ स्क्रीनशॉट के लिए Win + Shift + S का उपयोग करें।", "ચોક્કસ સ્ક્રીનશોટ માટે Win + Shift + S નો ઉપયોગ કરો."),
                    LocalizedText("Do not capture massive full-screen images when only a tiny dialog needs to be shown.", "जब केवल एक छोटे संवाद को दिखाना हो तो बड़ी पूर्ण-स्क्रीन छवि कैप्चर न करें।", "નાના એરર મેસેજ માટે આખી સ્ક્રીનનો સ્ક્રીનશોટ લેવાનું ટાળો.")
                )
            ),
            result = LocalizedText(
                "Successfully practiced modern screen capture with Snipping Tool, applied highlighting annotations, and recorded screen video activities.",
                "स्निपिंग टूल से स्क्रीन कैप्चर, एनोटेशन और स्क्रीन वीडियो रिकॉर्डिंग का सफलतापूर्वक अभ्यास किया गया।",
                "સ્નિપિંગ ટૂલ વડે સ્ક્રીનશોટ, હાઇલાઇટિંગ અને સ્ક્રીન વિડિયો રેકોર્ડિંગ સફળતાપૂર્વક પૂર્ણ કર્યું."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the keyboard shortcut for Snipping Tool overlay?", "स्निपिंग टूल ओवरले का कीबोर्ड शॉर्टकट क्या है?", "સ્નિપિંગ ટૂલ ખોલવાનો શોર્ટકટ કયો છે?"), LocalizedText("Win + Shift + S opens the Snipping Tool overlay immediately.", "Win + Shift + S स्निपिंग टूल ओवरले तुरंत खोलता है।", "Win + Shift + S તરત સ્નિપિંગ ટૂલ ખોલે છે.")),
                PracticalVivaQuestion(2, LocalizedText("Where does Windows automatically save Win + PrtScn captures?", "विंडोज़ स्वचालित रूप से Win + PrtScn कैप्चर कहाँ सहेजता है?", "Win + PrtScn સ્ક્રીનશોટ ક્યાં સેવ થાય છે?"), LocalizedText("In the user's Pictures\\Screenshots folder.", "उपयोगकर्ता के Pictures\\Screenshots फ़ोल्डर में।", "Pictures\\Screenshots ફોલ્ડરમાં આપમેળે સેવ થાય છે."))
            ),
            importantPoints = listOf(
                LocalizedText("Snipping Tool supports optical character recognition (Text Actions) to copy text directly from screenshots.", "स्निपिंग टूल स्क्रीनशॉट से सीधे टेक्स्ट कॉपी करने के लिए टेक्स्ट एक्शन का समर्थन करता है।", "સ્નિપિંગ ટૂલમાંથી સીધો ટેક્સ્ટ પણ કોપી કરી શકાય છે."),
                LocalizedText("Win + G opens the Xbox Game Bar overlay with CPU/GPU performance monitors and instant video recording.", "Win + G प्रदर्शन मॉनिटर और वीडियो रिकॉर्डिंग के साथ Xbox गेम बार खोलता है।", "Win + G વડે ગેમ બાર અને પર્ફોર્મન્સ મોનિટર ખુલે છે.")
            )
        )
    )

    fun getTopicById(id: Int): PracticalTopic? = getTopics().find { it.id == id }
}
