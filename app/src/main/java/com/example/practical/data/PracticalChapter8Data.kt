package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter8Data {

    fun getTopics(): List<PracticalTopic> = listOf(
        topic1,
        topic2,
        topic3
    )

    // =========================================================================
    // TOPIC 1: Insert Text and Paragraphs
    // =========================================================================
    private val topic1 = PracticalTopic(
        id = 1,
        topicNumber = "8.1",
        title = LocalizedText(
            "Insert text and paragraphs",
            "टेक्स्ट और पैराग्राफ सम्मिलित करना",
            "ટેક્સ્ટ અને પેરેગ્રાફ ઉમેરવા"
        ),
        shortDescription = LocalizedText(
            "Use Find and Replace (Ctrl+H) with match case and whole word filters; insert typographic symbols and special characters; master methods for inserting the official Indian Rupee symbol (₹).",
            "फ़ाइंड एंड रिप्लेस (Ctrl+H) का उपयोग करें; टाइपोग्राफ़िक प्रतीक और विशेष वर्ण सम्मिलित करें; आधिकारिक भारतीय रुपया प्रतीक (₹) डालने के तरीके सीखें।",
            "ફાઈન્ડ એન્ડ રિપ્લેસ (Ctrl+H) વાપરો; વિશિષ્ટ પ્રતીકો ઉમેરો; ભારતીય રૂપિયો પ્રતીક (₹) ઉમેરવાની વિવિધ રીતો શીખો."
        ),
        aim = LocalizedText(
            "To master text insertion and editing techniques in word processing including Find & Replace automation, typographic character insertion, and inserting the official Indian Rupee currency symbol (₹).",
            "वर्ड प्रोसेसिंग में टेक्स्ट सम्मिलन और संपादन तकनीकों में महारत हासिल करना, जिसमें फ़ाइंड एंड रिप्लेस ऑटोमेशन, विशेष प्रतीक और भारतीय रुपया चिन्ह (₹) शामिल हैं।",
            "વર્ડ પ્રોસેસિંગમાં લખાણ ઉમેરવા અને સુધારવાની પદ્ધતિઓ, ફાઈન્ડ એન્ડ રિપ્લેસ, પ્રતીકો અને સત્તાવાર ભારતીય રૂપિયા પ્રતીક (₹) નો અભ્યાસ કરવો."
        ),
        learningObjectives = listOf(
            LocalizedText("Execute automated Find and Replace operations (Ctrl + H) using Match Case and Find Whole Words Only filters.", "फ़ाइंड एंड रिप्लेस (Ctrl+H) का उपयोग करके टेक्स्ट को स्वचालित रूप से खोजना और बदलना।", "ફાઈન્ડ એન્ડ રિપ્લેસ (Ctrl+H) વડે લખાણ આપોઆપ શોધવું અને બદલવું."),
            LocalizedText("Insert typographic symbols and characters (©, ®, ™, °, ±, ∞) using the Insert Symbol gallery.", "इन्सर्ट सिंबल गैलरी से कॉपीराइट, ट्रेडमार्क और गणितीय प्रतीक सम्मिलित करना।", "Insert Symbol ગેલેરીમાંથી કોપીરાઇટ, ટ્રેડમાર્ક અને ગણિતના પ્રતીકો ઉમેરવા."),
            LocalizedText("Insert the official Indian Rupee symbol (₹) using keyboard shortcuts (Ctrl+Alt+4 / AltGr+4), Unicode conversion (20B9 + Alt+X), and Symbol dialog.", "शॉर्टकट (Ctrl+Alt+4), यूनिकोड (20B9 + Alt+X) और सिंबल संवाद से भारतीय रुपया प्रतीक (₹) डालना।", "શોર્ટકટ (Ctrl+Alt+4), યુનિકોડ (20B9 + Alt+X) અને સિમ્બોલ મેનૂથી ભારતીય રૂપિયો (₹) ઉમેરવો."),
            LocalizedText("Apply AutoCorrect shortcuts for common typographic replacements like (c) for © and (tm) for ™.", "सामान्य प्रतीकों के लिए ऑटोकॉरेक्ट शॉर्टकट लागू करना।", "સામાન્ય પ્રતીકો માટે ઓટોકરેક્ટ શોર્ટકટ્સ વાપરવા.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word or LibreOffice Writer installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("Keyboard with standard numerical row and AltGr / Alt keys", "मानक कीबोर्ड", "કીબોર્ડ જેમાં AltGr / Alt કી હોય"),
            LocalizedText("A practice document with financial prices and repeated terms", "वित्तीय कीमतों और दोहराए गए शब्दों वाला अभ्यास दस्तावेज़", "કિંમતો અને લખાણ ધરાવતું પ્રેક્ટિસ ડોક્યુમેન્ટ")
        ),
        introduction = LocalizedText(
            "Efficient document authoring requires more than simple typing. In government offices, ITI institutions, and commercial organizations, operators frequently need to replace recurring acronyms or names across hundreds of paragraphs instantly, incorporate special legal symbols like Copyright and Registered Trademark, and format accurate financial figures with the official Indian Rupee symbol (₹). Mastering these tools ensures speed, accuracy, and professional typographic elegance.",
            "दस्तावेज़ लेखन में गति और सटीकता आवश्यक है। कार्यालयों में बार-बार आने वाले शब्दों को एक साथ बदलना, कॉपीराइट या ट्रेडमार्क जैसे कानूनी प्रतीक जोड़ना और भारतीय रुपया चिन्ह (₹) के साथ वित्तीय आंकड़े लिखना नियमित कार्य हैं। इन उपकरणों में महारत हासिल करने से समय की बचत होती है।",
            "ડોક્યુમેન્ટ બનાવતી વખતે એક કરતાં વધુ જગ્યાએ શબ્દો આપોઆપ બદલવા, કોપીરાઇટ કે ટ્રેડમાર્ક જેવા પ્રતીકો ઉમેરવા અને ભારતીય રૂપિયાના સત્તાવાર પ્રતીક (₹) સાથે નાણાકીય હિસાબ લખવો ખૂબ જ સામાન્ય જરૂરિયાત છે. આ ટૂલ્સથી કામ ઝડપી અને ચોક્કસ બને છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Find and Replace Text Automation", "1. फ़ाइंड एंड रिप्लेस टेक्स्ट ऑटोमेशन", "1. ફાઈન્ડ એન્ડ રિપ્લેસ ટેક્સ્ટ ઓટોમેશન"),
                content = LocalizedText(
                    "Pressing Ctrl + H opens the Find and Replace dialog with the Replace tab active. In 'Find what', type the search term; in 'Replace with', type the target replacement. The 'Match case' checkbox restricts search to identical uppercase/lowercase casing (e.g., finding 'COPA' while skipping 'copa'). 'Find whole words only' prevents partial substring replacement (e.g., replacing 'it' without corrupting words like 'with' or 'wait'). Clicking 'Replace All' updates all occurrences instantly.",
                    "Ctrl + H दबाने से फ़ाइंड एंड रिप्लेस संवाद बॉक्स खुलता है। 'Find what' में खोज शब्द और 'Replace with' में नया शब्द लिखें। 'Match case' बड़े-छोटे अक्षरों का सटीक मिलान करता है और 'Find whole words only' आंशिक शब्दों को बदलने से रोकता है। 'Replace All' एक साथ सभी शब्दों को बदल देता है।",
                    "Ctrl + H દબાવવાથી ફાઈન્ડ એન્ડ રિપ્લેસ ડાયલોગ ખુલે છે. Find what માં શોધવાનો શબ્દ અને Replace with માં નવો શબ્દ લખો. Match case અક્ષરોનું કેસિંગ ધ્યાને લે છે અને Find whole words only માત્ર સ્વતંત્ર શબ્દ જ બદલે છે. Replace All એકસાથે તમામ શબ્દો બદલી નાખે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Dialog reports the exact number of replacements completed.", "संवाद बॉक्स पूर्ण किए गए प्रतिस्थापनों की सटीक संख्या बताता है।", "ડાયલોગ બોક્સ કેટલા શબ્દો બદલાયા તેની ચોક્કસ સંખ્યા દર્શાવે છે."),
                    LocalizedText("The 'More >>' button exposes formatting-specific replacements (e.g., find Bold text).", "'More >>' बटन फ़ॉन्ट या रंग के आधार पर खोजने की सुविधा देता है।", "'More >>' બટનથી ફોન્ટ કે કલર આધારિત રિપ્લેસ પણ કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t1_find_replace.jpg",
                imageCaption = LocalizedText(
                    "Find and Replace dialog box (Ctrl+H) showing search terms, Match case, and Replace All controls",
                    "फ़ाइंड एंड रिप्लेस संवाद बॉक्स: खोज शब्द, मैच केस और रिप्लेस ऑल नियंत्रण",
                    "ફાઈન્ડ એન્ડ રિપ્લેસ ડાયલોગ બોક્સ જેમાં સર્ચ ટર્મ, Match case અને Replace All દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Insert Typographic Symbols and Special Characters", "2. टाइपोग्राफिक प्रतीक और विशेष वर्ण सम्मिलित करना", "2. પ્રતીકો અને વિશિષ્ટ અક્ષરો ઉમેરવા"),
                content = LocalizedText(
                    "Navigate to Insert tab > Symbol (in the Symbols group on the far right). The initial dropdown lists 20 recently used symbols including © (Copyright), ® (Registered), ™ (Trademark), ° (Degree), and ± (Plus-Minus). Clicking 'More Symbols' opens the full character grid where users can select fonts (e.g., Arial, Wingdings, Webdings) and character subsets (Mathematical Operators, Currency Symbols, Arrows).",
                    "Insert टैब > Symbol पर जाएं। ड्रॉपडाउन में हाल ही में उपयोग किए गए 20 प्रतीक मिलते हैं जैसे ©, ®, ™, °, ±। 'More Symbols' पर क्लिक करने से संपूर्ण वर्ण ग्रिड खुलता है जहाँ Wingdings या गणितीय ऑपरेटर चुने जा सकते हैं।",
                    "Insert ટેબ > Symbol માં જવાથી વારંવાર વપરાતા ૨૦ પ્રતીકો જેવા કે ©, ®, ™, °, ± મળે છે. 'More Symbols' ક્લિક કરવાથી Wingdings અને ગણિતના તમામ વિશિષ્ટ પ્રતીકોની વિશાળ ગ્રીડ ખુલે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("AutoCorrect replaces (c) with ©, (r) with ®, and (tm) with ™ automatically upon typing.", "ऑटोकॉरेक्ट (c) को ©, (r) को ® और (tm) को ™ में स्वतः बदल देता है।", "ઓટોકરેક્ટ (c) લખતાં જ ©, (r) લખતાં ® અને (tm) લખતાં ™ આપોઆપ બનાવી દે છે."),
                    LocalizedText("Special Characters tab provides direct access to Em Dash (—), En Dash (–), and Non-Breaking Spaces.", "Special Characters टैब Em Dash और અવિભાજ્ય સ્પેસ (Non-breaking space) જેવા ચિહ્નો આપે છે.", "Special Characters ટેબથી ડેશ (—) અને નોન-બ્રેકિંગ સ્પેસ સીધા ઉમેરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t1_insert_symbol.jpg",
                imageCaption = LocalizedText(
                    "Insert Symbol dropdown menu and More Symbols character dialog with character codes",
                    "इन्सर्ट सिंबल ड्रॉपडाउन मेनू और कैरेक्टर कोड के साथ मोर सिंबल्स संवाद बॉक्स",
                    "ઇન્સર્ટ સિમ્બોલ ડ્રોપડાઉન મેનૂ અને કેરેક્ટર કોડ સાથેનું મોર સિમ્બોલ્સ ડાયલોગ બોક્સ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Insert the Indian Rupee Symbol (₹)", "3. भारतीय रुपया प्रतीक (₹) डालना", "3. ભારતીય રૂપિયો પ્રતીક (₹) ઉમેરવો"),
                content = LocalizedText(
                    "The official Indian Rupee currency sign (₹) can be entered via three reliable methods: Method 1 (Direct Keyboard Shortcut): Press Ctrl + Alt + 4 or press AltGr + 4 on Indian layout keyboards; Method 2 (Unicode Hex Conversion): Type '20B9' and immediately press Alt + X; Method 3 (Insert Symbol): Insert > Symbol > More Symbols > Font: Calibri/Arial > Subset: Currency Symbols > select ₹ and click Insert.",
                    "भारतीय रुपया चिन्ह (₹) डालने के तीन प्रमुख तरीके हैं: 1. शॉर्टकट: Ctrl + Alt + 4 या AltGr + 4; 2. यूनिकोड: '20B9' टाइप करें और Alt + X दबाएं; 3. सिंबल डायलॉग: Insert > Symbol > Currency Symbols > ₹ चुनकर Insert पर क्लिक करें।",
                    "ભારતીય રૂપિયો (₹) ઉમેરવાની ત્રણ સરળ રીતો છે: ૧. શોર્ટકટ: Ctrl + Alt + 4 અથવા AltGr + 4 દબાવો; ૨. યુનિકોડ: '20B9' ટાઈપ કરી Alt + X દબાવો; ૩. મેનૂ: Insert > Symbol > Currency Symbols માંથી ₹ સિલેક્ટ કરી Insert આપો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Unicode 20B9 is the official ISO/IEC standard code point for the Indian Rupee.", "यूनिकोड 20B9 भारतीय रुपये के लिए आधिकारिक मानक कोड है।", "યુનિકોડ 20B9 ભારતીય રૂપિયા માટેનો સત્તાવાર માન્ય કોડ છે."),
                    LocalizedText("Ensure a modern font supporting the Rupee symbol (e.g., Calibri, Aptos, Arial, Nirmala UI) is selected.", "सुनिश्चित करें कि Calibri या Nirmala UI जैसा आधुनिक फ़ॉन्ट चयनित है।", "Calibri, Arial કે Nirmala UI જેવા આધુનિક ફોન્ટ્સ રૂપિયાના પ્રતીકને બરાબર સપોર્ટ કરે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t1_rupee_symbol.jpg",
                imageCaption = LocalizedText(
                    "Educational infographic demonstrating 3 methods to insert the Indian Rupee symbol (₹) in Word",
                    "वर्ड में भारतीय रुपया प्रतीक (₹) डालने के 3 तरीके प्रदर्शित करने वाला इन्फोग्राफिक",
                    "વર્ડમાં ભારતીય રૂપિયો પ્રતીક (₹) ઉમેરવાની ૩ સરળ રીતો દર્શાવતું ઇન્ફોગ્રાફિક"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Perform Find and Replace", "फ़ाइंड एंड रिप्लेस चलाएं", "ફાઈન્ડ એન્ડ રિપ્લેસ કરો"), LocalizedText("Press Ctrl + H. Type 'ITI' in Find what, and 'COPA ITI' in Replace with. Check 'Match case' and click 'Replace All'. Observe the replacement count dialog.", "Ctrl + H दबाएं। 'Find what' में 'ITI' और 'Replace with' में 'COPA ITI' लिखें। 'Replace All' पर क्लिक करें।", "Ctrl + H દબાવી Find what માં ITI અને Replace with માં COPA ITI લખી Replace All ક્લિક કરો.")),
            PracticalProcedureStep(2, LocalizedText("Insert Symbols via Dialog", "संवाद से प्रतीक डालें", "ડાયલોગથી પ્રતીકો ઉમેરો"), LocalizedText("Place cursor after a company name, go to Insert > Symbol > select Copyright (©). Verify it appears seamlessly beside the text.", "कंपनी के नाम के बाद कर्सर रखें, Insert > Symbol > Copyright (©) चुनें और देखें कि यह टेक्स्ट के पास दिखता है।", "નામ પછી કર્સર મૂકી Insert > Symbol માંથી Copyright (©) સિલેક્ટ કરી ઉમેરો.")),
            PracticalProcedureStep(3, LocalizedText("Insert Rupee via Shortcut (Ctrl+Alt+4)", "शॉर्टकट से रुपया चिन्ह डालें", "શોર્ટકટથી રૂપિયો ઉમેરો"), LocalizedText("Type 'Total Fees: ', press Ctrl + Alt + 4, and type '1,500/-'. Confirm the symbol renders as '₹ 1,500/-'.", "'Total Fees: ' टाइप करें, Ctrl + Alt + 4 दबाएं, और '1,500/-' लिखें। '₹ 1,500/-' के रूप में पुष्टि करें।", "'Total Fees: ' લખી Ctrl + Alt + 4 દબાવો અને '1,500/-' લખી '₹ 1,500/-' ચકાસો.")),
            PracticalProcedureStep(4, LocalizedText("Insert Rupee via Unicode (20B9 + Alt+X)", "यूनिकोड से रुपया चिन्ह डालें", "યુનિકોડથી રૂપિયો ઉમેરો"), LocalizedText("Type 'Price: 20B9', immediately press Alt + X. Observe '20B9' instantly convert into the Rupee symbol ₹.", "'Price: 20B9' टाइप करें और तुरंत Alt + X दबाएं। '20B9' तुरंत ₹ में बदल जाएगा।", "'Price: 20B9' લખી તરત Alt + X દબાવો; '20B9' આપોઆપ ₹ માં ફેરવાઈ જશે."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch8/ch8_t1_text_symbols_summary.jpg",
        imageCaption = LocalizedText(
            "Text Editing & Symbols Summary: Find & Replace (Ctrl+H), Special Characters, and Rupee Symbol (₹)",
            "टेक्स्ट संपादन और प्रतीक सारांश: फ़ाइंड एंड रिप्लेस (Ctrl+H), विशेष वर्ण और रुपया चिन्ह (₹)",
            "ટેક્સ્ટ એડિટિંગ અને પ્રતીકો સારાંશ: ફાઈન્ડ એન્ડ રિપ્લેસ (Ctrl+H), સ્પેશિયલ કેરેક્ટર્સ અને રૂપિયો (₹)"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Text Insertion & Typographic Symbols Observation Table", "टेक्स्ट सम्मिलन और टाइपोग्राफिक प्रतीक अवलोकन तालिका", "ટેક્સ્ટ અને પ્રતીકો ઉમેરવાનું અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("Target Symbol / Operation", "लक्षित प्रतीक / ऑपरेशन", "પ્રતીક / ઓપરેશન"),
                LocalizedText("Input Method / Shortcut", "इनपुट विधि / शॉर्टकट", "ઇનપુટ પદ્ધતિ / શોર્ટકટ"),
                LocalizedText("Character Code / Action", "कैरेक्टर कोड / कार्रवाई", "કેરેક્ટર કોડ / ક્રિયા"),
                LocalizedText("Rendered Output on Document", "दस्तावेज़ पर प्रदर्शित परिणाम", "ડોક્યુમેન્ટ પર પરિણામ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Find and Replace", "फ़ाइंड एंड रिप्लेस", "ફાઈન્ડ એન્ડ રિપ્લેસ"),
                    LocalizedText("Ctrl + H", "Ctrl + H", "Ctrl + H"),
                    LocalizedText("Replace 'ITI' with 'COPA ITI'", "'ITI' को 'COPA ITI' से बदलें", "'ITI' ને 'COPA ITI' થી બદલો"),
                    LocalizedText("All targeted words replaced throughout document", "दस्तावेज़ में सभी लक्षित शब्द बदल दिए गए", "ડોક્યુમેન્ટના બધા શબ્દો એકસાથે બદલાઈ ગયા")
                ),
                listOf(
                    LocalizedText("Indian Rupee Symbol", "भारतीय रुपया प्रतीक", "ભારતીય રૂપિયો પ્રતીક"),
                    LocalizedText("Ctrl + Alt + 4 (or AltGr + 4)", "Ctrl + Alt + 4", "Ctrl + Alt + 4"),
                    LocalizedText("Direct Indian keyboard shortcut", "सीधा कीबोर्ड शॉर्टकट", "સીધો કીબોર્ડ શોર્ટકટ"),
                    LocalizedText("Official Rupee symbol inserted: ₹", "आधिकारिक रुपया प्रतीक सम्मिलित: ₹", "સત્તાવાર રૂપિયો પ્રતીક છપાયો: ₹")
                ),
                listOf(
                    LocalizedText("Indian Rupee (Unicode)", "भारतीय रुपया (यूनिकोड)", "ભારતીય રૂપિયો (યુનિકોડ)"),
                    LocalizedText("Type '20B9' then Alt + X", "'20B9' टाइप करें फिर Alt + X", "'20B9' લખી Alt + X"),
                    LocalizedText("Hex to Unicode glyph conversion", "हेक्स से यूनिकोड रूपांतरण", "હેક્સથી યુનિકોડ રૂપાંતરણ"),
                    LocalizedText("Hex characters instantly transform into: ₹", "हेक्स कोड तुरंत इसमें बदल जाता है: ₹", "કોડ તરત જ રૂપાંતરિત થઈ બન્યો: ₹")
                ),
                listOf(
                    LocalizedText("Copyright Symbol", "कॉपीराइट प्रतीक", "કોપીરાઇટ પ્રતીક"),
                    LocalizedText("Type '(c)' via AutoCorrect", "ऑटोकॉरेक्ट से '(c)' टाइप करें", "ઓટોકરેક્ટથી '(c)' લખો"),
                    LocalizedText("AutoCorrect string substitution", "ऑटोकॉरेक्ट प्रतिस्थापन", "ઓટોકરેક્ટ રિપ્લેસમેન્ટ"),
                    LocalizedText("Automatically converts into: ©", "स्वतः इसमें परिवर्तित होता है: ©", "આપોઆપ ફેરવાઈને બન્યો: ©")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Always click 'Find Next' first before using 'Replace All' to verify that search criteria are not matching unintended substrings.", "'Replace All' का उपयोग करने से पहले हमेशा 'Find Next' से जांच लें ताकि गलत शब्द न बदल जाएं।", "Replace All કરતાં પહેલાં Find Next થી એકવાર ચકાસી લો જેથી ખોટા શબ્દો ન બદલાઈ જાય."),
            LocalizedText("When using the 20B9 + Alt+X method, ensure there is a space before 20B9 so Word does not combine preceding letters into an invalid hex sequence.", "20B9 से पहले एक स्पेस रखें ताकि वर्ड पिछले अक्षरों को हेक्स कोड का हिस्सा न मान ले।", "20B9 લખતાં પહેલાં એક સ્પેસ રાખો જેથી આગળના અક્ષરો તેની સાથે ભળી ન જાય."),
            LocalizedText("Ensure font selected supports Unicode Currency symbols; legacy fonts like Kruti Dev or Chanakya require dedicated ASCII mapping.", "सुनिश्चित करें कि चयनित फ़ॉन्ट में रुपया चिन्ह उपलब्ध हो (जैसे Calibri, Arial)।", "ખાતરી કરો કે પસંદ કરેલ ફોન્ટ યુનિકોડને સપોર્ટ કરે છે (જેમ કે Calibri કે Arial).")
        ),
        result = LocalizedText(
            "Successfully performed automated text find and replace operations, inserted typographic special characters via symbols gallery, and demonstrated multiple methods to insert the official Indian Rupee currency symbol (₹).",
            "फ़ाइंड एंड रिप्लेस का कुशलतापूर्वक उपयोग किया, सिंबल गैलरी से विशेष प्रतीक डाले और भारतीय रुपया चिन्ह (₹) डालने के विभिन्न तरीकों का सफलतापूर्वक प्रदर्शन किया।",
            "ફાઈન્ડ એન્ડ રિપ્લેસ વડે લખાણ બદલ્યું, સિમ્બોલ્સ ગેલેરીમાંથી વિશિષ્ટ પ્રતીકો ઉમેર્યા અને ભારતીય રૂપિયો (₹) ઉમેરવાની વિવિધ પદ્ધતિઓનું સફળતાપૂર્વક નિદર્શન કર્યું."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the keyboard shortcut for Find and Replace in Word?", "वर्ड में फ़ाइंड एंड रिप्लेस की शॉर्टकट कुंजी क्या है?", "ફાઈન્ડ એન્ડ રિપ્લેસ માટે શોર્ટકટ કી કઈ છે?"), LocalizedText("Ctrl + H directly opens the Replace tab of Find and Replace.", "Ctrl + H सीधे रिप्लेस टैब खोलता है।", "Ctrl + H સીધું Replace ટેબ ખોલે છે.")),
            PracticalVivaQuestion(2, LocalizedText("What is the keyboard shortcut to insert the Indian Rupee symbol (₹)?", "भारतीय रुपया प्रतीक (₹) डालने का कीबोर्ड शॉर्टकट क्या है?", "ભારતીય રૂપિયો (₹) ઉમેરવાનો શોર્ટકટ કયો છે?"), LocalizedText("Ctrl + Alt + 4 or AltGr + 4 on supported Indian keyboards.", "Ctrl + Alt + 4 या समर्थित कीबोर्ड पर AltGr + 4।", "Ctrl + Alt + 4 અથવા AltGr + 4.")),
            PracticalVivaQuestion(3, LocalizedText("What is the Unicode hex value for the Indian Rupee symbol?", "भारतीय रुपया प्रतीक के लिए यूनिकोड हेक्स मान क्या है?", "ભારતીય રૂપિયા પ્રતીક માટે યુનિકોડ હેક્સ કોડ કયો છે?"), LocalizedText("20B9, which converts to ₹ upon pressing Alt + X in Word.", "20B9, जिसे वर्ड में Alt + X दबाकर ₹ में बदला जाता है।", "20B9, જેને લખીને Alt + X દબાવવાથી ₹ બને છે.")),
            PracticalVivaQuestion(4, LocalizedText("What does 'Match case' mean in Find and Replace?", "फ़ाइंड एंड रिप्लेस में 'Match case' का क्या अर्थ है?", "ફાઈન્ડ એન્ડ રિપ્લેસમાં 'Match case' નો અર્થ શો છે?"), LocalizedText("It searches strictly for words matching the exact uppercase or lowercase capitalization typed.", "यह केवल टाइप किए गए बड़े या छोटे अक्षरों के सटीक मिलान को खोजता है।", "તે કેપિટલ કે સ્મોલ અક્ષરોની ચોક્કસ સરખામણી કરીને જ શબ્દ શોધે છે.")),
            PracticalVivaQuestion(5, LocalizedText("How does AutoCorrect insert the Copyright symbol (©)?", "ऑटोकॉरेक्ट कॉपीराइट प्रतीक (©) कैसे सम्मिलित करता है?", "ઓટોકરેક્ટ કોપીરાઇટ પ્રતીક (©) કેવી રીતે ઉમેરે છે?"), LocalizedText("By typing (c) in parentheses, which Word automatically transforms into ©.", "कोष्ठक में (c) टाइप करने पर, जिसे वर्ड स्वतः © में बदल देता है।", "કૌંસમાં (c) ટાઇપ કરવાથી તે આપોઆપ © બની જાય છે.")),
            PracticalVivaQuestion(6, LocalizedText("Where is the Symbol button located on the Word Ribbon?", "वर्ड रिबन पर सिंबल (Symbol) बटन कहाँ स्थित है?", "વર્ડ રિબન પર Symbol બટન ક્યાં આવેલું છે?"), LocalizedText("Under the Insert tab in the Symbols group on the far right.", "Insert टैब के अंतर्गत सबसे दाहिने छोर पर Symbols समूह में।", "Insert ટેબમાં સૌથી જમણી બાજુ Symbols ગ્રુપમાં.")),
            PracticalVivaQuestion(7, LocalizedText("What is the purpose of 'Find whole words only'?", "'Find whole words only' का क्या उद्देश्य है?", "'Find whole words only' નો હેતુ શું છે?"), LocalizedText("To prevent matching partial letters inside longer words (e.g., finding 'in' without matching 'winter').", "बड़े शब्दों के भीतर आंशिक अक्षरों को बदलने से रोकना (जैसे 'winter' में 'in' न बदलना)।", "મોટા શબ્દોની અંદર રહેલા અક્ષરો ખોટી રીતે બદલાઈ ન જાય તે રોકવા.")),
            PracticalVivaQuestion(8, LocalizedText("What happens when you type 00A9 and press Alt + X?", "00A9 टाइप करके Alt + X दबाने पर क्या होता है?", "00A9 લખીને Alt + X દબાવતાં શું થાય છે?"), LocalizedText("It converts the hex code into the Copyright symbol (©).", "यह हेक्स कोड को कॉपीराइट चिन्ह (©) में बदल देता है।", "તે કોડ કોપીરાઇટ પ્રતીક (©) માં રૂપાંતરિત થાય છે.")),
            PracticalVivaQuestion(9, LocalizedText("What font subset contains currency symbols in More Symbols?", "More Symbols में मुद्रा प्रतीक किस फ़ॉन्ट सबसेट में होते हैं?", "More Symbols માં કરન્સી પ્રતીકો કયા સૌથી મોટા સૌથી ઉપસેટમાં હોય છે?"), LocalizedText("'Currency Symbols' subset contains symbols like ₹, $, €, £, and ¥.", "'Currency Symbols' सबसेट में ₹, $, €, £ और ¥ जैसे प्रतीक होते हैं।", "'Currency Symbols' સબસેટમાં ₹, $, €, £ અને ¥ જેવા ચિહ્નો હોય છે.")),
            PracticalVivaQuestion(10, LocalizedText("How do you cancel a Find and Replace operation in progress?", "प्रगति पर चल रहे फ़ाइंड एंड रिप्लेस ऑपरेशन को कैसे रद्द करें?", "ચાલુ ફાઈન્ડ એન્ડ રિપ્લેસને કેવી રીતે રદ કરશો?"), LocalizedText("Press the Esc key on the keyboard to dismiss the dialog.", "संवाद बॉक्स को बंद करने के लिए कीबोर्ड पर Esc कुंजी दबाएं।", "ડાયલોગ બોક્સ બંધ કરવા કીબોર્ડ પરથી Esc કી દબાવો."))
        ),
        importantPoints = listOf(
            LocalizedText("Ctrl + Alt + 4 is the fastest shortcut to insert the Indian Rupee symbol (₹) on Indian keyboard systems.", "भारतीय कीबोर्ड पर रुपया चिन्ह (₹) डालने के लिए Ctrl + Alt + 4 सबसे तेज़ शॉर्टकट है।", "ભારતીય કીબોર્ડ પર રૂપિયો (₹) ઉમેરવા માટે Ctrl + Alt + 4 સૌથી ઝડપી રસ્તો છે."),
            LocalizedText("Always preview Find and Replace results using Find Next before executing global Replace All.", "हमेशा 'Replace All' करने से पहले 'Find Next' से जांच लें ताकि अनचाहे बदलाव न हों।", "આખો દસ્તાવેજ એકસાથે બદલતાં પહેલાં Find Next થી એકવાર ચકાસી લેવું હિતાવહ છે."),
            LocalizedText("Unicode shortcuts (like 20B9 + Alt+X) work seamlessly across all modern versions of Microsoft Word.", "20B9 + Alt+X जैसी यूनिकोડ विधियाँ वर्ड के सभी आधुनिक संस्करणों में काम करती हैं।", "20B9 + Alt+X જેવી યુનિકોડ પદ્ધતિ વર્ડના તમામ આધુનિક વર્ઝનમાં સરળતાથી ચાલે છે.")
        )
    )

    // =========================================================================
    // TOPIC 2: Format Text and Paragraphs
    // =========================================================================
    private val topic2 = PracticalTopic(
        id = 2,
        topicNumber = "8.2",
        title = LocalizedText(
            "Format text and paragraphs",
            "टेक्स्ट और पैराग्राफ को प्रारूपित करना",
            "ટેક્સ્ટ અને પેરેગ્રાફને ફોર્મેટ કરવા"
        ),
        shortDescription = LocalizedText(
            "Apply visual Text Effects (outline, shadow, glow); duplicate styling with Format Painter; configure line/paragraph spacing and indents; apply built-in Styles; clear manual formatting.",
            "टेक्स्ट इफेक्ट्स (आउटलाइन, शैडो, ग्लो) लागू करें; फ़ॉर्मेट पेंटर से स्टाइल कॉपी करें; स्पेसिंग और इंडेंट सेट करें; इन-बिल्ट शैलियाँ लागू करें; फ़ॉर्मेटिंग साफ़ करें।",
            "ટેક્સ્ટ ઇફેક્ટ્સ (શેડો, ગ્લો) લગાવો; Format Painter વડે સ્ટાઇલ કોપી કરો; સ્પેસિંગ અને ઇન્ડેન્ટ્સ સેટ કરો; બિલ્ટ-ઇન સ્ટાઇલ લગાવો; ફોર્મેટિંગ ક્લિયર કરો."
        ),
        aim = LocalizedText(
            "To master paragraph and typographic formatting techniques in word processing including text effects, Format Painter cloning, line/paragraph spacing, indents, built-in styles, and formatting removal.",
            "वर्ड प्रोसेसिंग में टेक्स्ट इफेक्ट्स, फ़ॉर्मेट पेंटर, लाइन/पैराग्राफ स्पेसिंग, इंडेंट, इन-बिल्ट स्टाइल और फ़ॉर्मेटिंग हटाने सहित पैराग्राफ स्वरूपण तकनीकों में महारत हासिल करना।",
            "વર્ડ પ્રોસેસિંગમાં ટેક્સ્ટ ઇફેક્ટ્સ, Format Painter, લાઇન/પેરેગ્રાફ સ્પેસિંગ, ઇન્ડેન્ટ્સ, બિલ્ટ-ઇન સ્ટાઇલ્સ અને ફોર્મેટિંગ ક્લિયર કરવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Apply typography Text Effects including Outline, Shadow, Reflection, and outer Glow to titles.", "शीर्षकों पर आउटलाइन, शैडो, रिफ्लेक्शन और ग्लो जैसे टेक्स्ट इफेक्ट्स लागू करना।", "ટાઇટલ પર આઉટલાઇન, શેડો, રિફ્લેક્શન અને ગ્લો જેવી ટેક્સ્ટ ઇફેક્ટ્સ લગાવવી."),
            LocalizedText("Use Format Painter (single-click and double-click locking) to replicate character and paragraph styling.", "फ़ॉर्मेट पेंटर से एक या एकाधिक स्थानों पर समान स्वरूपण लागू करना।", "Format Painter વડે એક કે વધુ જગ્યાએ એકસરખું ફોર્મેટિંગ લાગુ કરવું."),
            LocalizedText("Configure paragraph line spacing (1.15, 1.5, Double), Spacing Before/After in points, and Indentation (First line, Hanging).", "लाइन स्पेसिंग, पैराग्राफ स्पेसिंग और इंडेंटेशन (फ़र्स्ट लाइन, हैंगिंग) कॉन्फ़िगर करना।", "લાઇન સ્પેસિંગ, પેરેગ્રાફ સ્પેસિંગ (pt) અને ઇન્ડેન્ટેશન (First line, Hanging) ગોઠવવું."),
            LocalizedText("Apply built-in Styles (Heading 1, Heading 2, Normal) and use Clear Formatting (Ctrl+Spacebar / Ctrl+Q) to reset overrides.", "इन-बिल्ट शैलियाँ लागू करना और Ctrl+Spacebar से मैन्युअल स्वरूपण साफ़ करना।", "બિલ્ટ-ઇન સ્ટાઇલ્સ લાગુ કરવી અને Ctrl+Spacebar વડે ફોર્મેટિંગ સાફ કરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word or LibreOffice Writer installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("Sample multi-paragraph document with unformatted raw text", "कच्चे टेक्स्ट वाला बहु-पैराग्राफ अभ्यास दस्तावेज़", "અનફોર્મેટેડ લખાણ ધરાવતું પ્રેક્ટિસ ડોક્યુમેન્ટ"),
            LocalizedText("Mouse and keyboard", "माउस और कीबोर्ड", "માઉસ અને કીબોર્ડ")
        ),
        introduction = LocalizedText(
            "Visual hierarchy and typographic clarity distinguish high-grade professional publications from amateur drafts. Paragraph formatting governs how blocks of text breathe on the page: line spacing and paragraph margins prevent cramped reading; first-line and hanging indents guide eyes through lists and references; built-in styles establish structural consistency; and Format Painter replicates complex styles instantly without repetitive manual configuration.",
            "दृश्य पदानुक्रम और स्पष्टता उच्च-स्तरीय पेशेवर प्रकाशनों की पहचान है। पैराग्राफ स्वरूपण यह तय करता है कि टेक्स्ट पृष्ठ पर कैसा दिखेगा: लाइन स्पेसिंग पठनीयता बढ़ाती है; इंडेंट संदर्भों को स्पष्ट करते हैं; इन-बिल्ट शैलियाँ एकरूपता लाती हैं; और फ़ॉर्मेट पेंटर शैलियों को तुरंत दोहराता है।",
            "દ્રશ્ય સુંદરતા અને લખાણની સ્પષ્ટતા વ્યાવસાયિક દસ્તાવેજની મુખ્ય ઓળખ છે. પેરેગ્રાફ ફોર્મેટિંગથી વાંચવામાં સરળતા રહે છે: લાઇન સ્પેસિંગથી લખાણ ગીચ લાગતું નથી, હેંગિંગ ઇન્ડેન્ટથી સંદર્ભો સ્પષ્ટ થાય છે, સ્ટાઇલ્સથી એકરૂપતા જળવાય છે અને Format Painter થી સમય બચે છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Apply Text Effects and Typography", "1. टेक्स्ट इफेक्ट्स और टाइपोग्राफी लागू करना", "1. ટેક્સ્ટ ઇફેક્ટ્સ અને ટાઇપોગ્રાફી"),
                content = LocalizedText(
                    "Located in the Home ribbon Font group, the Text Effects & Typography button applies decorative graphic stylings to font outlines without turning text into raster images. Flyout submenus include: Outline (custom border color and line weight around letter shapes), Shadow (Drop Shadow, Inner Shadow, Perspective), Reflection (mirror reflection fading beneath the baseline), and Glow (diffused radiant color halo).",
                    "Home टैब पर Font समूह में 'Text Effects & Typography' बटन टेक्स्ट में सजावटी प्रभाव जोड़ता है: Outline (अक्षरों की बाहरी सीमा), Shadow (छाया प्रभाव), Reflection (दर्पण प्रतिबिंब) और Glow (बाहरी चमक)। यह टेक्स्ट को छवि में बदले बिना आकर्षक बनाता है।",
                    "Home ટેબમાં Font ગ્રુપમાં આવેલું 'Text Effects & Typography' બટન લખાણ પર આકર્ષક ઇફેક્ટ્સ લગાવે છે: Outline (બહારની બોર્ડર), Shadow (પડછાયો), Reflection (મિરર પ્રતિબિંબ) અને Glow (ચમકતી આભા)."
                ),
                bulletPoints = listOf(
                    LocalizedText("Text remains fully searchable, editable, and spell-checked despite graphical effects.", "ग्राफिक प्रभावों के बावजूद टेक्स्ट संपादन योग्य और सर्च करने योग्य रहता है।", "ગ્રાફિક ઇફેક્ટ્સ છતાં લખાણ એડિટ અને સર્ચ થઈ શકે છે."),
                    LocalizedText("Use sparingly on major titles and headings; avoid applying to long body paragraphs.", "इसका उपयोग केवल मुख्य शीर्षकों पर करें, लंबे पैराग्राफ पर नहीं।", "માત્ર મુખ્ય હેડિંગ્સ પર વાપરો, આખા પેરેગ્રાફ પર ન વાપરવું.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t2_text_effects.jpg",
                imageCaption = LocalizedText(
                    "Text Effects dropdown options and visual samples: Glowing Neon, Reflected text, 3D Shadow, and Colored Outline",
                    "टेक्स्ट इफेक्ट्स ड्रॉपडाउन विकल्प और दृश्य नमूने: ग्लोइंग नियॉन, रिफ्लेक्टेड टेक्स्ट, 3D शैडो और आउटलाइन",
                    "ટેક્સ્ટ ઇફેક્ટ્સ મેનૂ અને તેના પરિણામો: ગ્લોઇંગ નિયોન, રિફ્લેક્ટેડ ટેક્સ્ટ, 3D શેડો અને આઉટલાઇન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Apply Formatting by Using Format Painter", "2. फ़ॉर्मेट पेंटर का उपयोग करके स्वरूपण लागू करना", "2. Format Painter વડે ફોર્મેટિંગ લાગુ કરવું"),
                content = LocalizedText(
                    "Format Painter (the paintbrush icon in Home > Clipboard) copies all font attributes (family, size, color, bold, shadow) and paragraph attributes (alignment, line spacing) from source text to destination text. A single-click applies the format to one target selection and then disarms. Double-clicking locks the brush active, allowing the user to click or drag over multiple non-contiguous paragraphs until pressing Esc.",
                    "फ़ॉर्मेट पेंटर (होम > क्लिपबोर्ड में पेंटब्रश आइकन) सभी फ़ॉन्ट और पैराग्राफ स्वरूपण को कॉपी करता है। सिंगल-क्लिक एक बार स्वरूपण लागू करता है; डबल-क्लिक ब्रश को लॉक कर देता है जिससे कई जगहों पर लगातार फ़ॉर्मेटिंग लगाई जा सकती है जब तक कि Esc न दबाया जाए।",
                    "Format Painter (બ્રશ આઇકોન) ફોન્ટ અને પેરેગ્રાફના તમામ ફોર્મેટિંગ કોપી કરે છે. સિંગલ ક્લિકથી એક જ વાર લાગુ થાય છે જ્યારે ડબલ ક્લિક કરવાથી બ્રશ લોક થઈ જાય છે અને જ્યાં સુધી Esc ન દબાવો ત્યાં સુધી ગમે તેટલી જગ્યાએ ફોર્મેટ લગાવી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Keyboard shortcut: Ctrl + Shift + C copies format; Ctrl + Shift + V pastes format.", "शॉर्टकट: Ctrl+Shift+C फ़ॉर्मेट कॉपी करता है; Ctrl+Shift+V फ़ॉर्मेट पेस्ट करता है।", "શોર્ટકટ: Ctrl+Shift+C ફોર્મેટ કોપી કરે છે; Ctrl+Shift+V ફોર્મેટ પેસ્ટ કરે છે."),
                    LocalizedText("Copies both character styles and paragraph indents when whole paragraph is selected.", "पूरा पैराग्राफ चुनने पर वर्ण और पैराग्राफ दोनों शैलियाँ कॉपी होती हैं।", "આખો પેરેગ્રાફ પસંદ કરતાં ફોન્ટ અને ઇન્ડેન્ટ બંને કોપી થાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t2_format_painter.jpg",
                imageCaption = LocalizedText(
                    "Format Painter workflow diagram showing source text selection, paintbrush tool locking, and target transformation",
                    "फ़ॉर्मेट पेंटर वर्कफ़्लो आरेख: स्रोत टेक्स्ट चयन, टूल लॉकिंग और लक्ष्य टेक्स्ट का रूपांतरण",
                    "Format Painter વર્કફ્લો આકૃતિ: સોર્સ લખાણ પસંદગી, બ્રશ ટૂલ અને ટાર્ગેટ લખાણ પર થતી અસર"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Line Spacing, Paragraph Spacing, and Indentation", "3. लाइन स्पेसिंग, पैराग्राफ स्पेसिंग और इंडेंटेशन", "3. લાઇન સ્પેસિંગ, પેરેગ્રાફ સ્પેસિંગ અને ઇન્ડેન્ટેશન"),
                content = LocalizedText(
                    "The Paragraph Dialog box (Home ribbon Paragraph dialog launcher or right-click > Paragraph) controls spacing and alignment. Line Spacing sets vertical distance between lines within a paragraph (Single 1.0, 1.15 lines, 1.5 lines, Double 2.0). Paragraph Spacing Before and After defines vertical margins between paragraphs in points (e.g., 6pt Before, 12pt After), eliminating the amateur habit of pressing Enter twice. Indentation sets Left, Right, First line indent, or Hanging indent.",
                    "पैराग्राफ संवाद बॉक्स स्पेसिंग और संरेखण को नियंत्रित करता है। Line Spacing पंक्तियों के बीच की दूरी तय करती है (1.15 या 1.5 लाइन)। Spacing Before और After पैराग्राफ के ऊपर और नीचे पॉइंट्स (pt) में जगह जोड़ती है, जिससे दो बार Enter दबाने की जरूरत नहीं होती। Indentation में Left, Right, First line और Hanging इंडेंट शामिल हैं।",
                    "Paragraph ડાયલોગ બોક્સ સ્પેસિંગ નક્કી કરે છે. Line Spacing પંક્તિઓ વચ્ચેનું અંતર ગોઠવે છે (1.15 કે 1.5). Spacing Before અને After પેરેગ્રાફ વચ્ચે પોઇન્ટ્સ (pt) માં જગ્યા રાખે છે જેથી બે વાર Enter ન દબાવવું પડે. Indentation માં First line અને Hanging ઇન્ડેન્ટ આવે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("First Line indent automatically indents the beginning of each paragraph by 0.5 inches.", "फ़र्स्ट लाइन इंडेंट प्रत्येक पैराग्राफ की शुरुआत को स्वतः 0.5 इंच अंदर खिसकाता है।", "First Line ઇન્ડેન્ટ દરેક પેરેગ્રાફની પ્રથમ લાઇનને આપોઆપ 0.5 ઇંચ અંદર ખસેડે છે."),
                    LocalizedText("Hanging indent keeps line 1 flush while indenting subsequent lines (used for references).", "हैंगिंग इंडेंट संदर्भों और ग्रंथसूची के लिए उपयोग किया जाता है।", "Hanging ઇન્ડેન્ટ સંદર્ભ સૂચિ માટે વપરાય છે જેમાં નીચેની લાઇનો અંદર ખસેલી રહે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t2_paragraph_spacing.jpg",
                imageCaption = LocalizedText(
                    "Paragraph settings dialog box detailing Indentation, Spacing Before/After in points, and Line Spacing dropdown",
                    "पैराग्राफ सेटिंग्स संवाद बॉक्स: इंडेंटेशन, पॉइंट्स में स्पेसिंग और लाइन स्पेसिंग ड्रॉपडाउन",
                    "પેરેગ્રાફ સેટિંગ્સ ડાયલોગ બોક્સ: ઇન્ડેન્ટેશન, પોઇન્ટ્સમાં સ્પેસિંગ અને લાઇન સ્પેસિંગ વિકલ્પો"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Apply Built-in Styles and Clear Formatting", "4. इन-बिल्ट शैलियाँ लागू करना और फ़ॉर्मेटिंग साफ़ करना", "4. બિલ્ટ-ઇન સ્ટાઇલ્સ અને ફોર્મેટિંગ ક્લિયર કરવું"),
                content = LocalizedText(
                    "The Home tab Styles gallery provides structural tags: Normal (body text), Heading 1 (major sections), Heading 2 (subsections), Title, and Subtitle. Applying styles ensures document accessibility and builds automated Tables of Contents. When text becomes messy with mixed fonts, Clear Formatting (the 'A' with pink eraser icon on Home tab, or Ctrl + Spacebar) strips all character overrides back to base Normal style. Ctrl + Q strips paragraph spacing overrides.",
                    "होम टैब पर Styles गैलरी संरचनात्मक शैलियाँ प्रदान करती है: Normal, Heading 1, Heading 2, Title आदि। जब टेक्स्ट में बहुत सारे फोंट और रंग मिल जाएं, तो Clear Formatting बटन (Ctrl + Spacebar) सभी मैन्युअल बदलावों को हटाकर टेक्स्ट को डिफ़ॉल्ट नॉर्मल स्टाइल में रीसेट कर देता है। Ctrl + Q पैराग्राफ स्पेसिंग रीसेट करता है।",
                    "Home ટેબમાં Styles ગેલેરીથી Heading 1, Heading 2 અને Normal સ્ટાઇલ લગાવી શકાય છે જેથી આપોઆપ અનુક્રમણિકા બને. વધારાના ફોર્મેટિંગ સાફ કરવા Clear All Formatting બટન (Ctrl + Spacebar) લખાણને મૂળ નોર્મલ સ્ટાઇલમાં લાવી દે છે. Ctrl + Q પેરેગ્રાફ સ્પેસિંગ સાફ કરે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Ctrl + Spacebar clears character formatting (font, size, color, bold, italics).", "Ctrl + Spacebar फ़ॉन्ट, रंग, आकार और बोल्ड जैसे वर्ण स्वरूपण को साफ़ करता है।", "Ctrl + Spacebar ફોન્ટ સાઇઝ, કલર, બોલ્ડ જેવા ફોર્મેટિંગ સાફ કરે છે."),
                    LocalizedText("Ctrl + Q clears paragraph formatting overrides (indents, line spacing).", "Ctrl + Q पैराग्राफ स्तर के सभी अतिरिक्त स्वरूपण को साफ़ करता है।", "Ctrl + Q પેરેગ્રાફ સ્પેસિંગ અને ઇન્ડેન્ટ્સ સાફ કરે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t2_styles_gallery.jpg",
                imageCaption = LocalizedText(
                    "Built-in Styles gallery on Home tab and before-and-after document demonstration of Heading styles",
                    "होम टैब पर इन-बिल्ट शैलियाँ गैलरी और हेडिंग शैलियों का दस्तावेज़ पूर्वावलोकन",
                    "Home ટેબ પર બિલ્ટ-ઇન સ્ટાઇલ્સ ગેલેરી અને હેડિંગ સ્ટાઇલ્સનું પરિણામ દર્શાવતો પ્રીવ્યૂ"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Apply Text Effects to Heading", "शीर्षक पर टेक्स्ट इफेक्ट्स लागू करें", "હેડિંગ પર ટેક્સ્ટ ઇફેક્ટ્સ લગાવો"), LocalizedText("Select the document title, click Home > Text Effects & Typography > Shadow > select 'Offset: Bottom Right'. Observe subtle dimensional shadow added.", "शीर्षक चुनें, Home > Text Effects > Shadow > 'Offset: Bottom Right' चुनें और शैडो प्रभाव देखें।", "ટાઇટલ પસંદ કરી Home > Text Effects > Shadow માંથી 'Offset: Bottom Right' પસંદ કરી શેડો આપો.")),
            PracticalProcedureStep(2, LocalizedText("Duplicate Formatting with Format Painter", "फ़ॉर्मेट पेंटर से स्वरूपण कॉपी करें", "Format Painter થી ફોર્મેટિંગ કોપી કરો"), LocalizedText("Format a subtitle with 14pt Arial, Bold, Dark Blue. Select it, double-click Format Painter. Click three other subtitles throughout the document. Press Esc to release the brush.", "एक सब-हेडिंग को प्रारूपित करें, फ़ॉर्मेट पेंटर पर डबल-क्लिक करें, तीन अन्य सब-हेडिंग पर क्लिक करें और Esc दबाएं।", "સબ-હેડિંગ ફોર્મેટ કરી Format Painter પર ડબલ ક્લિક કરો, અન્ય ૩ હેડિંગ્સ પર ક્લિક કરી Esc દબાવો.")),
            PracticalProcedureStep(3, LocalizedText("Configure Line & Paragraph Spacing", "लाइन और पैराग्राफ स्पेसिंग सेट करें", "લાઇન અને પેરેગ્રાફ સ્પેસિંગ સેટ કરો"), LocalizedText("Select body paragraphs, click Paragraph dialog launcher. Set Line Spacing to '1.15 lines', Spacing Before to '0 pt', and Spacing After to '8 pt'. Click OK.", "पैराग्राफ चुनें, लाइन स्पेसिंग '1.15', Before '0 pt' और After '8 pt' सेट करके OK करें।", "પેરેગ્રાફ પસંદ કરી લાઇન સ્પેસિંગ '1.15', Before '0 pt' અને After '8 pt' સેટ કરી OK આપો.")),
            PracticalProcedureStep(4, LocalizedText("Configure Hanging Indent for References", "संदर्भों के लिए हैंगिंग इंडेंट सेट करें", "સંદર્ભો માટે હેંગિંગ ઇન્ડેન્ટ સેટ કરો"), LocalizedText("Select a references list, open Paragraph settings, set Special to 'Hanging' By '0.5 inch'. Observe first line stay at margin while subsequent lines indent.", "संदर्भ सूची चुनें, Special में 'Hanging' 0.5 इंच सेट करें और प्रभाव देखें।", "સંદર્ભ યાદી પસંદ કરી Special માં 'Hanging' 0.5 ઇંચ પસંદ કરો અને પરિણામ જુઓ.")),
            PracticalProcedureStep(5, LocalizedText("Test Clear Formatting (Ctrl+Spacebar)", "क्लियर फ़ॉर्मेटिंग का परीक्षण करें", "Clear Formatting ચકાસો"), LocalizedText("Select a messy paragraph with mixed colors and fonts. Click 'Clear All Formatting' button (or press Ctrl + Spacebar). Observe text instantly return to clean Normal 11pt style.", "अव्यवस्थित टेक्स्ट चुनें और Clear All Formatting (Ctrl+Spacebar) दबाकर डिफ़ॉल्ट में रीसेट करें।", "અસ્તવ્યસ્ત લખાણ પસંદ કરી Clear All Formatting (Ctrl+Spacebar) દબાવી નોર્મલ સ્ટાઇલમાં લાવો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch8/ch8_t2_clear_formatting.jpg",
        imageCaption = LocalizedText(
            "Before-and-after demonstration of Clear All Formatting (Ctrl+Spacebar) restoring text to clean Normal style",
            "क्लियर ऑल फ़ॉर्मेटिंग (Ctrl+Spacebar) का पहले और बाद का प्रदर्शन जो टेक्स्ट को नॉर्मल शैली में पुनर्स्थापित करता है",
            "Clear All Formatting (Ctrl+Spacebar) નું પહેલાં અને પછીનું નિદર્શન જે લખાણને ચોખ્ખી નોર્મલ સ્ટાઇલમાં લાવે છે"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Text & Paragraph Formatting Observation Table", "टेक्स्ट और पैराग्राફ स्वरूपण अवलोकन तालिका", "ટેક્સ્ટ અને પેરેગ્રાફ ફોર્મેટિંગ અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("Formatting Feature", "स्वरूपण सुविधा", "ફોર્મેટિંગ ફીચર"),
                LocalizedText("Command / Shortcut", "कमांड / शॉर्टकट", "કમાન્ડ / શોર્ટકટ"),
                LocalizedText("Configuration Values", "कॉन्फ़िगरेशन मान", "સેટ કરેલ વેલ્યુ"),
                LocalizedText("Observed Visual Result", "अवलोकित दृश्य परिणाम", "જોવા મળેલ પરિણામ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Text Effects (Shadow)", "टेक्स्ट इफेक्ट्स (शैडो)", "ટેક્સ્ટ ઇફેક્ટ્સ (શેડો)"),
                    LocalizedText("Home > Font > Text Effects", "Home > Font > Text Effects", "Home > Font > Text Effects"),
                    LocalizedText("Outer Shadow: Offset Bottom Right", "आउटर शैडो: बॉटम राइट", "આઉટર શેડો: બોટમ રાઇટ"),
                    LocalizedText("Adds realistic depth and contrast to document headline", "दस्तावेज़ शीर्षक को गहराई और आकर्षक कंट्रास्ट देता है", "હેડિંગને ઊંડાણ અને આકર્ષક લુક આપે છે")
                ),
                listOf(
                    LocalizedText("Format Painter Cloning", "फ़ॉर्मेट पेंटर क्लोनिंग", "Format Painter ક્લોનિંગ"),
                    LocalizedText("Double-Click Brush / Ctrl+Shift+C", "डबल-क्लिक ब्रश / Ctrl+Shift+C", "ડબલ-ક્લિક બ્રશ / Ctrl+Shift+C"),
                    LocalizedText("Paintbrush tool locked active", "पेंटब्रश टूल सक्रिय लॉक हुआ", "બ્રશ ટૂલ એક્ટિવ લોક થયું"),
                    LocalizedText("Instant replication of font and spacing across multiple lines", "कई पंक्तियों पर फ़ॉन्ट और स्पेसिंग की त्वरित प्रतिकृति", "એક કરતાં વધુ જગ્યાએ તાત્કાલિક એકસરખું ફોર્મેટિંગ લાગુ થયું")
                ),
                listOf(
                    LocalizedText("Paragraph Spacing", "पैराग्राफ स्पेसिंग", "પેરેગ્રાફ સ્પેસિંગ"),
                    LocalizedText("Home > Paragraph Dialog", "Home > पैराग्राफ संवाद", "Home > Paragraph ડાયલોગ"),
                    LocalizedText("Line: 1.15, Before: 0pt, After: 8pt", "लाइन: 1.15, Before: 0pt, After: 8pt", "લાઇન: 1.15, Before: 0pt, After: 8pt"),
                    LocalizedText("Clean separation between paragraphs without pressing Enter twice", "बिना दो बार Enter दबाए पैराग्राफ के बीच साफ दूरी", "બે વાર Enter દબાવ્યા વિના પેરેગ્રાફ વચ્ચે યોગ્ય જગ્યા બની")
                ),
                listOf(
                    LocalizedText("Clear All Formatting", "क्लियर ऑल फ़ॉर्मेटिंग", "Clear All Formatting"),
                    LocalizedText("Ctrl + Spacebar (or eraser icon)", "Ctrl + Spacebar (या इरेज़र आइकन)", "Ctrl + Spacebar (અથવા રબર આઇકોન)"),
                    LocalizedText("Reset to base style parameters", "मूल शैली मापदंडों पर रीसेट", "મૂળ સ્ટાઇલ પેરામીટર્સ પર રીસેટ"),
                    LocalizedText("All manual highlight colors, large fonts, and bolding stripped instantly", "सभी मैन्युअल रंग, बड़े फ़ॉन्ट और बोल्ड तुरंत हट गए", "બધા વધારાના રંગો અને મોટી સાઇઝ દૂર થઈ લખાણ નોર્મલ બન્યું")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Do not press the Enter key multiple times to create paragraph gaps; always configure Paragraph Spacing After (e.g. 6pt or 8pt) to maintain proper document structure.", "पैराग्राफ के बीच दूरी बनाने के लिए बार-बार Enter न दबाएं; हमेशा पैराग्राफ स्पेसिंग After का उपयोग करें।", "પેરેગ્રાફ વચ્ચે જગ્યા રાખવા વારંવાર Enter ન દબાવો; હંમેશા Spacing After વિકલ્પ જ વાપરો."),
            LocalizedText("When double-clicking Format Painter, remember to press the Esc key when finished so you don't accidentally reformat other text with a stray click.", "फ़ॉर्मेट पेंटर का काम पूरा होने पर Esc दबाना न भूलें ताकि गलती से अन्य टेक्स्ट न बदल जाए।", "Format Painter નું કામ પતે એટલે તરત Esc દબાવો જેથી ભૂલથી બીજું લખાણ ફોર્મેટ ન થઈ જાય."),
            LocalizedText("Use heading styles (Heading 1, Heading 2) rather than manual bolding so the document outline is preserved for screen readers and automatic TOC.", "मैन्युअल बोल्ड करने के बजाय हेडिंग शैलियों का उपयोग करें ताकि विषय-सूची स्वचालित रूप से बन सके।", "હાથેથી બોલ્ડ કરવાને બદલે Heading સ્ટાઇલ્સ જ વાપરો જેથી ઓટોમેટિક અનુક્રમણિકા બની શકે.")
        ),
        result = LocalizedText(
            "Successfully applied typography text effects, copied complex formatting using Format Painter, established optimal line and paragraph spacing with indents, applied built-in styles, and utilized Clear Formatting to reset overrides.",
            "टेक्स्ट इफेक्ट्स लागू किए, फ़ॉर्मेट पेंटर से स्टाइल कॉपी किया, हैंगिंग इंडेंट के साथ लाइन स्पेसिंग सेट की और क्लियर फ़ॉर्मेटिंग का सफलतापूर्वक उपयोग किया।",
            "ટેક્સ્ટ ઇફેક્ટ્સ લગાવી, Format Painter થી ફોર્મેટિંગ કોપી કર્યું, લાઇન સ્પેસિંગ અને હેંગિંગ ઇન્ડેન્ટ સેટ કર્યા અને Clear Formatting નો સફળતાપૂર્વક ઉપયોગ કર્યો."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("How do you lock Format Painter to paint formatting to multiple selections?", "कई चयनों पर फ़ॉर्मेटिंग लागू करने के लिए फ़ॉर्मेट पेंटर को कैसे लॉक किया जाता है?", "વધુ જગ્યાએ ફોર્મેટિંગ લગાવવા Format Painter ને કેવી રીતે લોક કરશો?"), LocalizedText("Double-click the Format Painter icon on the Home tab.", "होम टैब पर फ़ॉर्मेट पेंटर आइकन पर डबल-ક્લિક करके।", "Home ટેબ પર Format Painter આઇકોન પર ડબલ ક્લિક કરીને.")),
            PracticalVivaQuestion(2, LocalizedText("What keyboard shortcut clears character formatting in Word?", "वर्ड में वर्ण स्वरूपण (Character Formatting) साफ़ करने का शॉर्टकट क्या है?", "ફોન્ટ ફોર્મેટિંગ ક્લિયર કરવા કયો શોર્ટકટ છે?"), LocalizedText("Ctrl + Spacebar resets character formatting back to the default font.", "Ctrl + Spacebar टेक्स्ट को डिफ़ॉल्ट फ़ॉन्ट में रीसेट करता है।", "Ctrl + Spacebar દબાવવાથી ફોન્ટ ફોર્મેટિંગ ડિફોલ્ટમાં રીસેટ થાય છે.")),
            PracticalVivaQuestion(3, LocalizedText("What keyboard shortcut clears paragraph formatting overrides?", "पैराग्राफ स्वरूपण साफ़ करने के लिए कौन सा शॉर्टकट है?", "પેરેગ્રાફ ફોર્મેટિંગ ક્લિયર કરવા કયો શોર્ટકટ છે?"), LocalizedText("Ctrl + Q removes manual paragraph-level indents and line spacing.", "Ctrl + Q पैराग्राफ स्तर के इंडेंट और स्पेसिंग को हटाता है।", "Ctrl + Q પેરેગ્રાફ ઇન્ડેન્ટ અને સ્પેસિંગ દૂર કરે છે.")),
            PracticalVivaQuestion(4, LocalizedText("What is the difference between First Line Indent and Hanging Indent?", "फ़र्स्ट लाइन इंडेंट और हैंगिंग इंडेंट में क्या अंतर है?", "First Line અને Hanging ઇન્ડેન્ટ વચ્ચે શો તફાવત છે?"), LocalizedText("First line indents line 1 only; hanging indent keeps line 1 at the margin and indents line 2 and below.", "फ़र्स्ट लाइन केवल पहली पंक्ति को इंडेंट करता है; हैंगिंग में पहली पंक्ति मार्जिन पर रहती है और बाकी पंक्तियां अंदर होती हैं।", "First line માત્ર પહેલી લાઇન અંદર ખસેડે છે જ્યારે Hanging માં પહેલી લાઇન બહાર રહે છે અને નીચેની લાઇનો અંદર ખસે છે.")),
            PracticalVivaQuestion(5, LocalizedText("What is the shortcut to copy formatting with the keyboard?", "कीबोर्ड से स्वरूपण कॉपी करने का शॉर्टकट क्या है?", "કીબોર્ડથી ફોર્મેટિંગ કોપી કરવાનો શોર્ટકટ કયો છે?"), LocalizedText("Ctrl + Shift + C copies format; Ctrl + Shift + V pastes format.", "Ctrl + Shift + C फ़ॉर्मेट कॉपी करता है; Ctrl + Shift + V फ़ॉर्मेट पेस्ट करता है।", "Ctrl + Shift + C ફોર્મેટ કોપી કરે છે અને Ctrl + Shift + V પેસ્ટ કરે છે.")),
            PracticalVivaQuestion(6, LocalizedText("What are typographic Text Effects in modern Word?", "आधुनिक वर्ड में टाइपोग्राफिक टेक्स्ट इफेक्ट्स क्या हैं?", "વર્ડમાં ટાઇપોગ્રાફિક ટેક્સ્ટ ઇફેક્ટ્સ એટલે શું?"), LocalizedText("Visual vector enhancements including Outline, Shadow, Reflection, and outer Glow.", "सजावटी प्रभाव जैसे आउटलाइन, शैडो, रिफ्लेक्शन और बाहरी ग्लो।", "આઉટલાઇન, શેડો, રિફ્લેક્શન અને ગ્લો જેવી દ્રશ્ય ઇફેક્ટ્સ.")),
            PracticalVivaQuestion(7, LocalizedText("Why is pressing Enter twice for spacing between paragraphs bad practice?", "पैराग्राफ के बीच दूरी के लिए दो बार Enter दबाना गलत अभ्यास क्यों है?", "પેરેગ્રાફ વચ્ચે જગ્યા રાખવા બે વાર Enter દબાવવું કેમ ખોટી ટેવ છે?"), LocalizedText("It creates blank paragraph markers that disrupt pagination and screen readers. Paragraph Spacing After should be configured instead.", "यह खाली पैराग्राफ बनाता है जो लेआउट और स्क्रीन रीडर को बाधित करता है। इसके बजाय Spacing After सेट करना चाहिए।", "તે ખાલી પેરેગ્રાફ માર્ક બનાવે છે જે પ્રિન્ટ અને સ્ક્રિન રીડરમાં મુશ્કેલી સર્જે છે, તેથી Spacing After વાપરવું જોઈએ.")),
            PracticalVivaQuestion(8, LocalizedText("How do you release Format Painter after double-clicking?", "ડબલ ક્લિક કર્યા પછી Format Painter કેવી રીતે છોડાવશો?", "ડબલ ક્લિક કર્યા પછી Format Painter કેવી રીતે છોડાવશો?"), LocalizedText("Press the Esc key on the keyboard or click the Format Painter button again.", "कीबोर्ड पर Esc कुंजी दबाएं या फ़ॉर्मेट पेंटर बटन पर फिर से क्लिक करें।", "કીબોર્ડ પર Esc કી દબાવો અથવા બટન પર ફરી ક્લિક કરો.")),
            PracticalVivaQuestion(9, LocalizedText("What is the benefit of applying Heading 1 style to section titles?", "अनुभाग शीर्षकों पर Heading 1 शैली लागू करने का क्या लाभ है?", "સેક્શન હેડિંગ્સ પર Heading 1 સ્ટાઇલ લગાવવાનો શો ફાયદો છે?"), LocalizedText("It automatically appears in the Navigation Pane and enables automated Table of Contents generation.", "यह नेविगेशन पेन में दिखता है और स्वचालित विषय-सूची (TOC) बनाने में सक्षम बनाता है।", "તે નેવિગેશન પેનમાં દેખાય છે અને આપોઆપ અનુક્રમણિકા બનાવવામાં મદદ કરે છે.")),
            PracticalVivaQuestion(10, LocalizedText("In which ribbon group is Format Painter located?", "फ़ॉर्मेट पेंटर किस रिबन समूह में स्थित है?", "Format Painter કયા રિબન ગ્રુપમાં આવેલું છે?"), LocalizedText("In the Clipboard group under the Home tab.", "Home टैब के तहत Clipboard समूह में।", "Home ટેબમાં Clipboard ગ્રુપની અંદર."))
        ),
        importantPoints = listOf(
            LocalizedText("Double-clicking Format Painter saves massive time when styling multiple subheadings.", "फ़ॉर्मेट पेंटर पर डबल-क्लिक करने से कई शीर्षकों को प्रारूपित करते समय बहुत समय बचता है।", "Format Painter પર ડબલ ક્લિક કરવાથી અનેક હેડિંગ્સ ફોર્મેટ કરતી વખતે ઘણો સમય બચે છે."),
            LocalizedText("Ctrl + Spacebar is the quickest rescue shortcut when pasted text brings unwanted messy web formatting.", "इंटरनेट से कॉपी किए गए गंदे फ़ॉर्मेटिंग को हटाने के लिए Ctrl + Spacebar सबसे तेज़ शॉर्टकट है।", "ઇન્ટરનેટ પરથી કોપી કરેલા લખાણનું અસ્તવ્યસ્ત ફોર્મેટિંગ હટાવવા Ctrl + Spacebar સૌથી ઉત્તમ શોર્ટકટ છે."),
            LocalizedText("Always configure Spacing After in points (pt) rather than inserting empty blank lines with Enter.", "हमेशा खाली पंक्तियां छोड़ने के बजाय पॉइंट्स (pt) में Spacing After सेट करें।", "ખાલી લાઈનો પાડવા કરતાં હંમેશા Spacing After પોઇન્ટ્સમાં સેટ કરવાની આદત રાખો.")
        )
    )

    // =========================================================================
    // TOPIC 3: Create and Configure Document Sections
    // =========================================================================
    private val topic3 = PracticalTopic(
        id = 3,
        topicNumber = "8.3",
        title = LocalizedText(
            "Create and configure document sections",
            "दस्तावेज़ सेक्शन बनाना और कॉन्फ़िगर करना",
            "ડોક્યુમેન્ટ સેક્શન્સ બનાવવા અને ગોઠવવા"
        ),
        shortDescription = LocalizedText(
            "Format text into multiple columns; insert page, section, and column breaks; configure independent page setup (landscape pages between portrait, unique headers/footers) per section.",
            "टेक्स्ट को कई कॉलम में प्रारूपित करें; पेज, सेक्शन और कॉलम ब्रेक डालें; प्रत्येक सेक्शन के लिए स्वतंत्र पेज सेटअप (पोर्ट्रेट के बीच लैंडस्કેप पेज) कॉन्फ़िगर करें।",
            "લખાણને બહુવિધ કૉલમમાં ગોઠવો; પેજ, સેક્શન અને કૉલમ બ્રેક મૂકો; સેક્શન મુજબ સ્વતંત્ર પેજ સેટઅપ (પોટ્રેટ વચ્ચે લેન્ડસ્કેપ પાનું) સેટ કરો."
        ),
        aim = LocalizedText(
            "To understand document sectioning architecture in word processing software including multi-column layouts, break types, independent section page setups, and mixed landscape/portrait page configurations.",
            "मल्टी-कॉलम लेआउट, ब्रेक के प्रकार, स्वतंत्र सेक्शन पेज सेटअप और मिश्रित लैंडस्केप/पोर्ट्रेट पृष्ठों सहित दस्तावेज़ सेक्शनिंग आर्किटेक्चर को समझना।",
            "વર્ડ પ્રોસેસિંગમાં મલ્ટી-કૉલમ લેઆઉટ, વિવિધ બ્રેક્સ, સ્વતંત્ર સેક્શન પેજ સેટઅપ અને પોટ્રેટ વચ્ચે લેન્ડસ્કેપ પાના ગોઠવવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Format text into two or three columns with customizable widths, spacing, and vertical dividing lines.", "अनुकूलन योग्य चौड़ाई और लंबवत विभाजन रेखाओं के साथ टेक्स्ट को दो या तीन कॉलम में व्यवस्थित करना।", "લખાણને બે કે ત્રણ કૉલમમાં વિભાજિત કરી વચ્ચે ઊભી લાઇન મૂકવી."),
            LocalizedText("Differentiate between Page Breaks (Ctrl+Enter), Column Breaks (Ctrl+Shift+Enter), and Section Breaks.", "पेज ब्रेक (Ctrl+Enter), कॉलम ब्रेक અને સેક્શન બ્રેક વચ્ચેનો તફાવત સમજવો.", "પેજ બ્રેક, કૉલમ બ્રેક અને સેક્શન બ્રેક વચ્ચેનો તફાવત સમજવો."),
            LocalizedText("Insert Section Breaks (Next Page, Continuous, Even Page, Odd Page) to establish isolated formatting zones.", "स्वतंत्र स्वरूपण क्षेत्र स्थापित करने के लिए सेक्शन ब्रेक (Next Page, Continuous) डालना।", "સ્વતંત્ર ફોર્મેટિંગ ઝોન બનાવવા સેક્શન બ્રેક (Next Page, Continuous) મૂકવા."),
            LocalizedText("Configure mixed page orientation (a Landscape table page nested between Portrait pages) and unlink section headers.", "मिश्रित पृष्ठ ओरिएंटेशन (पोर्ट्रेट के बीच लैंडस्केप तालिका) कॉन्फ़िगर करना और हेडर को अनलिंक करना।", "પોટ્રેટ પાના વચ્ચે લેન્ડસ્કેપ ટેબલ પેજ ગોઠવવું અને સેક્શન હેડર અનલિંક કરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word or LibreOffice Writer installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("A practice report containing an introductory article and a wide financial data table", "परिचय लेख और चौड़ी वित्तीय तालिका वाला अभ्यास दस्तावेज़", "લેખ અને પહોળું ટેબલ ધરાવતું પ્રેક્ટિસ ડોક્યુમેન્ટ"),
            LocalizedText("Mouse and standard keyboard", "माउस और कीबोर्ड", "માઉસ અને કીબોર્ડ")
        ),
        introduction = LocalizedText(
            "By default, word processing software applies page orientation, margins, and headers to an entire document uniformly. However, real-world publications frequently require diverse layouts: a newsletter requires 2 or 3 columns on part of a page; an academic dissertation requires Roman numeral page numbers in the preface and Arabic numerals in Chapter 1; and an annual report requires a single landscape-oriented page for a wide financial table surrounded by portrait narrative pages. Section Breaks are the architectural mechanism that makes this multi-layout flexibility possible.",
            "डिफ़ॉल्ट रूप से वर्ड पूरे दस्तावेज़ पर एक समान मार्जिन और ओरिएंटेशन लागू करता है। लेकिन वास्तविक दुनिया के प्रकाशनों में विविधता की आवश्यकता होती है: समाचार पत्र में 2 कॉलम, रिपोर्ट में चौड़ी तालिका के लिए बीच में लैंडस्केप पेज और प्रस्तावना में अलग पेज नंबर। सेक्शन ब्रेक (Section Breaks) वह तंत्र है जो इस लचीलेपन को संभव बनाता है।",
            "સામાન્ય રીતે વર્ડ આખા ડોક્યુમેન્ટમાં એકસરખું માર્જિન અને ઓરિએન્ટેશન રાખે છે. પરંતુ વાસ્તવિક કામકાજમાં: ન્યૂઝલેટરમાં ૨ કૉલમ, વચ્ચેના મોટા ટેબલ માટે આડું (લેન્ડસ્કેપ) પાનું અને પ્રકરણ મુજબ અલગ હેડર જરૂરી બને છે. Section Breaks એ આ બધી વિવિધતા લાવવા માટેનું સૌથી મહત્વનું ટૂલ છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Format Text in Multiple Columns", "1. टेक्स्ट को कई कॉलम में प्रारूपित करना", "1. લખાણને બહુવિધ કૉલમમાં ગોઠવવું"),
                content = LocalizedText(
                    "Selecting text and clicking Layout tab > Columns allows formatting narrative into One, Two, Three, Left (narrow left sidebar column), or Right columns. Clicking 'More Columns' opens the Columns dialog where authors can specify custom column widths, spacing (gap between columns), and check 'Line between' to render an automatic vertical divider between columns. Text flows automatically from the bottom of column 1 to the top of column 2.",
                    "टेक्स्ट चुनकर Layout > Columns में जाने पर One, Two, Three, Left या Right कॉलम चुने जा सकते हैं। 'More Columns' संवाद में कॉलम की चौड़ाई, उनके बीच का अंतर और 'Line between' (कॉलमों के बीच लंबवत रेखा) सेट किया जा सकता है। टेक्स्ट कॉलम 1 के नीचे से स्वतः कॉलम 2 के शीर्ष पर बहता है।",
                    "લખાણ પસંદ કરી Layout > Columns માંથી One, Two, Three કૉલમ પસંદ કરી શકાય છે. 'More Columns' માં જઈને કૉલમની પહોળાઈ, વચ્ચેની જગ્યા અને 'Line between' (વચ્ચે ઊભી લાઇન) સેટ કરી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Columns improve readability for wide screens and newspaper layouts by shortening line length.", "कॉलम पंक्तियों की लंबाई कम करके समाचार पत्र लेआउट की पठनीयता में सुधार करते हैं।", "કૉલમ્સ લાઇન લંબાઈ ઘટાડીને ન્યૂઝલેટર વાંચવામાં સુગમતા વધારે છે."),
                    LocalizedText("Insert Continuous Section Breaks before and after selected text to keep titles in 1 column above 2-column text.", "शीर्षक को 1 कॉलम में और नीचे के टेक्स्ट को 2 कॉलम में रखने के लिए Continuous ब्रेक लगाएं।", "ઉપર ટાઇટલ સિંગલ કૉલમમાં અને નીચે લખાણ ડબલ કૉલમમાં રાખવા Continuous સેક્શન બ્રેક વાપરો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t3_columns_layout.jpg",
                imageCaption = LocalizedText(
                    "Text column layouts comparison: 1 Column standard essay, 2 Columns newsletter, and 3 Columns brochure format",
                    "टेक्स्ट कॉलम लेआउट तुलना: 1 कॉलम मानक निबंध, 2 कॉलम समाचार पत्र और 3 कॉलम ब्रोशर प्रारूप",
                    "ટેક્સ્ટ કૉલમ લેઆઉટ સરખામણી: 1 કૉલમ સ્ટાન્ડર્ડ, 2 કૉલમ ન્યૂઝલેટર અને 3 કૉલમ બ્રોશર ફોર્મેટ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Insert Page, Section, and Column Breaks", "2. पेज, सेक्शन और कॉलम ब्रेक सम्मिलित करना", "2. પેજ, સેક્શન અને કૉલમ બ્રેક મૂકવા"),
                content = LocalizedText(
                    "Under Layout tab > Breaks, Word provides two distinct families of breaks: Page Breaks (Page Break Ctrl+Enter pushes text to next page under same section layout; Column Break Ctrl+Shift+Enter forces text to top of next column; Text Wrapping pushes text below wrapped graphics) and Section Breaks (Next Page starts new section on next sheet; Continuous starts new section on the exact same sheet; Even Page and Odd Page force new chapters to start on specific left or right printed pages).",
                    "Layout > Breaks के तहत दो मुख्य परिवार हैं: 1. Page Breaks (Page Break Ctrl+Enter, Column Break Ctrl+Shift+Enter); 2. Section Breaks (Next Page अगले पृष्ठ पर नया सेक्शन शुरू करता है; Continuous उसी पृष्ठ पर नया सेक्शन शुरू करता है; Even/Odd Page विशिष्ट सम/विषम पृष्ठों पर अध्याय शुरू करते हैं)।",
                    "Layout > Breaks માં બે પ્રકારના બ્રેક્સ છે: ૧. Page Breaks (Page Break Ctrl+Enter, Column Break Ctrl+Shift+Enter); ૨. Section Breaks (Next Page નવા પાને નવું સેક્શન બનાવે છે; Continuous તે જ પાને નવું સેક્શન બનાવે છે; Even/Odd Page ચોક્કસ બેકી કે એકી પાને નવો ભાગ શરૂ કરે છે)."
                ),
                bulletPoints = listOf(
                    LocalizedText("Page breaks do NOT allow changing margins or orientation; Section breaks DO.", "पेज ब्रेक ओरिएंटेशन बदलने की अनुमति नहीं देता; सेक्शन ब्रेक देता है।", "પેજ બ્રેક ઓરિએન્ટેશન બદલવા દેતો નથી; સેક્શન બ્રેક બદલવા દે છે."),
                    LocalizedText("Visible on screen as a double-dotted line '======= Section Break (Next Page) =======' when Show/Hide (¶) is on.", "Show/Hide (¶) चालू होने पर यह दोहरी बिंदीदार रेखा के रूप में दिखाई देता है।", "Show/Hide (¶) ચાલુ હોય ત્યારે ડબલ ડોટેડ લાઇન તરીકે સેક્શન બ્રેક સ્પષ્ટ દેખાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t3_breaks_visual.jpg",
                imageCaption = LocalizedText(
                    "Visual explanation of Page Breaks vs Section Breaks menu and on-screen symbol representations",
                    "पेज ब्रेक बनाम सेक्शन ब्रेक मेनू और ऑन-स्क्रीन प्रतीकों का दृश्य स्पष्टीकरण",
                    "પેજ બ્રેક વિ. સેક્શન બ્રેક મેનૂ અને સ્ક્રીન પર દેખાતી ડબલ ડોટેડ લાઇનનું નિદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Change Page Setup Options for a Specific Section", "3. किसी विशिष्ट सेक्शन के लिए पेज सेटअप विकल्प बदलना", "3. ચોક્કસ સેક્શન માટે પેજ સેટઅપ બદલવું"),
                content = LocalizedText(
                    "Once section breaks enclose a target portion of text, open the Page Setup dialog (Layout tab dialog launcher). The 'Apply to:' dropdown at the bottom becomes active with options: 'This section', 'This point forward', and 'Whole document'. Selecting 'This section' isolates all changes: setting Orientation to Landscape rotates only the pages within that section; setting Margins to Narrow widens only that section's text boundary; and unlinking Headers allows unique headers per section.",
                    "जब सेक्शन ब्रेक लग जाता है, तो Page Setup संवाद बॉक्स में नीचे 'Apply to:' ड्रॉपडाउन सक्रिय होता है। 'This section' चुनने पर ओरिएंटेशन या मार्जिन में किया गया बदलाव केवल उसी सेक्शन में लागू होता है, बाकी पूरा दस्तावेज़ अप्रभावित रहता है।",
                    "સેક્શન બ્રેક મૂક્યા પછી Page Setup ડાયલોગમાં 'Apply to:' માંથી 'This section' પસંદ કરો. તેનાથી ઓરિએન્ટેશન કે માર્જિન માત્ર તે સેક્શનમાં જ બદલાશે અને બાકીનો ડોક્યુમેન્ટ જેમનો તેમ રહેશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Uncheck 'Link to Previous' in Header & Footer Tools to give the section independent running headers.", "सेक्शन को स्वतंत्र हेडर देने के लिए 'Link to Previous' बंद करें।", "સ્વતંત્ર હેડર રાખવા માટે 'Link to Previous' બટન બંધ કરી દો."),
                    LocalizedText("Restart page numbers (e.g. Page 1) in a new section via Page Number Format dialog.", "Page Number Format संवाद से नए सेक्शन में पेज नंबर 1 से पुनः शुरू करें।", "Page Number Format માંથી નવા સેક્શનમાં પેજ નંબર ૧ થી ફરી શરૂ કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t3_section_page_setup.jpg",
                imageCaption = LocalizedText(
                    "Page Setup dialog box demonstrating 'Apply to: This section' option for isolated margins and orientation",
                    "पेज सेटअप संवाद बॉक्स: 'Apply to: This section' विकल्प द्वारा स्वतंत्र मार्जिन और ओरिएंटेशन",
                    "પેજ સેટઅપ ડાયલોગ બોક્સ જેમાં 'Apply to: This section' પસંદ કરી સ્વતંત્ર સેટઅપ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Landscape Page Between Portrait Pages", "4. पोर्ट्रेट पृष्ठों के बीच लैंडस्केप पृष्ठ", "4. પોટ્રેટ પાના વચ્ચે લેન્ડસ્કેપ પાનું"),
                content = LocalizedText(
                    "The classic institutional requirement is nesting a wide multi-column table horizontally on page 2 while keeping page 1 and page 3 in vertical portrait format. The procedure requires: 1. Place cursor before the wide table > Insert Section Break (Next Page); 2. Place cursor after the table > Insert Section Break (Next Page); 3. Click inside the table section (Section 2) > Layout > Orientation > Landscape. Word rotates only Section 2, leaving Sections 1 and 3 in Portrait.",
                    "सबसे आम कार्यालय आवश्यकता पेज 2 पर चौड़ी तालिका को लैंडस्केप में रखना और पेज 1 तथा 3 को पोर्ट्रेट में रखना है: 1. तालिका से पहले Section Break (Next Page) डालें; 2. तालिका के बाद Section Break (Next Page) डालें; 3. तालिका के अंदर क्लिक करके Orientation > Landscape चुनें। केवल पेज 2 घूमेगा।",
                    "સૌથી લોકપ્રિય જરૂરિયાત: પેજ ૨ પર મોટું ટેબલ આડું (લેન્ડસ્કેપ) રાખવું અને પેજ ૧ તથા ૩ ઊભા (પોટ્રેટ) રાખવા: ૧. ટેબલ પહેલાં Section Break (Next Page) મૂકો; ૨. ટેબલ પછી Section Break (Next Page) મૂકો; ૩. ટેબલ પર ક્લિક કરી Orientation > Landscape કરો. માત્ર પેજ ૨ જ ફરશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Accommodates 10+ column wide financial balance sheets and schedules cleanly.", "10 से अधिक कॉलम वाली बड़ी बैलेंस शीट को बिना सिकोड़े साफ दिखाता है।", "૧૦ થી વધુ કૉલમવાળા મોટા નાણાકીય ટેબલ્સ કાગળ પર સુંદર રીતે સમાઈ જાય છે."),
                    LocalizedText("Print spoolers print mixed portrait/landscape documents seamlessly.", "प्रिंटर मिश्रित पोर्ट्रेट/लैंडस्केप दस्तावेजों को आसानी से प्रिंट करते हैं।", "પ્રિન્ટર મિક્સ પોટ્રેટ અને લેન્ડસ્કેપ પાના સરળતાથી પ્રિન્ટ કરી શકે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch8/ch8_t3_landscape_section.jpg",
                imageCaption = LocalizedText(
                    "Multi-page document layout showing a wide Landscape data table page nested cleanly between Portrait pages",
                    "बहु-पृष्ठ दस्तावेज़ लेआउट: पोर्ट्रेट पृष्ठों के बीच साफ-सुथरी लैंडस्કેप डेटा तालिका का प्रदर्शन",
                    "મલ્ટી-પેજ ડોક્યુમેન્ટ લેઆઉટ જેમાં પોટ્રેટ પાના વચ્ચે આડું લેન્ડસ્કેપ ટેબલ પેજ દર્શાવેલ છે"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Format Text in Two Columns with Line Between", "टेक्स्ट को दो कॉलम में व्यवस्थित करें", "લખાણને બે કૉલમમાં ગોઠવી લાઇન મૂકો"), LocalizedText("Select two paragraphs of text. Go to Layout > Columns > More Columns. Select 'Two', check 'Line between', and click OK. Observe text format into side-by-side columns with vertical divider.", "दो पैराग्राफ चुनें। Layout > Columns > More Columns > 'Two' चुनें, 'Line between' चेक करें और OK करें।", "બે પેરેગ્રાફ પસંદ કરો. Layout > Columns > More Columns માં Two પસંદ કરી Line between ટીક કરી OK આપો.")),
            PracticalProcedureStep(2, LocalizedText("Insert Column Break", "कॉलम ब्रेक डालें", "કૉલમ બ્રેક મૂકો"), LocalizedText("Place cursor inside column 1 where text should split. Click Layout > Breaks > Column (or press Ctrl + Shift + Enter). Observe remaining text jump immediately to column 2.", "कॉलम 1 में कर्सर रखें, Layout > Breaks > Column (Ctrl+Shift+Enter) दबाएं અને લખાણ કૉલમ ૨ માં જશે.", "કર્સર મૂકી Layout > Breaks > Column (Ctrl+Shift+Enter) આપો અને લખાણ બાજુની કૉલમમાં પહોંચશે.")),
            PracticalProcedureStep(3, LocalizedText("Insert Section Break (Next Page) Before Table", "तालिका से पहले सेक्शन ब्रेक डालें", "ટેબલ પહેલાં સેક્શન બ્રેક મૂકો"), LocalizedText("Move cursor immediately before a wide table. Click Layout > Breaks > Section Breaks > Next Page. Confirm a new page is started.", "तालिका से ठीक पहले कर्सर रखें। Layout > Breaks > Section Breaks > Next Page पर क्लिक करें।", "ટેબલ પહેલાં કર્સર રાખી Layout > Breaks > Next Page સેક્શન બ્રેક મૂકો.")),
            PracticalProcedureStep(4, LocalizedText("Insert Section Break (Next Page) After Table", "तालिका के बाद सेक्शन ब्रेक डालें", "ટેબલ પછી સેક્શન બ્રેક મૂકો"), LocalizedText("Move cursor immediately after the table. Click Layout > Breaks > Section Breaks > Next Page. The document is now divided into three isolated sections.", "तालिका के ठीक बाद कर्सर रखें। Layout > Breaks > Next Page डालें। अब दस्तावेज़ 3 स्वतंत्र सेक्शन में बंट गया।", "ટેબલ પછી કર્સર રાખી Layout > Breaks > Next Page મૂકો જેથી ૩ અલગ સેક્શન્સ બની જાય.")),
            PracticalProcedureStep(5, LocalizedText("Rotate Section 2 to Landscape", "सेक्शन 2 को लैंडस्કેप में घुमाएं", "સેક્શન ૨ ને લેન્ડસ્કેપમાં ફેરવો"), LocalizedText("Click inside the table on page 2. Go to Layout > Orientation > click 'Landscape'. Verify page 2 rotates to horizontal landscape while page 1 and page 3 remain vertical portrait.", "पेज 2 पर तालिका में क्लिक करें। Layout > Orientation > 'Landscape' चुनें। केवल पेज 2 लैंडस्કેप होगा।", "પેજ ૨ પર ટેબલમાં ક્લિક કરી Layout > Orientation > Landscape કરો. માત્ર પેજ ૨ જ લેન્ડસ્કેપ થશે."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch8/ch8_t3_sections_breaks_summary.jpg",
        imageCaption = LocalizedText(
            "Document Layout Summary: Multi-Column Text, Page/Column Breaks, and Portrait-Landscape Sections",
            "दस्तावेज़ लेआउट सारांश: मल्टी-कॉलम टेक्स्ट, पेज/कॉलम ब्रेक और पोर्ट्रेट-लैंडस्केप सेक्शन",
            "ડોક્યુમેન્ટ લેઆઉટ સારાંશ: મલ્ટી-કૉલમ ટેક્સ્ટ, પેજ/કૉલમ બ્રેક્સ અને પોર્ટ્રેટ-લેન્ડસ્કેપ સેક્શન્સ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Document Sections & Breaks Observation Table", "दस्तावेज़ सेक्शन और ब्रेक अवलोकन तालिका", "ડોક્યુમેન્ટ સેક્શન્સ અને બ્રેક્સ અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("Break Type Inserted", "डाला गया ब्रेक प्रकार", "મૂકેલ બ્રેક પ્રકાર"),
                LocalizedText("Shortcut Key", "शॉर्टकट कुंजी", "શોર્ટકટ કી"),
                LocalizedText("Section Scope Impact", "सेक्शन प्रभाव", "સેક્શન પર અસર"),
                LocalizedText("Observed Layout Behavior", "अवलोकित लेआउट परिणाम", "જોવા મળેલ પરિણામ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Page Break", "पेज ब्रेक", "પેજ બ્રેક"),
                    LocalizedText("Ctrl + Enter", "Ctrl + Enter", "Ctrl + Enter"),
                    LocalizedText("Same Section (Shared layout)", "वही सेक्शन (साझा लेआउट)", "તે જ સેક્શન (સહિયારું લેઆઉટ)"),
                    LocalizedText("Forces text to next sheet; orientation and margins remain identical", "टेक्स्ट अगले पृष्ठ पर जाता है; ओरिएंटेशन समान रहता है", "લખાણ નવા પાને જાય છે પણ ઓરિએન્ટેશન એકસરખું જ રહે છે")
                ),
                listOf(
                    LocalizedText("Column Break", "कॉलम ब्रेक", "કૉલમ બ્રેક"),
                    LocalizedText("Ctrl + Shift + Enter", "Ctrl + Shift + Enter", "Ctrl + Shift + Enter"),
                    LocalizedText("Active Column boundary", "सक्रिय कॉलम सीमा", "ચાલુ કૉલમની હદ"),
                    LocalizedText("Ends current column flow immediately; jumps to top of next column", "वर्तमान कॉलम को समाप्त कर अगले कॉलम के शीर्ष पर जाता है", "ચાલુ કૉલમ પૂર્ણ કરી લખાણ બાજુની કૉલમની ટોચ પર જાય છે")
                ),
                listOf(
                    LocalizedText("Section Break (Next Page)", "सेक्शन ब्रेक (Next Page)", "સેક્શન બ્રેક (Next Page)"),
                    LocalizedText("Layout > Breaks menu", "Layout > Breaks मेनू", "Layout > Breaks મેનૂ"),
                    LocalizedText("New Independent Section", "नया स्वतंत्र सेक्शन", "નવું સ્વતંત્ર સેક્શન"),
                    LocalizedText("Creates isolated boundary: allows Landscape page 2 between Portrait pages 1 & 3", "स्वतंत्र सीमा बनाता है: पोर्ट्रेट के बीच लैंडस्કેપ पेज 2 की अनुमति देता है", "સ્વતંત્ર સેક્શન બન્યું: પોટ્રેટ વચ્ચે લેન્ડસ્કેપ પેજ ૨ સફળતાપૂર્વક ગોઠવાયું")
                ),
                listOf(
                    LocalizedText("Section Break (Continuous)", "सेक्शन ब्रेक (Continuous)", "સેક્શન બ્રેક (Continuous)"),
                    LocalizedText("Layout > Breaks menu", "Layout > Breaks मेनू", "Layout > Breaks મેનૂ"),
                    LocalizedText("New Section on Same Page", "उसी पृष्ठ पर नया सेक्शन", "તે જ પાના પર નવું સેક્શન"),
                    LocalizedText("Enables single-column title followed immediately by 2-column article body", "सिंगल-कॉलम शीर्षक के ठीक नीचे 2-कॉलम लेख शुरू करने में सक्षम", "ઉપર ૧-કૉલમ ટાઇટલ અને નીચે ૨-કૉલમ લેખ એક જ પાના પર શક્ય બન્યો")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Always remember to insert a second Section Break AFTER the landscape page before changing orientation; otherwise all subsequent pages in the document will rotate as well.", "ओरिएंटेशन बदलने से पहले लैंडस्કેप पेज के बाद दूसरा सेक्शन ब्रेक डालना न भूलें, वरना आगे के सभी पेज घूम जाएंगे।", "ઓરિએન્ટેશન બદલતાં પહેલાં લેન્ડસ્કેપ પેજ પછી બીજો સેક્શન બ્રેક મૂકવો જરૂરી છે નહિતર આગળના બધા પાના ફરી જશે."),
            LocalizedText("When Show/Hide (¶) is turned off, section breaks are invisible; turn on ¶ to locate, move, or delete section breaks safely.", "Show/Hide (¶) बंद होने पर सेक्शन ब्रेक दिखाई नहीं देते; उन्हें सुरक्षित रूप से हटाने के लिए ¶ चालू करें।", "Show/Hide (¶) બંધ હોય ત્યારે સેક્શન બ્રેક દેખાતા નથી, તેથી બ્રેક ડિલીટ કરતી વખતે ¶ ચાલુ રાખવું."),
            LocalizedText("Before typing custom headers in Section 2, remember to toggle off 'Link to Previous' to avoid overwriting Section 1 headers.", "सेक्शन 2 में हेडर लिखने से पहले 'Link to Previous' बंद करना सुनिश्चित करें।", "સેક્શન ૨ માં હેડર લખતાં પહેલાં 'Link to Previous' બંધ કરવાનું ભૂલશો નહીં.")
        ),
        result = LocalizedText(
            "Successfully formatted text into multi-column layouts with dividing lines, utilized page/column/section breaks, and demonstrated isolated page setup by rotating a wide data table to landscape between portrait narrative pages.",
            "विभाजन रेखाओं के साथ मल्टी-कॉलम लेआउट में टेक्स्ट प्रारूपित किया, ब्रेक के प्रकारों का उपयोग किया और पोर्ट्रेट पृष्ठों के बीच एक चौड़ी डेटा तालिका को लैंडस्કેप में घुमाकर प्रदर्शित किया।",
            "વિભાજક લાઇન સાથે મલ્ટી-કૉલમ લેઆઉટ બનાવ્યું, વિવિધ બ્રેક્સનો ઉપયોગ કર્યો અને પોટ્રેટ પાના વચ્ચે આડું લેન્ડસ્કેપ ટેબલ પેજ ગોઠવવાનું સફળતાપૂર્વક સાબિત કર્યું."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the keyboard shortcut to insert a Column Break?", "कॉलम ब्रेक डालने की शॉर्टकट कुंजी क्या है?", "કૉલમ બ્રેક મૂકવાની શોર્ટકટ કી કઈ છે?"), LocalizedText("Ctrl + Shift + Enter immediately forces text to the next column.", "Ctrl + Shift + Enter तुरंत टेक्स्ट को अगले कॉलम में भेजता है।", "Ctrl + Shift + Enter તરત લખાણને બાજુની કૉલમમાં મોકલે છે.")),
            PracticalVivaQuestion(2, LocalizedText("What is the main difference between Page Break and Section Break (Next Page)?", "पेज ब्रेक और सेक्शन ब्रेक में क्या अंतर है?", "પેજ બ્રેક અને સેક્શન બ્રેક વચ્ચે શો તફાવત છે?"), LocalizedText("Page breaks only push text to the next page under the same layout; Section breaks create an independent layout zone for different margins and orientation.", "पेज ब्रेक केवल टेक्स्ट को अगले पेज पर भेजता है; सेक्शन ब्रेक ओरिएंटेशन और मार्जिन बदलने की अनुमति देता है।", "પેજ બ્રેક માત્ર પેજ બદલે છે જ્યારે સેક્શન બ્રેક ઓરિએન્ટેશન કે માર્જિન બદલવા માટે સ્વતંત્ર ભાગ બનાવે છે.")),
            PracticalVivaQuestion(3, LocalizedText("How do you put a Landscape table page between Portrait pages?", "पोर्ट्रेट पृष्ठों के बीच लैंडस्કેप पेज कैसे डाला जाता है?", "પોટ્રેટ પાના વચ્ચે લેન્ડસ્કેપ પાનું કેવી રીતે મુકાય?"), LocalizedText("Insert a Section Break (Next Page) before and after the table, click inside that section, and change Orientation to Landscape.", "तालिका से पहले और बाद में Section Break (Next Page) डालें और उस सेक्शन का ओरिएंटेशन Landscape में बदलें।", "ટેબલની આગળ અને પાછળ Section Break (Next Page) મૂકી તે સેક્શનનું ઓરિએન્ટેશન Landscape કરો.")),
            PracticalVivaQuestion(4, LocalizedText("What does a Continuous Section Break do?", "Continuous सेक्शन ब्रेक क्या करता है?", "Continuous સેક્શન બ્રેક શું કરે છે?"), LocalizedText("It starts a new section on the exact same page, useful for mixing 1-column and 2-column text on one sheet.", "यह उसी पृष्ठ पर नया सेक्शन शुरू करता है, जैसे पेज पर 1-कॉलम शीर्षक के नीचे 2-कॉलम टेक्स्ट।", "તે તે જ પાના પર નવું સેક્શન બનાવે છે જેથી ઉપર ૧ કૉલમ અને નીચે ૨ કૉલમ રાખી શકાય.")),
            PracticalVivaQuestion(5, LocalizedText("How do you add a vertical line between columns in Word?", "वर्ड में कॉलमों के बीच लंबवत रेखा कैसे जोड़ी जाती है?", "બે કૉલમ વચ્ચે ઊભી લાઇન કેવી રીતે મુકાય?"), LocalizedText("In Layout > Columns > More Columns dialog, check the 'Line between' checkbox.", "Layout > Columns > More Columns में 'Line between' चेकबॉक्स को चेक करके।", "Layout > Columns > More Columns માં 'Line between' ચેકબોક્સ ટીક કરીને.")),
            PracticalVivaQuestion(6, LocalizedText("What button must be disabled to give a section a unique header?", "किसी सेक्शन को अलग हेडर देने के लिए कौन सा बटन बंद करना होगा?", "સેક્શનમાં અલગ હેડર રાખવા કયું બટન બંધ કરવું પડે?"), LocalizedText("'Link to Previous' in Header & Footer Tools must be toggled off.", "Header & Footer Tools में 'Link to Previous' को बंद करना होगा।", "Header & Footer Tools માંથી 'Link to Previous' બટન બંધ કરવું પડે.")),
            PracticalVivaQuestion(7, LocalizedText("What keyboard shortcut inserts a standard Page Break?", "मानक पेज ब्रेक डालने की शॉर्टकट कुंजी क्या है?", "પેજ બ્રેક માટે શોર્ટકટ કી કઈ છે?"), LocalizedText("Ctrl + Enter forces text onto a new page immediately.", "Ctrl + Enter टेक्स्ट को तुरंत नए पृष्ठ पर भेजता है।", "Ctrl + Enter લખાણને સીધું નવા પાને મોકલે છે.")),
            PracticalVivaQuestion(8, LocalizedText("What is the purpose of Section Break: Odd Page?", "सेक्शन ब्रेक: Odd Page का क्या उद्देश्य है?", "Section Break: Odd Page નો હેતુ શું છે?"), LocalizedText("To ensure that new book chapters always begin on a right-hand (odd numbered) printed page.", "यह सुनिश्चित करना कि नए अध्याय हमेशा दाहिने (विषम संख्या वाले) पृष्ठ से शुरू हों।", "પુસ્તકનું નવું ચેપ્ટર હંમેશા જમણી બાજુના એકી પાનેથી જ શરૂ થાય તે સુનિશ્ચિત કરવા.")),
            PracticalVivaQuestion(9, LocalizedText("How can you see where section breaks are located in a document?", "दस्तावेज़ में सेक्शन ब्रेक कहाँ हैं, यह कैसे देखा जा सकता है?", "ડોક્યુમેન્ટમાં સેક્શન બ્રેક ક્યાં છે તે કેવી રીતે જોશો?"), LocalizedText("Turn on the Show/Hide (¶) button on the Home tab to display break markers.", "ब्रेक प्रतीकों को देखने के लिए Home टैब पर Show/Hide (¶) बटन चालू करें।", "Home ટેબ પર Show/Hide (¶) બટન ચાલુ કરવાથી સેક્શન બ્રેકની લાઇન દેખાય છે.")),
            PracticalVivaQuestion(10, LocalizedText("Can two columns have different widths in Word?", "क्या वर्ड में दो कॉलमों की चौड़ाई अलग-अलग हो सकती है?", "શું બે કૉલમની પહોળાઈ અલગ અલગ હોઈ શકે?"), LocalizedText("Yes, by unchecking 'Equal column width' in the Columns dialog and setting custom widths.", "हाँ, Columns संवाद में 'Equal column width' अनचेक करके कस्टम चौड़ाई सेट करके।", "હા, Columns ડાયલોગમાં 'Equal column width' અનટીક કરીને કસ્ટમ પહોળાઈ આપી શકાય."))
        ),
        importantPoints = listOf(
            LocalizedText("Section breaks are the only way to mix Portrait and Landscape pages within a single Word file.", "एक ही वर्ड फ़ाइल में पोर्ट्रेट और लैंडस्કેप पृष्ठों को मिलाने का एकमात्र तरीका सेक्शन ब्रेक है।", "એક જ ફાઇલમાં પોટ્રેટ અને લેન્ડસ્કેપ બંને પ્રકારના પાના રાખવાનો એકમાત્ર રસ્તો સેક્શન બ્રેક છે."),
            LocalizedText("Continuous section breaks allow newsletters to feature a full-width title above multi-column articles.", "Continuous ब्रेक समाचार पत्रों में पूरे पृष्ठ के शीर्षक के नीचे बहु-कॉलम लेख लिखने की अनुमति देता है।", "Continuous બ્રેકથી ન્યૂઝલેટરમાં ઉપર આખા પાનાનું ટાઇટલ અને નીચે મલ્ટી-કૉલમ લખાણ રાખી શકાય છે."),
            LocalizedText("Always turn on Show/Hide (¶) when working with breaks to prevent accidental deletion of section headers.", "सेक्शन हेडर को गलती से हटाने से बचने के लिए ब्रेक के साथ काम करते समय हमेशा ¶ चालू रखें।", "બ્રેક્સ સાથે કામ કરતી વખતે હંમેશા ¶ ચાલુ રાખો જેથી ભૂલથી સેક્શન બ્રેક ડિલીટ ન થઈ જાય.")
        )
    )
}
