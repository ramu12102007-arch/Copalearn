package com.example.lesson.data

import com.example.lesson.model.LocalizedText
import com.example.lesson.model.Question

object Chapter2Questions {
    val allQuestions: List<Question> by lazy {
        listOf(
            // ==========================================
            // Topic 1: Introduction to Computers (Q1 - Q3)
            // ==========================================
            Question(
                id = "c2_q1",
                chapterId = 2,
                topicNumber = 1,
                questionNumber = 1,
                questionText = LocalizedText(
                    en = "Which of the following best defines a computer?",
                    hi = "कंप्यूटर को निम्नलिखित में से कौन सबसे सटीक रूप से परिभाषित करता है?",
                    gu = "નીચેનામાંથી કઈ વ્યાખ્યા કોમ્પ્યુટરને સૌથી સચોટ રીતે વ્યાખ્યાયિત કરે છે?"
                ),
                options = listOf(
                    LocalizedText("An electronic calculator for basic mathematics only", "केवल बुनियादी गणित के लिए एक इलेक्ट्रॉनिक कैलकुलेटर", "માત્ર મૂળભૂત ગણતરી માટેનું ઇલેક્ટ્રોનિક કેલ્ક્યુલેટર"),
                    LocalizedText("An electronic device that accepts raw data, processes it, and generates meaningful information", "एक इलेक्ट्रॉनिक उपकरण जो कच्चा डेटा स्वीकार करता है, उसे प्रोसेस करता है और सार्थक जानकारी उत्पन्न करता है", "એક ઇલેક્ટ્રોનિક સાધન જે કાચો ડેટા સ્વીકારે છે, તેનું પ્રોસેસિંગ કરે છે અને અર્થપૂર્ણ માહિતી આપે છે"),
                    LocalizedText("A mechanical typewriter used only for office printing", "एक मैकेनिकल टाइपराइटर जो केवल कार्यालय मुद्रण के लिए उपयोग होता है", "એક યાંત્રિક ટાઈપરાઈટર જે માત્ર ઓફિસ પ્રિન્ટિંગ માટે વપરાય છે"),
                    LocalizedText("An electrical power backup device", "एक विद्युत पावर बैकअप उपकरण", "એક ઇલેક્ટ્રિક પાવર બેકઅપ સાધન")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "A computer is an automatic programmable electronic device that takes raw data as input, processes it according to instructions, stores it, and delivers meaningful output.",
                    hi = "कंप्यूटर एक स्वचालित प्रोग्रामेबल इलेक्ट्रॉनिक उपकरण है जो कच्चे डेटा को इनपुट के रूप में लेता है, निर्देशों के अनुसार प्रोसेस करता है और सार्थक परिणाम (आउटपुट) प्रदान करता है।",
                    gu = "કોમ્પ્યુટર એક સ્વચાલિત પ્રોગ્રામેબલ ઇલેક્ટ્રોનિક ઉપકરણ છે જે કાચા ડેટાને ઇનપુટ તરીકે સ્વીકારે છે, સૂચના મુજબ પ્રોસેસ કરે છે અને અર્થપૂર્ણ પરિણામ આપે છે."
                )
            ),
            Question(
                id = "c2_q2",
                chapterId = 2,
                topicNumber = 1,
                questionNumber = 2,
                questionText = LocalizedText(
                    en = "What is the fundamental working cycle of every computer system?",
                    hi = "प्रत्येक कंप्यूटर सिस्टम का मूलभूत कार्य चक्र (Cycle) क्या कहलाता है?",
                    gu = "દરેક કોમ્પ્યુટર સિસ્ટમનું મૂળભૂત કાર્ય ચક્ર (Cycle) શું કહેવાય છે?"
                ),
                options = listOf(
                    LocalizedText("Input - Process - Output (IPO)", "इनपुट - प्रोसेस - आउटपुट (IPO)", "ઇનપુટ - પ્રોસેસ - આઉટપુટ (IPO)"),
                    LocalizedText("Output - Input - Process (OIP)", "आउटपुट - इनपुट - प्रोसेस (OIP)", "આઉટપુટ - ઇનપુટ - પ્રોસેસ (OIP)"),
                    LocalizedText("Store - Delete - Print (SDP)", "स्टोर - डिलीट - प्रिंट (SDP)", "સ્ટોર - ડિલીટ - પ્રિન્ટ (SDP)"),
                    LocalizedText("Type - Read - Write (TRW)", "टाइप - रीड - राइट (TRW)", "ટાઇપ - રીડ - રાઇટ (TRW)")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "All computing systems function on the IPO (Input, Process, Output) cycle: Input raw data -> Process data in CPU -> Output refined information.",
                    hi = "सभी कंप्यूटर प्रणालियां IPO (इनपुट, प्रोसेस, आउटपुट) चक्र पर कार्य करती हैं: कच्चा डेटा इनपुट -> CPU में प्रोसेसिंग -> उपयोगी सूचना का आउटपुट।",
                    gu = "તમામ કોમ્પ્યુટર પ્રણાલીઓ IPO (ઇનપુટ, પ્રોસેસ, આઉટપુટ) ચક્ર પર કામ કરે છે: કાચો ડેટા ઇનપુટ -> CPU માં પ્રોસેસિંગ -> ઉપયોગી આઉટપુટ."
                )
            ),
            Question(
                id = "c2_q3",
                chapterId = 2,
                topicNumber = 1,
                questionNumber = 3,
                questionText = LocalizedText(
                    en = "Who is widely acknowledged as the 'Father of Modern Computing' for designing the Analytical Engine?",
                    hi = "एनालिटिकल इंजन के डिजाइन के लिए किसे 'आधुनिक कंप्यूटर का जनक' (Father of Computers) माना जाता है?",
                    gu = "એનાલિટિકલ એન્જિનની ડિઝાઇન તૈયાર કરવા બદલ કોને 'કોમ્પ્યુટરના પિતા' (Father of Computers) ગણવામાં આવે છે?"
                ),
                options = listOf(
                    LocalizedText("Blaise Pascal", "ब्लेज पास्कल (Blaise Pascal)", "બ્લેઝ પાસ્કલ (Blaise Pascal)"),
                    LocalizedText("Charles Babbage", "चार्ल्स बैबेज (Charles Babbage)", "ચાર્લ્સ બેબેજ (Charles Babbage)"),
                    LocalizedText("Alan Turing", "एलन ट्यूरिंग (Alan Turing)", "એલન ટ્યુરિંગ (Alan Turing)"),
                    LocalizedText("John von Neumann", "जॉन वॉन न्यूमैन (John von Neumann)", "જોન વોન ન્યુમેન (John von Neumann)")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Charles Babbage conceptualized the Analytical Engine in 1837, containing an ALU, memory, and basic flow control, establishing him as the Father of Computing.",
                    hi = "चार्ल्स बैबेज ने 1837 में एनालिटिकल इंजन की रूपरेखा बनाई जिसमें ALU, मेमोरी और कंट्रोल फ्लो शामिल थे, इसीलिए उन्हें कंप्यूटर का जनक कहा जाता है।",
                    gu = "ચાર્લ્સ બેબેજે 1837માં એનાલિટિકલ એન્જિનની કલ્પના કરી હતી જેમાં ALU, મેમરી અને કંટ્રોલ હતા, તેથી તેમને કોમ્પ્યુટરના પિતા કહેવાય છે."
                )
            ),

            // ==========================================
            // Topic 2: Characteristics and Applications of Computers (Q4 - Q6)
            // ==========================================
            Question(
                id = "c2_q4",
                chapterId = 2,
                topicNumber = 2,
                questionNumber = 4,
                questionText = LocalizedText(
                    en = "Which characteristic of a computer describes its ability to work continuously for hours without fatigue or loss of accuracy?",
                    hi = "कंप्यूटर की कौन सी विशेषता बिना थके और सटीकता खोए घंटों तक लगातार काम करने की क्षमता को दर्शाती है?",
                    gu = "કોમ્પ્યુટરની કઈ લાક્ષણિકતા થાક્યા વગર કે ભૂલ કર્યા વગર કલાકો સુધી સતત કામ કરવાની ક્ષમતા દર્શાવે છે?"
                ),
                options = listOf(
                    LocalizedText("Diligence (कर्मठता)", "कर्मठता / अथकता (Diligence)", "પરિશ્રમશીલતા / ખંત (Diligence)"),
                    LocalizedText("Versatility (बहुमुखी प्रतिभा)", "बहुमुखी प्रतिभा (Versatility)", "બહુમુખી પ્રતિભા (Versatility)"),
                    LocalizedText("Artificial Intuition", "कृत्रिम अंतर्ज्ञान", "કૃત્રિમ અંતર્જ્ઞાન"),
                    LocalizedText("Emotional quotient", "भावनात्मक संवेदनशीलता", "ભાવનાત્મક સંવેદનશીલતા")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Diligence means the computer never gets tired, bored, or loses concentration even after performing millions of repetitive tasks.",
                    hi = "कर्मठता (Diligence) का अर्थ है कि कंप्यूटर लाखों समान गणनाएं करने के बाद भी कभी थकता या ऊब महसूस नहीं करता और शत-प्रतिशत सटीकता बनाए रखता है।",
                    gu = "પરિશ્રમશીલતા (Diligence) એટલે કોમ્પ્યુટર ક્યારેય થાકતું નથી અને એક જ કામ લાખો વાર કર્યા પછી પણ તેની ચોકસાઈ જાળવી રાખે છે."
                )
            ),
            Question(
                id = "c2_q5",
                chapterId = 2,
                topicNumber = 2,
                questionNumber = 5,
                questionText = LocalizedText(
                    en = "What does the term 'GIGO' stand for in computer science?",
                    hi = "कंप्यूटर विज्ञान में 'GIGO' का पूर्ण रूप क्या है?",
                    gu = "કોમ્પ્યુટર વિજ્ઞાનમાં 'GIGO' નું પૂરું નામ શું છે?"
                ),
                options = listOf(
                    LocalizedText("Garbage In, Garbage Out", "Garbage In, Garbage Out (कचरा अंदर, कचरा बाहर)", "Garbage In, Garbage Out (કચરો અંદર, કચરો બહાર)"),
                    LocalizedText("General Input, General Output", "General Input, General Output", "General Input, General Output"),
                    LocalizedText("Global Index, Global Output", "Global Index, Global Output", "Global Index, Global Output"),
                    LocalizedText("Great Input, Great Output", "Great Input, Great Output", "Great Input, Great Output")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "GIGO (Garbage In, Garbage Out) highlights that computer output accuracy directly depends on the correctness of the input data.",
                    hi = "GIGO (Garbage In, Garbage Out) का तात्पर्य है कि यदि गलत या अशुद्ध डेटा इनपुट दिया जाएगा तो परिणाम भी गलत ही प्राप्त होगा।",
                    gu = "GIGO (Garbage In, Garbage Out) દર્શાવે છે કે જો ખોટો ડેટા ઇનપુટ કરશો તો પરિણામ પણ ખોટું જ મળશે."
                )
            ),
            Question(
                id = "c2_q6",
                chapterId = 2,
                topicNumber = 2,
                questionNumber = 6,
                questionText = LocalizedText(
                    en = "Which computer capability allows it to draft a document, compute accounting ledgers, and play music all on the same machine?",
                    hi = "कंप्यूटर की किस विशेषता के कारण वह एक ही मशीन पर दस्तावेज़ तैयार करना, वित्तीय गणनाएं और संगीत बजाना जैसे विभिन्न कार्य कर सकता है?",
                    gu = "કોમ્પ્યુટરની કઈ વિશેષતાને લીધે તે એક જ મશીન પર દસ્તાવેજ તૈયાર કરવા, એકાઉન્ટિંગ અને સંગીત વગાડવા જેવા વિવિધ કામો કરી શકે છે?"
                ),
                options = listOf(
                    LocalizedText("Versatility", "बहुमुखी प्रतिभा (Versatility)", "બહુમુખી ઉપયોગિતા (Versatility)"),
                    LocalizedText("Storage Capacity", "संग्रहण क्षमता (Storage)", "સંગ્રહ ક્ષમતા (Storage)"),
                    LocalizedText("High Latency", "उच्च विलंबता", "ઉચ્ચ વિલંબ"),
                    LocalizedText("Analog Calibration", "एनालॉग अंशांकन", "એનાલોગ કેલિબ્રેશન")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Versatility refers to the computer's flexibility in solving entirely different categories of problems by changing application software.",
                    hi = "बहुमुखी प्रतिभा (Versatility) कंप्यूटर की वह क्षमता है जिसके द्वारा सॉफ्टवेयर बदलकर विभिन्न प्रकार के विविध कार्य सरलता से किए जा सकते हैं।",
                    gu = "બહુમુખી ઉપયોગિતા (Versatility) એટલે સોફ્ટવેર બદલીને એક જ કોમ્પ્યુટર પર તદ્દન અલગ અલગ પ્રકારના કાર્યો કરવાની ક્ષમતા."
                )
            ),

            // ==========================================
            // Topic 3: History and Generations of Computers (Q7 - Q9)
            // ==========================================
            Question(
                id = "c2_q7",
                chapterId = 2,
                topicNumber = 3,
                questionNumber = 7,
                questionText = LocalizedText(
                    en = "What core electronic switching component was used in First Generation computers (1940-1956)?",
                    hi = "प्रथम पीढ़ी (First Generation) के कंप्यूटरों में मुख्य इलेक्ट्रॉनिक घटक के रूप में किसका उपयोग किया गया था?",
                    gu = "પ્રથમ પેઢી (First Generation) ના કોમ્પ્યુટર્સમાં મુખ્ય ઇલેક્ટ્રોનિક ઘટક તરીકે શેનો ઉપયોગ થતો હતો?"
                ),
                options = listOf(
                    LocalizedText("Vacuum Tubes (वैक्यूम ट्यूब)", "वैक्यूम ट्यूब (Vacuum Tubes)", "વેક્યુમ ટ્યુબ (Vacuum Tubes)"),
                    LocalizedText("Transistors (ट्रांजिस्टर)", "ट्रांजिस्टर (Transistors)", "ટ્રાન્ઝિસ્ટર (Transistors)"),
                    LocalizedText("Integrated Circuits (IC)", "इंटीग्रेटेड सर्किट (IC)", "ઇન્ટિગ્રેટેડ સર્કિટ (IC)"),
                    LocalizedText("Microprocessors (माइक्रोप्रोसेसर)", "माइक्रोप्रोसेसर (Microprocessors)", "માઇક્રોપ્રોસેસર (Microprocessors)")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "First-generation computers (like ENIAC and UNIVAC) utilized fragile, heat-producing Vacuum Tubes as switches and amplifiers.",
                    hi = "प्रथम पीढ़ी के कंप्यूटर (जैसे ENIAC, UNIVAC) में स्विचिंग और सिग्नल प्रवर्धन के लिए वैक्यूम ट्यूब का उपयोग किया जाता था जो अत्यधिक ऊष्मा उत्पन्न करते थे।",
                    gu = "પ્રથમ પેઢીના કોમ્પ્યુટર (જેમ કે ENIAC, UNIVAC) માં વેક્યુમ ટ્યુબનો ઉપયોગ થતો હતો, જે પુષ્કળ ગરમી પેદા કરતા હતા."
                )
            ),
            Question(
                id = "c2_q8",
                chapterId = 2,
                topicNumber = 3,
                questionNumber = 8,
                questionText = LocalizedText(
                    en = "Which invention replaced transistors and became the hallmark of Third Generation computers?",
                    hi = "ट्रांजिस्टर का स्थान लेकर तीसरी पीढ़ी (Third Generation) के कंप्यूटरों की पहचान कौन सा आविष्कार बना?",
                    gu = "ટ્રાન્ઝિસ્ટરનું સ્થાન લઈને ત્રીજી પેઢીના કોમ્પ્યુટર્સની ઓળખ કઈ શોધ બની?"
                ),
                options = listOf(
                    LocalizedText("Punched Cards", "पंच कार्ड (Punched Cards)", "પંચ કાર્ડ (Punched Cards)"),
                    LocalizedText("Integrated Circuits (ICs)", "इंटीग्रेटेड सर्किट / सिलिकॉन चिप (ICs)", "ઇન્ટિગ્રેટેડ સર્કિટ / સિલિકોન ચિપ (ICs)"),
                    LocalizedText("Optical Relays", "ऑप्टिकल रिले", "ઓપ્ટિકલ રિલે"),
                    LocalizedText("Magnetic Drums", "मैग्नेटिक ड्रम", "મેગ્નેટિક ડ્રમ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Jack Kilby and Robert Noyce invented the Integrated Circuit (IC), which combined hundreds of transistors on a single tiny silicon wafer.",
                    hi = "जैक किल्बी और रॉबर्ट नॉयस द्वारा आविष्कृत इंटीग्रेटेड सर्किट (IC) ने एकल सिलिकॉन चिप पर कई ट्रांजिस्टरों को एकीकृत किया, जिससे तीसरी पीढ़ी शुरू हुई।",
                    gu = "જેક કિલ્બી અને રોબર્ટ નોયસ દ્વારા શોધાયેલી ઇન્ટિગ્રેટેડ સર્કિટ (IC) એ એક નાની સિલિકોન ચિપ પર હજારો ટ્રાન્ઝિસ્ટર સમાવી ત્રીજી પેઢી શરૂ કરી."
                )
            ),
            Question(
                id = "c2_q9",
                chapterId = 2,
                topicNumber = 3,
                questionNumber = 9,
                questionText = LocalizedText(
                    en = "Fourth Generation computers are powered by VLSI / LSI technology embodied in which single chip?",
                    hi = "चतुर्थ पीढ़ी (Fourth Generation) के कंप्यूटर VLSI तकनीक पर आधारित किस एकल चिप द्वारा संचालित होते हैं?",
                    gu = "ચોથી પેઢીના કોમ્પ્યુટર્સ VLSI ટેક્નોલોજી આધારિત કઈ સિંગલ ચિપ દ્વારા સંચાલિત થાય છે?"
                ),
                options = listOf(
                    LocalizedText("Microprocessor", "माइक्रोप्रोसेसर (Microprocessor)", "માઇક્રોપ્રોસેસર (Microprocessor)"),
                    LocalizedText("Magnetic Core", "मैग्नेटिक कोर", "મેગ્નેટિક કોર"),
                    LocalizedText("Cathode Ray Tube", "कैथोड रे ट्यूब", "કેથોડ રે ટ્યુબ"),
                    LocalizedText("Thermionic Valve", "थर्मिओनिक वाल्व", "થર્મિયોનિક વાલ્વ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Fourth generation computers (1971-present) use microprocessors containing entire CPU functionality on a single VLSI/ULSI silicon chip (like Intel 4004 onwards).",
                    hi = "चौथी पीढ़ी के कंप्यूटर माइक्रोप्रोसेसर पर आधारित हैं, जिसमें पूरे CPU सर्किट को एक ही VLSI सिलिकॉन चिप पर समाहित कर दिया गया।",
                    gu = "ચોથી પેઢીના કોમ્પ્યુટર્સ માઇક્રોપ્રોસેસર આધારિત છે, જેમાં સમગ્ર CPU ને એક જ VLSI સિલિકોન ચિપ પર સમાવવામાં આવ્યું છે."
                )
            ),

            // ==========================================
            // Topic 4: Types and Classification of Computers (Q10 - Q12)
            // ==========================================
            Question(
                id = "c2_q10",
                chapterId = 2,
                topicNumber = 4,
                questionNumber = 10,
                questionText = LocalizedText(
                    en = "Which type of computer is the most powerful in terms of processing speed and is used for climate simulation and space research?",
                    hi = "प्रोसेसिंग गति और कम्प्यूटेशनल शक्ति के मामले में सबसे शक्तिशाली कौन सा कंप्यूटर है जो मौसम पूर्वानुमान और अंतरिक्ष अनुसंधान में उपयोग होता है?",
                    gu = "પ્રોસેસિંગ સ્પીડ અને ગણતરી શક્તિની દ્રષ્ટિએ સૌથી શક્તિશાળી કોમ્પ્યુટર કયું છે જે હવામાન આગાહી અને અવકાશ સંશોધનમાં વપરાય છે?"
                ),
                options = listOf(
                    LocalizedText("Microcomputer", "माइक्रोकंप्यूटर (Microcomputer)", "માઇક્રોકોમ્પ્યુટર (Microcomputer)"),
                    LocalizedText("Supercomputer", "सुपरकंप्यूटर (Supercomputer)", "સુપરકોમ્પ્યુટર (Supercomputer)"),
                    LocalizedText("Workstation", "वर्कस्टेशन (Workstation)", "વર્કસ્ટેશન (Workstation)"),
                    LocalizedText("Minicomputer", "मिनीकंप्यूटर (Minicomputer)", "મિનીકોમ્પ્યુટર (Minicomputer)")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Supercomputers are dedicated high-performance parallel processing systems measured in FLOPS, used for nuclear modeling, molecular simulation, and space science.",
                    hi = "सुपरकंप्यूटर विश्व के सबसे तेज़ कंप्यूटर होते हैं जिनका उपयोग जटिल वैज्ञानिक शोध, मौसम मॉडलिंग और अंतरिक्ष अन्वेषण में होता है।",
                    gu = "સુપરકોમ્પ્યુટર સૌથી ઝડપી કોમ્પ્યુટર છે જેનો ઉપયોગ જટિલ વૈજ્ઞાનિક ગણતરીઓ, હવામાન મોડેલિંગ અને અવકાશ વિજ્ઞાનમાં થાય છે."
                )
            ),
            Question(
                id = "c2_q11",
                chapterId = 2,
                topicNumber = 4,
                questionNumber = 11,
                questionText = LocalizedText(
                    en = "What is the name of India's indigenous supercomputer series developed by C-DAC Pune?",
                    hi = "C-DAC पुणे द्वारा विकसित भारत की प्रसिद्ध स्वदेशी सुपरकंप्यूटर श्रृंखला का क्या नाम है?",
                    gu = "C-DAC પુણે દ્વારા વિકસાવવામાં આવેલી ભારતની પ્રખ્યાત સ્વદેશી સુપરકોમ્પ્યુટર શ્રેણીનું નામ શું છે?"
                ),
                options = listOf(
                    LocalizedText("ARYABHATA", "आर्यभट्ट (ARYABHATA)", "આર્યભટ્ટ (ARYABHATA)"),
                    LocalizedText("PARAM", "परम (PARAM)", "પરમ (PARAM)"),
                    LocalizedText("VIKRAM", "विक्रम (VIKRAM)", "વિક્રમ (VIKRAM)"),
                    LocalizedText("SHAKTI", "शक्ति (SHAKTI)", "શક્તિ (SHAKTI)")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "PARAM 8000 was built in 1991 by C-DAC under Dr. Vijay Bhatkar, initiating India's renowned PARAM supercomputing series.",
                    hi = "C-DAC द्वारा 1991 में विकसित 'परम' (PARAM 8000) भारत का पहला स्वदेशी सुपरकंप्यूटर था।",
                    gu = "C-DAC દ્વારા 1991માં તૈયાર કરાયેલ 'પરમ' (PARAM 8000) ભારતનું પ્રથમ સ્વદેશી સુપરકોમ્પ્યુટર હતું."
                )
            ),
            Question(
                id = "c2_q12",
                chapterId = 2,
                topicNumber = 4,
                questionNumber = 12,
                questionText = LocalizedText(
                    en = "What is a Hybrid Computer?",
                    hi = "हाइब्रिड कंप्यूटर (Hybrid Computer) क्या होता है?",
                    gu = "હાઇબ્રિડ કોમ્પ્યુટર (Hybrid Computer) શું હોય છે?"
                ),
                options = listOf(
                    LocalizedText("A computer running on both AC and DC electricity", "एक कंप्यूटर जो AC और DC दोनों बिजली पर चलता है", "એક કોમ્પ્યુટર જે AC અને DC બંને વીજળી પર ચાલે છે"),
                    LocalizedText("A computer combining the features of both Analog and Digital computers", "एक कंप्यूटर जो एनालॉग और डिजिटल दोनों कंप्यूटरों की विशेषताओं को जोड़ता है", "એનાલોગ અને ડિજિટલ બંને કોમ્પ્યુટરની વિશેષતાઓ ધરાવતું કોમ્પ્યુટર"),
                    LocalizedText("A computer made from recycled parts", "पुनर्चक्रित घटकों से बना कंप्यूटर", "રીસાઇકલ કરેલા ભાગોમાંથી બનેલું કોમ્પ્યુટર"),
                    LocalizedText("A laptop that doubles as a television", "एक लैपटॉप जो टीवी का भी काम करता है", "એક લેપટોપ જે ટીવી તરીકે પણ કામ કરે છે")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Hybrid computers accept continuous analog signals (such as blood pressure or fuel flow), convert them, and process them with digital precision (e.g., in ICU monitors and petrol pumps).",
                    hi = "हाइब्रिड कंप्यूटर एनालॉग (निरंतर सिग्नल) और डिजिटल (अंकगणितीय सटीकता) दोनों तकनीकों का मेल होता है, जैसे ICU मॉनिटर और पेट्रोल डिस्पेंसर में।",
                    gu = "હાઇબ્રિડ કોમ્પ્યુટર એનાલોગ (સતત સિગ્નલ) અને ડિજિટલ (ચોક્કસ ગણતરી) બંનેનું મિશ્રણ છે, દા.ત. હોસ્પિટલના ICU મોનિટર અને પેટ્રોલ પંપ."
                )
            ),

            // ==========================================
            // Topic 5: Basic Components of a Computer System (Q13 - Q15)
            // ==========================================
            Question(
                id = "c2_q13",
                chapterId = 2,
                topicNumber = 5,
                questionNumber = 13,
                questionText = LocalizedText(
                    en = "Which primary component serves as the central communications backbone connecting the CPU, RAM, and expansion slots?",
                    hi = "कौन सा मुख्य घटक CPU, RAM और विस्तार स्लॉट को जोड़ने वाले केंद्रीय संचार बैकबोन के रूप में कार्य करता है?",
                    gu = "કયો મુખ્ય ઘટક CPU, RAM અને વિસ્તરણ સ્લોટને જોડતી મુખ્ય સર્કિટ બેકબોન તરીકે કાર્ય કરે છે?"
                ),
                options = listOf(
                    LocalizedText("Motherboard", "मदरबोर्ड (Motherboard)", "મધરબોર્ડ (Motherboard)"),
                    LocalizedText("Hard Disk Drive", "हार्ड डिस्क ड्राइव", "હાર્ડ ડિસ્ક ડ્રાઇવ"),
                    LocalizedText("Cooling Heat Sink", "कूलिंग हीट सिंक", "કૂલિંગ હીટ સિંક"),
                    LocalizedText("Optical Drive", "ऑप्टिकल ड्राइव", "ઓપ્ટિકલ ડ્રાઇવ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "The Motherboard (system board) is the primary printed circuit board (PCB) that houses the CPU socket, RAM slots, chipset, and system buses.",
                    hi = "मदरबोर्ड मुख्य प्रिंटेड सर्किट बोर्ड (PCB) है जिस पर CPU, रैम, चिपसेट और विभिन्न पोर्ट स्थापित होते हैं।",
                    gu = "મધરબોર્ડ એ મુખ્ય સર્કિટ બોર્ડ (PCB) છે જેના પર CPU સોકેટ, રેમ સ્લોટ્સ, ચિપસેટ અને કનેક્ટર્સ જોડાયેલા હોય છે."
                )
            ),
            Question(
                id = "c2_q14",
                chapterId = 2,
                topicNumber = 5,
                questionNumber = 14,
                questionText = LocalizedText(
                    en = "What is the primary function of SMPS in a desktop computer cabinet?",
                    hi = "डेस्कटॉप कंप्यूटर कैबिनेट में SMPS का प्राथमिक कार्य क्या है?",
                    gu = "ડેસ્કટોપ કોમ્પ્યુટર કેબિનેટમાં SMPS નું પ્રાથમિક કાર્ય શું છે?"
                ),
                options = listOf(
                    LocalizedText("Converts AC mains voltage into regulated low-voltage DC for system circuits", "AC मुख्य वोल्टेज को सिस्टम सर्किट के लिए विनियमित कम-वोल्टेज DC में बदलना", "ઘરના AC વોલ્ટેજને સિસ્ટમના પાર્ટ્સ માટે જરૂરી DC વોલ્ટેજમાં રૂપાંતરિત કરવું"),
                    LocalizedText("Acts as an internet router", "इंटरनेट राउटर के रूप में कार्य करना", "ઇન્ટરનેટ રાઉટર તરીકે કામ કરવું"),
                    LocalizedText("Provides permanent audio output", "स्थायी ऑडियो आउटपुट प्रदान करना", "કાયમી ઓડિયો આઉટપુટ આપવું"),
                    LocalizedText("Performs floating-point calculations", "फ्लोटिंग-पॉइंट गणनाएं करना", "ફ્લોટિંગ પોઇન્ટ ગણતરીઓ કરવી")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "SMPS (Switched Mode Power Supply) converts 220V AC wall current into +3.3V, +5V, and +12V DC power required by computer components.",
                    hi = "SMPS (Switched Mode Power Supply) उच्च 220V AC विद्युत आपूर्ति को कंप्यूटर घटकों के लिए उपयुक्त +3.3V, +5V और +12V DC में परिवर्तित करता है।",
                    gu = "SMPS એ 220V AC પાવરને કોમ્પ્યુટરના વિવિધ ભાગો માટે જરૂરી +3.3V, +5V અને +12V DC પાવરમાં ફેરવે છે."
                )
            ),
            Question(
                id = "c2_q15",
                chapterId = 2,
                topicNumber = 5,
                questionNumber = 15,
                questionText = LocalizedText(
                    en = "In computer architecture, what is a 'System Bus'?",
                    hi = "कंप्यूटर आर्किटेक्चर में 'सिस्टम बस' (System Bus) किसे कहा जाता है?",
                    gu = "કોમ્પ્યુટર આર્કિટેક્ચરમાં 'સિસ્ટમ બસ' (System Bus) કોને કહેવાય છે?"
                ),
                options = listOf(
                    LocalizedText("A transport vehicle for IT technicians", "आईटी तकनीशियनों के लिए परिवहन वाहन", "આઇટી ટેકનિશિયનો માટેનું વાહન"),
                    LocalizedText("A set of parallel electrical pathways used to transmit data, addresses, and control signals", "डेटा, एड्रेस और नियंत्रण संकेतों को प्रेषित करने वाले समानांतर विद्युत मार्गों का समूह", "ડેટા, એડ્રેસ અને કંટ્રોલ સિગ્નલ વહન કરતા સમાંતર વાયરો/લાઇનોનો સમૂહ"),
                    LocalizedText("A specialized operating system kernel", "एक विशेष ऑपरेटिंग सिस्टम कर्नेल", "એક ખાસ ઓપરેટિંગ સિસ્ટમ કર્નલ"),
                    LocalizedText("A physical connector for printer cables only", "केवल प्रिंटर केबल के लिए एक भौतिक कनेक्टर", "માત્ર પ્રિન્ટર માટેનો કનેક્ટર")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "A bus is a collection of high-speed conductive wires divided into Data Bus, Address Bus, and Control Bus that transfers signals between motherboard components.",
                    hi = "सिस्टम बस मदरबोर्ड पर तांबे के सूक्ष्म ट्रैक का समूह होता है जो डेटा, मेमोरी एड्रेस और कंट्रोल सिग्नलों का त्वरित आदान-प्रदान करता है।",
                    gu = "સિસ્ટમ બસ એ વાયરિંગ પાથનો સમૂહ છે જે ડેટા બસ, એડ્રેસ બસ અને કંટ્રોલ બસ દ્વારા મધરબોર્ડ પર માહિતીનું વહન કરે છે."
                )
            ),

            // ==========================================
            // Topic 6: Input Devices (Q16 - Q18)
            // ==========================================
            Question(
                id = "c2_q16",
                chapterId = 2,
                topicNumber = 6,
                questionNumber = 16,
                questionText = LocalizedText(
                    en = "Which input technology is specifically used by banking institutions to process paper cheques rapidly?",
                    hi = "बैंकिंग संस्थानों द्वारा कागजी चेकों के तीव्र प्रसंस्करण के लिए किस विशेष इनपुट तकनीक का उपयोग किया जाता है?",
                    gu = "બેંકિંગ સંસ્થાઓ દ્વારા કાગળના ચેકનું ઝડપી પ્રોસેસિંગ કરવા માટે કઈ ઇનપુટ ટેકનોલોજી વપરાય છે?"
                ),
                options = listOf(
                    LocalizedText("MICR (Magnetic Ink Character Recognition)", "MICR (मैग्नेटिक इंक कैरेक्टर रिकॉग्निशन)", "MICR (મેગ્નેટિક ઇંક કેરેક્ટર રેકગ્નિશન)"),
                    LocalizedText("OMR (Optical Mark Recognition)", "OMR (ऑप्टिकल मार्क रिकॉग्निशन)", "OMR (ઓપ્ટિકલ માર્ક રેકગ્નિશન)"),
                    LocalizedText("OCR (Optical Character Recognition)", "OCR (ऑप्टिकल कैरेक्टर रिकॉग्निशन)", "OCR (ઓપ્ટિકલ કેરેક્ટર રેકગ્નિશન)"),
                    LocalizedText("Barcode Scanner", "बारकोड स्कैनर", "બારકોડ સ્કેનર")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "MICR reads the bottom line on bank cheques printed with magnetic iron oxide ink, verifying branch code and account numbers securely.",
                    hi = "MICR (Magnetic Ink Character Recognition) चेक के नीचे चुंबकीय स्याही से मुद्रित 9-अंकीय कोड को तीव्रता और सटीकता से पढ़ता है।",
                    gu = "MICR (મેગ્નેટિક ઇંક કેરેક્ટર રેકગ્નિશન) ચેકની નીચે ખાસ ચુંબકીય શાહીથી છાપેલા અક્ષરો વાંચવા માટે બેંકોમાં વપરાય છે."
                )
            ),
            Question(
                id = "c2_q17",
                chapterId = 2,
                topicNumber = 6,
                questionNumber = 17,
                questionText = LocalizedText(
                    en = "Which input device is typically used to evaluate multiple-choice objective test sheets?",
                    hi = "बहुविकल्पीय वस्तुनिष्ठ परीक्षा उत्तर-पत्रिकाओं (Answer Sheets) के मूल्यांकन के लिए किस इनपुट डिवाइस का उपयोग किया जाता है?",
                    gu = "સ્પર્ધાત્મક પરીક્ષાઓની MCQ ઉત્તરવહીઓ તપાસવા માટે કયા ઇનપુટ સાધનનો ઉપયોગ થાય છે?"
                ),
                options = listOf(
                    LocalizedText("OMR (Optical Mark Reader)", "OMR (ऑप्टिकल मार्क रीडर)", "OMR (ઓપ્ટિકલ માર્ક રીડર)"),
                    LocalizedText("Stylus Pen", "स्टाइलस पेन (Stylus)", "સ્ટાઈલસ પેન"),
                    LocalizedText("Trackball", "ट्रैकबॉल (Trackball)", "ટ્રેકબોલ"),
                    LocalizedText("Digitizer Tablet", "डिजिटाइज़र टैबलेट", "ડિજીટાઇઝર ટેબ્લેટ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "OMR detects darkened pencil or pen circles on standardized answer sheets by measuring reflected light patterns.",
                    hi = "OMR (Optical Mark Reader) परावर्तित प्रकाश की तीव्रता मापकर परीक्षा ओएमआर शीट पर काले किए गए गोलों को तुरंत पहचानता है।",
                    gu = "OMR (ઓપ્ટિકલ માર્ક રીડર) પેન્સિલ કે પેનથી ઘૂંટેલા કુંડાળા પર પ્રકાશ પાડીને સાચા ઉત્તરો ચકાસે છે."
                )
            ),
            Question(
                id = "c2_q18",
                chapterId = 2,
                topicNumber = 6,
                questionNumber = 18,
                questionText = LocalizedText(
                    en = "On a standard 104-key QWERTY keyboard, how many Function Keys (F-keys) are provided at the top row?",
                    hi = "एक मानक 104-कुंजी QWERTY कीबोर्ड की शीर्ष पंक्ति पर कितनी फंक्शन कुंजियाँ (Function Keys) होती हैं?",
                    gu = "પ્રમાણભૂત 104-કી ધરાવતા QWERTY કીબોર્ડમાં ટોચની હરોળમાં કેટલી ફંક્શન કીઝ (F-keys) આવેલી હોય છે?"
                ),
                options = listOf(
                    LocalizedText("10 (F1 to F10)", "10 (F1 से F10)", "10 (F1 થી F10)"),
                    LocalizedText("12 (F1 to F12)", "12 (F1 से F12)", "12 (F1 થી F12)"),
                    LocalizedText("15 (F1 to F15)", "15 (F1 से F15)", "15 (F1 થી F15)"),
                    LocalizedText("8 (F1 to F8)", "8 (F1 से F8)", "8 (F1 થી F8)")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Standard keyboards include exactly 12 Function Keys labeled F1 through F12, each performing context-sensitive shortcuts (e.g. F1 for Help).",
                    hi = "मानक कीबोर्ड पर F1 से लेकर F12 तक कुल 12 फंक्शन कुंजियाँ होती हैं, जिनका विभिन्न सॉफ्टवेयर में विशेष कार्यों के लिए उपयोग होता है (जैसे F1 हेल्प के लिए)।",
                    gu = "સ્ટાન્ડર્ડ કીબોર્ડમાં F1 થી F12 સુધીની કુલ 12 ફંક્શન કીઝ હોય છે, જે વિવિધ શોર્ટકટ કમાન્ડ માટે વપરાય છે."
                )
            ),

            // ==========================================
            // Topic 7: Output Devices (Q19 - Q21)
            // ==========================================
            Question(
                id = "c2_q19",
                chapterId = 2,
                topicNumber = 7,
                questionNumber = 19,
                questionText = LocalizedText(
                    en = "Which type of printer physically strikes an inked ribbon against paper and belongs to the 'Impact Printer' category?",
                    hi = "कौन सा प्रिंटर कागज पर स्याही लगे रिबन पर प्रहार करके छपाई करता है और 'इम्पैक्ट प्रिंटर' श्रेणी में आता है?",
                    gu = "કયો પ્રિન્ટર કાગળ પર શાહીવાળી રિબન પર હથોડી જેવો પ્રહાર કરીને છાપે છે અને 'ઇમ્પેક્ટ પ્રિન્ટર' ગણાય છે?"
                ),
                options = listOf(
                    LocalizedText("Laser Printer", "लेजर प्रिंटर (Laser)", "લેસર પ્રિન્ટર"),
                    LocalizedText("Dot Matrix Printer", "डॉट मैट्रिक्स प्रिंटर (Dot Matrix)", "ડોટ મેટ્રિક્સ પ્રિન્ટર"),
                    LocalizedText("Inkjet Printer", "इंकजेट प्रिंटर (Inkjet)", "ઇંકજેટ પ્રિન્ટર"),
                    LocalizedText("Thermal Printer", "थर्मल प्रिंटर (Thermal)", "થર્મલ પ્રિન્ટર")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Dot Matrix printers are impact printers using physical print-head pins striking an ink ribbon to create carbon copies.",
                    hi = "डॉट मैट्रिक्स प्रिंटर इम्पैक्ट श्रेणी का प्रिंटर है जिसमें छोटी पिनें स्याही वाले रिबन पर टकराकर कार्बन प्रतियां तैयार करने में सक्षम होती हैं।",
                    gu = "ડોટ મેટ્રિક્સ પ્રિન્ટર એ ઇમ્પેક્ટ પ્રિન્ટર છે જેમાં પિન રિબન પર અથડાઈને અક્ષરો બનાવે છે અને કાર્બન કોપી પણ કાઢી શકે છે."
                )
            ),
            Question(
                id = "c2_q20",
                chapterId = 2,
                topicNumber = 7,
                questionNumber = 20,
                questionText = LocalizedText(
                    en = "Which output device is used by architects and engineers to produce massive, high-precision vector engineering drawings and blueprints?",
                    hi = "वास्तुकारों और इंजीनियरों द्वारा बड़े आकार के उच्च-सटीक इंजीनियरिंग ब्लूप्रिंट और मानचित्र प्रिंट करने के लिए किस उपकरण का उपयोग किया जाता है?",
                    gu = "આર્કિટેક્ટ્સ અને એન્જિનિયરો દ્વારા મોટા કદના ચોક્કસ એન્જિનિયરિંગ નકશા અને બ્લૂપ્રિન્ટ છાપવા માટે કયું આઉટપુટ સાધન વપરાય છે?"
                ),
                options = listOf(
                    LocalizedText("Plotter", "प्लॉटर (Plotter)", "પ્લોટર (Plotter)"),
                    LocalizedText("Laser Printer", "लेजर प्रिंटर", "લેસર પ્રિન્ટર"),
                    LocalizedText("Monitor", "मॉनिटर", "મોનિટર"),
                    LocalizedText("Speaker", "स्पीकर", "સ્પીકર")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Plotters use automated pens to draw continuous line-based vector diagrams on large paper rolls for architectural blueprints and CAD designs.",
                    hi = "प्लॉटर (Plotter) एक विशेष वेक्टर प्रिंटिंग डिवाइस है जो बड़े इंजीनियरिंग ब्लूप्रिंट और विस्तृत सिविल नक्शों को उच्च परिशुद्धता के साथ खींचता है।",
                    gu = "પ્લોટર (Plotter) એક ખાસ આઉટપુટ સાધન છે જે મોટા કદના આર્કિટેક્ચરલ નકશા અને CAD ડ્રોઇંગ દોરવા માટે વપરાય છે."
                )
            ),
            Question(
                id = "c2_q21",
                chapterId = 2,
                topicNumber = 7,
                questionNumber = 21,
                questionText = LocalizedText(
                    en = "What is the smallest individual display unit (picture element) of a digital computer screen?",
                    hi = "डिजिटल कंप्यूटर स्क्रीन पर प्रदर्शित छवि की सबसे छोटी व्यक्तिगत इकाई (Picture Element) क्या कहलाती है?",
                    gu = "કોમ્પ્યુટર સ્ક્રીન પર ચિત્ર બનાવતો સૌથી નાનો બિંદુ (Picture Element) શું કહેવાય છે?"
                ),
                options = listOf(
                    LocalizedText("Pixel", "पिक्सेल (Pixel)", "પિક્સેલ (Pixel)"),
                    LocalizedText("Bit", "बिट (Bit)", "બીટ (Bit)"),
                    LocalizedText("Lumen", "ल्यूमेन (Lumen)", "લ્યુમેન (Lumen)"),
                    LocalizedText("Hertz", "हर्ट्ज़ (Hertz)", "હર્ટ્ઝ (Hertz)")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "A pixel (picture element) is the smallest addressable phosphor or LCD element on a display that illuminates with RGB colors.",
                    hi = "पिक्सेल (Pixel) स्क्रीन पर वह सूक्ष्मतम रंगीन बिंदु है जो मिलकर पूरे चित्र या पाठ का निर्माण करता है।",
                    gu = "પિક્સેલ (Pixel) એ સ્ક્રીન પરનો સૌથી નાનો રંગીન બિંદુ છે જેના સમૂહથી સમગ્ર ઈમેજ દેખાય છે."
                )
            ),

            // ==========================================
            // Topic 8: Central Processing Unit (CPU) (Q22 - Q24)
            // ==========================================
            Question(
                id = "c2_q22",
                chapterId = 2,
                topicNumber = 8,
                questionNumber = 22,
                questionText = LocalizedText(
                    en = "Which internal section of the CPU performs addition, subtraction, AND, OR, and comparison operations?",
                    hi = "CPU का कौन सा आंतरिक भाग जोड़, घटाव, गुणा, भाग और तार्किक तुलना (AND, OR) का कार्य करता है?",
                    gu = "CPU નો કયો આંતરિક ભાગ સરવાળા, બાદબાકી, ગુણાકાર, ભાગાકાર અને તાર્કિક સરખામણીઓ કરે છે?"
                ),
                options = listOf(
                    LocalizedText("Control Unit (CU)", "कंट्रोल यूनिट (CU)", "કંટ્રોલ યુનિટ (CU)"),
                    LocalizedText("Arithmetic Logic Unit (ALU)", "अरिथमेटिक लॉजिक यूनिट (ALU)", "એરિથમેટિક લોજિક યુનિટ (ALU)"),
                    LocalizedText("Cache Memory", "कैश मेमोरी", "કેશ મેમરી"),
                    LocalizedText("BIOS Chip", "बायोस चिप", "BIOS ચિપ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "The ALU (Arithmetic Logic Unit) executes all mathematical calculations (+, -, *, /) and boolean logic evaluations (<, >, ==, AND, OR).",
                    hi = "ALU (Arithmetic Logic Unit) सभी अंकगणितीय गणनाओं और तार्किक निर्णयों को इलेक्ट्रॉनिक रूप से क्रियान्वित करता है।",
                    gu = "ALU (Arithmetic Logic Unit) કોમ્પ્યુટરની તમામ ગણતરીઓ અને તાર્કિક સરખામણીઓ સંપન્ન કરે છે."
                )
            ),
            Question(
                id = "c2_q23",
                chapterId = 2,
                topicNumber = 8,
                questionNumber = 23,
                questionText = LocalizedText(
                    en = "What are the four sequential steps that make up the CPU Machine Cycle?",
                    hi = "CPU मशीन चक्र (Machine Cycle) का सही क्रम क्या है?",
                    gu = "CPU મશીન સાયકલ (Machine Cycle) ના સાચા ચાર ક્રમિક પગલાં કયા છે?"
                ),
                options = listOf(
                    LocalizedText("Fetch -> Decode -> Execute -> Store", "फ़ेच -> डिकोड -> एक्ज़ीक्यूट -> स्टोर (Fetch-Decode-Execute-Store)", "ફેચ -> ડીકોડ -> એક્ઝિક્યુટ -> સ્ટોર (Fetch-Decode-Execute-Store)"),
                    LocalizedText("Compile -> Link -> Run -> Save", "कंपाइल -> लिंक -> रन -> सेव", "કમ્પાઈલ -> લિંક -> રન -> સેવ"),
                    LocalizedText("Input -> Print -> Scan -> Close", "इनपुट -> प्रिंट -> स्कैन -> क्लोज़", "ઇનપુટ -> પ્રિન્ટ -> સ્કેન -> ક્લોઝ"),
                    LocalizedText("Boot -> Load -> Edit -> Shutdown", "बूट -> लोड -> एडिट -> शटडाउन", "બૂટ -> લોડ -> એડિટ -> શટડાઉન")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "The CPU cycle perpetually runs: Fetch instruction from RAM -> Decode instruction in CU -> Execute in ALU -> Store output to register/RAM.",
                    hi = "CPU चक्र के चार चरण होते हैं: 1. RAM से निर्देश लाना (Fetch), 2. निर्देश समझना (Decode), 3. ALU में चलाना (Execute), 4. परिणाम सहेजना (Store)।",
                    gu = "CPU સાયકલમાં 4 ક્રમ હોય છે: રેમમાંથી સૂચના મેળવવી (Fetch), સમજવી (Decode), ચલાવવી (Execute) અને પરિણામ સાચવવું (Store)."
                )
            ),
            Question(
                id = "c2_q24",
                chapterId = 2,
                topicNumber = 8,
                questionNumber = 24,
                questionText = LocalizedText(
                    en = "What are the ultra-fast, temporary storage locations situated directly inside the CPU called?",
                    hi = "CPU के ठीक अंदर स्थित अत्यंत तीव्र गति वाले अस्थायी स्टोरेज स्थानों को क्या कहा जाता है?",
                    gu = "CPU ની અંદર જ આવેલા અતિશય ઝડપી કામચલાઉ સંગ્રહ સ્થાનોને શું કહેવાય છે?"
                ),
                options = listOf(
                    LocalizedText("Registers", "रजिस्टर्स (Registers)", "રજીસ્ટર્સ (Registers)"),
                    LocalizedText("Hard Drives", "हार्ड ड्राइव", "હાર્ડ ડ્રાઇવ"),
                    LocalizedText("Flash ROM", "फ्लैश रोम", "ફ્લેશ રોમ"),
                    LocalizedText("DRAM chips", "DRAM चिप्स", "DRAM ચિપ્સ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Registers are tiny, internal CPU storage cells (such as the Accumulator, Program Counter, and Instruction Register) that operate at CPU clock speeds.",
                    hi = "रजिस्टर्स (Registers) CPU के आंतरिक मेमोरी सेल होते हैं जो क्लॉक स्पीड पर काम करते हुए गणना के दौरान डेटा को तुरंत थामते हैं।",
                    gu = "રજીસ્ટર્સ (Registers) CPU ની અંદર સ્થિત સૌથી ઝડપી સ્ટોરેજ એકમો છે જે પ્રોસેસિંગ દરમિયાન ડેટાને તત્કાલ સંભાળે છે."
                )
            ),

            // ==========================================
            // Topic 9: Computer Memory – Primary and Secondary (Q25 - Q27)
            // ==========================================
            Question(
                id = "c2_q25",
                chapterId = 2,
                topicNumber = 9,
                questionNumber = 25,
                questionText = LocalizedText(
                    en = "Why is RAM (Random Access Memory) termed as 'Volatile' memory?",
                    hi = "RAM (रैंडम एक्सेस मेमोरी) को 'अस्थिर' (Volatile) मेमोरी क्यों कहा जाता है?",
                    gu = "RAM (Random Access Memory) ને 'અસ્થિર' (Volatile) મેમરી શા માટે કહેવામાં આવે છે?"
                ),
                options = listOf(
                    LocalizedText("Because it can only store music files", "क्योंकि यह केवल संगीत फ़ाइलें संग्रहीत कर सकती है", "કારણ કે તે માત્ર ઓડિયો ફાઇલ સંગ્રહી શકે છે"),
                    LocalizedText("Because its contents are completely lost when electrical power is switched off", "क्योंकि बिजली बंद होते ही इसमें संग्रहित सारा डेटा नष्ट हो जाता है", "કારણ કે પાવર બંધ થતાં જ તેમાં રહેલો તમામ ડેટા ભૂંસાઈ જાય છે"),
                    LocalizedText("Because it physically changes shape", "क्योंकि यह भौतिक रूप से आकार बदलती है", "કારણ કે તેનો ભૌતિક આકાર બદલાય છે"),
                    LocalizedText("Because it operates without electrical power", "क्योंकि यह बिना बिजली के काम करती है", "કારણ કે તે વીજળી વગર કામ કરે છે")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "RAM requires continuous electrical refresh to preserve data bits; as soon as power is cut off, all volatile data disappears.",
                    hi = "RAM एक वोलेटाइल (अस्थिर) मेमोरी है, जिसका अर्थ है कि कंप्यूटर बंद होते ही इसमें मौजूद सभी चल रहे प्रोग्राम और अस्थायी डेटा मिट जाते हैं।",
                    gu = "RAM વોલેટાઇલ મેમરી છે, એટલે કે પાવર સપ્લાય બંધ થતાં જ તેમાં ચાલતો તમામ ડેટા નાશ પામે છે."
                )
            ),
            Question(
                id = "c2_q26",
                chapterId = 2,
                topicNumber = 9,
                questionNumber = 26,
                questionText = LocalizedText(
                    en = "Which type of memory acts as a high-speed buffer between the ultra-fast CPU and slower system RAM?",
                    hi = "कौन सी मेमोरी अत्यधिक तेज़ CPU और अपेक्षाकृत धीमी सिस्टम RAM के बीच हाई-स्पीड बफर के रूप में कार्य करती है?",
                    gu = "કઈ મેમરી અતિ ઝડપી CPU અને ધીમી સિસ્ટમ RAM વચ્ચે હાઇ-સ્પીડ બફર તરીકે કામ કરે છે?"
                ),
                options = listOf(
                    LocalizedText("Cache Memory", "कैश मेमोरी (Cache Memory)", "કેશ મેમરી (Cache Memory)"),
                    LocalizedText("Virtual Memory on Hard Disk", "हार्ड डिस्क पर वर्चुअल मेमोरी", "હાર્ડ ડિસ્ક પર વર્ચ્યુઅલ મેમરી"),
                    LocalizedText("CD-ROM", "सीडी-रोम (CD-ROM)", "સીડી-રોમ"),
                    LocalizedText("Magnetic Tape", "मैग्नेटिक टेप", "મેગ્નેટિક ટેપ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Cache memory (L1, L2, L3 SRAM) stores frequently accessed instructions right next to CPU execution cores to prevent memory bus bottlenecks.",
                    hi = "कैश मेमोरी (L1, L2, L3) CPU और मुख्य रैम के बीच एक अति-तीव्र बफर होती है जो बार-बार इस्तेमाल होने वाले डेटा को तुरंत उपलब्ध कराती है।",
                    gu = "કેશ મેમરી (Cache Memory) એ CPU અને RAM વચ્ચેનો સૌથી ઝડપી બ્રિજ છે જે વારંવાર વપરાતી સૂચનાઓ સંગ્રહીને ઝડપ વધારે છે."
                )
            ),
            Question(
                id = "c2_q27",
                chapterId = 2,
                topicNumber = 9,
                questionNumber = 27,
                questionText = LocalizedText(
                    en = "Where is the fundamental startup program (BIOS / UEFI) permanently stored on the motherboard?",
                    hi = "कंप्यूटर का बुनियादी स्टार्टअप प्रोग्राम (BIOS / UEFI) मदरबोर्ड पर स्थायी रूप से कहाँ संग्रहीत होता है?",
                    gu = "કોમ્પ્યુટરનો મૂળભૂત સ્ટાર્ટઅપ પ્રોગ્રામ (BIOS / UEFI) મધરબોર્ડ પર ક્યાં કાયમી ધોરણે સંગ્રહાયેલો હોય છે?"
                ),
                options = listOf(
                    LocalizedText("ROM (Read Only Memory)", "ROM (रीड ओनली मेमोरी चिप)", "ROM (રીડ ઓન્લી મેમરી)"),
                    LocalizedText("DRAM Modules", "DRAM मॉड्यूल में", "DRAM મોડ્યુલમાં"),
                    LocalizedText("In the cooling fan circuit", "कूलिंग फैन सर्किट में", "કૂલિંગ ફેન સર્કિટમાં"),
                    LocalizedText("In printer cable buffer", "प्रिंटर केबल बफर में", "પ્રિન્ટર કેબલ બફરમાં")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "ROM (Read Only Memory) is non-volatile; manufacturer firmware such as BIOS/UEFI is written into ROM chips to perform Power-On Self-Test (POST).",
                    hi = "ROM (Read Only Memory) गैर-वाष्पशील (Non-volatile) होती है, जिसमें कंप्यूटर का बेसिक इनपुट आउटपुट सिस्टम (BIOS/UEFI) स्थायी रूप से सुरक्षित रहता है।",
                    gu = "ROM (Read Only Memory) નોન-વોલેટાઇલ છે, જેમાં કોમ્પ્યુટર શરૂ કરવાનો BIOS/UEFI પ્રોગ્રામ કાયમ માટે સાચવવામાં આવે છે."
                )
            ),

            // ==========================================
            // Topic 10: Storage Devices and Storage Units (Q28 - Q30)
            // ==========================================
            Question(
                id = "c2_q28",
                chapterId = 2,
                topicNumber = 10,
                questionNumber = 28,
                questionText = LocalizedText(
                    en = "How many Bytes are there in exactly One Kilobyte (1 KB) in standard binary computing?",
                    hi = "मानक बाइनरी कंप्यूटिंग में ठीक एक किलोबाइट (1 KB) में कितने बाइट्स होते हैं?",
                    gu = "બાઇનરી કોમ્પ્યુટિંગ મુજબ બરાબર એક કિલોબાઇટ (1 KB) માં કેટલા બાઇટ્સ હોય છે?"
                ),
                options = listOf(
                    LocalizedText("1000 Bytes", "1000 बाइट्स", "1000 બાઇટ્સ"),
                    LocalizedText("1024 Bytes", "1024 बाइट्स (2^10 Bytes)", "1024 બાઇટ્સ (2^10 Bytes)"),
                    LocalizedText("512 Bytes", "512 बाइट्स", "512 બાઇટ્સ"),
                    LocalizedText("1048576 Bytes", "1048576 बाइट्स", "1048576 બાઇટ્સ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "In binary computing, 1 KB = 2^10 Bytes = 1024 Bytes. A Nibble is 4 bits, and 1 Byte is 8 bits.",
                    hi = "कंप्यूटर बाइनरी 2 की घात पर चलता है, इसलिए 1 KB = 2^10 = 1024 बाइट्स होते हैं (1 बाइट = 8 बिट्स)।",
                    gu = "કોમ્પ્યુટર બાઈનરી સિસ્ટમ પર કાર્ય કરે છે, તેથી 1 KB = 2^10 = 1024 બાઈટ્સ થાય છે."
                )
            ),
            Question(
                id = "c2_q29",
                chapterId = 2,
                topicNumber = 10,
                questionNumber = 29,
                questionText = LocalizedText(
                    en = "Why is a Solid State Drive (SSD) significantly faster and more durable than a traditional Hard Disk Drive (HDD)?",
                    hi = "सॉलिड स्टेट ड्राइव (SSD) पारंपरिक हार्ड डिस्क ड्राइव (HDD) की तुलना में अधिक तेज़ और टिकाऊ क्यों है?",
                    gu = "સોલિડ સ્ટેટ ડ્રાઇવ (SSD) પરંપરાગત હાર્ડ ડિસ્ક ડ્રાઇવ (HDD) કરતાં શા માટે વધુ ઝડપી અને ટકાઉ છે?"
                ),
                options = listOf(
                    LocalizedText("It has spinning magnetic aluminum platters", "इसमें घूमने वाले चुंबकीय एल्यूमीनियम प्लैटर होते हैं", "તેમાં ફરતી ચુંબકીય પ્લેટો હોય છે"),
                    LocalizedText("It uses flash NAND semiconductor memory with zero moving mechanical parts", "यह बिना किसी घूमने वाले यांत्रिक भाग के फ्लैश NAND मेमोरी चिप्स का उपयोग करती है", "તેમાં કોઈ ફરતો યાંત્રિક ભાગ નથી અને ફ્લેશ NAND મેમરી ચિપ વપરાય છે"),
                    LocalizedText("It runs entirely on laser beam projection", "यह पूरी तरह से लेजर बीम पर चलती है", "તે લેસર કિરણો પર ચાલે છે"),
                    LocalizedText("It is made of liquid crystals", "यह लिक्विड क्रिस्टल से बनी होती है", "તે લિક્વિડ ક્રિસ્ટલની બનેલી છે")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "SSDs contain solid-state NAND flash chips with electronic read/write pathways, eliminating read/write head latency and mechanical wear and tear.",
                    hi = "SSD में कोई भी घूमने वाला यांत्रिक पुर्जा नहीं होता, बल्कि यह सेमीकंडक्टर फ्लैश मेमोरी चिप्स का उपयोग करती है जिससे डेटा तुरंत लोड होता है।",
                    gu = "SSD માં કોઈ ફરતો ભાગ હોતો નથી પરંતુ ફ્લેશ ચિપ્સ હોય છે, તેથી તે વધુ ઝડપી, ટકાઉ અને વીજળીની ઓછી ખપત કરે છે."
                )
            ),
            Question(
                id = "c2_q30",
                chapterId = 2,
                topicNumber = 10,
                questionNumber = 30,
                questionText = LocalizedText(
                    en = "What is the typical storage capacity of a standard single-layer DVD (Digital Versatile Disc)?",
                    hi = "एक मानक सिंगल-लेयर डीवीडी (DVD) की सामान्य डेटा भंडारण क्षमता कितनी होती है?",
                    gu = "એક પ્રમાણભૂત સિંગલ-લેયર DVD (Digital Versatile Disc) ની ડેટા સંગ્રહ ક્ષમતા સામાન્ય રીતે કેટલી હોય છે?"
                ),
                options = listOf(
                    LocalizedText("700 MB", "700 MB (सीडी की क्षमता)", "700 MB (CD ની ક્ષમતા)"),
                    LocalizedText("4.7 GB", "4.7 GB (डीवीडी की मानक क्षमता)", "4.7 GB (DVD ની ક્ષમતા)"),
                    LocalizedText("25 GB", "25 GB (ब्लू-रे क्षमता)", "25 GB (બ્લુ-રે ક્ષમતા)"),
                    LocalizedText("1 TB", "1 TB", "1 TB")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "A standard single-layer DVD holds 4.7 GB of data, compared to ~700 MB for a CD-ROM and 25 GB for a single-layer Blu-ray disc.",
                    hi = "मानक सिंगल-लेयर डीवीडी की क्षमता 4.7 GB होती है (जबकि सामान्य सीडी की 700 MB और ब्लू-रे डिस्क की 25 GB होती है)।",
                    gu = "સ્ટાન્ડર્ડ સિંગલ-લેયર ડીવીડીની ક્ષમતા 4.7 GB હોય છે (જ્યારે સીડી 700 MB અને બ્લુ-રે 25 GB હોય છે)."
                )
            ),

            // ==========================================
            // Topic 11: Computer Hardware and Software (Q31 - Q33)
            // ==========================================
            Question(
                id = "c2_q31",
                chapterId = 2,
                topicNumber = 11,
                questionNumber = 31,
                questionText = LocalizedText(
                    en = "Which of the following describes 'Hardware'?",
                    hi = "निम्नलिखित में से कौन 'हार्डवेयर' (Hardware) का सही वर्णन करता है?",
                    gu = "નીચેનામાંથી કયું વર્ણન 'હાર્ડવેર' (Hardware) નું સાચું વર્ણન કરે છે?"
                ),
                options = listOf(
                    LocalizedText("Physical, tangible electronic and mechanical parts that you can see and touch", "भौतिक इलेक्ट्रॉनिक और यांत्रिक घटक जिन्हें देखा और छुआ जा सकता है", "ભૌતિક ઇલેક્ટ્રોનિક અને યાંત્રિક ભાગો જેને જોઈ અને સ્પર્શી શકાય છે"),
                    LocalizedText("A set of programmed digital instructions written in Python", "पायथन में लिखे गए प्रोग्राम निर्देशों का समूह", "પાયથોનમાં લખેલા પ્રોગ્રામ્સનો સમૂહ"),
                    LocalizedText("A computer virus sent via email", "ईमेल से भेजा गया कंप्यूटर वायरस", "ઇમેઇલ દ્વારા મોકલેલો વાયરસ"),
                    LocalizedText("An internet website layout", "एक इंटरनेट वेबसाइट लेआउट", "એક ઇન્ટરનેટ વેબસાઇટ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Hardware consists of the tangible physical machinery—cables, chips, monitor, keyboard, motherboard, and enclosures.",
                    hi = "हार्डवेयर कंप्यूटर के सभी भौतिक और दृश्य पुर्जे होते हैं जिन्हें हम छू सकते हैं, जैसे कीबोर्ड, मॉनिटर, सीपीयू और मदरबोर्ड।",
                    gu = "હાર્ડવેર એટલે કોમ્પ્યુટરના તમામ ભૌતિક ભાગો જેને આપણે અડી શકીએ છીએ, જેમ કે કીબોર્ડ, માઉસ, મોનિટર, મધરબોર્ડ."
                )
            ),
            Question(
                id = "c2_q32",
                chapterId = 2,
                topicNumber = 11,
                questionNumber = 32,
                questionText = LocalizedText(
                    en = "What is 'Software' in computer terminology?",
                    hi = "कंप्यूटर शब्दावली में 'सॉफ्टवेयर' (Software) क्या होता है?",
                    gu = "કોમ્પ્યુટર પરિભાષામાં 'સોફ્ટવેર' (Software) શું છે?"
                ),
                options = listOf(
                    LocalizedText("Soft rubber padding placed beneath keyboard", "कीबोर्ड के नीचे लगाई जाने वाली मुलायम रबर पैडिंग", "કીબોર્ડ નીચે મૂકવામાં આવતી સોફ્ટ રબર પેડ"),
                    LocalizedText("A collection of instructions, data, and programs that tell computer hardware what tasks to perform", "निर्देशों, डेटा और प्रोग्रामों का एक संग्रह जो हार्डवेयर को बताता है कि क्या कार्य करना है", "સૂચનાઓ, ડેટા અને પ્રોગ્રામ્સનો સમૂહ જે હાર્ડવેરને શું કરવું તે જણાવે છે"),
                    LocalizedText("The plastic coating on electrical cables", "बिजली के तारों पर प्लास्टिक की परत", "વાયરો પરનું પ્લાસ્ટિક કવર"),
                    LocalizedText("A paper user guide manual", "कागजी उपयोगकर्ता निर्देश पुस्तिका", "કાગળનું યુઝર મેન્યુઅલ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Software is the intangible set of instructions and logic that commands physical hardware components how to process data and yield results.",
                    hi = "सॉफ्टवेयर कंप्यूटर कोड और प्रोग्रामों का समूह होता है जो हार्डवेयर को निर्देशित करता है कि डेटा पर क्या प्रक्रिया करनी है।",
                    gu = "સોફ્ટવેર એ પ્રોગ્રામ્સ અને સૂચનાઓનો સમૂહ છે જે હાર્ડવેર પાસે ચોક્કસ કામગીરી કરાવે છે."
                )
            ),
            Question(
                id = "c2_q33",
                chapterId = 2,
                topicNumber = 11,
                questionNumber = 33,
                questionText = LocalizedText(
                    en = "What is 'Firmware'?",
                    hi = "'फर्मवेयर' (Firmware) किसे कहा जाता है?",
                    gu = "'ફર્મવેર' (Firmware) કોને કહેવામાં આવે છે?"
                ),
                options = listOf(
                    LocalizedText("Permanent software pre-programmed directly onto a hardware memory chip (such as ROM)", "हार्डवेयर मेमोरी चिप (जैसे ROM) में स्थायी रूप से संचित सॉफ्टवेयर कोड", "હાર્ડવેર મેમરી ચિપ (જેમ કે ROM) માં કાયમી રીતે સંગ્રહાયેલ સોફ્ટવેર"),
                    LocalizedText("A temporary word processing document", "एक अस्थायी वर्ड प्रोसेसिंग दस्तावेज़", "કામચલાઉ વર્ડ દસ્તાવેજ"),
                    LocalizedText("An application downloaded from social media", "सोशल मीडिया से डाउनलोड किया गया ऐप", "સોશિયલ મીડિયા પરથી ડાઉનલોડ કરેલી એપ"),
                    LocalizedText("Computer company legal policy", "कंप्यूटर कंपनी की कानूनी नीति", "કંપનીની કાનૂની નીતિ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Firmware is low-level software permanently etched into non-volatile hardware (ROM/Flash memory) that manages hardware devices (e.g., BIOS, router firmware).",
                    hi = "फर्मवेयर हार्डवेयर चिप (ROM) में स्थायी रूप से सन्निहित सॉफ्टवेयर होता है जो उपकरण को सीधे नियंत्रित करता है (जैसे BIOS या प्रिंटर फर्मवेयर)।",
                    gu = "ફર્મવેર એ હાર્ડવેર ચિપમાં કાયમ માટે લખાયેલો સોફ્ટવેર છે જે સાધનને સીધું નિયંત્રિત કરે છે (જેમ કે BIOS)."
                )
            ),

            // ==========================================
            // Topic 12: System Software and Application Software (Q34 - Q36)
            // ==========================================
            Question(
                id = "c2_q34",
                chapterId = 2,
                topicNumber = 12,
                questionNumber = 34,
                questionText = LocalizedText(
                    en = "Which of the following is an example of System Software?",
                    hi = "निम्नलिखित में से कौन सा सिस्टम सॉफ्टवेयर (System Software) का एक उदाहरण है?",
                    gu = "નીચેનામાંથી કયું સિસ્ટમ સોફ્ટવેર (System Software) નું ઉદાહરણ છે?"
                ),
                options = listOf(
                    LocalizedText("Operating System (e.g. Windows, Linux)", "ऑपरेटिंग सिस्टम (जैसे Windows, Linux)", "ઓપરેટિંગ સિસ્ટમ (જેમ કે Windows, Linux)"),
                    LocalizedText("Tally Prime Accounting", "टैली प्राइम अकाउंटिंग सॉफ्टवेयर", "ટેલી પ્રાઇમ એકાઉન્ટિંગ સોફ્ટવેર"),
                    LocalizedText("Adobe Photoshop", "एडोब फोटोशॉप (Adobe Photoshop)", "એડોબ ફોટોશોપ"),
                    LocalizedText("Google Chrome Browser", "गूगल क्रोम वेब ब्राउज़र", "ગૂગલ ક્રોમ વેબ બ્રાઉઝર")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "System software controls basic computer operations and coordinates hardware; Operating Systems, device drivers, and system utilities are core system software.",
                    hi = "सिस्टम सॉफ्टवेयर कंप्यूटर हार्डवेयर और संसाधनों का प्रबंधन करता है; ऑपरेटिंग सिस्टम (Windows, Linux) सिस्टम सॉफ्टवेयर का सर्वोत्तम उदाहरण है।",
                    gu = "સિસ્ટમ સોફ્ટવેર હાર્ડવેર અને સિસ્ટમ રિસોર્સિસનું સંચાલન કરે છે; ઓપરેટિંગ સિસ્ટમ તેનું મુખ્ય ઉદાહરણ છે."
                )
            ),
            Question(
                id = "c2_q35",
                chapterId = 2,
                topicNumber = 12,
                questionNumber = 35,
                questionText = LocalizedText(
                    en = "What is the primary role of a 'Compiler' in software development?",
                    hi = "सॉफ्टवेयर विकास में 'कंपाइलर' (Compiler) की प्राथमिक भूमिका क्या होती है?",
                    gu = "સોફ્ટવેર ડેવલપમેન્ટમાં 'કમ્પાઇલર' (Compiler) ની મુખ્ય ભૂમિકા શું છે?"
                ),
                options = listOf(
                    LocalizedText("Translates entire high-level source code into machine code in a single comprehensive pass", "पूरे उच्च-स्तरीय स्रोत कोड (Source Code) को एक बार में मशीन कोड में अनुवादित करना", "સમગ્ર હાઇ-લેવલ સોર્સ કોડને એક જ વખતમાં મશીન કોડમાં અનુવાદિત કરવો"),
                    LocalizedText("Deletes unused files from hard drive", "हार्ड ड्राइव से अप्रयुक्त फ़ाइलों को हटाना", "નકામી ફાઇલો ડીલીટ કરવી"),
                    LocalizedText("Transmits email over internet", "इंटरनेट पर ईमेल भेजना", "ઇન્ટરનેટ પર ઇમેઇલ મોકલવી"),
                    LocalizedText("Prints papers on dot matrix printer", "डॉट मैट्रिक्स प्रिंटर पर कागज प्रिंट करना", "કાગળ પ્રિન્ટ કરવો")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "A Compiler reads the entire high-level program (C, C++, etc.) and translates it into executable machine code, producing a list of syntax errors if present.",
                    hi = "कंपाइलर उच्च-स्तरीय भाषा (जैसे C, C++) में लिखे पूरे प्रोग्राम को एक ही बार में मशीन भाषा (0 और 1) में अनुवादित करता है।",
                    gu = "કમ્પાઇલર હાઇ-લેવલ ભાષાના સમગ્ર કોડને એક જ વખતમાં મશીન લેંગ્વેજમાં રૂપાંતરિત કરે છે."
                )
            ),
            Question(
                id = "c2_q36",
                chapterId = 2,
                topicNumber = 12,
                questionNumber = 36,
                questionText = LocalizedText(
                    en = "How does an 'Interpreter' differ from a 'Compiler'?",
                    hi = "'इंटरप्रेटर' (Interpreter) 'कंपाइलर' से किस प्रकार भिन्न होता है?",
                    gu = "'ઇન્ટરપ્રિટર' (Interpreter) 'કમ્પાઇલર' કરતાં કેવી રીતે અલગ પડે છે?"
                ),
                options = listOf(
                    LocalizedText("An Interpreter translates and executes code line-by-line", "इंटरप्रेटर स्रोत कोड को एक-एक पंक्ति करके (line-by-line) अनुवादित और चलाता है", "ઇન્ટરપ્રિટર સોર્સ કોડનું લાઇન-બાય-લાઇન ભાષાંતર કરી ચલાવે છે"),
                    LocalizedText("An Interpreter requires no CPU", "इंटरप्रेटर को CPU की आवश्यकता नहीं होती", "ઇન્ટરપ્રિટરને CPU ની જરૂર નથી"),
                    LocalizedText("An Interpreter only works on analog printers", "इंटरप्रेटर केवल एनालॉग प्रिंटर पर काम करता है", "ઇન્ટરપ્રિટર માત્ર એનાલોગ પ્રિન્ટર પર ચાલે છે"),
                    LocalizedText("An Interpreter permanently destroys code", "इंटरप्रेटर कोड को स्थायी रूप से नष्ट कर देता है", "ઇન્ટરપ્રિટર કોડ નાશ કરી નાખે છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "An Interpreter translates and executes one statement at a time (like in Python or JavaScript), stopping immediately when it encounters an error.",
                    hi = "इंटरप्रेटर प्रोग्राम को एक-एक लाइन करके प्रोसेस करता है और जहाँ त्रुटि मिलती है तुरंत वहीं रुक जाता है (जैसे Python में)।",
                    gu = "ઇન્ટરપ્રિટર પ્રોગ્રામની એક-એક લાઇન વાંચીને અનુવાદ કરે છે અને ભૂલ આવતાં તરત જ અટકી જાય છે (દા.ત. Python)."
                )
            ),

            // ==========================================
            // Topic 13: Operating Systems – Basic Concepts (Q37 - Q39)
            // ==========================================
            Question(
                id = "c2_q37",
                chapterId = 2,
                topicNumber = 13,
                questionNumber = 37,
                questionText = LocalizedText(
                    en = "What is the primary purpose of an Operating System (OS)?",
                    hi = "ऑपरेटिंग सिस्टम (OS) का मुख्य उद्देश्य क्या होता है?",
                    gu = "ઓપરેટિંગ સિસ્ટમ (OS) નો મુખ્ય ઉદ્દેશ્ય શું છે?"
                ),
                options = listOf(
                    LocalizedText("To act as an intermediary interface between computer hardware and the user / applications", "कंप्यूटर हार्डवेयर और उपयोगकर्ता/अनुप्रयोगों के बीच एक मध्यस्थ इंटरफेस के रूप में कार्य करना", "કોમ્પ્યુટર હાર્ડવેર અને યુઝર/સોફ્ટવેર વચ્ચે મધ્યસ્થી ઇન્ટરફેસ પૂરું પાડવું"),
                    LocalizedText("To clean dust inside the CPU cabinet", "CPU कैबिनेट के अंदर की धूल साफ करना", "CPU કેબિનેટની ધૂળ સાફ કરવી"),
                    LocalizedText("To connect monitor directly to electricity wall socket", "मॉनिटर को सीधे दीवार सॉकेट से जोड़ना", "મોનિટરને પાવર સોકેટ સાથે જોડવું"),
                    LocalizedText("To manufacture silicon microchips", "सिलिकॉन माइक्रोचिप्स का निर्माण करना", "સિલિકોન ચિપ્સ બનાવવી")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "The Operating System manages hardware resources (CPU scheduling, memory allocation, files, I/O devices) and presents a user-friendly interface.",
                    hi = "ऑपरेटिंग सिस्टम कंप्यूटर हार्डवेयर और उपयोगकर्ता के बीच एक सेतु की तरह काम करता है और मेमोरी, फाइलों और इनपुट-आउटपुट उपकरणों का समन्वय करता है।",
                    gu = "ઓપરેટિંગ સિસ્ટમ યુઝર અને હાર્ડવેર વચ્ચે સેતુરૂપ બની મેમરી, પ્રોસેસર અને ફાઈલોનું યોગ્ય સંચાલન કરે છે."
                )
            ),
            Question(
                id = "c2_q38",
                chapterId = 2,
                topicNumber = 13,
                questionNumber = 38,
                questionText = LocalizedText(
                    en = "Which type of user interface allows users to interact using visual icons, windows, menus, and mouse pointers?",
                    hi = "कौन सा यूजर इंटरफेस उपयोगकर्ताओं को विज़ुअल आइकन, विंडो, मेनू और माउस पॉइंटर के माध्यम से बातचीत करने की अनुमति देता है?",
                    gu = "કયો યુઝર ઇન્ટરફેસ વપરાશકર્તાને આઇકોન, વિન્ડો, મેનુ અને માઉસ પોઇન્ટર દ્વારા કોમ્પ્યુટર ચલાવવાની સુવિધા આપે છે?"
                ),
                options = listOf(
                    LocalizedText("GUI (Graphical User Interface)", "GUI (ग्राफिकल यूजर इंटरफेस)", "GUI (ગ્રાફિકલ યુઝર ઇન્ટરફેસ)"),
                    LocalizedText("CLI (Command Line Interface)", "CLI (कमांड लाइन इंटरफेस)", "CLI (કમાન્ડ લાઇન ઇન્ટરફેસ)"),
                    LocalizedText("Binary Punch Interface", "बाइनरी पंच इंटरफेस", "બાઇનરી પંચ ઇન્ટરફેસ"),
                    LocalizedText("Assembly Terminal", "असेंबली टर्मिनल", "એસેમ્બલી ટર્મિનલ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "GUI (Graphical User Interface), used in Windows, Android, and macOS, utilizes WIMP (Windows, Icons, Menus, Pointers) for intuitive operation.",
                    hi = "GUI (Graphical User Interface) में उपयोगकर्ता ग्राफिकल आइकन और माउस पॉइंटर द्वारा सरलता से कार्य कर सकते हैं (जैसे Windows और Android)।",
                    gu = "GUI (ગ્રાફિકલ યુઝર ઇન્ટરફેસ) માં ચિત્રો, આઇકોન્સ અને માઉસ પોઇન્ટર દ્વારા ખૂબ જ સરળતાથી કામ કરી શકાય છે."
                )
            ),
            Question(
                id = "c2_q39",
                chapterId = 2,
                topicNumber = 13,
                questionNumber = 39,
                questionText = LocalizedText(
                    en = "Which category of Operating System guarantees completion of a task within strict, deterministic time limits (e.g., in spacecraft and medical devices)?",
                    hi = "ऑपरेटिंग सिस्टम की कौन सी श्रेणी सख्त और निश्चित समय सीमा के भीतर कार्य पूरा करने की गारंटी देती है (जैसे अंतरिक्ष यान और चिकित्सा उपकरणों में)?",
                    gu = "કઈ પ્રકારની ઓપરેટિંગ સિસ્ટમ ચોક્કસ સમયમર્યાદામાં જ કાર્ય પૂર્ણ કરવાની ખાતરી આપે છે (જેમ કે મિસાઇલ અને મેડિકલ સાધનોમાં)?"
                ),
                options = listOf(
                    LocalizedText("RTOS (Real-Time Operating System)", "RTOS (रीयल-टाइम ऑपरेटिंग सिस्टम)", "RTOS (રિયલ-ટાઇમ ઓપરેટિંગ સિસ્ટમ)"),
                    LocalizedText("Single-user Batch OS", "सिंगल-यूजर बैच ओएस", "સિંગલ-યુઝર બેચ OS"),
                    LocalizedText("Time Sharing OS", "टाइम शेयरिंग ओएस", "ટાઇમ શેરિંગ OS"),
                    LocalizedText("Network Client OS", "नेटवर्क क्लाइंट ओएस", "નેટવર્ક ક્લાયન્ટ OS")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "A Real-Time Operating System (RTOS) processes events with strict latency deadlines where system delay leads to catastrophic failure (e.g., flight control, airbags).",
                    hi = "RTOS (Real-Time Operating System) निश्चित समय सीमा के भीतर सटीक परिणाम देता है, जिसका उपयोग मिसाइल नियंत्रण, उपग्रह और आपातकालीन प्रणालियों में होता है।",
                    gu = "RTOS (Real-Time Operating System) ચોક્કસ સમયમર્યાદામાં પરિણામ આપવા માટે ડિઝાઇન કરવામાં આવે છે, જેમ કે રોબોટિક્સ અને સ્પેસક્રાફ્ટ."
                )
            ),

            // ==========================================
            // Topic 14: Number Systems – Binary, Decimal, Octal, Hexadecimal (Q40 - Q42)
            // ==========================================
            Question(
                id = "c2_q40",
                chapterId = 2,
                topicNumber = 14,
                questionNumber = 40,
                questionText = LocalizedText(
                    en = "What is the Radix (Base) of the Hexadecimal number system?",
                    hi = "हेक्साडेसिमल (Hexadecimal) संख्या प्रणाली का आधार (Radix या Base) क्या होता है?",
                    gu = "હેક્સાડેસિમલ (Hexadecimal) સંખ્યા પદ્ધતિનો આધાર (Base / Radix) કેટલો હોય છે?"
                ),
                options = listOf(
                    LocalizedText("2", "2 (बाइनरी)", "2 (બાઇનરી)"),
                    LocalizedText("8", "8 (ऑक्टल)", "8 (ઓક્ટલ)"),
                    LocalizedText("10", "10 (डेसिमल)", "10 (ડેસિમલ)"),
                    LocalizedText("16", "16 (हेक्साडेसिमल)", "16 (હેક્સાડેસિમલ)")
                ),
                correctOptionIndex = 3,
                explanation = LocalizedText(
                    en = "The Hexadecimal system has a base of 16 and uses 16 distinct symbols: digits 0 through 9 and letters A through F (where A=10, B=11, C=12, D=13, E=14, F=15).",
                    hi = "हेक्साडेसिमल संख्या प्रणाली का बेस 16 होता है, जिसमें 0 से 9 तक के अंक और A से F तक के 6 अक्षर (A=10, B=11, C=12, D=13, E=14, F=15) शामिल होते हैं।",
                    gu = "હેક્સાડેસિમલ સંખ્યા પદ્ધતિનો બેઝ 16 હોય છે, જેમાં 0 થી 9 અંકો અને A થી F સુધીના 6 અક્ષરો (A=10 થી F=15) વપરાય છે."
                )
            ),
            Question(
                id = "c2_q41",
                chapterId = 2,
                topicNumber = 14,
                questionNumber = 41,
                questionText = LocalizedText(
                    en = "What is the decimal equivalent of the binary number (1010)₂?",
                    hi = "बाइनरी संख्या (1010)₂ का दशमलव (Decimal) मान क्या होगा?",
                    gu = "બાઇનરી સંખ્યા (1010)₂ નું દશાંશ (Decimal) મૂલ્ય શું થાય?"
                ),
                options = listOf(
                    LocalizedText("8", "8", "8"),
                    LocalizedText("10", "10", "10"),
                    LocalizedText("12", "12", "12"),
                    LocalizedText("14", "14", "14")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "(1010)₂ = (1 * 2³) + (0 * 2²) + (1 * 2¹) + (0 * 2⁰) = 8 + 0 + 2 + 0 = 10 in Decimal.",
                    hi = "(1010)₂ = (1 * 8) + (0 * 4) + (1 * 2) + (0 * 1) = 8 + 0 + 2 + 0 = 10 दशमलव प्रणाली में।",
                    gu = "(1010)₂ = (1 * 8) + (0 * 4) + (1 * 2) + (0 * 1) = 8 + 2 = 10 દશાંશ પદ્ધતિમાં."
                )
            ),
            Question(
                id = "c2_q42",
                chapterId = 2,
                topicNumber = 14,
                questionNumber = 42,
                questionText = LocalizedText(
                    en = "In the Hexadecimal system, what numeric decimal value is represented by the letter 'F'?",
                    hi = "हेक्साडेसिमल प्रणाली में अक्षर 'F' किस दशमलव मान को दर्शाता है?",
                    gu = "હેક્સાડેસિમલ પદ્ધતિમાં અંગ્રેજી અક્ષર 'F' નું દશાંશ મૂલ્ય કેટલું થાય છે?"
                ),
                options = listOf(
                    LocalizedText("10", "10 (A का मान)", "10 (A નું મૂલ્ય)"),
                    LocalizedText("12", "12 (C का मान)", "12 (C નું મૂલ્ય)"),
                    LocalizedText("15", "15 (F का मान)", "15 (F નું મૂલ્ય)"),
                    LocalizedText("16", "16", "16")
                ),
                correctOptionIndex = 2,
                explanation = LocalizedText(
                    en = "In Hexadecimal: A=10, B=11, C=12, D=13, E=14, and F=15. It represents the highest single digit in base-16.",
                    hi = "हेक्साडेसिमल में A=10, B=11, C=12, D=13, E=14 और F=15 होता है। अतः 'F' का मान 15 होता है।",
                    gu = "હેક્સાડેસિમલમાં A=10, B=11, C=12, D=13, E=14 અને F=15 થાય છે. તેથી 'F' નું મૂલ્ય 15 છે."
                )
            )
        )
    }
}
