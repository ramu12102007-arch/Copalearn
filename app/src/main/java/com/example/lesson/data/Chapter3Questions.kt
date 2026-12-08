package com.example.lesson.data

import com.example.lesson.model.LocalizedText
import com.example.lesson.model.Question

object Chapter3Questions {

    val allQuestions: List<Question> by lazy {
        listOf(
            // Topic 1: Introduction to Windows Operating System (q1..q3)
            Question(
                id = "c3_q1",
                chapterId = 3,
                topicNumber = 1,
                questionNumber = 1,
                questionText = LocalizedText(
                    en = "Which corporation developed the Windows Operating System family?",
                    hi = "विंडोज ऑपरेटिंग सिस्टम परिवार का विकास किस कंपनी ने किया है?",
                    gu = "વિન્ડોઝ ઓપરેટિંગ સિસ્ટમ કઈ કંપની દ્વારા વિકસાવવામાં આવી છે?"
                ),
                options = listOf(
                    LocalizedText("Apple Inc.", "एप्पल (Apple Inc.)", "એપલ (Apple Inc.)"),
                    LocalizedText("Microsoft Corporation", "माइक्रोसॉफ्ट कॉर्पोरेशन", "માઈક્રોસોફ્ટ કોર્પોરેશન"),
                    LocalizedText("IBM Corporation", "आईबीएम (IBM)", "IBM"),
                    LocalizedText("Google LLC", "गूगल (Google)", "ગુગલ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Microsoft Corporation, co-founded by Bill Gates and Paul Allen, developed Microsoft Windows.",
                    hi = "माइक्रोसॉफ्ट कॉर्पोरेशन (संस्थापक बिल गेट्स और पॉल एलन) ने विंडोज ऑपरेटिंग सिस्टम का विकास किया।",
                    gu = "માઈક્રોસોફ્ટ કોર્પોરેશન દ્વારા માઈક્રોસોફ્ટ વિન્ડોઝનું નિર્માણ કરવામાં આવ્યું હતું."
                )
            ),
            Question(
                id = "c3_q2",
                chapterId = 3,
                topicNumber = 1,
                questionNumber = 2,
                questionText = LocalizedText(
                    en = "What type of user interface does Microsoft Windows provide?",
                    hi = "माइक्रोसॉफ्ट विंडोज किस प्रकार का यूजर इंटरफेस प्रदान करता है?",
                    gu = "માઈક્રોસોફ્ટ વિન્ડોઝ કયા પ્રકારનું યુઝર ઇન્ટરફેસ પૂરું પાડે છે?"
                ),
                options = listOf(
                    LocalizedText("Command Line Interface (CLI)", "कमांड लाइन इंटरफेस (CLI)", "કમાન્ડ લાઇન ઇન્ટરફેસ (CLI)"),
                    LocalizedText("Graphical User Interface (GUI)", "ग्राफिकल यूजर इंटरफेस (GUI)", "ગ્રાફિકલ યુઝર ઇન્ટરફેસ (GUI)"),
                    LocalizedText("Character User Interface (CUI)", "कैरेक्टर यूजर इंटरफेस (CUI)", "કેરેક્ટર યુઝર ઇન્ટરફેસ (CUI)"),
                    LocalizedText("Text Mode Only", "केवल टेक्स्ट मोड", "માત્ર ટેક્સ્ટ મોડ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Windows is a Graphical User Interface (GUI) operating system utilizing icons, windows, menus, and pointers.",
                    hi = "विंडोज एक ग्राफिकल यूजर इंटरफेस (GUI) ऑपरेटिंग सिस्टम है जो आइकन, मेन्यू और माउस पॉइंटर का उपयोग करता है।",
                    gu = "વિન્ડોઝ એ GUI ઓપરેટિંગ સિસ્ટમ છે જે આઇકન, મેનૂ અને માઉસ પોઇન્ટરનો ઉપયોગ કરે છે."
                )
            ),
            Question(
                id = "c3_q3",
                chapterId = 3,
                topicNumber = 1,
                questionNumber = 3,
                questionText = LocalizedText(
                    en = "Which of the following describes the WIMP interface model used by Windows?",
                    hi = "विंडोज द्वारा प्रयुक्त WIMP इंटरफेस मॉडल का पूरा नाम क्या है?",
                    gu = "વિન્ડોઝ દ્વારા વપરાતા WIMP મોડેલનું પૂરું નામ શું છે?"
                ),
                options = listOf(
                    LocalizedText("Windows, Icons, Menus, Pointer", "Windows, Icons, Menus, Pointer", "Windows, Icons, Menus, Pointer"),
                    LocalizedText("Web, Internet, Modem, Protocol", "Web, Internet, Modem, Protocol", "Web, Internet, Modem, Protocol"),
                    LocalizedText("Wireless, Input, Memory, Processor", "Wireless, Input, Memory, Processor", "Wireless, Input, Memory, Processor"),
                    LocalizedText("Wide, Integrated, Media, Player", "Wide, Integrated, Media, Player", "Wide, Integrated, Media, Player")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "WIMP stands for Windows, Icons, Menus, and Pointer, the fundamental elements of graphical user interfaces.",
                    hi = "WIMP का अर्थ है Windows, Icons, Menus, और Pointer, जो आधुनिक GUI के मुख्य स्तंभ हैं।",
                    gu = "WIMP નો અર્થ Windows, Icons, Menus અને Pointer થાય છે."
                )
            ),

            // Topic 2: Features and Versions of Windows (q4..q6)
            Question(
                id = "c3_q4",
                chapterId = 3,
                topicNumber = 2,
                questionNumber = 4,
                questionText = LocalizedText(
                    en = "In which year was the first version of Windows (Windows 1.0) officially released?",
                    hi = "विंडोज का पहला संस्करण (Windows 1.0) किस वर्ष आधिकारिक रूप से जारी किया गया था?",
                    gu = "વિન્ડોઝનું પ્રથમ વર્ઝન (Windows 1.0) કયા વર્ષે બહાર પાડવામાં આવ્યું હતું?"
                ),
                options = listOf(
                    LocalizedText("1981", "1981", "1981"),
                    LocalizedText("1985", "1985", "1985"),
                    LocalizedText("1995", "1995", "1995"),
                    LocalizedText("1998", "1998", "1998")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Microsoft officially launched Windows 1.0 on November 20, 1985 as a graphical shell over MS-DOS.",
                    hi = "माइक्रोसॉफ्ट ने 20 नवंबर 1985 को MS-DOS पर चलने वाला पहला ग्राफिकल विंडोज 1.0 जारी किया था।",
                    gu = "માઈક્રોસોફ્ટે 20 નવેમ્બર 1985 ના રોજ વિન્ડોઝ 1.0 રજૂ કર્યું હતું."
                )
            ),
            Question(
                id = "c3_q5",
                chapterId = 3,
                topicNumber = 2,
                questionNumber = 5,
                questionText = LocalizedText(
                    en = "Which version of Windows introduced the iconic Start button and Taskbar for the first time?",
                    hi = "किस विंडोज संस्करण ने पहली बार प्रसिद्ध स्टार्ट बटन और टास्कबार की शुरुआत की?",
                    gu = "કયા વિન્ડોઝ વર્ઝનમાં પહેલીવાર સ્ટાર્ટ બટન અને ટાસ્કબાર રજૂ કરવામાં આવ્યા હતા?"
                ),
                options = listOf(
                    LocalizedText("Windows 3.1", "Windows 3.1", "Windows 3.1"),
                    LocalizedText("Windows 95", "Windows 95", "Windows 95"),
                    LocalizedText("Windows XP", "Windows XP", "Windows XP"),
                    LocalizedText("Windows 7", "Windows 7", "Windows 7")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Windows 95 introduced the Start Menu, Taskbar, and Windows Explorer, transforming personal computing.",
                    hi = "विंडोज 95 ने पहली बार स्टार्ट मेन्यू, टास्कबार और फाइल एक्सप्लोरर की शुरुआत की थी।",
                    gu = "વિન્ડોઝ 95 માં સૌપ્રથમ સ્ટાર્ટ મેનૂ, ટાસ્કબાર અને એક્સપ્લોરર ઉમેરાયા હતા."
                )
            ),
            Question(
                id = "c3_q6",
                chapterId = 3,
                topicNumber = 2,
                questionNumber = 6,
                questionText = LocalizedText(
                    en = "What technology in Windows automatically detects and configures newly attached hardware devices?",
                    hi = "विंडोज की कौन सी तकनीक कंप्यूटर में जोड़े गए नए हार्डवेयर को स्वतः पहचान कर कॉन्फ़िगर करती है?",
                    gu = "વિન્ડોઝની કઈ ટેકનોલોજી નવા જોડાયેલા હાર્ડવેરને આપમેળે ઓળખી રૂપરેખાંકિત કરે છે?"
                ),
                options = listOf(
                    LocalizedText("Plug and Play (PnP)", "प्लग एंड प्ले (Plug and Play)", "પ્લગ એન્ડ પ્લે (Plug and Play)"),
                    LocalizedText("DirectX", "डायरेक्टएक्स (DirectX)", "ડાયરેક્ટએક્સ"),
                    LocalizedText("Active Directory", "एक्टिव डायरेक्टरी", "એક્ટિવ ડિરેક્ટરી"),
                    LocalizedText("Virtual Memory", "वर्चुअल मेमोरी", "વર્ચ્યુઅલ મેમરી")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Plug and Play (PnP) enables the OS to recognize and configure external devices with minimal user setup.",
                    hi = "Plug and Play तकनीक से विंडोज बिना जटिल सेटिंग्स के प्रिंटर, कीबोर्ड और पेन ड्राइव जैसे डिवाइस पहचान लेता है।",
                    gu = "પ્લગ એન્ડ પ્લે સુવિધા નવા હાર્ડવેરને સરળતાથી ઓળખી લે છે."
                )
            ),

            // Topic 3: Windows Desktop and Its Components (q7..q9)
            Question(
                id = "c3_q7",
                chapterId = 3,
                topicNumber = 3,
                questionNumber = 7,
                questionText = LocalizedText(
                    en = "What is the primary on-screen workspace that appears immediately after signing into Windows called?",
                    hi = "विंडोज में लॉगिन करने के बाद सबसे पहले दिखाई देने वाली मुख्य स्क्रीन को क्या कहते हैं?",
                    gu = "વિન્ડોઝમાં લોગિન થતાં જ દેખાતી મુખ્ય કાર્યક્ષેત્ર સ્ક્રીનને શું કહેવામાં આવે છે?"
                ),
                options = listOf(
                    LocalizedText("Taskbar", "टास्कबार", "ટાસ્કબાર"),
                    LocalizedText("Desktop", "डेस्कटॉप (Desktop)", "ડેસ્કટોપ (Desktop)"),
                    LocalizedText("Control Panel", "कंट्रोल पैनल", "કંટ્રોલ પેનલ"),
                    LocalizedText("File Explorer", "फाइल एक्सप्लोरर", "ફાઇલ એક્સપ્લોરર")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "The Desktop is the graphical workspace containing icons, shortcuts, background wallpaper, and the taskbar.",
                    hi = "डेस्कटॉप विंडोज की मुख्य कार्यक्षेत्र स्क्रीन है जिस पर आइकन, शॉर्टकट, वॉलपेपर और टास्कबार होते हैं।",
                    gu = "ડેસ્કટોપ એ પ્રારંભિક સ્ક્રીન છે જેના પર આઇકન્સ, શોર્ટકટ્સ અને ટાસ્કબાર જોવા મળે છે."
                )
            ),
            Question(
                id = "c3_q8",
                chapterId = 3,
                topicNumber = 3,
                questionNumber = 8,
                questionText = LocalizedText(
                    en = "What is the keyboard shortcut to minimize all open windows and show the Desktop?",
                    hi = "सभी खुली खिड़कियों (windows) को मिनिमाइज करके सीधे डेस्कटॉप देखने का शॉर्टकट क्या है?",
                    gu = "બધી ખુલ્લી વિન્ડો મિનિમાઇઝ કરી સીધા ડેસ્કટોપ પર જવાનો શોર્ટકટ કયો છે?"
                ),
                options = listOf(
                    LocalizedText("Windows Key + D", "Windows Key + D", "Windows Key + D"),
                    LocalizedText("Ctrl + D", "Ctrl + D", "Ctrl + D"),
                    LocalizedText("Alt + F4", "Alt + F4", "Alt + F4"),
                    LocalizedText("Windows Key + E", "Windows Key + E", "Windows Key + E")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Pressing Windows Key + D instantly minimizes all open application windows to show the Desktop.",
                    hi = "Windows Key + D दबाने से सभी खुली खिड़कियां मिनिमाइज हो जाती हैं और डेस्कटॉप प्रदर्शित होता है।",
                    gu = "Windows Key + D દબાવવાથી તમામ વિન્ડો મિનિમાઇઝ થઈને ડેસ્કટોપ દેખાય છે."
                )
            ),
            Question(
                id = "c3_q9",
                chapterId = 3,
                topicNumber = 3,
                questionNumber = 9,
                questionText = LocalizedText(
                    en = "Which component holds files and application shortcuts placed on the desktop background?",
                    hi = "डेस्कटॉप बैकग्राउंड पर दिखाई देने वाले छोटे चित्रों और प्रतीकों को क्या कहा जाता है?",
                    gu = "ડેસ્કટોપ બેકગ્રાઉન્ડ પર દેખાતા નાના ચિત્રો કે પ્રતીકોને શું કહેવાય છે?"
                ),
                options = listOf(
                    LocalizedText("Tiles", "टाइल्स", "ટાઇલ્સ"),
                    LocalizedText("Icons", "आइकन (Icons)", "આઇકન્સ (Icons)"),
                    LocalizedText("Ribbons", "रिबन", "રિબન"),
                    LocalizedText("Toolbars", "टूलबार", "ટૂલબાર")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Icons are graphical pictorial representations of files, folders, drives, and software applications.",
                    hi = "आइकन फाइलों, फोल्डरों, डिस्क ड्राइव और सॉफ्टवेयर प्रोग्रामों का चित्रात्मक रूप हैं।",
                    gu = "આઇકન એ ફાઇલો, ફોલ્ડર્સ અને સોફ્ટવેરનું ગ્રાફિકલ સ્વરૂપ છે."
                )
            ),

            // Topic 4: Start Menu and Taskbar (q10..q12)
            Question(
                id = "c3_q10",
                chapterId = 3,
                topicNumber = 4,
                questionNumber = 10,
                questionText = LocalizedText(
                    en = "Where is the Windows Taskbar located by default on a standard installation?",
                    hi = "डिफ़ॉल्ट रूप से विंडोज टास्कबार स्क्रीन पर कहाँ स्थित होता है?",
                    gu = "સામાન્ય રીતે વિન્ડોઝ ટાસ્કબાર સ્ક્રીન પર ક્યાં સ્થિત હોય છે?"
                ),
                options = listOf(
                    LocalizedText("Top edge of the screen", "स्क्रीन के सबसे ऊपर", "સ્ક્રીનની ટોચ પર"),
                    LocalizedText("Bottom edge of the screen", "स्क्रीन के सबसे नीचे (Bottom)", "સ્ક્રીનની નીચે (Bottom)"),
                    LocalizedText("Left edge of the screen", "स्क्रीन के बाईं ओर", "સ્ક્રીનની ડાબી બાજુ"),
                    LocalizedText("Right edge of the screen", "स्क्रीन के दाईं ओर", "સ્ક્રીનની જમણી બાજુ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "By default, the Windows Taskbar is pinned horizontally across the bottom edge of the screen.",
                    hi = "डिफ़ॉल्ट रूप से विंडोज टास्कबार स्क्रीन के सबसे निचले किनारे पर क्षैतिज रूप से स्थित होता है।",
                    gu = "વિન્ડોઝ ટાસ્કબાર સામાન્ય રીતે સ્ક્રીનની નીચેની ધાર પર આવેલો હોય છે."
                )
            ),
            Question(
                id = "c3_q11",
                chapterId = 3,
                topicNumber = 4,
                questionNumber = 11,
                questionText = LocalizedText(
                    en = "What is the section of the taskbar that houses the clock, volume, battery, and background icons called?",
                    hi = "टास्कबार का वह दायां भाग क्या कहलाता है जहाँ घड़ी, वॉल्यूम, नेटवर्क और बैकग्राउंड आइकन होते हैं?",
                    gu = "ટાસ્કબારનો તે ભાગ કયો છે જ્યાં ઘડિયાળ, અવાજ અને નેટવર્કના આઇકન આવેલા હોય છે?"
                ),
                options = listOf(
                    LocalizedText("Quick Launch Bar", "क्विक लॉन्च बार", "ક્વિક લોન્ચ બાર"),
                    LocalizedText("System Tray / Notification Area", "सिस्टम ट्रे / नोटिफिकेशन एरिया", "સિસ્ટમ ટ્રે / નોટિફિકેશન એરિયા"),
                    LocalizedText("Title Bar", "टाइटल बार", "ટાઇટલ બાર"),
                    LocalizedText("Status Bar", "स्टेटस बार", "સ્ટેટસ બાર")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "The Notification Area (historically known as System Tray) displays real-time status and clock.",
                    hi = "सिस्टम ट्रे या नोटिफिकेशन एरिया टास्कबार के दाईं ओर घड़ी, वाई-फाई और बैकग्राउंड सेवाओं को दिखाता है।",
                    gu = "નોટિફિકેશન એરિયા (સિસ્ટમ ટ્રે) સમય, નેટવર્ક અને બેટરી સ્ટેટસ દર્શાવે છે."
                )
            ),
            Question(
                id = "c3_q12",
                chapterId = 3,
                topicNumber = 4,
                questionNumber = 12,
                questionText = LocalizedText(
                    en = "What is the keyboard shortcut to open the Start Menu directly?",
                    hi = "कीबोर्ड से सीधे स्टार्ट मेन्यू खोलने की शॉर्टकट की कौन सी है?",
                    gu = "કીબોર્ડથી સીધું સ્ટાર્ટ મેનૂ ખોલવાનો શોર્ટકટ કયો છે?"
                ),
                options = listOf(
                    LocalizedText("Ctrl + Esc (or Windows Key)", "Ctrl + Esc (या Windows Key)", "Ctrl + Esc (અથવા Windows Key)"),
                    LocalizedText("Alt + Space", "Alt + Space", "Alt + Space"),
                    LocalizedText("Ctrl + Shift + Esc", "Ctrl + Shift + Esc", "Ctrl + Shift + Esc"),
                    LocalizedText("Shift + F10", "Shift + F10", "Shift + F10")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Pressing the Windows Key or Ctrl + Esc opens the Start Menu immediately.",
                    hi = "विंडोज की (Windows Key) या Ctrl + Esc दबाने से स्टार्ट मेन्यू तुरंत खुल जाता है।",
                    gu = "Windows Key અથવા Ctrl + Esc દબાવવાથી સ્ટાર્ટ મેનૂ ખુલે છે."
                )
            ),

            // Topic 5: Icons, Shortcuts and Desktop Customization (q13..q15)
            Question(
                id = "c3_q13",
                chapterId = 3,
                topicNumber = 5,
                questionNumber = 13,
                questionText = LocalizedText(
                    en = "How can a Shortcut icon be visually distinguished from an original file icon?",
                    hi = "किसी शॉर्टकट आइकन को मूल फाइल आइकन से देखने में कैसे पहचाना जा सकता है?",
                    gu = "કોઈ શોર્ટકટ આઇકનને મૂળ ફાઇલ આઇકનથી કેવી રીતે અલગ ઓળખી શકાય?"
                ),
                options = listOf(
                    LocalizedText("It has a small curved arrow overlay on its corner", "इसके कोने पर एक छोटा मुड़ा हुआ तीर (arrow) बना होता है", "તેના ખૂણા પર એક નાનો તીર (arrow) નો નિશાન હોય છે"),
                    LocalizedText("It is always coloured red", "यह हमेशा लाल रंग का होता है", "તે હંમેશા લાલ રંગનો હોય છે"),
                    LocalizedText("It has a dashed border", "इसकी बाहरी सीमा टूटी हुई रेखाओं से होती है", "તેની બોર્ડર તૂટેલી લાઈન જેવી હોય છે"),
                    LocalizedText("It is always half the size", "इसका आकार हमेशा आधा होता है", "તે કદમાં અડધો હોય છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Windows displays a small curved arrow badge in the lower-left corner of shortcut icons.",
                    hi = "विंडोज शॉर्टकट आइकन के निचले बाएं कोने पर एक छोटा तीर का चिन्ह प्रदर्शित करता है।",
                    gu = "શોર્ટકટ આઇકનના નીચેના ડાબા ખૂણા પર એક નાના એરોનું નિશાન હોય છે."
                )
            ),
            Question(
                id = "c3_q14",
                chapterId = 3,
                topicNumber = 5,
                questionNumber = 14,
                questionText = LocalizedText(
                    en = "Deleting a shortcut icon from the desktop will:",
                    hi = "डेस्कटॉप से किसी शॉर्टकट आइकन को डिलीट करने पर क्या होगा?",
                    gu = "ડેસ્કટોપ પરથી કોઈ શોર્ટકટ આઇકન ડિલીટ કરવાથી શું થશે?"
                ),
                options = listOf(
                    LocalizedText("Delete the original program and its data permanently", "मूल प्रोग्राम और डेटा स्थायी रूप से नष्ट हो जाएगा", "મૂળ પ્રોગ્રામ અને ડેટા કાયમ માટે ડિલીટ થઈ જશે"),
                    LocalizedText("Delete only the shortcut link without affecting the original file", "केवल शॉर्टकट लिंक हटेगा, मूल फाइल सुरक्षित रहेगी", "માત્ર શોર્ટકટ લિંક ડિલીટ થશે, મૂળ ફાઇલ સુરક્ષિત રહેશે"),
                    LocalizedText("Format the hard drive", "हार्ड ड्राइव फॉर्मेट हो जाएगी", "હાર્ડ ડ્રાઇવ ફોર્મેટ થઈ જશે"),
                    LocalizedText("Corrupt the operating system", "ऑपरेटिंग सिस्टम क्रैश हो जाएगा", "ઓપરેટિંગ સિસ્ટમ બગડી જશે")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "A shortcut is merely a pointer (.lnk file); deleting it does not remove the target original program.",
                    hi = "शॉर्टकट केवल एक लिंक (.lnk) होता है, इसे हटाने से मुख्य सॉफ्टवेयर या फाइल पर कोई प्रभाव नहीं पड़ता।",
                    gu = "શોર્ટકટ માત્ર એક પોઇન્ટર છે, તેને ડિલીટ કરવાથી મૂળ પ્રોગ્રામ ડિલીટ થતો નથી."
                )
            ),
            Question(
                id = "c3_q15",
                chapterId = 3,
                topicNumber = 5,
                questionNumber = 15,
                questionText = LocalizedText(
                    en = "Which file extension is associated with Windows desktop shortcuts?",
                    hi = "विंडोज डेस्कटॉप शॉर्टकट फाइलों का एक्सटेंशन क्या होता है?",
                    gu = "વિન્ડોઝ શોર્ટકટ ફાઇલોનું એક્સટેન્શન શું હોય છે?"
                ),
                options = listOf(
                    LocalizedText(".exe", ".exe", ".exe"),
                    LocalizedText(".lnk", ".lnk", ".lnk"),
                    LocalizedText(".bat", ".bat", ".bat"),
                    LocalizedText(".sys", ".sys", ".sys")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Windows shortcuts use the hidden .lnk (Link) file extension.",
                    hi = "विंडोज में शॉर्टकट फाइलों का एक्सटेंशन .lnk (Link) होता है।",
                    gu = "વિન્ડોઝ શોર્ટકટ ફાઇલનું એક્સટેન્શન .lnk હોય છે."
                )
            ),

            // Topic 6: File and Folder Management (q16..q18)
            Question(
                id = "c3_q16",
                chapterId = 3,
                topicNumber = 6,
                questionNumber = 16,
                questionText = LocalizedText(
                    en = "Which character is NOT allowed in Windows file or folder names?",
                    hi = "विंडोज में फाइल या फोल्डर के नाम में इनमें से किस वर्ण (character) का उपयोग वर्जित है?",
                    gu = "વિન્ડોઝમાં ફાઇલ કે ફોલ્ડરના નામમાં નીચેનામાંથી કયો અક્ષર વાપરી શકાતો નથી?"
                ),
                options = listOf(
                    LocalizedText("Underscore ( _ )", "अंडरस्कोर ( _ )", "અંડરસ્કોર ( _ )"),
                    LocalizedText("Hyphen ( - )", "हाइफ़न ( - )", "હાઇફન ( - )"),
                    LocalizedText("Asterisk ( * )", "तारांकन चिह्न ( * )", "એસ્ટરિસ્ક ( * )"),
                    LocalizedText("Space", "स्पेस (Space)", "સ્પેસ (Space)")
                ),
                correctOptionIndex = 2,
                explanation = LocalizedText(
                    en = "Reserved special characters like < > : \" / \\ | ? * are not permitted in Windows file names.",
                    hi = "विंडोज फाइल नामों में * ? : < > / \\ | \" जैसे विशेष चिन्हों का उपयोग प्रतिबंधित है।",
                    gu = "વિન્ડોઝ ફાઇલના નામમાં * ? : < > / \\ જેવા વિશિષ્ટ ચિહ્નો વાપરી શકાતા નથી."
                )
            ),
            Question(
                id = "c3_q17",
                chapterId = 3,
                topicNumber = 6,
                questionNumber = 17,
                questionText = LocalizedText(
                    en = "What is another common name for a Folder in Windows?",
                    hi = "विंडोज में फोल्डर (Folder) को तकनीकी रूप से अन्य किस नाम से जाना जाता है?",
                    gu = "વિન્ડોઝમાં ફોલ્ડરને ટેકનિકલ ભાષામાં બીજા કયા નામે ઓળખવામાં આવે છે?"
                ),
                options = listOf(
                    LocalizedText("Directory", "डायरेक्टरी (Directory)", "ડિરેક્ટરી (Directory)"),
                    LocalizedText("Sector", "सेक्टर (Sector)", "સેક્ટર"),
                    LocalizedText("Cluster", "क्लस्टर (Cluster)", "ક્લસ્ટર"),
                    LocalizedText("Registry", "रजिस्ट्री (Registry)", "રજિસ્ટ્રી")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Folders are hierarchical organizational containers known as directories in operating system terminology.",
                    hi = "ऑपरेटिंग सिस्टम शब्दावली में फोल्डर को डायरेक्टरी (Directory) भी कहा जाता है।",
                    gu = "કોમ્પ્યુટરની ભાષામાં ફોલ્ડરને ડિરેક્ટરી (Directory) પણ કહેવાય છે."
                )
            ),
            Question(
                id = "c3_q18",
                chapterId = 3,
                topicNumber = 6,
                questionNumber = 18,
                questionText = LocalizedText(
                    en = "In Windows file naming, what does the part following the dot (e.g., .txt, .docx) represent?",
                    hi = "विंडोज फाइल के नाम में डॉट के बाद आने वाले भाग (जैसे .txt, .docx) को क्या कहते हैं?",
                    gu = "ફાઇલના નામમાં ડોટ પછી આવતા ભાગને (દા.ત. .txt, .docx) શું કહેવામાં આવે છે?"
                ),
                options = listOf(
                    LocalizedText("File Volume", "फाइल वॉल्यूम", "ફાઇલ વોલ્યુમ"),
                    LocalizedText("File Extension (Type identifier)", "फाइल एक्सटेंशन (फाइल का प्रकार)", "ફાઇલ એક્સટેન્શન (ફાઇલનો પ્રકાર)"),
                    LocalizedText("Drive Letter", "ड्राइव लेटर", "ડ્રાઇવ લેટર"),
                    LocalizedText("File Password", "फाइल पासवर्ड", "ફાઇલ પાસવર્ડ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "The file extension identifies the file format and determines which default program opens it.",
                    hi = "फाइल एक्सटेंशन फाइल के फॉर्मेट और उसे खोलने वाले संबंधित सॉफ्टवेयर को निर्धारित करता है।",
                    gu = "ફાઇલ એક્સટેન્શન ફાઇલનો પ્રકાર અને તેને ખોલવા માટેનો પ્રોગ્રામ નક્કી કરે છે."
                )
            ),

            // Topic 7: Windows File Explorer (q19..q21)
            Question(
                id = "c3_q19",
                chapterId = 3,
                topicNumber = 7,
                questionNumber = 19,
                questionText = LocalizedText(
                    en = "What is the global keyboard shortcut to launch Windows File Explorer?",
                    hi = "विंडोज फाइल एक्सप्लोरर खोलने का यूनिवर्सल कीबोर्ड शॉर्टकट क्या है?",
                    gu = "વિન્ડોઝ ફાઇલ એક્સપ્લોરર ખોલવાનો ગ્લોબલ કીબોર્ડ શોર્ટકટ કયો છે?"
                ),
                options = listOf(
                    LocalizedText("Windows Key + F", "Windows Key + F", "Windows Key + F"),
                    LocalizedText("Windows Key + E", "Windows Key + E", "Windows Key + E"),
                    LocalizedText("Windows Key + X", "Windows Key + X", "Windows Key + X"),
                    LocalizedText("Ctrl + Shift + E", "Ctrl + Shift + E", "Ctrl + Shift + E")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Windows Key + E instantly opens File Explorer from any screen or application.",
                    hi = "Windows Key + E दबाने से किसी भी स्क्रीन से फाइल एक्सप्लोरर तुरंत खुल जाता है।",
                    gu = "Windows Key + E દબાવવાથી તરત જ ફાઇલ એક્સપ્લોરર ખુલે છે."
                )
            ),
            Question(
                id = "c3_q20",
                chapterId = 3,
                topicNumber = 7,
                questionNumber = 20,
                questionText = LocalizedText(
                    en = "Which pane in File Explorer displays quick navigation links like Quick Access, This PC, and Network?",
                    hi = "फाइल एक्सप्लोरर में बाईं ओर का वह पेन क्या कहलाता है जहाँ This PC, नेटवर्क और ड्राइव्स दिखते हैं?",
                    gu = "ફાઇલ એક્સપ્લોરરમાં ડાબી બાજુનું પેનલ જે This PC અને ડ્રાઇવ્સ દર્શાવે છે તેને શું કહેવાય?"
                ),
                options = listOf(
                    LocalizedText("Preview Pane", "प्रिव्यू पेन (Preview Pane)", "પ્રિવ્યૂ પેન"),
                    LocalizedText("Navigation Pane", "नेविगेशन पेन (Navigation Pane)", "નેવિગેશન પેન (Navigation Pane)"),
                    LocalizedText("Details Pane", "डिटेल्स पेन", "ડિટેલ્સ પેન"),
                    LocalizedText("Address Bar", "एड्रेस बार", "એડ્રેસ બાર")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "The Navigation Pane on the left provides hierarchical tree links to drives, folders, and network locations.",
                    hi = "बाईं ओर स्थित नेविगेशन पेन (Navigation Pane) कंप्यूटर के सभी ड्राइव्स और फोल्डरों तक त्वरित पहुंच देता है।",
                    gu = "નેવિગેશન પેન ડાબી બાજુએ તમામ ફોલ્ડર્સ અને ડ્રાઇવ્સ દર્શાવે છે."
                )
            ),
            Question(
                id = "c3_q21",
                chapterId = 3,
                topicNumber = 7,
                questionNumber = 21,
                questionText = LocalizedText(
                    en = "Which keyboard shortcut allows you to preview selected files (like images/documents) in File Explorer?",
                    hi = "फाइल एक्सप्लोरर में चयनित फाइल का प्रिव्यू देखने के लिए प्रिव्यू पेन चालू/बंद करने का शॉर्टकट क्या है?",
                    gu = "ફાઇલ એક્સપ્લોરરમાં પ્રિવ્યૂ પેનલ ચાલુ કે બંધ કરવાનો શોર્ટકટ કયો છે?"
                ),
                options = listOf(
                    LocalizedText("Alt + P", "Alt + P", "Alt + P"),
                    LocalizedText("Ctrl + P", "Ctrl + P", "Ctrl + P"),
                    LocalizedText("Shift + P", "Shift + P", "Shift + P"),
                    LocalizedText("F12", "F12", "F12")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Alt + P toggles the Preview Pane on and off in Windows File Explorer.",
                    hi = "Alt + P दबाकर फाइल एक्सप्लोरर में प्रिव्यू पेन (Preview Pane) चालू या बंद किया जा सकता है।",
                    gu = "Alt + P દબાવવાથી ફાઇલ એક્સપ્લોરરમાં પ્રિવ્યૂ પેન શરૂ કે બંધ થાય છે."
                )
            ),

            // Topic 8: Creating, Copying, Moving, Renaming and Deleting Files (q22..q24)
            Question(
                id = "c3_q22",
                chapterId = 3,
                topicNumber = 8,
                questionNumber = 22,
                questionText = LocalizedText(
                    en = "What is the keyboard shortcut to create a New Folder in Windows File Explorer?",
                    hi = "विंडोज फाइल एक्सप्लोरर में नया फोल्डर बनाने का कीबोर्ड शॉर्टकट क्या है?",
                    gu = "વિન્ડોઝ ફાઇલ એક્સપ્લોરરમાં નવું ફોલ્ડર બનાવવાનો શોર્ટકટ કયો છે?"
                ),
                options = listOf(
                    LocalizedText("Ctrl + N", "Ctrl + N", "Ctrl + N"),
                    LocalizedText("Ctrl + Shift + N", "Ctrl + Shift + N", "Ctrl + Shift + N"),
                    LocalizedText("Alt + N", "Alt + N", "Alt + N"),
                    LocalizedText("Shift + N", "Shift + N", "Shift + N")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Ctrl + Shift + N creates a new empty folder immediately in File Explorer or on the Desktop.",
                    hi = "Ctrl + Shift + N दबाने पर तुरंत नया फोल्डर बन जाता है।",
                    gu = "Ctrl + Shift + N દબાવવાથી નવું ફોલ્ડર બની જાય છે."
                )
            ),
            Question(
                id = "c3_q23",
                chapterId = 3,
                topicNumber = 8,
                questionNumber = 23,
                questionText = LocalizedText(
                    en = "Which function key is used to rename a selected file or folder in Windows?",
                    hi = "विंडोज में किसी चयनित फाइल या फोल्डर का नाम बदलने (Rename) के लिए किस फंक्शन की का उपयोग किया जाता है?",
                    gu = "વિન્ડોઝમાં ફાઇલ કે ફોલ્ડરનું નામ બદલવા (Rename) કઈ ફંક્શન કી વપરાય છે?"
                ),
                options = listOf(
                    LocalizedText("F1", "F1", "F1"),
                    LocalizedText("F2", "F2", "F2"),
                    LocalizedText("F4", "F4", "F4"),
                    LocalizedText("F5", "F5", "F5")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Pressing F2 enables editing the filename of the selected file or folder.",
                    hi = "F2 की दबाने से चयनित फाइल या फोल्डर का नाम संपादन (Rename) मोड में आ जाता है।",
                    gu = "F2 કી દબાવવાથી પસંદ કરેલી ફાઇલ કે ફોલ્ડરનું નામ બદલી શકાય છે."
                )
            ),
            Question(
                id = "c3_q24",
                chapterId = 3,
                topicNumber = 8,
                questionNumber = 24,
                questionText = LocalizedText(
                    en = "What is the difference between Copy-Paste (Ctrl+C, Ctrl+V) and Cut-Paste (Ctrl+X, Ctrl+V)?",
                    hi = "कॉपी-पेस्ट (Copy-Paste) और कट-पेस्ट (Cut-Paste) में क्या मुख्य अंतर है?",
                    gu = "કોપી-પેસ્ટ અને કટ-પેસ્ટ વચ્ચે શો તફાવત છે?"
                ),
                options = listOf(
                    LocalizedText("Copy duplicates the file; Cut moves the original file", "कॉपी फाइल की प्रतिलिपि बनाता है; कट मूल फाइल को स्थानांतरित (Move) करता है", "કોપી નકલ બનાવે છે; કટ મૂળ ફાઇલને ખસેડે (Move) છે"),
                    LocalizedText("Copy deletes the original file immediately", "कॉपी मूल फाइल को तुरंत डिलीट कर देता है", "કોપી મૂળ ફાઇલને ડિલીટ કરે છે"),
                    LocalizedText("Cut can only be used on text, not files", "कट का उपयोग केवल टेक्स्ट पर होता है, फाइलों पर नहीं", "કટ માત્ર લખાણ પર જ થાય છે"),
                    LocalizedText("There is no difference between them", "दोनों में कोई अंतर नहीं है", "બંને વચ્ચે કોઈ તફાવત નથી")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Copy creates a duplicate file in the target directory, whereas Cut moves the original file from source to target.",
                    hi = "कॉपी करने से मूल स्थान पर फाइल सुरक्षित रहती है और दूसरी जगह प्रतिलिपि बनती है; कट करने से फाइल नए स्थान पर स्थानांतरित हो जाती है।",
                    gu = "કોપી કરવાથી ડુપ્લિકેટ ફાઇલ બને છે જ્યારે કટ કરવાથી મૂળ ફાઇલ નવી જગ્યાએ ખસી જાય છે."
                )
            ),

            // Topic 9: Recycle Bin and File Recovery (q25..q27)
            Question(
                id = "c3_q25",
                chapterId = 3,
                topicNumber = 9,
                questionNumber = 25,
                questionText = LocalizedText(
                    en = "Which key combination permanently deletes a file bypassing the Recycle Bin?",
                    hi = "फाइल को रीसाइकिल बिन में भेजे बिना स्थायी रूप से हटाने (Permanent Delete) का शॉर्टकट क्या है?",
                    gu = "ફાઇલને રિસાઇકલ બિનમાં મોકલ્યા વગર સીધી કાયમ માટે ડિલીટ કરવાનો શોર્ટકટ કયો છે?"
                ),
                options = listOf(
                    LocalizedText("Ctrl + Delete", "Ctrl + Delete", "Ctrl + Delete"),
                    LocalizedText("Shift + Delete", "Shift + Delete", "Shift + Delete"),
                    LocalizedText("Alt + Delete", "Alt + Delete", "Alt + Delete"),
                    LocalizedText("Windows + Delete", "Windows + Delete", "Windows + Delete")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Shift + Delete permanently deletes files from storage without sending them to the Recycle Bin.",
                    hi = "Shift + Delete दबाने पर फाइल रीसाइकिल बिन में नहीं जाती, बल्कि डिस्क से तुरंत स्थायी रूप से हट जाती है।",
                    gu = "Shift + Delete કરવાથી ફાઇલ રિસાઇકલ બિનમાં ગયા વગર કાયમ માટે ડિલીટ થાય છે."
                )
            ),
            Question(
                id = "c3_q26",
                chapterId = 3,
                topicNumber = 9,
                questionNumber = 26,
                questionText = LocalizedText(
                    en = "Which option in the Recycle Bin returns a deleted file back to its exact original location?",
                    hi = "रीसाइकिल बिन में कौन सा विकल्प डिलीट की गई फाइल को उसके ठीक मूल स्थान पर वापस भेजता है?",
                    gu = "રિસાઇકલ બિનમાંથી ફાઇલને તેના મૂળ સ્થાને પાછી લાવવા કયો વિકલ્પ વપરાય છે?"
                ),
                options = listOf(
                    LocalizedText("Restore", "रिस्टोर (Restore)", "રિસ્ટોર (Restore)"),
                    LocalizedText("Recover All", "रिकवर ऑल", "રિકવર ઓલ"),
                    LocalizedText("Undelete", "अनडिलीट", "અનડિલીટ"),
                    LocalizedText("Undo", "अनडू (Undo)", "અનડૂ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "The 'Restore' command restores the selected file from the Recycle Bin to its original directory path.",
                    hi = "'Restore' विकल्प रीसाइकिल बिन से फाइल को उसी फोल्डर में वापस भेज देता है जहाँ से वह डिलीट हुई थी।",
                    gu = "'Restore' વિકલ્પ ફાઇલને તેના અગાઉના મૂળ ફોલ્ડરમાં પાછી મૂકી દે છે."
                )
            ),
            Question(
                id = "c3_q27",
                chapterId = 3,
                topicNumber = 9,
                questionNumber = 27,
                questionText = LocalizedText(
                    en = "Files deleted from which type of storage device do NOT go into the Windows Recycle Bin?",
                    hi = "किस स्टोरेज डिवाइस से डिलीट की गई फाइलें विंडोज रीसाइकिल बिन में नहीं जाती हैं?",
                    gu = "કયા સ્ટોરેજ ડિવાઇસમાંથી ડિલીટ કરેલી ફાઇલો વિન્ડોઝ રિસાઇકલ બિનમાં નથી જતી?"
                ),
                options = listOf(
                    LocalizedText("Internal C: drive partition", "आंतरिक C: ड्राइव", "ઇન્ટરનલ C: ડ્રાઇવ"),
                    LocalizedText("Internal D: drive partition", "आंतरिक D: ड्राइव", "ઇન્ટરનલ D: ડ્રાઇવ"),
                    LocalizedText("External USB Flash Drive (Pen Drive)", "यूएसबी पेन ड्राइव (USB Flash Drive)", "USB પેન ડ્રાઇવ (Flash Drive)"),
                    LocalizedText("Desktop folder", "डेस्कटॉप फोल्डर", "ડેસ્કટોપ ફોલ્ડર")
                ),
                correctOptionIndex = 2,
                explanation = LocalizedText(
                    en = "Removable flash drives (USB pen drives) do not have a recycle bin enabled by default; deleted files are purged immediately.",
                    hi = "यूएसबी पेन ड्राइव से डिलीट की गई फाइलें रीसाइकिल बिन में नहीं जातीं, वे तुरंत स्थायी रूप से हट जाती हैं।",
                    gu = "પેન ડ્રાઇવમાંથી ડિલીટ કરેલી ફાઇલો રિસાઇકલ બિનમાં નથી જતી, તે સીધી જ ડિલીટ થાય છે."
                )
            ),

            // Topic 10: Control Panel and Windows Settings (q28..q30)
            Question(
                id = "c3_q28",
                chapterId = 3,
                topicNumber = 10,
                questionNumber = 28,
                questionText = LocalizedText(
                    en = "What is the global keyboard shortcut to launch the Windows Settings app?",
                    hi = "विंडोज सेटिंग्स (Windows Settings) ऐप खोलने का सीधा कीबोर्ड शॉर्टकट क्या है?",
                    gu = "વિન્ડોઝ સેટિંગ્સ એપ્લિકેશન સીધી ખોલવાનો શોર્ટકટ કયો છે?"
                ),
                options = listOf(
                    LocalizedText("Windows Key + I", "Windows Key + I", "Windows Key + I"),
                    LocalizedText("Windows Key + S", "Windows Key + S", "Windows Key + S"),
                    LocalizedText("Ctrl + Alt + S", "Ctrl + Alt + S", "Ctrl + Alt + S"),
                    LocalizedText("Windows Key + C", "Windows Key + C", "Windows Key + C")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Windows Key + I opens the modern Windows Settings application instantly.",
                    hi = "Windows Key + I दबाने से आधुनिक विंडोज सेटिंग्स पैनल सीधे खुल जाता है।",
                    gu = "Windows Key + I દબાવવાથી વિન્ડોઝ સેટિંગ્સ તરત ખુલી જાય છે."
                )
            ),
            Question(
                id = "c3_q29",
                chapterId = 3,
                topicNumber = 10,
                questionNumber = 29,
                questionText = LocalizedText(
                    en = "Which traditional Windows administrative utility provides classic applets for Mouse, Keyboard, Sound, and System?",
                    hi = "विंडोज का कौन सा क्लासिक प्रशासनिक टूल माउस, कीबोर्ड, साउंड और सिस्टम सेटिंग्स के लिए एप्लेट्स प्रदान करता है?",
                    gu = "વિન્ડોઝનું કયું ક્લાસિક ટૂલ માઉસ, કીબોર્ડ, અવાજ અને સિસ્ટમ રૂપરેખાંકિત કરવા માટે જાણીતું છે?"
                ),
                options = listOf(
                    LocalizedText("Control Panel", "कंट्रोल पैनल (Control Panel)", "કંટ્રોલ પેનલ (Control Panel)"),
                    LocalizedText("Paint", "पेंट (Paint)", "પેઇન્ટ"),
                    LocalizedText("Notepad", "नोटपैड", "નોટપેડ"),
                    LocalizedText("Snipping Tool", "स्निपिंग टूल", "સ્નિપિંગ ટૂલ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "The Control Panel is the traditional administrative hub in Windows containing system management applets.",
                    hi = "कंट्रोल पैनल विंडोज का पारंपरिक केंद्रीय प्रशासनिक केंद्र है जहां से हार्डवेयर और सिस्टम सेटिंग्स नियंत्रित होती हैं।",
                    gu = "કંટ્રોલ પેનલ વિન્ડોઝનું પરંપરાગત વહીવટી કેન્દ્ર છે."
                )
            ),
            Question(
                id = "c3_q30",
                chapterId = 3,
                topicNumber = 10,
                questionNumber = 30,
                questionText = LocalizedText(
                    en = "What command typed into the Run dialog (Win + R) launches the Control Panel?",
                    hi = "रन डायलॉग (Win + R) में कौन सा कमांड टाइप करके कंट्रोल पैनल खोला जा सकता है?",
                    gu = "રન બોક્સ (Win + R) માં કયો કમાન્ડ લખીને કંટ્રોલ પેનલ ખોલી શકાય છે?"
                ),
                options = listOf(
                    LocalizedText("control", "control", "control"),
                    LocalizedText("cpanel", "cpanel", "cpanel"),
                    LocalizedText("config", "config", "config"),
                    LocalizedText("settings", "settings", "settings")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Typing 'control' in the Run dialog launches the classic Windows Control Panel immediately.",
                    hi = "रन बॉक्स में 'control' लिखकर Enter दबाने पर क्लासिक कंट्रोल पैनल खुल जाता है।",
                    gu = "રન ડાયલોગમાં 'control' લખવાથી કંટ્રોલ પેનલ ખુલે છે."
                )
            ),

            // Topic 11: User Accounts and Account Management (q31..q33)
            Question(
                id = "c3_q31",
                chapterId = 3,
                topicNumber = 11,
                questionNumber = 31,
                questionText = LocalizedText(
                    en = "Which user account type has full administrative privileges to install software and modify system files?",
                    hi = "किस प्रकार के यूजर अकाउंट को सॉफ्टवेयर इनस्टॉल करने और सिस्टम फाइलों को बदलने का पूरा अधिकार होता है?",
                    gu = "કયા યુઝર એકાઉન્ટને સોફ્ટવેર ઇન્સ્ટોલ કરવા અને સિસ્ટમમાં ફેરફાર કરવાની પૂર્ણ સત્તા હોય છે?"
                ),
                options = listOf(
                    LocalizedText("Standard User Account", "स्टैंडर्ड यूजर अकाउंट", "સ્ટાન્ડર્ડ યુઝર એકાઉન્ટ"),
                    LocalizedText("Administrator Account", "एडमिनिस्ट्रेटर अकाउंट (Administrator)", "એડમિનિસ્ટ્રેટર એકાઉન્ટ (Administrator)"),
                    LocalizedText("Guest Account", "गेस्ट अकाउंट", "ગેસ્ટ એકાઉન્ટ"),
                    LocalizedText("Limited User Account", "लिमिटेड यूजर अकाउंट", "લિમિટેડ યુઝર એકાઉન્ટ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "An Administrator account possesses complete rights to configure security, install apps, and manage other accounts.",
                    hi = "एडमिनिस्ट्रेटर अकाउंट के पास सिस्टम में सॉफ्टवेयर इंस्टॉल करने और सभी सेटिंग्स बदलने का सर्वोच्च अधिकार होता है।",
                    gu = "એડમિનિસ્ટ્રેટર એકાઉન્ટ પાસે સિસ્ટમના તમામ નિયંત્રણો અને પરવાનગીઓ હોય છે."
                )
            ),
            Question(
                id = "c3_q32",
                chapterId = 3,
                topicNumber = 11,
                questionNumber = 32,
                questionText = LocalizedText(
                    en = "What is the keyboard shortcut to instantly Lock the Windows workstation when walking away?",
                    hi = "सीट से उठते समय कंप्यूटर स्क्रीन को तुरंत लॉक (Lock) करने का कीबोर्ड शॉर्टकट क्या है?",
                    gu = "કોમ્પ્યુટર છોડીને જતી વખતે સ્ક્રીન તરત જ લોક કરવાનો શોર્ટકટ કયો છે?"
                ),
                options = listOf(
                    LocalizedText("Windows Key + L", "Windows Key + L", "Windows Key + L"),
                    LocalizedText("Ctrl + L", "Ctrl + L", "Ctrl + L"),
                    LocalizedText("Alt + L", "Alt + L", "Alt + L"),
                    LocalizedText("Shift + L", "Shift + L", "Shift + L")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Windows Key + L locks the screen instantly, requiring user password/PIN re-entry to resume.",
                    hi = "Windows Key + L दबाने से कंप्यूटर तुरंत लॉक हो जाता है जिससे अनधिकृत उपयोग रुकता है।",
                    gu = "Windows Key + L દબાવવાથી પીસી તરત જ લોક થઈ જાય છે."
                )
            ),
            Question(
                id = "c3_q33",
                chapterId = 3,
                topicNumber = 11,
                questionNumber = 33,
                questionText = LocalizedText(
                    en = "Which Windows security feature dims the screen and prompts for permission before software makes changes?",
                    hi = "जब कोई सॉफ्टवेयर सिस्टम में बदलाव करता है, तो स्क्रीन को धुंधला करके अनुमति मांगने वाले सुरक्षा फीचर को क्या कहते हैं?",
                    gu = "જ્યારે કોઈ નવો સોફ્ટવેર ફેરફાર કરે ત્યારે સ્ક્રીન ઝાંખી કરી મંજૂરી માંગતા સુરક્ષા ફીચરને શું કહે છે?"
                ),
                options = listOf(
                    LocalizedText("BitLocker", "बिटडॉकर (BitLocker)", "બિટલોકર"),
                    LocalizedText("User Account Control (UAC)", "यूजर अकाउंट कंट्रोल (UAC)", "યુઝર એકાઉન્ટ કંટ્રોલ (UAC)"),
                    LocalizedText("Windows Defender Firewall", "विंडोज डिफेंडर फायरवॉल", "ફાયરવોલ"),
                    LocalizedText("Safe Mode", "सेफ मोड (Safe Mode)", "સેફ મોડ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "User Account Control (UAC) prompts for administrative confirmation to prevent unauthorized system modifications.",
                    hi = "User Account Control (UAC) अनधिकृत प्रोग्रामों द्वारा गुप्त रूप से सिस्टम बदलने से रोकने के लिए अनुमति मांगता है।",
                    gu = "UAC સિસ્ટમમાં અનધિકૃત ફેરફારો રોકવા માટે વપરાશકર્તાની મંજૂરી માંગે છે."
                )
            ),

            // Topic 12: Windows System Tools and Accessories (q34..q36)
            Question(
                id = "c3_q34",
                chapterId = 3,
                topicNumber = 12,
                questionNumber = 34,
                questionText = LocalizedText(
                    en = "What is the keyboard shortcut to directly launch Windows Task Manager?",
                    hi = "सीधे टास्क मैनेजर (Task Manager) खोलने का कीबोर्ड शॉर्टकट क्या है?",
                    gu = "ટાસ્ક મેનેજર સીધું ખોલવાનો શોર્ટકટ કયો છે?"
                ),
                options = listOf(
                    LocalizedText("Ctrl + Shift + Esc", "Ctrl + Shift + Esc", "Ctrl + Shift + Esc"),
                    LocalizedText("Ctrl + Alt + Delete", "Ctrl + Alt + Delete", "Ctrl + Alt + Delete"),
                    LocalizedText("Alt + F4", "Alt + F4", "Alt + F4"),
                    LocalizedText("Windows Key + T", "Windows Key + T", "Windows Key + T")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Ctrl + Shift + Esc immediately opens the Task Manager without opening the security interrupt screen.",
                    hi = "Ctrl + Shift + Esc दबाने से टास्क मैनेजर बिना किसी अतिरिक्त मेनू के तुरंत खुल जाता है।",
                    gu = "Ctrl + Shift + Esc દબાવવાથી ટાસ્ક મેનેજર સીધું ખુલે છે."
                )
            ),
            Question(
                id = "c3_q35",
                chapterId = 3,
                topicNumber = 12,
                questionNumber = 35,
                questionText = LocalizedText(
                    en = "Which built-in Windows accessory tool allows capturing screenshots and custom screen snips?",
                    hi = "विंडोज में स्क्रीनशॉट और स्क्रीन का चयनित हिस्सा कैप्चर करने वाला इनबिल्ट टूल कौन सा है?",
                    gu = "સ્ક્રીનશોટ લેવા માટે વિન્ડોઝનું કયું ઇનબિલ્ટ ટૂલ વપરાય છે?"
                ),
                options = listOf(
                    LocalizedText("Snipping Tool / Snip & Sketch", "स्निपिंग टूल (Snipping Tool)", "સ્નિપિંગ ટૂલ (Snipping Tool)"),
                    LocalizedText("WordPad", "वर्डपैड (WordPad)", "વર્ડપેડ"),
                    LocalizedText("Character Map", "कैरेक्टर मैप", "કેરેક્ટર મેપ"),
                    LocalizedText("Device Manager", "डिवाइस मैनेजर", "ડિવાઇસ મેનેજર")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Snipping Tool (Win + Shift + S) captures rectangular, freeform, or full-screen screenshots.",
                    hi = "स्निपिंग टूल (Win + Shift + S) स्क्रीन के किसी भी भाग का स्क्रीनशॉट लेने का मुख्य साधन है।",
                    gu = "સ્નિપિંગ ટૂલ સ્ક્રીનશોટ લેવા માટેનું સત્તાવાર વિન્ડોઝ સાધન છે."
                )
            ),
            Question(
                id = "c3_q36",
                chapterId = 3,
                topicNumber = 12,
                questionNumber = 36,
                questionText = LocalizedText(
                    en = "Which Windows system tool deletes temporary internet files, recycle bin items, and thumbnail caches to free disk space?",
                    hi = "अनावश्यक अस्थाई फाइलों को हटाकर हार्ड डिस्क की खाली जगह बढ़ाने वाला विंडोज टूल कौन सा है?",
                    gu = "કામચલાઉ નકામી ફાઇલો ડિલીટ કરી હાર્ડ ડિસ્કની જગ્યા ખાલી કરતું ટૂલ કયું છે?"
                ),
                options = listOf(
                    LocalizedText("Disk Cleanup (cleanmgr)", "डिस्क क्लीनअप (Disk Cleanup)", "ડિસ્ક ક્લીનઅપ (Disk Cleanup)"),
                    LocalizedText("Disk Defragmenter", "डिस्क डीफ़्रेग्मेंटर", "ડિસ્ક ડીફ્રેગ્મેન્ટેશન"),
                    LocalizedText("System Information", "सिस्टम इनफार्मेशन", "સિસ્ટમ ઇન્ફોર્મેશન"),
                    LocalizedText("Event Viewer", "इवेंट व्यूअर", "ઇવેન્ટ વ્યૂઅર")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Disk Cleanup searches for and removes temporary files, system caches, and empty recycle bin data.",
                    hi = "डिस्क क्लीनअप (cleanmgr) टेम्पररी फाइलों और कैशे को हटाकर डिस्क स्पेस खाली करता है।",
                    gu = "ડિસ્ક ક્લીનઅપ બિનજરૂરી ફાઇલો કાઢીને સ્ટોરેજ ખાલી કરે છે."
                )
            ),

            // Topic 13: Installing and Uninstalling Software (q37..q39)
            Question(
                id = "c3_q37",
                chapterId = 3,
                topicNumber = 13,
                questionNumber = 37,
                questionText = LocalizedText(
                    en = "What is the primary file extension for executable installer packages in Windows?",
                    hi = "विंडोज में सॉफ्टवेयर इंस्टॉलेशन फाइलों का प्राथमिक एक्सटेंशन क्या होता है?",
                    gu = "વિન્ડોઝમાં સોફ્ટવેર ઇન્સ્ટોલર ફાઇલોનું મુખ્ય એક્સટેન્શન શું હોય છે?"
                ),
                options = listOf(
                    LocalizedText(".exe or .msi", ".exe या .msi", ".exe અથવા .msi"),
                    LocalizedText(".apk", ".apk", ".apk"),
                    LocalizedText(".deb", ".deb", ".deb"),
                    LocalizedText(".dmg", ".dmg", ".dmg")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Windows executable applications and installer setups use the .exe (Executable) or .msi (Microsoft Installer) formats.",
                    hi = "विंडोज में इंस्टॉलेशन सॉफ्टवेयर .exe (Executable) या .msi (Microsoft Installer) फॉर्मेट में होते हैं।",
                    gu = "વિન્ડોઝ ઇન્સ્ટોલર્સ .exe અથવા .msi એક્સટેન્શન ધરાવે છે."
                )
            ),
            Question(
                id = "c3_q38",
                chapterId = 3,
                topicNumber = 13,
                questionNumber = 38,
                questionText = LocalizedText(
                    en = "What is the proper and safe method to remove an installed application from Windows?",
                    hi = "विंडोज से किसी इंस्टॉल किए गए सॉफ्टवेयर को हटाने का सही और सुरक्षित तरीका क्या है?",
                    gu = "વિન્ડોઝમાંથી ઇન્સ્ટોલ કરેલા સોફ્ટવેરને દૂર કરવાની સાચી રીત કઈ છે?"
                ),
                options = listOf(
                    LocalizedText("Delete its desktop shortcut icon", "डेस्कटॉप से केवल उसका शॉर्टकट डिलीट करना", "માત્ર ડેસ્કટોપ શોર્ટકટ ડિલીટ કરવો"),
                    LocalizedText("Use 'Installed apps' in Settings or 'Programs and Features' in Control Panel", "सेटिंग्स के 'Installed Apps' या कंट्रोल पैनल के 'Programs and Features' से Uninstall करना", "સેટિંગ્સના 'Installed Apps' કે કંટ્રોલ પેનલના 'Programs and Features' માંથી અનઇન્સ્ટોલ કરવું"),
                    LocalizedText("Delete the monitor display cable", "मॉनिटर केबल निकाल देना", "મોનિટરનો વાયર કાઢી નાખવો"),
                    LocalizedText("Shut down the computer forcibly", "कंप्यूटर को जबरन बंद करना", "પીસી બંધ કરી દેવું")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Uninstalling via Settings or Control Panel removes application executables, libraries, and registry keys cleanly.",
                    hi = "सेटिंग्स या कंट्रोल पैनल के Uninstall विकल्प से सॉफ्टवेयर की सभी फाइलें और रजिस्ट्री एंट्रीज सुरक्षित रूप से हटती हैं।",
                    gu = "સેટિંગ્સ કે કંટ્રોલ પેનલમાંથી અનઇન્સ્ટોલ કરવાથી સોફ્ટવેર સંપૂર્ણ રીતે દૂર થાય છે."
                )
            ),
            Question(
                id = "c3_q39",
                chapterId = 3,
                topicNumber = 13,
                questionNumber = 39,
                questionText = LocalizedText(
                    en = "In which default directory does 64-bit Windows install 64-bit software applications?",
                    hi = "64-बिट विंडोज में 64-बिट प्रोग्राम आमतौर पर किस डिफॉल्ट फोल्डर में इंस्टॉल होते हैं?",
                    gu = "64-બીટ વિન્ડોઝમાં 64-બીટ પ્રોગ્રામ્સ કયા ડિફોલ્ટ ફોલ્ડરમાં ઇન્સ્ટોલ થાય છે?"
                ),
                options = listOf(
                    LocalizedText("C:\\Program Files", "C:\\Program Files", "C:\\Program Files"),
                    LocalizedText("C:\\Program Files (x86)", "C:\\Program Files (x86)", "C:\\Program Files (x86)"),
                    LocalizedText("C:\\Windows\\System32", "C:\\Windows\\System32", "C:\\Windows\\System32"),
                    LocalizedText("C:\\Users", "C:\\Users", "C:\\Users")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "C:\\Program Files holds native 64-bit apps, while C:\\Program Files (x86) stores 32-bit compatibility apps.",
                    hi = "C:\\Program Files में 64-बिट प्रोग्राम होते हैं, जबकि 32-बिट प्रोग्राम 'Program Files (x86)' में जाते हैं।",
                    gu = "C:\\Program Files માં 64-બીટ એપ્લિકેશન્સ સંગ્રહાય છે."
                )
            ),

            // Topic 14: Windows Security and Basic Troubleshooting (q40..q42)
            Question(
                id = "c3_q40",
                chapterId = 3,
                topicNumber = 14,
                questionNumber = 40,
                questionText = LocalizedText(
                    en = "What is the built-in antivirus and anti-malware security suite in modern Windows called?",
                    hi = "आधुनिक विंडोज में पहले से मौजूद इनबिल्ट एंटीवायरस और मैलवेयर सुरक्षा सॉफ्टवेयर का नाम क्या है?",
                    gu = "આધુનિક વિન્ડોઝમાં રહેલા ઇનબિલ્ટ એન્ટીવાયરસ સોફ્ટવેરનું નામ શું છે?"
                ),
                options = listOf(
                    LocalizedText("Norton Antivirus", "नॉर्टन एंटीवायरस", "નોર્ટન એન્ટીવાયરસ"),
                    LocalizedText("Microsoft Defender Antivirus (Windows Security)", "माइक्रोसॉफ्ट डिफेंडर एंटीवायरस (Windows Security)", "માઈક્રોસોફ્ટ ડિફેન્ડર (Windows Security)"),
                    LocalizedText("Quick Heal", "क्विक हील (Quick Heal)", "ક્વિક હીલ"),
                    LocalizedText("Avast Free", "अवास्ट (Avast)", "અવાસ્ટ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Microsoft Defender provides comprehensive real-time protection against viruses, ransomware, and spyware.",
                    hi = "माइक्रोसॉफ्ट डिफेंडर विंडोज का आधिकारिक इनबिल्ट एंटीवायरस है जो वायरस और रैंसमवेयर से सुरक्षा देता है।",
                    gu = "માઈક્રોસોફ્ટ ડિફેન્ડર વિન્ડોઝનું પોતાનું ફ્રી એન્ટીવાયરસ છે."
                )
            ),
            Question(
                id = "c3_q41",
                chapterId = 3,
                topicNumber = 14,
                questionNumber = 41,
                questionText = LocalizedText(
                    en = "Which special diagnostic boot mode in Windows loads only minimal essential drivers to troubleshoot system crashes?",
                    hi = "विंडोज का कौन सा विशेष डायग्नोस्टिक बूट मोड सिस्टम क्रैश को ठीक करने के लिए केवल न्यूनतम आवश्यक ड्राइवर लोड करता है?",
                    gu = "સિસ્ટમ સમસ્યાઓ ઉકેલવા માત્ર જરૂરી ડ્રાઇવરો સાથે ચાલુ થતા વિન્ડોઝના ખાસ મોડને શું કહેવાય?"
                ),
                options = listOf(
                    LocalizedText("Safe Mode", "सेफ मोड (Safe Mode)", "સેફ મોડ (Safe Mode)"),
                    LocalizedText("Normal Mode", "नॉर्मल मोड", "નોર્મલ મોડ"),
                    LocalizedText("Kiosk Mode", "कियोस्क मोड", "કિયોસ્ક મોડ"),
                    LocalizedText("Gaming Mode", "गेमिंग मोड", "ગેમિંગ મોડ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Safe Mode starts Windows in a basic diagnostic state with a limited set of drivers and services.",
                    hi = "सेफ मोड (Safe Mode) में विंडोज न्यूनतम बुनियादी ड्राइवरों के साथ शुरू होता है जिससे तकनीकी त्रुटियां पकड़ी जा सकें।",
                    gu = "સેફ મોડ લઘુત્તમ ડ્રાઇવર્સ સાથે કોમ્પ્યુટર શરૂ કરી સમસ્યાઓ શોધવામાં મદદ કરે છે."
                )
            ),
            Question(
                id = "c3_q42",
                chapterId = 3,
                topicNumber = 14,
                questionNumber = 42,
                questionText = LocalizedText(
                    en = "Which Windows component acts as a protective barrier monitoring incoming and outgoing network traffic?",
                    hi = "विंडोज का कौन सा सुरक्षा घटक इंटरनेट और नेटवर्क से आने-जाने वाले ट्रैफिक पर नजर रखने वाला सुरक्षा अवरोधक है?",
                    gu = "નેટવર્ક ટ્રાફિકનું નિરીક્ષણ કરી અનધિકૃત ઘૂસણખોરી અટકાવતા વિન્ડોઝ સુરક્ષા ઘટકને શું કહેવાય?"
                ),
                options = listOf(
                    LocalizedText("Windows Defender Firewall", "विंडोज डिफेंडर फायरवॉल (Firewall)", "વિન્ડોઝ ડિફેન્ડર ફાયરવોલ (Firewall)"),
                    LocalizedText("Disk Defragmenter", "डिस्क डीफ़्रेग्मेंटर", "ડિસ્ક ડીફ્રેગ્મેન્ટેશન"),
                    LocalizedText("Notepad", "नोटपैड", "નોટપેડ"),
                    LocalizedText("Paint 3D", "पेंट 3D", "પેઇન્ટ 3D")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Windows Defender Firewall filters data packets traveling between your PC and the internet or local network.",
                    hi = "विंडोज डिफेंडर फायरवॉल अनधिकृत नेटवर्क पहुंच और हैकर्स से कंप्यूटर की रक्षा करता है।",
                    gu = "ફાયરવોલ નેટવર્ક સુરક્ષા પૂરી પાડે છે અને અનધિકૃત ઍક્સેસ અટકાવે છે."
                )
            )
        )
    }
}
