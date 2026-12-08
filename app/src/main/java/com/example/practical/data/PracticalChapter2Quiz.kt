package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter2Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        // ================= TOPIC 1 QUESTIONS (1 to 12) =================
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "What is the primary difference between a CPU and a CPU Box / Cabinet?",
                hi = "सीपीयू (CPU) और सीपीयू बॉक्स / कैबिनेट में क्या प्राथमिक अंतर है?",
                gu = "CPU અને CPU બોક્સ / કેબિનેટ વચ્ચે પ્રાથમિક તફાવત શું છે?"
            ),
            options = listOf(
                LocalizedText("CPU is the metal case; Cabinet is the cooling fan", "सीपीयू मेटल केस है; कैबिनेट कूलिंग फैन है", "CPU મેટલ કેસ છે; કેબિનેટ કૂલિંગ ફેન છે"),
                LocalizedText("CPU is the microprocessor silicon chip; Cabinet is the outer metal chassis", "सीपीयू माइक्रोप्रोसेसर सिलिकॉन चिप है; कैबिनेट बाहरी धातु चेसिस है", "CPU માઇક્રોપ્રોસેસર સિલિકોન ચિપ છે; કેબિનેટ બહારનું મેટલ બોક્સ છે"),
                LocalizedText("They are identical terms for the monitor screen", "वे मॉनिटर स्क्रीन के लिए एक ही नाम हैं", "તેઓ મોનિટર સ્ક્રીન માટેના એક જ નામ છે"),
                LocalizedText("CPU is external; Cabinet is internal", "सीपीयू बाहरी है; कैबिनेट आंतरिक है", "CPU બહાર છે; કેબિનેટ અંદર છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The CPU is the silicon microprocessor chip seated on the motherboard socket, whereas the Cabinet is the external metal chassis housing all internal parts.",
                hi = "सीपीयू मदरबोर्ड सॉकेट में स्थित सिलिकॉन माइक्रोप्रोसेसर चिप है, जबकि कैबिनेट सभी आंतरिक घटकों को सुरक्षित रखने वाला बाहरी धातु का बॉक्स है।",
                gu = "CPU એ મધરબોર્ડ સોકેટમાં બેસતી સિલિકોન ચિપ છે, જ્યારે કેબિનેટ એ તમામ પાર્ટ્સને સાચવતું બહારનું મેટલ બોક્સ છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 1,
            question = LocalizedText(
                en = "What does SMPS stand for in desktop computer architecture?",
                hi = "डेस्कटॉप कंप्यूटर आर्किटेक्चर में SMPS का पूर्ण रूप क्या है?",
                gu = "ડેસ્કટોપ કોમ્પ્યુટર આર્કિટેક્ચરમાં SMPS નું પૂરું નામ શું છે?"
            ),
            options = listOf(
                LocalizedText("System Main Power Switch", "सिस्टम मेन पावर स्विच", "સિસ્ટમ મેઇન પાવર સ્વીચ"),
                LocalizedText("Switched Mode Power Supply", "स्विच्ड मोड पावर सप्लाई (Switched Mode Power Supply)", "સ્વિચ્ડ મોડ પાવર સપ્લાય (Switched Mode Power Supply)"),
                LocalizedText("Static Memory Processing Unit", "स्टैटिक मेमोरी प्रोसेसिंग यूनिट", "સ્ટેટિક મેમરી પ્રોસેસિંગ યુનિટ"),
                LocalizedText("Serial Motherboard Power Sensor", "सीरियल मदरबोर्ड पावर सेंसर", "સીરીયલ મધરબોર્ડ પાવર સેન્સર")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "SMPS stands for Switched Mode Power Supply, converting 230V AC mains into low-voltage DC (+12V, +5V, +3.3V).",
                hi = "SMPS का अर्थ Switched Mode Power Supply है, जो 230V AC को +12V, +5V और +3.3V DC वोल्टेज में बदलता है।",
                gu = "SMPS એટલે Switched Mode Power Supply, જે 230V AC મેઇન્સને નિયંત્રિત DC (+12V, +5V, +3.3V) માં ફેરવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 1,
            question = LocalizedText(
                en = "Why is opening the internal metal casing of an SMPS strictly dangerous?",
                hi = "एसएमपीएस के आंतरिक धातु आवरण को खोलना अत्यधिक खतरनाक क्यों है?",
                gu = "SMPS ના આંતરિક મેટલ કવરને ખોલવું શા માટે અત્યંત જોખમી છે?"
            ),
            options = listOf(
                LocalizedText("It will leak radioactive toxic gas", "इससे रेडियोधर्मी गैस लीक होगी", "તેમાંથી રેડિયોએક્ટિવ ગેસ નીકળશે"),
                LocalizedText("Internal capacitors hold lethal high-voltage charges even after disconnecting power", "बिजली बंद करने पर भी आंतरिक कैपेसिटर में जानलेवा उच्च वोल्टेज रहता है", "અનપ્લગ કર્યા પછી પણ અંદરના કેપેસિટર્સમાં જીવલેણ હાઇ-વોલ્ટેજ સંગ્રહાયેલો રહે છે"),
                LocalizedText("It will immediately erase hard drive data", "यह तुरंत हार्ड डिस्क का डेटा मिटा देगा", "તે તરત જ હાર્ડ ડિસ્કનો ડેટા ભૂંસી નાખશે"),
                LocalizedText("The cooling fan will explode", "कूलिंग पंखा फट जाएगा", "કૂલિંગ ફેન બ્લાસ્ટ થશે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Electrolytic capacitors inside the SMPS retain dangerous voltages up to 400V DC long after the power cord is unplugged, presenting fatal shock hazards.",
                hi = "एसएमपीएस के अंदर बड़े कैपेसिटर प्लग निकालने के बाद भी 400V तक का घातक डीसी करंट स्टोर रखते हैं, जिससे जानलेवा बिजली का झटका लग सकता है।",
                gu = "SMPS અંદરના મોટા કેપેસિટર્સ અનપ્લગ હોય તો પણ 400V DC સુધીનો જીવલેણ કરંટ સાચવી રાખે છે, જેથી જીવલેણ શોક લાગી શકે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 1,
            question = LocalizedText(
                en = "Which storage technology has no mechanical moving parts and stores data on electronic NAND flash chips?",
                hi = "किस स्टोरेज तकनीक में कोई यांत्रिक गतिमान भाग नहीं होता और डेटा इलेक्ट्रॉनिक नंद फ्लैश चिप्स पर स्टोर होता है?",
                gu = "કઈ સ્ટોરેજ ટેકનોલોજીમાં કોઈ મિકેનિકલ મુવિંગ પાર્ટ્સ નથી હોતા અને ડેટા NAND ફ્લેશ ચિપ્સ પર સ્ટોર થાય છે?"
            ),
            options = listOf(
                LocalizedText("HDD (Hard Disk Drive)", "हार्ड डिस्क ड्राइव (HDD)", "હાર્ડ ડિસ્ક ડ્રાઇવ (HDD)"),
                LocalizedText("Floppy Diskette", "फ्लॉपी डिस्केट", "ફ્લોપી ડિસ્કેટ"),
                LocalizedText("SSD (Solid State Drive)", "सॉलिड स्टेट ड्राइव (SSD)", "સોલિડ સ્ટેટ ડ્રાઇવ (SSD)"),
                LocalizedText("Optical Compact Disc (CD)", "ऑप्टिकल कॉम्पैक्ट डिस्क (CD)", "ઓપ્ટિકલ કોમ્પેક્ટ ડિસ્ક (CD)")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "Solid State Drives (SSDs) use non-volatile solid-state NAND flash memory without spinning platters or moving read/write heads.",
                hi = "एसएसडी (SSD) बिना किसी घूमने वाली प्लेट या हेड के गैर-वाष्पशील नंद फ्लैश मेमोरी पर डेटा स्टोर करती है।",
                gu = "SSD મુવિંગ પાર્ટ્સ વગર સોલિડ-સ્ટેટ NAND ફ્લેશ મેમરી વાપરે છે જેથી તે અવાજરહિત અને ખૂબ જ ઝડપી છે."
            )
        ),
        PracticalQuizQuestion(
            id = 5,
            topicId = 1,
            question = LocalizedText(
                en = "What is the primary function of the 3V CR2032 coin battery on the motherboard?",
                hi = "मदरबोर्ड पर 3V CR2032 कॉइन सेल का मुख्य कार्य क्या है?",
                gu = "મધરબોર્ડ પર 3V CR2032 સિક્કા જેવી બેટરીનું મુખ્ય કાર્ય શું છે?"
            ),
            options = listOf(
                LocalizedText("Power the main CPU during intense gaming", "गेमिंग के दौरान मुख्य सीपीयू को बिजली देना", "ગેમિંગ વખતે CPU ને પાવર આપવો"),
                LocalizedText("Keep Real-Time Clock running and preserve BIOS/UEFI settings when PC is off", "कंप्यूटर बंद होने पर रियल-टाइम क्लॉक और बायोस सेटिंग्स को सुरक्षित रखना", "PC બંધ હોય ત્યારે ઘડિયાળ અને BIOS સેટિંગ્સ સાચવી રાખવા"),
                LocalizedText("Recharge the monitor screen", "मॉनिटर स्क्रीन को रिचार्ज करना", "મોનિટર સ્ક્રીન રિચાર્જ કરવી"),
                LocalizedText("Provide internet connectivity", "इंटरनेट कनेक्टिविटी प्रदान करना", "ઇન્ટરનેટ કનેક્ટિવિટી આપવી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The CMOS battery powers the Real-Time Clock (RTC) chip and maintains customized BIOS settings when the PC is disconnected from AC power.",
                hi = "सीएमओएस बैटरी कंप्यूटर बंद होने पर भी रियल-टाइम क्लॉक (RTC) को चालू रखती है और बायोस सेटिंग्स को सुरक्षित रखती है।",
                gu = "CMOS બેટરી રીઅલ-ટાઇમ ક્લોક ચાલુ રાખે છે અને પાવર બંધ હોય ત્યારે BIOS ના સેટિંગ્સ જાળવી રાખે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 1,
            question = LocalizedText(
                en = "What is the key purpose of the physical notch on a RAM DIMM module?",
                hi = "रैम डिम (RAM DIMM) मॉड्यूल पर बने खांचे (Notch) का क्या उद्देश्य है?",
                gu = "RAM DIMM મોડ્યુલ પરના ખાંચા (Notch) નો શો હેતુ છે?"
            ),
            options = listOf(
                LocalizedText("To allow cooling air to flow through the stick", "स्टिक से हवा गुजरने की अनुमति देना", "હવા પસાર થવા દેવા માટે"),
                LocalizedText("To prevent reverse insertion and stop incompatible DDR generations from fitting", "उल्टा लगने से रोकना और असंगत डीडीआर पीढ़ी को गलत स्लॉट में लगने से बचाना", "ઊંધી દિશામાં બેસતા રોકવા અને અસંગત DDR પેઢીને ખોટા સ્લોટમાં ફિટ થતી અટકાવવા"),
                LocalizedText("To hold memory chips in place with glue", "गोंद से मेमोरी चिप्स को चिपकाए रखना", "મેમરી ચિપ્સ ચોંટાડી રાખવા માટે"),
                LocalizedText("To generate wireless Wi-Fi signals", "वायरलेस वाई-फाई सिग्नल उत्पन्न करना", "વાઇ-ફાઇ સિગ્નલ ઉત્પન્ન કરવા માટે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The key notch ensures proper pin orientation and prevents physically inserting the wrong DDR standard (e.g., DDR4 into DDR5).",
                hi = "की-नॉच सुनिश्चित करता है कि रैम सही दिशा में लगे और गलत पीढ़ी (जैसे DDR4 को DDR5 में) की रैम को गलत स्लॉट में लगने से रोकता है।",
                gu = "કી નોચ સાચી દિશા જાળવે છે અને ખોટી પેઢીની રેમને ખોટા સ્લોટમાં બેસતા અટકાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 7,
            topicId = 1,
            question = LocalizedText(
                en = "Which slot on the motherboard provides the highest data bandwidth for discrete Graphics Cards?",
                hi = "मदरबोर्ड का कौन सा स्लॉट समर्पित ग्राफिक्स कार्ड के लिए उच्चतम डेटा बैंडविड्थ प्रदान करता है?",
                gu = "મધરબોર્ડનો કયો સ્લોટ ગ્રાફિક્સ કાર્ડ માટે સૌથી વધુ ડેટા બેન્ડવિડ્થ આપે છે?"
            ),
            options = listOf(
                LocalizedText("PCI Express x16 (PCIe x16)", "पीसीआई एक्सप्रेस x16 (PCIe x16)", "PCI Express x16 (PCIe x16)"),
                LocalizedText("SATA III 7-Pin", "साटा III 7-पिन", "SATA III 7-પિન"),
                LocalizedText("USB 2.0 Internal Header", "यूएसबी 2.0 हेडर", "USB 2.0 ઇન્ટરનલ હેડર"),
                LocalizedText("Front Panel HD Audio Header", "फ्रंट पैनल एचडी ऑडियो हेडर", "ફ્રન્ટ પેનલ HD ઓડિયો હેડર")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The PCIe x16 expansion slot features 16 high-speed serial lanes connected directly to the CPU for maximum graphics card throughput.",
                hi = "PCIe x16 स्लॉट में 16 हाई-स्पीड डेटा लेन होती हैं जो अधिकतम ग्राफिक्स थ्रूपुट के लिए सीधे सीपीयू से जुड़ी होती हैं।",
                gu = "PCIe x16 સ્લોટ 16 હાઇ-સ્પીડ ડેટા લેન્સ ધરાવે છે જે મહત્તમ ગ્રાફિક્સ સ્પીડ માટે સીધા CPU સાથે જોડાયેલા હોય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 1,
            question = LocalizedText(
                en = "What is the primary role of a thermal compound (thermal paste) applied on the CPU?",
                hi = "सीपीयू पर लगाए जाने वाले थर्मल पेस्ट (कंपाउंड) की मुख्य भूमिका क्या है?",
                gu = "CPU પર લગાવવામાં આવતી થર્મલ પેસ્ટની મુખ્ય ભૂમિકા શું છે?"
            ),
            options = listOf(
                LocalizedText("Glue the CPU permanently into its socket", "सीपीयू को हमेशा के लिए सॉकेट में चिपकाना", "CPU ને સોકેટમાં કાયમ માટે ચોંટાડી દેવું"),
                LocalizedText("Fill microscopic air voids between the CPU lid and heatsink to maximize heat conduction", "सीपीयू और हीटसिंक के बीच की सूक्ष्म हवा को भरकर ऊष्मा चालन को अधिकतम करना", "CPU અને હીટસિંક વચ્ચેની હવા દૂર કરી હીટ કંડક્શન મહત્તમ કરવું"),
                LocalizedText("Insulate the processor from electrical ground", "प्रोसेसर को अर्थिंग से इंसुलेट करना", "પ્રોસેસરને ઇન્સ્યુલેટ કરવું"),
                LocalizedText("Increase CPU clock speed automatically", "सीपीयू क्लॉक स्पीड को स्वचालित रूप से बढ़ाना", "CPU સ્પીડ આપમેળે વધારવી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Air is a poor heat conductor. Thermal paste displaces trapped microscopic air pockets between the CPU heat spreader and heat sink base.",
                hi = "हवा ऊष्मा की कुचालक है। थर्मल पेस्ट सीपीयू और हीटसिंक के बीच के सूक्ष्म रिक्त स्थानों को भरकर गर्मी को तेजी से स्थानांतरित करता है।",
                gu = "હવા ગરમીની મંદ વાહક છે. થર્મલ પેસ્ટ CPU અને હીટસિંક વચ્ચેની હવા હટાવી ગરમીનું ઝડપી વહન કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 9,
            topicId = 1,
            question = LocalizedText(
                en = "Which cable interface transmits both uncompressed high-definition digital video and multi-channel audio to the monitor?",
                hi = "कौन सा केबल इंटरफेस मॉनिटर को असंपीड़ित हाई-डेफिनिशन डिजिटल वीडियो और ऑडियो दोनों प्रसारित करता है?",
                gu = "કયો કેબલ ઇન્ટરફેસ મોનિટરને હાઇ-ડેફિનેશન ડિજિટલ વિડીયો અને ઓડિયો બંને એકસાથે પહોંચાડે છે?"
            ),
            options = listOf(
                LocalizedText("Legacy 15-pin D-Sub VGA", "पुराना 15-पिन वीजीए (VGA)", "જૂનો 15-પિન VGA"),
                LocalizedText("HDMI (High-Definition Multimedia Interface)", "एचडीएमआई (HDMI)", "HDMI (High-Definition Multimedia Interface)"),
                LocalizedText("SATA Data Cable", "साटा डेटा केबल", "SATA ડેટા કેબલ"),
                LocalizedText("PS/2 Port", "पीएस/2 पोर्ट", "PS/2 પોર્ટ")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "HDMI carries pure digital video signals alongside multi-channel digital audio over a single unified cable.",
                hi = "HDMI एक ही केबल पर डिजिटल वीडियो और मल्टी-चैनल डिजिटल ऑडियो दोनों को प्रसारित करता है।",
                gu = "HDMI એક જ કેબલ દ્વારા શુદ્ધ ડિજિટલ વિડીયો અને મલ્ટી-ચેનલ ઓડિયો બંને પહોંચાડે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 1,
            question = LocalizedText(
                en = "What type of printer uses a laser beam, electrostatic drum, and dry toner powder for fast text documents?",
                hi = "कौन सा प्रिंटर तेज टेक्स्ट प्रिंटिंग के लिए लेजर बीम, इलेक्ट्रोस्टैटिक ड्रम और सूखे टोनर पाउडर का उपयोग करता है?",
                gu = "કયું પ્રિન્ટર ઝડપી ટેક્સ્ટ પ્રિન્ટિંગ માટે લેસર બીમ, ઇલેક્ટ્રોસ્ટેટિક ડ્રમ અને સૂકા ટોનર પાઉડરનો ઉપયોગ કરે છે?"
            ),
            options = listOf(
                LocalizedText("Dot Matrix Printer", "डॉट मैट्रिक्स प्रिंटर", "ડોટ મેટ્રિક્સ પ્રિન્ટર"),
                LocalizedText("Laser Printer", "लेजर प्रिंटर (Laser Printer)", "લેસર પ્રિન્ટર (Laser Printer)"),
                LocalizedText("Thermal Receipt Printer", "थर्मल प्रिंटर", "થર્મલ પ્રિન્ટર"),
                LocalizedText("Inkjet Cartridge Printer", "इंकजेट प्रिंटर", "ઇંકજેટ પ્રિન્ટર")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Laser printers utilize electrostatic xerographic drums fused with dry toner powder using heated rollers to produce fast, high-quality pages.",
                hi = "लेजर प्रिंटर तेजी से उच्च गुणवत्ता वाले दस्तावेज छापने के लिए इलेक्ट्रोस्टैटिक ड्रम और सूखे टोनर का उपयोग करता है।",
                gu = "લેસર પ્રિન્ટર ઝડપી અને ઉચ્ચ ગુણવત્તાવાળા દસ્તાવેજો પ્રિન્ટ કરવા ડ્રમ અને ટોનર પાઉડરનો ઉપયોગ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 1,
            question = LocalizedText(
                en = "How many keys are standard on a full-size desktop keyboard with a dedicated numeric keypad?",
                hi = "समर्पित संख्यात्मक कीपैड वाले एक पूर्ण आकार के डेस्कटॉप कीबोर्ड में मानक रूप से कितनी कुंजियाँ होती हैं?",
                gu = "ન્યુમેરિક કીપેડ સાથેના સ્ટાન્ડર્ડ ડેસ્કટોપ કીબોર્ડમાં સામાન્ય રીતે કેટલી કીઝ હોય છે?"
            ),
            options = listOf(
                LocalizedText("54 Keys", "54 कुंजियाँ", "54 કીઝ"),
                LocalizedText("84 Keys", "84 कुंजियाँ", "84 કીઝ"),
                LocalizedText("104 Keys", "104 कुंजियाँ (104 Keys)", "104 કીઝ (104 Keys)"),
                LocalizedText("256 Keys", "256 कुंजियाँ", "256 કીઝ")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "Standard full-size desktop keyboards have 104 keys including typing keys, F1-F12 function keys, arrow clusters, and a 17-key numeric pad.",
                hi = "मानक पूर्ण आकार के डेस्कटॉप कीबोर्ड में 104 कुंजियाँ होती हैं, जिसमें टाइपिंग की, F1-F12 फंक्शन की और 17 कुंजियों वाला न्यूमेरिक पैડ शामिल है।",
                gu = "સ્ટાન્ડર્ડ ફુલ સાઈઝ ડેસ્કટોપ કીબોર્ડમાં ટાઇપિંગ, ફંક્શન કીઝ અને 17 કીના ન્યુમેરિક પેડ સહિત 104 કી હોય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 1,
            question = LocalizedText(
                en = "What is the primary function of a UPS during an unexpected grid power blackout?",
                hi = "अचानक बिजली गुल होने पर यूपीएस (UPS) का प्राथमिक कार्य क्या होता है?",
                gu = "અચાનક વીજળી જતી રહે ત્યારે UPS નું મુખ્ય કાર્ય શું હોય છે?"
            ),
            options = listOf(
                LocalizedText("Speed up operating system calculations", "ऑपरेटिंग सिस्टम गणना को तेज करना", "ઓપરેટિંગ સિસ્ટમની ગણતરી ઝડપી કરવી"),
                LocalizedText("Supply battery backup power allowing users time to save files and safely shut down", "बैटरी बैकअप बिजली देना जिससे फाइलों को सेव कर सुरक्षित शटडाउन किया जा सके", "બેટરી બેકઅપ આપવું જેથી ફાઈલો સેવ કરી PC સુરક્ષિત બંધ કરી શકાય"),
                LocalizedText("Cool down the cabinet fans", "कैबिनेट के पंखों को ठंडा करना", "કેબિનેટના પંખા ઠંડા કરવા"),
                LocalizedText("Clean computer viruses automatically", "कंप्यूटर वायरस को स्वचालित रूप से हटाना", "વાઈરસ આપમેળે દૂર કરવા")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The UPS provides immediate battery backup power to prevent data loss and Windows corruption, while also filtering electrical surges.",
                hi = "यूपीएस डेटा हानि और विंडोज करप्शन को रोकने के लिए तुरंत बैटरी बैकअप देता है और वोल्टेज के झटकों से बचाता है।",
                gu = "UPS ડેટા લોસ અટકાવવા તરત બેટરી બેકઅપ આપે છે જેથી ફાઈલો સેવ કરી શકાય અને પાવર સર્જથી રક્ષણ મળે છે."
            )
        ),

        // ================= TOPIC 2 QUESTIONS (13 to 24) =================
        PracticalQuizQuestion(
            id = 13,
            topicId = 2,
            question = LocalizedText(
                en = "What does ZIF stand for when seating a processor into the CPU socket?",
                hi = "प्रोसेसर को सीपीयू सॉकेट में लगाते समय ZIF का क्या अर्थ होता है?",
                gu = "પ્રોસેસરને CPU સોકેટમાં બેસાડતી વખતે ZIF નો શો અર્થ થાય છે?"
            ),
            options = listOf(
                LocalizedText("Zero Insertion Force", "जीरो इंसर्शन फोर्स (Zero Insertion Force)", "ઝીરો ઇન્સર્શન ફોર્સ (Zero Insertion Force)"),
                LocalizedText("Zone Interface Frequency", "ज़ोन इंटरफ़ेस फ़्रीक्वेंसी", "ઝોન ઇન્ટરફેસ ફ્રિક્વન્સી"),
                LocalizedText("Zinc Insulated Fastener", "ज़िंक इंसुलेटेड फास्टनर", "ઝિંક ઇન્સ્યુલેટેડ ફાસ્ટનર"),
                LocalizedText("Zero Impedance Fuse", "ज़ीरो इम्पीडेंस फ्यूज", "ઝીરો ઇમ્પીડન્સ ફ્યુઝ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Zero Insertion Force (ZIF) means no downward pressure should be exerted; when correctly aligned with pin 1, the CPU drops in freely.",
                hi = "Zero Insertion Force (ZIF) का अर्थ है कि कोई दबाव नहीं लगाना चाहिए; पिन 1 संरेखित होने पर सीपीयू अपने आप सॉकेट में बैठ जाता है।",
                gu = "Zero Insertion Force (ZIF) એટલે કોઈ વધારાનું બળ વાપર્યા વગર સાચી દિશામાં CPU આપમેળે સોકેટમાં બેસી જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 14,
            topicId = 2,
            question = LocalizedText(
                en = "Why must brass standoffs be installed between the motherboard and the metal cabinet chassis?",
                hi = "मदरबोर्ड और धातु के कैबिनेट चेसिस के बीच ब्रास स्टैंडऑफ्स लगाना क्यों अनिवार्य है?",
                gu = "મધરબોર્ડ અને મેટલ કેબિનેટ બોડી વચ્ચે બ્રાસ સ્ટેન્ડઓફ્સ લગાવવા શા માટે અનિવાર્ય છે?"
            ),
            options = listOf(
                LocalizedText("To make the computer heavier so it won't slide", "कंप्यूटर को भारी बनाने के लिए ताकि वह खिसके नहीं", "કોમ્પ્યુટરને વજનદાર બનાવવા માટે"),
                LocalizedText("To prevent electrical short-circuits between soldered motherboard contacts and the conductive metal chassis", "मदरबोर्ड के सोल्डर संपर्कों और प्रवाहकीय धातु कैबिनेट के बीच शॉर्ट-सर्किट को रोकने के लिए", "મધરબોર્ડના સોલ્ડરિંગ સંપર્કો અને મેટલ કેબિનેટ વચ્ચે શોર્ટ સર્કિટ રોકવા માટે"),
                LocalizedText("To supply 12V direct current through the screws", "स्क्रू के माध्यम से 12V डीसी करंट प्रवाहित करने के लिए", "સ્ક્રૂ દ્વારા કરંટ આપવા માટે"),
                LocalizedText("To convert analog signals into digital signals", "एनालॉग सिग्नलों को डिजिटल में बदलने के लिए", "એનાલોગ સિગ્નલને ડિજિટલમાં ફેરવવા માટે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Brass standoffs elevate the delicate conductive underside of the motherboard away from the metal chassis, preventing catastrophic short-circuits.",
                hi = "ब्रास स्टैंडऑफ्स मदरबोर्ड को धातु की बॉडी से 6 मिमी ऊपर रखते हैं जिससे धातु से छूकर होने वाले शॉर्ट-सर्किट रुकते हैं।",
                gu = "બ્રાસ સ્ટેન્ડઓફ્સ મધરબોર્ડને મેટલ ચેસિસથી 6mm ઊંચું રાખી શોર્ટ સર્કિટથી સુરક્ષિત રાખે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 15,
            topicId = 2,
            question = LocalizedText(
                en = "What does a single short beep during initial startup Power-On Self-Test (POST) mean?",
                hi = "प्रारंभिक स्टार्टअप पावर-ऑन सेल्फ-टेस्ट (POST) के दौरान एक छोटी बीप का क्या अर्थ होता है?",
                gu = "સ્ટાર્ટઅપ વખતે Power-On Self-Test (POST) દરમિયાન વાગતી એક શોર્ટ બીપનો શો અર્થ થાય છે?"
            ),
            options = listOf(
                LocalizedText("The CPU has severely overheated", "सीपीयू अत्यधिक गर्म हो गया है", "CPU ખૂબ ગરમ થઈ ગયું છે"),
                LocalizedText("POST completed successfully and core hardware passed diagnostics", "पोस्ट सफलतापूर्वक पूरा हुआ और सभी मुख्य हार्डवेयर सामान्य हैं", "POST સફળતાપૂર્વક પૂરું થયું અને તમામ મુખ્ય હાર્ડવેર બરાબર છે"),
                LocalizedText("The hard drive has failed completely", "हार्ड ड्राइव पूरी तरह खराब हो चुकी है", "હાર્ડ ડ્રાઇવ ફેલ થઈ ગઈ છે"),
                LocalizedText("The operating system has been deleted", "ऑपरेटिंग सिस्टम हट चुका है", "ઓપરેટિંગ સિસ્ટમ ડીલીટ થઈ ગઈ છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "A single short beep from the internal motherboard buzzer confirms that POST passed with no fatal hardware errors detected.",
                hi = "मदरबोर्ड के आंतरिक बजर से एक छोटी बीप यह पुष्टि करती है कि पोस्ट सफल हुआ और कोई हार्डवेयर त्रुटि नहीं पाई गई।",
                gu = "એક ટૂંકી બીપ પુષ્ટિ કરે છે કે POST સફળતાપૂર્વક પાસ થઈ ગયું છે અને સિસ્ટમમાં કોઈ ખામી નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 16,
            topicId = 2,
            question = LocalizedText(
                en = "Which front panel header cables must strictly follow positive (+) and negative (-) polarity?",
                hi = "फ्रंट पैनल के किन केबलों को धनात्मक (+) और ऋणात्मक (-) ध्रुवता के अनुसार लगाना अनिवार्य है?",
                gu = "ફ્રન્ટ પેનલના કયા વાયરોને (+) અને (-) પોલારિટી મુજબ જોડવા અનિવાર્ય છે?"
            ),
            options = listOf(
                LocalizedText("Power Switch and Reset Switch", "पावर स्विच और रीसेट स्विच", "પાવર સ્વીચ અને રિસેટ સ્વીચ"),
                LocalizedText("Power LED and HDD Activity LED", "पावर एलईडी और एचडीडी एलईडी (Power LED & HDD LED)", "પાવર એલઇડી અને HDD એલઇડી (Power LED & HDD LED)"),
                LocalizedText("SATA Data Cables", "साटा डेटा केबल", "SATA ડેટા કેબલ્સ"),
                LocalizedText("Motherboard Mounting Screws", "मदरबोर्ड माउंटिंग स्क्रू", "મધરબોર્ડ માઉન્ટિંગ સ્ક્રૂ")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "LEDs are diodes that only conduct current in forward bias; reversing polarity prevents them from lighting up. Switches have no polarity.",
                hi = "एलईडी डायोड होते हैं जो केवल एक दिशा में करंट प्रवाहित करते हैं; उलटा लगाने पर वे नहीं जलेंगे। स्विच में पोलारिटी नहीं होती।",
                gu = "LED ડાયોડ હોવાથી માત્ર એક જ દિશામાં કરંટ વહેવા દે છે જેથી (+) અને (-) સાચી દિશામાં હોવા જરૂરી છે. સ્વીચમાં પોલારિટી હોતી નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 17,
            topicId = 2,
            question = LocalizedText(
                en = "How much thermal conductive paste should typically be applied to the center of a desktop CPU lid?",
                hi = "डेस्कटॉप सीपीयू के केंद्र में सामान्यतः कितनी थर्मल पेस्ट लगाई जानी चाहिए?",
                gu = "ડેસ્કટોપ CPU ના સેન્ટરમાં સામાન્ય રીતે કેટલી થર્મલ પેસ્ટ લગાવવી જોઈએ?"
            ),
            options = listOf(
                LocalizedText("The entire tube (at least 20 grams)", "पूरी ट्यूब (कम से कम 20 ग्राम)", "આખી ટ્યુબ (ઓછામાં ઓછી 20 ગ્રામ)"),
                LocalizedText("A small pea-sized dot (approx. 4 mm diameter)", "मटर के दाने जितना छोटा बिंदु (लगभग 4 मिमी)", "વટાણાના દાણા જેટલી નાની બુંદ (લગભગ 4mm)"),
                LocalizedText("Zero paste is needed", "पेस्ट की बिल्कुल आवश्यकता नहीं होती", "થર્મલ પેસ્ટની કોઈ જરૂર નથી"),
                LocalizedText("Cover the entire motherboard surface", "पूरे मदरबोर्ड की सतह को ढक देना चाहिए", "આખા મધરબોર્ડ પર ચોપડી દેવી જોઈએ")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "A pea-sized bead (~4mm) at the center spreads out uniformly under heatsink mounting pressure without spilling over socket pins.",
                hi = "केंद्र में मटर के दाने जितना (~4mm) पेस्ट हीटसिंक के दबाव में किनारों से बाहर गिरे बिना समान रूप से फैल जाता है।",
                gu = "કેન્દ્રમાં વટાણાના દાણા જેટલી (4mm) પેસ્ટ મૂકવાથી હીટસિંકના દબાણથી તે સરખી રીતે ફેલાઈ જાય છે અને સોકેટમાં ઢોળાતી નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 18,
            topicId = 2,
            question = LocalizedText(
                en = "Where is the best place to assemble the CPU, Heatsink, and RAM modules?",
                hi = "सीपीयू, हीटसिंक और रैम मॉड्यूल को असेंबल करने के लिए सबसे उपयुक्त स्थान कौन सा है?",
                gu = "CPU, હીટસિંક અને RAM મોડ્યુલ ફિટ કરવા માટે સૌથી યોગ્ય જગ્યા કઈ છે?"
            ),
            options = listOf(
                LocalizedText("Deep inside the cabinet while power is switched on", "पावर ऑन रहते हुए कैबिनेट के अंदर", "પાવર ચાલુ રાખી કેબિનેટની અંદર"),
                LocalizedText("Outside the cabinet, placing the motherboard on its non-conductive cardboard box", "कैबिनेट के बाहर, मदरबोर्ड को उसके गैर-चालक कार्डबोर्ड बॉक्स पर रखकर", "કેબિનેટ બહાર, મધરબોર્ડને તેના નોન-કંડક્ટિવ બોક્સ પર મૂકીને"),
                LocalizedText("On a wet steel table", "गीली स्टील की मेज पर", "ભીના સ્ટીલના ટેબલ પર"),
                LocalizedText("Inside the SMPS box", "एसएमपीएस बॉक्स के अंदर", "SMPS બોક્સની અંદર")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Assembling CPU, Heatsink, and RAM outside the case on the motherboard packaging provides clear visibility and prevents bending pins.",
                hi = "कैबिनेट के बाहर मदरबोर्ड बॉक्स पर सीपीयू, हीटसिंक और रैम लगाने से पर्याप्त जगह मिलती है और पिन मुड़ने का खतरा नहीं रहता।",
                gu = "કેબિનેટ બહાર મધરબોર્ડ બોક્સ પર આ પાર્ટ્સ બેસાડવાથી સરળતાથી કામ થાય છે અને પિન્સ વળી જવાનું જોખમ રહેતું નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 19,
            topicId = 2,
            question = LocalizedText(
                en = "Which primary power connector supplies main power from the SMPS to the motherboard?",
                hi = "एसएमपीएस से मदरबोर्ड को मुख्य विद्युत आपूर्ति करने वाला प्राथमिक पावर कनेक्टर कौन सा है?",
                gu = "SMPS માંથી મધરબોર્ડને મુખ્ય પાવર આપતો મેઇન કનેક્ટર કયો છે?"
            ),
            options = listOf(
                LocalizedText("24-Pin ATX Main Power Connector", "24-पिन मुख्य एटीएक्स पावर कनेक्टर (24-Pin ATX)", "24-પિન મુખ્ય ATX પાવર કનેક્ટર (24-Pin ATX)"),
                LocalizedText("4-Pin Molex Fan Plug", "4-पिन मोलेक्स प्लग", "4-પિન મોલેક્સ પ્લગ"),
                LocalizedText("Audio 3.5mm Stereo Plug", "ऑडियो 3.5 मिमी प्लग", "ઓડિયો 3.5mm પ્લગ"),
                LocalizedText("VGA 15-Pin Connector", "वीजीए 15-पिन कनेक्टर", "VGA 15-પિન કનેક્ટર")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The wide 24-pin ATX connector delivers main system voltages (+12V, +5V, +3.3V, and 5V Standby) from the SMPS to the motherboard.",
                hi = "24-पिन एटीएक्स कनेक्टर एसएमपीएस से मदरबोर्ड को मुख्य सिस्टम वोल्टेज (+12V, +5V, +3.3V) प्रदान करता है।",
                gu = "24-પિન ATX કનેક્ટર SMPS માંથી મધરબોર્ડને મુખ્ય વોલ્ટેજ સપ્લાય પૂરો પાડે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 20,
            topicId = 2,
            question = LocalizedText(
                en = "Which key is most commonly pressed immediately after turning on a desktop computer to enter BIOS/UEFI setup?",
                hi = "डेस्कटॉप कंप्यूटर चालू करते ही बायोस/यूईएफआई (BIOS/UEFI) सेटअप में जाने के लिए आमतौर पर कौन सी कुंजी दबाई जाती है?",
                gu = "ડેસ્કટોપ કોમ્પ્યુટર ચાલુ કરતાં જ BIOS/UEFI સેટઅપમાં જવા માટે સામાન્ય રીતે કઈ કી દબાવવામાં આવે છે?"
            ),
            options = listOf(
                LocalizedText("Delete (Del) or F2 key", "डिलीट (Del) या F2 कुंजी (Delete or F2)", "Delete (Del) અથવા F2 કી (Delete or F2)"),
                LocalizedText("Spacebar key", "स्पेसबार कुंजी", "સ્પેસબાર કી"),
                LocalizedText("Caps Lock key", "कैप्स लॉक कुंजी", "કેપ્સ લોક કી"),
                LocalizedText("Shift + Backspace", "शिफ्ट + बैकस्पेस", "Shift + Backspace")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Pressing 'Delete' or 'F2' during initial POST opens the BIOS/UEFI firmware setup interface for hardware verification.",
                hi = "स्टार्टअप के दौरान 'Delete' या 'F2' दबाने से हार्डवेयर सत्यापन के लिए बायोस/यूईएफआई स्क्रीन खुलती है।",
                gu = "સ્ટાર્ટઅપ વખતે 'Delete' કે 'F2' કી દબાવવાથી હાર્ડવેર ચકાસવા માટે BIOS/UEFI સેટઅપ સ્ક્રીન ખૂલે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 21,
            topicId = 2,
            question = LocalizedText(
                en = "If a dedicated graphics card is installed, where MUST the monitor cable be connected?",
                hi = "यदि कंप्यूटर में अलग ग्राफिक्स कार्ड (GPU) लगा है, तो मॉनिटर केबल कहाँ जोड़ना अनिवार्य है?",
                gu = "જો કમ્પ્યુટરમાં ડેડિકેટેડ ગ્રાફિક્સ કાર્ડ (GPU) હોય, તો મોનિટર કેબલ ક્યાં જોડવો ફરજિયાત છે?"
            ),
            options = listOf(
                LocalizedText("Into the video output port of the discrete graphics card", "समर्पित ग्राफिक्स कार्ड के वीडियो पोर्ट में", "ડેડિકેટેડ ગ્રાફિક્સ કાર્ડના વિડીયો પોર્ટમાં"),
                LocalizedText("Into the motherboard video port", "मदरबोर्ड के वीडियो पोर्ट में", "મધરબોર્ડના વિડીયો પોર્ટમાં"),
                LocalizedText("Into the SMPS power outlet", "एसएमपीएस पावर आउटलेट में", "SMPS ના પાવર આઉટલેટમાં"),
                LocalizedText("Into the microphone pink jack", "माइक्रोफोन गुलाबी जैक में", "માઇક્રોફોનના ગુલાબી જેકમાં")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "When a discrete GPU is detected, the motherboard video outputs are automatically disabled. The display cable must connect to the GPU card.",
                hi = "अलग ग्राफिक्स कार्ड लगने पर मदरबोर्ड का वीडियो आउटपुट अपने आप बंद हो जाता है। मॉनिटर केबल को ग्राफिक्स कार्ड में ही लगाना चाहिए।",
                gu = "અલગ GPU લગાવતાં મધરબોર્ડનું વિડીયો આઉટપુટ બંધ થઈ જાય છે, જેથી મોનિટર કેબલ ગ્રાફિક્સ કાર્ડ સાથે જ જોડવો જોઈએ."
            )
        ),
        PracticalQuizQuestion(
            id = 22,
            topicId = 2,
            question = LocalizedText(
                en = "Why should students wear an anti-static ESD wrist strap when handling internal computer hardware?",
                hi = "आंतरिक कंप्यूटर हार्डवेयर को छूते समय छात्रों को एंटी-स्टैटिक ईएसडी रिस्ट स्ट्रैप क्यों पहनना चाहिए?",
                gu = "આંતરિક હાર્ડવેર પાર્ટ્સ અડતી વખતે વિદ્યાર્થીઓએ ESD રિસ્ટ સ્ટ્રેપ શા માટે પહેરવો જોઈએ?"
            ),
            options = listOf(
                LocalizedText("To keep their hands warm in cold weather", "हाथों को ठंड से बचाने के लिए", "હાથને ઠંડીથી બચાવવા"),
                LocalizedText("To safely drain body static electricity to ground and prevent destroying delicate microchip transistors", "शरीर के स्थैतिक बिजली को अर्थिंग में सुरक्षित भेजकर संवेदनशील माइक्रोचिप्स को नष्ट होने से बचाना", "શરીરના સ્ટેટિક ચાર્જને ગ્રાઉન્ડ કરી સંવેદનશીલ માઇક્રોચિપ ટ્રાન્ઝિસ્ટરને બળતા બચાવવા"),
                LocalizedText("To increase computer processing speed", "कंप्यूटर की गति बढ़ाने के लिए", "કોમ્પ્યુટરની સ્પીડ વધારવા"),
                LocalizedText("To connect directly to the internet", "सीधे इंटरनेट से जुड़ने के लिए", "ઇન્ટરનેટ સાથે કનેક્ટ થવા")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Static charges over 100V can permanently zap semiconductor junctions. Grounding through an ESD strap prevents electrostatic damage.",
                hi = "100V से अधिक का स्थैतिक करंट माइक्रोचिप्स को हमेशा के लिए जला सकता है। ईएसडी स्ट्रैप इस खतरे को समाप्त करता है।",
                gu = "100V થી વધુનો સ્ટેટિક કરંટ માઇક્રોચિપ્સને કાયમ માટે બાળી શકે છે. ESD સ્ટ્રેપ આ જોખમ નિવારે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 23,
            topicId = 2,
            question = LocalizedText(
                en = "What is the recommended normal CPU idle temperature in BIOS setup after proper heatsink and thermal paste installation?",
                hi = "उचित हीटसिंक और थर्मल पेस्ट लगाने के बाद बायोस सेटअप में सीपीयू का सामान्य आइडल तापमान कितना होना चाहिए?",
                gu = "યોગ્ય હીટસિંક અને થર્મલ પેસ્ટ લગાવ્યા પછી BIOS માં CPU નું સામાન્ય આઈડલ તાપમાન કેટલું હોવું જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Between 30°C and 45°C", "30°C से 45°C के बीच (Between 30°C and 45°C)", "30°C થી 45°C ની વચ્ચે (Between 30°C and 45°C)"),
                LocalizedText("Above 95°C", "95°C से ऊपर", "95°C થી ઉપર"),
                LocalizedText("Below -20°C freezing", "-20°C शून्य से नीचे", "-20°C માઇનસમાં"),
                LocalizedText("Exactly 150°C", "ठीक 150°C", "બરાબર 150°C")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "A properly seated heatsink with thermal paste keeps the CPU idle temperature steady between 30°C and 45°C in BIOS.",
                hi = "थर्मल पेस्ट के साथ सही ढंग से लगा हीटसिंक बायोस में सीपीयू का आइडल तापमान 30°C से 45°C के बीच बनाए रखता है।",
                gu = "યોગ્ય રીતે ફિટ થયેલ હીટસિંક અને થર્મલ પેસ્ટ BIOS માં CPU તાપમાન 30°C થી 45°C ની વચ્ચે સ્થિર રાખે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 24,
            topicId = 2,
            question = LocalizedText(
                en = "What happens if a RAM module is NOT pushed in firmly until both retention clips snap shut?",
                hi = "यदि रैम मॉड्यूल को दोनों रिटेंशन क्लिप्स बंद होने तक मजबूती से न दबाया जाए तो क्या होगा?",
                gu = "જો RAM મોડ્યુલને બંને લોકિંગ ક્લિપ્સ ક્લિક ન થાય ત્યાં સુધી બરાબર ન દબાવવામાં આવે તો શું થાય?"
            ),
            options = listOf(
                LocalizedText("The computer will boot normally without any issues", "कंप्यूटर बिना किसी समस्या के सामान्य रूप से बूट होगा", "કોમ્પ્યુટર કોઈપણ મુશ્કેલી વગર ચાલુ થશે"),
                LocalizedText("POST will fail, the computer will emit continuous memory error beeps, and no display will appear", "पोस्ट विफल हो जाएगा, लगातार मेमोरी बीप आएगी और स्क्रीन पर कोई डिस्प्ले नहीं आएगा", "POST ફેલ થશે, સતત મેમરી એરર બીપ વાગશે અને સ્ક્રીન પર કોઈ ડિસ્પ્લે નહીં આવે"),
                LocalizedText("The monitor will display twice as fast", "मॉनिटर दोगुनी गति से चलेगा", "મોનિટર બમણી ઝડપે ચાલશે"),
                LocalizedText("The keyboard keys will light up red", "कीबोर्ड की लाइट लाल हो जाएगी", "કીબોર્ડ લાલ લાઈટ કરશે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "A loose RAM stick results in memory initialization failure during POST, triggering continuous warning beeps and preventing display output.",
                hi = "ढीली रैम के कारण पोस्ट के दौरान मेमोरी एरर होती है, जिससे लगातार बीप की आवाज आती है और स्क्रीन पर डिस्प्ले नहीं आता।",
                gu = "ઢીલી રેમ રહેવાથી POST દરમિયાન મેમરી એરર થાય છે, સતત બીપ વાગે છે અને સ્ક્રીન પર ડિસ્પ્લે આવતો નથી."
            )
        )
    )

    fun getRandomQuizSession(count: Int = QUIZ_QUESTION_COUNT): List<PracticalQuizQuestion> {
        return questionBank.shuffled().take(count).withBalancedOptionDistribution()
    }

    fun getRandomQuiz(): List<PracticalQuizQuestion> = getRandomQuizSession()
}
