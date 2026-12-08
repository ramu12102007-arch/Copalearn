package com.example.lesson.ui

import com.example.lesson.model.LocalizedText

internal object LessonVisualCatalogPart1 {

    private val BADGE_PHOTO = LocalizedText(
        en = "Real-World Photograph",
        hi = "वास्तविक फ़ोटोग्राफ़",
        gu = "વાસ્તવિક ફોટોગ્રાફ"
    )
    private val BADGE_SCREENSHOT = LocalizedText(
        en = "Software Interface",
        hi = "सॉफ़्टवेयर इंटरफ़ेस",
        gu = "સોફ્ટવેર ઇન્ટરફેસ"
    )
    private val BADGE_DIAGRAM = LocalizedText(
        en = "Educational Diagram",
        hi = "शैक्षणिक आरेख",
        gu = "શૈક્ષણિક આકૃતિ"
    )
    private val BADGE_REFERENCE = LocalizedText(
        en = "Reference Chart",
        hi = "संदर्भ चार्ट",
        gu = "સંદર્ભ ચાર્ટ"
    )

    private fun photo(file: String, en: String, hi: String, gu: String) =
        LessonVisual(file, LocalizedText(en, hi, gu), BADGE_PHOTO)

    private fun screen(file: String, en: String, hi: String, gu: String) =
        LessonVisual(file, LocalizedText(en, hi, gu), BADGE_SCREENSHOT)

    private fun diagram(file: String, en: String, hi: String, gu: String) =
        LessonVisual(file, LocalizedText(en, hi, gu), BADGE_DIAGRAM)

    private fun ref(file: String, en: String, hi: String, gu: String) =
        LessonVisual(file, LocalizedText(en, hi, gu), BADGE_REFERENCE)

    val chapters1To8: Map<Pair<Int, Int>, List<LessonVisual>> = mapOf(
        // ==================== CHAPTER 1: Safe Working Practices (12 Topics) ====================
        (1 to 1) to listOf(
            photo("lesson_computer_lab.jpg",
                "Safe, organized ITI COPA computer training laboratory environment",
                "सुरक्षित और सुव्यवस्थित आईटीआई कोपा कंप्यूटर प्रशिक्षण प्रयोगशाला",
                "સુરક્ષિત અને સુવ્યવસ્થિત ITI COPA કમ્પ્યુટર લેબ"),
            diagram("c1_t1_safety_pillars.jpg",
                "Four core pillars of safe working practices in IT computer labs",
                "कंप्यूटर लैब में सुरक्षित कार्य प्रणाली के चार मुख्य स्तंभ",
                "કમ્પ્યુટર લેબમાં સુરક્ષિત કાર્ય પદ્ધતિના ચાર મુખ્ય સ્તંભ")
        ),
        (1 to 2) to listOf(
            photo("lesson_electrical_safety.jpg",
                "Computer workstation UPS, surge protector, and grounded 3-pin power connections",
                "कंप्यूटर यूपीएस, सर्ज प्रोटेक्टर और अर्थिंग युक्त 3-पिन पावर कनेक्शन",
                "કમ્પ્યુટર UPS, સર્જ પ્રોટેક્ટર અને અર્થિંગ સાથે 3-પિન પાવર કનેક્શન"),
            diagram("c1_t2_electrical_checklist.jpg",
                "Electrical protection devices (Earthing, UPS, MCB) and shock prevention checklist",
                "विद्युत सुरक्षा उपकरण (अर्थिंग, यूपीएस, एमसीबी) और सुरक्षा नियम",
                "વિદ્યુત સુરક્ષા ઉપકરણો (અર્થિંગ, UPS, MCB) અને સુરક્ષા નિયમો")
        ),
        (1 to 3) to listOf(
            photo("lesson_computer_ergonomics.jpg",
                "Proper ergonomic seating posture, eye-level monitor, and wrist alignment at a desk",
                "कंप्यूटर डेस्क पर सही एर्गोनोमिक बैठने की मुद्रा और मॉनिटर की ऊँचाई",
                "કમ્પ્યુટર ડેસ્ક પર યોગ્ય એર્ગોનોમિક બેઠક મુદ્રા અને મોનિટર ગોઠવણી"),
            diagram("c1_t3_ergonomics_guide.jpg",
                "Workstation ergonomics diagram: 50–70 cm viewing distance, 90° angles, and 20-20-20 rule",
                "वर्कस्टेशन एर्गोनोमिक्स आरेख: 50–70 सेमी दूरी, 90° कोण और 20-20-20 नियम",
                "વર્કસ્ટેશન એર્ગોનોમિક્સ આકૃતિ: 50–70 સેમી અંતર, 90° કોણ અને 20-20-20 નિયમ")
        ),
        (1 to 4) to listOf(
            photo("lesson_photo_lab_cleaning.jpg",
                "Dust-free keyboard and workstation maintenance using microfiber cloth and air blower",
                "माइक्रोफाइबर कपड़े और एयर ब्लोअर से कंप्यूटर कार्यक्षेत्र की स्वच्छता",
                "માઇક્રોફાઇબર કાપડ અને એર બ્લોઅરથી કમ્પ્યુટર વર્કસ્ટેશનની સ્વચ્છતા")
        ),
        (1 to 5) to listOf(
            photo("lesson_fire_safety.jpg",
                "CO2 fire extinguisher mounted beside electrical equipment in an IT lab",
                "आईटी लैब में विद्युत उपकरणों के पास लगा CO2 अग्निशामक यंत्र",
                "IT લેબમાં વિદ્યુત ઉપકરણો પાસે મૂકેલ CO2 અગ્નિશામક યંત્ર"),
            diagram("c1_t5_fire_pass_classes.jpg",
                "Fire extinguisher P.A.S.S. steps and Class A/B/C/E electrical fire safety guide",
                "अग्निशामक उपयोग की P.A.S.S. विधि और आग की श्रेणियाँ (Class A/B/C/E)",
                "અગ્નિશામક ઉપયોગની P.A.S.S. પદ્ધતિ અને આગના પ્રકારો (Class A/B/C/E)")
        ),
        (1 to 6) to listOf(
            photo("lesson_photo_first_aid.jpg",
                "Standard workplace First Aid medical kit for computer laboratories",
                "कंप्यूटर प्रयोगशाला के लिए मानक प्राथमिक चिकित्सा (First Aid) किट",
                "કમ્પ્યુટર પ્રયોગશાળા માટે પ્રમાણભૂત પ્રાથમિક સારવાર (First Aid) કિટ"),
            diagram("c1_t6_first_aid_steps.jpg",
                "Step-by-step emergency First Aid procedure for electric shock and minor burns",
                "बिजली के झटके और जलने पर चरणबद्ध प्राथमिक चिकित्सा प्रक्रिया",
                "વીજળીના આંચકા અને દાઝવા પર તબક્કાવાર પ્રાથમિક સારવાર પ્રક્રિયા")
        ),
        (1 to 7) to listOf(
            photo("lesson_photo_esd_handling.jpg",
                "Technician wearing an anti-static ESD wrist strap while safely holding a RAM module",
                "एंटी-स्टैटिक ESD रिस्ट स्ट्रैप पहनकर रैम मॉड्यूल को सुरक्षित रूप से संभालते हुए",
                "એન્ટિ-સ્ટેટિક ESD રિસ્ટ સ્ટ્રેપ પહેરીને RAM મોડ્યુલને સુરક્ષિત રીતે પકડવું"),
            diagram("c1_t7_esd_handling.jpg",
                "Electrostatic Discharge (ESD) grounding and safe PCB edge-handling guidelines",
                "इलेक्ट्रोस्टैटिक डिस्चार्ज (ESD) सुरक्षा और हार्डवेयर संभालने के नियम",
                "ઇલેક્ટ્રોસ્ટેટિક ડિસ્ચાર્જ (ESD) સુરક્ષા અને હાર્ડવેર સંભાળના નિયમો")
        ),
        (1 to 8) to listOf(
            photo("lesson_photo_lab_discipline.jpg",
                "Trainees demonstrating attentive workplace discipline and teamwork in a computer lab",
                "कंप्यूटर लैब में अनुशासित कार्य व्यवहार और टीमवर्क का अभ्यास करते प्रशिक्षु",
                "કમ્પ્યુટર લેબમાં શિસ્તબદ્ધ કાર્ય વ્યવહાર અને ટીમવર્ક દર્શાવતા તાલીમાર્થીઓ")
        ),
        (1 to 9) to listOf(
            photo("lesson_ewaste_recycling.jpg",
                "Sorted electronic waste (old PCBs, cables, drives) prepared for certified e-waste recycling",
                "प्रमाणित ई-कचरा पुनर्चक्रण के लिए अलग किए गए पुराने इलेक्ट्रॉनिक उपकरण",
                "પ્રમાણિત ઈ-વેસ્ટ રિસાયક્લિંગ માટે વર્ગીકૃત કરેલ જૂના ઇલેક્ટ્રોનિક સાધનો"),
            diagram("c1_t9_ewaste_3r.jpg",
                "Responsible e-waste lifecycle: Reduce, Reuse, Recycle, and secure data wiping",
                "जिम्मेदार ई-वेस्ट प्रबंधन चक्र: Reduce, Reuse, Recycle और सुरक्षित डेटा वाइप",
                "જવાબદાર ઈ-વેસ્ટ વ્યવસ્થાપન ચક્ર: Reduce, Reuse, Recycle અને સુરક્ષિત ડેટા વાઇપ")
        ),
        (1 to 10) to listOf(
            photo("lesson_data_backup.jpg",
                "External SSD and backup storage drives connected to a workstation for data safety",
                "डेटा सुरक्षा के लिए वर्कस्टेशन से जुड़ी एक्सटर्नल SSD और बैकअप ड्राइव",
                "ડેટા સુરક્ષા માટે વર્કસ્ટેશન સાથે જોડાયેલ એક્સટર્નલ SSD અને બેકઅપ ડ્રાઇવ"),
            diagram("c1_t10_backup_321.jpg",
                "The 3-2-1 backup strategy and Full vs Incremental vs Differential backup comparison",
                "3-2-1 बैकअप नियम तथा Full, Incremental और Differential बैकअप की तुलना",
                "3-2-1 બેકઅપ નિયમ અને Full, Incremental તથા Differential બેકઅપની તુલના")
        ),
        (1 to 11) to listOf(
            photo("lesson_photo_cyber_safety_desk.jpg",
                "Secure workstation sign-in screen demonstrating basic lab cyber safety hygiene",
                "कंप्यूटर लैब में सुरक्षित लॉगिन स्क्रीन और बुनियादी साइबर सुरक्षा अभ्यास",
                "કમ્પ્યુટર લેબમાં સુરક્ષિત લોગિન સ્ક્રીન અને મૂળભૂત સાયબર સુરક્ષા")
        ),
        (1 to 12) to listOf(
            photo("lesson_photo_lab_exit_aisle.jpg",
                "Clean, unobstructed computer lab walkway and clear emergency exit pathway",
                "साफ और अवरोध-मुक्त कंप्यूटर लैब गलियारा व आपातकालीन निकास मार्ग",
                "સ્વચ્છ અને અવરોધ-મુક્ત કમ્પ્યુટર લેબ માર્ગ અને ઇમરજન્સી એક્ઝિટ"),
            ref("c1_t12_lab_rules_matrix.jpg",
                "Essential ITI COPA computer laboratory safety Do's and Don'ts reference matrix",
                "आईटीआई कोपा कंप्यूटर लैब में क्या करें और क्या न करें — सुरक्षा तालिका",
                "ITI COPA કમ્પ્યુટર લેબમાં શું કરવું અને શું ન કરવું — સુરક્ષા કોષ્ટક")
        ),

        // ==================== CHAPTER 2: Basic Computing Concepts (14 Topics) ====================
        (2 to 1) to listOf(
            photo("lesson_photo_desktop_workstation.jpg",
                "Complete modern desktop computer workstation (monitor, tower, keyboard, mouse)",
                "संपूर्ण आधुनिक डेस्कटॉप कंप्यूटर सिस्टम (मॉनिटर, सीपीयू टावर, कीबोर्ड, माउस)",
                "સંપૂર્ણ આધુનિક ડેસ્કટોપ કમ્પ્યુટર સિસ્ટમ (મોનિટર, CPU ટાવર, કીબોર્ડ, માઉસ)"),
            diagram("c2_t1_ipo_cycle.jpg",
                "Input -> Process -> Output (IPO) and Storage cycle diagram of a computer system",
                "कंप्यूटर का इनपुट -> प्रोसेस -> आउटपुट (IPO) और स्टोरेज चक्र आरेख",
                "કમ્પ્યુટરનું ઇનપુટ -> પ્રોસેસ -> આઉટપુટ (IPO) અને સ્ટોરેજ ચક્ર આકૃતિ")
        ),
        (2 to 2) to listOf(
            photo("lesson_photo_computer_applications.jpg",
                "Computers powering modern offices, analytics, banking, and digital workplaces",
                "आधुनिक कार्यालयों, बैंकिंग और उद्योग में कंप्यूटर के व्यावहारिक अनुप्रयोग",
                "આધુનિક ઓફિસો, બેંકિંગ અને ઉદ્યોગમાં કમ્પ્યુટરના વાસ્તવિક ઉપયોગો"),
            diagram("c2_t2_characteristics_apps.jpg",
                "Core characteristics (speed, accuracy, diligence) and key applications of computers",
                "कंप्यूटर की मुख्य विशेषताएँ और वास्तविक जीवन के प्रमुख अनुप्रयोग",
                "કમ્પ્યુટરની મુખ્ય લાક્ષણિકતાઓ અને વાસ્તવિક જીવનના મુખ્ય ઉપયોગો")
        ),
        (2 to 3) to listOf(
            ref("c2_t3_generations_timeline.jpg",
                "Five generations of computers: Vacuum Tubes to Microprocessors and AI",
                "कंप्यूटर की पांच पीढ़ियाँ: वैक्यूम ट्यूब से माइक्रोप्रोसेसर और AI तक",
                "કમ્પ્યુટરની પાંચ પેઢીઓ: વેક્યુમ ટ્યુબથી માઇક્રોપ્રોસેસર અને AI સુધી")
        ),
        (2 to 4) to listOf(
            photo("lesson_photo_computer_types.jpg",
                "Personal computing form factors: desktop workstation, laptop, tablet, and smartphone",
                "कंप्यूटर के विभिन्न प्रकार: डेस्कटॉप, लैपटॉप, टैबलेट और स्मार्टफोन",
                "કમ્પ્યુટરના વિવિધ પ્રકારો: ડેસ્કટોપ, લેપટોપ, ટેબ્લેટ અને સ્માર્ટફોન"),
            photo("lesson_photo_supercomputer_hall.jpg",
                "High-performance supercomputer cluster hall used in weather and scientific computing",
                "मौसम विज्ञान और वैज्ञानिक अनुसंधान में प्रयुक्त सुपरकंप्यूटर क्लस्टर हॉल",
                "હવામાન અને વૈજ્ઞાનિક સંશોધનમાં વપરાતો સુપરકમ્પ્યુટર ક્લસ્ટર હોલ")
        ),
        (2 to 5) to listOf(
            photo("lesson_computer_hardware.jpg",
                "Real photograph of internal desktop PC hardware inside an open system cabinet",
                "खुले सीपीयू कैबिनेट के अंदर आंतरिक कंप्यूटर हार्डवेयर का वास्तविक फ़ोटो",
                "ખુલ્લા CPU કેબિનેટની અંદરના આંતરિક કમ્પ્યુટર હાર્ડવેરનો વાસ્તવિક ફોટો"),
            photo("lesson_photo_motherboard_full.jpg",
                "High-resolution photograph of a complete ATX desktop motherboard",
                "पूर्ण ATX डेस्कटॉप मदरबोर्ड का उच्च-रिज़ॉल्यूशन वास्तविक फ़ोटो",
                "સંપૂર્ણ ATX ડેસ્કટોપ મધરબોર્ડનો ઉચ્ચ-રિઝોલ્યુશન વાસ્તવિક ફોટો"),
            diagram("c2_t5_motherboard_diagram.jpg",
                "Annotated ATX motherboard layout showing CPU socket, RAM slots, PCIe, BIOS, and SATA",
                "लेबल किया गया ATX मदरबोर्ड आरेख: CPU सॉकेट, RAM स्लॉट, PCIe, BIOS और SATA",
                "લેબલ કરેલ ATX મધરબોર્ડ આકૃતિ: CPU સોકેટ, RAM સ્લોટ, PCIe, BIOS અને SATA")
        ),
        (2 to 6) to listOf(
            photo("lesson_input_devices.jpg",
                "Real computer input devices: QWERTY keyboard, optical mouse, scanner, and barcode reader",
                "कंप्यूटर इनपुट डिवाइस: कीबोर्ड, ऑप्टिकल माउस, स्कैनर और बारकोड रीडर",
                "કમ્પ્યુટર ઇનपुટ ડિવાઇસ: કીબોર્ડ, ઓપ્ટિકલ માઉસ, સ્કેનર અને બારકોડ રીડર"),
            diagram("c2_t6_input_classification.jpg",
                "Classification of input devices: text, pointing, optical scanners, OMR/OCR/MICR, biometrics",
                "इनपुट उपकरणों का वर्गीकरण: कीबोर्ड, पॉइंटिंग, स्कैनर, OMR/OCR/MICR और बायोमेट्रिक",
                "ઇનપુટ ઉપકરણોનું વર્ગીકરણ: કીબોર્ડ, પોઇન્ટિંગ, સ્કેનર, OMR/OCR/MICR અને બાયોમેટ્રિક")
        ),
        (2 to 7) to listOf(
            photo("lesson_output_devices.jpg",
                "Computer output devices: IPS display monitor, speakers, and desktop peripherals",
                "कंप्यूटर आउटपुट उपकरण: आईपीएस मॉनिटर, स्पीकर और डिस्प्ले डिवाइस",
                "કમ્પ્યુટર આઉટપુટ ઉપકરણો: IPS મોનિટર, સ્પીકર્સ અને ડિસ્પ્લે ડિવાઇસ"),
            photo("lesson_photo_office_printer.jpg",
                "Real office multifunction laser printer producing hardcopy printed documents",
                "हार्डकॉपी दस्तावेज़ प्रिंट करने वाला आधुनिक ऑफिस लेज़र प्रिंटर",
                "હાર્ડકોપી દસ્તાવેજો પ્રિન્ટ કરતું આધુનિક ઓફિસ લેસર પ્રિન્ટર")
        ),
        (2 to 8) to listOf(
            photo("lesson_cpu_motherboard.jpg",
                "Close-up photograph of a microprocessor (CPU) installed in a motherboard socket",
                "मदरबोर्ड सॉकेट में लगे माइक्रोप्रोसेसर (CPU) का क्लोज़-अप फ़ोटो",
                "મધરબોર્ડ સોકેટમાં લાગેલા માઇક્રોપ્રોસેસર (CPU) નો ક્લોઝ-અપ ફોટો"),
            diagram("c2_t8_cpu_machine_cycle.jpg",
                "CPU internal architecture (ALU, Control Unit, Registers) and Fetch-Decode-Execute-Store cycle",
                "CPU आंतरिक संरचना (ALU, CU, रजिस्टर्स) और Fetch-Decode-Execute-Store मशीन चक्र",
                "CPU આંતરિક સંરચના (ALU, CU, રજિસ્ટર્સ) અને Fetch-Decode-Execute-Store મશીન ચક્ર")
        ),
        (2 to 9) to listOf(
            photo("lesson_memory_storage.jpg",
                "DDR RAM modules alongside NVMe SSD and secondary storage hardware",
                "DDR रैम मॉड्यूल, NVMe SSD और सेकेंडरी स्टोरेज हार्डवेयर",
                "DDR RAM મોડ્યુલ, NVMe SSD અને સેકન્ડરી સ્ટોરેજ હાર્ડવેર"),
            diagram("c2_t9_memory_hierarchy.jpg",
                "Memory hierarchy pyramid comparing Registers, Cache, RAM, ROM, SSD, and HDD",
                "मेमोरी पदानुक्रम पिरामिड: रजिस्टर्स, कैश, RAM, ROM, SSD और HDD की तुलना",
                "મેમરી પિરામિડ: રજિસ્ટર્સ, કેશ, RAM, ROM, SSD અને HDD ની તુલના")
        ),
        (2 to 10) to listOf(
            photo("lesson_photo_storage_media.jpg",
                "Real secondary storage devices: SATA SSD, NVMe M.2 drive, HDD, USB flash drive, SD card",
                "सेकेंडरी स्टोरेज मीडिया: SSD, NVMe ड्राइव, हार्ड डिस्क, पेन ड्राइव और एसडी कार्ड",
                "સેકન્ડરી સ્ટોરેજ મીડિયા: SSD, NVMe ડ્રાઇવ, હાર્ડ ડિસ્ક, પેન ડ્રાઇવ અને SD કાર્ડ"),
            ref("c2_t10_storage_units.jpg",
                "Binary storage units table (Bit, Byte, KB, MB, GB, TB, PB) and HDD vs SSD facts",
                "बाइनरी स्टोरेज इकाइयाँ (Bit, Byte, KB, MB, GB, TB) और HDD बनाम SSD तालिका",
                "બાઇનરી સ્ટોરેજ એકમો (Bit, Byte, KB, MB, GB, TB) અને HDD વિરુદ્ધ SSD કોષ્ટક")
        ),
        (2 to 11) to listOf(
            ref("c2_t11_hardware_vs_software.jpg",
                "Side-by-side comparison of Hardware, Software, and embedded Firmware",
                "हार्डवेयर, सॉफ़्टवेयर और फ़र्मवेयर के बीच विस्तृत अंतर तालिका",
                "હાર્ડવેર, સોફ્ટવેર અને ફર્મવેર વચ્ચેનો વિગતવાર તફાવત")
        ),
        (2 to 12) to listOf(
            diagram("c2_t12_system_vs_app_sw.jpg",
                "System Software vs Application Software and Compiler vs Interpreter comparison",
                "सिस्टम सॉफ़्टवेयर बनाम एप्लिकेशन सॉफ़्टवेयर तथा कंपाइलर व इंटरप्रेटर",
                "સિસ્ટમ સોફ્ટવેર વિરુદ્ધ એપ્લિકેશન સોફ્ટવેર અને કમ્પાઇલર-ઇન્ટરપ્રીટર")
        ),
        (2 to 13) to listOf(
            diagram("c2_t13_os_architecture.jpg",
                "Layered Operating System architecture connecting Hardware, Kernel, Shell, Apps, and Users",
                "ऑपरेटिंग सिस्टम की परतदार संरचना और छह प्रमुख कार्य",
                "ઓપરેટિંગ સિસ્ટમની સ્તરવાળી રચના અને છ મુખ્ય કાર્યો")
        ),
        (2 to 14) to listOf(
            ref("c2_t14_number_systems.jpg",
                "Binary, Octal, Decimal, and Hexadecimal conversion chart with worked example",
                "बाइनरी, ऑक्टल, डेसिमल और हेक्साडेसिमल संख्या प्रणाली रूपांतरण चार्ट",
                "બાઇનરી, ઓક્ટલ, ડેસિમલ અને હેક્ઝાડેસિમલ નંબર સિસ્ટમ રૂપાંતરણ ચાર્ટ")
        ),

        // ==================== CHAPTER 3: Windows Operating System (14 Topics) ====================
        (3 to 1) to listOf(
            screen("lesson_windows_desktop.jpg",
                "Authentic Windows desktop operating system graphical user interface",
                "विंडोज़ ऑपरेटिंग सिस्टम का वास्तविक ग्राफिकल यूज़र इंटरफ़ेस (GUI)",
                "વિન્ડોઝ ઓપરેટિંગ સિસ્ટમનું વાસ્તવિક ગ્રાફિકલ યુઝર ઇન્ટરફેસ (GUI)"),
            diagram("c3_t1_windows_wimp.jpg",
                "Windows WIMP interface model: Windows, Icons, Menus, and Pointer",
                "विंडोज़ का WIMP इंटरफ़ेस मॉडल: विंडोज़, आइकन, मेनू और पॉइंटर",
                "વિન્ડોઝનું WIMP ઇન્ટરફેસ મોડલ: વિન્ડોઝ, આઇકોન, મેનુ અને પોઇન્ટર")
        ),
        (3 to 2) to listOf(
            ref("c3_t2_windows_versions.jpg",
                "Evolution of Microsoft Windows versions from Windows 1.0 to Windows 11",
                "विंडोज़ 1.0 से विंडोज़ 11 तक प्रमुख संस्करणों और विशेषताओं की समयरेखा",
                "વિન્ડોઝ 1.0 થી વિન્ડોઝ 11 સુધીના મુખ્ય સંસ્કરણો અને વિશેષતાઓ")
        ),
        (3 to 3) to listOf(
            screen("c3_t3_desktop_components.jpg",
                "Windows desktop anatomy: System Icons, Wallpaper, Taskbar, and System Tray",
                "विंडोज़ डेस्कटॉप के मुख्य घटक: सिस्टम आइकन, टास्कबार और सिस्टम ट्रे",
                "વિન્ડોઝ ડેસ્કટોપના મુખ્ય ઘટકો: સિસ્ટમ આઇકોન, ટાસ્કબાર અને સિસ્ટમ ટ્રે")
        ),
        (3 to 4) to listOf(
            screen("c3_t4_start_taskbar.jpg",
                "Navigating the Windows Start Menu, Taskbar, Power Options, and Quick Settings",
                "विंडोज़ स्टार्ट मेनू, टास्कबार, पावर विकल्प और क्विक सेटिंग्स इंटरफ़ेस",
                "વિન્ડોઝ સ્ટાર્ટ મેનુ, ટાસ્કબાર, પાવર વિકલ્પો અને ક્વિક સેટિંગ્સ")
        ),
        (3 to 5) to listOf(
            screen("c3_t5_icons_shortcuts.jpg",
                "Desktop icons, shortcut (.lnk) behavior, and Windows Personalization settings",
                "डेस्कटॉप आइकन, शॉर्टकट (.lnk) और विंडोज़ पर्सनलाइज़ेशन सेटिंग्स",
                "ડેસ્કટોપ આઇકોન, શોર્ટકટ (.lnk) અને વિન્ડોઝ પર્સનલાઇઝેશન સેટિંગ્સ")
        ),
        (3 to 6) to listOf(
            diagram("c3_t6_file_folder_rules.jpg",
                "Windows hierarchical folder paths, common file extensions, and naming rules",
                "विंडोज़ फ़ाइल पाथ संरचना, सामान्य फ़ाइल एक्सटेंशन और नामकरण नियम",
                "વિન્ડોઝ ફાઇલ પાથ રચના, સામાન્ય ફાઇલ એક્સટેન્શન અને નામકરણ નિયમો")
        ),
        (3 to 7) to listOf(
            screen("lesson_windows_explorer.jpg",
                "Windows File Explorer displaying drives, folders, and file details view",
                "विंडोज़ फ़ाइल एक्सप्लोरर में ड्राइव, फ़ोल्डर और विवरण दृश्य",
                "વિન્ડોઝ ફાઇલ એક્સપ્લોરરમાં ડ્રાઇવ, ફોલ્ડર અને વિગતવાર દૃશ્ય"),
            screen("c3_t7_explorer_panes.jpg",
                "File Explorer Navigation Pane, Address Bar, Views, and Preview Pane (Win + E)",
                "फ़ाइल एक्सप्लोरर नेविगेशन पेन, एड्रेस बार और प्रीव्यू पेन (Win + E)",
                "ફાઇલ એક્સપ્લોરર નેવિગેશન પેન, એડ્રેસ બાર અને પ્રીવ્યૂ પેન (Win + E)")
        ),
        (3 to 8) to listOf(
            ref("c3_t8_file_operations.jpg",
                "Creating, copying, moving, renaming, and deleting files with keyboard shortcuts",
                "फ़ाइल और फ़ोल्डर बनाने, कॉपी, मूव, रीनेम और डिलीट करने की शॉर्टकट कुंजियाँ",
                "ફાઇલ અને ફોલ્ડર બનાવવા, કોપી, મૂવ, રીનેમ અને ડિલીટ કરવાના શોર્ટકટ")
        ),
        (3 to 9) to listOf(
            diagram("c3_t9_recycle_bin.jpg",
                "Recycle Bin restoration workflow vs Shift + Delete permanent deletion",
                "रीसायकल बिन से फ़ाइल पुनर्प्राप्ति प्रक्रिया बनाम Shift + Delete",
                "રીસાઇકલ બિનમાંથી ફાઇલ પુનઃપ્રાપ્તિ પ્રક્રિયા વિરુદ્ધ Shift + Delete")
        ),
        (3 to 10) to listOf(
            screen("lesson_windows_settings.jpg",
                "Windows Settings dashboard for system, network, apps, and personalization",
                "सिस्टम, नेटवर्क और एप्स के लिए विंडोज़ सेटिंग्स डैशबोर्ड",
                "સિસ્ટમ, નેટવર્ક અને એપ્સ માટે વિન્ડોઝ સેટિંગ્સ ડેશબોર્ડ"),
            ref("c3_t10_control_panel_vs_settings.jpg",
                "Comparison of Modern Windows Settings (Win + I) and Classic Control Panel",
                "आधुनिक विंडोज़ सेटिंग्स (Win + I) और क्लासिक कंट्रोल पैनल की तुलना",
                "આધુનિક વિન્ડોઝ સેટિંગ્સ (Win + I) અને ક્લાસિક કંટ્રોલ પેનલની તુલના")
        ),
        (3 to 11) to listOf(
            screen("c3_t11_user_accounts.jpg",
                "Windows User Accounts: Administrator vs Standard accounts, UAC, and Win + L",
                "विंडोज़ यूज़र अकाउंट: एडमिनिस्ट्रेटर बनाम स्टैंडर्ड अकाउंट और UAC सुरक्षा",
                "વિન્ડોઝ યુઝર એકાઉન્ટ: એડમિનિસ્ટ્રેટર વિરુદ્ધ સ્ટાન્ડર્ડ એકાઉન્ટ અને UAC")
        ),
        (3 to 12) to listOf(
            screen("c3_t12_system_tools.jpg",
                "Built-in Windows utilities: Task Manager, Disk Cleanup, Snipping Tool, Optimize Drives",
                "विंडोज़ सिस्टम टूल्स: टास्क मैनेजर, डिस्क क्लीनअप, स्निपिंग टूल और ऑप्टिमाइज़ ड्राइव",
                "વિન્ડોઝ સિસ્ટમ ટૂલ્સ: ટાસ્ક મેનેજર, ડિસ્ક ક્લીનઅપ અને સ્નિપિંગ ટૂલ")
        ),
        (3 to 13) to listOf(
            screen("c3_t13_install_uninstall.jpg",
                "Installing .exe/.msi software packages and cleanly uninstalling via Installed Apps",
                "सॉफ़्टवेयर (.exe/.msi) इंस्टॉल करना और Installed Apps से सुरक्षित अनइंस्टॉल करना",
                "સોફ્ટવેર (.exe/.msi) ઇન્સ્ટોલ કરવું અને Installed Apps થી અનઇન્સ્ટોલ કરવું")
        ),
        (3 to 14) to listOf(
            screen("c3_t14_windows_security.jpg",
                "Windows Defender Antivirus, Firewall, Safe Mode, and System Restore troubleshooting",
                "विंडोज़ डिफ़ेंडर एंटीवायरस, फ़ायरवॉल, सेफ़ मोड और सिस्टम रिस्टोर",
                "વિન્ડોઝ ડિફેન્ડર એન્ટિવાયરસ, ફાયરવોલ, સેફ મોડ અને સિસ્ટમ રિસ્ટોર")
        ),

        // ==================== CHAPTER 4: DOS, UNIX & Linux (15 Topics) ====================
        (4 to 1) to listOf(
            diagram("c4_t1_os_types_functions.jpg",
                "Classification of Operating Systems: Single-User, Multi-User, RTOS, Distributed, Mobile",
                "ऑपरेटिंग सिस्टम के प्रकार: सिंगल-यूज़र, मल्टी-यूज़र, RTOS और मोबाइल OS",
                "ઓપરેટિંગ સિસ્ટમના પ્રકારો: સિંગલ-યુઝર, મલ્ટી-યુઝર, RTOS અને મોબાઇલ OS")
        ),
        (4 to 2) to listOf(
            diagram("c4_t2_dos_intro.jpg",
                "MS-DOS booting sequence: POST/BIOS -> IO.SYS -> MSDOS.SYS -> COMMAND.COM",
                "MS-DOS बूटिंग क्रम: POST/BIOS -> IO.SYS -> MSDOS.SYS -> COMMAND.COM",
                "MS-DOS બૂટિંગ ક્રમ: POST/BIOS -> IO.SYS -> MSDOS.SYS -> COMMAND.COM")
        ),
        (4 to 3) to listOf(
            ref("c4_t3_dos_features_limits.jpg",
                "Core features vs technical limitations of MS-DOS (8.3 naming, single-tasking)",
                "MS-DOS की मुख्य विशेषताएँ बनाम प्रमुख सीमाएँ (8.3 नामकरण, सिंगल-टास्किंग)",
                "MS-DOS ની મુખ્ય વિશેષતાઓ વિરુદ્ધ મર્યાદાઓ (8.3 નામકરણ, સિંગલ-ટાસ્કિંગ)")
        ),
        (4 to 4) to listOf(
            screen("lesson_dos_command.jpg",
                "Authentic Windows/DOS Command Prompt window running live directory commands",
                "लाइव डायरेक्टरी कमांड चलाता हुआ वास्तविक DOS कमांड प्रॉम्प्ट इंटरफ़ेस",
                "લાઇવ ડિરેક્ટરી કમાન્ડ ચલાવતું વાસ્તવિક DOS કમાન્ડ પ્રોમ્પ્ટ ઇન્ટરફેસ"),
            screen("c4_t4_dos_prompt_anatomy.jpg",
                "DOS prompt anatomy, command switches (/P, /W), and wildcard matching (* and ?)",
                "DOS प्रॉम्प्ट संरचना, कमांड स्विच (/P, /W) और वाइल्डकार्ड (* तथा ?)",
                "DOS પ્રોમ્પ્ટ રચના, કમાન્ડ સ્વિચ (/P, /W) અને વાઇલ્ડકાર્ડ (* અને ?)")
        ),
        (4 to 5) to listOf(
            ref("c4_t5_dos_internal_external.jpg",
                "Comparison of Internal (COMMAND.COM) vs External (.EXE/.COM) DOS commands",
                "इंटरनल (COMMAND.COM) बनाम एक्सटर्नल (.EXE/.COM) DOS कमांड की तुलना",
                "ઇન્ટરનલ (COMMAND.COM) વિરુદ્ધ એક્સટર્નલ (.EXE/.COM) DOS કમાન્ડની તુલના")
        ),
        (4 to 6) to listOf(
            screen("c4_t6_dos_commands_live.jpg",
                "Practical DOS terminal session: MD, CD, COPY CON, TYPE, REN, ATTRIB, DIR, TREE",
                "प्रमुख DOS कमांड अभ्यास: MD, CD, COPY CON, TYPE, REN, ATTRIB, DIR, TREE",
                "મહત્વના DOS કમાન્ડ અભ્યાસ: MD, CD, COPY CON, TYPE, REN, ATTRIB, DIR, TREE")
        ),
        (4 to 7) to listOf(
            diagram("c4_t7_unix_intro.jpg",
                "UNIX origins at Bell Labs, multi-user time-sharing, and 'everything is a file' philosophy",
                "बेल लैब्स में UNIX का इतिहास, मल्टी-यूज़र आर्किटेक्चर और मूल सिद्धांत",
                "બેલ લેબ્સમાં UNIX નો ઇતિહાસ, મલ્ટી-યુઝર આર્કિટેક્ચર અને મૂળ સિદ્ધાંતો")
        ),
        (4 to 8) to listOf(
            diagram("c4_t8_unix_architecture.jpg",
                "4-layer UNIX architecture: Hardware, Kernel, Shell, and User Utilities",
                "UNIX की चार-स्तरीय संरचना: हार्डवेयर, कर्नेल, शेल और यूटिलिटीज़",
                "UNIX ની ચાર-સ્તરીય રચના: હાર્ડવેર, કર્નેલ, શેલ અને યુટિલિટીઝ")
        ),
        (4 to 9) to listOf(
            diagram("c4_t9_unix_filesystem.jpg",
                "UNIX inverted-tree directory hierarchy starting at root (/): /bin, /etc, /home, /var",
                "रूट (/) से प्रारंभ होने वाली UNIX डायरेक्टरी संरचना: /bin, /etc, /home, /var",
                "રૂટ (/) થી શરૂ થતી UNIX ડિરેક્ટરી રચના: /bin, /etc, /home, /var")
        ),
        (4 to 10) to listOf(
            diagram("c4_t10_linux_intro.jpg",
                "Introduction to GNU/Linux open-source ecosystem, GPL license, and global adoption",
                "GNU/Linux ओपन-सोर्स इकोसिस्टम, GPL लाइसेंस और इसके वैश्विक उपयोग",
                "GNU/Linux ઓપન-સોર્સ ઇકોસિસ્ટમ, GPL લાઇસન્સ અને વૈશ્વિક ઉપયોગ")
        ),
        (4 to 11) to listOf(
            diagram("c4_t11_linux_distros.jpg",
                "Major Linux distributions (Ubuntu, Mint, Fedora, Debian, Kali, RHEL) and use cases",
                "प्रमुख लिनक्स वितरण (Ubuntu, Mint, Fedora, Debian, Kali, RHEL) और उपयोग",
                "મુખ્ય લિનક્સ વિતરણો (Ubuntu, Mint, Fedora, Debian, Kali, RHEL) અને ઉપયોગ")
        ),
        (4 to 12) to listOf(
            screen("lesson_ubuntu_desktop.jpg",
                "Authentic Ubuntu Linux GNOME desktop environment with dock and file manager",
                "उबंटू लिनक्स GNOME डेस्कटॉप इंटरफ़ेस, डॉक और फ़ाइल मैनेजर",
                "ઉબન્ટુ લિનક્સ GNOME ડેસ્કટોપ ઇન્ટરફેસ, ડોક અને ફાઇલ મેનેજર"),
            diagram("c4_t12_linux_desktop_env.jpg",
                "Comparison of Linux desktop environments: GNOME, KDE Plasma, and lightweight XFCE",
                "लिनक्स डेस्कटॉप वातावरण की तुलना: GNOME, KDE Plasma और XFCE",
                "લિનક્સ ડેસ્કટોપ વાતાવરણની તુલના: GNOME, KDE Plasma અને XFCE")
        ),
        (4 to 13) to listOf(
            diagram("c4_t13_linux_fhs_tree.jpg",
                "Linux Filesystem Hierarchy Standard (FHS) paths and rwx numeric chmod permissions",
                "लिनक्स फ़ाइल सिस्टम पदानुक्रम (FHS) और rwx न्यूमेरिक chmod अनुमतियाँ",
                "લિનક્સ ફાઇલ સિસ્ટમ (FHS) અને rwx ન્યુમેરિક chmod પરવાનગીઓ")
        ),
        (4 to 14) to listOf(
            screen("lesson_linux_shell.jpg",
                "Authentic Ubuntu Linux Bash terminal executing file and system commands",
                "फ़ाइल और सिस्टम कमांड चलाता हुआ वास्तविक उबंटू लिनक्स बैश टर्मिनल",
                "ફાઇલ અને સિસ્ટમ કમાન્ડ ચલાવતું વાસ્તવિક ઉબન્ટુ લિનક્સ બેશ ટર્મિનલ"),
            screen("c4_t14_linux_bash_commands.jpg",
                "Essential Linux Bash commands walkthrough: pwd, ls -la, mkdir, cp, grep, chmod, cat",
                "आवश्यक लिनक्स बैश कमांड्स: pwd, ls -la, mkdir, cp, grep, chmod, cat",
                "મહત્વપૂર્ણ લિનક્સ બેશ કમાન્ડ્સ: pwd, ls -la, mkdir, cp, grep, chmod, cat")
        ),
        (4 to 15) to listOf(
            ref("c4_t15_dos_unix_linux_diff.jpg",
                "Comprehensive comparison matrix: MS-DOS vs UNIX vs Linux",
                "MS-DOS, UNIX और Linux के बीच संपूर्ण तुलनात्मक तालिका",
                "MS-DOS, UNIX અને Linux વચ્ચેનું સંપૂર્ણ તુલનાત્મક કોષ્ટક")
        ),

        // ==================== CHAPTER 5: Word Processing with MS-Word (18 Topics) ====================
        (5 to 1) to listOf(
            diagram("c5_t1_word_processing_intro.jpg",
                "Introduction to word processing, key advantages, and popular software tools",
                "वर्ड प्रोसेसिंग का परिचय, मुख्य लाभ और लोकप्रिय वर्ड प्रोसेसर सॉफ़्टवेयर",
                "વર્ડ પ્રોસેસિંગનો પરિચય, મુખ્ય ફાયદા અને લોકપ્રિય સોફ્ટવેર")
        ),
        (5 to 2) to listOf(
            screen("lesson_ms_word.jpg",
                "Authentic Microsoft Word desktop workspace displaying a formatted document",
                "फ़ॉर्मेट किए गए दस्तावेज़ के साथ वास्तविक माइक्रोसॉफ्ट वर्ड इंटरफ़ेस",
                "ફોર્મેટ કરેલા દસ્તાવેજ સાથે વાસ્તવિક માઇક્રોસોફ્ટ વર્ડ વર્કસ્પેસ"),
            screen("c5_t2_msword_overview.jpg",
                "MS-Word workspace overview and standard document formats (.docx, .pdf, .dotx)",
                "MS-Word कार्यक्षेत्र परिचय और मानक फ़ाइल फ़ॉर्मेट (.docx, .pdf, .dotx)",
                "MS-Word વર્કસ્પેસ પરિચય અને પ્રમાણભૂત ફાઇલ ફોર્મેટ (.docx, .pdf, .dotx)")
        ),
        (5 to 3) to listOf(
            diagram("c5_t3_word_features_uses.jpg",
                "Core features (WYSIWYG, styles, proofing, Mail Merge) and office applications of MS-Word",
                "MS-Word की प्रमुख विशेषताएँ और कार्यालयों में इसके व्यावहारिक उपयोग",
                "MS-Word ની મુખ્ય વિશેષતાઓ અને ઓફિસોમાં તેના વાસ્તવિક ઉપયોગો")
        ),
        (5 to 4) to listOf(
            screen("c5_t4_word_ribbon_ui.jpg",
                "MS-Word interface anatomy: Title Bar, Tabbed Ribbon, Ruler, Document Area, Status Bar",
                "MS-Word इंटरफ़ेस संरचना: टाइटल बार, रिबन टैब्स, रूलर और स्टेटस बार",
                "MS-Word ઇન્ટરફેસ રચના: ટાઇટલ બાર, રિબન ટેબ્સ, રૂલર અને સ્ટેટસ બાર")
        ),
        (5 to 5) to listOf(
            screen("c5_t5_word_file_ops.jpg",
                "Backstage File operations: New (Ctrl+N), Open (Ctrl+O), Save (Ctrl+S), Save As (F12)",
                "फ़ाइल संचालन: नया दस्तावेज़ (Ctrl+N), खोलें (Ctrl+O), सेव (Ctrl+S) और Save As (F12)",
                "ફાઇલ કામગીરી: નવું ડોક્યુમેન્ટ (Ctrl+N), ઓપન (Ctrl+O), સેવ (Ctrl+S), Save As (F12)")
        ),
        (5 to 6) to listOf(
            screen("c5_t6_word_edit_select.jpg",
                "Text selection shortcuts, Cut/Copy/Paste, Undo/Redo, and Office Clipboard workflow",
                "टेक्स्ट चयन तकनीक, Cut/Copy/Paste, Undo/Redo और क्लिपबोर्ड उपयोग",
                "ટેક્સ્ટ સિલેક્શન, Cut/Copy/Paste, Undo/Redo અને ક્લિપબોર્ડ ઉપયોગ")
        ),
        (5 to 7) to listOf(
            screen("lesson_word_formatting.jpg",
                "Microsoft Word document demonstrating typography, colors, styles, and layout formatting",
                "फ़ॉन्ट, रंग और स्टाइल फ़ॉर्मेटिंग दर्शाता हुआ MS-Word दस्तावेज़",
                "ફોન્ટ, રંગ અને સ્ટાઇલ ફોર્મેટિંગ દર્શાવતું MS-Word ડોક્યુમેન્ટ"),
            screen("c5_t7_font_formatting.jpg",
                "Font formatting tools: Bold/Italic/Underline, Subscript/Superscript, Change Case, Format Painter",
                "टेक्स्ट फ़ॉर्मेटिंग टूल्स: बोल्ड, इटैलिक, सबस्क्रिप्ट, सुपरस्क्रिप्ट और फ़ॉर्मेट पेंटर",
                "ટેક્સ્ટ ફોર્મેટિંગ ટૂલ્સ: બોલ્ડ, ઇટાલિક, સબસ્ક્રિપ્ટ, સુપરસ્ક્રિપ્ટ અને ફોર્મેટ પેઇન્ટર")
        ),
        (5 to 8) to listOf(
            screen("c5_t8_paragraph_formatting.jpg",
                "Paragraph alignments (Left, Center, Right, Justify), indentation, and line spacing",
                "पैराग्राफ़ अलाइनमेंट (Left, Center, Right, Justify), इंडेंट और लाइन स्पेसिंग",
                "પેરેગ્રાફ અલાઇનમેન્ટ (Left, Center, Right, Justify), ઇન્ડેન્ટ અને લાઇન સ્પેસિંગ")
        ),
        (5 to 9) to listOf(
            screen("c5_t9_bullets_numbering.jpg",
                "Creating Bulleted, Numbered, and Multilevel outline lists in MS-Word",
                "MS-Word में बुलेटेड, नंबर्ड और मल्टीलेवल सूचियाँ बनाना",
                "MS-Word માં બુલેટેડ, નંબર્ડ અને મલ્ટિલેવલ યાદીઓ બનાવવી")
        ),
        (5 to 10) to listOf(
            screen("c5_t10_page_layout.jpg",
                "Page Layout setup: Margins, Portrait vs Landscape orientation, A4 size, and columns",
                "पेज लेआउट सेटअप: मार्जिन, पोर्ट्रेट/लैंडस्केप ओरिएंटेशन, A4 आकार और कॉलम",
                "પેજ લેઆઉટ સેટઅપ: માર્જિન, પોર્ટ્રેટ/લેન્ડસ્કેપ ઓરિએન્ટેશન, A4 સાઇઝ અને કોલમ")
        ),
        (5 to 11) to listOf(
            screen("c5_t11_word_tables.jpg",
                "Inserting and styling Word tables with Merge Cells, Split Cells, Shading, and Formulas",
                "MS-Word में टेबल बनाना, सेल मर्ज/स्प्लिट, शेडिंग और फ़ॉर्मूला उपयोग",
                "MS-Word માં ટેબલ બનાવવું, સેલ મર્જ/સ્પ્લિટ, શેડિંગ અને ફોર્મ્યુલા")
        ),
        (5 to 12) to listOf(
            screen("c5_t12_pictures_shapes.jpg",
                "Inserting Pictures with Wrap Text, Shapes, SmartArt diagrams, Equations, and Symbols",
                "दस्तावेज़ में चित्र, टेक्स्ट रैपिंग, शेप्स, स्मार्टआर्ट और सिंबल जोड़ना",
                "દસ્તાવેજમાં ચિત્રો, ટેક્સ્ટ રેપિંગ, શેપ્સ, સ્માર્ટઆર્ટ અને સિમ્બોલ ઉમેરવા")
        ),
        (5 to 13) to listOf(
            screen("c5_t13_header_footer.jpg",
                "Configuring repeating Headers, Footers, and automatic dynamic Page Numbers",
                "दस्तावेज़ में हेडर, फ़ुटर और स्वचालित पेज नंबर जोड़ना",
                "દસ્તાવેજમાં હેડર, ફૂટર અને ઓટોમેટિક પેજ નંબર ઉમેરવા")
        ),
        (5 to 14) to listOf(
            screen("c5_t14_find_replace.jpg",
                "Using Find (Ctrl+F), Replace (Ctrl+H), and Go To (Ctrl+G) for bulk document edits",
                "तेज़ संपादन के लिए Find (Ctrl+F), Replace (Ctrl+H) और Go To (Ctrl+G)",
                "ઝડપી એડિટિંગ માટે Find (Ctrl+F), Replace (Ctrl+H) અને Go To (Ctrl+G)")
        ),
        (5 to 15) to listOf(
            screen("c5_t15_spell_grammar.jpg",
                "MS-Word Proofing: Red spelling underlines, blue grammar alerts, Editor (F7), Thesaurus",
                "MS-Word प्रूफ़िंग: लाल स्पेलिंग रेखा, नीली ग्रामर रेखा, एडिटर (F7) और थिसॉरस",
                "MS-Word પ્રૂફિંગ: લાલ સ્પેલિંગ લાઇન, ભૂરી ગ્રામર લાઇન, એડિટર (F7) અને થિસોરસ")
        ),
        (5 to 16) to listOf(
            screen("c5_t16_mail_merge.jpg",
                "Mail Merge workflow combining Main Document template, Excel data source, and Merge Fields",
                "मेल मर्ज प्रक्रिया: मुख्य दस्तावेज़, एक्सेल डेटा स्रोत और मर्ज फ़ील्ड्स का संयोजन",
                "મેઇલ મર્જ પ્રક્રિયા: મુખ્ય દસ્તાવેજ, એક્સેલ ડેટા સોર્સ અને મર્જ ફીલ્ડ્સ")
        ),
        (5 to 17) to listOf(
            screen("c5_t17_print_preview.jpg",
                "Print Preview (Ctrl+P), page range selection, duplex printing, and Export to PDF",
                "प्रिंट प्रीव्यू (Ctrl+P), पेज रेंज चयन, डुप्लेक्स प्रिंटिंग और PDF निर्यात",
                "પ્રિન્ટ પ્રીવ્યૂ (Ctrl+P), પેજ રેન્જ પસંદગી, ડુપ્લેક્સ પ્રિન્ટિંગ અને PDF એક્સપોર્ટ")
        ),
        (5 to 18) to listOf(
            screen("c5_t18_professional_doc.jpg",
                "Professional document design checklist: typography, Styles, clean margins, and PDF export",
                "व्यावसायिक दस्तावेज़ और रिज़्यूमे तैयार करने की सर्वोत्तम डिज़ाइन जाँच सूची",
                "વ્યાવસાયિક દસ્તાવેજ અને રિઝ્યુમે બનાવવા માટેની શ્રેષ્ઠ ડિઝાઇન ચેકલિસ્ટ")
        ),

        // ==================== CHAPTER 6: Spreadsheet Application MS-Excel (10 Topics) ====================
        (6 to 1) to listOf(
            diagram("c6_t1_spreadsheet_intro.jpg",
                "Spreadsheet fundamentals: rows, columns, cell addresses, workbooks, and office uses",
                "स्प्रेडशीट की मूल बातें: पंक्तियाँ, कॉलम, सेल एड्रेस और व्यावहारिक उपयोग",
                "સ્પ્રેડશીટની મૂળભૂત બાબતો: રો, કોલમ, સેલ એડ્રેસ અને ઉપયોગો")
        ),
        (6 to 2) to listOf(
            screen("lesson_ms_excel.jpg",
                "Authentic Microsoft Excel spreadsheet workspace with formulas and formatted table",
                "फ़ॉर्मूला और फ़ॉर्मेटेड टेबल के साथ वास्तविक माइक्रोसॉफ्ट एक्सेल इंटरफ़ेस",
                "ફોર્મ્યુલા અને ફોર્મેટેડ ટેબલ સાથે વાસ્તવિક માઇક્રોસોફ્ટ એક્સેલ ઇન્ટરફેસ"),
            screen("c6_t2_excel_workbook_ui.jpg",
                "Excel interface anatomy: Name Box, Formula Bar, Active Cell, Fill Handle, and Sheet Tabs",
                "एक्सेल इंटरफ़ेस घटक: नेम बॉक्स, फ़ॉर्मूला बार, एक्टिव सेल, फ़िल हैंडल और शीट टैब",
                "એક્સેલ ઇન્ટરફેસ ઘટકો: નેમ બોક્સ, ફોર્મ્યુલા બાર, એક્ટિવ સેલ અને શીટ ટેબ્સ")
        ),
        (6 to 3) to listOf(
            screen("c6_t3_cell_data_format.jpg",
                "Formatting cell data in Excel: Currency, Date, Percentage, Wrap Text, and column widths",
                "एक्सेल सेल डेटा फ़ॉर्मेटिंग: मुद्रा, दिनांक, प्रतिशत, रैप टेक्स्ट और कॉलम चौड़ाई",
                "એક્સેલ સેલ ડેટા ફોર્મેટિંગ: ચલણ, તારીખ, ટકાવારી અને રેપ ટેક્સ્ટ")
        ),
        (6 to 4) to listOf(
            screen("c6_t4_cell_referencing.jpg",
                "Live Excel worksheet comparing Relative (A1), Absolute (\$E\$1), and Mixed references",
                "एक्सेल में रिलेटिव (A1), एब्सोल्यूट (\$E\$1) और मिक्स्ड सेल रेफरेंस का लाइव उदाहरण",
                "એક્સેલમાં રિલેટિવ (A1), એબ્સોલ્યુટ (\$E\$1) અને મિક્સ્ડ સેલ રેફરન્સનું ઉદાહરણ")
        ),
        (6 to 5) to listOf(
            screen("c6_t5_basic_formulas.jpg",
                "Excel invoice calculation using arithmetic operators (+, -, *, /) and BODMAS order",
                "अंकगणितीय ऑपरेटर (+, -, *, /) और BODMAS नियम से एक्सेल इनवॉइस गणना",
                "ગાણિતિક ઓપરેટર્સ (+, -, *, /) અને BODMAS નિયમથી એક્સેલ ગણતરી")
        ),
        (6 to 6) to listOf(
            screen("c6_t6_essential_functions.jpg",
                "Student marksheet using SUM, AVERAGE, COUNT, MIN, and MAX statistical functions",
                "SUM, AVERAGE, COUNT, MIN और MAX फ़ंक्शन के साथ छात्र अंकतालिका उदाहरण",
                "SUM, AVERAGE, COUNT, MIN અને MAX ફંક્શન સાથે વિદ્યાર્થી માર્કશીટ ઉદાહરણ")
        ),
        (6 to 7) to listOf(
            screen("c6_t7_logical_functions.jpg",
                "Automated PASS/FAIL exam evaluation using Excel IF, AND, and OR logical functions",
                "एक्सेल IF, AND और OR लॉजिकल फ़ंक्शन द्वारा स्वचालित PASS/FAIL परिणाम गणना",
                "એક્સેલ IF, AND અને OR લોજિકલ ફંક્શન દ્વારા ઓટોમેટિક PASS/FAIL પરિણામ")
        ),
        (6 to 8) to listOf(
            screen("lesson_excel_charts.jpg",
                "Authentic Excel data visualization dashboard displaying column, line, and pie charts",
                "कॉलम, लाइन और पाई चार्ट दर्शाता हुआ वास्तविक एक्सेल चार्ट डैशबोर्ड",
                "કોલમ, લાઇન અને પાઇ ચાર્ટ દર્શાવતું વાસ્તવિક એક્સેલ ચાર્ટ ડેશબોર્ડ"),
            screen("c6_t8_charts_sparklines.jpg",
                "Excel quarterly data table paired with live Bar Chart preview and Sparklines guide",
                "एक्सेल त्रैमासिक डेटा तालिका, लाइव बार चार्ट प्रीव्यू और स्पार्कलाइन गाइड",
                "એક્સેલ ત્રિમાસિક ડેટા ટેબલ, લાઇવ બાર ચાર્ટ પ્રીવ્યૂ અને સ્પાર્કલાઇન ગાઇડ")
        ),
        (6 to 9) to listOf(
            screen("c6_t9_sort_filter.jpg",
                "Sorting multi-column tables and applying AutoFilter (Ctrl+Shift+L) in MS-Excel",
                "MS-Excel में मल्टी-लेवल सॉर्टिंग और ऑटोफ़िल्टर (Ctrl+Shift+L) का उपयोग",
                "MS-Excel માં મલ્ટિ-લેવલ સોર્ટિંગ અને ઓટોફિલ્ટર (Ctrl+Shift+L) નો ઉપયોગ")
        ),
        (6 to 10) to listOf(
            screen("c6_t10_excel_print_setup.jpg",
                "Excel Page Setup: Print Area, Landscape orientation, Print Titles, and Fit to 1 Page",
                "एक्सेल पेज सेटअप: प्रिंट एरिया, लैंडस्केप, प्रिंट टाइटल्स और 1 पेज पर फ़िट करना",
                "એક્સેલ પેજ સેટઅપ: પ્રિન્ટ એરિયા, લેન્ડસ્કેપ, પ્રિન્ટ ટાઇટલ્સ અને ફિટ ટુ પેજ")
        ),

        // ==================== CHAPTER 7: PowerPoint Presentation (8 Topics) ====================
        (7 to 1) to listOf(
            diagram("c7_t1_ppt_intro.jpg",
                "Introduction to MS-PowerPoint, the 6x6 readability rule, and slide design principles",
                "MS-PowerPoint परिचय, 6x6 स्लाइड नियम और प्रभावी प्रेजेंटेशन डिज़ाइन सिद्धांत",
                "MS-PowerPoint પરિચય, 6x6 સ્લાઇડ નિયમ અને અસરકારક પ્રેઝન્ટેશન ડિઝાઇન")
        ),
        (7 to 2) to listOf(
            screen("lesson_ms_powerpoint.jpg",
                "Authentic Microsoft PowerPoint presentation workspace with slide thumbnails and canvas",
                "स्लाइड थंबनेल और डिज़ाइन कैनवास के साथ वास्तविक माइक्रोसॉफ्ट पावरपॉइंट इंटरफ़ेस",
                "સ્લાઇડ થંબનેલ્સ અને કેનવાસ સાથે વાસ્તવિક માઇક્રોસોફ્ટ પાવરપોઇન્ટ વર્કસ્પેસ"),
            screen("c7_t2_ppt_views_master.jpg",
                "PowerPoint Views (Normal, Slide Sorter, Notes) and Slide Master global theme control",
                "पावरपॉइंट व्यूज़ (Normal, Slide Sorter, Notes) और स्लाइड मास्टर नियंत्रण",
                "પાવરપોઇન્ટ વ્યૂઝ (Normal, Slide Sorter, Notes) અને સ્લાઇડ માસ્ટર નિયંત્રણ")
        ),
        (7 to 3) to listOf(
            screen("c7_t3_slide_layouts.jpg",
                "Creating new slides (Ctrl+M), using content placeholders, and standard slide layouts",
                "नई स्लाइड जोड़ना (Ctrl+M), प्लेसहोल्डर और मानक स्लाइड लेआउट चयन",
                "નવી સ્લાઇડ ઉમેરવી (Ctrl+M), પ્લેસહોલ્ડર અને પ્રમાણભૂત સ્લાઇડ લેઆઉટ")
        ),
        (7 to 4) to listOf(
            screen("c7_t4_wordart_smartart.jpg",
                "Designing visual PowerPoint slides with WordArt, Shapes, and Process SmartArt",
                "वर्डआर्ट, शेप्स और स्मार्टआर्ट आरेखों से आकर्षक पावरपॉइंट स्लाइड डिज़ाइन",
                "વર્ડઆર્ટ, શેપ્સ અને સ્માર્ટઆર્ટ આકૃતિઓથી આકર્ષક સ્લાઇડ ડિઝાઇન")
        ),
        (7 to 5) to listOf(
            screen("c7_t5_multimedia_slides.jpg",
                "Embedding HD pictures, background audio, and MP4 video clips into PowerPoint slides",
                "पावरपॉइंट स्लाइड में चित्र, ऑडियो नैरेशन और MP4 वीडियो क्लिप जोड़ना",
                "પાવરપોઇન્ટ સ્લાઇડમાં ચિત્રો, ઓડિયો અને MP4 વીડિયો ક્લિપ ઉમેરવી")
        ),
        (7 to 6) to listOf(
            screen("c7_t6_transitions_animations.jpg",
                "Slide Transitions between slides vs Entrance, Emphasis, and Exit Object Animations",
                "स्लाइड ट्रांजिशन बनाम ऑब्जेक्ट एनीमेशन (Entrance, Emphasis, Exit) पैनल",
                "સ્લાઇડ ટ્રાન્ઝિશન વિરુદ્ધ ઓબ્જેક્ટ એનિમેશન (Entrance, Emphasis, Exit)")
        ),
        (7 to 7) to listOf(
            screen("c7_t7_slideshow_delivery.jpg",
                "Slide Show setup: F5 start, Rehearse Timings, Presenter View, and live keyboard keys",
                "स्लाइड शो सेटअप: F5 शॉर्टकट, रिहर्स टाइमिंग और प्रेजेंटर व्यू नियंत्रण",
                "સ્લાઇડ શો સેટઅપ: F5 શોર્ટકટ, રિહર્સ ટાઇમિંગ અને પ્રેઝન્ટર વ્યૂ")
        ),
        (7 to 8) to listOf(
            screen("c7_t8_export_handouts.jpg",
                "Exporting PowerPoint decks to PDF or MP4 video and printing audience Handouts",
                "प्रेजेंटेशन को PDF/MP4 वीडियो में एक्सपोर्ट करना और हैंडआउट्स प्रिंट करना",
                "પ્રેઝન્ટેશનને PDF/MP4 વીડિયોમાં એક્સપોર્ટ કરવું અને હેન્ડઆઉટ્સ પ્રિન્ટ કરવા")
        ),

        // ==================== CHAPTER 8: Database Concepts & MySQL (10 Topics) ====================
        (8 to 1) to listOf(
            ref("c8_t1_dbms_vs_rdbms.jpg",
                "Comparison of Flat File Systems, basic DBMS, and modern Relational DBMS (RDBMS)",
                "फ़्लैट फ़ाइल सिस्टम, DBMS और रिलेशनल डेटाबेस (RDBMS) की तुलना",
                "ફ્લેટ ફાઇલ સિસ્ટમ, DBMS અને રિલેશનલ ડેટાબેઝ (RDBMS) ની તુલના")
        ),
        (8 to 2) to listOf(
            diagram("c8_t2_relational_tables.jpg",
                "Relational table terminology: Relation, Tuple (Row), Attribute (Column), Degree, Cardinality",
                "रिलेशनल टेबल शब्दावली: टेबल, टपल (रो), एट्रिब्यूट (कॉलम), डिग्री और कार्डिनैलिटी",
                "રિલેશનલ ટેબલ શબ્દાવલી: ટેબલ, ટપલ (રો), એટ્રિબ્યુટ (કોલમ), ડિગ્રી અને કાર્ડિનાલિટી")
        ),
        (8 to 3) to listOf(
            diagram("c8_t3_database_keys.jpg",
                "Relational keys explained: Primary Key, Candidate Key, Foreign Key, and Composite Key",
                "डेटाबेस कुंजियाँ: प्राइमरी की, कैंडिडेट की, फॉरेन की और कंपोज़िट की",
                "ડેટાબેઝ કી: પ્રાઇમરી કી, કેન્ડિડેટ કી, ફોરેન કી અને કમ્પોઝિટ કી")
        ),
        (8 to 4) to listOf(
            screen("lesson_mysql_workbench.jpg",
                "Authentic MySQL Workbench IDE showing schemas, SQL query editor, and result grid",
                "स्कीमा, SQL एडिटर और रिज़ल्ट ग्रिड के साथ वास्तविक MySQL Workbench इंटरफ़ेस",
                "સ્કીમા, SQL એડિટર અને રિઝલ્ટ ગ્રીડ સાથે વાસ્તવિક MySQL Workbench ઇન્ટરફેસ"),
            diagram("c8_t4_mysql_architecture.jpg",
                "SQL command categories: DDL, DML, DQL, DCL, TCL and MySQL client-server architecture",
                "SQL कमांड श्रेणियाँ (DDL, DML, DQL, DCL, TCL) और MySQL आर्किटेक्चर",
                "SQL કમાન્ડ પ્રકારો (DDL, DML, DQL, DCL, TCL) અને MySQL આર્કિટેક્ચર")
        ),
        (8 to 5) to listOf(
            screen("c8_t5_sql_ddl.jpg",
                "MySQL Workbench DDL session: CREATE DATABASE, CREATE TABLE, and ALTER TABLE",
                "MySQL Workbench DDL अभ्यास: CREATE DATABASE, CREATE TABLE और ALTER TABLE",
                "MySQL Workbench DDL અભ્યાસ: CREATE DATABASE, CREATE TABLE અને ALTER TABLE")
        ),
        (8 to 6) to listOf(
            screen("c8_t6_sql_dml.jpg",
                "MySQL Workbench DML session: INSERT INTO, UPDATE with WHERE, and DELETE rows",
                "MySQL Workbench DML अभ्यास: INSERT INTO, UPDATE (WHERE सहित) और DELETE",
                "MySQL Workbench DML અભ્યાસ: INSERT INTO, UPDATE (WHERE સાથે) અને DELETE")
        ),
        (8 to 7) to listOf(
            screen("c8_t7_sql_select_queries.jpg",
                "Querying MySQL tables with SELECT, WHERE filtering, ORDER BY DESC, and LIMIT",
                "SELECT, WHERE, ORDER BY और LIMIT के साथ MySQL डेटाबेस क्वेरी परिणाम",
                "SELECT, WHERE, ORDER BY અને LIMIT સાથે MySQL ડેટાબેઝ ક્વેરી પરિણામ")
        ),
        (8 to 8) to listOf(
            screen("c8_t8_sql_aggregates.jpg",
                "MySQL aggregate analytics using COUNT, AVG, MAX, MIN, GROUP BY, and HAVING",
                "COUNT, AVG, MAX, MIN, GROUP BY और HAVING के साथ MySQL एग्रीगेट क्वेरी",
                "COUNT, AVG, MAX, MIN, GROUP BY અને HAVING સાથે MySQL એગ્રીગેટ ક્વેરી")
        ),
        (8 to 9) to listOf(
            diagram("c8_t9_sql_joins_venn.jpg",
                "Visual SQL Table Joins Venn diagrams: INNER JOIN, LEFT JOIN, RIGHT JOIN, FULL OUTER JOIN",
                "SQL टेबल जॉइन वेन आरेख: INNER JOIN, LEFT JOIN, RIGHT JOIN और FULL OUTER JOIN",
                "SQL ટેબલ જોઇન વેન આકૃતિઓ: INNER JOIN, LEFT JOIN, RIGHT JOIN અને FULL OUTER JOIN")
        ),
        (8 to 10) to listOf(
            photo("lesson_photo_database_nas.jpg",
                "Enterprise multi-bay NAS storage array used for automated database backups",
                "स्वचालित डेटाबेस बैकअप के लिए प्रयुक्त एंटरप्राइज़ NAS स्टोरेज सिस्टम",
                "ઓટોમેટિક ડેટાબેઝ બેકઅપ માટે વપરાતી એન્ટરપ્રાઇઝ NAS સ્ટોરેજ સિસ્ટમ"),
            diagram("c8_t10_db_backup_security.jpg",
                "MySQL logical backup (mysqldump), restoration, and GRANT/REVOKE security controls",
                "MySQL डेटाबेस बैकअप (mysqldump), रिकवरी और GRANT/REVOKE उपयोगकर्ता सुरक्षा",
                "MySQL ડેટાબેઝ બેકઅપ (mysqldump), રિકવરી અને GRANT/REVOKE સુરક્ષા")
        )
    )
}
