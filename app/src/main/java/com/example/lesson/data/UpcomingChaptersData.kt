package com.example.lesson.data

import com.example.lesson.model.*

object UpcomingChaptersData {

    fun getUpcomingChapters(): List<Chapter> {
        return listOf(
            createChapter(
                id = 6,
                number = 6,
                titleEn = "Spreadsheet Application MS-Excel",
                titleHi = "स्प्रेडशीट एप्लिकेशन एमएस-एक्सेल (Spreadsheet Application MS-Excel)",
                titleGu = "સ્પ્રેડશીટ એપ્લિકેશન MS-Excel",
                descEn = "Spreadsheet fundamentals, cell references, mathematical formulas, statistical functions, formatting, and data charts.",
                descHi = "स्प्रेडशीट मूल बातें, सेल संदर्भ, गणितीय सूत्र, सांख्यिकी सूत्र, फॉर्मेटिंग और डेटा चार्ट।",
                descGu = "સ્પ્રેડશીટ, સેલ રેફરન્સ, ફોર્મ્યુલા, ફંક્શન્સ અને ચાર્ટ્સ.",
                icon = "table_view",
                topicNames = listOf(
                    "Introduction to Spreadsheets and MS-Excel",
                    "Excel Interface, Workbook and Worksheets",
                    "Entering, Editing and Formatting Cell Data",
                    "Cell Referencing – Relative, Absolute and Mixed",
                    "Basic Formulas and Math Operations (+, -, *, /)",
                    "Essential Functions – SUM, AVERAGE, COUNT, MIN, MAX",
                    "Logical Functions – IF, AND, OR",
                    "Working with Charts and Sparklines",
                    "Sorting and Filtering Data",
                    "Page Setup and Printing Spreadsheets"
                )
            ),
            createChapter(
                id = 7,
                number = 7,
                titleEn = "PowerPoint Presentation",
                titleHi = "पावरपॉइंट प्रेजेंटेशन (PowerPoint Presentation)",
                titleGu = "પાવરપોઈન્ટ પ્રેઝન્ટેશન",
                descEn = "Creating multimedia slide shows in MS-PowerPoint, slide masters, transitions, custom animations, and professional presentation delivery.",
                descHi = "पावरपॉइंट में मल्टीमीडिया स्लाइड शो, स्लाइड मास्टर, ट्रांजिशन, कस्टम एनीमेशन और प्रभावी प्रस्तुति तकनीक।",
                descGu = "PowerPoint સ્લાઇડ શો, સ્લાઇડ માસ્ટર, ટ્રાન્ઝિશન, એનિમેશન અને પ્રેઝન્ટેશન.",
                icon = "slideshow",
                topicNames = listOf(
                    "Introduction to MS-PowerPoint and Presentation Graphics",
                    "PowerPoint Workspace, Views and Slide Masters",
                    "Creating Slides, Placeholders and Layouts",
                    "Working with Text, WordArt, Shapes and SmartArt",
                    "Inserting Images, Audio and Video Clips",
                    "Slide Transitions and Custom Object Animations",
                    "Slide Show Setup, Rehearsal Timings and Delivery",
                    "Exporting, Handouts and Printing Presentations"
                )
            ),
            createChapter(
                id = 8,
                number = 8,
                titleEn = "Database Concepts & MySQL",
                titleHi = "डेटाबेस अवधारणाएं और MySQL (Database Concepts & MySQL)",
                titleGu = "ડેટાબેઝ ખ્યાલો અને MySQL",
                descEn = "RDBMS fundamentals, relational tables, primary & foreign keys, SQL syntax, DDL & DML commands, and MySQL queries.",
                descHi = "RDBMS अवधारणाएं, रिलेशनल टेबल, प्राइमरी व फॉरेन की, SQL सिंटैक्स, DDL व DML कमांड्स और MySQL क्वेरी।",
                descGu = "RDBMS, ટેબલ્સ, પ્રાઇમરી અને ફોરેન કી, SQL અને MySQL ક્વેરીઝ.",
                icon = "dataset",
                topicNames = listOf(
                    "Introduction to Databases, DBMS vs RDBMS",
                    "Relational Database Concepts, Tables and Fields",
                    "Primary Key, Candidate Key and Foreign Key",
                    "Introduction to MySQL and SQL Architecture",
                    "Data Definition Language (DDL) – CREATE, ALTER, DROP",
                    "Data Manipulation Language (DML) – INSERT, UPDATE, DELETE",
                    "Querying Data with SELECT, WHERE, ORDER BY, GROUP BY",
                    "Aggregate Functions – SUM, AVG, COUNT, MIN, MAX",
                    "SQL Table Joins and Relationships",
                    "Database Backup, Export and Security"
                )
            ),
            createChapter(
                id = 9,
                number = 9,
                titleEn = "Network & Internet Concepts",
                titleHi = "नेटवर्क और इंटरनेट अवधारणाएं (Network & Internet Concepts)",
                titleGu = "નેટવર્ક અને ઇન્ટરનેટ ખ્યાલો",
                descEn = "Network topologies, LAN/WAN architectures, OSI & TCP/IP models, IP addressing, networking hardware, and web protocols.",
                descHi = "नेटवर्क टोपोलॉजी, LAN/WAN आर्किटेक्चर, OSI व TCP/IP मॉडल, IP एड्रेस, नेटवर्क हार्डवेयर और इंटरनेट प्रोटोकॉल।",
                descGu = "નેટવર્ક ટોપોલોજી, LAN/WAN, OSI અને TCP/IP મોડલ્સ, IP એડ્રેસ અને પ્રોટોકોલ્સ.",
                icon = "wifi",
                topicNames = listOf(
                    "Introduction to Computer Networks and Telecommunications",
                    "Network Types – PAN, LAN, MAN, WAN",
                    "Network Topologies – Star, Bus, Ring, Mesh, Hybrid",
                    "Transmission Media – Twisted Pair, Coaxial, Fiber Optic, Wireless",
                    "Network Hardware – Hub, Switch, Router, Gateway, Modem",
                    "OSI 7-Layer Model and TCP/IP Protocol Suite",
                    "IP Addressing – IPv4, IPv6, Subnet Masks, DHCP",
                    "Internet Services, DNS, HTTP/HTTPS, FTP and Email Protocols"
                )
            ),
            createChapter(
                id = 10,
                number = 10,
                titleEn = "Web Design with HTML",
                titleHi = "एचटीएमएल के साथ वेब डिजाइन (Web Design with HTML)",
                titleGu = "HTML સાથે વેબ ડિઝાઇન",
                descEn = "Semantic HTML5 markup, page structures, typography, hyperlinks, images, tables, forms, and responsive web styling basics.",
                descHi = "HTML5 मार्कअप, वेब पेज संरचना, टाइपोग्राफी, हाइपरलिंक्स, इमेज, टेबल्स, फॉर्म और रिस्पॉन्सिव वेब डिजाइन।",
                descGu = "HTML5 માર્કઅપ, વેબ પેજ સંરચના, લિંક્સ, ઇમેજ, ટેબલ, ફોર્મ અને સ્ટાઇલિંગ.",
                icon = "html",
                topicNames = listOf(
                    "Introduction to the World Wide Web and Web Browsers",
                    "HTML Document Anatomy, DOCTYPE and Head Section",
                    "Headings, Paragraphs and Text Formatting Tags",
                    "Hyperlinks, URLs and Image Integration",
                    "Unordered, Ordered and Definition Lists",
                    "Creating and Styling HTML Tables",
                    "Interactive HTML Forms and Input Elements",
                    "HTML5 Semantic Tags – header, nav, main, section, footer",
                    "Introduction to CSS Integration – Inline, Internal and External",
                    "Building a Complete Structured Web Page"
                )
            ),
            createChapter(
                id = 11,
                number = 11,
                titleEn = "JavaScript Programming",
                titleHi = "जावास्क्रिप्ट प्रोग्रामिंग (JavaScript Programming)",
                titleGu = "જાવાસ્ક્રિપ્ટ પ્રોગ્રામિંગ",
                descEn = "Client-side web scripting, variables, data types, control flow, functions, arrays, objects, DOM manipulation, and event handling.",
                descHi = "क्लाइंट-साइड वेब स्क्रिप्टिंग, वेरिएबल्स, डेटा प्रकार, लूप्स, फंक्शन्स, एरे, ऑब्जेक्ट्स, DOM मैनिपुलेशन और इवेंट्स।",
                descGu = "ક્લાયન્ટ-સાઇડ સ્ક્રિપ્ટીંગ, વેરિએબલ્સ, ડેટા ટાઇપ્સ, લૂપ્સ, ફંક્શન્સ અને DOM.",
                icon = "javascript",
                topicNames = listOf(
                    "Introduction to JavaScript and Client-Side Scripting",
                    "Embedding JavaScript and Developer Console Debugging",
                    "Variables, Constants and Data Types (let, const, var)",
                    "Operators – Arithmetic, Comparison, Logical, Assignment",
                    "Conditional Statements – if, else if, switch",
                    "Iterative Loops – for, while, do-while",
                    "Defining, Invoking and Returning from Functions",
                    "Arrays and Objects in JavaScript",
                    "Document Object Model (DOM) Selection and Manipulation",
                    "Event Handling – onclick, onsubmit, onchange",
                    "Client-Side Form Validation"
                )
            ),
            createChapter(
                id = 12,
                number = 12,
                titleEn = "Advance Excel & PowerBI",
                titleHi = "एडवांस एक्सेल और पावर बीआई (Advance Excel & PowerBI)",
                titleGu = "એડવાન્સ એક્સેલ અને PowerBI",
                descEn = "Advanced lookup functions (VLOOKUP, XLOOKUP, INDEX-MATCH), PivotTables, Data Analysis, Power Query, and Power BI dashboards.",
                descHi = "उन्नत लुकअप फॉर्मूले (VLOOKUP, XLOOKUP, INDEX-MATCH), पिवट टेबल, डेटा विश्लेषण, पावर क्वेरी और पावर बीआई डैशबोर्ड।",
                descGu = "એડવાન્સ લુકઅપ (VLOOKUP, XLOOKUP), પિવોટ ટેબલ્સ, પાવર ક્વેરી અને Power BI ડેશબોર્ડ.",
                icon = "analytics",
                topicNames = listOf(
                    "Advanced Lookup Formulas – VLOOKUP, HLOOKUP, XLOOKUP",
                    "Advanced Referencing – INDEX and MATCH Functions",
                    "Data Validation, Dropdowns and Conditional Formatting",
                    "PivotTables and PivotCharts for Data Summarization",
                    "What-If Analysis, Goal Seek and Scenario Manager",
                    "Introduction to Power Query and Data Transformation",
                    "Introduction to Power BI Desktop and Data Modeling",
                    "Building Interactive Reports and Visual Dashboards"
                )
            ),
            createChapter(
                id = 13,
                number = 13,
                titleEn = "E-Commerce and Cloud Computing",
                titleHi = "ई-कॉमर्स और क्लाउड कंप्यूटिंग (E-Commerce and Cloud Computing)",
                titleGu = "ઇ-કોમર્સ અને ક્લાઉડ કમ્પ્યુટિંગ",
                descEn = "Digital commerce models (B2B, B2C), payment gateways, cloud service models (IaaS, PaaS, SaaS), cloud storage, and virtualization.",
                descHi = "ई-कॉमर्स बिजनेस मॉडल (B2B, B2C), डिजिटल पेमेंट गेटवे, क्लाउड डिलीवरी मॉडल (IaaS, PaaS, SaaS) और वर्चुअलाइजेशन।",
                descGu = "ઇ-કોમર્સ મોડલ્સ (B2B, B2C), પેમેન્ટ ગેટવે, ક્લાઉડ સર્વિસિસ (IaaS, PaaS, SaaS) અને વર્ચ્યુઅલાઈઝેશન.",
                icon = "cloud",
                topicNames = listOf(
                    "Introduction to E-Commerce and Digital Marketplaces",
                    "E-Commerce Business Models – B2B, B2C, C2C, G2C",
                    "Electronic Payment Systems – UPI, Net Banking, Payment Gateways",
                    "E-Commerce Security, SSL/TLS and Consumer Protection",
                    "Introduction to Cloud Computing and Virtualization",
                    "Cloud Delivery Models – IaaS, PaaS, SaaS",
                    "Cloud Deployment Models – Public, Private, Hybrid, Community",
                    "Cloud Storage Solutions – Google Drive, OneDrive, AWS S3"
                )
            ),
            createChapter(
                id = 14,
                number = 14,
                titleEn = "Cyber Security & IT Act",
                titleHi = "साइबर सुरक्षा और आईटी एक्ट (Cyber Security & IT Act)",
                titleGu = "સાયબર સુરક્ષા અને IT એક્ટ",
                descEn = "Cyber security principles, malware types, phishing, firewalls, encryption, safe cyber practices, and the Indian Information Technology Act 2000.",
                descHi = "साइबर सुरक्षा सिद्धांत, मैलवेयर प्रकार, फिशिंग, फायरवॉल, एन्क्रिप्शन, सुरक्षित साइबर व्यवहार और भारतीय आईटी एक्ट 2000।",
                descGu = "સાયબર સુરક્ષાના સિદ્ધાંતો, માલવેર, ફિશિંગ, ફાયરવોલ, એન્ક્રિપ્શન અને ભારતીય IT એક્ટ 2000.",
                icon = "security",
                topicNames = listOf(
                    "Information Security Fundamentals – CIA Triad (Confidentiality, Integrity, Availability)",
                    "Malware Classifications – Viruses, Worms, Trojans, Spyware, Ransomware",
                    "Social Engineering Threats – Phishing, Spoofing, Identity Theft",
                    "Defensive Mechanisms – Firewalls, Antivirus, VPNs, IDS",
                    "Cryptography Basics – Symmetric and Asymmetric Encryption",
                    "Password Hygiene, Two-Factor Authentication (2FA) and Safe Browsing",
                    "Indian Information Technology (IT) Act 2000 and Amendments",
                    "Cyber Crimes, Penalties, Digital Signatures and IT Certifications"
                )
            ),
            createChapter(
                id = 15,
                number = 15,
                titleEn = "Programming in Java (Elective)",
                titleHi = "जावा में प्रोग्रामिंग (ऐच्छिक) (Programming in Java)",
                titleGu = "જાવા પ્રોગ્રામિંગ (વૈકલ્પિક)",
                descEn = "Object-Oriented Programming (OOP) in Java, JVM/JRE/JDK architecture, classes, objects, inheritance, polymorphism, and exception handling.",
                descHi = "जावा में ऑब्जेक्ट-ओरिएंटेड प्रोग्रामिंग (OOP), JVM/JRE/JDK संरचना, क्लासेस, ऑब्जेक्ट्स, इनहेरिटेंस, बहुरूपता और अपवाद प्रबंधन।",
                descGu = "જાવામાં ઓબ્જેક્ટ ઓરિએન્ટેડ પ્રોગ્રામિંગ (OOP), JVM/JRE/JDK, ક્લાસ, ઓબ્જેક્ટ, ઇનહેરિટન્સ અને અપવાદ સંચાલન.",
                icon = "terminal",
                topicNames = listOf(
                    "Introduction to Java and JVM / JRE / JDK Architecture",
                    "Java Program Structure, Compiling and Running",
                    "Data Types, Variables and Type Casting in Java",
                    "Operators and Control Flow Statements",
                    "Object-Oriented Programming (OOP) Principles",
                    "Classes, Objects and Constructors",
                    "Inheritance and Method Overriding",
                    "Polymorphism, Interfaces and Abstract Classes",
                    "Java Packages and Access Modifiers",
                    "Exception Handling with try-catch-finally"
                )
            ),
            createChapter(
                id = 16,
                number = 16,
                titleEn = "Python Programming (Elective)",
                titleHi = "पायथन प्रोग्रामिंग (ऐच्छिक) (Python Programming)",
                titleGu = "પાયથન પ્રોગ્રામિંગ (વૈકલ્પિક)",
                descEn = "Python syntax, dynamic data types, lists, tuples, dictionaries, loops, functions, file input/output, modules, and basic automation.",
                descHi = "पायथन सिंटैक्स, डायनामिक डेटा प्रकार, सूचियाँ, टुपल्स, शब्दकोश, लूप्स, फंक्शन्स, फ़ाइल I/O, मॉड्यूल और बुनियादी स्वचालन।",
                descGu = "પાયથન સિન્ટેક્સ, ડેટા ટાઇપ્સ, લિસ્ટ, ટપલ, ડિક્શનરી, લૂપ્સ, ફંક્શન્સ, ફાઇલ I/O અને ઓટોમેશન.",
                icon = "code",
                topicNames = listOf(
                    "Introduction to Python and Python Interpreter",
                    "Python Syntax, Indentation, Comments and Variables",
                    "Built-in Data Types – Numbers, Strings, Booleans",
                    "Collections – Lists, Tuples, Sets and Dictionaries",
                    "Conditional Statements and Loops (for, while, range)",
                    "Functions, Parameters and Return Values in Python",
                    "Python Modules, Packages and importing libraries",
                    "File I/O – Reading and Writing Text Files",
                    "Exception Handling in Python (try-except)",
                    "Basic Scripting and Task Automation with Python"
                )
            )
        )
    }

    private fun createChapter(
        id: Int,
        number: Int,
        titleEn: String,
        titleHi: String,
        titleGu: String,
        descEn: String,
        descHi: String,
        descGu: String,
        icon: String,
        topicNames: List<String>
    ): Chapter {
        val topics = topicNames.mapIndexed { index, name ->
            val num = index + 1
            LessonTopic(
                id = "c${id}_t$num",
                chapterId = id,
                topicNumber = num,
                title = LocalizedText(
                    en = "$num. $name",
                    hi = "$num. $name",
                    gu = "$num. $name"
                ),
                explanation = LocalizedText(
                    en = "Educational curriculum for ITI COPA Chapter $number: $name. Covers fundamental theory, practical demonstrations, key terminology, and exam preparation.",
                    hi = "आईटीआई कोपा अध्याय $number: $name का शैक्षणिक पाठ्यक्रम। इसमें मूल सिद्धांत, व्यावहारिक उपयोग, महत्वपूर्ण शब्दावली और परीक्षा तैयारी शामिल है।",
                    gu = "ITI COPA પ્રકરણ $number: $name નો અભ્યાસક્રમ. મૂળભૂત સિદ્ધાંતો, ઉપયોગ અને પરીક્ષાની તૈયારી."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Core learning objective of Topic $num.",
                        "Essential practical concept required for ITI COPA certifications.",
                        "Comprehensive notes and interactive quizzes unlock in standard study sequence."
                    ),
                    hi = listOf(
                        "विषय $num का मुख्य शिक्षण उद्देश्य।",
                        "आईटीआई कोपा प्रमाणन के लिए आवश्यक व्यावहारिक अवधारणा।",
                        "विस्तृत नोट्स और क्विज मानक अध्ययन क्रम में उपलब्ध हैं।"
                    ),
                    gu = listOf(
                        "મુખ્ય શિક્ષણ ઉદ્દેશ્ય.",
                        "ITI COPA પરીક્ષા માટે જરૂરી મુદ્દાઓ.",
                        "વિગતવાર નોંધો અને ક્વિઝ ઉપલબ્ધ છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Applied industrial implementation of $name in contemporary computer workspaces.",
                    hi = "आधुनिक कंप्यूटर कार्यक्षेत्र में $name का व्यावहारिक औद्योगिक उपयोग।",
                    gu = "કોમ્પ્યુટર ક્ષેત્રે $name નો વાસ્તવિક ઉપયોગ."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText(name, name, name),
                        definition = LocalizedText(
                            "Core technical competency in the National Skills Qualification Framework (NSQF) for ITI COPA.",
                            "आईटीआई कोपा के राष्ट्रीय कौशल योग्यता फ्रेमवर्क (NSQF) में मुख्य तकनीकी दक्षता।",
                            "ITI COPA ના NSQF અભ્યાસક્રમની મુખ્ય ક્ષમતા."
                        )
                    )
                ),
                visualBadge = icon
            )
        }

        val chapterQuestions = buildChapterQuestions(id, number, titleEn, titleHi, titleGu, topicNames)

        return Chapter(
            id = id,
            chapterNumber = number,
            title = LocalizedText(en = titleEn, hi = titleHi, gu = titleGu),
            description = LocalizedText(en = descEn, hi = descHi, gu = descGu),
            topics = topics,
            questionBank = chapterQuestions,
            iconName = icon
        )
    }

    private fun buildChapterQuestions(
        id: Int,
        number: Int,
        titleEn: String,
        titleHi: String,
        titleGu: String,
        topicNames: List<String>
    ): List<Question> {
        val list = mutableListOf<Question>()

        when (id) {
            6 -> {
                list.add(
                    Question(
                        id = "c6_q1", chapterId = 6,
                        question = LocalizedText("In MS-Excel, all mathematical formulas and functions must begin with which character?", "एमएस-एक्सेल में सभी गणितीय सूत्र और फ़ंक्शन किस प्रतीक से शुरू होने चाहिए?", "MS-Excel માં તમામ ગાણિતિક સૂત્રો કયા પ્રતીકથી શરૂ થવા જોઈએ?"),
                        options = LocalizedList(
                            listOf("= (Equal sign)", "+ (Plus sign)", "# (Hash symbol)", "@ (At symbol)"),
                            listOf("= (बराबर का चिह्न)", "+ (धन चिह्न)", "# (हैश प्रतीक)", "@ (एट प्रतीक)"),
                            listOf("= (બરાબરનું ચિહ્ન)", "+ (વત્તા ચિહ્ન)", "# (હેશ પ્રતીક)", "@ (એટ પ્રતીક)")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("In Excel, typing '=' signals the formula engine that a calculation or function follows.", "एक्सेल में '=' लगाने से स्प्रेडशीट समझती है कि इसके बाद सूत्र की गणना करनी है।", "Excel માં '=' થી ફોર્મ્યુલા શરૂ થાય છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c6_q2", chapterId = 6,
                        question = LocalizedText("Which function is used to add all numbers in a given range of cells in Excel?", "एक्सेल में सेलों की किसी रेंज के सभी नंबरों को जोड़ने के लिए किस फ़ंक्शन का उपयोग किया जाता है?", "Excel માં સેલ્સની રેન્જનો સરવાળો કરવા કયું ફંક્શન વપરાય છે?"),
                        options = LocalizedList(
                            listOf("ADD()", "SUM()", "TOTAL()", "COUNT()"),
                            listOf("ADD()", "SUM()", "TOTAL()", "COUNT()"),
                            listOf("ADD()", "SUM()", "TOTAL()", "COUNT()")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("SUM(range) calculates the arithmetic sum of numbers within specified cells.", "SUM फ़ंक्शन चुनी गई सेल रेंज के सभी नंबरों का कुल योग निकालता है।", "SUM ફંક્શન પસંદ કરેલ સેલ્સનો સરવાળો કરે છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c6_q3", chapterId = 6,
                        question = LocalizedText("Which symbol is used in Excel to create an Absolute Cell Reference (e.g., \$A\$1)?", "एक्सेल में एब्सोल्यूट सेल रेफरेंस बनाने के लिए किस प्रतीक का उपयोग किया जाता है?", "Excel માં એબ્સોલ્યુટ સેલ રેફરન્સ માટે કયો સિમ્બોલ વપરાય છે?"),
                        options = LocalizedList(
                            listOf("& (Ampersand)", "% (Percentage)", "$ (Dollar sign)", "* (Asterisk)"),
                            listOf("& (एम्परसेंड)", "% (प्रतिशत)", "$ (डॉलर चिह्न)", "* (तारांकन)"),
                            listOf("& (એમ્પરસેન્ડ)", "% (ટકાવારી)", "$ (ડૉલર ચિહ્ન)", "* (ફુલ્લી)")
                        ),
                        correctOptionIndex = 2,
                        explanation = LocalizedText("The '$' sign locks column or row coordinates when copying formulas.", "'$' का निशान सेल के कॉलम या रो को लॉक करने के लिए उपयोग किया जाता है।", "'$' સાઇન રો અથવા કોલમ ફિક્સ કરવા માટે વપરાય છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c6_q4", chapterId = 6,
                        question = LocalizedText("What is the default file extension for workbooks created in modern MS-Excel?", "आधुनिक एमएस-एक्सेल में बनी वर्कबुक का डिफॉल्ट फाइल एक्सटेंशन क्या होता है?", "આધુનિક MS-Excel માં વર્કબુકનું ડિફૉલ્ટ એક્સટેન્શન શું છે?"),
                        options = LocalizedList(
                            listOf(".docx", ".pptx", ".xlsx", ".accdb"),
                            listOf(".docx", ".pptx", ".xlsx", ".accdb"),
                            listOf(".docx", ".pptx", ".xlsx", ".accdb")
                        ),
                        correctOptionIndex = 2,
                        explanation = LocalizedText("Excel workbooks save by default as OpenXML spreadsheets (.xlsx).", "एक्सेल फाइलों का डिफॉल्ट एक्सटेंशन .xlsx होता है।", "Excel ફાઇલનું એક્સટેન્શન .xlsx હોય છે.")
                    )
                )
            }
            7 -> {
                list.add(
                    Question(
                        id = "c7_q1", chapterId = 7,
                        question = LocalizedText("Which feature in PowerPoint maintains consistent fonts, logos, and layouts across all slides in a presentation?", "पावरपॉइंट में कौन सा फीचर सभी स्लाइडों पर एक समान फॉन्ट, लोगो और लेआउट बनाए रखता है?", "PowerPoint માં તમામ સ્લાઇડ્સ પર એકસમાન ફોન્ટ અને લેઆઉટ જાળવવા શું વપરાય છે?"),
                        options = LocalizedList(
                            listOf("Slide Master", "WordArt", "ClipArt", "Format Painter"),
                            listOf("स्लाइड मास्टर (Slide Master)", "वर्डआर्ट", "क्लिपआर्ट", "फॉर्मेट पेंटर"),
                            listOf("સ્લાઇડ માસ્ટર (Slide Master)", "વર્ડઆર્ટ", "ક્લિપઆર્ટ", "ફોર્મેટ પેઇન્ટર")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("Slide Master defines default themes, colors, and layout templates for the entire presentation.", "स्लाइड मास्टर पूरी प्रस्तुति के लिए थीम, फॉन्ट और प्लेसहोल्डर लेआउट नियंत्रित करता है।", "સ્લાઇડ માસ્ટર સમગ્ર પ્રેઝન્ટેશનની થીમ અને ફોર્મેટિંગ નિયંત્રિત કરે છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c7_q2", chapterId = 7,
                        question = LocalizedText("Which keyboard shortcut is used to start a PowerPoint Slide Show from the first slide?", "पावरपॉइंट में पहली स्लाइड से स्लाइड शो शुरू करने के लिए किस शॉर्टकट कुंजी का उपयोग किया जाता है?", "PowerPoint માં પ્રથમ સ્લાઇડથી સ્લાઇડ શો શરૂ કરવા કઈ કી વપરાય છે?"),
                        options = LocalizedList(
                            listOf("F1", "F5", "F7", "F12"),
                            listOf("F1", "F5", "F7", "F12"),
                            listOf("F1", "F5", "F7", "F12")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("Pressing F5 initiates full-screen Slide Show view from Slide 1.", "F5 कुंजी पहली स्लाइड से प्रेजेंटेशन शुरू करती है।", "F5 કી પ્રથમ સ્લાઇડથી સ્લાઇડ શો શરૂ કરે છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c7_q3", chapterId = 7,
                        question = LocalizedText("In MS-PowerPoint, what is the visual effect that occurs when moving from one slide to the next called?", "पावरपॉइंट में एक स्लाइड से दूसरी स्लाइड पर जाने पर दिखने वाले विजुअल प्रभाव को क्या कहते हैं?", "PowerPoint માં એક સ્લાઇડમાંથી બીજી સ્લાઇડમાં જતાં થતી અસરને શું કહેવાય?"),
                        options = LocalizedList(
                            listOf("Slide Transition", "Object Animation", "Hyperlink", "Action Button"),
                            listOf("स्लाइड ट्रांजिशन (Slide Transition)", "ऑब्जेक्ट एनीमेशन", "हाइपरलिंक", "एक्शन बटन"),
                            listOf("સ્લાઇડ ટ્રાન્ઝિશન (Slide Transition)", "ઓબ્જેક્ટ એનિમેશન", "હાઇપરલિંક", "એક્શન બટન")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("Transitions are effects between slides; animations apply to individual objects on a single slide.", "ट्रांजिशन दो स्लाइडों के बीच का प्रभाव है, जबकि एनीमेशन स्लाइड के भीतर टेक्स्ट या चित्रों पर लगता है।", "સ્લાઇડ ટ્રાન્ઝિશન સ્લાઇડ બદલાતી વખતે જોવા મળે છે.")
                    )
                )
            }
            8 -> {
                list.add(
                    Question(
                        id = "c8_q1", chapterId = 8,
                        question = LocalizedText("What type of database management system is MySQL?", "MySQL किस प्रकार का डेटाबेस मैनेजमेंट सिस्टम है?", "MySQL કયા પ્રકારનું ડેટાબેઝ મેનેજમેન્ટ સિસ્ટમ છે?"),
                        options = LocalizedList(
                            listOf("RDBMS (Relational Database Management System)", "Flat-File Database", "Hierarchical Database only", "Spreadsheet Program"),
                            listOf("RDBMS (रिलेशनल डेटाबेस मैनेजमेंट सिस्टम)", "फ्लैट-फाइल डेटाबेस", "हाइरार्किकल डेटाबेस", "स्प्रेडशीट प्रोग्राम"),
                            listOf("RDBMS (રિલેશનલ ડેટાબેઝ મેનેજમેન્ટ સિસ્ટમ)", "ફ્લેટ-ફાઇલ ડેટાબેઝ", "હાયરાર્કિકલ ડેટાબેઝ", "સ્પ્રેડશીટ")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("MySQL organizes structured data into relational tables with rows and columns.", "MySQL डेटा को संबंधित तालिकाओं (tables) में व्यवस्थित करता है।", "MySQL ડેટાને સંબંધિત ટેબલ્સમાં સ્ટોર કરે છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c8_q2", chapterId = 8,
                        question = LocalizedText("Which SQL clause is used to retrieve specific columns from a database table?", "डेटाबेस तालिका से डेटा पुनः प्राप्त करने के लिए किस SQL कमांड का उपयोग किया जाता है?", "ડેટાબેઝમાંથી ડેટા મેળવવા કયો SQL કમાન્ડ વપરાય છે?"),
                        options = LocalizedList(
                            listOf("SELECT", "INSERT", "DROP", "ALTER"),
                            listOf("SELECT", "INSERT", "DROP", "ALTER"),
                            listOf("SELECT", "INSERT", "DROP", "ALTER")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("SELECT queries and returns records from one or more tables.", "SELECT कमांड डेटाबेस टेबल से डेटा पढ़ने या प्रदर्शित करने के लिए उपयोग किया जाता है।", "SELECT કમાન્ડ રેકોર્ડ્સ શોધવા અને વાંચવા વપરાય છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c8_q3", chapterId = 8,
                        question = LocalizedText("Which constraint uniquely identifies each record in a database table without duplicate or NULL values?", "कौन सा कंस्ट्रेंट बिना किसी डुप्लीकेट या NULL मान के तालिका में प्रत्येक रिकॉर्ड की विशिष्ट पहचान करता है?", "ડેટાબેઝ ટેબલમાં દરેક રેકોર્ડની અનન્ય ઓળખ માટે કઈ કી વપરાય છે?"),
                        options = LocalizedList(
                            listOf("Foreign Key", "Secondary Key", "Primary Key", "Default Value"),
                            listOf("फॉरेन की (Foreign Key)", "सेकेंडरी की", "प्राइमरी की (Primary Key)", "डिफ़ॉल्ट मान"),
                            listOf("ફોરેન કી (Foreign Key)", "સેકન્ડરી કી", "પ્રાઇમરી કી (Primary Key)", "ડિફોલ્ટ વેલ્યુ")
                        ),
                        correctOptionIndex = 2,
                        explanation = LocalizedText("A Primary Key enforces entity integrity by uniquely identifying every row.", "प्राइमरी की प्रत्येक पंक्ति को विशिष्ट पहचान देती है और इसमें NULL मान नहीं हो सकते।", "પ્રાઇમરી કી દરેક રોની યુનિક ઓળખ આપે છે.")
                    )
                )
            }
            9 -> {
                list.add(
                    Question(
                        id = "c9_q1", chapterId = 9,
                        question = LocalizedText("Which device connects multiple computer networks together and routes IP packets to their destinations?", "कौन सा नेटवर्क उपकरण कई नेटवर्कों को जोड़ता है और IP पैकेट को उनके गंतव्य तक पहुंचाता है?", "કયું સાધન વિવિધ નેટવર્કને જોડે છે અને IP પેકેટ યોગ્ય રૂટ પર મોકલે છે?"),
                        options = LocalizedList(
                            listOf("Hub", "Repeater", "Router", "Unshielded Cable"),
                            listOf("हब (Hub)", "रिपीटर (Repeater)", "राउटर (Router)", "अनशील्डेड केबल"),
                            listOf("હબ (Hub)", "રિપીટર (Repeater)", "રાઉટર (Router)", "કેબલ")
                        ),
                        correctOptionIndex = 2,
                        explanation = LocalizedText("Routers operate at Network Layer 3 and direct IP data packets across network segments.", "राउटर नेटवर्क लेयर 3 पर काम करता है और डेटा पैकेट को सही रास्ते पर भेजता है।", "રાઉટર નેટવર્ક લેયર 3 પર કાર્ય કરી પેકેટ રૂટ કરે છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c9_q2", chapterId = 9,
                        question = LocalizedText("How many bits are in a standard IPv4 address?", "मानक IPv4 एड्रेस में कितने बिट्स होते हैं?", "પ્રમાણભૂત IPv4 એડ્રેસમાં કેટલા બિટ્સ હોય છે?"),
                        options = LocalizedList(
                            listOf("16 bits", "32 bits", "64 bits", "128 bits"),
                            listOf("16 बिट्स", "32 बिट्स", "64 बिट्स", "128 बिट्स"),
                            listOf("16 બિટ્સ", "32 બિટ્સ", "64 બિટ્સ", "128 બિટ્સ")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("IPv4 addresses are 32-bit numerical values written as four 8-bit octets (e.g., 192.168.1.1).", "IPv4 एड्रेस 32 बिट (4 ऑक्टेट्स) का होता है।", "IPv4 એડ્રેસ 32 બિટનું હોય છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c9_q3", chapterId = 9,
                        question = LocalizedText("Which modular registered jack connector is universally used for Ethernet twisted-pair computer networking?", "कंप्यूटर नेटवर्किंग में ट्विस्टेड-पेयर ईथरनेट केबल के लिए किस कनेक्टर का उपयोग किया जाता है?", "કોમ્પ્યુટર નેટવર્કિંગમાં ટ્વિસ્ટેડ પેર કેબલ સાથે કયું કનેક્ટર વપરાય છે?"),
                        options = LocalizedList(
                            listOf("RJ-11", "RJ-45", "VGA 15-pin", "HDMI Type-A"),
                            listOf("RJ-11", "RJ-45", "वीजीए 15-पिन", "एचडीएमआई"),
                            listOf("RJ-11", "RJ-45", "VGA 15-પિન", "HDMI")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("RJ-45 is an 8-position, 8-contact (8P8C) modular connector used with Cat5e/Cat6 LAN cables.", "RJ-45 कनेक्टर LAN केबल (ईथरनेट) में उपयोग होने वाला मानक 8-पिन कनेक्टर है।", "RJ-45 કનેક્ટર LAN ઈથરનેટ કેબલ માટે વપરાય છે.")
                    )
                )
            }
            10 -> {
                list.add(
                    Question(
                        id = "c10_q1", chapterId = 10,
                        question = LocalizedText("What does the acronym HTML stand for in web design?", "वेब डिज़ाइन में संक्षिप्त नाम HTML का पूर्ण रूप क्या है?", "વેબ ડિઝાઇનમાં HTML નું પૂરું નામ શું છે?"),
                        options = LocalizedList(
                            listOf("HyperText Markup Language", "High-level Text Management Language", "Hyperlink and Text Main Logic", "Home Tool Modern Language"),
                            listOf("हाइपरटेक्स्ट मार्कअप लैंग्वेज (HyperText Markup Language)", "हाई-लेवल टेक्स्ट मैनेजमेंट लैंग्वेज", "हाइपरलिंक एंड टेक्स्ट मेन लॉजिक", "होम टूल मॉडर्न लैंग्वेज"),
                            listOf("હાઇપરટેક્સ્ટ માર્કઅપ લેંગ્વેજ (HyperText Markup Language)", "હાઇ-લેવલ ટેક્સ્ટ મેનેજમેન્ટ લેંગ્વેજ", "હાઇપરલિંક એન્ડ ટેક્સ્ટ મેઇન લોજિક", "હોમ ટૂલ મોર્ડન લેંગ્વેજ")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("HTML is the standard markup language used to structure web documents.", "HTML वेब पेजों की संरचना तैयार करने वाली मानक मार्कअप भाषा है।", "HTML વેબ પેજનું માળખું બનાવતી સ્ટાન્ડર્ડ માર્કઅપ ભાષા છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c10_q2", chapterId = 10,
                        question = LocalizedText("Which HTML tag is used to create a hyperlink navigating to another webpage?", "किसी अन्य वेबपेज पर जाने के लिए हाइपरलिंक बनाने हेतु किस HTML टैग का उपयोग किया जाता है?", "અન્ય વેબપેજ સાથે લિંક જોડવા માટે કયો HTML ટેગ વપરાય છે?"),
                        options = LocalizedList(
                            listOf("<link>", "<a> (Anchor)", "<href>", "<navigate>"),
                            listOf("<link>", "<a> (Anchor)", "<href>", "<navigate>"),
                            listOf("<link>", "<a> (Anchor)", "<href>", "<navigate>")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("The anchor tag <a href='URL'> specifies destination web addresses for clickable links.", "<a href='...'> टैग द्वारा हाइपरलिंक बनाए जाते हैं।", "<a href='...'> એન્કર ટેગ દ્વારા હાઇપરલિંક બને છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c10_q3", chapterId = 10,
                        question = LocalizedText("Which language is primarily used to control the visual presentation, styling, and colors of HTML elements?", "HTML तत्वों की शैली, रंग और दृश्य प्रस्तुति को नियंत्रित करने के लिए किसका उपयोग किया जाता है?", "HTML પેજની સ્ટાઇલ, કલર્સ અને દેખાવ સેટ કરવા શું વપરાય છે?"),
                        options = LocalizedList(
                            listOf("SQL", "CSS (Cascading Style Sheets)", "XML", "JSON"),
                            listOf("SQL", "CSS (कैस्केडिंग स्टाइल शीट्स)", "XML", "JSON"),
                            listOf("SQL", "CSS (કેસ્કેડિંગ સ્ટાઇલ શીટ્સ)", "XML", "JSON")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("CSS handles typography, margins, layout, responsiveness, and colors for HTML content.", "CSS वेबपेज के रंगों, फॉन्ट और लेआउट को आकर्षक बनाने का काम करती है।", "CSS વેબપેજનું કલરિંગ અને લેઆઉટ ડિઝાઇન કરે છે.")
                    )
                )
            }
            11 -> {
                list.add(
                    Question(
                        id = "c11_q1", chapterId = 11,
                        question = LocalizedText("In JavaScript, which keyword is commonly used to declare a block-scoped reassignable variable?", "जावास्क्रिप्ट में ब्लॉक-स्कोप वेरिएबल घोषित करने के लिए किस कीवर्ड का उपयोग किया जाता है?", "JavaScript માં બ્લોક-સ્કોપ વેરિયેબલ બનાવવા કયો કીવર્ડ વપરાય છે?"),
                        options = LocalizedList(
                            listOf("let", "dim", "variable", "define"),
                            listOf("let", "dim", "variable", "define"),
                            listOf("let", "dim", "variable", "define")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("'let' allows declaring mutable block-scoped variables in modern JavaScript (ES6+).", "'let' कीवर्ड आधुनिक जावास्क्रिप्ट में ब्लॉक-स्कोप्ड वेरिएबल बनाता है।", "'let' કીવર્ડ બ્લોક-સ્કોપ વેરિયેબલ જાહેર કરે છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c11_q2", chapterId = 11,
                        question = LocalizedText("Which loop in programming is guaranteed to execute its code block at least once before checking the condition?", "प्रोग्रामिंग में कौन सा लूप स्थिति जांचने से पहले कम से कम एक बार निष्पादित होने की गारंटी देता है?", "કયો લૂપ શરત ચકાસતા પહેલા ઓછામાં ઓછો એકવાર જરૂર ચાલે છે?"),
                        options = LocalizedList(
                            listOf("for loop", "while loop", "do-while loop", "nested loop"),
                            listOf("for लूप", "while लूप", "do-while लूप", "नेस्टेड लूप"),
                            listOf("for લૂપ", "while લૂપ", "do-while લૂપ", "નેસ્ટેડ લૂપ")
                        ),
                        correctOptionIndex = 2,
                        explanation = LocalizedText("A do-while loop evaluates its condition at the bottom, ensuring at least one execution.", "do-while लूप शर्त की जांच अंत में करता है, इसलिए यह कम से कम एक बार जरूर चलता है।", "do-while લૂપ શરત છેલ્લે ચેક કરે છે તેથી તે 1 વાર ચાલે છે.")
                    )
                )
            }
            12 -> {
                list.add(
                    Question(
                        id = "c12_q1", chapterId = 12,
                        question = LocalizedText("Which e-commerce model describes a direct commercial transaction between a company and an individual consumer?", "कंपनी और व्यक्तिगत उपभोक्ता के बीच सीधे वाणिज्यिक लेनदेन को कौन सा ई-कॉमर्स मॉडल कहते हैं?", "કંપની અને સામાન્ય ગ્રાહક વચ્ચેના વ્યાપારને કયું ઇ-કોમર્સ મોડલ કહે છે?"),
                        options = LocalizedList(
                            listOf("B2B (Business-to-Business)", "B2C (Business-to-Consumer)", "C2C (Consumer-to-Consumer)", "G2G (Government-to-Government)"),
                            listOf("B2B (बिजनेस-टू-बिजनेस)", "B2C (बिजनेस-टू-कंज्यूमर)", "C2C (कंज्यूमर-टू-कंज्यूमर)", "G2G (गवर्नमेंट-टू-गवर्नमेंट)"),
                            listOf("B2B (બિઝનેસ-ટુ-બિઝનેસ)", "B2C (બિઝનેસ-ટુ-કન્ઝ્યુમર)", "C2C (ગ્રાહક-ટુ-ગ્રાહક)", "G2G")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("B2C models sell retail goods directly to end users via online storefronts.", "B2C में व्यवसाय सीधे आम उपभोक्ताओं को उत्पाद बेचते हैं।", "B2C માં કંપની સીધા સામાન્ય ગ્રાહકને માલ વેચે છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c12_q2", chapterId = 12,
                        question = LocalizedText("What cryptographic protocol encrypts credit card and payment data between a shopper's browser and the web server?", "उपभोक्ता के ब्राउज़र और सर्वर के बीच ऑनलाइन भुगतान डेटा को सुरक्षित एनक्रिप्ट करने वाला प्रोटोकॉल कौन सा है?", "ઓનલાઇન પેમેન્ટ દરમિયાન ડેટા સુરક્ષિત એન્ક્રિપ્ટ કરવા કયો પ્રોટોકોલ વપરાય છે?"),
                        options = LocalizedList(
                            listOf("FTP", "SSL / TLS (HTTPS)", "Telnet", "SMTP"),
                            listOf("FTP", "SSL / TLS (HTTPS)", "Telnet", "SMTP"),
                            listOf("FTP", "SSL / TLS (HTTPS)", "Telnet", "SMTP")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("SSL/TLS secures HTTP communication into encrypted HTTPS transactions.", "SSL/TLS प्रोटोकॉल ऑनलाइन भुगतान और व्यक्तिगत डेटा को सुरक्षित रूप से एनक्रिप्ट करता है।", "SSL/TLS પ્રોટોકોલ ઓનલાઇન વ્યવહારો સુરક્ષિત બનાવે છે.")
                    )
                )
            }
            13 -> {
                list.add(
                    Question(
                        id = "c13_q1", chapterId = 13,
                        question = LocalizedText("What is the deceptive practice of sending fake emails disguised as legitimate institutions to steal passwords called?", "पासवर्ड और गोपनीय जानकारी चुराने के लिए फर्जी ईमेल भेजने के धोखेबाज तरीके को क्या कहते हैं?", "પાસવર્ડ ચોરવા માટે બનાવટી ઈમેલ મોકલવાની છેતરપિંડીને શું કહેવાય?"),
                        options = LocalizedList(
                            listOf("Spooling", "Defragmentation", "Phishing", "Compiling"),
                            listOf("स्पूलिंग", "डीफ्रैगमेंटेशन", "फ़िशिंग (Phishing)", "कंपाइलिंग"),
                            listOf("સ્પૂલિંગ", "ડિફ્રેગમેન્ટેશન", "ફિશિંગ (Phishing)", "કમ્પાઇલિંગ")
                        ),
                        correctOptionIndex = 2,
                        explanation = LocalizedText("Phishing attempts to trick victims into revealing credentials using spoofed communications.", "फ़िशिंग एक साइबर अपराध है जिसमें धोखे से पासवर्ड या बैंक विवरण हासिल किए जाते हैं।", "ફિશિંગ છેતરીને ગુપ્ત પાસવર્ડ મેળવવાનો સાયબર ગુનો છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c13_q2", chapterId = 13,
                        question = LocalizedText("In which year was the primary Information Technology (IT) Act enacted in India to regulate cyber activities?", "भारत में साइबर गतिविधियों को विनियमित करने के लिए सूचना प्रौद्योगिकी (IT) अधिनियम किस वर्ष पारित किया गया था?", "ભારતમાં ઇન્ફોર્મેશન ટેકનોલોજી (IT) એક્ટ કયા વર્ષમાં અમલમાં આવ્યો હતો?"),
                        options = LocalizedList(
                            listOf("1995", "2000", "2008", "2015"),
                            listOf("1995", "2000", "2008", "2015"),
                            listOf("1995", "2000", "2008", "2015")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("The Indian Information Technology Act was enacted in the year 2000.", "भारत का मुख्य सूचना प्रौद्योगिकी अधिनियम वर्ष 2000 में लागू किया गया था।", "ભારતમાં IT એક્ટ વર્ષ 2000 માં પસાર થયો હતો.")
                    )
                )
            }
            14 -> {
                list.add(
                    Question(
                        id = "c14_q1", chapterId = 14,
                        question = LocalizedText("Which cloud computing service model provides accessible software applications over the internet (e.g., Google Workspace, Gmail)?", "इंटरनेट पर सॉफ्टवेयर एप्लिकेशन तक सीधी पहुंच प्रदान करने वाला क्लाउड सेवा मॉडल कौन सा है?", "ઇન્ટરનેટ પર સોફ્ટવેર પૂરા પાડતું ક્લાઉડ મોડલ કયું છે?"),
                        options = LocalizedList(
                            listOf("IaaS (Infrastructure as a Service)", "PaaS (Platform as a Service)", "SaaS (Software as a Service)", "DaaS (Desktop as a Service)"),
                            listOf("IaaS (इन्फ्रास्ट्रक्चर एज ए सर्विस)", "PaaS (प्लेटफॉर्म एज ए सर्विस)", "SaaS (सॉफ्टवेयर एज ए सर्विस)", "DaaS (डेस्कटॉप एज ए सर्विस)"),
                            listOf("IaaS", "PaaS", "SaaS (Software as a Service)", "DaaS")
                        ),
                        correctOptionIndex = 2,
                        explanation = LocalizedText("SaaS delivers ready-to-use software applications over web browsers without local installation.", "SaaS मॉडल में उपयोगकर्ता बिना इंस्टॉल किए वेब ब्राउज़र से सॉफ्टवेयर चलाते हैं।", "SaaS મોડેલમાં સીધા સોફ્ટવેર વેબ દ્વારા વાપરી શકાય છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c14_q2", chapterId = 14,
                        question = LocalizedText("What is the primary advantage of cloud computing over traditional on-premise hardware storage?", "पारंपरिक हार्डवेयर भंडारण की तुलना में क्लाउड कंप्यूटिंग का मुख्य लाभ क्या है?", "પરંપરાગત સ્ટોરેજની સરખામણીમાં ક્લાઉડ કમ્પ્યુટિંગનો મુખ્ય ફાયદો શું છે?"),
                        options = LocalizedList(
                            listOf("Eliminates internet requirement", "On-demand scalability and access anywhere", "Requires physical floppy drives", "Slows down computer performance"),
                            listOf("इंटरनेट की जरूरत खत्म होना", "मांग अनुसार स्केलेबिलिटी और कहीं से भी पहुंच", "फ्लॉपी ड्राइव की अनिवार्यता", "कंप्यूटर धीमा होना"),
                            listOf("ઇન્ટરનેટ વિના કાર્ય", "જરૂરિયાત મુજબ ક્ષમતા અને ગમે ત્યાંથી એક્સેસ", "ડિસ્ક ફરજિયાત", "ધીમી ગતિ")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("Cloud computing enables elastic resources and remote accessibility across devices.", "क्लाउड कंप्यूटिंग किसी भी डिवाइस से डेटा एक्सेस और मांग के अनुसार विस्तार की सुविधा देता है।", "ક્લાઉડ ગમે ત્યાંથી સરળ એક્સેસ અને સ્કેલેબિલિટી આપે છે.")
                    )
                )
            }
            15 -> {
                list.add(
                    Question(
                        id = "c15_q1", chapterId = 15,
                        question = LocalizedText("In Python, how are code blocks (such as inside functions, if-statements, and loops) structured?", "पायथन में कोड ब्लॉक (जैसे फ़ंक्शन, लूप आदि) कैसे परिभाषित किए जाते हैं?", "Python માં કોડ બ્લોક (લૂપ, ફંક્શન વગેરે) કેવી રીતે ઓળખાય છે?"),
                        options = LocalizedList(
                            listOf("Curly braces { }", "Indentation (Whitespace)", "Begin ... End keywords", "Parentheses ( )"),
                            listOf("कर्ली ब्रेसेस { }", "इंडेंटेशन (स्पेस/दूरी)", "Begin ... End कीवर्ड्स", "कोष्ठक ( )"),
                            listOf("કર્લી કૌંસ { }", "ઇન્ડેન્ટેશન (સ્પેસ)", "Begin ... End", "કૌંસ ( )")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("Python strictly uses indentation rather than brackets to delimit blocks of code.", "पायथन में ब्रैकेट के बजाय इंडेंटेशन (स्पेसिंग) से ब्लॉक पहचाना जाता है।", "Python માં બ્લોક દર્શાવવા ઇન્ડેન્ટેશન વપરાય છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c15_q2", chapterId = 15,
                        question = LocalizedText("What is the standard file extension for Python script files?", "पायथन स्क्रिप्ट फाइलों का मानक फाइल एक्सटेंशन क्या होता है?", "Python સ્ક્રિપ્ટ ફાઇલનું માનક એક્સટેન્શન શું છે?"),
                        options = LocalizedList(
                            listOf(".py", ".pt", ".python", ".pyc"),
                            listOf(".py", ".pt", ".python", ".pyc"),
                            listOf(".py", ".pt", ".python", ".pyc")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("Python source code files are saved with the '.py' file extension.", "पायथन फाइलों का एक्सटेंशन .py होता है।", "Python ફાઇલ .py એક્સટેન્શનથી સેવ થાય છે.")
                    )
                )
            }
            16 -> {
                list.add(
                    Question(
                        id = "c16_q1", chapterId = 16,
                        question = LocalizedText("What emerging technology refers to a decentralized, distributed ledger that records transactions securely?", "विकेंद्रीकृत और वितरित लेजर तकनीक को क्या कहते हैं जो लेन-देन को सुरक्षित रिकॉर्ड करती है?", "વિકેન્દ્રીકૃત ડિજિટલ ખાતાવહી (લેજર) ટેકનોલોજીને શું કહેવાય છે?"),
                        options = LocalizedList(
                            listOf("Dial-up Networking", "Blockchain", "Vacuum Tube Computing", "Relational Normalization"),
                            listOf("डायल-अप नेटवर्किंग", "ब्लॉकचेन (Blockchain)", "वैक्यूम ट्यूब", "रिलेशनल नॉर्मलाइजेशन"),
                            listOf("ડાયલ-અપ", "બ્લોકચેઇન (Blockchain)", "વેક્યુમ ટ્યુબ", "નૉર્મલાઇઝેશન")
                        ),
                        correctOptionIndex = 1,
                        explanation = LocalizedText("Blockchain provides immutable, tamper-resistant transaction records across peer-to-peer nodes.", "ब्लॉकचेन एक सुरक्षित विकेंद्रीकृत लेजर है जिसका उपयोग क्रिप्टोकरेंसी और रिकॉर्ड सत्यापन में होता है।", "બ્લોકચેઇન સુરક્ષિત વિકેન્દ્રિત લેજર સિસ્ટમ છે.")
                    )
                )
                list.add(
                    Question(
                        id = "c16_q2", chapterId = 16,
                        question = LocalizedText("What does IoT stand for in contemporary information technology?", "आधुनिक सूचना प्रौद्योगिकी में IoT का पूर्ण रूप क्या है?", "માહિતી ટેકનોલોજીમાં IoT નું પૂરું નામ શું છે?"),
                        options = LocalizedList(
                            listOf("Internet of Things", "Internal Operating Tool", "Information of Technology", "Integrated Optical Transmitter"),
                            listOf("इंटरनेट ऑफ थिंग्स (Internet of Things)", "इंटरनल ऑपरेटिंग टूल", "इन्फॉर्मेशन ऑफ टेक्नोलॉजी", "इंटीग्रेटेड ऑप्टिकल ट्रांसमीटर"),
                            listOf("ઇન્ટરનેટ ઓફ થિંગ્સ (Internet of Things)", "ઇન્ટરનલ ટૂલ", "ઇન્ફોર્મેશન ટેકનોલોજી", "ઓપ્ટિકલ ટ્રાન્સમીટર")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("Internet of Things (IoT) describes physical objects equipped with sensors and network connectivity.", "IoT भौतिक उपकरणों का इंटरनेट से जुड़ाव है जिससे वे डेटा का आदान-प्रदान करते हैं।", "IoT ભૌતિક સાધનોને ઇન્ટરનેટ સાથે જોડી ડેટાની આપ-લે કરે છે.")
                    )
                )
            }
            else -> {
                list.add(
                    Question(
                        id = "c${id}_q1", chapterId = id,
                        question = LocalizedText("Which domain competency is taught in Chapter $number ($titleEn)?", "अध्याय $number ($titleHi) में कौन सी मुख्य दक्षता सिखाई जाती है?", "પ્રકરણ $number માં કઈ મુખ્ય કુશળતા શીખવવામાં આવે છે?"),
                        options = LocalizedList(
                            listOf(titleEn, "Mechanical Drafting", "Automobile Overhauling", "Civil Surveying"),
                            listOf(titleHi, "मैकेनिकल ड्राफ्टिंग", "ऑटोमोबाइल ओवरहॉलिंग", "सिविल सर्वे"),
                            listOf(titleGu, "મિકેનિકલ ડ્રાફ્ટિંગ", "ઓટોમોબાઇલ રિપેર", "સર્વેક્ષણ")
                        ),
                        correctOptionIndex = 0,
                        explanation = LocalizedText("Core module in ITI COPA curriculum.", "आईटीआई कोपा पाठ्यक्रम का महत्वपूर्ण मॉड्यूल।", "ITI COPA નો મુખ્ય અભ્યાસક્રમ.")
                    )
                )
            }
        }

        return list.withBalancedOptionDistribution()
    }
}
