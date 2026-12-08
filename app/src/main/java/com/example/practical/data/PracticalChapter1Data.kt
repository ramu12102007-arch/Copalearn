package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter1Data {

    val chapterTitle = LocalizedText(
        en = "Chapter 1: Safe Working Practices",
        hi = "अध्याय 1: सुरक्षित कार्य पद्धतियाँ (Safe Working Practices)",
        gu = "પ્રકરણ 1: સલામત કાર્ય પદ્ધતિઓ (Safe Working Practices)"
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
            en = "Visit COPA",
            hi = "Visit COPA (कोपा लैब का दौरा)",
            gu = "Visit COPA (કોપા લેબની મુલાકાત)"
        ),
        shortDescription = LocalizedText(
            en = "Complete computer laboratory visit, workstation layout, power distribution, and lab discipline.",
            hi = "कंप्यूटर प्रयोगशाला का संपूर्ण दौरा, वर्कस्टेशन व्यवस्था, विद्युत आपूर्ति और लैब अनुशासन।",
            gu = "સંપૂર્ણ કોમ્પ્યુટર લેબની મુલાકાત, વર્કસ્ટેશન લેઆઉટ, પાવર ડિસ્ટ્રિબ્યુશન અને લેબ શિસ્ત."
        ),
        aim = LocalizedText(
            en = "To visit and survey the ITI COPA Computer Laboratory, identify computer hardware setup, electrical wiring, Online UPS power supply, networking devices, emergency equipment, and understand laboratory safety discipline.",
            hi = "आईटीआई कोपा कंप्यूटर प्रयोगशाला का दौरा करना, कंप्यूटर हार्डवेयर सेटअप, विद्युत वायरिंग, ऑनलाइन यूपीएस विद्युत आपूर्ति, नेटवर्किंग उपकरण, आपातकालीन उपकरणों की पहचान करना तथा लैब सुरक्षा अनुशासन को समझना।",
            gu = "આઈટીઆઈ કોપા કોમ્પ્યુટર લેબોરેટરીની મુલાકાત લેવી, કોમ્પ્યુટર હાર્ડવેર સેટઅપ, ઇલેક્ટ્રિકલ વાયરિંગ, ઓનલાઈન યુપીએસ પાવર સપ્લાય, નેટવર્કિંગ સાધનો, ઇમરજન્સી સાધનોની ઓળખ કરવી અને લેબ સલામતીના નિયમો સમજવા."
        ),
        learningObjectives = listOf(
            LocalizedText(
                en = "Understand the physical layout and ergonomic design of a professional COPA computer lab.",
                hi = "व्यावसायिक कोपा कंप्यूटर लैब के भौतिक लेआउट और एर्गोनोमिक डिजाइन को समझना।",
                gu = "પ્રોફેશનલ કોપા કોમ્પ્યુટર લેબના ફિઝિકલ લેઆઉટ અને એર્ગોનોમિક ડિઝાઇનને સમજવી."
            ),
            LocalizedText(
                en = "Identify desktop components: Monitor, CPU System Unit, Keyboard, Mouse, and connecting ports.",
                hi = "डेस्कटॉप घटकों की पहचान करना: मॉनिटर, सीपीयू सिस्टम यूनिट, कीबोर्ड, माउस और कनेक्टिंग पोर्ट्स।",
                gu = "ડેસ્કટોપ ઘટકોની ઓળખ કરવી: મોનિટર, સીપીયુ સિસ્ટમ યુનિટ, કીબોર્ડ, માઉસ અને કનેક્ટિંગ પોર્ટ્સ."
            ),
            LocalizedText(
                en = "Locate Main Distribution Board (MDB), Miniature Circuit Breakers (MCB), and central Online UPS.",
                hi = "मेन डिस्ट्रीब्यूशन बोर्ड (MDB), मिनिएचर सर्किट ब्रेकर (MCB) और सेंट्रल ऑनलाइन यूपीएस का स्थान समझना।",
                gu = "મેઈન ડિસ્ટ્રિબ્યુશન બોર્ડ (MDB), મિનિએચર સર્કિટ બ્રેકર (MCB) અને સેન્ટ્રલ ઓનલાઈન યુપીએસનું સ્થાન સમજવું."
            ),
            LocalizedText(
                en = "Inspect network rack, Ethernet switches, structured Cat6 cabling, and shared peripherals like printers.",
                hi = "नेटवर्क रैक, ईथरनेट स्विच, कैट6 संरचित केबलिंग और प्रिंटर जैसे साझा उपकरणों का निरीक्षण करना।",
                gu = "નેટવર્ક રેક, ઇથરનેટ સ્વીચ, કેબલિંગ અને શેર કરેલ પ્રિન્ટર જેવા પેરિફેરલ્સનું નિરીક્ષણ કરવું."
            ),
            LocalizedText(
                en = "Learn laboratory discipline rules, posture ergonomics, and emergency exit routes.",
                hi = "प्रयोगशाला अनुशासन नियम, सही बैठने की मुद्रा (एर्गोनॉमिक्स) और आपातकालीन निकास मार्गों को सीखना।",
                gu = "લેબોરેટરી શિસ્તના નિયમો, યોગ્ય બેસવાની સ્થિતિ (એર્ગોનોમિક્સ) અને ઈમરજન્સી એક્ઝિટ રૂટ્સ શીખવા."
            )
        ),
        requirements = listOf(
            LocalizedText("COPA Computer Laboratory Setup with active workstations", "सक्रिय वर्कस्टेशनों वाली कोपा कंप्यूटर प्रयोगशाला", "કાર્યરત વર્કસ્ટેશનોવાળી કોપા કોમ્પ્યુટર લેબ"),
            LocalizedText("Laboratory Layout & Electrical Single-Line Blueprint Chart", "लैब लेआउट और विद्युत सिंगल-लाइन ब्लूप्रिंट चार्ट", "લેબ લેઆઉટ અને ઇલેક્ટ્રિકલ બ્લૂપ્રિન્ટ ચાર્ટ"),
            LocalizedText("Neon Phase Tester & AC Multimeter (demonstrated by Instructor)", "नियॉन फेज टेस्टर और एसी मल्टीमीटर (प्रशिक्षक द्वारा प्रदर्शित)", "નિયોન ફેઝ ટેસ્ટર અને મલ્ટીમીટર (ઇન્સ્ટ્રક્ટર દ્વારા દર્શાવેલ)"),
            LocalizedText("Personal Practical Observation Notebook & Pen", "व्यक्तिगत प्रैक्टिकल अवलोकन नोटबुक और पेन", "વ્યક્તિગત પ્રેક્ટિકલ નોટબુક અને પેન"),
            LocalizedText("Anti-static footwear / rubber soled safety shoes", "एंटी-स्टैटिक जूते / रबर सोल वाले सुरक्षा जूते", "રબર સોલવાળા સલામતી પગરખાં")
        ),
        introduction = LocalizedText(
            en = "The COPA (Computer Operator and Programming Assistant) laboratory is a specialized trade training environment equipped with personal computers, high-speed local area networking, regulated power conditioning systems, and safety devices. Before operating any software or hardware, an ITI trainee must be intimately familiar with the lab infrastructure, physical equipment safety, electrical connections, and code of conduct to prevent accidents, electrical shocks, and hardware damage.",
            hi = "कोपा (कंप्यूटर ऑपरेटर और प्रोग्रामिंग असिस्टेंट) प्रयोगशाला एक विशेष ट्रेड प्रशिक्षण वातावरण है जो पर्सनल कंप्यूटर, उच्च गति लोकल एरिया नेटवर्किंग, विनियमित विद्युत आपूर्ति और सुरक्षा उपकरणों से सुसज्जित है। किसी भी सॉफ्टवेयर या हार्डवेयर पर काम करने से पहले, एक प्रशिक्षु को लैब के बुनियादी ढांचे, हार्डवेयर सुरक्षा, विद्युत कनेक्शन और आचार संहिता से भली-भांति परिचित होना आवश्यक है।",
            gu = "કોપા (કોમ્પ્યુટર ઓપરેટર અને પ્રોગ્રામિંગ આસિસ્ટન્ટ) લેબોરેટરી એ એક ખાસ ટ્રેનિંગ લેબ છે જ્યાં પર્સનલ કોમ્પ્યુટર્સ, હાઈ-સ્પીડ નેટવર્કિંગ, યુપીએસ પાવર સપ્લાય અને સલામતી સાધનો હોય છે. સોફ્ટવેર કે હાર્ડવેર પર કામ કરતા પહેલા તાલીમાર્થીએ લેબનું ઇન્ફ્રાસ્ટ્રક્ચર, સાધનોની સલામતી, ઇલેક્ટ્રિકલ કનેક્શન અને શિસ્તના નિયમોથી વાકેફ થવું અનિવાર્ય છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. COPA Lab Physical Layout & Workstations", "1. कोपा लैब का भौतिक लेआउट और वर्कस्टेशन", "1. કોપા લેબનું ફિઝિકલ લેઆઉટ અને વર્કસ્ટેશન્સ"),
                content = LocalizedText(
                    en = "The laboratory is arranged in systematic rows or U-shaped modular tables to facilitate unobstructed line of sight to the instructor's display and whiteboard. Wide aisles of at least 1.2 meters are maintained between workstation rows to ensure seamless movement and rapid emergency evacuation.",
                    hi = "प्रयोगशाला को सुव्यवस्थित पंक्तियों या यू-आकार की मॉड्यूलर टेबल में व्यवस्थित किया जाता है ताकि प्रशिक्षक के प्रदर्शन बोर्ड तक निर्बाध दृष्टि बनी रहे। आपातकालीन निकासी के लिए पंक्तियों के बीच कम से कम 1.2 मीटर का चौड़ा रास्ता रखा जाता है।",
                    gu = "લેબોરેટરી વ્યવસ્થિત હરોળ અથવા યુ-આકારના ટેબલોમાં ગોઠવાયેલ હોય છે જેથી ઇન્સ્ટ્રક્ટર સ્ક્રીન સ્પષ્ટ દેખાય. કટોકટીમાં ઝડપી બહાર નીકળવા માટે બે હરોળ વચ્ચે ઓછામાં ઓછો 1.2 મીટરનો પહોળો રસ્તો રાખવામાં આવે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Anti-static vinyl or tiled flooring to mitigate electrostatic discharge (ESD).", "इलेक्ट्रोस्टैटिक डिस्चार्ज (ESD) को कम करने के लिए एंटी-स्टैटिक फर्श।", "ઇલેક્ટ્રોસ્ટેટિક ડિસ્ચાર્જ (ESD) અટકાવવા માટે એન્ટી-સ્ટેટિક ફ્લોરિંગ."),
                    LocalizedText("Optimal ambient air-conditioning (21°C–24°C) to prevent CPU thermal throttling.", "सीपीयू ओवरहीटिंग रोकने के लिए नियंत्रित एयर कंडीशनिंग (21°C–24°C)।", "સીપીયુ ગરમ થતું રોકવા નિયંત્રિત એર કન્ડીશનીંગ (21°C–24°C)."),
                    LocalizedText("Flicker-free LED overhead lighting without glare on monitor surfaces.", "मॉनिटर स्क्रीन पर चमक रहित फ्लिकर-फ્રી एलईडी रोशनी।", "મોનિટર સ્ક્રીન પર આંજી ન નાખે તેવી એલઈડી લાઈટો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch1/ch1_t1_copa_lab_photo.jpg",
                imageCaption = LocalizedText(
                    en = "Modern ITI COPA Computer Laboratory with Organized Workstation Rows",
                    hi = "सुव्यवस्थित वर्कस्टेशन पंक्तियों वाली आधुनिक आईटीआई कोपा कंप्यूटर प्रयोगशाला",
                    gu = "સુવ્યવસ્થિત વર્કસ્ટેશન હરોળવાળી આધુનિક આઈટીઆઈ કોપા કોમ્પ્યુટર લેબોરેટરી"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Desktop Computer Hardware Setup", "2. डेस्कटॉप कंप्यूटर हार्डवेयर सेटअप", "2. ડેસ્કટોપ કોમ્પ્યુટર હાર્ડવેર સેટઅપ"),
                content = LocalizedText(
                    en = "Each workstation features a standardized desktop computer system consisting of: (a) CPU Tower/Cabinet with motherboard, processor, RAM, and SSD storage; (b) LED/TFT Monitor displaying GUI; (c) Standard 104-key USB Keyboard; (d) Optical Mouse with mousepad; and (e) Audio headset for multimedia tasks.",
                    hi = "प्रत्येक वर्कस्टेशन में एक मानक डेस्कटॉप कंप्यूटर सिस्टम होता है जिसमें शामिल हैं: (क) मदरबोर्ड, रैम और एसएसडी वाला सीपीयू कैबिनेट; (ख) एलईडी मॉनिटर; (ग) 104-की यूएसबी कीबोर्ड; (घ) ऑप्टिकल माउस; और (ङ) हेडसेट।",
                    gu = "દરેક વર્કસ્ટેશનમાં એક સ્ટાન્ડર્ડ ડેસ્કટોપ સિસ્ટમ હોય છે: (a) સીપીયુ ટાવર (મધરબોર્ડ, રેમ, એસએસડી); (b) એલઇડી મોનિટર; (c) 104-કી યુએસબી કીબોર્ડ; (d) ઓપ્ટિકલ માઉસ; અને (e) ઓડિયો હેડસેટ."
                ),
                bulletPoints = listOf(
                    LocalizedText("Cables: HDMI/VGA video cable, 3-pin AC power cord, Cat6 RJ45 patch cord.", "केबल्स: एचडीएमआई/वीजीए केबल, 3-पिन एसी पावर कॉर्ड, कैट6 आरजे45 पैच कॉर्ड।", "કેબલ્સ: HDMI/VGA કેબલ, 3-પિન પાવર કેબલ, Cat6 RJ45 નેટવર્ક કેબલ."),
                    LocalizedText("Rear I/O ports: USB 3.0 ports, Gigabit Ethernet port, Audio jacks.", "रियर पोर्ट्स: यूएसबी 3.0, गीगाबिट ईथरनेट पोर्ट, ऑडियो जैक।", "પાછળના પોર્ટ્સ: USB 3.0, ગીગાબીટ ઇથરનેટ પોર્ટ, ઓડિયો પોર્ટ્સ.")
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Electrical Power & Online UPS System", "3. विद्युत आपूर्ति और ऑनलाइन यूपीएस प्रणाली", "3. ઇલેક્ટ્રિકલ પાવર અને ઓનલાઈન યુપીએસ સિસ્ટમ"),
                content = LocalizedText(
                    en = "Computers are extremely sensitive to power surges, sags, spikes, and blackouts. The COPA lab employs a centralized Online Double-Conversion UPS (Uninterruptible Power Supply) backed by an industrial lead-acid battery bank. This provides pure sine-wave 230V AC ±1% electricity and eliminates data loss during utility power grid failures.",
                    hi = "कंप्यूटर विद्युत उतार-चढ़ाव (सर्जेस, स्पाइक्स और ब्लैकआउट) के प्रति बेहद संवेदनशील होते हैं। कोपा लैब में एक सेंट्रलाइज्ड ऑनलाइन यूपीएस प्रणाली का उपयोग किया जाता है जो मुख्य पावर कट होने पर भी बिना किसी रुकावट के शुद्ध 230V AC बिजली प्रदान करती है।",
                    gu = "કોમ્પ્યુટર્સ પાવર વધ-ઘટ અને વીજળી જતી રહેવા પ્રત્યે સંવેદનશીલ હોય છે. કોપા લેબમાં સેન્ટ્રલ ઓનલાઈન યુપીએસ સિસ્ટમ હોય છે જે વીજળી ગુલ થતાં પણ ડેટા લોસ વગર અવિરત 230V AC પાવર આપે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Main Distribution Board (MDB) equipped with MCBs (Miniature Circuit Breakers) for each bench.", "प्रत्येक बेंच के लिए एमसीबी से लैस मुख्य डिस्ट्रीब्यूशन बोर्ड (MDB)।", "દરેક બેન્ચ માટે MCB ધરાવતું મુખ્ય ડિસ્ટ્રિબ્યુશન બોર્ડ."),
                    LocalizedText("Residual Current Circuit Breaker (RCCB/ELCB) to instantly trip in case of electrical leakage (>30mA).", "30mA से अधिक विद्युत रिसाव होने पर तुरंत ट्रिप करने वाला RCCB/ELCB।", "30mA થી વધુ લીકેજ થતાં તરત જ ટ્રીપ થતું RCCB/ELCB."),
                    LocalizedText("Dedicated copper plate/pipe Earthing connection (Earth-to-Neutral voltage < 2V).", "समर्पित तांबे की प्लेट वाली अर्थिंग (अर्थ-टू-न्यूट्रल वोल्टेज 2V से कम)।", "અર્થ-ટુ-ન્યુટ્રલ વોલ્ટેજ 2V કરતાં ઓછો રહે તેવું અર્થિંગ કનેક્શન.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch1/ch1_t1_ups_network_rack.jpg",
                imageCaption = LocalizedText(
                    en = "Central Online UPS System and Structured Gigabit Ethernet Network Rack",
                    hi = "सेंट्रल ऑनलाइन यूपीएस प्रणाली एवं संरचित गीगाबिट ईथरनेट नेटवर्क रैक",
                    gu = "સેન્ટ્રલ ઓનલાઈન યુપીએસ સિસ્ટમ અને સ્ટ્રક્ચર્ડ ગીગાબીટ ઇથરનેટ નેટવર્ક રેક"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Networking Infrastructure & Shared Peripherals", "4. नेटवर्किंग अवसंरचना और साझा उपकरण", "4. નેટવર્કિંગ ઇન્ફ્રાસ્ટ્રક્ચર અને શેર કરેલ સાધનો"),
                content = LocalizedText(
                    en = "Workstations are linked through high-performance structured cabling connecting to a 24/48-port Managed Gigabit Switch housed within a 9U/12U lockable server rack cabinet. Trainees share access to high-speed laser network printers, flatbed optical scanners, and multimedia projection systems.",
                    hi = "सभी कंप्यूटर 24/48 पोर्ट वाले गीगाबिट स्विच और लॉक करने योग्य सर्वर रैक कैबिनेट से संरचित कैट6 केबल द्वारा जुड़े होते हैं। छात्र नेटवर्क प्रिंटर और स्कैनर का साझा उपयोग करते हैं।",
                    gu = "બધા કોમ્પ્યુટર્સ 24/48 પોર્ટ ગીગાબીટ સ્વીચ અને સર્વર રેક કેબિનેટ સાથે કેબલ વડે જોડાયેલા હોય છે. તાલીમાર્થીઓ નેટવર્ક પ્રિન્ટર અને સ્કેનરનો સહિયારો ઉપયોગ કરે છે."
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("5. Laboratory Discipline & Ergonomics Rules", "5. लैब अनुशासन और एर्गोनॉमिक्स नियम", "5. લેબ શિસ્ત અને એર્ગોનોમિક્સ નિયમો"),
                content = LocalizedText(
                    en = "Strict adherence to lab discipline protects student well-being and prolongs equipment lifespan.",
                    hi = "लैब अनुशासन का पालन छात्रों की सुरक्षा और उपकरणों के जीवनकाल को सुरक्षित रखता है।",
                    gu = "લેબ શિસ્તનું પાલન વિદ્યાર્થીઓની સલામતી અને સાધનોની સુરક્ષા સુનિશ્ચિત કરે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Strictly NO food, drinks, or water bottles near computer desks.", "कंप्यूटर डेस्क के पास भोजन, पेय या पानी की बोतलें सख्त वर्जित हैं।", "કોમ્પ્યુટર ટેબલ પાસે ખાવા-પીવાની ચીજો કે પાણીની બોટલ રાખવી નહીં."),
                    LocalizedText("Maintain correct sitting posture: feet flat on floor, back supported, screen at eye level.", "बैठने की सही मुद्रा: पैर फर्श पर सीधे, पीठ सीधी, स्क्रीन आंखों के स्तर पर।", "યોગ્ય બેસવાની મુદ્રા: પગ જમીન પર, પીઠ સીધી, સ્ક્રીન આંખોની સામે."),
                    LocalizedText("Never pull cables by the wire; always grip the molded plug head firmly.", "तार खींचकर कभी प्लग न निकालें; हमेशा प्लग हेड को पकड़कर निकालें।", "વાયર ખેંચીને પ્લગ ક્યારેય ન કાઢો; પ્લગ હેડ પકડીને અલગ કરો.")
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(
                stepNumber = 1,
                actionTitle = LocalizedText("Enter Lab & Observe Layout", "लैब में प्रवेश करें और लेआउट देखें", "લેબમાં પ્રવેશ કરો અને લેઆઉટ જુઓ"),
                description = LocalizedText(
                    en = "Enter the COPA laboratory calmly. Walk through the main aisle and observe the arrangement of student workstations, teacher console, whiteboard, and projection screen.",
                    hi = "कोपा प्रयोगशाला में शांतिपूर्वक प्रवेश करें। मुख्य गलियारे से गुजरें और छात्र वर्कस्टेशन, शिक्षक कंसोल और प्रोजेक्शन स्क्रीन की व्यवस्था देखें।",
                    gu = "કોપા લેબમાં શાંતિથી પ્રવેશ કરો. વિદ્યાર્થી વર્કસ્ટેશનો, શિક્ષકનું ટેબલ અને પ્રોજેક્ટર સ્ક્રીનની ગોઠવણી જુઓ."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 2,
                actionTitle = LocalizedText("Inspect Assigned Workstation", "आवंटित वर्कस्टेशन का निरीक्षण करें", "ફાળવેલ વર્કસ્ટેશનનું નિરીક્ષણ કરો"),
                description = LocalizedText(
                    en = "Sit at your assigned computer desk. Verify monitor positioning, keyboard placement, mouse movement, and ensure clear legroom beneath the desk without tangled wires.",
                    hi = "अपने निर्धारित डेस्क पर बैठें। मॉनिटर की स्थिति, कीबोर्ड, माउस की जांच करें और सुनिश्चित करें कि पैरों के नीचे उलझे हुए तार न हों।",
                    gu = "તમારા નક્કી કરેલા ડેસ્ક પર બેસો. મોનિટર, કીબોર્ડ, માઉસ તપાસો અને પગ નીચે ગૂંચવાયેલા વાયર નથી તેની ખાતરી કરો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 3,
                actionTitle = LocalizedText("Trace Physical Power & Signal Cables", "पावर और सिग्नल केबलों को ट्रेस करें", "પાવર અને સિગ્નલ કેબલ્સ ટ્રેસ કરો"),
                description = LocalizedText(
                    en = "Carefully trace the AC power cables connecting CPU and monitor to the 3-pin wall raceway sockets. Check HDMI/VGA display cable and the blue Cat6 Ethernet cable running to the wall faceplate.",
                    hi = "सीपीयू और मॉनिटर को 3-पिन सॉकेट से जोड़ने वाले पावर केबल्स को ध्यान से देखें। एचडीएमआई केबल और नीले कैट6 ईथरनेट केबल की जांच करें।",
                    gu = "સીપીયુ અને મોનિટરને સોકેટ સાથે જોડતા પાવર કેબલ્સ, HDMI કેબલ અને વાદળી Cat6 ઇથરનેટ કેબલ કાળજીપૂર્વક તપાસો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 4,
                actionTitle = LocalizedText("Inspect Main Electrical Distribution Panel", "मुख्य विद्युत डिस्ट्रीब्यूशन पैनल का निरीक्षण करें", "મુખ્ય ઇલેક્ટ્રિકલ ડિસ્ટ્રિબ્યુશન પેનલ તપાસો"),
                description = LocalizedText(
                    en = "Under instructor guidance, view the lab's Main Distribution Board (MDB). Identify individual MCBs dedicated to lighting, air-conditioners, and computer rows.",
                    hi = "प्रशिक्षक के मार्गदर्शन में, लैब के मेन डिस्ट्रीब्यूशन बोर्ड (MDB) को देखें। लाइटिंग, एसी और कंप्यूटर पंक्तियों के अलग-अलग एमसीबी पहचानें।",
                    gu = "ઇન્સ્ટ્રક્ટરના માર્ગદર્શન હેઠળ મુખ્ય ડિસ્ટ્રિબ્યુશન બોર્ડ જુઓ. લાઈટ, એસી અને કોમ્પ્યુટર માટેના અલગ MCB ઓળખો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 5,
                actionTitle = LocalizedText("Locate Online UPS & Battery Room", "ऑनलाइन यूपीएस और बैटरी रूम का स्थान देखें", "ઓનલાઈન યુપીએસ અને બેટરી રૂમ જુઓ"),
                description = LocalizedText(
                    en = "Locate the centralized UPS cabinet and external battery rack. Observe the digital status panel showing input voltage (230V), output voltage, frequency (50Hz), and battery charge level.",
                    hi = "सेंट्रलाइज्ड यूपीएस और बैटरी रैक का स्थान देखें। इनपुट वोल्टेज (230V), आउटपुट वोल्टेज (230V) और बैटरी चार्ज स्तर दिखाने वाले डिजिटल पैनल का अवलोकन करें।",
                    gu = "સેન્ટ્રલાઇઝ્ડ યુપીએસ અને બેટરી રેકનું સ્થાન જુઓ. ઇનપુટ વોલ્ટેજ, આઉટપુટ વોલ્ટેજ અને બેટરી ચાર્જ દર્શાવતી ડિજિટલ પેનલ તપાસો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 6,
                actionTitle = LocalizedText("Identify Network Rack & Switch", "नेटवर्क रैक और स्विच की पहचान करें", "નેટવર્ક રેક અને સ્વીચની ઓળખ કરો"),
                description = LocalizedText(
                    en = "Inspect the wall-mounted networking rack. Note the 24-port Gigabit Ethernet switch, RJ45 patch panels, router gateway, and fiber-optic modem with flashing activity LEDs.",
                    hi = "दीवार पर लगे नेटवर्क रैक का निरीक्षण करें। 24-पोर्ट गीगाबिट स्विच, पैच पैनल, राउटर और चमकती एलईडी लाइट वाले फाइबर मॉडेम को देखें।",
                    gu = "દિવાલ પર લટકાવેલ નેટવર્ક રેક તપાસો. 24-પોર્ટ સ્વીચ, પેચ પેનલ, રાઉટર અને ફાઇબર મોડેમ પર ચમકતી એલઇડી લાઈટો નોંધો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 7,
                actionTitle = LocalizedText("Locate Emergency Cut-Off & Exits", "इमरजेंसी कट-ऑफ और निकास द्वार खोजें", "ઇમરજન્સી કટ-ઓફ અને એક્ઝિટ ઓળખો"),
                description = LocalizedText(
                    en = "Locate the red emergency power cutoff switch (EPO) near the main entrance, fire extinguishers, first aid kit, and emergency fire evacuation exit doorways.",
                    hi = "मुख्य द्वार के पास लगे लाल इमरजेंसी पावर कटऑफ स्विच (EPO), अग्निशामक यंत्र, प्राथमिक चिकित्सा किट और आपातकालीन निकास द्वारों की पहचान करें।",
                    gu = "મુખ્ય દરવાજા પાસેની લાલ ઇમરજન્સી પાવર કટઓફ સ્વીચ (EPO), અગ્નિશામક, પ્રાથમિક સારવાર કીટ અને ઈમરજન્સી એક્ઝિટ દરવાજો શોધો."
                )
            )
        ),
        imageAssetPath = "file:///android_asset/practical/ch1/ch1_t1_ergonomics_rules.jpg",
        imageCaption = LocalizedText(
            en = "COPA Laboratory Ergonomics, Sitting Posture & Electrical Safety Reference",
            hi = "कोपा लैब एर्गोनॉमिक्स, सही बैठने की मुद्रा एवं विद्युत सुरक्षा मार्गदर्शिका",
            gu = "કોપા લેબ એર્ગોનોમિક્સ, યોગ્ય બેસવાની મુદ્રા અને ઇલેક્ટ્રિકલ સુરક્ષા માર્ગદર્શિકા"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText(
                en = "Observation Table: COPA Laboratory Infrastructure & Safety Audit",
                hi = "अवलोकन तालिका: कोपा प्रयोगशाला अवसंरचना एवं सुरक्षा ऑडिट",
                gu = "અવલોકન કોષ્ટક: કોપા લેબોરેટરી ઇન્ફ્રાસ્ટ્રક્ચર અને સેફ્ટી ઓડિટ"
            ),
            headers = listOf(
                LocalizedText("S.No.", "क्र.सं.", "ક્રમ"),
                LocalizedText("Equipment / System", "उपकरण / प्रणाली", "સાધન / સિસ્ટમ"),
                LocalizedText("Observed Specification", "अवलोकित विशिष्टता", "જોયેલી વિગત"),
                LocalizedText("Purpose / Function", "उद्देश्य / कार्य", "હેતુ / કાર્ય"),
                LocalizedText("Safety / Status", "सुरक्षा स्थिति", "સલામતી સ્થિતિ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("1", "1", "1"),
                    LocalizedText("Student Workstations", "छात्र वर्कस्टेशन", "વિદ્યાર્થી વર્કસ્ટેશન્સ"),
                    LocalizedText("i5 CPU, 16GB RAM, 512GB SSD, 21.5\" FHD Monitor", "i5 सीपीयू, 16GB रैम, 512GB एसएसडी, 21.5\" एफएचडी मॉनिटर", "i5 CPU, 16GB RAM, 512GB SSD, 21.5\" મોનિટર"),
                    LocalizedText("Practical programming, database, and office automation hands-on learning", "प्रोग्रामिंग, डेटाबेस और ऑफिस सॉफ्टवेयर का प्रायोगिक प्रशिक्षण", "પ્રોગ્રામિંગ, ડેટાબેઝ અને ઓફિસ ઓટોમેશન પ્રેક્ટિકલ તાલીમ"),
                    LocalizedText("Operational & Grounded", "सक्रिय और अर्थिंग युक्त", "ચાલુ અને ગ્રાઉન્ડેડ")
                ),
                listOf(
                    LocalizedText("2", "2", "2"),
                    LocalizedText("Main Distribution Board (MDB)", "मेन डिस्ट्रीब्यूशन बोर्ड (MDB)", "મેઈન ડિસ્ટ્રિબ્યુશન બોર્ડ (MDB)"),
                    LocalizedText("3-Phase 415V In, Single-Phase 230V Out with C-Curve MCBs", "3-फेज 415V इनपुट, C-Curve MCB के साथ सिंगल-फेज 230V आउटपुट", "3-ફેઝ 415V ઇનપુટ, 230V આઉટપુટ અને MCBs"),
                    LocalizedText("Branch circuit protection against electrical overload and short circuit", "ओवरलोड और शॉर्ट सर्किट से विद्युत सर्किट की सुरक्षा", "ઓવરલોડ અને શોર્ટ સર્કિટ સામે રક્ષણ"),
                    LocalizedText("Locked & Insulated Panel", "सुरक्षित और इंसुलेटेड पैनल", "લોક કરેલ અને ઇન્સ્યુલેટેડ")
                ),
                listOf(
                    LocalizedText("3", "3", "3"),
                    LocalizedText("Online Central UPS", "ऑनलाइन सेंट्रल यूपीएस", "ઓનલાઈન સેન્ટ્રલ યુપીએસ"),
                    LocalizedText("10 kVA Pure Sine Wave, 120V DC Battery Bank backup (30 mins)", "10 kVA प्योर साइन वेव, 120V DC बैटरी बैकअप (30 मिनट)", "10 kVA પ્યોર સાઈન વેવ, 120V DC બેટરી બેકઅપ"),
                    LocalizedText("Zero transfer time power backup for workstations and server", "पावर कट होने पर कंप्यूटर को बिना रुकावट बिजली देना", "પાવર કટમાં પણ કોમ્પ્યુટરને અવિરત વીજળી આપવી"),
                    LocalizedText("Normal Green LED Status", "सामान्य ग्रीन एलईडी स्थिति", "સામાન્ય ગ્રીન એલઈડી")
                ),
                listOf(
                    LocalizedText("4", "4", "4"),
                    LocalizedText("Network Rack Cabinet", "नेटवर्क रैक कैबिनेट", "નેટવર્ક રેક કેબિનેટ"),
                    LocalizedText("9U Enclosure, 24-Port Gigabit Managed Switch, Cat6 Patch Panel", "9U कैबिनेट, 24-पोर्ट गीगाबिट स्विच, कैट6 पैच पैनल", "9U કેબિનેટ, 24-પોર્ટ ગીગાબીટ સ્વીચ, પેચ પેનલ"),
                    LocalizedText("High-speed local networking, file sharing, and Internet connectivity", "स्थानीय नेटवर्किंग, फाइल साझाकरण और इंटरनेट कनेक्टिविटी", "હાઈ-સ્પીડ નેટવર્કિંગ, ફાઇલ શેરિંગ અને ઇન્ટરનેટ"),
                    LocalizedText("Wall-Mounted & Key-Locked", "दीवार पर माउंटेड और लॉक युक्त", "દિવાલ પર લૉક કરેલ")
                ),
                listOf(
                    LocalizedText("5", "5", "5"),
                    LocalizedText("Emergency Power Off (EPO)", "इमरजेंसी पावर ऑफ (EPO)", "ઇમરજન્સી પાવર ઓફ (EPO)"),
                    LocalizedText("Red Mushroom Latching Push-Button Switch near exit doorway", "निकास द्वार के पास लाल मशरूम लैचिंग पुश-बटन", "બહાર નીકળવાના દરવાજા પાસે લાલ મશરૂમ સ્વીચ"),
                    LocalizedText("Instant total power shutdown of all computer outlets during emergency", "आपात स्थिति में सभी कंप्यूटरों की विद्युत आपूर्ति तुरंत बंद करना", "કટોકટીમાં તમામ કોમ્પ્યુટર પાવર એકસાથે કટ કરવો"),
                    LocalizedText("Accessible & Unobstructed", "सुलभ और बाधा रहित", "સુગમ અને ખુલ્લું")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Do not insert screwdrivers, pens, or metal objects into electrical wall sockets.", "बिजली के सॉकेट्स में पेचकस, पेन या धातु की वस्तुएं न डालें।", "ઇલેક્ટ્રિકલ સોકેટ્સમાં સ્ક્રુડ્રાઈવર, પેન કે ધાતુની ચીજો નાખશો નહીં."),
            LocalizedText("Never open the internal computer power supply unit (SMPS) or central UPS cabinet.", "कंप्यूटर एसएमपीएस या सेंट्रल यूपीएस कैबिनेट को कभी न खोलें।", "કોમ્પ્યુટર પાવર સપ્લાય (SMPS) કે યુપીએસ કેબિનેટ ક્યારેય ખોલશો નહીં."),
            LocalizedText("Keep all personal bags and footwear in the designated storage rack at the entrance.", "अपने बैग और जूते लैब के बाहर निर्धारित रैक में रखें।", "તમારા બેગ અને જૂતા પ્રવેશદ્વાર પર બનાવેલ રેકમાં મૂકો."),
            LocalizedText("Avoid stepping on or kicking power cables running under workstation conduits.", "वर्कस्टेशन के नीचे लगे पावर केबल्स पर पैर न रखें और न ही उन्हें खींचें।", "ટેબલ નીચેના પાવર કેબલ્સ પર પગ મૂકશો નહીં."),
            LocalizedText("Shut down the operating system gracefully; do not directly turn off the mains switch.", "ऑपरेटिंग सिस्टम को विधिवत शटडाउन करें; मुख्य स्विच सीधे बंद न करें।", "ઓપરેટિંગ સિસ્ટમને યોગ્ય રીતે શટડાઉન કરો; સ્વીચ સીધી બંધ ન કરો.")
        ),
        result = LocalizedText(
            en = "Successfully visited and surveyed the ITI COPA computer laboratory. Identified all computer hardware components, Online UPS power conditioning line, circuit breakers, network switches, and documented safety features in the observation log.",
            hi = "आईटीआई कोपा कंप्यूटर लैब का सफलतापूर्वक दौरा किया। सभी हार्डवेयर घटकों, ऑनलाइन यूपीएस विद्युत आपूर्ति, सर्किट ब्रेकर और नेटवर्क उपकरणों की पहचान की तथा अवलोकन तालिका पूरी की।",
            gu = "આઈટીઆઈ કોપા લેબની મુલાકાત સફળતાપૂર્વક સંપન્ન થઈ. તમામ હાર્ડવેર, ઓનલાઈન યુપીએસ પાવર લાઇન, સર્કિટ બ્રેકર્સ અને નેટવર્ક સાધનોની ઓળખ કરી અવલોકન કોષ્ટક પૂર્ણ કર્યું."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(
                id = 1,
                question = LocalizedText(
                    en = "What is the primary function of an Online UPS in a COPA computer lab?",
                    hi = "कोपा कंप्यूटर लैब में ऑनलाइन यूपीएस का मुख्य कार्य क्या है?",
                    gu = "કોપા કોમ્પ્યુટર લેબમાં ઓનલાઈન યુપીએસનું મુખ્ય કાર્ય શું છે?"
                ),
                answer = LocalizedText(
                    en = "An Online UPS provides uninterrupted, stabilized 230V pure sine-wave AC power with zero transfer time (0 ms) during mains power failures, preventing data loss, hard disk corruption, and hardware shock.",
                    hi = "ऑनलाइन यूपीएस मेन पावर कटने पर बिना किसी देरी (0 मिलीसेकंड) के शुद्ध 230V एसी बिजली प्रदान करता है, जिससे डेटा हानि और हार्डवेयर क्षति रुकती है।",
                    gu = "ઓનલાઈન યુપીએસ વીજળી જતી રહે ત્યારે 0 મિલીસેકન્ડમાં શુદ્ધ 230V AC પાવર આપી ડેટા લોસ અને હાર્ડવેર નુકસાન અટકાવે છે."
                )
            ),
            PracticalVivaQuestion(
                id = 2,
                question = LocalizedText(
                    en = "What is the difference between an MCB and an RCCB/ELCB?",
                    hi = "एमसीबी (MCB) और आरसीसीबी (RCCB/ELCB) में क्या अंतर है?",
                    gu = "MCB અને RCCB/ELCB વચ્ચે શું તફાવત છે?"
                ),
                answer = LocalizedText(
                    en = "An MCB (Miniature Circuit Breaker) protects electrical circuits from overcurrent and short circuits. An RCCB (Residual Current Circuit Breaker) detects micro-leakage currents (>30mA) to ground and trips immediately to prevent fatal electric shock to humans.",
                    hi = "एमसीबी ओवरकरंट और शॉर्ट सर्किट से रक्षा करता है। आरसीसीबी विद्युत रिसाव (30mA से अधिक) को पहचानकर तुरंत ट्रिप होता है और मानव को बिजली के झटके से बचाता है।",
                    gu = "MCB ઓવરલોડ અને શોર્ટ સર્કિટ સામે રક્ષણ આપે છે, જ્યારે RCCB કરંટ લીકેજ (30mA+) થતાં ટ્રીપ થઈ માનવ જીવનનું રક્ષણ કરે છે."
                )
            ),
            PracticalVivaQuestion(
                id = 3,
                question = LocalizedText(
                    en = "Why is effective earthing mandatory for computer laboratories?",
                    hi = "कंप्यूटर प्रयोगशालाओं के लिए प्रभावी अर्थिंग क्यों अनिवार्य है?",
                    gu = "કોમ્પ્યુટર લેબોરેટરી માટે અર્થિંગ શા માટે ફરજિયાત છે?"
                ),
                answer = LocalizedText(
                    en = "Earthing provides a low-resistance path to discharge stray leakage currents safely into the earth, preventing metallic chassis electrification, protecting users from electric shocks, and shielding sensitive electronics from electrostatic damage.",
                    hi = "अर्थिंग आवारा लीकेज करंट को सुरक्षित रूप से जमीन में विसर्जित करती है, जिससे सीपीयू कैबिनेट में करंट नहीं फैलता और छात्रों को बिजली का झटका नहीं लगता।",
                    gu = "અર્થિંગ લીકેજ કરંટને સુરક્ષિત રીતે જમીનમાં પહોંચાડે છે, જેથી સીપીયુ બોડીમાં કરંટ આવતો નથી અને શોક લાગતો નથી."
                )
            ),
            PracticalVivaQuestion(
                id = 4,
                question = LocalizedText(
                    en = "What is the purpose of the Emergency Power Off (EPO) switch in a lab?",
                    hi = "लैब में इमरजेंसी पावर ऑफ (EPO) स्विच का क्या उद्देश्य है?",
                    gu = "લેબમાં ઇમરજન્સી પાવર ઓફ (EPO) સ્વીચનો હેતુ શું છે?"
                ),
                answer = LocalizedText(
                    en = "The EPO switch instantly de-energizes the entire laboratory's electrical outlets and computer lines in a single press during an acute emergency such as an electrical fire or severe electric shock.",
                    hi = "ईपीओ स्विच आपातकालीन स्थिति (जैसे बिजली की आग या गंभीर झटका) में एक ही बटन दबाकर पूरी लैब की बिजली तुरंत काट देता है।",
                    gu = "EPO સ્વીચ કટોકટીમાં (જેમ કે ઇલેક્ટ્રિકલ આગ કે શોક) એક જ બટન દબાવવાથી સમગ્ર લેબનો પાવર તાત્કાલિક બંધ કરી દે છે."
                )
            ),
            PracticalVivaQuestion(
                id = 5,
                question = LocalizedText(
                    en = "What is Electrostatic Discharge (ESD) and how is it prevented in the computer lab?",
                    hi = "इलेक्ट्रोस्टैटिक डिस्चार्ज (ESD) क्या है और कंप्यूटर लैब में इसे कैसे रोका जाता है?",
                    gu = "ઇલેક્ટ્રોસ્ટેટિક ડિસ્ચાર્જ (ESD) શું છે અને લેબમાં તે કેવી રીતે અટકાવાય છે?"
                ),
                answer = LocalizedText(
                    en = "ESD is the sudden flow of static electricity between two objects. It can destroy delicate microchips like RAM and CPU. It is prevented by using anti-static flooring, ESD wrist straps, and touching a grounded metallic chassis before handling internal parts.",
                    hi = "ईएसडी दो वस्तुओं के बीच स्थिर बिजली का अचानक प्रवाह है जो रैम और प्रोसेसर जैसी चिप्स को नष्ट कर सकता है। इसे एंटी-स्टैटिक फर्श और कलाई के पट्टे से रोका जाता है।",
                    gu = "ESD એ સ્થિર વિદ્યુતનો અચાનક પ્રવાહ છે જે રેમ અને સીપીયુ ચિપને બાળી શકે છે. એન્ટી-સ્ટેટિક ફ્લોરિંગ અને રિસ્ટ બેન્ડથી તે અટકાવાય છે."
                )
            ),
            PracticalVivaQuestion(
                id = 6,
                question = LocalizedText(
                    en = "Why are food, beverages, and open liquids strictly forbidden in the computer laboratory?",
                    hi = "कंप्यूटर प्रयोगशाला में भोजन, पेय और तरल पदार्थ सख्त वर्जित क्यों हैं?",
                    gu = "કોમ્પ્યુટર લેબમાં ખાણીપીણી અને પ્રવાહી પર શા માટે સખત પ્રતિબંધ છે?"
                ),
                answer = LocalizedText(
                    en = "Spilled liquids can penetrate keyboards, power strips, and CPU components, inducing short circuits, component destruction, and severe electric shock risks to trainees.",
                    hi = "तरल पदार्थ कीबोर्ड या पावर स्ट्रिप्स में गिरकर शॉर्ट सर्किट कर सकते हैं, जिससे उपकरण जल सकते हैं और छात्रों को जानलेવા झटका लग सकता है।",
                    gu = "ઢોળાયેલું પ્રવાહી કીબોર્ડ કે પાવર સોકેટમાં પ્રવેશી શોર્ટ સર્કિટ સર્જી શકે છે, જેનાથી આગ અને શોકનું ગંભીર જોખમ ઉભું થાય છે."
                )
            )
        ),
        importantPoints = listOf(
            LocalizedText("Always maintain a dry, clean, and dust-free environment in the computer lab.", "कंप्यूटर लैब में हमेशा सूखा, साफ और धूल रहित वातावरण बनाए रखें।", "કોમ્પ્યુટર લેબમાં હંમેશા સૂકું, સ્વચ્છ અને ધૂળમુક્ત વાતાવરણ જાળવો."),
            LocalizedText("Check that the voltage between Neutral and Earth is strictly below 2 Volts AC.", "जांचें कि न्यूट्रल और अर्थ के बीच का वोल्टेज अनिवार्य रूप से 2 वोल्ट एसी से कम हो।", "ચકાસો કે ન્યુટ્રલ અને અર્થ વચ્ચેનો વોલ્ટેજ 2 વોલ્ટ AC કરતાં ઓછો છે."),
            LocalizedText("Locate the nearest emergency fire exit and fire extinguisher before commencing work.", "काम शुरू करने से पहले निकटतम आपातकालीन निकास और अग्निशामक का स्थान अवश्य जान लें।", "કામ શરૂ કરતા પહેલા નજીકનો ફાયર એક્ઝિટ અને અગ્નિશામક જાણી લો."),
            LocalizedText("Never pull cables forcefully or remove plugs by tugging on electrical cords.", "केबलों को जोर से न खींचें और न ही तार पकड़कर प्लग बाहर निकालें।", "વાયર ખેંચીને પ્લગ ક્યારેય અલગ કરશો નહીં."),
            LocalizedText("Always follow instructor directions before switching on laboratory main breakers.", "लैब के मुख्य ब्रेकर्स को चालू करने से पहले हमेशा शिक्षक के निर्देशों का पालन करें।", "મુખ્ય બ્રેકર્સ ચાલુ કરતા પહેલા હંમેશા ઇન્સ્ટ્રક્ટરની પરવાનગી લો.")
        )
    )

    val topic2 = PracticalTopic(
        id = 2,
        topicNumber = "Topic 2",
        title = LocalizedText(
            en = "Identify Safety Symbols – Hazard Identification",
            hi = "Identify Safety Symbols – Hazard Identification (सुरक्षा प्रतीकों की पहचान)",
            gu = "Identify Safety Symbols – Hazard Identification (સલામતી પ્રતીકોની ઓળખ)"
        ),
        shortDescription = LocalizedText(
            en = "Comprehensive identification of Warning, Mandatory, Prohibition, Emergency Rescue, Fire Safety, and Hazard symbols.",
            hi = "चेतावनी, अनिवार्य, निषेध, आपातकालीन बचाव, अग्नि सुरक्षा और रासायनिक खतरा प्रतीकों की विस्तृत पहचान।",
            gu = "ચેતવણી, ફરજિયાત, નિષેધ, ઈમરજન્સી બચાવ, ફાયર સેફ્ટી અને જોખમી પ્રતીકોની ઊંડાણપૂર્વક ઓળખ."
        ),
        aim = LocalizedText(
            en = "To identify, interpret, and document various standard workplace safety signs and hazard pictograms according to ISO 7010 and OSHA standards, and apply hazard identification in the computer lab.",
            hi = "आईएसओ 7010 और ओशा (OSHA) मानकों के अनुसार विभिन्न कार्यस्थल सुरक्षा संकेतों और खतरा चित्रों की पहचान, व्याख्या और दस्तावेजीकरण करना तथा कंप्यूटर लैब में खतरों की पहचान करना।",
            gu = "ISO 7010 મુજબ કાર્યસ્થળના વિવિધ સલામતી સંકેતો અને જોખમી ચિહ્નોની ઓળખ, અર્થઘટન અને લેબમાં જોખમોની ઓળખ કરવી."
        ),
        learningObjectives = listOf(
            LocalizedText(
                en = "Differentiate between Warning, Mandatory, Prohibition, and Emergency Rescue signs by color and shape.",
                hi = "रंग और आकार के आधार पर चेतावनी, अनिवार्य, निषेध और आपातकालीन बचाव संकेतों में अंतर करना।",
                gu = "રંગ અને આકારના આધારે ચેતવણી, ફરજિયાત, નિષેધ અને બચાવ સંકેતો વચ્ચે ભેદ પારખવો."
            ),
            LocalizedText(
                en = "Interpret Warning Signs: Electrical Hazard, General Warning, Slippery Surface, Fire Hazard, and Radiation Hazard.",
                hi = "चेतावनी संकेतों की व्याख्या: विद्युत खतरा, सामान्य चेतावनी, फिसलन वाली सतह, आग का खतरा, विकिरण खतरा।",
                gu = "ચેતવણી સંકેતો સમજવા: ઇલેક્ટ્રિકલ જોખમ, સામાન્ય ચેતવણી, લપસણી સપાટી, આગનું જોખમ, રેડિયેશન જોખમ."
            ),
            LocalizedText(
                en = "Understand Mandatory Signs: Wear Safety Glasses, Wear Helmet, Wear Gloves, Wear Safety Shoes, Wear Ear Protection.",
                hi = "अनिवार्य संकेतों को समझना: सुरक्षा चश्मा पहनें, हेलमेट पहनें, दस्ताने पहनें, सुरक्षा जूते पहनें, कान सुरक्षा पहनें।",
                gu = "ફરજિયાત સંકેતો: સેફ્ટી ચશ્મા પહેરો, હેલ્મેટ પહેરો, મોજા પહેરો, સેફ્ટી જૂતા પહેરો, કાનની સુરક્ષા પહેરો."
            ),
            LocalizedText(
                en = "Recognize Prohibition Signs: No Smoking, No Open Flame, No Mobile Phones, No Entry, Do Not Touch.",
                hi = "निषेध संकेतों को पहचानना: धूम्रपान निषेध, खुली लौ निषेध, मोबाइल फोन निषेध, प्रवेश निषेध, न छुएं।",
                gu = "નિષેધ સંકેતો: ધૂમ્રપાન મનાઈ, ખુલ્લી જ્યોત મનાઈ, મોબાઈલ ફોન મનાઈ, પ્રવેશ મનાઈ, અડકવું નહીં."
            ),
            LocalizedText(
                en = "Locate Emergency / Rescue & Fire Safety Signs: First Aid, Emergency Exit, Assembly Point, Eye Wash, Fire Extinguisher.",
                hi = "आपातकालीन बचाव और अग्नि सुरक्षा संकेत: प्राथमिक चिकित्सा, आपातकालीन निकास, सभा स्थल, नेत्र प्रक्षालन, अग्निशामक।",
                gu = "બચાવ અને ફાયર સંકેતો: પ્રાથમિક સારવાર, ઈમરજન્સી એક્ઝિટ, એસેમ્બલી પોઈન્ટ, આઈ વોશ, અગ્નિશામક."
            ),
            LocalizedText(
                en = "Identify GHS Hazard Symbols: Toxic, Corrosive, Flammable, Explosive, and Environmental Hazard.",
                hi = "GHS खतरा प्रतीकों की पहचान: विषैला (Toxic), संक्षारक (Corrosive), ज्वलनशील, विस्फोटक, पर्यावरण खतरा।",
                gu = "GHS જોખમી પ્રતીકો: ઝેરી (Toxic), ક્ષારક (Corrosive), જ્વલનશીલ, વિસ્ફોટક, પર્યાવરણીય જોખમ."
            )
        ),
        requirements = listOf(
            LocalizedText("ISO 7010 International Safety Sign Chart and Display Board", "आईएसओ 7010 अंतर्राष्ट्रीय सुरक्षा संकेत चार्ट और प्रदर्शन बोर्ड", "ISO 7010 આંતરરાષ્ટ્રીય સલામતી સાઇન ચાર્ટ"),
            LocalizedText("Workplace Hazard Identification Checklist Sheet", "कार्यस्थल खतरा पहचान चेकलिस्ट शीट", "કાર્યસ્થળ જોખમ ઓળખ ચેકલિસ્ટ"),
            LocalizedText("Sample PPE kit: Safety goggles, anti-static gloves, safety shoes", "नमूना पीपीई किट: सुरक्षा चश्मा, एंटी-स्टैटिक दस्ताने, सुरक्षा जूते", "નમૂના પીપીઈ કિટ: સેફ્ટી ગોગલ્સ, મોજા, સેફ્ટી જૂતા"),
            LocalizedText("Color-coded symbol flashcards for rapid identification drills", "तीव्र पहचान अभ्यास के लिए रंग-कोडित प्रतीक फ्लैशकार्ड", "ઝડપી ઓળખ માટે કલર-કોડેડ ફ્લેશકાર્ડ્સ")
        ),
        introduction = LocalizedText(
            en = "Safety symbols are standardized visual pictograms designed to transcend language barriers and communicate vital hazards, mandatory actions, prohibitions, and emergency routes instantaneously. In technical institutions and industrial computer workplaces, safety signs follow strict geometric shape and color coding conventions governed by ISO 7010 and OSHA standards. Understanding these symbols is a life-saving skill for every computer operator.",
            hi = "सुरक्षा प्रतीक मानकीकृत दृश्य चित्र होते हैं जो भाषा की बाधाओं को पार करके खतरों, अनिवार्य कार्यों, निषेधों और आपातकालीन मार्गों को तुरंत संप्रेषित करते हैं। तकनीकी संस्थानों में सुरक्षा संकेत आईएसओ 7010 और ओशा मानकों द्वारा शासित ज्यामितीय आकार और रंग कोडिंग का पालन करते हैं।",
            gu = "સલામતી પ્રતીકો એ આંતરરાષ્ટ્રીય સ્તરે પ્રમાણિત ચિત્રો છે જે ભાષાના ભેદભાવ વિના જોખમો, ફરજિયાત કાર્યો, મનાઈ અને બચાવ માર્ગો તરત સમજાવે છે. કમ્પ્યુટર ઓપરેટર માટે આ સંકેતોની ઓળખ અત્યંત જરૂરી છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Warning Signs (Caution / Hazard Alert)", "1. चेतावनी संकेत (सावधानी / खतरा संकेत)", "1. ચેતવણી સંકેતો (સાવધાની / જોખમ ચેતવણી)"),
                content = LocalizedText(
                    en = "Shape: Triangular with black border. Background: Yellow. Pictogram: Black. Indicates potential hazards that may cause injury or damage.",
                    hi = "आकार: काली सीमा वाला त्रिकोण। पृष्ठभूमि: पीली। प्रतीक: काला। संभावित खतरों को इंगित करता है जो चोट या क्षति पहुंचा सकते हैं।",
                    gu = "આકાર: કાળી બોર્ડરવાળો ત્રિકોણ. બેકગ્રાઉન્ડ: પીળું. પ્રતીક: કાળું. ઈજા કે નુકસાન પહોંચાડી શકે તેવા સંભવિત જોખમો દર્શાવે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("⚡ Electrical Hazard: Warns of high voltage conductors, exposed wiring, and severe shock risk.", "⚡ विद्युत खतरा: उच्च वोल्टेज, खुले तारों और बिजली के झटके के जोखिम की चेतावनी।", "⚡ ઇલેક્ટ્રિકલ જોખમ: હાઈ વોલ્ટેજ અને કરંટ લાગવાના જોખમની ચેતવણી."),
                    LocalizedText("⚠️ General Warning: Alerts to non-specific hazardous conditions requiring heightened caution.", "⚠️ सामान्य चेतावनी: विशेष सावधानी की आवश्यकता वाली सामान्य खतरनाक स्थितियों के प्रति सचेत करता है।", "⚠️ સામાન્ય ચેતવણી: સામાન્ય જોખમી પરિસ્થિતિઓ સામે સાવધાન કરે છે."),
                    LocalizedText("🚶 Slippery Surface: Warns of wet or polished floors where slipping may occur.", "🚶 फिसलन भरी सतह: गीले या पॉलिश किए गए फर्श की चेतावनी जहां फिसलने का डर हो।", "🚶 લપસણી સપાટી: ભીના કે લપસણા ફ્લોરની ચેતવણી."),
                    LocalizedText("🔥 Fire Hazard: Alerts to nearby combustible materials that ignite easily.", "🔥 आग का खतरा: आसानी से आग पकड़ने वाली ज्वलनशील सामग्रियों की उपस्थिति।", "🔥 આગનું જોખમ: સહેલાઈથી આગ પકડે તેવી સામગ્રીની હાજરી."),
                    LocalizedText("☢️ Radiation Hazard: Warns of ionizing radiation emitting sources.", "☢️ विकिरण खतरा: आयनकारी विकिरण स्रोतों की उपस्थिति की चेतावनी।", "☢️ રેડિયેશન જોખમ: કિરણોત્સર્ગી જોખમની ચેતવણી.")
                ),
                imageAssetPath = "file:///android_asset/practical/safety_symbols.png",
                imageCaption = LocalizedText(
                    en = "ISO 7010 Workplace Safety Symbols: Warning, Mandatory, Prohibition & Emergency",
                    hi = "आईएसओ 7010 कार्यस्थल सुरक्षा प्रतीक: चेतावनी, अनिवार्य, निषेध एवं आपातकालीन",
                    gu = "ISO 7010 કાર્યસ્થળ સલામતી પ્રતીકો: ચેતવણી, ફરજિયાત, નિષેધ અને ઈમરજન્સી"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Mandatory Signs (Compulsory Action Required)", "2. अनिवार्य संकेत (अनिवार्य सुरक्षा कार्रवाई)", "2. ફરજિયાત સંકેતો (ફરજિયાત સુરક્ષા પગલાં)"),
                content = LocalizedText(
                    en = "Shape: Circular. Background: Solid Blue. Pictogram: Crisp White. Specifies an action that MUST be executed before entering the area or undertaking a task.",
                    hi = "आकार: वृत्ताकार। पृष्ठभूमि: गहरा नीला। प्रतीक: सफेद। उस कार्य को निर्दिष्ट करता है जिसे क्षेत्र में प्रवेश करने से पहले करना अनिवार्य है।",
                    gu = "આકાર: ગોળાકાર. બેકગ્રાઉન્ડ: વાદળી. પ્રતીક: સફેદ. ચોક્કસ વિસ્તારમાં પ્રવેશતા પહેલા જે પગલું લેવું ફરજિયાત છે તે દર્શાવે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("👓 Wear Safety Glasses: Protect eyes from flying debris, solder splashes, and laser beams.", "👓 सुरक्षा चश्मा पहनें: उड़ते मलबे, सोल्डर छींटों और लेजर किरणों से आंखों की रक्षा।", "👓 સેફ્ટી ચશ્મા પહેરો: આંખોને રક્ષણ આપવા ચશ્મા પહેરો."),
                    LocalizedText("⛑️ Wear Helmet: Compulsory hard hat to protect skull from falling tools in maintenance areas.", "⛑️ हेलमेट पहनें: रखरखाव क्षेत्रों में गिरते औजारों से सिर की रक्षा।", "⛑️ હેલ્મેટ પહેરો: માથાની સુરક્ષા માટે હેલ્મેટ પહેરો."),
                    LocalizedText("🧤 Wear Gloves: Wear insulated/chemical resistant gloves when handling energized or sharp components.", "🧤 दस्ताने पहनें: विद्युत या धारदार घटकों को छूते समय इंसुलेटेड दस्ताने पहनें।", "🧤 મોજા પહેરો: ઇલેક્ટ્રિકલ કે ધારદાર ભાગો પકડતી વખતે મોજા પહેરો."),
                    LocalizedText("👢 Wear Safety Shoes: Steel-toed or rubber insulated footwear to prevent puncture and crushing.", "👢 सुरक्षा जूते पहनें: पैरों को नुकीली चीजों और भारी वजन से बचाने के लिए जूते पहनें।", "👢 સેફ્ટી જૂતા પહેરો: પગના રક્ષણ માટે ઇન્સ્યુલેટેડ બૂટ પહેરો."),
                    LocalizedText("🎧 Wear Ear Protection: Earplugs/earmuffs in server rooms with loud AC and blower noise (>85dB).", "🎧 कान सुरक्षा पहनें: तेज ब्लोअर और सर्वर शोर वाले कमरों में कान की सुरक्षा।", "🎧 કાનની સુરક્ષા પહેરો: સર્વર રૂમ કે મોટા અવાજમાં કાનની સુરક્ષા.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch1/ch1_t2_ppe_workshop_photo.jpg",
                imageCaption = LocalizedText(
                    en = "Essential Lab PPE Kit: Safety Goggles, ESD Wrist Strap, Insulated Gloves & First-Aid",
                    hi = "आवश्यक लैब पीपीई किट: सुरक्षा चश्मा, ईएसडी रिस्ट स्ट्रैप, इंसुलेटेड दस्ताने एवं फर्स्ट-एड",
                    gu = "જરૂરી લેબ PPE કિટ: સેફ્ટી ગોગલ્સ, ESD રિસ્ટ સ્ટ્રેપ, ઇન્સ્યુલેટેડ મોજા અને ફર્સ્ટ-એઇડ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Prohibition Signs (Do NOT Do This)", "3. निषेध संकेत (ऐसा कतई न करें)", "3. નિષેધ સંકેતો (આવું ક્યારેય ન કરવું)"),
                content = LocalizedText(
                    en = "Shape: Circular with red outer ring and a 45° diagonal slash across a black symbol on white background. Indicates actions strictly forbidden.",
                    hi = "आकार: लाल बाहरी रिंग और 45° विकर्ण रेखा वाला सफेद वृत्त। प्रतीक: काला। उन कार्यों को दर्शाता है जो पूर्णतः निषिद्ध हैं।",
                    gu = "આકાર: લાલ રિંગ અને ત્રાંસી લીટીવાળું સફેદ વર્તુળ. પ્રતીક: કાળું. જે કાર્યો કરવાની સખત મનાઈ છે તે દર્શાવે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("🚭 No Smoking: Strictly prohibited to avoid fire ignition and smoke sensor triggering.", "🚭 धूम्रपान निषेध: आग और धुआं सेंसर सक्रिय होने से रोकने के लिए पूर्णतः निषिद्ध।", "🚭 ધૂમ્રપાન મનાઈ: આગનું જોખમ અટકાવવા ધૂમ્રપાન પર સખત પ્રતિબંધ."),
                    LocalizedText("🔥 No Open Flame: No matches, candles, or lighters in proximity to electronic devices.", "🔥 खुली लौ निषेध: इलेक्ट्रॉनिक उपकरणों के पास माचिस या लौ जलाना मना है।", "🔥 ખુલ્લી જ્યોત મનાઈ: ઇલેક્ટ્રોનિક્સ પાસે દીવાસળી કે જ્યોત સળગાવવી નહીં."),
                    LocalizedText("📵 No Mobile Phones: Turn off or silence cellular devices to prevent radio-frequency interference.", "📵 मोबाइल फोन निषेध: रेडियो-आवृत्ति हस्तक्षेप को रोकने के लिए फोन बंद रखें।", "📵 મોબાઈલ ફોન મનાઈ: લેબમાં અવાજ કે ખલેલ અટકાવવા ફોન સાયલન્ટ રાખો."),
                    LocalizedText("🚷 No Entry: Unauthorized personnel prohibited from entering server or electrical rooms.", "🚷 प्रवेश निषेध: अनधिकृत व्यक्तियों का सर्वर या इलेक्ट्रिकल रूम में प्रवेश वर्जित।", "🚷 પ્રવેશ મનાઈ: બિનઅધિકૃત વ્યક્તિઓનો પ્રવેશ નિષેધ."),
                    LocalizedText("✋ Do Not Touch: Live busbars, wet switches, or delicate test circuits must not be touched.", "✋ न छुएं: जीवित तारों, गीले स्विच या नाजुक सर्किट को हाथ न लगाएं।", "✋ અડકવું નહીં: જીવંત વાયર કે નાજુક સર્કિટને અડકવું નહીં.")
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Emergency / Rescue & Fire Safety Signs", "4. आपातकालीन बचाव और अग्नि सुरक्षा संकेत", "4. ઈમરજન્સી બચાવ અને ફાયર સેફ્ટી સંકેતો"),
                content = LocalizedText(
                    en = "Emergency Signs (Green rectangle with white pictogram): Safe conditions, first aid, escape routes. Fire Safety Signs (Red square with white pictogram): Fire fighting equipment location.",
                    hi = "आपातकालीन संकेत (सफेद प्रतीक वाला हरा आयत): सुरक्षित स्थिति, प्राथमिक उपचार, निकास मार्ग। अग्नि सुरक्षा संकेत (लाल वर्ग): अग्निशामक उपकरण।",
                    gu = "ઈમરજન્સી સંકેતો (લીલો લંબચોરસ): સલામત સ્થિતિ, પ્રાથમિક સારવાર, બહાર નીકળવાનો માર્ગ. ફાયર સંકેતો (લાલ ચોરસ): અગ્નિશામક સાધનો."
                ),
                bulletPoints = listOf(
                    LocalizedText("➕ First Aid: Identifies medical first aid box location with dressings, burn creams, and antiseptic.", "➕ प्राथमिक चिकित्सा: पट्टियों, बर्न क्रीम और एंटीसेप्टिक युक्त प्राथमिक उपचार बॉक्स।", "➕ પ્રાથમિક સારવાર: દવાઓ અને પાટાવાળી ફર્સ્ટ એઇડ કીટનું સ્થાન."),
                    LocalizedText("🏃 Emergency Exit: Points the direct exit escape route during fire or building evacuation.", "🏃 आपातकालीन निकास: आग या आपातकाल के दौरान सुरक्षित बाहर निकलने का रास्ता।", "🏃 ઈમરજન્સી એક્ઝિટ: આગ કે આપત્તિ વખતે બહાર નીકળવાનો સીધો માર્ગ."),
                    LocalizedText("👥 Assembly Point: Designated safe open ground where all trainees gather after evacuation.", "👥 सभा स्थल (Assembly Point): खाली होने के बाद सभी छात्रों के एकत्र होने का सुरक्षित स्थान।", "👥 એસેમ્બલી પોઈન્ટ: સુરક્ષિત ખુલ્લી જગ્યા જ્યાં બધા ભેગા થાય છે."),
                    LocalizedText("🧯 Fire Extinguisher: Marks the wall-bracket location of operational fire extinguisher.", "🧯 अग्निशामक: दीवार पर लगे चालू अग्निशामक यंत्र का स्थान दर्शाता है।", "🧯 અગ્નિશામક: દિવાલ પર લટકાવેલા અગ્નિશામકનું સ્થાન.")
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("5. Chemical & Environmental Hazard Symbols (GHS)", "5. रासायनिक और पर्यावरणीय खतरा प्रतीक (GHS)", "5. રાસાયણિક અને પર્યાવરણીય જોખમી પ્રતીકો (GHS)"),
                content = LocalizedText(
                    en = "Globally Harmonized System (GHS) diamond symbols with bright red borders on white background. Warns against chemical substances used in electronics cleaning and battery maintenance.",
                    hi = "सफेद पृष्ठभूमि पर चमकदार लाल बॉर्डर वाले GHS डायमंड प्रतीक। इलेक्ट्रॉनिक्स सफाई और बैटरी रखरखाव में प्रयुक्त रसायनों की चेतावनी देते हैं।",
                    gu = "લાલ બોર્ડરવાળા સફેદ હીરા આકારના GHS સંકેતો. ઇલેક્ટ્રોનિક્સ ક્લિનિંગ અને બેટરીમાં વપરાતા કેમિકલ્સ સામે ચેતવણી આપે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("☠️ Toxic: Skull and crossbones. Severe poison or fatal if inhaled/ingested (e.g. mercury, lead).", "☠️ विषैला (Toxic): खोपड़ी और हड्डियाँ। सूंघने या निगलने पर घातक जहर।", "☠️ ઝેરી (Toxic): શ્વાસમાં લેવાથી કે ગળવાથી જીવલેણ ઝેર."),
                    LocalizedText("🧪 Corrosive: Liquid spilling onto surface and hand. Burns skin, corrodes metal (e.g. battery acid).", "🧪 संक्षारक (Corrosive): त्वचा को जलाता है और धातु को गलाता है (जैसे बैटरी एसिड)।", "🧪 ક્ષારક (Corrosive): ચામડી બાળે છે અને ધાતુ ઓગાળે છે (બેટરી એસિડ)."),
                    LocalizedText("💥 Explosive: Exploding bomb. Risk of blast explosion under heat or pressure.", "💥 विस्फोटक: फटता हुआ बम। गर्मी या दबाव में विस्फोट का खतरा।", "💥 વિસ્ફોટક: વિસ્ફોટનું જોખમ."),
                    LocalizedText("🐟 Environmental Hazard: Dead tree and fish. Harmful to aquatic life; requires proper e-waste disposal.", "🐟 पर्यावरण खतरा: सूखा पेड़ और मछली। उचित ई-कચરા निपटान आवश्यक।", "🐟 પર્યાવરણીય જોખમ: જળચર જીવો માટે હાનિકારક; યોગ્ય ઈ-વેસ્ટ નિકાલ જરૂરી.")
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(
                stepNumber = 1,
                actionTitle = LocalizedText("Review Safety Symbol Chart", "सुरक्षा संकेत चार्ट का अवलोकन करें", "સલામતી પ્રતીક ચાર્ટ તપાસો"),
                description = LocalizedText(
                    en = "Carefully observe the 6-panel comprehensive safety chart displaying Warning, Mandatory, Prohibition, Emergency Rescue, Fire Safety, and Hazard symbols.",
                    hi = "चेतावनी, अनिवार्य, निषेध, आपातकालीन, अग्नि सुरक्षा और खतरा प्रतीકો को प्रदर्शित करने वाले विस्तृत सुरक्षा चार्ट का ध्यानपूर्वक अध्ययन करें।",
                    gu = "ચેતવણી, ફરજિયાત, નિષેધ, ઈમરજન્સી, ફાયર અને જોખમી પ્રતીકો દર્શાવતા 6-પેનલવાળા ચાર્ટનો અભ્યાસ કરો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 2,
                actionTitle = LocalizedText("Classify by Shape and Color", "आकार और रंग के अनुसार वर्गीकृत करें", "આકાર અને રંગ મુજબ વર્ગીકૃત કરો"),
                description = LocalizedText(
                    en = "Categorize each symbol according to international geometric standards: Triangles = Warning, Circles = Mandatory or Prohibition, Squares/Rectangles = Emergency/Information, Diamonds = GHS Hazard.",
                    hi = "अंतर्राष्ट्रीय मानकों के अनुसार प्रत्येक प्रतीक को वर्गीकृत करें: त्रिकोण = चेतावनी, वृत्त = अनिवार्य या निषेध, आयत/वर्ग = आपातकालीन, डायमंड = GHS खतरा।",
                    gu = "આંતરરાષ્ટ્રીય માપદંડ મુજબ વર્ગીકૃત કરો: ત્રિકોણ = ચેતવણી, વર્તુળ = ફરજિયાત કે મનાઈ, ચોરસ/લંબચોરસ = ઈમરજન્સી, હીરો = GHS જોખમ."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 3,
                actionTitle = LocalizedText("Survey Lab for Real Safety Placards", "लैब में वास्तविक सुरक्षा संकेतों का सर्वेक्षण करें", "લેબમાં વાસ્તવિક સાઇનબોર્ડ્સનું સર્વેક્ષણ કરો"),
                description = LocalizedText(
                    en = "Walk through the COPA lab and verify where each safety symbol is installed: Electrical Hazard on UPS/MDB, No Smoking near doorway, Fire Extinguisher near front corner, Emergency Exit above door.",
                    hi = "कोपा लैब का चक्कर लगाएं और देखें कि कौन सा प्रतीक कहाँ लगा है: यूपीएस पर बिजली का खतरा, दरवाजे के पास धूम्रपान निषेध, कोने में अग्निशामक, दरवाजे के ऊपर निकास।",
                    gu = "લેબમાં ફરીને જુઓ કે કયો સંકેત ક્યાં લગાવેલ છે: યુપીએસ પર ઇલેક્ટ્રિકલ જોખમ, દરવાજા પાસે નો સ્મોકિંગ, ફાયર એક્ઝિટ દરવાજા ઉપર."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 4,
                actionTitle = LocalizedText("Complete Observation Table", "अवलोकन तालिका पूर्ण करें", "અવલોકન કોષ્ટક પૂર્ણ કરો"),
                description = LocalizedText(
                    en = "Record each identified symbol in your practical observation log, noting its category, pictogram name, color scheme, and the exact required operator response.",
                    hi = "अपनी प्रैक्टिकल नोटबुक में पहचाने गए प्रत्येक प्रतीक का नाम, श्रेणी, रंग योजना और आवश्यक सुरक्षा कार्रवाई दर्ज करें।",
                    gu = "તમારી પ્રેક્ટિકલ બુકમાં દરેક પ્રતીકની શ્રેણી, નામ, રંગ અને જરૂરી સુરક્ષા પગલાંની વિગત નોંધો."
                )
            )
        ),
        imageAssetPath = "file:///android_asset/practical/ch1/ch1_t2_safety_color_codes.jpg",
        imageCaption = LocalizedText(
            en = "ISO 7010 Geometric Shapes & Color Coding Classification Chart",
            hi = "आईएसओ 7010 ज्यामितीय आकार एवं रंग कोडिंग वर्गीकरण चार्ट",
            gu = "ISO 7010 ભૌમિતિક આકારો અને કલર કોડિંગ વર્ગીકરણ ચાર્ટ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText(
                en = "Observation Table: Workplace Safety Symbol Classification",
                hi = "अवलोकन तालिका: कार्यस्थल सुरक्षा प्रतीक वर्गीकरण",
                gu = "અવલોકન કોષ્ટક: કાર્યસ્થળ સલામતી પ્રતીક વર્ગીકરણ"
            ),
            headers = listOf(
                LocalizedText("S.No.", "क्र.सं.", "ક્રમ"),
                LocalizedText("Category", "श्रेणी", "શ્રેણી"),
                LocalizedText("Symbol Name", "प्रतीक का नाम", "પ્રતીકનું નામ"),
                LocalizedText("Shape & Color", "आकार और रंग", "આકાર અને રંગ"),
                LocalizedText("Required Action / Meaning", "आवश्यक कार्रवाई / अर्थ", "જરૂરી પગલું / અર્થ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("1", "1", "1"),
                    LocalizedText("Warning Sign", "चेतावनी संकेत", "ચેતવણી સંકેત"),
                    LocalizedText("Electrical Hazard", "विद्युत खतरा (Electrical Hazard)", "ઇલેક્ટ્રિકલ જોખમ"),
                    LocalizedText("Yellow Triangle, Black Lightning bolt", "पीला त्रिकोण, काला बिजली प्रतीक", "પીળો ત્રિકોણ, કાળી વીજળી"),
                    LocalizedText("High voltage danger! Do not touch terminals or use wet hands.", "हाई वोल्टेज खतरा! टर्मिनलों को न छुएं और गीले हाथों से दूर रहें।", "હાઈ વોલ્ટેજ ખતરો! ભીના હાથે સ્પર્શ ન કરો.")
                ),
                listOf(
                    LocalizedText("2", "2", "2"),
                    LocalizedText("Mandatory Sign", "अनिवार्य संकेत", "ફરજિયાત સંકેત"),
                    LocalizedText("Wear Safety Glasses", "सुरक्षा चश्मा पहनें (Wear Safety Glasses)", "સેફ્ટી ચશ્મા પહેરો"),
                    LocalizedText("Blue Circle, White Goggles", "नीला वृत्त, सफेद चश्मा", "વાદળી વર્તુળ, સફેદ ચશ્મા"),
                    LocalizedText("Compulsory eye protection during component soldering and circuit inspection.", "सोल्डरिंग और सर्किट कटिंग के दौरान आंखों की सुरक्षा अनिवार्य।", "સોલ્ડરિંગ અને સર્કિટ કાપતી વખતે ચશ્મા પહેરવા ફરજિયાત.")
                ),
                listOf(
                    LocalizedText("3", "3", "3"),
                    LocalizedText("Prohibition Sign", "निषेध संकेत", "નિષેધ સંકેત"),
                    LocalizedText("No Smoking", "धूम्रपान निषेध (No Smoking)", "ધૂમ્રપાન મનાઈ"),
                    LocalizedText("Red Ring with Diagonal Slash, Cigarette", "लाल रिंग और विकर्ण रेखा, सिगरेट", "લાલ રિંગ અને ત્રાંસી લીટી, સિગરેટ"),
                    LocalizedText("Strictly no tobacco, e-cigarettes, or lit flames within premises.", "परिसर में धूम्रपान या आग जलाना पूर्णतः वर्जित है।", "કેમ્પસમાં ધૂમ્રપાન કે આગ સળગાવવી સખત મનાઈ.")
                ),
                listOf(
                    LocalizedText("4", "4", "4"),
                    LocalizedText("Emergency / Rescue", "आपातकालीन बचाव", "ઈમરજન્સી બચાવ"),
                    LocalizedText("Emergency Exit", "आपातकालीन निकास (Emergency Exit)", "ઈમરજન્સી એક્ઝિટ"),
                    LocalizedText("Green Rectangle, Running Person & Door", "हरा आयत, दौड़ता व्यक्ति और दरवाजा", "લીલો લંબચોરસ, દોડતી વ્યક્તિ અને દરવાજો"),
                    LocalizedText("Follow arrow to safely evacuate the building during alarm.", "अलार्म बजने पर तीर की दिशा में शांतिपूर्वक बाहर निकलें।", "સાયરન વાગતાં તીરની દિશામાં શાંતિથી બહાર નીકળો.")
                ),
                listOf(
                    LocalizedText("5", "5", "5"),
                    LocalizedText("Fire Safety Sign", "अग्नि सुरक्षा संकेत", "ફાયર સેફ્ટી સંકેત"),
                    LocalizedText("Fire Extinguisher", "अग्निशामक (Fire Extinguisher)", "અગ્નિશામક"),
                    LocalizedText("Red Square, White Extinguisher icon", "लाल वर्ग, सफेद अग्निशामक प्रतीक", "લાલ ચોરસ, સફેદ બોટલ"),
                    LocalizedText("Indicates immediate mounting point of portable fire extinguisher.", "पोर्टेबल अग्निशामक यंत्र का सटीक स्थान दर्शाता है।", "પોર્ટેબલ ફાયર એક્સટિંગ્વિશર લગાવેલ જગ્યા દર્શાવે છે.")
                ),
                listOf(
                    LocalizedText("6", "6", "6"),
                    LocalizedText("GHS Hazard Symbol", "GHS खतरा प्रतीक", "GHS જોખમી સંકેત"),
                    LocalizedText("Toxic Substance", "विषैला पदार्थ (Toxic)", "ઝેરી પદાર્થ (Toxic)"),
                    LocalizedText("Red Diamond, Skull & Crossbones", "लाल डायमंड, खोपड़ी और हड्डियाँ", "લાલ હીરો, ખોપરી અને ક્રોસ હાડકાં"),
                    LocalizedText("Poisonous chemical! Inhalation or skin contact can cause death.", "घातक रसायन! सूंघने या त्वचा के संपर्क से जान जा सकती है।", "ઝેરી કેમિકલ! શ્વાસમાં લેવાથી મૃત્યુ થઈ શકે છે.")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Never deface, cover, or obstruct safety signs with posters or bags.", "सुरक्षा संकेतों को पोस्टरों या बैगों से कभी न ढकें और न ही नुकसान पहुंचाएं।", "સલામતી ચિહ્નો પર પોસ્ટર ચોંટાડી કે બેગ મૂકી ઢાંકશો નહીં."),
            LocalizedText("Treat every yellow Warning sign with utmost seriousness and keep safe distance.", "प्रत्येक पीले चेतावनी संकेत को गंभीरता से लें और सुरक्षित दूरी बनाए रखें।", "પીળા ચેતવણી સંકેતોને ગંભીરતાથી લઈ સુરક્ષિત અંતર જાળવો."),
            LocalizedText("Wear mandatory PPE before entering high-risk electrical or server zones.", "विद्युत या सर्वर कक्ष में जाने से पहले अनिवार्य पीपीई अवश्य पहनें।", "સર્વર રૂમમાં જતાં પહેલાં જરૂરી પીપીઈ સાધનો પહેરો."),
            LocalizedText("Ensure emergency exit routes and doorways remain completely unblocked.", "सुनिश्चित करें कि आपातकालीन निकास मार्ग हमेशा पूरी तरह खुले रहें।", "ખાતરી કરો કે ઈમરજન્સી એક્ઝિટના રસ્તા હંમેશા ખુલ્લા રહે."),
            LocalizedText("Report missing, torn, or damaged safety placards to the lab instructor immediately.", "फटे या गायब सुरक्षा संकेतों की सूचना तुरंत अपने शिक्षक को दें।", "ક્ષતિગ્રસ્ત કે ગાયબ ચિહ્નો અંગે ઇન્સ્ટ્રક્ટરને તાત્કાલિક જાણ કરો.")
        ),
        result = LocalizedText(
            en = "Successfully identified and documented 26 standard safety symbols spanning all six major classifications (Warning, Mandatory, Prohibition, Emergency Rescue, Fire Safety, and GHS Hazard Symbols) and verified their practical application in the COPA laboratory.",
            hi = "सभी छह प्रमुख श्रेणियों (चेतावनी, अनिवार्य, निषेध, आपातकालीन बचाव, अग्नि सुरक्षा और GHS खतरा) के 26 मानक सुरक्षा प्रतीकों की सफलतापूर्वक पहचान की और लैब में उनके अनुप्रयोग का दस्तावेजीकरण किया।",
            gu = "તમામ છ મુખ્ય વર્ગો (ચેતવણી, ફરજિયાત, નિષેધ, ઈમરજન્સી બચાવ, ફાયર સેફ્ટી અને GHS જોખમ) ના 26 પ્રમાણિત સલામતી પ્રતીકોની સફળતાપૂર્વક ઓળખ કરી અવલોકન નોંધ તૈયાર કરી."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(
                id = 1,
                question = LocalizedText(
                    en = "What are the geometric shapes and background colors for Warning vs Prohibition signs?",
                    hi = "चेतावनी और निषेध संकेतों के ज्यामितीय आकार और पृष्ठभूमि के रंग क्या हैं?",
                    gu = "ચેતવણી અને નિષેધ સંકેતોના આકાર અને બેકગ્રાઉન્ડ રંગો કયા હોય છે?"
                ),
                answer = LocalizedText(
                    en = "A Warning sign is an equilateral triangle with a yellow background and black border/symbol. A Prohibition sign is a circle with a white background, red circular band, and a 45° diagonal slash across a black symbol.",
                    hi = "चेतावनी संकेत पीली पृष्ठभूमि और काली सीमा वाला त्रिकोण होता है। निषेध संकेत सफेद पृष्ठभूमि, लाल बॉर्डर और 45° तिरछी रेखा वाला वृत्त होता है।",
                    gu = "ચેતવણી સંકેત પીળા બેકગ્રાઉન્ડવાળો ત્રિકોણ હોય છે. નિષેધ સંકેત સફેદ બેકગ્રાઉન્ડ, લાલ બોર્ડર અને 45° ત્રાંસી લીટીવાળું વર્તુળ હોય છે."
                )
            ),
            PracticalVivaQuestion(
                id = 2,
                question = LocalizedText(
                    en = "What does a Mandatory safety sign signify and what is its color code?",
                    hi = "अनिवार्य सुरक्षा संकेत क्या दर्शाता है और इसका रंग कोड क्या है?",
                    gu = "ફરજિયાત સુરક્ષા સંકેત શું દર્શાવે છે અને તેનો કલર કોડ શું છે?"
                ),
                answer = LocalizedText(
                    en = "A Mandatory sign signifies an obligatory protective action that MUST be obeyed (e.g. Wear Safety Shoes). It has a circular shape with a solid blue background and white symbol.",
                    hi = "अनिवार्य संकेत एक ऐसी सुरक्षा कार्रवाई दर्शाता है जिसका पालन करना अनिवार्य है। इसका आकार वृत्त, पृष्ठभूमि नीली और प्रतीक सफेद होता है।",
                    gu = "ફરજિયાત સંકેત એવું સુરક્ષા પગલું દર્શાવે છે જેનું પાલન કરવું ફરજિયાત છે. તેનો આકાર ગોળ, બેકગ્રાઉન્ડ વાદળી અને ચિહ્ન સફેદ હોય છે."
                )
            ),
            PracticalVivaQuestion(
                id = 3,
                question = LocalizedText(
                    en = "What is the difference between Green emergency signs and Red fire safety signs?",
                    hi = "हरे आपातकालीन संकेतों और लाल अग्नि सुरक्षा संकेतों में क्या अंतर है?",
                    gu = "લીલા ઈમરજન્સી સંકેતો અને લાલ ફાયર સેફ્ટી સંકેતોમાં શું ભેદ છે?"
                ),
                answer = LocalizedText(
                    en = "Green signs indicate safe conditions, first aid equipment, and emergency escape routes (e.g., Emergency Exit). Red signs indicate fire fighting equipment locations and alarm points (e.g., Fire Extinguisher, Fire Alarm Call Point).",
                    hi = "हरे संकेत सुरक्षित स्थिति, प्राथमिक चिकित्सा और बचाव निकास मार्ग दर्शाते हैं। लाल संकेत अग्निशामक उपकरणों और अलार्म स्विच का स्थान दर्शाते हैं।",
                    gu = "લીલા સંકેતો સલામત સ્થિતિ, પ્રાથમિક સારવાર અને બહાર નીકળવાનો માર્ગ દર્શાવે છે. લાલ સંકેતો અગ્નિશામક સાધનો અને ફાયર એલાર્મ દર્શાવે છે."
                )
            ),
            PracticalVivaQuestion(
                id = 4,
                question = LocalizedText(
                    en = "What does the GHS skull and crossbones symbol represent?",
                    hi = "GHS खोपड़ी और हड्डियों (Skull and crossbones) का प्रतीक क्या दर्शाता है?",
                    gu = "GHS ખોપરી અને ક્રોસ હાડકાંનું પ્રતીક શું દર્શાવે છે?"
                ),
                answer = LocalizedText(
                    en = "It indicates Acute Toxicity (Cat 1–3). Exposure, ingestion, or inhalation of even minute quantities of the chemical can cause severe poisoning or rapid fatality.",
                    hi = "यह अत्यधिक विषैले पदार्थ (Toxic) को दर्शाता है। इस रसायन को सूंघने या निगलने से गंभीर जहर फैल सकता है या मृत्यु हो सकती है।",
                    gu = "તે અત્યંત ઝેરી પદાર્થ દર્શાવે છે. થોડી માત્રામાં પણ શ્વાસમાં લેવાથી કે ગળવાથી જીવલેણ ઝેર ચડી શકે છે."
                )
            ),
            PracticalVivaQuestion(
                id = 5,
                question = LocalizedText(
                    en = "Why are safety symbols designed with pictograms rather than plain text sentences?",
                    hi = "सुरक्षा संकेतों को सादे पाठ वाक्यों के बजाय चित्रों (पिक्टोग्राम) के साथ क्यों डिजाइन किया जाता है?",
                    gu = "સલામતી સંકેતો લખાણના બદલે ચિત્રો સાથે કેમ બનાવવામાં આવે છે?"
                ),
                answer = LocalizedText(
                    en = "Pictograms communicate critical warnings across all languages, literacy levels, and from long distances within fractions of a second during fast-moving emergencies.",
                    hi = "चित्र भाषा और साक्षरता की बाधाओं के बिना, दूर से भी और आपातकाल के दौरान सेकंड के एक हिस्से में तुरंत खतरे का संदेश देते हैं।",
                    gu = "ચિત્રો કોઈપણ ભાષા કે અભણ વ્યક્તિને પણ દૂરથી અને કટોકટીમાં સેકન્ડના હજારમા ભાગમાં ખતરો સમજાવી દે છે."
                )
            ),
            PracticalVivaQuestion(
                id = 6,
                question = LocalizedText(
                    en = "What is the ISO standard that governs safety signs worldwide?",
                    hi = "दुनिया भर में सुरक्षा संकेतों को नियंत्रित करने वाला आईएसओ मानक कौन सा है?",
                    gu = "વિશ્વભરમાં સલામતી સંકેતોનું નિયમન કરતો ISO સ્ટાન્ડર્ડ કયો છે?"
                ),
                answer = LocalizedText(
                    en = "ISO 7010: Graphical symbols — Safety colours and safety signs — Registered safety signs.",
                    hi = "आईएसओ 7010 (ISO 7010: ग्राफिकल सिम्बल्स — सेफ्टी कलर्स एंड सेफ्टी साइन्स)।",
                    gu = "ISO 7010 (આંતરરાષ્ટ્રીય સલામતી સંકેતો અને રંગોનો સ્ટાન્ડર્ડ)."
                )
            )
        ),
        importantPoints = listOf(
            LocalizedText("Yellow Triangle = CAUTION & HAZARD; act with alert vigilance.", "पीला त्रिकोण = सावधानी और खतरा; सतर्कता से काम लें।", "પીળો ત્રિકોણ = સાવધાની અને જોખમ; સાવચેતીથી કામ લો."),
            LocalizedText("Blue Circle = MANDATORY; you MUST wear specified protective equipment.", "नीला वृत्त = अनिवार्य; आपको निर्दिष्ट सुरक्षा गियर पहनना ही होगा।", "વાદળી વર્તુળ = ફરજિયાત; નક્કી કરેલા સેફ્ટી સાધનો પહેરવા જ પડે."),
            LocalizedText("Red Circle with Slash = PROHIBITION; you MUST NOT perform this action.", "लाल वृत्त तिरछी रेखा = निषेध; यह कार्य कतई न करें।", "લાલ વર્તુળ ત્રાંસી લીટી = મનાઈ; આ કામ ક્યારેય ન કરવું."),
            LocalizedText("Green Square/Rectangle = EMERGENCY RESCUE & ESCAPE; safe path to follow.", "हरा वर्ग/आयत = आपातकालीन बचाव और निकास; सुरक्षित रास्ता।", "લીલો ચોરસ/લંબચોરસ = ઈમરજન્સી બચાવ અને સલામત રસ્તો."),
            LocalizedText("Red Square = FIRE SAFETY; indicates extinguishers and alarm levers.", "लाल वर्ग = अग्नि सुरक्षा; अग्निशामक और अलार्म स्विच।", "લાલ ચોરસ = ફાયર સેફ્ટી; અગ્નિશામક અને ફાયર સ્વીચ.")
        )
    )

    val topic3 = PracticalTopic(
        id = 3,
        topicNumber = "Topic 3",
        title = LocalizedText(
            en = "Practice Safe Methods of Fire Fighting in Case of Electrical Fire",
            hi = "Practice Safe Methods of Fire Fighting in Case of Electrical Fire (विद्युत आग पर सुरक्षित अग्निशमन)",
            gu = "Practice Safe Methods of Fire Fighting in Case of Electrical Fire (ઇલેક્ટ્રિકલ આગ પર સલામત અગ્નિશમન)"
        ),
        shortDescription = LocalizedText(
            en = "Electrical fire safety protocol, emergency evacuation sequence, critical Do's & Don'ts, and why water must never be used.",
            hi = "विद्युत आग सुरक्षा प्रोटोकॉल, आपातकालीन निकास अनुक्रम, महत्वपूर्ण क्या करें और क्या न करें, और पानी का उपयोग क्यों वर्जित है।",
            gu = "ઇલેક્ટ્રિકલ આગ સુરક્ષા પ્રોટોકોલ, કટોકટીમાં બહાર નીકળવાનો ક્રમ, શું કરવું અને શું ન કરવું, તેમજ પાણી કેમ ક્યારેય ન વાપરવું."
        ),
        aim = LocalizedText(
            en = "To learn and practice standard emergency operating procedures during an electrical fire in a computer lab, understand proper fire extinguisher selection, implement rapid evacuation, and apply critical fire safety Do's and Don'ts.",
            hi = "कंप्यूटर लैब में बिजली की आग के दौरान मानक आपातकालीन प्रक्रियाओं को सीखना और अभ्यास करना, सही अग्निशामक का चयन समझना, त्वरित निकासी करना और अग्नि सुरक्षा के क्या करें और क्या न करें का पालन करना।",
            gu = "કોમ્પ્યુટર લેબમાં ઇલેક્ટ્રિકલ આગ વખતે સ્ટાન્ડર્ડ ઈમરજન્સી પ્રક્રિયા શીખવી, યોગ્ય અગ્નિશામકની પસંદગી સમજવી, ઝડપી બહાર નીકળવું અને શું કરવું-ન કરવું તે જાણવું."
        ),
        learningObjectives = listOf(
            LocalizedText(
                en = "Execute the 4-step emergency sequence: 1. Raise Alarm, 2. Evacuate, 3. Inform Instructor/Services, 4. NEVER use water.",
                hi = "4-चरणीय आपातकालीन क्रम का पालन: 1. अलार्म बजाएं, 2. तुरंत बाहर निकलें, 3. शिक्षक/दमकल को सूचित करें, 4. पानी कभी न डालें।",
                gu = "4-પગલાંની ઈમરજન્સી પ્રક્રિયા: 1. એલાર્મ વગાડો, 2. બહાર નીકળો, 3. ઇન્સ્ટ્રક્ટર/ફાયર બ્રિગેડને જણાવો, 4. પાણી ક્યારેય ન વાપરો."
            ),
            LocalizedText(
                en = "Understand why water conducts electricity and produces fatal electric shock when sprayed onto energized circuits.",
                hi = "समझें कि पानी बिजली का सुचालक क्यों है और चालू सर्किट पर डालने से जानलेवा करंट क्यों लगता है।",
                gu = "સમજો કે પાણી વીજળીનું સુવાહક હોવાથી ચાલુ વાયરો પર નાખવાથી જીવલેણ શોક કેમ લાગે છે."
            ),
            LocalizedText(
                en = "Identify non-conductive extinguishing agents: Carbon Dioxide (CO2) and Dry Chemical Powder.",
                hi = "अचालक अग्निशामकों की पहचान करें: कार्बन डाइऑक्साइड (CO2) और ड्राई केमिकल पाउडर।",
                gu = "અવાહક અગ્નિશામકો ઓળખો: કાર્બન ડાયોક્સાઇડ (CO2) અને ડ્રાય કેમિકલ પાવડર."
            ),
            LocalizedText(
                en = "Memorize essential Fire Safety Do's (cut power, follow exit, stay calm) and Don'ts (don't touch live parts, don't use water, don't panic).",
                hi = "अग्नि सुरक्षा के 'क्या करें' और 'क्या न करें' के आवश्यक नियमों को याद करना।",
                gu = "ફાયર સેફ્ટીના 'શું કરવું' અને 'શું ન કરવું' ના નિયમો યાદ રાખવા."
            ),
            LocalizedText(
                en = "Locate emergency assembly points and demonstrate orderly evacuation drills.",
                hi = "आपातकालीन सभा स्थलों की पहचान करना और व्यवस्थित निकास अभ्यास करना।",
                gu = "ઈમરજન્સી એસેમ્બલી પોઇન્ટ્સ શોધવા અને સુરક્ષિત બહાર નીકળવાની મોકડ્રીલ કરવી."
            )
        ),
        requirements = listOf(
            LocalizedText("COPA Computer Lab with simulated fire emergency alarm sounder", "सिम्युलेटेड फायर अलार्म युक्त कोपा कंप्यूटर लैब", "મોક ફાયર એલાર્મ ધરાવતી કોપા લેબ"),
            LocalizedText("Wall-mounted CO2 (Carbon Dioxide) and Dry Powder Fire Extinguishers (Decommissioned/Training units)", "दीवार पर लगे CO2 और ड्राई पाउडर अग्निशामक (प्रशिक्षण इकाइयां)", "ટ્રેનિંગ માટેના CO2 અને ડ્રાય પાવડર અગ્નિશામકો"),
            LocalizedText("Manual Call Point (MCP) break-glass mock unit", "मैनुअल कॉल पॉइंट (एमसीपी) ब्रेक-ग्लास मॉक यूनिट", "મેન્યુઅલ કોલ પોઇન્ટ (MCP) મોક યુનિટ"),
            LocalizedText("Laboratory Evacuation Floor Plan Blueprint", "प्रयोगशाला निकास मंजिल योजना ब्लूप्रिंट", "લેબ બહાર નીકળવાનો ફ્લોર પ્લાન")
        ),
        introduction = LocalizedText(
            en = "Electrical fires present unique, life-threatening hazards in computer laboratories due to the presence of energized wiring, high current switchgear, plastic casings, and circuit boards. Unlike common fires involving wood or paper, water must NEVER be used on electrical fires, as water is an electrical conductor that transmits lethal electric currents directly to the operator. Rapid action, immediate power isolation, calm evacuation, and deployment of specialized CO2 or Dry Chemical Powder extinguishers are mandatory.",
            hi = "कंप्यूटर प्रयोगशालाओं में बिजली के तारों, हाई करंट स्विचबोर्ड और प्लास्टिक घटकों के कारण बिजली की आग अत्यधिक जानलेवा खतरा पैदा करती है। लकड़ी या कागज की आग के विपरीत, बिजली की आग पर पानी का उपयोग कतई नहीं किया जा सकता, क्योंकि पानी बिजली का सुचालक है जो सीधा जानलेवा झटका देता है। केवल CO2 या ड्राई पाउडर अग्निशामक ही प्रयुक्त किए जाने चाहिए।",
            gu = "કોમ્પ્યુટર લેબમાં જીવંત વાયરો, સ્વીચબોર્ડ અને પ્લાસ્ટિકના કારણે ઇલેક્ટ્રિકલ આગ અત્યંત જોખમી હોય છે. સામાન્ય આગથી વિપરીત, ઇલેક્ટ્રિકલ આગ પર પાણી ક્યારેય ન વાપરવું, કેમ કે પાણી વીજળીનું વાહક હોવાથી સ્પ્રે કરનારને જીવલેણ શોક લાગી શકે છે. ફક્ત CO2 કે ડ્રાય પાવડર જ વપરાય છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. The 4-Step Emergency Action Protocol", "1. 4-चरणीय आपातकालीन कार्रवाई प्रोटोकॉल", "1. 4-પગલાંની ઈમરજન્સી એક્શન પ્રક્રિયા"),
                content = LocalizedText(
                    en = "Whenever smoke, burning plastic odor, sparking, or fire is observed in the lab, immediately execute these four steps:",
                    hi = "जब भी लैब में धुआं, जलते प्लास्टिक की गंध, चिंगारी या आग दिखे, तो तुरंत इन चार चरणों का पालन करें:",
                    gu = "જ્યારે પણ લેબમાં ધુમાડો, પ્લાસ્ટિક બળવાની વાસ, તણખા કે આગ દેખાય ત્યારે તરત આ ચાર પગલાં અનુસરો:"
                ),
                bulletPoints = listOf(
                    LocalizedText("🚨 Step 1: Raise the Alarm: Shout 'FIRE! FIRE!' loudly and press the Manual Call Point (break-glass fire alarm switch).", "🚨 चरण 1: अलार्म बजाएं: जोर से 'आग! आग!' चिल्लाएं और फायर अलार्म का कांच तोड़कर बटन दबाएं।", "🚨 પગલું 1: એલાર્મ વગાડો: મોટેથી 'આગ! આગ!' બૂમ પાડો અને ફાયર એલાર્મનું બટન દબાવો."),
                    LocalizedText("🏃 Step 2: Move Away and Evacuate: Stop work immediately, leave personal belongings, walk briskly via exit routes toward the Assembly Point.", "🏃 चरण 2: तुरंत बाहर निकलें: काम छोड़ें, सामान वहीं रहने दें અને શાંતિથી બહાર નીકળી એસેમ્બલી પોઇન્ટ પર જાઓ।", "🏃 પગલું 2: બહાર નીકળો: તાત્કાલિક સામાન મૂકી શાંતિથી બહાર નીકળી એસેમ્બલી પોઇન્ટ પર પહોંચો."),
                    LocalizedText("📞 Step 3: Inform Instructor or Emergency Services: Notify trade instructor, campus security, and dial Fire Control Room (101 or 112).", "📞 चरण 3: शिक्षक या आपातकालीन सेवाओं को सूचित करें: शिक्षक, सुरक्षा गार्ड को बताएं और 101/112 डायल करें।", "📞 પગલું 3: ઇન્સ્ટ્રક્ટર/ફાયર બ્રિગેડને જણાવો: તાત્કાલિક ઇન્સ્ટ્રક્ટરને કહો અને 101 કે 112 પર કોલ કરો."),
                    LocalizedText("🚫 Step 4: NEVER Use Water on Electrical Fire: Spraying water creates an electrical circuit back to you, causing instantaneous electrocution.", "🚫 चरण 4: बिजली की आग पर पानी कभी न डालें: पानी डालने से बिजली का करंट आप तक पहुंच जाएगा और जान जा सकती है।", "🚫 પગલું 4: પાણી ક્યારેય ન વાપરવું: પાણી છાંટવાથી વીજળીનો કરંટ તમારા સુધી આવીને જીવલેણ આંચકો આપે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/fire_safety.png",
                imageCaption = LocalizedText(
                    en = "Electrical Fire Safety Protocol and Lab Emergency Response Visual Guide",
                    hi = "विद्युत अग्नि सुरक्षा प्रोटोकॉल एवं लैब आपातकालीन प्रतिक्रिया मार्गदर्शिका",
                    gu = "ઇલેક્ટ્રિકલ ફાયર સેફ્ટી પ્રોટોકોલ અને લેબ કટોકટી પ્રતિભાવ માર્ગદર્શિકા"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Fire Safety DO's (Mandatory Best Practices)", "2. अग्नि सुरक्षा में क्या करें (DO's)", "2. ફાયર સેફ્ટીમાં શું કરવું (DO's)"),
                content = LocalizedText(
                    en = "Critical proactive actions that safeguard life and property:",
                    hi = "महत्वपूर्ण सक्रिय कदम जो जीवन और संपत्ति की रक्षा करते हैं:",
                    gu = "જીવન અને સંપત્તિ બચાવવા માટેના અત્યંત મહત્વપૂર્ણ પગલાં:"
                ),
                bulletPoints = listOf(
                    LocalizedText("✅ DO cut off main power if safe to do so: Hit the Emergency Power Off (EPO) mushroom switch.", "✅ मुख्य बिजली काटें: यदि सुरक्षित हो तो तुरंत इमरजेंसी पावर ऑफ (EPO) स्विच दबाएं।", "✅ મુખ્ય પાવર કાપો: જો સલામત હોય તો તરત ઇમરજન્સી પાવર ઓફ (EPO) સ્વીચ દબાવો."),
                    LocalizedText("✅ DO know the exact location of fire extinguishers and emergency exit doorways.", "✅ अग्निशामक यंत्रों और आपातकालीन निकास द्वारों का सटीक स्थान याद रखें।", "✅ અગ્નિશામકો અને ઈમરજન્સી દરવાજાનું સ્થાન હંમેશા યાદ રાખો."),
                    LocalizedText("✅ DO use ONLY Class C / Electrical-rated extinguishers: Carbon Dioxide (CO2) or Dry Powder.", "✅ केवल विद्युत-रेटेड अग्निशामक का उपयोग करें: CO2 या ड्राई केमिकल पाउडर।", "✅ માત્ર ઇલેક્ટ્રિકલ રેટિંગવાળા અગ્નિશામક જ વાપરો: CO2 અથવા ડ્રાય પાવડર."),
                    LocalizedText("✅ DO crawl low under smoke if escaping through a smoke-filled corridor.", "✅ धुएं से भरे रास्ते से निकलते समय झुककर (रेंगते हुए) आगे बढ़ें क्योंकि शुद्ध हवा नीचे होती है।", "✅ ધુમાડો હોય તો નમીને નીચે ચાલો કારણ કે શુદ્ધ હવા નીચે હોય છે."),
                    LocalizedText("✅ DO stay completely calm and support classmates without pushing or stampeding.", "✅ शांत रहें और बिना धक्का-मुक्की किए सहपाठियों की सुरक्षित निकासी में सहयोग करें।", "✅ શાંત રહો અને દોડાદોડી કે ધક્કામુક્કી કર્યા વગર શાંતિથી બહાર નીકળો.")
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Fire Safety DON'Ts (Critical Hazards to Avoid)", "3. अग्नि सुरक्षा में क्या न करें (DON'Ts)", "3. ફાયર સેફ્ટીમાં શું ન કરવું (DON'Ts)"),
                content = LocalizedText(
                    en = "Actions that can cause fatal injuries or exacerbate the blaze:",
                    hi = "वे गलतियां जो जानलेवा साबित हो सकती हैं या आग को भड़का सकती हैं:",
                    gu = "તે ભૂલો જેનાથી જીવ જઈ શકે છે અથવા આગ ભડકી શકે છે:"
                ),
                bulletPoints = listOf(
                    LocalizedText("❌ DON'T touch live electrical equipment, charred wires, or metal conduits.", "❌ बिजली के चालू उपकरणों, जले हुए तारों या धातु के पाइपों को न छुएं।", "❌ ચાલુ ઇલેક્ટ્રિકલ સાધનો, બળેલા વાયર કે ધાતુના પાઈપને અડકશો નહીં."),
                    LocalizedText("❌ DON'T use water or foam fire extinguishers on electrical or electronic equipment.", "❌ बिजली या इलेक्ट्रॉनिक उपकरणों पर पानी या फोम वाले अग्निशामक कभी न चलाएं।", "❌ ઇલેક્ટ્રિકલ ઉપકરણો પર પાણી કે ફીણવાળા અગ્નિશામક ક્યારેય ન વાપરો."),
                    LocalizedText("❌ DON'T panic, scream, or run wildly, which leads to crowd stampedes and injuries.", "❌ घबराएं नहीं, चीखें नहीं और पागलों की तरह न दौड़ें जिससे भगदड़ न मचे।", "❌ ગભરાઈને બૂમાબૂમ કે દોડાદોડી ન કરો જેથી નાસભાગ ન થાય."),
                    LocalizedText("❌ DON'T block exit pathways, doors, or access corridors with chairs or bags.", "❌ कुर्सियों या बैग से निकास द्वारों या गलियारों को कभी बाधित न करें।", "❌ ખુરશી કે બેગ મૂકીને બહાર નીકળવાના રસ્તા બ્લોક ન કરો."),
                    LocalizedText("❌ DON'T ignore burning plastic smells or electrical sparking; report immediately.", "❌ जलते प्लास्टिक की गंध या चिंगारी को कभी नजरअंदाज न करें; तुरंत रिपोर्ट करें।", "❌ પ્લાસ્ટિક બળવાની ગંધ કે તણખાને અવગણશો નહીં; તાત્કાલિક જાણ કરો."),
                    LocalizedText("❌ DON'T re-enter a burning building until officially cleared by Fire Brigade officers.", "❌ जब तक फायर ब्रिगेड अधिकारी अनुमति न दें, जलती इमारत में दोबारा न जाएं।", "❌ ફાયર બ્રિગેડ મંજૂરી ન આપે ત્યાં સુધી સળગતી ઇમારતમાં પાછા ન જાવ.")
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(
                stepNumber = 1,
                actionTitle = LocalizedText("Detect Hazard & Sound Alarm", "खतरे की पहचान करें और अलार्म बजाएं", "જોખમ ઓળખો અને એલાર્મ વગાડો"),
                description = LocalizedText(
                    en = "At the first sign of electrical arcing, popping sounds, smoke, or fire from a computer or switchboard, shout 'FIRE!' to alert everyone in the lab. Activate the Manual Call Point.",
                    hi = "कंप्यूटर या स्विचबोर्ड से चिंगारी, धुआं या आग का पहला संकेत मिलते ही जोर से 'आग!' चिल्लाएं और अलार्म स्विच सक्रिय करें।",
                    gu = "કોમ્પ્યુટર કે સ્વીચબોર્ડમાંથી ધુમાડો કે તણખા દેખાય ત્યારે તરત 'આગ!' બૂમ પાડી મેન્યુઅલ કોલ પોઇન્ટ દબાવો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 2,
                actionTitle = LocalizedText("Isolate Electrical Mains (If Safe)", "मुख्य बिजली काटें (यदि सुरक्षित हो)", "મુખ્ય વીજળી બંધ કરો (જો સલામત હોય)"),
                description = LocalizedText(
                    en = "If the main EPO switch or breaker panel is within safe reach away from flames, slap down the red mushroom EPO switch to de-energize all circuits.",
                    hi = "यदि मुख्य ईपीओ स्विच आग से दूर और सुरक्षित दूरी पर है, तो तुरंत लाल ईपीओ बटन दबाकर पूरी लैब की बिजली बंद करें।",
                    gu = "જો EPO સ્વીચ આગથી દૂર હોય તો તાત્કાલિક લાલ બટન દબાવી સમગ્ર લેબનો પાવર બંધ કરો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 3,
                actionTitle = LocalizedText("Select Appropriate Extinguisher", "सही अग्निशामक का चयन करें", "યોગ્ય અગ્નિશામક પસંદ કરો"),
                description = LocalizedText(
                    en = "Select a Carbon Dioxide (CO2 - Black band) or Dry Powder (Blue band) extinguisher. Verify pressure gauge is in the green zone. NEVER touch a Water or Foam unit.",
                    hi = "कार्बन डाइऑक्साइड (CO2 - काली पट्टी) या ड्राई पाउडर (नीली पट्टी) अग्निशामक चुनें। पानी या फोम वाले यंत्र को हाथ न लगाएं।",
                    gu = "CO2 (કાળી પટ્ટી) અથવા ડ્રાય પાવડર (વાદળી પટ્ટી) પસંદ કરો. પાણી કે ફોમ અગ્નિશામકને સ્પર્શ પણ ન કરો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 4,
                actionTitle = LocalizedText("Evacuate to Open Assembly Point", "खुले सभा स्थल की ओर निकलें", "ખુલ્લા એસેમ્બલી પોઇન્ટ તરફ જાઓ"),
                description = LocalizedText(
                    en = "Follow green exit signage, keep hands free, proceed down stairwells (never use elevators), and assemble at the designated open ground. Instructor conducts head-count roll call.",
                    hi = "हरे निकास संकेतों का पालन करें, सीढ़ियों से नीचे जाएं (लिफ्ट का उपयोग न करें) और खुले मैदान में एकत्र हों। शिक्षक उपस्थिति दर्ज करते हैं।",
                    gu = "લીલા સંકેતો અનુસરી સીડીઓ દ્વારા નીચે ઉતરો (લિફ્ટ વાપરશો નહીં) અને ખુલ્લા મેદાનમાં એકત્ર થાઓ જ્યાં હાજરી લેવાશે."
                )
            )
        ),
        imageAssetPath = "file:///android_asset/practical/ch1/ch1_t3_fire_triangle_protocol.jpg",
        imageCaption = LocalizedText(
            en = "Fire Triangle (Heat, Fuel, Oxygen) & 4-Step Electrical Fire Emergency Protocol",
            hi = "अग्नि त्रिभुज (ऊष्मा, ईंधन, ऑक्सीजन) एवं 4-चरणीय विद्युत आग आपातकालीन प्रोटोकॉल",
            gu = "ફાયર ટ્રાયેંગલ (ગરમી, બળતણ, ઓક્સિજન) અને 4-પગલાંનો ઇલેક્ટ્રિકલ ફાયર પ્રોટોકોલ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText(
                en = "Observation Table: Electrical Fire Emergency Action Log",
                hi = "अवलोकन तालिका: विद्युत आग आपातकालीन कार्रवाई लॉग",
                gu = "અવલોકન કોષ્ટક: ઇલેક્ટ્રિકલ આગ ઈમરજન્સી એક્શન લોગ"
            ),
            headers = listOf(
                LocalizedText("Stage", "चरण", "તબક્કો"),
                LocalizedText("Trigger Condition", "स्थिति / संकेत", "પરિસ્થિતિ / ટ્રિગર"),
                LocalizedText("Mandatory Immediate Action", "अनिवार्य तत्काल कार्रवाई", "ફરજિયાત ત્વરિત પગલું"),
                LocalizedText("Extinguishing Agent Allowed", "अनुमत अग्निशामक", "માન્ય અગ્નિશામક"),
                LocalizedText("Fatal Hazard Prohibited", "घातक गलती (सख्त वर्जित)", "જીવલેણ ભૂલ (સખત મનાઈ)")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Phase 1: Detection", "चरण 1: पहचान", "તબક્કો 1: ઓળખ"),
                    LocalizedText("Burning plastic smell / smoke from CPU", "सीपीयू से जलते प्लास्टिक की गंध या धुआं", "સીપીયુમાંથી પ્લાસ્ટિક બળવાની વાસ/ધુમાડો"),
                    LocalizedText("Sound alarm, shout 'Fire', press EPO mushroom switch", "अलार्म बजाएं, 'आग' चिल्लाएं, ईपीओ स्विच दबाएं", "એલાર્મ વગાડો, 'આગ' બૂમ પાડો, EPO દબાવો"),
                    LocalizedText("None required yet (Evacuate first)", "अभी किसी यंत्र की आवश्यकता नहीं (पहले बाहर निकलें)", "કોઈ સાધન નહિ (પહેલાં બહાર નીકળો)"),
                    LocalizedText("Do NOT ignore smell or stay seated", "गंध को नजरअंदाज न करें या बैठे न रहें", "ગંધને અવગણી બેસી ન રહો")
                ),
                listOf(
                    LocalizedText("Phase 2: Power Cut", "चरण 2: बिजली बंद", "તબક્કો 2: પાવર કટ"),
                    LocalizedText("Flames licking workstation or switchboard", "वर्कस्टेशन या स्विचबोर्ड पर आग की लपटें", "સ્વીચબોર્ડ પર આગની જ્વાળાઓ"),
                    LocalizedText("Trip lab Main Circuit Breaker (MCB/ELCB) safely", "लैब के मुख्य ब्रेकर (MCB/ELCB) को सुरक्षित रूप से ट्रिप करें", "લેબના મુખ્ય MCB/ELCB ટ્રીપ કરો"),
                    LocalizedText("CO2 (Carbon Dioxide) / Dry Powder ONLY", "केवल CO2 या ड्राई पाउडर", "ફક્ત CO2 કે ડ્રાય પાવડર"),
                    LocalizedText("NEVER spray WATER or FOAM on live wiring", "चालू तारों पर कभी पानी या फोम न डालें", "જીવંત વાયરો પર ક્યારેય પાણી ન છાંટવું")
                ),
                listOf(
                    LocalizedText("Phase 3: Evacuation", "चरण 3: सुरक्षित निकास", "તબક્કો 3: બહાર નીકળવું"),
                    LocalizedText("Fire spreading, heavy smoke accumulation", "आग फैलना और घना धुआं जमा होना", "આગ ફેલાવી અને ધુમાડો ભરાવો"),
                    LocalizedText("Walk briskly via marked fire exit doors to assembly zone", "निकास द्वारों से तेजी से चलकर सुरक्षित मैदान में जाएं", "ફાયર એક્ઝિટ દ્વારા ખુલ્લા ગ્રાઉન્ડમાં પહોંચો"),
                    LocalizedText("Fire Brigade deployment (Call 101/112)", "दमकल द्वारा उपयोग (101/112 पर कॉल करें)", "ફાયર બ્રિગેડની કામગીરી (101/112)"),
                    LocalizedText("Do NOT run back inside for phone or bag", "फोन या बैग के लिए वापस अंदर न भागें", "ફોન કે બેગ માટે અંદર પાછા ન દોડો")
                ),
                listOf(
                    LocalizedText("Phase 4: Roll Call", "चरण 4: उपस्थिति जांच", "તબક્કો 4: હાજરી"),
                    LocalizedText("All trainees gathered at Outdoor Assembly Point", "सभी छात्र खुले मैदान में एकत्रित", "બધા તાલીમાર્થીઓ મેદાનમાં એકઠા"),
                    LocalizedText("Conduct roll call headcount and report to authorities", "उपस्थिति दर्ज करें और अधिकारियों को रिपोर्ट करें", "હાજરી ગણી અધિકારીઓને રિપોર્ટ કરો"),
                    LocalizedText("Authorized Firefighters only", "केवल अधिकृत अग्निशामक कर्मी", "માત્ર અધિકૃત ફાયરફાઇટર્સ"),
                    LocalizedText("Do NOT disperse before roll call is completed", "उपस्थिति पूरी होने से पहले कहीं न जाएं", "હાજરી પૂરી થયા પહેલાં વિખેરાશો નહીં")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Remember: Human life is always paramount; never risk your life to save computer equipment.", "याद रखें: मानव जीवन हमेशा सर्वोपरि है; कंप्यूटर बचाने के लिए कभी अपनी जान जोखिम में न डालें।", "યાદ રાખો: માનવ જીવન સર્વોપરી છે; કોમ્પ્યુટર બચાવવા ક્યારેય જીવ જોખમમાં ન મૂકો."),
            LocalizedText("NEVER use Water or Foam on an electrical fire under any circumstances.", "किसी भी परिस्थिति में बिजली की आग पर पानी या फोम का प्रयोग कभी न करें।", "કોઈપણ સંજોગોમાં ઇલેક્ટ્રિકલ આગ પર પાણી કે ફીણ વાપરશો નહીં."),
            LocalizedText("Always maintain an unobstructed escape route behind your back when operating an extinguisher.", "अग्निशामक चलाते समय हमेशा अपनी पीठ के पीछे खुला निकास रास्ता रखें।", "અગ્નિશામક વાપરતી વખતે તમારી પાછળ બહાર નીકળવાનો ખુલ્લો રસ્તો રાખો."),
            LocalizedText("If the fire is taller than you or spreading rapidly, evacuate immediately.", "यदि आग आपके कद से बड़ी हो या तेजी से फैल रही हो, तो तुरंत बाहर निकलें।", "જો આગ તમારા કદ કરતાં મોટી હોય કે ઝડપથી ફેલાતી હોય તો તરત બહાર નીકળો."),
            LocalizedText("Do not inhale toxic fumes produced by burning plastics, PVC insulation, and motherboards.", "जलते प्लास्टिक, पीवीसी तारों और मदरबोर्ड से निकलने वाले जहरीले धुएं से बचें।", "બળતા પ્લાસ્ટિક અને વાયરના ઝેરી ધુમાડાથી બચવા મોં ઢાંકો.")
        ),
        result = LocalizedText(
            en = "Successfully demonstrated the correct 4-step emergency fire fighting sequence, identified why water must never be used on electrical fires, mastered the essential Fire Safety Do's and Don'ts, and executed an evacuation drill to the designated assembly point.",
            hi = "बिजली की आग पर सही 4-चरणीय आपातकालीन अग्निशमन क्रम का सफलतापूर्वक प्रदर्शन किया, समझा कि पानी क्यों वर्जित है, क्या करें और क्या न करें के नियम सीखे और सुरक्षित निकास ड्रिल पूरी की।",
            gu = "ઇલેક્ટ્રિકલ આગ માટે 4-પગલાંની પ્રક્રિયા સફળતાપૂર્વક સમજી, પાણી કેમ ન વાપરવું તે જાણ્યું, શું કરવું-ન કરવું શીખ્યા અને ઈમરજન્સી એક્ઝિટ ડ્રીલ પૂર્ણ કરી."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(
                id = 1,
                question = LocalizedText(
                    en = "Why is it strictly forbidden to throw water onto an electrical fire?",
                    hi = "बिजली की आग पर पानी फेंकना सख्त वर्जित क्यों है?",
                    gu = "ઇલેક્ટ્રિકલ આગ પર પાણી નાખવાની સખત મનાઈ કેમ છે?"
                ),
                answer = LocalizedText(
                    en = "Tap water contains dissolved minerals and electrolytes that make it an excellent conductor of electricity. Spraying water onto an energized circuit creates a direct electrical conduction path back to the person holding the nozzle, causing lethal electric shock (electrocution).",
                    hi = "नल के पानी में खनिज होते हैं जो इसे बिजली का बहुत अच्छा सुचालक बनाते हैं। चालू बिजली पर पानी डालने से करंट सीधे पानी की धार से होकर व्यक्ति के शरीर में आ जाता है और जानलेवा झटका लगता है।",
                    gu = "પાણીમાં ક્ષાર હોવાથી તે વીજળીનું ઉત્તમ વાહક છે. ચાલુ વાયરો પર પાણી નાખવાથી વીજ પ્રવાહ પાણી દ્વારા વ્યક્તિના શરીરમાં પ્રવેશી જીવલેણ આંચકો આપે છે."
                )
            ),
            PracticalVivaQuestion(
                id = 2,
                question = LocalizedText(
                    en = "Which types of fire extinguishers are safe for electrical fires?",
                    hi = "बिजली की आग के लिए कौन से अग्निशामक सुरक्षित हैं?",
                    gu = "ઇલેક્ટ્રિકલ આગ માટે કયા અગ્નિશામકો સલામત છે?"
                ),
                answer = LocalizedText(
                    en = "Carbon Dioxide (CO2) extinguishers (Black band) and Dry Chemical Powder extinguishers (Blue band). Both contain electrically non-conductive extinguishing agents.",
                    hi = "कार्बन डाइऑक्साइड (CO2 - काली पट्टी) और ड्राई केमिकल पाउडर (नीली पट्टी)। ये दोनों बिजली के अचालक होते हैं।",
                    gu = "કાર્બન ડાયોક્સાઇડ (CO2 - કાળી પટ્ટી) અને ડ્રાય કેમિકલ પાવડર (વાદળી પટ્ટી). આ બંને વીજળીના અવાહક છે."
                )
            ),
            PracticalVivaQuestion(
                id = 3,
                question = LocalizedText(
                    en = "What is the very first step you should take upon seeing smoke or fire in the lab?",
                    hi = "लैब में धुआं या आग देखते ही आपको सबसे पहला कदम क्या उठाना चाहिए?",
                    gu = "લેબમાં ધુમાડો કે આગ જોતાં જ સૌથી પહેલું પગલું શું લેવું જોઈએ?"
                ),
                answer = LocalizedText(
                    en = "Raise the alarm immediately by shouting 'Fire! Fire!' to alert all occupants, and press the Manual Call Point fire alarm switch.",
                    hi = "जोर से 'आग! आग!' चिल्लाकर सभी को सचेत करें और आपातकालीन फायर अलार्म बटन दबाएं।",
                    gu = "મોટેથી 'આગ! આગ!' બૂમ પાડી બધાને ચેતવો અને ફાયર એલાર્મનું બટન દબાવો."
                )
            ),
            PracticalVivaQuestion(
                id = 4,
                question = LocalizedText(
                    en = "Why should you cut off electrical power (trip the breaker/EPO) before tackling an electrical fire?",
                    hi = "बिजली की आग बुझाने से पहले बिजली बंद (ब्रेकर/ईपीओ ट्रिप) क्यों करनी चाहिए?",
                    gu = "ઇલેક્ટ્રિકલ આગ ઓલવતા પહેલા પાવર (MCB/EPO) કેમ બંધ કરવો જોઈએ?"
                ),
                answer = LocalizedText(
                    en = "Cutting the power eliminates the ignition source (electrical arc/heat) and removes the risk of electrocution, converting an electrical fire into an ordinary class fire.",
                    hi = "बिजली काटने से आग का स्रोत (चिंगारी/गर्मी) खत्म हो जाता है और करंट लगने का खतरा समाप्त हो जाता है, जिससे आग सामान्य आग में बदल जाती है।",
                    gu = "પાવર બંધ કરવાથી તણખા અને કરંટનું જોખમ દૂર થાય છે અને આગ સામાન્ય ક્લાસની બની જાય છે."
                )
            ),
            PracticalVivaQuestion(
                id = 5,
                question = LocalizedText(
                    en = "What is an Emergency Assembly Point and why is it important?",
                    hi = "इमरजेंसी असेंबली पॉइंट क्या है और यह क्यों महत्वपूर्ण है?",
                    gu = "ઈમરજન્સી એસેમ્બલી પોઇન્ટ શું છે અને તેનું મહત્વ શું છે?"
                ),
                answer = LocalizedText(
                    en = "An Assembly Point is a pre-designated safe open area outside the building where all evacuees gather so instructors can perform a roll call headcount to confirm no one is trapped inside.",
                    hi = "असेंबली पॉइंट इमारत के बाहर का एक सुरक्षित खुला क्षेत्र है जहां सभी लोग एकत्र होते हैं ताकि शिक्षक उपस्थिति ले सकें और पुष्टि कर सकें कि कोई अंदर फंसा तो नहीं है।",
                    gu = "એસેમ્બલી પોઇન્ટ એ બિલ્ડિંગ બહારની સલામત ખુલ્લી જગ્યા છે જ્યાં બધા ભેગા થાય છે જેથી હાજરી લઈને કોઈ અંદર ફસાયું નથી તેની ખાતરી કરી શકાય."
                )
            ),
            PracticalVivaQuestion(
                id = 6,
                question = LocalizedText(
                    en = "Why must you crawl low to the floor in heavy smoke conditions?",
                    hi = "घने धुएं में फर्श के करीब झुककर क्यों चलना चाहिए?",
                    gu = "ઘાટા ધુમાડામાં જમીન પાસે નમીને કેમ ચાલવું જોઈએ?"
                ),
                answer = LocalizedText(
                    en = "Heated toxic smoke, carbon monoxide, and hot gases rise toward the ceiling, leaving a cooler layer of breathable cleaner oxygen in the lowest 30–60 cm above the floor.",
                    hi = "गर्म जहरीला धुआं और कार्बन मोनोऑक्साइड छत की ओर ऊपर उठते हैं, जबकि सांस लेने योग्य ठंडी हवा फर्श से 30-60 सेमी ऊपर रहती है।",
                    gu = "ગરમ ઝેરી ધુમાડો છત તરફ ઉપર ચડે છે, જેથી શ્વાસ લઈ શકાય તેવી ઠંડી હવા જમીનથી 30-60 સેમી ઉપર જ ઉપલબ્ધ હોય છે."
                )
            )
        ),
        importantPoints = listOf(
            LocalizedText("RULE NUMBER ONE: NEVER, UNDER ANY CIRCUMSTANCE, USE WATER ON LIVE ELECTRICAL FIRES.", "नियम नंबर एक: किसी भी परिस्थिति में चालू बिजली की आग पर पानी न डालें।", "નિયમ નંબર એક: ચાલુ ઇલેક્ટ્રિકલ આગ પર ક્યારેય પાણી ન છાંટવું."),
            LocalizedText("Hit the Emergency Power Off (EPO) switch immediately if you can safely reach it.", "यदि आप सुरक्षित रूप से पहुंच सकते हैं तो तुरंत इमरजेंसी पावर ऑफ (EPO) स्विच दबाएं।", "જો સલામત હોય તો તાત્કાલિક ઇમરજન્સી પાવર ઓફ (EPO) સ્વીચ દબાવો."),
            LocalizedText("Only fight fires if you have been trained, the fire is small, and an open exit is behind you.", "आग केवल तभी बुझाएं जब आप प्रशिक्षित हों, आग छोटी हो और आपके पीछे निकास खुला हो।", "આગ નાની હોય, તાલીમ લીધી હોય અને પાછળ ખુલ્લો રસ્તો હોય તો જ ઓલવવાનો પ્રયત્ન કરો."),
            LocalizedText("If in doubt: Evacuate, close doors behind you to contain smoke, and dial 101/112.", "यदि कोई संदेह हो: तुरंत बाहर निकलें, धुआं रोकने के लिए दरवाजे बंद करें और 101/112 पर कॉल करें।", "શંકા હોય તો: બહાર નીકળી જાવ, દરવાજા બંધ કરો અને 101/112 ડાયલ કરો."),
            LocalizedText("Assemble at the designated Assembly Point and remain there for the instructor's roll call.", "निर्धारित असेंबली पॉइंट पर एकत्र हों और उपस्थिति दर्ज होने तक वहीं रुकें।", "એસેમ્બલી પોઇન્ટ પર ભેગા થઈ હાજરી પૂર્ણ થાય ત્યાં સુધી ત્યાં જ રહો.")
        )
    )

    val topic4 = PracticalTopic(
        id = 4,
        topicNumber = "Topic 4",
        title = LocalizedText(
            en = "Use of Fire Extinguishers",
            hi = "Use of Fire Extinguishers (अग्निशामक यंत्रों का उपयोग)",
            gu = "Use of Fire Extinguishers (અગ્નિશામક સાધનોનો ઉપયોગ)"
        ),
        shortDescription = LocalizedText(
            en = "Detailed guide on Water, Foam, CO2, and Dry Powder fire extinguishers, color bands, classes of fire, and the PASS technique.",
            hi = "पानी, फोम, CO2 और ड्राई पाउडर अग्निशामक, रंगीन पट्टियों, आग के वर्गों और PASS तकनीक की विस्तृत मार्गदर्शिका।",
            gu = "વોટર, ફોમ, CO2 અને ડ્રાય પાવડર અગ્નિશામકો, કલર બેન્ડ્સ, આગના વર્ગો અને PASS પદ્ધતિની સંપૂર્ણ વિગત."
        ),
        aim = LocalizedText(
            en = "To identify different types of portable fire extinguishers (Water, Foam, CO2, Dry Powder), understand their color coding and fire class ratings, master the universal P.A.S.S. operating technique, and conduct a routine maintenance inspection.",
            hi = "विभिन्न प्रकार के पोर्टेबल अग्निशामक यंत्रों (पानी, फोम, CO2, ड्राई पाउडर) की पहचान करना, उनकी रंग कोडिंग और आग के वर्ग रेटिंग को समझना, सार्वभौमिक P.A.S.S. संचालन तकनीक में महारत हासिल करना तथा नियमित रखरखाव निरीक्षण करना।",
            gu = "વિવિધ પોર્ટેબલ અગ્નિશામકો (પાણી, ફોમ, CO2, ડ્રાય પાવડર) ની ઓળખ કરવી, કલર કોડિંગ અને ફાયર ક્લાસ સમજવા, P.A.S.S. પદ્ધતિમાં નિપુણતા મેળવવી અને નિરીક્ષણ કરવું."
        ),
        learningObjectives = listOf(
            LocalizedText(
                en = "Distinguish the 4 primary fire extinguisher types: Water (Class A), Foam (Class A & B), CO2 (Class B & Electrical), and Dry Powder (Class A, B, C & Electrical).",
                hi = "4 मुख्य अग्निशामकों में अंतर: पानी (Class A), फोम (Class A & B), CO2 (Class B & विद्युत), और ड्राई पाउडर (Class A, B, C & विद्युत)।",
                gu = "4 મુખ્ય અગ્નિશામકો વચ્ચે ભેદ: વોટર (Class A), ફોમ (Class A & B), CO2 (Class B & ઇલેક્ટ્રિકલ), અને ડ્રાય પાવડર (Class A, B, C & ઇલેક્ટ્રિકલ)."
            ),
            LocalizedText(
                en = "Identify British/International color code labels: Red body (Water), Cream band (Foam), Black band (CO2), Blue band (Dry Powder).",
                hi = "रंग कोड लेबल पहचानें: लाल (पानी), क्रीम पट्टी (फोम), काली पट्टी (CO2), नीली पट्टी (ड्राई पाउडर)।",
                gu = "કલર કોડ ઓળખો: આખો લાલ (વોટર), ક્રીમ પટ્ટી (ફોમ), કાળી પટ્ટી (CO2), વાદળી પટ્ટી (ડ્રાય પાવડર)."
            ),
            LocalizedText(
                en = "Master the step-by-step P.A.S.S. technique: Pull the pin, Aim at base of fire, Squeeze the handle, Sweep side to side.",
                hi = "P.A.S.S. तकनीक में महारत: पिन निकालें (Pull), आग के आधार पर निशाना लगाएं (Aim), हैंडल दबाएं (Squeeze), दाएं-बाएं घुमाएं (Sweep)।",
                gu = "P.A.S.S. પદ્ધતિમાં માસ્ટરી: પીન ખેંચો (Pull), આગના તળિયે નિશાન લો (Aim), હેન્ડલ દબાવો (Squeeze), આજુબાજુ ફેરવો (Sweep)."
            ),
            LocalizedText(
                en = "Explain why CO2 is the preferred extinguisher for electronic IT hardware (leaves zero residue, non-corrosive).",
                hi = "समझाएं कि कंप्यूटर हार्डवेयर के लिए CO2 सर्वश्रेष्ठ क्यों है (कोई अवशेष नहीं छोड़ता, जंग नहीं लगाता)।",
                gu = "સમજાવો કે કોમ્પ્યુટર હાર્ડવેર માટે CO2 શા માટે સર્વોત્તમ છે (કોઈ કચરો છોડતો નથી, કાટ લગાડતો નથી)."
            ),
            LocalizedText(
                en = "Perform visual extinguisher readiness checks: pressure gauge green zone, intact safety seal, undamaged discharge hose.",
                hi = "अग्निशामक की तैयारी जांच: प्रेशर गेज का हरा क्षेत्र, सुरक्षित सील और बिना कटी नली की जांच।",
                gu = "અગ્નિશામકની ચકાસણી: પ્રેશર ગેજ ગ્રીન ઝોનમાં હોવું, સીલ અખંડ હોવી, પાઇપ સારી હોવી."
            )
        ),
        requirements = listOf(
            LocalizedText("Four types of fire extinguishers for demonstration: Water, Foam, CO2, and ABC Dry Powder", "प्रदर्शन हेतु चार प्रकार के अग्निशामक: पानी, फोम, CO2 और एबीसी ड्राई पाउडर", "પ્રદર્શન માટે ચાર અગ્નિશામકો: વોટર, ફોમ, CO2 અને ABC ડ્રાય પાવડર"),
            LocalizedText("Discharge horn and flexible nozzle demonstration samples", "डिस्चार्ज हॉर्न और फ्लेक्सिबल नोजल के नमूने", "ડિસ્ચાર્જ હોર્ન અને નોઝલના નમૂના"),
            LocalizedText("Fire extinguisher inspection checklist tag and logbook", "अग्निशामक निरीक्षण चेकलिस्ट टैग और लॉगबुक", "અગ્નિશામક નિરીક્ષણ ચેકલિસ્ટ ટેગ અને લોગબુક"),
            LocalizedText("Protective safety gloves and face shield for instructor-led handling", "प्रशिक्षक के संचालन हेतु सुरक्षा दस्ताने और फेस शील्ड", "ઇન્સ્ટ્રક્ટર માટે સેફ્ટી મોજા અને ફેસ શિલ્ડ")
        ),
        introduction = LocalizedText(
            en = "Portable fire extinguishers are first-line defensive appliances designed to suppress incipient fires before they grow into devastating structural conflagrations. Using the wrong extinguisher on a specific fire class can be catastrophic — for example, spraying water on an electrical fire causes fatal electrocution, while spraying water on burning oil causes an explosive fire fireball. A trained COPA professional must instantly recognize extinguisher types by color code and operate them flawlessly using the universal PASS protocol.",
            hi = "पोर्टेबल अग्निशामक यंत्र पहली पंक्ति के सुरक्षा उपकरण हैं जो आग को भड़कने से पहले ही प्रारंभिक अवस्था में बुझाने के लिए बनाए गए हैं। गलत आग पर गलत अग्निशामक का उपयोग जानलेवा हो सकता है। एक प्रशिक्षित कोपा छात्र को रंग कोड से यंत्र पहचानना और PASS तकनीक से सही संचालन करना अवश्य आना चाहिए।",
            gu = "પોર્ટેબલ અગ્નિશામકો એ શરૂઆતની આગને કાબૂમાં લેવાના સાધનો છે. ખોટી આગ પર ખોટો અગ્નિશામક વાપરવો જીવલેણ બની શકે છે. કોપાના તાલીમાર્થીએ કલર કોડ દ્વારા સાચો અગ્નિશામક ઓળખવો અને PASS પદ્ધતિથી તેનો યોગ્ય ઉપયોગ કરવો જરૂરી છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. The Four Primary Extinguisher Types & Color Codes", "1. चार मुख्य अग्निशामक प्रकार और रंग कोड", "1. ચાર મુખ્ય અગ્નિશામક પ્રકારો અને કલર કોડ્સ"),
                content = LocalizedText(
                    en = "Extinguishers are color-coded to enable instantaneous identification in emergency situations:",
                    hi = "आपातकालीन स्थिति में तुरंत पहचान के लिए अग्निशामकों को रंग कोड दिए गए हैं:",
                    gu = "કટોકટીમાં તરત ઓળખવા માટે અગ્નિશામકો પર વિશિષ્ટ કલર બેન્ડ હોય છે:"
                ),
                bulletPoints = listOf(
                    LocalizedText("🔴 1. Water Extinguisher (Solid Red body): For Class A fires (wood, paper, textiles, cardboard). Extinguishes by cooling burning embers below ignition temperature. DANGER: NEVER USE ON ELECTRICAL FIRES.", "🔴 1. वाटर अग्निशामक (पूरा लाल): क्लास A आग (लकड़ी, कागज, कपड़ा) के लिए। तापमान घटाकर बुझाता है। खतरा: बिजली पर कभी न चलाएं।", "🔴 1. વોટર અગ્નિશામક (લાલ બોડી): ક્લાસ A આગ (લાકડું, કાગળ, કાપડ) માટે. ઠંડક કરીને ઓલવે છે. ખતરો: ઇલેક્ટ્રિકલ પર ક્યારેય ન વાપરવું."),
                    LocalizedText("🟡 2. Foam Extinguisher (Cream band label): For Class A & Class B fires (petrol, diesel, oils, solvents). Forms a blanket over the liquid surface to smother oxygen. DANGER: CONDUCTIVE LIQUID; NOT FOR ENERGIZED ELECTRICAL FIRES.", "🟡 2. फोम अग्निशामक (क्रीम पट्टी): क्लास A और B (पेट्रोल, डीजल, तेल) आग के लिए। ऑक्सीजन काटकर बुझाता है। खतरा: चालू बिजली पर न चलाएं।", "🟡 2. ફોમ અગ્નિશામક (ક્રીમ પટ્ટી): ક્લાસ A અને B (પેટ્રોલ, ડીઝલ, તેલ) માટે. ઓક્સિજન અટકાવી ઓલવે છે. ઇલેક્ટ્રિકલ માટે નથી."),
                    LocalizedText("⚫ 3. Carbon Dioxide (CO2) Extinguisher (Black band label + large black conical horn): For Class B (flammable liquids) and Electrical fires. Discharges freezing cold -78.5°C CO2 gas to displace oxygen and cool the flame. Leaves ZERO chemical residue. PREFERRED FOR COMPUTERS & SERVERS.", "⚫ 3. कार्बन डाइऑक्साइड (CO2) अग्निशामक (काली पट्टी + बड़ा ब्लैक हॉर्न): क्लास B और बिजली की आग के लिए। -78.5°C ठंडी गैस से ऑक्सीजन हटाता है। कोई कचरा नहीं छोड़ता। कंप्यूटर और सर्वर के लिए सर्वोत्तम।", "⚫ 3. કાર્બન ડાયોક્સાઇડ (CO2) અગ્નિશામક (કાળી પટ્ટી + મોટું બ્લેક હોર્ન): ક્લાસ B અને ઇલેક્ટ્રિકલ આગ માટે. -78.5°C ઠંડો ગેસ છોડી ઓક્સિજન હટાવે છે. કમ્પ્યુટર માટે શ્રેષ્ઠ."),
                    LocalizedText("🔵 4. Dry Chemical Powder Extinguisher (Blue band label): Multi-purpose for Class A, Class B, Class C (gases), and Electrical fires. Uses Monoammonium Phosphate powder to chemically interrupt the combustion reaction. Non-conductive, but leaves fine powder residue.", "🔵 4. ड्राई केमिकल पाउडर (नीली पट्टी): क्लास A, B, C और बिजली की आग के लिए बहुउद्देशीय। रासायनिक प्रतिक्रिया तोड़कर आग बुझाता है। बिजली का अचालક છે.", "🔵 4. ડ્રાય કેમિકલ પાવડર (વાદળી પટ્ટી): ક્લાસ A, B, C અને ઇલેક્ટ્રિકલ આગ માટે ઓલ-રાઉન્ડર. કેમિકલ રિએક્શન અટકાવી આગ ઓલવે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch1/ch1_t4_extinguishers_photo.jpg",
                imageCaption = LocalizedText(
                    en = "Real Fire Extinguisher Cylinders: Water, Foam, CO2 (Black Horn) & Dry Powder",
                    hi = "वास्तविक अग्निशामक सिलेंडर: वाटर, फोम, CO2 (ब्लैक हॉर्न) एवं ड्राई पाउडर",
                    gu = "વાસ્તવિક અગ્નિશામક સિલિન્ડરો: વોટર, ફોમ, CO2 (બ્લેક હોર્ન) અને ડ્રાય પાવડર"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. The Universal P.A.S.S. Technique (Step-by-Step)", "2. सार्वभौमिक P.A.S.S. तकनीक (चरण-दर-चरण)", "2. સાર્વત્રિક P.A.S.S. પદ્ધતિ (પગલાંવાર)"),
                content = LocalizedText(
                    en = "The standard operating procedure to safely discharge any portable fire extinguisher:",
                    hi = "किसी भी पोर्टेबल अग्निशामक को सुरक्षित रूप से चलाने की मानक प्रक्रिया:",
                    gu = "કોઈપણ પોર્ટેબલ અગ્નિશામક સુરક્ષિત રીતે ચલાવવાની પ્રમાણિત રીત:"
                ),
                bulletPoints = listOf(
                    LocalizedText("P — PULL the Pin: Pull the locking safety ring pin firmly to break the plastic tamper-evident security seal.", "P — PULL (पिन खींचें): प्लास्टिक सील को तोड़ने के लिए लॉकिंग सुरक्षा रिंग पिन को मजबूती से खींचें।", "P — PULL (પીન ખેંચો): પ્લાસ્ટિક સીલ તોડવા માટે લોકિંગ સેફ્ટી પીન મજબૂતીથી ખેંચો."),
                    LocalizedText("A — AIM at the Base of the fire: Hold the discharge horn/nozzle and aim low at the actual burning fuel or base, NOT at the rising flames or smoke.", "A — AIM (आधार पर निशाना लगाएं): नोजल को पकड़ें और आग के आधार (नीचे जल रहे ईंधन) पर निशाना लगाएं, ऊपर की लपटों पर नहीं।", "A — AIM (તળિયે નિશાન લો): નોઝલ પકડીને આગના તળિયે જ નિશાન લો, ઉપરના ધુમાડા કે જ્વાળા પર નહીં."),
                    LocalizedText("S — SQUEEZE the Handle: Squeeze the upper operating lever down against the carrying handle slowly and steadily to release the extinguishing agent.", "S — SQUEEZE (हैंडल दबाएं): अग्निशामक तत्व को बाहर निकालने के लिए ऊपरी लीवर को धीरे-धीरे और लगातार दबाएं।", "S — SQUEEZE (હેન્ડલ દબાવો): પાવડર કે ગેસ છોડવા માટે લીવરને ધીમેથી અને મક્કમતાથી દબાવો."),
                    LocalizedText("S — SWEEP from Side to Side: Move the discharge nozzle in a sweeping motion across the base of the fire until the flames are completely extinguished.", "S — SWEEP (दाएं-बाएं घुमाएं): नोजल को आग के आधार पर एक सिरे से दूसरे सिरे तक झाड़ू की तरह घुमाएं जब तक कि आग पूरी तरह शांत न हो जाए।", "S — SWEEP (આજુબાજુ ફેરવો): આગ સંપૂર્ણ હોલવાઈ ન જાય ત્યાં સુધી નોઝલને એક છેડાથી બીજા છેડા સુધી ફેરવો.")
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Routine Inspection & Maintenance Standards", "3. नियमित निरीक्षण और रखरखाव मानक", "3. નિયમિત નિરીક્ષણ અને જાળવણી ધોરણો"),
                content = LocalizedText(
                    en = "Extinguishers must be inspected monthly by the lab technician to guarantee readiness:",
                    hi = "तैयारी सुनिश्चित करने के लिए लैब तकनीशियन द्वारा हर महीने अग्निशामक की जांच होनी चाहिए:",
                    gu = "લેબ ટેકનિશિયન દ્વારા દર મહિને અગ્નિશામકની ચકાસણી થવી જોઈએ:"
                ),
                bulletPoints = listOf(
                    LocalizedText("Pressure Gauge Check: The needle must point squarely in the GREEN zone (charged). If in RED (recharge or overcharged), replace immediately.", "प्रेशर गेज जांच: सुई अनिवार्य रूप से हरे (GREEN) क्षेत्र में होनी चाहिए। यदि लाल में है तो तुरंत रिफिल कराएं।", "પ્રેશર ગેજ: કાંટો લીલા (GREEN) ભાગમાં હોવો જોઈએ. લાલમાં હોય તો તરત રિફિલ કરાવો."),
                    LocalizedText("Seal & Pin Integrity: Verify the yellow/red plastic tamper seal has not been broken or tampered with.", "सील और पिन: जांचें कि प्लास्टिक टैम्पर सील टूटी या गायब तो नहीं है।", "સીલ અને પીન: પ્લાસ્ટિકની સીલ અકબંધ છે તેની ખાતરી કરો."),
                    LocalizedText("Nozzle Inspection: Ensure the horn/hose is free from blockages, wasp nests, cracks, or rot.", "नोजल निरीक्षण: सुनिश्चित करें कि डिस्चार्ज हॉर्न या पाइप में कोई रुकावट या दरार न हो।", "નોઝલ: પાઇપ કે હોર્નમાં કચરો કે તિરાડ નથી તેની ખાતરી કરો."),
                    LocalizedText("Weight / Hydrostatic Test: CO2 cylinders are weighed to check for slow gas leakage (loss > 10% requires refill).", "वजन जांच: CO2 सिलेंडर का वजन तौला जाता है (10% से अधिक गैस कम होने पर रिफिल आवश्यक)।", "વજન ચકાસણી: CO2 સિલિન્ડરનું વજન કરી ગેસ લીકેજ નથી તે ચકાસવું.")
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(
                stepNumber = 1,
                actionTitle = LocalizedText("Inspect Extinguisher Readiness", "अग्निशामक की तत्परता का निरीक्षण करें", "અગ્નિશામકની સજ્જતા તપાસો"),
                description = LocalizedText(
                    en = "Approach the wall-mounted extinguisher. Verify that the pressure gauge needle is in the operational GREEN zone, the safety pin is secured with a tamper seal, and the maintenance tag is up to date.",
                    hi = "दीवार पर लगे अग्निशामक के पास जाएं। जांचें कि प्रेशर गेज का कांटा हरे क्षेत्र में है, पिन सील से बंधी है और सर्विस टैग वैध है।",
                    gu = "દિવાલ પર લગાવેલા અગ્નિશામક પાસે જઈ પ્રેશર ગેજ ગ્રીન ઝોનમાં છે, પીન સીલ સાથે સુરક્ષિત છે અને ટેગ માન્ય છે તે તપાસો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 2,
                actionTitle = LocalizedText("Unmount & Carry Safely", "उतारें और सुरक्षित रूप से ले जाएं", "સાવધાનીથી ઉતારીને લઈ જાઓ"),
                description = LocalizedText(
                    en = "Lift the extinguisher off its wall bracket by the lower carrying handle only. Do NOT grip the upper discharge lever while carrying.",
                    hi = "निचले हैंडल को पकड़कर यंत्र को दीवार के ब्रैकेट से उठाएं। ले जाते समय ऊपरी लीवर को न दबाएं।",
                    gu = "નીચેના હેન્ડલથી અગ્નિશામકને બ્રેકેટમાંથી ઉપાડો. લઈ જતી વખતે ઉપરનું લીવર ન દબાવો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 3,
                actionTitle = LocalizedText("Position 2 to 3 Meters Away", "2 से 3 मीटर की दूरी पर खड़े हों", "2 થી 3 મીટર દૂર ઊભા રહો"),
                description = LocalizedText(
                    en = "Position yourself 2 to 3 meters (6 to 8 feet) upwind from the fire with an unblocked exit door behind your back.",
                    hi = "आग से 2 से 3 मीटर की सुरक्षित दूरी पर खड़े हों और सुनिश्चित करें कि आपके पीछे निकास द्वार खुला हो।",
                    gu = "આગથી 2 થી 3 મીટર દૂર સલામત અંતરે ઊભા રહો અને તમારી પાછળ ખુલ્લો દરવાજો છે તેની ખાતરી કરો."
                )
            ),
            PracticalProcedureStep(
                stepNumber = 4,
                actionTitle = LocalizedText("Execute P.A.S.S. Protocol", "P.A.S.S. प्रोटोकॉल का पालन करें", "P.A.S.S. પદ્ધતિ અમલમાં મૂકો"),
                description = LocalizedText(
                    en = "Execute PASS: 1. Pull the pin, breaking seal; 2. Aim the horn at the base; 3. Squeeze the lever; 4. Sweep from left to right until flames subside.",
                    hi = "PASS का पालन करें: 1. पिन खींचें; 2. आधार पर निशाना लगाएं; 3. लीवर दबाएं; 4. आग बुझने तक दाएं-बाएं घुमाएं।",
                    gu = "PASS અનુસરો: 1. પીન ખેંચો; 2. આગના તળિયે નિશાન લો; 3. લીવર દબાવો; 4. આગ હોલવાય ત્યાં સુધી નોઝલ ફેરવો."
                )
            )
        ),
        imageAssetPath = "file:///android_asset/practical/ch1/ch1_t4_pass_method_classes.jpg",
        imageCaption = LocalizedText(
            en = "P.A.S.S. Extinguisher Operation Method & Fire Class Suitability Matrix",
            hi = "P.A.S.S. अग्निशामक संचालन विधि एवं अग्नि वर्ग उपयुक्तता मैट्रिक्स",
            gu = "P.A.S.S. અગ્નિશામક સંચાલન પદ્ધતિ અને ફાયર ક્લાસ યોગ્યતા મેટ્રિક્સ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText(
                en = "Observation Table: Fire Extinguisher Specifications & Fire Class Suitability",
                hi = "अवलोकन तालिका: अग्निशामक विनिर्देश एवं अग्नि वर्ग उपयुक्तता",
                gu = "અવલોકન કોષ્ટક: અગ્નિશામક વિશિષ્ટતાઓ અને ફાયર ક્લાસ યોગ્યતા"
            ),
            headers = listOf(
                LocalizedText("Extinguisher Type", "अग्निशामक प्रकार", "અગ્નિશામક પ્રકાર"),
                LocalizedText("Color Band / Code", "रंग पट्टी / कोड", "કલર પટ્ટી / કોડ"),
                LocalizedText("Fire Class Rating", "अग्नि वर्ग रेटिंग", "ફાયર ક્લાસ રેટિંગ"),
                LocalizedText("Safe on Electrical?", "बिजली पर सुरक्षित?", "ઇલેક્ટ્રિકલ પર સલામત?"),
                LocalizedText("Suitability for Computers", "कंप्यूटर के लिए उपयुक्तता", "કોમ્પ્યુટર માટે યોગ્યતા")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Water Extinguisher", "वाटर (जल) अग्निशामक", "વોટર અગ્નિશામક"),
                    LocalizedText("All Red (Signal Red)", "पूरा लाल (सिग्नल रेड)", "આખો લાલ (સિગ્નલ રેડ)"),
                    LocalizedText("Class A (Wood, Paper, Fabric)", "क्लास A (लकड़ी, कागज, कपड़ा)", "ક્લાસ A (લાકડું, કાગળ, કાપડ)"),
                    LocalizedText("❌ DEADLY (Electrocution risk)", "❌ अत्यंत घातक (करंट का खतरा)", "❌ જીવલેણ ખતરો (શોક લાગે)"),
                    LocalizedText("❌ Unsuitable; causes short circuits & water damage", "❌ अनुपयुक्त; शॉर्ट सर्किट और क्षति करता है", "❌ અયોગ્ય; શોર્ટ સર્કિટ અને નુકસાન કરે")
                ),
                listOf(
                    LocalizedText("Foam Extinguisher (AFFF)", "फोम अग्निशामक (AFFF)", "ફોમ અગ્નિશામક (AFFF)"),
                    LocalizedText("Cream Band Label", "क्रीम रंग की पट्टी", "ક્રીમ રંગની પટ્ટી"),
                    LocalizedText("Class A & Class B (Flammable Liquids)", "क्लास A और B (ज्वलनशील तरल)", "ક્લાસ A અને B (જ્વલનશીલ પ્રવાહી)"),
                    LocalizedText("❌ NO (Water content conducts electricity)", "❌ नहीं (पानी होने से करंट लगता है)", "❌ ના (પાણીના કારણે કરંટ લાગે)"),
                    LocalizedText("❌ Unsuitable; leaves conductive messy residue", "❌ अनुपयुक्त; चिपचिपा अवशेष छोड़ता है", "❌ અયોગ્ય; ચીકણો કચરો છોડે છે")
                ),
                listOf(
                    LocalizedText("Carbon Dioxide (CO2)", "कार्बन डाइऑक्साइड (CO2)", "કાર્બન ડાયોક્સાઇડ (CO2)"),
                    LocalizedText("Black Band Label + Conical Horn", "काली पट्टी + बड़ा ब्लैक हॉर्न", "કાળી પટ્ટી + મોટું બ્લેક હોર્ન"),
                    LocalizedText("Class B & Electrical Fires", "क्लास B और बिजली की आग", "ક્લાસ B અને ઇલેક્ટ્રિકલ આગ"),
                    LocalizedText("✅ YES (Non-conductive clean gas)", "✅ हाँ (अचालक स्वच्छ गैस)", "✅ હા (અવાહક સ્વચ્છ ગેસ)"),
                    LocalizedText("⭐ BEST (Zero residue, prevents circuit corrosion)", "⭐ सर्वश्रेष्ठ (शून्य अवशेष, कोई जंग नहीं)", "⭐ સર્વોત્તમ (કોઈ કચરો નહિ, સર્કિટ સુરક્ષિત)")
                ),
                listOf(
                    LocalizedText("ABC Dry Powder", "एबीसी ड्राई पाउडर", "ABC ડ્રાય પાવડર"),
                    LocalizedText("Blue Band Label", "नीली पट्टी", "વાદળી પટ્ટી"),
                    LocalizedText("Class A, B, C & Electrical Fires", "क्लास A, B, C और बिजली की आग", "ક્લાસ A, B, C અને ઇલેક્ટ્રિકલ આગ"),
                    LocalizedText("✅ YES (Non-conductive chemical powder)", "✅ हाँ (अचालक रासायनिक पाउडर)", "✅ હા (અવાહક રાસાયણિક પાવડર)"),
                    LocalizedText("⚠️ Good backup, but fine powder requires cleaning", "⚠️ अच्छा विकल्प, लेकिन पाउडर साफ करना पड़ता है", "⚠️ સારો વિકલ્પ, પરંતુ પાવડર સાફ કરવો પડે")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("When using a CO2 extinguisher, NEVER hold the discharge horn bare-handed; the gas cools to -78.5°C and causes severe cryogenic frostbite. Always hold the insulated handle grip.", "CO2 चलाते समय डिस्चार्ज हॉर्न को नंगे हाथों से न पकड़ें; -78.5°C ठंडी गैस से त्वचा जम जाती है (फ्रॉस्टबाइट)। हमेशा इंसुलेटेड हैंडल पकड़ें।", "CO2 વાપરતી વખતે ડિસ્ચાર્જ હોર્નને ખુલ્લા હાથે ન પકડો; -78.5°C ઠંડા ગેસથી ફ્રોસ્ટબાઈટ થાય છે. હેન્ડલ જ પકડો."),
            LocalizedText("Check the pressure gauge needle before attempting to fight any fire; an uncharged extinguisher will fail.", "आग बुझाने से पहले प्रेशर गेज देखें; बिना प्रेशर वाला यंत्र काम नहीं करेगा।", "આગ ઓલવતા પહેલા પ્રેશર ગેજ જુઓ; ખાલી સિલિન્ડર કામ નહીં કરે."),
            LocalizedText("Always maintain an unobstructed escape door behind your back; never let fire trap you.", "हमेशा अपनी पीठ के पीछे खुला निकास द्वार रखें; कभी भी आग को अपने पीछे न आने दें।", "હંમેશા તમારી પાછળ ખુલ્લો દરવાજો રાખો; આગને ઘેરી લેવા ન દો."),
            LocalizedText("Do not spray Dry Powder in confined, unventilated rooms where fine dust inhalation impairs breathing.", "हवा रहित छोटे कमरों में ड्राई पाउडर न छिड़कें जहां धूल सांस लेने में बाधा बने।", "નાના બંધ રૂમમાં ડ્રાય પાવડર ન છાંટો જેથી શ્વાસ લેવામાં તકલીફ ન પડે."),
            LocalizedText("After discharging any extinguisher, report it immediately for professional recharge even if partially used.", "उपयोग के बाद अग्निशामक को तुरंत रिफिलिंग के लिए भेजें चाहे वह थोड़ा ही इस्तेमाल हुआ हो।", "વપરાયેલા અગ્નિશામકને તરત જ રિફિલિંગ માટે મોકલો.")
        ),
        result = LocalizedText(
            en = "Successfully identified the four major types of portable fire extinguishers (Water, Foam, CO2, and Dry Powder), their distinct color bands and class ratings, mastered the practical execution of the universal P.A.S.S. technique, and completed a routine inspection audit.",
            hi = "चारों प्रमुख अग्निशामकों (पानी, फोम, CO2, ड्राई पाउडर) की सफलतापूर्वक पहचान की, उनकी रंग पट्टियों और क्लास रेटिंग को समझा, P.A.S.S. तकनीक के संचालन में दक्षता प्राप्त की और निरीक्षण ऑडिट पूरा किया।",
            gu = "ચાર મુખ્ય અગ્નિશામકો (વોટર, ફોમ, CO2, ડ્રાય પાવડર), તેના કલર કોડ્સ અને ક્લાસ રેટિંગની સફળતાપૂર્વક ઓળખ કરી, P.A.S.S. પદ્ધતિ શીખી અને ઇન્સ્પેક્શન ઓડિટ પૂર્ણ કર્યું."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(
                id = 1,
                question = LocalizedText(
                    en = "What does the acronym P.A.S.S. stand for when operating a fire extinguisher?",
                    hi = "अग्निशामक चलाते समय P.A.S.S. संक्षिप्त नाम का क्या अर्थ है?",
                    gu = "અગ્નિશામક ચલાવતી વખતે P.A.S.S. નો શું અર્થ થાય છે?"
                ),
                answer = LocalizedText(
                    en = "P — Pull the pin; A — Aim at the base of the fire; S — Squeeze the operating lever; S — Sweep the nozzle from side to side.",
                    hi = "P — Pull (पिन निकालें); A — Aim (आधार पर निशाना लगाएं); S — Squeeze (लीवर दबाएं); S — Sweep (दाएं-बाएं घुमाएं)।",
                    gu = "P — Pull (પીન ખેંચો); A — Aim (તળિયે નિશાન લો); S — Squeeze (લીવર દબાવો); S — Sweep (આજુબાજુ ફેરવો)."
                )
            ),
            PracticalVivaQuestion(
                id = 2,
                question = LocalizedText(
                    en = "What are the color bands for Water, Foam, CO2, and Dry Powder extinguishers?",
                    hi = "पानी, फोम, CO2 और ड्राई पाउडर अग्निशामकों की रंगीन पट्टियाँ कौन सी हैं?",
                    gu = "વોટર, ફોમ, CO2 અને ડ્રાય પાવડર માટે કયા કલર બેન્ડ્સ હોય છે?"
                ),
                answer = LocalizedText(
                    en = "Water = Solid Red; Foam = Cream band; Carbon Dioxide (CO2) = Black band; Dry Powder = Blue band.",
                    hi = "पानी = पूरा लाल; फोम = क्रीम पट्टी; कार्बन डाइऑक्साइड (CO2) = काली पट्टी; ड्राई पाउडर = नीली पट्टी।",
                    gu = "વોટર = આખો લાલ; ફોમ = ક્રીમ પટ્ટી; CO2 = કાળી પટ્ટી; ડ્રાય પાવડર = વાદળી પટ્ટી."
                )
            ),
            PracticalVivaQuestion(
                id = 3,
                question = LocalizedText(
                    en = "Why is CO2 the best choice of fire extinguisher for computer servers and electronics?",
                    hi = "कंप्यूटर सर्वर और इलेक्ट्रॉनिक्स के लिए CO2 सर्वश्रेष्ठ अग्निशामक क्यों है?",
                    gu = "કોમ્પ્યુટર સર્વર અને ઇલેક્ટ્રોનિક્સ માટે CO2 શ્રેષ્ઠ અગ્નિશામક કેમ છે?"
                ),
                answer = LocalizedText(
                    en = "CO2 is an electrically non-conductive, clean gas that sublimates leaving zero sticky or corrosive residue, preventing physical damage to motherboards and storage drives.",
                    hi = "CO2 अचालक और स्वच्छ गैस है जो बिना कोई चिपचिपा या संक्षारक अवशेष छोड़े उड़ जाती है, जिससे कंप्यूटर चिप्स को कोई भौतिक नुकसान नहीं होता।",
                    gu = "CO2 અવાહક અને સ્વચ્છ ગેસ છે જે કોઈ ચીકણો કચરો છોડતો નથી, જેથી મધરબોર્ડ અને સર્કિટ સુરક્ષિત રહે છે."
                )
            ),
            PracticalVivaQuestion(
                id = 4,
                question = LocalizedText(
                    en = "Why should you never hold the discharge horn of a CO2 extinguisher with bare hands?",
                    hi = "CO2 अग्निशामक के डिस्चार्ज हॉर्न को नंगे हाथों से क्यों नहीं पकड़ना चाहिए?",
                    gu = "CO2 અગ્નિશામકના હોર્નને ખુલ્લા હાથે કેમ ન પકડવું જોઈએ?"
                ),
                answer = LocalizedText(
                    en = "Liquid CO2 rapidly expands into gas at approximately -78.5°C (-109°F), causing severe freezing frostbite and skin tissue necrosis. Operators must hold the insulated handle.",
                    hi = "CO2 गैस निकलते समय -78.5°C तक अत्यधिक ठंडी हो जाती है, जिससे नंगे हाथों पर गंभीर फ्रॉस्टबाइट (त्वचा जमने से घाव) हो सकता है। केवल इंसुलेटेड हैंडल पकड़ें।",
                    gu = "CO2 ગેસ -78.5°C જેટલો અતિશય ઠંડો હોવાથી ખુલ્લા હાથે પકડવાથી ચામડી થીજી જાય છે (ફ્રોસ્ટબાઇટ). હંમેશા હેન્ડલ જ પકડવું."
                )
            ),
            PracticalVivaQuestion(
                id = 5,
                question = LocalizedText(
                    en = "How do you check if a stored-pressure fire extinguisher is fully charged?",
                    hi = "आप कैसे जांचते हैं कि स्टोर्ड-प्रेशर अग्निशामक पूरी तरह से चार्ज है?",
                    gu = "અગ્નિશામક પૂરેપૂરું ચાર્જ છે તે કેવી રીતે ચકાસશો?"
                ),
                answer = LocalizedText(
                    en = "Examine the pressure gauge on top of the valve: the indicator needle must be in the GREEN zone. If in the RED recharge zone, the unit will not discharge properly.",
                    hi = "वॉल्व के ऊपर लगे प्रेशर गेज की जांच करें: सुई अनिवार्य रूप से हरे (GREEN) क्षेत्र में होनी चाहिए। यदि लाल में है तो गैस का दबाव कम है।",
                    gu = "પ્રેશર ગેજ જુઓ: કાંટો લીલા (GREEN) ભાગમાં હોવો જોઈએ. લાલમાં હોય તો ગેસનું દબાણ પૂરતું નથી."
                )
            ),
            PracticalVivaQuestion(
                id = 6,
                question = LocalizedText(
                    en = "Why must you aim at the BASE of the fire rather than the tops of the flames?",
                    hi = "आग की लपटों के ऊपर के बजाय आधार (बेस) पर निशाना क्यों लगाना चाहिए?",
                    gu = "જ્વાળાઓની ઉપરના બદલે આગના તળિયે (બેઝ પર) નિશાન કેમ લેવું જોઈએ?"
                ),
                answer = LocalizedText(
                    en = "The base is where the actual burning fuel resides. Spraying at the rising flames simply blows burning smoke around without extinguishing the fuel feeding the fire.",
                    hi = "आधार वह जगह है जहाँ वास्तविक ईंधन जल रहा होता है। लपटों पर छिड़कने से केवल धुआं उड़ता है लेकिन नीचे का ईंधन नहीं बुझता।",
                    gu = "તળિયે જ મૂળ બળતણ હોય છે. જ્વાળાઓ પર સ્પ્રે કરવાથી માત્ર ધુમાડો ઉડે છે, જ્યારે તળિયે છાંટવાથી મૂળ બળતણ ઓલવાય છે."
                )
            )
        ),
        importantPoints = listOf(
            LocalizedText("P.A.S.S. : Pull the pin, Aim at the base, Squeeze the lever, Sweep side to side.", "PASS: पिन निकालें, आधार पर निशाना लगाएं, लीवर दबाएं, दाएं-बाएं घुमाएं।", "PASS: પીન ખેંચો, તળિયે નિશાન લો, લીવર દબાવો, આજુબાજુ ફેરવો."),
            LocalizedText("Water = RED body; Foam = CREAM band; CO2 = BLACK band; Dry Powder = BLUE band.", "पानी = लाल; फोम = क्रीम; CO2 = काली पट्टी; ड्राई पाउडर = नीली पट्टी।", "વોટર = લાલ; ફોમ = ક્રીમ; CO2 = કાળી પટ્ટી; ડ્રાય પાવડર = વાદળી પટ્ટી."),
            LocalizedText("Never hold a CO2 horn bare-handed; cryogenic temperatures (-78.5°C) cause severe frostbite.", "CO2 हॉर्न को नंगे हाथों से न छुएं; -78.5°C ठंडक से फ्रॉस्टबाइट होता है।", "CO2 હોર્નને ખુલ્લા હાથે ન પકડો; -78.5°C ઠંડકથી ફ્રોસ્ટબાઇટ થાય છે."),
            LocalizedText("Always ensure the pressure gauge needle is in the GREEN zone before lifting to fight a fire.", "आग बुझाने से पहले हमेशा सुनिश्चित करें कि प्रेशर गेज हरे क्षेत्र में हो।", "આગ ઓલવતા પહેલા ખાતરી કરો કે પ્રેશર ગેજ ગ્રીન ઝોનમાં છે."),
            LocalizedText("For computers and electronics, ALWAYS prefer a CO2 extinguisher to prevent residue damage.", "कंप्यूटर के लिए हमेशा CO2 को प्राथमिकता दें ताकि सर्किट पर कोई अवशेष न रहे।", "કોમ્પ્યુટર માટે હંમેશા CO2 પસંદ કરો જેથી સર્કિટ પર કચરો ન રહે.")
        )
    )

    val allTopics = listOf(topic1, topic2, topic3, topic4)

    fun getTopics(): List<PracticalTopic> = allTopics
}
