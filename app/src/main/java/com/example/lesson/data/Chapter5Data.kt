package com.example.lesson.data

import com.example.lesson.model.*

object Chapter5Data {
    fun getChapter(): Chapter {
        val topics = listOf(
            LessonTopic(
                id = "c5_t1",
                chapterId = 5,
                topicNumber = 1,
                title = LocalizedText(
                    en = "1. Introduction to Word Processing",
                    hi = "1. वर्ड प्रोसेसिंग का परिचय (Introduction to Word Processing)",
                    gu = "1. વર્ડ પ્રોસેસિંગનો પરિચય (Introduction to Word Processing)"
                ),
                explanation = LocalizedText(
                    en = "Word Processing is the automated computerized production, editing, formatting, and printing of electronic text documents. Before word processors, mechanical typewriters required complete retyping if a single mistake occurred. Word processing revolutionized communication by enabling instant corrections, multiple fonts, copy-paste, spell-checking, and digital archiving.",
                    hi = "वर्ड प्रोसेसिंग कंप्यूटर के माध्यम से इलेक्ट्रॉनिक टेक्स्ट दस्तावेजों को तैयार करने, संपादित करने, सजाने और प्रिंट करने की स्वचालित तकनीक है। पहले मैकेनिकल टाइपराइटर पर एक भी गलती होने पर पूरा पन्ना दोबारा टाइप करना पड़ता था। वर्ड प्रोसेसिंग ने तुरंत गलती सुधारने, विभिन्न फॉन्ट, कॉपी-पेस्ट, स्पेलिंग जांच और दस्तावेजों को स्थायी रूप से सुरक्षित रखने की सुविधा दी।",
                    gu = "વર્ડ પ્રોસેસિંગ એ કોમ્પ્યુટર દ્વારા દસ્તાવેજો લખવાની, સુધારવાની, સજાવવાની અને પ્રિન્ટ કરવાની પદ્ધતિ છે. ટાઇપરાઇટર કરતાં તે ભૂલ સુધારવા અને ફોન્ટ બદલવા માટે અતિ સરળ છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Replaced mechanical typewriters with electronic text manipulation.",
                        "Enables instant error correction without erasing or retyping.",
                        "Popular word processors: Microsoft Word, LibreOffice Writer, Google Docs, Apple Pages."
                    ),
                    hi = listOf(
                        "मैकेनिकल टाइपराइटरों की जगह कंप्यूटर आधारित इलेक्ट्रॉनिक लेखन प्रणाली।",
                        "बिना पन्ना फाड़े या मिटाए तुरंत गलतियों को सुधारने की सुविधा।",
                        "प्रमुख वर्ड प्रोसेसर: माइक्रोसॉफ्ट वर्ड, लिब्रेऑफिस राइटर, गूगल डॉक्स।"
                    ),
                    gu = listOf(
                        "ટાઇપરાઇટરની સરખામણીમાં ઘણી વધુ સુવિધાઓ આપે છે.",
                        "ભૂલો સરળતાથી સુધારી શકાય છે.",
                        "મુખ્ય સોફ્ટવેર: MS Word, LibreOffice Writer, Google Docs."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Drafting a legal contract where clauses can be revised 20 times digitally before printing on physical stamp paper.",
                    hi = "वकील द्वारा कानूनी अनुबंध तैयार करना जिसमें बिना नया स्टाम्प पेपर खराब किए स्क्रीन पर 20 बार बदलाव किए जा सकते हैं।",
                    gu = "કાનૂની દસ્તાવેજ પ્રિન્ટ કરતાં પહેલાં કોમ્પ્યુટર પર વારંવાર સુધારી શકાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Word Processor", "वर्ड प्रोसेसर (Word Processor)", "વર્ડ પ્રોસેસર (Word Processor)"),
                        definition = LocalizedText(
                            "Software application designed for writing, editing, formatting, and printing documents.",
                            "दस्तावेजों को लिखने, सुधारने, सजाने और प्रिंट करने के लिए बनाया गया सॉफ्टवेयर।",
                            "દસ્તાવેજ તૈયાર કરવા અને પ્રિન્ટ કરવા માટેનું સોફ્ટવેર."
                        )
                    )
                ),
                visualBadge = "description"
            ),
            LessonTopic(
                id = "c5_t2",
                chapterId = 5,
                topicNumber = 2,
                title = LocalizedText(
                    en = "2. Introduction to MS-Word",
                    hi = "2. एमएस-वर्ड का परिचय (Introduction to MS-Word)",
                    gu = "2. MS-Word નો પરિચય (Introduction to MS-Word)"
                ),
                explanation = LocalizedText(
                    en = "Microsoft Word (MS-Word) is the world's most widely used flagship word processor developed by Microsoft as part of the Microsoft Office suite. First released in 1983 for Xenix, modern Word provides an expansive feature set spanning desktop publishing, cloud collaboration, equations, and mail merge. Files are saved in modern OpenXML '.docx' format.",
                    hi = "माइक्रोसॉफ्ट वर्ड (MS-Word) दुनिया का सबसे लोकप्रिय और मानक वर्ड प्रोसेसिंग सॉफ्टवेयर है, जिसे माइक्रोसॉफ्ट ने अपने ऑफिस सूट के हिस्से के रूप में बनाया है। इसे पहली बार 1983 में जारी किया गया था। आधुनिक एमएस-वर्ड में डेस्कटॉप पब्लिशिंग, गणितीय समीकरण, क्लाउड शेयरिंग और मेल मर्ज जैसी समृद्ध सुविधाएं हैं। इसकी फाइलें '.docx' प्रारूप में सुरक्षित होती हैं।",
                    gu = "માઈક્રોસોફ્ટ વર્ડ એ વિશ્વનું સૌથી લોકપ્રિય વર્ડ પ્રોસેસિંગ સોફ્ટવેર છે. તેની ફાઈલો '.docx' ફોર્મેટમાં સેવ થાય છે. તેમાં રિઝ્યુમ, પત્રો અને પુસ્તકો સરળતાથી લખી શકાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Default file extension: '.docx' (since Word 2007; older was '.doc').",
                        "Run command executable: 'winword' (type in Win + R to launch).",
                        "Default first document title: 'Document1 - Word'."
                    ),
                    hi = listOf(
                        "डिफ़ॉल्ट फाइल एक्सटेंशन: '.docx' (वर्ड 2007 से; पुराना '.doc' था)।",
                        "रन कमांड: 'winword' (Win + R दबाकर टाइप करें)।",
                        "डिफ़ॉल्ट दस्तावेज शीर्षक: 'Document1 - Word'।"
                    ),
                    gu = listOf(
                        "ડિફોલ્ટ એક્સટેન્શન: '.docx'.",
                        "રન કમાન્ડ: 'winword'.",
                        "ડિફોલ્ટ ફાઇલ નામ: 'Document1'."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Pressing Win + R, typing 'winword', and instantly getting a professional blank workspace on your screen.",
                    hi = "Win + R दबाकर 'winword' टाइप करते ही एक सेकंड में एमएस-वर्ड की खाली स्क्रीन आपके सामने आ जाती है।",
                    gu = "Win + R દબાવી 'winword' લખવાથી વર્ડ સીધું ખુલી જાય છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText(".docx", ".docx एक्सटेंशन", ".docx એક્સટેન્શન"),
                        definition = LocalizedText(
                            "Standard XML-based compressed zip file format used by Microsoft Word since Word 2007.",
                            "माइक्रोसॉफ्ट वर्ड द्वारा वर्ड 2007 से इस्तेमाल किया जाने वाला मानक ओपन XML आधारित फाइल प्रारूप।",
                            "MS Word નું પ્રમાણભૂત XML-આધારિત ફાઇલ ફોર્મેટ."
                        )
                    )
                ),
                visualBadge = "apps"
            ),
            LessonTopic(
                id = "c5_t3",
                chapterId = 5,
                topicNumber = 3,
                title = LocalizedText(
                    en = "3. Features and Uses of MS-Word",
                    hi = "3. एमएस-वर्ड की विशेषताएं और उपयोग (Features & Uses)",
                    gu = "3. MS-Word ની વિશેષતાઓ અને ઉપયોગો (Features & Uses)"
                ),
                explanation = LocalizedText(
                    en = "MS-Word is used across schools, colleges, banks, government departments, and multinational corporations. Key features include: WYSIWYG editing, Word Wrap (auto-breaking lines), Thesaurus and Grammar correction, Table creation, Picture and SmartArt embedding, Password Protection, Macro automation, and Mail Merge for mass communications.",
                    hi = "एमएस-वर्ड का उपयोग स्कूलों, कॉलेजों, सरकारी कार्यालयों और कॉर्पोरेट कंपनियों में किया जाता है। इसकी प्रमुख विशेषताएं: WYSIWYG (जैसा स्क्रीन पर दिखता है वैसा ही प्रिंट होता है), वर्ड रैप (स्वतः अगली लाइन में जाना), थिसॉरस (पर्यायवाची शब्दकोश), स्पेलिंग और व्याकरण जांच, टेबल्स, चित्र और स्मार्टआर्ट, पासवर्ड सुरक्षा और मेल मर्ज।",
                    gu = "MS Word ની મુખ્ય વિશેષતાઓ: WYSIWYG, Word Wrap, સ્પેલિંગ અને ગ્રામર ચેક, ટેબલ, ચિત્રો, મેઇલ મર્જ અને પાસવર્ડ સુરક્ષા. તે ઓફિસ અને શાળાના તમામ દસ્તાવેજો માટે વપરાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "WYSIWYG: 'What You See Is What You Get' gives pixel-perfect preview before printing.",
                        "Word Wrap: Automatic flow of text to the next line without pressing Enter.",
                        "Thesaurus (Shift + F7): In-built dictionary offering synonyms and antonyms.",
                        "Zoom level: Adjustable from 10% up to 500%."
                    ),
                    hi = listOf(
                        "WYSIWYG: जैसा स्क्रीन पर सजा हुआ दिखता है, कागज पर ठीक वैसा ही प्रिंट होता है।",
                        "वर्ड रैप: लाइन खत्म होने पर बिना Enter दबाए अपने आप नई लाइन शुरू हो जाना।",
                        "थिसॉरस (Shift + F7): पर्यायवाची शब्दों का अंतर्निहित शब्दकोश।",
                        "ज़ूम स्तर: न्यूनतम 10% से लेकर अधिकतम 500% तक।"
                    ),
                    gu = listOf(
                        "WYSIWYG: સ્ક્રીન જેવું જ પ્રિન્ટિંગ.",
                        "Word Wrap: નવી લીટી આપમેળે શરૂ થવી.",
                        "Thesaurus (Shift + F7): સમાનાર્થી શબ્દો શોધવા.",
                        "ઝૂમ રેન્જ: 10% થી 500% સુધી."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "An ITI student typing an assignment where MS-Word automatically underlines typing errors, wraps paragraphs neatly, and suggests richer vocabulary via Thesaurus.",
                    hi = "आईटीआई छात्र द्वारा प्रोजेक्ट असाइनमेंट टाइप करना, जिसमें वर्ड गलतियों को लाल लाइन से दिखाता है और थिसॉरस से बेहतर शब्द सुझाता है।",
                    gu = "વિદ્યાર્થી દ્વારા એસાઇનમેન્ટ બનાવતી વખતે વર્ડ આપમેળે ભૂલો સુધારે છે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("WYSIWYG", "WYSIWYG", "WYSIWYG"),
                        definition = LocalizedText(
                            "What You See Is What You Get – screen display faithfully matches the final printed output.",
                            "जो आप देखते हैं वही पाते हैं - स्क्रीन का रूप-रंग मुद्रित कागज के बिल्कुल समान होता है।",
                            "જેવું સ્ક્રીન પર દેખાય તેવું જ કાગળ પર પ્રિન્ટ થાય."
                        )
                    )
                ),
                visualBadge = "auto_awesome"
            ),
            LessonTopic(
                id = "c5_t4",
                chapterId = 4,
                topicNumber = 4,
                title = LocalizedText(
                    en = "4. MS-Word Interface and Ribbon",
                    hi = "4. एमएस-वर्ड इंटरफेस और रिबन (Interface & Ribbon)",
                    gu = "4. MS-Word ઇન્ટરફેસ અને રિબન (Interface & Ribbon)"
                ),
                explanation = LocalizedText(
                    en = "The modern Word interface is organized cleanly: 1. Title Bar (top center showing file name and window controls), 2. Quick Access Toolbar (QAT on the top left with Save, Undo, Redo), 3. Ribbon (broad command strip with tabs like File, Home, Insert, Layout, References, Mailings, Review, View), 4. Horizontal and Vertical Rulers, 5. Document Workspace, and 6. Status Bar (bottom bar showing page number, word count, proofing, and zoom slider).",
                    hi = "एमएस-वर्ड का इंटरफेस कई हिस्सों में व्यवस्थित है: 1. टाइटल बार (शीर्ष पर फाइल का नाम), 2. क्विक एक्सेस टूलबार (सेव, अनडू, रीडू शॉर्टकट्स), 3. रिबन (मुख्य पट्टी जिसमें Home, Insert, Layout, References, Review, View टैब हैं), 4. रूलर (पैमाना), 5. कार्यक्षेत्र (सफेद पन्ना), और 6. स्टेटस बार (सबसे नीचे पेज नंबर, कुल शब्द और ज़ूम स्लाइडर)।",
                    gu = "MS Word સ્ક્રીન માળખું: ટાઇટલ બાર, ક્વિક એક્સેસ ટૂલબાર, રિબન (Home, Insert, Layout જેવા ટેબ્સ), રૂલર, વર્કસ્પેસ અને નીચે સ્ટેટસ બાર."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Ribbon Tabs group related tools into distinct logical functional panels.",
                        "Home Tab: Most frequently used tools (Clipboard, Font, Paragraph, Styles, Editing).",
                        "Pressing Ctrl + F1 minimizes or expands the Ribbon strip.",
                        "Status Bar: Shows live word count and page numbers at the bottom."
                    ),
                    hi = listOf(
                        "रिबन टैब संबंधित टूल्स को व्यवस्थित समूहों में रखते हैं।",
                        "Home टैब: सबसे ज्यादा उपयोग होने वाले टूल्स (फॉन्ट, पैराग्राफ, स्टाइल्स)।",
                        "Ctrl + F1 दबाने से रिबन छिप जाता है या दोबारा खुल जाता है।",
                        "स्टेटस बार: स्क्रीन के नीचे पृष्ठ संख्या और कुल शब्दों की संख्या दिखाता है।"
                    ),
                    gu = listOf(
                        "રિબનમાં તમામ સાધનો ગ્રૂપમાં ગોઠવાયેલા હોય છે.",
                        "Home ટેબમાં સૌથી વધુ વપરાતા ફોન્ટ અને પેરાગ્રાફ ટૂલ્સ છે.",
                        "Ctrl + F1 થી રિબન સંતાડી કે બતાવી શકાય છે.",
                        "સ્ટેટસ બાર નીચે પેજ નંબર અને શબ્દો ગણે છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Checking the bottom-left Status Bar to confirm that your ITI essay has reached the mandatory 500-word limit while typing.",
                    hi = "टाइप करते समय नीचे स्टेटस बार पर नजर डालकर यह जांचना कि आपका निबंध 500 शब्दों की निर्धारित सीमा तक पहुंचा या नहीं।",
                    gu = "સ્ટેટસ બાર પરથી શબ્દોની ગણતરી ચકાસવી."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Ribbon", "रिबन (Ribbon)", "રિબન (Ribbon)"),
                        definition = LocalizedText(
                            "The primary user interface strip across the top of Word organizing tools into contextual tabs and command groups.",
                            "वर्ड स्क्रीन के शीर्ष पर स्थित मुख्य पट्टी जो विभिन्न टूल्स को टैब और समूहों में व्यवस्थित करती है।",
                            "સ્ક્રીનની ટોચ પર આવેલી તમામ કમાન્ડ્સ ધરાવતી મુખ્ય પટ્ટી."
                        )
                    )
                ),
                visualBadge = "tab"
            ),
            LessonTopic(
                id = "c5_t5",
                chapterId = 5,
                topicNumber = 5,
                title = LocalizedText(
                    en = "5. Creating, Opening and Saving Documents",
                    hi = "5. डॉक्यूमेंट बनाना, खोलना और सहेजना (Create, Open & Save)",
                    gu = "5. દસ્તાવેજ બનાવવો, ખોલવો અને સેવ કરવો (Create, Open & Save)"
                ),
                explanation = LocalizedText(
                    en = "Core file management operations are found under the File Tab (Backstage View): New (Ctrl + N) creates a blank document or selects from pre-designed templates; Open (Ctrl + O) browses local storage or OneDrive for existing files; Save (Ctrl + S) commits ongoing modifications; and Save As (F12) creates a new copy under a different file name, destination folder, or file type (e.g., PDF).",
                    hi = "फाइल प्रबंधन के मूल कार्य File टैब (Backstage View) में होते हैं: New (Ctrl + N) नया खाली पन्ना या टेम्पलेट खोलता है; Open (Ctrl + O) पहले से बनी फाइलों को खोलता है; Save (Ctrl + S) किए गए काम को सहेजता है; और Save As (F12) उसी फाइल को नए नाम, नए फोल्डर या PDF प्रारूप में सुरक्षित करने की अनुमति देता है।",
                    gu = "File મેનૂમાંથી: New (Ctrl + N) નવો દસ્તાવેજ ખોલે છે, Open (Ctrl + O) જૂનો દસ્તાવેજ ખોલે છે, Save (Ctrl + S) ફાઇલ સાચવે છે અને Save As (F12) નવા નામે સેવ કરે છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "New Document: Ctrl + N.",
                        "Open Existing Document: Ctrl + O.",
                        "Save Current File: Ctrl + S.",
                        "Save As (New Name/Location/PDF): F12 function key.",
                        "Close Active Document: Ctrl + W."
                    ),
                    hi = listOf(
                        "नया डॉक्यूमेंट: Ctrl + N।",
                        "मौजूदा डॉक्यूमेंट खोलना: Ctrl + O।",
                        "फाइल सहेजना: Ctrl + S।",
                        "Save As डायलॉग खोलना: F12 फंक्शन की।",
                        "सक्रिय डॉक्यूमेंट बंद करना: Ctrl + W।"
                    ),
                    gu = listOf(
                        "નવી ફાઇલ: Ctrl + N.",
                        "ફાઇલ ખોલવી: Ctrl + O.",
                        "સેવ કરવી: Ctrl + S.",
                        "Save As: F12 કી.",
                        "બંધ કરવી: Ctrl + W."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Pressing Ctrl + S every 5 minutes while typing your thesis so sudden power outages never cause lost work.",
                    hi = "टाइपिंग के दौरान हर 5 मिनट में Ctrl + S दबाते रहना ताकि अचानक बिजली गुल होने पर आपका काम न खोए।",
                    gu = "કામ કરતી વખતે નિયમિત Ctrl + S દબાવતા રહેવું જેથી ડેટા સુરક્ષિત રહે."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Save As (F12)", "सेव ऐज़ (Save As - F12)", "Save As (F12)"),
                        definition = LocalizedText(
                            "Command enabling a document to be saved under a different title, file format (like PDF), or drive path.",
                            "किसी डॉक्यूमेंट को नए नाम, नए फोल्डर या अलग प्रारूप (जैसे PDF) में सहेजने की कमांड।",
                            "ફાઇલને નવા નામે કે PDF ફોર્મેટમાં સેવ કરવાની કમાન્ડ."
                        )
                    )
                ),
                visualBadge = "save"
            ),
            LessonTopic(
                id = "c5_t6",
                chapterId = 5,
                topicNumber = 6,
                title = LocalizedText(
                    en = "6. Editing and Selecting Text",
                    hi = "6. टेक्स्ट संपादित करना और चुनना (Editing & Selecting Text)",
                    gu = "6. લખાણ સુધારવું અને સિલેક્ટ કરવું (Editing & Selecting Text)"
                ),
                explanation = LocalizedText(
                    en = "Editing involves revising existing content. Precise text selection is vital: Click and drag with mouse, or use keyboard shortcuts. Mouse selection shortcuts: Double-click selects a single Word; Triple-click selects the entire Paragraph; Ctrl + Click selects a Sentence. Ctrl + A selects the whole document. Use Ctrl + C (Copy), Ctrl + X (Cut), and Ctrl + V (Paste). Undo is Ctrl + Z and Redo is Ctrl + Y.",
                    hi = "टेक्स्ट में सुधार करने के लिए उसे चुनना (Select करना) पहला कदम है। चयन के त्वरित तरीके: किसी शब्द पर डबल-क्लिक करने से वह पूरा शब्द चुना जाता है; पैराग्राफ में तीन बार क्लिक (Triple-click) करने से पूरा पैराग्राफ चुना जाता है; Ctrl दबाकर क्लिक करने से पूरा वाक्य चुना जाता है। Ctrl + A से पूरा दस्तावेज चुना जाता है। कॉपी (Ctrl + C), कट (Ctrl + X), पेस्ट (Ctrl + V), अनडू (Ctrl + Z) और रीडू (Ctrl + Y)।",
                    gu = "ટેક્સ્ટ સિલેક્ટ કરવાની રીતો: ડબલ-ક્લિકથી શબ્દ સિલેક્ટ થાય, ટ્રિપલ-ક્લિકથી આખો પેરાગ્રાફ અને Ctrl + A થી સમગ્ર દસ્તાવેજ. કટ (Ctrl + X), કોપી (Ctrl + C), પેસ્ટ (Ctrl + V), Undo (Ctrl + Z), Redo (Ctrl + Y)."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Double-click: Selects one word.",
                        "Triple-click: Selects entire paragraph.",
                        "Ctrl + Click: Selects single sentence.",
                        "Ctrl + A: Selects entire document.",
                        "Undo: Ctrl + Z; Redo: Ctrl + Y."
                    ),
                    hi = listOf(
                        "डबल-क्लिक: एक शब्द का चयन।",
                        "ट्रिपल-क्लिक: पूरे पैराग्राफ का चयन।",
                        "Ctrl + क्लिक: एक पूरे वाक्य का चयन।",
                        "Ctrl + A: सम्पूर्ण दस्तावेज का चयन।",
                        "अनडू: Ctrl + Z; रीडू: Ctrl + Y।"
                    ),
                    gu = listOf(
                        "ડબલ ક્લિક: એક શબ્દ.",
                        "ટ્રિપલ ક્લિક: આખો પેરાગ્રાફ.",
                        "Ctrl + A: બધું જ સિલેક્ટ.",
                        "Undo: Ctrl + Z; Redo: Ctrl + Y."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Accidentally deleting your conclusion paragraph and pressing Ctrl + Z to restore it instantly unharmed.",
                    hi = "गलती से महत्वपूर्ण पैराग्राफ डिलीट हो जाने पर घबराए बिना तुरंत Ctrl + Z दबाकर उसे वापस लाना।",
                    gu = "ભૂલથી લખાણ ડિલીટ થઈ જતાં Ctrl + Z દબાવીને પાછું લાવવું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Clipboard", "क्लिपबोर्ड (Clipboard)", "ક્લિપબોર્ડ (Clipboard)"),
                        definition = LocalizedText(
                            "Temporary computer memory buffer holding cut or copied text/images ready for pasting.",
                            "कंप्यूटर मेमोरी का वह अस्थायी क्षेत्र जहां कट या कॉपी किया गया टेक्स्ट पेस्ट होने तक सुरक्षित रहता है।",
                            "કટ કે કોપી કરેલું લખાણ જ્યાં કામચલાઉ સંગ્રહાય છે તે મેમરી."
                        )
                    )
                ),
                visualBadge = "content_cut"
            ),
            LessonTopic(
                id = "c5_t7",
                chapterId = 5,
                topicNumber = 7,
                title = LocalizedText(
                    en = "7. Text Formatting – Font, Size, Colour and Styles",
                    hi = "7. टेक्स्ट फॉर्मेटिंग – फॉन्ट, साइज, रंग और शैलियां (Text Formatting)",
                    gu = "7. ટેક્સ્ટ ફોર્મેટિંગ – ફોન્ટ, સાઈઝ, કલર અને સ્ટાઇલ્સ (Text Formatting)"
                ),
                explanation = LocalizedText(
                    en = "Font formatting alters the aesthetic appearance of individual characters on the Home Tab. Core adjustments include: Font Family (Calibri, Arial, Times New Roman, Kruti Dev for Hindi), Font Size (default 11 pt; 72 pt = 1 inch), Bold (Ctrl + B), Italic (Ctrl + I), Underline (Ctrl + U), Strikethrough, Subscript (Ctrl + = for chemical formulas like CO2), Superscript (Ctrl + Shift + + for exponents like X2), Font Color, Text Highlight Color, and Change Case (Shift + F3).",
                    hi = "टेक्स्ट फॉर्मेटिंग होम (Home) टैब से अक्षरों के रूप-रंग को सुंदर बनाती है। इसमें शामिल हैं: फॉन्ट का नाम (जैसे Calibri, Arial, Times New Roman, हिन्दी हेतु Mangal या Kruti Dev), फॉन्ट साइज (डिफ़ॉल्ट 11 pt), बोल्ड (Ctrl + B - गहरा काला), इटैलिक (Ctrl + I - तिरछा), अंडरलाइन (Ctrl + U - नीचे रेखा), सबस्क्रिप्ट (Ctrl + = जैसे H₂O), सुपरस्क्रिप्ट (Ctrl + Shift + + जैसे X²), फॉन्ट कलर और चेंज केस (Shift + F3)।",
                    gu = "Home ટેબમાંથી અક્ષરોનું ફોર્મેટિંગ થાય છે: બોલ્ડ (Ctrl + B), ઇટાલિક (Ctrl + I), અંડરલાઇન (Ctrl + U), સાઇઝ (11 pt), રંગ, સબસ્ક્રિપ્ટ (H₂O), સુપરસ્ક્રિપ્ટ (X²) અને Change Case (Shift + F3)."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Bold: Ctrl + B; Italic: Ctrl + I; Underline: Ctrl + U.",
                        "Subscript (Ctrl + =): Lowers text (e.g., H₂O).",
                        "Superscript (Ctrl + Shift + +): Elevates text (e.g., 10²).",
                        "Change Case (Shift + F3): Cycles through Sentence case, lowercase, UPPERCASE.",
                        "Clear Formatting (Ctrl + Spacebar): Strips away all custom styling back to default."
                    ),
                    hi = listOf(
                        "बोल्ड: Ctrl + B; इटैलिक: Ctrl + I; अंडरलाइन: Ctrl + U।",
                        "सबस्क्रिप्ट (Ctrl + =): अक्षरों को आधार रेखा से नीचे लाता है (जैसे H₂O)।",
                        "सुपरस्क्रिप्ट (Ctrl + Shift + +): अक्षरों को ऊपर घात के रूप में लिखता है (जैसे X²)।",
                        "चेंज केस (Shift + F3): अक्षरों को बड़े या छोटे अक्षरों में बदलता है।",
                        "फॉर्मेटिंग साफ करना (Ctrl + Space): सभी फॉन्ट सजावट हटाकर सामान्य बनाता है।"
                    ),
                    gu = listOf(
                        "Ctrl + B: બોલ્ડ, Ctrl + I: ઇટાલિક, Ctrl + U: અંડરલાઇન.",
                        "Subscript: H₂O, Superscript: X².",
                        "Shift + F3: કેપિટલ-સ્મોલ અક્ષરો બદલવા.",
                        "Ctrl + Space: તમામ ફોર્મેટિંગ હટાવવા."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Writing a chemistry exam question paper typing chemical compounds like H2SO4 with Subscript, and mathematical formulas like (a + b)2 with Superscript.",
                    hi = "रसायन विज्ञान का पेपर बनाते समय H₂SO₄ में 2 और 4 को सबस्क्रिप्ट करना और गणित में (a+b)² में 2 को सुपरस्क्रिप्ट करना।",
                    gu = "ગણિત અને વિજ્ઞાનના પેપરમાં Subscript અને Superscript નો ઉપયોગ કરવો."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Superscript", "सुपरस्क्रिप्ट (Superscript)", "સુપરસ્ક્રીપ્ટ (Superscript)"),
                        definition = LocalizedText(
                            "Text formatted smaller and positioned slightly above the normal text baseline (e.g., 1st, X²).",
                            "सामान्य टेक्स्ट लाइन से थोड़ा ऊपर और छोटे आकार में लिखे जाने वाले अक्षर (जैसे X²)।",
                            "સામાન્ય લખાણ કરતાં સહેજ ઉપર દર્શાવાતો નાનો અક્ષર (જેમ કે X²)."
                        )
                    )
                ),
                visualBadge = "format_bold"
            ),
            LessonTopic(
                id = "c5_t8",
                chapterId = 5,
                topicNumber = 8,
                title = LocalizedText(
                    en = "8. Paragraph Formatting – Alignment, Indentation and Spacing",
                    hi = "8. पैराग्राफ फॉर्मेटिंग – अलाइनमेंट, इंडेंटेशन और स्पेसिंग (Paragraph Formatting)",
                    gu = "8. પેરાગ્રાફ ફોર્મેટિંગ – એલાઇનમેન્ટ, ઇન્ડેન્ટેશન અને સ્પેસિંગ (Paragraph Formatting)"
                ),
                explanation = LocalizedText(
                    en = "Paragraph formatting controls structure and positioning: 1. Text Alignment: Align Left (Ctrl + L, standard), Center (Ctrl + E, for headings), Align Right (Ctrl + R, for dates/signatures), and Justify (Ctrl + J, straight edges on both left and right margins). 2. Line Spacing: Vertical distance between text lines (Single 1.0, 1.15, 1.5, Double 2.0). 3. Indentation: Distance from margin (First Line Indent, Hanging Indent for bibliographies).",
                    hi = "पैराग्राफ फॉर्मेटिंग पैराग्राफ की बनावट तय करती है: 1. अलाइनमेंट: लेफ्ट (Ctrl + L - बाईं ओर सीधा), सेंटर (Ctrl + E - बीच में शीर्षक हेतु), राइट (Ctrl + R - दाईं ओर तारीख या हस्ताक्षर हेतु), और जस्टिफाई (Ctrl + J - दोनों किनारों से एकदम सीधा बराबर किताबों की तरह)। 2. लाइन स्पेसिंग: दो पंक्तियों के बीच की दूरी (1.15 या 1.5)। 3. इंडेंटेशन: मार्जिन से पैराग्राफ की पहली लाइन को आगे खिसकाना।",
                    gu = "પેરાગ્રાફ ફોર્મેટિંગમાં 4 એલાઇનમેન્ટ છે: Left (Ctrl + L), Center (Ctrl + E), Right (Ctrl + R), અને Justify (Ctrl + J). બે લીટી વચ્ચેની જગ્યા માટે Line Spacing અને ફકરો અંદર ખસેડવા Indentation વપરાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Align Left (Ctrl + L): Standard for body copy in Western languages.",
                        "Center (Ctrl + E): Ideal for main document titles and certificates.",
                        "Justify (Ctrl + J): Aligns text flush against both left and right margins for professional publishing.",
                        "Line Spacing shortcuts: Ctrl + 1 (Single), Ctrl + 2 (Double), Ctrl + 5 (1.5 lines)."
                    ),
                    hi = listOf(
                        "लेफ्ट (Ctrl + L): सामान्य बॉडी पैराग्राफ का डिफ़ॉल्ट अलाइनमेंट।",
                        "सेंटर (Ctrl + E): मुख्य शीर्षकों और प्रमाण पत्रों के लिए सर्वश्रेष्ठ।",
                        "जस्टिफाई (Ctrl + J): दोनों किनारों को सीधा रखता है जिससे पन्ना अखबार जैसा साफ दिखता है।",
                        "लाइन स्पेसिंग शॉर्टकट: Ctrl + 1 (सिंगल), Ctrl + 2 (डबल), Ctrl + 5 (1.5 लाइन स्पेस)।"
                    ),
                    gu = listOf(
                        "Left: સામાન્ય લખાણ.",
                        "Center: હેડિંગ માટે.",
                        "Justify: પુસ્તકોની જેમ બંને બાજુથી લીટી સરખી રાખવા.",
                        "Ctrl + 1 (Single Spacing), Ctrl + 2 (Double Spacing)."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Formatting an official letter by setting the subject heading to Bold Center (Ctrl+E), right-aligning the date (Ctrl+R), and setting the body paragraphs to Justify (Ctrl+J).",
                    hi = "कार्यालयीन पत्र में विषय को बीच में Center करना, तारीख को Right में रखना और पत्र के मुख्य भाग को Justify करके दोनों तरफ से बराबर करना।",
                    gu = "પત્રના હેડિંગને વચ્ચે અને તારીખને જમણી બાજુ સેટ કરવી."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Justify (Ctrl + J)", "जस्टिफाई (Justify - Ctrl + J)", "જસ્ટિફાય (Justify)"),
                        definition = LocalizedText(
                            "Paragraph alignment that adjusts word spacing so lines touch both the left and right margins evenly.",
                            "पैराग्राफ का संरेखण जो शब्दों के बीच स्पेस को ऐसे फैलाता है कि दोनों तरफ की लाइनें सीधी रहें।",
                            "લખાણ બંને કિનારીઓથી સરખી સીમામાં રહે તે રીતે ગોઠવવું."
                        )
                    )
                ),
                visualBadge = "format_align_justify"
            ),
            LessonTopic(
                id = "c5_t9",
                chapterId = 5,
                topicNumber = 9,
                title = LocalizedText(
                    en = "9. Bullets and Numbering",
                    hi = "9. बुलेट्स और नंबरिंग (Bullets and Numbering)",
                    gu = "9. બુલેટ્સ અને નંબરિંગ (Bullets and Numbering)"
                ),
                explanation = LocalizedText(
                    en = "Lists transform dense text into scannable points on the Home Tab. Bullets (unordered lists) use visual symbols (dots, checkmarks, arrows) when the order of items is flexible. Numbering (ordered lists) uses numerals (1, 2, 3), letters (A, B, C), or Roman numerals when sequence or rank matters. Multilevel lists create nested hierarchical outlines.",
                    hi = "बुलेट्स और नंबरिंग सूची बनाने के लिए प्रयुक्त होते हैं। जब बिंदुओं का कोई निश्चित क्रम न हो तो बुलेट्स (काले बिंदु, सही का निशान या तीर) का उपयोग किया जाता है। जब चरण या क्रम महत्वपूर्ण हों (जैसे 1, 2, 3 या A, B, C) तो नंबरिंग का उपयोग होता है। मल्टीलेवल लिस्ट से उप-सूचियां (जैसे 1.1, 1.2) बनाई जाती हैं।",
                    gu = "મુદ્દાઓને ક્રમબદ્ધ દર્શાવવા બુલેટ્સ અને નંબરિંગ વપરાય છે. ક્રમ વગરની યાદી માટે બુલેટ્સ (ચિહ્નો) અને ક્રમવાર પગલાં માટે નંબરિંગ (1, 2, 3 કે A, B, C) વપરાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Bullets: Best for feature lists, requirements, and unordered points.",
                        "Numbering: Best for step-by-step procedures and priority rankings.",
                        "Press Tab to demote to a sub-bullet; press Shift + Tab to promote back.",
                        "Define New Bullet allows using custom images or special Unicode symbols."
                    ),
                    hi = listOf(
                        "बुलेट्स: बिना किसी क्रम वाले बिंदुओं और विशेषताओं के लिए।",
                        "नंबरिंग: चरणबद्ध प्रक्रियाओं (Step 1, Step 2) और रैंकिंग के लिए।",
                        "Tab दबाने से उप-बिंदु (Sub-bullet) बनता है; Shift + Tab से वापस आता है।",
                        "Define New Bullet से अपनी पसंद का प्रतीक या चित्र बुलेट बनाया जा सकता है।"
                    ),
                    gu = listOf(
                        "બુલેટ્સ: ક્રમ વગરની યાદી માટે.",
                        "નંબરિંગ: ક્રમવાર પદ્ધતિ માટે.",
                        "Tab થી પેટા મુદ્દો બને છે.",
                        "કસ્ટમ ચિહ્નો પણ વાપરી શકાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Creating a step-by-step numbered guide for how to install software: 1. Download file, 2. Run setup, 3. Accept terms, 4. Finish.",
                    hi = "सॉफ्टवेयर इंस्टॉल करने के 4 चरणों को नंबरिंग (1, 2, 3, 4) में लिखना ताकि यूजर क्रम से आगे बढ़े।",
                    gu = "કોઈપણ પ્રક્રિયાના સ્ટેપ્સ 1, 2, 3 નંબરિંગમાં લખવા."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Multilevel List", "मल्टीलेवल लिस्ट (Multilevel List)", "મલ્ટીલેવલ લિસ્ટ"),
                        definition = LocalizedText(
                            "A list with nested hierarchical levels of indentation (e.g., Chapter 1 -> Section 1.1 -> Clause 1.1.1).",
                            "विभिन्न स्तरों और इंडेंट वाली पदानुक्रमित सूची (जैसे अध्याय 1 -> 1.1 -> 1.1.1)।",
                            "પેટા-મુદ્દાઓ ધરાવતી બહુસ્તરીય યાદી."
                        )
                    )
                ),
                visualBadge = "format_list_bulleted"
            ),
            LessonTopic(
                id = "c5_t10",
                chapterId = 5,
                topicNumber = 10,
                title = LocalizedText(
                    en = "10. Page Layout – Margins, Orientation and Size",
                    hi = "10. पेज लेआउट – मार्जिन, ओरिएंटेशन और साइज (Page Layout)",
                    gu = "10. પેજ લેઆઉટ – માર્જિન, ઓરિએન્ટેશન અને સાઈઝ (Page Layout)"
                ),
                explanation = LocalizedText(
                    en = "The Layout Tab configures physical page geometry: 1. Margins: Blank boundary space between text and paper edges (Normal is 1 inch on all 4 sides; Gutter margin adds extra space for bookbinding). 2. Orientation: Portrait (vertical, default) vs Landscape (horizontal). 3. Paper Size: Standard sizes like A4 (210 x 297 mm), Letter (8.5 x 11 in), and Legal. 4. Columns: Splitting text into multi-column newspaper layouts.",
                    hi = "Layout टैब से पन्ने की ज्यामिति तय होती है: 1. मार्जिन: पन्ने के चारों किनारों का खाली स्थान (सामान्यतः 1 इंच; जिल्दसाजी/बाइंडिंग के लिए Gutter Margin छोड़ा जाता है)। 2. ओरिएंटेशन: पोर्ट्रेट (Portrait - सीधा खड़ा) और लैंडस्केप (Landscape - आड़ा चौड़ा)। 3. पेपर साइज: A4 (मानक 210 x 297 मिमी) या Letter। 4. कॉलम्स: अखबार की तरह पैराग्राफ को 2 या 3 कॉलमों में बांटना।",
                    gu = "Layout ટેબથી પેજ સેટઅપ થાય છે. માર્જિન (1 ઇંચ), ઓરિએન્ટેશન (Portrait ઊભું અથવા Landscape આડું), સાઈઝ (A4 પ્રમાણભૂત) અને ન્યૂઝપેપર સ્ટાઇલ માટે Columns."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Normal Margin: 1 inch (2.54 cm) on Top, Bottom, Left, and Right.",
                        "Gutter Margin: Extra space added to the left or top margin specifically for book binding.",
                        "Portrait: Taller than wide; Landscape: Wider than tall (great for wide tables).",
                        "A4: Universal standard in India (210 mm width x 297 mm height)."
                    ),
                    hi = listOf(
                        "सामान्य मार्जिन: चारों तरफ 1-1 इंच खाली जगह।",
                        "गटर मार्जिन (Gutter Margin): किताब बाइंडिंग के लिए छोड़ी जाने वाली अतिरिक्त जगह।",
                        "पोर्ट्रेट (Portrait): सीधा खड़ा पन्ना; लैंडस्केप (Landscape): आड़ा चौड़ा पन्ना।",
                        "A4: भारत में सबसे ज्यादा इस्तेमाल होने वाला मानक कागज आकार।"
                    ),
                    gu = listOf(
                        "સામાન્ય માર્જિન: 1 ઇંચ.",
                        "ગટર માર્જિન: બાઇન્ડિંગ માટે વધારાની જગ્યા.",
                        "Portrait: ઊભું પાનું, Landscape: આડું પાનું.",
                        "A4 સાઈઝ: 210 x 297 mm."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Switching page orientation to Landscape to comfortably fit a wide 12-column employee salary sheet on a single printed sheet.",
                    hi = "12 कॉलम वाली कर्मचारियों की चौड़ी वेतन सूची प्रिंट करने के लिए पेज को Landscape (आड़ा) में बदलना।",
                    gu = "મોટું ટેબલ સમાવવા માટે પેજને Landscape કરવું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Gutter Margin", "गटर मार्जिन (Gutter Margin)", "ગટર માર્જિન (Gutter Margin)"),
                        definition = LocalizedText(
                            "Additional margin space added to the binding side of a document to prevent text from being hidden in the fold.",
                            "किताब की सिलाई या बाइंडिंग की तरफ छोड़ा जाने वाला अतिरिक्त खाली स्थान ताकि मुड़ने पर शब्द न छिपें।",
                            "બાઇન્ડિંગ વખતે લખાણ દબાઈ ન જાય તે માટે છોડવામાં આવતી વધારાની જગ્યા."
                        )
                    )
                ),
                visualBadge = "crop_portrait"
            ),
            LessonTopic(
                id = "c5_t11",
                chapterId = 5,
                topicNumber = 11,
                title = LocalizedText(
                    en = "11. Inserting Tables and Formatting Tables",
                    hi = "11. टेबल बनाना और फॉर्मेट करना (Tables in MS-Word)",
                    gu = "11. ટેબલ બનાવવું અને ફોર્મેટ કરવું (Tables in MS-Word)"
                ),
                explanation = LocalizedText(
                    en = "A Table organizes tabular data into horizontal Rows and vertical Columns; each intersection is a Cell. Insert via Insert Tab -> Table. Once created, two contextual tabs appear: Table Design (table styles, shading, borders) and Layout (inserting/deleting rows and columns, Merge Cells, Split Cells, cell alignment, and AutoFit). Pressing Tab in the last cell creates a new row.",
                    hi = "टेबल क्षैतिज पंक्तियों (Rows) और लंबवत स्तंभों (Columns) का जाल होती है जिसका प्रत्येक डिब्बा 'सेल' (Cell) कहलाता है। Insert टैब से Table बनाई जाती है। टेबल चुनते ही दो नए टैब खुलते हैं: Table Design (रंग, बॉर्डर) और Layout (पंक्तियां जोड़ना या हटाना, Merge Cells - सेलों को जोड़ना, Split Cells - सेल काटना, और ऑटोफिट)। अंतिम सेल में Tab दबाने से स्वतः नई पंक्ति जुड़ जाती है।",
                    gu = "ટેબલ Rows અને Columns નું બનેલું હોય છે અને તેનો દરેક ભાગ Cell કહેવાય છે. Insert -> Table માંથી ટેબલ ઉમેરાય છે. Layout ટેબમાંથી Merge Cells અને Split Cells થાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Cell: The smallest individual storage block formed by the intersection of row and column.",
                        "Merge Cells: Combines two or more selected cells into one single merged cell.",
                        "Split Cells: Divides a single cell into multiple sub-rows or columns.",
                        "Pressing Tab from the last cell of the table instantly inserts a new blank row at the bottom."
                    ),
                    hi = listOf(
                        "सेल (Cell): पंक्ति और कॉलम का कटान बिंदु।",
                        "मर्ज सेल्स (Merge Cells): कई चुनी हुई सेलों को मिलाकर एक बड़ा डिब्बा बनाना।",
                        "स्प्लिट सेल्स (Split Cells): एक सेल को कई भागों में बांटना।",
                        "टेबल की अंतिम सेल में Tab दबाने से नीचे एक नई पंक्ति स्वतः जुड़ जाती है।"
                    ),
                    gu = listOf(
                        "Cell: રો અને કોલમનો છેદબિંદુ.",
                        "Merge Cells: સેલ્સને જોડવા માટે.",
                        "Split Cells: સેલના ભાગ કરવા માટે.",
                        "છેલ્લી સેલમાં Tab દબાવતાં નવી રો ઉમેરાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Building a clean college timetable with 6 columns (Days) and 8 rows (Periods), merging the top row across all columns for 'COLLEGE SCHEDULE'.",
                    hi = "कॉलेज का टाइम टेबल बनाना, जिसमें सबसे ऊपर की पहली पंक्ति की सभी सेलों को Merge करके बड़ा शीर्षक 'COLLEGE TIMETABLE' लिखना।",
                    gu = "સમયપત્રક બનાવવા ટેબલનો ઉપયોગ કરવો અને હેડિંગ માટે Merge Cells કરવું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Merge Cells", "मर्ज सेल्स (Merge Cells)", "મર્જ સેલ્સ (Merge Cells)"),
                        definition = LocalizedText(
                            "Combining multiple adjacent table cells into a single unified cell.",
                            "कई पास-पास स्थित टेबल सेलों को मिलाकर एक बड़ी संयुक्त सेल बनाने की क्रिया।",
                            "એક કરતાં વધુ સેલ્સને જોડીને એક મોટી સેલ બનાવવી."
                        )
                    )
                ),
                visualBadge = "table_chart"
            ),
            LessonTopic(
                id = "c5_t12",
                chapterId = 5,
                topicNumber = 12,
                title = LocalizedText(
                    en = "12. Inserting Pictures, Shapes and Symbols",
                    hi = "12. चित्र, आकृतियां और प्रतीक जोड़ना (Pictures, Shapes & Symbols)",
                    gu = "12. ચિત્રો, આકારો અને પ્રતીકો ઉમેરવા (Pictures, Shapes & Symbols)"
                ),
                explanation = LocalizedText(
                    en = "Graphical elements elevate documents. Under the Insert Tab: 1. Pictures (from local disk or online), 2. Shapes (geometric shapes, arrows, flowcharts, banners), 3. Icons and 3D Models, and 4. Symbols (special characters not on keyboards like ©, ®, ₹, π, Ω). Use the Crop tool to trim photos, and set Wrap Text to 'Square' or 'Tight' so surrounding text flows smoothly.",
                    hi = "दस्तावेज को आकर्षक बनाने के लिए Insert टैब से ग्राफिक्स जोड़े जाते हैं: 1. चित्र (Pictures), 2. आकृतियां (Shapes जैसे तीर, आयत, सितारे), 3. आइकन और स्मार्टआर्ट, 4. सिंबल (Symbol जैसे ₹, ©, ®, π, Ω जो कीबोर्ड पर नहीं होते)। Crop टूल से चित्र के फालतू हिस्से काटे जाते हैं और Wrap Text में 'Square' चुनने से टेक्स्ट चित्र के चारों ओर सुंदर तरीके से लिपट जाता है।",
                    gu = "Insert ટેબમાંથી ફોટો (Pictures), આકારો (Shapes) અને પ્રતીકો (Symbols જેમ કે ₹, ©) ઉમેરી શકાય છે. Crop ટૂલથી ફોટો કપાય છે અને Wrap Text થી લખાણ ગોઠવાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Crop Tool: Trims unwanted outer boundaries of an image.",
                        "Wrap Text: Dictates text flow (Square, Tight, Behind Text, In Front of Text).",
                        "Shapes can hold text directly by typing after selecting them.",
                        "Symbols: Found under Insert -> Symbol for currency signs (₹, €, ¥) and Greek letters."
                    ),
                    hi = listOf(
                        "Crop टूल: चित्र के गैर-जरूरी बाहरी किनारों को काटना।",
                        "Wrap Text: चित्र के चारों ओर टेक्स्ट के बहाव को नियंत्रित करना।",
                        "आकृति (Shape) चुनकर सीधे टाइप करने से उसके अंदर टेक्स्ट लिखा जाता है।",
                        "Symbol: मुद्रा के चिन्ह (₹, $, €) और वैज्ञानिक प्रतीक (α, β, π) जोड़ने हेतु।"
                    ),
                    gu = listOf(
                        "Crop ટૂલ: ફોટો કાપવા માટે.",
                        "Wrap Text: ફોટાની આસપાસ લખાણ ગોઠવવા.",
                        "Shape પર સીધું લખી શકાય છે.",
                        "Symbol માંથી કરન્સી અને ચિહ્નો ઉમેરાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Inserting your college logo, setting Wrap Text to 'Square', and inserting the Indian Rupee symbol (₹) before fee figures using Insert -> Symbol.",
                    hi = "कॉलेज का लोगो लगाकर Wrap Text में 'Square' चुनना और फीस के आगे Insert -> Symbol से भारतीय रुपये का चिन्ह (₹) लगाना।",
                    gu = "લોગો ઉમેરીને ફીની રકમ આગળ ₹ નું ચિહ્ન ઉમેરવું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Wrap Text", "रैप टेक्स्ट (Wrap Text)", "રેપ ટેક્સ્ટ (Wrap Text)"),
                        definition = LocalizedText(
                            "Formatting control governing how paragraph text wraps around or interacts with an inserted graphic object.",
                            "चित्र के चारों ओर पैराग्राफ टेक्स्ट के बहने या दिखने के तरीके को नियंत्रित करने वाला विकल्प।",
                            "ચિત્રની આસપાસ લખાણ કેવી રીતે ગોઠવાશે તેનો વિકલ્પ."
                        )
                    )
                ),
                visualBadge = "image"
            ),
            LessonTopic(
                id = "c5_t13",
                chapterId = 5,
                topicNumber = 13,
                title = LocalizedText(
                    en = "13. Header, Footer and Page Numbers",
                    hi = "13. हेडर, फुटर और पेज नंबर (Header, Footer & Page Numbers)",
                    gu = "13. હેડર, ફૂટર અને પેજ નંબર (Header, Footer & Page Numbers)"
                ),
                explanation = LocalizedText(
                    en = "Headers and Footers maintain continuity across multi-page documents. Located under Insert Tab -> Header & Footer: Header appears in the top margin of every page (document title, author name); Footer appears in the bottom margin of every page (confidentiality notice, date, page numbers). Special options include 'Different First Page' (leaves cover page clean) and 'Different Odd & Even Pages' for book printing.",
                    hi = "हेडर और फुटर बहुपृष्ठीय दस्तावेजों में एकरूपता लाते हैं। Insert टैब के Header & Footer ग्रुप से जोड़े जाते हैं: हेडर (Header) प्रत्येक पन्ने के ऊपरी मार्जिन में स्वतः दिखता है (जैसे किताब का नाम या अध्याय शीर्षक); फुटर (Footer) प्रत्येक पन्ने के निचले मार्जिन में दिखता है (जैसे पेज नंबर, तारीख या कॉपीराइट)। 'Different First Page' विकल्प से पहले कवर पेज को बिना हेडर-फुटर के साफ रखा जा सकता है।",
                    gu = "Insert -> Header & Footer માંથી: હેડર દરેક પાનાની ટોચ પર આવે છે, ફૂટર દરેક પાનાના તળિયે આવે છે. 'Different First Page' થી પહેલા પેજ પર હેડર નથી આવતું."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Header: Repeats consistently in the top margin across pages.",
                        "Footer: Repeats consistently in the bottom margin across pages.",
                        "Page Numbers: Can be aligned left, center, or right with diverse formats (1, 2, 3 or Page 1 of 10).",
                        "Different First Page: Prevents headers and footers from printing on title/cover page."
                    ),
                    hi = listOf(
                        "हेडर: प्रत्येक पन्ने के ऊपरी भाग में स्वतः दोहराया जाता है।",
                        "फुटर: प्रत्येक पन्ने के निचले भाग में स्वतः दोहराया जाता है।",
                        "पेज नंबर: नीचे या ऊपर, बीच में या किनारे पर स्वतः बढ़ते क्रम में लगाया जा सकता है।",
                        "Different First Page: पहले कवर पेज को हेडर-फुटर और पेज नंबर 1 से मुक्त रखता है।"
                    ),
                    gu = listOf(
                        "હેડર: પાનાની ઉપરના ભાગે.",
                        "ફૂટર: પાનાના નીચેના ભાગે.",
                        "પેજ નંબર્સ આપમેળે ક્રમમાં આવે છે.",
                        "Different First Page કવર પેજ માટે વપરાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Setting a company name in the Header and 'Page X of Y' in the Footer, ensuring all 50 pages automatically carry professional identifiers.",
                    hi = "50 पेज के प्रोजेक्ट में हेडर में 'COPA ITI PROJECT' और फुटर में 'Page X of Y' लगाना ताकि सभी पन्नों पर नंबर अपने आप आ जाएं।",
                    gu = "હેડરમાં પ્રોજેક્ટનું નામ અને ફૂટરમાં પેજ નંબર સેટ કરવા."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Header", "हेडर (Header)", "હેડર (Header)"),
                        definition = LocalizedText(
                            "Designated text or graphic recurring in the top margin of consecutive document pages.",
                            "प्रत्येक पन्ने के ऊपरी मार्जिन में स्वतः दिखाई देने वाला निश्चित टेक्स्ट या लोगो।",
                            "દરેક પાનાની ટોચ પર દેખાતું સામાન્ય લખાણ કે લોગો."
                        )
                    )
                ),
                visualBadge = "vertical_align_top"
            ),
            LessonTopic(
                id = "c5_t14",
                chapterId = 5,
                topicNumber = 14,
                title = LocalizedText(
                    en = "14. Find and Replace",
                    hi = "14. फाइंड और रिप्लेस (Find and Replace)",
                    gu = "14. ફાઇન્ડ અને રિપ્લેસ (Find and Replace)"
                ),
                explanation = LocalizedText(
                    en = "Find and Replace automates global document revisions on the Home Tab (Editing group). Find (Ctrl + F) locates occurrences of a word or phrase instantly. Replace (Ctrl + H) substitutes the found word with replacement text. Clicking 'Replace' changes one occurrence at a time, while 'Replace All' updates every occurrence across the entire document simultaneously. Wildcards and Match Case options offer pinpoint search control.",
                    hi = "फाइंड और रिप्लेस पूरे दस्तावेज में शब्दों को खोजने और बदलने का सबसे तेज टूल है: Find (Ctrl + F) किसी शब्द या वाक्यांश को तुरंत ढूंढता है। Replace (Ctrl + H) खोजे गए शब्द को नए शब्द से बदल देता है। 'Replace' दबाने से एक-एक करके शब्द बदलता है, जबकि 'Replace All' दबाने से पूरे दस्तावेज के सभी शब्द एक ही सेकंड में एक साथ बदल जाते हैं।",
                    gu = "Home ટેબમાંથી Find (Ctrl + F) શબ્દ શોધે છે અને Replace (Ctrl + H) શબ્દ બદલે છે. 'Replace All' થી આખા દસ્તાવેજમાં તમામ શબ્દો એક સાથે બદલાઈ જાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Find shortcut: Ctrl + F (opens navigation search panel).",
                        "Replace shortcut: Ctrl + H (opens Find and Replace dialog).",
                        "Go To shortcut: Ctrl + G (jumps directly to a specific page or section).",
                        "Match Case checkbox restricts searching to exact capital/lowercase matches."
                    ),
                    hi = listOf(
                        "फाइंड शॉर्टकट: Ctrl + F (नेविगेशन पैनल खोलता है)।",
                        "रिप्लेस शॉर्टकट: Ctrl + H (फाइंड और रिप्लेस डायलॉग खोलता है)।",
                        "गो टू शॉर्टकट: Ctrl + G (सीधे किसी निश्चित पेज नंबर पर कूदने हेतु)।",
                        "Match Case: बड़े और छोटे अक्षरों का कड़ाई से मिलान करने के लिए।"
                    ),
                    gu = listOf(
                        "Find: Ctrl + F.",
                        "Replace: Ctrl + H.",
                        "Go To: Ctrl + G (ચોક્કસ પેજ પર જવા).",
                        "Replace All થી બધું એક સાથે બદલાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Using Ctrl + H to replace the old year '2025' with '2026' across a 200-page institutional report in 1 second by clicking 'Replace All'.",
                    hi = "Ctrl + H दबाकर 200 पन्नों की रिपोर्ट में जहां भी '2025' लिखा था, उसे एक क्लिक में '2026' में बदल देना।",
                    gu = "Ctrl + H વડે સમગ્ર દસ્તાવેજમાં જૂનું વર્ષ બદલીને નવું વર્ષ કરવું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Replace All", "रिप्लेस ऑल (Replace All)", "રિપ્લેસ ઓલ (Replace All)"),
                        definition = LocalizedText(
                            "Command replacing every instance of the searched term throughout the document in one execution.",
                            "पूरे दस्तावेज में खोजे गए शब्द की सभी प्रविष्टियों को एक ही क्लिक में नए शब्द से बदल देने वाली कमांड।",
                            "સમગ્ર દસ્તાવેજમાં તમામ શોધેલા શબ્દોને એક સાથે બદલવાની કમાન્ડ."
                        )
                    )
                ),
                visualBadge = "find_replace"
            ),
            LessonTopic(
                id = "c5_t15",
                chapterId = 5,
                topicNumber = 15,
                title = LocalizedText(
                    en = "15. Spelling and Grammar Check",
                    hi = "15. स्पेलिंग और ग्रामर चेक (Spelling & Grammar Check)",
                    gu = "15. સ્પેલિંગ અને ગ્રામર ચેક (Spelling & Grammar Check)"
                ),
                explanation = LocalizedText(
                    en = "MS-Word continually inspects text using built-in dictionaries and linguistic rules under the Review Tab. Mistakes are highlighted with color-coded underlines: 1. RED wavy underline: Possible spelling error or unrecognized word. 2. BLUE wavy underline: Potential grammatical or contextual mistake (e.g., using 'there' instead of 'their'). Press F7 to launch the full Spelling and Grammar correction pane.",
                    hi = "एमएस-वर्ड अंतर्निहित शब्दकोश से स्पेलिंग और व्याकरण की स्वचालित जांच करता है। गलतियों को रंगीन लहरदार रेखाओं द्वारा दर्शाया जाता है: 1. लाल लहरदार रेखा (Red Wavy Underline): वर्तनी (Spelling) की गलती या शब्दकोश में शब्द का न होना। 2. नीली लहरदार रेखा (Blue Wavy Underline): व्याकरण (Grammar) की गलती। पूरी जांच के लिए F7 फंक्शन की दबाई जाती है।",
                    gu = "Review ટેબમાંથી F7 કી વડે સ્પેલિંગ અને ગ્રામર ચેક થાય છે. લાલ લીટી સ્પેલિંગની ભૂલ દર્શાવે છે અને વાદળી લીટી ગ્રામરની ભૂલ દર્શાવે છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "F7 function key: Launches Spelling & Grammar pane immediately.",
                        "RED underline: Spelling error (or proper Indian noun not yet added to dictionary).",
                        "BLUE underline: Grammatical error or contextual word confusion.",
                        "Right-clicking any underlined word provides instant correction suggestions."
                    ),
                    hi = listOf(
                        "F7 फंक्शन की: तुरंत स्पेलिंग और व्याकरण जांच पैनल खोलती है।",
                        "लाल रेखा: स्पेलिंग की गलती (या भारतीय नाम जो शब्दकोश में नहीं है)।",
                        "नीली रेखा: व्याकरण (Grammar) की गलती।",
                        "रेखांकित शब्द पर माउस का राइट-क्लिक करके सही शब्द तुरंत चुना जा सकता है।"
                    ),
                    gu = listOf(
                        "F7 કી: સ્પેલિંગ અને ગ્રામર ચેક માટે.",
                        "લાલ લીટી: સ્પેલિંગ ભૂલ.",
                        "વાદળી લીટી: ગ્રામર ભૂલ.",
                        "રાઇટ ક્લિકથી સાચો શબ્દ પસંદ કરી શકાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Right-clicking your own name underlined in red and clicking 'Add to Dictionary' so Word never flags it as a mistake again.",
                    hi = "अपने नाम के नीचे लाल लाइन आने पर उस पर राइट-क्लिक करके 'Add to Dictionary' चुनना ताकि वर्ड उसे भविष्य में गलत न बताए।",
                    gu = "પોતાના નામ પર રાઇટ ક્લિક કરીને 'Add to Dictionary' કરવું."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("F7 Shortcut", "F7 शॉर्टकट (F7 Shortcut)", "F7 શોર્ટકટ"),
                        definition = LocalizedText(
                            "The universal Microsoft Office function key triggering interactive spelling and grammar proofing.",
                            "माइक्रोसॉफ्ट ऑफिस में स्पेलिंग और व्याकरण की जांच शुरू करने वाली सार्वभौमिक फंक्शन की।",
                            "સ્પેલિંગ અને ગ્રામર ચેક શરૂ કરવાની ફંક્શન કી."
                        )
                    )
                ),
                visualBadge = "spellcheck"
            ),
            LessonTopic(
                id = "c5_t16",
                chapterId = 5,
                topicNumber = 16,
                title = LocalizedText(
                    en = "16. Mail Merge",
                    hi = "16. मेल मर्ज (Mail Merge)",
                    gu = "16. મેઇલ મર્જ (Mail Merge)"
                ),
                explanation = LocalizedText(
                    en = "Mail Merge is one of MS-Word's most powerful productivity tools under the Mailings Tab. It generates personalized mass documents (letters, envelopes, address labels, exam hall tickets, certificates) by combining two files: 1. Main Document (contains boilerplate text identical for all recipients), and 2. Data Source (an Excel spreadsheet or Access database containing individual names, addresses, and marks). Merge Fields like «Student_Name» insert dynamic data.",
                    hi = "मेल मर्ज (Mail Merge) एमएस-वर्ड का सबसे शक्तिशाली टूल है जो Mailings टैब में होता है। यह सैकड़ों या हजारों लोगों के लिए व्यक्तिगत पत्र, लिफाफे, प्रवेश पत्र या प्रमाण पत्र चुटकियों में तैयार करता है। इसके लिए दो फाइलों की जरूरत होती है: 1. मुख्य दस्तावेज (Main Document - वह पत्र जो सबके लिए एक समान है), और 2. डेटा स्रोत (Data Source - एक्सेल शीट जिसमें छात्रों के नाम, पते और अंक होते हैं)। «Name» जैसे मर्ज फील्ड से व्यक्तिगत डेटा पत्र में भर जाता है।",
                    gu = "Mailings ટેબમાંથી મેઇલ મર્જ એ એક જ પત્રને સેંકડો લોકો માટે આપમેળે વ્યક્તિગત નામો સાથે તૈયાર કરવાની સુવિધા છે. તેમાં Main Document અને Data Source (Excel ફાઇલ) જોડાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Found under the Mailings Tab.",
                        "Requires two primary components: Main Document and Data Source.",
                        "Data Source is typically an Excel spreadsheet (.xlsx) with column headers.",
                        "Merge Fields: Special placeholders (e.g., «Name», «City») replaced during merge.",
                        "Output options: Print directly, edit individual documents, or send personalized emails."
                    ),
                    hi = listOf(
                        "Mailings टैब में स्थित होता है।",
                        "दो आवश्यक घटक: मुख्य दस्तावेज (Main Document) और डेटा स्रोत (Data Source)।",
                        "डेटा स्रोत आमतौर पर एक एक्सेल शीट (.xlsx) होती है जिसमें नाम और पते होते हैं।",
                        "मर्ज फील्ड (Merge Fields): «Name», «Marks» जैसे प्लेसहोल्डर जो असली डेटा से बदल जाते हैं।",
                        "परिणाम: एक साथ सभी के अलग-अलग पत्र प्रिंट करना या ईमेल भेजना।"
                    ),
                    gu = listOf(
                        "Mailings ટેબમાં આવેલું છે.",
                        "બે મુખ્ય ફાઇલો: Main Document અને Data Source.",
                        "ડેટા સોર્સ સામાન્ય રીતે Excel ફાઇલ હોય છે.",
                        "Merge Fields ના સ્થાને વ્યક્તિગત વિગતો મુકાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "An ITI institute principal printing 500 individualized examination admit cards in 2 minutes using Mail Merge connected to a student Excel sheet.",
                    hi = "आईटीआई कॉलेज प्रिंसिपल द्वारा 500 छात्रों के परीक्षा एडमिट कार्ड एक्सेल शीट जोड़कर केवल 2 मिनट में प्रिंट कर देना।",
                    gu = "Excel લિસ્ટ જોડીને 500 વિદ્યાર્થીઓના એડમિટ કાર્ડ ૨ મિનિટમાં છાપવા."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Data Source", "डेटा स्रोत (Data Source)", "ડેટા સોર્સ (Data Source)"),
                        definition = LocalizedText(
                            "The structured file (e.g., Excel table) containing recipient records populated into mail merge templates.",
                            "प्राप्तकर्ताओं के रिकॉर्ड (जैसे नाम, रोल नंबर, पता) वाली फाइल (एक्सेल शीट) जिसे मुख्य पत्र से जोड़ा जाता है।",
                            "નામો અને સરનામાંની યાદી ધરાવતી Excel ફાઇલ."
                        )
                    )
                ),
                visualBadge = "mark_email_read"
            ),
            LessonTopic(
                id = "c5_t17",
                chapterId = 5,
                topicNumber = 17,
                title = LocalizedText(
                    en = "17. Printing and Print Preview",
                    hi = "17. प्रिंटिंग और प्रिंट प्रीव्यू (Printing & Print Preview)",
                    gu = "17. પ્રિન્ટિંગ અને પ્રિન્ટ પ્રિવ્યૂ (Printing & Print Preview)"
                ),
                explanation = LocalizedText(
                    en = "Printing produces physical hard copies on paper. Accessed via File Tab -> Print or shortcut Ctrl + P (or Ctrl + F2). Modern Word features an integrated Print Preview on the right side of the Print screen showing exactly how pages will look on paper before sending to the printer. You can select Printer, specify Page Range (e.g., '1-5, 8, 12'), set Copies, and choose Single-sided vs Duplex printing.",
                    hi = "कागज पर हार्ड कॉपी निकालने के लिए प्रिंट का उपयोग होता है। इसका शॉर्टकट Ctrl + P (या Ctrl + F2) है। आधुनिक वर्ड में प्रिंट स्क्रीन के दाईं ओर 'Print Preview' (प्रिंट पूर्वदर्शन) दिखता है जो दिखाता है कि पन्ना प्रिंट होने के बाद कैसा दिखेगा। यहां से प्रिंटर का चयन, प्रतियों की संख्या (Copies), पेज रेंज (जैसे '1-5, 8') और दोतरफा छपाई (Duplex) चुनी जाती है।",
                    gu = "પ્રિન્ટ માટે શોર્ટકટ Ctrl + P અથવા Ctrl + F2 છે. જમણી બાજુ પ્રિન્ટ પ્રિવ્યૂ દેખાય છે જેથી કાગળ પર કેવું છપાશે તે જોઈ શકાય. પાના નંબરની રેન્જ (જેમ કે 1-5, 8) આપી શકાય છે."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Shortcut to Print: Ctrl + P or Ctrl + F2.",
                        "Print Preview prevents wasted paper and toner by identifying formatting flaws beforehand.",
                        "Page Range syntax: '1-4, 8, 11-15' prints only the specified pages.",
                        "Collate setting: Prints multi-page sets in sequence (1,2,3; 1,2,3) rather than grouped pages (1,1; 2,2)."
                    ),
                    hi = listOf(
                        "प्रिंट का शॉर्टकट: Ctrl + P या Ctrl + F2।",
                        "प्रिंट प्रीव्यू कागज और स्याही की बर्बादी रोकता है क्योंकि आप पहले ही गलतियां देख लेते हैं।",
                        "पेज रेंज: '1-4, 8' लिखने से केवल वही पन्ने छपेंगे।",
                        "कोलेट (Collate): कई सेट प्रिंट करते समय क्रम से (1,2,3; 1,2,3) प्रिंट करता है।"
                    ),
                    gu = listOf(
                        "શોર્ટકટ: Ctrl + P અથવા Ctrl + F2.",
                        "પ્રિન્ટ પ્રિવ્યૂ કાગળનો બગાડ અટકાવે છે.",
                        "પાના ક્રમ: '1-4, 8' લખીને ચોક્કસ પેજ છાપી શકાય.",
                        "Collate થી સેટ ક્રમબદ્ધ છપાય છે."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "Inspecting Print Preview to notice that a tiny 2-line signature was spilling over onto a wasteful page 2, allowing you to tighten line spacing back onto a single page.",
                    hi = "प्रिंट प्रीव्यू में यह देख लेना कि 2 लाइन का हस्ताक्षर बेवजह दूसरे पन्ने पर जा रहा है, और फॉन्ट थोड़ा छोटा करके पूरा पत्र एक ही पन्ने पर समेट लेना।",
                    gu = "પ્રિન્ટ પ્રિવ્યૂ જોઈને ખાતરી કરવી કે લખાણ બીજા વધારાના પેજ પર જતું નથી."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Print Preview", "प्रिंट प्रीव्यू (Print Preview)", "પ્રિન્ટ પ્રિવ્યૂ (Print Preview)"),
                        definition = LocalizedText(
                            "Screen display depicting exactly how the document will appear when transferred to physical paper.",
                            "स्क्रीन पर यह देखने की सुविधा कि मुद्रण के बाद दस्तावेज भौतिक कागज पर कैसा दिखाई देगा।",
                            "કાગળ પર છપાયા પછી દસ્તાવેજ કેવો દેખાશે તે સ્ક્રીન પર જોવાની સુવિધા."
                        )
                    )
                ),
                visualBadge = "print"
            ),
            LessonTopic(
                id = "c5_t18",
                chapterId = 5,
                topicNumber = 18,
                title = LocalizedText(
                    en = "18. Creating a Professional Document",
                    hi = "18. एक पेशेवर दस्तावेज तैयार करना (Creating a Professional Document)",
                    gu = "18. વ્યાવસાયિક દસ્તાવેજ બનાવવો (Creating a Professional Document)"
                ),
                explanation = LocalizedText(
                    en = "Creating a polished, professional document synthesizes all learned concepts: 1. Structure: Cover page, Table of Contents (generated from Heading styles on the References Tab), body text with consistent styles, and references. 2. Typography: Limit to 2 complementary font families (e.g., Arial for headings, Calibri for body). 3. Layout: Standard 1-inch margins, 1.15 line spacing, Justified body text, numbered headers/footers, and exporting to PDF (File -> Export) for universal platform compatibility.",
                    hi = "एक आकर्षक और पेशेवर दस्तावेज बनाने के लिए सभी सीखे गए नियमों का समन्वय किया जाता है: 1. संरचना: सुंदर कवर पेज, विषय-सूची (References टैब से Table of Contents), हेडिंग शैलियां और सुव्यवस्थित पैराग्राफ। 2. फॉन्ट: अधिकतम 2 फॉन्ट का प्रयोग करें (जैसे हेडिंग के लिए Arial और टेक्स्ट के लिए Calibri)। 3. लेआउट: 1 इंच मार्जिन, 1.15 लाइन स्पेसिंग, जस्टिफाई पैराग्राफ, पेज नंबर और भेजने से पहले फाइल को PDF में एक्सपोर्ट करना ताकि किसी भी फोन या कंप्यूटर पर रूप न बिगड़े।",
                    gu = "વ્યાવસાયિક દસ્તાવેજ બનાવવા: કવર પેજ, અનુક્રમણિકા (Table of Contents), ૨ યોગ્ય ફોન્ટ્સ, 1 ઇંચ માર્જિન, Justify એલાઇનમેન્ટ, પેજ નંબર્સ અને અંતે PDF ફોર્મેટમાં એક્સપોર્ટ કરવું."
                ),
                importantPoints = LocalizedList(
                    en = listOf(
                        "Use built-in Styles (Heading 1, Heading 2) to enable 1-click Table of Contents generation.",
                        "Never use more than 2-3 font styles in a formal publication.",
                        "Always proofread with F7 and inspect Print Preview before printing.",
                        "Export to PDF to preserve exact formatting across mobile and different operating systems."
                    ),
                    hi = listOf(
                        "Styles (Heading 1, 2) का उपयोग करें जिससे एक क्लिक में Table of Contents बन सके।",
                        "औपचारिक रिपोर्ट में 2 से अधिक फॉन्ट परिवारों का उपयोग कभी न करें।",
                        "प्रिंट से पहले F7 से स्पेलिंग जांचें और प्रिंट प्रीव्यू अवश्य देखें।",
                        "अंतिम फाइल को PDF में सेव करें ताकि दूसरे कंप्यूटर पर फॉन्ट और लेआउट कभी न बिगड़े।"
                    ),
                    gu = listOf(
                        "Heading Styles વાપરીને Table of Contents બનાવવું.",
                        "વધુમાં વધુ ૨ યોગ્ય ફોન્ટ્સ વાપરવા.",
                        "F7 વડે સ્પેલિંગ ચેક કરવું.",
                        "અંતિમ દસ્તાવેજને PDF ફોર્મેટમાં સાચવવો."
                    )
                ),
                realLifeExample = LocalizedText(
                    en = "An ITI COPA graduate creating a job-winning resume with a modern clean template, professional Calibri typography, and exporting as 'Student_Resume.pdf'.",
                    hi = "आईटीआई कोपा छात्र द्वारा एक उत्कृष्ट बायोडाटा तैयार करना, जिसमें सुंदर हेडिंग, बुलेट्स में योग्यताएं और अंत में 'Resume.pdf' बनाकर नौकरी हेतु आवेदन करना।",
                    gu = "ITI પાસ કર્યા પછી વ્યાવસાયિક બાયોડેટા બનાવીને PDF માં સેવ કરવો."
                ),
                keyTerms = listOf(
                    KeyTerm(
                        term = LocalizedText("Table of Contents", "विषय-सूची (Table of Contents)", "અનુક્રમણિકા (Table of Contents)"),
                        definition = LocalizedText(
                            "An automated list of document headings and their corresponding page numbers created from References Tab.",
                            "References टैब से हेडिंग स्टाइल के आधार पर बनाई जाने वाली पृष्ठ संख्या सहित स्वचालित विषय-सूची।",
                            "દસ્તાવેજના મથાળાઓ અને પેજ નંબર દર્શાવતી આપમેળે બનતી અનુક્રમણિકા."
                        )
                    )
                ),
                visualBadge = "assignment_turned_in"
            )
        )

        return Chapter(
            id = 5,
            chapterNumber = 5,
            title = LocalizedText(
                en = "Word Processing with MS-Word",
                hi = "एमएस-वर्ड के साथ वर्ड प्रोसेसिंग (Word Processing with MS-Word)",
                gu = "MS-Word સાથે વર્ડ પ્રોસેસિંગ"
            ),
            description = LocalizedText(
                en = "Comprehensive training on MS-Word interface, text formatting, paragraph alignment, tables, graphics, mail merge, and document creation.",
                hi = "एमएस-वर्ड इंटरफेस, टेक्स्ट फॉर्मेटिंग, पैराग्राफ अलाइनमेंट, टेबल्स, ग्राफिक्स, मेल मर्ज और पेशेवर दस्तावेज निर्माण का संपूर्ण प्रशिक्षण।",
                gu = "MS-Word ઇન્ટરફેસ, ફોર્મેટિંગ, ટેબલ્સ, ગ્રાફિક્સ, મેઇલ મર્જ અને દસ્તાવેજ નિર્માણનો સંપૂર્ણ અભ્યાસ."
            ),
            topics = topics,
            questionBank = Chapter5Questions.allQuestions,
            iconName = "description"
        )
    }
}
