package com.example.lesson.data

import com.example.lesson.model.*

object Chapter2Data {
    fun getChapter(): Chapter {
        val topics = listOf(
            // ==========================================
            // Topic 1: Introduction to Computers
            // ==========================================
            LessonTopic(
                id = "c2_t1",
                chapterId = 2,
                topicNumber = 1,
                title = LocalizedText(
                    en = "1. Introduction to Computers",
                    hi = "1. कंप्यूटर का परिचय (Introduction to Computers)",
                    gu = "1. કોમ્પ્યુટરનો પરિચય (Introduction to Computers)"
                ),
                introduction = LocalizedText(
                    en = "Computers are the cornerstone of the modern digital era. From smartphone microchips to massive cloud datacenters, understanding the core concepts of computing empowers IT professionals to solve complex problems efficiently.",
                    hi = "कंप्यूटर आधुनिक डिजिटल युग की रीढ़ हैं। स्मार्टफोन माइक्रोचिप्स से लेकर विशाल क्लाउड डेटासेंटर तक, कंप्यूटर की बुनियादी अवधारणाओं को समझना आईटी पेशेवरों को सशक्त बनाता है।",
                    gu = "કોમ્પ્યુટર આજના ડિજિટલ યુગનો આધારસ્તંભ છે. સ્માર્ટફોનથી લઈને વિશાળ ક્લાઉડ સર્વર્સ સુધી, કોમ્પ્યુટિંગના મૂળભૂત સિદ્ધાંતો સમજવા ખૂબ જ મહત્વપૂર્ણ છે."
                ),
                explanation = LocalizedText(
                    en = "A computer is an electronic, programmable machine that accepts raw data through input units, processes it systematically according to stored software instructions in the CPU, stores intermediate and final results in memory, and presents meaningful information through output devices. It operates strictly on the IPO (Input - Process - Output) cycle. Charles Babbage is hailed as the 'Father of Computing' for conceptualizing the Analytical Engine, while Augusta Ada Lovelace is recognized as the world's first computer programmer.",
                    hi = "कंप्यूटर एक इलेक्ट्रॉनिक, प्रोग्राम करने योग्य मशीन है जो इनपुट उपकरणों के माध्यम से कच्चा डेटा स्वीकार करती है, सीपीयू में संग्रहीत सॉफ़्टवेयर निर्देशों के अनुसार इसे व्यवस्थित रूप से संसाधित (process) करती है, मध्यवर्ती परिणामों को मेमोरी में सहेजती है, और आउटपुट उपकरणों द्वारा सार्थक परिणाम प्रस्तुत करती है। यह पूरी तरह से IPO (Input - Process - Output) चक्र पर काम करता है। चार्ल्स बैबेज को कंप्यूटर का जनक और एडा लवलेस को पहली कंप्यूटर प्रोग्रामर माना जाता है।",
                    gu = "કોમ્પ્યુટર એક પ્રોગ્રામેબલ ઇલેક્ટ્રોનિક સાધન છે જે ઇનપુટ સાધનો દ્વારા કાચો ડેટા મેળવે છે, CPU માં સોફ્ટવેર સૂચનાઓ અનુસાર પ્રોસેસ કરે છે, મેમરીમાં સંગ્રહે છે અને આઉટપુટ સાધનો દ્વારા અર્થપૂર્ણ માહિતી આપે છે. તે સંપૂર્ણપણે IPO (Input - Process - Output) ચક્ર પર કામ કરે છે. ચાર્લ્સ બેબેજ કોમ્પ્યુટરના પિતા અને એડા લવલેસ પ્રથમ પ્રોગ્રામર ગણાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Operates on the fundamental IPO (Input-Process-Output) model.",
                        "Distinguishes between 'Data' (raw facts and figures) and 'Information' (processed, structured data).",
                        "Charles Babbage designed the Difference Engine (1822) and Analytical Engine (1837).",
                        "Modern computers follow John von Neumann's stored-program architecture."
                    ),
                    hi = listOf(
                        "कंप्यूटर मूलभूत IPO (इनपुट-प्रोसेस-आउटपुट) मॉडल पर काम करता है।",
                        "'डेटा' (कच्चे तथ्य और आंकड़े) और 'सूचना' (संसाधित व सार्थक डेटा) में स्पष्ट अंतर होता है।",
                        "चार्ल्स बैबेज ने डिफरेंस इंजन (1822) और एनालिटिकल इंजन (1837) की रूपरेखा तैयार की।",
                        "आधुनिक कंप्यूटर जॉन वॉन न्यूमैन के स्टोर्ड-प्रोग्राम आर्किटेक्चर का पालन करते हैं।"
                    ),
                    gu = listOf(
                        "કોમ્પ્યુટર મૂળભૂત IPO (ઇનપુટ-પ્રોસેસ-આઉટપુટ) સિદ્ધાંત પર કાર્ય કરે છે.",
                        "'ડેટા' (કાચા આંકડા) અને 'માહિતી' (પ્રોસેસ થયેલ અર્થપૂર્ણ ડેટા) વચ્ચે મોટો તફાવત છે.",
                        "ચાર્લ્સ બેબેજે ડિફરન્સ એન્જિન અને એનાલિટિકલ એન્જિનની ડિઝાઇન કરી હતી.",
                        "આધુનિક કોમ્પ્યુટર્સ જોન વોન ન્યુમેનના સ્ટોર્ડ-પ્રોગ્રામ આર્કિટેક્ચર પર આધારિત છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "When an online store scans a barcode (Input), the database looks up the item price and calculates tax (Processing), and prints an invoice with total payable amount (Output).",
                    hi = "जब कोई बिलिंग काउंटर बारकोड स्कैन करता है (इनपुट), तो सिस्टम वस्तु की कीमत और टैक्स की गणना करता है (प्रोसेसिंग), और अंतिम बिल प्रिंट करता है (आउटपुट)।",
                    gu = "જ્યારે મોલમાં બારકોડ સ્કેન થાય છે (ઇનપુટ), સિસ્ટમ ડેટાબેઝમાંથી ભાવ શોધી જીએસટી ગણે છે (પ્રોસેસિંગ), અને રસીદ છાપે છે (આઉટપુટ)."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("IPO Cycle", "IPO चक्र (IPO Cycle)", "IPO સાયકલ (IPO Cycle)"),
                        definition = LocalizedText(
                            "Input, Process, Output: the foundational operational sequence of every computing device.",
                            "इनपुट, प्रोसेस, आउटपुट: प्रत्येक कंप्यूटिंग उपकरण का बुनियादी परिचालन अनुक्रम।",
                            "ઇનપુટ, પ્રોસેસ, આઉટપુટ: દરેક કોમ્પ્યુટરનો મૂળભૂત કાર્ય ક્રમ."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Data vs Information", "डेटा बनाम सूचना", "ડેટા વિરુદ્ધ માહિતી"),
                        definition = LocalizedText(
                            "Data is unorganized raw facts; Information is processed data that possesses context and meaning.",
                            "डेटा असंपादित कच्चे तथ्य हैं; सूचना संसाधित डेटा है जिसका कोई निश्चित संदर्भ और अर्थ होता है।",
                            "ડેટા એ કાચી વિગત છે; માહિતી એ પ્રોસેસ થયેલી અર્થપૂર્ણ વિગત છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Computers take raw data as input and convert it into valuable information.",
                        "The IPO cycle is universally applicable to all digital computing systems.",
                        "Charles Babbage is honored as the Father of Computing."
                    ),
                    hi = listOf(
                        "कंप्यूटर कच्चे डेटा को इनपुट लेकर उपयोगी सूचना में बदलता है।",
                        "IPO चक्र सभी डिजिटल कंप्यूटरों पर सार्वभौमिक रूप से लागू होता है।",
                        "चार्ल्स बैबेज को कंप्यूटर का जनक कहा जाता है।"
                    ),
                    gu = listOf(
                        "કોમ્પ્યુટર કાચા ડેટાને મૂલ્યવાન માહિતીમાં રૂપાંતરિત કરે છે.",
                        "IPO ચક્ર તમામ ડિજિટલ સિસ્ટમો પર લાગુ પડે છે.",
                        "ચાર્લ્સ બેબેજ કોમ્પ્યુટર જગતના પિતા ગણાય છે."
                    )
                )
            ),

            // ==========================================
            // Topic 2: Characteristics and Applications of Computers
            // ==========================================
            LessonTopic(
                id = "c2_t2",
                chapterId = 2,
                topicNumber = 2,
                title = LocalizedText(
                    en = "2. Characteristics and Applications of Computers",
                    hi = "2. कंप्यूटर की विशेषताएं और अनुप्रयोग (Characteristics & Applications)",
                    gu = "2. કોમ્પ્યુટરની લાક્ષણિકતાઓ અને ઉપયોગો (Characteristics & Applications)"
                ),
                introduction = LocalizedText(
                    en = "Computers have reshaped human industry because of remarkable attributes including phenomenal operational speed, pinpoint accuracy, tireless diligence, and vast storage capacity.",
                    hi = "अविश्वसनीय गति, सटीक सटीकता, अथक कर्मठता और विशाल भंडारण क्षमता जैसी विशेषताओं के कारण कंप्यूटर ने मानव जीवन और उद्योग के हर पहलू को बदल दिया है।",
                    gu = "અદભુત ઝડપ, ચોકસાઈ, અથાક પરિશ્રમ અને વિશાળ સંગ્રહ શક્તિ જેવા ગુણોને લીધે કોમ્પ્યુટરે દરેક ઉદ્યોગનું સ્વરૂપ બદલી નાખ્યું છે."
                ),
                explanation = LocalizedText(
                    en = "The primary characteristics of computers include: (1) Speed (executing billions of calculations per second measured in Gigahertz and MIPS), (2) Accuracy (computing without mathematical errors under the GIGO principle), (3) Diligence (never tiring, losing focus, or making fatigue mistakes), (4) Versatility (executing vastly diverse tasks ranging from music streaming to medical CT scans), and (5) Huge Storage (archiving terabytes of digital records securely). Their applications span healthcare, banking, space exploration, e-governance, scientific climate simulation, and automated manufacturing.",
                    hi = "कंप्यूटर की प्रमुख विशेषताओं में शामिल हैं: (1) तीव्र गति (प्रति सेकंड अरबों गणनाएं - गीगाहर्ट्ज़ और MIPS में मापी जाती हैं), (2) अचूक सटीकता (GIGO सिद्धांत के तहत शत-प्रतिशत सही परिणाम), (3) कर्मठता/अथकता (बिना थके या ध्यान खोए लगातार काम करना), (4) बहुमुखी प्रतिभा (संगीत बजाने से लेकर रॉकेट लॉन्च तक विभिन्न कार्य), और (5) विशाल भंडारण क्षमता। अनुप्रयोगों में बैंकिंग, स्वास्थ्य सेवा, अंतरिक्ष विज्ञान, मौसम पूर्वानुमान और ई-गवर्नेंस शामिल हैं।",
                    gu = "કોમ્પ્યુટરની મુખ્ય લાક્ષણિકતાઓ: (1) અતિ ઝડપ (ગીગાહર્ટ્ઝ અને MIPS માં ગણતરી), (2) ચોકસાઈ (GIGO નિયમ મુજબ સચોટ પરિણામ), (3) પરિશ્રમશીલતા (થાક્યા વિના એકધારી ચોકસાઈ), (4) બહુમુખી ઉપયોગિતા (વિવિધ પ્રકારના સોફ્ટવેર ચલાવવાની ક્ષમતા), અને (5) વિશાળ સંગ્રહ ક્ષમતા. બેંકિંગ, હોસ્પિટલ, અંતરિક્ષ વિજ્ઞાન અને શિક્ષણમાં તેનો વ્યાપક ઉપયોગ થાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Speed is measured in Gigahertz (GHz) and MIPS (Million Instructions Per Second).",
                        "GIGO (Garbage In, Garbage Out) means output validity is directly governed by input accuracy.",
                        "Diligence guarantees continuous uptime without emotional distractions or fatigue.",
                        "Versatility enables a single machine to switch between disparate workloads seamlessly."
                    ),
                    hi = listOf(
                        "गति गीगाहर्ट्ज़ (GHz) और MIPS (मिलियन इंस्ट्रक्शन्स पर सेकंड) में मापी जाती है।",
                        "GIGO (Garbage In, Garbage Out) का अर्थ है: यदि गलत इनपुट दिया तो गलत ही आउटपुट मिलेगा।",
                        "कर्मठता (Diligence) यह सुनिश्चित करती है कि कंप्यूटर कभी थकता नहीं है।",
                        "बहुमुखी प्रतिभा (Versatility) के कारण एक ही मशीन विभिन्न प्रकार के कार्य कर सकती है।"
                    ),
                    gu = listOf(
                        "ઝડપ ગીગાહર્ટ્ઝ (GHz) અને MIPS માં મપાય છે.",
                        "GIGO (Garbage In, Garbage Out) એટલે કે ખોટા ઇનપુટનું પરિણામ હંમેશા ખોટું જ મળે.",
                        "ખંત/પરિશ્રમશીલતા (Diligence) ને લીધે કોમ્પ્યુટર સતત કામ કરવા છતાં થાકતું નથી.",
                        "બહુમુખી ઉપયોગિતા (Versatility) એક જ સિસ્ટમ પર અનેક કાર્યો શક્ય બનાવે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Core banking mainframes process millions of ATM debit and credit transactions simultaneously 24 hours a day with zero calculation errors.",
                    hi = "बैंकों के कोर सर्वर चौबीसों घंटे बिना रुके लाखों एटीएम और यूपीआई लेनदेन को बिना किसी गणितीय त्रुटि के प्रोसेस करते हैं।",
                    gu = "બેંકિંગ સર્વર્સ ચોવીસે કલાક લાખો એટીએમ અને ઓનલાઇન ટ્રાન્ઝેક્શન કોઈપણ ભૂલ વગર સફળતાપૂર્વક પ્રોસેસ કરે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("GIGO", "GIGO (कचरा अंदर, कचरा बाहर)", "GIGO (કચરો અંદર, કચરો બહાર)"),
                        definition = LocalizedText(
                            "Garbage In, Garbage Out: Computer output accuracy depends entirely on the accuracy of inputted data.",
                            "गार्बेज इन, गार्बेज आउट: कंप्यूटर का परिणाम शत-प्रतिशत इनपुट डेटा की शुद्धता पर निर्भर करता है।",
                            "ગાર્બેજ ઇન, ગાર્બેજ આઉટ: જો ઇનપુટ ખોટું હશે તો પરિણામ પણ ખોટું જ મળશે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Diligence", "कर्मठता (Diligence)", "પરિશ્રમશીલતા (Diligence)"),
                        definition = LocalizedText(
                            "The capacity to perform continuous repetitive calculations without exhaustion or inconsistency.",
                            "बिना थके, बिना ऊबे और बिना किसी विचलन के लगातार सटीक कार्य करने की क्षमता।",
                            "થાક કે કંટાળા વગર સતત એકસરખી ચોકસાઈથી કામ કરવાની અદભુત ક્ષમતા."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "High computational speed and pinpoint accuracy drive modern industrial automation.",
                        "Computers lack human emotion and intuition, adhering strictly to logic and code.",
                        "GIGO is the guiding rule of data validation."
                    ),
                    hi = listOf(
                        "उच्च गति और अचूक सटीकता औद्योगिक स्वचालन को गति प्रदान करती हैं।",
                        "कंप्यूटर में भावनाएं नहीं होतीं, वह केवल तर्क और कोड के अनुसार चलता है।",
                        "डेटा की शुद्धता के लिए GIGO नियम अत्यंत महत्वपूर्ण है।"
                    ),
                    gu = listOf(
                        "ઝડપી પ્રોસેસિંગ અને ચોકસાઈ આજના ડિજિટલ યુગના આધાર છે.",
                        "કોમ્પ્યુટરમાં પોતાની લાગણી નથી, તે માત્ર પ્રોગ્રામ મુજબ કામ કરે છે.",
                        "ડેટા સાચો હોય તો જ પરિણામ સાચું મળે (GIGO)."
                    )
                )
            ),

            // ==========================================
            // Topic 3: History and Generations of Computers
            // ==========================================
            LessonTopic(
                id = "c2_t3",
                chapterId = 2,
                topicNumber = 3,
                title = LocalizedText(
                    en = "3. History and Generations of Computers",
                    hi = "3. कंप्यूटर का इतिहास और पीढ़ियां (Generations of Computers)",
                    gu = "3. કોમ્પ્યુટરનો ઇતિહાસ અને પેઢીઓ (Generations of Computers)"
                ),
                introduction = LocalizedText(
                    en = "The evolution of computing from massive room-sized electromechanical calculators to palm-sized smartphones is organized into five distinct technological generations.",
                    hi = "विशाल कमरों के आकार के इलेक्ट्रो-मैकेनिकल कैलकुलेटरों से लेकर हथेली में समाने वाले स्मार्टफोन तक के कंप्यूटर के विकास को पांच स्पष्ट पीढ़ियों में विभाजित किया गया है।",
                    gu = "વિશાળ ઓરડા જેવડા મશીનોથી લઈને આજના સ્માર્ટફોન સુધીની કોમ્પ્યુટરની સફર પાંચ તકનીકી પેઢીઓમાં વહેંચાયેલી છે."
                ),
                explanation = LocalizedText(
                    en = "The 5 Generations are defined by fundamental switching hardware: (1) First Gen (1940-1956): Vacuum Tubes; programmed in Machine language; massive, power-hungry, and generated huge heat (e.g., ENIAC, UNIVAC, EDVAC). (2) Second Gen (1956-1963): Transistors (invented at Bell Labs by Shockley, Bardeen, Brattain); Assembly language & early high-level languages like FORTRAN & COBOL; faster and smaller. (3) Third Gen (1964-1971): Integrated Circuits (ICs) pioneered by Jack Kilby and Robert Noyce; keyboard input and monitor output introduced (e.g., IBM 360). (4) Fourth Gen (1971-Present): VLSI / Microprocessors (Intel 4004 onwards); ushered personal computers (PC), high-level languages (C, C++, Java), and the Internet. (5) Fifth Gen (Present & Future): ULSI and Artificial Intelligence (AI, neural networks, quantum computing, natural language processing).",
                    hi = "कंप्यूटर की 5 पीढ़ियां उनके मुख्य इलेक्ट्रॉनिक घटक पर आधारित हैं: (1) प्रथम पीढ़ी (1940-1956): वैक्यूम ट्यूब; मशीनी भाषा; अत्यधिक बिजली और गर्मी (जैसे ENIAC, UNIVAC)। (2) द्वितीय पीढ़ी (1956-1963): ट्रांजिस्टर; असेंबली और FORTRAN/COBOL भाषा; छोटे व तेज़। (3) तृतीय पीढ़ी (1964-1971): इंटीग्रेटेड सर्किट (IC); कीबोर्ड और मॉनिटर का आगमन (जैसे IBM 360)। (4) चतुर्थ पीढ़ी (1971-वर्तमान): माइक्रोप्रोसेसर (VLSI तकनीक); पर्सनल कंप्यूटर और इंटरनेट का युग। (5) पंचम पीढ़ी (वर्तमान व भविष्य): अल्ट्रा लार्ज स्केल इंटीग्रेशन (ULSI) और कृत्रिम बुद्धिमत्ता (AI, क्वांटम कंप्यूटिंग)।",
                    gu = "કોમ્પ્યુટરની 5 પેઢીઓ: (1) ૧લી પેઢી (1940-1956): વેક્યુમ ટ્યુબ; મશીન લેંગ્વેજ; પુષ્કળ ગરમી અને મોટો આકાર (ENIAC, UNIVAC). (2) ૨જી પેઢી (1956-1963): ટ્રાન્ઝિસ્ટર; એસેમ્બલી ભાષા અને FORTRAN/COBOL. (3) ૩જી પેઢી (1964-1971): ઇન્ટિગ્રેટેડ સર્કિટ (IC); કીબોર્ડ અને મોનિટરની શરૂઆત (IBM 360). (4) ૪થી પેઢી (1971-હાલ): માઇક્રોપ્રોસેસર (VLSI); પર્સનલ કોમ્પ્યુટર્સ (PC) અને ઇન્ટરનેટ. (5) ૫મી પેઢી (હાલ અને ભવિષ્ય): આર્ટિફિશિયલ ઇન્ટેલિજન્સ (AI) અને ક્વોન્ટમ કોમ્પ્યુટિંગ."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "1st Gen: Vacuum Tubes (1940-1956), Machine Language.",
                        "2nd Gen: Transistors (1956-1963), Assembly & early High-Level Languages.",
                        "3rd Gen: Integrated Circuits / ICs (1964-1971), Monitored Time-Sharing OS.",
                        "4th Gen: VLSI Microprocessors (1971-Present), Personal Computers & Internet.",
                        "5th Gen: ULSI, Artificial Intelligence, Robotics, and Quantum Computing."
                    ),
                    hi = listOf(
                        "पहली पीढ़ी: वैक्यूम ट्यूब (1940-1956), मशीनी भाषा।",
                        "दूसरी पीढ़ी: ट्रांजिस्टर (1956-1963), असेंबली भाषा।",
                        "तीसरी पीढ़ी: इंटीग्रेटेड सर्किट - IC (1964-1971), कीबोर्ड/मॉनिटर।",
                        "चौथी पीढ़ी: माइक्रोप्रोसेसर / VLSI (1971-वर्तमान), पर्सनल कंप्यूटर।",
                        "पांचवीं पीढ़ी: ULSI, आर्टिफिशियल इंटेलिजेंस (AI) और क्वांटम कंप्यूटिंग।"
                    ),
                    gu = listOf(
                        "૧લી પેઢી: વેક્યુમ ટ્યુબ (1940-1956), મશીન લેંગ્વેજ.",
                        "૨જી પેઢી: ટ્રાન્ઝિસ્ટર (1956-1963), એસેમ્બલી લેંગ્વેજ.",
                        "૩જી પેઢી: ઇન્ટિગ્રેટેડ સર્કિટ - IC (1964-1971), મોનિટર/કીબોર્ડ.",
                        "૪થી પેઢી: માઇક્રોપ્રોસેસર - VLSI (1971-હાલ), પર્સનલ કોમ્પ્યુટર.",
                        "૫મી પેઢી: ULSI, આર્ટિફિશિયલ ઇન્ટેલિજન્સ (AI) અને રોબોટિક્સ."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "ENIAC in 1946 weighed 30 tons and occupied an entire large hall, while today's smartwatch packs thousands of times more computing power onto a user's wrist.",
                    hi = "1946 में बना ENIAC कंप्यूटर 30 टन भारी था और पूरे कमरे में फैला था, जबकि आज की छोटी स्मार्टवॉच उससे हजारों गुना अधिक शक्तिशाली है।",
                    gu = "1946નો ENIAC કોમ્પ્યુટર 30 ટન વજન ધરાવતો અને આખો હોલ રોકતો, જ્યારે આજની સ્માર્ટવોચ તેના કરતાં હજારો ગણી ઝડપી અને નાની છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Vacuum Tube", "वैक्यूम ट्यूब (Vacuum Tube)", "વેક્યુમ ટ્યુબ (Vacuum Tube)"),
                        definition = LocalizedText(
                            "Glass bulb switching device used in 1st gen computers that controlled electric current across vacuum filaments.",
                            "प्रथम पीढ़ी के कंप्यूटरों में प्रयुक्त कांच का वाल्व जो निर्वात में विद्युत प्रवाह को नियंत्रित करता था।",
                            "૧લી પેઢીમાં વિદ્યુત પ્રવાહ નિયંત્રિત કરતો કાચનો મોટો બલ્બ જે ખૂબ ગરમી પેદા કરતો."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Microprocessor", "माइक्रोप्रोसेसर (Microprocessor)", "માઇક્રોપ્રોસેસર (Microprocessor)"),
                        definition = LocalizedText(
                            "An integrated circuit that encapsulates the complete CPU functionality onto a single silicon chip.",
                            "एकल सिलिकॉन चिप पर संपूर्ण सीपीयू सर्किट को समाहित करने वाली एकीकृत चिप।",
                            "એક જ સિલિકોન ચિપ પર આખા CPU ના સર્કિટ્સ ધરાવતી આધુનિક પ્રોસેસર ચિપ."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Each generation is categorized by its core switching electronic component.",
                        "Progress shifted hardware from bulky, hot tubes to microprocessors and AI chips.",
                        "Miniaturization increased reliability and slashed manufacturing costs exponentially."
                    ),
                    hi = listOf(
                        "कंप्यूटर की प्रत्येक पीढ़ी उसके मुख्य इलेक्ट्रॉनिक स्विचिंग घटक से पहचानी जाती है।",
                        "विकास के साथ कंप्यूटर का आकार छोटा, गति तेज और बिजली की खपत कम हुई।",
                        "माइक्रोप्रोसेसर के आविष्कार ने पर्सनल कंप्यूटर क्रांति को जन्म दिया।"
                    ),
                    gu = listOf(
                        "દરેક પેઢી તેના મુખ્ય ઇલેક્ટ્રોનિક ઘટકથી અલગ ઓળખાય છે.",
                        "સમય જતાં કદ ઘટ્યું, ઝડપ વધી અને વિશ્વસનીયતામાં જબરદસ્ત સુધારો થયો.",
                        "માઇક્રોપ્રોસેસરે ઘર-ઘર સુધી કોમ્પ્યુટર પહોંચાડ્યા."
                    )
                )
            ),

            // ==========================================
            // Topic 4: Types and Classification of Computers
            // ==========================================
            LessonTopic(
                id = "c2_t4",
                chapterId = 2,
                topicNumber = 4,
                title = LocalizedText(
                    en = "4. Types and Classification of Computers",
                    hi = "4. कंप्यूटर के प्रकार और वर्गीकरण (Classification of Computers)",
                    gu = "4. કોમ્પ્યુટરના પ્રકારો અને વર્ગીકરણ (Classification of Computers)"
                ),
                introduction = LocalizedText(
                    en = "Computers are classified based on operational principles (Analog, Digital, Hybrid) and physical scale and computational capacity (Supercomputers, Mainframes, Minicomputers, Microcomputers).",
                    hi = "कंप्यूटरों को उनके कार्य सिद्धांत (एनालॉग, डिजिटल, हाइब्रिड) और आकार व प्रसंस्करण क्षमता (सुपरकंप्यूटर, मेनफ्रेम, मिनीकंप्यूटर, माइक्रोकंप्यूटर) के आधार पर वर्गीकृत किया जाता है।",
                    gu = "કોમ્પ્યુટર્સને તેમના કાર્ય સિદ્ધાંત (એનાલોગ, ડિજિટલ, હાઇબ્રિડ) અને કદ તેમજ પ્રોસેસિંગ ક્ષમતા મુજબ વર્ગીકૃત કરવામાં આવે છે."
                ),
                explanation = LocalizedText(
                    en = "By Data Handling: (1) Analog Computers measure continuous physical quantities like voltage, pressure, or temperature (e.g., analog speedometer). (2) Digital Computers process discrete binary data (0s and 1s) with absolute mathematical precision (e.g., PCs, laptops). (3) Hybrid Computers integrate analog measurement with digital processing (e.g., intensive care ICU patient telemetry and petrol pumps). By Size & Processing Power: (1) Supercomputers: Highest computational capability (measured in FLOPS) for weather modeling and astrophysics (e.g., India's PARAM series, Fugaku, Frontier). (2) Mainframe Computers: Enterprise transaction powerhouses supporting thousands of concurrent users (e.g., banking cores, airline reservation). (3) Minicomputers (Midrange): Multi-user systems for mid-sized manufacturing. (4) Microcomputers: Single-user PCs, laptops, tablets, and smartphones powered by microprocessors.",
                    hi = "कार्यप्रणाली के आधार पर: (1) एनालॉग कंप्यूटर: निरंतर भौतिक मात्राओं जैसे तापमान, दबाव और वोल्टेज को मापते हैं। (2) डिजिटल कंप्यूटर: बाइनरी अंकों (0 और 1) पर अंकगणितीय गणना करते हैं (जैसे डेस्कटॉप, लैपटॉप)। (3) हाइब्रिड कंप्यूटर: दोनों का संयोजन (जैसे ICU मॉनिटर और पेट्रोल डिस्पेंसर मशीन)। आकार व क्षमता के आधार पर: (1) सुपरकंप्यूटर: सर्वाधिक शक्तिशाली, FLOPS में मापी जाने वाली गति (जैसे भारत का 'परम')। (2) मेनफ्रेम कंप्यूटर: हजारों उपयोगकर्ताओं के समकालिक लेनदेन संभालने वाले बड़े सर्वर (बैंक, रेलवे)। (3) मिनीकंप्यूटर: मध्यम आकार के व्यावसायिक सिस्टम। (4) माइक्रोकंप्यूटर: आम उपयोग के पर्सनल कंप्यूटर, लैपटॉप और स्मार्टफोन।",
                    gu = "કાર્ય મુજબ: (1) એનાલોગ: વોલ્ટેજ, તાપમાન જેવા સતત ભૌતિક માપો માપે છે. (2) ડિજિટલ: બાઇનરી (0 અને 1) પર ચોક્કસ ગણતરી કરે છે (PC, લેપટોપ). (3) હાઇબ્રિડ: એનાલોગ અને ડિજિટલ બંનેનું મિશ્રણ (ICU મોનિટર, પેટ્રોલ પંપ). કદ અને શક્તિ મુજબ: (1) સુપરકોમ્પ્યુટર: સૌથી ઝડપી (ભારતનું 'પરમ', Fugaku). (2) મેઇનફ્રેમ: બેંકો અને રેલવેમાં હજારો યુઝર્સના એકસાથે કામ માટે. (3) મિનીકોમ્પ્યુટર: મધ્યમ કદની સંસ્થાઓ માટે. (4) માઇક્રોકોમ્પ્યુટર: સામાન્ય વપરાશકર્તા માટેના ડેસ્કટોપ, લેપટોપ અને ટેબ્લેટ્સ."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Analog computes by measuring continuous physical variations.",
                        "Digital computes by counting discrete binary digits (bits).",
                        "Hybrid combines analog sensors with digital calculation accuracy.",
                        "Supercomputer speed is benchmarked in FLOPS (Floating-Point Operations Per Second).",
                        "India's premier supercomputing initiative is C-DAC's PARAM series (PARAM 8000, PARAM Shivay)."
                    ),
                    hi = listOf(
                        "एनालॉग निरंतर भौतिक परिवर्तनों को मापकर काम करता है।",
                        "डिजिटल असतत बाइनरी अंकों (0 और 1) की गिनती करके गणना करता है।",
                        "हाइब्रिड एनालॉग सेंसिंग और डिजिटल गणना को जोड़ता है।",
                        "सुपरकंप्यूटर की गति FLOPS (फ्लोटिंग-पॉइंट ऑपरेशन्स प्रति सेकंड) में मापी जाती है।",
                        "भारत की प्रमुख सुपरकंप्यूटर श्रृंखला C-DAC की 'परम' (PARAM) है।"
                    ),
                    gu = listOf(
                        "એનાલોગ સતત ભૌતિક ફેરફારો માપે છે.",
                        "ડિજિટલ બાઇનરી અંકો (0 અને 1) ની ચોક્કસ ગણતરી કરે છે.",
                        "હાઇબ્રિડ એનાલોગ સેન્સિંગ અને ડિજિટલ પ્રોસેસિંગ ભેગું કરે છે.",
                        "સુપરકોમ્પ્યુટરની ઝડપ FLOPS માં મપાય છે.",
                        "ભારતની પ્રખ્યાત સુપરકોમ્પ્યુટર શ્રેણી C-DAC ની 'પરમ' (PARAM) છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Modern hospital ICU patient monitors are Hybrid computers: sensors measure analog heart rate pulses and instantly convert them to digital numbers and alarms.",
                    hi = "आईसीयू (ICU) में मरीज का मॉनिटर हाइब्रिड कंप्यूटर होता है: वह दिल की धड़कन (एनालॉग) को नापकर स्क्रीन पर डिजिटल संख्या और अलार्म में प्रदर्शित करता है।",
                    gu = "હોસ્પિટલના ICU મોનિટર હાઇબ્રિડ કોમ્પ્યુટર છે: તે દર્દીના ધબકારા એનાલોગ રીતે માપી સ્ક્રીન પર ડિજિટલ આંકડા દર્શાવે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Supercomputer", "सुपरकंप्यूटर (Supercomputer)", "સુપરકોમ્પ્યુટર (Supercomputer)"),
                        definition = LocalizedText(
                            "Massively parallel computer engineered for extreme scientific calculations measured in petaflops/exaflops.",
                            "वैज्ञानिक अनुसंधानों और जटिल गणनाओं के लिए अत्यधिक उच्च गति वाली समानांतर प्रसंस्करण प्रणाली।",
                            "અબજો ગણતરીઓ પ્રતિ સેકન્ડે કરવા માટે રચાયેલ સૌથી શક્તિશાળી કોમ્પ્યુટર."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Hybrid Computer", "हाइब्रिड कंप्यूटर (Hybrid Computer)", "હાઇબ્રિડ કોમ્પ્યુટર (Hybrid Computer)"),
                        definition = LocalizedText(
                            "A system combining analog signal acquisition with digital data processing accuracy.",
                            "एनालॉग सिग्नल इनपुट और डिजिटल डेटा प्रोसेसिंग दोनों को जोड़ने वाला सिस्टम।",
                            "એનાલોગ ઇનપુટ અને ડિજિટલ પ્રોસેસિંગનું મિશ્રણ ધરાવતી સિસ્ટમ."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Digital computers dominate business and education due to programmable flexibility.",
                        "Supercomputers solve global-scale problems like climate change and genomics.",
                        "Microcomputers put computing power into every pocket and desk."
                    ),
                    hi = listOf(
                        "प्रोग्राम करने की सुविधा के कारण डिजिटल कंप्यूटर व्यवसाय और शिक्षा में सर्वव्यापी हैं।",
                        "सुपरकंप्यूटर मौसम और अंतरिक्ष जैसी जटिल वैज्ञानिक समस्याओं को हल करते हैं।",
                        "माइक्रोकंप्यूटर ने तकनीक को आम जनमानस तक पहुंचाया।"
                    ),
                    gu = listOf(
                        "સરળ પ્રોગ્રામિંગને કારણે ડિજિટલ કોમ્પ્યુટર્સ સર્વત્ર પ્રચલિત છે.",
                        "સુપરકોમ્પ્યુટર્સ જટિલ વૈજ્ઞાનિક સંશોધનો પાર પાડે છે.",
                        "માઇક્રોકોમ્પ્યુટરે દરેક વ્યક્તિના ટેબલ સુધી ટેકનોલોજી પહોંચાડી."
                    )
                )
            ),

            // ==========================================
            // Topic 5: Basic Components of a Computer System
            // ==========================================
            LessonTopic(
                id = "c2_t5",
                chapterId = 2,
                topicNumber = 5,
                title = LocalizedText(
                    en = "5. Basic Components of a Computer System",
                    hi = "5. कंप्यूटर सिस्टम के बुनियादी घटक (Components of Computer)",
                    gu = "5. કોમ્પ્યુટર સિસ્ટમના મૂળભૂત ઘટકો (Components of Computer)"
                ),
                introduction = LocalizedText(
                    en = "A desktop or server is an orchestra of interconnected subsystems: the motherboard, power supply, processor, internal buses, and expansion slots working in tight synchronization.",
                    hi = "एक डेस्कटॉप कंप्यूटर परस्पर जुड़े उप-प्रणालियों का एक सुव्यवस्थित नेटवर्क है: मदरबोर्ड, बिजली आपूर्ति (SMPS), प्रोसेसर, बसें और एक्सपेंशन स्लॉट जो एक साथ मिलकर काम करते हैं।",
                    gu = "ડેસ્કટોપ કોમ્પ્યુટર એ અંદરોઅંદર જોડાયેલા ભાગોનું એક સુવ્યવસ્થિત તંત્ર છે: મધરબોર્ડ, SMPS, પ્રોસેસર, સિસ્ટમ બસ અને કનેક્ટર્સ."
                ),
                explanation = LocalizedText(
                    en = "The primary hardware components inside the chassis include: (1) Motherboard (System Board): The central multi-layer Printed Circuit Board (PCB) housing the CPU socket, RAM DIMM slots, chipset, and expansion buses. (2) SMPS (Switched Mode Power Supply): Converts high-voltage AC mains (220V) into clean, regulated low-voltage DC (+3.3V, +5V, +12V) for electronic chips. (3) System Buses: High-speed copper signal pathways divided into the Data Bus (transfers actual byte values), Address Bus (specifies physical memory locations), and Control Bus (delivers read/write clock signals). (4) Expansion Slots (PCI Express / PCIe): Interface slots for dedicated graphics cards, sound cards, and network adapters.",
                    hi = "कंप्यूटर कैबिनेट के आंतरिक मुख्य घटक: (1) मदरबोर्ड (Motherboard): मुख्य सर्किट बोर्ड जिस पर CPU, RAM, चिपसेट और विभिन्न पोर्ट लगे होते हैं। (2) SMPS (Switched Mode Power Supply): 220V AC घरेलू बिजली को कंप्यूटर के संवेदनशील पुर्जों के लिए उपयुक्त +3.3V, +5V और +12V DC में बदलता है। (3) सिस्टम बसें (System Buses): मदरबोर्ड पर सिग्नल ले जाने वाले समानांतर ट्रैक, जो डेटा बस (डेटा ले जाना), एड्रेस बस (मेमोरी का पता बताना) और कंट्रोल बस (रीड/राइट निर्देश) में बंटे होते हैं। (4) PCIe स्लॉट: अतिरिक्त ग्राफिक्स कार्ड, साउंड कार्ड आदि लगाने के लिए।",
                    gu = "કેબિનેટની અંદરના મુખ્ય ભાગો: (1) મધરબોર્ડ: મુખ્ય સર્કિટ બોર્ડ જેના પર CPU, RAM, ચિપસેટ અને પોર્ટ્સ હોય છે. (2) SMPS: 220V AC પાવરને કોમ્પ્યુટરના પાર્ટ્સ માટે જરૂરી +3.3V, +5V અને +12V DC માં ફેરવે છે. (3) સિસ્ટમ બસ: ડેટા બસ (ડેટા વહન), એડ્રેસ બસ (મેમરીનું સરનામું) અને કંટ્રોલ બસ (કંટ્રોલ સિગ્નલ). (4) PCIe સ્લોટ્સ: વધારાના ગ્રાફિક્સ કાર્ડ કે નેટવર્ક કાર્ડ જોડવા માટે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "The Motherboard connects every internal and external device directly or via cable.",
                        "SMPS supplies regulated DC voltages (+3.3V, +5V, +12V) and features a cooling fan.",
                        "Data Bus width (e.g., 64-bit) determines how many bits transfer simultaneously.",
                        "Address Bus width defines maximum addressable RAM capacity (2^n bytes)."
                    ),
                    hi = listOf(
                        "मदरबोर्ड कंप्यूटर के सभी आंतरिक और बाहरी उपकरणों को आपस में जोड़ता है।",
                        "SMPS विभिन्न पुर्जों को स्थिर DC वोल्टेज (+3.3V, +5V, +12V) प्रदान करता है।",
                        "डेटा बस की चौड़ाई (जैसे 64-बिट) दर्शाती है कि एक साथ कितने बिट्स ट्रांसफर हो सकते हैं।",
                        "एड्रेस बस की चौड़ाई यह तय करती है कि सिस्टम में अधिकतम कितनी रैम लगाई जा सकती है।"
                    ),
                    gu = listOf(
                        "મધરબોર્ડ તમામ સાધનોને એકબીજા સાથે વાયરો કે સ્લોટ્સ દ્વારા જોડે છે.",
                        "SMPS જરૂરી DC વોલ્ટેજ (+3.3V, +5V, +12V) આપે છે અને કૂલિંગ ફેન ધરાવે છે.",
                        "ડેટા બસની પહોળાઈ (દા.ત. 64-બીટ) એકસાથે કેટલો ડેટા ટ્રાન્સફર થશે તે નક્કી કરે છે.",
                        "એડ્રેસ બસ સિસ્ટમમાં વધુમાં વધુ કેટલી RAM વાપરી શકાશે તે નક્કી કરે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "If an SMPS unit fails, the entire computer appears completely dead even if the motherboard, CPU, and RAM are fully functional.",
                    hi = "यदि कंप्यूटर का SMPS खराब हो जाए, तो मदरबोर्ड और सीपीयू सही होने पर भी कंप्यूटर चालू नहीं होगा क्योंकि उसे बिजली नहीं मिलेगी।",
                    gu = "જો SMPS ખરાબ થઈ જાય તો કોમ્પ્યુટર ચાલુ જ નહીં થાય, ભલે મધરબોર્ડ અને પ્રોસેસર એકદમ સાજા હોય."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Motherboard", "मदरबोर्ड (Motherboard)", "મધરબોર્ડ (Motherboard)"),
                        definition = LocalizedText(
                            "The main printed circuit board connecting CPU, memory, and peripheral interfaces.",
                            "कंप्यूटर का मुख्य प्रिंटेड सर्किट बोर्ड जो सीपीयू, मेमोरी और सभी बाह्य उपकरणों को जोड़ता है।",
                            "મુખ્ય સર્કિટ બોર્ડ જે તમામ ઘટકોને એકબીજા સાથે કનેક્ટ કરે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("SMPS", "SMPS (स्विच्ड मोड पावर सप्लाई)", "SMPS (સ્વિચ્ડ મોડ પાવર સપ્લાય)"),
                        definition = LocalizedText(
                            "Switched Mode Power Supply: electronic power unit converting mains AC to regulated DC voltages.",
                            "स्विच्ड मोड पावर सप्लाई: घरेलू AC बिजली को कंप्यूटर के उपयुक्त DC वोल्टेज में बदलने वाली इकाई।",
                            "AC પાવરને DC પાવરમાં રૂપાંતરિત કરી સમગ્ર સિસ્ટમને વીજળી આપતું યુનિટ."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "The motherboard acts as the nervous system of the computer.",
                        "Stable SMPS power delivery protects sensitive semiconductors from electrical surges.",
                        "System buses enable high-speed data flow between processor and RAM."
                    ),
                    hi = listOf(
                        "मदरबोर्ड कंप्यूटर के तंत्रिका तंत्र (Nervous System) की तरह कार्य करता है।",
                        "एक अच्छी SMPS बिजली के उतार-चढ़ाव से संवेदनशील चिप्स की रक्षा करती है।",
                        "सिस्टम बसें प्रोसेसर और रैम के बीच तीव्र गति से डेटा का संचार करती हैं।"
                    ),
                    gu = listOf(
                        "મધરબોર્ડ કોમ્પ્યુટરની નર્વસ સિસ્ટમ સમાન છે.",
                        "ગુણવત્તાયુક્ત SMPS વોલ્ટેજના ફેરફાર સામે સિલિકોન ચિપ્સનું રક્ષણ કરે છે.",
                        "સિસ્ટમ બસ દ્વારા પ્રોસેસર અને રેમ વચ્ચે ડેટાની ઝડપી આપ-લે થાય છે."
                    )
                )
            ),

            // ==========================================
            // Topic 6: Input Devices
            // ==========================================
            LessonTopic(
                id = "c2_t6",
                chapterId = 2,
                topicNumber = 6,
                title = LocalizedText(
                    en = "6. Input Devices",
                    hi = "6. इनपुट डिवाइसेस (Input Devices)",
                    gu = "6. ઇનપુટ સાધનો (Input Devices)"
                ),
                introduction = LocalizedText(
                    en = "Input devices are the sensory organs of a computer system, translating human actions, keystrokes, gestures, and environmental readings into binary code.",
                    hi = "इनपुट डिवाइस कंप्यूटर सिस्टम के संवेदी अंग हैं, जो मानवीय गतिविधियों, कीबोर्ड कुंजियों, ध्वनियों और छवियों को बाइनरी कोड में अनुवादित करते हैं।",
                    gu = "ઇનપુટ સાધનો કોમ્પ્યુટરની ઇન્દ્રિયો સમાન છે, જે માનવ ભાષા, અવાજ અને લખાણને બાઇનરી કોડમાં રૂપાંતરિત કરે છે."
                ),
                explanation = LocalizedText(
                    en = "Common input devices include: (1) Keyboards: Standard 104-key QWERTY layout featuring alphanumeric keys, navigation keys, numeric keypad, and 12 Function Keys (F1-F12). (2) Pointing Devices: Optical Mouse, Trackball, Touchpad, and Graphics Digitizer Stylus. (3) Optical Recognition Devices: Optical Character Recognition (OCR) for digitizing printed text into editable files, Optical Mark Recognition (OMR) for scoring objective exams, and Barcode / QR Code Scanners for inventory. (4) Magnetic Devices: Magnetic Ink Character Recognition (MICR) used exclusively for processing bank cheques. (5) Audio/Video Input: Microphones (converting sound pressure into digital audio) and Webcams.",
                    hi = "प्रमुख इनपुट डिवाइस: (1) कीबोर्ड: मानक 104-कुंजी QWERTY लेआउट, जिसमें अल्फ़ान्यूमेरिक, नेविगेशन, न्यूमेरिक और 12 फंक्शन कुंजियाँ (F1-F12) होती हैं। (2) पॉइंटिंग डिवाइसेस: ऑप्टिकल माउस, ट्रैकबॉल, टचपैड और स्टाइलस। (3) ऑप्टिकल स्कैनिंग डिवाइसेस: OCR (मुद्रित पाठ को डिजिटल टेक्स्ट में बदलना), OMR (परीक्षा उत्तर पुस्तिकाओं का मूल्यांकन), बारकोड और QR कोड स्कैनर। (4) MICR: चुंबकीय स्याही से लिखे बैंक चेक के नंबर पढ़ने के लिए। (5) माइक्रोफोन और वेबकैम: ऑडियो और वीडियो इनपुट के लिए।",
                    gu = "મુખ્ય ઇનપુટ સાધનો: (1) કીબોર્ડ: 104 કી વાળું સ્ટાન્ડર્ડ QWERTY લેઆઉટ અને 12 ફંક્શન કીઝ (F1-F12). (2) પોઇન્ટિંગ ડિવાઇસ: માઉસ, ટ્રેકબોલ, ટચપેડ અને ગ્રાફિક્સ પેન. (3) સ્કેનર્સ: OCR (છાપેલા અક્ષરો ડિજિટાઇઝ કરવા), OMR (પરીક્ષાની MCQ ઓએમઆર શીટ ચકાસવા), બારકોડ અને QR સ્કેનર. (4) MICR: બેંકના ચેક પર ચુંબકીય શાહીથી છાપેલા અક્ષરો વાંચવા. (5) માઇક્રોફોન અને વેબકેમ."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Standard keyboards have 12 function keys (F1 to F12) dedicated to system shortcuts.",
                        "MICR reads iron-oxide magnetic ink numbers on bank cheques to prevent fraud.",
                        "OMR detects light reflectance off darkened pencil/pen bubbles on test sheets.",
                        "OCR converts scanned raster image text into editable, searchable ASCII/Unicode strings."
                    ),
                    hi = listOf(
                        "मानक कीबोर्ड पर F1 से F12 तक 12 फंक्शन कुंजियां होती हैं।",
                        "MICR चेक पर चुंबकीय स्याही से मुद्रित अंकों को पढ़कर जालसाजी रोकता है।",
                        "OMR परीक्षा ओएमआर शीट पर काले किए गए गोलों से परावर्तित प्रकाश को मापता है।",
                        "OCR स्कैन की गई छवि के अक्षरों को संपादन योग्य टेक्स्ट में बदलता है।"
                    ),
                    gu = listOf(
                        "સ્ટાન્ડર્ડ કીબોર્ડમાં F1 થી F12 સુધીની 12 ફંક્શન કીઝ આવેલી હોય છે.",
                        "MICR બેંકના ચેક પર છાપેલી ચુંબકીય શાહી વાંચીને સુરક્ષા પૂરી પાડે છે.",
                        "OMR પરીક્ષાની શીટ પર ઘૂંટેલા કુંડાળામાંથી પરાવર્તિત પ્રકાશ ચકાસે છે.",
                        "OCR સ્કેન કરેલા ફોટામાંથી અક્ષરો ઓળખી તેને એડિટેબલ ટેક્સ્ટમાં ફેરવે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Competitive state examinations grade millions of student OMR sheets in hours with zero human marking fatigue.",
                    hi = "प्रतियोगी परीक्षाओं में लाखों छात्रों की ओएमआर शीट को ओएमआर स्कैनर द्वारा कुछ ही घंटों में बिना किसी मानवीय त्रुटि के जांचा जाता है।",
                    gu = "સ્પર્ધાત્મક પરીક્ષાઓમાં લાખો ઉમેદવારોની OMR શીટ્સ થોડા જ કલાકોમાં કોઈપણ ભૂલ વિના મશીન દ્વારા તપાસાઈ જાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("MICR", "MICR (मैग्नेटिक इंक कैरेक्टर रिकॉग्निशन)", "MICR (મેગ્નેટિક ઇંક કેરેક્ટર રેકગ્નિશન)"),
                        definition = LocalizedText(
                            "Magnetic Ink Character Recognition: scanner technology for processing magnetic ink characters on bank cheques.",
                            "मैग्नेटिक इंक कैरेक्टर रिकॉग्निशन: बैंक चेकों पर छपे चुंबकीय कोड को सुरक्षित पढ़ने की तकनीक।",
                            "બેંક ચેક પરની ચુંબકીય શાહી વાંચવા માટેની વિશિષ્ટ સ્કેનિંગ પદ્ધતિ."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("OMR", "OMR (ऑप्टिकल मार्क रिकॉग्निशन)", "OMR (ઓપ્ટિકલ માર્ક રેકગ્નિશન)"),
                        definition = LocalizedText(
                            "Optical Mark Recognition: automated capture of human-marked bubbles on physical forms and answer sheets.",
                            "ऑप्टिकल मार्क रिकॉग्निशन: परीक्षा पत्रकों पर पेंसिल/पेन से भरे गए गोलों को पहचानने की तकनीक।",
                            "OMR શીટ પર ઘૂંટેલા માર્ક ઓળખી પરિણામ આપતી ઓપ્ટિકલ સિસ્ટમ."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Input devices bridge the communication gap between humans and computers.",
                        "Specialized inputs (MICR, OMR, Barcode) deliver high automation efficiency in specialized industries.",
                        "Keyboard and mouse remain the fundamental desktop control peripherals."
                    ),
                    hi = listOf(
                        "इनपुट डिवाइस मानव और कंप्यूटर के बीच संचार का माध्यम हैं।",
                        "विशेष इनपुट उपकरण (MICR, OMR) उद्योगों में कार्यों को तीव्र और सटीक बनाते हैं।",
                        "कीबोर्ड और माउस आज भी डेस्कटॉप के बुनियादी नियंत्रण उपकरण हैं।"
                    ),
                    gu = listOf(
                        "ઇનપુટ સાધનો માણસ અને મશીન વચ્ચે વાતચીતનું માધ્યમ છે.",
                        "MICR અને OMR જેવા વિશિષ્ટ સાધનો મોટા કાર્યોને ઝડપી અને ભૂલરહિત બનાવે છે.",
                        "કીબોર્ડ અને માઉસ મુખ્ય પ્રાથમિક ઇનપુટ સાધનો છે."
                    )
                )
            ),

            // ==========================================
            // Topic 7: Output Devices
            // ==========================================
            LessonTopic(
                id = "c2_t7",
                chapterId = 2,
                topicNumber = 7,
                title = LocalizedText(
                    en = "7. Output Devices",
                    hi = "7. आउटपुट डिवाइसेस (Output Devices)",
                    gu = "7. આઉટપુટ સાધનો (Output Devices)"
                ),
                introduction = LocalizedText(
                    en = "Output devices convey processed information back to users in human-comprehensible forms—visual displays (soft copy), paper prints (hard copy), and sound.",
                    hi = "आउटपुट डिवाइस संसाधित डेटा को मानव-पठनीय प्रारूप में प्रस्तुत करते हैं—स्क्रीन पर दृश्य (सॉफ्ट कॉपी), मुद्रित कागज (हार्ड कॉपी) और ध्वनि।",
                    gu = "આઉટપુટ સાધનો પ્રોસેસ થયેલી માહિતીને યુઝર સમજી શકે તેવા સ્વરૂપમાં રજૂ કરે છે—સ્ક્રીન પર (સોફ્ટ કોપી), કાગળ પર (હાર્ડ કોપી) અને અવાજ."
                ),
                explanation = LocalizedText(
                    en = "Output devices fall into two categories: Soft Copy and Hard Copy. (1) Monitors (Soft Copy): CRT (Cathode Ray Tube), LCD (Liquid Crystal Display), LED (Light Emitting Diode), and OLED. Display clarity depends on Resolution (number of horizontal and vertical pixels) and Refresh Rate (Hz). (2) Printers (Hard Copy): Classified into Impact and Non-Impact. Impact printers (like Dot Matrix) use mechanical pins striking an inked ribbon against paper; they are noisy, slow, but produce carbon copies. Non-Impact printers do not strike paper: Laser Printers use electrostatic toner and laser beams for high-speed crisp office printing, while Inkjet Printers spray micro-droplets of liquid ink for color graphics. (3) Plotters: Vector output devices using mechanical pens to draw blueprints on wide paper rolls. (4) Audio: Speakers and headphones.",
                    hi = "आउटपुट डिवाइस दो श्रेणियों में आते हैं: सॉफ्ट कॉपी और हार्ड कॉपी। (1) मॉनिटर (सॉफ्ट कॉपी): LCD, LED और OLED स्क्रीन। स्पष्टता पिक्सेल रिज़ॉल्यूशन पर निर्भर करती है। (2) प्रिंटर (हार्ड कॉपी): दो प्रकार—इम्पैक्ट और नॉन-इम्पैक्ट। इम्पैक्ट प्रिंटर (जैसे डॉट मैट्रिक्स) स्याही वाले रिबन पर पिन से प्रहार करते हैं; ये धीमे और शोर करने वाले होते हैं पर कार्बन कॉपी निकाल सकते हैं। नॉन-इम्पैक्ट प्रिंटर कागज पर सीधे प्रहार नहीं करते: लेजर प्रिंटर (टोनर पाउडर और लेजर बीम द्वारा तेज़ प्रिंटिंग) और इंकजेट प्रिंटर (तरल स्याही की बूंदों का छिड़काव)। (3) प्लॉटर: इंजीनियरिंग के बड़े नक्शे और ब्लूप्रिंट खींचने वाले विशेष पेन प्रिंटर। (4) स्पीकर और हेडफोन।",
                    gu = "આઉટપુટ સાધનો બે પ્રકારના હોય છે: સોફ્ટ કોપી અને હાર્ડ કોપી. (1) મોનિટર (સોફ્ટ કોપી): LCD, LED, OLED. ક્લેરિટી પિક્સેલ રિઝોલ્યુશન પર આધાર રાખે છે. (2) પ્રિન્ટર્સ (હાર્ડ કોપી): ઇમ્પેક્ટ અને નોન-ઇમ્પેક્ટ. ઇમ્પેક્ટ પ્રિન્ટર (ડોટ મેટ્રિક્સ) રિબન પર પિન મારીને અક્ષરો બનાવે છે (કાર્બન કોપી શક્ય). નોન-ઇમ્પેક્ટ પ્રિન્ટર: લેસર પ્રિન્ટર (ટોનર પાવડર અને લેસર કિરણ) અને ઇંકજેટ પ્રિન્ટર (શાહીના સ્પ્રેથી કલર પ્રિન્ટ). (3) પ્લોટર: આર્કિટેક્ચરલ નકશા અને બ્લૂપ્રિન્ટ છાપવા માટે. (4) સ્પીકર્સ."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Soft copy output is electronic and temporary; hard copy output is permanent paper print.",
                        "Dot Matrix is an Impact printer capable of creating duplicate carbon copies.",
                        "Laser printers use dry toner powder, a photoconductive drum, and laser light.",
                        "Plotters generate high-precision continuous line vector graphics for blueprints.",
                        "Pixels (picture elements) are the smallest individual color units on a display."
                    ),
                    hi = listOf(
                        "सॉफ्ट कॉपी इलेक्ट्रॉनिक व अस्थायी होती है; हार्ड कॉपी कागज पर स्थायी होती है।",
                        "डॉट मैट्रिक्स एक इम्पैक्ट प्रिंटर है जो कार्बन कॉपियां निकालने में सक्षम है।",
                        "लेजर प्रिंटर सूखे टोनर पाउडर, ड्रम और लेजर बीम का उपयोग करके प्रिंट करता है।",
                        "प्लॉटर का उपयोग बड़े इंजीनियरिंग ब्लूप्रिंट और आर्किटेक्चरल मानचित्र प्रिंट करने के लिए होता है।",
                        "पिक्सेल (Pixel) स्क्रीन पर रंग प्रदर्शित करने वाला सबसे छोटा व्यक्तिगत बिंदु है।"
                    ),
                    gu = listOf(
                        "સોફ્ટ કોપી ડિજિટલ હોય છે; હાર્ડ કોપી કાગળ પર છાપેલી કાયમી હોય છે.",
                        "ડોટ મેટ્રિક્સ પ્રિન્ટર કાર્બન કોપી કાઢવા સક્ષમ ઇમ્પેક્ટ પ્રિન્ટર છે.",
                        "લેસર પ્રિન્ટર ટોનર પાવડર અને લેસર બીમની મદદથી ઝડપી પ્રિન્ટ આપે છે.",
                        "પ્લોટર મોટા એન્જિનિયરિંગ નકશા ચોકસાઈથી દોરવા માટે વપરાય છે.",
                        "પિક્સેલ સ્ક્રીન પર ચિત્ર બનાવતો સૌથી નાનો રંગીન બિંદુ છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Railway reservation counters use Dot Matrix impact printers to print multi-layered tickets with carbon copies simultaneously.",
                    hi = "रेलवे टिकट काउंटरों पर डॉट मैट्रिक्स प्रिंटर का उपयोग होता है ताकि एक साथ कार्बन कॉपी वाली रसीदें छप सकें।",
                    gu = "રેલવે ટિકિટ બારીઓ પર ડોટ મેટ્રિક્સ પ્રિન્ટર વપરાય છે જેથી કાર્બન કોપી સાથે ટિકિટ ઝડપથી છાપી શકાય."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Impact vs Non-Impact", "इम्पैक्ट बनाम नॉन-इम्पैक्ट", "ઇમ્પેક્ટ વિરુદ્ધ નોન-ઇમ્પેક્ટ"),
                        definition = LocalizedText(
                            "Impact printers strike ink ribbons mechanically; Non-impact printers print via toner, spray, or thermal heat without striking.",
                            "इम्पैक्ट प्रिंटर रिबन पर यांत्रिक प्रहार करते हैं; नॉन-इम्पैक्ट बिना प्रहार किए टोनर या स्याही से प्रिंट करते हैं।",
                            "ઇમ્પેક્ટ પ્રિન્ટર રિબન પર અથડાઈને છાપે છે; નોન-ઇમ્પેક્ટ પ્રિન્ટર શાહી સ્પ્રે કે લેસરથી છાપે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Plotter", "प्लॉटर (Plotter)", "પ્લોટર (Plotter)"),
                        definition = LocalizedText(
                            "A specialized large-format printing device that uses automated mechanical pens to draw vector graphics.",
                            "एक विशेष बड़ा प्रिंटर जो स्वचालित पेन की सहायता से बड़े इंजीनियरिंग मानचित्र और ब्लूप्रिंट खींचता है।",
                            "મોટા કદના એન્જિનિયરિંગ નકશા ચોક્કસ લાઇન દ્વારા દોરવા માટેનું ખાસ આઉટપુટ સાધન."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Monitors deliver dynamic soft-copy feedback while printers generate physical documentation.",
                        "Dot matrix printers excel in multi-copy utility; laser printers dominate high-volume office publishing.",
                        "Display quality is dictated by pixel density and panel technology."
                    ),
                    hi = listOf(
                        "मॉनिटर स्क्रीन पर सॉफ्ट कॉपी और प्रिंटर कागज पर हार्ड कॉपी प्रदान करते हैं।",
                        "डॉट मैट्रिक्स कार्बन कॉपी के लिए और लेजर प्रिंटर उच्च गुणवत्ता वाली छपाई के लिए श्रेष्ठ हैं।",
                        "स्क्रीन की गुणवत्ता पिक्सेल रिज़ॉल्यूशन पर निर्भर करती है।"
                    ),
                    gu = listOf(
                        "મોનિટર સોફ્ટ કોપી અને પ્રિન્ટર્સ કાગળ પર હાર્ડ કોપી આપે છે.",
                        "ડુપ્લિકેટ કાર્બન કોપી માટે ડોટ મેટ્રિક્સ અને ઓફિસ કામ માટે લેસર પ્રિન્ટર શ્રેષ્ઠ છે.",
                        "રિઝોલ્યુશન જેટલું ઊંચું, સ્ક્રીન પર ચિત્ર એટલું જ સ્પષ્ટ દેખાય."
                    )
                )
            ),

            // ==========================================
            // Topic 8: Central Processing Unit (CPU)
            // ==========================================
            LessonTopic(
                id = "c2_t8",
                chapterId = 2,
                topicNumber = 8,
                title = LocalizedText(
                    en = "8. Central Processing Unit (CPU)",
                    hi = "8. सेंट्रल प्रोसेसिंग यूनिट - सीपीयू (Central Processing Unit)",
                    gu = "8. સેન્ટ્રલ પ્રોસેસિંગ યુનિટ - CPU (Central Processing Unit)"
                ),
                introduction = LocalizedText(
                    en = "The CPU is universally recognized as the 'Brain of the Computer'. It fetches software instructions, decodes what they mean, executes the calculations, and stores the results.",
                    hi = "सीपीयू (CPU) को कंप्यूटर का 'मस्तिष्क' कहा जाता है। यह मेमोरी से निर्देशों को लाता है, उनका अर्थ समझता है, गणनाएं करता है और परिणामों को सहेजता है।",
                    gu = "CPU ને કોમ્પ્યુટરનું 'મગજ' ગણવામાં આવે છે. તે મેમરીમાંથી સૂચનાઓ લાવે છે, સમજે છે, ગણતરી કરે છે અને પરિણામ સંગ્રહે છે."
                ),
                explanation = LocalizedText(
                    en = "The CPU comprises three primary functional units: (1) Arithmetic Logic Unit (ALU): Executes fundamental arithmetic operations (addition, subtraction, multiplication, division) and evaluates logical boolean decisions (<, >, ==, AND, OR, NOT). (2) Control Unit (CU): Acts as the conductor and supervisor of the computer, orchestrating data traffic between CPU, memory, and peripherals by generating timing signals. (3) Registers: Ultra-fast internal memory cells running at CPU clock speed that temporarily hold active operands (such as the Accumulator, Program Counter, Instruction Register, and Memory Address Register). The CPU runs the continuous 'Machine Cycle': Fetch instruction from RAM -> Decode instruction in CU -> Execute in ALU -> Store result back to register or RAM.",
                    hi = "CPU तीन मुख्य इकाइयों से मिलकर बनता है: (1) अर्थमैटिक लॉजिक यूनिट (ALU): सभी अंकगणितीय जोड़-घटाव और तार्किक निर्णय (तुलनाएं) करता है। (2) कंट्रोल यूनिट (CU): कंप्यूटर का प्रबंधक होता है, जो सही समय पर सिग्नल भेजकर डेटा प्रवाह को नियंत्रित करता है। (3) रजिस्टर्स (Registers): सीपीयू के अंदर स्थित सबसे तेज़ अस्थायी मेमोरी सेल जो वर्तमान में चल रहे डेटा को रखते हैं (जैसे एक्यूम्युलेटर, प्रोग्राम काउंटर)। CPU निरंतर मशीन चक्र पर काम करता है: फ़ेच (Fetch) -> डिकोड (Decode) -> एक्ज़ीक्यूट (Execute) -> स्टोर (Store)।",
                    gu = "CPU ના ત્રણ મુખ્ય ભાગો છે: (1) ALU (Arithmetic Logic Unit): સરવાળા, બાદબાકી અને તાર્કિક સરખામણીઓ સંપન્ન કરે છે. (2) CU (Control Unit): કોમ્પ્યુટરનો કમાન્ડર, જે તમામ પાર્ટ્સ વચ્ચે સિગ્નલ્સ દ્વારા યોગ્ય સંકલન જાળવે છે. (3) રજીસ્ટર્સ (Registers): CPU ની અંદર જ સ્થિત અતિ ઝડપી કામચલાઉ મેમરી એકમો. CPU સતત મશીન સાયકલ ચલાવે છે: ફેચ (Fetch) -> ડીકોડ (Decode) -> એક્ઝિક્યુટ (Execute) -> સ્ટોર (Store)."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "ALU handles all arithmetic operations (+, -, *, /) and logical comparisons.",
                        "Control Unit (CU) coordinates and controls the timing of all internal operations.",
                        "Registers are the fastest storage in the entire computer hierarchy.",
                        "Machine Cycle sequence: Fetch -> Decode -> Execute -> Store.",
                        "Clock Speed is measured in Gigahertz (GHz), indicating cycles per second."
                    ),
                    hi = listOf(
                        "ALU सभी अंकगणितीय और तार्किक गणनाएं करता है।",
                        "कंट्रोल यूनिट (CU) सभी आंतरिक प्रक्रियाओं के समय और प्रवाह को नियंत्रित करती है।",
                        "रजिस्टर्स कंप्यूटर में सबसे तेज़ गति वाले मेमोरी स्टोरेज होते हैं।",
                        "मशीन साइकिल का क्रम: Fetch -> Decode -> Execute -> Store।",
                        "क्लॉक स्पीड गीगाहर्ट्ज़ (GHz) में मापी जाती है जो प्रति सेकंड चक्र दर्शाती है।"
                    ),
                    gu = listOf(
                        "ALU તમામ ગણતરી અને તાર્કિક સરખામણી કરે છે.",
                        "કંટ્રોલ યુનિટ (CU) ડેટા અને કમાન્ડ્સનું નિયમન કરે છે.",
                        "રજીસ્ટર્સ સમગ્ર કોમ્પ્યુટરમાં સૌથી ઝડપી મેમરી છે.",
                        "મશીન સાયકલનો સાચો ક્રમ: Fetch -> Decode -> Execute -> Store.",
                        "ક્લોક સ્પીડ ગીગાહર્ટ્ઝ (GHz) માં મપાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "When calculating 50 + 25 in Excel, the CU fetches both values into registers, instructs the ALU to add them, and stores 75 into memory.",
                    hi = "जब आप 50 + 25 जोड़ते हैं, तो CU दोनों संख्याओं को रजिस्टरों में लाती है, ALU से जोड़ करवाती है और 75 को मेमोरी में सहेजती है।",
                    gu = "જ્યારે તમે 50 + 25 કરો છો, ત્યારે CU સંખ્યાઓ રજીસ્ટરમાં લાવે છે, ALU તેનો સરવાળો કરે છે અને 75 જવાબ મેમરીમાં સ્ટોર થાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("ALU", "ALU (अर्थमैटिक लॉजिक यूनिट)", "ALU (એરિથમેટિક લોજિક યુનિટ)"),
                        definition = LocalizedText(
                            "Arithmetic Logic Unit: the core subsystem performing mathematical computations and boolean logical decisions.",
                            "अर्थमैटिक लॉजिक यूनिट: गणितीय गणनाएं और तार्किक निर्णय लेने वाला मुख्य भाग।",
                            "ગણતરી અને તાર્કિક સરખામણી કરતો CPU નો મુખ્ય ભાગ."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Machine Cycle", "मशीन चक्र (Machine Cycle)", "મશીન સાયકલ (Machine Cycle)"),
                        definition = LocalizedText(
                            "The four-stage instruction pipeline: Fetch, Decode, Execute, and Store.",
                            "निर्देश निष्पादन के चार चरण: फ़ेच, डिकोड, एक्ज़ीक्यूट और स्टोर।",
                            "સૂચના અમલીકરણના 4 તબક્કા: Fetch, Decode, Execute અને Store."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "The CPU is the computational powerhouse of the entire PC architecture.",
                        "ALU calculates, CU supervises, and Registers store immediate working operands.",
                        "Billions of Machine Cycles execute every second inside modern multi-core processors."
                    ),
                    hi = listOf(
                        "सीपीयू संपूर्ण कंप्यूटर प्रणाली का केंद्र और मुख्य गणना केंद्र है।",
                        "ALU गणना करता है, CU नियंत्रण करता है और रजिस्टर्स डेटा संभालते हैं।",
                        "आधुनिक प्रोसेसर में प्रति सेकंड अरबों मशीन चक्र पूरे होते हैं।"
                    ),
                    gu = listOf(
                        "CPU સમગ્ર સિસ્ટમનું હૃદય અને મગજ છે.",
                        "ALU ગણતરી કરે, CU સંચાલન કરે અને રજીસ્ટર્સ ડેટા સાચવે.",
                        "આજના મલ્ટી-કોર પ્રોસેસરમાં પ્રતિ સેકન્ડે અબજો સાયકલ ચાલે છે."
                    )
                )
            ),

            // ==========================================
            // Topic 9: Computer Memory – Primary and Secondary
            // ==========================================
            LessonTopic(
                id = "c2_t9",
                chapterId = 2,
                topicNumber = 9,
                title = LocalizedText(
                    en = "9. Computer Memory – Primary and Secondary",
                    hi = "9. कंप्यूटर मेमोरी – प्राथमिक और द्वितीयक (Primary & Secondary Memory)",
                    gu = "9. કોમ્પ્યુટર મેમરી – પ્રાથમિક અને દ્વિતીયક (Primary & Secondary Memory)"
                ),
                introduction = LocalizedText(
                    en = "Computers require memory to store running operating system instructions, open user applications, and permanent long-term files across different hierarchical tiers.",
                    hi = "कंप्यूटर को ऑपरेटिंग सिस्टम के निर्देशों, वर्तमान में खुले प्रोग्रामों और दीर्घकालिक फ़ाइलों को विभिन्न स्तरों पर संग्रहीत करने के लिए मेमोरी की आवश्यकता होती है।",
                    gu = "કોમ્પ્યુટરને હાલમાં ચાલતા સોફ્ટવેર, પ્રોગ્રામ્સ અને કાયમી ફાઇલો સંગ્રહવા માટે વિવિધ સ્તરની મેમરીની જરૂર પડે છે."
                ),
                explanation = LocalizedText(
                    en = "Computer memory is architected in tiers: (1) Primary Memory (Main Memory): Directly accessible by the CPU via the memory bus. It consists of RAM and ROM. RAM (Random Access Memory) is fast, read/write, but Volatile (all contents vanish when power turns off). DRAM (Dynamic RAM) requires periodic electrical refreshing and is used for main system memory, while SRAM (Static RAM) does not require refreshing and is used for ultra-fast CPU Cache. ROM (Read-Only Memory) is Non-Volatile (retains data without power) and stores critical startup firmware (BIOS/UEFI and POST). (2) Cache Memory: An extremely fast SRAM buffer situated between CPU cores and system RAM (levels L1, L2, L3) that caches frequently used loops and instructions to eliminate memory bus bottlenecks.",
                    hi = "कंप्यूटर मेमोरी पदानुक्रम: (1) प्राथमिक मेमोरी (Primary Memory): सीपीयू द्वारा सीधे एक्सेस की जाने वाली मेमोरी, जिसमें RAM और ROM शामिल हैं। RAM (रैंडम एक्सेस मेमोरी) वोलेटाइल (अस्थिर) होती है—बिजली जाते ही सारा डेटा मिट जाता है। DRAM मुख्य मेमोरी के रूप में और SRAM कैश मेमोरी के रूप में प्रयुक्त होती है। ROM (रीड-ओनली मेमोरी) नॉन-वोलेटाइल होती है और इसमें कंप्यूटर बूट करने वाला BIOS प्रोग्राम स्थायी रहता है। (2) कैश मेमोरी (Cache Memory): सीपीयू और मुख्य रैम के बीच स्थित अति-तीव्र बफर (L1, L2, L3) जो बार-बार इस्तेमाल होने वाले डेटा को तुरंत उपलब्ध कराता है।",
                    gu = "મેમરીનું વર્ગીકરણ: (1) પ્રાથમિક મેમરી (Primary Memory): CPU સાથે સીધી જોડાયેલી. જેમાં RAM અને ROM આવે. RAM (Random Access Memory) અસ્થિર (વોલેટાઇલ) છે—પાવર બંધ થતાં જ ડેટા જતો રહે. DRAM મુખ્ય મેમરી માટે અને SRAM કેશ માટે વપરાય. ROM (Read-Only Memory) કાયમી (નોન-વોલેટાઇલ) છે જેમાં BIOS પ્રોગ્રામ સુરક્ષિત રહે છે. (2) કેશ મેમરી (Cache Memory): CPU અને RAM વચ્ચેનો સૌથી ઝડપી બ્રિજ (L1, L2, L3) જે ઝડપમાં વધારો કરે છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "RAM is Volatile (temporary); all unsaved data is lost when power is cut.",
                        "ROM is Non-Volatile (permanent); stores manufacturer boot instructions (BIOS/UEFI).",
                        "Cache memory sits closest to CPU cores and is made of high-speed SRAM.",
                        "DRAM requires continual electrical refreshing; SRAM holds data as long as power is applied."
                    ),
                    hi = listOf(
                        "RAM वोलेटाइल (अस्थिर) है; बिजली कटते ही सारा डेटा मिट जाता है।",
                        "ROM नॉन-वोलेटाइल (स्थायी) है; यह स्टार्टअप BIOS निर्देशों को सहेजती है।",
                        "कैश मेमोरी CPU के सबसे करीब होती है और SRAM से बनी होती है।",
                        "DRAM को लगातार रिफ्रेश करने की आवश्यकता होती है, जबकि SRAM को नहीं।"
                    ),
                    gu = listOf(
                        "RAM વોલેટાઇલ છે; પાવર જતાં જ ડેટા ભૂંસાઈ જાય છે.",
                        "ROM નોન-વોલેટાઇલ છે; તે BIOS બૂટ પ્રોગ્રામ કાયમ માટે સાચવી રાખે છે.",
                        "કેશ મેમરી CPU ની સૌથી નજીક હોય છે અને હાઇ-સ્પીડ SRAM ની બનેલી હોય છે.",
                        "DRAM ને સતત રિફ્રેશ કરવી પડે છે, જ્યારે SRAM ને રિફ્રેશની જરૂર નથી."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "If power suddenly trips while typing an unsaved letter in Word, the text is lost because it resided in volatile RAM.",
                    hi = "यदि वर्ड में पत्र टाइप करते समय अचानक बिजली चली जाए, तो बिना सहेजा गया टेक्स्ट मिट जाता है क्योंकि वह अस्थायी रैम (RAM) में था।",
                    gu = "જો વર્ડમાં ટાઈપ કરતાં અચાનક પાવર કટ થઈ જાય, તો સેવ ન કરેલો ડેટા જતો રહે છે કારણ કે તે કામચલાઉ RAM માં હતો."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("RAM", "RAM (रैंडम एक्सेस मेमोरी)", "RAM (રેન્ડમ એક્સેસ મેમરી)"),
                        definition = LocalizedText(
                            "Random Access Memory: high-speed, volatile read-and-write primary working memory.",
                            "रैंडम एक्सेस मेमोरी: तीव्र गति वाली अस्थायी रीड-राइट प्राथमिक मेमोरी।",
                            "હાઇ-સ્પીડ કામચલાઉ પ્રાથમિક મેમરી જે પાવર બંધ થતાં ભૂંસાઈ જાય છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("ROM", "ROM (रीड ओनली मेमोरी)", "ROM (રીડ ઓન્લી મેમરી)"),
                        definition = LocalizedText(
                            "Read-Only Memory: permanent, non-volatile chip containing bootstrap and firmware instructions.",
                            "रीड ओनली मेमोरी: स्थायी गैर-वाष्पशील चिप जिसमें स्टार्टअप फर्मवेयर संचित होता है।",
                            "કાયમી નોન-વોલેટાઇલ મેમરી જેમાં બૂટિંગ માટેના પ્રોગ્રામ્સ હોય છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Primary memory provides the immediate scratchpad for the CPU.",
                        "RAM size directly affects multi-tasking capability and system responsiveness.",
                        "Cache memory masks the speed disparity between CPU clock cycles and main RAM."
                    ),
                    hi = listOf(
                        "प्राथमिक मेमोरी सीपीयू को कार्य करने के लिए त्वरित कार्यक्षेत्र देती है।",
                        "रैम की क्षमता सीधे तौर पर मल्टीटास्किंग और सिस्टम की गति को प्रभावित करती है।",
                        "कैश मेमोरी सीपीयू और मुख्य रैम के बीच की गति की खाई को पाटती है।"
                    ),
                    gu = listOf(
                        "પ્રાથમિક મેમરી CPU માટે ત્વરિત વર્કિંગ સ્પેસ પૂરી પાડે છે.",
                        "RAM નું કદ મલ્ટી-ટાસ્કિંગ અને સ્પીડ પર સીધી અસર કરે છે.",
                        "કેશ મેમરી પ્રોસેસર અને રેમ વચ્ચે ઝડપનો તાલમેલ સાધે છે."
                    )
                )
            ),

            // ==========================================
            // Topic 10: Storage Devices and Storage Units
            // ==========================================
            LessonTopic(
                id = "c2_t10",
                chapterId = 2,
                topicNumber = 10,
                title = LocalizedText(
                    en = "10. Storage Devices and Storage Units",
                    hi = "10. स्टोरेज डिवाइसेस और स्टोरेज इकाइयाँ (Storage Units)",
                    gu = "10. સ્ટોરેજ સાધનો અને સ્ટોરેજ એકમો (Storage Units)"
                ),
                introduction = LocalizedText(
                    en = "Secondary storage provides non-volatile, high-capacity, permanent archival for files, operating systems, and programs. Measuring storage units accurately is essential for IT capacity planning.",
                    hi = "द्वितीयक भंडारण (Secondary Storage) फ़ाइलों, ऑपरेटिंग सिस्टम और प्रोग्रामों को स्थायी और विशाल क्षमता में सुरक्षित रखता है। आईटी पेशेवरों के लिए स्टोरेज इकाइयों का ज्ञान अनिवार्य है।",
                    gu = "સેકન્ડરી સ્ટોરેજ ફાઇલો, સોફ્ટવેર અને ઓપરેટિંગ સિસ્ટમને કાયમી ધોરણે સાચવી રાખે છે. સ્ટોરેજના એકમો સમજવા ખૂબ જરૂરી છે."
                ),
                explanation = LocalizedText(
                    en = "Storage Devices: (1) Magnetic Storage: Hard Disk Drive (HDD) uses spinning magnetic aluminum platters and actuator read/write heads; high capacity at low cost. (2) Solid State Storage: Solid State Drive (SSD), USB Flash Drives, and SD cards use NAND flash semiconductor memory with zero moving parts, delivering 5x to 10x faster boot and read/write speeds, silent operation, and high shock resistance. (3) Optical Storage: CD (700 MB), DVD (4.7 GB single layer), and Blu-ray (25 GB to 50 GB) using laser light reflection. Storage Hierarchy Units: 1 Bit (binary digit 0 or 1) -> 1 Nibble (4 Bits) -> 1 Byte (8 Bits) -> 1 Kilobyte (1 KB = 1024 Bytes) -> 1 Megabyte (1 MB = 1024 KB) -> 1 Gigabyte (1 GB = 1024 MB) -> 1 Terabyte (1 TB = 1024 GB) -> 1 Petabyte (1 PB = 1024 TB).",
                    hi = "स्टोरेज उपकरण: (1) मैग्नेटिक स्टोरेज: हार्ड डिस्क ड्राइव (HDD) घूमने वाले चुंबकीय प्लैटर्स का उपयोग करती है। (2) सॉलिड स्टेट स्टोरेज (SSD और पेन ड्राइव): फ्लैश मेमोरी चिप्स का उपयोग करती है जिसमें कोई हिलने वाला पुर्जा नहीं होता; यह HDD से कई गुना तेज़, शांत और टिकाऊ होती है। (3) ऑप्टिकल स्टोरेज: सीडी (700 MB), डीवीडी (4.7 GB) और ब्लू-रे (25 GB) जो लेजर तकनीक पर चलती हैं। स्टोरेज इकाइयाँ: 1 बिट (0 या 1) -> 1 निबल (4 बिट्स) -> 1 बाइट (8 बिट्स) -> 1 KB (1024 बाइट्स) -> 1 MB (1024 KB) -> 1 GB (1024 MB) -> 1 TB (1024 GB) -> 1 PB (1024 TB)।",
                    gu = "સ્ટોરેજ સાધનો: (1) ચુંબકીય: હાર્ડ ડિસ્ક (HDD) ફરતી ચુંબકીય પ્લેટો વાપરે છે. (2) સોલિડ સ્ટેટ (SSD અને પેન ડ્રાઇવ): ફ્લેશ ચિપ્સ આધારિત, કોઈ ફરતો ભાગ નથી, અતિ ઝડપી અને ટકાઉ. (3) ઓપ્ટિકલ: CD (700 MB), DVD (4.7 GB) અને બ્લુ-રે (25 GB). સ્ટોરેજ એકમો: 1 Bit -> 1 Nibble (4 Bits) -> 1 Byte (8 Bits) -> 1 KB (1024 Bytes) -> 1 MB (1024 KB) -> 1 GB (1024 MB) -> 1 TB (1024 GB) -> 1 PB (1024 TB)."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "1 Nibble = 4 bits; 1 Byte = 8 bits.",
                        "Binary storage progression: 1 KB = 1024 Bytes (2^10 Bytes).",
                        "SSDs feature near-instantaneous seek times compared to mechanical HDDs.",
                        "A standard single-layer DVD holds 4.7 GB; a standard CD holds 700 MB.",
                        "Secondary storage is entirely non-volatile and persists indefinitely without power."
                    ),
                    hi = listOf(
                        "1 निबल = 4 बिट्स; 1 बाइट = 8 बिट्स।",
                        "बाइनरी में 1 KB = 1024 बाइट्स (2^10) होता है।",
                        "SSD में कोई मैकेनिकल हेड न होने के कारण डेटा तुरंत लोड होता है।",
                        "सिंगल लेयर डीवीडी की क्षमता 4.7 GB और सीडी की 700 MB होती है।",
                        "द्वितीयक स्टोरेज पूरी तरह से नॉन-वोलेटाइल (स्थायी) होता है।"
                    ),
                    gu = listOf(
                        "1 Nibble = 4 bits; 1 Byte = 8 bits.",
                        "1 KB = 1024 Bytes (2^10 Bytes).",
                        "SSD માં ફરતો ભાગ ન હોવાથી કમ્પ્યુટર સેકન્ડોમાં બૂટ થાય છે.",
                        "સ્ટાન્ડર્ડ ડીવીડીની ક્ષમતા 4.7 GB અને સીડીની 700 MB હોય છે.",
                        "સેકન્ડરી સ્ટોરેજ કાયમી હોય છે અને પાવર વગર પણ ડેટા સચવાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Upgrading an old desktop from a mechanical HDD to an NVMe SSD reduces Windows boot time from 90 seconds to under 12 seconds.",
                    hi = "पुराने कंप्यूटर में हार्ड डिस्क की जगह SSD लगाने से विंडोज बूट होने का समय 90 सेकंड से घटकर 12 सेकंड से भी कम हो जाता है।",
                    gu = "જૂના કોમ્પ્યુટરમાં હાર્ડ ડિસ્કની જગ્યાએ SSD લગાવવાથી વિન્ડોઝ 90 સેકન્ડને બદલે માત્ર 10-12 સેકન્ડમાં ચાલુ થઈ જાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("SSD", "SSD (सॉलिड स्टेट ड्राइव)", "SSD (સોલિડ સ્ટેટ ડ્રાઇવ)"),
                        definition = LocalizedText(
                            "Solid State Drive: high-speed persistent storage utilizing NAND flash semiconductor memory.",
                            "सॉलिड स्टेट ड्राइव: बिना किसी घूमने वाले पुर्जे वाली अत्यधिक तेज़ फ्लैश मेमोरी स्टोरेज।",
                            "ફ્લેશ મેમરી આધારિત અતિ ઝડપી અને ટકાઉ સ્ટોરેજ ડિવાઇસ."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Byte", "बाइट (Byte)", "બાઇટ (Byte)"),
                        definition = LocalizedText(
                            "A group of exactly 8 contiguous bits, representing a single alphanumeric character.",
                            "ठीक 8 बिट्स का समूह, जो एक अल्फ़ान्यूमेरिक अक्षर को दर्शाता है।",
                            "બરાબર 8 બિટ્સનો સમૂહ જે એક અક્ષર દર્શાવવા માટે વપરાય છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Storage units scale in binary powers of 1024 (KB, MB, GB, TB, PB).",
                        "SSDs are rapidly replacing HDDs as primary system boot drives.",
                        "Secondary storage preserves massive digital assets safely over years."
                    ),
                    hi = listOf(
                        "स्टोरेज इकाइयां 1024 के बाइनरी गुणांक (KB, MB, GB, TB, PB) में बढ़ती हैं।",
                        "SSD तीव्र गति के कारण पारंपरिक हार्ड डिस्क का स्थान ले रही हैं।",
                        "द्वितीयक स्टोरेज विशाल डिजिटल डेटा को वर्षों तक सुरक्षित रखता है।"
                    ),
                    gu = listOf(
                        "સ્ટોરેજ એકમો 1024 ના ગુણાંકમાં વધે છે (KB, MB, GB, TB).",
                        "ઝડપી પર્ફોર્મન્સ માટે આજે SSD નો ઉપયોગ વ્યાપક બન્યો છે.",
                        "સેકન્ડરી સ્ટોરેજ વર્ષો સુધી ડેટાને કાયમી સાચવી રાખે છે."
                    )
                )
            ),

            // ==========================================
            // Topic 11: Computer Hardware and Software
            // ==========================================
            LessonTopic(
                id = "c2_t11",
                chapterId = 2,
                topicNumber = 11,
                title = LocalizedText(
                    en = "11. Computer Hardware and Software",
                    hi = "11. कंप्यूटर हार्डवेयर और सॉफ्टवेयर (Hardware & Software)",
                    gu = "11. કોમ્પ્યુટર હાર્ડવેર અને સોફ્ટવેર (Hardware & Software)"
                ),
                introduction = LocalizedText(
                    en = "Hardware and software are complementary halves of computing. Hardware without software is inert metal; software without hardware is abstract code with no medium to execute.",
                    hi = "हार्डवेयर और सॉफ्टवेयर एक ही सिक्के के दो पहलू हैं। सॉफ्टवेयर के बिना हार्डवेयर निष्प्राण धातु है; और हार्डवेयर के बिना सॉफ्टवेयर केवल अमूर्त कोड है।",
                    gu = "હાર્ડવેર અને સોફ્ટવેર એકબીજાના પૂરક છે. સોફ્ટવેર વિના હાર્ડવેર નિર્જીવ મશીન છે અને હાર્ડવેર વિના સોફ્ટવેર ચાલી શકતું નથી."
                ),
                explanation = LocalizedText(
                    en = "Hardware comprises the physical, tangible parts of a computer system that can be touched, inspected, and repaired—such as microchips, circuit boards, monitors, cables, power units, and disk drives. Software is the intangible collection of computer programs, procedures, and documentation that directs the hardware what tasks to perform and how to process data. Firmware sits at the junction: low-level permanent software programmed directly into hardware ROM/EEPROM chips (e.g., BIOS, network card microcode). Neither can function independently; hardware requires software drivers and operating systems to become productive, while software requires physical CPU silicon and memory to execute binary instructions.",
                    hi = "हार्डवेयर कंप्यूटर के वे सभी भौतिक और दृश्य पुर्जे हैं जिन्हें हम देख और छू सकते हैं—जैसे मदरबोर्ड, चिप्स, कीबोर्ड, मॉनिटर, हार्ड डिस्क और केबल। सॉफ्टवेयर प्रोग्रामों, निर्देशों और डेटा का वह अमूर्त संग्रह है जो हार्डवेयर को बताता है कि क्या और कैसे करना है। फर्मवेयर (Firmware) दोनों का संगम है: वह सॉफ्टवेयर जो हार्डवेयर चिप (जैसे ROM) में स्थायी रूप से लिखा होता है (जैसे BIOS)। दोनों एक-दूसरे पर पूरी तरह निर्भर हैं; सॉफ्टवेयर के बिना हार्डवेयर बेकार है और हार्डवेयर के बिना सॉफ्टवेयर चल नहीं सकता।",
                    gu = "હાર્ડવેર એટલે કોમ્પ્યુટરના તમામ ભૌતિક ભાગો જેને જોઈ અને સ્પર્શી શકાય—જેમ કે મધરબોર્ડ, પ્રોસેસર, કેબલ, કીબોર્ડ, સ્ક્રીન. સોફ્ટવેર એ પ્રોગ્રામ્સ અને સૂચનાઓનો સમૂહ છે જે હાર્ડવેરને ચલાવે છે. ફર્મવેર (Firmware) એ ખાસ સોફ્ટવેર છે જે હાર્ડવેરની ROM ચિપમાં કાયમ માટે લખાયેલું હોય છે (જેમ કે BIOS). બંને એકબીજા વગર અધૂરા છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Hardware: Physical and tangible electronic and mechanical parts.",
                        "Software: Intangible programs, scripts, and instructions governing hardware.",
                        "Firmware: Permanent low-level software embedded inside ROM/flash hardware chips.",
                        "Device Drivers act as software translators enabling the OS to control specific hardware."
                    ),
                    hi = listOf(
                        "हार्डवेयर: भौतिक और स्पर्श करने योग्य इलेक्ट्रॉनिक व यांत्रिक पुर्जे।",
                        "सॉफ्टवेयर: अमूर्त प्रोग्राम और कोड जो हार्डवेयर को निर्देशित करते हैं।",
                        "फर्मवेयर: हार्डवेयर चिप (ROM) के अंदर स्थायी रूप से संचित सॉफ्टवेयर।",
                        "डिवाइस ड्राइवर विशेष सॉफ्टवेयर होते हैं जो OS को हार्डवेयर से बात करने में मदद करते हैं।"
                    ),
                    gu = listOf(
                        "હાર્ડવેર: ભૌતિક રીતે સ્પર્શી શકાય તેવા મશીનના તમામ ભાગો.",
                        "સોફ્ટવેર: હાર્ડવેરને કામ સોંપતા પ્રોગ્રામ્સ અને સૂચનાઓ.",
                        "ફર્મવેર: ROM ચિપમાં કાયમ માટે સંગ્રહાયેલું મૂળભૂત સોફ્ટવેર.",
                        "ડિવાઇસ ડ્રાઇવર્સ હાર્ડવેર અને ઓપરેટિંગ સિસ્ટમ વચ્ચે દુભાષિયાનું કામ કરે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "A brand-new printer (hardware) cannot print a document until the corresponding manufacturer printer driver (software) is installed on the operating system.",
                    hi = "एक नया प्रिंटर (हार्डवेयर) तब तक प्रिंट नहीं कर सकता जब तक कि कंप्यूटर में उसका सही प्रिंटर ड्राइवर (सॉफ्टवेयर) इंस्टॉल न किया जाए।",
                    gu = "એક નવું પ્રિન્ટર (હાર્ડવેર) ત્યાં સુધી પ્રિન્ટ નહીં કરે જ્યાં સુધી તેનું ડ્રાઇવર (સોફ્ટવેર) કોમ્પ્યુટરમાં ઇન્સ્ટોલ ન થાય."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Hardware", "हार्डवेयर (Hardware)", "હાર્ડવેર (Hardware)"),
                        definition = LocalizedText(
                            "Tangible mechanical, electrical, and electronic assemblies of a computer.",
                            "कंप्यूटर के सभी भौतिक, यांत्रिक और इलेक्ट्रॉनिक पुर्जे जिन्हें छुआ जा सकता है।",
                            "કોમ્પ્યુટરના તમામ ભૌતિક ભાગો જેને સ્પર્શી શકાય છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Firmware", "फर्मवेयर (Firmware)", "ફર્મવેર (Firmware)"),
                        definition = LocalizedText(
                            "Embedded permanent software etched directly into non-volatile hardware memory (such as BIOS in ROM).",
                            "हार्डवेयर मेमोरी (ROM) में स्थायी रूप से संचित विशेष सॉफ़्टवेयर जो डिवाइस को नियंत्रित करता है।",
                            "હાર્ડવેર ચિપમાં કાયમ માટે લખાયેલો સોફ્ટવેર જે સાધનને સીધું કંટ્રોલ કરે છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Hardware provides raw physical capability; software provides logical intelligence.",
                        "Device drivers bridge the gap between operating systems and third-party peripherals.",
                        "Firmware provides the initial lifeline to awaken cold hardware."
                    ),
                    hi = listOf(
                        "हार्डवेयर भौतिक क्षमता देता है और सॉफ्टवेयर तार्किक बुद्धिमत्ता प्रदान करता है।",
                        "डिवाइस ड्राइवर हार्डवेयर और ऑपरेटिंग सिस्टम के बीच सेतु का काम करते हैं।",
                        "फर्मवेयर हार्डवेयर को शुरू करने के लिए पहला जीवनदाता है।"
                    ),
                    gu = listOf(
                        "હાર્ડવેર શરીર સમાન છે અને સોફ્ટવેર પ્રાણ સમાન છે.",
                        "ડ્રાઇવર્સ હાર્ડવેર અને સોફ્ટવેર વચ્ચે સંકલન સાધે છે.",
                        "ફર્મવેર હાર્ડવેરને શરૂઆતમાં જાગૃત કરવાનું કામ કરે છે."
                    )
                )
            ),

            // ==========================================
            // Topic 12: System Software and Application Software
            // ==========================================
            LessonTopic(
                id = "c2_t12",
                chapterId = 2,
                topicNumber = 12,
                title = LocalizedText(
                    en = "12. System Software and Application Software",
                    hi = "12. सिस्टम सॉफ्टवेयर और एप्लीकेशन सॉफ्टवेयर (Types of Software)",
                    gu = "12. સિસ્ટમ સોફ્ટવેર અને એપ્લિકેશન સોફ્ટવેર (Types of Software)"
                ),
                introduction = LocalizedText(
                    en = "Software is partitioned into two major disciplines: System Software, which maintains and controls computer hardware, and Application Software, which accomplishes specific end-user productivity tasks.",
                    hi = "सॉफ्टवेयर को दो प्रमुख श्रेणियों में विभाजित किया गया है: सिस्टम सॉफ्टवेयर जो हार्डवेयर और सिस्टम संसाधनों का प्रबंधन करता है, और एप्लीकेशन सॉफ्टवेयर जो उपयोगकर्ता के विशिष्ट कार्यों को पूरा करता है।",
                    gu = "સોફ્ટવેરને બે મુખ્ય ભાગમાં વહેંચવામાં આવે છે: સિસ્ટમ સોફ્ટવેર જે હાર્ડવેરનું સંચાલન કરે છે, અને એપ્લિકેશન સોફ્ટવેર જે યુઝરના ચોક્કસ કામો પૂરા કરે છે."
                ),
                explanation = LocalizedText(
                    en = "1. System Software: Directly manages computer hardware and provides a stable platform for other programs to run. Key varieties include: (a) Operating Systems (Windows, Linux, macOS, Android), (b) Device Drivers (graphics drivers, printer drivers), (c) Utility Software (antivirus, disk defragmenter, file compression tools like WinZip), and (d) Language Translators: Compilers (translates entire high-level program into machine code in one pass, e.g., C/C++), Interpreters (translates and executes source code line-by-line, e.g., Python), and Assemblers (translates assembly mnemonics into binary machine code). 2. Application Software: Programs engineered to solve specific user tasks. Varieties include: (a) General Purpose (Word processors, spreadsheets, web browsers), (b) Customized / Bespoke (tailor-made hospital billing or university admission portal), and (c) Specific Business Software (Tally Prime, AutoCAD, ERP).",
                    hi = "1. सिस्टम सॉफ्टवेयर: हार्डवेयर का सीधा प्रबंधन करता है और अन्य प्रोग्रामों के लिए मंच तैयार करता है। प्रकार: (a) ऑपरेटिंग सिस्टम (Windows, Linux), (b) डिवाइस ड्राइवर, (c) यूटिलिटी सॉफ्टवेयर (एंटीवायरस, डिस्क क्लीनअप), और (d) भाषा अनुवादक: कंपाइलर (पूरे प्रोग्राम को एक साथ मशीन कोड में बदलना), इंटरप्रेटर (लाइन-दर-लाइन अनुवाद करना जैसे Python), और असेंबलर (असेंबली भाषा को मशीन कोड में बदलना)। 2. एप्लीकेशन सॉफ्टवेयर: उपयोगकर्ताओं के विशेष कार्यों के लिए बने प्रोग्राम। प्रकार: (a) सामान्य उपयोगी (MS Word, Excel, Chrome), (b) कस्टमाइज्ड (अस्पताल बिलिंग, स्कूल प्रबंधन), और (c) व्यावसायिक सॉफ्टवेयर (Tally, Photoshop)।",
                    gu = "1. સિસ્ટમ સોફ્ટવેર: હાર્ડવેરનું સીધું નિયંત્રણ કરે છે અને અન્ય એપ્સ માટે પ્લેટફોર્મ આપે છે. દા.ત. ઓપરેટિંગ સિસ્ટમ (Windows, Linux), ડ્રાઇવર્સ, યુટિલિટીઝ (એન્ટિવાયરસ), અને લેંગ્વેજ ટ્રાન્સલેટર (કમ્પાઇલર, ઇન્ટરપ્રિટર, એસેમ્બલર). કમ્પાઇલર આખો પ્રોગ્રામ એકસાથે અનુવાદ કરે છે; ઇન્ટરપ્રિટર એક-એક લાઇન અનુવાદ કરે છે. 2. એપ્લિકેશન સોફ્ટવેર: યુઝરના દૈનિક કામો માટેના સોફ્ટવેર જેમ કે MS Office, વેબ બ્રાઉઝર, એકાઉન્ટિંગ માટે Tally, ફોટો એડિટિંગ માટે Photoshop."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "System software operates in the background to manage hardware and system stability.",
                        "Application software interacts directly with end-users to perform productive tasks.",
                        "Compiler: Translates entire source code into object code all at once.",
                        "Interpreter: Translates and runs source code sequentially line-by-line.",
                        "Assembler: Converts low-level assembly language mnemonics into machine code."
                    ),
                    hi = listOf(
                        "सिस्टम सॉफ्टवेयर हार्डवेयर और सिस्टम स्थिरता का प्रबंधन करने के लिए पृष्ठभूमि में काम करता है।",
                        "एप्लीकेशन सॉफ्टवेयर उपयोगकर्ता के उत्पादक कार्यों के लिए सीधे बातचीत करता है।",
                        "कंपाइलर: पूरे सोर्स कोड को एक साथ मशीन कोड में बदलता है।",
                        "इंटरप्रेटर: कोड को एक-एक लाइन करके अनुवादित और रन करता है।",
                        "असेंबलर: असेंबली भाषा के नेमोनिक्स (जैसे ADD, MOV) को मशीन कोड में बदलता है।"
                    ),
                    gu = listOf(
                        "સિસ્ટમ સોફ્ટવેર બેકગ્રાઉન્ડમાં હાર્ડવેરનું સંચાલન કરે છે.",
                        "એપ્લિકેશન સોફ્ટવેર યુઝર સાથે સીધો સંવાદ કરી ચોક્કસ કામ કરે છે.",
                        "કમ્પાઇલર સમગ્ર સોર્સ કોડને એક જ વખતમાં મશીન કોડમાં ફેરવે છે.",
                        "ઇન્ટરપ્રિટર કોડનું લાઇન-બાય-લાઇન ભાષાંતર કરી ચલાવે છે.",
                        "એસેમ્બલર એસેમ્બલી ભાષાને મશીન લેંગ્વેજમાં રૂપાંતરિત કરે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Windows 11 is System Software that operates the computer, while Google Docs is Application Software used to type an essay.",
                    hi = "Windows 11 सिस्टम सॉफ्टवेयर है जो कंप्यूटर को चलाता है, जबकि Google Docs एप्लीकेशन सॉफ्टवेयर है जिस पर आप निबंध लिखते हैं।",
                    gu = "Windows 11 એ સિસ્ટમ સોફ્ટવેર છે જે મશીન ચલાવે છે, જ્યારે Google Docs એ એપ્લિકેશન સોફ્ટવેર છે જેના પર પત્ર લખાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Compiler", "कंपाइलर (Compiler)", "કમ્પાઇલર (Compiler)"),
                        definition = LocalizedText(
                            "Language translator converting complete high-level source code into binary machine code in a single execution pass.",
                            "उच्च-स्तरीय प्रोग्रामिंग भाषा के संपूर्ण कोड को एक बार में मशीन कोड में बदलने वाला भाषा अनुवादक।",
                            "હાઇ-લેવલ ભાષાના આખા પ્રોગ્રામને એકસાથે મશીન કોડમાં રૂપાંતરિત કરતો સોફ્ટવેર."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Application Software", "एप्लीकेशन सॉफ्टवेयर (Application Software)", "એપ્લિકેશન સોફ્ટવેર (Application Software)"),
                        definition = LocalizedText(
                            "End-user software designed to execute specific tasks such as accounting, document editing, or graphic design.",
                            "उपयोगकर्ता के विशिष्ट कार्यों जैसे अकाउंटिंग, दस्तावेज़ संपादन या डिज़ाइनिंग के लिए बना सॉफ़्टवेयर।",
                            "યુઝરના ચોક્કસ કામો જેમ કે એકાઉન્ટિંગ, ડોક્યુમેન્ટ અને ડિઝાઇનિંગ માટે વપરાતો સોફ્ટવેર."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "System software controls the computer; application software empowers the human.",
                        "Compilers and interpreters translate human programming languages into hardware 0s and 1s.",
                        "Utility programs safeguard system performance and hygiene."
                    ),
                    hi = listOf(
                        "सिस्टम सॉफ्टवेयर कंप्यूटर को नियंत्रित करता है; एप्लीकेशन सॉफ्टवेयर मनुष्य को सशक्त बनाता है।",
                        "कंपाइलर और इंटरप्रेटर मानवीय कोड को हार्डवेयर की 0 और 1 भाषा में बदलते हैं।",
                        "यूटिलिटी सॉफ्टवेयर सिस्टम के स्वास्थ्य और सुरक्षा की रक्षा करते हैं।"
                    ),
                    gu = listOf(
                        "સિસ્ટમ સોફ્ટવેર મશીન સંભાળે છે, એપ્લિકેશન સોફ્ટવેર યુઝરનું કામ કરે છે.",
                        "કમ્પાઇલર અને ઇન્ટરપ્રિટર માનવ કોડિંગને મશીનની બાઇનરી ભાષામાં ફેરવે છે.",
                        "એન્ટિવાયરસ અને યુટિલિટી સોફ્ટવેર સિસ્ટમની સુરક્ષા જાળવે છે."
                    )
                )
            ),

            // ==========================================
            // Topic 13: Operating Systems – Basic Concepts
            // ==========================================
            LessonTopic(
                id = "c2_t13",
                chapterId = 2,
                topicNumber = 13,
                title = LocalizedText(
                    en = "13. Operating Systems – Basic Concepts",
                    hi = "13. ऑपरेटिंग सिस्टम – बुनियादी अवधारणाएं (Operating Systems)",
                    gu = "13. ઓપરેટિંગ સિસ્ટમ – મૂળભૂત ખ્યાલો (Operating Systems)"
                ),
                introduction = LocalizedText(
                    en = "The Operating System (OS) is the primary software conductor of the entire computer. It shields the user from bare silicon complexity and coordinates all hardware and software activities.",
                    hi = "ऑपरेटिंग सिस्टम (OS) कंप्यूटर का सबसे महत्वपूर्ण सॉफ्टवेयर है। यह उपयोगकर्ता को जटिल हार्डवेयर की उलझनों से बचाता है और सभी आंतरिक घटकों का समन्वय करता है।",
                    gu = "ઓપરેટિંગ સિસ્ટમ (OS) કોમ્પ્યુટરનો મુખ્ય આધાર છે. તે વપરાશકર્તા અને હાર્ડવેર વચ્ચે સંકલન સાધી તમામ કાર્યોનું સંચાલન કરે છે."
                ),
                explanation = LocalizedText(
                    en = "An Operating System is system software that acts as an intermediary between computer hardware and the user / application programs. Primary Functions: (1) Processor Management: Schedules CPU time among processes via multitasking algorithms. (2) Memory Management: Allocates and deallocates RAM addresses to active programs. (3) File System Management: Organizes data into hierarchical folders, files, and access permissions (NTFS, FAT32, ext4). (4) Device Management: Coordinates peripherals using device drivers. (5) Security: User authentication, passwords, and sandboxing. Major Types: Single-User Single-Tasking (MS-DOS), Single-User Multi-Tasking (Windows, macOS), Multi-User Multi-Tasking (Linux, Unix servers), and Real-Time Operating Systems (RTOS, where strict time deadlines must be met for aerospace and robotics). User Interfaces: CLI (Command Line Interface, e.g., DOS prompt, bash terminal) vs GUI (Graphical User Interface using Windows, Icons, Menus, Pointer - WIMP).",
                    hi = "ऑपरेटिंग सिस्टम (OS) कंप्यूटर हार्डवेयर और उपयोगकर्ता/सॉफ्टवेयर के बीच एक मध्यस्थ की तरह काम करता है। मुख्य कार्य: (1) प्रोसेसर प्रबंधन: मल्टीटास्किंग द्वारा सीपीयू समय का आवंटन। (2) मेमोरी प्रबंधन: सक्रिय प्रोग्रामों को रैम आवंटित और मुक्त करना। (3) फाइल प्रबंधन: फाइलों और फोल्डरों को व्यवस्थित और सुरक्षित रखना (NTFS, ext4)। (4) डिवाइस प्रबंधन: ड्राइवरों द्वारा बाह्य उपकरणों का समन्वय। (5) सुरक्षा: पासवर्ड और उपयोगकर्ता अनुमतियां। प्रकार: सिंगल-यूजर (MS-DOS), मल्टी-टास्किंग (Windows, macOS), मल्टी-यूजर (Linux), और रियल-टाइम ऑपरेटिंग सिस्टम (RTOS - मिसाइल व चिकित्सा उपकरण)। इंटरफेस प्रकार: CLI (कमांड लाइन इंटरफेस) और GUI (ग्राफिकल यूजर इंटरफेस - आइकन और माउस द्वारा)।",
                    gu = "ઓપરેટિંગ સિસ્ટમ (OS) એ યુઝર અને હાર્ડવેર વચ્ચેનું મુખ્ય માધ્યમ છે. મુખ્ય કાર્યો: (1) પ્રોસેસર મેનેજમેન્ટ: પ્રોગ્રામ્સને CPU સમય ફાળવવો. (2) મેમરી મેનેજમેન્ટ: RAM ની યોગ્ય વહેંચણી. (3) ફાઇલ મેનેજમેન્ટ: ફોલ્ડર્સ અને ફાઇલોની ગોઠવણી (NTFS, FAT32). (4) ડિવાઇસ મેનેજમેન્ટ: તમામ સાધનોનું નિયમન. (5) સિક્યોરિટી: પાસવર્ડ અને એક્સેસ કંટ્રોલ. પ્રકારો: સિંગલ-યુઝર (MS-DOS), મલ્ટી-ટાસ્કિંગ (Windows), મલ્ટી-યુઝર (Linux), અને RTOS (રોબોટિક્સ અને સ્પેસ). ઇન્ટરફેસ: CLI (કમાન્ડ આધારિત) અને GUI (ગ્રાફિક્સ, આઇકોન્સ અને માઉસ આધારિત)."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Core OS functions: Process, Memory, File, and Device Management.",
                        "GUI (Graphical User Interface) utilizes WIMP (Windows, Icons, Menus, Pointers).",
                        "CLI (Command Line Interface) executes text commands entered via keyboard.",
                        "RTOS (Real-Time OS) guarantees deterministic response times within rigid deadlines.",
                        "Prominent OS examples: Windows 11, Linux (Ubuntu, RedHat), macOS, Android."
                    ),
                    hi = listOf(
                        "मुख्य OS कार्य: प्रोसेस, मेमोरी, फाइल और डिवाइस प्रबंधन।",
                        "GUI (ग्राफिकल यूजर इंटरफेस) WIMP (विंडो, आइकन, मेनू, पॉइंटर) पर आधारित है।",
                        "CLI (कमांड लाइन इंटरफेस) कीबोर्ड द्वारा टाइप किए गए टेक्स्ट कमांड पर चलता है।",
                        "RTOS (रियल-टाइम OS) सख्त समय सीमा के भीतर निश्चित परिणाम की गारंटी देता है।",
                        "प्रमुख उदाहरण: Windows 11, Linux (Ubuntu), macOS, Android।"
                    ),
                    gu = listOf(
                        "મુખ્ય OS કાર્યો: પ્રોસેસ, મેમરી, ફાઇલ અને ડિવાઇસ મેનેજમેન્ટ.",
                        "GUI (ગ્રાફિકલ યુઝર ઇન્ટરફેસ) વિન્ડો, આઇકોન અને માઉસ પોઇન્ટર વાપરે છે.",
                        "CLI (કમાન્ડ લાઇન ઇન્ટરફેસ) કીબોર્ડથી લખેલા કમાન્ડ પર ચાલે છે.",
                        "RTOS (રિયલ-ટાઇમ OS) સમયમર્યાદામાં પરિણામ આપવાની ખાતરી આપે છે.",
                        "મુખ્ય ઉદાહરણો: Windows 11, Linux, macOS, Android."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "When you listen to Spotify while browsing Google Chrome and printing a PDF, the Operating System's process scheduler juggles CPU and RAM resources silently.",
                    hi = "जब आप संगीत सुनते हुए इंटरनेट ब्राउज़ करते हैं और साथ ही प्रिंट भी निकालते हैं, तो ऑपरेटिंग सिस्टम ही सभी कार्यों के बीच सीपीयू और रैम का संतुलन बनाता है।",
                    gu = "જ્યારે તમે ગીતો સાંભળતાં સાંભળતાં ઇન્ટરનેટ વાપરો છો અને પ્રિન્ટ કાઢો છો, ત્યારે ઓપરેટિંગ સિસ્ટમ જ આ તમામ વચ્ચે સંતુલન જાળવે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Operating System", "ऑपरेटिंग सिस्टम (Operating System)", "ઓપરેટિંગ સિસ્ટમ (Operating System)"),
                        definition = LocalizedText(
                            "Master system software managing hardware resources and furnishing common runtime services for applications.",
                            "कंप्यूटर का मुख्य सिस्टम सॉफ्टवेयर जो हार्डवेयर संसाधनों का प्रबंधन करता है और यूजर इंटरफेस प्रदान करता है।",
                            "હાર્ડવેરનું સંચાલન કરતો અને સોફ્ટવેર ચલાવવાની સુવિધા આપતો મુખ્ય માસ્ટર સોફ્ટવેર."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("GUI", "GUI (ग्राफिकल यूजर इंटरफेस)", "GUI (ગ્રાફિકલ યુઝર ઇન્ટરફેસ)"),
                        definition = LocalizedText(
                            "Graphical User Interface: visual interaction environment using windows, icons, menus, and pointers.",
                            "ग्राफिकल यूजर इंटरफेस: विजुअल आइकन और माउस पॉइंटर द्वारा संचालित उपयोगकर्ता इंटरफेस।",
                            "ચિત્રો, આઇકોન્સ અને માઉસ વડે સરળતાથી ઓપરેટ થતો ગ્રાફિકલ ઇન્ટરફેસ."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "The OS is the fundamental software foundation of every smart computing platform.",
                        "Multitasking allows multiple programs to share CPU resources concurrently.",
                        "GUI revolutionized computing by replacing memorized commands with intuitive visual icons."
                    ),
                    hi = listOf(
                        "ऑपरेटिंग सिस्टम हर स्मार्ट कंप्यूटिंग डिवाइस की बुनियादी नींव है।",
                        "मल्टीटास्किंग एक साथ कई प्रोग्रामों को सीपीयू साझा करने की सुविधा देती है।",
                        "GUI ने कठिन कमांड याद रखने के झंझट को समाप्त कर कंप्यूटर को सरल बनाया।"
                    ),
                    gu = listOf(
                        "ઓપરેટિંગ સિસ્ટમ દરેક ડિજિટલ મશીનનો પ્રાણવાયુ છે.",
                        "મલ્ટી-ટાસ્કિંગ દ્વારા એકસાથે અનેક પ્રોગ્રામ્સ સરળતાથી ચાલે છે.",
                        "GUI એ કમાન્ડ યાદ રાખવાની ઝંઝટ મિટાવી કોમ્પ્યુટર વાપરવું અત્યંત સરળ બનાવ્યું."
                    )
                )
            ),

            // ==========================================
            // Topic 14: Number Systems – Binary, Decimal, Octal and Hexadecimal
            // ==========================================
            LessonTopic(
                id = "c2_t14",
                chapterId = 2,
                topicNumber = 14,
                title = LocalizedText(
                    en = "14. Number Systems – Binary, Decimal, Octal and Hexadecimal",
                    hi = "14. संख्या प्रणालियां – बाइनरी, डेसिमल, ऑक्टल और हेक्साडेसिमल (Number Systems)",
                    gu = "14. નંબર સિસ્ટમ્સ – બાઇનરી, ડેસિમલ, ઓક્ટલ અને હેક્સાડેસિમલ (Number Systems)"
                ),
                introduction = LocalizedText(
                    en = "While humans calculate using the base-10 decimal system, digital computers fundamentally process binary voltages (0 and 1). Octal and Hexadecimal systems serve as convenient shorthand notations for large binary streams.",
                    hi = "जबकि मनुष्य 10 के आधार वाली दशमलव (Decimal) प्रणाली का उपयोग करता है, डिजिटल कंप्यूटर मूल रूप से बाइनरी वोल्टेज (0 और 1) पर काम करता है। ऑक्टल और हेक्साडेसिमल प्रणालियां बड़े बाइनरी कोड को संक्षेप में दर्शाने के लिए प्रयुक्त होती हैं।",
                    gu = "માણસ દશાંશ (Decimal - Base 10) પદ્ધતિ વાપરે છે, પરંતુ કોમ્પ્યુટર માત્ર બાઇનરી (0 અને 1) સમજે છે. ઓક્ટલ અને હેક્સાડેસિમલ સિસ્ટમ્સ મોટા બાઇનરી કોડને ટૂંકમાં લખવા માટે વપરાય છે."
                ),
                explanation = LocalizedText(
                    en = "The four primary number systems in computing are: (1) Binary (Base 2): Uses digits 0 and 1. Fundamental machine language of digital circuits (0 = Low voltage/Off, 1 = High voltage/On). (2) Decimal (Base 10): Uses digits 0 through 9; natural human counting system. (3) Octal (Base 8): Uses digits 0 through 7; 1 octal digit represents exactly 3 binary bits (2^3 = 8). (4) Hexadecimal (Base 16): Uses 16 symbols—digits 0 to 9 and letters A through F (where A=10, B=11, C=12, D=13, E=14, F=15). One hexadecimal digit represents exactly 4 binary bits (1 Nibble). Hexadecimal is universally used in computer science for memory addresses (e.g., 0x7FFF), HTML color codes (#FF5733), and MAC addresses. Binary to Decimal Conversion: (1010)₂ = (1*2³) + (0*2²) + (1*2¹) + (0*2⁰) = 8 + 0 + 2 + 0 = (10)₁₀.",
                    hi = "कंप्यूटर में प्रयुक्त चार प्रमुख संख्या प्रणालियां: (1) बाइनरी (आधार 2): केवल दो अंक 0 और 1। डिजिटल इलेक्ट्रॉनिक सर्किट की भाषा (0 = ऑफ/कम वोल्टेज, 1 = ऑन/उच्च वोल्टेज)। (2) डेसिमल (आधार 10): 0 से 9 तक के 10 अंक; मानव द्वारा उपयोग की जाने वाली सामान्य प्रणाली। (3) ऑक्टल (आधार 8): 0 से 7 तक के 8 अंक; 1 ऑक्टल अंक 3 बाइनरी बिट्स (2^3) के बराबर होता है। (4) हेक्साडेसिमल (आधार 16): 16 प्रतीक—0 से 9 तक अंक और A से F तक अक्षर (A=10, B=11, C=12, D=13, E=14, F=15)। 1 हेक्साडेसिमल अंक 4 बाइनरी बिट्स (1 निबल) के बराबर होता है। हेक्साडेसिमल का उपयोग रैम मेमोरी एड्रेस और वेब कलर कोड (जैसे #FFFFFF) में होता है। बाइनरी से डेसिमल: (1010)₂ = (1*8) + (0*4) + (1*2) + (0*1) = 10 डेसिमल में।",
                    gu = "મુખ્ય ચાર નંબર સિસ્ટમ્સ: (1) બાઇનરી (Base 2): માત્ર 0 અને 1. ડિજિટલ સર્કિટની મૂળભૂત ભાષા (0 = ઓફ, 1 = ઓન). (2) ડેસિમલ (Base 10): 0 થી 9 સુધીના અંકો; આપણી સામાન્ય ગણતરી પદ્ધતિ. (3) ઓક્ટલ (Base 8): 0 થી 7 સુધીના 8 અંકો; 1 ઓક્ટલ અંક 3 બાઇનરી બિટ્સ બરાબર થાય. (4) હેક્સાડેસિમલ (Base 16): 16 ચિહ્નો—0 થી 9 અને A થી F (A=10, B=11, C=12, D=13, E=14, F=15). 1 હેક્સાડેસિમલ અંક 4 બિટ્સ (1 નિબલ) બરાબર થાય છે. તે મેમરી એડ્રેસ અને વેબ કલર કોડ્સમાં વપરાય છે. બાઇનરી થી ડેસિમલ રૂપાંતરણ: (1010)₂ = 8 + 2 = 10 ડેસિમલમાં."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Binary (Base 2): Uses {0, 1}.",
                        "Octal (Base 8): Uses {0, 1, 2, 3, 4, 5, 6, 7}; maps directly to 3-bit binary groups.",
                        "Decimal (Base 10): Uses {0, 1, 2, 3, 4, 5, 6, 7, 8, 9}.",
                        "Hexadecimal (Base 16): Uses {0-9, A, B, C, D, E, F}; maps directly to 4-bit binary nibbles.",
                        "In Hex: A=10, B=11, C=12, D=13, E=14, F=15.",
                        "Hexadecimal provides concise representations for memory addresses and HTML RGB hex color codes."
                    ),
                    hi = listOf(
                        "बाइनरी (Base 2): केवल {0, 1} अंक।",
                        "ऑक्टल (Base 8): {0 से 7} तक; 3 बाइनरी बिट्स का समूह।",
                        "डेसिमल (Base 10): {0 से 9} तक के 10 अंक।",
                        "हेक्साडेसिमल (Base 16): {0-9 और A-F}; 4 बाइनरी बिट्स (1 निबल) का समूह।",
                        "हेक्साडेसिमल में: A=10, B=11, C=12, D=13, E=14, F=15।",
                        "मेमोरी एड्रेस और वेब कलर कोड (जैसे #FF0000) में हेक्साडेसिमल का प्रयोग होता है।"
                    ),
                    gu = listOf(
                        "બાઇનરી (Base 2): માત્ર {0, 1}.",
                        "ઓક્ટલ (Base 8): {0 થી 7}; 3 બાઇનરી બિટ્સનું જૂથ.",
                        "ડેસિમલ (Base 10): {0 થી 9} અંકો.",
                        "હેક્સાડેસિમલ (Base 16): {0 થી 9 અને A થી F}; 4 બાઇનરી બિટ્સ (1 નિબલ).",
                        "હેક્સાડેસિમલમાં: A=10, B=11, C=12, D=13, E=14, F=15.",
                        "મેમરી એડ્રેસ અને કલર કોડિંગમાં હેક્સાડેસિમલનો ખૂબ ઉપયોગ થાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "A pure red color in web design is written as #FF0000 in hexadecimal, which is much more human-readable than the 24-bit binary equivalent 111111110000000000000000.",
                    hi = "वेब डिज़ाइन में लाल रंग को हेक्साडेसिमल में #FF0000 लिखा जाता है, जो कि 24-बिट बाइनरी 111111110000000000000000 की तुलना में याद रखने में बहुत आसान है।",
                    gu = "વેબ ડિઝાઇનિંગમાં લાલ કલર માટે #FF0000 વપરાય છે, જે લાંબા બાઇનરી કોડ 111111110000000000000000 કરતાં ઘણો સરળ છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Binary System", "बाइनरी प्रणाली (Binary System)", "બાઇનરી પદ્ધતિ (Binary System)"),
                        definition = LocalizedText(
                            "Base-2 numbering system using digits 0 and 1, matching digital transistors' on/off states.",
                            "आधार-2 वाली संख्या प्रणाली जो केवल 0 और 1 का उपयोग करती है, जो ट्रांजिस्टर की ऑन/ऑफ स्थिति से मेल खाती है।",
                            "બેઝ-2 વાળી નંબર સિસ્ટમ જે માત્ર 0 અને 1 નો ઉપયોગ કરે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Hexadecimal", "हेक्साडेसिमल (Hexadecimal)", "હેક્સાડેસિમલ (Hexadecimal)"),
                        definition = LocalizedText(
                            "Base-16 system using 0-9 and A-F, widely used to represent 4-bit binary nibbles concisely.",
                            "आधार-16 वाली संख्या प्रणाली जो 0-9 और A-F का उपयोग करती है और 4-बिट बाइनरी निबल को दर्शाती है।",
                            "બેઝ-16 પદ્ધતિ જે 0-9 અને A-F વાપરીને 4-બીટ બાઇનરી ડેટા ટૂંકમાં દર્શાવે છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Computers physically operate exclusively on binary electricity states.",
                        "Hexadecimal bridges human comprehension and raw machine binary strings.",
                        "Converting between number systems is a vital foundation for digital electronics and programming."
                    ),
                    hi = listOf(
                        "कंप्यूटर केवल बाइनरी विद्युत संकेतों (0 और 1) पर काम करता है।",
                        "हेक्साडेसिमल लंबे बाइनरी कोड को इंसानों के लिए पढ़ने योग्य बनाता है।",
                        "संख्या प्रणालियों का रूपांतरण डिजिटल इलेक्ट्रॉनिक्स और प्रोग्रामिंग का आधार है।"
                    ),
                    gu = listOf(
                        "કોમ્પ્યુટર માત્ર બાઇનરી વિદ્યુત સિગ્નલ (0 અને 1) સમજે છે.",
                        "હેક્સાડેસિમલ જટિલ બાઇનરી કોડને સરળ સ્વરૂપમાં રજૂ કરે છે.",
                        "નંબર સિસ્ટમનું જ્ઞાન ડિજિટલ ઇલેક્ટ્રોનિક્સ અને પ્રોગ્રામિંગ માટે પાયારૂપ છે."
                    )
                )
            )
        )

        return Chapter(
            id = 2,
            chapterNumber = 2,
            title = LocalizedText(
                en = "Basic Computing Concepts",
                hi = "मूलभूत कंप्यूटिंग अवधारणाएं (Basic Computing Concepts)",
                gu = "મૂળભૂત કોમ્પ્યુટિંગ ખ્યાલો (Basic Computing Concepts)"
            ),
            description = LocalizedText(
                en = "Master fundamental computer architecture, components, hardware, software, memory hierarchy, operating systems, and number systems.",
                hi = "कंप्यूटर आर्किटेक्चर, घटक, हार्डवेयर, सॉफ्टवेयर, मेमोरी पदानुक्रम, ऑपरेटिंग सिस्टम और संख्या प्रणालियों का विस्तृत अध्ययन।",
                gu = "કોમ્પ્યુટર આર્કિટેક્ચર, ઘટકો, હાર્ડવેર, સોફ્ટવેર, મેમરી, ઓપરેટિંગ સિસ્ટમ અને નંબર સિસ્ટમ્સનો સંપૂર્ણ અભ્યાસ."
            ),
            topics = topics,
            questionBank = Chapter2Questions.allQuestions
        )
    }
}
