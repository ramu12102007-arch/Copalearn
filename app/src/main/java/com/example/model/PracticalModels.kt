package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.lesson.model.LocalizedText

data class PracticalActivity(
    val id: Int,
    val title: LocalizedText,
    val shortDescription: LocalizedText,
    val objective: LocalizedText,
    val toolsRequired: List<LocalizedText>,
    val steps: List<LocalizedText>,
    val precautions: List<LocalizedText>,
    val result: LocalizedText,
    val accentColor: Color = Color(0xFF10B981)
)

object PracticalRepository {
    val practicalList = listOf(
        PracticalActivity(
            id = 1,
            title = LocalizedText(
                en = "Practical 1: Visit COPA",
                hi = "प्रैक्टिकल 1: Visit COPA (कोपा लैब का दौरा)",
                gu = "પ્રેક્ટિકલ 1: Visit COPA (કોપા લેબની મુલાકાત)"
            ),
            shortDescription = LocalizedText(
                en = "Visit COPA Lab and locate electrical connections.",
                hi = "कोपा लैब का दौरा करें और विद्युत कनेक्शन व एमसीबी पैनल की पहचान करें।",
                gu = "કોપા લેબની મુલાકાત લો અને ઇલેક્ટ્રિકલ કનેક્શન તેમજ સ્વીચબોર્ડ તપાસો."
            ),
            objective = LocalizedText(
                en = "Identify mains power supply, 230V AC distribution board, Earth pit connection, UPS backup, and emergency cutoff switches in the computer laboratory.",
                hi = "कंप्यूटर लैब में मुख्य विद्युत आपूर्ति, 230V AC डिस्ट्रीब्यूशन बोर्ड, अर्थिंग कनेक्शन, यूपीएस बैकअप और आपातकालीन स्विच की पहचान करना।",
                gu = "કોમ્પ્યુટર લેબમાં મેઇન પાવર સપ્લાય, 230V AC ડીસ્ટ્રીબ્યુશન બોર્ડ, અર્થિંગ કનેક્શન, યુપીએસ અને કટોકટી સ્વીચની ઓળખ કરવી."
            ),
            toolsRequired = listOf(
                LocalizedText("Digital Multimeter (AC/DC)", "डिजिटल मल्टीमीटर", "ડિજિટલ મલ્ટીમીટર"),
                LocalizedText("Neon Phase Tester (500V)", "नियॉन फेज टेस्टर", "નિયોન ફેઝ ટેસ્ટર"),
                LocalizedText("Insulated Electrician Gloves", "इंसुलेटेड ग्लव्स", "ઇન્સ્યુલેટેડ મોજા"),
                LocalizedText("COPA Lab Layout Blueprint", "लैब लेआउट ब्लूप्रिंट", "લેબ લેઆઉટ બ્લૂપ્રિન્ટ")
            ),
            steps = listOf(
                LocalizedText(
                    "1. Walk through the ITI COPA lab and identify the Main Distribution Board (MDB) containing MCBs and ELCB/RCCB.",
                    "1. कोपा लैब में जाएं और MCB एवं ELCB/RCCB युक्त मेन डिस्ट्रीब्यूशन बोर्ड (MDB) का निरीक्षण करें।",
                    "1. કોપા લેબમાં જઈ MCB અને ELCB/RCCB ધરાવતા મુખ્ય ડિસ્ટ્રિબ્યુશન બોર્ડનું નિરીક્ષણ કરો."
                ),
                LocalizedText(
                    "2. Locate the central On-line UPS system and battery bank powering workstations during grid outages.",
                    "2. ग्रिड विफलता के दौरान कंप्यूटर को बिजली देने वाले ऑनलाइन यूपीएस सिस्टम और बैटरी बैंक का स्थान देखें।",
                    "2. પાવર કટ દરમિયાન કોમ્પ્યુટર ચાલુ રાખતા ઓન-લાઈન યુપીએસ સિસ્ટમ અને બેટરી બેંક શોધો."
                ),
                LocalizedText(
                    "3. Inspect workstation raceways, 3-pin 5A sockets, and verify physical ground earth pin connectivity.",
                    "3. वर्कस्टेशन रेसवे, 3-पिन 5A सॉकेट का निरीक्षण करें और ग्राउंड अर्थ पिन की भौतिक कनेक्टिविटी सत्यापित करें।",
                    "3. વર્કસ્ટેશન રેસવે, 3-પિન સોકેટ્સ અને ગ્રાઉન્ડ અર્થ પિન કનેક્ટિવિટી ચકાસો."
                ),
                LocalizedText(
                    "4. Locate laboratory Emergency Power Off (EPO) mushroom push-button switches near primary entry and exit doors.",
                    "4. मुख्य प्रवेश और निकास द्वार के निकट स्थित लैब इमरजेंसी पावर ऑफ (EPO) पुश बटन का निरीक्षण करें।",
                    "4. મુખ્ય પ્રવેશદ્વાર પાસે આવેલ ઇમરજન્સી પાવર ઓફ (EPO) સ્વીચની જગ્યા નોંધી રાખો."
                )
            ),
            precautions = listOf(
                LocalizedText("Never touch bare wires or damaged power sockets.", "नंगे तारों या क्षतिग्रस्त सॉकेट्स को कभी न छुएं।", "ખુલ્લા વાયર કે ક્ષતિગ્રસ્ત સોકેટને ક્યારેય સ્પર્શ કરશો નહીં."),
                LocalizedText("Ensure hands and footwear are completely dry before operating switches.", "स्विच छूने से पहले हाथ और जूते सूखे होने चाहिए।", "સ્વીચ વાપરતા પહેલા હાથ અને પગરખાં સૂકા હોવા જોઈએ."),
                LocalizedText("Do not overload a single multi-plug extension board with multiple PCs.", "एक ही मल्टी-प्लग एक्सटेंशन बोर्ड पर कई पीसी जोड़कर ओवरलोड न करें।", "એક જ મલ્ટીપ્લગ પર ઘણા કોમ્પ્યુટર જોડી ઓવરલોડ કરશો નહીં.")
            ),
            result = LocalizedText(
                en = "Successfully surveyed COPA lab electrical wiring, identified circuit breakers, UPS line, and marked safety cutoff points.",
                hi = "कोपा लैब की विद्युत वायरिंग, सर्किट ब्रेकर, यूपीएस लाइन का सफलतापूर्वक सर्वेक्षण किया गया और सुरक्षा कटऑफ पॉइंट्स चिह्नित किए गए।",
                gu = "કોપા લેબ ઇલેક્ટ્રિકલ વાયરિંગ, સર્કિટ બ્રેકર્સ અને યુપીએસ લાઇનની સફળતાપૂર્વક તપાસ પૂર્ણ થઈ."
            )
        ),
        PracticalActivity(
            id = 2,
            title = LocalizedText(
                en = "Practical 2: Identify Safety Symbols – Hazard Identification",
                hi = "प्रैक्टिकल 2: Identify Safety Symbols – Hazard Identification (सुरक्षा प्रतीकों की पहचान)",
                gu = "પ્રેક્ટિકલ 2: Identify Safety Symbols – Hazard Identification (સલામતી પ્રતીકોની ઓળખ)"
            ),
            shortDescription = LocalizedText(
                en = "Identify safety symbols and hazards.",
                hi = "प्रयोगशाला में विभिन्न ISO सुरक्षा संकेतों (निषेध, चेतावनी, अनिवार्य) की पहचान करें।",
                gu = "લેબોરેટરીમાં વિવિધ સલામતી સંકેતો અને જોખમી પ્રતીકો ઓળખો."
            ),
            objective = LocalizedText(
                en = "Understand international standard safety signs (ISO 7010) including Prohibition, Warning, Mandatory, and Safe condition placards.",
                hi = "निषेध, चेतावनी, अनिवार्य और सुरक्षित स्थिति वाले अंतरराष्ट्रीय सुरक्षा प्रतीकों (ISO 7010) को समझना।",
                gu = "નિષેધ, ચેતવણી, ફરજિયાત અને સલામત સ્થિતિ દર્શાવતા ISO 7010 સલામતી સંકેતો સમજવા."
            ),
            toolsRequired = listOf(
                LocalizedText("Safety Signboard Charts (ISO 7010)", "सुरक्षा साइनबोर्ड चार्ट", "સલામતી સાઇનબોર્ડ ચાર્ટ"),
                LocalizedText("Lab Hazard Assessment Checklist", "लैब खतरा आकलन चेकलिस्ट", "જોખમ ચકાસણી પત્રક"),
                LocalizedText("Personal Protective Equipment (PPE)", "पीपीई उपकरण", "પીપીઈ સાધનો")
            ),
            steps = listOf(
                LocalizedText(
                    "1. Study the red circular prohibition signs (e.g., No Smoking, No Food or Drink, Unauthorized Access Prohibited).",
                    "1. लाल वृत्ताकार निषेध संकेतों (जैसे धूम्रपान निषेध, खाद्य सामग्री मना) का अध्ययन करें।",
                    "1. લાલ ગોળાકાર નિષેધ સંકેતો (જેમ કે ધૂમ્રપાન મનાઈ, ખાવા-પીવાની મનાઈ) નો અભ્યાસ કરો."
                ),
                LocalizedText(
                    "2. Examine triangular yellow warning placards (e.g., High Voltage 230V/440V, Risk of Electric Shock, Laser Hazard).",
                    "2. त्रिकोणीय पीले चेतावनी संकेतों (जैसे हाई वोल्टेज, करंट का खतरा) का परीक्षण करें।",
                    "2. ત્રિકોણાકાર પીળા ચેતવણી સંકેતો (જેમ કે હાઇ વોલ્ટેજ, ઇલેક્ટ્રિક શોક જોખમ) તપાસો."
                ),
                LocalizedText(
                    "3. Identify blue circular mandatory instruction signs (e.g., Wear Antistatic Wrist Strap, Wear Safety Glasses).",
                    "3. नीले वृत्ताकार अनिवार्य संकेतों (जैसे एंटीस्टैटिक रिस्ट स्ट्रैप पहनें) की पहचान करें।",
                    "3. વાદળી ગોળાકાર ફરજિયાત સંકેતો (જેમ કે એન્ટિ-સ્ટેટિક કાંડા પટ્ટો પહેરો) ઓળખો."
                ),
                LocalizedText(
                    "4. Locate green rectangular emergency/safe condition signs (e.g., Emergency Exit, First Aid Station, Eyewash Station).",
                    "4. हरे आयताकार आपातकालीन संकेतों (जैसे आपातकालीन निकास, प्राथमिक चिकित्सा पेटी) का स्थान नोट करें।",
                    "4. લીલા લંબચોરસ કટોકટી સંકેતો (જેમ કે ઇમરજન્સી એક્ઝિટ, ફર્સ્ટ એઇડ બોક્સ) શોધો."
                )
            ),
            precautions = listOf(
                LocalizedText("Ensure warning signs are clearly visible and unobstructed by furniture.", "सुनिश्चित करें कि चेतावनी बोर्ड स्पष्ट दिखाई दें और उनके आगे कोई सामान न हो।", "ચેતવણી બોર્ડ સ્પષ્ટ દેખાય તેની ખાતરી કરો."),
                LocalizedText("Promptly report faded, broken, or missing safety placards to instructor.", "क्षतिग्रस्त या गायब सुरक्षा बोर्डों की सूचना तुरंत अनुदेशक को दें।", "તૂટેલા કે ગુમ થયેલ સાઇનબોર્ડની જાણ સુપરવાઇઝરને કરો.")
            ),
            result = LocalizedText(
                en = "Learned and documented all four primary categories of workplace safety signage and their industrial applications.",
                hi = "कार्यस्थल सुरक्षा संकेतों की चारों श्रेणियों और उनके औद्योगिक उपयोग को सफलतापूर्वक समझा और दर्ज किया।",
                gu = "કાર્યસ્થળના સલામતી સંકેતોની ચારેય કેટેગરી અને ઉપયોગો સફળતાપૂર્વક સમજ્યા."
            )
        ),
        PracticalActivity(
            id = 3,
            title = LocalizedText(
                en = "Practical 3: Practice Safe Methods of Fire Fighting in Case of Electrical Fire",
                hi = "प्रैक्टिकल 3: Practice Safe Methods of Fire Fighting in Case of Electrical Fire (विद्युत आग पर सुरक्षित अग्निशमन)",
                gu = "પ્રેક્ટિકલ 3: Practice Safe Methods of Fire Fighting in Case of Electrical Fire (ઇલેક્ટ્રિકલ આગ પર સલામત અગ્નિશમન)"
            ),
            shortDescription = LocalizedText(
                en = "Practice safe methods of fire fighting.",
                hi = "आग के विभिन्न वर्गों (Class A, B, C, D) और उनके शमन की सुरक्षित विधियों का अध्ययन करें।",
                gu = "આગના વિવિધ વર્ગો અને આગ સામે સુરક્ષા મેળવવાની પદ્ધતિઓ સમજો."
            ),
            objective = LocalizedText(
                en = "Classify fires into Class A, B, C, D and Electrical classes; understand proper extinguisher selection and safe evacuation procedures.",
                hi = "आग को क्लास A, B, C, D और इलेक्ट्रिकल में वर्गीकृत करना तथा उपयुक्त अग्निशामक का चयन समझना।",
                gu = "આગનું વર્ગીકરણ (Class A, B, C, D) અને યોગ્ય અગ્નિશામક પસંદગી સમજવી."
            ),
            toolsRequired = listOf(
                LocalizedText("Fire Classification Charts", "अग्नि वर्गीकरण चार्ट", "અગ્નિ વર્ગીકરણ ચાર્ટ"),
                LocalizedText("Carbon Dioxide (CO2) Demonstration Cylinder", "CO2 अग्निशामक सिलिंडर", "CO2 અગ્નિશામક સિલિન્ડર"),
                LocalizedText("ABC Dry Chemical Powder (DCP) Extinguisher", "ABC ड्राई पाउडर एक्सटिंग्विशर", "ABC ડ્રાય પાવડર સિલિન્ડર")
            ),
            steps = listOf(
                LocalizedText(
                    "1. Understand Fire Triangle elements: Fuel, Oxygen, and Heat. Extinguishment requires removing at least one element.",
                    "1. अग्नि त्रिकोण (ईंधन, ऑक्सीजन, ऊष्मा) का अध्ययन करें। आग बुझाने के लिए इनमें से कम से कम एक तत्व हटाना आवश्यक है।",
                    "1. ફાયર ટ્રાયેંગલ (બળતણ, ઓક્સિજન, ગરમી) નો અભ્યાસ કરો."
                ),
                LocalizedText(
                    "2. For electrical equipment fires (Class C/E), strictly cut off electrical mains before fighting fire.",
                    "2. विद्युत उपकरणों की आग में सबसे पहले मेन स्विच बंद करें। पानी का उपयोग कभी न करें।",
                    "2. ઇલેક્ટ્રિકલ આગ વખતે સૌપ્રથમ મેઇન સ્વીચ બંધ કરો. પાણી ક્યારેય ન વાપરવું."
                ),
                LocalizedText(
                    "3. Select Carbon Dioxide (CO2) or Clean Agent extinguishers for electronics to avoid damaging delicate computer chips.",
                    "3. कंप्यूटर हार्डवेयर के लिए CO2 या क्लीन एजेंट एक्सटिंग्विशर का चयन करें।",
                    "3. કોમ્પ્યુટર હાર્ડવેર માટે CO2 અથવા ક્લીન એજન્ટ સિલિન્ડર પસંદ કરો."
                ),
                LocalizedText(
                    "4. Review the emergency evacuation pathway and rendezvous point outside the building.",
                    "4. आपातकालीन निकास मार्ग और भवन के बाहर सुरक्षित सभा स्थल (Assembly Point) का अभ्यास करें।",
                    "4. કટોકટીમાં બહાર નીકળવાના રસ્તા અને એસેમ્બલી પોઇન્ટની પ્રેક્ટિસ કરો."
                )
            ),
            precautions = listOf(
                LocalizedText("NEVER use water or foam on live electrical fires due to high electrocution risk.", "जीवित विद्युत तारों पर कभी भी पानी या झाग न डालें, करंट लगने का भारी खतरा होता है।", "લાઈવ વાયર પર પાણી ક્યારેય ન નાખવું."),
                LocalizedText("Always maintain a clear escape route behind you while approaching a fire.", "आग बुझाते समय हमेशा अपनी पीठ के पीछे सुरक्षित निकास मार्ग खुला रखें।", "આગ ઓલવતી વખતે તમારી પાછળ બહાર નીકળવાનો રસ્તો ખુલ્લો રાખો.")
            ),
            result = LocalizedText(
                en = "Acquired complete theoretical and practical understanding of laboratory fire safety, extinguisher types, and evacuation protocol.",
                hi = "लैब अग्निशमन, विभिन्न अग्निशामकों के प्रकार और आपातकालीन निकासी प्रोटोकॉल का पूर्ण ज्ञान प्राप्त किया।",
                gu = "અગ્નિશામક પદ્ધતિઓ અને ઇમરજન્સી સુરક્ષા નિયમોનું સફળતાપૂર્વક જ્ઞાન મેળવ્યું."
            )
        ),
        PracticalActivity(
            id = 4,
            title = LocalizedText(
                en = "Practical 4: Use of Fire Extinguishers",
                hi = "प्रैक्टिकल 4: Use of Fire Extinguishers (अग्निशामक यंत्रों का उपयोग)",
                gu = "પ્રેક્ટિકલ 4: Use of Fire Extinguishers (અગ્નિશામક સાધનોનો ઉપયોગ)"
            ),
            shortDescription = LocalizedText(
                en = "Use of fire extinguishers.",
                hi = "PASS तकनीक (Pull, Aim, Squeeze, Sweep) द्वारा अग्निशामक का सुरक्षित संचालन करें।",
                gu = "PASS ટેકનિક (Pull, Aim, Squeeze, Sweep) વડે અગ્નિશામક ચલાવવાનો અભ્યાસ કરો."
            ),
            objective = LocalizedText(
                en = "Master the standard 4-step PASS procedure to operate portable fire extinguishers during emergencies.",
                hi = "आपातकाल में पोर्टेबल अग्निशामक यंत्र के संचालन की 4-चरणीय PASS प्रक्रिया में दक्षता प्राप्त करना।",
                gu = "કટોકટીમાં અગ્નિશામક ચલાવવાની 4-પગલાંની PASS પદ્ધતિમાં નિપુણતા મેળવવી."
            ),
            toolsRequired = listOf(
                LocalizedText("Discharged Demonstration Fire Extinguisher", "प्रशिक्षण अग्निशामक यंत्र", "ટ્રેનિંગ અગ્નિશામક યંત્ર"),
                LocalizedText("Pressure Gauge Tester", "प्रेशर गेज टेस्टर", "પ્રેશર ગેજ ચકાસણી"),
                LocalizedText("Safety Pin and Plastic Seal", "सुरक्षा पिन और सील", "સલામતી પિન અને સીલ")
            ),
            steps = listOf(
                LocalizedText(
                    "1. P - PULL: Pull the safety pin located at the top of the handle to break the tamper seal.",
                    "1. P - PULL (खींचें): हैंडल के ऊपर लगी सेफ्टी पिन को खींचकर टैम्पर सील तोड़ें।",
                    "1. P - PULL: હેન્ડલ પર રહેલી સલામતી પિન ખેંચીને સીલ તોડો."
                ),
                LocalizedText(
                    "2. A - AIM: Aim the nozzle or hose low, pointing directly at the base of the fire, not at the flames.",
                    "2. A - AIM (निशाना लगाएं): नोजल को आग की लपटों पर नहीं, बल्कि आग की जड़ (आधार) की ओर रखें।",
                    "2. A - AIM: નોઝલને જ્વાળાઓ પર નહીં, પણ આગના મૂળ (તળિયે) પર તાકો."
                ),
                LocalizedText(
                    "3. S - SQUEEZE: Squeeze the lever slowly and evenly to release the extinguishing chemical agent.",
                    "3. S - SQUEEZE (दबाएं): रासायनिक एजेंट को छोड़ने के लिए हैंडल के लीवर को दबाएं।",
                    "3. S - SQUEEZE: કેમિકલ બહાર કાઢવા હેન્ડલ લીવરને ધીમેથી દબાવો."
                ),
                LocalizedText(
                    "4. S - SWEEP: Sweep the nozzle from side to side across the base of the fire until it is fully extinguished.",
                    "4. S - SWEEP (घुमाएं): नोजल को दाएं-बाएं घुमाते हुए आग के आधार पर छिड़काव करें जब तक कि वह पूरी तरह बुझ न जाए।",
                    "4. S - SWEEP: આગ સંપૂર્ણ ઓલવાઈ ન જાય ત્યાં સુધી નોઝલને ડાબે-જમણે ફેરવો."
                )
            ),
            precautions = listOf(
                LocalizedText("Check the extinguisher pressure gauge needle is in the green zone before use.", "उपयोग से पहले जांचें कि प्रेशर गेज की सुई हरे क्षेत्र में हो।", "વપરાશ પહેલાં પ્રેશર ગેજનો કાંટો લીલા ઝોનમાં છે કે નહીં તે ચકાસો."),
                LocalizedText("Stand at a safe distance of 6 to 8 feet (2 meters) away from the fire.", "आग से कम से कम 6 से 8 फीट (2 मीटर) की सुरक्षित दूरी पर खड़े हों।", "આગથી 6 થી 8 ફૂટ દૂર ઊભા રહીને જ સ્પ્રે કરો.")
            ),
            result = LocalizedText(
                en = "Demonstrated and validated correct execution of the PASS fire extinguishing protocol.",
                hi = "PASS अग्निशमन प्रोटोकॉल का सही और सुरक्षित प्रदर्शन सफलतापूर्वक पूरा किया गया।",
                gu = "PASS અગ્નિશામક પદ્ધતિનો સફળતાપૂર્વક પ્રેક્ટિસ પૂર્ણ કર્યો."
            )
        ),
        PracticalActivity(
            id = 5,
            title = LocalizedText(
                en = "Practical 5: Safe Handling of PC Hardware & ESD Protection",
                hi = "प्रैक्टिकल 5: कंप्यूटर हार्डवेयर की सुरक्षित हैंडलिंग और ईएसडी सुरक्षा",
                gu = "પ્રેક્ટિકલ 5: કોમ્પ્યુટર હાર્ડવેરની સલામત હેન્ડલિંગ અને ESD સુરક્ષા"
            ),
            shortDescription = LocalizedText(
                en = "Handle PC components with antistatic wrist straps.",
                hi = "एंटी-स्टैटिक रिस्ट स्ट्रैप का उपयोग करके रैम, मदरबोर्ड और हार्ड ड्राइव को सुरक्षित संभालें।",
                gu = "એન્ટિ-સ્ટેટિક કાંડા પટ્ટા સાથે કમ્પ્યુટર ઘટકોને કાળજીપૂર્વક સંભાળો."
            ),
            objective = LocalizedText(
                en = "Prevent Electrostatic Discharge (ESD) damage while handling sensitive microprocessors, RAM modules, and circuit boards.",
                hi = "माइक्रोप्रोसेसर, रैम और सर्किट बोर्ड संभालते समय इलेक्ट्रोस्टैटिक डिस्चार्ज (ESD) से होने वाले नुकसान से बचाव करना।",
                gu = "માઇક્રોપ્રોસેસર, રેમ અને સર્કિટ બોર્ડને સ્ટેટિક ઇલેક્ટ્રિસિટીના નુકસાનથી બચાવવું."
            ),
            toolsRequired = listOf(
                LocalizedText("Antistatic Wrist Strap with Crocodile Clip", "एंटी-स्टैटिक रिस्ट स्ट्रैप", "એન્ટિ-સ્ટેટિક કાંડા પટ્ટો"),
                LocalizedText("Antistatic Mat", "एंटी-स्टैटिक मैट", "એન્ટિ-સ્ટેટિક મેટ"),
                LocalizedText("Philips Screwdriver Set (Non-Magnetic Tip)", "फिलिप्स स्क्रूड्राइवर सेट", "સ્ક્રુડ્રાઇવર સેટ")
            ),
            steps = listOf(
                LocalizedText("1. Wear the antistatic wrist strap and clamp its alligator clip to the unpainted metal chassis.", "1. रिस्ट स्ट्रैप पहनें और क्लिप को कैबिनेट के धातु वाले हिस्से पर लगाएं।", "1. કાંડા પટ્ટો પહેરી ક્લિપને કેબિનેટના મેટલ ભાગ સાથે જોડો."),
                LocalizedText("2. Hold RAM modules only by their non-conductive plastic edges; never touch gold contacts.", "2. रैम मॉड्यूल को किनारों से पकड़ें; सोने की पिनों को हाथ न लगाएं।", "2. રેમને ફક્ત પ્લાસ્ટિકની કિનારીઓથી જ પકડો; ગોલ્ડ પિનને અડવું નહીં."),
                LocalizedText("3. Keep unused electronic components inside protective antistatic silver shielding bags.", "3. अप्रयुक्त हार्डवेयर को एंटी-स्टैटिक बैग में ही सुरक्षित रखें।", "3. ન વપરાયેલ પાર્ટ્સને એન્ટિ-સ્ટેટિક બેગમાં સાચવી રાખો.")
            ),
            precautions = listOf(
                LocalizedText("Never wear synthetic nylon clothing that generates high electrostatic friction.", "नायलॉन या सिंथेटिक कपड़े न पहनें जो स्थैतिक आवेश उत्पन्न करते हैं।", "સિન્થેટિક કપડાં ન પહેરવા જે સ્ટેટિક ચાર્જ બનાવે છે.")
            ),
            result = LocalizedText(
                en = "Successfully demonstrated ESD safety protocols while handling delicate computer components.",
                hi = "संवेदनशील घटकों को संभालते हुए ईएसडी सुरक्षा प्रोटोकॉल का सफल प्रदर्शन किया।",
                gu = "કોમ્પ્યુટર પાર્ટ્સને ESD સુરક્ષા સાથે હેન્ડલ કરવાની પદ્ધતિ શીખ્યા."
            )
        ),
        PracticalActivity(
            id = 6,
            title = LocalizedText(
                en = "Practical 6: PC Desktop Disassembly and Reassembly",
                hi = "प्रैक्टिकल 6: डेस्कटॉप पीसी को खोलना और पुनः जोड़ना",
                gu = "પ્રેક્ટિકલ 6: ડેસ્કટોપ પીસીને ખોલવું અને ફરીથી એસેમ્બલ કરવું"
            ),
            shortDescription = LocalizedText(
                en = "Disassemble and reassemble PC components safely.",
                hi = "कैबिनेट, एसएमपीएस, मदरबोर्ड, रैम और हार्ड ड्राइव को खोलें और पुनः सही क्रम में जोड़ें।",
                gu = "કેબિનેટ, SMPS, મધરબોર્ડ, રેમ અને હાર્ડ ડ્રાઇવને છૂટા પાડી ફરી જોડો."
            ),
            objective = LocalizedText(
                en = "Understand internal architecture of desktop computers by systematically disconnecting and reconnecting hardware sub-systems.",
                hi = "डेस्कटॉप कंप्यूटर के आंतरिक हार्डवेयर को क्रमबद्ध रूप से अलग करना और सही स्थान पर जोड़ना।",
                gu = "ડેસ્કટોપ કોમ્પ્યુટરના અંદરના પાર્ટ્સને યોગ્ય રીતે જોડીને હાર્ડવેર આર્કિટેક્ચર સમજવું."
            ),
            toolsRequired = listOf(
                LocalizedText("ATX Desktop Computer System", "डेस्कटॉप कंप्यूटर सिस्टम", "ડેસ્કટોપ કોમ્પ્યુટર સિસ્ટમ"),
                LocalizedText("Precision Screwdriver Set", "स्क्रूड्राइवर सेट", "સ્ક્રુડ્રાઇવર સેટ"),
                LocalizedText("Component Tray for Screws", "स्क्रू ट्रे", "સ્ક્રુ ટ્રે")
            ),
            steps = listOf(
                LocalizedText("1. Disconnect AC power cable, monitor, keyboard, and mouse from rear panel.", "1. पीछे के पैनल से पावर केबल, मॉनिटर, कीबोर्ड और माउस केबल निकालें।", "1. પાછળથી પાવર કેબલ, મોનિટર, કીબોર્ડ અને માઉસ અલગ કરો."),
                LocalizedText("2. Remove chassis side panel screws and expose internal motherboard bay.", "2. कैबिनेट के साइड पैनल के स्क्रू खोलें और अंदर का भाग देखें।", "2. કેબિનેટનું સાઇડ પેનલ ખોલો અને અંદરના ભાગો જુઓ."),
                LocalizedText("3. Detach 24-pin ATX and 4/8-pin CPU power connectors from SMPS.", "3. SMPS से 24-पिन ATX और 4/8-पिन CPU पावर कनेक्टर अलग करें।", "3. SMPS ના 24-પિન અને 4-પિન પાવર કનેક્ટર ડિસ્કનેક્ટ કરો."),
                LocalizedText("4. Unclip RAM module latches, disconnect SATA/NVMe storage, and reassemble carefully.", "4. रैम की क्लिप खोलें, स्टोरेज हटाएं और पुनः सावधानीपूर्वक जोड़ें।", "4. રેમ અને સ્ટોરેજ કેબલ અલગ કરી ફરીથી યોગ્ય ક્રમમાં ફિટ કરો.")
            ),
            precautions = listOf(
                LocalizedText("Never force connectors; align notches with socket keys.", "कनेक्टर लगाते समय जबरदस्ती न करें; कट और नॉच का ध्यान रखें।", "કનેક્ટર જોડતી વખતે કટ અને નોચનું ખાસ ધ્યાન રાખવું.")
            ),
            result = LocalizedText(
                en = "Successfully disassembled PC hardware and reassembled to boot into BIOS screen flawlessly.",
                hi = "पीसी हार्डवेयर को सफलतापूर्वक अलग कर पुनः जोड़ा और बायोस बूटिंग सत्यापित की।",
                gu = "પીસી સફળતાપૂર્વક છૂટું પાડી ફરી જોડીને બાયોસ બૂટિંગ ચકાસ્યું."
            )
        )
    )
}
