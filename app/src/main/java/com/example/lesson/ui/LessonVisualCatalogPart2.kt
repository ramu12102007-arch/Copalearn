package com.example.lesson.ui

import com.example.lesson.model.LocalizedText

internal object LessonVisualCatalogPart2 {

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
    private val BADGE_CODE = LocalizedText(
        en = "Code & Live Output",
        hi = "कोड और लाइव आउटपुट",
        gu = "કોડ અને લાઇવ આઉટપુટ"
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

    private fun code(file: String, en: String, hi: String, gu: String) =
        LessonVisual(file, LocalizedText(en, hi, gu), BADGE_CODE)

    private fun diagram(file: String, en: String, hi: String, gu: String) =
        LessonVisual(file, LocalizedText(en, hi, gu), BADGE_DIAGRAM)

    private fun ref(file: String, en: String, hi: String, gu: String) =
        LessonVisual(file, LocalizedText(en, hi, gu), BADGE_REFERENCE)

    val chapters9To16: Map<Pair<Int, Int>, List<LessonVisual>> = mapOf(
        // ==================== CHAPTER 9: Network & Internet Concepts (8 Topics) ====================
        (9 to 1) to listOf(
            photo("lesson_photo_lan_office.jpg",
                "Real office local area network (LAN) connecting multiple computer workstations",
                "कई कंप्यूटर वर्कस्टेशनों को जोड़ने वाला वास्तविक ऑफिस लोकल एरिया नेटवर्क (LAN)",
                "અનેક કમ્પ્યુટર વર્કસ્ટેશનોને જોડતું વાસ્તવિક ઓફિસ લોકલ એરિયા નેટવર્ક (LAN)"),
            diagram("c9_t1_data_comm_model.jpg",
                "Five components of data communication and Simplex, Half-Duplex, Full-Duplex modes",
                "डेटा संचार के पाँच घटक तथा सिम्प्लेक्स, हाफ़-डुप्लेक्स व फुल-डुप्लेक्स मोड",
                "ડેટા કોમ્યુનિકેશનના પાંચ ઘટકો અને સિમ્પ્લેક્સ, હાફ-ડુપ્લેક્સ, ફુલ-ડુપ્લેક્સ મોડ")
        ),
        (9 to 2) to listOf(
            photo("lesson_network_server.jpg",
                "Structured enterprise network server rack powering institutional LAN and WAN links",
                "संस्थागत LAN और WAN कनेक्शन चलाने वाला एंटरप्राइज़ नेटवर्क सर्वर रैक",
                "સંસ્થાકીય LAN અને WAN જોડાણ ચલાવતો એન્ટરપ્રાઇઝ નેટવર્ક સર્વર રેક"),
            ref("c9_t2_pan_lan_man_wan.jpg",
                "Comparison of PAN, LAN, MAN, and WAN networks by range, speed, and examples",
                "दूरी, गति और उदाहरणों के आधार पर PAN, LAN, MAN और WAN नेटवर्क की तुलना",
                "અંતર, ઝડપ અને ઉદાહરણોના આધારે PAN, LAN, MAN અને WAN નેટવર્કની તુલના")
        ),
        (9 to 3) to listOf(
            diagram("c9_t3_network_topologies.jpg",
                "Geometric diagrams of Star, Bus, Ring, Mesh, and Hybrid network topologies",
                "स्टार, बस, रिंग, मेश और हाइब्रिड नेटवर्क टोपोलॉजी के ज्यामितीय आरेख",
                "સ્ટાર, બસ, રિંગ, મેશ અને હાઇબ્રિડ નેટવર્ક ટોપોલોજીની ભૌમિતિક આકૃતિઓ")
        ),
        (9 to 4) to listOf(
            photo("lesson_photo_network_cables.jpg",
                "Real transmission media cables: Cat6 Ethernet RJ-45, coaxial, and fiber optic patch cords",
                "वास्तविक नेटवर्क केबल: Cat6 ईथरनेट RJ-45, कोएक्सियल और ऑप्टिकल फ़ाइबर केबल",
                "વાસ્તવિક નેટવર્ક કેબલ: Cat6 ઇથરનેટ RJ-45, કોએક્સિયલ અને ઓપ્ટિકલ ફાઇબર"),
            ref("c9_t4_transmission_media.jpg",
                "Guided (wired) vs Unguided (wireless) transmission media comparison table",
                "गाइडेड (वायर्ड) बनाम अनगाइडेड (वायरलेस) ट्रांसमिशन मीडिया तुलना तालिका",
                "ગાઇડેડ (વાયર્ડ) વિરુદ્ધ અનગાઇડેડ (વાયરલેસ) ટ્રાન્સમિશન મીડિયા કોષ્ટક")
        ),
        (9 to 5) to listOf(
            photo("lesson_network_hardware.jpg",
                "Real networking hardware: multi-port Gigabit Ethernet switch and router with RJ-45 cables",
                "वास्तविक नेटवर्किंग हार्डवेयर: गीगाबिट ईथरनेट स्विच और राउटर कनेक्शन",
                "વાસ્તવિક નેટવર્કિંગ હાર્ડવેર: ગીગાબિટ ઇથરનેટ સ્વિચ અને રાઉટર કનેક્શન"),
            ref("c9_t5_network_devices.jpg",
                "Hub, Switch, Router, Modem, and Gateway comparison across OSI layers",
                "OSI लेयर के अनुसार हब, स्विच, राउटर, मॉडेम और गेटवे की तुलना",
                "OSI લેયર મુજબ હબ, સ્વિચ, રાઉટર, મોડેમ અને ગેટવેની તુલના")
        ),
        (9 to 6) to listOf(
            diagram("c9_t6_osi_tcpip_layers.jpg",
                "OSI 7-Layer reference model mapped alongside the 4-Layer TCP/IP protocol suite",
                "OSI 7-लेयर मॉडल और 4-लेयर TCP/IP प्रोटोकॉल सूट का समानांतर आरेख",
                "OSI 7-લેયર મોડેલ અને 4-લેયર TCP/IP પ્રોટોકોલ સૂટની સમાંતર આકૃતિ")
        ),
        (9 to 7) to listOf(
            ref("c9_t7_ip_addressing.jpg",
                "IPv4 Classes A/B/C, Subnet Masks, Private/Loopback IPs, DHCP, and 128-bit IPv6",
                "IPv4 क्लासेस A/B/C, सबनेट मास्क, DHCP और 128-बिट IPv6 एड्रेसिंग तालिका",
                "IPv4 ક્લાસ A/B/C, સબનેટ માસ્ક, DHCP અને 128-બિટ IPv6 એડ્રેસિંગ કોષ્ટક")
        ),
        (9 to 8) to listOf(
            diagram("c9_t8_internet_protocols.jpg",
                "Internet services and protocols: DNS, HTTP/HTTPS, FTP/SFTP, SMTP, IMAP, POP3, SSH",
                "इंटरनेट सेवाएँ और प्रोटोकॉल: DNS, HTTP/HTTPS, FTP, SMTP, IMAP, POP3 और SSH",
                "ઇન્ટરનેટ સેવાઓ અને પ્રોટોકોલ્સ: DNS, HTTP/HTTPS, FTP, SMTP, IMAP, POP3")
        ),

        // ==================== CHAPTER 10: Web Design with HTML (10 Topics) ====================
        (10 to 1) to listOf(
            diagram("c10_t1_www_browsers.jpg",
                "How web browsers request, download, and render HTML/CSS/JS pages from web servers",
                "वेब ब्राउज़र द्वारा वेब सर्वर से HTML/CSS/JS पृष्ठ लोड और रेंडर करने की प्रक्रिया",
                "વેબ બ્રાઉઝર દ્વારા વેબ સર્વરમાંથી HTML/CSS/JS પેજ લોડ અને રેન્ડર કરવાની પ્રક્રિયા")
        ),
        (10 to 2) to listOf(
            code("c10_t2_html_anatomy.jpg",
                "HTML5 document structure (DOCTYPE, html, head, title, body) with live browser preview",
                "HTML5 दस्तावेज़ संरचना (DOCTYPE, head, body) कोड और ब्राउज़र आउटपुट",
                "HTML5 દસ્તાવેજ રચના (DOCTYPE, head, body) કોડ અને બ્રાઉઝર આઉટપુટ")
        ),
        (10 to 3) to listOf(
            code("c10_t3_html_text_tags.jpg",
                "HTML headings (h1–h6), paragraphs, bold/italic/mark, sub/sup tags, and browser output",
                "HTML हेडिंग्स (h1–h6), पैराग्राफ़ और टेक्स्ट फ़ॉर्मेटिंग टैग्स व ब्राउज़र आउटपुट",
                "HTML હેડિંગ્સ (h1–h6), પેરેગ્રાફ અને ટેક્સ્ટ ફોર્મેટિંગ ટેગ્સ અને આઉટપુટ")
        ),
        (10 to 4) to listOf(
            code("c10_t4_html_links_images.jpg",
                "Hyperlinks (<a href>) and accessible images (<img src alt>) code with browser preview",
                "हाइपरलिंक (<a href>) और इमेज (<img src alt>) HTML कोड व ब्राउज़र प्रीव्यू",
                "હાઇપરલિંક (<a href>) અને ઇમેજ (<img src alt>) HTML કોડ અને બ્રાઉઝર પ્રીવ્યૂ")
        ),
        (10 to 5) to listOf(
            code("c10_t5_html_lists.jpg",
                "Unordered (<ul>), Ordered (<ol>), and Definition (<dl>) HTML lists with browser view",
                "अनऑर्डर्ड (<ul>), ऑर्डर्ड (<ol>) और डेफ़िनिशन (<dl>) HTML सूची उदाहरण",
                "અનઓર્ડર્ડ (<ul>), ઓર્ડર્ડ (<ol>) અને ડેફિનિશન (<dl>) HTML લિસ્ટ ઉદાહરણ")
        ),
        (10 to 6) to listOf(
            code("c10_t6_html_tables.jpg",
                "HTML <table>, <thead>, <tr>, <th>, <td>, and colspan attribute rendered in browser",
                "HTML टेबल टैग्स (<table>, <tr>, <th>, <td>, colspan) कोड व ब्राउज़र परिणाम",
                "HTML ટેબલ ટેગ્સ (<table>, <tr>, <th>, <td>, colspan) કોડ અને બ્રાઉઝર પરિણામ")
        ),
        (10 to 7) to listOf(
            code("c10_t7_html_forms.jpg",
                "Interactive HTML admission form with text, email, radio, checkbox, select, and submit",
                "टेक्स्ट, ईमेल, रेडियो, चेकबॉक्स और सबमिट बटन के साथ इंटरैक्टिव HTML फ़ॉर्म",
                "ટેક્સ્ટ, ઇમેઇલ, રેડિયો, ચેકબોક્સ અને સબમિટ બટન સાથે ઇન્ટરેક્ટિવ HTML ફોર્મ")
        ),
        (10 to 8) to listOf(
            screen("lesson_html_editor.jpg",
                "Authentic code editor workspace writing semantic HTML5 webpage markup",
                "सिमेंटिक HTML5 वेबपेज कोड लिखता हुआ वास्तविक कोड एडिटर इंटरफ़ेस",
                "સિમેન્ટિક HTML5 વેબપેજ કોડ લખતું વાસ્તવિક કોડ એડિટર ઇન્ટરફેસ"),
            diagram("c10_t8_html5_semantics.jpg",
                "HTML5 semantic layout tags (<header>, <nav>, <main>, <section>, <aside>, <footer>)",
                "HTML5 सिमेंटिक टैग्स (<header>, <nav>, <main>, <section>, <footer>) संरचना",
                "HTML5 સિમેન્ટિક ટેગ્સ (<header>, <nav>, <main>, <section>, <footer>) રચના")
        ),
        (10 to 9) to listOf(
            ref("c10_t9_css_integration.jpg",
                "Comparing Inline, Internal (<style>), and External (<link>) CSS styling methods",
                "इनलाइन, इंटरनल (<style>) और एक्सटर्नल (<link>) CSS स्टाइलिंग की तुलना",
                "ઇનલાઇન, ઇન્ટરનલ (<style>) અને એક્સટર્નલ (<link>) CSS સ્ટાઇલિંગની તુલના")
        ),
        (10 to 10) to listOf(
            code("c10_t10_complete_webpage.jpg",
                "Complete structured ITI COPA semantic HTML5 + CSS3 webpage code and live preview",
                "पूर्ण संरचित ITI COPA HTML5 + CSS3 वेबपेज कोड और लाइव ब्राउज़र प्रीव्यू",
                "સંપૂર્ણ સંરચિત ITI COPA HTML5 + CSS3 વેબપેજ કોડ અને લાઇવ બ્રાઉઝર પ્રીવ્યૂ")
        ),

        // ==================== CHAPTER 11: JavaScript Programming (11 Topics) ====================
        (11 to 1) to listOf(
            diagram("c11_t1_js_intro.jpg",
                "Introduction to client-side JavaScript, browser engines, and JavaScript vs Java",
                "क्लाइंट-साइड जावास्क्रिप्ट का परिचय, ब्राउज़र इंजन और JavaScript बनाम Java",
                "ક્લાયન્ટ-સાઇડ જાવાસ્ક્રિપ્ટનો પરિચય, બ્રાઉઝર એન્જિન અને JavaScript વિરુદ્ધ Java")
        ),
        (11 to 2) to listOf(
            code("c11_t2_js_console_debug.jpg",
                "Embedding external JavaScript and debugging with Chrome DevTools Console (F12)",
                "बाहरी जावास्क्रिप्ट जोड़ना और Chrome DevTools कंसोल (F12) से डिबगिंग",
                "એક્સટર્નલ જાવાસ્ક્રિપ્ટ જોડવી અને Chrome DevTools કન્સોલ (F12) થી ડિબગિંગ")
        ),
        (11 to 3) to listOf(
            code("c11_t3_js_variables_types.jpg",
                "JavaScript let, const, var scope rules and typeof primitive data types with output",
                "जावास्क्रिप्ट let, const, var स्कोप नियम और typeof डेटा प्रकार व आउटपुट",
                "જાવાસ્ક્રિપ્ટ let, const, var સ્કોપ નિયમો અને typeof ડેટા પ્રકારો")
        ),
        (11 to 4) to listOf(
            code("c11_t4_js_operators.jpg",
                "JavaScript arithmetic, logical, and loose (==) vs strict (===) equality operators",
                "जावास्क्रिप्ट अंकगणितीय, तार्किक तथा == बनाम === ऑपरेटर का लाइव आउटपुट",
                "જાવાસ્ક્રિપ્ટ ગાણિતિક, તાર્કિક અને == વિરુદ્ધ === ઓપરેટરનું લાઇવ આઉટપુટ")
        ),
        (11 to 5) to listOf(
            code("c11_t5_js_conditionals.jpg",
                "JavaScript if / else if / else grade calculator and switch-case syntax",
                "जावास्क्रिप्ट if / else if / else ग्रेड कैलकुलेटर और switch-case उदाहरण",
                "જાવાસ્ક્રિપ્ટ if / else if / else ગ્રેડ કેલ્ક્યુલેટર અને switch-case ઉદાહરણ")
        ),
        (11 to 6) to listOf(
            code("c11_t6_js_loops.jpg",
                "JavaScript for, while, and do-while iterative loops with live console output",
                "जावास्क्रिप्ट for, while और do-while लूप कोड व लाइव कंसोल आउटपुट",
                "જાવાસ્ક્રિપ્ટ for, while અને do-while લૂપ કોડ અને લાઇવ કન્સોલ આઉટપુટ")
        ),
        (11 to 7) to listOf(
            code("c11_t7_js_functions.jpg",
                "Defining JavaScript functions, ES6 arrow functions, parameters, and return values",
                "जावास्क्रिप्ट फ़ंक्शन, ES6 एरो फ़ंक्शन, पैरामीटर और रिटर्न वैल्यू उदाहरण",
                "જાવાસ્ક્રિપ્ટ ફંક્શન, ES6 એરો ફંક્શન, પેરામીટર અને રિટર્ન વેલ્યુ ઉદાહરણ")
        ),
        (11 to 8) to listOf(
            code("c11_t8_js_arrays_objects.jpg",
                "Working with JavaScript Arrays (.push, .length) and structured Key-Value Objects",
                "जावास्क्रिप्ट ऐरे (.push, .length) और ऑब्जेक्ट की-वैल्यू कोड व आउटपुट",
                "જાવાસ્ક્રિપ્ટ એરે (.push, .length) અને ઓબ્જેક્ટ કી-વેલ્યુ કોડ અને આઉટપુટ")
        ),
        (11 to 9) to listOf(
            screen("lesson_javascript_ide.jpg",
                "Authentic IDE workspace developing interactive JavaScript DOM scripts",
                "इंटरैक्टिव जावास्क्रिप्ट DOM स्क्रिप्ट लिखता हुआ वास्तविक IDE इंटरफ़ेस",
                "ઇન્ટરેક્ટિવ જાવાસ્ક્રિપ્ટ DOM સ્ક્રિપ્ટ લખતું વાસ્તવિક IDE ઇન્ટરફેસ"),
            code("c11_t9_js_dom_tree.jpg",
                "DOM Tree selection (getElementById, querySelector) updating live browser content",
                "DOM ट्री चयन (getElementById, querySelector) द्वारा लाइव वेबपेज अपडेट",
                "DOM ટ્રી પસંદગી (getElementById, querySelector) દ્વારા લાઇવ વેબપેજ અપડેટ")
        ),
        (11 to 10) to listOf(
            code("c11_t10_js_events.jpg",
                "JavaScript event handling with addEventListener, onclick, onsubmit, and onchange",
                "addEventListener, onclick, onsubmit और onchange जावास्क्रिप्ट इवेंट हैंडलिंग",
                "addEventListener, onclick, onsubmit અને onchange જાવાસ્ક્રિપ્ટ ઇવેન્ટ હેન્ડલિંગ")
        ),
        (11 to 11) to listOf(
            code("c11_t11_js_form_validation.jpg",
                "Client-side JavaScript form validation showing error alerts and valid input check",
                "क्लाइंट-साइड जावास्क्रिप्ट फ़ॉर्म वैलिडेशन और त्रुटि संदेश जाँच उदाहरण",
                "ક્લાયન્ટ-સાઇડ જાવાસ્ક્રિપ્ટ ફોર્મ વેલિડેશન અને ભૂલ સંદેશ ચકાસણી")
        ),

        // ==================== CHAPTER 12: Advance Excel & PowerBI (8 Topics) ====================
        (12 to 1) to listOf(
            screen("c12_t1_excel_lookups.jpg",
                "Advanced Excel lookup worksheet comparing VLOOKUP and modern XLOOKUP formulas",
                "VLOOKUP और आधुनिक XLOOKUP फ़ॉर्मूला दर्शाती हुई उन्नत एक्सेल वर्कशीट",
                "VLOOKUP અને આધુનિક XLOOKUP ફોર્મ્યુલા દર્શાવતી એડવાન્સ એક્સેલ વર્કશીટ")
        ),
        (12 to 2) to listOf(
            screen("c12_t2_index_match.jpg",
                "Flexible two-way lookup using combined INDEX and MATCH functions in Excel",
                "एक्सेल में INDEX और MATCH फ़ंक्शन के संयोजन से लचीला डेटा लुकअप",
                "એક્સેલમાં INDEX અને MATCH ફંક્શનના સંયોજનથી લવચીક ડેટા લુકઅપ")
        ),
        (12 to 3) to listOf(
            screen("c12_t3_validation_condfmt.jpg",
                "Excel Data Validation dropdown lists and Conditional Formatting alert highlights",
                "एक्सेल डेटा वैलिडेशन ड्रॉपडाउन सूची और कंडीशनल फ़ॉर्मेटिंग नियम",
                "એક્સેલ ડેટા વેલિડેશન ડ્રોપડાઉન લિસ્ટ અને કન્ડિશનલ ફોર્મેટિંગ નિયમો")
        ),
        (12 to 4) to listOf(
            screen("lesson_excel_pivot.jpg",
                "Authentic Microsoft Excel PivotTable and interactive data summary view",
                "डेटा सारांश दर्शाता हुआ वास्तविक माइक्रोसॉफ्ट एक्सेल पिवट टेबल इंटरफ़ेस",
                "ડેટા સારાંશ દર્શાવતું વાસ્તવિક માઇક્રોસોફ્ટ એક્સેલ પિવોટ ટેબલ ઇન્ટરફેસ"),
            screen("c12_t4_pivot_fields.jpg",
                "PivotTable Rows, Columns, Values, Filters layout paired with live PivotChart",
                "पिवट टेबल रो, कॉलम, वैल्यू, फ़िल्टर लेआउट और लाइव पिवट चार्ट सारांश",
                "પિવોટ ટેબલ રો, કોલમ, વેલ્યુ, ફિલ્ટર લેઆઉટ અને લાઇવ પિવોટ ચાર્ટ")
        ),
        (12 to 5) to listOf(
            screen("c12_t5_whatif_goalseek.jpg",
                "Excel What-If Analysis: Goal Seek loan EMI calculation and Scenario Manager",
                "एक्सेल व्हाट-इफ़ विश्लेषण: गोल सीक EMI गणना और सिनेरियो मैनेजर",
                "એક્સેલ વ્હોટ-ઇફ વિશ્લેષણ: ગોલ સીક EMI ગણતરી અને સિનારિયો મેનેજર")
        ),
        (12 to 6) to listOf(
            diagram("c12_t6_power_query_etl.jpg",
                "Power Query ETL data pipeline: Extract -> Transform -> Applied Steps -> Load",
                "पावर क्वेरी ETL डेटा पाइपलाइन: Extract -> Transform -> Load प्रक्रिया",
                "પાવર ક્વેરી ETL ડેટા પાઇપલાઇન: Extract -> Transform -> Load પ્રક્રિયા")
        ),
        (12 to 7) to listOf(
            diagram("c12_t7_powerbi_datamodel.jpg",
                "Power BI Desktop Star Schema data modeling with Fact, Dimension tables, and DAX",
                "पावर बीआई डेस्कटॉप स्टार स्कीमा डेटा मॉडलिंग: फ़ैक्ट व डाइमेंशन टेबल्स और DAX",
                "પાવર બીઆઈ ડેસ્કટોપ સ્ટાર સ્કીમા ડેટા મોડેલિંગ અને DAX માપદંડો")
        ),
        (12 to 8) to listOf(
            screen("lesson_powerbi_dashboard.jpg",
                "Authentic Power BI business intelligence analytics dashboard with KPI visuals",
                "KPI विज़ुअल्स के साथ वास्तविक पावर बीआई एनालिटिक्स डैशबोर्ड",
                "KPI વિઝ્યુઅલ્સ સાથે વાસ્તવિક પાવર બીઆઈ એનાલિટિક્સ ડેશબોર્ડ"),
            diagram("c12_t8_powerbi_kpi_visuals.jpg",
                "Interactive Power BI dashboard components: KPI cards, Slicers, Cross-Filtering, Drill-Down",
                "इंटरैक्टिव पावर बीआई डैशबोर्ड घटक: KPI कार्ड्स, स्लाइसर और ड्रिल-डाउन",
                "ઇન્ટરેક્ટિવ પાવર બીઆઈ ડેશબોર્ડ ઘટકો: KPI કાર્ડ્સ, સ્લાઇસર અને ડ્રિલ-ડાઉન")
        ),

        // ==================== CHAPTER 13: E-Commerce & Cloud Computing (8 Topics) ====================
        (13 to 1) to listOf(
            photo("lesson_photo_ecommerce_desk.jpg",
                "Online e-commerce shopping and order tracking from a modern desktop workstation",
                "डेस्कटॉप कंप्यूटर से ऑनलाइन ई-कॉमर्स शॉपिंग और ऑर्डर प्रबंधन",
                "ડેસ્કટોપ કમ્પ્યુટર પરથી ઓનલાઇન ઇ-કોમર્સ શોપિંગ અને ઓર્ડર ટ્રેકિંગ"),
            diagram("c13_t1_ecommerce_ecosystem.jpg",
                "End-to-end digital marketplace flow: Storefront -> Checkout -> Payment Gateway -> Delivery",
                "ई-कॉमर्स कार्यप्रवाह: स्टोरफ्रंट -> चेकआउट -> पेमेंट गेटवे -> ऑर्डर डिलीवरी",
                "ઇ-કોમર્સ કાર્યપ્રવાહ: સ્ટોરફ્રન્ટ -> ચેકઆઉટ -> પેમેન્ટ ગેટવે -> ડિલિવરી")
        ),
        (13 to 2) to listOf(
            diagram("c13_t2_ecommerce_models.jpg",
                "E-Commerce business models (B2B, B2C, C2C, G2C) with real-world Indian examples",
                "ई-कॉमर्स बिजनेस मॉडल (B2B, B2C, C2C, G2C) और वास्तविक भारतीय उदाहरण",
                "ઇ-કોમર્સ બિઝનેસ મોડલ્સ (B2B, B2C, C2C, G2C) અને વાસ્તવિક ભારતીય ઉદાહરણો")
        ),
        (13 to 3) to listOf(
            photo("lesson_ecommerce_payment.jpg",
                "Digital contactless payment and mobile UPI checkout at a modern workspace",
                "आधुनिक कार्यस्थल पर डिजिटल यूपीआई और कॉन्टैक्टलेस इलेक्ट्रॉनिक भुगतान",
                "આધુનિક કાર્યસ્થળે ડિજિટલ UPI અને કોન્ટેક્ટલેસ ઇલેક્ટ્રોનિક ચુકવણી"),
            diagram("c13_t3_digital_payments.jpg",
                "Electronic payment settlement pipeline: UPI QR, Payment Gateway, 2FA OTP, Bank settle",
                "इलेक्ट्रॉनिक भुगतान प्रक्रिया: UPI, पेमेंट गेटवे, 2FA प्रमाणीकरण और बैंक सेटलमेंट",
                "ઇલેક્ટ્રોનિક ચુકવણી પ્રક્રિયા: UPI, પેમેન્ટ ગેટવે, 2FA ચકાસણી અને સેટલમેન્ટ")
        ),
        (13 to 4) to listOf(
            diagram("c13_t4_ecommerce_ssl_security.jpg",
                "E-Commerce security pillars: HTTPS SSL/TLS padlock, PCI-DSS tokenization, consumer rights",
                "ई-कॉमर्स सुरक्षा: HTTPS SSL/TLS एन्क्रिप्शन, PCI-DSS और उपभोक्ता अधिकार",
                "ઇ-કોમર્સ સુરક્ષા: HTTPS SSL/TLS એન્ક્રિપ્શન, PCI-DSS અને ગ્રાહક અધિકારો")
        ),
        (13 to 5) to listOf(
            photo("lesson_cloud_datacenter.jpg",
                "Real hyperscale cloud computing data center aisle with high-density server racks",
                "उच्च-घनत्व सर्वर रैक वाला वास्तविक क्लाउड कंप्यूटिंग डेटा सेंटर",
                "ઉચ્ચ-ઘનતા સર્વર રેક ધરાવતું વાસ્તવિક ક્લાઉડ કમ્પ્યુટિંગ ડેટા સેન્ટર"),
            diagram("c13_t5_cloud_virtualization.jpg",
                "Cloud virtualization stack (Hardware -> Hypervisor -> Virtual Machines) and 5 NIST traits",
                "क्लाउड वर्चुअलाइजेशन संरचना (हार्डवेयर -> हाइपरवाइज़र -> वर्चुअल मशीन) और 5 गुण",
                "ક્લાઉડ વર્ચ્યુઅલાઇઝેશન રચના (હાર્ડવેર -> હાઇપરવાઇઝર -> વર્ચ્યુઅલ મશીન)")
        ),
        (13 to 6) to listOf(
            ref("c13_t6_iaas_paas_saas.jpg",
                "Cloud service delivery models comparison: IaaS vs PaaS vs SaaS responsibilities",
                "क्लाउड सेवा मॉडल तुलना: IaaS बनाम PaaS बनाम SaaS जिम्मेदारियाँ व उदाहरण",
                "ક્લાઉડ સર્વિસ મોડેલ તુલના: IaaS વિરુદ્ધ PaaS વિરુદ્ધ SaaS જવાબદારીઓ")
        ),
        (13 to 7) to listOf(
            diagram("c13_t7_cloud_deployment.jpg",
                "Four cloud deployment models: Public, Private, Hybrid, and Community Cloud",
                "चार क्लाउड परिनियोजन मॉडल: पब्लिक, प्राइवेट, हाइब्रिड और कम्युनिटी क्लाउड",
                "ચાર ક્લાઉડ ડિપ્લોયમેન્ટ મોડેલ્સ: પબ્લિક, પ્રાઇવેટ, હાઇબ્રિડ અને કોમ્યુનિટી")
        ),
        (13 to 8) to listOf(
            ref("c13_t8_cloud_storage.jpg",
                "Cloud storage platforms compared: Google Drive, Microsoft OneDrive, Dropbox, AWS S3",
                "क्लाउड स्टोरेज समाधान तुलना: Google Drive, OneDrive, Dropbox और AWS S3",
                "ક્લાઉડ સ્ટોરેજ પ્લેટફોર્મ તુલના: Google Drive, OneDrive, Dropbox અને AWS S3")
        ),

        // ==================== CHAPTER 14: Cyber Security & IT Act (8 Topics) ====================
        (14 to 1) to listOf(
            diagram("c14_t1_cia_triad.jpg",
                "The CIA Triad information security model: Confidentiality, Integrity, Availability",
                "सूचना सुरक्षा का CIA ट्रायड मॉडल: गोपनीयता, अखंडता और उपलब्धता",
                "માહિતી સુરક્ષાનું CIA ટ્રાયડ મોડેલ: ગોપનીયતા, અખંડિતતા અને ઉપલબ્ધતા")
        ),
        (14 to 2) to listOf(
            diagram("c14_t2_malware_types.jpg",
                "Malware classification guide: Virus, Worm, Trojan, Ransomware, Spyware, Rootkit",
                "मैलवेयर प्रकार: वायरस, वर्म, ट्रोजन, रैंसमवेयर, स्पाईवेयर और रूटकिट",
                "માલવેરના પ્રકારો: વાયરસ, વર્મ, ટ્રોજન, રેન્સમવેર, સ્પાયવેર અને રૂટકિટ")
        ),
        (14 to 3) to listOf(
            diagram("c14_t3_social_engineering.jpg",
                "Social engineering threats: Phishing red flags, Spoofing, Identity Theft, and defenses",
                "सोशल इंजीनियरिंग खतरे: फ़िशिंग, स्पूफ़िंग, पहचान चोरी और बचाव के नियम",
                "સોશિયલ એન્જિનિયરિંગ જોખમો: ફિશિંગ, સ્પૂફિંગ, ઓળખ ચોરી અને બચાવ")
        ),
        (14 to 4) to listOf(
            photo("lesson_cyber_security.jpg",
                "Real cybersecurity operations center (SOC) monitoring network threats and firewalls",
                "नेटवर्क खतरों और फ़ायरवॉल की निगरानी करता हुआ वास्तविक साइबर सुरक्षा केंद्र (SOC)",
                "નેટવર્ક જોખમો અને ફાયરવોલનું નિરીક્ષણ કરતું વાસ્તવિક સાયબર સુરક્ષા કેન્દ્ર"),
            diagram("c14_t4_defense_mechanisms.jpg",
                "Defense-in-Depth security layers: Firewall, IDS/IPS, Encrypted VPN, and Endpoint Antivirus",
                "बहु-स्तरीय साइबर सुरक्षा: फ़ायरवॉल, IDS/IPS, एन्क्रिप्टेड VPN और एंटीवायरस",
                "બહુ-સ્તરીય સાયબર સુરક્ષા: ફાયરવોલ, IDS/IPS, એન્ક્રિપ્ટેડ VPN અને એન્ટિવાયરસ")
        ),
        (14 to 5) to listOf(
            ref("c14_t5_cryptography.jpg",
                "Cryptography comparison: Symmetric (AES), Asymmetric (RSA Public/Private), and SHA Hashing",
                "क्रिप्टोग्राफ़ी तुलना: सिमेट्रिक (AES), असिमेट्रिक (RSA) और SHA हैशिंग",
                "ક્રિપ્ટોગ્રાફી તુલના: સિમેટ્રિક (AES), અસિમેટ્રિક (RSA) અને SHA હેશિંગ")
        ),
        (14 to 6) to listOf(
            photo("lesson_photo_security_token.jpg",
                "Real USB hardware FIDO2 security key used for phishing-resistant Two-Factor Authentication",
                "दो-चरणीय प्रमाणीकरण (2FA) के लिए प्रयुक्त वास्तविक USB हार्डवेयर सिक्योरिटी की",
                "ટુ-ફેક્ટર ઓથેન્ટિકેશન (2FA) માટે વપરાતી વાસ્તવિક USB હાર્ડવેર સિક્યુરિટી કી"),
            diagram("c14_t6_password_2fa.jpg",
                "Strong passphrase rules, 3-factor MFA authentication, and safe HTTPS browsing practices",
                "मजबूत पासवर्ड नियम, 2FA/MFA प्रमाणीकरण और सुरक्षित HTTPS ब्राउज़िंग अभ्यास",
                "મજબૂત પાસવર્ડ નિયમો, 2FA/MFA ચકાસણી અને સુરક્ષિત HTTPS બ્રાઉઝિંગ")
        ),
        (14 to 7) to listOf(
            ref("c14_t7_it_act_2000.jpg",
                "Indian Information Technology (IT) Act 2000 & 2008 Amendment key sections (43, 65–67)",
                "भारतीय सूचना प्रौद्योगिकी (IT) अधिनियम 2000 की प्रमुख धाराएँ (43, 65, 66C, 66D, 67)",
                "ભારતીય ઇન્ફોર્મેશન ટેકનોલોજી (IT) એક્ટ 2000 ની મુખ્ય કલમો (43, 65, 66C, 66D)")
        ),
        (14 to 8) to listOf(
            diagram("c14_t8_cyber_crimes_dsc.jpg",
                "Digital Signature Certificate (DSC) verification flow and India Cyber Crime Helpline 1930",
                "डिजिटल सिग्नेचर सर्टिफ़िकेट (DSC) सत्यापन प्रक्रिया और साइबर क्राइम हेल्पलाइन 1930",
                "ડિજિટલ સિગ્નેચર સર્ટિફિકેટ (DSC) ચકાસણી પ્રક્રિયા અને સાયબર હેલ્પલાઇન 1930")
        ),

        // ==================== CHAPTER 15: Programming in Java (10 Topics) ====================
        (15 to 1) to listOf(
            diagram("c15_t1_java_jdk_jre_jvm.jpg",
                "Java WORA compilation flow (.java -> javac -> .class -> JVM) and JDK/JRE/JVM architecture",
                "जावा कंपाइलेशन प्रक्रिया (.java -> .class -> JVM) और JDK/JRE/JVM संरचना",
                "જાવા કમ્પાઇલેશન પ્રક્રિયા (.java -> .class -> JVM) અને JDK/JRE/JVM રચના")
        ),
        (15 to 2) to listOf(
            code("c15_t2_java_structure.jpg",
                "Java program structure (public class, main method) with javac compilation and execution",
                "जावा प्रोग्राम संरचना (class, main विधि), javac कंपाइल और टर्मिनल आउटपुट",
                "જાવા પ્રોગ્રામ રચના (class, main મેથડ), javac કમ્પાઇલ અને ટર્મિનલ આઉટપુટ")
        ),
        (15 to 3) to listOf(
            code("c15_t3_java_datatypes.jpg",
                "Java primitive data types and widening vs narrowing type casting code with output",
                "जावा प्रिमिटिव डेटा प्रकार तथा वाइडनिंग व नैरोइंग टाइप कास्टिंग उदाहरण",
                "જાવા પ્રિમિટિવ ડેટા ટાઇપ્સ અને વાઇડનિંગ/નેરોઇંગ ટાઇપ કાસ્ટિંગ ઉદાહરણ")
        ),
        (15 to 4) to listOf(
            code("c15_t4_java_control_flow.jpg",
                "Java operators, if-else conditions, and for loop execution with console output",
                "जावा ऑपरेटर, if-else शर्तें और for लूप कोड व लाइव कंसोल आउटपुट",
                "જાવા ઓપરેટર્સ, if-else શરતો અને for લૂપ કોડ અને લાઇવ કન્સોલ આઉટપુટ")
        ),
        (15 to 5) to listOf(
            screen("lesson_java_ide.jpg",
                "Authentic IntelliJ/Java IDE workspace developing object-oriented Java applications",
                "ऑब्जेक्ट-ओरिएंटेड जावा कोड लिखता हुआ वास्तविक जावा IDE कार्यक्षेत्र",
                "ઓબ્જેક્ટ-ઓરિએન્ટેડ જાવા કોડ લખતું વાસ્તવિક જાવા IDE વર્કસ્પેસ"),
            diagram("c15_t5_java_oop_pillars.jpg",
                "Four pillars of Java OOP: Encapsulation, Inheritance, Polymorphism, and Abstraction",
                "जावा OOP के चार स्तंभ: एनकैप्सुलेशन, इनहेरिटेंस, पॉलीमॉर्फिज़्म और एब्स्ट्रैक्शन",
                "જાવા OOP ના ચાર સ્તંભ: એન્કેપ્સ્યુલેશન, ઇનહેરિટન્સ, પોલીમોર્ફિઝમ અને એબ્સ્ટ્રેક્શન")
        ),
        (15 to 6) to listOf(
            code("c15_t6_java_classes_objects.jpg",
                "Java Class blueprint, parameterized constructor, object instantiation (new), and output",
                "जावा क्लास, कंस्ट्रक्टर और ऑब्जेक्ट निर्माण (new) का संपूर्ण कोड उदाहरण",
                "જાવા ક્લાસ, કન્સ્ટ્રક્ટર અને ઓબ્જેક્ટ નિર્માણ (new) નું સંપૂર્ણ ઉદાહરણ")
        ),
        (15 to 7) to listOf(
            code("c15_t7_java_inheritance.jpg",
                "Java Inheritance using extends, super keyword, and @Override method overriding",
                "जावा में extends, super और @Override मेथड ओवरराइडिंग कोड व आउटपुट",
                "જાવામાં extends, super અને @Override મેથડ ઓવરરાઇડિંગ કોડ અને આઉટપુટ")
        ),
        (15 to 8) to listOf(
            code("c15_t8_java_polymorphism.jpg",
                "Java interfaces, abstract classes, and runtime polymorphism with payment implementations",
                "जावा इंटरफ़ेस, एब्स्ट्रैक्ट क्लास और रनटाइम पॉलीमॉर्फिज़्म कोड उदाहरण",
                "જાવા ઇન્ટરફેસ, એબ્સ્ટ્રેક્ટ ક્લાસ અને રનટાઇમ પોલીમોર્ફિઝમ ઉદાહરણ")
        ),
        (15 to 9) to listOf(
            ref("c15_t9_java_packages_access.jpg",
                "Java access modifiers visibility matrix (private, default, protected, public) and packages",
                "जावा एक्सेस मॉडिफ़ायर तालिका (private, default, protected, public) और पैकेज",
                "જાવા એક્સેસ મોડિફાયર કોષ્ટક (private, default, protected, public) અને પેકેજ")
        ),
        (15 to 10) to listOf(
            code("c15_t10_java_exceptions.jpg",
                "Java exception handling using try, catch (ArithmeticException), and finally cleanup block",
                "try, catch और finally ब्लॉक द्वारा सुरक्षित जावा अपवाद प्रबंधन (Exception Handling)",
                "try, catch અને finally બ્લોક દ્વારા સુરક્ષિત જાવા એક્સેપ્શન હેન્ડલિંગ")
        ),

        // ==================== CHAPTER 16: Python Programming (10 Topics) ====================
        (16 to 1) to listOf(
            screen("lesson_python_ide.jpg",
                "Authentic Python IDE workspace running clean Python scripts and terminal output",
                "पायथन स्क्रिप्ट और टर्मिनल आउटपुट चलाता हुआ वास्तविक पायथन IDE कार्यक्षेत्र",
                "પાયથન સ્ક્રિપ્ટ અને ટર્મિનલ આઉટપુટ ચલાવતું વાસ્તવિક પાયથન IDE વર્કસ્પેસ"),
            diagram("c16_t1_python_interpreter.jpg",
                "How the Python interpreter executes .py scripts via bytecode and Python Virtual Machine",
                "पायथन इंटरप्रेटर और PVM द्वारा .py स्क्रिप्ट निष्पादन प्रक्रिया आरेख",
                "પાયથન ઇન્ટરપ્રીટર અને PVM દ્વારા .py સ્ક્રિપ્ટ એક્ઝિક્યુશન પ્રક્રિયા")
        ),
        (16 to 2) to listOf(
            code("c16_t2_python_syntax.jpg",
                "Python 4-space indentation, # comments, dynamic variables, and f-string output",
                "पायथन इंडेंटेशन, # कमेंट्स, डायनामिक वेरिएबल्स और f-string आउटपुट",
                "પાયથન ઇન્ડેન્ટેશન, # કોમેન્ટ્સ, ડાયનેમિક વેરિએબલ્સ અને f-string આઉટપુટ")
        ),
        (16 to 3) to listOf(
            code("c16_t3_python_datatypes.jpg",
                "Python built-in data types (int, float, str, bool), string slicing, and type() checks",
                "पायथन डेटा प्रकार (int, float, str, bool), स्ट्रिंग स्लाइसिंग और type() आउटपुट",
                "પાયથન ડેટા ટાઇપ્સ (int, float, str, bool), સ્ટ્રિંગ સ્લાઇસિંગ અને type() આઉટપુટ")
        ),
        (16 to 4) to listOf(
            code("c16_t4_python_collections.jpg",
                "Python collections compared in code: List [], Tuple (), Set {}, and Dictionary {k:v}",
                "पायथन कलेक्शंस: लिस्ट [], टपल (), सेट {} और डिक्शनरी {k:v} कोड व तुलना",
                "પાયથન કલેક્શન્સ: લિસ્ટ [], ટપલ (), સેટ {} અને ડિક્શનરી {k:v} કોડ અને તુલના")
        ),
        (16 to 5) to listOf(
            code("c16_t5_python_loops.jpg",
                "Python if/elif/else conditionals, for loops with range(), and while loops with output",
                "पायथन if/elif/else शर्तें, range() के साथ for लूप और while लूप आउटपुट",
                "પાયથન if/elif/else શરતો, range() સાથે for લૂપ અને while લૂપ આઉટપુટ")
        ),
        (16 to 6) to listOf(
            code("c16_t6_python_functions.jpg",
                "Defining Python functions (def), default parameters, multiple return values, and lambda",
                "पायथन फ़ंक्शन (def), डिफ़ॉल्ट पैरामीटर, रिटर्न वैल्यू और लैम्ब्डा उदाहरण",
                "પાયથન ફંક્શન (def), ડિફોલ્ટ પેરામીટર, રિટર્ન વેલ્યુ અને લેમ્બડા ઉદાહરણ")
        ),
        (16 to 7) to listOf(
            code("c16_t7_python_modules.jpg",
                "Importing Python standard library modules (math, random, datetime) and pip packages",
                "पायथन स्टैंडर्ड मॉड्यूल (math, random, datetime) इम्पोर्ट और pip पैकेज प्रबंधन",
                "પાયથન સ્ટાન્ડર્ડ મોડ્યુલ્સ (math, random, datetime) ઇમ્પોર્ટ અને pip પેકેજ")
        ),
        (16 to 8) to listOf(
            code("c16_t8_python_file_io.jpg",
                "Safe Python File I/O reading and writing text files using 'with open()' context manager",
                "'with open()' कॉन्टेक्स्ट मैनेजर द्वारा पायथन में सुरक्षित फ़ाइल पढ़ना और लिखना",
                "'with open()' કોન્ટેક્સ્ટ મેનેજર દ્વારા પાયથનમાં સુરક્ષિત ફાઇલ વાંચવી અને લખવી")
        ),
        (16 to 9) to listOf(
            code("c16_t9_python_exceptions.jpg",
                "Handling runtime errors gracefully in Python using try, except, and finally blocks",
                "try, except और finally ब्लॉक के साथ पायथन में सुरक्षित अपवाद प्रबंधन",
                "try, except અને finally બ્લોક સાથે પાયથનમાં સુરક્ષિત એક્સેપ્શન હેન્ડલિંગ")
        ),
        (16 to 10) to listOf(
            code("c16_t10_python_automation.jpg",
                "Practical Python task automation script processing student CSV marks into summary reports",
                "छात्र CSV अंकों से स्वचालित रिपोर्ट बनाने वाली व्यावहारिक पायथन ऑटोमेशन स्क्रिप्ट",
                "વિદ્યાર્થી CSV ગુણમાંથી ઓટોમેટિક રિપોર્ટ બનાવતી વાસ્તવિક પાયથન ઓટોમેશન સ્ક્રિપ્ટ")
        )
    )
}
