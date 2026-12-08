package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter9Data {

    fun getTopics(): List<PracticalTopic> = listOf(
        topic1,
        topic2,
        topic3
    )

    // =========================================================================
    // TOPIC 1: Create Tables
    // =========================================================================
    private val topic1 = PracticalTopic(
        id = 1,
        topicNumber = "9.1",
        title = LocalizedText(
            "Create Tables",
            "तालिकाएँ बनाना (Create Tables)",
            "ટેબલ બનાવવું (Create Tables)"
        ),
        shortDescription = LocalizedText(
            "Convert text to tables with comma/tab delimiters; convert tables back to plain text; create customized tables by specifying exact rows and columns; understand table structures.",
            "अल्पविराम/टैब सीमांकक वाले टेक्स्ट को तालिकाओं में बदलें; तालिकाओं को वापस टेक्स्ट में बदलें; पंक्तियों और स्तंभों को निर्दिष्ट करके तालिकाएँ बनाएं; तालिका संरचना को समझें।",
            "કોમા/ટેબ ડીલીમીટર વાળા લખાણને ટેબલમાં ફેરવો; ટેબલને ફરી સાદા લખાણમાં ફેરવો; ચોક્કસ હરોળ અને કોલમ આપીને ટેબલ બનાવો; ટેબલની રચના સમજો."
        ),
        aim = LocalizedText(
            "To learn the techniques of creating and structuring tables in Microsoft Word, converting raw delimited text into tables, and converting tables back to plain text.",
            "माइक्रोसॉफ्ट वर्ड में तालिकाएँ बनाने और संरचित करने, टेक्स्ट को तालिका में बदलने और तालिका को वापस सामान्य टेक्स्ट में बदलने की तकनीक सीखना।",
            "માઈક્રોસોફ્ટ વર્ડમાં ટેબલ બનાવવાની, લખાણને ટેબલમાં ફેરવવાની અને ટેબલને સામાન્ય લખાણમાં રૂપાંતરિત કરવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Convert raw delimited text (CSV, tabs) into structured Word tables.", "सीमांकित टेक्स्ट (CSV, टैब) को वर्ड टेबल में बदलना।", "ટેબ કે કોમા વાળા લખાણને વર્ડ ટેબલમાં ફેરવવું."),
            LocalizedText("Convert existing Word tables into plain text with user-defined separators.", "वर्ड टेबल को उपयोगकर्ता द्वारा चुने गए विभाजकों के साथ सादे टेक्स्ट में बदलना।", "ટેબલમાંથી બોર્ડર હટાવી તેને સામાન્ય ટેક્સ્ટમાં ફેરવવું."),
            LocalizedText("Create tables of any dimension using the visual grid selector and the Insert Table dialog box.", "विज़ुअल ग्रिड और इन्सर्ट टेबल संवाद बॉक्स से किसी भी आकार की तालिका बनाना।", "ગ્રીડ અને ઇન્સર્ટ ટેબલ મેનૂથી મનપસંદ સાઇઝનું ટેબલ બનાવવું."),
            LocalizedText("Identify table anatomical components including move handle, resize handle, and cell markers.", "टेबल मूव हैंडल, रिसाइज़ हैंडल और सेल घटकों की पहचान करना।", "ટેબલ મૂવ હેન્ડલ, રીસાઇઝ હેન્ડલ અને સેલ માર્કર્સ ઓળખવા.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word or LibreOffice Writer installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("Practice document containing sample student records and CSV data", "नमूना छात्र रिकॉर्ड वाला अभ्यास दस्तावेज़", "વિદ્યાર્થી ડેટા ધરાવતું પ્રેક્ટિસ ડોક્યુમેન્ટ")
        ),
        introduction = LocalizedText(
            "Tables are essential tools in office automation for organizing data into neat rows and columns. In government ITI examinations, administrative offices, and commercial reporting, data frequently arrives as comma-separated or tab-separated text that must be converted into formatted tables. Word provides robust tools to convert between text and tables seamlessly, as well as to create tables of precise dimensions.",
            "तालिकाएँ डेटा को पंक्तियों और स्तंभों में व्यवस्थित करने के लिए कार्यालय स्वचालन का एक अनिवार्य उपकरण हैं। कार्यालयों और परीक्षाओं में कॉमा या टैब से अलग किए गए डेटा को संरचित टेबल में बदलना नियमित कार्य है। वर्ड टेक्स्ट और टेबल के बीच आसान रूपांतरण प्रदान करता है।",
            "ઓફિસ વર્કમાં ડેટાને વ્યવસ્થિત હરોળ અને સ્તંભમાં ગોઠવવા માટે ટેબલ અનિવાર્ય છે. વર્ડમાં કોમા કે ટેબથી અલગ પાડેલા લખાણને ટેબલમાં ફેરવવાની અને ટેબલમાંથી ફરી ટેક્સ્ટ બનાવવાની ઉત્તમ સુવિધા છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Convert Text to Tables", "1. टेक्स्ट को तालिका में बदलना", "1. લખાણને ટેબલમાં ફેરવવું"),
                content = LocalizedText(
                    "To convert existing paragraphs into a table, select the text, navigate to Insert tab > Table > Convert Text to Table. Word inspects delimiters (commas, tabs, or paragraph marks) and auto-detects the number of columns. In the dialog, verify 'Separate text at' is set to Commas or Tabs, choose AutoFit options, and click OK. Word automatically distributes text tokens into appropriate grid cells.",
                    "टेक्स्ट को टेबल में बदलने के लिए टेक्स्ट चुनें, Insert > Table > Convert Text to Table पर जाएं। वर्ड कॉमा या टैब की पहचान करके कॉलम की संख्या स्वतः निर्धारित करता है। डायलॉग में विभाजक की पुष्टि करें और OK पर क्लिक करें।",
                    "લખાણને ટેબલ બનાવવા માટે તેને સિલેક્ટ કરી Insert > Table > Convert Text to Table પર જાઓ. કોમા કે ટેબ મુજબ કોલમની સંખ્યા આપોઆપ આવી જશે. ડીલીમીટર ચેક કરી OK આપતાં જ ડેટા ટેબલમાં ગોઠવાઈ જશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Keyboard shortcut: Alt + N, T, V opens Convert Text to Table dialog directly.", "शॉर्टकट: Alt + N, T, V सीधे संवाद बॉक्स खोलता है।", "શોર્ટકટ: Alt + N, T, V સીધું ડાયલોગ બોક્સ ખોલે છે."),
                    LocalizedText("All rows must have the same number of delimiters to maintain vertical alignment.", "कॉलम संरेखण बनाए रखने के लिए प्रत्येक पंक्ति में समान सीमांकक होने चाहिए।", "દરેક લાઈનમાં સરખા કોમા કે ટેબ હોવા જરૂરી છે જેથી કોલમ આડાઅવળી ન થાય.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t1_convert_text_to_table.jpg",
                imageCaption = LocalizedText(
                    "Convert Text to Table dialog box showing column detection and comma/tab delimiter options",
                    "कन्वर्ट टेक्स्ट टू टेबल संवाद बॉक्स: कॉलम पहचान और कॉमा/टैब सीमांकक विकल्प",
                    "Convert Text to Table ડાયલોગ બોક્સ જેમાં કોલમ ગણતરી અને ડીલીમીટર વિકલ્પો દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Convert Tables to Text", "2. तालिका को टेक्स्ट में बदलना", "2. ટેબલને સામાન્ય લખાણમાં ફેરવવું"),
                content = LocalizedText(
                    "When table borders are no longer needed or data must be exported to Notepad/CSV, select the table and go to Table Tools Layout tab > Data group > Convert to Text. In the dialog, choose how columns should be separated: Paragraph marks, Tabs, Commas, or Other. Selecting 'Tabs' preserves tabular visual alignment in text format without gridlines.",
                    "जब टेबल बॉर्डर की आवश्यकता न हो, तो टेबल चुनें और Table Tools Layout > Data > Convert to Text पर जाएं। डायलॉग में चुनें कि टेक्स्ट को पैराग्राफ, टैब, या कॉमा से अलग करना है। 'Tabs' चुनने से कॉलम बिना बॉर्डर के संरेखित रहते हैं।",
                    "ટેબલને સામાન્ય લખાણમાં ફેરવવા Table Tools Layout > Data > Convert to Text માં જાઓ. લખાણને છૂટું પાડવા Tabs, Commas કે Paragraph marks પસંદ કરો. Tabs પસંદ કરવાથી ગ્રીડલાઇન વગર પણ કોલમ સીધી રહેશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Preserves cell contents while stripping table formatting and boundaries.", "सेल सामग्री सुरक्षित रखता है जबकि तालिका स्वरूपण हटा देता है।", "ડેટા જાળવી રાખીને બોર્ડર અને સેલ ફોર્મેટિંગ હટાવી દે છે."),
                    LocalizedText("Check 'Convert nested tables' to extract data from inner embedded tables.", "नेस्टेड टेबल डेटा निकालने के लिए चेकबॉक्स का उपयोग करें।", "અંદરના નાના ટેબલ્સનો ડેટા પણ સાથે બહાર કાઢી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t1_convert_table_to_text.jpg",
                imageCaption = LocalizedText(
                    "Convert Table to Text dialog box allowing separation by Paragraphs, Tabs, Commas, or Custom delimiters",
                    "कन्वर्ट टेबल टू टेक्स्ट संवाद बॉक्स: पैराग्राफ, टैब या कॉमा द्वारा अलग करने के विकल्प",
                    "Convert Table to Text ડાયલોગ બોક્સ જેમાં પેરેગ્રાફ, ટેબ કે કોમા દ્વારા લખાણ છૂટું પાડવાના વિકલ્પો છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Create Tables by Specifying Rows and Columns", "3. पंक्तियों और स्तंभों को निर्दिष्ट करके तालिकाएँ बनाना", "3. હરોળ અને સ્તંભ નક્કી કરીને ટેબલ બનાવવું"),
                content = LocalizedText(
                    "Word provides two primary creation methods under Insert tab > Table: Method 1 (Interactive Grid): Drag mouse over the 10x8 grid to visually select up to 10 columns by 8 rows; Method 2 (Insert Table Dialog): Click 'Insert Table...' to specify any arbitrary size (e.g., 6 columns x 25 rows) and configure AutoFit behavior (Fixed Column Width, AutoFit to Contents, AutoFit to Window).",
                    "Insert > Table के तहत दो तरीके हैं: 1. विज़ुअल ग्रिड: 10x8 तक टेबल चुनने के लिए माउस खींचें; 2. इन्सर्ट टेबल डायलॉग: मनचाही संख्या (जैसे 6 कॉलम x 25 पंक्तियाँ) दर्ज करें और ऑटो-फ़िट व्यवहार सेट करें।",
                    "Insert > Table માં બે રીતો છે: ૧. વિઝ્યુઅલ ગ્રીડ: માઉસ ફેરવીને ૧૦x૮ સુધીનું ટેબલ સિલેક્ટ કરવું; ૨. Insert Table ડાયલોગ: ચોક્કસ સંખ્યા (દા.ત. ૬ કોલમ x ૨૫ હરોળ) ટાઈપ કરી AutoFit સેટિંગ્સ આપવી."
                ),
                bulletPoints = listOf(
                    LocalizedText("Fixed Column Width Auto: Divides table space equally across available margins.", "फ़िक्स्ड कॉलम विड्थ: टेबल चौड़ाई को समान रूप से विभाजित करता है।", "કોલમની પહોળાઈ પેજ પર સરખા ભાગે વહેંચાઈ જાય છે."),
                    LocalizedText("AutoFit to Contents: Automatically contracts columns to match the widest cell entry.", "ऑटो-फ़िट टू कंटेंट्स: सेल टेक्स्ट के अनुसार कॉलम चौड़ाई समायोजित करता है।", "સેલમાં લખેલા લખાણની લંબાઈ મુજબ કોલમ પહોળી કે સાંકડી થશે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t1_create_table_rows_cols.jpg",
                imageCaption = LocalizedText(
                    "Interactive Table Grid selector and the Insert Table dialog box specifying columns and rows",
                    "इंटरएक्टिव टेबल ग्रिड चयनकर्ता और कॉलम व पंक्तियों को निर्दिष्ट करने वाला इन्सर्ट टेबल संवाद बॉक्स",
                    "ઇન્ટરેક્ટિવ ગ્રીડ સિલેક્ટર અને સંખ્યા આપીને ટેબલ બનાવવાનું Insert Table ડાયલોગ બોક્સ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Anatomy of Word Table Structures", "4. वर्ड तालिका संरचना की शारीरिक रचना", "4. ટેબલના મુખ્ય ભાગો અને બંધારણ"),
                content = LocalizedText(
                    "A Word table consists of several structural landmarks: The Table Move Handle (four-headed arrow at top-left) selects the entire table and allows dragging; The Table Resize Handle (small hollow square at bottom-right) scales all rows and columns proportionally; The Header Row defines column titles; Gridlines display non-printing boundaries; and End-of-Cell markers appear when Show/Hide (¶) is active.",
                    "वर्ड टेबल के मुख्य भाग: टेबल मूव हैंडल (ऊपरी-बाएं चार-तीर आइकन) पूरी टेबल चुनता है और घुमाता है; टेबल रिसाइज़ हैंडल (निचले-दाएं छोटा वर्ग) टेबल का आकार बदलता है; हेडर रो शीर्षकों को परिभाषित करती है; और ग्रिडलाइन प्रिंट न होने वाली सीमाएँ दिखाती हैं।",
                    "ટેબલના મુખ્ય અંગો: ઉપર ડાબી બાજુનું Table Move Handle આખું ટેબલ સિલેક્ટ કરે છે; નીચે જમણી બાજુનું Table Resize Handle ટેબલ નાનું-મોટું કરે છે; હેડર રો ટાઈટલ દર્શાવે છે અને ગ્રીડલાઇન્સ સેલની સરહદો બતાવે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Tab key moves cursor forward to the next cell; Shift + Tab moves backward.", "Tab कुंजी अगले सेल में ले जाती है; Shift + Tab पिछले सेल में ले जाती है।", "Tab કી આગળના સેલમાં લઈ જાય છે; Shift + Tab પાછલા સેલમાં લઈ જાય છે."),
                    LocalizedText("Pressing Tab in the very last cell automatically appends a new empty row.", "अंतिम सेल में Tab दबाने से स्वतः एक नई खाली पंक्ति जुड़ जाती है।", "છેલ્લા સેલમાં Tab દબાવતાં જ આપમેળે નવી ખાલી હરોળ ઉમેરાઈ જાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t1_table_structures_example.jpg",
                imageCaption = LocalizedText(
                    "Comprehensive diagram of Word table structure showing move handle, resize handle, and cell anatomy",
                    "वर्ड टेबल संरचना का व्यापक आरेख: मूव हैंडल, रिसाइज़ हैंडल और सेल घटक",
                    "ટેબલ સ્ટ્રક્ચરનું સંપૂર્ણ આકૃતિ: મૂવ હેન્ડલ, રીસાઇઝ હેન્ડલ અને વિવિધ સેલ પાર્ટ્સ"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Type Delimited Text", "सीमांकित टेक्स्ट टाइप करें", "ડીલીમીટર વાળું લખાણ લખો"), LocalizedText("Type 4 lines of student records separated by commas (e.g. Roll, Name, Trade, Marks).", "कॉमा से अलग किए गए 4 छात्रों के रिकॉर्ड टाइप करें।", "કોમાથી છૂટા પાડેલા ૪ વિદ્યાર્થીઓના રેકોર્ડ ટાઈપ કરો.")),
            PracticalProcedureStep(2, LocalizedText("Convert Text to Table", "टेक्स्ट को टेबल में बदलें", "લખાણને ટેબલમાં ફેરવો"), LocalizedText("Select all 4 lines, go to Insert > Table > Convert Text to Table. Verify Number of Columns is 4, delimiter is Commas, and click OK.", "टेक्स्ट चुनें, Insert > Table > Convert Text to Table पर क्लिक करें और OK दबाएं।", "લખાણ સિલેક્ટ કરી Insert > Table > Convert Text to Table આપી OK આપો.")),
            PracticalProcedureStep(3, LocalizedText("Create a Table via Dialog", "डायलॉग से टेबल बनाएं", "ડાયલોગથી નવું ટેબલ બનાવો"), LocalizedText("Place cursor below, go to Insert > Table > Insert Table. Enter 5 columns and 4 rows, select AutoFit to Window, and click OK.", "Insert > Table > Insert Table चुनें, 5 कॉलम और 4 पंक्तियाँ दर्ज करें और OK दबाएं।", "Insert > Table > Insert Table માં ૫ કોલમ અને ૪ રો આપી OK ક્લિક કરો.")),
            PracticalProcedureStep(4, LocalizedText("Convert Table back to Text", "टेबल को वापस टेक्स्ट में बदलें", "ટેબલમાંથી ફરી લખાણ બનાવો"), LocalizedText("Select the first table, navigate to Table Tools Layout > Convert to Text > choose Tabs > click OK. Verify borders vanish while text remains aligned.", "पहली टेबल चुनें, Layout > Convert to Text > Tabs चुनकर OK दबाएं।", "પહેલું ટેબલ સિલેક્ટ કરી Layout > Convert to Text માં Tabs સિલેક્ટ કરી OK આપો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch9/ch9_t1_create_tables_summary.jpg",
        imageCaption = LocalizedText(
            "Create Tables Summary: Insert Table Grid, Text-to-Table Delimiters, and Table-to-Text Conversion",
            "टेबल निर्माण सारांश: इन्सर्ट टेबल ग्रिड, टेक्स्ट-टू-टेबल विभाजक और टेबल-टू-टेक्स्ट रूपांतरण",
            "ટેબલ નિર્માણ સારાંશ: ઇન્સર્ટ ટેબલ ગ્રીડ, ટેક્સ્ટ-ટુ-ટેબલ ડીલીમીટર અને ટેબલ-ટુ-ટેક્સ્ટ રૂપાંતરણ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Table Creation & Delimiter Observation", "टेबल निर्माण और सीमांकक अवलोकन", "ટેબલ નિર્માણ અને ડીલીમીટર અવલોકન"),
            headers = listOf(
                LocalizedText("Delimited Input", "इनपुट टेक्स्ट", "ઇનપુટ ટેક્સ્ટ"),
                LocalizedText("Delimiter Used", "प्रयुक्त विभाजक", "વપરાયેલ ડીલીમીટર"),
                LocalizedText("Detected Columns", "पहचाने गए कॉलम", "ગણતરી કરેલ કોલમ"),
                LocalizedText("Output Result", "परिणाम", "પરિણામ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("101, Rahul, COPA, 88%", "101, Rahul, COPA, 88%", "101, Rahul, COPA, 88%"),
                    LocalizedText("Comma (,)", "कॉमा (,)", "કોમા (,)"),
                    LocalizedText("4 Columns", "4 कॉलम", "૪ કોલમ"),
                    LocalizedText("Structured 4-column row", "4-कॉलम संरचित पंक्ति", "૪ કોલમની વ્યવસ્થિત હરોળ")
                ),
                listOf(
                    LocalizedText("Item1 → Qty10 → Rs500", "Item1 → Qty10 → Rs500", "Item1 → Qty10 → Rs500"),
                    LocalizedText("Tab Key (→)", "टैब कुंजी (→)", "ટેબ કી (→)"),
                    LocalizedText("3 Columns", "3 कॉलम", "૩ કોલમ"),
                    LocalizedText("Tabular invoice row", "चालान पंक्ति", "ઇન્વોઇસ જેવી ૩ કોલમ")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Ensure every data line has the exact same count of commas or tabs before converting.", "रूपांतरण से पहले प्रत्येक पंक्ति में समान संख्या में कॉमा सुनिश्चित करें।", "લખાણને ટેબલમાં ફેરવતાં પહેલાં દરેક લાઈનમાં સરખા કોમા છે કે નહીં તે ચકાસો."),
            LocalizedText("Never use spaces as delimiters because word lengths vary and create ragged columns.", "विभाजक के रूप में स्पेस का उपयोग न करें क्योंकि यह कॉलम बिगाड़ देता है।", "સ્પેસનો ડીલીમીટર તરીકે ઉપયોગ ન કરવો કારણ કે તેનાથી કોલમ આડીઅવળી થઈ જશે.")
        ),
        result = LocalizedText(
            "Successfully mastered creating Word tables of custom dimensions, converting comma-separated text into tables, and extracting table data back into plain tabbed text.",
            "वर्ड टेबल बनाने, कॉमा-अलग टेक्स्ट को टेबल में बदलने और टेबल डेटा को पुनः टेक्स्ट में निकालने का अभ्यास सफलतापूर्वक पूर्ण हुआ।",
            "કસ્ટમ સાઇઝનું ટેબલ બનાવવાની, કોમા વાળા લખાણને ટેબલમાં ફેરવવાની અને ટેબલમાંથી ફરી સામાન્ય લખાણ મેળવવાની પ્રેક્ટિસ સફળતાપૂર્વક પૂર્ણ થઈ."
        ),
        importantPoints = listOf(
            LocalizedText("Shortcut Alt + N, T, V triggers Convert Text to Table directly.", "शॉर्टकट Alt + N, T, V सीधे कन्वर्ट टेक्स्ट टू टेबल खोलता है।", "શોર્ટકટ Alt + N, T, V સીધું કન્વર્ટ ટેક્સ્ટ ટુ ટેબલ ખોલે છે."),
            LocalizedText("Pressing Tab in the bottom-right cell automatically creates an additional row.", "अंतिम सेल में Tab दबाने से स्वतः एक नई पंक्ति बन जाती है।", "છેલ્લા સેલમાં Tab દબાવવાથી આપોઆપ નવી હરોળ ઉમેરાય છે.")
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the keyboard shortcut to move to the previous cell in a table?", "टेबल में पिछले सेल में जाने के लिए शॉर्टकट क्या है?", "ટેબલમાં પાછલા સેલમાં જવા માટે કયો શોર્ટકટ વપરાય છે?"), LocalizedText("Shift + Tab moves the cursor to the previous cell.", "Shift + Tab कर्सर को पिछले सेल में ले जाता है।", "Shift + Tab કર્સરને આગળના (પાછલા) સેલમાં લઈ જાય છે.")),
            PracticalVivaQuestion(2, LocalizedText("Which dialog converts a CSV file text into a Word table?", "CSV फ़ाइल टेक्स्ट को वर्ड टेबल में कौन सा संवाद बदलता है?", "CSV ફાઈલના લખાણને ટેબલમાં કયું ડાયલોગ ફેરવે છે?"), LocalizedText("Convert Text to Table dialog box (Insert > Table > Convert Text to Table).", "कन्वर्ट टेक्स्ट टू टेबल संवाद बॉक्स।", "Convert Text to Table ડાયલોગ બોક્સ.")),
            PracticalVivaQuestion(3, LocalizedText("What does the Table Move Handle at the top-left do?", "ऊपरी-बाएं स्थित टेबल मूव हैंडल क्या करता है?", "ઉપર ડાબી બાજુનું Table Move Handle શું કામ કરે છે?"), LocalizedText("It selects the entire table with one click and allows dragging it to any page location.", "यह पूरी टेबल को चुनता है और उसे स्थानांतरित करने की अनुमति देता है।", "તે એક ક્લિકથી આખું ટેબલ સિલેક્ટ કરે છે અને તેને ગમે ત્યાં ખસેડવા દે છે."))
        )
    )

    // =========================================================================
    // TOPIC 2: Modify Tables
    // =========================================================================
    private val topic2 = PracticalTopic(
        id = 2,
        topicNumber = "9.2",
        title = LocalizedText(
            "Modify Tables",
            "तालिकाओं को संशोधित करना (Modify Tables)",
            "ટેબલમાં ફેરફાર કરવો (Modify Tables)"
        ),
        shortDescription = LocalizedText(
            "Sort table data across multiple levels; configure internal cell margins and cell spacing; merge and split cells; resize rows and columns; split tables; configure repeating header rows.",
            "कई स्तरों पर टेबल डेटा सॉर्ट करें; आंतरिक सेल मार्जिन और सेल स्पेसिंग कॉन्फ़िगर करें; सेल मर्ज और स्प्लिट करें; पंक्तियों और स्तंभों का आकार बदलें; टेबल विभाजित करें; शीर्ष लेख पंक्तियों को दोहराएं।",
            "મલ્ટીપલ લેવલ પર ટેબલ ડેટા સોર્ટ કરો; સેલ માર્જિન અને સેલ સ્પેસિંગ સેટ કરો; સેલ મર્જ અને સ્પ્લિટ કરો; હરોળ-કોલમની સાઇઝ બદલો; ટેબલ વિભાજિત કરો; હેડર રો દરેક પેજ પર રિપીટ કરો."
        ),
        aim = LocalizedText(
            "To master modifying, formatting, and restructuring Microsoft Word tables including sorting, cell margins, merging/splitting, auto-resizing, splitting tables, and repeating headers across multi-page documents.",
            "वर्ड तालिकाओं को संशोधित करने, डेटा सॉर्ट करने, सेल मार्जिन सेट करने, मर्ज/स्प्लिट करने, टेबल विभाजित करने और बहु-पृष्ठ दस्तावेज़ों में हेडर पंक्तियों को दोहराने में महारत हासिल करना।",
            "વર્ડ ટેબલમાં ડેટા સોર્ટ કરવો, સેલ માર્જિન-સ્પેસિંગ સેટ કરવું, સેલ મર્જ/સ્પ્લિટ કરવા, હરોળ-કોલમ રીસાઇઝ કરવા, ટેબલ વિભાજિત કરવું અને દરેક પાના પર હેડર રિપીટ કરવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Sort table records alphabetically, numerically, or chronologically up to 3 levels.", "3 स्तरों तक वर्णानुक्रम, संख्यात्मक या कालानुक्रमिक रूप से डेटा सॉर्ट करना।", "ટેબલ ડેટાને નામ, નંબર કે તારીખ મુજબ ૩ લેવલ સુધી સોર્ટ કરવો."),
            LocalizedText("Configure custom cell padding margins and inter-cell spacing via Table Options.", "टेबल ऑप्शंस के माध्यम से सेल मार्जिन और सेल स्पेसिंग सेट करना।", "સેલની અંદરનું માર્જિન અને સેલ વચ્ચેની ખાલી જગ્યા (સ્પેસિંગ) સેટ કરવી."),
            LocalizedText("Execute Merge Cells for banner headings and Split Cells for nested divisions.", "बैनर शीर्षकों के लिए मर्ज और उप-विभाजनों के लिए स्प्लिट सेल करना।", "ટાઇટલ બેનર માટે મર્જ અને પેટા-વિભાગો માટે સ્પ્લિટ સેલ વાપરવું."),
            LocalizedText("Resize dimensions using AutoFit (Contents, Window, Fixed Width) and Distribute tools.", "ऑटो-फ़िट और डिस्ट्रीब्यूट टूल का उपयोग करके पंक्तियों और स्तंभों का आकार बदलना।", "AutoFit અને Distribute ટૂલ્સ વડે હરોળ-કોલમ સરખા ભાગે વહેંચવા."),
            LocalizedText("Split a table into two independent sections using Ctrl + Shift + Enter.", "Ctrl + Shift + Enter का उपयोग करके टेबल को दो भागों में विभाजित करना।", "Ctrl + Shift + Enter થી ટેબલને વચ્ચેથી બે અલગ ટેબલમાં વિભાજિત કરવું."),
            LocalizedText("Enable 'Repeat as header row at the top of each page' for multi-page documents.", "बहु-पृष्ठ तालिकाओं के लिए प्रत्येक पृष्ठ पर हेडर पंक्ति दोहराना सक्षम करना।", "લાંબા ટેબલમાં દરેક પાના પર હેડર આપોઆપ રિપીટ કરવાનું સેટ કરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("A practice multi-page document with student examination score tables", "छात्र परीक्षा स्कोर टेबल वाला बहु-पृष्ठ अभ्यास दस्तावेज़", "પરીક્ષા ગુણ અને લાંબા ટેબલ ધરાવતું પ્રેક્ટિસ ડોક્યુમેન્ટ")
        ),
        introduction = LocalizedText(
            "Creating a table is only the first step; professional reports require ongoing table modification. Operators must sort student lists by ranks or names, create unified header banners by merging cells, fine-tune internal cell padding margins for readability, resize columns to eliminate wasted space, divide large tables at logical chapter breaks, and ensure table headers repeat automatically across printed multi-page reports.",
            "टेबल बनाना केवल पहला कदम है; पेशेवर रिपोर्टों के लिए टेबल में निरंतर संशोधन की आवश्यकता होती है। छात्रों की सूची को रैंक या नाम से सॉर्ट करना, सेल को मर्ज करके हेडर बनाना, सेल मार्जिन सेट करना, और बहु-पृष्ठ रिपोर्टों में हेडर को स्वचालित रूप से दोहराना आवश्यक कौशल हैं।",
            "ટેબલ બનાવ્યા પછી તેમાં જરૂરિયાત મુજબ ફેરફાર કરવા પડે છે. વિદ્યાર્થીઓનું મેરિટ લિસ્ટ સોર્ટ કરવું, સેલ મર્જ કરીને ટાઇટલ બનાવવું, સેલ માર્જિન સેટ કરવું અને લાંબા ટેબલમાં દરેક પાના પર હેડર રિપીટ કરવું ખૂબ મહત્વનું છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Sort Table Data", "1. तालिका डेटा को सॉर्ट करना", "1. ટેબલ ડેટા સોર્ટ કરવો"),
                content = LocalizedText(
                    "To sort table records, place cursor in the table, go to Table Tools Layout tab > Data group > Sort. The dialog allows up to 3 sorting tiers (Sort by, Then by, Then by). Select the column name, data type (Text, Number, or Date), and order (Ascending or Descending). Crucially, ensure '(•) Header row' is selected under 'My list has' to protect the title row from being alphabetized into the data records.",
                    "डेटा सॉर्ट करने के लिए Table Tools Layout > Data > Sort पर जाएं। डायलॉग में 3 स्तरों तक सॉर्टिंग विकल्प मिलते हैं। कॉलम का नाम, डेटा प्रकार (टेक्स्ट, संख्या या तिथि) और क्रम (आरोही/अवरोही) चुनें। सुनिश्चित करें कि '(•) Header row' चयनित है ताकि शीर्षक पंक्ति सुरक्षित रहे।",
                    "ડેટા સોર્ટ કરવા Table Tools Layout > Data > Sort માં જાઓ. તેમાં ૩ લેવલ સુધી સોર્ટિંગ થઈ શકે છે (દા.ત. પહેલા Marks પછી Name). ડેટા ટાઈપ અને Ascending/Descending પસંદ કરો. My list has માં Header row સિલેક્ટ રાખવું જેથી હેડિંગ આડુંઅવળું ન થાય."
                ),
                bulletPoints = listOf(
                    LocalizedText("Number sorting arranges 98 before 88 in Descending order accurately.", "नंबर सॉर्टिंग अवरोही क्रम में 98 को 88 से पहले सही ढंग से रखती है।", "નંબર સોર્ટિંગથી ૯૮ ટકા પહેલા અને ૮૮ ટકા પછી ગોઠવાશે."),
                    LocalizedText("Multi-level sorting resolves tied scores by using alphabetical names as secondary sort.", "मल्टी-लेवल सॉर्टिंग समान अंकों पर छात्र के नाम से टाई-ब्रेकर हल करती है।", "જો બે વિદ્યાર્થીના માર્ક્સ સરખા હોય તો નામની એબીસીડી મુજબ સોર્ટિંગ થશે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t2_sort_table_data.jpg",
                imageCaption = LocalizedText(
                    "Sort dialog box configuring 3-level sorting (Number, Text) and Header row protection",
                    "सॉर्ट संवाद बॉक्स: 3-स्तरीय सॉर्टिंग (संख्या, टेक्स्ट) और हेडर पंक्ति सुरक्षा",
                    "Sort ડાયલોગ બોક્સ જેમાં ૩-લેવલ સોર્ટિંગ અને હેડર રો સુરક્ષા દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Configure Cell Margins and Spacing", "2. सेल मार्जिन और स्पेसिंग कॉन्फ़िगर करना", "2. સેલ માર્જિન અને સેલ સ્પેસિંગ સેટ કરવું"),
                content = LocalizedText(
                    "Navigate to Table Tools Layout tab > Alignment group > Cell Margins. The Table Options dialog controls two vital parameters: 1. Default cell margins: Adjusts internal padding (Top, Bottom, Left, Right) between cell borders and text; 2. Cell spacing: Check 'Allow spacing between cells' and specify a measurement (e.g. 0.2 cm) to introduce visible physical gaps between neighboring cells, producing modern tile-like layouts.",
                    "Layout > Alignment > Cell Margins पर जाएं। टेबल ऑप्शंस में दो सेटिंग्स हैं: 1. डिफ़ॉल्ट सेल मार्जिन: बॉर्डर और टेक्स्ट के बीच की आंतरिक दूरी; 2. सेल स्पेसिंग: 'Allow spacing between cells' चेक करें और मान दर्ज करें जिससे सेल के बीच खाली जगह दिखाई देती है।",
                    "Layout > Alignment > Cell Margins માં જાઓ. તેમાં બે સેટિંગ્સ છે: ૧. Cell Margins: સેલની બોર્ડર અને લખાણ વચ્ચેની અંદરની જગ્યા; ૨. Cell Spacing: સેલ્સની વચ્ચે અલગ ખાલી જગ્યા મૂકવી જેથી દરેક સેલ છૂટો ટાઇલ જેવો દેખાય."
                ),
                bulletPoints = listOf(
                    LocalizedText("Increasing margins prevents text from touching cell border lines unprofessionally.", "मार्जिन बढ़ाने से टेक्स्ट सेल की बॉर्डर से चिपकता नहीं है।", "માર્જિન વધારવાથી લખાણ બોર્ડર સાથે ચોંટતું નથી અને વાંચવામાં સરળ રહે છે."),
                    LocalizedText("Cell spacing creates decorative modular card aesthetics for summaries.", "सेल स्पेसिंग सारांश के लिए सुंदर कार्ड जैसा लेआउट बनाती है।", "સેલ સ્પેસિંગથી આધુનિક કાર્ડ જેવો સુંદર લુક મળે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t2_cell_margins_spacing.jpg",
                imageCaption = LocalizedText(
                    "Table Options dialog configuring internal cell margins and inter-cell spacing values",
                    "टेबल ऑप्शंस संवाद बॉक्स: आंतरिक सेल मार्जिन और सेल स्पेसिंग मान कॉन्फ़िगर करना",
                    "Table Options ડાયલોગ બોક્સ જેમાં આંતરિક માર્જિન અને સેલ સ્પેસિંગ સેટ કરેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Merge and Split Cells", "3. सेल को मर्ज और स्प्लिट करना", "3. સેલ મર્જ અને સ્પ્લિટ કરવા"),
                content = LocalizedText(
                    "Merge Cells combines two or more highlighted cells into a single unified cell (ideal for report titles spanning multiple columns). To merge, select the cells and click Layout > Merge Cells. Split Cells divides a single cell into multiple sub-columns and sub-rows. Click Layout > Split Cells, enter target columns and rows in the dialog, and click OK.",
                    "मर्ज सेल दो या अधिक चयनित सेल को मिलाकर एक सेल बनाता है (शीर्षक बैनर के लिए उपयुक्त)। स्प्लिट सेल एक सेल को कई उप-कॉलम और पंक्तियों में विभाजित करता है। Layout > Split Cells पर क्लिक करें और संख्या दर्ज करें।",
                    "Merge Cells બે કે તેથી વધુ સેલને જોડીને એક મોટો સેલ બનાવે છે (ટાઇટલ બેનર માટે ઉત્તમ). Split Cells એક જ સેલના ભાગ પાડીને અંદર વધુ કોલમ કે હરોળ બનાવે છે. Layout > Split Cells માં જઈ સંખ્યા આપવી."
                ),
                bulletPoints = listOf(
                    LocalizedText("Merged cells preserve all text from individual cells, separated by paragraph breaks.", "मर्ज किए गए सेल सभी टेक्स्ट को पैराग्राફ ब्रेक के साथ सुरक्षित रखते हैं।", "મર્જ કરવાથી અંદરનું લખાણ ડિલીટ થતું નથી પણ એકસાથે ભેગું થઈ જાય છે."),
                    LocalizedText("Splitting cells allows creating complex schedules with theory/practical sub-columns.", "सेल स्प्लिट करने से थ्योरी/प्रैक्टिकल जैसे उप-कॉलम बनाना आसान होता है।", "સ્પ્લિટ સેલથી થિયરી અને પ્રેક્ટિકલ જેવા પેટા-ખાના સરળતાથી બનાવી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t2_merge_split_cells.jpg",
                imageCaption = LocalizedText(
                    "Demonstration of Merging cells for unified title banners and Splitting cells into sub-columns",
                    "शीर्षक बैनर के लिए सेल को मर्ज करने और उप-कॉलम में स्प्लिट करने का प्रदर्शन",
                    "ટાઇટલ માટે સેલ મર્જ કરવાનું અને પેટા-કોલમ માટે સેલ સ્પ્લિટ કરવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Resize Tables, Rows, and Columns", "4. पंक्तियों और स्तंभों का आकार बदलना", "4. હરોળ અને કોલમની સાઇઝ બદલવી"),
                content = LocalizedText(
                    "Word offers multiple resizing controls: 1. AutoFit dropdown (Layout tab): AutoFit to Contents wraps column width tightly around cell contents; AutoFit to Window expands the table across margin limits; Fixed Column Width locks widths; 2. Height & Width Spinners: Set exact cm/inch dimensions; 3. Distribute Rows / Distribute Columns: Equalizes heights and widths evenly; 4. Mouse Resizing: Drag column/row gridlines directly.",
                    "पंक्तियों और स्तंभों का आकार बदलने के तरीके: 1. AutoFit: Contents (सामग्री के अनुसार), Window (मार्जिन के अनुसार); 2. Height & Width स्पिनर से सटीक माप सेट करें; 3. Distribute Rows/Columns: सभी चुनी गई पंक्तियों/कॉलम को समान आकार देता है; 4. माउस से ग्रिडलाइन खींचें।",
                    "હરોળ-કોલમની સાઇઝ બદલવાની રીતો: ૧. AutoFit: Contents મુજબ અથવા Window મુજબ પહોળાઈ ગોઠવવી; ૨. ચોક્કસ માપ આપવા Height અને Width બોક્સ વાપરવા; ૩. Distribute Rows/Columns થી બધી કોલમ સરખી પહોળી કરવી; ૪. માઉસથી બોર્ડર પકડીને ખેંચવી."
                ),
                bulletPoints = listOf(
                    LocalizedText("Distribute Columns prevents uneven ragged columns with a single click.", "डिस्ट्रीब्यूट कॉलम एक क्लिक में असमान कॉलम को एक समान बना देता है।", "Distribute Columns એક ક્લિકમાં બધી કોલમની પહોળાઈ એકસરખી કરી દે છે."),
                    LocalizedText("Dragging the Table Resize Handle (bottom-right) scales the entire table proportionally.", "टेबल रिसाइज़ हैंडल को खींचने से पूरी टेबल का आकार बदलता है।", "નીચે જમણી બાજુના હેન્ડલથી આખું ટેબલ પ્રમાણસર મોટું-નાનું થાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t2_resize_rows_cols.jpg",
                imageCaption = LocalizedText(
                    "Table dimension controls showing AutoFit options, dimension spinners, and Distribute tools",
                    "तालिका आयाम नियंत्रण: ऑटो-फ़िट विकल्प, माप स्पिनर और डिस्ट्रीब्यूट टूल",
                    "AutoFit વિકલ્પો, હાઈટ-વિડ્થ સ્પિનર અને Distribute ટૂલ્સ દર્શાવતું કંટ્રોલ પેનલ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("5. Split Tables", "5. तालिका को विभाजित करना", "5. ટેબલને વચ્ચેથી વિભાજિત કરવું"),
                content = LocalizedText(
                    "To divide one table into two separate tables at a specific row, place cursor in the row that should become the first row of the second table. Press shortcut Ctrl + Shift + Enter, or navigate to Table Tools Layout tab > Merge group > Split Table. Word introduces an editable blank paragraph line between the two independent tables, allowing insertion of text or headings.",
                    "टेबल को दो भागों में विभाजित करने के लिए उस पंक्ति में कर्सर रखें जो नई टेबल की पहली पंक्ति बनेगी। শর্ટકટ Ctrl + Shift + Enter दबाएं या Layout > Split Table पर जाएं। दोनों तालिकाओं के बीच एक खाली संपादन योग्य पैराग्राफ बन जाता है।",
                    "ટેબલને વચ્ચેથી બે ભાગમાં વહેંચવા માટે જે લાઈનથી નવું ટેબલ શરૂ કરવું હોય ત્યાં કર્સર મૂકો. શોર્ટકટ Ctrl + Shift + Enter દબાવો અથવા Layout > Split Table આપો. બંને ટેબલ વચ્ચે લખાણ લખવા માટે નવી ખાલી લાઇન આવી જશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Shortcut Ctrl + Shift + Enter splits the table instantly without opening menus.", "शॉर्टकट Ctrl + Shift + Enter बिना मेनू खोले तुरंत टेबल विभाजित करता है।", "Ctrl + Shift + Enter શોર્ટકટથી મેનૂમાં ગયા વગર સીધું ટેબલ વિભાજિત થાય છે."),
                    LocalizedText("To re-join the tables, simply delete the blank paragraph mark (¶) between them.", "तालिकाओं को पुनः जोड़ने के लिए उनके बीच का खाली पैराग्राफ हटा दें।", "ફરી બંને ટેબલ ભેગા કરવા વચ્ચેની ખાલી લાઈન ડિલીટ કરી નાખો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t2_split_tables.jpg",
                imageCaption = LocalizedText(
                    "Splitting a table into two independent sections using Ctrl+Shift+Enter at cursor position",
                    "कर्सर की स्थिति पर Ctrl+Shift+Enter का उपयोग करके तालिका को दो भागों में विभाजित करना",
                    "Ctrl+Shift+Enter વડે કર્સર પોઝિશન પરથી ટેબલને બે અલગ ટેબલમાં વિભાજિત કરવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("6. Configure a Repeating Row Header", "6. हेडर पंक्ति को प्रत्येक पृष्ठ पर दोहराना", "6. દરેક પાના પર હેડર રો રિપીટ કરવી"),
                content = LocalizedText(
                    "When a table spans across multiple printed pages, readers lose context if column titles disappear on page 2. To repeat headers automatically: Select the header row, go to Table Tools Layout tab > Data group > click 'Repeat Header Rows'. Alternatively, open Table Properties > Row tab > check 'Repeat as header row at the top of each page'. Word automatically regenerates header titles on every subsequent page.",
                    "जब टेबल कई पृष्ठों तक फैलती है, तो हेडर रो दोहराना आवश्यक है: हेडर पंक्ति चुनें, Table Tools Layout > Data > 'Repeat Header Rows' पर क्लिक करें। या Table Properties > Row टैब में 'Repeat as header row at the top of each page' चेक करें। हेडर हर नए पेज पर अपने आप आ जाएगा।",
                    "જ્યારે ટેબલ એક કરતાં વધુ પાનામાં લંબાય ત્યારે દરેક પાના પર ટાઇટલ આવવું જરૂરી છે: હેડર રો સિલેક્ટ કરી Table Tools Layout > Data > Repeat Header Rows પર ક્લિક કરો. દરેક નવા પાનાની ટોચ પર હેડર આપોઆપ છપાઈ જશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Repeated headers update dynamically if text on the first page header is modified.", "पहली पंक्ति में बदलाव करने पर सभी पेजों के हेडर अपने आप अपडेट हो जाते हैं।", "પહેલા પાનાના હેડરમાં સુધારો કરતાં બાકીના બધા પાનાનું હેડર આપોઆપ સુધરી જાય છે."),
                    LocalizedText("Repeated rows cannot be edited directly on page 2; edit on page 1 only.", "पेज 2 पर दोहराए गए हेडर को सीधे संपादित नहीं किया जा सकता; पेज 1 पर ही संपादित करें।", "બીજા પાના પર આવેલા હેડરમાં સીધું લખાણ બદલી શકાતું નથી; પહેલા પાને જ ફેરફાર કરવો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t2_repeating_header_rows.jpg",
                imageCaption = LocalizedText(
                    "Repeat Header Rows tool automatically duplicating column titles on page 2 and beyond",
                    "रिपीट हेडर रो टूल: पेज 2 और उसके बाद स्वचालित रूप से कॉलम शीर्षकों की नकल करना",
                    "Repeat Header Rows ટૂલ વડે પાના ૨ અને તે પછીના તમામ પાના પર આપોઆપ હેડર રિપીટ થવું"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Sort Records by Score", "स्कोर के अनुसार रिकॉर्ड सॉर्ट करें", "ગુણ મુજબ ડેટા સોર્ટ કરો"), LocalizedText("Place cursor in table, go to Layout > Sort. Sort by 'Score', Type: Number, Order: Descending. Verify Header Row is checked and click OK.", "Layout > Sort पर जाएं, 'Score' चुनें, Number, Descending सेट करें और OK दबाएं।", "Layout > Sort માં જઈ Score, Number અને Descending સિલેક્ટ કરી OK આપો.")),
            PracticalProcedureStep(2, LocalizedText("Merge Header Cells", "हेडर सेल मर्ज करें", "હેડર સેલ મર્જ કરો"), LocalizedText("Insert a new top row, select all cells in that row, click Layout > Merge Cells, and type 'ANNUAL EXAM RESULT 2024'.", "शीर्ष पर नई पंक्ति डालें, सभी सेल चुनें, Merge Cells पर क्लिक करें और शीर्षक लिखें।", "સૌથી ઉપર નવી લાઈન ઉમેરી બધા સેલ સિલેક્ટ કરી Merge Cells આપો અને ટાઇટલ લખો.")),
            PracticalProcedureStep(3, LocalizedText("Configure Cell Margins", "सेल मार्जिन सेट करें", "સેલ માર્જિન સેટ કરો"), LocalizedText("Click Layout > Cell Margins. Set Top and Bottom to 0.15 cm, Left and Right to 0.25 cm, and observe internal breathing space.", "Cell Margins पर क्लिक करें, टॉप/बॉटમ 0.15 cm और लेफ्ट/राइट 0.25 cm सेट करें।", "Cell Margins માં જઈ અંદરનું માર્જિન વધારી લખાણને વ્યવસ્થિત છૂટું કરો.")),
            PracticalProcedureStep(4, LocalizedText("Split Table", "टेबल विभाजित करें", "ટેબલ વિભાજિત કરો"), LocalizedText("Place cursor in row 5 and press Ctrl + Shift + Enter. Confirm table divides into two separate tables with an editable line between them.", "पंक्ति 5 में कर्सर रखें और Ctrl + Shift + Enter दबाएं। टेबल दो भागों में बंट जाएगी।", "પાંચમી હરોળમાં કર્સર મૂકી Ctrl + Shift + Enter દબાવો; ટેબલ બે ભાગમાં વહેંચાઈ જશે.")),
            PracticalProcedureStep(5, LocalizedText("Enable Repeating Headers", "रिपीट हेडर सक्षम करें", "રિપીટ હેડર ચાલુ કરો"), LocalizedText("Highlight the column title row, click Layout > Repeat Header Rows, and verify titles appear at the top of page 2 in Print Preview.", "हेडर पंक्ति चुनें, Layout > Repeat Header Rows पर क्लिक करें और पेज 2 पर जांचें।", "હેડર રો સિલેક્ટ કરી Repeat Header Rows આપો અને બીજા પાને તપાસો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch9/ch9_t2_modify_tables_summary.jpg",
        imageCaption = LocalizedText(
            "Modify Tables Summary: Multi-Level Sort, Cell Margins, Merge/Split, AutoFit, and Repeat Header Rows",
            "टेबल संशोधन सारांश: मल्टी-लेवल सॉर्ट, सेल मार्जिन, मर्ज/स्प्लिट, ऑटो-फ़िट और रिपीट हेडर पंक्तियाँ",
            "ટેબલ મોડિફિકેશન સારાંશ: મલ્ટી-લેવલ સોર્ટ, સેલ માર્જિન, મર્જ/સ્પ્લિટ, AutoFit અને રિપીટ હેડર રો"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Table Modification Operations Log", "तालिका संशोधन संचालन लॉग", "ટેબલ મોડિફિકેશન લોગ"),
            headers = listOf(
                LocalizedText("Feature Operation", "संचालन", "ઓપરેશન"),
                LocalizedText("Menu / Shortcut Path", "मेन्यू / शॉर्टकट", "મેનૂ / શોર્ટકટ"),
                LocalizedText("Key Parameter", "मुख्य पैरामीटर", "મુખ્ય પેરામીટર"),
                LocalizedText("Observable Result", "परिणाम", "અવલોકન")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Sort Data", "डेटा सॉर्ट", "ડેટા સોર્ટ"),
                    LocalizedText("Layout > Sort", "Layout > Sort", "Layout > Sort"),
                    LocalizedText("Descending, Number", "अवरोही, संख्या", "Descending, Number"),
                    LocalizedText("Top rankers placed first", "शीर्ष छात्र सबसे ऊपर", "સૌથી વધુ ગુણ વાળા પ્રથમ આવ્યા")
                ),
                listOf(
                    LocalizedText("Split Table", "टेबल विभाजन", "ટેબલ વિભાજન"),
                    LocalizedText("Ctrl + Shift + Enter", "Ctrl + Shift + Enter", "Ctrl + Shift + Enter"),
                    LocalizedText("Cursor at target row", "लक्षित पंक्ति पर कर्सर", "ચોક્કસ હરોળ પર કર્સર"),
                    LocalizedText("2 distinct tables separated by blank line", "2 अलग टेबल बन गईं", "વચ્ચે નવી લાઈન સાથે ૨ અલગ ટેબલ બન્યા")
                ),
                listOf(
                    LocalizedText("Repeat Header", "रिपीट हेडर", "રિપીટ હેડર"),
                    LocalizedText("Layout > Repeat Header Rows", "Layout > Repeat Header Rows", "Layout > Repeat Header Rows"),
                    LocalizedText("Header Row selected", "हेडर पंक्ति चयनित", "હેડર રો સિલેક્ટ"),
                    LocalizedText("Titles regenerate on Page 2 automatically", "पेज 2 पर शीर्षक दिखे", "બીજા પાના પર હેડિંગ આપોઆપ આવ્યું")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Always verify 'My list has: Header row' when sorting so column titles are not scrambled.", "सॉर्ट करते समय हमेशा 'Header row' चेक करें ताकि शीर्षक सुरक्षित रहें।", "સોર્ટિંગ વખતે Header row ટીક રાખવું જેથી ટાઇટલ અંદર ભળી ન જાય."),
            LocalizedText("Do not manually type duplicate header rows on page 2; use Repeat Header Rows.", "पेज 2 पर मैन्युअल रूप से हेडर टाइप न करें; Repeat Header Rows का ही उपयोग करें।", "બીજા પાના પર જાતે ટાઇટલ ટાઈપ ન કરવું; Repeat Header Rows નો જ ઉપયોગ કરવો.")
        ),
        result = LocalizedText(
            "Successfully mastered sorting table records, merging and splitting cells, fine-tuning cell margins, splitting tables into sections, and configuring repeating header rows.",
            "तालिका रिकॉर्ड सॉर्ट करने, सेल मर्ज और स्प्लिट करने, सेल मार्जिन सेट करने, टेबल विभाजित करने और हेडर पंक्तियों को दोहराने का अभ्यास सफलतापूर्वक पूर्ण हुआ।",
            "ટેબલ સોર્ટિંગ, સેલ મર્જ-સ્પ્લિટ, સેલ માર્જિન સેટિંગ્સ, ટેબલ વિભાજન અને રિપીટ હેડર રો નો અભ્યાસ સફળતાપૂર્વક પૂર્ણ થયો."
        ),
        importantPoints = listOf(
            LocalizedText("Shortcut Ctrl + Shift + Enter splits the table horizontally at current row.", "शॉर्टकट Ctrl + Shift + Enter वर्तमान पंक्ति पर टेबल को विभाजित करता है।", "Ctrl + Shift + Enter શોર્ટકટથી ટેબલ વચ્ચેથી વિભાજિત થાય છે."),
            LocalizedText("Distribute Rows and Distribute Columns make cell dimensions uniform instantly.", "डिस्ट्रीब्यूट रोज़ और कॉलम्स सेल के आयामों को तुरंत एक समान बनाते हैं।", "Distribute Rows અને Columns થી સેલની સાઇઝ એક ક્લિકમાં સરખી થાય છે.")
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("Which shortcut key is used to split a table in MS Word?", "एमएस वर्ड में टेबल को विभाजित करने के लिए कौन सा शॉर्टकट है?", "વર્ડમાં ટેબલ વિભાજિત કરવાનો શોર્ટકટ કયો છે?"), LocalizedText("Ctrl + Shift + Enter splits the table at the cursor row.", "Ctrl + Shift + Enter टेबल को विभाजित करता है।", "Ctrl + Shift + Enter કર્સર વાળી લાઈનથી ટેબલને વિભાજિત કરે છે.")),
            PracticalVivaQuestion(2, LocalizedText("Why should we use 'Repeat Header Rows' instead of manual typing?", "मैन्युअल टाइपिंग के बजाय 'Repeat Header Rows' का उपयोग क्यों करना चाहिए?", "જાતે ટાઈપ કરવાને બદલે 'Repeat Header Rows' કેમ વાપરવું જોઈએ?"), LocalizedText("Because if rows are added or deleted on page 1, manually typed headers shift into the middle of the page, whereas Repeat Header Rows dynamically re-anchors to page tops.", "क्योंकि पेज 1 पर बदलाव होने पर मैन्युअल हेडर बीच में खिसक जाता है, जबकि यह टूल शीर्ष पर बना रहता है।", "કારણ કે પહેલા પાને લાઈન ઉમેરાય તો જાતે લખેલું હેડર નીચે સરકી જાય, જ્યારે આ ટૂલ હંમેશા પાનાની ટોચ પર જ રહે છે.")),
            PracticalVivaQuestion(3, LocalizedText("What is the difference between Cell Margins and Cell Spacing?", "सेल मार्जिन और सेल स्पेसिंग में क्या अंतर है?", "સેલ માર્જિન અને સેલ સ્પેસિંગ વચ્ચે શું તફાવત છે?"), LocalizedText("Cell Margin is internal padding between border and text; Cell Spacing is the empty physical gap between adjacent cells.", "मार्जिन बॉर्डर और टेक्स्ट के बीच की दूरी है; स्पेसिंग दो सेलों के बीच की खाली जगह है।", "સેલ માર્જિન અંદરનું પેડિંગ છે જ્યારે સેલ સ્પેસિંગ બે સેલ્સ વચ્ચેની ખાલી જગ્યા છે."))
        )
    )

    // =========================================================================
    // TOPIC 3: Create and Modify Lists
    // =========================================================================
    private val topic3 = PracticalTopic(
        id = 3,
        topicNumber = "9.3",
        title = LocalizedText(
            "Create and Modify Lists",
            "सूचियाँ बनाना और संशोधित करना (Create and Modify Lists)",
            "લિસ્ટ બનાવવું અને સુધારવું (Create and Modify Lists)"
        ),
        shortDescription = LocalizedText(
            "Format paragraphs as numbered and bulleted lists; change bullet characters and number formats; define custom bullets from symbols and pictures; increase/decrease list levels; restart and continue numbering; set starting values.",
            "पैराग्राफ को क्रमांकित और बुलेटेड सूचियों के रूप में स्वरूपित करें; बुलेट वर्ण और संख्या प्रारूप बदलें; प्रतीकों और चित्रों से कस्टम बुलेट परिभाषित करें; सूची स्तर बढ़ाएं/घटाएं; नंबरिंग पुनः आरंभ करें या जारी रखें; प्रारंभिक मान सेट करें।",
            "પેરેગ્રાફને બુલેટ અને નંબર વાળા લિસ્ટમાં ફેરવો; બુલેટ અને નંબરની સ્ટાઇલ બદલો; સિમ્બોલ અને ફોટોમાંથી કસ્ટમ બુલેટ બનાવો; લિસ્ટ લેવલ વધારો-ઘટાડો; નંબરિંગ ફરી શરૂ કે ચાલુ રાખો; ચોક્કસ નંબરથી લિસ્ટ શરૂ કરો."
        ),
        aim = LocalizedText(
            "To master creating, formatting, and customizing bulleted, numbered, and multilevel lists in Microsoft Word, defining custom symbol bullets, managing list indent levels, and controlling numbering sequences.",
            "वर्ड में बुलेटेड, नंबर्ड और मल्टीलेवल सूचियाँ बनाने, कस्टम सिंबल बुलेट परिभाषित करने, इंडेंट स्तर प्रबंधित करने और नंबरिंग अनुक्रम को नियंत्रित करने में महारत हासिल करना।",
            "વર્ડમાં બુલેટ, નંબર અને મલ્ટીલેવલ લિસ્ટ બનાવવાની, કસ્ટમ બુલેટ ઉમેરવાની, ઇન્ડેન્ટ લેવલ કંટ્રોલ કરવાની અને નંબરિંગ સિક્વન્સ સેટ કરવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Format unordered paragraphs with standard bullets and ordered steps with numbers.", "पैराग्राफ को बुलेट और क्रमांकित सूचियों में स्वरूपित करना।", "લખાણને બુલેટ અને ક્રમબદ્ધ નંબરોમાં ફેરવવું."),
            LocalizedText("Change bullet icons and numeric numbering styles (Arabic, Roman, Alphabetic).", "बुलेट आइकन और संख्या प्रारूप (रोमन, वर्णमाला) बदलना।", "બુલેટ અને નંબરની સ્ટાઈલ (રોમન, એબીસીડી) બદલવી."),
            LocalizedText("Define custom bullets using symbols (Wingdings) and image pictures.", "प्रतीकों (Wingdings) और चित्रों से कस्टम बुलेट बनाना।", "સિમ્બોલ્સ અને ફોટો વાપરીને મનપસંદ કસ્ટમ બુલેટ બનાવવું."),
            LocalizedText("Demote and promote list items across up to 9 levels using Tab and Shift + Tab.", "Tab और Shift + Tab का उपयोग करके 9 स्तरों तक सूची स्तर बदलना।", "Tab અને Shift + Tab થી લિસ્ટના પેટા-લેવલ (ઇન્ડેન્ટેશન) સેટ કરવા."),
            LocalizedText("Use right-click context menu to 'Restart at 1' or 'Continue Numbering'.", "'Restart at 1' या 'Continue Numbering' का उपयोग करना।", "નંબરિંગ ફરી ૧ થી શરૂ કરવું કે આગળથી ચાલુ રાખવું તે સેટ કરવું."),
            LocalizedText("Set arbitrary starting numbering values (e.g., starting a list at 50) via Set Numbering Value.", "मनचाही संख्या (जैसे 50) से सूची शुरू करना सेट करना।", "કોઈપણ ચોક્કસ નંબરથી લિસ્ટ શરૂ કરવા Set Numbering Value વાપરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("Keyboard with standard Tab and Shift keys", "मानक कीबोर्ड", "કીબોર્ડ જેમાં Tab અને Shift કી હોય")
        ),
        introduction = LocalizedText(
            "Lists transform dense blocks of text into scannable, digestible outlines. Bulleted lists are used when item sequence does not matter (e.g. required tools or features), whereas numbered lists indicate sequential priority or procedural steps. Word provides powerful multilevel list engines capable of generating hierarchical outlines (1., 1.1, 1.1.1), custom graphic bullets, and flexible sequence controls.",
            "सूचियाँ बड़े पैराग्राफ को आसानी से पढ़े जा सकने वाले बिंदुओं में बदलती हैं। बुलेटेड सूचियों का उपयोग तब किया जाता है जब क्रम महत्वपूर्ण न हो, जबकि क्रमांकित सूचियाँ प्रक्रियात्मक चरणों को दर्शाती हैं। वर्ड 9 स्तरों तक के आउटलाइन और कस्टम बुलेट बनाने की सुविधा देता है।",
            "લિસ્ટ લખાણને વાંચવામાં ખૂબ સરળ અને આકર્ષક બનાવે છે. જ્યારે ક્રમ મહત્વનો ન હોય ત્યારે બુલેટ વપરાય છે અને જ્યારે સ્ટેપ-બાય-સ્ટેપ પ્રક્રિયા હોય ત્યારે નંબર વપરાય છે. વર્ડમાં ૯ લેવલ સુધીનું મલ્ટીલેવલ લિસ્ટ અને કસ્ટમ બુલેટ બનાવી શકાય છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Format Paragraphs as Numbered and Bulleted Lists", "1. पैराग्राफ को बुलेट और क्रमांकित सूचियों में बदलना", "1. લખાણને બુલેટ અને નંબર લિસ્ટમાં ફેરવવું"),
                content = LocalizedText(
                    "To create a bulleted list, highlight paragraphs and click Home tab > Paragraph group > Bullets icon (Ctrl + Shift + L). To create a numbered list, click the Numbering icon. Typing an asterisk (*) or hyphen (-) followed by space automatically starts a bulleted list; typing '1.' followed by space triggers automated numbering via AutoFormat as you type.",
                    "बुलेटेड सूची बनाने के लिए टेक्स्ट चुनें और Home > Paragraph > Bullets (Ctrl + Shift + L) पर क्लिक करें। क्रमांकित सूची के लिए Numbering आइकन पर क्लिक करें। '*' या '-' टाइप करके स्पेस दबाने से स्वतः बुलेट शुरू हो जाती है।",
                    "બુલેટ લિસ્ટ બનાવવા લખાણ સિલેક્ટ કરી Home > Paragraph > Bullets (Ctrl + Shift + L) આપો. નંબર લિસ્ટ માટે Numbering આપો. '*' કે '1.' લખી સ્પેસ આપતાં જ આપોઆપ લિસ્ટ શરૂ થઈ જશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Pressing Enter at the end of a list item automatically creates the next bullet/number.", "Enter दबाने से स्वतः अगला बुलेट या नंबर बन जाता है।", "Enter દબાવવાથી આપોઆપ આગળનો નંબર કે બુલેટ આવી જાય છે."),
                    LocalizedText("Pressing Enter twice on an empty bullet line cleanly exits list formatting.", "खाली बुलेट पर दो बार Enter दबाने से लिस्ट मोड बंद हो जाता है।", "ખાલી લાઈન પર બે વાર Enter દબાવવાથી લિસ્ટ મોડ આપોઆપ પૂરો થઈ જશે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t3_bulleted_numbered_lists.jpg",
                imageCaption = LocalizedText(
                    "Galleries of standard bullet shapes (dots, squares, ticks) and numbering formats (1. 2. 3., A. B. C.)",
                    "मानक बुलेट आकारों (डॉट, वर्ग, टिक) और संख्या प्रारूपों (1. 2. 3., A. B. C.) की गैलरी",
                    "પ્રમાણભૂત બુલેટ આકારો અને નંબરિંગ ફોર્મેટ્સની ગેલેરી"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Change Bullet Characters and Number Formats", "2. बुलेट वर्ण और संख्या प्रारूप बदलना", "2. બુલેટ ચિહ્ન અને નંબરની સ્ટાઇલ બદલવી"),
                content = LocalizedText(
                    "Select an existing list and click the downward arrow beside the Bullets or Numbering button. The library displays recently used styles. For bullets, choose from solid circles, hollow circles, squares, diamonds, checkmarks (✔), or right arrows (➔). For numbers, choose Arabic (1, 2, 3), Roman numerals (I, II, III or i, ii, iii), or letters (A, B, C or a, b, c). Word updates all items in real time.",
                    "मौजूदा सूची चुनें और बुलेट या नंबरिंग बटन के बगल में नीचे तीर पर क्लिक करें। बुलेट के लिए वृत्त, वर्ग, टिक (✔) या तीर (➔) में से चुनें। नंबर के लिए 1, 2, 3, रोमन (I, II, III) या अक्षर (A, B, C) चुनें।",
                    "હયાત લિસ્ટ સિલેક્ટ કરી બુલેટ કે નંબરની બાજુના ડ્રોપડાઉન એરો પર ક્લિક કરો. ત્યાંથી ચેકમર્ક (✔), એરો (➔), રોમન અંકો (I, II, III) કે એબીસીડી (A, B, C) પસંદ કરી લિસ્ટની સ્ટાઇલ તુરંત બદલી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Changing format maintains all existing text without re-typing.", "प्रारूप बदलने पर टेक्स्ट दोबारा टाइप किए बिना अपडेट हो जाता है।", "લખાણ ફરી ટાઈપ કર્યા વગર આખું લિસ્ટ નવી સ્ટાઇલમાં બદલાઈ જાય છે."),
                    LocalizedText("Numbering formats support periods (1.) or closing parentheses (1)).", "नंबर प्रारूप में डॉट (1.) या ब्रैकेट (1)) दोनों समर्थित हैं।", "નંબરોમાં ડોટ (1.) અથવા કૌંસ (1)) વાપરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t3_change_bullet_number_format.jpg",
                imageCaption = LocalizedText(
                    "Converting bulleted task lists into sequential numbered steps with instant live preview",
                    "लाइव पूर्वावलोकन के साथ बुलेटेड सूची को अनुक्रमिक क्रमांकित चरणों में बदलना",
                    "બુલેટ વાળા લિસ્ટને લાઈવ પ્રિવ્યૂ સાથે સ્ટેપ-બાય-સ્ટેપ નંબર લિસ્ટમાં રૂપાંતરિત કરવું"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Define Custom Bullet Characters and Formats", "3. कस्टम बुलेट और प्रारूप परिभाषित करना", "3. મનપસંદ કસ્ટમ બુલેટ બનાવવું"),
                content = LocalizedText(
                    "Click Bullets dropdown > 'Define New Bullet...'. The dialog offers three sources: 1. Symbol...: Select any character from decorative fonts like Wingdings (e.g. checkmark character 252, telephone character 42, pointing finger); 2. Picture...: Import an image file (e.g. company logo) as mini bullet; 3. Font...: Customize font size, bolding, and bullet color independently of the paragraph text.",
                    "Bullets > 'Define New Bullet...' पर क्लिक करें। तीन विकल्प हैं: 1. Symbol: Wingdings फ़ॉन्ट से टिक (252) या टेलीफोन जैसा प्रतीक चुनें; 2. Picture: लोगो या चित्र आयात करें; 3. Font: टेक्स्ट के रंग से अलग बुलेट का रंग और आकार सेट करें।",
                    "Bullets > Define New Bullet પર જાઓ. તેમાં ૩ વિકલ્પો છે: ૧. Symbol: Wingdings માંથી ખરાની નિશાની (✔) કે ટેલિફોન સિલેક્ટ કરવું; ૨. Picture: કંપનીનો લોગો કે ફોટો બુલેટ તરીકે મૂકવો; ૩. Font: બુલેટનો કલર અને સાઇઝ લખાણ કરતાં અલગ રાખવા."
                ),
                bulletPoints = listOf(
                    LocalizedText("Newly defined bullets appear permanently in 'Document Bullets' for quick reuse.", "नए बुलेट त्वरित पुनः उपयोग के लिए 'Document Bullets' में सुरक्षित हो जाते हैं।", "નવા બનાવેલા બુલેટ Document Bullets માં સેવ થઈ જાય છે જેથી ફરી વાપરી શકાય."),
                    LocalizedText("Wingdings character 252 is the standard ISO checkmark icon used across ITI practicals.", "विंगडिंग्स 252 मानक चेकमार्क आइकन है जिसका उपयोग परीक्षाओं में होता है।", "Wingdings માં કેરેક્ટર કોડ ૨૫૨ ખરાની નિશાની (✔) માટેનો સ્ટાન્ડર્ડ કોડ છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t3_define_custom_bullets.jpg",
                imageCaption = LocalizedText(
                    "Define New Bullet dialog using Wingdings symbols, custom picture graphics, and color font styling",
                    "डिफ़ाइन न्यू बुलेट संवाद: विंगडिंग्स प्रतीक, कस्टम चित्र और रंगीन फ़ॉन्ट स्वरूपण",
                    "Define New Bullet ડાયલોગ જેમાં Wingdings સિમ્બોલ્સ, કસ્ટમ પિક્ચર અને કલર સ્ટાઇલ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Increase and Decrease List Levels (Multilevel Lists)", "4. सूची स्तर बढ़ाना और घटाना (मल्टीलेवल सूचियाँ)", "4. લિસ્ટ લેવલ વધારવું અને ઘટાડવું (મલ્ટીલેવલ લિસ્ટ)"),
                content = LocalizedText(
                    "To create hierarchical outlines with sub-topics, use Multilevel Lists (Home tab > Paragraph > Multilevel List). Press Tab (Increase Indent) to demote an item to a sub-level (e.g. moving from Level 1 '1.' to Level 2 '1.1'). Press Shift + Tab (Decrease Indent) to promote an item back to a higher level. Word supports up to 9 nested outline levels with automatic numbering recalculation.",
                    "उप-विषयों के साथ आउटलाइन बनाने के लिए Home > Paragraph > Multilevel List का उपयोग करें। स्तर घटाने (1 से 1.1) के लिए Tab दबाएं। स्तर बढ़ाने (1.1 से 1) के लिए Shift + Tab दबाएं। वर्ड 9 स्तरों तक का समर्थन करता है।",
                    "પેટા-ટોપિક્સ વાળી રૂપરેખા બનાવવા Multilevel List વાપરો. લેવલ અંદર લઈ જવા (૧ માંથી ૧.૧ કરવા) Tab દબાવો. લેવલ બહાર લાવવા (૧.૧ માંથી ૧ કરવા) Shift + Tab દબાવો. વર્ડમાં ૯ લેવલ સુધીનું નેસ્ટેડ લિસ્ટ સપોર્ટ થાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Tab increases indent (demotes level); Shift + Tab decreases indent (promotes level).", "Tab इंडेंट बढ़ाता है; Shift + Tab इंडेंट घटाता है।", "Tab ઇન્ડેન્ટ વધારે છે; Shift + Tab ઇન્ડેન્ટ ઘટાડે છે."),
                    LocalizedText("Multilevel lists integrate directly with Word Headings (Heading 1, Heading 2).", "मल्टीलेवल सूचियाँ सीधे वर्ड हेडिंग्स के साथ एकीकृत होती हैं।", "મલ્ટીલેવલ લિસ્ટ વર્ડના હેડિંગ્સ સાથે સીધું જોડાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t3_multilevel_indentation.jpg",
                imageCaption = LocalizedText(
                    "Multilevel List hierarchy (1., 1.1, 1.1.1) demonstrating Tab and Shift+Tab indent navigation",
                    "मल्टीलेवल सूची पदानुक्रम (1., 1.1, 1.1.1): Tab और Shift+Tab इंडेंट नेविगेशन का प्रदर्शन",
                    "મલ્ટીલેવલ લિસ્ટ હાયરાર્કી જેમાં Tab અને Shift+Tab વડે લેવલ કંટ્રોલ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("5. Restart and Continue List Numbering", "5. नंबरिंग पुनः आरंभ करना और जारी रखना", "5. નંબરિંગ ફરી શરૂ કે ચાલુ રાખવું"),
                content = LocalizedText(
                    "When documents contain separated lists (e.g. Exercise 1 followed by Exercise 2), right-click directly onto the first number of the second list: Select 'Restart at 1' to reset the numbering sequence back to 1. Conversely, if an intermediate explanatory note interrupted a procedure and you want numbering to resume from step 3, select 'Continue Numbering'.",
                    "जब दस्तावेज़ में अलग-अलग सूचियाँ हों, तो दूसरी सूची के नंबर पर राइट-क्लिक करें: नंबरिंग को 1 पर रीसेट करने के लिए 'Restart at 1' चुनें। यदि किसी नोट के बाद नंबरिंग को जारी रखना है, तो 'Continue Numbering' चुनें।",
                    "જ્યારે વચ્ચે લખાણ આવવાથી લિસ્ટ તૂટી જાય ત્યારે નંબર પર રાઈટ-ક્લિક કરો: ફરી ૧ થી શરૂ કરવા 'Restart at 1' પસંદ કરો. જો આગળના નંબરથી જ ચાલુ રાખવું હોય તો 'Continue Numbering' પસંદ કરો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Restart at 1 isolates independent exercises within the same test paper.", "Restart at 1 एक ही पेपर में अलग-अलग अभ्यासों को अलग करता है।", "Restart at 1 વડે પ્રશ્નપત્રમાં નવા વિભાગનું નંબરિંગ ફરી ૧ થી શરૂ કરી શકાય છે."),
                    LocalizedText("Continue Numbering maintains continuous sequential audit steps across notes.", "Continue Numbering बीच में नोट आने पर भी क्रम को बनाए रखता है।", "Continue Numbering વચ્ચે નોંધ કે ફોટો આવે તો પણ નંબરિંગ તૂટવા દેતું નથી.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t3_restart_continue_numbering.jpg",
                imageCaption = LocalizedText(
                    "Right-click context menu demonstrating Restart at 1 and Continue Numbering operations",
                    "राइट-क्लिक संदर्भ मेनू: Restart at 1 और Continue Numbering संचालन का प्रदर्शन",
                    "રાઇટ-ક્લિક મેનૂ જેમાં Restart at 1 અને Continue Numbering દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("6. Set Starting Number Values", "6. प्रारंभिक संख्या मान सेट करना", "6. ચોક્કસ નંબરથી લિસ્ટ શરૂ કરવું"),
                content = LocalizedText(
                    "To start a numbered list at an arbitrary integer (e.g. Question 50 in Part B of an exam paper): Right-click the number > select 'Set Numbering Value...'. In the dialog box, select '(•) Start new list' and enter '50' into the 'Set value to:' spinner. Click OK. The list begins directly at 50, and all subsequent items increment automatically (51, 52, 53).",
                    "किसी मनचाहे नंबर (जैसे परीक्षा पेपर के भाग B में प्रश्न 50) से सूची शुरू करने के लिए: नंबर पर राइट-क्लिक करें > 'Set Numbering Value...' चुनें। डायलॉग में 'Start new list' चुनें और 'Set value to' में 50 दर्ज करें। सूची 50 से शुरू होगी।",
                    "લિસ્ટને કોઈપણ મનપસંદ નંબરથી શરૂ કરવા (દા.ત. સેક્શન B માં પ્રશ્ન ૫૦ થી): નંબર પર રાઈટ-ક્લિક કરી 'Set Numbering Value...' પસંદ કરો. તેમાં Start new list આપી ૫૦ ટાઈપ કરો. લિસ્ટ સીધું ૫૦, ૫૧, ૫૨ થી શરૂ થશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Prevents manual number typing which destroys automated hanging indentation.", "मैन्युअल टाइपिंग से बचाता है जो इंडेंटेशन बिगाड़ देती है।", "હાથેથી નંબર લખવાની જરૂર નથી રહેતી જેથી હેંગિંગ ઇન્ડેન્ટ એકદમ સીધું જળવાય છે."),
                    LocalizedText("Inserting new questions in between automatically renumbers subsequent items.", "बीच में नए प्रश्न डालने पर बाद के नंबर अपने आप अपडेट हो जाते हैं।", "વચ્ચે નવો પ્રશ્ન ઉમેરતાં પાછળના બધા નંબરો આપોઆપ આગળ વધી જાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch9/ch9_t3_set_starting_number_value.jpg",
                imageCaption = LocalizedText(
                    "Set Numbering Value dialog box configuring list to begin directly at number 50",
                    "सेट नंबरिंग वैल्यू संवाद बॉक्स: सूची को सीधे नंबर 50 से शुरू करने के लिए कॉन्फ़िगर करना",
                    "Set Numbering Value ડાયલોગ બોક્સ જેમાં લિસ્ટ સીધું ૫૦ નંબરથી શરૂ કરવાનું સેટ કરેલ છે"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Create Bullet List", "बुलेट सूची बनाएं", "બુલેટ લિસ્ટ બનાવો"), LocalizedText("Type 4 hardware components on separate lines. Select them and click Home > Bullets. Confirm round dots appear.", "4 हार्डवेयर घटक टाइप करें, उन्हें चुनें और Home > Bullets पर क्लिक करें।", "૪ કમ્પ્યુટર પાર્ટ્સ લખી સિલેક્ટ કરો અને Home > Bullets પર ક્લિક કરો.")),
            PracticalProcedureStep(2, LocalizedText("Define Custom Wingdings Bullet", "कस्टम बुलेट परिभाषित करें", "કસ્ટમ બુલેટ બનાવો"), LocalizedText("Click Bullets dropdown > Define New Bullet > Symbol > select Wingdings font > choose checkmark icon (character 252) > click OK.", "Bullets > Define New Bullet > Symbol > Wingdings > चेकमार्क (252) चुनकर OK दबाएं।", "Bullets > Define New Bullet > Symbol > Wingdings માંથી ખરાની નિશાની (૨૫૨) પસંદ કરી OK આપો.")),
            PracticalProcedureStep(3, LocalizedText("Create Multilevel List", "मल्टीलेवल सूची बनाएं", "મલ્ટીલેવલ લિસ્ટ બનાવો"), LocalizedText("Create a numbered list. Place cursor at the second item and press Tab. Observe it indent and change to 'a.' or '1.1'. Press Shift + Tab to restore.", "नंबर्ड लिस्ट में दूसरे आइटम पर Tab दबाएं और देखें कि यह 1.1 बन जाता है। Shift + Tab से वापस लाएं।", "લિસ્ટમાં બીજા મુદ્દા પર Tab દબાવી ૧.૧ બનાવો. Shift + Tab દબાવી પાછું ૧ કરો.")),
            PracticalProcedureStep(4, LocalizedText("Restart and Set Number Value", "नंबर वैल्यू सेट करें", "નંબર વેલ્યૂ સેટ કરો"), LocalizedText("Right-click a numbered item, choose 'Set Numbering Value', set starting value to 100, and click OK. Confirm list begins at 100.", "नंबर पर राइट-क्लिक करें, Set Numbering Value चुनें, 100 सेट करें और पुष्टि करें।", "નંબર પર રાઈટ-ક્લિક કરી Set Numbering Value માં ૧૦૦ લખી લિસ્ટ ૧૦૦ થી શરૂ કરો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch9/ch9_t3_lists_summary.jpg",
        imageCaption = LocalizedText(
            "Word Lists Summary: Custom Bullets, Multilevel Indentation (Tab/Shift+Tab), and Numbering Controls",
            "वर्ड सूची सारांश: कस्टम बुलेट, मल्टीलेवल इंडेंटेशन (Tab/Shift+Tab) और नंबरिंग नियंत्रण",
            "વર્ડ લિસ્ટ સારાંશ: કસ્ટમ બુલેટ્સ, મલ્ટીલેવલ ઇન્ડેન્ટેશન (Tab/Shift+Tab) અને નંબરિંગ કંટ્રોલ્સ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("List Formatting Operations Matrix", "सूची स्वरूपण संचालन मैट्रिक्स", "લિસ્ટ ફોર્મેટિંગ મેટ્રિક્સ"),
            headers = listOf(
                LocalizedText("List Operation", "संचालन", "ઓપરેશન"),
                LocalizedText("Key / Menu Action", "क्रिया", "ક્રિયા"),
                LocalizedText("Indentation Level", "इंडेंट स्तर", "ઇન્ડેન્ટ લેવલ"),
                LocalizedText("Formatting Outcome", "परिणाम", "પરિણામ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Bullet List", "बुलेट सूची", "બુલેટ લિસ્ટ"),
                    LocalizedText("Ctrl + Shift + L", "Ctrl + Shift + L", "Ctrl + Shift + L"),
                    LocalizedText("Level 1 (0.25 inch)", "स्तर 1", "લેવલ ૧"),
                    LocalizedText("Unordered round dots applied", "बुलेट बिंदु लागू", "બુલેટ પોઇન્ટ્સ લાગુ થયા")
                ),
                listOf(
                    LocalizedText("Demote Sub-level", "उप-स्तर घटाएं", "પેટા-લેવલ બનાવવું"),
                    LocalizedText("Tab Key", "Tab कुंजी", "Tab કી"),
                    LocalizedText("Level 2 (0.50 inch)", "स्तर 2", "લેવલ ૨"),
                    LocalizedText("Nested sub-item (1.1 or a.)", "नेस्टेड उप-आइटम", "પેટા-મુદ્દો (૧.૧ અથવા a.) બન્યો")
                ),
                listOf(
                    LocalizedText("Set Number 50", "नंबर 50 सेट करें", "૫૦ નંબર સેટ કરવો"),
                    LocalizedText("Set Numbering Value", "Set Numbering Value", "Set Numbering Value"),
                    LocalizedText("Level 1", "स्तर 1", "લેવલ ૧"),
                    LocalizedText("List begins directly at 50, 51, 52", "सूची 50 से शुरू हुई", "લિસ્ટ સીધું ૫૦, ૫૧, ૫૨ થી શરૂ થયું")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Never type numbers manually (e.g. typing '1. ') without AutoFormat as it misaligns two-digit numbers (10, 11).", "मैन्युअल रूप से नंबर न लिखें क्योंकि यह दो अंकों के नंबर (10, 11) का संरेखण बिगाड़ देता है।", "હાથેથી નંબર ન લખવા કારણ કે બે આંકડાના નંબર (૧૦, ૧૧) આવે ત્યારે અલાઈનમેન્ટ બગડી જાય છે."),
            LocalizedText("Use Shift + Tab to promote list items instead of deleting the number and re-typing.", "नंबर हटाने के बजाय स्तर बदलने के लिए Shift + Tab का उपयोग करें।", "લેવલ બદલવા માટે બેકસ્પેસ કરવાને બદલે Shift + Tab નો જ ઉપયોગ કરવો.")
        ),
        result = LocalizedText(
            "Successfully mastered bulleted and numbered lists, creating custom symbol bullets from Wingdings, navigating multilevel list levels with Tab and Shift+Tab, and setting custom starting numbering values.",
            "बुलेटेड और नंबर्ड सूचियाँ बनाने, विंगडिंग्स से कस्टम बुलेट परिभाषित करने, Tab और Shift+Tab से मल्टीलेवल स्तर बदलने और प्रारंभिक नंबर वैल्यू सेट करने का अभ्यास पूर्ण हुआ।",
            "બુલેટ અને નંબર લિસ્ટ બનાવવાની, Wingdings માંથી કસ્ટમ બુલેટ ઉમેરવાની, Tab અને Shift+Tab વડે મલ્ટીલેવલ લિસ્ટ કંટ્રોલ કરવાની અને ચોક્કસ નંબરથી લિસ્ટ શરૂ કરવાની પ્રેક્ટિસ સફળતાપૂર્વક પૂર્ણ થઈ."
        ),
        importantPoints = listOf(
            LocalizedText("Tab demotes list items; Shift + Tab promotes list items.", "Tab स्तर घटाता है; Shift + Tab स्तर बढ़ाता है।", "Tab લેવલ અંદર લઈ જાય છે; Shift + Tab લેવલ બહાર લાવે છે."),
            LocalizedText("Set Numbering Value allows question papers to start at any arbitrary number.", "Set Numbering Value प्रश्न पत्रों को किसी भी संख्या से शुरू करने की अनुमति देता है।", "Set Numbering Value વડે પ્રશ્નપત્ર ગમે તે નંબરથી શરૂ કરી શકાય છે.")
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("Which key is pressed to demote a list item to a sub-level?", "सूची आइटम को उप-स्तर में ले जाने के लिए कौन सी कुंजी दबाई जाती है?", "લિસ્ટના મુદ્દાને પેટા-લેવલ (અંદર) લઈ જવા કઈ કી દબાવવામાં આવે છે?"), LocalizedText("The Tab key increases indentation and demotes the item to the next sub-level.", "Tab कुंजी इंडेंट बढ़ाकर उप-स्तर में ले जाती है।", "Tab કી ઇન્ડેન્ટ વધારીને પેટા-લેવલ બનાવે છે.")),
            PracticalVivaQuestion(2, LocalizedText("Which font contains decorative symbol bullet characters like checkmarks in Windows?", "विंडोज़ में चेकमार्क जैसे प्रतीकों वाला फ़ॉन्ट कौन सा है?", "વિન્ડોઝમાં ખરાની નિશાની જેવા પ્રતીકો ધરાવતો ફોન્ટ કયો છે?"), LocalizedText("Wingdings and Webdings contain decorative symbols and bullet shapes.", "Wingdings और Webdings में सजावटी प्रतीक होते हैं।", "Wingdings અને Webdings ફોન્ટમાં પ્રતીકો અને બુલેટ ચિહ્નો હોય છે.")),
            PracticalVivaQuestion(3, LocalizedText("How do you start a numbered list at number 25?", "25 नंबर से क्रमांकित सूची कैसे शुरू करें?", "૨૫ નંબરથી લિસ્ટ કેવી રીતે શરૂ કરવું?"), LocalizedText("Right-click the list number > select 'Set Numbering Value...' > enter 25 under 'Set value to' > click OK.", "नंबर पर राइट-क्लिक करें > Set Numbering Value > 25 दर्ज करें > OK।", "નંબર પર રાઈટ-ક્લિક કરી Set Numbering Value માં ૨૫ લખી OK આપો."))
        )
    )
}
