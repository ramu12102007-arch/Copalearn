package com.example.lesson.data

import com.example.lesson.model.*

object Chapter1Data {
    fun getChapter(): Chapter {
        val topics = listOf(
            // Topic 1: Introduction to Safe Working Practices
            LessonTopic(
                id = "c1_t1",
                chapterId = 1,
                topicNumber = 1,
                title = LocalizedText(
                    en = "1. Introduction to Safe Working Practices",
                    hi = "1. सुरक्षित कार्य व्यवहार का परिचय (Introduction to Safe Working Practices)",
                    gu = "1. સલામત કાર્ય પદ્ધતિઓનો પરિચય (Introduction to Safe Working Practices)"
                ),
                introduction = LocalizedText(
                    en = "Safety in a computer laboratory is the foundation of professional IT skills. Before starting hardware assembly, networking, or coding, students must understand essential safety guidelines to prevent accidents and protect lives.",
                    hi = "कंप्यूटर प्रयोगशाला में सुरक्षा पेशेवर आईटी कौशल की नींव है। हार्डवेयर असेंबली, नेटवर्किंग या कोडिंग शुरू करने से पहले छात्रों को दुर्घटनाओं से बचने और जीवन की रक्षा के लिए आवश्यक सुरक्षा नियमों को समझना चाहिए।",
                    gu = "કોમ્પ્યુટર પ્રયોગશાળામાં સલામતી એ વ્યાવસાયિક આઈટી કૌશલ્યનો પાયો છે. હાર્ડવેર એસેમ્બલી, નેટવર્કિંગ કે કોડિંગ શરૂ કરતાં પહેલાં વિદ્યાર્થીઓએ અકસ્માત અટકાવવા માટે નિયમો સમજવા જરૂરી છે."
                ),
                explanation = LocalizedText(
                    en = "Safe working practices refer to a standardized set of procedures and behavior designed to eliminate physical, electrical, and environmental hazards in the workplace. In an IT lab, hazards include exposed wires, slippery floors, improper seating posture, and dangerous static charges. Most accidents happen due to ignorance, rushing, or taking unauthorized shortcuts. By cultivating a safety-first mindset, technicians safeguard themselves, their colleagues, and costly computing equipment.",
                    hi = "सुरक्षित कार्य व्यवहार कार्यस्थल पर शारीरिक, विद्युत और पर्यावरणीय खतरों को समाप्त करने के लिए बनाए गए मानक नियमों का समूह है। कंप्यूटर लैब में खतरों में खुले तार, फिसलन भरे फर्श, गलत बैठने की मुद्रा और खतरनाक स्थैतिक बिजली शामिल हैं। अधिकांश दुर्घटनाएं अज्ञानता, जल्दबाजी या लापरवाही के कारण होती हैं। सुरक्षा-प्रथम दृष्टिकोण अपनाकर छात्र स्वयं और महंगे उपकरणों की रक्षा कर सकते हैं।",
                    gu = "સલામત કાર્ય પદ્ધતિઓ એ કાર્યસ્થળ પર શારીરિક, વિદ્યુત અને પર્યાવરણીય જોખમોને નાબૂદ કરવા માટે રચાયેલ પ્રમાણિત નિયમોનો સમૂહ છે. આઈટી લેબમાં જોખમોમાં ખુલ્લા વાયરો, લપસણા ફ્લોર, બેસવાની ખોટી સ્થિતિ અને સ્ટેટિક ચાર્જનો સમાવેશ થાય છે. મોટાભાગના અકસ્માતો બેદરકારી અને ઉતાવળના કારણે થાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Always inspect cables and workstation condition before turning on computers.",
                        "Wear appropriate PPE such as rubber-soled shoes and antistatic wristbands when servicing hardware.",
                        "Immediately report broken sockets, flickering lights, or burnt smells to the lab instructor.",
                        "Never carry out repair work on powered-on electrical machinery."
                    ),
                    hi = listOf(
                        "कंप्यूटर चालू करने से पहले हमेशा केबल और वर्कस्टेशन की जांच करें।",
                        "हार्डवेयर रिपेयर करते समय रबर के जूते और एंटीस्टैटिक रिस्टबैंड जैसे PPE पहनें।",
                        "टूटे हुए सॉकेट, झिलमिलाती लाइटें या जलने की गंध की तुरंत लैब इंस्ट्रक्टर को सूचना दें।",
                        "चालू बिजली वाले उपकरणों पर कभी भी मरम्मत कार्य न करें।"
                    ),
                    gu = listOf(
                        "કોમ્પ્યુટર ચાલુ કરતાં પહેલાં હંમેશા વાયરો અને ટેબલની તપાસ કરો.",
                        "હાર્ડવેર કામ કરતી વખતે રબરના શૂઝ અને એન્ટિસ્ટેટિક રિસ્ટબેન્ડ જેવા PPE પહેરો.",
                        "તૂટેલા સોકેટ કે બળવાની ગંધ આવે તો તરત જ લેબ પ્રશિક્ષકને જાણ કરો.",
                        "ચાલુ વીજળી ઉપકરણો પર ક્યારેય રીપેરિંગ કામ ન કરવું."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "An IT apprentice who noticed a frayed power cable on a printer immediately marked it 'Out of Service' and alerted the instructor, preventing a potential electrical short circuit.",
                    hi = "एक प्रशिक्षु ने प्रिंटर के कटे हुए पावर केबल को देखकर तुरंत उस पर 'आउट ऑफ सर्विस' का बोर्ड लगाया और शिक्षक को सूचित किया, जिससे शॉर्ट सर्किट टल गया।",
                    gu = "એક તાલીમાર્થીએ પ્રિન્ટરના કપાયેલા વાયરને જોઈને તરત જ 'આઉટ ઓફ સર્વિસ' બોર્ડ લગાવી પ્રશિક્ષકને જાણ કરી, જેથી શોર્ટ સર્કિટ ટળી ગયો."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Hazard", "खतरा (Hazard)", "જોખમ (Hazard)"),
                        definition = LocalizedText(
                            "Any source or situation with the potential to cause harm, injury, or damage.",
                            "कोई भी ऐसी स्थिति या वस्तु जिससे चोट, हानि या क्षति होने की संभावना हो।",
                            "કોઈપણ એવી પરિસ્થિતિ કે વસ્તુ જે નુકસાન કે ઇજા પહોંચાડવાની ક્ષમતા ધરાવે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("PPE", "व्यक्तिगत सुरक्षा उपकरण (PPE)", "વ્યક્તિગત સુરક્ષા સાધનો (PPE)"),
                        definition = LocalizedText(
                            "Personal Protective Equipment worn by individuals to minimize exposure to workplace hazards.",
                            "कार्यस्थल के खतरों से बचने के लिए पहना जाने वाला सुरक्षात्मक गियर जैसे रबर जूते और चश्मे।",
                            "કાર્યસ્થળના જોખમોથી બચવા માટે પહેરવામાં આવતા સુરક્ષા સાધનો જેવા કે રબરના જૂતા અને ચશ્મા."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Safety is proactive, not reactive.",
                        "Always identify lab hazards before starting computer tasks.",
                        "Never bypass established safety rules for speed."
                    ),
                    hi = listOf(
                        "सुरक्षा पहले से सोचने की चीज है, दुर्घटना के बाद नहीं।",
                        "कार्य शुरू करने से पहले हमेशा लैब के खतरों की पहचान करें।",
                        "जल्दबाजी के चक्कर में सुरक्षा नियमों की अनदेखी कभी न करें।"
                    ),
                    gu = listOf(
                        "સલામતી અગાઉથી વિચારવાની બાબત છે, અકસ્માત પછી નહીં.",
                        "કામ શરૂ કરતાં પહેલાં લેબના જોખમો ઓળખો.",
                        "ઝડપના ચક્કરમાં સલામતી નિયમોનું ઉલ્લંઘન ક્યારેય ન કરવું."
                    )
                ),
                visualBadge = "safety_shield"
            ),

            // Topic 2: Electrical Safety
            LessonTopic(
                id = "c1_t2",
                chapterId = 1,
                topicNumber = 2,
                title = LocalizedText(
                    en = "2. Electrical Safety",
                    hi = "2. विद्युत सुरक्षा (Electrical Safety)",
                    gu = "2. વિદ્યુત સુરક્ષા (Electrical Safety)"
                ),
                introduction = LocalizedText(
                    en = "Computers and peripherals operate on 230V AC mains electricity. Understanding electrical grounding, safe socket handling, and circuit breakers is critical for personal survival.",
                    hi = "कंप्यूटर और सहायक उपकरण 230V AC मुख्य बिजली पर चलते हैं। व्यक्तिगत सुरक्षा के लिए अर्थिंग, सॉकेट के सुरक्षित उपयोग और सर्किट ब्रेकर को समझना अत्यंत आवश्यक है।",
                    gu = "કોમ્પ્યુટર અને તેના સાધનો 230V AC મુખ્ય વીજળી પર ચાલે છે. વ્યક્તિગત સુરક્ષા માટે અર્થિંગ અને સર્કિટ બ્રેકરની સમજ ખૂબ મહત્વપૂર્ણ છે."
                ),
                explanation = LocalizedText(
                    en = "Electricity follows the path of least resistance to ground. Human skin has lower resistance when wet, turning the human body into a conductor that can suffer cardiac arrest at even 50 milliamperes of current. A proper 3-pin plug features a thicker, longer top pin dedicated to Earthing (Grounding), which safely discharges stray voltage from metal chassis into the earth. Never overload extension boards by daisy-chaining multiple heavy laser printers or heaters. In case of spark or smoke, flip the Miniature Circuit Breaker (MCB) immediately.",
                    hi = "विद्युत धारा हमेशा सबसे कम प्रतिरोध वाले रास्ते से जमीन में जाती है। गीली त्वचा पर करंट तेजी से फैलता है और केवल 50 मिलीएम्पीयर करंट भी दिल की धड़कन रोक सकता है। 3-पिन प्लग की सबसे बड़ी और मोटी पिन अर्थिंग के लिए होती है जो धातु के कैबिनेट से लीकेज करंट को जमीन में भेजती है। कभी भी एक ही एक्सटेंशन बोर्ड पर कई भारी उपकरण न जोड़ें। धुआं या चिंगारी दिखने पर तुरंत MCB बंद करें।",
                    gu = "વીજળી હંમેશા ઓછા અવરોધવાળા માર્ગે જમીનમાં જાય છે. ભીની ચામડી પર કરંટ ઝડપથી વહે છે. 3-પિન પ્લગની મોટી પિન અર્થિંગ માટે હોય છે જે લીકેજ કરંટને જમીનમાં ઉતારી દે છે. એક્સટેન્શન બોર્ડ પર વધુ પડતો ભાર ન આપવો. ધુમાડો કે તણખા દેખાય ત્યારે તરત જ MCB બંધ કરો."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Always power off the main wall switch before unplugging computer power cords.",
                        "Ensure all power points have valid, functional earthing checked by an electrician.",
                        "Never touch switches or open equipment with wet hands or while standing barefoot on damp floors.",
                        "Avoid overloading power strips; use spike suppressors designed for computers."
                    ),
                    hi = listOf(
                        "कंप्यूटर का पावर कॉर्ड निकालने से पहले हमेशा दीवार का मुख्य स्विच बंद करें।",
                        "सुनिश्चित करें कि सभी पावर सॉकेट्स में सही और चालू अर्थिंग हो।",
                        "गीले हाथों से या गीले फर्श पर नंगे पैर खड़े होकर कभी बिजली के उपकरण न छुएं।",
                        "एक्सटेंशन बोर्ड पर ओवरलोडिंग न करें; कंप्यूटर के लिए स्पाइक गार्ड का उपयोग करें।"
                    ),
                    gu = listOf(
                        "કોમ્પ્યુટર પાવર કોર્ડ કાઢતા પહેલાં હંમેશા મેઈન સ્વિચ બંધ કરો.",
                        "બધા સોકેટમાં ચાલુ અર્થિંગ છે તેની ખાતરી કરો.",
                        "ભીના હાથે કે ભીના ફ્લોર પર ખુલ્લા પગે વીજળીના સાધનો ન અડવા.",
                        "એક્સટેન્શન બોર્ડ પર ઓવરલોડ ન કરવું; સ્પાઈક ગાર્ડ વાપરવું."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "When a laser printer short-circuited due to an internal power surge, the lab's MCB tripped automatically within milliseconds, preventing an electrical fire.",
                    hi = "जब एक लेजर प्रिंटर में आंतरिक शॉर्ट सर्किट हुआ, तो लैब की MCB कुछ ही मिलीसेकंड में अपने आप ट्रिप हो गई और आग लगने से बच गई।",
                    gu = "જ્યારે પ્રિન્ટરમાં શોર્ટ સર્કિટ થયું, ત્યારે લેબની MCB થોડી જ સેકન્ડમાં ટ્રિપ થઈ ગઈ અને આગ લાગતી બચી ગઈ."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Earthing", "अर्थिंग (Earthing)", "અર્થિંગ (Earthing)"),
                        definition = LocalizedText(
                            "A protective connection that conducts fault leakage current safely into the ground.",
                            "एक सुरक्षात्मक तार जो लीकेज करंट को सुरक्षित रूप से जमीन में विसर्जित करता है।",
                            "સલામતી વાયર જે લીકેજ કરંટને સુરક્ષિત રીતે જમીનમાં પહોંચાડે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("MCB", "एमसीबी (Miniature Circuit Breaker)", "એમસીબી (Miniature Circuit Breaker)"),
                        definition = LocalizedText(
                            "An electromagnetic switch that automatically cuts power when current exceeds safe limits.",
                            "एक स्वचालित स्विच जो करंट सीमा से अधिक होने पर अपने आप बिजली काट देता है।",
                            "એક ઓટોમેટિક સ્વિચ જે કરંટ વધી જતાં આપમેળે વીજળી કાપી નાખે છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Unplug before opening any electronic casing.",
                        "Water and electricity create a fatal combination.",
                        "Proper earthing saves human lives and expensive hardware."
                    ),
                    hi = listOf(
                        "कैबिनेट खोलने से पहले हमेशा प्लग बाहर निकालें।",
                        "पानी और बिजली का संपर्क जानलेवा होता है।",
                        "सही अर्थिंग इंसानी जान और महंगे हार्डवेयर दोनों को बचाती है।"
                    ),
                    gu = listOf(
                        "કેબિનેટ ખોલતા પહેલાં પ્લગ બહાર કાઢવો.",
                        "પાણી અને વીજળી જીવલેણ સાબિત થાય છે.",
                        "યોગ્ય અર્થિંગ માનવ જીવન અને સાધનો બંનેને બચાવે છે."
                    )
                ),
                visualBadge = "electricity"
            ),

            // Topic 3: Computer Ergonomics
            LessonTopic(
                id = "c1_t3",
                chapterId = 1,
                topicNumber = 3,
                title = LocalizedText(
                    en = "3. Computer Ergonomics",
                    hi = "3. कंप्यूटर एर्गोनॉमिक्स (Computer Ergonomics)",
                    gu = "3. કોમ્પ્યુટર અર્ગોનોમિક્સ (Computer Ergonomics)"
                ),
                introduction = LocalizedText(
                    en = "Ergonomics is the science of designing the computer workstation to fit the user, rather than forcing the human body to fit an awkward, painful posture.",
                    hi = "एर्गोनॉमिक्स वह विज्ञान है जो कंप्यूटर वर्कस्टेशन को यूजर के शरीर के अनुकूल बनाता है, ताकि बिना किसी शारीरिक दर्द के स्वस्थ रूप से काम किया जा सके।",
                    gu = "અર્ગોનોમિક્સ એ વિજ્ઞાન છે જે કોમ્પ્યુટર ટેબલ અને ખુરશીને વપરાશકર્તાના શરીર મુજબ અનુકૂળ બનાવે છે જેથી દુખાવો ન થાય."
                ),
                explanation = LocalizedText(
                    en = "COPA students spend 6 to 8 hours daily coding, entering data, and assembling systems. Poor sitting posture causes severe Repetitive Strain Injuries (RSIs), cervical spine degeneration, and Carpal Tunnel Syndrome (CTS) in wrists. The top of the monitor screen should be exactly at or slightly below eye level, at an arm's length (50 to 70 cm) distance. The back should be upright and supported by lumbar cushion. Wrists should be straight while typing without bending upward or downward. Feet must rest flat on the floor or on an angled footrest.",
                    hi = "आईटी छात्र प्रतिदिन कई घंटे टाइपिंग और कोडिंग करते हैं। गलत तरीके से बैठने से रीढ़ की हड्डी में दर्द, गर्दन का अकड़ना और कलाई की नसों में सूजन (Carpal Tunnel Syndrome) हो जाती है। मॉनिटर की ऊपरी स्क्रीन हमेशा आंखों के स्तर पर और हाथ की दूरी (50-70 सेमी) पर होनी चाहिए। कुर्सी पर बैठते समय कमर सीधी रहे और दोनों पैर फर्श पर सपाट टिके होने चाहिए। कलाई को टाइप करते समय मोड़ना नहीं चाहिए।",
                    gu = "વિદ્યાર્થીઓ રોજ લાંબા કલાકો ટાઇપિંગ કરે છે. ખોટી બેસવાની રીતથી પીઠ અને કાંડામાં ગંભીર દુખાવો થાય છે જેને કાર્પલ ટનલ સિન્ડ્રોમ કહે છે. મોનિટર સ્ક્રીન આંખોની સમાંતર અને હાથ જેટલા અંતરે હોવી જોઈએ. કમર સીધી અને બંને પગ જમીન પર સપાટ રહેવા જોઈએ."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Maintain the 20-20-20 rule: Every 20 minutes, look at an object 20 feet away for 20 seconds.",
                        "Keep elbows bent at a 90 to 100-degree angle close to the body.",
                        "Do not rest wrists on hard sharp edges while actively typing.",
                        "Take short micro-breaks every 45 to 60 minutes to stretch neck and shoulders."
                    ),
                    hi = listOf(
                        "20-20-20 नियम का पालन करें: हर 20 मिनट बाद, 20 फीट दूर वस्तु को 20 सेकंड तक देखें।",
                        "टाइपिंग करते समय कोहनियों को शरीर के करीब 90 से 100 डिग्री के कोण पर रखें।",
                        "कलाई को टेबल के नुकीले कोनों पर दबाकर टाइप न करें।",
                        "हर 45 से 60 मिनट में थोड़ा उठकर कंधे और गर्दन को स्ट्रेच करें।"
                    ),
                    gu = listOf(
                        "20-20-20 નિયમનું પાલન કરો: દર 20 મિનિટે 20 ફૂટ દૂર 20 સેકન્ડ જુઓ.",
                        "ટાઈપ કરતી વખતે કોણીને 90 ડિગ્રીના ખૂણે રાખો.",
                        "કાંડાને ટેબલની તીક્ષ્ણ ધાર પર દબાવવા નહીં.",
                        "દર કલાકે થોડો સમય ઊભા થઈ કમર અને ડોક ખેંચો."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "A data entry operator suffering from severe wrist numbness adjusted his chair height and added a gel wrist rest, eliminating his symptoms in two weeks.",
                    hi = "कलाई के सुन्न होने से परेशान एक ऑपरेटर ने अपनी कुर्सी की ऊंचाई सही की और जेल पैड का उपयोग किया, जिससे दो सप्ताह में उसका दर्द दूर हो गया।",
                    gu = "કાંડાના દુખાવાથી પીડાતા એક વિદ્યાર્થીએ ખુરશીની ઊંચાઈ યોગ્ય કરી જેલ પેડ વાપર્યું, જેથી તેનો દુખાવો સંપૂર્ણ મટી ગયો."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Ergonomics", "एर्गोनॉमिक्स (Ergonomics)", "અર્ગોનોમિક્સ (Ergonomics)"),
                        definition = LocalizedText(
                            "The design of tools and workstations optimized for human comfort, health, and efficiency.",
                            "मानव शरीर के आराम, स्वास्थ्य और कार्यकुशलता के अनुकूल कार्यस्थल का वैज्ञानिक डिजाइन।",
                            "માનવ શરીરના આરામ અને કાર્યક્ષમતાને અનુરૂપ સાધનો અને વર્કસ્ટેશનની વૈજ્ઞાનિક રચના."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("20-20-20 Rule", "20-20-20 नियम", "20-20-20 નિયમ"),
                        definition = LocalizedText(
                            "Looking 20 feet away for 20 seconds every 20 minutes to prevent digital eye strain.",
                            "आंखों के तनाव को दूर करने के लिए हर 20 मिनट बाद 20 फीट दूर 20 सेकंड देखना।",
                            "આંખોનો થાક દૂર કરવા દર 20 મિનિટ પછી 20 ફૂટ દૂર 20 સેકન્ડ જોવાની પદ્ધતિ."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Good posture prevents chronic lifetime spine disorders.",
                        "Protect eyes with regular distance breaks.",
                        "Position monitors at eye level to prevent neck strain."
                    ),
                    hi = listOf(
                        "बैठने की सही मुद्रा जीवनभर की रीढ़ की बीमारियों से बचाती है।",
                        "नियमित ब्रेक लेकर आंखों के तनाव को कम करें।",
                        "गर्दन दर्द से बचने के लिए मॉनिटर को आंखों के स्तर पर रखें।"
                    ),
                    gu = listOf(
                        "યોગ્ય મુદ્રા જીવનભરના પીઠના દુખાવાથી બચાવે છે.",
                        "નિયમિત અંતરે બ્રેક લઈને આંખોનું રક્ષણ કરો.",
                        "ડોકના દુખાવાથી બચવા મોનિટર આંખની સમાંતર રાખો."
                    )
                ),
                visualBadge = "chair_posture"
            ),

            // Topic 4: Workplace Cleanliness
            LessonTopic(
                id = "c1_t4",
                chapterId = 1,
                topicNumber = 4,
                title = LocalizedText(
                    en = "4. Workplace Cleanliness",
                    hi = "4. कार्यस्थल स्वच्छता (Workplace Cleanliness)",
                    gu = "4. કાર્યસ્થળ સ્વચ્છતા (Workplace Cleanliness)"
                ),
                introduction = LocalizedText(
                    en = "A clean computer lab ensures that electronic hardware remains cool, components last longer, and hygiene is maintained for all users.",
                    hi = "एक स्वच्छ कंप्यूटर लैब यह सुनिश्चित करती है कि इलेक्ट्रॉनिक उपकरण ठंडे रहें, उनकी आयु लंबी हो और सभी छात्रों का स्वास्थ्य अच्छा रहे।",
                    gu = "સ્વચ્છ કોમ્પ્યુટર લેબ સુનિશ્ચિત કરે છે કે સાધનો ઠંડા રહે, આયુષ્ય વધે અને સ્વચ્છતા જળવાઈ રહે."
                ),
                explanation = LocalizedText(
                    en = "Dust is the silent killer of computer hardware. As cooling fans pull air across heatsinks and the power supply unit (SMPS), dust particles accumulate and form a thick insulating blanket over microchips, causing thermal shutdown and motherboard short circuits. Strict cleanliness rules must be observed: no food or beverages around keyboards, daily surface sanitization, and monthly air-blower cleaning of internal cabinets. Industrial workplaces adopt the Japanese 5S methodology: Sort (Seiri), Set in order (Seiton), Shine (Seiso), Standardize (Seiketsu), and Sustain (Shitsuke).",
                    hi = "धूल कंप्यूटर हार्डवेयर की सबसे बड़ी दुश्मन है। जब कूलिंग फैन हवा खींचते हैं, तो धूल सीपीयू हीट सिंक और पावर सप्लाई पर जम जाती है, जिससे प्रोसेसर ओवरहीट होकर बंद हो जाता है। लैब में कभी भी खाना या चाय-पानी न ले जाएं। स्क्रीन को माइक्रोफाइबर कपड़े से साफ करें। कार्यस्थल को व्यवस्थित रखने के लिए 5S पद्धति (Sort, Set in order, Shine, Standardize, Sustain) का पालन करें।",
                    gu = "ધૂળ કોમ્પ્યુટર હાર્ડવેરની સૌથી મોટી દુશ્મન છે. ફેન દ્વારા હવા ખેંચાતા ધૂળ પ્રોસેસર પર જામી જાય છે અને સિસ્ટમ ઓવરહીટ થઈ બંધ થઈ જાય છે. કીબોર્ડ પાસે ક્યારેય ચા-નાસ્તો ન કરવો. સ્ક્રીનને માઇક્રોફાઇબર કપડાથી સાફ કરવી અને 5S પદ્ધતિનું પાલન કરવું."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Strictly zero food, coffee, or soft drinks near computer desks.",
                        "Clean LCD/LED monitors using antistatic microfibre cloths; never spray liquid cleaner directly onto screens.",
                        "Use an antistatic air blower to clear dust from heatsinks every month.",
                        "Organize cables with ties to prevent floor clutter and tripping."
                    ),
                    hi = listOf(
                        "कंप्यूटर टेबल के पास खाना, चाय या कोल्ड ड्रिंक पूरी तरह वर्जित है।",
                        "मॉनिटर स्क्रीन को केवल एंटीस्टैटिक माइक्रोफाइबर कपड़े से पोंछें; सीधे स्क्रीन पर स्प्रे न करें।",
                        "हर महीने एयर ब्लोअर की मदद से कैबिनेट के अंदर जमी धूल साफ करें।",
                        "केबलों को टाई से बांधकर रखें ताकि वे फर्श पर बिखरे न रहें।"
                    ),
                    gu = listOf(
                        "કોમ્પ્યુટર ટેબલ પાસે ખાવા-પીવાની સખત મનાઈ છે.",
                        "મોનિટર સ્ક્રીન માત્ર એન્ટિસ્ટેટિક માઇક્રોફાઇબર કપડાથી સાફ કરવી.",
                        "દર મહિને એર બ્લોઅરથી કેબિનેટની ધૂળ સાફ કરવી.",
                        "કેબલ્સને ટાઈ વડે બાંધીને ફ્લોર સાફ રાખવો."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "A computer that was constantly crashing during AutoCAD rendering worked smoothly at full speed once the technician vacuumed dust out of its clogged CPU heatsink.",
                    hi = "एक कंप्यूटर जो बार-बार क्रैश हो रहा था, तकनीशियन द्वारा उसके हीट सिंक से धूल ब्लोअर द्वारा साफ करते ही सामान्य गति से चलने लगा।",
                    gu = "એક કોમ્પ્યુટર વારંવાર બંધ થઈ જતું હતું, ટેકનિશિયને તેના પ્રોસેસર પરથી ધૂળ સાફ કરતાં જ તે ફરી સરસ ચાલવા લાગ્યું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("5S", "5S पद्धति", "5S પદ્ધતિ"),
                        definition = LocalizedText(
                            "A Japanese workplace organization methodology: Sort, Set in order, Shine, Standardize, and Sustain.",
                            "स्वच्छता और व्यवस्था की जापानी प्रणाली: छांटना, सुव्यवस्थित करना, चमकाना, मानकीकरण और बनाए रखना।",
                            "સ્વચ્છતા અને સુવ્યવસ્થાની જાપાની પદ્ધતિ: છૂટું પાડવું, ગોઠવવું, ચમકાવવું, પ્રમાણિત કરવું અને જાળવી રાખવું."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Microfibre Cloth", "माइक्रोफाइबर कपड़ा", "માઇક્રોફાઇબર કાપડ"),
                        definition = LocalizedText(
                            "A soft, non-abrasive lint-free fabric that traps fine dust without scratching delicate display coatings.",
                            "एक मुलायम कपड़ा जो स्क्रीन पर बिना खरोंच डाले धूल को साफ करता है।",
                            "એક નરમ કાપડ જે સ્ક્રીન પર સ્ક્રેચ પાડ્યા વગર ધૂળ સાફ કરે છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Dust blocks cooling and destroys microprocessors.",
                        "No liquids near electronics prevents catastrophic short circuits.",
                        "Maintain an orderly desk following 5S principles."
                    ),
                    hi = listOf(
                        "धूल कूलिंग रोकती है और प्रोसेसर को नष्ट कर देती है।",
                        "कंप्यूटर के पास तरल पदार्थ न रखने से शॉर्ट सर्किट टल जाता है।",
                        "5S के नियमों का पालन कर वर्कस्टेशन को हमेशा साफ रखें।"
                    ),
                    gu = listOf(
                        "ધૂળ પ્રોસેસરને ઓવરહીટ કરી બગાડે છે.",
                        "પ્રવાહી દૂર રાખવાથી શોર્ટ સર્કિટ અટકે છે.",
                        "5S પદ્ધતિનું પાલન કરી ડેસ્ક સ્વચ્છ રાખો."
                    )
                ),
                visualBadge = "cleaning"
            ),

            // Topic 5: Fire Safety and Emergency Procedures
            LessonTopic(
                id = "c1_t5",
                chapterId = 1,
                topicNumber = 5,
                title = LocalizedText(
                    en = "5. Fire Safety and Emergency Procedures",
                    hi = "5. अग्नि सुरक्षा और आपातकालीन प्रक्रियाएं (Fire Safety & Emergencies)",
                    gu = "5. અગ્નિ સુરક્ષા અને કટોકટી પ્રક્રિયાઓ (Fire Safety & Emergencies)"
                ),
                introduction = LocalizedText(
                    en = "Electrical fires in computer labs can spread rapidly due to plastic casings and network cabling. Knowing extinguisher types and evacuation protocol saves lives.",
                    hi = "कंप्यूटर लैब में प्लास्टिक और केबलों के कारण बिजली की आग तेजी से फैल सकती है। अग्निशामक के प्रकार और निकासी नियमों को जानना जीवन रक्षक है।",
                    gu = "કોમ્પ્યુટર લેબમાં પ્લાસ્ટિક અને વાયરોને કારણે આગ ઝડપથી ફેલાઈ શકે છે. અગ્નિશામકના પ્રકારો અને બહાર નીકળવાના નિયમો જાણવા ખૂબ જરૂરી છે."
                ),
                explanation = LocalizedText(
                    en = "Fires are categorized into classes: Class A (wood, paper), Class B (flammable liquids), Class C (energized electrical equipment), and Class D (combustible metals). In computer facilities, Class C electrical fires occur due to overheating power supplies or short circuits. NEVER pour water on an electrical fire because water conducts high-voltage current directly into the rescuer. Use Carbon Dioxide (CO2) or Dry Chemical Powder (DCP) extinguishers. Remember the PASS technique: Pull the pin, Aim at the base of the fire, Squeeze the lever, and Sweep side to side.",
                    hi = "आग को वर्गों में बांटा गया है: क्लास A (लकड़ी, कागज), क्लास B (ज्वलनशील तरल), क्लास C (बिजली के उपकरण)। कंप्यूटर लैब में बिजली से लगने वाली आग क्लास C में आती है। बिजली की आग पर कभी भी पानी न डालें क्योंकि पानी बिजली का सुचालक है और जानलेवा करंट लग सकता है। इसके लिए कार्बन डाइऑक्साइड (CO2) या ड्राई पाउडर अग्निशामक का उपयोग करें। PASS तकनीक अपनाएं: पिन खींचें (Pull), आग के आधार पर निशाना लगाएं (Aim), लीवर दबाएं (Squeeze), और दायें-बायें घुमाएं (Sweep)।",
                    gu = "આગના વર્ગો છે: ક્લાસ A (લાકડું, કાગળ), ક્લાસ B (પ્રવાહી), ક્લાસ C (ઇલેક્ટ્રિકલ સાધનો). લેબમાં ક્લાસ C ઇલેક્ટ્રિકલ આગ લાગે છે. તેના પર ક્યારેય પાણી ન રેડવું કારણ કે પાણી કરંટનું વાહક છે. CO2 અગ્નિશામક વાપરો અને PASS પદ્ધતિ (Pull, Aim, Squeeze, Sweep) અનુસરો."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "NEVER use water on live electrical equipment; use CO2 extinguishers.",
                        "Memorize the location of fire alarms, emergency exit doors, and fire extinguishers.",
                        "If an electrical fire starts, hit the Emergency Power Off (EPO) or main breaker switch if safely reachable.",
                        "In thick smoke, stay low to the floor where air is cooler and cleaner.",
                        "Never use elevators during a fire evacuation; use stairwells and proceed to Assembly Point."
                    ),
                    hi = listOf(
                        "बिजली की आग पर कभी भी पानी न डालें; केवल CO2 अग्निशामक का उपयोग करें।",
                        "आपातकालीन निकास द्वार, फायर अलार्म और अग्निशामक की जगह याद रखें।",
                        "आग लगते ही सुरक्षित होने पर सबसे पहले मुख्य बिजली स्विच बंद करें।",
                        "धुआं होने पर फर्श के करीब झुककर चलें क्योंकि वहां हवा साफ होती है।",
                        "आग के समय कभी लिफ्ट का उपयोग न करें; सीढ़ियों से असेंबली पॉइंट पर जाएं।"
                    ),
                    gu = listOf(
                        "વીજળીની આગ પર ક્યારેય પાણી ન નાખો; માત્ર CO2 અગ્નિશામક વાપરો.",
                        "ઇમરજન્સી દરવાજા અને ફાયર એલાર્મનું સ્થાન યાદ રાખો.",
                        "સુરક્ષિત હોય તો તરત જ મેઈન પાવર સ્વિચ બંધ કરો.",
                        "ધુમાડો હોય ત્યારે નીચે નમીને ચાલો કારણ કે ત્યાં શુદ્ધ હવા હોય છે.",
                        "આગ વખતે લિફ્ટ ન વાપરવી; દાદરથી એસેમ્બલી પોઇન્ટ પર પહોંચવું."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "When smoke poured from a malfunctioning server UPS, a trainee immediately pulled the CO2 extinguisher pin and extinguished the fire at its base using PASS within seconds.",
                    hi = "सर्वर यूपीएस से धुआं निकलते ही एक छात्र ने तुरंत CO2 अग्निशामक की पिन खींची और PASS नियम से 10 सेकंड में आग बुझा दी।",
                    gu = "યુપીએસમાંથી ધુમાડો નીકળતા જ વિદ્યાર્થીએ CO2 અગ્નિશામકની મદદથી PASS પદ્ધતિથી થોડી જ સેકન્ડમાં આગ ઓલવી દીધી."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Class C Fire", "क्लास C आग", "ક્લાસ C આગ"),
                        definition = LocalizedText(
                            "Fires involving energized electrical equipment like computers, servers, and wiring.",
                            "बिजली के चालू उपकरणों जैसे कंप्यूटर, यूपीएस और वायरिंग से लगने वाली आग।",
                            "ચાલુ વીજળીના સાધનો જેવા કે કોમ્પ્યુટર, યુપીએસ અને વાયરમાં લાગતી આગ."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("PASS", "पास नियम (PASS)", "પાસ પદ્ધતિ (PASS)"),
                        definition = LocalizedText(
                            "Pull the pin, Aim at base of fire, Squeeze the lever, Sweep nozzle side-to-side.",
                            "पिन खींचें, आधार पर निशाना लगाएं, हैंडल दबाएं, और दायें-बायें घुमाएं।",
                            "પિન ખેંચો, આગના મૂળ પર નિશાન તાકો, હેન્ડલ દબાવો, ડાબે-જમણે ફેરવો."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Water on electrical fire causes fatal electrocution.",
                        "Use CO2 extinguishers for electronic hardware.",
                        "Evacuate calmly through fire stairwells to the Assembly Point."
                    ),
                    hi = listOf(
                        "बिजली की आग पर पानी डालना जानलेवा करंट का कारण बनता है।",
                        "इलेक्ट्रॉनिक्स के लिए CO2 अग्निशामक का ही प्रयोग करें।",
                        "आपातकाल में सीढ़ियों से सुरक्षित असेंबली पॉइंट पर एकत्रित हों।"
                    ),
                    gu = listOf(
                        "વીજળીની આગ પર પાણી નાખવું જીવલેણ છે.",
                        "ઇલેક્ટ્રોનિક્સ માટે CO2 અગ્નિશામક જ વાપરો.",
                        "શાંતિપૂર્વક દાદરથી બહાર નીકળી એસેમ્બલી પોઇન્ટ પર પહોંચો."
                    )
                ),
                visualBadge = "fire_extinguisher"
            ),

            // Topic 6: First Aid and Basic Safety
            LessonTopic(
                id = "c1_t6",
                chapterId = 1,
                topicNumber = 6,
                title = LocalizedText(
                    en = "6. First Aid and Basic Safety",
                    hi = "6. प्राथमिक चिकित्सा और बुनियादी सुरक्षा (First Aid & Basic Safety)",
                    gu = "6. પ્રાથમિક સારવાર અને મૂળભૂત સુરક્ષા (First Aid & Basic Safety)"
                ),
                introduction = LocalizedText(
                    en = "First aid is the immediate medical assistance provided to an injured person before emergency medical professionals arrive. Swift, correct action saves lives.",
                    hi = "प्राथमिक चिकित्सा वह पहली चिकित्सा सहायता है जो किसी घायल व्यक्ति को एम्बुलेंस आने से पहले दी जाती है। त्वरित और सही कार्रवाई जीवन बचाती है।",
                    gu = "પ્રાથમિક સારવાર એ ઈજાગ્રસ્ત વ્યક્તિને ડૉક્ટર આવે તે પહેલાં આપવામાં આવતી તાત્કાલિક મદદ છે, જે જીવન બચાવે છે."
                ),
                explanation = LocalizedText(
                    en = "Common laboratory injuries include electric shock, cuts from sharp metal chassis, minor soldering burns, and dizziness. If a peer suffers an electric shock, NEVER touch them directly while they are in contact with the live source; push them away using a dry non-conductive object like a dry wooden broomstick or plastic pipe. If the victim is unresponsive and not breathing, initiate CPR (Cardiopulmonary Resuscitation): push hard and fast in the center of the chest at 100 to 120 beats per minute. For minor burns, flush under cool running water for 15 minutes; never apply toothpaste, butter, or ice directly to burned skin.",
                    hi = "कंप्यूटर लैब में करंट लगना, कैबिनेट की तेज धार से कटना या सोल्डरिंग से जलना आम चोटें हैं। यदि किसी को करंट लगा हो, तो उसे नंगे हाथों से कभी न छुएं; सूखी लकड़ी या प्लास्टिक के पाइप से अलग करें। यदि व्यक्ति बेहोश है और सांस नहीं ले रहा, तो छाती के बीच में 100-120 प्रति मिनट की गति से दबाव देकर CPR शुरू करें। जलने पर 15 मिनट तक ठंडे बहते पानी के नीचे रखें; कभी भी टूथपेस्ट या बर्फ न लगाएं। तुरंत 108/112 पर कॉल करें।",
                    gu = "લેબમાં કરંટ લાગવો, વાગવું કે દાઝવું સામાન્ય છે. કરંટ લાગેલી વ્યક્તિને ક્યારેય ખુલ્લા હાથે ન પકડો; સૂકા લાકડા કે પ્લાસ્ટિકથી અલગ કરો. શ્વાસ બંધ હોય તો CPR શરૂ કરો. દાઝેલી જગ્યા પર 15 મિનિટ ઠંડુ પાણી રેડો; બરફ કે ટૂથપેસ્ટ ન લગાવો."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "In electric shock: cut power first, or separate using a dry wooden pole.",
                        "Call emergency medical helpline (108/112 in India) immediately.",
                        "Keep the computer lab first aid kit stocked with sterile gauze, antiseptic ointment, and bandages.",
                        "Cool burns with clean running water, never with grease, oil, or ice."
                    ),
                    hi = listOf(
                        "करंट लगने पर: पहले बिजली बंद करें या सूखी लकड़ी से पीड़ित को छुड़ाएं।",
                        "तुरंत आपातकालीन एम्बुलेंस (108/112) को फोन करें।",
                        "लैब के फर्स्ट एड बॉक्स में बैंडेज, डेटॉल, बर्न क्रीम और कैंची तैयार रखें।",
                        "जलने पर ठंडे बहते पानी का उपयोग करें, तेल या बर्फ का नहीं।"
                    ),
                    gu = listOf(
                        "કરંટ લાગે ત્યારે પહેલાં પાવર બંધ કરો અથવા સૂકા લાકડાથી છોડાવો.",
                        "તરત જ ઇમરજન્સી એમ્બ્યુલન્સ (108/112) ને ફોન કરો.",
                        "ફર્સ્ટ એઇડ બોક્સમાં પાટા, ડેટોલ અને બર્ન ક્રીમ તૈયાર રાખો.",
                        "દાઝવા પર ઠંડા પાણીનો ઉપયોગ કરો, તેલ કે બરફનો નહીં."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "When an electrician touched a live capacitor, his colleague kicked away the cable using heavy rubber safety boots and placed the unconscious technician in the recovery position until the ambulance arrived.",
                    hi = "जब एक तकनीशियन को लाइव कैपेसिटर से झटका लगा, तो साथी ने रबर के जूते से केबल हटाया और उसे रिकवरी स्थिति में लिटाया, जिससे उसकी जान बच गई।",
                    gu = "જ્યારે ટેકનિશિયનને કરંટ લાગ્યો, ત્યારે સાથીએ રબરના શૂઝ વડે વાયર દૂર કર્યો અને તેને રિકવરી પોઝિશનમાં સુવડાવી જીવ બચાવ્યો."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("CPR", "सीपीआर (CPR)", "સીપીઆર (CPR)"),
                        definition = LocalizedText(
                            "Cardiopulmonary Resuscitation: An emergency lifesaving technique combining chest compressions and ventilation.",
                            "हृदय और सांस रुकने पर छाती पर दबाव देकर सांस बहाल करने की जीवनरक्षक प्रक्रिया।",
                            "હૃદય કે શ્વાસ બંધ થતાં છાતી પર નિયમિત દબાણ આપીને પુનર્જીવિત કરવાની પ્રક્રિયા."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("First Aid Kit", "प्राथमिक चिकित्सा किट", "પ્રાથમિક સારવાર કીટ"),
                        definition = LocalizedText(
                            "A designated collection of medical supplies and equipment for emergency treatment.",
                            "आपातकालीन उपचार के लिए आवश्यक दवाइयों, पट्टियों और एंटीसेप्टिक का बक्सा।",
                            "કટોકટીમાં તાત્કાલિક સારવાર માટે જરૂરી દવાઓ અને પાટાનું બોક્સ."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Never touch a live electric shock victim directly.",
                        "Call emergency services immediately in severe accidents.",
                        "Cool burns with running water, not ice."
                    ),
                    hi = listOf(
                        "करंट लगे व्यक्ति को कभी सीधे नंगे हाथों से न छुएं।",
                        "गंभीर दुर्घटना में तुरंत आपातकालीन एम्बुलेंस को फोन करें।",
                        "जले हुए स्थान पर बर्फ नहीं, बहता ठंडा पानी डालें।"
                    ),
                    gu = listOf(
                        "કરંટ લાગેલ વ્યક્તિને ક્યારેય સીધા ખુલ્લા હાથે ન અડો.",
                        "ગંભીર અકસ્માતમાં તરત જ એમ્બ્યુલન્સ બોલાવો.",
                        "દાઝેલી ચામડી પર બરફ નહીં, વહેતું પાણી રેડો."
                    )
                ),
                visualBadge = "first_aid"
            ),

            // Topic 7: Safe Handling of Computer Equipment
            LessonTopic(
                id = "c1_t7",
                chapterId = 1,
                topicNumber = 7,
                title = LocalizedText(
                    en = "7. Safe Handling of Computer Equipment",
                    hi = "7. कंप्यूटर उपकरणों का सुरक्षित रख-रखाव (Safe Equipment Handling)",
                    gu = "7. કોમ્પ્યુટર સાધનોની સલામત સંભાળ (Safe Equipment Handling)"
                ),
                introduction = LocalizedText(
                    en = "Computer components contain millions of microscopic transistors etched on silicon. Gentle handling and static protection prevent irreversible component failure.",
                    hi = "कंप्यूटर के पुर्जों में सिलिकॉन पर लाखों सूक्ष्म ट्रांजिस्टर होते हैं। सावधानीपूर्वक पकड़ने और स्थैतिक बिजली से बचाव करने से उपकरण खराब नहीं होते।",
                    gu = "કોમ્પ્યુટરના ઘટકોમાં લાખો માઇક્રો ટ્રાન્ઝિસ્ટર હોય છે. સાવચેતીપૂર્વક કામ કરવાથી નાજુક સાધનો બગડતા નથી."
                ),
                explanation = LocalizedText(
                    en = "Electrostatic Discharge (ESD) is the transfer of static charge between objects. Walking across carpeted floors can charge human skin up to 10,000 volts. While humans feel static shock only above 3,000 volts, silicon chips can be incinerated by as little as 100 volts. Technicians must wear an antistatic wrist strap connected to a grounded metal frame. When installing RAM modules, expansion cards, or hard drives, hold them strictly by their non-conductive fiberglass edges; never touch the golden contact pins or solder joints. Never shake or drop mechanical hard drives, as the read-write heads hover micro-inches above spinning magnetic platters.",
                    hi = "इलेक्ट्रोस्टैटिक डिस्चार्ज (ESD) दो वस्तुओं के बीच स्थैतिक बिजली का बहाव है। हमारे शरीर में 10,000 वोल्ट तक का चार्ज जमा हो सकता है, जबकि नाजुक चिप्स केवल 100 वोल्ट में जल सकती हैं। हार्डवेयर पर काम करते समय हमेशा एंटीस्टैटिक रिस्ट स्ट्रैप पहनें। रैम या मदरबोर्ड को हमेशा उसके किनारों से पकड़ें, सुनहरी पिनों या चिप्स को न छुएं। चालू हार्ड डिस्क को कभी न हिलाएं क्योंकि उसका हेड डिस्क पर गिरकर डेटा हमेशा के लिए नष्ट कर सकता है।",
                    gu = "શરીરમાં જમા થયેલી સ્થિર વીજળી (ESD) નાજુક સિલિકોન ચિપ્સને બાળી શકે છે. હાર્ડવેરનું કામ કરતી વખતે એન્ટિસ્ટેટિક રિસ્ટબેન્ડ પહેરો. રેમ કે સર્કિટ બોર્ડને માત્ર તેની કિનારીઓથી પકડો, સોનેરી પિનને અડવું નહીં. ચાલુ હાર્ડ ડિસ્કને ક્યારેય હલાવવી નહીં."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Wear an ESD wrist strap or touch the unpainted metal chassis to ground static charge.",
                        "Always hold circuit boards and RAM modules by the outer edges only.",
                        "Keep fragile electronic components inside metallic antistatic bags until ready for installation.",
                        "Never force cables or RAM sticks into slots; ensure correct notch orientation before applying gentle pressure."
                    ),
                    hi = listOf(
                        "एंटीस्टैटिक रिस्ट स्ट्रैप पहनें या बिना पेंट वाले धातु के कैबिनेट को छूकर चार्ज डिस्चार्ज करें।",
                        "सर्किट बोर्ड और रैम को हमेशा सिर्फ बाहरी किनारों से पकड़ें।",
                        "पुर्जों को उपयोग करने तक एंटीस्टैटिक बैग में ही सुरक्षित रखें।",
                        "रैम या केबल को कभी जबरदस्ती न दबाएं; स्लॉट का कट मिलाकर ही हल्का दबाव डालें।"
                    ),
                    gu = listOf(
                        "એન્ટિસ્ટેટિક રિસ્ટબેન્ડ પહેરો અથવા મેટલ બોડીને અડીને ચાર્જ દૂર કરો.",
                        "સર્કિટ બોર્ડને હંમેશા તેની કિનારીઓથી જ પકડો.",
                        "નાજુક સાધનોને એન્ટિસ્ટેટિક બેગમાં જ સાચવો.",
                        "સ્લોટમાં રેમ યોગ્ય રીતે મેચ કરીને જ હળવેથી બેસાડવી."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "A student touched the gold contacts of a new DDR4 RAM module with sweaty, statically charged fingers, causing the memory stick to fail memory test diagnostics completely.",
                    hi = "एक छात्र ने पसीने और चार्ज से भरी उंगलियों से नई DDR4 रैम की सुनहरी पिनों को छू दिया, जिससे वह रैम हमेशा के लिए खराब हो गई।",
                    gu = "એક વિદ્યાર્થીએ નવી રેમની સોનેરી પિનને પસીનાવાળી આંગળીઓથી અડતાં તે રેમ કાયમ માટે બગડી ગઈ."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("ESD", "ईएसडी (Electrostatic Discharge)", "ઇએસડી (Electrostatic Discharge)"),
                        definition = LocalizedText(
                            "The sudden invisible discharge of static electricity that damages sensitive computer microchips.",
                            "स्थैतिक बिजली का अचानक बहाव जो सूक्ष्म कंप्यूटर चिप्स को जलाकर खराब कर देता है।",
                            "સ્થિર વીજળીનો અદ્રશ્ય પ્રવાહ જે કોમ્પ્યુટર ચિપ્સને કાયમ માટે નુકસાન કરે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Antistatic Bag", "एंटीस्टैटिक बैग", "એન્ટિસ્ટેટિક બેગ"),
                        definition = LocalizedText(
                            "A specialized silver-colored bag that shields electronic components from external static charges.",
                            "एक चांदी जैसे रंग का सुरक्षात्मक पाउच जो इलेक्ट्रॉनिक पुर्जों को स्थैतिक करंट से बचाता है।",
                            "એક ખાસ ચાંદી જેવા રંગની થેલી જે સાધનોને સ્ટેટિક ચાર્જથી સુરક્ષિત રાખે છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "ESD destroys chips invisibly without sparks or smoke.",
                        "Hold RAM and motherboards only by non-conductive edges.",
                        "Store electronic hardware inside protective antistatic bags."
                    ),
                    hi = listOf(
                        "ESD बिना धुआं या चिंगारी दिखे चिप्स को नष्ट कर देता है।",
                        "रैम और मदरबोर्ड को केवल किनारों से ही पकड़ें।",
                        "इलेक्ट्रॉनिक सामान को हमेशा एंटीस्टैटिक बैग में रखें।"
                    ),
                    gu = listOf(
                        "ESD વગર તણખાએ ચિપ્સને બાળી નાખે છે.",
                        "રેમ અને સર્કિટ બોર્ડને માત્ર કિનારીઓથી પકડો.",
                        "સાધનોને એન્ટિસ્ટેટિક બેગમાં સુરક્ષિત રાખો."
                    )
                ),
                visualBadge = "ram_handling"
            ),

            // Topic 8: Workplace Discipline and Behaviour
            LessonTopic(
                id = "c1_t8",
                chapterId = 1,
                topicNumber = 8,
                title = LocalizedText(
                    en = "8. Workplace Discipline and Behaviour",
                    hi = "8. कार्यस्थल अनुशासन और आचरण (Discipline & Behaviour)",
                    gu = "8. કાર્યસ્થળ શિસ્ત અને વર્તણૂક (Discipline & Behaviour)"
                ),
                introduction = LocalizedText(
                    en = "Professional discipline, mutual courtesy, and adherence to laboratory rules create an accident-free, productive learning environment.",
                    hi = "व्यावसायिक अनुशासन, आपसी सम्मान और नियमों का पालन एक सुरक्षित और उत्पादक शिक्षण वातावरण तैयार करता है।",
                    gu = "વ્યાવસાયિક શિસ્ત અને નિયમોનું પાલન અકસ્માત રહિત અને શાંતિપૂર્ણ વાતાવરણ બનાવે છે."
                ),
                explanation = LocalizedText(
                    en = "A computer lab is not a recreation room. Careless play, running, or playing practical jokes (horseplay) in confined lab aisles can cause students to trip over cables, shatter monitors, or suffer head injuries. Discipline includes arriving punctually, respecting assigned workstations, keeping noise levels low, and silencing mobile phones. Students must abide by the institute's Acceptable Use Policy (AUP): never tamper with another student's files, do not change desktop wallpapers maliciously, and never attempt to bypass administrative network security.",
                    hi = "कंप्यूटर लैब खेल का मैदान नहीं है। संकरी गलियों में दौड़ना, धक्का-मुक्की करना या मस्ती-मजाक करना तारों में उलझने और महंगे उपकरण टूटने का कारण बनता है। अनुशासन का अर्थ है समय पर आना, अपनी निर्धारित सीट पर बैठना, फोन को साइलेंट रखना और लैब नियमों का पालन करना। दूसरों की फाइलों से छेड़छाड़ न करें, पासवर्ड न बदलें और संस्थान की नेटवर्क सुरक्षा का सम्मान करें।",
                    gu = "કોમ્પ્યુટર લેબ એ રમતનું મેદાન નથી. સાંકડી જગ્યામાં દોડાદોડ કે મજાક-મસ્તી કરવાથી વાયરો ખેંચાઈને મોનિટર પડી શકે છે. સમયસર આવવું, પોતાનું કામ કરવું અને ફોન સાઇલન્ટ રાખવો એ શિસ્તના ભાગ છે. બીજા વિદ્યાર્થીઓની ફાઇલો સાથે છેડછાડ કરવી નહીં."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Zero tolerance for horseplay, running, or shoving inside computer laboratories.",
                        "Always keep volume muted or use personal headphones during audio tasks.",
                        "Follow instructions of lab instructors and lab assistants faithfully.",
                        "Tuck chairs under the table before stepping away to keep aisles clear."
                    ),
                    hi = listOf(
                        "कंप्यूटर लैब में दौड़ने, धक्का देने या मस्ती करने की सख्त मनाही है।",
                        "ऑडियो सुनते समय वॉल्यूम बंद रखें या हेडफोन का उपयोग करें।",
                        "लैब इंस्ट्रक्टर के दिशा-निर्देशों का पूरी ईमानदारी से पालन करें।",
                        "रास्ता साफ रखने के लिए उठते समय कुर्सी को टेबल के नीचे सरकाएं।"
                    ),
                    gu = listOf(
                        "લેબમાં દોડાદોડ કે ધક્કામુક્કી કરવા પર સખત મનાઈ છે.",
                        "ઓડિયો સાંભળતી વખતે હેડફોનનો ઉપયોગ કરો.",
                        "પ્રશિક્ષકના આદેશોનું ચુસ્તપણે પાલન કરો.",
                        "ઊભા થતી વખતે ખુરશી ટેબલ નીચે ગોઠવી રસ્તો ખુલ્લો રાખો."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Two students playfully chasing each other caught a monitor power cord with their shoes, sending a brand-new LED monitor crashing to the concrete floor.",
                    hi = "मस्ती में एक-दूसरे के पीछे दौड़ रहे दो छात्रों के पैर में मॉनिटर का तार फंस गया, जिससे नया एलईडी मॉनिटर फर्श पर गिरकर चकनाचूर हो गया।",
                    gu = "મસ્તીમાં દોડતા બે વિદ્યાર્થીઓના પગમાં વાયર ફસાઈ જતાં નવું મોનિટર જમીન પર પછડાઈને તૂટી ગયું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Horseplay", "उद्दंडता (Horseplay)", "તોફાન-મસ્તી (Horseplay)"),
                        definition = LocalizedText(
                            "Rough, boisterous, or playful behavior that leads to tripping and workplace accidents.",
                            "धक्का-मुक्की या मस्ती-मजाक जिससे दूसरों को चोट लगने या उपकरण टूटने का खतरा हो।",
                            "ધક્કામુક્કી કે અણછાજતી મસ્તી જેનાથી અકસ્માત અને નુકસાન થાય."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("AUP", "स्वीकार्य उपयोग नीति (AUP)", "સ્વીકાર્ય ઉપયોગ નીતિ (AUP)"),
                        definition = LocalizedText(
                            "Acceptable Use Policy: Clear rules governing ethical usage of institutional computing equipment.",
                            "कंप्यूटर और इंटरनेट के सही और नैतिक उपयोग से संबंधित संस्थान के नियम।",
                            "કોમ્પ્યુટર અને નેટવર્કના નૈતિક અને માન્ય ઉપયોગના નિયમો."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Professional behavior prevents preventable physical injuries.",
                        "Respect shared computing hardware and colleagues' privacy.",
                        "Keep aisles clear by tucking chairs in."
                    ),
                    hi = listOf(
                        "व्यावसायिक व्यवहार दुर्घटनाओं और चोटों को रोकता है।",
                        "लैब के उपकरणों और साथियों की निजता का सम्मान करें।",
                        "कुर्सी को टेबल के नीचे रखकर रास्ता हमेशा साफ रखें।"
                    ),
                    gu = listOf(
                        "શિસ્તબદ્ધ વર્તન અકસ્માતો અને ઈજાને અટકાવે છે.",
                        "સાધનો અને બીજાની પ્રાઈવસીનું સન્માન કરો.",
                        "ખુરશી વ્યવસ્થિત રાખી રસ્તો ખુલ્લો રાખો."
                    )
                ),
                visualBadge = "discipline"
            ),

            // Topic 9: E-Waste Management
            LessonTopic(
                id = "c1_t9",
                chapterId = 1,
                topicNumber = 9,
                title = LocalizedText(
                    en = "9. E-Waste Management",
                    hi = "9. ई-कचरा प्रबंधन (E-Waste Management)",
                    gu = "9. ઈ-વેસ્ટ મેનેજમેન્ટ (E-Waste Management)"
                ),
                introduction = LocalizedText(
                    en = "Electronic waste is one of the fastest-growing environmental crises in modern technology. Proper disposal and recycling safeguard nature and human health.",
                    hi = "इलेक्ट्रॉनिक कचरा आधुनिक युग के सबसे तेजी से बढ़ते पर्यावरणीय संकटों में से एक है। सही निपटान और रीसाइक्लिंग पर्यावरण और स्वास्थ्य की रक्षा करता है।",
                    gu = "ઈ-કચરો આજના આધુનિક યુગની સૌથી મોટી પર્યાવરણીય સમસ્યા છે. યોગ્ય નિકાલ અને રિસાયક્લિંગ પર્યાવરણ અને આરોગ્યનું રક્ષણ કરે છે."
                ),
                explanation = LocalizedText(
                    en = "E-Waste refers to discarded, obsolete, or damaged electrical and electronic gadgets such as old CPUs, cathode ray tubes, lithium batteries, print cartridges, and cables. Electronic circuits contain hazardous heavy metals including Lead (solder), Mercury (switches, backlights), Cadmium (rechargeable batteries), and Brominated Flame Retardants. When discarded in regular municipal trash dumps, rainwater leaches these toxins into drinking groundwater, causing kidney damage and nervous system failure. COPA students must follow the 3R approach: Reduce purchasing excess tech, Reuse functioning components (RAM, cables, power cords), and Recycle broken scrap exclusively via authorized, government-certified e-waste recyclers.",
                    hi = "ई-कचरा (E-Waste) पुराने और खराब इलेक्ट्रॉनिक उपकरणों जैसे मदरबोर्ड, मॉनिटर, बैटरियों और प्रिंटर कार्ट्रिज को कहते हैं। इनमें सीसा (Lead), पारा (Mercury) और कैडमियम जैसी जहरीली धातुएं होती हैं। साधारण कूड़ेदान में फेंकने पर बारिश के पानी में ये रसायन घुलकर भूजल और मिट्टी को जहरीला बना देते हैं। इससे कैंसर और किडनी की बीमारियां होती हैं। छात्रों को 3R नियम अपनाना चाहिए: जरूरत घटाना (Reduce), पुराने पुर्जों का पुनः उपयोग (Reuse), और अधिकृत रिसाइकलर को रीसायकल के लिए देना (Recycle)।",
                    gu = "ઈ-વેસ્ટ એટલે નકામા થયેલા ઇલેક્ટ્રોનિક સાધનો જેવા કે જૂના મધરબોર્ડ, બેટરી અને વાયરો. તેમાં સીસું, પારો અને કેડમિયમ જેવી ઝેરી ધાતુઓ હોય છે. સામાન્ય કચરામાં નાખવાથી આ ઝેર જમીનમાં ઉતરી પીવાના પાણીને પ્રદૂષિત કરે છે. 3R પદ્ધતિ અપનાવો: Reduce (વપરાશ ઘટાડવો), Reuse (ફરી ઉપયોગ કરવો), Recycle (અધિકૃત રિસાયકલરને આપવું)."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Never dispose of batteries, toner cartridges, or motherboards in standard trash cans.",
                        "Salvage reusable parts like SATA cables, cooling fans, and RAM sticks for training kits.",
                        "Permanently wipe confidential data from hard drives before handing them over for recycling.",
                        "Drop expired electronics only at government-authorized E-Waste Collection Centers."
                    ),
                    hi = listOf(
                        "बैटरियों, टोनर कार्ट्रिज या सर्किट बोर्ड को कभी सामान्य कूड़ेदान में न फेंकें।",
                        "चालू केबल, कूलिंग फैन और रैम को प्रैक्टिकल अभ्यास के लिए पुनः उपयोग करें।",
                        "हार्ड ड्राइव को रीसायकल करने से पहले उसका सारा गोपनीय डेटा पूरी तरह मिटा दें।",
                        "खराब सामान केवल सरकार द्वारा प्रमाणित ई-कचरा केंद्र पर ही जमा कराएं।"
                    ),
                    gu = listOf(
                        "બેટરી કે સર્કિટ બોર્ડને સામાન્ય કચરાપેટીમાં ક્યારેય ન ફેંકવા.",
                        "ચાલુ ફેન અને કેબલનો પ્રેક્ટિકલ શીખવા માટે ફરીથી ઉપયોગ કરવો.",
                        "હાર્ડ ડિસ્ક આપતાં પહેલાં તમામ ગુપ્ત ડેટા સંપૂર્ણ ભૂંસી નાખવો.",
                        "નકામા સાધનો માત્ર સરકાર માન્ય ઈ-કચરા કેન્દ્ર પર જ આપવા."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Instead of dumping 20 obsolete desktop computers, an IT department recovered 80GB hard drives and 4GB RAM sticks to build an offline library server for village schools.",
                    hi = "20 पुराने कंप्यूटरों को फेंकने के बजाय, आईटी विभाग ने उनकी हार्ड ड्राइव और रैम निकालकर ग्रामीण स्कूलों के लिए एक डिजिटल लाइब्रेरी सर्वर तैयार किया।",
                    gu = "20 જૂના કોમ્પ્યુટર્સ ફેંકી દેવાને બદલે હાર્ડ ડિસ્ક અને રેમ કાઢીને ગામડાની શાળા માટે ઑફલાઇન લાઇબ્રેરી સર્વર બનાવવામાં આવ્યું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("E-Waste", "ई-कचरा (E-Waste)", "ઈ-વેસ્ટ (E-Waste)"),
                        definition = LocalizedText(
                            "Electronic Waste: Discarded electronic equipment that is hazardous if not properly recycled.",
                            "नष्ट या पुराने इलेक्ट्रॉनिक उपकरण जिनका सही रीसाइक्लिंग न होने पर पर्यावरण को भारी नुकसान होता है।",
                            "નકામા થયેલા ઇલેક્ટ્રોનિક સાધનો જેનો યોગ્ય નિકાલ ન થાય તો પર્યાવરણને નુકસાન કરે છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("3R Principle", "3R सिद्धांत (Reduce, Reuse, Recycle)", "3R સિદ્ધાંત (Reduce, Reuse, Recycle)"),
                        definition = LocalizedText(
                            "The environmental hierarchy: Reduce consumption, Reuse working parts, and Recycle materials safely.",
                            "कचरा नियंत्रण का नियम: उपयोग घटाना, पुनः उपयोग करना और सुरक्षित रीसायकल करना।",
                            "પર્યાવરણ રક્ષણનો નિયમ: વપરાશ ઘટાડવો, ફરીથી વાપરવું અને યોગ્ય રીતે રિસાયકલ કરવું."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "E-waste contains toxic chemicals that poison groundwater.",
                        "Practice the 3R approach (Reduce, Reuse, Recycle).",
                        "Always dispose through certified e-waste recyclers."
                    ),
                    hi = listOf(
                        "ई-कचरे में मौजूद जहरीले तत्व पीने के पानी को दूषित करते हैं।",
                        "3R सिद्धांत (Reduce, Reuse, Recycle) का कड़ाई से पालन करें।",
                        "हमेशा प्रमाणित ई-कचरा रीसाइक्लिंग केंद्र का ही उपयोग करें।"
                    ),
                    gu = listOf(
                        "ઈ-કચરામાં રહેલા ઝેરી તત્વો ભૂગર્ભ જળને પ્રદૂષિત કરે છે.",
                        "3R પદ્ધતિનું ચુસ્તપણે પાલન કરો.",
                        "હંમેશા પ્રમાણિત રિસાયકલર દ્વારા જ નિકાલ કરો."
                    )
                ),
                visualBadge = "recycle"
            ),

            // Topic 10: Data Safety and Backup
            LessonTopic(
                id = "c1_t10",
                chapterId = 1,
                topicNumber = 10,
                title = LocalizedText(
                    en = "10. Data Safety and Backup",
                    hi = "10. डेटा सुरक्षा और बैकअप (Data Safety & Backup)",
                    gu = "10. ડેટા સુરક્ષા અને બેકઅપ (Data Safety & Backup)"
                ),
                introduction = LocalizedText(
                    en = "Data is the most valuable digital asset in modern organizations. Hardware can be repurchased, but lost personal documents or company databases are irreplaceable without backups.",
                    hi = "डेटा आधुनिक दुनिया की सबसे मूल्यवान संपत्ति है। हार्डवेयर दोबारा खरीदा जा सकता है, लेकिन बैकअप के बिना खोया हुआ डेटा कभी वापस नहीं आता।",
                    gu = "ડેટા એ આજના યુગની સૌથી કિંમતી સંપત્તિ છે. હાર્ડવેર નવું ખરીદી શકાય છે, પરંતુ બેકઅપ વગર ખોવાયેલો ડેટા ક્યારેય પાછો મળતો નથી."
                ),
                explanation = LocalizedText(
                    en = "Data loss occurs due to hardware failure, malware attacks (such as ransomware), accidental user deletion, power surges, or natural disasters. The golden standard of data protection is the 3-2-1 Backup Strategy: Maintain at least 3 copies of important data, store them on 2 different physical media types (e.g. internal SSD and external hard drive), with 1 copy placed offsite or in cloud storage (such as Google Drive or cloud vaults). Additionally, Uninterruptible Power Supply (UPS) units prevent sudden operating system shutoffs that corrupt ongoing disk write processes. Always safely unmount or eject USB storage drives before physically pulling them out.",
                    hi = "डेटा नष्ट होने के कई कारण हैं जैसे हार्ड डिस्क खराब होना, वायरस या रैनसमवेयर का हमला, गलती से फाइल डिलीट होना और अचानक बिजली चले जाना। डेटा सुरक्षा का सबसे बेहतरीन नियम 3-2-1 बैकअप रणनीति है: डेटा की 3 प्रतियां रखें, 2 अलग-अलग प्रकार के स्टोरेज मीडिया (जैसे कंप्यूटर और एक्सटर्नल हार्ड ड्राइव) पर, और 1 प्रति सुरक्षित ऑफसाइट या क्लाउड (जैसे गूगल ड्राइव) में रखें। कंप्यूटर में यूपीएस लगाने से अचानक बिजली जाने पर फाइलें खराब नहीं होतीं। पेन ड्राइव निकालने से पहले हमेशा 'Safely Remove / Eject' करें।",
                    gu = "હાર્ડ ડિસ્ક બગડવી, વાયરસ હુમલો કે અચાનક વીજળી જવાથી ડેટા લોસ થાય છે. ડેટા બચાવવા માટે 3-2-1 બેકઅપ નિયમ શ્રેષ્ઠ છે: ડેટાની 3 નકલો, 2 અલગ સ્ટોરેજ ડિવાઇસ પર, અને 1 નકલ ક્લાઉડ સ્ટોરેજમાં રાખો. UPS વાપરવાથી અચાનક શટડાઉનમાં ફાઈલો કરપ્ટ થતી નથી. પેન ડ્રાઈવ કાઢતા પહેલાં હંમેશા Eject કરો."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Follow the 3-2-1 rule: 3 copies, 2 media types, 1 offsite/cloud copy.",
                        "Always connect computer systems through a functional battery-backed UPS.",
                        "Safely eject USB flash drives to prevent file allocation table (FAT) corruption.",
                        "Perform periodic test restores to verify that your backup files open correctly."
                    ),
                    hi = listOf(
                        "3-2-1 नियम अपनाएं: 3 प्रतियां, 2 मीडिया प्रकार, 1 क्लाउड/ऑफसाइट प्रति।",
                        "कंप्यूटर को हमेशा काम करने वाले यूपीएस (UPS) से जोड़कर रखें।",
                        "फाइल सिस्टम खराब होने से बचाने के लिए पेन ड्राइव को हमेशा Eject करके ही निकालें।",
                        "नियमित रूप से बैकअप फाइलों को खोलकर चेक करें कि डेटा सुरक्षित है या नहीं।"
                    ),
                    gu = listOf(
                        "3-2-1 નિયમનું પાલન કરો: 3 નકલ, 2 માધ્યમ, 1 ક્લાઉડ સ્ટોરેજ.",
                        "કોમ્પ્યુટરને હંમેશા કાર્યક્ષમ UPS સાથે જોડો.",
                        "પેન ડ્રાઈવને હંમેશા Safely Remove / Eject કરીને જ બહાર કાઢો.",
                        "બેકઅપ ફાઈલો સાચે જ પુનઃપ્રાપ્ત થાય છે કે નહીં તે ચકાસતા રહો."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "When an accounting computer's hard drive suffered a catastrophic mechanical head crash, the accountant restored the entire annual ledger in 20 minutes from his cloud backup.",
                    hi = "जब एक अकाउंटेंट की हार्ड डिस्क अचानक पूरी तरह खराब हो गई, तो उसने क्लाउड बैकअप की मदद से 20 मिनट में सारा बहीखाता सुरक्षित वापस पा लिया।",
                    gu = "જ્યારે એકાઉન્ટન્ટની હાર્ડ ડિસ્ક અચાનક બગડી ગઈ, ત્યારે તેણે ક્લાઉડ બેકઅપથી માત્ર 20 મિનિટમાં તમામ હિસાબી ચોપડા પાછા મેળવી લીધા."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("3-2-1 Backup", "3-2-1 बैकअप रणनीति", "3-2-1 બેકઅપ નિયમ"),
                        definition = LocalizedText(
                            "Industry rule: 3 copies of data, 2 different storage media, 1 copy stored in the cloud or offsite.",
                            "डेटा सुरक्षा का नियम: 3 प्रतियां, 2 अलग माध्यम, और 1 प्रति दूरस्थ क्लाउड में सुरक्षित।",
                            "ડેટા સુરક્ષા નિયમ: 3 નકલો, 2 અલગ માધ્યમો અને 1 નકલ ક્લાઉડમાં."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("UPS", "यूपीएस (Uninterruptible Power Supply)", "યુપીએસ (Uninterruptible Power Supply)"),
                        definition = LocalizedText(
                            "A battery backup unit providing instantaneous power during blackout to enable safe file saves and shutdown.",
                            "बैटरी बैकअप उपकरण जो बिजली कटने पर कंप्यूटर को चालू रखता है ताकि काम सेव कर शटडाउन किया जा सके।",
                            "બેટરી બેકઅપ ઉપકરણ જે વીજળી જતાં થોડો સમય પાવર આપી ફાઈલો સેવ કરવામાં મદદ કરે છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Unbacked data is permanently vulnerable data.",
                        "Implement the 3-2-1 backup strategy.",
                        "Always safely eject USB storage before removal."
                    ),
                    hi = listOf(
                        "बिना बैकअप का डेटा कभी भी हमेशा के लिए खो सकता है।",
                        "3-2-1 बैकअप रणनीति का कड़ाई से पालन करें।",
                        "पेन ड्राइव निकालने से पहले हमेशा Safely Remove करें।"
                    ),
                    gu = listOf(
                        "બેકઅપ વગરનો ડેટા ગમે ત્યારે કાયમ માટે ગુમાવી શકાય છે.",
                        "3-2-1 બેકઅપ પદ્ધતિનો અમલ કરો.",
                        "પેન ડ્રાઈવ હંમેશા Eject કરીને જ બહાર કાઢો."
                    )
                ),
                visualBadge = "data_backup"
            ),

            // Topic 11: Basic Cyber Safety
            LessonTopic(
                id = "c1_t11",
                chapterId = 1,
                topicNumber = 11,
                title = LocalizedText(
                    en = "11. Basic Cyber Safety",
                    hi = "11. बुनियादी साइबर सुरक्षा (Basic Cyber Safety)",
                    gu = "11. મૂળભૂત સાયબર સુરક્ષા (Basic Cyber Safety)"
                ),
                introduction = LocalizedText(
                    en = "Connecting to the internet exposes workstations to global cyber threats. Cultivating safe online habits safeguards personal privacy and organizational networks.",
                    hi = "इंटरनेट से जुड़ते ही कंप्यूटर साइबर खतरों के संपर्क में आ जाता है। सुरक्षित ऑनलाइन आदतें व्यक्तिगत गोपनीयता और नेटवर्क की रक्षा करती हैं।",
                    gu = "ઇન્ટરનેટ સાથે જોડાતા જ કોમ્પ્યુટર પર સાયબર જોખમો વધી જાય છે. સલામત ઓનલાઇન આદતો અંગત માહિતી અને નેટવર્કને સુરક્ષિત રાખે છે."
                ),
                explanation = LocalizedText(
                    en = "Cyber safety encompasses practices to protect hardware, software, and sensitive credentials from hackers and malicious software (Malware). Common threats include Viruses (files that replicate and corrupt systems), Trojan Horses (disguised as legitimate software), Ransomware (encrypts files demanding extortion money), and Phishing (fraudulent emails pretending to be banks or employers to steal credentials). Security best practices include using strong passwords of 12+ characters combining uppercase, lowercase, numbers, and symbols; activating Two-Factor Authentication (2FA); never clicking unknown email links; and keeping antivirus software definitions updated.",
                    hi = "साइबर सुरक्षा में कंप्यूटर और व्यक्तिगत जानकारी को हैकर्स और मैलवेयर से बचाने के उपाय शामिल हैं। मुख्य खतरों में वायरस, ट्रोजन हॉर्स, रैनसमवेयर (जो फाइलों को लॉक करके फिरौती मांगता है) और फ़िशिंग (बैंक या कंपनी के नाम से फर्जी ईमेल भेजकर पासवर्ड चुराना) शामिल हैं। बचाव के लिए हमेशा 12+ अक्षरों का मजबूत पासवर्ड बनाएं, टू-फैक्टर ऑथेंटिकेशन (2FA) चालू करें, अज्ञात लिंक पर कभी क्लिक न करें और एंटीवायरस को हमेशा अपडेट रखें।",
                    gu = "સાયબર સુરક્ષામાં હેકર્સ અને માલવેર સામે સિસ્ટમનું રક્ષણ કરવાના નિયમો છે. વાયરસ, ટ્રોજન અને ફિશિંગ (નકલી લિંક્સ મોકલી પાસવર્ડ ચોરવા) મુખ્ય જોખમો છે. બચવા માટે મજબૂત પાસવર્ડ બનાવો, ટુ-ફેક્ટર ઓથેન્ટિકેશન (2FA) ચાલુ રાખો, અજાણી લિંક પર ક્લિક ન કરો અને એન્ટિવાયરસ અપડેટ રાખો."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Create complex passwords combining letters, numbers, and special symbols; never reuse passwords.",
                        "Enable Two-Factor Authentication (2FA) on all email, banking, and educational accounts.",
                        "Verify sender email addresses carefully before clicking links or downloading attachments.",
                        "Avoid conducting banking or confidential logins over unsecured public Wi-Fi networks."
                    ),
                    hi = listOf(
                        "अक्षर, अंक और प्रतीकों को मिलाकर मजबूत पासवर्ड बनाएं; एक ही पासवर्ड हर जगह न रखें।",
                        "ईमेल, बैंक और सभी जरूरी खातों पर टू-फैक्टर ऑथेंटिकेशन (2FA) सक्रिय करें।",
                        "लिंक पर क्लिक करने या फाइल डाउनलोड करने से पहले भेजने वाले का असली ईमेल पता जांचें।",
                        "असुरक्षित सार्वजनिक वाई-फाई पर कभी भी बैंकिंग या जरूरी पासवर्ड न डालें।"
                    ),
                    gu = listOf(
                        "અક્ષરો, નંબરો અને સિમ્બોલ મિક્સ કરી મજબૂત પાસવર્ડ બનાવો.",
                        "બધા મહત્વના ખાતાઓ પર 2FA (ટુ-ફેક્ટર ઓથેન્ટિકેશન) ચાલુ કરો.",
                        "કોઈપણ અજાણી લિંક પર ક્લિક કરતાં પહેલાં મોકલનારનું સરનામું ચકાસો.",
                        "જાહેર ખુલ્લા વાઈ-ફાઈ પર ક્યારેય બેંકિંગ ટ્રાન્ઝેક્શન ન કરવા."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "A student received an urgent email claiming 'Your scholarship is suspended! Click here to login'. Seeing the sender domain was '@fake-support.xyz', he reported it as a phishing scam.",
                    hi = "एक छात्र को ईमेल मिला कि 'आपकी स्कॉलरशिप रद्द हो रही है, तुरंत लॉगिन करें'। प्रेषक का फर्जी ईमेल पता देखकर छात्र ने तुरंत समझ लिया कि यह फ़िशिंग हमला है।",
                    gu = "વિદ્યાર્થીને સ્કોલરશીપ રદ થવાની નકલી લિંકવાળો ઈમેલ મળ્યો. નકલી ઈમેલ આઈડી જોતાં જ તેણે ફિશિંગ ઓળખી લીધું અને બચી ગયો."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Phishing", "फ़िशिंग (Phishing)", "ફિશિંગ (Phishing)"),
                        definition = LocalizedText(
                            "Deceptive fraudulent communications designed to trick victims into revealing passwords or financial data.",
                            "धोखाधड़ी वाले फर्जी संदेश जिनका उद्देश्य पासवर्ड या बैंक विवरण चुराना होता है।",
                            "છેતરપિંડીવાળા સંદેશાઓ જે વપરાશકર્તા પાસેથી પાસવર્ડ કે બેંકિંગ ડેટા પડાવી લેવા માટે રચાય છે."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("2FA", "2FA (Two-Factor Authentication)", "2FA (ટુ-ફેક્ટર ઓથેન્ટિકેશન)"),
                        definition = LocalizedText(
                            "A security mechanism requiring two separate forms of identification (e.g. password + SMS OTP) to log in.",
                            "लॉगिन के लिए दोहरी सुरक्षा परत, जिसमें पासवर्ड के साथ फोन ओटीपी की भी जरूरत होती है।",
                            "બેવડી સુરક્ષા પદ્ધતિ, જેમાં પાસવર્ડ ઉપરાંત ફોન પર આવતા OTP ની જરૂર પડે છે."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Think before you click any unexpected link.",
                        "Use unique passwords reinforced with 2FA.",
                        "Keep operating systems and antivirus software up to date."
                    ),
                    hi = listOf(
                        "किसी भी अनजान लिंक पर क्लिक करने से पहले जांचें।",
                        "2FA के साथ मजबूत और अलग-अलग पासवर्ड का उपयोग करें।",
                        "ऑपरेटिंग सिस्टम और एंटीवायरस को हमेशा अपडेट रखें।"
                    ),
                    gu = listOf(
                        "અજાણી લિંક પર ક્લિક કરતાં પહેલાં વિચાર કરો.",
                        "2FA સાથે મજબૂત પાસવર્ડ વાપરો.",
                        "ઓપરેટિંગ સિસ્ટમ અને એન્ટિવાયરસ નિયમિત અપડેટ રાખો."
                    )
                ),
                visualBadge = "cyber_security"
            ),

            // Topic 12: Computer Lab Safety Rules
            LessonTopic(
                id = "c1_t12",
                chapterId = 1,
                topicNumber = 12,
                title = LocalizedText(
                    en = "12. Computer Lab Safety Rules",
                    hi = "12. कंप्यूटर लैब सुरक्षा नियम (Computer Lab Safety Rules)",
                    gu = "12. કોમ્પ્યુટર લેબ સુરક્ષા નિયમો (Computer Lab Safety Rules)"
                ),
                introduction = LocalizedText(
                    en = "A computer lab is an expensive, shared technical facility. Strict adherence to Standard Operating Procedures (SOPs) ensures seamless learning and zero accidents.",
                    hi = "कंप्यूटर लैब एक मूल्यवान और साझा तकनीकी संसाधन है। सुरक्षा नियमों (SOPs) का पालन करने से दुर्घटनाएं नहीं होतीं और सभी को सीखने का समान अवसर मिलता है।",
                    gu = "કોમ્પ્યુટર લેબ એક કિંમતી સાધન છે. સુરક્ષા નિયમો (SOPs) નું પાલન કરવાથી કોઈ અકસ્માત થતો નથી અને બધા સરસ શીખી શકે છે."
                ),
                explanation = LocalizedText(
                    en = "Every ITI COPA computer lab operates under established safety rules: Enter and leave in an orderly line without crowding. Work only on your allocated workstation; never swap keyboards, mice, or cables without permission. Do not insert personal USB flash drives without instructor authorization and prior antivirus scanning. Organize cables safely inside floor conduits or desk raceways. When closing practical work, save all projects, properly shut down the operating system through the Start Menu, wait until the system fan powers down completely, and turn off monitor and wall switches. Push chairs neatly under the table before stepping outside.",
                    hi = "कंप्यूटर लैब के प्रमुख नियम: पंक्तिबद्ध होकर शांत भाव से अंदर आएं और बाहर जाएं। केवल अपनी निर्धारित सीट पर काम करें; शिक्षक की अनुमति के बिना कीबोर्ड, माउस या केबल की अदला-बदली न करें। बिना अनुमति के अपनी निजी पेन ड्राइव न लगाएं क्योंकि इससे वायरस फैल सकता है। केबलों को सही तरीके से व्यवस्थित रखें। काम खत्म होने पर सभी फाइलें सेव करें, स्टार्ट मेन्यू से सिस्टम को ठीक से शटडाउन करें, पंखे बंद होने पर मॉनिटर और दीवार का स्विच बंद करें और कुर्सी को टेबल के नीचे सलीके से रखें।",
                    gu = "લેબના મુખ્ય નિયમો: લાઈનમાં શાંતિથી પ્રવેશ કરો. તમને ફાળવેલ કોમ્પ્યુટર પર જ કામ કરો; મંજૂરી વગર માઉસ કે વાયરો બદલવા નહીં. પરવાનગી વગર પોતાની પેન ડ્રાઈવ ન જોડવી. કામ પૂરું થાય ત્યારે ફાઈલો સેવ કરી સ્ટાર્ટ મેનુમાંથી યોગ્ય શટડાઉન કરો. મોનિટર અને સ્વિચ બંધ કરી ખુરશી ટેબલ નીચે ગોઠવી બહાર નીકળો."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Work only on your designated workstation; do not tamper with other systems.",
                        "Never perform a 'hard shutdown' by holding the power button; always shut down through the OS.",
                        "Scan any permitted USB media with antivirus before opening files.",
                        "Keep lab emergency exits, fire extinguishers, and first aid kits unobstructed.",
                        "Leave your workstation tidy with keyboard, mouse, and chair neatly aligned."
                    ),
                    hi = listOf(
                        "केवल अपनी निर्धारित सीट पर कार्य करें; दूसरों के सिस्टम से छेड़छाड़ न करें।",
                        "पावर बटन दबाकर जबरदस्ती कंप्यूटर बंद न करें; स्टार्ट मेनू से ही शटडाउन करें।",
                        "अनुमति प्राप्त पेन ड्राइव को खोलने से पहले एंटीवायरस से स्कैन करें।",
                        "आपातकालीन निकास द्वार, अग्निशामक और फर्स्ट एड बॉक्स के सामने रास्ता खुला रखें।",
                        "काम के बाद कीबोर्ड, माउस और कुर्सी को व्यवस्थित रखकर ही लैब से निकलें।"
                    ),
                    gu = listOf(
                        "તમને સોંપેલા કોમ્પ્યુટર પર જ કામ કરો; બીજા સાધનો સાથે છેડછાડ ન કરવી.",
                        "પાવર બટન દબાવીને સીધું બંધ ન કરવું; સ્ટાર્ટ મેનુમાંથી જ શટડાઉન કરવું.",
                        "પેન ડ્રાઈવ ખોલતા પહેલાં એન્ટિવાયરસથી સ્કેન કરવી.",
                        "ઇમરજન્સી દરવાજા અને અગ્નિશામક સામેનો રસ્તો ખુલ્લો રાખવો.",
                        "કીબોર્ડ, માઉસ અને ખુરશી વ્યવસ્થિત ગોઠવીને જ બહાર જવું."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "By practicing orderly software shutdowns, the COPA lab reduced Windows boot corruption and disk errors from 15 incidents per month down to zero.",
                    hi = "हमेशा सही तरीके से शटडाउन करने के नियम का पालन करके, लैब में विंडोज करप्ट होने और डिस्क एरर आने की घटनाएं शून्य हो गईं।",
                    gu = "હંમેશા યોગ્ય શટડાઉન નિયમ પાળવાથી લેબમાં વિન્ડોઝ ફાઈલો કરપ્ટ થવાની સમસ્યાઓ સાવ બંધ થઈ ગઈ."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Lab SOP", "लैब एसओपी (Standard Operating Procedure)", "લેબ એસઓપી (Standard Operating Procedure)"),
                        definition = LocalizedText(
                            "Step-by-step instructions compiled by an organization to help workers carry out complex routine operations safely.",
                            "सुरक्षित और व्यवस्थित काम के लिए निर्धारित चरणबद्ध लिखित नियम।",
                            "સુરક્ષિત અને વ્યવસ્થિત કામગીરી માટેના ક્રમબદ્ધ નિયમો."
                        )
                    ),
                    KeyTerm(
                        term = LocalizedText("Graceful Shutdown", "उचित शटडाउन (Graceful Shutdown)", "યોગ્ય શટડાઉન (Graceful Shutdown)"),
                        definition = LocalizedText(
                            "Allowing the operating system to close programs, save registry settings, and park disk heads before cutting power.",
                            "बिजली बंद होने से पहले ऑपरेटिंग सिस्टम को सभी फाइलों और सेटिंग्स को सुरक्षित रूप से सहेजने देना।",
                            "વીજળી બંધ કરતાં પહેલાં સિસ્ટમને બધી ફાઈલો સેવ કરી ડિસ્ક હેડ સુરક્ષિત કરવાની પ્રક્રિયા."
                        )
                    )
                ),
                keyTakeaways = LocalizedList(
                    en = listOf(
                        "Lab safety rules protect both the student and the infrastructure.",
                        "Never hard-shutdown computers abruptly.",
                        "Leave every workstation cleaner than you found it."
                    ),
                    hi = listOf(
                        "लैब के नियम छात्रों और महंगे उपकरणों दोनों की रक्षा करते हैं।",
                        "कंप्यूटर को कभी भी जबरदस्ती सीधे बंद न करें।",
                        "वर्कस्टेशन को हमेशा साफ-सुथरा और व्यवस्थित छोड़ें।"
                    ),
                    gu = listOf(
                        "લેબના નિયમો વિદ્યાર્થીઓ અને સાધનો બંનેનું રક્ષણ કરે છે.",
                        "કોમ્પ્યુટરને ક્યારેય સીધું બંધ ન કરવું.",
                        "તમારું વર્કસ્ટેશન હંમેશા સ્વચ્છ રાખીને જ બહાર નીકળો."
                    )
                ),
                visualBadge = "lab_rules"
            )
        )

        return Chapter(
            id = 1,
            chapterNumber = 1,
            title = LocalizedText(
                en = "Safe Working Practices",
                hi = "सुरक्षित कार्य व्यवहार (Safe Working Practices)",
                gu = "સલામત કાર્ય પદ્ધતિઓ (Safe Working Practices)"
            ),
            description = LocalizedText(
                en = "Essential laboratory safety rules, electrical hazards, computer ergonomics, fire emergencies, e-waste, and data security for IT students.",
                hi = "आईटी छात्रों के लिए आवश्यक लैब सुरक्षा नियम, विद्युत खतरे, कंप्यूटर एर्गोनॉमिक्स, अग्नि आपातकाल, ई-कचरा और डेटा सुरक्षा।",
                gu = "આઈટી વિદ્યાર્થીઓ માટે આવશ્યક લેબ સુરક્ષા નિયમો, વિદ્યુત જોખમો, અર્ગોનોમિક્સ, અગ્નિ કટોકટી, ઈ-વેસ્ટ અને ડેટા સલામતી."
            ),
            topics = topics,
            questionBank = Chapter1Questions.allQuestions,
            questions = Chapter1Questions.allQuestions.take(15)
        )
    }
}
