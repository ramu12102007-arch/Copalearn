package com.example.lesson.data

import com.example.lesson.model.LocalizedText
import com.example.lesson.model.Question

object Chapter1Questions {
    val allQuestions: List<Question> by lazy {
        listOf(
            // Topic 1: Introduction to Safe Working Practices (Q1 - Q3)
            Question(
                id = "c1_q1",
                chapterId = 1,
                topicNumber = 1,
                questionNumber = 1,
                questionText = LocalizedText(
                    en = "What is the primary objective of Safe Working Practices in a computer lab?",
                    hi = "कंप्यूटर लैब में सुरक्षित कार्य व्यवहार (Safe Working Practices) का मुख्य उद्देश्य क्या है?",
                    gu = "કોમ્પ્યુટર લેબમાં સલામત કાર્ય પદ્ધતિઓ (Safe Working Practices) નો મુખ્ય ઉદ્દેશ્ય શું છે?"
                ),
                options = listOf(
                    LocalizedText("To increase internet speed", "इंटरनेट की गति बढ़ाना", "ઇન્ટરનેટ સ્પીડ વધારવી"),
                    LocalizedText("To prevent accidents, injuries and equipment damage", "दुर्घटनाओं, चोट और उपकरणों की क्षति को रोकना", "અકસ્માતો, ઇજા અને સાધનોના નુકસાનને અટકાવવું"),
                    LocalizedText("To reduce electricity bill only", "केवल बिजली का बिल कम करना", "માત્ર વીજળીનું બિલ ઘટાડવું"),
                    LocalizedText("To make computer programs run faster", "कंप्यूटर प्रोग्राम को तेजी से चलाना", "કોમ્પ્યુટર પ્રોગ્રામ ઝડપથી ચલાવવા")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Safe working practices are designed to protect students, instructors, and computer hardware from accidents, injuries, and electrical hazards.",
                    hi = "सुरक्षित कार्य व्यवहार का मुख्य उद्देश्य छात्रों और उपकरणों को दुर्घटनाओं, चोट तथा बिजली के खतरों से बचाना है।",
                    gu = "સલામત કાર્ય પદ્ધતિઓનો મુખ્ય હેતુ વિદ્યાર્થીઓ અને સાધનોને અકસ્માત, ઈજા અને ઇલેક્ટ્રિક જોખમોથી બચાવવાનો છે."
                )
            ),
            Question(
                id = "c1_q2",
                chapterId = 1,
                topicNumber = 1,
                questionNumber = 2,
                questionText = LocalizedText(
                    en = "Which of the following is considered a workplace hazard in a computer lab?",
                    hi = "कंप्यूटर लैब में निम्नलिखित में से किसे कार्यस्थल खतरा (Workplace Hazard) माना जाता है?",
                    gu = "કોમ્પ્યુટર લેબમાં નીચેનામાંથી કોને કાર્યસ્થળ જોખમ (Workplace Hazard) માનવામાં આવે છે?"
                ),
                options = listOf(
                    LocalizedText("Well-organized cables under raceways", "केबल को सुरक्षित रूप से व्यवस्थित रखना", "કેબલને વ્યવસ્થિત સુરક્ષિત રાખવા"),
                    LocalizedText("Trailing open electrical wires on walkways", "रास्ते में खुले और बिखरे हुए बिजली के तार", "રસ્તામાં ખુલ્લા અને વિખરાયેલા વીજળીના વાયરો"),
                    LocalizedText("Adequate lighting and ventilation", "उचित प्रकाश और वेंटिलेशन", "યોગ્ય પ્રકાશ અને હવા-ઉજાસ"),
                    LocalizedText("Using an ergonomic chair", "एर्गोनोमिक कुर्सी का उपयोग करना", "અર્ગોનોમિક ખુરશીનો ઉપયોગ કરવો")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Loose cables running across walkways are severe tripping and electrical shock hazards.",
                    hi = "पैदल चलने के रास्ते में बिखरे बिजली के तार फिसलने, गिरने और करंट लगने का गंभीर खतरा पैदा करते हैं।",
                    gu = "ચાલવાના રસ્તામાં છૂટા વાયરો ઠોકર ખાવા અને ઇલેક્ટ્રિક શોકનું ગંભીર જોખમ ઊભું કરે છે."
                )
            ),
            Question(
                id = "c1_q3",
                chapterId = 1,
                topicNumber = 1,
                questionNumber = 3,
                questionText = LocalizedText(
                    en = "What does PPE stand for in safety terminology?",
                    hi = "सुरक्षा शब्दावली में PPE का पूर्ण रूप (Full Form) क्या है?",
                    gu = "સલામતી પરિભાષામાં PPE નું પૂરું નામ શું છે?"
                ),
                options = listOf(
                    LocalizedText("Personal Protective Equipment", "Personal Protective Equipment", "Personal Protective Equipment"),
                    LocalizedText("Primary Power Efficiency", "Primary Power Efficiency", "Primary Power Efficiency"),
                    LocalizedText("Private Processing Engine", "Private Processing Engine", "Private Processing Engine"),
                    LocalizedText("Public Protection Entity", "Public Protection Entity", "Public Protection Entity")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "PPE stands for Personal Protective Equipment, such as rubber-soled shoes, antistatic wristbands, and safety glasses.",
                    hi = "PPE का अर्थ Personal Protective Equipment है, जैसे रबर के जूते, एंटीस्टैटिक रिस्टबैंड और सुरक्षा चश्मे।",
                    gu = "PPE નો અર્થ Personal Protective Equipment છે, જેમ કે રબરના જૂતા, એન્ટિસ્ટેટિક રિસ્ટબેન્ડ અને ચશ્મા."
                )
            ),

            // Topic 2: Electrical Safety (Q4 - Q6)
            Question(
                id = "c1_q4",
                chapterId = 1,
                topicNumber = 2,
                questionNumber = 4,
                questionText = LocalizedText(
                    en = "Why is a 3-pin power plug with earthing essential for computer equipment?",
                    hi = "कंप्यूटर उपकरणों के लिए अर्थिंग वाला 3-पिन प्लग क्यों अनिवार्य है?",
                    gu = "કોમ્પ્યુટર સાધનો માટે અર્થિંગ સાથેનો 3-પિન પ્લગ શા માટે અનિવાર્ય છે?"
                ),
                options = listOf(
                    LocalizedText("It increases computer processing speed", "यह कंप्यूटर की गति बढ़ाता है", "તે કોમ્પ્યુટરની ગતિ વધારે છે"),
                    LocalizedText("It diverts leakage current safely into the ground", "यह लीकेज करंट को सुरक्षित रूप से जमीन में भेजता है", "તે લીકેજ કરંટને સુરક્ષિત રીતે જમીનમાં મોકલે છે"),
                    LocalizedText("It prevents software viruses", "यह सॉफ्टवेयर वायरस को रोकता है", "તે સોફ્ટવેર વાયરસને અટકાવે છે"),
                    LocalizedText("It reduces internet data consumption", "यह इंटरनेट डेटा की खपत घटाता है", "તે ઇન્ટરનેટ ડેટાનો વપરાશ ઘટાડે છે")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "The third pin provides earthing (grounding) which protects users from fatal electric shocks caused by current leakage into metal cabinets.",
                    hi = "तीसरी पिन अर्थिंग प्रदान करती है जो कैबिनेट में लीकेज करंट आने पर यूजर को बिजली के झटके से बचाती है।",
                    gu = "ત્રીજી પિન અર્થિંગ પૂરું પાડે છે જે મેટલ બોડીમાં લીકેજ કરંટ આવે ત્યારે વપરાશકર્તાને શોકથી બચાવે છે."
                )
            ),
            Question(
                id = "c1_q5",
                chapterId = 1,
                topicNumber = 2,
                questionNumber = 5,
                questionText = LocalizedText(
                    en = "What must you always do before opening a computer CPU cabinet for repair?",
                    hi = "कंप्यूटर सीपीयू कैबिनेट को रिपेयरिंग के लिए खोलने से पहले सबसे पहले क्या करना चाहिए?",
                    gu = "કોમ્પ્યુટર સીપીયુ કેબિનેટ રિપેરિંગ માટે ખોલતા પહેલાં સૌથી પહેલાં શું કરવું જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("Clean the monitor with water", "मॉनिटर को पानी से धोएं", "મોનિટરને પાણીથી સાફ કરવું"),
                    LocalizedText("Switch off power and disconnect the main power cable", "पावर बंद करें और मुख्य पावर केबल अनप्लग करें", "પાવર બંધ કરવો અને મુખ્ય પાવર કેબલ અનપ્લગ કરવો"),
                    LocalizedText("Install a new antivirus program", "नया एंटीवायरस इनस्टॉल करें", "નવો એન્ટિવાયરસ ઇન્સ્ટોલ કરવો"),
                    LocalizedText("Format the hard disk", "हार्ड डिस्क को फॉर्मेट करें", "હાર્ડ ડિસ્ક ફોર્મેટ કરવી")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Always power off the system and unplug the power cord from the wall outlet to eliminate shock hazard inside the SMPS and cabinet.",
                    hi = "करंट के खतरे को पूरी तरह समाप्त करने के लिए हमेशा मुख्य पावर स्विच बंद करें और दीवार के सॉकेट से प्लग निकालें।",
                    gu = "કરંટના જોખમને સંપૂર્ણપણે દૂર કરવા માટે હંમેશા પાવર બંધ કરી દિવાલના સોકેટમાંથી પ્લગ બહાર કાઢવો."
                )
            ),
            Question(
                id = "c1_q6",
                chapterId = 1,
                topicNumber = 2,
                questionNumber = 6,
                questionText = LocalizedText(
                    en = "Why should you NEVER touch electrical switches or wires with wet hands?",
                    hi = "गीले हाथों से बिजली के स्विच या तारों को कभी क्यों नहीं छूना चाहिए?",
                    gu = "ભીના હાથે વીજળીના સ્વિચ કે વાયરોને શા માટે ક્યારેય અડવું ન જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("Water damages plastic switches", "पानी प्लास्टिक स्विच को खराब करता है", "પાણી પ્લાસ્ટિક સ્વિચને બગાડે છે"),
                    LocalizedText("Water conducts electricity and increases shock severity", "पानी विद्युत का सुचालक है और तेज झटका लगता है", "પાણી વિદ્યુતનું વાહક છે અને ગંભીર શોક લાગે છે"),
                    LocalizedText("It cools down the computer too quickly", "यह कंप्यूटर को बहुत जल्दी ठंडा करता है", "તે કોમ્પ્યુટરને ખૂબ ઝડપથી ઠંડુ કરે છે"),
                    LocalizedText("It consumes more electrical power", "इससे बिजली की खपत अधिक होती है", "તેનાથી વીજળીનો વપરાશ વધે છે")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Water reduces skin resistance drastically and acts as a conductor, greatly increasing the risk of lethal electric shock.",
                    hi = "पानी त्वचा के प्रतिरोध को कम कर देता है और बिजली का सुचालक होता है, जिससे जानलेवा बिजली का झटका लग सकता है।",
                    gu = "પાણી ત્વચાના અવરોધને ઘટાડી દે છે અને વિદ્યુતનું વાહક બને છે, જેનાથી જીવલેણ ઇલેક્ટ્રિક શોક લાગી શકે છે."
                )
            ),

            // Topic 3: Computer Ergonomics (Q7 - Q9)
            Question(
                id = "c1_q7",
                chapterId = 1,
                topicNumber = 3,
                questionNumber = 7,
                questionText = LocalizedText(
                    en = "What is the recommended 20-20-20 rule in computer ergonomics?",
                    hi = "कंप्यूटर एर्गोनॉमिक्स में अनुशंसित '20-20-20 नियम' क्या है?",
                    gu = "કોમ્પ્યુટર અર્ગોનોમિક્સમાં ભલામણ કરેલ '20-20-20 નિયમ' શું છે?"
                ),
                options = listOf(
                    LocalizedText("Every 20 mins, look at an object 20 feet away for 20 seconds", "हर 20 मिनट बाद, 20 फीट दूर वस्तु को 20 सेकंड देखें", "દર 20 મિનિટ પછી, 20 ફૂટ દૂર વસ્તુને 20 સેકન્ડ જુઓ"),
                    LocalizedText("Type 20 words in 20 seconds every 20 minutes", "हर 20 मिनट में 20 सेकंड में 20 शब्द टाइप करें", "દર 20 મિનિટે 20 સેકન્ડમાં 20 શબ્દો ટાઈપ કરો"),
                    LocalizedText("Restart the computer after every 20 minutes", "हर 20 मिनट के बाद कंप्यूटर को रीस्टार्ट करें", "દર 20 મિનિટ પછી કોમ્પ્યુટર રિસ્ટાર્ટ કરો"),
                    LocalizedText("Take a 20-minute nap every 20 hours", "हर 20 घंटे में 20 मिनट सोएं", "દર 20 કલાકે 20 મિનિટ ઊંઘ લો")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "The 20-20-20 rule helps eye muscles relax and prevents Digital Eye Strain during prolonged screen usage.",
                    hi = "20-20-20 नियम आंखों की मांसपेशियों को आराम देता है और डिजिटल आई स्ट्रेन से बचाता है।",
                    gu = "20-20-20 નિયમ આંખોના સ્નાયુઓને આરામ આપે છે અને આંખના થાકને અટકાવે છે."
                )
            ),
            Question(
                id = "c1_q8",
                chapterId = 1,
                topicNumber = 3,
                questionNumber = 8,
                questionText = LocalizedText(
                    en = "What is the ideal position for a computer monitor to avoid neck strain?",
                    hi = "गर्दन के तनाव से बचने के लिए कंप्यूटर मॉनिटर की सही स्थिति क्या होनी चाहिए?",
                    gu = "ડોકના દુખાવાથી બચવા માટે કોમ્પ્યુટર મોનિટરની યોગ્ય સ્થિતિ કઈ હોવી જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("Directly on the floor", "सीधे फर्श पर नीचे", "સીધા ભોંયતળિયે નીચે"),
                    LocalizedText("Top edge of monitor at or slightly below eye level", "मॉनिटर का ऊपरी किनारा आंखों के स्तर पर या थोड़ा नीचे", "મોનિટરની ઉપરની ધાર આંખના સ્તરે અથવા થોડી નીચે"),
                    LocalizedText("Higher than head height requiring looking upward", "सिर से ऊपर ताकि ऊपर की तरफ देखना पड़े", "માથા કરતાં ઊંચે જેથી ઉપર જોવું પડે"),
                    LocalizedText("Turned at 90 degrees to the side", "साइड में 90 डिग्री के कोण पर घुमा हुआ", "બાજુમાં 90 ડિગ્રી પર ફેરવેલું")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Positioning the top of the monitor at eye level keeps the neck in a natural, neutral posture without bending.",
                    hi = "मॉनिटर का ऊपरी भाग आंख के स्तर पर रखने से गर्दन को झुकाना नहीं पड़ता और गर्दन का दर्द नहीं होता।",
                    gu = "મોનિટરની ઉપરની ધાર આંખની સમાંતર રાખવાથી ડોક પર બિનજરૂરી દબાણ આવતું નથી."
                )
            ),
            Question(
                id = "c1_q9",
                chapterId = 1,
                topicNumber = 3,
                questionNumber = 9,
                questionText = LocalizedText(
                    en = "Which repetitive strain injury commonly affects keyboard and mouse users?",
                    hi = "कीबोर्ड और माउस के लगातार गलत उपयोग से कलाई में कौन सी बीमारी हो सकती है?",
                    gu = "કીબોર્ડ અને માઉસના સતત ખોટા ઉપયોગથી કાંડામાં કયો રોગ થઈ શકે છે?"
                ),
                options = listOf(
                    LocalizedText("Carpal Tunnel Syndrome (CTS)", "कार्पल टनल सिंड्रोम (CTS)", "કાર્પલ ટનલ સિન્ડ્રોમ (CTS)"),
                    LocalizedText("Malaria", "मलेरिया", "મેલેરિયા"),
                    LocalizedText("Asthma", "अस्थमा", "અસ્થમા"),
                    LocalizedText("Tuberculosis", "टीबी", "ટીબી")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Carpal Tunnel Syndrome is a painful nerve compression disorder caused by typing with bent, unaligned wrists.",
                    hi = "कलाई को मोड़कर लगातार टाइपिंग करने से कलाई की नस दब जाती है जिसे कार्पल टनल सिंड्रोम कहते हैं।",
                    gu = "કાંડાને વાંકા રાખીને સતત ટાઈપ કરવાથી ચેતા દબાય છે જેને કાર્પલ ટનલ સિન્ડ્રોમ કહે છે."
                )
            ),

            // Topic 4: Workplace Cleanliness (Q10 - Q12)
            Question(
                id = "c1_q10",
                chapterId = 1,
                topicNumber = 4,
                questionNumber = 10,
                questionText = LocalizedText(
                    en = "Why are food items and open beverages strictly prohibited near computer workstations?",
                    hi = "कंप्यूटर वर्कस्टेशन के पास भोजन और पेय पदार्थ क्यों प्रतिबंधित होते हैं?",
                    gu = "કોમ્પ્યુટર વર્કસ્ટેશન પાસે ખાવા-પીવાની વસ્તુઓ શા માટે પ્રતિબંધિત છે?"
                ),
                options = listOf(
                    LocalizedText("They make computers consume more RAM", "वे कंप्यूटर की रैम अधिक खर्च करते हैं", "તેનાથી રેમનો વપરાશ વધી જાય છે"),
                    LocalizedText("Liquid spills cause short-circuits and permanent keyboard/PC damage", "छलकने पर शॉर्ट सर्किट और उपकरण खराब होने का खतरा रहता है", "પ્રવાહી ઢોળાવાથી શોર્ટ સર્કિટ અને સાધનો બગડવાનો ભય રહે છે"),
                    LocalizedText("They decrease internet download speeds", "वे डाउनलोडिंग स्पीड कम करते हैं", "તેનાથી ડાઉનલોડ સ્પીડ ઘટી જાય છે"),
                    LocalizedText("They alter monitor resolution", "वे मॉनिटर का रेजोल्यूशन बदल देते हैं", "તેનાથી મોનિટરનું રિઝોલ્યુશન બદલાય છે")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Liquid spills short-circuit internal circuits instantly and food crumbs attract pests and jam keys.",
                    hi = "तरल पदार्थ गिरने से तुरंत शॉर्ट सर्किट होता है और भोजन के टुकड़े कीबोर्ड की कुंजियों को जाम कर देते हैं।",
                    gu = "પ્રવાહી ઢોળાવાથી તરત જ શોર્ટ સર્કિટ થાય છે અને ખોરાકના કણો કીબોર્ડને જામ કરી દે છે."
                )
            ),
            Question(
                id = "c1_q11",
                chapterId = 1,
                topicNumber = 4,
                questionNumber = 11,
                questionText = LocalizedText(
                    en = "What is the primary danger of dust accumulation inside a computer cabinet?",
                    hi = "कंप्यूटर कैबिनेट के अंदर धूल (Dust) जमने का मुख्य नुकसान क्या है?",
                    gu = "કોમ્પ્યુટર કેબિનેટમાં ધૂળ જમા થવાનું મુખ્ય નુકસાન શું છે?"
                ),
                options = listOf(
                    LocalizedText("Blocks cooling fans and causes processor overheating", "कूलिंग फैन को जाम कर प्रोसेसर को गर्म (Overheat) करता है", "કૂલિંગ ફેન જામ કરી પ્રોસેસરને ઓવરહીટ કરે છે"),
                    LocalizedText("Deletes software files automatically", "सॉफ्टवेयर फाइलों को अपने आप मिटा देता है", "સોફ્ટવેર ફાઈલો આપમેળે ડિલીટ કરી દે છે"),
                    LocalizedText("Changes screen brightness", "स्क्रीन की चमक बदल देता है", "સ્ક્રીનની બ્રાઈટનેસ બદલી નાખે છે"),
                    LocalizedText("Upgrades operating system", "ऑपरेटिंग सिस्टम को अपग्रेड करता है", "ઓપરેટિંગ સિસ્ટમ અપગ્રેડ કરે છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Dust clogs heat sink fins and fans, leading to CPU overheating, thermal throttling, and system crashes.",
                    hi = "धूल जमने से हीट सिंक और पंखे जाम हो जाते हैं, जिससे प्रोसेसर अधिक गर्म होकर क्रैश हो जाता है।",
                    gu = "ધૂળ ભરાવાથી ફેન અને હીટ સિંક બ્લોક થાય છે, જેનાથી પ્રોસેસર ગરમ થઈ સિસ્ટમ બંધ થઈ જાય છે."
                )
            ),
            Question(
                id = "c1_q12",
                chapterId = 1,
                topicNumber = 4,
                questionNumber = 12,
                questionText = LocalizedText(
                    en = "Which Japanese workplace organization methodology includes Sort, Set in order, Shine, Standardize, and Sustain?",
                    hi = "कार्यस्थल संगठन की जापानी पद्धति (Sort, Set in order, Shine, Standardize, Sustain) को क्या कहा जाता है?",
                    gu = "કાર્યસ્થળ વ્યવસ્થાની જાપાની પદ્ધતિ (Sort, Set in order, Shine, Standardize, Sustain) ને શું કહેવાય છે?"
                ),
                options = listOf(
                    LocalizedText("3R Methodology", "3R पद्धति", "3R પદ્ધતિ"),
                    LocalizedText("5S Methodology", "5S पद्धति", "5S પદ્ધતિ"),
                    LocalizedText("Six Sigma", "सिक्स सिग्मा", "સિક્સ સિગ્મા"),
                    LocalizedText("Agile Scrum", "एजाइल स्क्रम", "એજાઈલ સ્ક્રમ")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "5S (Seiri, Seiton, Seiso, Seiketsu, Shitsuke) is the global standard for workplace organization and cleanliness.",
                    hi = "5S कार्यस्थल पर स्वच्छता, अनुशासन और व्यवस्थित रख-रखाव की विश्व प्रसिद्ध जापानी पद्धति है।",
                    gu = "5S એ કાર્યસ્થળે સ્વચ્છતા અને વ્યવસ્થા જાળવવાની વિશ્વ પ્રસિદ્ધ જાપાની પદ્ધતિ છે."
                )
            ),

            // Topic 5: Fire Safety and Emergency Procedures (Q13 - Q15)
            Question(
                id = "c1_q13",
                chapterId = 1,
                topicNumber = 5,
                questionNumber = 13,
                questionText = LocalizedText(
                    en = "Which type of fire extinguisher is best suited for electrical equipment fires in computer labs?",
                    hi = "कंप्यूटर लैब में बिजली के उपकरणों में लगी आग बुझाने के लिए कौन सा अग्निशामक सबसे उपयुक्त है?",
                    gu = "કોમ્પ્યુટર લેબમાં વિદ્યુત સાધનોમાં લાગેલી આગ ઓલવવા માટે કયું અગ્નિશામક સૌથી યોગ્ય છે?"
                ),
                options = listOf(
                    LocalizedText("Water Extinguisher", "पानी वाला अग्निशामक", "પાણીવાળું અગ્નિશામક"),
                    LocalizedText("Carbon Dioxide (CO2) Extinguisher", "कार्बन डाइऑक्साइड (CO2) अग्निशामक", "કાર્બન ડાયોક્સાઇડ (CO2) અગ્નિશામક"),
                    LocalizedText("Foam Extinguisher with water base", "वाटर बेस फोम अग्निशामક", "વોટર બેઝ ફીણવાળું અગ્નિશામક"),
                    LocalizedText("Bucket of muddy water", "कीचड़ वाला पानी", "કાદવવાળું પાણી")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "CO2 extinguishers smother fire without conducting electricity and leave no residue on delicate computer motherboards.",
                    hi = "CO2 अग्निशामक बिजली का संचालन नहीं करता और सर्किट बोर्ड को नुकसान पहुंचाए बिना आग बुझाता है।",
                    gu = "CO2 અગ્નિશામક વિદ્યુતનું વહન કરતું નથી અને કિંમતી સર્કિટ બોર્ડને નુકસાન કર્યા વગર આગ ઓલવે છે."
                )
            ),
            Question(
                id = "c1_q14",
                chapterId = 1,
                topicNumber = 5,
                questionNumber = 14,
                questionText = LocalizedText(
                    en = "Why should you NEVER use water to extinguish an electrical fire?",
                    hi = "बिजली से लगी आग पर कभी भी पानी क्यों नहीं डालना चाहिए?",
                    gu = "વીજળીથી લાગેલી આગ પર ક્યારેય પાણી શા માટે ન નાખવું જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("Water causes severe electric shock to the user", "पानी डालने से यूजर को जानलेवा बिजली का झटका लग सकता है", "પાણી નાખવાથી વપરાશકર્તાને જીવલેણ કરંટ લાગી શકે છે"),
                    LocalizedText("Water makes the fire burn hotter", "पानी आग को और तेज भड़काता है", "પાણી આગને વધુ ભડકાવે છે"),
                    LocalizedText("Water produces poisonous oxygen gas", "पानी से जहरीली ऑक्सीजन गैस बनती है", "પાણીથી ઝેરી ઓક્સિજન ગેસ બને છે"),
                    LocalizedText("Water evaporates too slowly", "पानी बहुत धीरे वाष्पित होता है", "પાણી ખૂબ ધીમે વરાળ બને છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Tap water conducts electrical current back to the person holding the pipe or bucket, causing fatal electrocution.",
                    hi = "साधारण पानी बिजली का सुचालक होता है, जिससे पानी डालने वाले व्यक्ति को भयानक करंट लग सकता है।",
                    gu = "પાણી વિદ્યુતનું વાહક હોવાથી પાણી રેડનાર વ્યક્તિમાં કરંટ ઉતરી શકે છે, જે જીવલેણ બની શકે છે."
                )
            ),
            Question(
                id = "c1_q15",
                chapterId = 1,
                topicNumber = 5,
                questionNumber = 15,
                questionText = LocalizedText(
                    en = "What does the safety acronym 'PASS' stand for when operating a fire extinguisher?",
                    hi = "अग्निशामक (Fire Extinguisher) चलाने के नियम में 'PASS' का क्या अर्थ है?",
                    gu = "અગ્નિશામક ચલાવવા માટે 'PASS' સૂત્રનો અર્થ શું થાય છે?"
                ),
                options = listOf(
                    LocalizedText("Pull, Aim, Squeeze, Sweep", "Pull, Aim, Squeeze, Sweep", "Pull, Aim, Squeeze, Sweep"),
                    LocalizedText("Push, Alert, Sprint, Stop", "Push, Alert, Sprint, Stop", "Push, Alert, Sprint, Stop"),
                    LocalizedText("Power, Alarm, Safe, Secure", "Power, Alarm, Safe, Secure", "Power, Alarm, Safe, Secure"),
                    LocalizedText("Protect, Avoid, Shout, Save", "Protect, Avoid, Shout, Save", "Protect, Avoid, Shout, Save")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "PASS: Pull the safety pin, Aim nozzle at the base of fire, Squeeze the lever, and Sweep nozzle side to side.",
                    hi = "PASS का अर्थ है: पिन खींचें (Pull), आग के आधार पर निशाना साधें (Aim), लीवर दबाएं (Squeeze), और दायें-बायें घुमाएं (Sweep)।",
                    gu = "PASS: પિન ખેંચો (Pull), આગના મૂળ પર નિશાન તાકો (Aim), હેન્ડલ દબાવો (Squeeze), અને ડાબે-જમણે ફેરવો (Sweep)."
                )
            ),

            // Topic 6: First Aid and Basic Safety (Q16 - Q18)
            Question(
                id = "c1_q16",
                chapterId = 1,
                topicNumber = 6,
                questionNumber = 16,
                questionText = LocalizedText(
                    en = "If someone is in contact with a live electrical wire, what is your FIRST action?",
                    hi = "यदि कोई व्यक्ति बिजली के चालू तार से चिपका हुआ है, तो आपकी पहली कार्रवाई क्या होनी चाहिए?",
                    gu = "જો કોઈ વ્યક્તિ ચાલુ વીજળીના વાયર સાથે ચોંટી ગયો હોય, તો તમારું પ્રથમ પગલું શું હોવું જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("Grab the person with bare hands to pull them away", "नंगे हाथों से पकड़कर उसे दूर खींचें", "ખુલ્લા હાથે પકડીને તેને ખેંચવો"),
                    LocalizedText("Immediately switch off the main power breaker or use a dry wooden stick", "तुरंत मुख्य पावर स्विच बंद करें या सूखी लकड़ी की छड़ी का उपयोग करें", "તરત જ મેઈન પાવર સ્વિચ બંધ કરો અથવા સૂકા લાકડાની લાકડી વાપરો"),
                    LocalizedText("Throw a bucket of water on the person", "व्यक्ति पर पानी की बाल्टी फेंकें", "વ્યક્તિ પર પાણીની ડોલ ફેંકવી"),
                    LocalizedText("Wait for 30 minutes to see what happens", "30 मिनट इंतजार करें", "30 મિનિટ રાહ જોવી")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Never touch an electric shock victim directly. Disconnect power immediately or separate with a non-conductive dry wooden/plastic object.",
                    hi = "पीड़ित को सीधे नंगे हाथों से कभी न छुएं। तुरंत मुख्य बिजली बंद करें या सूखी लकड़ी से अलग करें।",
                    gu = "શોકગ્રસ્ત વ્યક્તિને સીધો ક્યારેય ન અડવો. તરત જ પાવર બંધ કરો અથવા સૂકા લાકડા વડે અલગ કરો."
                )
            ),
            Question(
                id = "c1_q17",
                chapterId = 1,
                topicNumber = 6,
                questionNumber = 17,
                questionText = LocalizedText(
                    en = "What does CPR stand for in emergency life support?",
                    hi = "आपातकालीन प्राथमिक चिकित्सा में CPR का पूर्ण रूप क्या है?",
                    gu = "કટોકટીની પ્રાથમિક સારવારમાં CPR નું પૂરું નામ શું છે?"
                ),
                options = listOf(
                    LocalizedText("Cardiopulmonary Resuscitation", "Cardiopulmonary Resuscitation", "Cardiopulmonary Resuscitation"),
                    LocalizedText("Central Pulse Restoration", "Central Pulse Restoration", "Central Pulse Restoration"),
                    LocalizedText("Continuous Pressure Response", "Continuous Pressure Response", "Continuous Pressure Response"),
                    LocalizedText("Cardiac Protection Routine", "Cardiac Protection Routine", "Cardiac Protection Routine")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "CPR (Cardiopulmonary Resuscitation) combines chest compressions and rescue breathing to maintain blood flow to brain and organs.",
                    hi = "CPR एक जीवनरक्षक प्रक्रिया है जिसमें हृदय और श्वसन रुकने पर छाती पर दबाव देकर सांस बहाल की जाती है।",
                    gu = "CPR એ છાતી પર નિયમિત દબાણ આપીને હૃદય અને શ્વાસોશ્વાસ પુનઃ શરૂ કરવાની જીવનરક્ષક પદ્ધતિ છે."
                )
            ),
            Question(
                id = "c1_q18",
                chapterId = 1,
                topicNumber = 6,
                questionNumber = 18,
                questionText = LocalizedText(
                    en = "What is the correct first-aid step for a minor burn caused by a hot soldering iron?",
                    hi = "गर्म सोल्डरिंग आयरन से हल्की जलन (Minor Burn) होने पर सही प्राथमिक उपचार क्या है?",
                    gu = "ગરમ સોલ્ડરિંગ આયર્નથી સામાન્ય બળતરા થાય ત્યારે યોગ્ય પ્રાથમિક સારવાર કઈ છે?"
                ),
                options = listOf(
                    LocalizedText("Cool under clean, cold running water for 10-15 minutes", "10-15 मिनट तक साफ ठंडे बहते पानी के नीचे रखें", "10-15 મિનિટ સુધી સાફ ઠંડા વહેતા પાણી નીચે રાખવું"),
                    LocalizedText("Apply hot cooking oil immediately", "तुरंत गर्म तेल लगाएं", "તરત જ ગરમ તેલ લગાવવું"),
                    LocalizedText("Rub with coarse sand", "रेत से रगड़ें", "રેતી વડે ઘસવું"),
                    LocalizedText("Cover with dirty plastic paper", "गंदे प्लास्टिक से ढक दें", "ગંદા પ્લાસ્ટિકથી ઢાંકી દેવું")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Cooling a burn under cool running water lowers tissue temperature and prevents further skin damage.",
                    hi = "जले हुए स्थान को ठंडे बहते पानी के नीचे रखने से त्वचा का तापमान कम होता है और दर्द में राहत मिलती है।",
                    gu = "દાઝેલી જગ્યા પર ઠંડુ વહેતું પાણી નાખવાથી ચામડીનું તાપમાન ઘટે છે અને વધુ નુકસાન અટકે છે."
                )
            ),

            // Topic 7: Safe Handling of Computer Equipment (Q19 - Q21)
            Question(
                id = "c1_q19",
                chapterId = 1,
                topicNumber = 7,
                questionNumber = 19,
                questionText = LocalizedText(
                    en = "What is ESD and why is it dangerous to internal computer components?",
                    hi = "ESD क्या है और यह कंप्यूटर के आंतरिक पुर्जों के लिए खतरनाक क्यों है?",
                    gu = "ESD શું છે અને તે કોમ્પ્યુટરના આંતરિક ઘટકો માટે શા માટે જોખમી છે?"
                ),
                options = listOf(
                    LocalizedText("Electrostatic Discharge that can fry sensitive microchips invisibly", "इलेक्ट्रोस्टैटिक डिस्चार्ज जो बिना दिखे माइक्रोचिप्स को नष्ट कर सकता है", "ઇલેક્ટ્રોસ્ટેટિક ડિસ્ચાર્જ જે અદ્રશ્ય રીતે માઇક્રોચિપ્સ બાળી શકે છે"),
                    LocalizedText("Extra Software Data that slows down Windows", "एक्स्ट्रा सॉफ्टवेयर डेटा जो विंडोज को धीमा करता है", "વધારાનો સોફ્ટવેર ડેટા જે વિન્ડોઝ ધીમી કરે છે"),
                    LocalizedText("Electronic Screen Display error", "इलेक्ट्रॉनिक स्क्रीन डिस्प्ले एरर", "ઇલેક્ટ્રોનિક સ્ક્રીન ડિસ્પ્લે એરર"),
                    LocalizedText("External Storage Driver update", "एक्सटर्नल स्टोरेज ड्राइवर अपडेट", "એક્સટર્નલ સ્ટોરેજ ડ્રાઈવર અપડેટ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Electrostatic Discharge (ESD) is static charge built up on human skin that can discharge thousands of volts into delicate silicon chips, destroying them.",
                    hi = "ESD शरीर में मौजूद स्थैतिक बिजली है जो रैम या मदरबोर्ड के संपर्क में आने पर हजारों वोल्ट का झटका देकर उन्हें जला सकती है।",
                    gu = "ESD એ શરીરમાં જમા થયેલી સ્થિર વીજળી છે જે નાજુક સિલિકોન ચિપ્સને કાયમ માટે નુકસાન પહોંચાડી શકે છે."
                )
            ),
            Question(
                id = "c1_q20",
                chapterId = 1,
                topicNumber = 7,
                questionNumber = 20,
                questionText = LocalizedText(
                    en = "How should a student properly hold a RAM module or expansion card?",
                    hi = "विद्यार्थी को रैम (RAM) या सर्किट बोर्ड को सुरक्षित रूप से कैसे पकड़ना चाहिए?",
                    gu = "વિદ્યાર્થીએ રેમ (RAM) કે સર્કિટ બોર્ડને સુરક્ષિત રીતે કેવી રીતે પકડવું જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("By the golden contact pins", "सुनहरे कॉन्टैक्ट पिनों को छूकर", "સોનેરી કોન્ટેક્ટ પિનને પકડીને"),
                    LocalizedText("By the edges without touching golden pins or chip circuits", "किनारों से पकड़कर, सुनहरी पिनों या चिप्स को छुए बिना", "કિનારીઓથી પકડીને, સોનેરી પિન કે ચિપ્સને અડ્યા વગર"),
                    LocalizedText("By squeezing the black microchips firmly", "काली माइक्रोचिप्स को जोर से दबाकर", "કાળી માઇક્રોચિપ્સને જોરથી દબાવીને"),
                    LocalizedText("With wet metallic pliers", "गीले धातु के प्लास से", "ભીની ધાતુની પકડથી")
                ),
                correctOptionIndex = 1,
                explanation = LocalizedText(
                    en = "Always hold printed circuit boards strictly by their outer non-conductive edges to prevent corrosion and static damage to pins.",
                    hi = "सर्किट बोर्ड को हमेशा किनारों से पकड़ना चाहिए ताकि अंगुलियों के पसीने या स्थैतिक बिजली से सुनहरी पिन खराब न हों।",
                    gu = "સર્કિટ બોર્ડને હંમેશા તેની કિનારીઓથી પકડવું જોઈએ જેથી પસીના કે સ્ટેટિક કરંટથી પિન ખરાબ ન થાય."
                )
            ),
            Question(
                id = "c1_q21",
                chapterId = 1,
                topicNumber = 7,
                questionNumber = 21,
                questionText = LocalizedText(
                    en = "What tool should a hardware technician wear to ground static body charge?",
                    hi = "शरीर के स्थैतिक चार्ज को डिस्चार्ज करने के लिए हार्डवेयर तकनीशियन को क्या पहनना चाहिए?",
                    gu = "શરીરના સ્ટેટિક ચાર્જને દૂર કરવા માટે હાર્ડવેર ટેકનિશિયને શું પહેરવું જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("Antistatic Wrist Strap", "एंटीस्टैटिक रिस्ट स्ट्रैप (Antistatic Wrist Strap)", "એન્ટિસ્ટેટિક રિસ્ટ સ્ટ્રેપ (Antistatic Wrist Strap)"),
                    LocalizedText("Woollen sweater", "ऊनी स्वेटर", "ઊનનું સ્વેટર"),
                    LocalizedText("Rubber swimming cap", "रबर स्विमिंग कैप", "રબર સ્વિમિંગ કેપ"),
                    LocalizedText("Magnetic gold bracelet", "चुंबकीय सोने का ब्रेसलेट", "ચુંબકીય સોનાનું બ્રેસલેટ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "An antistatic wrist strap safely grounds the technician's body, preventing ESD damage to sensitive computer components.",
                    hi = "एंटीस्टैटिक रिस्ट स्ट्रैप शरीर की स्थैतिक बिजली को सुरक्षित रूप से ग्राउंड कर देता है जिससे पुर्जे सुरक्षित रहते हैं।",
                    gu = "એન્ટિસ્ટેટિક રિસ્ટ સ્ટ્રેપ શરીરના સ્ટેટિક વીજભારને ગ્રાઉન્ડ કરી કોમ્પ્યુટર ઘટકોને બચાવે છે."
                )
            ),

            // Topic 8: Workplace Discipline and Behaviour (Q22 - Q24)
            Question(
                id = "c1_q22",
                chapterId = 1,
                topicNumber = 8,
                questionNumber = 22,
                questionText = LocalizedText(
                    en = "Why is running or rough play (horseplay) strictly forbidden in a computer lab?",
                    hi = "कंप्यूटर लैब में दौड़ना या मस्ती-मजाक (Horseplay) करना सख्त मना क्यों है?",
                    gu = "કોમ્પ્યુટર લેબમાં દોડાદોડ કે તોફાન-મસ્તી કરવી શા માટે સખત મનાઈ છે?"
                ),
                options = listOf(
                    LocalizedText("It can cause tripping on cables, physical injuries and expensive equipment breakage", "केबलों में फंसकर गिरने, चोट लगने और महंगे उपकरण टूटने का खतरा रहता है", "કેબલમાં ફસાઈને પડવાથી, ઇજા થવાથી અને મોંઘા સાધનો તૂટવાનું જોખમ રહે છે"),
                    LocalizedText("It increases software download speed", "यह सॉफ्टवेयर डाउनलोड स्पीड बढ़ाता है", "તેનાથી સોફ્ટવેર ડાઉનલોડ સ્પીડ વધે છે"),
                    LocalizedText("It creates computer viruses", "इससे कंप्यूटर वायरस पैदा होते हैं", "તેનાથી કોમ્પ્યુટર વાયરસ પેદા થાય છે"),
                    LocalizedText("It turns off the main power generator", "यह मुख्य जनरेटर को बंद कर देता है", "તે મુખ્ય જનરેટર બંધ કરી દે છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Rough play near electrical connections, monitors, and glass fixtures creates a high risk of fatal tripping accidents and heavy damage.",
                    hi = "कंप्यूटर लैब में कांच की टेबल और बिजली के तारों के बीच दौड़ने से गंभीर चोट लग सकती है और उपकरण टूट सकते हैं।",
                    gu = "કાચના ટેબલ અને ઇલેક્ટ્રિક વાયરો વચ્ચે દોડવાથી ગંભીર અકસ્માત અને સાધનો તૂટવાનું જોખમ રહે છે."
                )
            ),
            Question(
                id = "c1_q23",
                chapterId = 1,
                topicNumber = 8,
                questionNumber = 23,
                questionText = LocalizedText(
                    en = "What is an Acceptable Use Policy (AUP) in a computer laboratory?",
                    hi = "कंप्यूटर प्रयोगशाला में स्वीकार्य उपयोग नीति (Acceptable Use Policy - AUP) क्या है?",
                    gu = "કોમ્પ્યુટર લેબમાં સ્વીકાર્ય ઉપયોગ નીતિ (AUP) શું છે?"
                ),
                options = listOf(
                    LocalizedText("Rules governing authorized and proper usage of institute computers and network", "संस्थान के कंप्यूटर और इंटरनेट के अधिकृत और सही उपयोग के नियम", "સંસ્થાના કોમ્પ્યુટર અને નેટવર્કના અધિકૃત અને યોગ્ય ઉપયોગના નિયમો"),
                    LocalizedText("A warranty card for computer hardware", "कंप्यूटर हार्डवेयर का वारंटी कार्ड", "કોમ્પ્યુટર હાર્ડવેરનું વોરંટી કાર્ડ"),
                    LocalizedText("A list of computer video games", "कंप्यूटर वीडियो गेम्स की सूची", "કોમ્પ્યુટર વિડીયો ગેમ્સની યાદી"),
                    LocalizedText("An invoice for computer purchase", "कंप्यूटर खरीद का बिल", "કોમ્પ્યુટર ખરીદીનું બિલ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "An AUP clearly outlines what activities are permitted and prohibited on institute computer systems and network.",
                    hi = "AUP यह तय करता है कि छात्र लैब के कंप्यूटर और इंटरनेट का उपयोग किन शैक्षणिक कार्यों के लिए कर सकते हैं।",
                    gu = "AUP નક્કી કરે છે કે વિદ્યાર્થીઓ સંસ્થાના કોમ્પ્યુટર અને નેટવર્કનો ઉપયોગ કઈ શૈક્ષણિક પ્રવૃત્તિઓ માટે કરી શકે."
                )
            ),
            Question(
                id = "c1_q24",
                chapterId = 1,
                topicNumber = 8,
                questionNumber = 24,
                questionText = LocalizedText(
                    en = "What should you do before leaving your computer workstation at the end of a practical session?",
                    hi = "प्रैक्टिकल सत्र समाप्त होने पर अपनी कंप्यूटर वर्कस्टेशन छोड़ने से पहले क्या करना चाहिए?",
                    gu = "પ્રેક્ટિકલ સત્ર પૂરું થયા પછી તમારું કોમ્પ્યુટર વર્કસ્ટેશન છોડતા પહેલાં શું કરવું જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("Save files, close applications, shut down properly, and tuck chair neatly under the table", "फाइलें सेव करें, ऐप बंद करें, सही शटडाउन करें और कुर्सी टेबल के नीचे व्यवस्थित रखें", "ફાઈલો સેવ કરો, એપ બંધ કરો, યોગ્ય શટડાઉન કરો અને ખુરશી ટેબલ નીચે સરખી ગોઠવો"),
                    LocalizedText("Pull out power cord directly from wall socket while PC is running", "चलते कंप्यूटर का तार सीधे दीवार से खींच लें", "ચાલુ કોમ્પ્યુટરનો વાયર સીધો ખેંચી લેવો"),
                    LocalizedText("Leave all files open and run out", "सभी फाइलें खुली छोड़कर भाग जाएं", "બધી ફાઈલો ખુલ્લી રાખીને દોડી જવું"),
                    LocalizedText("Change the admin password maliciously", "पासवर्ड बदल कर दूसरों को परेशान करें", "પાસવર્ડ બદલીને બીજાને હેરાન કરવા")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Proper shutdown preserves file system integrity and tucking the chair prevents walkway obstruction for peers.",
                    hi = "उचित शटडाउन डेटा को सुरक्षित रखता है और कुर्सी को सही रखने से दूसरों के चलने का रास्ता साफ रहता है।",
                    gu = "યોગ્ય શટડાઉન ડેટા સુરક્ષિત રાખે છે અને ખુરશી સરખી રાખવાથી બીજા વિદ્યાર્થીઓને અવરોધ થતો નથી."
                )
            ),

            // Topic 9: E-Waste Management (Q25 - Q27)
            Question(
                id = "c1_q25",
                chapterId = 1,
                topicNumber = 9,
                questionNumber = 25,
                questionText = LocalizedText(
                    en = "Which of the following items is classified as E-Waste (Electronic Waste)?",
                    hi = "निम्नलिखित में से किसे ई-कचरा (E-Waste) की श्रेणी में रखा जाता है?",
                    gu = "નીચેનામાંથી કઈ વસ્તુ ઈ-કચરો (E-Waste) ગણાય છે?"
                ),
                options = listOf(
                    LocalizedText("Discarded motherboards, monitors, and old batteries", "खराब मदरबोर्ड, पुराने मॉनिटर और पुरानी बैटरियां", "ખરાબ મધરબોર્ડ, જૂના મોનિટર અને બેટરીઓ"),
                    LocalizedText("Dry tree leaves", "सूखे पेड़ के पत्ते", "સૂકા પાંદડા"),
                    LocalizedText("Plastic food wrappers", "प्लास्टिक के फूड रैपर", "પ્લાસ્ટિકના ફૂડ રેપર્સ"),
                    LocalizedText("Cardboard notebook covers", "नोटबुक के गत्ते", "નોટબુકના પૂંઠા")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "E-waste comprises discarded electronic items including computers, circuit boards, monitors, printers, and UPS batteries.",
                    hi = "ई-कचरा खराब इलेक्ट्रॉनिक उपकरणों को कहा जाता है जैसे कंप्यूटर, मदरबोर्ड, मॉनिटर और यूपीएस की बैटरियां।",
                    gu = "ઈ-કચરો એટલે નકામા થયેલા ઇલેક્ટ્રોનિક સાધનો જેવા કે કોમ્પ્યુટર, સર્કિટ બોર્ડ, મોનિટર અને બેટરીઓ."
                )
            ),
            Question(
                id = "c1_q26",
                chapterId = 1,
                topicNumber = 9,
                questionNumber = 26,
                questionText = LocalizedText(
                    en = "Why is it hazardous to dispose of electronic waste in standard municipal garbage dumps?",
                    hi = "ई-कचरे को सामान्य नगरपालिका कूड़ेदान में फेंकना खतरनाक क्यों है?",
                    gu = "ઈ-કચરાને સામાન્ય કચરાપેટીમાં ફેંકવો શા માટે જોખમી છે?"
                ),
                options = listOf(
                    LocalizedText("It contains toxic heavy metals like Lead, Mercury, and Cadmium that poison soil and groundwater", "इसमें सीसा (Lead), पारा (Mercury) और कैडमियम जैसी जहरीली धातुएं होती हैं जो मिट्टी व भूजल को जहरीला बनाती हैं", "તેમાં સીસું, પારો અને કેડમિયમ જેવી ઝેરી ધાતુઓ હોય છે જે જમીન અને પાણીને પ્રદૂષિત કરે છે"),
                    LocalizedText("It evaporates into harmless steam", "यह वाष्प बनकर उड़ जाता है", "તે વરાળ બનીને ઊડી જાય છે"),
                    LocalizedText("It dissolves completely in rainwater", "यह बारिश के पानी में पूरी तरह घुल जाता है", "તે વરસાદના પાણીમાં ઓગળી જાય છે"),
                    LocalizedText("It turns into organic fertilizer", "यह जैविक खाद बन जाता है", "તે જૈવિક ખાતર બની જાય છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Toxic heavy metals from e-waste leach into soil and aquifers, causing severe health hazards like kidney failure and cancer.",
                    hi = "ई-कचरे में मौजूद जहरीली धातुएं बारिश में रिसकर भूजल में मिल जाती हैं और गंभीर बीमारियां पैदा करती हैं।",
                    gu = "ઈ-કચરામાં રહેલી ઝેરી ધાતુઓ જમીનમાં ઉતરી ભૂગર્ભ જળને ઝેરી બનાવે છે જેનાથી ગંભીર રોગો થાય છે."
                )
            ),
            Question(
                id = "c1_q27",
                chapterId = 1,
                topicNumber = 9,
                questionNumber = 27,
                questionText = LocalizedText(
                    en = "What is the primary principle of the 3R approach in waste management?",
                    hi = "कचरा प्रबंधन में 3R सिद्धांत का क्या अर्थ है?",
                    gu = "કચરા વ્યવસ્થાપનમાં 3R અભિગમનો અર્થ શું છે?"
                ),
                options = listOf(
                    LocalizedText("Reduce, Reuse, Recycle", "Reduce, Reuse, Recycle", "Reduce, Reuse, Recycle"),
                    LocalizedText("Read, Remember, Revise", "Read, Remember, Revise", "Read, Remember, Revise"),
                    LocalizedText("Remove, Replace, Restart", "Remove, Replace, Restart", "Remove, Replace, Restart"),
                    LocalizedText("Repair, Rewire, Return", "Repair, Rewire, Return", "Repair, Rewire, Return")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "The 3R strategy promotes Reducing unnecessary electronic consumption, Reusing functional hardware, and Recycling broken parts safely.",
                    hi = "3R का अर्थ है: उपयोग घटाना (Reduce), पुनः उपयोग करना (Reuse), और पुनर्चक्रण करना (Recycle)।",
                    gu = "3R નો અર્થ છે: વપરાશ ઘટાડવો (Reduce), ફરીથી ઉપયોગ કરવો (Reuse), અને રિસાયકલ કરવું (Recycle)."
                )
            ),

            // Topic 10: Data Safety and Backup (Q28 - Q30)
            Question(
                id = "c1_q28",
                chapterId = 1,
                topicNumber = 10,
                questionNumber = 28,
                questionText = LocalizedText(
                    en = "What does the 3-2-1 backup strategy recommend for safe data storage?",
                    hi = "डेटा सुरक्षा की विश्वप्रसिद्ध '3-2-1 बैकअप रणनीति' क्या सिखाती है?",
                    gu = "ડેટા સુરક્ષાની '3-2-1 બેકઅપ વ્યૂહરચના' શું શીખવે છે?"
                ),
                options = listOf(
                    LocalizedText("3 copies of data, on 2 different media types, with 1 copy stored offsite or in cloud", "डेटा की 3 प्रतियां, 2 अलग-अलग मीडिया पर, और 1 प्रति दूरस्थ (ऑफसाइट/क्लाउड) में", "ડેટાની 3 નકલો, 2 અલગ-અલગ માધ્યમો પર, અને 1 નકલ ક્લાઉડ કે અન્ય સ્થળે"),
                    LocalizedText("3 passwords, 2 usernames, 1 computer", "3 पासवर्ड, 2 यूजरनेम, 1 कंप्यूटर", "3 પાસવર્ડ, 2 યુઝરનેમ, 1 કોમ્પ્યુટર"),
                    LocalizedText("Backup data only 3 times in 2 years for 1 hour", "2 साल में 1 घंटे के लिए 3 बार बैकअप", "2 વર્ષમાં 1 કલાક માટે 3 વાર બેકઅપ"),
                    LocalizedText("Delete files 3 times, save 2 times, restart 1 time", "3 बार डिलीट, 2 बार सेव, 1 बार रीस्टार्ट", "3 વાર ડિલીટ, 2 વાર સેવ, 1 વાર રિસ્ટાર્ટ")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "The 3-2-1 rule ensures that even if local hardware fails or is destroyed by fire, an offsite cloud copy survives.",
                    hi = "3-2-1 नियम यह सुनिश्चित करता है कि स्थानीय हार्ड डिस्क खराब होने या आग लगने पर भी क्लाउड बैकअप से डेटा वापस मिल सके।",
                    gu = "3-2-1 નિયમ સુનિશ્ચિત કરે છે કે લોકલ હાર્ડવેર બગડે તો પણ ક્લાઉડ બેકઅપમાંથી ડેટા સલામત મળી રહે."
                )
            ),
            Question(
                id = "c1_q29",
                chapterId = 1,
                topicNumber = 10,
                questionNumber = 29,
                questionText = LocalizedText(
                    en = "What is the primary role of a UPS (Uninterruptible Power Supply) during a power cut?",
                    hi = "बिजली गुल होने पर यूपीएस (UPS) का मुख्य कार्य क्या होता है?",
                    gu = "વીજળી જતી રહે ત્યારે યુપીએસ (UPS) નું મુખ્ય કાર્ય શું હોય છે?"
                ),
                options = listOf(
                    LocalizedText("Provides instant temporary battery power allowing students to save files and shutdown safely", "तुरंत बैटरी पावर देता है जिससे फाइलें सेव कर सुरक्षित शटडाउन किया जा सके", "તરત બેટરી પાવર આપે છે જેથી ફાઈલો સેવ કરી યોગ્ય શટડાઉન કરી શકાય"),
                    LocalizedText("Acts as a printer ink cartridge", "प्रिंटर इंक कार्ट्रिज का काम करता है", "પ્રિન્ટર શાહી કાર્ટ્રીજ તરીકે કામ કરે છે"),
                    LocalizedText("Increases monitor display pixels", "मॉनिटर के पिक्सल बढ़ाता है", "મોનિટરના પિક્સેલ વધારે છે"),
                    LocalizedText("Provides free high-speed broadband", "फ्री हाई-स्पीड ब्रॉडबैंड देता है", "મફત ઇન્ટરનેટ પૂરું પાડે છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "A UPS bridges power interruptions, preventing sudden power loss that causes hard drive head crashes and corrupted open files.",
                    hi = "UPS अचानक बिजली जाने पर बैटरी बैकअप देता है ताकि बिना डेटा खोए कंप्यूटर को सामान्य रूप से बंद किया जा सके।",
                    gu = "UPS અચાનક વીજળી જતા બેટરી બેકઅપ આપે છે જેથી ફાઈલ કરપ્ટ થયા વગર સિસ્ટમ સુરક્ષિત બંધ કરી શકાય."
                )
            ),
            Question(
                id = "c1_q30",
                chapterId = 1,
                topicNumber = 10,
                questionNumber = 30,
                questionText = LocalizedText(
                    en = "Why should you always click 'Safely Remove Hardware and Eject Media' before unplugging a USB flash drive?",
                    hi = "USB पेन ड्राइव निकालने से पहले हमेशा 'Safely Remove / Eject' पर क्लिक क्यों करना चाहिए?",
                    gu = "USB પેન ડ્રાઈવ બહાર કાઢતા પહેલાં હંમેશા 'Safely Remove / Eject' શા માટે કરવું જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("Ensures all pending write operations are completed and prevents file system corruption", "यह सुनिश्चित करता है कि डेटा लेखन पूरा हो चुका है और फाइल खराब न हो", "ખાતરી કરે છે કે ડેટા લખાણ પૂરું થઈ ગયું છે અને ફાઈલ બગડે નહીં"),
                    LocalizedText("Charges the USB drive battery", "पेन ड्राइव की बैटरी चार्ज करता है", "પેન ડ્રાઈવની બેટરી ચાર્જ કરે છે"),
                    LocalizedText("Cleans dust from USB connector", "USB कनेक्टर से धूल साफ करता है", "USB કનેક્ટર પરથી ધૂળ સાફ કરે છે"),
                    LocalizedText("Formats the drive automatically", "पेन ड्राइव को अपने आप फॉर्मेट कर देता है", "પેન ડ્રાઈવને આપમેળે ફોર્મેટ કરે છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Operating systems cache file writes; ejecting flushes all cached data to disk safely before power is severed.",
                    hi = "Eject करने से ऑपरेटिंग सिस्टम का सारा पेंडिंग डेटा पेन ड्राइव में सुरक्षित सेव हो जाता है और फाइल करप्ट नहीं होती।",
                    gu = "Eject કરવાથી ઓપરેટિંગ સિસ્ટમનો બાકી ડેટા ડ્રાઈવમાં સુરક્ષિત લખાઈ જાય છે અને ફાઈલ સિસ્ટમ બગડતી નથી."
                )
            ),

            // Topic 11: Basic Cyber Safety (Q31 - Q33)
            Question(
                id = "c1_q31",
                chapterId = 1,
                topicNumber = 11,
                questionNumber = 31,
                questionText = LocalizedText(
                    en = "What is 'Phishing' in the context of cyber security?",
                    hi = "साइबर सुरक्षा के संदर्भ में 'फ़िशिंग' (Phishing) क्या है?",
                    gu = "સાયબર સુરક્ષાના સંદર્ભમાં 'ફિશિંગ' (Phishing) શું છે?"
                ),
                options = listOf(
                    LocalizedText("Fraudulent emails/messages designed to deceive users into revealing passwords and bank details", "पासवर्ड और बैंक विवरण चुराने के लिए भेजे जाने वाले फर्जी और धोखेबाज ईमेल/संदेश", "પાસવર્ડ અને બેંક વિગતો ચોરવા માટે મોકલવામાં આવતા છેતરપિંડીવાળા ઈમેલ/મેસેજ"),
                    LocalizedText("Catching fish with a computer mouse", "कंप्यूटर माउस से मछली पकड़ना", "કોમ્પ્યુટર માઉસ વડે માછલી પકડવી"),
                    LocalizedText("Connecting two computers with a blue cable", "नीले केबल से दो कंप्यूटर जोड़ना", "વાદળી કેબલથી બે કોમ્પ્યુટર જોડવા"),
                    LocalizedText("Designing website banner graphics", "वेबसाइट बैनर डिजाइन करना", "વેબસાઇટ બેનર ડિઝાઇન કરવા")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Phishing attacks use deceptive emails disguised as legitimate organizations to lure victims into divulging sensitive login credentials.",
                    hi = "फ़िशिंग एक साइबर अपराध है जिसमें फर्जी ईमेल या लिंक भेजकर लोगों के पासवर्ड और गोपनीय जानकारी चुराई जाती है।",
                    gu = "ફિશિંગ એ સાયબર ગુનો છે જેમાં નકલી ઈમેલ કે લિંક મોકલીને લોકોના પાસવર્ડ અને ગુપ્ત માહિતી પડાવી લેવામાં આવે છે."
                )
            ),
            Question(
                id = "c1_q32",
                chapterId = 1,
                topicNumber = 11,
                questionNumber = 32,
                questionText = LocalizedText(
                    en = "Which of the following represents the strongest password structure?",
                    hi = "निम्नलिखित में से सबसे मजबूत पासवर्ड संरचना कौन सी है?",
                    gu = "નીચેનામાંથી કયું સૌથી મજબૂત પાસવર્ડનું ઉદાહરણ છે?"
                ),
                options = listOf(
                    LocalizedText("12345678", "12345678", "12345678"),
                    LocalizedText("password", "password", "password"),
                    LocalizedText("C0pa#Learn@2026", "C0pa#Learn@2026", "C0pa#Learn@2026"),
                    LocalizedText("admin123", "admin123", "admin123")
                ),
                correctOptionIndex = 2,
                explanation = LocalizedText(
                    en = "Strong passwords combine uppercase and lowercase letters, numbers, and special symbols, making them highly resistant to brute-force attacks.",
                    hi = "मजबूत पासवर्ड में बड़े और छोटे अक्षर, अंक और विशेष प्रतीक (जैसे @, #) शामिल होते हैं, जिससे उसे क्रैक करना असंभव होता है।",
                    gu = "મજબૂત પાસવર્ડમાં કેપિટલ અને સ્મોલ અક્ષરો, નંબરો અને સ્પેશિયલ સિમ્બોલ (@, #) નો સમાવેશ થાય છે."
                )
            ),
            Question(
                id = "c1_q33",
                chapterId = 1,
                topicNumber = 11,
                questionNumber = 33,
                questionText = LocalizedText(
                    en = "What is Two-Factor Authentication (2FA) and why is it important?",
                    hi = "टू-फैक्टर ऑथेंटिकेशन (2FA) क्या है और यह क्यों महत्वपूर्ण है?",
                    gu = "ટુ-ફેક્ટર ઓથેન્ટિકેશન (2FA) શું છે અને તે કેમ મહત્વપૂર્ણ છે?"
                ),
                options = listOf(
                    LocalizedText("Requires two pieces of evidence (e.g. password + phone OTP) before granting login access", "लॉगिन के लिए दो स्तरों की सुरक्षा (जैसे पासवर्ड + फोन ओटीपी) की आवश्यकता होती है", "લૉગિન માટે બે પુરાવા (પાસવર્ડ + ફોન OTP) જરૂરી બનાવે છે"),
                    LocalizedText("Doubles the typing speed of keyboard", "कीबोर्ड की टाइपिंग गति को दोगुना करता है", "કીબોર્ડ ટાઈપિંગ સ્પીડ ડબલ કરે છે"),
                    LocalizedText("Connects two monitors together", "दो मॉनिटरों को एक साथ जोड़ता है", "બે મોનિટરને એકસાથે જોડે છે"),
                    LocalizedText("Permits two people to use same keyboard", "दो लोगों को एक ही कीबोर्ड उपयोग करने देता है", "બે લોકોને એક જ કીબોર્ડ વાપરવા દે છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "2FA prevents unauthorized account access even if an attacker manages to guess or steal your primary password.",
                    hi = "2FA सुरक्षा की दोहरी परत प्रदान करता है; यदि कोई आपका पासवर्ड जान भी ले, तो वह बिना फोन ओटीपी के लॉगिन नहीं कर सकता।",
                    gu = "2FA બેવડી સુરક્ષા પૂરી પાડે છે; જો કોઈ પાસવર્ડ જાણી લે તો પણ તે ફોન OTP વગર લૉગિન કરી શકતું નથી."
                )
            ),

            // Topic 12: Computer Lab Safety Rules (Q34 - Q36)
            Question(
                id = "c1_q34",
                chapterId = 1,
                topicNumber = 12,
                questionNumber = 34,
                questionText = LocalizedText(
                    en = "Why should you never connect personal USB drives into lab computers without instructor permission?",
                    hi = "शिक्षक की अनुमति के बिना लैब के कंप्यूटरों में निजी पेन ड्राइव क्यों नहीं लगानी चाहिए?",
                    gu = "શિક્ષકની પરવાનગી વગર લેબના કોમ્પ્યુટરમાં અંગત પેન ડ્રાઈવ શા માટે ન જોડવી જોઈએ?"
                ),
                options = listOf(
                    LocalizedText("They can transmit viruses, worms and ransomware across the entire lab network", "वे पूरी लैब नेटवर्क में वायरस, वॉर्म और रैनसमवेयर फैला सकते हैं", "તે સમગ્ર લેબ નેટવર્કમાં વાયરસ, વોર્મ અને રેન્સમવેર ફેલાવી શકે છે"),
                    LocalizedText("They drain computer monitor battery", "वे मॉनिटर की बैटरी खत्म करते हैं", "તે મોનિટરની બેટરી ખલાસ કરે છે"),
                    LocalizedText("They make screen colors look inverted", "वे स्क्रीन के रंग उल्टे कर देते हैं", "તે સ્ક્રીનના રંગો ઉલટાવી નાખે છે"),
                    LocalizedText("They increase lab room temperature", "वे कमरे का तापमान बढ़ाते हैं", "તે રૂમનું તાપમાન વધારે છે")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Untested external storage drives are the most common carrier of dangerous malware that can cripple educational networks.",
                    hi = "निजी पेन ड्राइव में छुपे खतरनाक वायरस पूरी लैब के कंप्यूटरों और नेटवर्क सर्वर को एक झटके में संक्रमित कर सकते हैं।",
                    gu = "અજાણી પેન ડ્રાઈવમાં રહેલા વાયરસ આખી લેબના કોમ્પ્યુટર્સ અને સર્વરને સંક્રમિત કરી શકે છે."
                )
            ),
            Question(
                id = "c1_q35",
                chapterId = 1,
                topicNumber = 12,
                questionNumber = 35,
                questionText = LocalizedText(
                    en = "What is the correct protocol for shutting down a computer in the lab?",
                    hi = "लैब में कंप्यूटर को बंद (Shutdown) करने का सही तरीका क्या है?",
                    gu = "લેબમાં કોમ્પ્યુટરને યોગ્ય રીતે શટડાઉન કરવાની રીત કઈ છે?"
                ),
                options = listOf(
                    LocalizedText("Click Start > Shut Down, wait for system to power off, then turn off monitor and wall switches", "Start > Shut Down पर क्लिक करें, सिस्टम बंद होने तक प्रतीक्षा करें, फिर मॉनिटर और वॉल स्विच बंद करें", "Start > Shut Down પર ક્લિક કરો, સિસ્ટમ બંધ થાય ત્યાં સુધી રાહ જુઓ, પછી મોનિટર અને વોલ સ્વિચ બંધ કરો"),
                    LocalizedText("Directly switch off the wall power switch while Windows is loading", "विंडोज चलते समय सीधे दीवार का बटन दबा दें", "વિન્ડોઝ ચાલુ હોય ત્યારે જ સીધી દિવાલની સ્વિચ બંધ કરી દેવી"),
                    LocalizedText("Pull out the power cord from back of CPU", "सीपीयू के पीछे से बिजली का तार खींच लें", "સીપીયુની પાછળથી પાવર વાયર ખેંચી લેવો"),
                    LocalizedText("Unplug the monitor cable only", "केवल मॉनिटर का केबल निकाल दें", "માત્ર મોનિટરનો કેબલ કાઢી નાખવો")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "A software shutdown flushes cache, writes registry logs, and safely parks hard disk heads, preventing data corruption.",
                    hi = "सॉफ्टवेयर शटडाउन करने से डिस्क ड्राइव सुरक्षित रूप से बंद होती है और ऑपरेटिंग सिस्टम की फाइलें खराब नहीं होतीं।",
                    gu = "સોફ્ટવેર શટડાઉન કરવાથી ડિસ્ક હેડ સુરક્ષિત બંધ થાય છે અને ઓપરેટિંગ સિસ્ટમની ફાઈલો કરપ્ટ થતી નથી."
                )
            ),
            Question(
                id = "c1_q36",
                chapterId = 1,
                topicNumber = 12,
                questionNumber = 36,
                questionText = LocalizedText(
                    en = "What is the purpose of a Computer Lab SOP (Standard Operating Procedure)?",
                    hi = "कंप्यूटर लैब SOP (मानक संचालन प्रक्रिया) का मुख्य उद्देश्य क्या है?",
                    gu = "કોમ્પ્યુટર લેબ SOP (સ્ટાન્ડર્ડ ઓપરેટિંગ પ્રોસિજર) નો મુખ્ય ઉદ્દેશ્ય શું છે?"
                ),
                options = listOf(
                    LocalizedText("To provide clear step-by-step guidelines for safe, orderly, and efficient lab operation", "लैब में सुरक्षित, व्यवस्थित और कुशल कार्य के लिए स्पष्ट चरणबद्ध नियम प्रदान करना", "લેબમાં સુરક્ષિત, વ્યવસ્થિત અને કાર્યક્ષમ કામગીરી માટે સ્પષ્ટ નિયમો પૂરા પાડવા"),
                    LocalizedText("To sell computer parts to outsiders", "बाहरी लोगों को कंप्यूटर पुर्जे बेचना", "બહારના લોકોને કોમ્પ્યુટર સાધનો વેચવા"),
                    LocalizedText("To play games during lectures", "क्लास के दौरान गेम खेलना", "લેક્ચર દરમિયાન ગેમ્સ રમવી"),
                    LocalizedText("To replace regular exams with internet browsing", "परीक्षाओं को बंद करना", "પરીક્ષાઓ બંધ કરવી")
                ),
                correctOptionIndex = 0,
                explanation = LocalizedText(
                    en = "Lab SOPs set clear safety rules and operational steps so every student handles expensive computing equipment responsibly and safely.",
                    hi = "SOP सुनिश्चित करता है कि सभी छात्र लैब के नियमों का पालन करें और सुरक्षित व अनुशासित ढंग से कंप्यूटर सीखें।",
                    gu = "SOP સુનિશ્ચિત કરે છે કે તમામ વિદ્યાર્થીઓ સલામતી નિયમોનું પાલન કરે અને શિસ્તબદ્ધ રીતે કોમ્પ્યુટર શીખે."
                )
            )
        )
    }
}
