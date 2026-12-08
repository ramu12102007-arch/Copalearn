package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter1Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        // Topic 1 Questions (1-6)
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "What is the primary role of an Online UPS in a COPA computer laboratory?",
                hi = "कोपा कंप्यूटर लैब में ऑनलाइन यूपीएस की मुख्य भूमिका क्या है?",
                gu = "કોપા કોમ્પ્યુટર લેબમાં ઓનલાઈન યુપીએસની મુખ્ય ભૂમિકા શું છે?"
            ),
            options = listOf(
                LocalizedText("Increase Internet download speed", "इंटरनेट डाउनलोड गति बढ़ाना", "ઇન્ટરનેટ ડાઉનલોડ સ્પીડ વધારવી"),
                LocalizedText("Provide zero transfer-time power backup and voltage regulation", "शून्य ट्रांसफर समय के साथ पावर बैकअप और वोल्टेज विनियमन प्रदान करना", "ઝીરો ટ્રાન્સફર ટાઇમ પાવર બેકઅપ અને વોલ્ટેજ નિયમન પૂરું પાડવું"),
                LocalizedText("Cool the computer processor during heavy tasks", "भारी कार्यों के दौरान सीपीयू प्रोसेसर को ठंडा करना", "સીપીયુ પ્રોસેસરને ઠંડુ રાખવું"),
                LocalizedText("Store operating system backup files", "ऑपरेटिंग सिस्टम बैकअप फाइलें स्टोर करना", "ઓપરેટિંગ સિસ્ટમ બેકઅપ ફાઇલો સાચવવી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "An Online UPS delivers constant, pure sine-wave 230V AC power with 0 ms transfer time, preventing data loss and hardware damage during power outages.",
                hi = "ऑनलाइन यूपीएस 0 मिलीसेकंड ट्रांसफर समय के साथ निरंतर शुद्ध 230V एसी बिजली प्रदान करता है, जिससे पावर कट होने पर डेटा सुरक्षित रहता है।",
                gu = "ઓનલાઇન યુપીએસ 0 મિલીસેકન્ડમાં અવિરત 230V AC પાવર આપી ડેટા લોસ અને હાર્ડવેરને નુકસાન થતું અટકાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 1,
            question = LocalizedText(
                en = "What device trips instantly to protect human life against electrical leakage in a computer lab?",
                hi = "कंप्यूटर लैब में विद्युत रिसाव होने पर मानव जीवन की रक्षा के लिए कौन सा उपकरण तुरंत ट्रिप होता है?",
                gu = "કોમ્પ્યુટર લેબમાં કરંટ લીકેજ સામે માનવ જીવનની રક્ષા માટે કયું સાધન તરત ટ્રીપ થાય છે?"
            ),
            options = listOf(
                LocalizedText("Step-down Transformer", "स्टेप-डाउन ट्रांसफार्मर", "સ્ટેપ-ડાઉન ટ્રાન્સફોર્મર"),
                LocalizedText("Ethernet Switch", "ईथरनेट स्विच", "ઇથરનેટ સ્વીચ"),
                LocalizedText("RCCB / ELCB (Residual Current Circuit Breaker)", "आरसीसीबी / ईएलसीबी (RCCB / ELCB)", "RCCB / ELCB"),
                LocalizedText("Capacitor Bank", "कैपेसिटर बैंक", "કેપેસિટર બેંક")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "An RCCB/ELCB senses dangerous leakage current exceeding 30mA leaking to ground and cuts power within 30 milliseconds.",
                hi = "RCCB/ELCB 30mA से अधिक करंट लीकेज को पहचानकर 30 मिलीसेकंड के भीतर बिजली काट देता है।",
                gu = "RCCB/ELCB 30mA થી વધુ કરંટ લીકેજ થતાં 30 મિલીસેકન્ડમાં પાવર કટ કરી દે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 1,
            question = LocalizedText(
                en = "In a properly earthed computer laboratory socket, what should be the AC voltage between Neutral and Earth?",
                hi = "उचित अर्थिंग वाले कंप्यूटर लैब सॉकेट में न्यूट्रल और अर्थ के बीच एसी वोल्टेज कितना होना चाहिए?",
                gu = "યોગ્ય અર્થિંગવાળા કોમ્પ્યુટર લેબ સોકેટમાં ન્યુટ્રલ અને અર્થ વચ્ચે કેટલો વોલ્ટેજ હોવો જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Less than 2 Volts AC", "2 वोल्ट एसी से कम", "2 વોલ્ટ AC કરતાં ઓછો"),
                LocalizedText("Exactly 230 Volts AC", "बिल्कुल 230 वोल्ट एसी", "બરાબર 230 વોલ્ટ AC"),
                LocalizedText("Greater than 110 Volts AC", "110 वोल्ट एसी से अधिक", "110 વોલ્ટ AC કરતાં વધુ"),
                LocalizedText("Between 40 and 60 Volts AC", "40 से 60 वोल्ट एसी के बीच", "40 થી 60 વોલ્ટ AC વચ્ચે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "A healthy low-resistance grounding system maintains Neutral-to-Earth voltage below 2V AC to eliminate shock hazards.",
                hi = "एक अच्छी अर्थिंग प्रणाली में न्यूट्रल और अर्थ के बीच का वोल्टेज 2V एसी से कम होना चाहिए।",
                gu = "સારી અર્થિંગ સિસ્ટમમાં ન્યુટ્રલ અને અર્થ વચ્ચેનો વોલ્ટેજ 2V AC થી નીચે રહેવો જોઈએ."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 1,
            question = LocalizedText(
                en = "What is the purpose of the Emergency Power Off (EPO) button in the lab?",
                hi = "लैब में इमरजेंसी पावर ऑफ (EPO) बटन का उद्देश्य क्या है?",
                gu = "લેબમાં ઇમરજન્સી પાવર ઓફ (EPO) બટનનો હેતુ શું છે?"
            ),
            options = listOf(
                LocalizedText("Restart the network router", "नेटवर्क राउटर को रीस्टार्ट करना", "નેટવર્ક રાઉટર રીસ્ટાર્ટ કરવું"),
                LocalizedText("Instantly de-energize all electrical computer circuits during an emergency", "आपात स्थिति में सभी कंप्यूटर सर्किट की बिजली तुरंत काटना", "કટોકટીમાં સમગ્ર લેબનો પાવર તાત્કાલિક બંધ કરવો"),
                LocalizedText("Increase air-conditioner cooling", "एसी की कूलिंग बढ़ाना", "એસી કૂલિંગ વધારવું"),
                LocalizedText("Dim classroom lighting for projectors", "प्रोजेक्टर के लिए रोशनी कम करना", "પ્રોજેક્ટર માટે લાઈટો ધીમી કરવી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The EPO push-button switch shuts down all mains power feeding the lab's workstation outlets in a single stroke.",
                hi = "ईपीओ स्विच एक ही झटके में पूरी प्रयोगशाला के कंप्यूटर आउटलेट्स की बिजली बंद कर देता है।",
                gu = "EPO સ્વીચ એક જ ઝાટકે સમગ્ર લેબના વર્કસ્ટેશનોનો પાવર બંધ કરી દે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 5,
            topicId = 1,
            question = LocalizedText(
                en = "Why are open drinks and water bottles strictly prohibited near computer workstations?",
                hi = "कंप्यूटर वर्कस्टेशन के पास खुले पेय और पानी की बोतलें सख्त वर्जित क्यों हैं?",
                gu = "કોમ્પ્યુટર ટેબલ પાસે પાણીની બોટલ કે પીણાં પર સખત મનાઈ કેમ છે?"
            ),
            options = listOf(
                LocalizedText("Liquids attract insects that damage network cables", "तरल पदार्थ कीड़े आकर्षित करते हैं जो तार काटते हैं", "પ્રવાહી જીવજંતુઓને આકર્ષે છે"),
                LocalizedText("Spilled liquids cause short circuits, component destruction, and shock risks", "छलके तरल पदार्थ से शॉर्ट सर्किट, उपकरण क्षति और करंट का खतरा होता है", "ઢોળાયેલું પ્રવાહી શોર્ટ સર્કિટ અને શોકનું જોખમ સર્જે છે"),
                LocalizedText("Bottles block the monitor screen view", "बोतलें मॉनिटर स्क्रीन देखने में बाधा डालती हैं", "બોટલો સ્ક્રીન જોવા આડે આવે છે"),
                LocalizedText("Water changes the ambient humidity levels", "पानी से कमरे की नमी बदल जाती है", "પાણીથી રૂમનું વાતાવરણ બદલાય છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Spilled liquids seep into keyboards, sockets, and CPU vents, creating high current short circuits and shock hazards.",
                hi = "गिरा हुआ तरल कीबोर्ड और सॉकेट्स में जाकर शॉर्ट सर्किट और करंट का खतरा पैदा करता है।",
                gu = "ઢોળાયેલું પાણી કીબોર્ડ અને સોકેટ્સમાં પ્રવેશી શોર્ટ સર્કિટ અને કરંટનું ગંભીર જોખમ ઉભું કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 1,
            question = LocalizedText(
                en = "How should a student unplug an electrical cable from a wall socket safely?",
                hi = "एक छात्र को दीवार के सॉकेट से बिजली का केबल सुरक्षित रूप से कैसे निकालना चाहिए?",
                gu = "વિદ્યાર્થીએ સોકેટમાંથી પાવર પ્લગ સુરક્ષિત રીતે કેવી રીતે કાઢવો જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Yank the wire cord from 2 meters away", "2 मीटर दूर से तार को झटका देकर खींचें", "દૂરથી વાયર ખેંચીને ઝાટકો મારવો"),
                LocalizedText("Switch off socket first, then firmly grip the molded plug body to pull out", "पहले सॉकेट बंद करें, फिर प्लग की बॉडी पकड़कर बाहर निकालें", "પહેલાં સ્વીચ બંધ કરવી, પછી પ્લગનું બોડી પકડીને અલગ કરવો"),
                LocalizedText("Wiggle the metal prongs with a metal screwdriver", "धातु के पेचकस से पिनों को हिलाएं", "સ્ક્રુડ્રાઈવરથી પિન હલાવવી"),
                LocalizedText("Pull using wet cloth for grip", "पकड़ के लिए गीले कपड़े का उपयोग करें", "ભીના કપડાંથી પકડીને ખેંચવો")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Always turn off the switch and pull by gripping the insulated plug housing, never by yanking the flexible cord.",
                hi = "हमेशा स्विच बंद करें और इंसुलेटेड प्लग बॉडी को पकड़कर निकालें, तार खींचकर कभी नहीं।",
                gu = "હંમેશા સ્વીચ બંધ કરો અને પ્લગનું ઇન્સ્યુલેટેડ હેડ પકડીને કાઢો, વાયર ખેંચીને ક્યારેય નહીં."
            )
        ),

        // Topic 2 Questions (7-12)
        PracticalQuizQuestion(
            id = 7,
            topicId = 2,
            question = LocalizedText(
                en = "What is the standard geometric shape and background color of a Warning safety sign?",
                hi = "चेतावनी सुरक्षा संकेत का मानक ज्यामितीय आकार और पृष्ठभूमि का रंग क्या है?",
                gu = "ચેતવણી સુરક્ષા સંકેતનો આકાર અને બેકગ્રાઉન્ડ રંગ કયો હોય છે?"
            ),
            options = listOf(
                LocalizedText("Equilateral Triangle with Yellow background", "पीली पृष्ठभूमि वाला समबाहु त्रिकोण", "પીળા બેકગ્રાઉન્ડવાળો ત્રિકોણ"),
                LocalizedText("Solid Blue Circle", "गहरा नीला वृत्त", "વાદળી વર્તુળ"),
                LocalizedText("Green Rectangle", "हरा आयत", "લીલો લંબચોરસ"),
                LocalizedText("Red Circle with diagonal slash", "तिरछी रेखा वाला लाल वृत्त", "ત્રાંસી લીટીવાળું લાલ વર્તુળ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "ISO 7010 specifies Warning signs as yellow triangles with black borders and black pictograms.",
                hi = "आईएसओ 7010 चेतावनी संकेतों को काले बॉर्डर और काले प्रतीक वाले पीले त्रिकोण के रूप में परिभाषित करता है।",
                gu = "ISO 7010 મુજબ ચેતવણી સંકેતો કાળી બોર્ડરવાળા પીળા ત્રિકોણ હોય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 2,
            question = LocalizedText(
                en = "A sign with a solid BLUE circle displaying white safety goggles indicates which category?",
                hi = "सफेद सुरक्षा चश्मा प्रदर्शित करने वाला नीला वृत्ताकार संकेत किस श्रेणी को दर्शाता है?",
                gu = "સફેદ સેફ્ટી ગોગલ્સ દર્શાવતું વાદળી ગોળાકાર ચિહ્ન કઈ શ્રેણી દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("Prohibition Sign (Do Not)", "निषेध संकेत (मनाही)", "નિષેધ સંકેત (મનાઈ)"),
                LocalizedText("Mandatory Sign (Compulsory protective action)", "अनिवार्य संकेत (अनिवार्य सुरक्षा कार्रवाई)", "ફરજિયાત સંકેત (ફરજિયાત સુરક્ષા પગલું)"),
                LocalizedText("General Information Sign", "सामान्य सूचना संकेत", "સામાન્ય માહિતી સંકેત"),
                LocalizedText("Chemical Danger Sign", "रासायनिक खतरा संकेत", "રાસાયણિક જોખમ સંકેત")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Blue circles are Mandatory signs indicating compulsory actions that trainees must execute (e.g. Wear Eye Protection).",
                hi = "नीले वृत्त अनिवार्य संकेत होते हैं जो अनिवार्य सुरक्षा कार्रवाई का निर्देश देते हैं।",
                gu = "વાદળી વર્તુળો ફરજિયાત સંકેતો છે જે ફરજિયાત પાલન કરવાના પગલાં દર્શાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 9,
            topicId = 2,
            question = LocalizedText(
                en = "What does a circular sign with a red border, white background, and a 45° diagonal slash across a cigarette represent?",
                hi = "लाल बॉर्डर, सफेद पृष्ठभूमि और सिगरेट पर 45° तिरछी रेखा वाला वृत्ताकार संकेत क्या दर्शाता है?",
                gu = "લાલ બોર્ડર, સફેદ બેકગ્રાઉન્ડ અને સિગરેટ પર ત્રાંસી લીટીવાળું ચિહ્ન શું દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("Designated Smoking Area", "धूम्रपान क्षेत्र", "ધૂમ્રપાન ઝોન"),
                LocalizedText("No Smoking (Prohibition)", "धूम्रपान निषेध (निषेध संकेत)", "ધૂમ્રપાન મનાઈ (નિષેધ)"),
                LocalizedText("Fire Alarm Location", "फायर अलार्म का स्थान", "ફાયર એલાર્મ"),
                LocalizedText("First Aid Station", "प्राथमिक चिकित्सा केंद्र", "પ્રાથમિક સારવાર")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "A red circle with diagonal crossbar over a symbol is a Prohibition sign indicating the action is strictly forbidden.",
                hi = "लाल वृत्त में विकर्ण रेखा वाला संकेत निषेध दर्शाता है, जिसका अर्थ है कि यह कार्य पूर्णतः प्रतिबंधित है।",
                gu = "લાલ વર્તુળમાં ત્રાંસી લીટી એ નિષેધ સંકેત છે જે દર્શાવે છે કે આ કાર્ય કરવાની સખત મનાઈ છે."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 2,
            question = LocalizedText(
                en = "Which background color is internationally reserved for Emergency Escape routes and First Aid signs?",
                hi = "आपातकालीन निकास मार्गों और प्राथमिक चिकित्सा संकेतों के लिए अंतरराष्ट्रीय स्तर पर कौन सा रंग आरक्षित है?",
                gu = "ઈમરજન્સી એક્ઝિટ અને પ્રાથમિક સારવાર સંકેતો માટે કયો રંગ અનામત છે?"
            ),
            options = listOf(
                LocalizedText("Green", "हरा (Green)", "લીલો (Green)"),
                LocalizedText("Bright Yellow", "चमकीला पीला", "પીળો"),
                LocalizedText("Dark Red", "गहरा लाल", "લાલ"),
                LocalizedText("Orange", "नारंगी", "નારંગી")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Green rectangles/squares with white pictograms designate safe conditions, emergency evacuation exits, and first aid facilities.",
                hi = "सफेद प्रतीक वाले हरे आयत सुरक्षित स्थिति, आपातकालीन निकास और प्राथमिक चिकित्सा को दर्शाते हैं।",
                gu = "લીલા લંબચોરસ કે ચોરસ સલામત સ્થિતિ, ઈમરજન્સી એક્ઝિટ અને ફર્સ્ટ એઇડ દર્શાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 2,
            question = LocalizedText(
                en = "What is indicated by the GHS diamond symbol containing a skull and crossbones?",
                hi = "खोपड़ी और क्रॉस हड्डियों वाले GHS डायमंड प्रतीक द्वारा क्या इंगित किया जाता है?",
                gu = "ખોપરી અને ક્રોસ હાડકાંવાળું GHS પ્રતીક શું દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("Biohazard waste", "बायोहैजर्ड कचरा", "બાયોહેઝાર્ડ કચરો"),
                LocalizedText("Acute Toxicity / Deadly Poison", "अत्यधिक विषाक्तता / जानलेवा जहर (Acute Toxicity)", "તીવ્ર ઝેરી પદાર્થ / જીવલેણ ઝેર"),
                LocalizedText("Low battery voltage", "कम बैटरी वोल्टेज", "ઓછો બેટરી વોલ્ટેજ"),
                LocalizedText("Corrosive acid", "संक्षारक एसिड", "એસિડ")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The skull and crossbones symbol indicates acute toxicity; contact or inhalation can lead to fatal chemical poisoning.",
                hi = "खोपड़ी और हड्डियों का प्रतीक अत्यधिक विषैले पदार्थों को दर्शाता है जो जानलेવા साबित हो सकते हैं।",
                gu = "ખોપરી અને હાડકાંનું ચિહ્ન અત્યંત ઝેરી પદાર્થ દર્શાવે છે જે જીવલેણ સાબિત થઈ શકે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 2,
            question = LocalizedText(
                en = "Which symbol features a lightning bolt inside a yellow triangle?",
                hi = "पीले त्रिकोण के अंदर बिजली की कौंध (लाइटनिंग बोल्ट) किस खतरे को दर्शाती है?",
                gu = "પીળા ત્રિકોણમાં વીજળીનું ચિહ્ન કયો ખતરો દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("High-speed network connection", "हाई-स्पीड इंटरनेट कनेक्शन", "હાઈ-સ્પીડ નેટવર્ક"),
                LocalizedText("Electrical Hazard / High Voltage Risk", "विद्युत खतरा / हाई वोल्टेज जोखिम (Electrical Hazard)", "ઇલેક્ટ્રિકલ જોખમ / હાઈ વોલ્ટેજ"),
                LocalizedText("Fast CPU clock frequency", "तेज सीपीयू क्लॉक फ्रीक्वेंसी", "ઝડપી સીપીયુ"),
                LocalizedText("Weather thunderstorm alert", "मौसम आंधी चेतावनी", "તોફાનની ચેતવણી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The yellow triangle with lightning bolt warns of dangerous high voltages and electrocution hazards.",
                hi = "बिजली के प्रतीक वाला पीला त्रिकोण खतरनाक उच्च वोल्टेज और करंट के खतरे की चेतावनी देता है।",
                gu = "પીળો ત્રિકોણ અને વીજળીનું ચિહ્ન હાઈ વોલ્ટેજ અને કરંટ લાગવાના જોખમની ચેતવણી આપે છે."
            )
        ),

        // Topic 3 Questions (13-18)
        PracticalQuizQuestion(
            id = 13,
            topicId = 3,
            question = LocalizedText(
                en = "Why must water NEVER be sprayed onto an electrical fire in the lab?",
                hi = "लैब में बिजली की आग पर पानी कभी क्यों नहीं छिड़कना चाहिए?",
                gu = "લેબમાં ઇલેક્ટ્રિકલ આગ પર પાણી કેમ ક્યારેય ન છાંટવું જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Water evaporates too fast to extinguish fire", "पानी बहुत जल्दी वाष्पीकृत हो जाता है", "પાણી ઝડપથી વરાળ બની જાય છે"),
                LocalizedText("Water conducts electricity and transmits lethal shock directly to the operator", "पानी बिजली का सुचालक है और ऑपरेटर को जानलेवा करंट लगाता है", "પાણી વીજળીનું વાહક હોવાથી છાંટનારને જીવલેણ શોક આપે છે"),
                LocalizedText("Water ruins the paint on computer cabinets", "पानी से कैबिनेट का पेंट खराब हो जाता है", "કેબિનેટનો કલર બગડે છે"),
                LocalizedText("Water produces freezing frostbite", "पानी से फ्रॉस्टबाइट होता है", "પાણીથી ઠંડક લાગે છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Water conducts electric current through its stream back to the rescuer, resulting in severe injury or fatal electrocution.",
                hi = "पानी की धार से होकर बिजली का करंट व्यक्ति तक पहुंच जाता है, जिससे जानलेवा झटका लगता है।",
                gu = "પાણી દ્વારા વિદ્યુત પ્રવાહ સીધો વ્યક્તિના શરીરમાં પ્રવેશી જીવલેણ આંચકો આપે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 14,
            topicId = 3,
            question = LocalizedText(
                en = "What is the very first step in the 4-step emergency fire response protocol?",
                hi = "4-चरणीय आपातकालीन अग्नि प्रतिक्रिया प्रोटोकॉल में सबसे पहला कदम क्या है?",
                gu = "4-પગલાંની ફાયર ઈમરજન્સી પ્રક્રિયામાં સૌથી પહેલું પગલું શું છે?"
            ),
            options = listOf(
                LocalizedText("Pack your laptop and textbooks into your bag", "अपना लैपटॉप और किताबें बैग में पैक करें", "લેપટોપ અને પુસ્તકો બેગમાં ભરવા"),
                LocalizedText("Raise the alarm immediately (shout 'Fire' and activate fire alarm switch)", "तुरंत अलार्म बजाएं ('आग' चिल्लाएं और अलार्म बटन दबाएं)", "તરત એલાર્મ વગાડો ('આગ' બૂમ પાડો અને સ્વીચ દબાવો)"),
                LocalizedText("Open all windows to let in fresh air", "ताजी हवा के लिए सभी खिड़कियां खोलें", "બધી બારીઓ ખોલવી"),
                LocalizedText("Attempt to pour cold water on burning wires", "जलते तारों पर ठंडा पानी डालने का प्रयास करें", "વાયરો પર પાણી રેડવું")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Step 1 is always to Raise the Alarm to alert everyone in the building and trigger emergency evacuation.",
                hi = "पहला कदम हमेशा अलार्म बजाना है ताकि इमारत में मौजूद सभी लोग सुरक्षित निकलने के लिए सचेत हो सकें।",
                gu = "પ્રથમ પગલું હંમેશા એલાર્મ વગાડવાનું છે જેથી બધાને તાત્કાલિક બહાર નીકળવાની ચેતવણી મળે."
            )
        ),
        PracticalQuizQuestion(
            id = 15,
            topicId = 3,
            question = LocalizedText(
                en = "Which two fire extinguishers are safe for electrical equipment fires?",
                hi = "बिजली के उपकरणों की आग के लिए कौन से दो अग्निशामक सुरक्षित हैं?",
                gu = "ઇલેક્ટ્રિકલ સાધનોની આગ માટે કયા બે અગ્નિશામકો સલામત છે?"
            ),
            options = listOf(
                LocalizedText("Water and Foam", "पानी और फोम", "વોટર અને ફોમ"),
                LocalizedText("Carbon Dioxide (CO2) and Dry Chemical Powder", "कार्बन डाइऑक्साइड (CO2) और ड्राई केमिकल पाउडर", "કાર્બન ડાયોક્સાઇડ (CO2) અને ડ્રાય કેમિકલ પાવડર"),
                LocalizedText("Wet Chemical and Water Mist", "वेट केमिकल और वाटर मिस्ट", "વેટ કેમિકલ અને વોટર મિસ્ટ"),
                LocalizedText("Soda Acid and Foam", "सोडा एसिड और फोम", "સોડા એસિડ અને ફોમ")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "CO2 and Dry Powder use non-conductive extinguishing agents that do not transmit electricity.",
                hi = "CO2 और ड्राई पाउडर बिजली के अचालक पदार्थों का उपयोग करते हैं जो करंट प्रवाहित नहीं होने देते।",
                gu = "CO2 અને ડ્રાય પાવડર વિદ્યુતના અવાહક હોવાથી કરંટ પસાર થવા દેતા નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 16,
            topicId = 3,
            question = LocalizedText(
                en = "Why should power be disconnected (EPO or main breakers) before fighting an electrical fire?",
                hi = "बिजली की आग बुझाने से पहले बिजली (ईपीओ या मुख्य ब्रेकर) क्यों काटनी चाहिए?",
                gu = "ઇલેક્ટ્રિકલ આગ ઓલવતા પહેલા પાવર કેમ કટ કરવો જોઈએ?"
            ),
            options = listOf(
                LocalizedText("It eliminates the electric arc ignition source and prevents electrocution", "यह विद्युत चिंगारी के स्रोत को खत्म करता है और करंट से बचाता है", "તે તણખાનું મૂળ કારણ દૂર કરે છે અને શોકથી બચાવે છે"),
                LocalizedText("It prevents the building's monthly electricity bill from increasing", "यह बिजली के बिल को बढ़ने से रोकता है", "વીજળીનું બિલ વધતું અટકાવે છે"),
                LocalizedText("It automatically resets the operating system", "यह ऑपरेटिंग सिस्टम को रीसेट करता है", "ઓપરેટિંગ સિસ્ટમ રીસેટ કરે છે"),
                LocalizedText("It starts the fire engine pump", "यह दमकल के पंप को चालू करता है", "ફાયર એન્જિન ચાલુ કરે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "De-energizing the circuit eliminates continuous heat generation and converts the fire into a standard Class A combustion.",
                hi = "बिजली बंद करने से लगातार चिंगारी बनना बंद हो जाता है और करंट का खतरा समाप्त हो जाता है।",
                gu = "પાવર બંધ કરવાથી તણખા બંધ થાય છે અને કરંટ લાગવાનું જોખમ રહેતું નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 17,
            topicId = 3,
            question = LocalizedText(
                en = "If an evacuation corridor is filled with thick, hot smoke, how should you escape?",
                hi = "यदि निकास गलियारा घने, गर्म धुएं से भरा हो, तो आपको कैसे बाहर निकलना चाहिए?",
                gu = "જો બહાર નીકળવાનો રસ્તો ધુમાડાથી ભરેલો હોય તો કેવી રીતે નીકળવું?"
            ),
            options = listOf(
                LocalizedText("Run upright while holding your breath", "सांस रोककर तेजी से सीधे दौड़ें", "શ્વાસ રોકીને સીધા દોડવું"),
                LocalizedText("Crawl low on hands and knees beneath the rising smoke layer", "हाथों और घुटनों के बल फर्श के करीब झुककर आगे बढ़ें", "જમીન પર નમીને ધુમાડાના સ્તર નીચેથી આગળ વધવું"),
                LocalizedText("Hide under a wooden desk until smoke clears", "धुआं साफ होने तक डेस्क के नीचे छिप जाएं", "ટેબલ નીચે સંતાઈ જવું"),
                LocalizedText("Fan the smoke away with your notebook", "नोटबुक से धुएं को पंखे की तरह उड़ाएं", "નોટબુકથી ધુમાડો ઉડાડવો")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Toxic heated gases and carbon monoxide rise towards the ceiling, leaving cleaner breathable air in the bottom 30-60 cm.",
                hi = "जहरीली गर्म गैसें ऊपर उठती हैं, जबकि फर्श से 30-60 सेमी ऊपर साफ और सांस लेने योग्य हवा रहती है।",
                gu = "ઝેરી ધુમાડો ઉપર ચડે છે, જેથી જમીનથી 30-60 સેમી ઉપર શ્વાસ લઈ શકાય તેવી હવા હોય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 18,
            topicId = 3,
            question = LocalizedText(
                en = "Where must all trainees gather following an emergency evacuation from the lab?",
                hi = "लैब से आपातकालीन निकासी के बाद सभी छात्रों को कहाँ एकत्र होना चाहिए?",
                gu = "લેબમાંથી બહાર નીકળ્યા પછી બધા વિદ્યાર્થીઓએ ક્યાં ભેગા થવું જોઈએ?"
            ),
            options = listOf(
                LocalizedText("The campus canteen or parking lot", "कैंटीन या पार्किंग स्थल में", "કેન્ટીન કે પાર્કિંગમાં"),
                LocalizedText("At the pre-designated outdoor Assembly Point for headcount roll call", "उपस्थिति जांच हेतु पूर्वनिर्धारित खुले सभा स्थल (Assembly Point) पर", "હાજરી ગણવા માટે નક્કી કરેલા ખુલ્લા એસેમ્બલી પોઇન્ટ પર"),
                LocalizedText("Back inside their own classroom", "वापस अपनी कक्षा के अंदर", "પોતાના ક્લાસરૂમમાં"),
                LocalizedText("Near the transformer yard", "ट्रांसफार्मर यार्ड के पास", "ટ્રાન્સફોર્મર પાસે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The Assembly Point ensures that all trainees are accounted for by instructors through a roll call.",
                hi = "असेंबली पॉइंट पर सभी एकत्र होते हैं ताकि शिक्षक उपस्थिति लेकर पुष्टि कर सकें कि कोई अंदर तो नहीं छूटा।",
                gu = "એસેમ્બલી પોઇન્ટ પર બધા ભેગા થાય છે જેથી શિક્ષક હાજરી લઈ ખાતરી કરી શકે કે કોઈ અંદર ફસાયું નથી."
            )
        ),

        // Topic 4 Questions (19-24)
        PracticalQuizQuestion(
            id = 19,
            topicId = 4,
            question = LocalizedText(
                en = "What does the letter 'A' represent in the universal fire extinguisher PASS technique?",
                hi = "अग्निशामक की सार्वभौमिक PASS तकनीक में अक्षर 'A' का क्या अर्थ है?",
                gu = "અગ્નિશામકની સાર્વત્રિક PASS પદ્ધતિમાં 'A' નો અર્થ શું થાય છે?"
            ),
            options = listOf(
                LocalizedText("Air the room thoroughly", "कमरे में हवा आने दें", "રૂમમાં હવા આવવા દેવી"),
                LocalizedText("Aim at the base of the fire", "आग के आधार (बेस) पर निशाना लगाएं", "આગના તળિયે (બેઝ પર) નિશાન લેવું"),
                LocalizedText("Alert the principal", "प्रिंसिपल को सूचित करें", "પ્રિન્સિપાલને જાણ કરવી"),
                LocalizedText("Avoid looking at the fire", "आग की ओर देखने से बचें", "આગ સામે ન જોવું")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "PASS: P = Pull the pin; A = Aim at base of fire; S = Squeeze handle; S = Sweep side to side.",
                hi = "PASS: P = पिन खींचें; A = आधार पर निशाना लगाएं; S = लीवर दबाएं; S = दाएं-बाएं घुमाएं।",
                gu = "PASS: P = પીન ખેંચો; A = તળિયે નિશાન લો; S = હેન્ડલ દબાવો; S = આજુબાજુ ફેરવો."
            )
        ),
        PracticalQuizQuestion(
            id = 20,
            topicId = 4,
            question = LocalizedText(
                en = "What is the color band identifier on a Carbon Dioxide (CO2) fire extinguisher?",
                hi = "कार्बन डाइऑक्साइड (CO2) अग्निशामक पर रंगीन पहचान पट्टी कौन सी होती है?",
                gu = "કાર્બન ડાયોક્સાઇડ (CO2) અગ્નિશામક પર કયા રંગની પટ્ટી હોય છે?"
            ),
            options = listOf(
                LocalizedText("Solid Red only", "केवल लाल", "માત્ર લાલ"),
                LocalizedText("Black band with conical discharge horn", "काली पट्टी और शंक्वाकार हॉर्न", "કાળી પટ્ટી અને શંકુ આકારનું હોર્ન"),
                LocalizedText("Cream band", "क्रीम रंग की पट्टी", "ક્રીમ રંગની પટ્ટી"),
                LocalizedText("Bright Yellow band", "पीली पट्टी", "પીળી પટ્ટી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "CO2 extinguishers feature a Black label band and a wide, rigid black conical discharge horn.",
                hi = "CO2 अग्निशामक पर काली पट्टी और एक बड़ा काला शंक्वाकार डिस्चार्ज हॉर्न होता है।",
                gu = "CO2 અગ્નિશામક પર કાળી પટ્ટી અને મોટું બ્લેક ડિસ્ચાર્જ હોર્ન હોય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 21,
            topicId = 4,
            question = LocalizedText(
                en = "Why is a CO2 extinguisher preferred over Dry Powder for computer equipment and servers?",
                hi = "कंप्यूटर और सर्वर के लिए ड्राई पाउडर की तुलना में CO2 अग्निशामक को प्राथमिकता क्यों दी जाती है?",
                gu = "કોમ્પ્યુટર સાધનો માટે ડ્રાય પાવડર કરતાં CO2 અગ્નિશામક કેમ વધુ પસંદ કરવામાં આવે છે?"
            ),
            options = listOf(
                LocalizedText("CO2 is much heavier to hold", "CO2 उठाना बहुत भारी होता है", "CO2 ઉપાડવામાં ભારે હોય છે"),
                LocalizedText("CO2 is a clean gas that leaves zero residue and will not corrode delicate circuits", "CO2 एक स्वच्छ गैस है जो कोई अवशेष नहीं छोड़ती और सर्किट को खराब नहीं करती", "CO2 સ્વચ્છ ગેસ છે જે કચરો છોડતી નથી અને સર્કિટ સુરક્ષિત રાખે છે"),
                LocalizedText("CO2 extinguishes fires using hot steam", "CO2 गर्म भाप से आग बुझाती है", "CO2 ગરમ વરાળથી ઓલવે છે"),
                LocalizedText("Dry Powder is illegal to use in India", "ड्राई पाउडर भारत में अवैध है", "ડ્રાય પાવડર ગેરકાયદેસર છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "CO2 evaporates completely without leaving corrosive powder residue that ruins electronic contacts and computer components.",
                hi = "CO2 पूरी तरह वाष्पीकृत हो जाती है और कोई अवशेष नहीं छोड़ती जो कंप्यूटर चिप्स को नुकसान पहुंचा सके।",
                gu = "CO2 સંપૂર્ણ ઉડી જાય છે અને કોઈ કેમિકલ પાવડર છોડતી નથી જેથી કોમ્પ્યુટર ચિપ્સ સુરક્ષિત રહે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 22,
            topicId = 4,
            question = LocalizedText(
                en = "Why should you NEVER hold the discharge horn of a CO2 extinguisher bare-handed during operation?",
                hi = "CO2 अग्निशामक चलाते समय उसके डिस्चार्ज हॉर्न को नंगे हाथों से क्यों नहीं पकड़ना चाहिए?",
                gu = "CO2 અગ્નિશામક વાપરતી વખતે તેના હોર્નને ખુલ્લા હાથે કેમ ન પકડવું જોઈએ?"
            ),
            options = listOf(
                LocalizedText("The horn becomes extremely hot and causes severe heat burns", "हॉर्न अत्यधिक गर्म हो जाता है जिससे हाथ जल जाता है", "હોર્ન ખૂબ ગરમ થઈ જાય છે"),
                LocalizedText("The gas expands to -78.5°C, causing extreme cryogenic freeze burns (frostbite)", "गैस -78.5°C तक ठंडी हो जाती है जिससे त्वचा जम जाती है (फ्रॉस्टबाइट)", "ગેસ -78.5°C સુધી ઠંડો થઈ જાય છે જેથી ફ્રોસ્ટબાઇટ થાય છે"),
                LocalizedText("The horn is coated with sticky glue", "हॉर्न पर चिपचिपा गोंद लगा होता है", "હોર્ન પર ગુંદર હોય છે"),
                LocalizedText("The plastic conducts 440V electricity", "प्लास्टिक 440V बिजली प्रवाहित करता है", "પ્લાસ્ટિક કરંટ મારે છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Rapid expansion of liquid CO2 drops its temperature to -78.5°C, causing immediate freeze injury (frostbite) to bare skin. Always hold the designated handle grip.",
                hi = "CO2 गैस निकलने पर तापमान -78.5°C तक गिर जाता है, जिससे त्वचा जमने से गंभीर घाव (फ्रॉस्टबाइट) हो सकते हैं।",
                gu = "CO2 ગેસ છૂટતાં તાપમાન -78.5°C થઈ જાય છે, જેથી ખુલ્લા હાથે પકડવાથી ચામડી થીજી જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 23,
            topicId = 4,
            question = LocalizedText(
                en = "How do you visually verify if a stored-pressure fire extinguisher is ready and operable?",
                hi = "आप यह कैसे जांचते हैं कि स्टोर्ड-प्रेशर अग्निशामक चालू स्थिति में है या नहीं?",
                gu = "અગ્નિશામક કાર્યરત સ્થિતિમાં છે કે નહીં તે કેવી રીતે જોશો?"
            ),
            options = listOf(
                LocalizedText("Shake it vigorously near your ear", "कान के पास ले जाकर जोर से हिलाएं", "કાન પાસે લઈ જઈ હલાવવું"),
                LocalizedText("Verify the pressure gauge needle is squarely in the GREEN zone", "जांचें कि प्रेशर गेज का कांटा बिल्कुल हरे (GREEN) क्षेत्र में हो", "પ્રેશર ગેજનો કાંટો લીલા (GREEN) ભાગમાં છે તે ચકાસવું"),
                LocalizedText("Squeeze the lever to test discharge a small puff of powder", "जांचने के लिए थोड़ा पाउडर बाहर निकालकर देखें", "થોડો પાવડર છાંટીને ટેસ્ટ કરવો"),
                LocalizedText("Immerse the cylinder in a bucket of water", "सिलेंडर को पानी की बाल्टी में डुबोएं", "સિલિન્ડરને પાણીમાં ડુબાડવું")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The pressure gauge indicator needle must point inside the green operational section. If it points to red (recharge or overpressure), it must be serviced.",
                hi = "प्रेशर गेज की सुई हरे क्षेत्र में होनी चाहिए। यदि लाल में है तो तुरंत सर्विस करानी चाहिए।",
                gu = "પ્રેશર ગેજનો કાંટો લીલા ભાગમાં હોવો જોઈએ. લાલમાં હોય તો તરત સર્વિસ કરાવવી પડે."
            )
        ),
        PracticalQuizQuestion(
            id = 24,
            topicId = 4,
            question = LocalizedText(
                en = "Which fire extinguisher has a BLUE color band and handles Class A, B, C, and Electrical fires?",
                hi = "किस अग्निशामक पर नीली पट्टी होती है और जो क्लास A, B, C तथा बिजली की आग को बुझा सकता है?",
                gu = "કયા અગ્નિશામક પર વાદળી પટ્ટી હોય છે અને તે ક્લાસ A, B, C તથા ઇલેક્ટ્રિકલ આગ ઓલવી શકે છે?"
            ),
            options = listOf(
                LocalizedText("Water Extinguisher", "वाटर (जल) अग्निशामक", "વોટર અગ્નિશામક"),
                LocalizedText("Foam Extinguisher", "फोम अग्निशामક", "ફોમ અગ્નિશામક"),
                LocalizedText("ABC Dry Chemical Powder Extinguisher", "एबीसी ड्राई केमिकल पाउडर अग्निशामक", "ABC ડ્રાય કેમિકલ પાવડર અગ્નિશામક"),
                LocalizedText("Wet Chemical Extinguisher", "वेट केमिकल अग्निशामક", "વેટ કેમિકલ અગ્નિશામક")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "The Dry Powder extinguisher features a Blue label band and is a multi-purpose unit rated for A, B, C, and energized electrical fires.",
                hi = "ड्राई पाउडर अग्निशामक पर नीली पट्टी होती है और यह A, B, C और बिजली की आग के लिए बहुउद्देशीय है।",
                gu = "ડ્રાય પાવડર અગ્નિશામક પર વાદળી પટ્ટી હોય છે અને તે ક્લાસ A, B, C અને ઇલેક્ટ્રિકલ આગ માટે સર્વશ્રેષ્ઠ મલ્ટીપર્પઝ છે."
            )
        )
    )

    fun getRandomQuizSession(count: Int = QUIZ_QUESTION_COUNT): List<PracticalQuizQuestion> {
        return questionBank.shuffled().take(count).withBalancedOptionDistribution()
    }

    fun getRandomQuiz(): List<PracticalQuizQuestion> = getRandomQuizSession()
}
