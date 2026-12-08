package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter10Data {

    fun getTopics(): List<PracticalTopic> = listOf(
        topic1,
        topic2
    )

    // =========================================================================
    // TOPIC 1: Create and Manage Reference Elements
    // =========================================================================
    private val topic1 = PracticalTopic(
        id = 1,
        topicNumber = "10.1",
        title = LocalizedText(
            "Create and Manage Reference Elements",
            "संदर्भ तत्व बनाना और प्रबंधित करना (Create and Manage Reference Elements)",
            "સંદર્ભ તત્વો બનાવવા અને સંચાલન કરવું (Create and Manage Reference Elements)"
        ),
        shortDescription = LocalizedText(
            "Insert footnotes and endnotes; configure numbering formats and location properties; create and modify bibliography citation sources; insert dynamic in-text citations.",
            "फ़ुटनोट और एंडनोट सम्मिलित करें; संख्या प्रारूप और स्थान गुण कॉन्फ़िगर करें; ग्रंथ सूची उद्धरण स्रोत बनाएं और संशोधित करें; इन-टेक्स्ट उद्धरण सम्मिलित करें।",
            "ફૂટનોટ અને એન્ડનોટ ઉમેરો; નંબર ફોર્મેટ અને સ્થાન સેટ કરો; બિબ્લિયોગ્રાફી સાયટેશન સોર્સ બનાવો અને સુધારો; ડાયનેમિક ઇન-ટેક્સ્ટ સાયટેશન ઉમેરો."
        ),
        aim = LocalizedText(
            "To learn inserting and managing reference elements in Microsoft Word including footnotes (Ctrl+Alt+F), endnotes (Ctrl+Alt+D), modifying numbering properties, and managing academic citation sources.",
            "वर्ड में फ़ुटनोट (Ctrl+Alt+F), एंडनोट (Ctrl+Alt+D) डालने, नंबरिंग गुणों को संशोधित करने और अकादमिक उद्धरण स्रोतों को प्रबंधित करने की तकनीक सीखना।",
            "વર્ડમાં ફૂટનોટ (Ctrl+Alt+F), એન્ડનોટ (Ctrl+Alt+D) ઉમેરવાની, નંબરિંગ પ્રોપર્ટીઝ બદલવાની અને સાયટેશન સોર્સ મેનેજ કરવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Insert footnotes at the bottom of the current page with automated superscript numbering.", "स्वचालित सुपरस्क्रिप्ट नंबरिंग के साथ पृष्ठ के निचले भाग में फ़ुटनोट डालना।", "પાનાના તળિયે આપમેળે નંબરિંગ સાથે ફૂટનોટ ઉમેરવી."),
            LocalizedText("Insert endnotes at the conclusion of the entire document with Roman numerals.", "रोमन अंकों के साथ दस्तावेज़ के अंत में एंडनोट जोड़ना।", "રોમન અંકો સાથે દસ્તાવેજના છેલ્લે એન્ડનોટ ઉમેરવી."),
            LocalizedText("Modify footnote and endnote properties via the Footnote and Endnote dialog box.", "फ़ुटनोट और एंडनोट संवाद बॉक्स के माध्यम से नंबरिंग प्रारूप और रीस्टार्ट नियम बदलना।", "Footnote and Endnote ડાયલોગમાંથી નંબર ફોર્મેટ અને સેક્શન સેટિંગ્સ બદલવી."),
            LocalizedText("Create academic citation sources (Books, Journals, Websites) in Source Manager.", "सोर्स मैनेजर में अकादमिक उद्धरण स्रोत (पुस्तकें, जर्नल, वेबसाइट) बनाना।", "સોર્સ મેનેજરમાં પુસ્તકો, જર્નલ અને વેબસાઇટ્સના સંદર્ભ સોર્સ ઉમેરવા."),
            LocalizedText("Insert dynamic in-text citations in APA, MLA, and IEEE reference styles.", "APA, MLA और IEEE शैलियों में इन-टेक्स्ट उद्धरण सम्मिलित करना।", "APA, MLA અને IEEE સ્ટાઇલમાં ઇન-ટેક્સ્ટ સાયટેશન ઉમેરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("Practice research paper document requiring source attribution", "शोध पत्र वाला अभ्यास दस्तावेज़", "સંદર્ભો આપવા માટેનું રિસર્ચ પ્રેક્ટિસ ડોક્યુમેન્ટ")
        ),
        introduction = LocalizedText(
            "Professional documentation, technical reports, and government project proposals require proper attribution of information to prevent plagiarism. Word provides a comprehensive References engine. Footnotes provide immediate context or explanations at the bottom of the same page, endnotes assemble sources at the end of the work, and Source Manager tracks bibliographical metadata (authors, titles, years) across documents.",
            "व्यावसायिक रिपोर्टों और शोध पत्रों में सूचना के स्रोतों का सही उल्लेख करना साहित्यिक चोरी (plagiarism) से बचने के लिए आवश्यक है। वर्ड का संदर्भ उपकरण फ़ुटनोट, एंडनोट और उद्धरण प्रबंधन के माध्यम से विश्वसनीय दस्तावेज़ीकरण सुनिश्चित करता है।",
            "પ્રોજેક્ટ રિપોર્ટ અને ટેકનિકલ ડોક્યુમેન્ટમાં સાચી માહિતીના સંદર્ભ આપવા ખૂબ મહત્વના છે. વર્ડમાં ફૂટનોટથી પાનાના તળિયે નોંધ આપી શકાય છે, એન્ડનોટથી ડોક્યુમેન્ટના છેલ્લે સોર્સ આપી શકાય છે અને સાયટેશનથી પુસ્તકોના લેખક-વર્ષ ટાંકી શકાય છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Insert Footnotes", "1. फ़ुटनोट सम्मिलित करना", "1. ફૂટનોટ ઉમેરવી"),
                content = LocalizedText(
                    "Place cursor immediately following the word requiring attribution. Navigate to References tab > Footnotes group > click 'Insert Footnote' or press shortcut Ctrl + Alt + F. Word places a superscript Arabic numeral (¹, ², ³) beside the word and automatically navigates cursor to the bottom of the current page, beneath a 2-inch divider line, where the explanatory note is typed.",
                    "शब्द के तुरंत बाद कर्सर रखें। References > Footnotes > 'Insert Footnote' पर क्लिक करें या Ctrl + Alt + F दबाएं। वर्ड शब्द के पास सुपरस्क्रिप्ट नंबर (¹) डालता है और कर्सर को पृष्ठ के निचले भाग में ले जाता है जहाँ व्याख्या लिखी जाती है।",
                    "જે શબ્દની નોંધ આપવી હોય તેની બાજુમાં કર્સર મૂકો. References > Footnotes > Insert Footnote ક્લિક કરો અથવા Ctrl + Alt + F દબાવો. શબ્દ પાસે નાનો નંબર (¹) આવી જશે અને કર્સર પાનાના તળિયે જશે જ્યાં લખાણ ટાઈપ કરી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Footnote numbers automatically update sequentially if earlier footnotes are added/deleted.", "नए फ़ुटनोट जोड़ने या हटाने पर नंबरिंग स्वतः क्रमबद्ध रूप से अपडेट होती है।", "વચ્ચે નવી ફૂટનોટ ઉમેરાય તો પાછળના બધા નંબરો આપોઆપ બદલાઈ જાય છે."),
                    LocalizedText("Hovering mouse over the in-text superscript number displays the note in a screen tip.", "सुपरस्क्रिप्ट नंबर पर माउस ले जाने से नोट स्क्रीनटिप में दिखाई देता है।", "નંબર પર માઉસ લઈ જતાં જ સ્ક્રીનટિપમાં નીચેની નોંધ વાંચવા મળે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch10/ch10_t1_insert_footnotes.jpg",
                imageCaption = LocalizedText(
                    "Inserting footnotes at the bottom of pages using Ctrl+Alt+F with automatic numbering",
                    "स्वचालित नंबरिंग के साथ Ctrl+Alt+F का उपयोग करके पृष्ठ के निचले भाग में फ़ुटनोट डालना",
                    "Ctrl+Alt+F વડે પાનાના તળિયે આપમેળે નંબરિંગ સાથે ફૂટનોટ ઉમેરવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Insert Endnotes", "2. एंडनोट सम्मिलित करना", "2. એન્ડનોટ ઉમેરવી"),
                content = LocalizedText(
                    "To add comprehensive source references that should not crowd the bottom of every page, place cursor beside the text and click References tab > Insert Endnote, or press shortcut Ctrl + Alt + D. Word formats the reference with lowercase Roman numerals (i, ii, iii) and places the note at the very end of the entire document or section.",
                    "पेज को साफ रखने के लिए दस्तावेज़ के अंत में संदर्भ जोड़ने हेतु References > Insert Endnote चुनें या Ctrl + Alt + D दबाएं। वर्ड छोटे रोमन अंकों (i, ii, iii) का उपयोग करता है और नोट को दस्तावेज़ के बिल्कुल अंत में रखता है।",
                    "દરેક પાનાને બદલે આખા ડોક્યુમેન્ટના છેલ્લે સોર્સ આપવા References > Insert Endnote ક્લિક કરો અથવા Ctrl + Alt + D દબાવો. વર્ડ રોમન અંકો (i, ii, iii) વાપરીને બધી નોંધ આખા ડોક્યુમેન્ટના અંતે મૂકે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Endnotes collect all source citations in one clean appendix at document end.", "एंडनोट सभी स्रोतों को दस्तावेज़ के अंत में एक परिशिष्ट में एकत्र करता है।", "એન્ડનોટ બધા સંદર્ભોને ડોક્યુમેન્ટના છેલ્લે એક સાથે ગોઠવે છે."),
                    LocalizedText("Shortcut Ctrl + Alt + D navigates directly to the endnote section.", "शॉर्टकट Ctrl + Alt + D सीधे एंडनोट अनुभाग में ले जाता है।", "Ctrl + શોર્ટકટ સીધો એન્ડનોટ સેક્શનમાં લઈ જાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch10/ch10_t1_insert_endnotes.jpg",
                imageCaption = LocalizedText(
                    "Inserting endnotes at the conclusion of the document using Ctrl+Alt+D with Roman numerals",
                    "रोमन अंकों के साथ Ctrl+Alt+D का उपयोग करके दस्तावेज़ के अंत में एंडनोट जोड़ना",
                    "Ctrl+Alt+D વડે ડોક્યુમેન્ટના છેલ્લે રોમન અંકો સાથે એન્ડનોટ ઉમેરવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Modify Footnote and Endnote Properties", "3. फ़ुटनोट और एंडनोट गुणों को संशोधित करना", "3. ફૂટનોટ અને એન્ડનોટ સેટિંગ્સ બદલવી"),
                content = LocalizedText(
                    "Click the small Dialog Box Launcher arrow at the bottom-right corner of the Footnotes ribbon group. The dialog allows complete customization: 1. Location: Bottom of page vs Below text; 2. Number format: Arabic (1, 2, 3), letters (a, b, c), Roman (i, ii, iii), or custom symbol (*); 3. Numbering rules: Continuous, Restart each section, or Restart each page; 4. Convert button: Instantly swaps all footnotes to endnotes.",
                    "Footnotes समूह के निचले-दाएं तीर पर क्लिक करके संवाद बॉक्स खोलें। अनुकूलन विकल्प: 1. स्थान: Bottom of page या Below text; 2. प्रारूप: 1, 2, 3 या a, b, c या *; 3. नंबरिंग: निरंतर, प्रत्येक सेक्शन में पुनः आरंभ, या प्रत्येक पृष्ठ पर पुनः आरंभ; 4. Convert बटन: फ़ुटनोट को एंडनोट में बदलता है।",
                    "Footnotes ગ્રૂપના નીચેના નાના એરો પર ક્લિક કરી ડાયલોગ ખોલો: ૧. સ્થાન: Bottom of page અથવા Below text; ૨. નંબર ફોર્મેટ: ૧, ૨, ૩ કે a, b, c કે *; ૩. નંબરિંગ: Continuous અથવા Restart each page; ૪. Convert બટન: બધી ફૂટનોટને એન્ડનોટમાં એકસાથે ફેરવી દે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Restart each page resets the footnote counter back to 1 on every new sheet.", "'Restart each page' हर नए पृष्ठ पर फ़ुटनोट नंबर 1 से शुरू करता है।", "Restart each page થી દરેક નવા પાને નંબર ફરી ૧ થી શરૂ થાય છે."),
                    LocalizedText("Custom Mark allows using asterisks (*) for legal disclaimers.", "कस्टम मार्क कानूनी सूचनाओं के लिए तारांकन (*) लगाने की सुविधा देता है।", "Custom Mark વડે કાયદાકીય નોંધ માટે ફુદડી (*) વાપરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch10/ch10_t1_footnote_properties.jpg",
                imageCaption = LocalizedText(
                    "Footnote and Endnote dialog box configuring number formats, custom symbols, and section restarts",
                    "फ़ुटनोट और एंडनोट संवाद बॉक्स: संख्या प्रारूप, कस्टम प्रतीक और सेक्शन रीस्टार्ट नियम",
                    "Footnote and Endnote ડાયલોગ બોક્સ જેમાં નંબર ફોર્મેટ, સિમ્બોલ અને સેક્શન સેટિંગ્સ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Create and Modify Bibliography Citation Sources", "4. ग्रंथ सूची उद्धरण स्रोत बनाना और संशोधित करना", "4. બિબ્લિયોગ્રાફી સાયટેશન સોર્સ બનાવવા"),
                content = LocalizedText(
                    "Navigate to References tab > Citations & Bibliography group > Manage Sources (Source Manager). Click 'New...' to open the Create Source dialog. Select 'Type of Source' (Book, Journal Article, Conference Proceedings, Website). Enter author details (Surname, First name), Title, Publication Year, City, and Publisher. Check 'Show All Bibliography Fields' for advanced fields like Edition and DOI.",
                    "References > Manage Sources पर जाएं। 'New...' पर क्लिक करके Create Source संवाद खोलें। स्रोत प्रकार (Book, Journal, Website) चुनें। लेखक का नाम (उपनाम, प्रथम नाम), शीर्षक, वर्ष, शहर और प्रकाशक दर्ज करें।",
                    "References > Manage Sources માં જઈ New પર ક્લિક કરો. Source Type (Book, Journal, Website) પસંદ કરો. લેખકનું નામ (અટક, નામ), પુસ્તકનું ટાઇટલ, વર્ષ, શહેર અને પબ્લિશરની વિગતો ભરો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Master List stores sources across all Word sessions; Current List stores active file sources.", "मास्टर लिस्ट सभी दस्तावेज़ों में काम आती है; करंट लिस्ट वर्तमान फ़ाइल में रहती है।", "Master List કમ્પ્યુટરમાં કાયમ રહે છે; Current List આ ફાઈલમાં વપરાય છે."),
                    LocalizedText("Sources can be copied from Master to Current without re-typing bibliography data.", "स्रोतों को बिना दोबारा टाइप किए मास्टर लिस्ट से कॉपी किया जा सकता है।", "માસ્ટર લિસ્ટમાંથી સોર્સ એક ક્લિકમાં નવી ફાઈલમાં કોપી કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch10/ch10_t1_create_citation_sources.jpg",
                imageCaption = LocalizedText(
                    "Create Source dialog box and Source Manager managing Master and Current document sources",
                    "क्रिएट सोर्स संवाद बॉक्स और मास्टर व करंट दस्तावेज़ स्रोतों को प्रबंधित करने वाला सोर्स मैनेजर",
                    "Create Source ડાયલોગ બોક્સ અને Master-Current લિસ્ટ દર્શાવતું સોર્સ મેનેજર"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("5. Insert Citations for Bibliographies", "5. ग्रंथ सूची के लिए उद्धरण सम्मिलित करना", "5. લખાણમાં સાયટેશન ઉમેરવું"),
                content = LocalizedText(
                    "Select the required citation style in References tab > Style dropdown (e.g. APA 7th Edition, MLA 9th Edition, IEEE, Chicago). Place cursor after the referenced sentence, click 'Insert Citation', and pick the author from the list. Word inserts formatted in-text citations like (Sharma, 2024) in APA or [1] in IEEE. Clicking the inserted citation reveals an arrow with 'Edit Citation' (to add specific page numbers) or 'Edit Source'.",
                    "References > Style में शैली चुनें (जैसे APA, MLA, IEEE)। वाक्य के बाद कर्सर रखें, 'Insert Citation' पर क्लिक करें और लेखक चुनें। वर्ड APA में (Sharma, 2024) या IEEE में [1] जैसा उद्धरण सम्मिलित करता है।",
                    "References > Style માંથી સ્ટાઇલ પસંદ કરો (જેવા કે APA, MLA, IEEE). વાક્ય પછી કર્સર મૂકી Insert Citation માંથી લેખક સિલેક્ટ કરો. APA માં (Sharma, 2024) કે IEEE માં [1] આપોઆપ આવી જશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Switching citation style on the ribbon automatically reformats all in-text tags instantly.", "शैली बदलने से सभी उद्धरण टैग तुरंत नए प्रारूप में अपडेट हो जाते हैं।", "સ્ટાઇલ બદલતાં જ આખા ડોક્યુમેન્ટના બધા સાયટેશન આપોઆપ નવી સ્ટાઇલમાં ફરી જાય છે."),
                    LocalizedText("Edit Citation allows suppressing author name or adding pinpoint page numbers (pp. 45-48).", "Edit Citation से विशिष्ट पृष्ठ संख्या (pp. 45-48) जोड़ी जा सकती है।", "Edit Citation થી પેજ નંબર (pp. 45-48) ઉમેરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch10/ch10_t1_insert_citations.jpg",
                imageCaption = LocalizedText(
                    "Selecting citation styles (APA, MLA, IEEE) and inserting dynamic in-text citation tags",
                    "उद्धरण शैलियों (APA, MLA, IEEE) का चयन और गतिशील इन-टेक्स्ट उद्धरण टैग सम्मिलित करना",
                    "APA, MLA અને IEEE સ્ટાઇલ પસંદ કરી ઇન-ટેક્સ્ટ સાયટેશન ઉમેરવાનું પ્રદર્શન"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Insert Footnote via Shortcut", "शॉर्टकट से फ़ुटनोट डालें", "શોર્ટકટથી ફૂટનોટ ઉમેરો"), LocalizedText("Place cursor after a technical term, press Ctrl + Alt + F, and type 'National Council for Vocational Training (NCVT)'. Verify superscript 1 appears.", "शब्द के बाद Ctrl + Alt + F दबाएं और विवरण टाइप करें। सुपरस्क्रिप्ट 1 की पुष्टि करें।", "શબ્દ પછી Ctrl + Alt + F દબાવી નોંધ ટાઈપ કરો. નાનો નંબર ૧ ચકાસો.")),
            PracticalProcedureStep(2, LocalizedText("Insert Endnote via Shortcut", "शॉर्टकट से एंडनोट डालें", "શોર્ટકટથી એન્ડનોટ ઉમેરો"), LocalizedText("Place cursor at the end of a paragraph, press Ctrl + Alt + D, and type full book reference details. Confirm note sits at the end of document with Roman numeral i.", "पैराग्राफ के अंत में Ctrl + Alt + D दबाएं और पुस्तक विवरण लिखें। रोमन अंक i की पुष्टि करें।", "પેરેગ્રાફના છેલ્લે Ctrl + Alt + D દબાવી પુસ્તક વિગત લખો. રોમન અંક i ચકાસો.")),
            PracticalProcedureStep(3, LocalizedText("Create Citation Source", "उद्धरण स्रोत बनाएं", "નવો સોર્સ બનાવો"), LocalizedText("Go to References > Manage Sources > New. Type: Book, Author: 'Sharma, Rahul', Title: 'Computer Hardware', Year: 2024, Publisher: 'BPB'. Click OK.", "References > Manage Sources > New चुनें। पुस्तक का नाम, लेखक और वर्ष दर्ज करके OK दबाएं।", "References > Manage Sources > New માં જઈ બુક, લેખક અને વર્ષની વિગતો ભરી OK આપો.")),
            PracticalProcedureStep(4, LocalizedText("Insert In-Text Citation", "इन-टेक्स्ट उद्धरण डालें", "લખાણમાં સાયટેશન ઉમેરો"), LocalizedText("Set Style to APA. Click Insert Citation > select 'Sharma (2024)'. Verify '(Sharma, 2024)' is inserted cleanly beside text.", "Style को APA सेट करें, Insert Citation > Sharma चुनें। '(Sharma, 2024)' दिखने की पुष्टि करें।", "Style માં APA રાખી Insert Citation માંથી Sharma પસંદ કરી સાયટેશન ચકાસો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch10/ch10_t1_references_summary.jpg",
        imageCaption = LocalizedText(
            "Word References Summary: Footnotes (Ctrl+Alt+F), Endnotes (Ctrl+Alt+D), and APA/MLA Citations",
            "वर्ड संदर्भ सारांश: फ़ुटनोट (Ctrl+Alt+F), एंडनोट (Ctrl+Alt+D) और APA/MLA उद्धरण",
            "વર્ડ રેફરન્સ સારાંશ: ફૂટનોટ (Ctrl+Alt+F), એન્ડનોટ (Ctrl+Alt+D) અને APA/MLA સાયટેશન"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Reference Elements Verification Log", "संदर्भ तत्व सत्यापन लॉग", "સંદર્ભ તત્વો વેરિફિકેશન લોગ"),
            headers = listOf(
                LocalizedText("Reference Type", "प्रकार", "પ્રકાર"),
                LocalizedText("Shortcut Key", "शॉर्टकट कुंजी", "શોર્ટકટ કી"),
                LocalizedText("Default Numbering", "डिफ़ॉल्ट नंबरिंग", "નંબરિંગ"),
                LocalizedText("Document Placement", "स्थान", "સ્થાન")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Footnote", "फ़ुटनोट", "ફૂટનોટ"),
                    LocalizedText("Ctrl + Alt + F", "Ctrl + Alt + F", "Ctrl + Alt + F"),
                    LocalizedText("1, 2, 3... (Superscript)", "1, 2, 3...", "૧, ૨, ૩..."),
                    LocalizedText("Bottom of current page", "पृष्ठ का निचला भाग", "પાનાના તળિયે")
                ),
                listOf(
                    LocalizedText("Endnote", "एंडनोट", "એન્ડનોટ"),
                    LocalizedText("Ctrl + Alt + D", "Ctrl + Alt + D", "Ctrl + Alt + D"),
                    LocalizedText("i, ii, iii... (Roman)", "i, ii, iii...", "i, ii, iii..."),
                    LocalizedText("End of entire document", "दस्तावेज़ का अंत", "ડોક્યુમેન્ટના છેલ્લે")
                ),
                listOf(
                    LocalizedText("In-Text Citation (APA)", "उद्धरण (APA)", "સાયટેશન (APA)"),
                    LocalizedText("References > Insert Citation", "Insert Citation", "Insert Citation"),
                    LocalizedText("(Author, Year)", "(लेखक, वर्ष)", "(લેખક, વર્ષ)"),
                    LocalizedText("Immediately beside cited sentence", "वाक्य के तुरंत बाद", "વાક્યની તરત બાજુમાં")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Do not confuse Footnotes with Page Footers; Footers repeat standard text on every page, while Footnotes contain unique numbered notes.", "फ़ुटनोट को पेज फ़ूटर समझने की भूल न करें; फ़ूटर हर पेज पर दोहराता है जबकि फ़ुटनोट अद्वितीय होता है।", "ફૂટનોટ અને પેજ ફૂટર અલગ છે; ફૂટર દરેક પાને સરખું રહે છે જ્યારે ફૂટનોટ દરેક નોંધ મુજબ બદલાય છે."),
            LocalizedText("Always specify the author surname first in Manage Sources to guarantee correct alphabetical sorting.", "सोर्स मैनेजर में उपनाम पहले लिखें ताकि वर्णानुक्रम सही रहे।", "સોર્સ મેનેજરમાં અટક પહેલા લખવી જેથી એબીસીડી મુજબ સાયટેશન બરાબર ગોઠવાય.")
        ),
        result = LocalizedText(
            "Successfully mastered inserting footnotes with Ctrl+Alt+F, endnotes with Ctrl+Alt+D, customizing numbering properties, and maintaining bibliographic citation sources in Microsoft Word.",
            "Ctrl+Alt+F से फ़ुटनोट, Ctrl+Alt+D से एंडनोट डालने, नंबरिंग बदलने और ग्रंथ सूची उद्धरण स्रोतों को प्रबंधित करने का अभ्यास पूर्ण हुआ।",
            "Ctrl+Alt+F થી ફૂટનોટ, Ctrl+Alt+D થી એન્ડનોટ ઉમેરવાની, નંબર ફોર્મેટ બદલવાની અને સાયટેશન સોર્સ મેનેજ કરવાની પ્રેક્ટિસ સફળતાપૂર્વક પૂર્ણ થઈ."
        ),
        importantPoints = listOf(
            LocalizedText("Shortcut Ctrl + Alt + F inserts a Footnote; Ctrl + Alt + D inserts an Endnote.", "Ctrl + Alt + F फ़ुटनोट डालता है; Ctrl + Alt + D एंडनोट डालता है।", "Ctrl + Alt + F ફૂટનોટ ઉમેરે છે; Ctrl + Alt + D એન્ડનોટ ઉમેરે છે."),
            LocalizedText("Switching citation style (e.g. APA to IEEE) updates all in-text citations instantly.", "शैली बदलने से सभी उद्धरण स्वतः नए प्रारूप में बदल जाते हैं।", "સ્ટાઇલ બદલવાથી બધા સાયટેશન આપોઆપ અપડેટ થઈ જાય છે.")
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the keyboard shortcut to insert a footnote in Microsoft Word?", "वर्ड में फ़ुटनोट डालने के लिए शॉर्टकट क्या है?", "વર્ડમાં ફૂટનોટ ઉમેરવાનો શોર્ટકટ કયો છે?"), LocalizedText("Ctrl + Alt + F inserts a footnote at the bottom of the page.", "Ctrl + Alt + F पेज के नीचे फ़ुटनोट डालता है।", "Ctrl + Alt + F પાનાના તળિયે ફૂટનોટ ઉમેરે છે.")),
            PracticalVivaQuestion(2, LocalizedText("Where does an Endnote appear in a document by default?", "एंडनोट डिफ़ॉल्ट रूप से दस्तावेज़ में कहाँ दिखाई देता है?", "એન્ડનોટ ડિફોલ્ટ રીતે ક્યાં દેખાય છે?"), LocalizedText("At the very end of the entire document (or end of the active section).", "संपूर्ण दस्तावेज़ के बिल्कुल अंत में।", "આખા ડોક્યુમેન્ટના સૌથી છેલ્લે.")),
            PracticalVivaQuestion(3, LocalizedText("What is the Master List in Word's Source Manager?", "वर्ड के सोर्स मैनेजर में मास्टर लिस्ट क्या है?", "વર્ડના સોર્સ મેનેજરમાં માસ્ટર લિસ્ટ શું છે?"), LocalizedText("A permanent database of citation sources saved on the computer that persists across all Word documents.", "कंप्यूटर पर सुरक्षित उद्धरण स्रोतों का स्थायी डेटाबेस जो सभी दस्तावेज़ों में उपलब्ध रहता है।", "કમ્પ્યુટરમાં સેવ રહેલો કાયમી સોર્સ ડેટાબેઝ જે બધી વર્ડ ફાઇલોમાં વાપરી શકાય છે."))
        )
    )

    // =========================================================================
    // TOPIC 2: Create and Manage Reference Tables
    // =========================================================================
    private val topic2 = PracticalTopic(
        id = 2,
        topicNumber = "10.2",
        title = LocalizedText(
            "Create and Manage Reference Tables",
            "संदर्भ तालिकाएँ बनाना और प्रबंधित करना (Create and Manage Reference Tables)",
            "સંદર્ભ ટેબલ્સ બનાવવા અને સંચાલન કરવું (Create and Manage Reference Tables)"
        ),
        shortDescription = LocalizedText(
            "Insert automatic tables of contents (TOC); customize TOC styles, tab leaders and heading levels; insert auto-compiled bibliographies and works cited sections; format academic reference pages.",
            "स्वचालित विषय-सूची (TOC) सम्मिलित करें; TOC शैलियों, टैब लीडर्स और हेडिंग स्तरों को अनुकूलित करें; स्वचालित ग्रंथ सूची और संदर्भ अनुभाग सम्मिलित करें; संदर्भ पृष्ठों को स्वरूपित करें।",
            "આપોઆપ અનુક્રમણિકા (TOC) ઉમેરો; TOC સ્ટાઇલ, ટેબ લીડર્સ અને હેડિંગ લેવલ કસ્ટમાઇઝ કરો; ઓટોમેટિક બિબ્લિયોગ્રાફી ઉમેરો; રેફરન્સ સેક્શન ફોર્મેટ કરો."
        ),
        aim = LocalizedText(
            "To learn the professional creation and maintenance of reference tables in Microsoft Word, generating automatic Tables of Contents from heading styles, configuring custom tab leaders, and compiling automated academic bibliographies.",
            "वर्ड में विषय-सूची (TOC) और ग्रंथ सूची बनाने, हेडिंग शैलियों से स्वचालित TOC उत्पन्न करने, टैब लीडर्स कॉन्फ़िगर करने और संदर्भ सूचियों को संकलित करने की तकनीक सीखना।",
            "વર્ડમાં અનુક્રમણિકા (TOC) બનાવવાની, હેડિંગ સ્ટાઇલમાંથી આપોઆપ TOC બનાવવાની, ટેબ લીડર્સ સેટ કરવાની અને બિબ્લિયોગ્રાફી લિસ્ટ તૈયાર કરવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Generate Automatic Table 1 and Automatic Table 2 based on document Heading styles (1, 2, 3).", "हेडिंग शैलियों (1, 2, 3) के आधार पर स्वचालित विषय-सूची उत्पन्न करना।", "હેડિંગ સ્ટાઇલ્સ (૧, ૨, ૩) ના આધારે ઓટોમેટિક અનુક્રમણિકા બનાવવી."),
            LocalizedText("Customize Table of Contents parameters including tab leader dots, right alignment, and visible levels (1-9).", "टैब लीडर डॉट्स, राइट अलाइनमेंट और स्तरों (1-9) के साथ TOC को अनुकूलित करना।", "TOC માં ડોટેડ ટેબ લીડર, રાઇટ અલાઈનમેન્ટ અને લેવલ્સ (૧-૯) સેટ કરવા."),
            LocalizedText("Update Table of Contents using F9 or ribbon button (page numbers only vs entire table).", "F9 या रिबन बटन से TOC अपडेट करना (केवल पेज नंबर या पूरी टेबल)।", "F9 શોર્ટકટથી TOC અપડેટ કરવી (માત્ર પેજ નંબર કે આખું ટેબલ)."),
            LocalizedText("Insert dynamic Bibliography, References, and Works Cited sections from cited sources.", "उद्धृत स्रोतों से गतिशील ग्रंथ सूची, संदर्भ और वर्क्स साइटेड अनुभाग सम्मिलित करना।", "સોર્સ લિસ્ટમાંથી બિબ્લિયોગ્રાફી અને રેફરન્સ સેક્શન આપમેળે ઉમેરવું."),
            LocalizedText("Format academic reference sections with hanging indents and alphabetical author sorting.", "हैंगिंग इंडेंट और वर्णानुक्रम के साथ अकादमिक संदर्भ पृष्ठों को स्वरूपित करना।", "હેંગિંગ ઇન્ડેન્ટ અને એબીસીડી મુજબ રેફરન્સ પેજ ફોર્મેટ કરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("A structured multi-page document with formatted Headings (Heading 1, Heading 2)", "हेडिंग शैलियों वाला संरचित बहु-पृष्ठ दस्तावेज़", "હેડિંગ ૧ અને ૨ ધરાવતું લાંબુ પ્રેક્ટિસ ડોક્યુમેન્ટ")
        ),
        introduction = LocalizedText(
            "A Table of Contents (TOC) is the roadmap of any formal book, thesis, or government project report. Rather than typing chapter titles and dot leaders by hand—which causes misaligned page numbers—Word automatically scans all paragraphs formatted with Heading styles (Heading 1, 2, 3) and constructs a dynamic TOC with hyperlinked dot leaders. Similarly, the Bibliography tool compiles all cited sources into a finalized academic references page.",
            "विषय-सूची (TOC) किसी भी औपचारिक पुस्तक या रिपोर्ट का रोडमैप है। हाथ से टाइप करने के बजाय, वर्ड हेडिंग शैलियों (Heading 1, 2, 3) को स्कैन करके हाइपरलिंक वाली गतिशील TOC बनाता है। इसी तरह, ग्रंथ सूची टूल सभी उद्धृत स्रोतों को वर्णानुक्रम में संकलित करता है।",
            "અનુક્રમણિકા (TOC) એ કોઈપણ પુસ્તક કે રિપોર્ટનો નકશો છે. હાથેથી પાના નંબર લખવાને બદલે વર્ડ હેડિંગ ૧, ૨ અને ૩ ને સ્કેન કરીને આપોઆપ સુંદર અનુક્રમણિકા બનાવે છે. તેવી જ રીતે બિબ્લિયોગ્રાફી ટૂલ તમામ સંદર્ભોનું પાછળ લિસ્ટ બનાવી આપે છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Insert Tables of Contents", "1. विषय-सूची (TOC) सम्मिलित करना", "1. અનુક્રમણિકા (TOC) ઉમેરવી"),
                content = LocalizedText(
                    "Place cursor on the blank page designated for the table of contents (usually page 2 after cover page). Go to References tab > Table of Contents group > click 'Table of Contents'. Choose between 'Automatic Table 1' (labeled 'Contents') or 'Automatic Table 2' (labeled 'Table of Contents'). Word instantly compiles all text formatted as Heading 1, Heading 2, and Heading 3, creates right-aligned page numbers, and links each entry directly to its page location.",
                    "कवर पेज के बाद खाली पेज पर कर्सर रखें। References > Table of Contents पर क्लिक करें। 'Automatic Table 1' या 'Automatic Table 2' चुनें। वर्ड तुरंत Heading 1, 2 और 3 वाले सभी शीर्षकों को एकत्र करके पेज नंबरों के साथ विषय-सूची बना देता है।",
                    "કવર પેજ પછીના ખાલી પાના પર કર્સર મૂકો. References > Table of Contents માં જઈ Automatic Table 1 અથવા 2 પસંદ કરો. વર્ડ હેડિંગ ૧, ૨ અને ૩ વાળા તમામ ટાઇટલ શોધીને પાના નંબર સાથે સુંદર અનુક્રમણિકા બનાવી દેશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Entries in the TOC act as clickable hyperlinks: Ctrl + Click jumps to that chapter instantly.", "TOC में प्रविष्टियाँ हाइपरलिंक होती हैं: Ctrl + Click से सीधे उस अध्याय पर पहुंचें।", "TOC માં કોઈપણ પ્રકરણ પર Ctrl + Click કરવાથી સીધા તે પાના પર પહોંચી શકાય છે."),
                    LocalizedText("If a title does not appear in the TOC, verify its paragraph style is set to Heading 1, 2, or 3.", "यदि शीर्षक TOC में नहीं दिखता, तो जांचें कि उसकी शैली Heading 1, 2 या 3 है।", "જો કોઈ ટાઇટલ અનુક્રમણિકામાં ન દેખાય તો તેની સ્ટાઇલ Heading 1 કે 2 છે કે નહીં તે ચકાસો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch10/ch10_t2_insert_auto_toc.jpg",
                imageCaption = LocalizedText(
                    "Creating an automatic Table of Contents scanning Heading 1, 2, and 3 styles with page links",
                    "हेडिंग 1, 2 और 3 शैलियों को स्कैन करके पेज लिंक के साथ स्वचालित विषय-सूची बनाना",
                    "હેડિંગ ૧, ૨ અને ૩ મુજબ આપોઆપ પેજ લિંક્સ સાથે Table of Contents બનાવવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Customize Tables of Contents", "2. विषय-सूची को अनुकूलित करना", "2. અનુક્રમણિકા (TOC) કસ્ટમાઇઝ કરવી"),
                content = LocalizedText(
                    "Go to References > Table of Contents > 'Custom Table of Contents...'. The dialog permits granular formatting: 1. Tab leader: Choose between Dotted (. . . .), Dashed (- - - -), Solid line (_____), or None; 2. Formats: Select Classic, Fancy, Modern, or Formal template styling; 3. Show levels: Increase beyond default 3 up to 9 levels to include granular sub-sections; 4. Modify button: Change font family, font size, and paragraph spacing for each TOC level independently.",
                    "References > Table of Contents > 'Custom Table of Contents...' पर जाएं। विकल्प: 1. टैब लीडर: डॉटेड (. . .), डैश (- - -), सॉलिड लाइन या None; 2. प्रारूप: Classic, Fancy, Modern; 3. Show levels: 3 से 9 स्तरों तक बढ़ाएं; 4. Modify बटन से फ़ॉन्ट और आकार बदलें।",
                    "References > Table of Contents > Custom Table of Contents માં જાઓ: ૧. Tab leader: ડોટેડ (. . .), ડેશ (- - -) કે સળંગ લાઈન; ૨. Formats: Classic, Modern કે Formal લુક; ૩. Show levels: ૩ થી ૯ લેવલ સુધી સેટિંગ્સ; ૪. Modify બટનથી TOC ના ફોન્ટ અને સાઇઝ બદલી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Right-align page numbers checkbox pushes page digits neatly against the right page margin.", "Right-align चेकबॉक्स पेज नंबरों को दाहिने मार्जिन पर सीधा रखता है।", "Right-align page numbers થી પાના નંબર જમણી બાજુ એકદમ સીધા ગોઠવાય છે."),
                    LocalizedText("To update an existing TOC after modifying headings or page lengths, click the table and press F9.", "TOC अपडेट करने के लिए उस पर क्लिक करें और F9 दबाएं।", "લખાણ બદલ્યા પછી TOC અપડેટ કરવા ટેબલ પર ક્લિક કરી F9 દબાવો.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch10/ch10_t2_customize_toc_styles.jpg",
                imageCaption = LocalizedText(
                    "Custom Table of Contents dialog adjusting tab leaders, visible levels, and font templates",
                    "कस्टम विषय-सूची संवाद बॉक्स: टैब लीडर, दृश्यमान स्तर और फ़ॉन्ट टेम्पलेट समायोजित करना",
                    "Custom Table of Contents ડાયલોગ બોક્સ જેમાં ટેબ લીડર, લેવલ્સ અને ટેમ્પલેટ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Insert Bibliographies", "3. ग्रंथ सूची सम्मिलित करना", "3. બિબ્લિયોગ્રાફી લિસ્ટ ઉમેરવું"),
                content = LocalizedText(
                    "Place cursor at the end of the document on a fresh page. Navigate to References tab > Citations & Bibliography group > click 'Bibliography'. Choose from three built-in heading titles: 1. Bibliography (Comprehensive reading list); 2. References (Strictly cited research references); 3. Works Cited (MLA academic standard). Word automatically extracts all sources cited in the document, alphabetizes them by author surname, and applies correct indentation and punctuation.",
                    "दस्तावेज़ के अंत में एक नए पेज पर कर्सर रखें। References > Bibliography पर क्लिक करें। तीन शीर्षकों में से चुनें: 1. Bibliography; 2. References; 3. Works Cited। वर्ड सभी उद्धृत स्रोतों को लेखक के उपनाम के अनुसार वर्णानुक्रम में संकलित करता है।",
                    "ડોક્યુમેન્ટના અંતે નવા પાના પર કર્સર મૂકો. References > Bibliography પર ક્લિક કરો. તેમાં ૩ ટાઇટલ છે: ૧. Bibliography; ૨. References; ૩. Works Cited. વર્ડ બધા સંદર્ભોને લેખકના નામની એબીસીડી મુજબ આપોઆપ લિસ્ટ બનાવી દેશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("The entire bibliography updates dynamically if new citations are added to the document.", "दस्तावेज़ में नए उद्धरण जोड़ने पर ग्रंथ सूची स्वचालित रूप से अपडेट होती है।", "નવા સાયટેશન ઉમેરતાં બિબ્લિયોગ્રાફી F9 દબાવવાથી તુરંત અપડેટ થાય છે."),
                    LocalizedText("Click 'Update Citations and Bibliography' button at the top of the bibliography container.", "ग्रंथ सूची कंटेनर के शीर्ष पर 'Update' बटन पर क्लिक करें।", "બિબ્લિયોગ્રાફીની ટોચ પર Update બટન ક્લિક કરવાથી લિસ્ટ રીફ્રેશ થાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch10/ch10_t2_insert_bibliography.jpg",
                imageCaption = LocalizedText(
                    "Inserting automatic Bibliography, References, and Works Cited sections from document citation data",
                    "दस्तावेज़ उद्धरण डेटा से स्वचालित ग्रंथ सूची, संदर्भ और वर्क्स साइटेड अनुभाग सम्मिलित करना",
                    "ડોક્યુમેન્ટ સાયટેશન ડેટામાંથી આપમેળે Bibliography અને References સેક્શન ઉમેરવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Formatted Academic Reference Section", "4. स्वरूपित अकादमिक संदर्भ अनुभाग", "4. વ્યવસ્થિત રેફરન્સ સેક્શન અને હેંગિંગ ઇન્ડેન્ટ"),
                content = LocalizedText(
                    "A professional academic reference page requires strict typographic layout standards: The title 'References' is centered in bold; Each entry begins flush against the left margin; Subsequent lines within the same source indent by 0.5 inches (1.27 cm)—known as a Hanging Indent; Book and journal titles are italicized; Sources are sorted strictly alphabetically from A to Z by author surname.",
                    "एक पेशेवर संदर्भ पृष्ठ के लिए मानक नियम: 'References' शीर्षक बोल्ड में बीच में होता है; प्रत्येक प्रविष्टि बाईं ओर से शुरू होती है; अगली पंक्तियाँ 0.5 इंच इंडेंट होती हैं (Hanging Indent); पुस्तकों के शीर्षक इटैलिक होते हैं; और स्रोत वर्णानुक्रम में होते हैं।",
                    "પ્રોફેશનલ રેફરન્સ પેજના નિયમો: References ટાઇટલ વચ્ચે બોલ્ડમાં હોય છે; દરેક સોર્સની પહેલી લાઈન ડાબેથી શરૂ થાય છે અને બીજી લાઈન ૦.૫ ઇંચ અંદર રહે છે (Hanging Indent); પુસ્તકના નામ ત્રાસા (Italic) હોય છે અને બધા નામો એબીસીડી મુજબ ગોઠવાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Hanging Indents can be set manually via Paragraph Dialog > Indentation > Special: Hanging (0.5\").", "पैराग्राफ डायलॉग में Special: Hanging चुनकर हैंगिंग इंडेंट सेट किया जा सकता है।", "Paragraph ડાયલોગમાં Special: Hanging (0.5 inch) થી હેંગિંગ ઇન્ડેન્ટ સેટ થાય છે."),
                    LocalizedText("Word's built-in Bibliography tool applies Hanging Indents automatically.", "वर्ड का बिब्लियोग्राफी टूल हैंगिंग इंडेंट स्वतः लागू करता है।", "વર્ડનું Bibliography ટૂલ હેંગિંગ ઇન્ડેન્ટ આપોઆપ લાગુ કરી આપે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch10/ch10_t2_reference_section_example.jpg",
                imageCaption = LocalizedText(
                    "Example of a properly formatted APA Reference Section with hanging indents and alphabetical order",
                    "हैंगिंग इंडेंट और वर्णानुक्रम के साथ उचित रूप से स्वरूपित APA संदर्भ अनुभाग का उदाहरण",
                    "હેંગિંગ ઇન્ડેન્ટ અને એબીસીડી ક્રમ સાથે સંપૂર્ણ ફોર્મેટ કરેલ APA રેફરન્સ સેક્શનનું ઉદાહરણ"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Apply Heading Styles", "हेडिंग शैलियाँ लागू करें", "હેડિંગ સ્ટાઇલ્સ આપો"), LocalizedText("Format main section titles with 'Heading 1' and sub-topics with 'Heading 2' from Home tab Styles gallery.", "होम टैब स्टाइल्स से मुख्य शीर्षकों को 'Heading 1' और उप-शीर्षकों को 'Heading 2' दें।", "મુખ્ય ટાઇટલને Heading 1 અને પેટા-વિષયોને Heading 2 સ્ટાઇલ આપો.")),
            PracticalProcedureStep(2, LocalizedText("Insert Automatic TOC", "स्वचालित TOC डालें", "ઓટોમેટિક TOC ઉમેરો"), LocalizedText("Navigate to page 2, click References > Table of Contents > Automatic Table 1. Confirm dynamic TOC with page numbers generates instantly.", "पेज 2 पर References > Table of Contents > Automatic Table 1 चुनें। TOC की पुष्टि करें।", "પેજ ૨ પર References > Table of Contents > Automatic Table 1 ક્લિક કરી અનુક્રમણિકા ચકાસો.")),
            PracticalProcedureStep(3, LocalizedText("Customize Tab Leaders", "टैब लीडर कस्टमाइज़ करें", "ટેબ લીડર સેટ કરો"), LocalizedText("Click Table of Contents > Custom Table of Contents. Select Tab Leader: Dashes (- - - -), Show Levels: 3, and click OK.", "Custom Table of Contents चुनें, Tab Leader को डैश सेट करें और OK दबाएं।", "Custom Table of Contents માં જઈ Tab Leader માં ડેશ (- - -) સેટ કરી OK આપો.")),
            PracticalProcedureStep(4, LocalizedText("Insert Bibliography", "ग्रंथ सूची डालें", "બિબ્લિયોગ્રાફી ઉમેરો"), LocalizedText("Navigate to final page, click References > Bibliography > select 'References'. Verify cited sources appear in alphabetical order with hanging indents.", "अंतिम पेज पर References > Bibliography > References चुनें और वर्णानुक्रमिक प्रविष्टियों की पुष्टि करें।", "છેલ્લા પાને References > Bibliography > References પસંદ કરી લિસ્ટ ચકાસો.")),
            PracticalProcedureStep(5, LocalizedText("Update Table (Press F9)", "टेबल अपडेट करें (F9)", "ટેબલ અપડેટ કરો (F9)"), LocalizedText("Add a new heading on page 3. Click the TOC and press F9. Choose 'Update entire table' and verify the new heading appears with correct page.", "पेज 3 पर नई हेडिंग जोड़ें। TOC पर F9 दबाएं, 'Update entire table' चुनें और नए शीर्षक की पुष्टि करें।", "નવું હેડિંગ ઉમેરી TOC પર F9 દબાવો અને Update entire table આપી નવું ટાઇટલ ચકાસો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch10/ch10_t2_reference_tables_summary.jpg",
        imageCaption = LocalizedText(
            "Reference Tables Summary: Automatic Table of Contents (F9 Update) and Formatted Bibliographies",
            "संदर्भ तालिका सारांश: स्वचालित विषय-सूची (F9 अपडेट) और स्वरूपित ग्रंथ सूची",
            "રેફરન્સ ટેબલ્સ સારાંશ: ઓટોમેટિક Table of Contents (F9 અપડેટ) અને ફોર્મેટેડ બિબ્લિયોગ્રાફી"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Reference Tables Operations Matrix", "संदर्भ तालिका संचालन मैट्रिक्स", "રેફરન્સ ટેબલ્સ ઓપરેશન મેટ્રિક્સ"),
            headers = listOf(
                LocalizedText("Reference Table", "तालिका प्रकार", "ટેબલ પ્રકાર"),
                LocalizedText("Source Data Scanned", "स्कैन किया गया डेटा", "સ્કેન કરેલ ડેટા"),
                LocalizedText("Update Shortcut", "अपडेट शॉर्टकट", "અપડેટ શોર્ટકટ"),
                LocalizedText("Key Structural Feature", "मुख्य विशेषता", "મુખ્ય લક્ષણ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Table of Contents", "विषय-सूची (TOC)", "Table of Contents"),
                    LocalizedText("Heading 1, 2, 3 paragraph styles", "हेडिंग शैलियाँ", "હેડિંગ ૧, ૨, ૩ સ્ટાઇલ્સ"),
                    LocalizedText("F9 (or Update Table button)", "F9 कुंजी", "F9 કી"),
                    LocalizedText("Hyperlinked chapter page navigation", "हाइपरलिंक नेविगेशन", "હાઇપરલિંક પેજ નેવિગેશન")
                ),
                listOf(
                    LocalizedText("Bibliography / References", "ग्रंथ सूची", "Bibliography"),
                    LocalizedText("Source Manager cited book/journal records", "उद्धृत स्रोत रिकॉर्ड", "સોર્સ મેનેજર રેકોર્ડ્સ"),
                    LocalizedText("F9 (or Update Citations button)", "F9 कुंजी", "F9 કી"),
                    LocalizedText("Hanging indent alphabetical sorting", "हैंगिंग इंडेंट सॉर्टिंग", "હેંગિંગ ઇન્ડેન્ટ એબીસીડી સોર્ટિંગ")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Do not type chapter titles into the TOC manually; Word will overwrite manual text upon pressing F9.", "TOC में मैन्युअल रूप से टाइप न करें क्योंकि F9 दबाने पर यह मिट जाएगा।", "TOC માં જાતે ટાઈપ ન કરવું કારણ કે F9 દબાવતાં જ જાતે લખેલું લખાણ જતું રહેશે."),
            LocalizedText("Always format document headings with genuine Heading styles (Heading 1, Heading 2), not simple bold text.", "शीर्षकों के लिए वास्तविक हेडिंग शैलियों का उपयोग करें, केवल सामान्य बोल्ड का नहीं।", "સામાન્ય બોલ્ડ કરવાને બદલે Styles મેનૂમાંથી Heading 1 કે 2 આપવું જેથી TOC માં ટાઇટલ આવે.")
        ),
        result = LocalizedText(
            "Successfully mastered creating dynamic Tables of Contents from heading styles, customizing tab leaders and level depths, compiling automated bibliographies, and formatting academic reference pages with hanging indents.",
            "हेडिंग शैलियों से स्वचालित विषय-सूची बनाने, टैब लीडर अनुकूलित करने, ग्रंथ सूची संकलित करने और हैंगिंग इंडेंट के साथ संदर्भ पृष्ठ स्वरूपित करने का अभ्यास पूर्ण हुआ।",
            "હેડિંગ સ્ટાઇલ્સમાંથી ઓટોમેટિક TOC બનાવવાની, ટેબ લીડર્સ સેટ કરવાની, બિબ્લિયોગ્રાફી લિસ્ટ તૈયાર કરવાની અને હેંગિંગ ઇન્ડેન્ટ સાથે રેફરન્સ પેજ બનાવવાની પ્રેક્ટિસ સફળતાપૂર્વક પૂર્ણ થઈ."
        ),
        importantPoints = listOf(
            LocalizedText("Press F9 to update an existing Table of Contents or Bibliography instantly.", "TOC या ग्रंथ सूची को तुरंत अपडेट करने के लिए F9 दबाएं।", "TOC કે બિબ્લિયોગ્રાફી અપડેટ કરવા માટે F9 શોર્ટકટ વપરાય છે."),
            LocalizedText("Holding Ctrl and clicking any entry in the TOC jumps straight to that document page.", "TOC में Ctrl + Click करने से सीधे उस पृष्ठ पर पहुंचा जा सकता है।", "TOC માં Ctrl + Click કરવાથી સીધા તે પ્રકરણ પર જઈ શકાય છે.")
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("Which paragraph styles does Word scan by default to build an automatic Table of Contents?", "स्वचालित विषय-सूची बनाने के लिए वर्ड डिफ़ॉल्ट रूप से किन शैलियों को स्कैन करता है?", "ઓટોમેટિક TOC બનાવવા માટે વર્ડ કઈ સ્ટાઇલ્સ સ્કેન કરે છે?"), LocalizedText("Word scans Heading 1, Heading 2, and Heading 3 styles by default.", "वर्ड डिफ़ॉल्ट रूप से Heading 1, Heading 2 और Heading 3 को स्कैन करता है।", "વર્ડ ડિફોલ્ટ રીતે Heading 1, Heading 2 અને Heading 3 સ્કેન કરે છે.")),
            PracticalVivaQuestion(2, LocalizedText("Which function key updates an existing Table of Contents or Bibliography in Word?", "वर्ड में विषय-सूची या ग्रंथ सूची को अपडेट करने के लिए कौन सी फ़ंक्शन कुंजी है?", "TOC કે બિબ્લિયોગ્રાફી અપડેટ કરવા કઈ ફંક્શન કી વપરાય છે?"), LocalizedText("Function key F9 updates fields, tables of contents, and bibliographies.", "F9 कुंजी विषय-सूची और ग्रंथ सूची को अपडेट करती है।", "F9 ફંક્શન કી ફિલ્ડ્સ, TOC અને બિબ્લિયોગ્રાફી અપડેટ કરે છે.")),
            PracticalVivaQuestion(3, LocalizedText("What is a Hanging Indent in academic reference formatting?", "अकादमिक संदर्भ स्वरूपण में हैंगिंग इंडेंट क्या है?", "રેફરન્સ ફોર્મેટિંગમાં Hanging Indent એટલે શું?"), LocalizedText("An indentation format where the first line of a citation is flush against the left margin, and all subsequent lines are indented by 0.5 inches.", "वह प्रारूप जहाँ पहली पंक्ति बाईं ओर संरेखित होती है और अगली सभी पंक्तियाँ 0.5 इंच इंडेंट होती हैं।", "એવું ફોર્મેટ જેમાં પહેલી લાઈન ડાબેથી શરૂ થાય છે અને તે પછીની બધી લાઈનો ૦.૫ ઇંચ અંદર રહે છે."))
        )
    )
}
