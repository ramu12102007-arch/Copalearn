package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter2Data {

    val chapterTitle = LocalizedText(
        en = "Chapter 2: Assemble a Desktop PC",
        hi = "अध्याय 2: डेस्कटॉप पीसी असेंबल करना (Assemble a Desktop PC)",
        gu = "પ્રકરણ 2: ડેસ્કટોપ પીસી એસેમ્બલ કરવું (Assemble a Desktop PC)"
    )

    val chapterSubtitle = LocalizedText(
        en = "Practical Lab Work: ITI Computer Operator & Programming Assistant",
        hi = "प्रैक्टिकल लैब कार्य: आईटीआई कंप्यूटर ऑपरेटर और प्रोग्रामिंग असिस्टेंट",
        gu = "પ્રેક્ટિકલ લેબ કાર્ય: આઈટીઆઈ કોમ્પ્યુટર ઓપરેટર અને પ્રોગ્રામિંગ આસિસ્ટન્ટ"
    )

    val topic1 = PracticalTopic(
        id = 1,
        topicNumber = "Topic 1",
        title = LocalizedText(
            en = "Identify computer peripherals and internal components of a desktop computer",
            hi = "कंप्यूटर बाह्य उपकरण (Peripherals) और आंतरिक घटकों की पहचान",
            gu = "કોમ્પ્યુટર પેરિફેરલ્સ અને આંતરિક ઘટકોની ઓળખ"
        ),
        shortDescription = LocalizedText(
            en = "Examine, identify, and understand internal hardware components and external peripherals of a desktop PC.",
            hi = "डेस्कटॉप पीसी के आंतरिक हार्डवेयर घटकों और बाहरी उपकरणों का निरीक्षण, पहचान और अध्ययन करें।",
            gu = "ડેસ્કટોપ પીસીના આંતરિક હાર્ડવેર ઘટકો અને બાહ્ય પેરિફેરલ્સનું નિરીક્ષણ, ઓળખ અને સમજ."
        ),
        aim = LocalizedText(
            en = "To identify, examine and describe all internal hardware components and external peripherals of a desktop computer system, noting their specifications, connectors, and primary functions.",
            hi = "डेस्कटॉप कंप्यूटर सिस्टम के सभी आंतरिक हार्डवेयर घटकों और बाहरी बाह्य उपकरणों की पहचान करना, उनका परीक्षण करना तथा उनके विनिर्देशों, कनेक्टर्स और मुख्य कार्यों का विवरण समझना।",
            gu = "ડેસ્કટોપ કોમ્પ્યુટર સિસ્ટમના તમામ આંતરિક હાર્ડવેર ઘટકો અને બાહ્ય પેરિફેરલ્સની ઓળખ કરવી, તેમના સ્પેસિફિકેશન, કનેક્ટર્સ અને મુખ્ય કાર્યો સમજવા."
        ),
        learningObjectives = listOf(
            LocalizedText(
                en = "Differentiate between the CPU (microprocessor silicon chip) and the CPU Box / Cabinet (system chassis).",
                hi = "सीपीयू (माइक्रोप्रोसेसर सिलिकॉन चिप) और सीपीयू बॉक्स / कैबिनेट (सिस्टम चेसिस) के बीच अंतर स्पष्ट रूप से समझना।",
                gu = "સીપીયુ (માઇક્રોપ્રોસેસર સિલિકોન ચિપ) અને સીપીયુ બોક્સ / કેબિનેટ (સિસ્ટમ ચેસિસ) વચ્ચેનો તફાવત સ્પષ્ટપણે સમજવો."
            ),
            LocalizedText(
                en = "Identify motherboard architecture: CPU socket, RAM DIMM slots, chipset, PCIe expansion slots, and SATA connectors.",
                hi = "मदरबोर्ड संरचना की पहचान करना: सीपीयू सॉकेट, रैम डिम स्लॉट, चिपसेट, पीसीआईई स्लॉट और साटा कनेक्टर्स।",
                gu = "મધરબોર્ડ આર્કિટેક્ચરની ઓળખ કરવી: સીપીયુ સોકેટ, રેમ સ્લોટ, ચિપસેટ, PCIe એક્સપાન્શન સ્લોટ અને સાટા કનેક્ટર્સ."
            ),
            LocalizedText(
                en = "Understand SMPS function, DC voltage rails (+12V, +5V, +3.3V), and safety rules regarding power supplies.",
                hi = "एसएमपीएस कार्य, डीसी वोल्टेज रेल (+12V, +5V, +3.3V) और बिजली आपूर्ति संबंधी सुरक्षा नियमों को समझना।",
                gu = "SMPS નું કાર્ય, DC વોલ્ટેજ (+12V, +5V, +3.3V) અને પાવર સપ્લાય સંબંધિત સલામતીના નિયમો સમજવા."
            ),
            LocalizedText(
                en = "Compare mechanical HDDs and solid-state SSDs in terms of speed, durability, interfaces, and architecture.",
                hi = "गति, स्थायित्व, इंटरफेस और आर्किटेक्चर के संदर्भ में मैकेनिकल एचडीडी और सॉलिड-स्टेट एसएसडी की तुलना करना।",
                gu = "સ્પીડ, ડ્યુરેબિલિટી, ઇન્ટરફેસ અને આર્કિટેક્ચરની દ્રષ્ટિએ મિકેનિકલ HDD અને સોલિડ-સ્ટેટ SSD ની સરખામણી કરવી."
            ),
            LocalizedText(
                en = "Identify input/output peripherals: Monitor, Keyboard, Mouse, Speakers, Printer, Scanner, Webcam, and UPS.",
                hi = "इनपुट/आउटपुट बाह्य उपकरणों की पहचान करना: मॉनिटर, कीबोर्ड, माउस, स्पीकर, प्रिंटर, स्कैनर, वेबकैम और यूपीएस।",
                gu = "ઇનપુટ/આઉટપુટ પેરિફેરલ્સની ઓળખ કરવી: મોનિટર, કીબોર્ડ, માઉસ, સ્પીકર્સ, પ્રિન્ટર, સ્કેનર, વેબકેમ અને યુપીએસ."
            )
        ),
        requirements = listOf(
            LocalizedText("Desktop computer cabinet with opened side panel", "खुले साइड पैनल वाला डेस्कटॉप कंप्यूटर कैबिनेट", "ઓપન કરેલ સાઈડ પેનલ વાળું ડેસ્કટોપ કેબિનેટ"),
            LocalizedText("Microprocessor (Intel / AMD CPU) with protective socket cover", "माइक्रोप्रोसेसर (इंटेल / एएमडी सीपीयू)", "માઇક્રોપ્રોસેસર (ઇન્ટેલ / એએમડી સીપીયુ)"),
            LocalizedText("ATX / Micro-ATX Motherboard with manual", "एटीएक्स / माइक्रो-एटीएक्स मदरबोर्ड", "ATX / Micro-ATX મધરબોર્ડ"),
            LocalizedText("RAM module (DDR4 / DDR5 DIMM)", "रैम मॉड्यूल (डीडीआर4 / डीडीआर5)", "રેમ મોડ્યુલ (DDR4 / DDR5 DIMM)"),
            LocalizedText("SATA Hard Disk Drive (HDD) and SATA Solid State Drive (SSD)", "साटा एचडीडी और साटा एसएसडी", "SATA HDD અને SATA SSD"),
            LocalizedText("Switched Mode Power Supply (SMPS) with cables", "एसएमपीएस पावर सप्लाई यूनिट", "SMPS પાવર સપ્લાય યુનિટ"),
            LocalizedText("CPU Heatsink & 4-pin PWM cooling fan", "हीटसिंक और कूलिंग फैन", "હીટસિંક અને કૂલિંગ ફેન"),
            LocalizedText("CMOS battery (CR2032 3V coin cell)", "सीएमओएस बैटरी (CR2032 3V)", "CMOS બેટરી (CR2032 3V)"),
            LocalizedText("Monitor (LED/LCD), Keyboard (USB), Mouse (Optical)", "मॉनिटर, कीबोर्ड, ऑप्टिकल माउस", "મોનિટર, કીબોર્ડ, ઓપ્ટિકલ માઉસ"),
            LocalizedText("Peripherals: Printer, Scanner, Webcam, Headphone, UPS", "प्रिंटर, स्कैनर, वेबकैम, यूपीएस", "પ્રિન્ટર, સ્કેનર, વેબકેમ, યુપીએસ"),
            LocalizedText("Anti-static ESD wrist strap and non-magnetic toolkit", "एंटी-स्टैटिक ईएसडी रिस्ट स्ट्रैप और टूलकिट", "એન્ટી-સ્ટેટિક ESD રિસ્ટ સ્ટ્રેપ અને ટૂલકિટ")
        ),
        introduction = LocalizedText(
            en = "A desktop computer is a modular system composed of internal core processing hardware housed within a protective chassis (Cabinet) and external peripheral devices that enable human interaction. Recognizing each component, its electrical requirements, interface connectors, and function is fundamental for any COPA professional technician before assembling or troubleshooting a PC.",
            hi = "एक डेस्कटॉप कंप्यूटर एक मॉड्यूलर प्रणाली है जो एक सुरक्षात्मक चेसिस (कैबिनेट) के भीतर आंतरिक प्रसंस्करण हार्डवेयर और बाहरी बाह्य उपकरणों (Peripherals) से मिलकर बनती है। पीसी को असेंबल या समस्या निवारण करने से पहले प्रत्येक घटक, उसकी विद्युत आवश्यकताओं, कनेक्टर्स और कार्यप्रणाली को पहचानना प्रत्येक कोपा तकनीशियन के लिए आवश्यक है।",
            gu = "ડેસ્કટોપ કોમ્પ્યુટર એક મોડ્યુલર સિસ્ટમ છે જે પ્રોટેક્ટિવ ચેસિસ (કેબિનેટ) માં રહેલા આંતરિક હાર્ડવેર અને બાહ્ય પેરિફેરલ ડિવાઇસનું બનેલું છે. પીસી એસેમ્બલ કે રીપેર કરતાં પહેલાં દરેક પાર્ટ્સ, કનેક્ટર્સ અને તેના કાર્યો ઓળખવા દરેક કોપા વિદ્યાર્થી માટે અનિવાર્ય છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "1. Monitor (Visual Display Unit)",
                    hi = "1. मॉनिटर (विजुअल डिस्प्ले यूनिट - Monitor)",
                    gu = "1. મોનિટર (વિઝ્યુઅલ ડિસ્પ્લે યુનિટ - Monitor)"
                ),
                content = LocalizedText(
                    en = "The monitor is the primary visual output device of a desktop computer. It displays the operating system graphical user interface (GUI), text, videos, and application windows generated by the graphics processing unit (GPU). Modern monitors feature high-resolution IPS or VA LED panels, sturdy tiltable stands, and connect via digital HDMI, DisplayPort, or legacy analog 15-pin D-Sub VGA ports.",
                    hi = "मॉनिटर डेस्कटॉप कंप्यूटर का प्राथमिक विजुअल आउटपुट डिवाइस है। यह ऑपरेटिंग सिस्टम के ग्राफिकल यूजर इंटरफेस (GUI), टेक्स्ट, वीडियो और ग्राफिक्स कार्ड द्वारा उत्पन्न स्क्रीन प्रदर्शित करता है। आधुनिक मॉनिटर में उच्च-रिज़ॉल्यूशन आईपीएस/एलईडी स्क्रीन, टिल्टेबल स्टैंड और एचडीएमआई, डिस्प्लेपोर्ट या वीजीए पोर्ट होते हैं।",
                    gu = "મોનિટર એ ડેસ્કટોપ કોમ્પ્યુટરનું મુખ્ય વિઝ્યુઅલ આઉટપુટ ડિવાઇસ છે. તે ઓપરેટિંગ સિસ્ટમનો ગ્રાફિકલ યુઝર ઇન્ટરફેસ (GUI), ટેક્સ્ટ અને વીડિયો ડિસ્પ્લે કરે છે. આધુનિક મોનિટરમાં હાઈ-રિઝોલ્યુશન IPS/LED પેનલ, સ્ટેન્ડ અને HDMI, DisplayPort કે VGA કનેક્ટર્સ હોય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Screen / Display: High definition visual panel (1080p Full HD / 4K).", "स्क्रीन / डिस्प्ले: उच्च स्पष्टता वाला विजुअल पैनल।", "સ્ક્રીન / ડિસ્પ્લે: હાઇ ડેફિનેશન વિઝ્યુઅલ પેનલ."),
                    LocalizedText("Stand: Ergonomic base supporting and balancing the monitor on the desk.", "स्टैंड: टेबल पर मॉनिटर को संतुलित और सहारा देने वाला आधार।", "સ્ટેન્ડ: ટેબલ પર મોનિટરને સપોર્ટ કરતો એર્ગોનોમિક બેઝ."),
                    LocalizedText("Input Interfaces: HDMI (digital audio+video), DisplayPort, and legacy VGA (blue 15-pin).", "कनेक्टर्स: एचडीएमआई, डिस्प्लेपोर्ट और वीजीए পোর্ট।", "કનેક્ટર્સ: HDMI, DisplayPort અને VGA પોર્ટ."),
                    LocalizedText("Power Input: AC 100-240V mains power adapter or standard 3-pin IEC C13 socket.", "विद्युत आपूर्ति: एसी पावर एडॉप्टर या 3-पिन केबल।", "પાવર ઇનપુટ: AC 100-240V મેઇન્સ પાવર કેબલ.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/monitor.png",
                imageCaption = LocalizedText(
                    en = "Desktop Monitor showing Display Screen and Stand",
                    hi = "डेस्कटॉप मॉनिटर (स्क्रीन डिस्प्ले एवं स्टैंड)",
                    gu = "ડેસ્કટોપ મોનિટર (ડિસ્પ્લે સ્ક્રીન અને સ્ટેન્ડ)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "2. Keyboard (Primary Text Input Device)",
                    hi = "2. कीबोर्ड (प्राथमिक टेक्स्ट इनपुट डिवाइस - Keyboard)",
                    gu = "2. કીબોર્ડ (મુખ્ય ટેક્સ્ટ ઇનપુટ ડિવાઇસ - Keyboard)"
                ),
                content = LocalizedText(
                    en = "The keyboard is the essential alphanumeric input device allowing users to enter text, commands, and shortcuts into the computer. Standard desktop keyboards feature 104 keys arranged in the QWERTY layout, segregated into function keys (F1-F12), alphanumeric keys, navigation arrow keys, modifier keys (Ctrl, Alt, Shift), and a dedicated numeric keypad on the right.",
                    hi = "कीबोर्ड आवश्यक अल्फ़ान्यूमेरिक इनपुट डिवाइस है जो कंप्यूटर में टेक्स्ट, कमांड और शॉर्टकट दर्ज करने की सुविधा देता है। मानक कीबोर्ड में 104 कुंजियाँ होती हैं जिन्हें QWERTY लेआउट में व्यवस्थित किया जाता है, जिसमें फंक्शन कुंजियाँ (F1-F12), टाइपिंग कुंजियाँ, नेविगेशन कुंजियाँ और न्यूमेरिक कीपैड शामिल हैं।",
                    gu = "કીબોર્ડ એ મુખ્ય ઇનપુટ સાધન છે જે કોમ્પ્યુટરમાં લખાણ, કમાન્ડ અને શોર્ટકટ્સ દાખલ કરવા માટે વપરાય છે. સ્ટાન્ડર્ડ કીબોર્ડમાં QWERTY લેઆઉટમાં 104 કી હોય છે, જેમાં ફંકશન કીઝ (F1-F12), ટાઈપિંગ કીઝ, નેવિગેશન કીઝ અને ન્યુમેરિક કીપેડ શામેલ છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("QWERTY Alphanumeric Section: Typing letters A-Z, numbers 0-9, and symbols.", "QWERTY अल्फ़ान्यूमेरिक भाग: अक्षर, संख्याएँ और प्रतीक टाइप करने हेतु।", "QWERTY વિભાગ: અક્ષરો, સંખ્યાઓ અને ચિહ્નો ટાઇપ કરવા માટે."),
                    LocalizedText("Function Keys (F1-F12): Dedicated software shortcuts and system controls.", "फंक्शन कुंजियाँ (F1-F12): विशेष सॉफ्टवेयर शॉर्टकट।", "ફંક્શન કીઝ (F1-F12): વિશેષ સોફ્ટવેર શોર્ટકટ્સ."),
                    LocalizedText("Numeric Keypad: Calculator-style 17 keys for high-speed number entry.", "न्यूमेरिक कीपैड: त्वरित संख्या दर्ज करने के लिए 17 कुंजियाँ।", "ન્યુમેરિક કીપેડ: ઝડપી સંખ્યા દાખલ કરવા માટે 17 કીઝ."),
                    LocalizedText("Connection: USB Type-A wired cable or 2.4GHz wireless dongle / Bluetooth.", "कनेक्शन: यूएसबी टाइप-ए केबल या वायरलेस डोंगल।", "કનેક્શન: USB Type-A કેબલ અથવા વાયરલેસ ડોંગલ.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/keyboard.jpg",
                imageCaption = LocalizedText(
                    en = "Standard Desktop Keyboard with QWERTY Layout and Numeric Keypad",
                    hi = "मानक डेस्कटॉप कीबोर्ड (QWERTY लेआउट एवं न्यूमेरिक कीपैड)",
                    gu = "સ્ટાન્ડર્ડ ડેસ્કટોપ કીબોર્ડ (QWERTY લેઆઉટ અને ન્યુમેરિક કીપેડ)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "3. CPU / Processor (Central Processing Unit)",
                    hi = "3. सीपीयू / प्रोसेसर (सेंट्रल प्रोसेसिंग यूनिट - CPU / Processor)",
                    gu = "3. સીપીયુ / પ્રોસેસર (સેન્ટ્રલ પ્રોસેસિંગ યુનિટ - CPU / Processor)"
                ),
                content = LocalizedText(
                    en = "The CPU (Processor) is the silicon microprocessor chip mounted inside the socket of the motherboard. It acts as the 'Brain' of the computer, executing instructions, performing arithmetic and logical calculations (ALU), controlling system timing (CU), and accessing ultra-fast on-die L1/L2/L3 cache memory. CRITICAL DISTINCTION: The CPU is strictly this small silicon chip; it must never be confused with the metal CPU Box / Cabinet chassis!",
                    hi = "सीपीयू (प्रोसेसर) मदरबोर्ड के सॉकेट में स्थापित एक सिलिकॉन माइक्रोप्रोसेसर चिप है। यह कंप्यूटर का 'मस्तिष्क' (Brain) कहलाता है, जो निर्देशों को निष्पादित करता है, अंकगणितीय और तार्किक गणना (ALU) करता है और सिस्टम का नियंत्रण (CU) करता है। महत्वपूर्ण अंतर: सीपीयू केवल यह छोटी सिलिकॉन चिप है; इसे कभी भी धातु के कैबिनेट या सीपीयू बॉक्स समझने की भूल न करें!",
                    gu = "CPU (પ્રોસેસર) એ મધરબોર્ડના સોકેટમાં બેસતી સિલિકોન માઇક્રોપ્રોસેસર ચિપ છે. તેને કોમ્પ્યુટરનું 'મગજ' (Brain) કહેવાય છે. તે તમામ ગણતરીઓ (ALU), કંટ્રોલ (CU) અને સુપર-ફાસ્ટ L1/L2/L3 કેશ મેમરી હેન્ડલ કરે છે. ખાસ નોંધ: CPU એટલે આ નાની સિલિકોન ચિપ; તેને બહારના મોટા કેબિનેટ બોક્સ સાથે સરખાવવું નહીં!"
                ),
                bulletPoints = listOf(
                    LocalizedText("Processor Chip: Ultra-dense integrated circuit containing billions of microscopic transistors.", "प्रोसेसर चिप: अरबों ट्रांजिस्टर युक्त अत्यधिक सघन एकीकृत परिपथ।", "પ્રોસેસર ચિપ: અબજો ટ્રાન્ઝિસ્ટર ધરાવતી ઇન્ટિગ્રેટેડ સર્કિટ."),
                    LocalizedText("Pins / Contacts (Underside): LGA (contact pads) or PGA (gold pins) connecting to motherboard socket.", "नीचे के पिन्स/कॉन्टैक्ट्स: एलजीए पैड्स या पीजीए गोल्ड पिन्स।", "નીચેના પિન્સ: LGA પેડ્સ અથવા PGA ગોલ્ડ પિન્સ."),
                    LocalizedText("Integrated Heat Spreader (IHS): Metal lid that transfers core heat to the cooling heatsink.", "इंटीग्रेटेड हीट स्प्रेडर: हीटसिंक में गर्मी स्थानांतरित करने वाला मेटल लिड।", "IHS મેટલ કવર: ગરમીને કૂલિંગ હીટસિંક તરફ વહન કરે છે."),
                    LocalizedText("Alignment Notch / Triangle: Corner indicator (pin 1) preventing reverse installation.", "संरेखण त्रिभुज (Pin 1): गलत दिशा में लगाने से रोकने वाला कोना संकेतक।", "એલાઈનમેન્ટ ટ્રાયેંગલ (Pin 1): ખોટી દિશામાં બેસાડતા અટકાવતો ત્રિકોણ.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/cpu_processor.png",
                imageCaption = LocalizedText(
                    en = "CPU / Processor: Processor Silicon Chip (Top IHS) and Underside Pin Array",
                    hi = "सीपीयू / प्रोसेसर: प्रोसेसर चिप (IHS) एवं नीचे की पिन संरचना",
                    gu = "CPU / પ્રોસેસર: પ્રોસેસર ચિપ (ટોપ IHS) અને નીચેની પિન રચના"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "4. Motherboard (Main Circuit Board / System Board)",
                    hi = "4. मदरबोर्ड (मुख्य सर्किट बोर्ड - Motherboard)",
                    gu = "4. મધરબોર્ડ (મેઇન સર્કિટ બોર્ડ - Motherboard)"
                ),
                content = LocalizedText(
                    en = "The Motherboard is the primary printed circuit board (PCB) that anchors and interconnects all computer hardware components. It routes power and high-speed data buses between the CPU, RAM, storage drives, expansion cards, and rear I/O peripherals. Key features include the CPU socket (LGA/AM4/AM5), memory DIMM slots, PCIe x16 graphics slot, SATA ports, M.2 NVMe slots, chipset heatsink, and front panel connector headers.",
                    hi = "मदरबोर्ड मुख्य प्रिंटेड सर्किट बोर्ड (PCB) है जो कंप्यूटर के सभी घटकों को आपस में जोड़ता है। यह सीपीयू, रैम, स्टोरेज, एक्सपेंशन कार्ड और बैक पैनल पोर्ट्स के बीच विद्युत और तीव्र डेटा सिग्नल प्रवाहित करता है। इसमें सीपीयू सॉकेट, रैम डिम स्लॉट, पीसीआईई स्लॉट, साटा पोर्ट्स, चिपसेट और फ्रंट पैनल हेडर्स होते हैं।",
                    gu = "મધરબોર્ડ એ મુખ્ય પ્રિન્ટેડ સર્કિટ બોર્ડ (PCB) છે જે તમામ હાર્ડવેરને પરસ્પર જોડે છે. તે CPU, RAM, સ્ટોરેજ અને ગ્રાફિક્સ કાર્ડ વચ્ચે પાવર અને ડેટાનું સંચાર કરે છે. તેમાં CPU સોકેટ, RAM સ્લોટ, PCIe સ્લોટ, SATA કનેક્ટર્સ, ચિપસેટ અને રિયર I/O પોર્ટ્સ હોય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("CPU Socket: Mechanical slot with retention lever for clamping the processor.", "सीपीयू सॉकेट: प्रोसेसर को लॉक करने वाला लीवरायुक्त स्लॉट।", "CPU સોકેટ: પ્રોસેસરને લોક કરતો લિવર વાળો સોકેટ."),
                    LocalizedText("RAM DIMM Slots: Dual-channel memory slots with end snap-in retention clips.", "रैम स्लॉट: मेमोरी मॉड्यूल लगाने के लिए क्लिप वाले स्लॉट।", "RAM સ્લોટ્સ: મેમરી મોડ્યુલ લોક કરતી ક્લિપ્સ વાળા સ્લોટ્સ."),
                    LocalizedText("PCIe x16 Slot: High-bandwidth expansion bus for discrete Graphics Cards (GPU).", "PCIe x16 स्लॉट: समर्पित ग्राफिक्स कार्ड जोड़ने हेतु स्लॉट।", "PCIe x16 સ્લોટ: ડેડિકેટેડ ગ્રાફિક્સ કાર્ડ માટે."),
                    LocalizedText("Chipset & BIOS Chip: Manages secondary I/O communication and stores UEFI boot firmware.", "चिपसेट एवं बायोस: इनपुट/आउटपुट संचार और बूट फर्मवेयर।", "ચિપસેટ અને BIOS: બૂટિંગ ફર્મવેર અને કંટ્રોલર.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/motherboard.png",
                imageCaption = LocalizedText(
                    en = "Motherboard showing CPU Socket, RAM Slots, PCIe Slots, and Rear I/O Ports",
                    hi = "मदरबोर्ड (सीपीयू सॉकेट, रैम स्लॉट, पीसीआईई स्लॉट और बैक पैनल पोर्ट्स)",
                    gu = "મધરબોર્ડ (CPU સોકેટ, RAM સ્લોટ્સ, PCIe સ્લોટ્સ અને રિયર પોર્ટ્સ)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "5. RAM (Random Access Memory - Primary Memory)",
                    hi = "5. रैम (रैंडम एक्सेस मेमोरी - RAM)",
                    gu = "5. રેમ (રેન્ડમ એક્સેસ મેમરી - RAM)"
                ),
                content = LocalizedText(
                    en = "RAM is the high-speed volatile primary memory used by the processor to store active operating system routines, running software instructions, and working application data. When power is turned off, RAM contents are completely cleared. Desktop RAM is built as DIMM (Dual In-line Memory Module) sticks. Each stick features a distinct alignment notch on its gold contact pins to ensure it can only be inserted in matching generation motherboard slots (e.g., DDR4 vs DDR5).",
                    hi = "रैम उच्च गति वाली अस्थिर (Volatile) प्राथमिक मेमोरी है जिसका उपयोग प्रोसेसर वर्तमान में चल रहे ऑपरेटिंग सिस्टम और सॉफ्टवेयर डेटा को प्रोसेस करने के लिए करता है। बिजली बंद होने पर रैम का सारा डेटा मिट जाता है। डेस्कटॉप रैम डिम (DIMM) स्टिक के रूप में होती है जिसमें नीचे एक खांचा (Notch) होता है जो गलत स्लॉट में लगने से रोकता है।",
                    gu = "RAM એ હાઇ-સ્પીડ અસ્થિર (Volatile) મુખ્ય મેમરી છે. પ્રોસેસર ચાલુ પ્રોગ્રામ્સ અને ઓપરેટિંગ સિસ્ટમનો ડેટા પ્રોસેસ કરવા માટે તેનો ઉપયોગ કરે છે. પાવર બંધ થતાં જ ડેટા ભૂંસાઈ જાય છે. ડેસ્કટોપ રેમ DIMM મોડ્યુલ સ્વરૂપે હોય છે અને નીચે ખાસ કટ (Notch) ધરાવે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Volatile Nature: Extremely fast read/write speeds, but requires continuous power to hold data.", "अस्थिर प्रकृति: अत्यधिक तीव्र गति, परंतु डेटा बनाए रखने के लिए विद्युत आवश्यक।", "અસ્થિર મેમરી: ખૂબ જ ઝડપી સ્પીડ, પણ પાવર વગર ડેટા રહેતો નથી."),
                    LocalizedText("Form Factor: 288-pin DIMM for modern DDR4 / DDR5 desktop motherboards.", "फॉर्म फैक्टर: डेस्कटॉप मदरबोर्ड के लिए 288-पिन डिम स्टिक।", "ફોર્મ ફેક્ટર: ડેસ્કટોપ મધરબોર્ડ માટે 288-પિન DIMM."),
                    LocalizedText("Key Notch: Center-offset cut prevents inserting DDR4 stick into DDR5 or DDR3 slot.", "की नॉच: गलत जनरेशन के स्लॉट में लगने से रोकने वाला सुरक्षित कट।", "કી નોચ: ખોટી પેઢીના સ્લોટમાં બેસતા અટકાવતો ખાંચો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t1_ram_module.jpg",
                imageCaption = LocalizedText(
                    en = "Desktop DDR4 RAM DIMM Module showing Gold Contact Pins and Alignment Key Notch",
                    hi = "डेस्कटॉप DDR4 रैम DIMM मॉड्यूल (गोल्ड कॉन्टैक्ट पिन्स एवं एलाइनमेंट नॉच)",
                    gu = "ડેસ્કટોપ DDR4 RAM DIMM મોડ્યુલ (ગોલ્ડ કોન્ટેક્ટ પિન્સ અને એલાઈનમેન્ટ નોચ)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "6. Storage Comparison: HDD vs SSD",
                    hi = "6. स्टोरेज तुलना: एचडीडी बनाम एसएसडी (HDD vs SSD)",
                    gu = "6. સ્ટોરેજ સરખામણી: HDD વિરુદ્ધ SSD (HDD vs SSD)"
                ),
                content = LocalizedText(
                    en = "Desktop computers use secondary non-volatile storage to permanently preserve the operating system, applications, documents, and multimedia even after power is turned off. Two major technologies exist: Hard Disk Drives (HDD) and Solid State Drives (SSD). While HDDs rely on spinning magnetic platters and mechanical actuator arms, SSDs use silent, solid-state electronic NAND flash memory, offering up to 10 to 30 times faster boot and load speeds.",
                    hi = "डेस्कटॉप कंप्यूटर कंप्यूटर बंद होने के बाद भी ऑपरेटिंग सिस्टम, सॉफ्टवेयर और फाइलों को सुरक्षित रखने के लिए गैर-वाष्पशील (Non-volatile) सेकेंडरी स्टोरेज का उपयोग करते हैं। मुख्य रूप से दो तकनीकें हैं: हार्ड डिस्क ड्राइव (HDD) और सॉलिड स्टेट ड्राइव (SSD)। एचडीडी में घूमने वाली चुंबकीय प्लेटें और मैकेनिकल आर्म होते हैं, जबकि एसएसडी में फ्लैश मेमोरी चिप्स होती हैं जो 10 से 30 गुना तेज गति प्रदान करती हैं।",
                    gu = "ડેસ્કટોપ કોમ્પ્યુટરમાં કાયમી ડેટા સંગ્રહવા સેકન્ડરી નોન-વોલેટાઇલ સ્ટોરેજ વપરાય છે. તેમાં બે મુખ્ય પ્રકાર છે: હાર્ડ ડિસ્ક ડ્રાઇવ (HDD) અને સોલિડ સ્ટેટ ડ્રાઇવ (SSD). HDD માં ફરતી મેગ્નેટિક પ્લેટો અને હેડ હોય છે, જ્યારે SSD માં સાયલન્ટ ઇલેક્ટ્રોનિક ફ્લેશ મેમરી હોય છે જે 10 થી 30 ગણી ઝડપી સ્પીડ આપે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("HDD (Hard Disk Drive): Mechanical magnetic spinning platters (7200 RPM), higher capacity at lower cost, sensitive to shocks.", "एचडीडी: घूमने वाली मैग्नेटिक प्लेटें, कम लागत में अधिक क्षमता, झटकों के प्रति संवेदनशील।", "HDD: ફરતી મેગ્નેટિક પ્લેટ્સ, ઓછી કિંમતે મોટો સ્ટોરેજ, આંચકાથી સંવેદનશીલ."),
                    LocalizedText("SSD (Solid State Drive): Pure electronic NAND flash, zero moving parts, silent, ultra-low latency, boots Windows in 8-15 seconds.", "एसएसडी: इलेक्ट्रॉनिक नंद फ्लैश चिप्स, कोई गतिमान भाग नहीं, शांत, अत्यंत तीव्र बूट समय।", "SSD: ઇલેક્ટ્રોનિક NAND ફ્લેશ, મુવિંગ પાર્ટ્સ વિના, અવાજ રહિત, 10-15 સેકન્ડમાં બૂટ."),
                    LocalizedText("Connectors: 7-pin SATA Data cable to motherboard + 15-pin SATA Power cable from SMPS.", "कनेक्टर्स: 7-पिन साटा डेटा केबल और 15-पिन साटा पावर केबल।", "કનેક્ટર્સ: 7-પિન SATA ડેટા કેબલ અને 15-પિન SATA પાવર કેબલ.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/hdd_ssd.png",
                imageCaption = LocalizedText(
                    en = "Storage Comparison: HDD (Internal Magnetic Platters & Arm) vs SSD (Solid State NAND Flash)",
                    hi = "स्टोरेज तुलना: एचडीडी (मैग्नेटिक प्लेटर एवं आर्म) बनाम एसएसडी (सॉलिड स्टेट ड्राइव)",
                    gu = "સ્ટોરેજ સરખામણી: HDD (મેગ્નેટિક પ્લેટ્સ અને આર્મ) વિરુદ્ધ SSD (સોલિડ સ્ટેટ ડ્રાઇવ)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "7. SMPS (Switched Mode Power Supply)",
                    hi = "7. एसएमपीएस (स्विच्ड मोड पावर सप्लाई - SMPS)",
                    gu = "7. SMPS (સ્વિચ્ડ મોડ પાવર સપ્લાય - SMPS)"
                ),
                content = LocalizedText(
                    en = "The SMPS (Power Supply Unit) is the power converter of the desktop computer. It converts high-voltage 230V AC alternating current from the wall socket into regulated, low-voltage direct currents (DC): +12V (for CPU, fans, motors), +5V (for logic boards, SSDs, USB devices), and +3.3V (for chipset, memory modules). SMPS units feature integrated cooling fans, rear power rocker switch, and color-coded wire harnesses with standardized locking connectors. SAFETY NOTICE: Never open an SMPS box; its internal high-voltage capacitors store lethal charge even when unplugged!",
                    hi = "एसएमपीएस डेस्कटॉप कंप्यूटर का पावर कन्वर्टर है। यह दीवार के सॉकेट से आने वाले 230V AC अल्टरनेटिंग करंट को नियंत्रित, कम वोल्टेज डायरेक्ट करंट (DC) में बदलता है: +12V (सीपीयू, पंखे), +5V (मदरबोर्ड, यूएसबी) और +3.3V (रैम, चिपसेट)। इसमें कूलिंग फैन, पावर स्विच और रंग-कोडित तार होते हैं। सुरक्षा चेतावनी: एसएमपीएस बॉक्स को कभी न खोलें; इसके कैपेसिटर अनप्लग होने पर भी जानलेवा करंट स्टोर रखते हैं!",
                    gu = "SMPS એ ડેસ્કટોપ કોમ્પ્યુટરનું પાવર કન્વર્ટર છે. તે દિવાલના 230V AC કરંટને નિયંત્રિત ઓછા DC વોલ્ટેજમાં ફેરવે છે: +12V (CPU અને ફેન માટે), +5V (લોજિક અને USB માટે) અને +3.3V (રેમ અને ચિપસેટ માટે). તેમાં કૂલિંગ ફેન અને રંગીન વાયરો હોય છે. ખાસ ચેતવણી: SMPS બોક્સને ક્યારેય અંદરથી ખોલશો નહીં; તેના કેપેસિટર્સમાં જીવલેણ કરંટ સંગ્રહાયેલો હોય છે!"
                ),
                bulletPoints = listOf(
                    LocalizedText("24-Pin Main ATX Connector: Supplies main power (+12V, +5V, +3.3V, Standby 5VSB) to the motherboard.", "24-पिन मुख्य एटीएक्स कनेक्टर: मदरबोर्ड को प्राथमिक विद्युत प्रदान करता है।", "24-પિન મુખ્ય ATX કનેક્ટર: મધરબોર્ડને મુખ્ય પાવર સપ્લાય કરે છે."),
                    LocalizedText("4/8-Pin EPS 12V Connector: Dedicated supplemental power directly to CPU voltage regulator module (VRM).", "4/8-पिन 12V कनेक्टर: सीधे सीपीयू प्रोसेसर को ऊर्जा देने हेतु।", "4/8-પિન EPS 12V કનેક્ટર: પ્રોસેસર માટે સમર્પિત પાવર."),
                    LocalizedText("SATA Power Connectors (15-pin): Flat black plugs powering HDDs, SSDs, and optical drives.", "15-पिन साटा पावर कनेक्टर: हार्ड डिस्क और एसएसडी को पावर देने हेतु।", "15-પિન SATA પાવર કનેક્ટર: HDD અને SSD ને પાવર આપવા."),
                    LocalizedText("Critical Safety: High voltage internal capacitors remain dangerous after disconnecting power. Do not open casing.", "गंभीर सुरक्षा: अनप्लग होने पर भी आंतरिक कैपेसिटर खतरनाक होते हैं। आवरण न खोलें।", "ગંભીર સલામતી: અનપ્લગ હોય તો પણ કેપેસિટર્સ જોખમી છે. કવર ખોલવું નહીં.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/smps.png",
                imageCaption = LocalizedText(
                    en = "SMPS / Power Supply Unit with Cooling Fan, Power Inlet, and DC Output Harness",
                    hi = "एसएमपीएस पावर सप्लाई (कूलिंग फैन, पावर इनलेट एवं डीसी केबल्स)",
                    gu = "SMPS પાવર સપ્લાય (કૂલિંગ ફેન, પાવર ઇનલેટ અને DC આઉટપુટ કેબલ્સ)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "8. Heat Sink and CPU Cooling Fan",
                    hi = "8. हीट सिंक और सीपीयू कूलिंग फैन (Heat Sink & Fan)",
                    gu = "8. હીટસિંક અને સીપીયુ કૂલિંગ ફેન (Heat Sink & Fan)"
                ),
                content = LocalizedText(
                    en = "Processors generate intense thermal energy during intensive computing tasks. The heat sink is an aluminum/copper finned radiator clamped directly atop the CPU's integrated heat spreader (IHS) using thermal conductive paste. An electric 4-pin PWM cooling fan forces airflow across the fins, rapidly dissipating heat and keeping processor operating temperatures safely below 75°C.",
                    hi = "प्रोसेसर काम करते समय अत्यधिक गर्मी उत्पन्न करता है। हीटसिंक एल्यूमीनियम/तांबे के पंखों वाला रेडिएटर है जिसे थर्मल पेस्ट लगाकर सीधे सीपीयू पर कसा जाता है। एक 4-पिन पीडब्लूएम कूलिंग फैन हवा प्रवाहित करके गर्मी को बाहर निकालता है और तापमान को 75°C से नीचे बनाए रखता है।",
                    gu = "પ્રોસેસર ચાલતી વખતે પુષ્કળ ગરમી ઉત્પન્ન કરે છે. હીટસિંક એ એલ્યુમિનિયમ/તાંબાની ફિન્સ ધરાવતું રેડિયેટર છે જે થર્મલ પેસ્ટ લગાવી CPU ઉપર ફિટ થાય છે. 4-પિન PWM કૂલિંગ ફેન ઝડપથી ગરમી બહાર કાઢી તાપમાન 75°C થી નીચે રાખે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Thermal Paste: Fills microscopic air gaps between CPU lid and heat sink base.", "थर्मल पेस्ट: सीपीयू और हीटसिंक के बीच के सूक्ष्म रिक्त स्थानों को भरता है।", "થર્મલ પેસ્ટ: CPU અને હીટસિંક વચ્ચેની હવા દૂર કરી હીટ ટ્રાન્સફર કરે છે."),
                    LocalizedText("4-Pin PWM Fan Header: Connects to CPU_FAN header on motherboard for auto speed regulation.", "4-पिन फैन हेडर: मदरबोर्ड के CPU_FAN हेडर से जुड़कर गति नियंत्रित करता है।", "4-પિન કૂલિંગ ફેન હેડર: મધરબોર્ડ સાથે જોડાઈ ફેન સ્પીડ નિયંત્રિત કરે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t1_cpu_cooler.jpg",
                imageCaption = LocalizedText(
                    en = "CPU Heatsink Radiator with Aluminum Fins, Copper Heatpipes, and 4-Pin PWM Fan",
                    hi = "सीपीयू हीटसिंक रेडिएटर (एल्यूमीनियम फिन्स, कॉपर हीटपाइप्स और 4-पिन PWM फैन)",
                    gu = "CPU હીટસિંક રેડિયેટર (એલ્યુમિનિયમ ફિન્સ, કોપર હીટપાઇપ્સ અને 4-પિન PWM ફેન)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "9. CMOS Battery (Real-Time Clock Battery)",
                    hi = "9. सीएमओएस बैटरी (CMOS Battery - CR2032)",
                    gu = "9. CMOS બેટરી (CMOS Battery - CR2032)"
                ),
                content = LocalizedText(
                    en = "The CMOS battery is a small 3-Volt CR2032 lithium coin cell mounted in a round socket on the motherboard. It continuously powers the Real-Time Clock (RTC) chip and keeps customized BIOS/UEFI configuration settings (boot order, date, time, hardware profiles) preserved in non-volatile CMOS SRAM when the computer is turned off or completely disconnected from AC wall power.",
                    hi = "सीएमओएस बैटरी मदरबोर्ड के गोल सॉकेट में लगी 3-वोल्ट की CR2032 लिथियम कॉइन सेल है। यह रियल-टाइम क्लॉक (RTC) को बिजली देती है जिससे कंप्यूटर बंद होने पर भी दिनांक, समय और बायोस/यूईएफआई सेटिंग्स सुरक्षित रहती हैं।",
                    gu = "CMOS બેટરી એ મધરબોર્ડ પર લાગેલો 3-વોલ્ટનો CR2032 લિથિયમ સિક્કો છે. કોમ્પ્યુટર બંધ હોય ત્યારે પણ તે ઘડિયાળ (RTC) અને BIOS ની તારીખ, સમય અને સેટિંગ્સ સાચવી રાખે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Model: CR2032 3V Lithium coin battery.", "मॉडल: CR2032 3V लिथियम कॉइन सेल।", "મોડેલ: CR2032 3V લિથિયમ બેટરી."),
                    LocalizedText("Failure Symptom: System clock resets to 01-Jan-2000 and BIOS prompts 'CMOS Checksum Error' at boot.", "खराबी का लक्षण: समय गलत होना और बूट पर 'CMOS Checksum Error' संदेश आना।", "ખામીના લક્ષણો: તારીખ/સમય વારંવાર બદલાઈ જવો અને બૂટિંગમાં એરર આવવી.")
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "10. Expansion Slots and SATA Connectors",
                    hi = "10. एक्सपेंशन स्लॉट्स और साटा कनेक्टर्स (PCIe & SATA)",
                    gu = "10. એક્સપાન્શન સ્લોટ્સ અને સાટા કનેક્ટર્સ (PCIe & SATA)"
                ),
                content = LocalizedText(
                    en = "Expansion slots and bus connectors allow adding new functionality to the motherboard. PCIe x16 slots support dedicated graphics cards; PCIe x1 slots accommodate sound cards, Wi-Fi adapters, or capture cards. SATA III (6 Gbps) L-shaped 7-pin data connectors link internal storage drives (HDD/SSD) directly to the motherboard chipset controllers.",
                    hi = "एक्सपेंशन स्लॉट्स मदरबोर्ड में अतिरिक्त हार्डवेयर जोड़ने की अनुमति देते हैं। PCIe x16 स्लॉट में ग्राफिक्स कार्ड लगता है; PCIe x1 में साउंड या वाई-फाई कार्ड लगते हैं। साटा III (6 Gbps) के 7-पिन एल-आकार के डेटा कनेक्टर हार्ड डिस्क और एसएसडी को मदरबोर्ड से जोड़ते हैं।",
                    gu = "એક્સપાન્શન સ્લોટ્સ મધરબોર્ડ પર વધારાના કાર્ડ જોડવા માટે છે. PCIe x16 સ્લોટ ગ્રાફિક્સ કાર્ડ માટે અને PCIe x1 સાઉન્ડ કે વાઇ-ફાઇ કાર્ડ માટે છે. SATA III 7-પિન કનેક્ટર્સ HDD અને SSD ને ડેટા ટ્રાન્સફર માટે જોડે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("PCIe x16: Longest slot with locking tab, supporting high-speed GPU cards.", "PCIe x16: लॉकिंग टैब वाला सबसे लंबा स्लॉट, ग्राफिक्स कार्ड हेतु।", "PCIe x16: ગ્રાફિક્સ કાર્ડ લગાવવા માટેનો સૌથી લાંબો સ્લોટ."),
                    LocalizedText("SATA III 7-Pin: L-shaped keyed data cables transferring data at 6.0 Gbit/s.", "साटा III 7-पिन: एल-आकार का डेटा केबल, 6.0 Gbps गति।", "SATA III 7-પિન: L આકારનો ડેટા કેબલ, 6.0 Gbps સ્પીડ.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t1_cmos_sata_pcie.jpg",
                imageCaption = LocalizedText(
                    en = "Motherboard Close-Up: CR2032 CMOS Battery, PCIe Expansion Slots & SATA III Ports",
                    hi = "मदरबोर्ड क्लोज़-अप: CR2032 सीएमओएस बैटरी, PCIe स्लॉट्स एवं SATA III पोर्ट्स",
                    gu = "મધરબોર્ડ ક્લોઝ-અપ: CR2032 CMOS બેટરી, PCIe એક્સપાન્શન સ્લોટ્સ અને SATA III પોર્ટ્સ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "11. CPU Box / Cabinet (Chassis / System Unit)",
                    hi = "11. सीपीयू बॉक्स / कैबिनेट (सिस्टम चेसिस - Cabinet)",
                    gu = "11. સીપીયુ બોક્સ / કેબિનેટ (સિસ્ટમ ચેસિસ - Cabinet)"
                ),
                content = LocalizedText(
                    en = "The CPU Box or Cabinet (also termed System Unit or Computer Chassis) is the rigid metallic/acrylic outer enclosure that mechanically houses, grounds, and protects all internal computer hardware. It features mounting brass standoffs for the motherboard, drive bays for HDDs/SSDs, cutouts for the rear I/O shield, SMPS bracket, ventilation grilles, and a front panel containing the Power switch, Reset button, LED status indicators, USB ports, and 3.5mm audio jacks. REMEMBER: The Cabinet is the housing; the CPU is the processor chip inside!",
                    hi = "सीपीयू बॉक्स या कैबिनेट (सिस्टम यूनिट / चेसिस) एक मजबूत धातु/ऐक्रेलिक का बाहरी बॉक्स है जो सभी आंतरिक हार्डवेयर घटकों को सहारा, अर्थिंग और सुरक्षा प्रदान करता है। इसमें मदरबोर्ड लगाने के लिए ब्रास स्टैंडऑफ, ड्राइव बे, एसएमपीएस ब्रैकेट, वेंटिलेशन ग्रिल और फ्रंट पैनल (पावर बटन, रीसेट बटन, यूएसबी पोर्ट्स और ऑडियो जैक) होते हैं। याद रखें: कैबिनेट बाहरी बॉक्स है; सीपीयू अंदर की माइक्रोचिप है!",
                    gu = "સીપીયુ બોક્સ અથવા કેબિનેટ (સિસ્ટમ યુનિટ / ચેસિસ) એ બહારનું મજબૂત બોક્સ છે જે તમામ આંતરિક હાર્ડવેરને પ્રોટેક્શન, અર્થિંગ અને આધાર આપે છે. તેમાં મધરબોર્ડ માટે બ્રાસ સ્ટેન્ડઓફ, હાર્ડ ડિસ્ક માટે ડ્રાઇવ બે, SMPS માટે જગ્યા અને ફ્રન્ટ પેનલ પર પાવર બટન, રિસેટ બટન, USB પોર્ટ્સ હોય છે. યાદ રાખો: કેબિનેટ બહારનું બોક્સ છે; CPU અંદરની સિલિકોન ચિપ છે!"
                ),
                bulletPoints = listOf(
                    LocalizedText("Protective Housing: Shields sensitive electronics from dust, electromagnetic interference (EMI), and physical impact.", "सुरक्षात्मक आवरण: धूल, ईएमआई और भौतिक झटकों से सुरक्षा।", "સુરક્ષા કવચ: ધૂળ, ઇલેક્ટ્રોમેગ્નેટિક અસરો અને આંચકાથી રક્ષણ."),
                    LocalizedText("Front Panel Controls: Power Button, Reset Button, Power LED (Blue/Green), HDD Activity LED (Red).", "फ्रंट पैनल: पावर बटन, रीसेट बटन, पावर एलईडी और एचडीडी एलईडी।", "ફ્રન્ટ પેનલ: પાવર સ્વીચ, રિસેટ સ્વીચ, પાવર અને HDD એલઇડી."),
                    LocalizedText("Airflow Management: Front intake fans, rear exhaust fan, and mesh dust filters.", "वायु प्रवाह: फ्रंट इनटेक पंखे, बैक एग्जॉस्ट पंखा और डस्ट फिल्टर।", "એરફ્લો: આગળના કૂલિંગ ફેન અને પાછળનો એક્ઝોસ્ટ ફેન.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/cpu_cabinet.jpg",
                imageCaption = LocalizedText(
                    en = "CPU Box / Cabinet: Computer System Chassis with Front Panel and Internal Component Bays",
                    hi = "सीपीयू बॉक्स / कैबिनेट: कंप्यूटर चेसिस (सिस्टम यूनिट आवरण)",
                    gu = "સીપીયુ બોક્સ / કેબિનેટ: કોમ્પ્યુટર ચેસિસ (સિસ્ટમ યુનિટ બોક્સ)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "12. Mouse (Optical Pointing Device)",
                    hi = "12. माउस (ऑप्टिकल पॉइंटिंग डिवाइस - Mouse)",
                    gu = "12. માઉસ (ઓપ્ટિકલ પોઇન્ટિંગ ડિવાઇસ - Mouse)"
                ),
                content = LocalizedText(
                    en = "The computer mouse is a handheld pointing device used to manipulate the graphical cursor on screen, click icons, select text, and navigate menus. Modern optical mice utilize a red LED illuminator and an optoelectronic sensor tracking surface micro-textures at 800 to 1600 DPI, connecting through a USB port.",
                    hi = "माउस एक हैंडहेल्ड पॉइंटिंग डिवाइस है जिसका उपयोग स्क्रीन पर कर्सर चलाने, आइकन क्लिक करने और मेनू खोलने के लिए किया जाता है। आधुनिक ऑप्टिकल माउस एलईडी और ऑप्टिकल सेंसर का उपयोग करते हैं और यूएसबी पोर्ट से जुड़ते हैं।",
                    gu = "માઉસ એ હાથથી સંચાલિત પોઇન્ટિંગ સાધન છે જે સ્ક્રીન પર કર્સર ખસેડવા, ક્લિક કરવા અને મેનુ ખોલવા વપરાય છે. ઓપ્ટિકલ માઉસ લાલ એલઇડી અને સેન્સર દ્વારા સપાટી ટ્રેક કરે છે અને USB થી જોડાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Primary Buttons: Left click (select/open), Right click (context menu), Scroll wheel (vertical scroll / middle click).", "बटन: लेफ्ट क्लिक (चयन), राइट क्लिक (कॉन्टेक्स्ट मेनू), स्क्रॉल व्हील।", "બટનો: લેફ્ટ ક્લિક (પસંદગી), રાઇટ ક્લિક (મેનુ), સ્ક્રોલ વ્હીલ.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t1_optical_mouse.jpg",
                imageCaption = LocalizedText(
                    en = "Wired USB Optical Mouse with Left/Right Buttons and Scroll Wheel",
                    hi = "वायर्ड यूएसबी ऑप्टिकल माउस (लेफ्ट/राइट बटन एवं स्क्रॉल व्हील)",
                    gu = "વાયર્ડ USB ઓપ્ટિકલ માઉસ (લેફ્ટ/રાઇટ બટન અને સ્ક્રોલ વ્હીલ)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "13. Speakers & Audio Output",
                    hi = "13. स्पीकर्स एवं ऑडियो आउटपुट (Speakers)",
                    gu = "13. સ્પીકર્સ અને ઓડિયો આઉટપુટ (Speakers)"
                ),
                content = LocalizedText(
                    en = "Speakers provide acoustic audio output, converting analog electrical sound signals into audible sound waves. Desktop speakers plug into the motherboard's 3.5mm light-green Line-Out stereo jack or connect via USB digital audio.",
                    hi = "स्पीकर एनालॉग विद्युत सिग्नलों को ध्वनि तरंगों में बदलकर ऑडियो आउटपुट देते हैं। ये मदरबोर्ड के 3.5 मिमी हल्के हरे रंग के ऑडियो जैक से जुड़ते हैं।",
                    gu = "સ્પીકર્સ ઓડિયો આઉટપુટ આપે છે. તે મધરબોર્ડના 3.5mm લીલા કલરના લાઇન-આઉટ જેક અથવા USB દ્વારા જોડાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Audio Connector: Standard 3.5mm TRS stereo plug (green color code) or USB digital audio.", "ऑडियो जैक: 3.5 मिमी टीआरएस स्टीरियो प्लग (हरा रंग)।", "ઓડિયો કનેક્ટર: 3.5mm સ્ટાન્ડર્ડ જેક (લીલો રંગ).")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t1_speakers_webcam.jpg",
                imageCaption = LocalizedText(
                    en = "Multimedia Peripherals: Desktop Stereo Speakers and Clip-On USB HD Webcam",
                    hi = "मल्टीमीडिया उपकरण: डेस्कटॉप स्टीरियो स्पीकर और यूएसबी एचडी वेबकैम",
                    gu = "મલ્ટીમીડિયા પેરિફેરલ્સ: ડેસ્કટોપ સ્ટીરિયો સ્પીકર્સ અને USB HD વેબકેમ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "14. Printer and Scanner (Hardcopy I/O)",
                    hi = "14. प्रिंटर और स्कैनर (हार्डकॉपी इनपुट/आउटपुट)",
                    gu = "14. પ્રિન્ટર અને સ્કેનર (હાર્ડકોપી I/O)"
                ),
                content = LocalizedText(
                    en = "A printer produces physical hardcopy output on paper (Laser or Inkjet technology). A scanner is an optical input device that captures physical paper documents and photographs into digital image files (PDF, JPEG) via a CCD/CIS optical array.",
                    hi = "प्रिंटर डिजिटल फाइलों को कागज पर प्रिंट करके हार्डकॉपी आउटपुट देता है (लेजर या इंकजेट)। स्कैनर भौतिक दस्तावेजों और तस्वीरों को स्कैन करके डिजिटल इमेज फाइल बनाता है।",
                    gu = "પ્રિન્ટર કાગળ પર પ્રિન્ટ કાઢી હાર્ડકોપી આઉટપુટ આપે છે (લેસર/ઇંકજેટ). સ્કેનર કાગળના દસ્તાવેજો કે ફોટાને સ્કેન કરી ડિજિટલ ફાઇલમાં ફેરવે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Laser Printer: Uses electrostatic drum, laser beam, and dry toner powder for fast, sharp text printing.", "लेजर प्रिंटर: तेज और स्पष्ट छपाई के लिए टोनर पाउडर और लेजर बीम का उपयोग।", "લેસર પ્રિન્ટર: ઝડપી પ્રિન્ટિંગ માટે ટોનર પાઉડર અને લેસર બીમ વાપરે છે."),
                    LocalizedText("Flatbed Scanner: Glass platen with moving optical carriage for digitizing documents.", "फ्लैटबेड स्कैनर: दस्तावेजों को डिजिटल बनाने हेतु ग्लास प्लेट और ऑप्टिकल सेंसर।", "ફ્લેટબેડ સ્કેનર: ગ્લાસ બેડ પર દસ્તાવેજ સ્કેન કરી ડિજિટાઇઝ કરે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t1_printer_scanner.jpg",
                imageCaption = LocalizedText(
                    en = "Hardcopy I/O Devices: Office Laser Printer and Flatbed Optical Document Scanner",
                    hi = "हार्डकॉपी उपकरण: ऑफिस लेजर प्रिंटर एवं फ्लैटबेड ऑप्टिकल डॉक्यूमेंट स्कैनर",
                    gu = "હાર્ડકોપી સાધનો: ઓફિસ લેસર પ્રિન્ટર અને ફ્લેટબેડ ઓપ્ટિકલ ડોક્યુમેન્ટ સ્કેનર"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "15. Webcam and Microphone",
                    hi = "15. वेबकैम और माइक्रोफोन (Webcam & Mic)",
                    gu = "15. વેબકેમ અને માઇક્રોફોન (Webcam & Mic)"
                ),
                content = LocalizedText(
                    en = "Webcams capture live video streams and still photographs for video conferencing and authentication. Microphones capture spoken human voice (converting sound pressure into analog signals plugged into the 3.5mm pink mic-in jack or USB port).",
                    hi = "वेबकैम वीडियो कॉन्फ्रेंसिंग के लिए लाइव वीडियो कैप्चर करता है। माइक्रोफोन आवाज रिकॉर्ड करने के लिए 3.5 मिमी गुलाबी माइक जैक या यूएसबी से जुड़ता है।",
                    gu = "વેબકેમ વિડીયો કોન્ફરન્સ માટે લાઇવ વિડીયો કેપ્ચર કરે છે. માઇક્રોફોન અવાજ રેકોર્ડ કરવા 3.5mm ગુલાબી જેક અથવા USB દ્વારા જોડાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Audio In: Standard 3.5mm pink color-coded microphone input jack.", "माइक इनपुट: मानक 3.5 मिमी गुलाबी रंग का ऑडियो जैक।", "માઇક ઇનપુટ: 3.5mm ગુલાબી રંગનો ઓડિયો જેક.")
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "16. UPS (Uninterruptible Power Supply)",
                    hi = "16. यूपीएस (अनइंटरप्टिबल पावर सप्लाई - UPS)",
                    gu = "16. યુપીએસ (અનઇન્ટરપ્ટીબલ પાવર સપ્લાય - UPS)"
                ),
                content = LocalizedText(
                    en = "The UPS provides instantaneous battery emergency backup power and automatic voltage regulation (AVR) when utility mains power fails or fluctuates. It prevents sudden data loss, Windows file system corruption, and motherboard component damage by allowing 10 to 20 minutes of safe operating time to save files and properly shut down.",
                    hi = "यूपीएस मुख्य बिजली कटने या वोल्टेज में उतार-चढ़ाव होने पर तुरंत बैटरी बैकअप और वोल्टेज स्थिरीकरण प्रदान करता है। यह अचानक कंप्यूटर बंद होने से डेटा हानि, विंडोज करप्शन और हार्डवेयर क्षति को रोकता है।",
                    gu = "UPS પાવર કટ થાય ત્યારે બેટરી દ્વારા તરત જ બેકઅપ આપે છે અને વોલ્ટેજ કંટ્રોલ કરે છે. તે અચાનક કોમ્પ્યુટર બંધ થઈ ડેટા ગુમાવવો કે ફાઈલો બગડતી અટકાવે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Battery & Inverter: Converts 12V DC battery power to 230V AC pure sine or modified sine wave.", "बैटरी एवं इन्वर्टर: 12V डीसी बैटरी को 230V एसी में परिवर्तित करता है।", "બેટરી અને ઇન્વર્ટર: 12V DC ને 230V AC પાવરમાં ફેરવે છે."),
                    LocalizedText("Surge Protection: Clamps high-voltage electrical spikes from damaging the SMPS.", "सर्ज प्रोटेक्शन: बिजली के खतरनाक झटकों से एसएमपीएस की रक्षा करता है।", "સર્જ પ્રોટેક્શન: વીજળીના જોખમી સ્પાઇક્સ સામે રક્ષણ આપે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t1_ups_backup.jpg",
                imageCaption = LocalizedText(
                    en = "Desktop Uninterruptible Power Supply (UPS) showing LED Status and Rear Backup Outlets",
                    hi = "डेस्कटॉप यूपीएस (बैटरी बैकअप, एलईडी स्टेटस एवं रियर आउटलेट सॉकेट्स)",
                    gu = "ડેસ્કટોપ UPS (બેટરી બેકઅપ, LED સ્ટેટસ અને પાછળના બેકઅપ સોકેટ્સ)"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(
                stepNumber = 1,
                actionTitle = LocalizedText("Inspect Desktop External Peripherals", "बाहरी उपकरणों का निरीक्षण करें", "બાહ્ય પેરિફેરલ્સનું નિરીક્ષણ કરો"),
                description = LocalizedText(
                    en = "Place Monitor, Keyboard, Mouse, and Speakers on the clean workbench. Inspect their connector types (HDMI, VGA, USB Type-A, 3.5mm audio jack) and verify cable integrity.",
                    hi = "साफ वर्कबेंच पर मॉनिटर, कीबोर्ड, माउस और स्पीकर रखें। उनके कनेक्टर प्रकार (HDMI, VGA, USB, 3.5mm ऑडियो) और केबल की जांच करें।",
                    gu = "સ્વચ્છ વર્કબેન્ચ પર મોનિટર, કીબોર્ડ, માઉસ અને સ્પીકર્સ મૂકો. તેમના કનેક્ટર પ્રકાર (HDMI, VGA, USB, 3.5mm જેક) ચકાસો."
                ),
                tipOrNote = LocalizedText("Note: Never force a USB or video connector in upside down.", "सुझाव: कभी भी यूएसबी या वीडियो केबल को जबरन उल्टा न लगाएं।", "નોંધ: USB કે HDMI કેબલને ક્યારેય ઉલટી દિશામાં બળપૂર્વક ન ભરાવો.")
            ),
            PracticalProcedureStep(
                stepNumber = 2,
                actionTitle = LocalizedText("Examine CPU Box / Cabinet Chassis", "कैबिनेट चेसिस का निरीक्षण करें", "કેબિનેટ ચેસિસનું નિરીક્ષણ કરો"),
                description = LocalizedText(
                    en = "Examine the desktop CPU Box / Cabinet from all sides. Identify front panel buttons (Power, Reset), front USB/audio ports, drive bays, rear I/O opening, and SMPS mounting area.",
                    hi = "डेस्कटॉप कैबिनेट का चारों तरफ से निरीक्षण करें। फ्रंट पैनल बटन (पावर, रीसेट), फ्रंट यूएसबी पोर्ट्स, ड्राइव बे और एसएमपीएस ब्रैकेट की पहचान करें।",
                    gu = "ડેસ્કટોપ કેબિનેટનું ચારેય બાજુથી નિરીક્ષણ કરો. ફ્રન્ટ પેનલ સ્વીચો (પાવર, રિસેટ), ફ્રન્ટ USB પોર્ટ્સ, ડ્રાઇવ બે અને SMPS ફિટિંગ જગ્યા જુઓ."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 3,
                actionTitle = LocalizedText("Identify the CPU Microprocessor Chip", "सीपीयू माइक्रोप्रोसेसर चिप की पहचान करें", "CPU માઇક્રોપ્રોસેસર ચિપની ઓળખ કરો"),
                description = LocalizedText(
                    en = "Carefully take the CPU chip from its anti-static tray holding it ONLY by its outer edges. Identify the gold triangle alignment mark (pin 1), the metallic IHS with model branding, and underside pin grid.",
                    hi = "एंटी-स्टैटिक ट्रे से सीपीयू चिप को केवल किनारों से पकड़कर उठाएं। सोने के त्रिकोण (पिन 1), मॉडल ब्रांडिंग युक्त मेटल IHS और नीचे के पिन ग्रिड की पहचान करें।",
                    gu = "એન્ટી-સ્ટેટિક ટ્રેમાંથી CPU ચિપને ફક્ત કિનારીઓથી પકડીને બહાર કાઢો. ગોલ્ડન ટ્રાયેંગલ (પિન 1), મોડેલ બ્રાન્ડિંગ વાળું IHS કવર અને પિન્સ તપાસો."
                ),
                tipOrNote = LocalizedText("Caution: Do NOT touch gold contacts or motherboard socket pins with bare fingers.", "सावधानी: नंगे हाथों से गोल्ड कॉन्टैक्ट्स या सॉकेट पिन्स को न छुएं।", "સાવધાની: સોકેટ પિન્સ કે ગોલ્ડ કોન્ટેક્ટ્સને આંગળીથી અડશો નહીં.")
            ),
            PracticalProcedureStep(
                stepNumber = 4,
                actionTitle = LocalizedText("Examine Motherboard Architecture & Slots", "मदरबोर्ड आर्किटेक्चर एवं स्लॉट्स का अध्ययन करें", "મધરબોર્ડ આર્કિટેક્ચર અને સ્લોટ્સ તપાસો"),
                description = LocalizedText(
                    en = "Locate the CPU socket with its retention lever, the 2/4 RAM DIMM slots with side latches, the PCIe x16 graphics slot, SATA ports, CMOS battery socket, and rear I/O connectors.",
                    hi = "सीपीयू सॉकेट (लीवर सहित), 2/4 रैम डिम स्लॉट, पीसीआईई x16 स्लॉट, साटा पोर्ट्स, सीएमओएस बैटरी और बैक पैनल पोर्ट्स का स्थान पहचानें।",
                    gu = "CPU સોકેટ (લિવર સાથે), 2/4 RAM સ્લોટ્સ, PCIe x16 સ્લોટ, SATA પોર્ટ્સ, CMOS બેટરી અને રિયર કનેક્ટર્સ શોધો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 5,
                actionTitle = LocalizedText("Inspect Storage Drives (HDD vs SSD)", "स्टोरेज ड्राइव्स (एचडीडी एवं एसएसडी) की जांच करें", "સ્ટોરેજ ડ્રાઇવ્સ (HDD અને SSD) તપાસો"),
                description = LocalizedText(
                    en = "Compare a 3.5-inch mechanical HDD with a 2.5-inch SATA SSD. Notice the weight difference, SATA 7-pin data interface, and 15-pin power connector on both drives.",
                    hi = "3.5-इंच मैकेनिकल एचडीडी की तुलना 2.5-इंच साटा एसएसडी से करें। दोनों के वजन, 7-पिन साटा डेटा इंटरफेस और 15-पिन पावर कनेक्टर को देखें।",
                    gu = "3.5-ઇંચ મિકેનિકલ HDD ની સરખામણી 2.5-ઇંચ SATA SSD સાથે કરો. વજનનો તફાવત, 7-પિન ડેટા પોર્ટ અને 15-પિન પાવર પોર્ટ જુઓ."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 6,
                actionTitle = LocalizedText("Inspect SMPS & Safety Labels", "एसएमपीएस एवं सुरक्षा लेबल का निरीक्षण करें", "SMPS અને સેફ્ટી લેબલ્સ તપાસો"),
                description = LocalizedText(
                    en = "Inspect the SMPS rating label noting total wattage (e.g., 450W/550W), amperage on +12V rails, and identify the 24-pin ATX, 4/8-pin CPU, and SATA power connectors.",
                    hi = "एसएमपीएस रेटिंग लेबल देखें जिसमें कुल वाटेज (450W), +12V एम्पीयर और 24-पिन एटीएक्स, सीपीयू 12V और साटा पावर कनेक्टर्स को पहचानें।",
                    gu = "SMPS નું રેટિંગ લેબલ જુઓ (જેમ કે 450W), +12V રેલ અને 24-પિન ATX, 4/8-પિન CPU તેમજ SATA પાવર કનેક્ટર્સ ઓળખો."
                ),
                tipOrNote = LocalizedText("CRITICAL: Never open or insert metal objects inside the SMPS housing.", "गंभीर चेतावनी: एसएमपीएस बॉक्स के अंदर कभी कोई धातु की वस्तु न डालें।", "ગંભીર ચેતવણી: SMPS બોક્સને ક્યારેય ખોલશો નહીં કે અંદર મેટલ ઓબ્જેક્ટ નાખશો નહીં.")
            )
        ),
        imageAssetPath = "file:///android_asset/practical/ch2/ch2_t1_peripherals_overview.jpg",
        imageCaption = LocalizedText(
            en = "Complete Desktop Hardware Classification: Input, Output, Internal Core & Rear I/O Ports",
            hi = "संपूर्ण डेस्कटॉप हार्डवेयर वर्गीकरण: इनपुट, आउटपुट, आंतरिक घटक एवं रियर I/O पोर्ट्स",
            gu = "સંપૂર્ણ ડેસ્કટોપ હાર્ડવેર વર્ગીકરણ: ઇનપુટ, આઉટપુટ, આંતરિક ભાગો અને રિયર I/O પોર્ટ્સ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText(
                en = "Hardware Components & Peripherals Identification Record",
                hi = "हार्डवेयर घटक एवं बाह्य उपकरण पहचान तालिका",
                gu = "હાર્ડવેર પાર્ટ્સ અને પેરિફેરલ્સ ઓળખ રેકોર્ડ"
            ),
            headers = listOf(
                LocalizedText("S.No.", "क्र.सं.", "ક્રમ"),
                LocalizedText("Component Name", "घटक का नाम", "પાર્ટ્સનું નામ"),
                LocalizedText("Category", "श्रेणी", "કેટેગરી"),
                LocalizedText("Interface / Form Factor", "इंटरफ़ेस / स्लॉट", "ઇન્ટરફેસ / સ્લોટ"),
                LocalizedText("Primary Function", "मुख्य कार्य", "મુખ્ય કાર્ય")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("1", "1", "1"),
                    LocalizedText("Monitor", "मॉनिटर (Monitor)", "મોનિટર (Monitor)"),
                    LocalizedText("External Output Peripheral", "बाहरी आउटपुट डिवाइस", "બાહ્ય આઉટપુટ ડિવાઇસ"),
                    LocalizedText("HDMI / DisplayPort / VGA", "एचडीएमआई / वीजीए", "HDMI / DisplayPort / VGA"),
                    LocalizedText("Displays operating system GUI, text, and visual media", "विजुअल डिस्प्ले और ग्राफिक्स प्रदर्शित करना", "ઓપરેટિંગ સિસ્ટમ ડિસ્પ્લે અને ગ્રાફિક્સ દર્શાવવું")
                ),
                listOf(
                    LocalizedText("2", "2", "2"),
                    LocalizedText("Keyboard", "कीबोर्ड (Keyboard)", "કીબોર્ડ (Keyboard)"),
                    LocalizedText("External Input Peripheral", "बाहरी इनपुट डिवाइस", "બાહ્ય ઇનપુટ ડિવાઇસ"),
                    LocalizedText("USB Type-A / Wireless Dongle", "यूएसबी / वायरलेस", "USB Type-A / વાયરલેસ"),
                    LocalizedText("Alphanumeric text typing, shortcuts, command entry", "टेक्स्ट और कमांड इनपुट करना", "ટેક્સ્ટ અને કમાન્ડ દાખલ કરવા")
                ),
                listOf(
                    LocalizedText("3", "3", "3"),
                    LocalizedText("CPU / Processor", "सीपीयू / प्रोसेसर (Processor)", "CPU / પ્રોસેસર (Processor)"),
                    LocalizedText("Internal Core Processing", "आंतरिक मुख्य प्रोसेसिंग", "આંતરિક મુખ્ય પ્રોસેસિંગ"),
                    LocalizedText("LGA / AM4 / AM5 Socket", "एलजीए / एएमडी सॉकेट", "LGA / AM4 / AM5 સોકેટ"),
                    LocalizedText("Brain of computer: arithmetic, logic, and instruction execution", "निर्देश निष्पादन और गणना करना (Brain)", "કોમ્પ્યુટરનું મગજ: ગણતરી અને કમાન્ડ પ્રોસેસિંગ")
                ),
                listOf(
                    LocalizedText("4", "4", "4"),
                    LocalizedText("CPU Box / Cabinet", "कैबिनेट / चेसिस (Cabinet)", "કેબિનેટ / ચેસિસ (Cabinet)"),
                    LocalizedText("Chassis Enclosure", "सिस्टम यूनिट आवरण", "સિસ્ટમ બોક્સ / કવર"),
                    LocalizedText("ATX / Micro-ATX Mid Tower", "एटीएक्स मिड टॉवर", "ATX / Micro-ATX ટાવર"),
                    LocalizedText("Housings, grounds, and protects all internal components", "आंतरिक हार्डवेयर को सुरक्षा व अर्थिंग देना", "તમામ આંતરિક પાર્ટ્સને ફિટિંગ અને રક્ષણ આપવું")
                ),
                listOf(
                    LocalizedText("5", "5", "5"),
                    LocalizedText("Motherboard", "मदरबोर्ड (Motherboard)", "મધરબોર્ડ (Motherboard)"),
                    LocalizedText("Internal System Backbone", "आंतरिक मुख्य बोर्ड", "આંતરિક મેઇન બોર્ડ"),
                    LocalizedText("ATX / Micro-ATX PCB", "एटीएक्स पीसीबी", "ATX / Micro-ATX PCB"),
                    LocalizedText("Interconnects CPU, RAM, storage, and all peripherals", "सभी हार्डवेयर घटकों को आपस में जोड़ना", "તમામ કમ્પોનન્ટ્સને એકબીજા સાથે જોડવા")
                ),
                listOf(
                    LocalizedText("6", "6", "6"),
                    LocalizedText("RAM (Memory)", "रैम (RAM DIMM)", "રેમ (RAM DIMM)"),
                    LocalizedText("Internal Primary Memory", "प्राथमिक वोलेटाइल मेमोरी", "પ્રાથમિક વોલેટાઇલ મેમરી"),
                    LocalizedText("288-Pin DDR4 / DDR5 DIMM", "डीडीआर4 / डीडीआर5 डिम", "288-પિન DDR4 / DDR5 DIMM"),
                    LocalizedText("Ultra-fast volatile workspace for active programs", "सक्रिय प्रोग्राम्स के लिए तीव्र मेमोरी", "ચાલુ પ્રોગ્રામ્સ માટે હાઇ-સ્પીડ મેમરી")
                ),
                listOf(
                    LocalizedText("7", "7", "7"),
                    LocalizedText("SSD (Solid State Drive)", "एसएसडी (Solid State Drive)", "SSD (સોલિડ સ્ટેટ ડ્રાઇવ)"),
                    LocalizedText("Internal Secondary Storage", "सेकेंडरी नॉन-वोलेटाइल स्टोरेज", "સેકન્ડરી નોન-વોલેટાઇલ સ્ટોરેજ"),
                    LocalizedText("SATA III 6Gbps / M.2 NVMe", "साटा III / एम.2", "SATA III / M.2 NVMe"),
                    LocalizedText("High-speed permanent OS and application storage", "स्थायी उच्च गति डेटा और ओएस स्टोरेज", "હાઇ સ્પીડ પરમેનન્ટ ઓપરેટિંગ સિસ્ટમ સ્ટોરેજ")
                ),
                listOf(
                    LocalizedText("8", "8", "8"),
                    LocalizedText("SMPS Power Supply", "एसएमपीएस (Power Supply)", "SMPS (પાવર સપ્લાય)"),
                    LocalizedText("Internal Power Converter", "पावर सप्लाई कनवर्टर", "પાવર કન્વર્ટર યુનિટ"),
                    LocalizedText("ATX 12V (+12V, +5V, +3.3V)", "एटीएक्स 12V डीसी", "ATX 12V (+12V, +5V, +3.3V)"),
                    LocalizedText("Converts 230V AC to regulated DC voltages for PC", "230V AC को PC हेतु DC में बदलना", "230V AC નું નિયંત્રિત DC માં રૂપાંતર કરવું")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Always wear an anti-static ESD wrist strap grounded to unpainted metal before touching internal parts.", "आंतरिक घटकों को छूने से पहले अनपेंटेड मेटल से जुड़े एंटी-स्टैटिक ईएसडी रिस्ट स्ट्रैप पहनें।", "આંતરિક પાર્ટ્સ અડતા પહેલાં એન્ટી-સ્ટેટિક કાંડાનો પટ્ટો (ESD) પહેરો."),
            LocalizedText("Hold the CPU strictly by its substrate edges; never touch bottom gold pins or motherboard socket pins.", "सीपीयू को हमेशा किनारों से पकड़ें; नीचे की सोने की पिनों या सॉकेट को न छुएं।", "CPU ને માત્ર કિનારીઓથી પકડો; પિન્સને ક્યારેય સ્પર્શ કરશો નહીં."),
            LocalizedText("Differentiate CPU (processor chip) from Cabinet (chassis). Never refer to the entire tower as the CPU.", "सीपीयू (चिप) और कैबिनेट (बॉक्स) में अंतर रखें। पूरे टॉवर को सीपीयू न कहें।", "CPU (ચિપ) અને કેબિનેટ (બોક્સ) વચ્ચે ભેદ રાખો. આખા ટાવરને CPU ન કહો."),
            LocalizedText("CRITICAL: Under no circumstances should students disassemble or open the internal casing of the SMPS.", "गंभीर चेतावनी: किसी भी परिस्थिति में छात्र एसएमपीएस के आंतरिक आवरण को न खोलें।", "ગંભીર ચેતવણી: વિદ્યાર્થીઓએ ક્યારેય SMPS બોક્સનું કવર ખોલવું નહીં.")
        ),
        result = LocalizedText(
            en = "Successfully identified and examined all desktop internal hardware components (CPU, Motherboard, RAM, SSD/HDD, SMPS, Heatsink, CMOS) and external peripherals (Monitor, Keyboard, Mouse, Speakers, UPS), noting their specifications, connectors, and operational roles.",
            hi = "डेस्कटॉप के सभी आंतरिक हार्डवेयर घटकों (सीपीयू, मदरबोर्ड, रैम, एसएसडी/एचडीडी, एसएमपीएस, हीटसिंक, सीएमओएस) और बाहरी बाह्य उपकरणों (मॉनिटर, कीबोर्ड, माउस, स्पीकर, यूपीएस) की सफलतापूर्वक पहचान और परीक्षण किया गया।",
            gu = "ડેસ્કટોપના તમામ આંતરિક હાર્ડવેર ઘટકો (CPU, મધરબોર્ડ, RAM, SSD/HDD, SMPS, હીટસિંક, CMOS) અને બાહ્ય પેરિફેરલ્સ (મોનિટર, કીબોર્ડ, માઉસ, સ્પીકર્સ, UPS) ની સફળતાપૂર્વક ઓળખ અને ચકાસણી પૂર્ણ થઈ."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(
                id = 1,
                question = LocalizedText(
                    en = "What is the key difference between a CPU and a CPU Box (Cabinet)?",
                    hi = "सीपीयू और सीपीयू बॉक्स (कैबिनेट) में क्या मुख्य अंतर है?",
                    gu = "CPU અને CPU બોક્સ (કેબિનેટ) વચ્ચે મુખ્ય તફાવત શું છે?"
                ),
                answer = LocalizedText(
                    en = "The CPU (Central Processing Unit) is the small silicon microprocessor chip inside the motherboard socket that executes instructions. The CPU Box (Cabinet/Chassis) is the outer metal enclosure housing the motherboard, power supply, drives, and all internal hardware.",
                    hi = "सीपीयू (सेंट्रल प्रोसेसिंग यूनिट) मदरबोर्ड सॉकेट में स्थित छोटी सिलिकॉन माइक्रोप्रोसेसर चिप है जो निर्देशों को प्रोसेस करती है। जबकि सीपीयू बॉक्स (कैबिनेट) धातु का बाहरी आवरण है जिसमें मदरबोर्ड, पावर सप्लाई और सभी ड्राइव्स फिट होते हैं।",
                    gu = "CPU એ મધરબોર્ડમાં લાગેલી નાની સિલિકોન માઇક્રોપ્રોસેસર ચિપ છે જે ગણતરી અને પ્રોસેસિંગ કરે છે. જ્યારે CPU બોક્સ (કેબિનેટ) એ બહારનું મેટલ બોક્સ છે જે તમામ હાર્ડવેરને અંદર સાચવે છે."
                ),
                category = LocalizedText("Architecture", "आर्किटेक्चर", "આર્કિટેક્ચર")
            ),
            PracticalVivaQuestion(
                id = 2,
                question = LocalizedText(
                    en = "What does SMPS stand for and what voltages does it produce?",
                    hi = "SMPS का पूरा नाम क्या है और यह कौन-से वोल्टेज प्रदान करता है?",
                    gu = "SMPS નું પૂરું નામ શું છે અને તે કયા વોલ્ટેજ આપે છે?"
                ),
                answer = LocalizedText(
                    en = "SMPS stands for Switched Mode Power Supply. It converts 230V AC mains into regulated DC voltages: +12V (for CPU, fans, motors), +5V (for motherboard logic, USB, drives), and +3.3V (for chipset, RAM).",
                    hi = "SMPS का पूरा नाम Switched Mode Power Supply है। यह 230V AC को डीसी वोल्टेज: +12V (सीपीयू, पंखे), +5V (मदरबोर्ड, यूएसबी) और +3.3V (रैम, चिपसेट) में परिवर्तित करता है।",
                    gu = "SMPS એટલે Switched Mode Power Supply. તે 230V AC ને DC વોલ્ટેજમાં ફેરવે છે: +12V (CPU, ફેન), +5V (મધરબોર્ડ, USB) અને +3.3V (RAM, ચિપસેટ)."
                ),
                category = LocalizedText("Power System", "विद्युत प्रणाली", "પાવર સિસ્ટમ")
            ),
            PracticalVivaQuestion(
                id = 3,
                question = LocalizedText(
                    en = "Why should you never open an SMPS casing?",
                    hi = "एसएमपीएस के कवर को कभी क्यों नहीं खोलना चाहिए?",
                    gu = "SMPS ના કવરને ક્યારેય કેમ ખોલવું ન જોઈએ?"
                ),
                answer = LocalizedText(
                    en = "The SMPS contains large electrolytic capacitors that hold lethal high-voltage electrical charges (up to 400V DC) for a long time even after the power cable is unplugged. Touching internal circuitry can cause fatal electric shocks.",
                    hi = "एसएमपीएस में बड़े इलेक्ट्रोलाइटिक कैपेसिटर होते हैं जो प्लग निकालने के बाद भी काफी समय तक जानलेवा उच्च वोल्टेज (400V DC तक) बनाए रखते हैं। आंतरिक घटकों को छूने से जानलेवा करंट लग सकता है।",
                    gu = "SMPS માં મોટા કેપેસિટર્સ હોય છે જે અનપ્લગ કર્યા પછી પણ લાંબા સમય સુધી 400V DC જેટલો જીવલેણ કરંટ સંગ્રહી રાખે છે. અંદર સ્પર્શ કરવાથી ગંભીર શોક લાગી શકે છે."
                ),
                category = LocalizedText("Safety", "सुरक्षा", "સલામતી")
            ),
            PracticalVivaQuestion(
                id = 4,
                question = LocalizedText(
                    en = "What is the primary advantage of an SSD over a traditional HDD?",
                    hi = "पारंपरिक एचडीडी की तुलना में एसएसडी का प्राथमिक लाभ क्या है?",
                    gu = "સામાન્ય HDD ની સરખામણીમાં SSD નો મુખ્ય ફાયદો શું છે?"
                ),
                answer = LocalizedText(
                    en = "SSDs have no mechanical moving parts; they store data electronically on NAND flash memory. As a result, SSDs are completely silent, highly resistant to physical vibration, consume less power, and deliver data transfer speeds 5 to 30 times faster than mechanical HDDs.",
                    hi = "एसएसडी में कोई यांत्रिक गतिमान भाग नहीं होते; यह डेटा को इलेक्ट्रॉनिक फ्लैश चिप्स पर स्टोर करता है। इसलिए यह शांत, झटकों से सुरक्षित, कम बिजली खपत करने वाला और एचडीडी से 5 से 30 गुना तेज होता है।",
                    gu = "SSD માં કોઈ મુવિંગ પાર્ટ્સ નથી હોતા; તે ઇલેક્ટ્રોનિક NAND ફ્લેશ પર ડેટા સાચવે છે. જેથી તે અવાજરહિત, આંચકા સામે સુરક્ષિત અને HDD કરતાં 5 થી 30 ગણી વધુ ઝડપ આપે છે."
                ),
                category = LocalizedText("Storage", "स्टोरेज", "સ્ટોરેજ")
            ),
            PracticalVivaQuestion(
                id = 5,
                question = LocalizedText(
                    en = "What is the purpose of the CMOS battery on the motherboard?",
                    hi = "मदरबोर्ड पर सीएमओएस (CMOS) बैटरी का क्या उद्देश्य है?",
                    gu = "મધરબોર્ડ પર CMOS બેટરીનો શો ઉપયોગ છે?"
                ),
                answer = LocalizedText(
                    en = "The CMOS CR2032 3V battery continuously powers the Real-Time Clock (RTC) chip and preserves customized BIOS/UEFI settings (system date, time, boot sequence) when the PC is switched off.",
                    hi = "सीएमओएस CR2032 3V बैटरी रियल-टाइम क्लॉक (RTC) को बिजली देती है और कंप्यूटर बंद रहने पर भी बायोस/यूईएफआई सेटिंग्स (दिनांक, समय, बूट क्रम) को सुरक्षित रखती है।",
                    gu = "CMOS CR2032 3V બેટરી રીઅલ-ટાઇમ ક્લોક (RTC) ચાલુ રાખે છે અને PC બંધ હોય ત્યારે BIOS ના સેટિંગ્સ (તારીખ, સમય, બૂટ ક્રમ) સાચવી રાખે છે."
                ),
                category = LocalizedText("Motherboard", "मदरबोर्ड", "મધરબોર્ડ")
            ),
            PracticalVivaQuestion(
                id = 6,
                question = LocalizedText(
                    en = "What is the function of the notch on a RAM DIMM stick?",
                    hi = "रैम डिम (RAM DIMM) स्टिक पर खांचे (Notch) का क्या कार्य है?",
                    gu = "RAM DIMM સ્ટિક પરના ખાંચા (Notch) નું શું કાર્ય છે?"
                ),
                answer = LocalizedText(
                    en = "The alignment notch prevents the RAM module from being inserted backwards and prevents incompatible RAM generations (e.g., DDR3 into DDR4, DDR4 into DDR5) from being plugged into the wrong motherboard slots.",
                    hi = "रैम पर बना खांचा (Notch) मॉड्यूल को उल्टा लगने से रोकता है और असंगत पीढ़ी (जैसे DDR3 को DDR4 में या DDR4 को DDR5 में) के स्लॉट में गलत लगने से बचाता है।",
                    gu = "રેમ પરનો ખાંચો તેને ઉલટી દિશામાં બેસતા અટકાવે છે અને ખોટી જનરેશન (જેમ કે DDR4 ને DDR5 માં) ના સ્લોટમાં ફિટ થવાથી બચાવે છે."
                ),
                category = LocalizedText("Memory", "मेमोरी", "મેમરી")
            ),
            PracticalVivaQuestion(
                id = 7,
                question = LocalizedText(
                    en = "Why is thermal paste applied between the CPU and its heat sink?",
                    hi = "सीपीयू और उसके हीटसिंक के बीच थर्मल पेस्ट क्यों लगाई जाती है?",
                    gu = "CPU અને હીટસિંક વચ્ચે થર્મલ પેસ્ટ કેમ લગાવવામાં આવે છે?"
                ),
                answer = LocalizedText(
                    en = "Metal surfaces of the CPU and heat sink have microscopic air gaps that act as thermal insulators. Thermal paste fills these voids, conducting heat rapidly from the CPU lid into the heat sink fins.",
                    hi = "सीपीयू और हीटसिंक की धातु की सतहों में सूक्ष्म वायु रिक्तियां होती हैं जो ऊष्मा रोधक का काम करती हैं। थर्मल पेस्ट इन रिक्तियों को भरकर गर्मी को तेजी से हीटसिंक में स्थानांतरित करता है।",
                    gu = "CPU અને હીટસિંકની સપાટી વચ્ચે રહેલી હવાની જગ્યા ગરમી રોકે છે. થર્મલ પેસ્ટ આ જગ્યાઓ પૂરીને ગરમી ઝડપથી હીટસિંકમાં પહોંચાડે છે."
                ),
                category = LocalizedText("Cooling", "कूलिंग सिस्टम", "કૂલિંગ સિસ્ટમ")
            ),
            PracticalVivaQuestion(
                id = 8,
                question = LocalizedText(
                    en = "Which motherboard slot is used for installing a dedicated high-performance Graphics Card?",
                    hi = "समर्पित उच्च-प्रदर्शन ग्राफिक्स कार्ड लगाने के लिए मदरबोर्ड के किस स्लॉट का उपयोग किया जाता है?",
                    gu = "હાઈ-પરફોર્મન્સ ગ્રાફિક્સ કાર્ડ લગાવવા મધરબોર્ડના કયા સ્લોટનો ઉપયોગ થાય છે?"
                ),
                answer = LocalizedText(
                    en = "The PCI Express x16 (PCIe x16) slot is used for graphics cards because it provides 16 high-speed serial data lanes directly connected to the CPU for maximum bandwidth.",
                    hi = "PCI Express x16 (PCIe x16) स्लॉट का उपयोग ग्राफिक्स कार्ड के लिए किया जाता है क्योंकि यह अधिकतम बैंडविड्थ के लिए सीधे सीपीयू से जुड़ी 16 हाई-स्पीड डेटा लेन प्रदान करता है।",
                    gu = "PCI Express x16 (PCIe x16) સ્લોટ વપરાય છે, કારણ કે તે મહત્તમ બેન્ડવિડ્થ માટે CPU સાથે સીધા 16 હાઇ-સ્પીડ ડેટા લેન્સ પૂરા પાડે છે."
                ),
                category = LocalizedText("Expansion Slots", "एक्सपेंशन स्लॉट", "એક્સપાન્શન સ્લોટ્સ")
            ),
            PracticalVivaQuestion(
                id = 9,
                question = LocalizedText(
                    en = "What are the common display ports found on modern desktop monitors?",
                    hi = "आधुनिक डेस्कटॉप मॉनिटर पर पाए जाने वाले सामान्य डिस्प्ले पोर्ट कौन-से हैं?",
                    gu = "આધુનિક ડેસ્કટોપ મોનિટર પર કયા મુખ્ય ડિસ્પ્લે પોર્ટ્સ જોવા મળે છે?"
                ),
                answer = LocalizedText(
                    en = "The most common ports are HDMI (High-Definition Multimedia Interface carrying digital video and multi-channel audio), DisplayPort (high refresh rate digital video), and legacy 15-pin analog VGA (D-Sub).",
                    hi = "सबसे सामान्य पोर्ट हैं HDMI (डिजिटल वीडियो और ऑडियो), DisplayPort (उच्च रिफ्रेश रेट डिजिटल वीडियो) और पुराना 15-पिन एनालॉग VGA (D-Sub)।",
                    gu = "મુખ્ય પોર્ટ્સમાં HDMI (ડિજિટલ વિડીયો અને ઓડિયો), DisplayPort (હાઇ રિફ્રેશ રેટ વિડીયો) અને જૂનો 15-પિન એનાલોગ VGA શામેલ છે."
                ),
                category = LocalizedText("Peripherals", "बाह्य उपकरण", "પેરિફેરલ્સ")
            ),
            PracticalVivaQuestion(
                id = 10,
                question = LocalizedText(
                    en = "What is the function of a UPS in a desktop computer setup?",
                    hi = "डेस्कटॉप कंप्यूटर सेटअप में यूपीएस (UPS) का क्या कार्य है?",
                    gu = "ડેસ્કટોપ કોમ્પ્યુટર સેટઅપમાં UPS નું શું કામ છે?"
                ),
                answer = LocalizedText(
                    en = "A UPS (Uninterruptible Power Supply) supplies emergency battery power during sudden power failures, giving users 10-15 minutes to save documents and safely shut down Windows, while also protecting the PC against power surges.",
                    hi = "यूपीएस अचानक बिजली जाने पर आपातकालीन बैटरी बैकअप प्रदान करता है, जिससे फाइलों को सेव करने और विंडोज को सुरक्षित रूप से शट डाउन करने के लिए 10-15 मिनट मिलते हैं, और यह सर्ज प्रोटेक्शन भी देता है।",
                    gu = "UPS અચાનક વીજળી ગુલ થતાં બેટરી બેકઅપ આપે છે, જેથી કામ સાચવી PC સલામત રીતે બંધ કરવા માટે 10-15 મિનિટ મળે છે, અને પાવર સર્જથી રક્ષણ આપે છે."
                ),
                category = LocalizedText("Power & Protection", "पावर एवं सुरक्षा", "પાવર અને સલામતી")
            )
        ),
        importantPoints = listOf(
            LocalizedText("The CPU is the silicon chip on the motherboard; the Cabinet is the outer metal case. Never mix them up.", "सीपीयू मदरबोर्ड पर लगी सिलिकॉन चिप है; कैबिनेट बाहरी बॉक्स है। दोनों में भ्रमित न हों।", "CPU એ મધરબોર્ડ પરની ચિપ છે; કેબિનેટ બહારનું બોક્સ છે. ક્યારેય ગૂંચવણ ન કરવી."),
            LocalizedText("Never open an SMPS box—high-voltage capacitors hold lethal charges even when unplugged.", "एसएमपीएस बॉक्स कभी न खोलें—प्लग निकालने के बाद भी कैपेसिटर में घातक करंट रहता है।", "SMPS બોક્સ ક્યારેય ખોલવું નહીં—અનપ્લગ હોય ત્યારે પણ કેપેસિટરમાં જીવલેણ કરંટ હોય છે."),
            LocalizedText("SSDs use silent NAND flash memory and are up to 30 times faster than mechanical HDDs.", "एसएसडी शांत नंद फ्लैश चिप्स का उपयोग करती है और एचडीडी से 30 गुना तक तेज होती है।", "SSD સાયલન્ટ NAND ફ્લેશ વાપરે છે અને મિકેનિકલ HDD કરતાં 30 ગણી ઝડપી હોય છે."),
            LocalizedText("Always wear an anti-static ESD wrist strap when handling sensitive microchips like CPU and RAM.", "सीपीयू और रैम जैसे संवेदनशील चिप्स को छूते समय हमेशा एंटी-स्टैटिक ईएसडी स्ट्रैप पहनें।", "CPU અને RAM જેવા સંવેદનશીલ પાર્ટ્સ અડતી વખતે હંમેશા ESD સ્ટ્રેપ પહેરો.")
        )
    )

    val topic2 = PracticalTopic(
        id = 2,
        topicNumber = "Topic 2",
        title = LocalizedText(
            en = "Assemble components of a desktop computer",
            hi = "डेस्कटॉप कंप्यूटर के घटकों को असेंबल करना (Assemble Components)",
            gu = "ડેસ્કટોપ કોમ્પ્યુટરના ઘટકોને એસેમ્બલ કરવા (Assemble Components)"
        ),
        shortDescription = LocalizedText(
            en = "Complete hands-on step-by-step assembly of a desktop PC from bare cabinet to working first-boot POST verification.",
            hi = "कैबिनेट से लेकर प्रथम बूट पोस्ट सत्यापन तक डेस्कटॉप पीसी का संपूर्ण चरणबद्ध असेंबली कार्य।",
            gu = "ખાલી કેબિનેટથી લઈને ફર્સ્ટ બૂટ POST વેરિફિકેશન સુધી ડેસ્કટોપ પીસીનું સંપૂર્ણ સ્ટેપ-બાય-સ્ટેપ એસેમ્બલી કાર્ય."
        ),
        aim = LocalizedText(
            en = "To assemble all hardware components of a desktop computer system step-by-step inside a computer cabinet, connect all internal power and data cables, wire front panel headers, attach external peripherals, and verify successful first boot through Power-On Self-Test (POST).",
            hi = "कंप्यूटर कैबिनेट के अंदर डेस्कटॉप कंप्यूटर सिस्टम के सभी हार्डवेयर घटकों को चरणबद्ध रूप से असेंबल करना, सभी आंतरिक पावर और डेटा केबल जोड़ना, फ्रंट पैनल वायरिंग करना, बाहरी बाह्य उपकरणों को जोड़ना और पावर-ऑन सेल्फ-टेस्ट (POST) द्वारा सफल प्रथम बूट का सत्यापन करना।",
            gu = "કોમ્પ્યુટર કેબિનેટમાં ડેસ્કટોપ કોમ્પ્યુટરના તમામ હાર્ડવેર પાર્ટ્સને સ્ટેપ-બાય-સ્ટેપ એસેમ્બલ કરવા, તમામ ઇન્ટરનલ પાવર અને ડેટા કેબલ્સ જોડવા, ફ્રન્ટ પેનલ હેડર્સ વાયરિંગ કરવું, બાહ્ય સાધનો જોડી પ્રથમ બૂટ POST સફળતાપૂર્વક ચકાસવું."
        ),
        learningObjectives = listOf(
            LocalizedText(
                en = "Follow systematic ESD-safe preparation procedures before touching sensitive computer components.",
                hi = "संवेदनशील घटकों को छूने से पहले व्यवस्थित ईएसडी-सुरक्षित तैयारी प्रक्रियाओं का पालन करना।",
                gu = "સંવેદનશીલ પાર્ટ્સ અડતા પહેલાં પદ્ધતિસરની ESD સુરક્ષા પ્રક્રિયાઓનું પાલન કરવું."
            ),
            LocalizedText(
                en = "Install CPU processor with Zero Insertion Force (ZIF) into motherboard socket matching pin 1 alignment.",
                hi = "पिन 1 संरेखण का मिलान करते हुए जीरो इंसर्शन फोर्स (ZIF) के साथ सीपीयू प्रोसेसर स्थापित करना।",
                gu = "ઝીરો ઇન્સર્શન ફોર્સ (ZIF) સાથે પિન 1 ટ્રાયેંગલ મેચ કરી CPU ને સોકેટમાં બેસાડવું."
            ),
            LocalizedText(
                en = "Apply thermal compound and securely lock the heatsink fan assembly onto the motherboard.",
                hi = "थर्मल कंपाउंड लगाना और मदरबोर्ड पर हीटसिंक फैन असेंबली को सुरक्षित रूप से लॉक करना।",
                gu = "થર્મલ પેસ્ટ લગાવવી અને મધરબોર્ડ પર હીટસિંક ફેન એસેમ્બલીને યોગ્ય રીતે લોક કરવી."
            ),
            LocalizedText(
                en = "Mount motherboard with brass standoffs, install SMPS, and seat RAM modules into correct dual-channel DIMM slots.",
                hi = "ब्रास स्टैंडऑफ के साथ मदरबोर्ड लगाना, एसएमपीएस स्थापित करना और रैम को सही डिम स्लॉट में लगाना।",
                gu = "બ્રાસ સ્ટેન્ડઓફ સાથે મધરબોર્ડ ફીટ કરવું, SMPS બેસાડવું અને રેમ મોડ્યુલને સ્લોટમાં ક્લિક કરવું."
            ),
            LocalizedText(
                en = "Correctly wire front panel headers: Power SW, Reset SW, HDD LED, Power LED, Front USB, and HD Audio.",
                hi = "फ्रंट पैनल हेडर्स (पावर स्विच, रीसेट, एचडीडी एलईडी, पावर एलईडी, यूएसबी, ऑडियो) की सही वायरिंग करना।",
                gu = "ફ્રન્ટ પેનલ હેડર્સ (પાવર સ્વીચ, રિસેટ, HDD એલઇડી, પાવર એલઇડી, USB, ઓડિયો) નું સાચું વાયરિંગ કરવું."
            ),
            LocalizedText(
                en = "Conduct first boot, verify fan spinning, listen for POST beep, and access BIOS/UEFI setup to verify detected hardware.",
                hi = "प्रथम बूट करना, पंखे का घूमना देखना, पोस्ट बीप सुनना और बायोस/यूईएफआई सेटअप में हार्डवेयर सत्यापित करना।",
                gu = "ફર્સ્ટ બૂટ કરવું, ફેન રોટેશન તપાસવું, POST બીપ સાંભળવી અને BIOS માં ડિટેક્ટ થયેલ હાર્ડવેર ચકાસવું."
            )
        ),
        requirements = listOf(
            LocalizedText("Desktop Mid-Tower Cabinet with side panel screws", "साइड पैनल स्क्रू वाला डेस्कटॉप मिड-टॉवर कैबिनेट", "ડેસ્કટોપ મિડ-ટાવર કેબિનેટ અને સ્ક્રૂ"),
            LocalizedText("Switched Mode Power Supply (SMPS) with 4 mounting screws", "एसएमपीएस पावर सप्लाई एवं 4 हेक्स स्क्रू", "SMPS પાવર સપ્લાય અને 4 માઉન્ટિંગ સ્ક્રૂ"),
            LocalizedText("Microprocessor (Intel Core / AMD Ryzen)", "माइक्रोप्रोसेसर चिप (इंटेल / एएमडी)", "માઇક્રોપ્રોસેસર (ઇન્ટેલ / એએમડી)"),
            LocalizedText("Motherboard with I/O Shield plate & Brass standoffs", "मदरबोर्ड, बैक I/O शील्ड और ब्रास स्टैंडऑफ्स", "મધરબોર્ડ, I/O શીલ્ડ અને બ્રાસ સ્ટેન્ડઓફ્સ"),
            LocalizedText("CPU Heatsink cooling fan with 4-pin PWM connector", "सीपीयू हीटसिंक कूलिंग फैन", "CPU હીટસિંક કૂલિંગ ફેન (4-પિન)"),
            LocalizedText("High-grade thermal conductive paste syringe", "थर्मल कंडक्टिव पेस्ट सिरिंज", "થર્મલ પેસ્ટ સિરીંજ"),
            LocalizedText("DDR4 / DDR5 RAM DIMM module(s)", "डीडीआर4 / डीडीआर5 रैम मॉड्यूल", "DDR4 / DDR5 RAM મોડ્યુલ"),
            LocalizedText("SATA SSD or 3.5-inch HDD with SATA data cable", "साटा एसएसडी / एचडीडी एवं साटा डेटा केबल", "SATA SSD / 3.5-ઇંચ HDD અને સાટા કેબલ"),
            LocalizedText("Phillips head #2 magnetic screwdriver and zip ties", "फिलिप्स #2 पेचकस और केबल टाई", "ફિલિપ્સ #2 સ્ક્રૂડ્રાઇવર અને કેબલ ટાઇ"),
            LocalizedText("Anti-static ESD wrist strap and rubber workbench mat", "एंटी-स्टैटिक ईएसडी स्ट्रैप और रबर मैट", "એન્ટી-સ્ટેટિક કાંડાનો પટ્ટો (ESD) અને રબર મેટ"),
            LocalizedText("Monitor with HDMI/VGA cable, USB Keyboard, Optical Mouse, Power Cords", "मॉनिटर, कीबोर्ड, माउस एवं पावर केबल", "મોનિટર, કીબોર્ડ, માઉસ અને પાવર કેબલ્સ")
        ),
        introduction = LocalizedText(
            en = "Desktop PC assembly is a fundamental practical skill for ITI COPA students. An organized, systematic assembly procedure ensures all sensitive microelectronics operate at peak performance without thermal throttling or short-circuit failures. In this exercise, students learn every mechanical and electrical assembly step—from chassis preparation and processor seating to front panel pin header wiring and BIOS POST verification.",
            hi = "डेस्कटॉप पीसी असेंबली आईटीआई कोपा छात्रों के लिए एक अनिवार्य व्यावहारिक कौशल है। एक व्यवस्थित असेंबली प्रक्रिया यह सुनिश्चित करती है कि सभी संवेदनशील घटक बिना किसी शॉर्ट-सर्किट या हीटिंग समस्या के उच्चतम प्रदर्शन करें। इस अभ्यास में छात्र कैबिनेट तैयारी और प्रोसेसर स्थापना से लेकर फ्रंट पैनल वायरिंग और बायोस पोस्ट सत्यापन तक के सभी चरण सीखते हैं।",
            gu = "ડેસ્કટોપ પીસી એસેમ્બલી એ ITI કોપા વિદ્યાર્થીઓ માટે પાયાનું પ્રેક્ટિકલ કૌશલ્ય છે. પદ્ધતિસરની એસેમ્બલી કરવાથી તમામ પાર્ટ્સ શોર્ટ-સર્કિટ કે હીટિંગ વિના ઉત્તમ કામગીરી આપે છે. આ પ્રેક્ટિકલમાં વિદ્યાર્થીઓ કેબિનેટ પ્રિપરેશન અને પ્રોસેસર ફિટિંગથી માંડીને ફ્રન્ટ પેનલ વાયરિંગ અને BIOS POST વેરિફિકેશન સુધીના તમામ સ્ટેપ્સ શીખશે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "Phase 1: Workspace Preparation & Electrostatic Discharge (ESD) Safety",
                    hi = "चरण 1: कार्यक्षेत्र की तैयारी एवं ईएसडी सुरक्षा (ESD Safety)",
                    gu = "તબક્કો 1: વર્કસ્પેસ તૈયારી અને ઇલેક્ટ્રોસ્ટેટિક ડિસ્ચાર્જ (ESD) સુરક્ષા"
                ),
                content = LocalizedText(
                    en = "Electrostatic Discharge (ESD) is the invisible enemy of silicon chips. Walking across a synthetic carpet can build up over 5,000 volts of static electricity in your body. While humans cannot feel discharges below 3,000 volts, as little as 100 volts can permanently damage microscopic transistor gates inside a CPU or RAM chip. Prepare an uncluttered, dry wooden workbench covered with an anti-static rubber mat. Wear an anti-static ESD wrist strap clamped to an unpainted grounded metal surface (such as the bare metal chassis of the cabinet). Disconnect all mains AC power cords before starting.",
                    hi = "इलेक्ट्रोस्टैटिक डिस्चार्ज (ESD) सिलिकॉन माइक्रोचिप्स का अदृश्य शत्रु है। कालीन पर चलने से शरीर में 5,000 वोल्ट तक का स्थैतिक करंट पैदा हो सकता है। मनुष्य 3,000 वोल्ट से कम के झटके महसूस नहीं कर सकता, लेकिन केवल 100 वोल्ट का करंट सीपीयू या रैम के ट्रांजिस्टर को नष्ट कर सकता है। साफ, सूखी लकड़ी की मेज पर एंटी-स्टैटिक रबर मैट बिछाएं। धातु से जुड़े एंटी-स्टैटिक ईएसडी स्ट्रैप को पहनें। काम शुरू करने से पहले मुख्य बिजली के तार पूरी तरह अलग कर लें।",
                    gu = "ઇલેક્ટ્રોસ્ટેટિક ડિસ્ચાર્જ (ESD) એ સિલિકોન ચિપ્સનો અદ્રશ્ય દુશ્મન છે. આપણા શરીરમાં 5,000 વોલ્ટ સુધીનો સ્ટેટિક ચાર્જ હોઈ શકે છે. માણસ 3,000 વોલ્ટથી નીચેનો આંચકો અનુભવી શકતો નથી, પણ માત્ર 100 વોલ્ટ CPU કે RAM ના ટ્રાન્ઝિસ્ટરને કાયમ માટે બાળી શકે છે. લાકડાના ટેબલ પર એન્ટી-સ્ટેટિક મેટ પાથરો. એન્ટી-સ્ટેટિક રિસ્ટ સ્ટ્રેપ પહેરી કેબિનેટના મેટલ પાર્ટ સાથે જોડો. પાવર કેબલ્સ પહેલાથી જ ડિસ્કનેક્ટ રાખો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Zero Power Rule: Work strictly on unpowered hardware. Mains cords must remain disconnected.", "शून्य पावर नियम: बिना बिजली वाले हार्डवेयर पर काम करें। पावर केबल हमेशा अलग रखें।", "ઝીરો પાવર નિયમ: પાવર વગર જ કામ કરવું. મેઇન્સ પ્લગ બહાર રાખવો."),
                    LocalizedText("Grounding: Touch unpainted metal of the chassis frequently to neutralize residual body charge.", "ग्राउंडिंग: शरीर के स्थैतिक चार्ज को निष्क्रिय करने हेतु बिना पेंट वाले धातु को बार-बार छुएं।", "ગ્રાઉન્ડિંગ: ચાર્જ દૂર કરવા માટે કેબિનેટના મેટલને વારંવાર સ્પર્શ કરો.")
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "Phase 2: Installing the SMPS (Power Supply Unit)",
                    hi = "चरण 2: एसएमपीएस (पावर सप्लाई) स्थापित करना",
                    gu = "તબક્કો 2: SMPS (પાવર સપ્લાય યુનિટ) ઇન્સ્ટોલ કરવું"
                ),
                content = LocalizedText(
                    en = "Place the empty PC cabinet flat on the workbench. Remove both left and right side panels by unscrewing rear thumbscrews. Position the SMPS inside the rear top or bottom power supply bracket with its intake cooling fan oriented toward the cabinet ventilation filter. Push the SMPS firmly against the rear chassis cutout until screw holes align. Secure the SMPS from the outside using four coarse-thread #6-32 hexagonal screws.",
                    hi = "खाली पीसी कैबिनेट को मेज पर सपाट रखें। पीछे के थम्बस्क्रू खोलकर दोनों साइड पैनल हटा दें। एसएमपीएस को रियर ब्रैकेट में रखें ताकि उसका कूलिंग पंखा वेंटिलेशन ग्रिल की तरफ हो। एसएमपीएस को पीछे के कटआउट से सटाकर चार #6-32 हेक्सागोनल स्क्रू से कसकर सुरक्षित करें।",
                    gu = "ખાલી પીસી કેબિનેટને ટેબલ પર મૂકો. પાછળના સ્ક્રૂ ખોલી બંને સાઇડ પેનલ હટાવો. SMPS ને પાછળના બ્રેકેટમાં મૂકો જેથી તેનો કૂલિંગ ફેન વેન્ટિલેશન ફિલ્ટર તરફ રહે. પાછળથી ચાર #6-32 હેક્સ સ્ક્રૂ વડે SMPS ને મજબૂત રીતે ફિટ કરો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Fan Orientation: Ensure the PSU fan draws cool external air and exhausts hot air out the back.", "पंखा संरेखण: सुनिश्चित करें कि पंखा बाहरी ठंडी हवा खींचे और गर्म हवा पीछे से बाहर निकाले।", "ફેન દિશા: ફેન બહારથી ઠંડી હવા ખેંચી ગરમ હવા પાછળથી બહાર ફેંકે તેમ રાખો."),
                    LocalizedText("Screw Security: Tighten all 4 screws diagonally in criss-cross order to prevent chassis vibration.", "स्क्रू सुरक्षा: कंपन रोकने के लिए सभी 4 स्क्रू को तिरछे क्रम में कसें।", "સ્ક્રૂ ટાઈટિંગ: વાઇબ્રેશન રોકવા 4 સ્ક્રૂ ક્રોસ ઓર્ડરમાં ટાઇટ કરો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t2_asm_smps_mount.jpg",
                imageCaption = LocalizedText(
                    en = "Phase 2: Mounting SMPS Power Supply into Empty ATX Chassis Using 4 Hex Screws",
                    hi = "चरण 2: खाली ATX कैबिनेट में 4 हेक्स स्क्रू से SMPS पावर सप्लाई स्थापित करना",
                    gu = "તબક્કો 2: ખાલી ATX કેબિનેટમાં 4 હેક્સ સ્ક્રૂ વડે SMPS પાવર સપ્લાય ફિટ કરવું"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "Phase 3: Out-of-Case Motherboard Assembly (CPU, Heatsink & RAM)",
                    hi = "चरण 3: कैबिनेट से बाहर मदरबोर्ड असेंबली (सीपीयू, हीटसिंक एवं रैम)",
                    gu = "તબક્કો 3: કેબિનેટ બહાર મધરબોર્ડ એસેમ્બલી (CPU, હીટસિંક અને RAM)"
                ),
                content = LocalizedText(
                    en = "Always install the CPU, Heatsink, and RAM modules onto the motherboard OUTSIDE the cabinet on top of the non-conductive motherboard packaging box. This gives unrestricted visibility and eliminates the risk of bending pins in cramped cabinet spaces.",
                    hi = "सीपीयू, हीटसिंक और रैम को हमेशा कैबिनेट के बाहर मदरबोर्ड के कार्डबोर्ड बॉक्स पर रखकर स्थापित करें। इससे खुला स्थान मिलता है और तंग कैबिनेट में पिन मुड़ने का जोखिम समाप्त हो जाता है।",
                    gu = "CPU, હીટસિંક અને RAM ને હંમેશા કેબિનેટની બહાર મધરબોર્ડના બોક્સ પર મૂકીને જ ઇન્સ્ટોલ કરો. જેથી પૂરતી જગ્યા મળે છે અને પિન વળી જવાનું જોખમ રહેતું નથી."
                ),
                bulletPoints = listOf(
                    LocalizedText("Step A - CPU Installation: Lift socket retention arm. Align golden triangle mark on CPU corner with socket triangle mark. Lower gently into socket with Zero Insertion Force (ZIF). Never force it! Lower metal load plate and lock retention arm.", "चरण A - सीपीयू लगाना: सॉकेट लीवर उठाएं। सीपीयू के कोने के सोने के त्रिकोण को सॉकेट त्रिकोण से मिलाएं। बिना किसी दबाव (ZIF) के धीरे से बैठाएं। लीवर को वापस दबाकर लॉक करें।", "સ્ટેપ A - CPU ઇન્સ્ટોલેશન: સોકેટ લિવર ઊંચો કરો. CPU પરનો ગોલ્ડન ત્રિકોણ સોકેટના ત્રિકોણ સાથે મેચ કરો. બળ વાપર્યા વગર (ZIF) હળવેથી મૂકો. લિવર દબાવી લોક કરો."),
                    LocalizedText("Step B - Thermal Paste: Dispense a pea-sized dot (~4mm) of thermal paste directly onto the center of the CPU integrated heat spreader (IHS).", "चरण B - थर्मल पेस्ट: सीपीयू मेटल लिड के केंद्र में मटर के दाने जितना (~4mm) थर्मल पेस्ट लगाएं।", "સ્ટેપ B - થર્મલ પેસ્ટ: CPU ના કેન્દ્રમાં વટાણાના દાણા જેટલી (4mm) થર્મલ પેસ્ટ મૂકો."),
                    LocalizedText("Step C - Heatsink Fan Mounting: Place heatsink squarely on the processor. Press locking push-pins diagonally in a cross pattern until they click. Plug 4-pin fan cable into the motherboard CPU_FAN header.", "चरण C - हीटसिंक लगाना: हीटसिंक को सीधा सीपीयू पर रखें। लॉकिंग पिन को तिरछे क्रम में क्लिक होने तक दबाएं। 4-पिन केबल को CPU_FAN हेडर में जोड़ें।", "સ્ટેપ C - હીટસિંક ફિટિંગ: હીટસિંકને CPU પર મૂકી સામસામે પિન દબાવી ક્લિક કરો. 4-પિન કેબલ CPU_FAN હેડરમાં ભરાવો."),
                    LocalizedText("Step D - RAM Installation: Open side latches of DIMM slot. Align notch on RAM stick with slot keyway. Press firmly downwards on both ends simultaneously until clips snap shut with an audible click.", "चरण D - रैम लगाना: डिम स्लॉट की क्लिप्स खोलें। रैम के खांचे को स्लॉट से मिलाएं। दोनों सिरों पर एक साथ तब तक दबाएं जब तक क्लिप्स आवाज के साथ बंद न हो जाएं।", "સ્ટેપ D - RAM ઇન્સ્ટોલેશન: સ્લોટ ક્લિપ્સ ખોલો. RAM નો ખાંચો સ્લોટ સાથે મેચ કરો. બંને બાજુથી સરખો ભાર આપી ક્લિક અવાજ આવે ત્યાં સુધી દબાવો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t2_asm_cpu_ram.jpg",
                imageCaption = LocalizedText(
                    en = "Phase 3: Out-of-Case CPU Zero-Insertion-Force Mounting & RAM Installation with ESD Strap",
                    hi = "चरण 3: ईएसडी स्ट्रैप के साथ कैबिनेट के बाहर सीपीयू और रैम की स्थापना",
                    gu = "તબક્કો 3: ESD સ્ટ્રેપ સાથે કેબિનેટ બહાર CPU અને RAM ઇન્સ્ટોલેશન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "Phase 4: Installing Motherboard into the Cabinet",
                    hi = "चरण 4: कैबिनेट में मदरबोर्ड स्थापित करना",
                    gu = "તબક્કો 4: કેબિનેટમાં મધરબોર્ડ ફીટ કરવું"
                ),
                content = LocalizedText(
                    en = "Snap the rectangular metallic I/O shield firmly into the rear opening of the cabinet from the inside until all four corners click into place. Screw golden brass standoffs into the cabinet chassis matching only the exact mounting screw holes of your motherboard form factor (ATX/Micro-ATX). NEVER install a standoff where there is no screw hole, as it will cause a catastrophic short-circuit! Gently slide the motherboard diagonally into the cabinet, seating its rear ports flush into the I/O shield spring fingers. Secure the motherboard using round-head screws, snug without overtightening.",
                    hi = "धातु की I/O शील्ड प्लेट को कैबिनेट के अंदर से पीछे के कटआउट में चारों कोनों से क्लिक होने तक दबाएं। मदरबोर्ड के छेदों के अनुसार ब्रास स्टैंडऑफ्स कसें। जहाँ छेद न हो वहाँ कभी स्टैंडऑफ न लगाएं, अन्यथा शॉर्ट सर्किट हो सकता है। मदरबोर्ड को तिरछा अंदर ले जाकर बैक पोर्ट्स को शील्ड में बैठाएं और स्क्रू से कसें।",
                    gu = "I/O શીલ્ડ પ્લેટને અંદરથી પાછળના કટઆઉટમાં ક્લિક થાય ત્યાં સુધી ફિટ કરો. મધરબોર્ડના કાણાં પ્રમાણે જ બ્રાસ સ્ટેન્ડઓફ્સ કસો. જ્યાં કાણું ન હોય ત્યાં સ્ટેન્ડઓફ લગાવવો નહીં, નહીં તો શોર્ટ સર્કિટ થશે! મધરબોર્ડને પોર્ટ્સ તરફ સ્લાઇડ કરી સ્ક્રૂ વડે ફીટ કરો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Brass Standoffs: Elevates the delicate soldered circuits of the motherboard 6mm away from the conductive metal chassis.", "ब्रास स्टैंडऑफ्स: मदरबोर्ड की सोल्डरिंग को मेटल कैबिनेट से 6 मिमी दूर रखकर शॉर्ट-सर्किट रोकता है।", "બ્રાસ સ્ટેન્ડઓફ્સ: મધરબોર્ડના સોલ્ડરિંગને મેટલ બોક્સથી 6mm દૂર રાખી શોર્ટ સર્કિટથી બચાવે છે."),
                    LocalizedText("I/O Shield Grounding: Metal grounding tabs must touch port metal collars without blocking connector openings.", "I/O शील्ड ग्राउंडिंग: मेटल क्लिप्स पोर्ट्स के बाहरी मेटल को छुएं परंतु पोर्ट में प्रवेश न करें।", "I/O શીલ્ડ ગ્રાઉન્ડિંગ: પ્લેટની ક્લિપ્સ પોર્ટ્સને ગ્રાઉન્ડ કરે છે.")
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "Phase 5: Installing Storage Drives (SATA SSD & HDD)",
                    hi = "चरण 5: स्टोरेज ड्राइव (एसएसडी एवं एचडीडी) स्थापित करना",
                    gu = "તબક્કો 5: સ્ટોરેજ ડ્રાઇવ્સ (SATA SSD અને HDD) ઇન્સ્ટોલ કરવી"
                ),
                content = LocalizedText(
                    en = "Slide the 2.5-inch SSD into the dedicated drive bracket or the 3.5-inch HDD into the lower drive cage. Fasten both sides with drive mounting screws. Connect an L-shaped SATA data cable from the drive's 7-pin data port to SATA port 0 (SATA_0) on the motherboard. Connect a 15-pin flat black SATA power cable from the SMPS to the drive's power port.",
                    hi = "2.5-इंच एसएसडी या 3.5-इंच एचडीडी को ड्राइव बे में लगाएं और स्क्रू से कसें। 7-पिन साटा डेटा केबल को ड्राइव से मदरबोर्ड के SATA_0 पोर्ट में जोड़ें। एसएमपीएस से आने वाले 15-पिन साटा पावर केबल को ड्राइव में लगाएं।",
                    gu = "2.5-ઇંચ SSD કે 3.5-ઇંચ HDD ને ડ્રાઇવ બેમાં મૂકી સ્ક્રૂ લગાવો. 7-પિન SATA ડેટા કેબલને ડ્રાઇવથી મધરબોર્ડના SATA_0 પોર્ટ સાથે જોડો. SMPS ના 15-પિન પાવર કેબલને ડ્રાઇવ સાથે જોડો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Port Priority: Connect boot OS drive to primary port SATA_0 or SATA_1 for optimal detection.", "बूट पोर्ट: तेज बूटिंग के लिए मुख्य ओएस ड्राइव को SATA_0 पोर्ट में जोड़ें।", "બૂટ પોર્ટ: ઝડપી બૂટ માટે મુખ્ય ડ્રાઇવને SATA_0 પોર્ટમાં જોડો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t2_asm_sata_drives.jpg",
                imageCaption = LocalizedText(
                    en = "Phase 5: Mounted Motherboard with 2.5\" SATA SSD, 3.5\" HDD & Connected SATA Cables",
                    hi = "चरण 5: कैबिनेट में स्थापित मदरबोर्ड, 2.5\" एसएसडी, 3.5\" एचडीडी एवं साटा केबल कनेक्शन",
                    gu = "તબક્કો 5: ફિટ કરેલ મધરબોર્ડ સાથે 2.5\" SATA SSD, 3.5\" HDD અને SATA કેબલ કનેક્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "Phase 6: Wiring Front Panel Headers (F_PANEL)",
                    hi = "चरण 6: फ्रंट पैनल हेडर्स (F_PANEL) की वायरिंग करना",
                    gu = "તબક્કો 6: ફ્રન્ટ પેનલ હેડર્સ (F_PANEL) નું વાયરિંગ કરવું"
                ),
                content = LocalizedText(
                    en = "The front panel wires from the cabinet connect to the F_PANEL pin block at the lower right corner of the motherboard. This header includes: Power Switch (POWER SW / PWR_BTN - momentary switch, no polarity), Reset Switch (RESET SW - momentary switch, no polarity), Hard Drive Activity LED (H.D.D. LED - positive wire colored, negative white/black), and Power LED (POWER LED+ and POWER LED-). Also connect the boxed blue 19-pin Front USB 3.0 header, the 9-pin Front USB 2.0 header, and the 9-pin Front HD Audio header (with key pin 8 blocked).",
                    hi = "कैबिनेट के फ्रंट पैनल के तार मदरबोर्ड के निचले दाएं कोने में स्थित F_PANEL पिन ब्लॉक से जुड़ते हैं। इसमें पावर स्विच (POWER SW - कोई पोलारिटी नहीं), रीसेट स्विच (RESET SW), हार्ड ड्राइव एलईडी (HDD LED - रंगीन तार पॉजिटिव, सफेद तार नेगेटिव) और पावर एलईडी शामिल हैं। इसके अतिरिक्त फ्रंट यूएसबी 3.0 (19-पिन), यूएसबी 2.0 (9-पिन) और फ्रंट एचडी ऑडियो हेडर को भी जोड़ें।",
                    gu = "કેબિનેટના ફ્રન્ટ પેનલના વાયરો મધરબોર્ડના F_PANEL પિન બ્લોક સાથે જોડાય છે. તેમાં પાવર સ્વીચ (POWER SW), રિસેટ સ્વીચ (RESET SW), હાર્ડ ડ્રાઇવ એલઇડી (HDD LED - રંગીન પોઝિટિવ, સફેદ નેગેટિવ) અને પાવર એલઇડી શામેલ છે. સાથે 19-પિન ફ્રન્ટ USB 3.0 અને 9-પિન HD Audio કેબલ યોગ્ય હેડરમાં જોડો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Polarity Rule: Switches (Power/Reset) have no polarity; LEDs (Power LED, HDD LED) must observe (+) and (-) orientation.", "ध्रुवता नियम: स्विच में पोलारिटी नहीं होती; एलईडी में (+) और (-) का ध्यान रखना अनिवार्य है।", "પોલારિટી નિયમ: સ્વીચોમાં પ્લસ-માઇનસ હોતું નથી; LED માં (+) અને (-) ની દિશા સાચી રાખવી."),
                    LocalizedText("Keyed Headers: USB and HD Audio connectors feature missing pin keys to prevent backward connection.", "कीड हेडर्स: ऑडियो और यूएसबी कनेक्टर्स में एक पिन ब्लॉक होती है जिससे वे उल्टे नहीं लग सकते।", "કીડ કનેક્ટર્સ: ઓડિયો અને USB કેબલમાં એક પિન બ્લોક હોય છે જેથી ઊંધા ન ભરાય.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t2_front_panel_pinout.jpg",
                imageCaption = LocalizedText(
                    en = "Phase 6: Standard 9-Pin Motherboard Front Panel Header (F_PANEL) Pinout & Polarity",
                    hi = "चरण 6: मानक 9-पिन मदरबोर्ड फ्रंट पैनल हेडर (F_PANEL) पिनआउट एवं ध्रुवता",
                    gu = "તબક્કો 6: સ્ટાન્ડર્ડ 9-પિન મધરબોર્ડ ફ્રન્ટ પેનલ હેडर (F_PANEL) પિનઆઉટ અને પોલારિટી"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "Phase 7: Connecting SMPS Internal Power Cables",
                    hi = "चरण 7: एसएमपीएस आंतरिक पावर केबल जोड़ना",
                    gu = "તબક્કો 7: SMPS ના આંતરિક પાવર કેબલ્સ જોડવા"
                ),
                content = LocalizedText(
                    en = "Connect the thick 24-pin main ATX power connector to the right edge of the motherboard until its side latch snaps securely. Connect the 4-pin or 8-pin 12V EPS power plug to the upper-left CPU power socket near the VRM heatsink. Neatly route all excess cables behind the motherboard tray and secure them with zip ties to ensure unobstructed internal airflow.",
                    hi = "मदरबोर्ड के किनारे पर स्थित 24-पिन मुख्य एटीएक्स पावर कनेक्टर को लॉकिंग लैच क्लिक होने तक लगाएं। वीआरएम के पास स्थित 4/8-पिन 12V सीपीयू सॉकेट में पावर प्लग लगाएं। अतिरिक्त तारों को केबल टाई से व्यवस्थित करें ताकि हवा का प्रवाह बाधित न हो।",
                    gu = "મધરબોર્ડની બાજુમાં 24-પિન મુખ્ય ATX પાવર કનેક્ટર લૅચ ક્લિક થાય ત્યાં સુધી ભરાવો. પ્રોસેસર નજીક 4/8-પિન 12V EPS પ્લગ જોડો. વધારાના વાયરો કેબલ ટાઇ વડે પાછળ વ્યવસ્થિત બાંધો જેથી એરફ્લો સારો રહે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Latch Engagement: Always ensure plastic locking latches are fully engaged to prevent loose contacts.", "लैच सुरक्षा: स्पार्किंग और ढीले कनेक्शन से बचने के लिए लॉकिंग क्लिप्स पूरी तरह बंद रखें।", "લૅચ લોકિંગ: ઢીલા જોડાણથી થતા સ્પાર્ક રોકવા તમામ લોકિંગ ક્લિપ્સ સરખી દબાવો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/ch2_t2_smps_power_cables.jpg",
                imageCaption = LocalizedText(
                    en = "Phase 7: SMPS Internal Power Connectors (24-Pin ATX, 8-Pin CPU EPS & 15-Pin SATA)",
                    hi = "चरण 7: एसएमपीएस आंतरिक पावर कनेक्टर्स (24-पिन ATX, 8-पिन CPU EPS एवं 15-पिन SATA)",
                    gu = "તબક્કો 7: SMPS આંતરિક પાવર કનેક્ટર્સ (24-પિન ATX, 8-પિન CPU EPS અને 15-પિન SATA)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "Phase 8: Connecting External Peripherals & Complete Desktop Setup",
                    hi = "चरण 8: बाहरी बाह्य उपकरणों को जोड़ना एवं संपूर्ण डेस्कटॉप सेटअप",
                    gu = "તબક્કો 8: બાહ્ય પેરિફેરલ્સ જોડવા અને સંપૂર્ણ ડેસ્કટોપ સેટઅપ"
                ),
                content = LocalizedText(
                    en = "Reattach cabinet side panels with thumbscrews. Place the complete PC on the desk. Connect the Monitor video cable (HDMI or VGA) to the motherboard rear video port (or discrete graphics card port if installed). Connect the USB Keyboard and Optical Mouse to rear USB ports. Connect the monitor and SMPS power cords to a verified 230V AC earthed UPS output socket.",
                    hi = "कैबिनेट के दोनों साइड पैनल वापस लगाएं और थम्बस्क्रू कसें। मॉनिटर की वीडियो केबल (HDMI/VGA) को मदरबोर्ड के रियर पोर्ट में जोड़ें। कीबोर्ड और माउस को यूएसबी पोर्ट में लगाएं। मॉनिटर और एसएमपीएस के पावर केबल को अर्थिंग वाले यूपीएस सॉकेट में जोड़ें।",
                    gu = "કેબિનેટના બંને સાઇડ પેનલ સ્ક્રૂથી ફિટ કરો. મોનિટરનો HDMI/VGA કેબલ મધરબોર્ડના પોર્ટમાં જોડો. કીબોર્ડ અને માઉસ પાછળના USB પોર્ટ્સમાં લગાવો. મોનિટર અને SMPS ના પાવર કેબલ અર્થિંગ વાળા UPS સોકેટમાં જોડો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Dedicated GPU Rule: If a dedicated graphics card is installed, the monitor HDMI/DP cable MUST be plugged into the graphics card, NOT the motherboard!", "ग्राफिक्स कार्ड नियम: यदि अलग ग्राफिक्स कार्ड लगा है, तो मॉनिटर केबल ग्राफिक्स कार्ड में ही जोड़ें, मदरबोर्ड में नहीं!", "ગ્રાફિક્સ કાર્ડ નિયમ: જો ડેડિકેટેડ ગ્રાફિક્સ કાર્ડ હોય, તો મોનિટર કેબલ ગ્રાફિક્સ કાર્ડમાં જ જોડવો, મધરબોર્ડમાં નહીં!"),
                    LocalizedText("Complete Desktop Overview: The system now stands fully assembled and ready for testing.", "संपूर्ण पीसी अवलोकन: सिस्टम पूरी तरह असेंबल हो चुका है और परीक्षण के लिए तैयार है।", "સંપૂર્ણ ડેસ્કટોપ ઓવરવ્યૂ: સિસ્ટમ સંપૂર્ણપણે એસેમ્બલ થઈ ટેસ્ટિંગ માટે તૈયાર છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch2/complete_pc.png",
                imageCaption = LocalizedText(
                    en = "Complete Desktop Computer Setup with All Internal and External Peripherals Assembled",
                    hi = "संपूर्ण डेस्कटॉप कंप्यूटर सेटअप (सभी आंतरिक एवं बाहरी उपकरण असेंबल)",
                    gu = "સંપૂર્ણ ડેસ્કટોપ કોમ્પ્યુટર સેટઅપ (તમામ આંતરિક અને બાહ્ય પેરિફેરલ્સ એસેમ્બલ)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText(
                    en = "Phase 9: First Boot Verification (POST & BIOS/UEFI Setup)",
                    hi = "चरण 9: प्रथम बूट सत्यापन (पोस्ट एवं बायोस/यूईएफआई सेटअप)",
                    gu = "તબક્કો 9: ફર્સ્ટ બૂટ વેરિફિકેશન (POST અને BIOS/UEFI સેટઅપ)"
                ),
                content = LocalizedText(
                    en = "Switch on the UPS, turn on the SMPS rocker switch (set to 'I'), and press the Cabinet front Power button. Observe: (1) SMPS and CPU fans spin immediately, (2) Motherboard status LEDs cycle, (3) A single short beep sounds from the internal motherboard buzzer indicating Power-On Self-Test (POST) success. Tap the 'Delete' or 'F2' key repeatedly to enter the BIOS/UEFI Setup utility. Verify that the correct CPU model, clock speed, installed RAM capacity, CPU temperature (<45°C), and detected SATA SSD/HDD appear in the BIOS system overview screen.",
                    hi = "यूपीएस चालू करें, एसएमपीएस का पावर स्विच दबाएं और कैबिनेट का फ्रंट पावर बटन दबाएं। ध्यान दें: (1) पंखे तुरंत घूमने लगेंगे, (2) इंटरनल बजर से एक छोटी बीप आवाज आएगी जो POST की सफलता दर्शाती है। बायोस (BIOS/UEFI) में जाने के लिए 'Delete' या 'F2' की दबाएं। स्क्रीन पर सीपीयू मॉडल, रैम क्षमता, तापमान (<45°C) और डिटेक्ट हुई हार्ड डिस्क/एसएसडी की पुष्टि करें।",
                    gu = "UPS ચાલુ કરો, SMPS સ્વીચ ઓન કરી ફ્રન્ટ પાવર બટન દબાવો. નિરીક્ષણ કરો: (1) ફેન ફરવા લાગશે, (2) એક શોર્ટ બીપ વાગશે જે Power-On Self-Test (POST) ની સફળતા દર્શાવે છે. BIOS માં જવા 'Delete' કે 'F2' કી દબાવો. સ્ક્રીન પર CPU મોડેલ, RAM ક્ષમતા, તાપમાન અને સ્ટોરેજ ડિટેક્શન ચકાસો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Single Short Beep: Indicates successful POST (hardware passed diagnostic checks).", "सिंगल शॉर्ट बीप: सफल पोस्ट का संकेत (सभी हार्डवेयर सामान्य हैं)।", "એક શોર્ટ બીપ: સફળ POST નું ચિહ્ન (હાર્ડવેર ચેક પાસ)."),
                    LocalizedText("BIOS Health Monitor: Confirm CPU temperature is steady below 45°C, confirming proper thermal paste application.", "बायोस हेल्थ मॉनिटर: सीपीयू तापमान 45°C से कम होना चाहिए, जो सही थर्मल पेस्ट दर्शाता है।", "BIOS હેલ્થ મોનિટર: CPU તાપમાન 45°C થી ઓછું રહેવું જોઈએ.")
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(
                stepNumber = 1,
                actionTitle = LocalizedText("Prepare Workspace & Grounding", "वर्कस्पेस एवं ग्राउंडिंग तैयार करें", "વર્કસ્પેસ અને ગ્રાઉન્ડિંગ તૈયાર કરો"),
                description = LocalizedText(
                    en = "Put on anti-static ESD wrist strap. Clear workbench. Keep all components in their protective anti-static bags until ready for installation.",
                    hi = "एंटी-स्टैटिक ईएसडी रिस्ट स्ट्रैप पहनें। वर्कबेंच साफ करें। स्थापना के समय तक सभी घटकों को एंटी-स्टैटिक बैग में रखें।",
                    gu = "એન્ટી-સ્ટેટિક કાંડાનો પટ્ટો પહેરો. ટેબલ સાફ કરો. ફિટિંગ સુધી તમામ પાર્ટ્સ એન્ટી-સ્ટેટિક બેગમાં રાખો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 2,
                actionTitle = LocalizedText("Mount SMPS into Cabinet", "कैबिनेट में एसएमपीएस लगाएं", "કેબિનેટમાં SMPS ફિટ કરો"),
                description = LocalizedText(
                    en = "Slide SMPS into chassis power bracket with fan oriented toward dust filter grille. Secure with four #6-32 hexagonal screws.",
                    hi = "एसएमपीएस को कैबिनेट के पावर ब्रैकेट में रखें और 4 हेक्सागोनल स्क्रू से मजबूती से कसें।",
                    gu = "SMPS ને કેબિનેટમાં મૂકી પાછળથી 4 હેક્સ સ્ક્રૂ વડે કસો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 3,
                actionTitle = LocalizedText("Install CPU into Motherboard Socket", "मदरबोर्ड सॉकेट में सीपीयू लगाएं", "મધરબોર્ડ સોકેટમાં CPU બેસાડો"),
                description = LocalizedText(
                    en = "Place motherboard on its box. Unlatch socket lever. Align CPU golden triangle (pin 1) with socket triangle. Place CPU gently with zero force. Lock lever.",
                    hi = "मदरबोर्ड को उसके बॉक्स पर रखें। सॉकेट लीवर खोलें। पिन 1 त्रिकोण मिलाकर सीपीयू को धीरे से रखें और लीवर लॉक करें।",
                    gu = "મધરબોર્ડ બોક્સ પર મૂકો. સોકેટ લિવર ખોલો. પિન 1 ત્રિકોણ મેળવી હળવેથી મૂકો અને લિવર લોક કરો."
                ),
                tipOrNote = LocalizedText("Zero Insertion Force: Never push or force the CPU down. It drops in effortlessly when aligned.", "सुझाव: सीपीयू को कभी दबाएं नहीं। सही दिशा होने पर यह अपने आप बैठ जाता है।", "નોંધ: CPU પર ક્યારેય ભાર ન આપવો. સાચી દિશામાં તે આપમેળે બેસી જાય છે.")
            ),
            PracticalProcedureStep(
                stepNumber = 4,
                actionTitle = LocalizedText("Apply Thermal Paste & Mount Heatsink", "थर्मल पेस्ट लगाएं एवं हीटसिंक लगाएं", "થર્મલ પેસ્ટ લગાવી હીટસિંક ફિટ કરો"),
                description = LocalizedText(
                    en = "Place a pea-sized dot of thermal compound on the CPU lid. Lock heatsink fan push-pins diagonally. Plug 4-pin fan wire into CPU_FAN header.",
                    hi = "सीपीयू पर मटर के दाने जितना थर्मल पेस्ट लगाएं। हीटसिंक को तिरछे क्रम में लॉक करें और 4-पिन तार CPU_FAN में लगाएं।",
                    gu = "CPU પર વટાણાના દાણા જેટલી થર્મલ પેસ્ટ લગાવો. હીટસિંકને ક્રોસ ઓર્ડરમાં લોક કરી 4-પિન કેબલ CPU_FAN માં ભરાવો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 5,
                actionTitle = LocalizedText("Install RAM into DIMM Slots", "डिम स्लॉट में रैम लगाएं", "DIMM સ્લોટ્સમાં RAM ફિટ કરો"),
                description = LocalizedText(
                    en = "Open DIMM latches. Align RAM notch with slot tab. Press both ends downwards simultaneously until latches click shut.",
                    hi = "रैम स्लॉट की क्लिप्स खोलें। खांचे का मिलान कर दोनों तरफ से तब तक दबाएं जब तक क्लिप्स क्लिक न हो जाएं।",
                    gu = "રેમ સ્લોટની ક્લિપ્સ ખોલો. ખાંચો મેળવી બંને બાજુ સરખો ભાર આપી ક્લિક અવાજ આવે ત્યાં સુધી દબાવો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 6,
                actionTitle = LocalizedText("Install Motherboard into Cabinet", "कैबिनेट में मदरबोर्ड स्थापित करें", "કેબિનેટમાં મધરબોર્ડ સ્થાપિત કરો"),
                description = LocalizedText(
                    en = "Snap I/O shield plate into rear cutout. Screw brass standoffs into chassis. Slide motherboard ports into shield and secure with screws.",
                    hi = "पीछे I/O शील्ड लगाएं। ब्रास स्टैंडऑफ्स कसें। मदरबोर्ड को बैठाकर स्क्रू से सुरक्षित करें।",
                    gu = "I/O શીલ્ડ ફિટ કરો. બ્રાસ સ્ટેન્ડઓફ્સ કસો. મધરબોર્ડને પોર્ટ્સ તરફ સ્લાઇડ કરી સ્ક્રૂથી ફિટ કરો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 7,
                actionTitle = LocalizedText("Mount Storage Drives (SSD / HDD)", "स्टोरेज ड्राइव लगाएं", "સ્ટોરેજ ડ્રાઇવ્સ ફિટ કરો"),
                description = LocalizedText(
                    en = "Fasten SSD/HDD in drive bay with screws. Connect 7-pin SATA data cable from drive to SATA_0 on motherboard. Plug 15-pin SATA power cable from SMPS.",
                    hi = "ड्राइव बे में एसएसडी/एचडीडी कसें। 7-पिन साटा डेटा केबल को SATA_0 में और 15-पिन साटा पावर केबल जोड़ें।",
                    gu = "ડ્રાઇવ બેમાં SSD/HDD કસો. 7-પિન SATA ડેટા કેબલને SATA_0 માં અને 15-પિન પાવર કેબલ જોડો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 8,
                actionTitle = LocalizedText("Wire Front Panel Headers (F_PANEL)", "फ्रंट पैनल हेडर्स वायरिंग करें", "ફ્રન્ટ પેનલ હેડર્સ વાયરિંગ કરો"),
                description = LocalizedText(
                    en = "Connect Power SW, Reset SW, HDD LED, and Power LED to F_PANEL pins according to motherboard pin diagram. Connect Front USB and HD Audio headers.",
                    hi = "मदरबोर्ड डायग्राम देखकर Power SW, Reset SW, HDD LED और Power LED जोड़ें। फ्रंट यूएसबी और ऑडियो केबल भी लगाएं।",
                    gu = "મધરબોર્ડ ડાયાગ્રામ જોઈને Power SW, Reset SW, HDD LED અને Power LED પિન જોડો. સાથે USB અને ઓડિયો હેડર્સ જોડો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 9,
                actionTitle = LocalizedText("Connect SMPS Main Power Cables", "एसएमपीएस मेन पावर केबल जोड़ें", "SMPS ના મેઇન પાવર કેબલ જોડો"),
                description = LocalizedText(
                    en = "Plug 24-pin ATX main power cable into motherboard. Plug 4/8-pin 12V CPU power connector. Secure neat cable routing with zip ties.",
                    hi = "24-पिन मुख्य एटीएक्स पावर केबल और 4/8-पिन सीपीयू पावर केबल जोड़ें। केबल टाई से तारों को व्यवस्थित करें।",
                    gu = "24-પિન મુખ્ય ATX પાવર કેબલ અને 4/8-પિન CPU પાવર કનેક્ટર જોડો. કેબલ ટાઇથી વાયરો વ્યવસ્થિત કરો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 10,
                actionTitle = LocalizedText("Connect External Peripherals & First Boot", "बाहरी उपकरण जोड़ें एवं प्रथम बूट करें", "બાહ્ય સાધનો જોડી પ્રથમ બૂટ કરો"),
                description = LocalizedText(
                    en = "Close cabinet panels. Connect Monitor (HDMI), Keyboard, Mouse, and AC power cord to UPS. Press Power button, confirm fan spin, listen for single POST beep, and press Del/F2 to enter BIOS setup.",
                    hi = "कैबिनेट बंद करें। मॉनिटर (HDMI), कीबोर्ड, माउस और पावर केबल जोड़ें। पावर बटन दबाएं, पंखा घूमना देखें, सिंगल बीप सुनें और BIOS में हार्डवेयर जांचें।",
                    gu = "કેબિનેટ બંધ કરો. મોનિટર (HDMI), કીબોર્ડ, માઉસ અને પાવર કેબલ જોડો. પાવર બટન દબાવો, ફેન રોટેશન જુઓ, સિંગલ બીપ સાંભળી BIOS માં હાર્ડવેર ચકાસો."
                )
            )
        ),
        imageAssetPath = "file:///android_asset/practical/ch2/ch2_t2_post_bios_first_boot.jpg",
        imageCaption = LocalizedText(
            en = "Phase 9: First Boot Verification — POST Single Beep & UEFI/BIOS Hardware Status Screen",
            hi = "चरण 9: प्रथम बूट सत्यापन — POST सिंगल बीप एवं UEFI/BIOS हार्डवेयर स्टेटस स्क्रीन",
            gu = "તબક્કો 9: પ્રથમ બૂટ વેરિફિકેશન — POST સિંગલ બીપ અને UEFI/BIOS હાર્ડવેર સ્ટેટસ સ્ક્રીન"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText(
                en = "Desktop Assembly Verification & POST Checklist Record",
                hi = "डेस्कटॉप असेंबली सत्यापन एवं पोस्ट चेकलिस्ट रिकॉर्ड",
                gu = "ડેસ્કટોપ એસેમ્બલી વેરિફિકેશન અને POST ચેકલિસ્ટ રેકોર્ડ"
            ),
            headers = listOf(
                LocalizedText("Stage", "चरण", "તબક્કો"),
                LocalizedText("Component Installed", "स्थापित घटक", "ઇન્સ્ટોલ કરેલ પાર્ટ"),
                LocalizedText("Key Inspection Point", "मुख्य निरीक्षण बिंदु", "મુખ્ય તપાસ મુદ્દો"),
                LocalizedText("Status / Criteria", "स्थिति / मानदंड", "સ્થિતિ / માપદંડ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("1", "1", "1"),
                    LocalizedText("Cabinet & SMPS", "कैबिनेट एवं एसएमपीएस", "કેબિનેટ અને SMPS"),
                    LocalizedText("4 x #6-32 screws tight, fan facing ventilation grille", "4 हेक्स स्क्रू कसे, पंखा ग्रिल की ओर", "4 હેક્સ સ્ક્રૂ ટાઇટ, ફેન વેન્ટ તરફ"),
                    LocalizedText("Secure & Grounded", "सुरक्षित एवं ग्राउंडेड", "સુરક્ષિત અને ગ્રાઉન્ડેડ")
                ),
                listOf(
                    LocalizedText("2", "2", "2"),
                    LocalizedText("CPU / Processor", "सीपीयू प्रोसेसर", "CPU પ્રોસેસર"),
                    LocalizedText("Pin 1 triangle aligned, zero force, lever locked", "पिन 1 त्रिकोण मिलाया, बिना बल, लीवर लॉक", "પિન 1 ટ્રાયેંગલ મેચ, લિવર લોક"),
                    LocalizedText("Correctly Seated (ZIF)", "सफलतापूर्वक स्थापित", "સફળતાપૂર્વક બેસાડ્યું")
                ),
                listOf(
                    LocalizedText("3", "3", "3"),
                    LocalizedText("Heatsink & Fan", "हीटसिंक एवं पंखा", "હીટસિંક અને ફેન"),
                    LocalizedText("Thermal paste applied, 4 pins locked, CPU_FAN plugged", "थर्मल पेस्ट लगी, 4 पिन लॉक, CPU_FAN जुड़ा", "થર્મલ પેસ્ટ લાગી, 4 પિન લોક, કનેક્ટર ભરાવ્યું"),
                    LocalizedText("Firm Contact (<45°C)", "मजबूत संपर्क (<45°C)", "યોગ્ય સંપર્ક (<45°C)")
                ),
                listOf(
                    LocalizedText("4", "4", "4"),
                    LocalizedText("RAM Module", "रैम मॉड्यूल", "RAM મોડ્યુલ"),
                    LocalizedText("Key notch aligned, side clips snapped into place", "खांचा मिला, दोनों क्लिप्स आवाज के साथ बंद", "ખાંચો મળ્યો, બંને ક્લિપ્સ ક્લિક થઈ"),
                    LocalizedText("Dual Channel Latched", "क्लिप्स द्वारा सुरक्षित", "યોગ્ય રીતે લોક")
                ),
                listOf(
                    LocalizedText("5", "5", "5"),
                    LocalizedText("Motherboard", "मदरबोर्ड", "મધરબોર્ડ"),
                    LocalizedText("Brass standoffs match holes only, I/O shield snapped", "ब्रास स्टैंडऑफ्स छेदों से मिले, I/O शील्ड लगी", "બ્રાસ સ્ટેન્ડઓફ્સ મેચ, I/O શીલ્ડ ફિટ"),
                    LocalizedText("No Short Circuits", "शॉर्ट-सर्किट रहित सुरक्षित", "શોર્ટ સર્કિટ મુક્ત")
                ),
                listOf(
                    LocalizedText("6", "6", "6"),
                    LocalizedText("Front Panel (F_PANEL)", "फ्रंट पैनल हेडर्स", "ફ્રન્ટ પેનલ હેડર્સ"),
                    LocalizedText("Power SW, Reset SW, HDD LED (+/-), Power LED (+/-)", "पावर स्विच, रीसेट, एचडीडी एलईडी (+/-)", "Power SW, Reset SW, HDD LED (+/-)"),
                    LocalizedText("Polarity Verified", "ध्रुवता सत्यापित", "પોલારિટી સાચી")
                ),
                listOf(
                    LocalizedText("7", "7", "7"),
                    LocalizedText("First Boot & POST", "प्रथम बूट एवं पोस्ट", "પ્રથમ બૂટ અને POST"),
                    LocalizedText("All fans spin, 1 short buzzer beep, BIOS screen displays", "पंखे घूमे, 1 छोटी बीप, बायोस स्क्रीन खुली", "ફેન ફર્યા, 1 શોર્ટ બીપ, BIOS ખૂલ્યું"),
                    LocalizedText("POST Success (OK)", "पोस्ट सफल (OK)", "POST સફળ (OK)")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("SAFETY FIRST: Always disconnect mains 230V AC power cord before opening cabinet or touching internal components.", "सर्वोपरि सुरक्षा: कैबिनेट खोलने या आंतरिक घटकों को छूने से पहले 230V AC पावर केबल हमेशा अलग करें।", "સલામતી પ્રથમ: કેબિનેટ ખોલતા કે પાર્ટ્સ અડતા પહેલાં 230V AC પાવર પ્લગ હંમેશા બહાર કાઢો."),
            LocalizedText("NEVER open the SMPS metal casing; high-voltage capacitors retain lethal charges even when unplugged.", "एसएमपीएस बॉक्स को कभी न खोलें; प्लग निकालने पर भी इसके कैपेसिटर में घातक करंट रहता है।", "SMPS બોક્સ ક્યારેય ખોલવું નહીં; અનપ્લગ હોય તો પણ કેપેસિટરમાં જીવલેણ કરંટ હોય છે."),
            LocalizedText("Wear an anti-static ESD wrist strap and handle microprocessor and memory strictly by their edges.", "एंटी-स्टैटिक ईएसडी स्ट्रैप पहनें और माइक्रोप्रोसेसर तथा रैम को केवल किनारों से पकड़ें।", "ESD રિસ્ટ સ્ટ્રેપ પહેરો અને પ્રોસેસર તેમજ રેમને ફક્ત કિનારીઓથી પકડો."),
            LocalizedText("Never install a brass standoff in a cabinet position that does not align with a motherboard hole, as it will short-circuit the board.", "मदरबोर्ड के छेद से मेल न खाने वाले स्थान पर कभी ब्रास स्टैंडऑफ न लगाएं, अन्यथा बोर्ड शॉर्ट-सर्किट हो जाएगा।", "મધરબોર્ડના કાણાં વગરની જગ્યાએ ક્યારેય બ્રાસ સ્ટેન્ડઓફ ન લગાવવો, જેથી શોર્ટ સર્કિટ ન થાય."),
            LocalizedText("Do not overtighten motherboard screws; excessive torque can crack microscopic PCB traces.", "मदरबोर्ड के स्क्रू को जरूरत से ज्यादा न कसें; अत्यधिक दबाव से पीसीबी परिपथ टूट सकते हैं।", "મધરબોર્ડના સ્ક્રૂ વધુ પડતા ટાઇટ ન કરવા જેથી PCB ક્રેક ન થાય.")
        ),
        result = LocalizedText(
            en = "Successfully assembled all hardware components of the desktop computer (SMPS, CPU, Heatsink, RAM, Motherboard, SSD/HDD, Front Panel, and Peripherals) inside the cabinet. Verified seamless first boot, confirmed proper fan operation, received single POST success beep, and validated hardware specifications in BIOS/UEFI setup.",
            hi = "कैबिनेट के अंदर डेस्कटॉप कंप्यूटर के सभी हार्डवेयर घटकों (एसएमपीएस, सीपीयू, हीटसिंक, रैम, मदरबोर्ड, एसएसडी/एचडीडी, फ्रंट पैनल और बाह्य उपकरणों) को सफलतापूर्वक असेंबल किया गया। प्रथम बूट में सभी पंखों का सुचारू चलना, सफल पोस्ट की सिंगल बीप और बायोस/यूईएफआई सेटअप में हार्डवेयर विनिर्देशों की पुष्टि की गई।",
            gu = "કેબિનેટમાં ડેસ્કટોપ કોમ્પ્યુટરના તમામ પાર્ટ્સ (SMPS, CPU, હીટસિંક, RAM, મધરબોર્ડ, SSD/HDD, ફ્રન્ટ પેનલ અને પેરિફેરલ્સ) સફળતાપૂર્વક એસેમ્બલ કર્યા. ફર્સ્ટ બૂટમાં તમામ ફેન યોગ્ય રીતે ચાલ્યા, સફળ POST ની સિંગલ બીપ વાગી અને BIOS/UEFI માં તમામ હાર્ડવેર સ્પેસિફિકેશન કન્ફર્મ થયા."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(
                id = 11,
                question = LocalizedText(
                    en = "What does POST stand for and what is its primary function?",
                    hi = "POST का पूरा नाम क्या है और इसका मुख्य कार्य क्या है?",
                    gu = "POST નું પૂરું નામ શું છે અને તેનું મુખ્ય કાર્ય શું છે?"
                ),
                answer = LocalizedText(
                    en = "POST stands for Power-On Self-Test. It is a diagnostic program executed by the BIOS/UEFI firmware immediately when the PC is switched on, testing crucial hardware (CPU, RAM, GPU, storage) before handing control to the OS loader.",
                    hi = "POST का पूरा नाम Power-On Self-Test है। यह कंप्यूटर चालू होते ही बायोस/यूईएफआई फर्मवेयर द्वारा निष्पादित एक डायग्नोस्टिक प्रोग्राम है, जो ऑपरेटिंग सिस्टम लोड करने से पहले सीपीयू, रैम, ग्राफिक्स और स्टोरेज का परीक्षण करता है।",
                    gu = "POST એટલે Power-On Self-Test. તે કમ્પ્યુટર ચાલુ થતાં જ BIOS દ્વારા ચાલતો ડાયગ્નોસ્ટિક પ્રોગ્રામ છે, જે ઓપરેટિંગ સિસ્ટમ લોડ થતાં પહેલાં CPU, RAM અને સ્ટોરેજ બરાબર છે કે નહીં તે ચકાસે છે."
                ),
                category = LocalizedText("Diagnostics", "डायग्नोस्टिक्स", "ડાયગ્નોસ્ટિક્સ")
            ),
            PracticalVivaQuestion(
                id = 12,
                question = LocalizedText(
                    en = "What does a single short beep during POST indicate?",
                    hi = "पोस्ट (POST) के दौरान एक छोटी बीप का क्या अर्थ होता है?",
                    gu = "POST દરમિયાન વાગતી એક ટૂંકી બીપનો શો અર્થ થાય છે?"
                ),
                answer = LocalizedText(
                    en = "A single short beep from the internal motherboard speaker indicates that POST completed successfully and all core hardware components passed initial diagnostic verification.",
                    hi = "मदरबोर्ड के आंतरिक स्पीकर से आने वाली एक छोटी बीप यह दर्शाती है कि POST सफलतापूर्वक पूरा हो गया है और सभी मुख्य हार्डवेयर घटकों ने प्रारंभिक परीक्षण पास कर लिया है।",
                    gu = "મધરબોર્ડના સ્પીકરમાંથી આવતી એક ટૂંકી બીપ દર્શાવે છે કે POST સફળતાપૂર્વક પાસ થઈ ગયું છે અને તમામ મહત્વના હાર્ડવેર બરાબર કામ કરી રહ્યા છે."
                ),
                category = LocalizedText("Diagnostics", "डायग्नोस्टिक्स", "ડાયગ્નોસ્ટિક્સ")
            ),
            PracticalVivaQuestion(
                id = 13,
                question = LocalizedText(
                    en = "What does ZIF mean in relation to CPU installation?",
                    hi = "सीपीयू स्थापना के संदर्भ में ZIF का क्या अर्थ है?",
                    gu = "CPU ફિટિંગ સંદર્ભે ZIF નો શો અર્થ થાય છે?"
                ),
                answer = LocalizedText(
                    en = "ZIF stands for Zero Insertion Force. It describes the processor socket mechanism where the CPU drops into the socket under its own weight with zero downward pressing force when pin 1 is correctly aligned.",
                    hi = "ZIF का पूरा नाम Zero Insertion Force है। यह प्रोसेसर सॉकेट की वह विशेषता है जिसके तहत पिन 1 संरेखित होने पर सीपीयू बिना किसी बाहरी दबाव के केवल अपने वजन से आसानी से सॉकेट में बैठ जाता है।",
                    gu = "ZIF એટલે Zero Insertion Force. તેનો અર્થ એ છે કે પિન 1 સાચી દિશામાં હોય ત્યારે CPU કોઈપણ દબાણ વગર માત્ર પોતાના વજનથી જ સોકેટમાં સરળતાથી બેસી જાય છે."
                ),
                category = LocalizedText("Assembly", "असेंबली तकनीक", "એસેમ્બલી")
            ),
            PracticalVivaQuestion(
                id = 14,
                question = LocalizedText(
                    en = "Why are brass standoffs used when mounting the motherboard into the chassis?",
                    hi = "मदरबोर्ड को कैबिनेट में लगाते समय ब्रास स्टैंडऑफ्स का उपयोग क्यों किया जाता है?",
                    gu = "મધરબોર્ડને કેબિનેટમાં બેસાડતી વખતે બ્રાસ સ્ટેન્ડઓફ્સ શા માટે વપરાય છે?"
                ),
                answer = LocalizedText(
                    en = "Brass standoffs elevate the underside of the motherboard approximately 6mm above the metal chassis. Without them, the soldered electrical pins on the back of the motherboard would touch the conductive steel chassis, causing severe electrical short-circuits and permanent component destruction.",
                    hi = "ब्रास स्टैंडऑफ्स मदरबोर्ड के निचले हिस्से को धातु के कैबिनेट से लगभग 6 मिमी ऊपर रखते हैं। उनके बिना, मदरबोर्ड के पीछे सोल्डर किए गए तार स्टील की बॉडी को छूकर शॉर्ट-सर्किट पैदा कर सकते हैं जिससे हार्डवेयर नष्ट हो सकता है।",
                    gu = "બ્રાસ સ્ટેન્ડઓફ્સ મધરબોર્ડને કેબિનેટના ધાતુના તળિયાથી 6mm ઊંચું રાખે છે. જો તે ન હોય તો મધરબોર્ડના સોલ્ડરિંગ વાયરો મેટલ બોડીને અડીને શોર્ટ સર્કિટ કરી આખું બોર્ડ બાળી નાખે."
                ),
                category = LocalizedText("Assembly", "असेंबली तकनीक", "એસેમ્બલી")
            ),
            PracticalVivaQuestion(
                id = 15,
                question = LocalizedText(
                    en = "Which front panel header cables require strict adherence to positive (+) and negative (-) polarity?",
                    hi = "फ्रंट पैनल के किन केबलों में धनात्मक (+) और ऋणात्मक (-) ध्रुवता का कड़ाई से पालन करना आवश्यक है?",
                    gu = "ફ્રન્ટ પેનલના કયા કેબલમાં (+) અને (-) પોલારિટીનું ચુસ્ત પાલન કરવું જરૂરી છે?"
                ),
                answer = LocalizedText(
                    en = "The Light Emitting Diodes (Power LED and HDD Activity LED) require strict positive (+) and negative (-) polarity because diodes only conduct electricity in one direction. Switches (Power SW and Reset SW) are simple momentary contact closures and have no polarity.",
                    hi = "एलईडी (Power LED और HDD LED) में धनात्मक (+) और ऋणात्मक (-) ध्रुवता का पालन आवश्यक है क्योंकि डायोड केवल एक दिशा में करंट प्रवाहित करते हैं। स्विच (Power SW, Reset SW) में कोई पोलारिटी नहीं होती।",
                    gu = "LED વાયરો (Power LED અને HDD LED) માં (+) અને (-) પોલારિટી સાચી રાખવી પડે છે કારણ કે ડાયોડ એક જ દિશામાં કરંટ વહેવા દે છે. સ્વીચો (Power SW, Reset SW) માં કોઈ પોલારિટી હોતી નથી."
                ),
                category = LocalizedText("Wiring", "वायरिंग", "વાયરિંગ")
            ),
            PracticalVivaQuestion(
                id = 16,
                question = LocalizedText(
                    en = "What happens if too much thermal paste is applied to the CPU?",
                    hi = "यदि सीपीयू पर आवश्यकता से अधिक थर्मल पेस्ट लगा दी जाए तो क्या होगा?",
                    gu = "જો CPU પર જરૂર કરતાં વધુ થર્મલ પેસ્ટ લગાવી દેવામાં આવે તો શું થાય?"
                ),
                answer = LocalizedText(
                    en = "Excessive thermal paste squeezes out over the edges of the processor onto the motherboard socket pins when the heatsink is clamped down. This can cause short-circuits (if electrically conductive paste) or create thick insulating layers that actually worsen thermal transfer.",
                    hi = "अत्यधिक थर्मल पेस्ट हीटसिंक कसने पर किनारों से बाहर निकलकर मदरबोर्ड के सॉकेट पिन्स पर फैल जाती है, जिससे शॉर्ट-सर्किट हो सकता है या ऊष्मा रोधक परत बन जाने से सीपीयू अत्यधिक गर्म होने लगता है।",
                    gu = "વધુ પડતી થર્મલ પેસ્ટ હીટસિંક ફિટ કરતાં બહાર નીકળી સોકેટ પિન્સ પર ઢોળાઈ જાય છે, જેથી શોર્ટ સર્કિટ થઈ શકે છે અથવા જાડું પડ બની જવાથી ગરમી યોગ્ય રીતે બહાર નીકળતી નથી."
                ),
                category = LocalizedText("Cooling", "कूलिंग", "કૂલિંગ")
            ),
            PracticalVivaQuestion(
                id = 17,
                question = LocalizedText(
                    en = "Which key is commonly pressed immediately after turning on the PC to access BIOS/UEFI Setup?",
                    hi = "बायोस/यूईएफआई (BIOS/UEFI) सेटअप में प्रवेश करने के लिए पीसी चालू होते ही कौन-सी कुंजी दबाई जाती है?",
                    gu = "BIOS/UEFI સેટઅપમાં પ્રવેશવા કમ્પ્યુટર ચાલુ થતાં જ સામાન્ય રીતે કઈ કી દબાવવામાં આવે છે?"
                ),
                answer = LocalizedText(
                    en = "The 'Delete' (Del) key or 'F2' key is pressed repeatedly immediately after turning on the computer to open the BIOS/UEFI setup utility screen.",
                    hi = "बायोस/यूईएफआई स्क्रीन खोलने के लिए कंप्यूटर चालू करते ही बार-बार 'Delete' (Del) या 'F2' कुंजी दबाई जाती है।",
                    gu = "કમ્પ્યુટર ચાલુ થતાં જ વારંવાર 'Delete' (Del) અથવા 'F2' કી દબાવવાથી BIOS/UEFI સેટઅપ સ્ક્રીન ખૂલે છે."
                ),
                category = LocalizedText("Firmware", "फर्मवेयर", "ફર્મવેર")
            ),
            PracticalVivaQuestion(
                id = 18,
                question = LocalizedText(
                    en = "Why should RAM be installed in alternating DIMM slots (e.g., Slots 2 and 4) when using two sticks?",
                    hi = "दो रैम स्टिक लगाते समय उन्हें एकांतर डिम स्लॉट (जैसे स्लॉट 2 और 4) में क्यों लगाया जाता है?",
                    gu = "બે રેમ સ્ટીક લગાવતી વખતે તેમને એકાંતરે સ્લોટ (જેમ કે સ્લોટ 2 અને 4) માં કેમ લગાવવામાં આવે છે?"
                ),
                answer = LocalizedText(
                    en = "Installing two matched RAM modules in alternating paired slots enables Dual-Channel memory architecture, doubling the theoretical memory data bandwidth from 64-bit to 128-bit for significantly faster performance.",
                    hi = "दो समान रैम को एकांतर स्लॉट में लगाने से ड्यूल-चैनल आर्किटेक्चर सक्रिय होता है, जिससे मेमोरी डेटा बस 64-बिट से बढ़कर 128-बिट हो जाती है और सिस्टम प्रदर्शन दोगुना हो जाता है।",
                    gu = "બે સરખી રેમને એકાંતરે સ્લોટમાં લગાવવાથી ડ્યુઅલ-ચેનલ મોડ સક્રિય થાય છે, જે મેમરી ડેટા ટ્રાન્સફર બસ 64-બીટથી વધારીને 128-બીટ કરે છે જેથી સ્પીડ બમણી થાય છે."
                ),
                category = LocalizedText("Memory", "मेमोरी", "મેમરી")
            ),
            PracticalVivaQuestion(
                id = 19,
                question = LocalizedText(
                    en = "If a dedicated Graphics Card (GPU) is installed, where must the monitor cable be plugged?",
                    hi = "यदि कंप्यूटर में अलग ग्राफिक्स कार्ड (GPU) लगा है, तो मॉनिटर केबल कहाँ जोड़नी चाहिए?",
                    gu = "જો કમ્પ્યુટરમાં અલગ ગ્રાફિક્સ કાર્ડ (GPU) લગાવેલું હોય, તો મોનિટર કેબલ ક્યાં જોડવો જોઈએ?"
                ),
                answer = LocalizedText(
                    en = "The monitor display cable MUST be plugged into the video output port (HDMI/DP) of the dedicated Graphics Card. Plugging it into the motherboard video port will result in a black screen because the integrated motherboard graphics are disabled when a discrete GPU is detected.",
                    hi = "मॉनिटर केबल को अनिवार्य रूप से ग्राफिक्स कार्ड के पोर्ट (HDMI/DP) में ही जोड़ना चाहिए। मदरबोर्ड पोर्ट में जोड़ने पर कोई डिस्प्ले नहीं आएगा क्योंकि डिस्क्रीट जीपीयू लगते ही मदरबोर्ड का ग्राफिक्स बंद हो जाता है।",
                    gu = "મોનિટર કેબલ ફરજિયાતપણે ડેડિકેટેડ ગ્રાફિક્સ કાર્ડના પોર્ટમાં જ જોડવો જોઈએ. મધરબોર્ડના પોર્ટમાં જોડવાથી બ્લેક સ્ક્રીન આવશે કારણ કે અલગ GPU લાગતા જ મધરબોર્ડનું ગ્રાફિક્સ બંધ થઈ જાય છે."
                ),
                category = LocalizedText("Troubleshooting", "समस्या निवारण", "મુશ્કેલી નિવારણ")
            ),
            PracticalVivaQuestion(
                id = 20,
                question = LocalizedText(
                    en = "What are the common symptoms if the CPU heatsink is loose or poorly seated?",
                    hi = "यदि सीपीयू हीटसिंक ढीला हो या ठीक से न लगा हो तो क्या लक्षण दिखाई देंगे?",
                    gu = "જો CPU હીટસિંક ઢીલું હોય કે બરાબર ફિટ ન થયું હોય તો કયા લક્ષણો દેખાય છે?"
                ),
                answer = LocalizedText(
                    en = "The CPU temperature will skyrocket above 90°C within seconds of booting. The motherboard's thermal protection circuit will trigger an immediate emergency shutdown, or the PC will continuously restart in a reboot loop after a few seconds.",
                    hi = "कंप्यूटर चालू होते ही कुछ ही सेकंडों में सीपीयू का तापमान 90°C से ऊपर पहुँच जाएगा। मदरबोर्ड का थर्मल प्रोटेक्शन सर्किट तुरंत पीसी को बंद कर देगा या कंप्यूटर बार-बार रीस्टार्ट होता रहेगा।",
                    gu = "કમ્પ્યુટર ચાલુ થતાં જ થોડી સેકન્ડોમાં CPU તાપમાન 90°C થી ઉપર પહોંચી જશે. મધરબોર્ડનું થર્મલ પ્રોટેક્શન પીસીને તરત જ આપમેળે બંધ કરી દેશે અથવા વારંવાર રીસ્ટાર્ટ લૂપ થશે."
                ),
                category = LocalizedText("Cooling & Safety", "कूलिंग एवं सुरक्षा", "કૂલિંગ અને સલામતી")
            )
        ),
        importantPoints = listOf(
            LocalizedText("Always install CPU, heatsink, and RAM outside the chassis on the motherboard box before placing inside.", "मदरबोर्ड को कैबिनेट में लगाने से पहले सीपीयू, हीटसिंक और रैम हमेशा बाहर ही लगा लें।", "મધરબોર્ડને કેબિનેટમાં મૂકતા પહેલાં CPU, હીટસિંક અને RAM બહાર જ ફિટ કરી લો."),
            LocalizedText("Align pin 1 golden triangle on the CPU with the triangle on the socket for Zero Insertion Force (ZIF).", "जीरो इंसर्शन फोर्स (ZIF) के लिए सीपीयू के पिन 1 त्रिकोण को सॉकेट त्रिकोण से मिलाएं।", "ZIF ફિટિંગ માટે CPU નો પિન 1 ત્રિકોણ સોકેટ ત્રિકોણ સાથે સરખાવો."),
            LocalizedText("Never install brass standoffs in locations without corresponding motherboard mounting holes.", "मदरबोर्ड के छेदों के अलावा किसी अन्य स्थान पर कभी ब्रास स्टैंडऑफ न लगाएं।", "મધરબોર્ડના કાણાં ન હોય તેવી જગ્યાએ ક્યારેય બ્રાસ સ્ટેન્ડઓફ ન લગાવવો."),
            LocalizedText("Switches have no polarity; LEDs (Power LED, HDD LED) must be plugged matching (+) and (-) pins.", "स्विच में कोई पोलारिटी नहीं होती; एलईडी में (+) और (-) का ध्यान रखना अनिवार्य है।", "સ્વીચમાં પોલારિટી નથી હોતી; LED માં (+) અને (-) ની સાચી દિશા જરૂરી છે."),
            LocalizedText("A single short beep at startup confirms successful Power-On Self-Test (POST).", "स्टार्टअप पर एक छोटी बीप पावर-ऑन सेल्फ-टेस्ट (POST) के सफल होने की पुष्टि करती है।", "સ્ટાર્ટઅપ વખતે 1 ટૂંકી બીપ સફળ Power-On Self-Test (POST) ની ખાતરી આપે છે.")
        )
    )

    val allTopics = listOf(topic1, topic2)

    fun getTopics(): List<PracticalTopic> = allTopics

    fun getTopic(id: Int): PracticalTopic? {
        return when (id) {
            1 -> topic1
            2 -> topic2
            else -> null
        }
    }
}
