package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter7Data {

    fun getTopics(): List<PracticalTopic> = listOf(
        topic1,
        topic2,
        topic3,
        topic4
    )

    // =========================================================================
    // TOPIC 1: Navigate Within Documents
    // =========================================================================
    private val topic1 = PracticalTopic(
        id = 1,
        topicNumber = "7.1",
        title = LocalizedText(
            "Navigate within documents",
            "दस्तावेज़ों में नेविगेट करना",
            "ડોક્યુમેન્ટ્સમાં નેવિગેટ કરવું"
        ),
        shortDescription = LocalizedText(
            "Learn how to search text with Navigation Pane, insert hyperlinks to headings and bookmarks, browse document objects, and show/hide non-printing formatting symbols.",
            "नेविगेशन पेन से टेक्स्ट खोजना, शीर्षकों और बुकमार्क में हाइपरलिंक जोड़ना, ऑब्जेक्ट्स ब्राउज़ करना और प्रारूपण प्रतीकों को दिखाना/छिपाना सीखें।",
            "નેવિગેશન પેન વડે લખાણ શોધવું, હેડિંગ્સ અને બુકમાર્ક સાથે હાઇપરલિંક જોડવી અને ફોર્મેટિંગ સિમ્બોલ્સ દર્શાવવા/છુપાવવા શીખો."
        ),
        aim = LocalizedText(
            "To master document navigation techniques in word processing software including text searching, intra-document hyperlinking, object browsing, and analyzing layout structures using formatting symbols.",
            "वर्ड प्रोसेसिंग सॉफ़्टवेयर में दस्तावेज़ नेविगेशन तकनीकों में महारत हासिल करना, जिसमें टेक्स्ट खोजना, हाइपरलिंकिंग, ऑब्जेक्ट ब्राउज़िंग और प्रारूपण प्रतीकों का विश्लेषण शामिल है।",
            "વર્ડ પ્રોસેસિંગ સોફ્ટવેરમાં ડોક્યુમેન્ટ નેવિગેશન પદ્ધતિઓ, હાઇપરલિંકિંગ, ઓબ્જેક્ટ બ્રાઉઝિંગ અને ફોર્મેટિંગ પ્રતીકોનો અભ્યાસ કરવો."
        ),
        learningObjectives = listOf(
            LocalizedText("Locate specific text, numbers, and phrases using Navigation Pane and Advanced Find.", "नेविगेशन पेन और उन्नत खोज का उपयोग करके विशिष्ट टेक्स्ट खोजना।", "નેવિગેશન પેન અને એડવાન્સ સર્ચ વડે ચોક્કસ લખાણ શોધવું."),
            LocalizedText("Create clickable intra-document hyperlinks to Headings and custom Bookmarks.", "शीर्षकों और बुकमार्क के लिए क्लिक करने योग्य हाइपरलिंक बनाना।", "હેડિંગ્સ અને બુકમાર્ક સાથે ક્લિક કરી શકાય તેવી હાઇપરલિંક્સ બનાવવી."),
            LocalizedText("Browse and jump instantly to document objects (Headings, Pages, Tables, Graphics).", "दस्तावेज़ ऑब्जेक्ट्स (शीर्षक, पृष्ठ, तालिकाएँ, चित्र) पर तुरंत नेविगेट करना।", "ડોક્યુમેન્ટ ઓબ્જેક્ટ્સ (હેડિંગ્સ, પેજ, ટેબલ, ચિત્રો) વચ્ચે ઝડપથી ફરવું."),
            LocalizedText("Display and interpret non-printing formatting marks (paragraph breaks, spaces, tab stops).", "गैर-मुद्रण प्रारूपण प्रतीकों (पैराग्राफ, स्पेस, टैब) को प्रदर्शित और समझना।", "નોન-પ્રિન્ટિંગ ફોર્મેટિંગ સિમ્બોલ્સ (પેરેગ્રાફ, સ્પેસ, ટેબ) દર્શાવવા અને સમજવા.")
        ),
        requirements = listOf(
            LocalizedText("Desktop PC with Microsoft Word 2016 / 2019 / 2021 / Microsoft 365 or LibreOffice Writer installed", "माइक्रोसॉफ्ट वर्ड या लिब्रेऑफिस राइटर युक्त कंप्यूटर", "કમ્પ્યુટર જેમાં Microsoft Word અથવા LibreOffice ઇન્સ્ટોલ કરેલું હોય"),
            LocalizedText("A multi-page practice document containing headings, paragraphs, and tables", "शीर्षक, पैराग्राफ और तालिकाओं वाला बहु-पृष्ठ अभ्यास दस्तावेज़", "મલ્ટી-પેજ પ્રેક્ટિસ ડોક્યુમેન્ટ"),
            LocalizedText("Standard keyboard and mouse", "मानक कीबोर्ड और माउस", "સામાન્ય કીબોર્ડ અને માઉસ")
        ),
        introduction = LocalizedText(
            "Navigating efficiently through multi-page documents is a foundational skill in professional office work. Rather than scrolling through dozens of pages manually, modern word processors provide advanced tools: the Navigation Pane allows instant jumping between heading hierarchies and thumbnails; hyperlinks and bookmarks connect sections logically; and non-printing formatting marks reveal the hidden structural skeleton of the document.",
            "बहु-पृष्ठ दस्तावेजों में कुशलता से नेविगेट करना व्यावसायिक कार्यालय कार्य में एक आवश्यक कौशल है। नेविगेशन पेन शीर्षकों और पृष्ठों के बीच त्वरित कूदने की अनुमति देता है; हाइपरलिंक और बुकमार्क अनुभागों को आपस में जोड़ते हैं; और गैर-मुद्रण प्रारूपण प्रतीक दस्तावेज़ के संरचनात्मक ढांचे को उजागर करते हैं।",
            "લાંબા ડોક્યુમેન્ટમાં ઝડપથી કામ કરવા માટે નેવિગેશન ટૂલ્સ ખૂબ જ મહત્વના છે. નેવિગેશન પેનથી હેડિંગ્સ અને પેજ વચ્ચે ત્વરિત ફરી શકાય છે, હાઇપરલિંકથી એક ભાગથી બીજા ભાગમાં કૂદકો મારી શકાય છે અને ફોર્મેટિંગ માર્ક્સ ડોક્યુમેન્ટનું છુપુ માળખું દર્શાવે છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Search for Text with Navigation Pane", "1. नेविगेशन पेन से टेक्स्ट खोजना", "1. નેવિગેશન પેન વડે લખાણ શોધવું"),
                content = LocalizedText(
                    "Pressing Ctrl + F opens the Navigation Pane on the left edge of the document workspace. The search box provides real-time highlighting of all matching words in yellow throughout the entire document. The Results tab displays every sentence snippet containing the keyword with direct click-to-jump capability.",
                    "Ctrl + F दबाने से बाईं ओर नेविगेशन पेन खुलता है। खोज बॉक्स में शब्द टाइप करते ही दस्तावेज़ में सभी मिलान पीले रंग में हाइलाइट हो जाते हैं। Results टैब सभी संबंधित वाक्यों की सूची प्रदर्शित करता है।",
                    "Ctrl + F દબાવવાથી ડાબી બાજુ નેવિગેશન પેન ખુલે છે. સર્ચ બોક્સમાં શબ્દ લખતાં જ સમગ્ર ડોક્યુમેન્ટમાં તે શબ્દ પીળા રંગમાં હાઇલાઇટ થાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Search box supports wildcards and phrase queries.", "सर्च बॉक्स वाक्यांशों का समर्थन करता है।", "સર્ચ બોક્સ શબ્દસમૂહોને સપોર્ટ કરે છે."),
                    LocalizedText("Results tab indicates the exact match count.", "Results टैब सटीक मिलान संख्या दिखाता है।", "Results ટેબ ચોક્કસ મેચ થયેલા શબ્દોની સંખ્યા દર્શાવે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t1_find_nav_pane.jpg",
                imageCaption = LocalizedText(
                    "Navigation Pane showing search box, outline headings, and highlighted text in document",
                    "नेविगेशन पेन खोज बॉक्स, रूपरेखा शीर्षक और हाइलाइट किए गए टेक्स्ट को प्रदर्शित करता हुआ",
                    "સર્ચ બોક્સ, આઉટલાઇન હેડિંગ્સ અને હાઇલાઇટ થયેલ લખાણ દર્શાવતી નેવિગેશન પેન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Link to Locations Within Documents (Hyperlinks & Bookmarks)", "2. दस्तावेज़ के भीतर स्थानों से लिंक करना (हाइपरलिंक एवं बुकमार्क)", "2. ડોક્યુમેન્ટની અંદરના સ્થાનો સાથે લિંક કરવું"),
                content = LocalizedText(
                    "Intra-document hyperlinks let readers click a table of contents entry, figure reference, or summary sentence to jump straight to a target Heading or Bookmark. Select text, press Ctrl + K (or Insert > Link), choose 'Place in This Document', and select the destination heading or user-defined bookmark.",
                    "दस्तावेज़ के आंतरिक हाइपरलिंक पाठकों को किसी शीर्षक या बुकमार्क पर सीधे कूदने की सुविधा देते हैं। टेक्स्ट चुनें, Ctrl + K दबाएं, 'Place in This Document' चुनें और गंतव्य शीर्षक का चयन करें।",
                    "ડોક્યુમેન્ટની અંદર જ હાઇપરલિંક બનાવવા માટે લખાણ પસંદ કરી Ctrl + K દબાવો અને 'Place in This Document' માંથી ઇચ્છિત હેડિંગ કે બુકમાર્ક પસંદ કરો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Insert > Bookmark lets authors tag any specific word, phrase, or graphic with a unique name.", "Insert > Bookmark किसी भी स्थान को एक विशिष्ट नाम से टैગ करने की अनुमति देता है।", "Insert > Bookmark વડે કોઈપણ સ્થાનને અનન્ય નામ આપી શકાય છે."),
                    LocalizedText("Ctrl + Click follows the internal hyperlink immediately.", "Ctrl + Click आंतरिक हाइपरलिंक का तुरंत अनुसरण करता है।", "Ctrl + Click કરવાથી લિંક કરેલા સ્થાન પર તરત પહોંચાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t1_hyperlink_bookmark.jpg",
                imageCaption = LocalizedText(
                    "Insert Hyperlink dialog box with 'Place in This Document' option displaying headings and bookmarks hierarchy",
                    "इन्सर्ट हाइपरलिंक संवाद बॉक्स 'Place in This Document' विकल्प के साथ शीर्षक और बुकमार्क सूची दिखाता हुआ",
                    "ઇન્સર્ટ હાઇપરલિંક ડાયલોગ બોક્સ જેમાં 'Place in This Document' પસંદ કરી હેડિંગ્સ અને બુકમાર્ક્સ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Move to Specific Locations and Objects in Documents", "3. दस्तावेज़ में विशिष्ट स्थानों और ऑब्जेक्ट्स पर जाना", "3. ચોક્કસ સ્થાનો અને ઓબ્જેક્ટ્સ પર જવું"),
                content = LocalizedText(
                    "The Navigation Pane features three main views: Headings (displays interactive structural outline), Pages (shows miniature page thumbnails), and Results (lists text matches). Additionally, pressing Ctrl + G opens the 'Go To' tab where users can jump to specific Page Numbers, Sections, Lines, Bookmarks, Comments, Footnotes, Tables, or Graphics.",
                    "नेविगेशन पेन में तीन मुख्य दृश्य हैं: Headings, Pages और Results। इसके अलावा, Ctrl + G 'Go To' संवाद बॉक्स खोलता है जहाँ पृष्ठ संख्या, सेक्शन, लाइन या टेबल चुनकर तुरंत पहुँचा जा सकता है।",
                    "નેવિગેશન પેનમાં Headings, Pages અને Results એમ ત્રણ ટેબ છે. ઉપરાંત Ctrl + G થી 'Go To' ખુલે છે જેથી પેજ નંબર, સેક્શન, લાઇન કે ટેબલ પર સીધું જઈ શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Headings view allows dragging headings to rearrange entire sections easily.", "शीर्षक दृश्य में शीर्षकों को खींचकर पूरे अनुभागों को पुनर्व्यवस्थित किया जा सकता है।", "હેડિંગ્સ ટેબમાં હેડિંગ ડ્રેગ કરીને આખો સેક્શન સહેલાઈથી રિઅરેન્જ કરી શકાય છે."),
                    LocalizedText("Pages thumbnail view shows page numbers and visual layout preview.", "पेज थंबनेल दृश्य पृष्ठ संख्या और दृश्य पूर्वावलोकन दिखाता है।", "પેજ થમ્બનેલ ટેબ પેજ નંબર અને લેઆઉટ પ્રીવ્યૂ દર્શાવે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t1_headings_objects.jpg",
                imageCaption = LocalizedText(
                    "Document navigation techniques comparing Headings outline, Page thumbnails, and Browse by Objects",
                    "दस्तावेज़ नेविगेशन तकनीक: शीर्षक रूपरेखा, पृष्ठ थंबनेल और ऑब्जेक्ट द्वारा ब्राउज़िंग",
                    "ડોક્યુમેન્ટ નેવિગેશન પદ્ધતિઓ: હેડિંગ્સ આઉટલાઇન, પેજ થમ્બનેલ્સ અને ઓબ્જેક્ટ બ્રાઉઝિંગ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Show and Hide Formatting Symbols and Hidden Text", "4. प्रारूपण प्रतीक और छिपा हुआ टेक्स्ट दिखाना और छिपाना", "4. ફોર્મેટિંગ પ્રતીકો અને છુપાયેલ લખાણ દર્શાવવા અને છુપાવવા"),
                content = LocalizedText(
                    "Non-printing formatting marks display the invisible characters controlling document layout. The Pilcrow (¶) marks paragraph returns; centered dots (·) denote word spaces; horizontal arrows (→) indicate tab stops; and dotted underline denotes hidden text. Toggling Show/Hide (¶ on the Home ribbon or Ctrl + Shift + 8) reveals accidental extra spaces, irregular indents, and unwanted blank lines.",
                    "गैर-मुद्रण प्रारूपण चिह्न दस्तावेज़ लेआउट को नियंत्रित करने वाले अदृश्य प्रतीकों को प्रदर्शित करते हैं। पिलक्रो (¶) पैराग्राफ विराम को दर्शाता है; केंद्र बिंदु (·) स्पेस को दर्शाता है; तीर (→) टैब को दर्शाता है। इन्हें Ctrl + Shift + 8 से चालू/बंद किया जा सकता है।",
                    "નોન-પ્રિન્ટિંગ ફોર્મેટિંગ સિમ્બોલ્સ અદ્રશ્ય અક્ષરો દર્શાવે છે. પિલ્ક્રો (¶) પેરેગ્રાફ પૂરો થયાનું, બિંદુ (·) સ્પેસનું અને તીર (→) ટેબનું સૂચન કરે છે. Ctrl + Shift + 8 વડે તેને ચાલુ કે બંધ કરી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Formatting symbols never appear on printed paper or exported PDFs.", "प्रारूपण प्रतीक कभी भी प्रिंट या निर्यात की गई पीडीएफ पर नहीं दिखाई देते।", "ફોર્મેટિંગ સિમ્બોલ્સ ક્યારેય પ્રિન્ટમાં કે પીડીએફમાં દેખાતા નથી."),
                    LocalizedText("Essential for troubleshooting uneven table columns and page breaks.", "विषम तालिकाओं और अनपेक्षित पृष्ठ विरामों को ठीक करने के लिए अत्यंत उपयोगी।", "અસમાન ટેબલ અને વધારાના ખાલી પેજ સુધારવા માટે અનિવાર્ય ટૂલ છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t1_formatting_marks.jpg",
                imageCaption = LocalizedText(
                    "Non-printing formatting marks annotated: Paragraph mark (¶), Space dots (·), Tab arrows (→), and Page breaks",
                    "गैर-मुद्रण प्रारूपण चिह्न: पैराग्राफ मार्क (¶), स्पेस डॉट्स (·), टैब तीर (→) और पेज ब्रेक",
                    "નોન-પ્રિન્ટિંગ ફોર્મેટિંગ માર્ક્સ: પિલ્ક્રો (¶), સ્પેસ ડોટ (·), ટેબ એરો (→) અને પેજ બ્રેક"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Open Document and Navigation Pane", "दस्तावेज़ और नेविगेशन पेन खोलें", "ડોક્યુમેન્ટ અને નેવિગેશન પેન ખોલો"), LocalizedText("Open a multi-page Word document and press Ctrl + F to display the Navigation Pane.", "एक बहु-पृष्ठ वर्ड दस्तावेज़ खोलें और नेविगेशन पेन प्रदर्शित करने के लिए Ctrl + F दबाएं।", "મલ્ટી-પેજ વર્ડ ફાઇલ ખોલો અને Ctrl + F દબાવી નેવિગેશન પેન ઓપન કરો.")),
            PracticalProcedureStep(2, LocalizedText("Search and Highlight Keywords", "कीवर्ड खोजें और हाइलाइट करें", "કીવર્ડ સર્ચ કરી હાઇલાઇટ કરો"), LocalizedText("Type a keyword (e.g., 'COPA') in the search field; observe all matches highlighted across pages in real-time.", "खोज फ़ील्ड में एक कीवर्ड टाइप करें; सभी पृष्ठों पर हाइलाइट किए गए मिलानों का अवलोकन करें।", "સર્ચ બોક્સમાં 'COPA' લખો અને તમામ પેજ પર હાઇલાઇટ થયેલા શબ્દો જુઓ.")),
            PracticalProcedureStep(3, LocalizedText("Insert Internal Hyperlink", "आंतरिक हाइपरलिंक डालें", "આંતરિક હાઇપરલિંક ઉમેરો"), LocalizedText("Select a summary phrase, press Ctrl + K, choose 'Place in This Document', pick 'Heading 2: Practical', and click OK.", "टेक्स्ट चुनें, Ctrl + K दबाएं, 'Place in This Document' चुनें, गंतव्य शीर्षक चुनें और OK पर क्लिक करें।", "લખાણ સિલેક્ટ કરી Ctrl + K દબાવો, 'Place in This Document' માંથી હેડિંગ પસંદ કરી OK આપો.")),
            PracticalProcedureStep(4, LocalizedText("Test the Hyperlink", "हाइपरलिंक का परीक्षण करें", "હાઇપરલિંક ચકાસો"), LocalizedText("Hold Ctrl and click the hyperlinked blue text; verify the insertion point jumps immediately to the destination heading.", "Ctrl दबाकर नीले टेक्स्ट पर क्लिक करें; सत्यापित करें कि कर्सर गंतव्य पर तुरंत कूदता है।", "Ctrl પકડી રાખી લિંક પર ક્લિક કરો; ચકાસો કે કર્સર સીધું તે હેડિંગ પર પહોંચે છે.")),
            PracticalProcedureStep(5, LocalizedText("Toggle Formatting Symbols", "प्रारूपण प्रतीक चालू/बंद करें", "ફોર્મેટિંગ સિમ્બોલ્સ ટોગલ કરો"), LocalizedText("Click the ¶ button on the Home tab (or press Ctrl + Shift + 8) to inspect spacing, tabs, and paragraph boundaries.", "होम टैब पर ¶ बटन पर क्लिक करें (या Ctrl + Shift + 8 दबाएं) ताकि स्पेसिंग और टैब प्रतीकों का निरीक्षण किया जा सके।", "હોમ ટેબ પર ¶ બટન ક્લિક કરો (અથવા Ctrl + Shift + 8 દબાવો) અને સ્પેસિંગ તથા ટેબ્સ ચકાસો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch7/ch7_t1_show_hide_toggle.jpg",
        imageCaption = LocalizedText(
            "Show/Hide formatting marks toggle button and comparison of document with symbols visible vs hidden",
            "प्रारूपण प्रतीक दिखाने/छिपाने का टॉगल बटन और प्रतीकों के दिखने व छिपे होने की तुलना",
            "ફોર્મેટિંગ સિમ્બોલ્સ શો/હાઇડ ટોગલ બટન અને બંને વ્યૂ વચ્ચેની સરખામણી"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Document Navigation & Formatting Marks Observation Table", "दस्तावेज़ नेविगेशन और प्रारूपण प्रतीक अवलोकन तालिका", "ડોક્યુમેન્ટ નેવિગેશન અને ફોર્મેટિંગ સિમ્બોલ્સ અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("Action / Command", "कार्रवाई / कमांड", "ક્રિયા / કમાન્ડ"),
                LocalizedText("Shortcut Key", "शॉर्टकट कुंजी", "શોર્ટકટ કી"),
                LocalizedText("Visual Symbol Displayed", "प्रदर्शित दृश्य प्रतीक", "સ્ક્રીન પર દેખાતો સિમ્બોલ"),
                LocalizedText("Observed Result / Behavior", "अवलोकित परिणाम", "જોવા મળેલ પરિણામ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Open Navigation Pane", "नेविगेशन पेन खोलें", "નેવિગેશન પેન ખોલો"),
                    LocalizedText("Ctrl + F", "Ctrl + F", "Ctrl + F"),
                    LocalizedText("Search Panel on Left", "बाईं ओर सर्च पैनल", "ડાબી બાજુ સર્ચ પેનલ"),
                    LocalizedText("Highlights matching occurrences and lists heading hierarchy", "मिलान वाले शब्दों को हाइलाइट करता है और शीर्षक सूची दिखाता है", "મેચિંગ શબ્દો હાઇલાઇટ થાય છે અને હેડિંગ લિસ્ટ દેખાય છે")
                ),
                listOf(
                    LocalizedText("Insert Hyperlink", "हाइपरलिंक डालें", "હાઇપરલિંક ઉમેરો"),
                    LocalizedText("Ctrl + K", "Ctrl + K", "Ctrl + K"),
                    LocalizedText("Underlined Blue Text", "अंडरलाइन नीला टेक्स्ट", "અંડરલાઇન વાદળી લખાણ"),
                    LocalizedText("Links to internal Heading or Bookmark inside the document", "दस्तावेज़ के अंदर शीर्षक या बुकमार्क से लिंक करता है", "ડોક્યુમેન્ટના અંદરના હેડિંગ કે બુકમાર્ક સાથે લિંક થાય છે")
                ),
                listOf(
                    LocalizedText("Go To Specific Page/Object", "विशिष्ट पृष्ठ/ऑब्जेक्ट पर जाएं", "ચોક્કસ પેજ/ઓબ્જેક્ટ પર જાઓ"),
                    LocalizedText("Ctrl + G", "Ctrl + G", "Ctrl + G"),
                    LocalizedText("Go To Dialog Tab", "Go To संवाद टैब", "Go To ડાયલોગ ટેબ"),
                    LocalizedText("Instantly jumps cursor to specified page, section, table, or line", "कर्सर निर्दिष्ट पृष्ठ, सेक्शन या तालिका पर तुरंत जाता है", "કર્સર સીધું આપેલ પેજ નંબર, ટેબલ કે લાઇન પર પહોંચે છે")
                ),
                listOf(
                    LocalizedText("Show/Hide Formatting Marks", "प्रारूपण प्रतीक दिखाएं/छिपाएं", "ફોર્મેટિંગ સિમ્બોલ્સ દર્શાવો/છુપાવો"),
                    LocalizedText("Ctrl + Shift + 8", "Ctrl + Shift + 8", "Ctrl + Shift + 8"),
                    LocalizedText("Pilcrow (¶), Dots (·), Arrows (→)", "पिलक्रो (¶), डॉट्स (·), तीर (→)", "પિલ્ક્રો (¶), ડોટ્સ (·), એરો (→)"),
                    LocalizedText("Reveals non-printing paragraph ends, single spaces, and tab indents", "पैराग्राफ अंत, स्पेस और टैब इंडेंट को दृश्यमान बनाता है", "પેરેગ્રાફ અંત, સ્પેસ અને ટેબ ઇન્ડેન્ટ્સ સ્પષ્ટ દેખાય છે")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Always remember that formatting marks (¶) do NOT print; do not attempt to backspace over them unless removing actual blank lines.", "हमेशा याद रखें कि प्रारूपण चिह्न (¶) प्रिंट नहीं होते; अनावश्यक रूप से उन्हें हटाने का प्रयास न करें।", "યાદ રાખો કે ફોર્મેટિંગ સિમ્બોલ્સ પ્રિન્ટ થતાં નથી, તેથી માત્ર વધારાની ખાલી લાઇન દૂર કરવા જ બેકસ્પેસ વાપરો."),
            LocalizedText("Ensure heading styles (Heading 1, Heading 2) are applied properly; otherwise the Navigation Pane outline will appear blank.", "सुनिश्चित करें कि हेडिंग शैलियाँ सही ढंग से लागू हैं, अन्यथा नेविगेशन पेन रूपरेखा खाली दिखेगी।", "હેડિંગ સ્ટાઇલ્સ યોગ્ય રીતે લાગુ કરો જેથી નેવિગેશન પેનમાં આઉટલાઇન બરાબર દેખાય."),
            LocalizedText("When creating bookmarks, names must start with a letter and cannot contain spaces (use underscores instead).", "बुकमार्क नाम हमेशा अक्षर से शुरू होने चाहिए और उनमें स्पेस नहीं होना चाहिए (अंडरस्कोर का उपयोग करें)।", "બુકમાર્કના નામમાં સ્પેસ ન હોવી જોઈએ, સ્પેસની જગ્યાએ અંડરસ્કોર વાપરો.")
        ),
        result = LocalizedText(
            "Successfully practiced searching text via Navigation Pane, linking document locations using internal hyperlinks and bookmarks, jumping to specific objects via Go To, and revealing formatting structure using show/hide symbols.",
            "नेविगेशन पेन से टेक्स्ट खोजना, हाइपरलिंक और बुकमार्क बनाना, गो-टू से ऑब्जेक्ट्स पर जाना और प्रारूपण प्रतीकों की सहायता से दस्तावेज़ संरचना का विश्लेषण सफलतापूर्वक सीखा।",
            "નેવિગેશન પેનથી લખાણ શોધવું, હાઇપરલિંક અને બુકમાર્ક બનાવવા, Go To વડે ઓબ્જેક્ટ્સ પર જવું અને ફોર્મેટિંગ સિમ્બોલ્સની મદદથી ડોક્યુમેન્ટનું માળખું સમજવાનું સફળતાપૂર્વક શીખ્યા."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the keyboard shortcut to open the Navigation Pane in Word?", "वर्ड में नेविगेशन पेन खोलने का शॉर्टकट क्या है?", "વર્ડમાં નેવિગેશન પેન ખોલવાનો શોર્ટકટ કયો છે?"), LocalizedText("Ctrl + F opens the Navigation Pane directly.", "Ctrl + F सीधे नेविगेशन पेन खोलता है।", "Ctrl + F સીધી નેવિગેશન પેન ખોલે છે.")),
            PracticalVivaQuestion(2, LocalizedText("What is the difference between Find (Ctrl+F) and Replace (Ctrl+H)?", "Find (Ctrl+F) और Replace (Ctrl+H) में क्या अंतर है?", "Find અને Replace વચ્ચે શો તફાવત છે?"), LocalizedText("Find locates occurrences of text, while Replace finds text and automatically substitutes it with new replacement text.", "Find टेक्स्ट खोजता है, जबकि Replace टेक्स्ट खोजकर उसे नए टेक्स्ट से बदल देता है।", "Find શબ્દ શોધે છે જ્યારે Replace શબ્દ શોધીને તેની જગ્યાએ નવો શબ્દ મૂકી આપે છે.")),
            PracticalVivaQuestion(3, LocalizedText("What are non-printing formatting marks?", "गैर-मुद्रण प्रारूपण चिह्न क्या हैं?", "નોન-પ્રિન્ટિંગ ફોર્મેટિંગ માર્ક્સ એટલે શું?"), LocalizedText("They are on-screen visual symbols (¶, ·, →) representing formatting actions like Enter, Space, and Tab that do not appear on printed paper.", "वे स्क्रीन पर दिखने वाले प्रतीक हैं जो एंटर, स्पेस और टैब दर्शाते हैं लेकिन प्रिंट नहीं होते।", "તે સ્ક્રીન પર દેખાતા પ્રતીકો છે જે સ્પેસ, ટેબ અને પેરેગ્રાફ દર્શાવે છે પરંતુ પ્રિન્ટમાં આવતા નથી.")),
            PracticalVivaQuestion(4, LocalizedText("Which shortcut key inserts a hyperlink in Microsoft Word?", "माइक्रोसॉफ्ट वर्ड में हाइपरलिंक डालने की शॉर्टकट कुंजी क्या है?", "હાઇપરલિંક ઉમેરવાની શોર્ટકટ કી કઈ છે?"), LocalizedText("Ctrl + K opens the Insert Hyperlink dialog box.", "Ctrl + K इन्सर्ट हाइपरलिंक संवाद बॉक्स खोलता है।", "Ctrl + K ઇન્સર્ટ હાઇપરલિંક ડાયલોગ ખોલે છે.")),
            PracticalVivaQuestion(5, LocalizedText("How do you jump to a specific page number quickly?", "किसी विशिष्ट पृष्ठ संख्या पर जल्दी कैसे जाया जाता है?", "ચોક્કસ પેજ નંબર પર ઝડપથી કેવી રીતે જવાય?"), LocalizedText("Press Ctrl + G (Go To), enter the target page number, and press Enter.", "Ctrl + G दबाएं, पृष्ठ संख्या दर्ज करें और Enter दबाएं।", "Ctrl + G દબાવી પેજ નંબર લખી Enter આપો.")),
            PracticalVivaQuestion(6, LocalizedText("What is a Bookmark in word processing?", "वर्ड प्रोसेसिंग में बुकमार्क क्या है?", "વર્ડ પ્રોસેસિંગમાં બુકમાર્ક એટલે શું?"), LocalizedText("A named marker assigned to a specific location in a document for quick navigation and hyperlink targeting.", "दस्तावेज़ में त्वरित नेविगेशन और हाइपरलिंकिंग के लिए किसी स्थान को दिया गया नाम।", "ડોક્યુમેન્ટના ચોક્કસ સ્થાનને ઝડપી નેવિગેશન કે હાઇપરલિંક માટે આપવામાં આવતું નામ.")),
            PracticalVivaQuestion(7, LocalizedText("What does a pilcrow symbol (¶) indicate on screen?", "स्क्रीन पर पिलक्रो प्रतीक (¶) क्या दर्शाता है?", "સ્ક્રીન પર પિલ્ક્રો પ્રતીક (¶) શું દર્શાવે છે?"), LocalizedText("It indicates a paragraph break created by pressing the Enter key.", "यह Enter कुंजी दबाकर बनाया गया पैराग्राफ विराम दर्शाता है।", "તે Enter કી દબાવ્યાનું અને પેરેગ્રાફ પૂરો થયાનું દર્શાવે છે.")),
            PracticalVivaQuestion(8, LocalizedText("How can you browse document tables exclusively?", "केवल दस्तावेज़ तालिकाओं को विशेष रूप से कैसे ब्राउज़ किया जा सकता है?", "માત્ર ટેબલ્સને અલગથી કેવી રીતે બ્રાઉઝ કરી શકાય?"), LocalizedText("In the Navigation Pane search options, select 'Browse by Tables' or use Ctrl + G > Table.", "नेविगेशन पेन में 'Browse by Tables' चुनें या Ctrl + G में Table विकल्प का उपयोग करें।", "નેવિગેશન પેનમાં 'Browse by Tables' પસંદ કરો અથવા Ctrl + G માં Table સિલેક્ટ કરો.")),
            PracticalVivaQuestion(9, LocalizedText("Can hidden formatting symbols be permanently displayed on screen?", "क्या प्रारूपण प्रतीकों को स्क्रीन पर स्थायी रूप से प्रदर्शित किया जा सकता है?", "શું ફોર્મેટિંગ સિમ્બોલ્સ હંમેશા દેખાય તેમ રાખી શકાય?"), LocalizedText("Yes, via File > Options > Display > check 'Show all formatting marks on the screen'.", "हाँ, File > Options > Display में 'Show all formatting marks' चेक करके।", "હા, File > Options > Display માં જઈને 'Show all formatting marks' સિલેક્ટ કરીને.")),
            PracticalVivaQuestion(10, LocalizedText("What keyboard combination toggles Show/Hide marks?", "चिह्नों को दिखाने/छिपाने के लिए कौन सा कीबोर्ड संयोजन है?", "સિમ્બોલ્સ શો/હાઇડ કરવાનું કીબોર્ડ શોર્ટકટ કયું છે?"), LocalizedText("Ctrl + Shift + 8 (the asterisk key on US keyboards).", "Ctrl + Shift + 8 (एस्टरिस्क कुंजी)।", "Ctrl + Shift + 8 (ફૂદડી કી)."))
        ),
        importantPoints = listOf(
            LocalizedText("The Navigation Pane is essential for organizing long documents into headings and subheadings.", "नेविगेशन पेन लंबे दस्तावेजों को व्यवस्थित करने के लिए अनिवार्य है।", "લાંબા દસ્તાવેજોને વ્યવસ્થિત કરવા નેવિગેશન પેન અનિવાર્ય છે."),
            LocalizedText("Hyperlinks within documents streamline reports, technical manuals, and project documentation.", "आंतरिक हाइपरलिंक रिपोर्ट और तकनीकी मैनुअल को उपयोग में आसान बनाते हैं।", "આંતરિક હાઇપરલિંક્સથી પ્રોજેક્ટ રિપોર્ટ્સ વધુ ઉપયોગી અને વાંચવા સરળ બને છે."),
            LocalizedText("Always turn on Show/Hide (¶) when troubleshooting document alignment, tab spacing, and extra blank pages.", "अतिरिक्त खाली पृष्ठों और संरेखण समस्याओं को हल करते समय हमेशा ¶ चालू करें।", "અલાઇનમેન્ટ અને વધારાના ખાલી પેજ સુધારતી વખતે હંમેશા ¶ ચાલુ રાખો.")
        )
    )

    // =========================================================================
    // TOPIC 2: Format Documents
    // =========================================================================
    private val topic2 = PracticalTopic(
        id = 2,
        topicNumber = "7.2",
        title = LocalizedText(
            "Format documents",
            "दस्तावेज़ों को प्रारूपित करना",
            "ડોક્યુમેન્ટ્સને ફોર્મેટ કરવું"
        ),
        shortDescription = LocalizedText(
            "Configure page margins, orientation, and paper size; apply cohesive style sets; customize headers, footers, and page numbers; configure page color, borders, and watermarks.",
            "पृष्ठ मार्जिन, ओरिएंटेशन और पेपर आकार सेट करें; स्टाइल सेट लागू करें; हेडर, फुटर और पेज नंबर अनुकूलित करें; बैकग्राउंड रंग, बॉर्डर और वाटरमार्क जोड़ें।",
            "પેજ માર્જિન, ઓરિએન્ટેશન અને સાઇઝ સેટ કરો; સ્ટાઇલ સેટ લગાવો; હેડર, ફૂટર અને પેજ નંબર ગોઠવો; બેકગ્રાઉન્ડ કલર, બોર્ડર અને વોટરમાર્ક ઉમેરો."
        ),
        aim = LocalizedText(
            "To learn full-document formatting in word processing software including page setup parameters, built-in style set palettes, header/footer configuration, page background elements, and security watermarks.",
            "वर्ड प्रोसेसिंग में पृष्ठ सेटअप पैरामीटर, स्टाइल सेट, हेडर/फुटर, बैकग्राउंड रंग, बॉर्डर और वाटरमार्क सहित पूर्ण-दस्तावेज़ स्वरूपण सीखना।",
            "વર્ડ પ્રોસેસિંગમાં પેજ સેટઅપ, સ્ટાઇલ સેટ્સ, હેડર/ફૂટર, બેકગ્રાઉન્ડ રંગ, બોર્ડર્સ અને વોટરમાર્ક વડે ડોક્યુમેન્ટનું સંપૂર્ણ ફોર્મેટિંગ શીખવું."
        ),
        learningObjectives = listOf(
            LocalizedText("Set document margins (Normal, Narrow, Wide, Custom), orientation (Portrait/Landscape), and paper size (A4, Letter).", "दस्तावेज़ मार्जिन, ओरिएंटेशन (पोर्ट्रेट/लैंडस्केप) और पेपर आकार (A4) सेट करना।", "ડોક્યુમેન્ટ માર્જિન, ઓરિએન્ટેશન અને કાગળનું માપ (A4) સેટ કરવું."),
            LocalizedText("Apply built-in Style Sets from the Design tab to harmonize document typography and colors.", "दस्तावेज़ को सुसंगत रूप देने के लिए डिज़ाइन टैब से स्टाइल सेट लागू करना।", "ડોક્યુમેન્ટને પ્રોફેશનલ લુક આપવા ડિઝાઇન ટેબમાંથી સ્ટાઇલ સેટ્સ લગાવવા."),
            LocalizedText("Insert and format headers, footers, and automatic Page Numbers with 'Different First Page' options.", "हेडर, फुटर और स्वचालित पेज नंबर सम्मिलित और प्रारूपित करना।", "હેડર, ફૂટર અને આપોઆપ પેજ નંબર ઉમેરવા તથા કવર પેજ અલગ રાખવું."),
            LocalizedText("Configure page background color, artistic page borders, and confidential/draft watermarks.", "पृष्ठ पृष्ठभूमि रंग, कलात्मक बॉर्डर और वाटरमार्क कॉन्फ़िगर करना।", "પેજ બેકગ્રાઉન્ડ કલર, આર્ટિસ્ટિક બોર્ડર અને વોટરમાર્ક સેટ કરવા.")
        ),
        requirements = listOf(
            LocalizedText("PC with Microsoft Word or compatible office suite installed", "माइक्रोसॉफ्ट वर्ड युक्त पीसी", "Microsoft Word સાથેનો કમ્પ્યુટર"),
            LocalizedText("A practice document with text and headings", "टेक्स्ट और हेडिंग युक्त अभ्यास दस्तावेज़", "ટેક્સ્ટ અને હેડિંગ્સ ધરાવતું પ્રેક્ટિસ ડોક્યુમેન્ટ"),
            LocalizedText("Color monitor to preview page background and border colors accurately", "रंगीन मॉनिटर", "કલર મોનિટર")
        ),
        introduction = LocalizedText(
            "Document formatting establishes the overall visual quality, readability, and institutional professionalism of any printed or electronic publication. Rather than styling lines piecemeal, word processors allow authors to establish systematic Page Setup parameters (margins, paper size, orientation), apply unified Style Sets that instantly update all headings and fonts together, generate running headers and footers with page numbers, and add background branding like watermarks and borders.",
            "दस्तावेज़ स्वरूपण किसी भी प्रकाशन की दृश्य गुणवत्ता और व्यावसायिकता स्थापित करता है। वर्ड प्रोसेसर व्यवस्थित पेज सेटअप (मार्जिन, पेपर साइज), एकीकृत स्टाइल सेट, पेज नंबर युक्त हेडर/फुटर और वाटरमार्क जैसी सुविधाएं प्रदान करते हैं।",
            "ડોક્યુમેન્ટ ફોર્મેટિંગથી દસ્તાવેજ આકર્ષક અને વ્યવસાયિક બને છે. પેજ સેટઅપ (માર્જિન, સાઇઝ), સ્ટાઇલ સેટ્સ, હેડર/ફૂટર અને વોટરમાર્કથી સમગ્ર ડોક્યુમેન્ટનું એકરૂપ અને સુંદર આયોજન કરી શકાય છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Set Up Document Pages (Margins, Orientation, Size)", "1. दस्तावेज़ पृष्ठ सेटअप (मार्जिन, ओरिएंटेशन, आकार)", "1. ડોક્યુમેન્ટ પેજ સેટઅપ (માર્જિન, ઓરિએન્ટેશન, સાઇઝ)"),
                content = LocalizedText(
                    "The Layout tab controls global page geometry. Margins define the blank boundary buffer between text and paper edges: Normal (1 inch on all sides), Narrow (0.5 inch for data-dense sheets), or Custom margins with gutter space for book binding. Orientation switches between Portrait (vertical) and Landscape (horizontal for wide tables). Paper Size selects international standards like A4 (210 x 297 mm) or US Letter (8.5 x 11 inches).",
                    "लेआउट टैब पृष्ठ ज्यामिति को नियंत्रित करता है। मार्जिन टेक्स्ट और पेपर किनारों के बीच की खाली जगह तय करता है (Normal 1 इंच, Narrow 0.5 इंच)। ओरिएंटेशन पोर्ट्रेट या लैंडस्केप चुनता है। पेपर साइज A4 (210 x 297 मिमी) या लेटर का चयन करता है।",
                    "Layout ટેબથી પેજ સેટઅપ થાય છે. માર્જિન લખાણ અને કાગળની ધાર વચ્ચેની જગ્યા નક્કી કરે છે. ઓરિએન્ટેશન પોટ્રેટ કે લેન્ડસ્કેપ રાખે છે અને પેપર સાઇઝમાં A4 (210 x 297 mm) પસંદ કરાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("A4 is the mandatory standard across Indian government, ITI, and business examinations.", "भारतीय आईटीआई और सरकारी कार्यालयों में A4 अनिवार्य मानक है।", "A4 ભારત સરકાર અને આઈટીઆઈમાં સત્તાવાર સ્ટાન્ડર્ડ છે."),
                    LocalizedText("Gutter margin adds extra space on the left or top edge specifically for spiral or book binding.", "गटर मार्जिन विशेष रूप से स्पाइरल या पुस्तक बाइंडिंग के लिए अतिरिक्त जगह जोड़ता है।", "ગટર માર્જિન પુસ્તક કે ફાઇલ બાઇન્ડિંગ માટે વધારાની જગ્યા રાખે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t2_page_setup.jpg",
                imageCaption = LocalizedText(
                    "Page Setup options showing Margins presets, Portrait vs Landscape orientation, and Paper Size standards",
                    "पेज सेटअप विकल्प: मार्जिन प्रीसेट, पोर्ट्रेट बनाम लैंडस्केप ओरिएंटेशन और पेपर आकार मानक",
                    "પેજ સેટઅપ વિકલ્પો: માર્જિન, પોટ્રેટ વિ. લેન્ડસ્કેપ અને પેપર સાઇઝ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Apply Style Sets", "2. स्टाइल सेट लागू करना", "2. સ્ટાઇલ સેટ્સ લાગુ કરવા"),
                content = LocalizedText(
                    "Located under the Design tab, the Style Sets gallery offers curated typographic combinations. Clicking a Style Set (such as Modern, Formal, Elegant, or Casual) simultaneously updates all heading fonts, subtitle styling, line spacing, and color palettes across the entire document without altering raw textual content.",
                    "Design टैब के तहत स्टाइल सेट गैलरी पेशेवर टाइपोग्राफिक संयोजन प्रदान करती है। एक क्लिक से पूरे दस्तावेज़ के हेडिंग फ़ॉन्ट, लाइन स्पेसिंग और रंग पैलेट एक साथ बदल जाते हैं।",
                    "Design ટેબમાં આપેલી Style Sets ગેલેરીમાંથી એક ક્લિકથી સમગ્ર ડોક્યુમેન્ટના હેડિંગ્સ, ફોન્ટ્સ અને કલર્સ સુમેળપૂર્ણ રીતે બદલાઈ જાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Maintains strict visual consistency across large documents.", "बड़े दस्तावेजों में सख्त दृश्य निरंतरता बनाए रखता है।", "મોટા દસ્તાવેજોમાં એકરૂપતા જાળવી રાખે છે."),
                    LocalizedText("Can be paired with custom Color Schemes and Font Palettes.", "कस्टम रंग योजनाओं और फ़ॉन्ट पैलेट के साथ जोड़ा जा सकता है।", "કસ્ટમ કલર સ્કીમ સાથે સેટ કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t2_style_sets.jpg",
                imageCaption = LocalizedText(
                    "Word Design tab showing Style Sets gallery and instant cohesive styling preview",
                    "वर्ड डिज़ाइन टैब स्टाइल सेट गैलरी और सुसंगत स्टाइलिंग पूर्वावलोकन प्रदर्शित करता हुआ",
                    "વર્ડ ડિઝાઇન ટેબમાં સ્ટાઇલ સેટ્સ ગેલેરી અને ડોક્યુમેન્ટ પર થતી અસરનો પ્રીવ્યૂ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Insert and Modify Headers, Footers, and Page Numbers", "3. हेडर, फुटर और पेज नंबर सम्मिलित और संशोधित करना", "3. હેડર, ફૂટર અને પેજ નંબર ઉમેરવા અને સુધારવા"),
                content = LocalizedText(
                    "Headers appear in the top margin of each page; Footers appear in the bottom margin. Double-clicking the top or bottom margin activates Header & Footer Tools. Authors can insert document titles, dates, author names, and dynamic Page Numbers (Top of Page, Bottom of Page, Page X of Y). Enabling 'Different First Page' suppresses headers on cover pages.",
                    "हेडर प्रत्येक पृष्ठ के शीर्ष मार्जिन में और फुटर निचले मार्जिन में दिखाई देते हैं। मार्जिन पर डबल-क्लिक करके हेडर/फुटर टूल्स सक्रिय होते हैं। यहाँ दस्तावेज़ शीर्षक, लेखक और स्वचालित पेज नंबर डाले जा सकते हैं। 'Different First Page' से कवर पेज साफ रहता है।",
                    "હેડર પેજની ઉપર અને ફૂટર પેજની નીચે આવે છે. ત્યાં ડબલ ક્લિક કરવાથી હેડર/ફૂટર ટૂલ્સ ખુલે છે જેમાં ટાઇટલ, તારીખ અને આપોઆપ પેજ નંબર (Page X of Y) ઉમેરી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Never type numbers manually into footers; always use dynamic Page Number fields.", "फुटर में कभी भी मैन्युअल रूप से नंबर न लिखें; हमेशा पेज नंबर फ़ील्ड का उपयोग करें।", "ફૂટરમાં હાથેથી નંબર ન લખતાં હંમેશા Page Number ફીલ્ડ જ વાપરો."),
                    LocalizedText("'Different Odd & Even Pages' allows facing-page layouts for double-sided book printing.", "'Different Odd & Even Pages' दोतरफा पुस्तक छपाई के लिए उपयुक्त है।", "'Different Odd & Even Pages' પુસ્તક છાપકામ માટે સામસામેના પાના ગોઠવે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t2_header_footer.jpg",
                imageCaption = LocalizedText(
                    "Header & Footer tools showing document title, date, page numbering, and Different First Page settings",
                    "हेडर और फुटर टूल्स: दस्तावेज़ शीर्षक, तारीख, पेज नंबरिंग और Different First Page सेटिंग्स",
                    "હેડર અને ફૂટર ટૂલ્સ: શીર્ષક, તારીખ, પેજ નંબરિંગ અને પ્રથમ પેજ અલગ રાખવાની સેટિંગ્સ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Configure Page Background Elements & Watermarks", "4. पृष्ठ पृष्ठभूमि तत्व और वाटरमार्क कॉन्फ़िगर करना", "4. પેજ બેકગ્રાઉન્ડ કલર, બોર્ડર્સ અને વોટરમાર્ક"),
                content = LocalizedText(
                    "The Design tab (Page Background group) provides three styling controls: Watermark (inserts faint background text like CONFIDENTIAL, DRAFT, or custom images), Page Color (applies full-sheet background tints or gradient fill effects), and Page Borders (applies Box, Shadow, 3D, or decorative Art borders with custom line width and color).",
                    "Design टैब में तीन मुख्य बैकग्राउंड नियंत्रण हैं: Watermark (हल्का पृष्ठभूमि टेक्स्ट जैसे CONFIDENTIAL या DRAFT), Page Color (पृष्ठ का रंग या ग्रेडिएंट) और Page Borders (कलात्मक या बॉक्स बॉर्डर)।",
                    "Design ટેબમાં ત્રણ વિકલ્પો છે: Watermark (પાછળ હળવા અક્ષરે CONFIDENTIAL કે DRAFT લખવું), Page Color (પેજનો રંગ) અને Page Borders (ચાર બાજુ સુંદર લાઇન કે આર્ટ બોર્ડર)."
                ),
                bulletPoints = listOf(
                    LocalizedText("Watermarks protect draft documents from premature publication or unauthorized copying.", "वाटरमार्क अनधिकृत नकल से दस्तावेजों की रक्षा करते हैं।", "વોટરમાર્ક અનધિકૃત નકલ અટકાવવામાં મદદરૂપ છે."),
                    LocalizedText("Custom Watermark allows adjusting font, size, color, and semitransparent washout.", "कस्टम वाटरमार्क फ़ॉन्ट, आकार, रंग और पारदर्शिता को समायोजित करने की अनुमति देता है।", "કસ્ટમ વોટરમાર્કથી ફોન્ટ સાઇઝ, કલર અને પારદર્શકતા સેટ કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t2_page_background.jpg",
                imageCaption = LocalizedText(
                    "Page Background options showing Page Color palette and Borders and Shading dialog box",
                    "पृष्ठ पृष्ठभूमि विकल्प: पेज कलर पैलेट और बॉर्डर्स एवं शेडिंग संवाद बॉक्स",
                    "પેજ બેકગ્રાઉન્ડ વિકલ્પો: કલર પેલેટ અને બોર્ડર્સ એન્ડ શેડિંગ ડાયલોગ બોક્સ"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Configure Page Setup", "पेज सेटअप कॉन्फ़िगर करें", "પેજ સેટઅપ ગોઠવો"), LocalizedText("Go to Layout tab > Margins > select 'Normal' (1 inch all sides). Click Size > select 'A4' (210 x 297 mm).", "Layout टैब > Margins > 'Normal' चुनें। Size > 'A4' चुनें।", "Layout ટેબ > Margins માં Normal પસંદ કરો અને Size માં A4 પસંદ કરો.")),
            PracticalProcedureStep(2, LocalizedText("Apply Built-in Style Set", "स्टाइल सेट लागू करें", "સ્ટાઇલ સેટ લાગુ કરો"), LocalizedText("Navigate to Design tab > Style Sets gallery > select 'Modern' or 'Formal'; observe headline and body styling update harmoniously.", "Design टैब > Style Sets > 'Modern' चुनें और दस्तावेज़ का सुसंगत रूप देखें।", "Design ટેબ > Style Sets માંથી 'Modern' પસંદ કરો અને એકરૂપ ફોર્મેટિંગ જુઓ.")),
            PracticalProcedureStep(3, LocalizedText("Insert Header and Footer", "हेडर और फुटर डालें", "હેડર અને ફૂટર ઉમેરો"), LocalizedText("Go to Insert tab > Header > select 'Blank (Three Columns)'. Type title on left and date on right. In Footer, insert Page Number > Bottom of Page > select 'Page X of Y'.", "Insert टैब > Header > शीर्षक और तारीख लिखें। Footer में Page Number > Bottom of Page > 'Page X of Y' डालें।", "Insert > Header માં ટાઇટલ અને તારીખ લખો. Footer માં Page Number > 'Page X of Y' ઉમેરો.")),
            PracticalProcedureStep(4, LocalizedText("Set Different First Page", "पहला पृष्ठ भिन्न सेट करें", "પ્રથમ પેજ અલગ સેટ કરો"), LocalizedText("In Header & Footer Tools design ribbon, check 'Different First Page' to ensure cover page remains unnumbered.", "Header & Footer Tools में 'Different First Page' चेक करें ताकि कवर पेज पर नंबर न आए।", "Header & Footer Tools માં 'Different First Page' ટીક કરો જેથી કવર પેજ પર નંબર ન આવે.")),
            PracticalProcedureStep(5, LocalizedText("Insert Watermark and Page Border", "वाटरमार्क और पेज बॉर्डर डालें", "વોટરમાર્ક અને પેજ બોર્ડર ઉમેરો"), LocalizedText("Go to Design tab > Watermark > select 'CONFIDENTIAL 1'. Click Page Borders > select 'Box' > Width '1.5 pt' > click OK.", "Design टैब > Watermark > 'CONFIDENTIAL 1' चुनें। Page Borders > 'Box' > '1.5 pt' > OK करें।", "Design > Watermark માં 'CONFIDENTIAL 1' પસંદ કરો. Page Borders માંથી 'Box' બોર્ડર 1.5 pt પસંદ કરી OK આપો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch7/ch7_t2_watermark.jpg",
        imageCaption = LocalizedText(
            "Document with clearly visible diagonal CONFIDENTIAL watermark and custom watermark sidebar menu",
            "दस्तावेज़ जिसमें तिरछा CONFIDENTIAL वाटरमार्क और साइडबार मेनू स्पष्ट दिखाई दे रहा है",
            "સ્પષ્ટ ત્રાસો CONFIDENTIAL વોટરમાર્ક અને સાઇડબાર મેનૂ ધરાવતું ડોક્યુમેન્ટ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Document Page Formatting Observation Table", "दस्तावेज़ पृष्ठ स्वरूपण अवलोकन तालिका", "ડોક્યુમેન્ટ પેજ ફોર્મેટિંગ અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("Formatting Element", "स्वरूपण तत्व", "ફોર્મેટિંગ ઘટક"),
                LocalizedText("Ribbon Location", "रिबन स्थान", "રિબન સ્થાન"),
                LocalizedText("Configured Parameter", "कॉन्फ़िगर किया गया पैरामीटर", "સેટ કરેલ પેરામીટર"),
                LocalizedText("Observed Visual Result", "अवलोकित दृश्य परिणाम", "જોવા મળેલ પરિણામ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Paper Size & Margins", "पेपर आकार और मार्जिन", "પેપર સાઇઝ અને માર્જિન"),
                    LocalizedText("Layout > Page Setup", "Layout > Page Setup", "Layout > Page Setup"),
                    LocalizedText("A4 (210 x 297 mm), Normal 1\" Margins", "A4 (210x297 मिमी), नॉर्मल 1 इंच", "A4 (210x297 mm), નોર્મલ 1 ઇંચ"),
                    LocalizedText("Standardized print boundary across all pages", "सभी पृष्ठों पर मानकीकृत मुद्रण सीमा", "બધા પાના પર પ્રમાણિત પ્રિન્ટિંગ માર્જિન ગોઠવાયું")
                ),
                listOf(
                    LocalizedText("Style Set Palette", "स्टाइल सेट पैलेट", "સ્ટાઇલ સેટ પેલેટ"),
                    LocalizedText("Design > Style Sets", "Design > Style Sets", "Design > Style Sets"),
                    LocalizedText("'Modern' Theme with Calibri fonts", "'Modern' थीम Calibri फ़ॉन्ट के साथ", "'Modern' થીમ Calibri ફોન્ટ સાથે"),
                    LocalizedText("Unified color accents on all headings simultaneously", "सभी शीर्षकों पर एक साथ एकीकृत रंग प्रभाव", "બધા હેડિંગ્સ પર એકસાથે સુમેળભર્યા કલર્સ લાગુ થયા")
                ),
                listOf(
                    LocalizedText("Page Numbering", "पेज नंबरिंग", "પેજ નંબરિંગ"),
                    LocalizedText("Insert > Header & Footer", "Insert > Header & Footer", "Insert > Header & Footer"),
                    LocalizedText("Page X of Y with Different First Page", "Page X of Y, प्रथम पृष्ठ भिन्न", "Page X of Y, પ્રથમ પેજ અલગ"),
                    LocalizedText("Running count on pages 2+; cover page stays clean", "पेज 2 से गिनती शुरू; कवर पेज पर नंबर नहीं", "પેજ 2 થી ગણતરી શરૂ થઈ; કવર પેજ પર નંબર ન આવ્યો")
                ),
                listOf(
                    LocalizedText("Security Watermark", "सुरक्षा वाटरमार्क", "સુરક્ષા વોટરમાર્ક"),
                    LocalizedText("Design > Watermark", "Design > Watermark", "Design > Watermark"),
                    LocalizedText("Diagonal Faint 'CONFIDENTIAL'", "तिरछा हल्का 'CONFIDENTIAL'", "ત્રાસું આછું 'CONFIDENTIAL'"),
                    LocalizedText("Translucent gray text sits behind content on every sheet", "हर पृष्ठ पर टेक्स्ट के पीछे हल्का भूरा टेक्स्ट दिखता है", "દરેક પાના પર લખાણની પાછળ આછો રાખોડી વોટરમાર્ક દેખાય છે")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Check printer capabilities before using borderless Narrow margins, as some physical printers require a minimum 0.25-inch unprintable mechanical grip edge.", "प्रिंटर क्षमताओं की जांच करें क्योंकि कुछ प्रिंटरों को न्यूनतम 0.25 इंच की मार्जिन की आवश्यकता होती है।", "પ્રિન્ટરની ક્ષમતા ચકાસો કારણ કે કેટલાક પ્રિન્ટર 0.25 ઇંચથી ઓછી માર્જિન છાપી શકતા નથી."),
            LocalizedText("Ensure watermark washout is enabled so dark background text does not make foreground document reading difficult.", "सुनिश्चित करें कि वाटरमार्क पारदर्शी (Washout) हो ताकि टेक्स्ट पढ़ने में बाधा न आए।", "વોટરમાર્ક આછો (Washout) રાખો જેથી ઉપરનું લખાણ વાંચવામાં તકલીફ ન પડે."),
            LocalizedText("Do not use heavy dark page colors if the document will eventually be printed on paper, to prevent wasting printer toner.", "कागज़ पर प्रिंट होने वाले दस्तावेजों के लिए गहरे बैकग्राउंड रंग का उपयोग न करें।", "પ્રિન્ટ કરવાના હોય તેવા ડોક્યુમેન્ટમાં ઘાટો બેકગ્રાઉન્ડ કલર ન વાપરો જેથી પ્રિન્ટરની શાહી ન બગડે.")
        ),
        result = LocalizedText(
            "Successfully formatted document pages with standard A4 margins, applied professional Style Sets, inserted running headers/footers with dynamic page numbers, and configured page borders and a protective watermark.",
            "मानक A4 मार्जिन के साथ दस्तावेज़ पृष्ठों को सफलतापूर्वक प्रारूपित किया, स्टाइल सेट लागू किए, पेज नंबर वाले हेडर/फुटर जोड़े और बॉर्डर तथा वाटरमार्क कॉन्फ़िगर किए।",
            "માનક A4 માર્જિન સાથે પેજ સેટઅપ કર્યું, પ્રોફેશનલ સ્ટાઇલ સેટ્સ લગાવ્યા, પેજ નંબર સાથે હેડર/ફૂટર ગોઠવ્યા અને પેજ બોર્ડર તથા વોટરમાર્ક સફળતાપૂર્વક સેટ કર્યા."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What are the default margins for a 'Normal' page setup in Word?", "वर्ड में 'Normal' पेज सेटअप के लिए डिफ़ॉल्ट मार्जिन क्या है?", "વર્ડમાં 'Normal' પેજ સેટઅપ માટે ડિફોલ્ટ માર્જિન શું હોય છે?"), LocalizedText("1 inch (25.4 mm or 2.54 cm) on all four sides: Top, Bottom, Left, and Right.", "चारों तरफ 1 इंच (2.54 सेमी): ऊपर, नीचे, बाएं और दाएं।", "ચારેય બાજુ 1 ઇંચ (2.54 સેમી): ઉપર, નીચે, ડાબે અને જમણે.")),
            PracticalVivaQuestion(2, LocalizedText("What is the difference between Portrait and Landscape orientation?", "पोर्ट्रेट और लैंडस्केप ओरिएंटेशन में क्या अंतर है?", "પોટ્રેટ અને લેન્ડસ્કેપ ઓરિએન્ટેશન વચ્ચે શો તફાવત છે?"), LocalizedText("Portrait is vertical (taller than wide), while Landscape is horizontal (wider than tall).", "पोर्ट्रेट लंबवत (ऊंचाई अधिक) होता है, जबकि लैंडस्केप क्षैतिज (चौड़ाई अधिक) होता है।", "પોટ્રેટ ઊભું પાનું છે અને લેન્ડસ્કેપ આડું પાનું છે.")),
            PracticalVivaQuestion(3, LocalizedText("What is the standard size of A4 paper in millimeters?", "मिलीमीटर में A4 पेपर का मानक आकार क्या है?", "મિલીમીટરમાં A4 પેપરનું સાઇઝ શું છે?"), LocalizedText("210 mm width by 297 mm height.", "210 मिमी चौड़ाई और 297 मिमी ऊंचाई।", "210 mm પહોળાઈ અને 297 mm ઊંચાઈ.")),
            PracticalVivaQuestion(4, LocalizedText("Why should you enable 'Different First Page' in Header & Footer settings?", "हेडर और फुटर सेटिंग्स में 'Different First Page' क्यों सक्षम करना चाहिए?", "હેડર-ફૂટરમાં 'Different First Page' કેમ ચાલુ રાખવું જોઈએ?"), LocalizedText("To prevent headers, footers, and page numbers from appearing on the title or cover page.", "ताकि शीर्षक या कवर पेज पर हेडर, फुटर और पेज नंबर न दिखाई दें।", "જેથી કવર પેજ કે ટાઇટલ પેજ પર હેડર, ફૂટર કે પેજ નંબર ન છપાય.")),
            PracticalVivaQuestion(5, LocalizedText("What is a Style Set in Microsoft Word?", "माइक्रोसॉफ्ट वर्ड में स्टाइल सेट क्या है?", "માઈક્રોસોફ્ટ વર્ડમાં સ્ટાઇલ સેટ શું છે?"), LocalizedText("A pre-designed combination of font styles, heading colors, and paragraph spacing applied document-wide.", "फ़ॉन्ट शैलियों, शीर्षक रंगों और स्पेसिंग का पूर्व-डिज़ाइन किया गया संयोजन।", "ફોન્ટ્સ, હેડિંગ કલર્સ અને સ્પેસિંગનું અગાઉથી તૈયાર કરેલું સંયોજન.")),
            PracticalVivaQuestion(6, LocalizedText("Where does a watermark appear in relation to document text?", "वाटरमार्क दस्तावेज़ टेक्स्ट के सापेक्ष कहाँ दिखाई देता है?", "વોટરમાર્ક ડોક્યુમેન્ટ લખાણના સંદર્ભમાં ક્યાં દેખાય છે?"), LocalizedText("Behind the text as a faint, semitransparent background layer.", "टेक्स्ट के पीछे एक हल्की, अर्ध-पारदर्शी पृष्ठभूमि परत के रूप में।", "લખાણની પાછળ આછા, પારદર્શક બેકગ્રાઉન્ડ લેયર તરીકે.")),
            PracticalVivaQuestion(7, LocalizedText("How do you edit an existing Header in Word?", "वर्ड में किसी मौजूदा हेडर को कैसे संपादित किया जाता है?", "વર્ડમાં હયાત હેડરને કેવી રીતે એડિટ કરશો?"), LocalizedText("Double-click within the top margin area of any page to open Header & Footer Tools.", "हेडर टूल्स खोलने के लिए किसी भी पृष्ठ के शीर्ष मार्जिन पर डबल-क्लिक करें।", "કોઈપણ પેજના ઉપરના માર્જિનમાં ડબલ ક્લિક કરવાથી હેડર એડિટ થાય છે.")),
            PracticalVivaQuestion(8, LocalizedText("What is a Gutter margin used for?", "गटर मार्जिन (Gutter Margin) का उपयोग किस लिए किया जाता है?", "ગટર માર્જિનનો ઉપયોગ શા માટે થાય છે?"), LocalizedText("To allocate extra margin space on the binding edge (left or top) for binding or stapling.", "बाइंडिंग या स्टेपलिंग के लिए बाइंडिंग किनारे पर अतिरिक्त जगह छोड़ने के लिए।", "બાઇન્ડિંગ કે સ્ટેપલિંગ માટે કિનારે વધારાની જગ્યા રાખવા.")),
            PracticalVivaQuestion(9, LocalizedText("Can an image be used as a watermark in Word?", "क्या वर्ड में किसी छवि को वाटरमार्क के रूप में उपयोग किया जा सकता है?", "શું ચિત્રને વોટરમાર્ક તરીકે વાપરી શકાય?"), LocalizedText("Yes, by choosing Custom Watermark > Picture Watermark and browsing for an image.", "हाँ, Custom Watermark > Picture Watermark चुनकर छवि का चयन किया जा सकता है।", "હા, Custom Watermark > Picture Watermark પસંદ કરીને ફોટો મૂકી શકાય છે.")),
            PracticalVivaQuestion(10, LocalizedText("What happens if you type a manual number '1' in the footer?", "यदि आप फुटर में मैन्युअल रूप से नंबर '1' टाइप करते हैं तो क्या होता है?", "જો તમે ફૂટરમાં હાથેથી '1' લખો તો શું થશે?"), LocalizedText("The number '1' will erroneously repeat on every single page of the document.", "नंबर '1' दस्तावेज़ के हर एक पेज पर गलत तरीके से दोहराया जाएगा।", "ડોક્યુમેન્ટના દરેક પાના પર ભૂલથી '1' જ નંબર છપાઈ જશે."))
        ),
        importantPoints = listOf(
            LocalizedText("Always format documents using standard paper sizes (A4) before adding heavy tables or wide graphics.", "बड़ी तालिकाएं जोड़ने से पहले हमेशा मानक पेपर आकार (A4) सेट करें।", "મોટા ટેબલ ઉમેરતાં પહેલાં હંમેશા પેપર સાઇઝ A4 સેટ કરી લો."),
            LocalizedText("Dynamic Page Number fields are required so pages renumber automatically when content expands.", "सामग्री बढ़ने पर पेज नंबर स्वचालित रूप से अपडेट होने के लिए डायनाમિક फ़ील्ड आवश्यक हैं।", "લખાણ વધે ત્યારે પાના નંબર આપોઆપ બદલાય તે માટે ડાયનામિક પેજ નંબર ફીલ્ડ જ વાપરો."),
            LocalizedText("Keep watermarks subtle and semitransparent to ensure the text remains legible.", "वाटरमार्क को हमेशा हल्का रखें ताकि मुख्य टेक्स्ट आसानी से पढ़ा जा सके।", "વોટરમાર્ક હંમેશા આછો રાખો જેથી મુખ્ય લખાણ વાંચવામાં અડચણ ન પડે.")
        )
    )

    // =========================================================================
    // TOPIC 3: Save and Share Documents
    // =========================================================================
    private val topic3 = PracticalTopic(
        id = 3,
        topicNumber = "7.3",
        title = LocalizedText(
            "Save and share documents",
            "दस्तावेज़ों को सहेजना और साझा करना",
            "ડોક્યુમેન્ટ્સને સેવ અને શેર કરવા"
        ),
        shortDescription = LocalizedText(
            "Save in alternative file formats (DOCX, PDF, RTF, TXT); configure author metadata properties; modify print settings (copies, collation, page ranges); share electronically via cloud and email.",
            "वैकल्पिक फ़ाइल प्रारूपों (DOCX, PDF, RTF) में सहेजें; लेखक मेटाडेटा गुण कॉन्फ़िगर करें; प्रिंट सेटिंग्स संशोधित करें; क्लाउड और ईमेल से साझा करें।",
            "વૈકલ્પિક ફોર્મેટ્સ (DOCX, PDF, RTF) માં સેવ કરો; લેખક મેટાડેટા સેટ કરો; પ્રિન્ટ સેટિંગ્સ બદલો; ક્લાઉડ અને ઇમેઇલથી શેર કરો."
        ),
        aim = LocalizedText(
            "To understand document storage formats, metadata property configuration, print parameter management, and electronic document sharing workflows in modern office environments.",
            "दस्तावेज़ भंडारण प्रारूपों, मेटाडेटा कॉन्फ़िगरेशन, मुद्रण मापदंडों और आधुनिक इलेक्ट्रॉनिक साझाकरण वर्कफ़्लो को समझना।",
            "ડોક્યુમેન્ટ સ્ટોરેજ ફોર્મેટ્સ, મેટાડેટા પ્રોપર્ટીઝ, પ્રિન્ટ સેટિંગ્સ અને ક્લાઉડ/ઇમેઇલ શેરિંગ પદ્ધતિઓનો અભ્યાસ કરવો."
        ),
        learningObjectives = listOf(
            LocalizedText("Save documents in alternative formats including Word Document (.docx), PDF (.pdf), Rich Text (.rtf), and Plain Text (.txt).", "विभिन्न प्रारूपों (.docx, .pdf, .rtf, .txt) में दस्तावेज़ सहेजना।", "જુદા જુદા ફોર્મેટ્સ (.docx, .pdf, .rtf, .txt) માં દસ્તાવેજ સેવ કરવો."),
            LocalizedText("Inspect and modify document properties including Title, Subject, Author, Tags, and Categories.", "शीर्षक, विषय, लेखक और टैग जैसे दस्तावेज़ गुणों को संशोधित करना।", "ટાઇટલ, વિષય, લેખક અને ટેગ્સ જેવી પ્રોપર્ટીઝ સુધારવી."),
            LocalizedText("Configure print settings: printer selection, page ranges (e.g., 1, 3, 5-8), collated copies, and duplex printing.", "प्रिंट सेटिंग्स: प्रिंटर चयन, पेज रेंज, कोलेटेड प्रतियां और डुપ્લેક્સ प्रिंटिंग।", "પ્રિન્ટ સેટિંગ્સ: પ્રિન્ટર પસંદગી, પેજ રેન્જ, કોલેટેડ કોપી અને ડુપ્લેક્સ પ્રિન્ટિંગ."),
            LocalizedText("Share documents electronically using email attachments and OneDrive cloud collaboration links.", "ईमेल अटैचमेंट और वनड्राइव क्लाउड लिंक से दस्तावेज़ साझा करना।", "ઇમેઇલ એટેચમેન્ટ અને OneDrive ક્લાઉડ લિંક વડે દસ્તાવેજ શેર કરવો.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word or LibreOffice Writer installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર ધરાવતો કમ્પ્યુટર"),
            LocalizedText("Installed printer driver (or virtual Microsoft Print to PDF driver)", "प्रिंटर ड्राइवर या वर्चुअल पीडीएफ ड्राइवर", "પ્રિન્ટર ડ્રાઇવર અથવા વર્ચ્યુઅલ પીડીએફ ડ્રાઇવર"),
            LocalizedText("Active internet connection for cloud and email demonstration", "इंटरनेट कनेक्शन", "ઇન્ટરનેટ કનેક્શન")
        ),
        introduction = LocalizedText(
            "Completing a document is only half the work; delivering it correctly to recipients is equally critical. In professional administrative environments, COPA trainees must know when to save in native .docx versus distribution-safe PDF, how to embed metadata properties for file archiving, how to configure high-volume print jobs without paper waste, and how to distribute files securely via cloud links or email attachments.",
            "दस्तावेज़ तैयार करने के बाद उसे सही ढंग से सहेजना और वितरित करना अत्यंत महत्वपूर्ण है। छात्रों को पता होना चाहिए कि कब .docx और कब PDF का उपयोग करना है, मेटाडेटा कैसे जोड़ना है, प्रिंट सेटिंग्स कैसे कॉन्फ़िगर करनी हैं और क्लाउड या ईमेल से सुरक्षित साझाकरण कैसे करना है।",
            "ડોક્યુમેન્ટ બનાવ્યા પછી યોગ્ય ફોર્મેટમાં સાચવવું અને મોકલવું અનિવાર્ય છે. .docx અને PDF વચ્ચેનો તફાવત, ફાઇલ મેટાડેટા, પ્રિન્ટ સેટિંગ્સ અને ક્લાઉડ/ઇમેઇલ શેરિંગ ઓફિસ કામકાજ માટે પાયાના કૌશલ્યો છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Save Documents in Alternative File Formats", "1. वैकल्पिक फ़ाइल प्रारूपों में दस्तावेज़ सहेजना", "1. વૈકલ્પિક ફોર્મેટ્સમાં ડોક્યુમેન્ટ સેવ કરવું"),
                content = LocalizedText(
                    "Pressing F12 or choosing File > Save As opens the save dialog. The 'Save as type' dropdown offers: Word Document (*.docx) for editable native work; PDF (*.pdf) for finalized non-editable distribution across all devices; Rich Text Format (*.rtf) for cross-program word processor compatibility; and Plain Text (*.txt) for stripping all styling down to raw characters.",
                    "F12 या File > Save As दबाने से संवाद बॉक्स खुलता है। Save as type में: Word Document (*.docx) संपादन के लिए; PDF (*.pdf) वितरण के लिए; Rich Text Format (*.rtf) अन्य प्रोग्रामों के लिए; और Plain Text (*.txt) केवल सादे टेक्स्ट के लिए उपलब्ध हैं।",
                    "F12 અથવા File > Save As થી સેવ ડાયલોગ ખુલે છે. .docx એડિટિંગ માટે, .pdf ફાઇનલ વિતરણ માટે, .rtf અન્ય પ્રોગ્રામ્સ સાથે સુસંગતતા માટે અને .txt માત્ર સાદા લખાણ માટે વપરાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("PDF protects font layouts from shifting when opened on different computers.", "पीडीएफ विभिन्न कंप्यूटरों पर खोलने पर फोंट और लेआउट को बिगड़ने से बचाता है।", "પીડીએફ બીજા કોમ્પ્યુટરમાં ખોલવા છતાં ફોર્મેટિંગ બગડવા દેતું નથી."),
                    LocalizedText("Word 97-2003 (*.doc) remains for compatibility with legacy government systems.", "वर्ड 97-2003 (*.doc) पुरानी प्रणालियों के लिए उपयोगी है।", "જૂની સિસ્ટમ્સ માટે .doc ફોર્મેટ વપરાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t3_save_as_formats.jpg",
                imageCaption = LocalizedText(
                    "Save As dialog box with 'Save as type' dropdown showing DOCX, PDF, RTF, and TXT options",
                    "सेव एज़ संवाद बॉक्स 'Save as type' ड्रॉपडाउन के साथ DOCX, PDF, RTF और TXT विकल्प दिखाता हुआ",
                    "સેવ એઝ ડાયલોગ બોક્સ જેમાં DOCX, PDF, RTF અને TXT ફોર્મેટ્સ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Modify Basic Document Properties (Metadata)", "2. बुनियादी दस्तावेज़ गुण (मेटाडेटा) संशोधित करना", "2. ડોક્યુમેન્ટ પ્રોપર્ટીઝ (મેટાડેટા) સુધારવી"),
                content = LocalizedText(
                    "Metadata describes information about the document without showing inside the body paragraphs. Located under File > Info > Properties, authors can record Title, Subject, Tags (keywords for desktop search indexing), Author, Company, and Comments. Windows Explorer and document management systems index these properties for instant file searching.",
                    "मेटाडेटा दस्तावेज़ के बारे में जानकारी का वर्णन करता है। File > Info > Properties में लेखक शीर्षक, विषय, टैग (सर्च कीवर्ड), लेखक और टिप्पणियां दर्ज कर सकता है। विंडोज सर्च इन गुणों का उपयोग करके फ़ाइलों को तुरंत खोजता है।",
                    "મેટાડેટા ડોક્યુમેન્ટની માહિતી દર્શાવે છે. File > Info > Properties માં Title, Subject, Tags અને Author સેટ કરી શકાય છે, જેનાથી કોમ્પ્યુટરમાં ફાઇલ ઝડપથી સર્ચ થઈ શકે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Tags enable instant search retrieval across thousands of shared institutional files.", "टैग साझा की गई हजारों फाइलों में से तुरंत खोजने में मदद करते हैं।", "ટેગ્સ વડે હજારો ફાઇલોમાંથી ચોક્કસ ફાઇલ તરત શોધી શકાય છે."),
                    LocalizedText("Properties panel displays live statistics: file size, page count, word count, and editing time.", "पैनल फ़ाइल आकार, पृष्ठ संख्या, शब्द संख्या और संपादन समय दिखाता है।", "પ્રોપર્ટીઝ પેનલ ફાઇલ સાઇઝ, પેજ કાઉન્ટ, વર્ડ કાઉન્ટ અને એડિટિંગ સમય દર્શાવે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t3_doc_properties.jpg",
                imageCaption = LocalizedText(
                    "Document Properties panel in File Info displaying Title, Tags, Author, and Word Count statistics",
                    "फ़ाइल इन्फो में डॉक्यूमेंट प्रॉपर्टीज पैनल: शीर्षक, टैग, लेखक और शब्द गणना आंकड़े",
                    "ફાઇલ ઇન્ફોમાં ડોક્યુમેન્ટ પ્રોપર્ટીઝ પેનલ જેમાં ટાઇટલ, ટેગ્સ, લેખક અને આંકડા દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Modify Print Settings and Print Preview", "3. प्रिंट सेटिंग्स और प्रिंट पूर्वावलोकन संशोधित करना", "3. પ્રિન્ટ સેટિંગ્સ અને પ્રિન્ટ પ્રીવ્યૂ"),
                content = LocalizedText(
                    "Pressing Ctrl + P opens the unified Print window. Left pane controls: Copies (quantity), Printer selection, Pages range (e.g., '1, 3, 5-8' prints page 1, page 3, and pages 5 through 8), Collated vs Uncollated, Duplex (Print on Both Sides), Orientation, and Paper Size. Right pane provides a full-fidelity Print Preview with zoom controls.",
                    "Ctrl + P एकीकृत प्रिंट विंडो खोलता है। बायाँ फलक प्रतियां, प्रिंटर चयन, पेज रेंज ('1, 3, 5-8'), कोलेटेड, डुप्लेक्स और ओरिएंटेशन को नियंत्रित करता है। दायाँ फलक प्रिंट पूर्वावलोकन दिखाता है।",
                    "Ctrl + P થી પ્રિન્ટ વિન્ડો ખુલે છે. ડાબી બાજુ કોપી સંખ્યા, પ્રિન્ટર, પેજ રેન્જ ('1, 3, 5-8'), કોલેટેડ અને પેપર સાઇઝ સેટ થાય છે. જમણી બાજુ પ્રિન્ટ પ્રીવ્યૂ દેખાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Collated (1,2,3  1,2,3) prints complete sets sequentially, saving manual sorting effort.", "कोलेटेड पूरे सेट को क्रम से प्रिंट करता है, जिससे मैन्युअल छँटाई की आवश्यकता नहीं होती।", "કોલેટેડ આખો સેટ ક્રમમાં પ્રિન્ટ કરે છે જેથી પાછળથી પેજ ગોઠવવા પડતા નથી."),
                    LocalizedText("Print Preview prevents costly paper and toner waste by catching layout errors before printing.", "प्रिंट पूर्वावलोकन छपाई से पहले लेआउट त्रुटियों को पकड़कर कागज़ की बर्बादी रोकता है।", "પ્રિન્ટ પ્રીવ્યૂથી છાપતાં પહેલાં જ ભૂલો પકડાઈ જાય છે અને કાગળ બગડતો નથી.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t3_print_settings.jpg",
                imageCaption = LocalizedText(
                    "Print settings window showing Copies, Printer, Custom Page Range, Collated options, and Live Print Preview",
                    "प्रिंट सेटिंग्स विंडो: प्रतियां, प्रिंटर, कस्टम पेज रेंज, कोलेटेड विकल्प और लाइव प्रिंट पूर्वावलोकन",
                    "પ્રિન્ટ સેટિંગ્સ વિન્ડો જેમાં કોપી, પ્રિન્ટર, કસ્ટમ પેજ રેન્જ, કોલેટેડ અને પ્રિન્ટ પ્રીવ્યૂ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Share Documents Electronically (Cloud & Email)", "4. दस्तावेज़ों को इलेक्ट्रॉनिक रूप से साझा करना (क्लाउड एवं ईमेल)", "4. ઇલેક્ટ્રોનિકલી ડોક્યુમેન્ટ શેર કરવું (ક્લાઉડ અને ઇમેઇલ)"),
                content = LocalizedText(
                    "Clicking the Share button (top-right corner or File > Share) offers modern electronic distribution channels: Share via OneDrive Link sends a cloud URL allowing team members to co-author in real time with permission controls (View only vs Can Edit); Attach a Copy sends the file as an email attachment in either original Word (.docx) or finalized PDF format.",
                    "Share बटन पर क्लिक करने से आधुनिक साझाकरण विकल्प मिलते हैं: OneDrive लिंक से टीम के सदस्य रीयल-टाइम में एक साथ संपादन कर सकते हैं; Attach a Copy ईमेल अटैचमेंट के रूप में .docx या .pdf भेजता है।",
                    "Share બટનથી બે મુખ્ય વિકલ્પો મળે છે: OneDrive લિંક વડે ટીમ મેમ્બર્સ એકસાથે કામ કરી શકે છે અને Attach a Copy વડે સીધો ઇમેઇલ એટેચમેન્ટ તરીકે .docx કે .pdf મોકલી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Cloud links avoid duplicate email file attachments and version confusion.", "क्लाउड लिंक अलग-अलग फाइलों के भ्रम और ईमेल स्टोरेज की बचत करता है।", "ક્લાઉડ લિંકથી ફાઇલના અલગ અલગ વર્ઝન બનવાનો ડખો થતો નથી."),
                    LocalizedText("Permissions can be revoked or password-protected at any time.", "अनुमतियों को किसी भी समय बदला या पासवर्ड द्वारा सुरक्षित किया जा सकता है।", "પરમિશન ગમે ત્યારે બદલી કે પાસવર્ડ પ્રોટેક્ટ કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t3_share_cloud_email.jpg",
                imageCaption = LocalizedText(
                    "Electronic document sharing dialog showing OneDrive cloud sharing options and Email attachment workflow",
                    "इलेक्ट्रॉनिक दस्तावेज़ साझाकरण संवाद: वनड्राइव क्लाउड विकल्प और ईमेल अटैचमेंट वर्कफ़्लो",
                    "ઇલેક્ટ્રોનિક શેરિંગ ડાયલોગ જેમાં OneDrive ક્લાઉડ શેરિંગ અને ઇમેઇલ એટેચમેન્ટ દર્શાવેલ છે"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Export Document as PDF", "दस्तावेज़ को पीडीएफ में निर्यात करें", "ડોક્યુમેન્ટ પીડીએફ તરીકે એક્સપોર્ટ કરો"), LocalizedText("Press F12, set 'Save as type' to 'PDF (*.pdf)', specify file name, and click Save. Verify the document opens in a PDF reader with identical layout.", "F12 दबाएं, 'Save as type' में 'PDF (*.pdf)' चुनें और Save पर क्लिक करें।", "F12 દબાવી 'Save as type' માં 'PDF (*.pdf)' પસંદ કરી Save આપો.")),
            PracticalProcedureStep(2, LocalizedText("Configure Document Properties", "दस्तावेज़ गुण कॉन्फ़िगर करें", "ડોક્યુમેન્ટ પ્રોપર્ટીઝ સેટ કરો"), LocalizedText("Go to File > Info > click Properties > Advanced Properties. In Summary tab, type Title: 'COPA Practical Report', Author: 'Student Name', Subject: 'Office Practice'. Click OK.", "File > Info > Properties > Advanced Properties में Title, Author और Subject दर्ज करें।", "File > Info > Properties માં Title, Author અને Subject દાખલ કરી OK આપો.")),
            PracticalProcedureStep(3, LocalizedText("Configure Print Custom Range", "प्रिंट कस्टम रेंज कॉन्फ़िगर करें", "પ્રિન્ટ કસ્ટમ રેન્જ સેટ કરો"), LocalizedText("Press Ctrl + P. In Settings, change 'Print All Pages' to 'Custom Print' and enter '1, 3, 5-8'. Observe Print Preview updating page boundaries.", "Ctrl + P दबाएं। 'Custom Print' में '1, 3, 5-8' दर्ज करें और पूर्वावलोकन देखें।", "Ctrl + P દબાવો. Custom Print માં '1, 3, 5-8' લખી પ્રિન્ટ પ્રીવ્યૂ ચકાસો.")),
            PracticalProcedureStep(4, LocalizedText("Set Collation Options", "कोलेशन विकल्प सेट करें", "કોલેશન સેટિંગ્સ સેટ કરો"), LocalizedText("Set Copies to '3', ensure 'Collated (1,2,3  1,2,3)' is selected rather than Uncollated.", "Copies में '3' दर्ज करें और 'Collated' विकल्प सुनिश्चित करें।", "Copies માં '3' લખો અને 'Collated' વિકલ્પ પસંદ થયેલ છે તે ચકાસો.")),
            PracticalProcedureStep(5, LocalizedText("Share Document via Email", "ईमेल द्वारा दस्तावेज़ साझा करें", "ઇમેઇલ દ્વારા ડોક્યુમેન્ટ શેર કરો"), LocalizedText("Click File > Share > Email > select 'Send as PDF'. Confirm the default email client launches with the PDF attached automatically.", "File > Share > Email > 'Send as PDF' चुनें और सत्यापित करें कि ईमेल क्लाइंट खुलता है।", "File > Share > Email > 'Send as PDF' પસંદ કરો અને ઈમેઈલ એટેચમેન્ટ ચકાસો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch7/ch7_t3_export_share_summary.jpg",
        imageCaption = LocalizedText(
            "Save, Export & Share Summary: PDF/RTF Formats, Document Metadata, Custom Print Range, and Cloud Sharing",
            "सहेजें, निर्यात और साझा सारांश: PDF/RTF प्रारूप, मेटाडेटा, कस्टम प्रिंट रेंज और क्लाउड शेयरिंग",
            "સેવ, એક્સપોર્ટ અને શેર સારાંશ: PDF/RTF ફોર્મેટ્સ, ડોક્યુમેન્ટ મેટાડેટા, કસ્ટમ પ્રિન્ટ અને ક્લાઉડ શેરિંગ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Save, Metadata & Print Settings Observation Table", "सहेजें, मेटाडेटा और प्रिंट सेटिंग्स अवलोकन तालिका", "સેવ, મેટાડેટા અને પ્રિન્ટ સેટિંગ્સ અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("Task / Operation", "कार्य / ऑपरेशन", "કાર્ય / ઓપરેશન"),
                LocalizedText("Command Path", "कमांड पथ", "કમાન્ડ પાથ"),
                LocalizedText("Settings Applied", "लागू सेटिंग्स", "લાગુ કરેલ સેટિંગ્સ"),
                LocalizedText("Observed Result", "अवलोकित परिणाम", "જોવા મળેલ પરિણામ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Save as PDF", "पीडीएफ के रूप में सहेजें", "પીડીએફ તરીકે સેવ"),
                    LocalizedText("File > Save As / F12", "File > Save As / F12", "File > Save As / F12"),
                    LocalizedText("Save as type: PDF (*.pdf)", "प्रारूप: PDF (*.pdf)", "ફોર્મેટ: PDF (*.pdf)"),
                    LocalizedText("Generates fixed-layout file viewable on all platforms", "सभी प्लेटफार्मों पर देखने योग्य स्थिर लेआउट फ़ाइल बनाता है", "બધા પ્લેટફોર્મ પર ખોલી શકાય તેવી ફિક્સ લેઆઉટ ફાઇલ બની")
                ),
                listOf(
                    LocalizedText("Update Metadata", "मेटाडेटा अपडेट करें", "મેટાડેટા અપડેટ"),
                    LocalizedText("File > Info > Properties", "File > Info > Properties", "File > Info > Properties"),
                    LocalizedText("Title, Author, Subject, Tags", "शीर्षक, लेखक, विषय, टैग", "ટાઇટલ, લેખક, વિષય, ટેગ્સ"),
                    LocalizedText("Properties visible in Windows file search and Explorer details", "विंडोज सर्च और एक्सप्लोरर में गुण दिखाई देते हैं", "વિન્ડોઝ એક્સપ્લોરરમાં ફાઇલ પ્રોપર્ટીઝ તરત દેખાઈ")
                ),
                listOf(
                    LocalizedText("Custom Print Range", "कस्टम प्रिंट रेंज", "કસ્ટમ પ્રિન્ટ રેન્જ"),
                    LocalizedText("Ctrl + P > Settings", "Ctrl + P > Settings", "Ctrl + P > Settings"),
                    LocalizedText("Pages: '1, 3, 5-8', Collated", "पेज: '1, 3, 5-8', कोलेटेड", "પેજ: '1, 3, 5-8', કોલેટેડ"),
                    LocalizedText("Print spooler filters pages accurately in sequential sets", "प्रिंट स्पूलर पृष्ठों को सटीक रूप से क्रमबद्ध सेट में भेजता है", "પ્રિન્ટ સ્プールરમાં માત્ર પસંદ કરેલા પાના જ ક્રમમાં ગયા")
                ),
                listOf(
                    LocalizedText("Cloud Share Link", "क्लाउड शेयर लिंक", "ક્લાઉડ શેર લિંક"),
                    LocalizedText("File > Share > OneDrive", "File > Share > OneDrive", "File > Share > OneDrive"),
                    LocalizedText("Specific People / Can Edit", "विशिष्ट लोग / संपादन अनुमति", "ચોક્કસ લોકો / એડિટિંગ પરમિશન"),
                    LocalizedText("Sends secure web link for real-time team co-authoring", "रीयल-टाइम टीम संपादन के लिए सुरक्षित वेब लिंक भेजता है", "લાઈવ ટીમ કો-ઓથરિંગ માટે સુરક્ષિત લિંક બની ગઈ")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Always maintain an editable master copy in .docx format before exporting to PDF, as PDFs are difficult to re-edit.", "पीडीएफ में निर्यात करने से पहले हमेशा .docx में एक मास्टर कॉपी सुरक्षित रखें।", "પીડીએફ બનાવતાં પહેલાં હંમેશા મૂળ .docx ફાઇલ સાચવી રાખો જેથી ભવિષ્યમાં સુધારો કરી શકાય."),
            LocalizedText("Review Document Properties before emailing externally to ensure internal draft notes or private author names are not shared inadvertently.", "बाहरी रूप से भेजने से पहले दस्तावेज़ गुणों की समीक्षा करें ताकि कोई निजी जानकारी लीक न हो।", "બહાર ફાઇલ મોકલતાં પહેલાં પ્રોપર્ટીઝ તપાસી લો જેથી કોઈ અંગત માહિતી બહાર ન જાય."),
            LocalizedText("Verify the active printer name in Ctrl + P before clicking Print to avoid accidentally sending confidential files to a public network printer.", "प्रिंट करने से पहले हमेशा प्रिंटर का नाम जांचें ताकि फाइल गलत प्रिंटर पर न जाए।", "પ્રિન્ટ આપતાં પહેલાં પ્રિન્ટરનું નામ ચકાસી લો જેથી ફાઇલ ખોટા પ્રિન્ટરમાં ન ચાલી જાય.")
        ),
        result = LocalizedText(
            "Successfully saved documents into alternative formats (PDF, RTF, TXT), populated descriptive document metadata properties, configured custom print ranges and collation, and shared files via email attachment and cloud links.",
            "दस्तावेज़ों को वैकल्पिक प्रारूपों (PDF, RTF) में सफलतापूर्वक सहेजा, मेटाडेटा गुण जोड़े, कस्टम प्रिंट रेंज कॉन्फ़िगर की और ईमेल तथा क्लाउड लिंक से फ़ाइलें साझा कीं।",
            "ડોક્યુમેન્ટને વૈકલ્પિક ફોર્મેટ્સ (PDF, RTF) માં સેવ કર્યું, મેટાડેટા પ્રોપર્ટીઝ ઉમેરી, કસ્ટમ પ્રિન્ટ રેન્જ સેટ કરી અને ઇમેઇલ તથા ક્લાઉડ લિંક દ્વારા સફળતાપૂર્વક શેર કર્યું."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the main advantage of saving a document as PDF?", "दस्तावेज़ को पीडीएफ के रूप में सहेजने का मुख्य लाभ क्या है?", "ડોક્યુમેન્ટને પીડીએફ તરીકે સેવ કરવાનો મુખ્ય ફાયદો શો છે?"), LocalizedText("It preserves fonts, images, and formatting across all devices and prevents accidental editing.", "यह सभी डिवाइसों पर फोंट और लेआउट को बनाए रखता है और अनपेक्षित संपादन को रोकता है।", "તે બધા ડિવાઇસ પર અસલ ફોર્મેટિંગ જાળવી રાખે છે અને અનધિકૃત ફેરફાર રોકે છે.")),
            PracticalVivaQuestion(2, LocalizedText("What does RTF stand for in word processing?", "वर्ड प्रोसेसिंग में RTF का पूर्ण रूप क्या है?", "વર્ડ પ્રોસેસિંગમાં RTF નું પૂરું નામ શું છે?"), LocalizedText("Rich Text Format, a cross-platform document format compatible with most word processors.", "Rich Text Format, अधिकांश वर्ड प्रोसेसर के साथ संगत एक क्रॉस-प्लेटफ़ॉर्म प्रारूप।", "Rich Text Format, જે મોટાભાગના વર્ડ પ્રોસેસર્સ સાથે સુસંગત છે.")),
            PracticalVivaQuestion(3, LocalizedText("Where can you view the Total Editing Time of a document?", "दस्तावेज़ का कुल संपादन समय (Total Editing Time) कहाँ देखा जा सकता है?", "ડોક્યુમેન્ટનો કુલ એડિટિંગ સમય ક્યાં જોઈ શકાય છે?"), LocalizedText("Under File > Info > Properties panel on the right.", "File > Info में दाईं ओर Properties पैनल के अंतर्गत।", "File > Info માં જમણી બાજુ પ્રોપર્ટીઝ પેનલમાં.")),
            PracticalVivaQuestion(4, LocalizedText("What does 'Collated' printing mean?", "'कोलेटेड' (Collated) प्रिंटिंग का क्या अर्थ है?", "'કોલેટેડ' (Collated) પ્રિન્ટિંગ એટલે શું?"), LocalizedText("Printing complete sets in numerical order (1, 2, 3... 1, 2, 3) rather than all copies of page 1 first.", "पूरे सेट को संख्यात्मक क्रम में प्रिंट करना (1, 2, 3... 1, 2, 3)।", "દરેક આખો સેટ ક્રમમાં (1, 2, 3... 1, 2, 3) છાપવો.")),
            PracticalVivaQuestion(5, LocalizedText("What is the keyboard shortcut for the 'Save As' command?", "'Save As' कमांड के लिए कीबोर्ड शॉर्टकट क्या है?", "'Save As' માટે શોર્ટકટ કી કઈ છે?"), LocalizedText("The F12 key directly opens the Save As dialog box.", "F12 कुंजी सीधे सेव एज़ संवाद बॉक्स खोलती है।", "F12 કી સીધું Save As ડાયલોગ બોક્સ ખોલે છે.")),
            PracticalVivaQuestion(6, LocalizedText("How do you specify pages 2, 4, 6, 7, and 8 in the print page range?", "प्रिंट पेज रेंज में पेज 2, 4, 6, 7 और 8 को कैसे निर्दिष्ट करते हैं?", "પ્રિન્ટ પેજ રેન્જમાં પેજ 2, 4, 6, 7 અને 8 કેવી રીતે લખાય?"), LocalizedText("Enter '2, 4, 6-8' in the Pages field.", "Pages फ़ील्ड में '2, 4, 6-8' टाइप करें।", "Pages ફીલ્ડમાં '2, 4, 6-8' લખીને.")),
            PracticalVivaQuestion(7, LocalizedText("What is metadata in a document file?", "दस्तावेज़ फ़ाइल में मेटाडेटा क्या है?", "ડોક્યુમેન્ટ ફાઇલમાં મેટાડેટા એટલે શું?"), LocalizedText("Data about data, such as author name, title, keywords, creation date, and subject.", "डेटा के बारे में डेटा, जैसे लेखक का नाम, शीर्षक, कीवर्ड और निर्माण तिथि।", "ડેટા વિશેની માહિતી, જેમ કે લેખકનું નામ, ટાઇટલ, વિષય અને તારીખ.")),
            PracticalVivaQuestion(8, LocalizedText("What is the difference between sharing via cloud link versus email attachment?", "क्लाउड लिंक और ईमेल अटैचमेंट द्वारा साझा करने में क्या अंतर है?", "ક્લાઉડ લિંક અને ઇમેઇલ એટેચમેન્ટ વચ્ચે શો તફાવત છે?"), LocalizedText("Cloud links allow real-time co-authoring on a single file; email attachments send separate static copies.", "क्लाउड लिंक एक ही फ़ाइल पर सह-लेखन की अनुमति देता है; ईमेल अलग प्रतियां भेजता है।", "ક્લાઉડ લિંકથી એક જ ફાઇલ પર સહકાર્ય થાય છે જ્યારે ઇમેઇલથી અલગ નકલો બને છે.")),
            PracticalVivaQuestion(9, LocalizedText("What is duplex printing?", "डुप्लेक्स प्रिंटिंग (Duplex Printing) क्या है?", "ડુપ્લેક્સ પ્રિન્ટિંગ એટલે શું?"), LocalizedText("Printing automatically on both sides of a single sheet of paper.", "कागज़ के एक ही पन्ने के दोनों ओर स्वचालित रूप से छपाई करना।", "કાગળની બંને બાજુએ આપમેળે છાપકામ કરવું.")),
            PracticalVivaQuestion(10, LocalizedText("What is the extension of modern Microsoft Word documents?", "आधुनिक माइक्रोसॉफ्ट वर्ड दस्तावेजों का एक्सटेंशन क्या है?", "આધુનિક માઈક્રોસોફ્ટ વર્ડ ડોક્યુમેન્ટનું એક્સટેન્શન શું છે?"), LocalizedText(".docx (Office Open XML document).", ".docx (ऑफिस ओपन एक्सएमएल डॉक्यूमेंट)।", ".docx (Office Open XML document)."))
        ),
        importantPoints = listOf(
            LocalizedText("PDF is the universal standard for sharing resumes, invoices, and official reports.", "रिज्यूमे, इनवॉइस और आधिकारिक रिपोर्ट भेजने के लिए पीडीएफ सार्वभौमिक मानक है।", "રિઝ્યુમ, ઇનવોઇસ અને રિપોર્ટ્સ મોકલવા માટે પીડીએફ આદર્શ ફોર્મેટ છે."),
            LocalizedText("Setting document properties (Title, Author) aids automated digital library indexing and desktop search.", "दस्तावेज़ गुण (शीर्षक, लेखक) फ़ाइलों को डिजिटल लाइब्रेरी में खोजने में सहायता करते हैं।", "ડોક્યુમેન્ટ પ્રોપર્ટીઝ ફાઇલોને ઝડપથી શોધવામાં અને વ્યવસ્થિત રાખવામાં મદદ કરે છે."),
            LocalizedText("Always review the Print Preview before starting multi-page print jobs to verify margins and page counts.", "मार्जिन और पेज संख्या की पुष्टि के लिए प्रिंट करने से पहले हमेशा प्रिंट पूर्वावलोकन देखें।", "પ્રિન્ટ આપતાં પહેલાં પ્રિન્ટ પ્રીવ્યૂ જોઈ લેવાથી કાગળ અને શાહીની મોટી બચત થાય છે.")
        )
    )

    // =========================================================================
    // TOPIC 4: Inspect Documents for Issues
    // =========================================================================
    private val topic4 = PracticalTopic(
        id = 4,
        topicNumber = "7.4",
        title = LocalizedText(
            "Inspect documents for issues",
            "समस्याओं के लिए दस्तावेज़ों का निरीक्षण करना",
            "સમસ્યાઓ માટે ડોક્યુમેન્ટ્સ તપાસવા"
        ),
        shortDescription = LocalizedText(
            "Use Document Inspector to remove hidden personal info; run Accessibility Checker to support assistive tech; proofread with Spelling & Grammar (F7); verify legacy format Compatibility.",
            "छिपी व्यक्तिगत जानकारी हटाने के लिए डॉक्यूमेंट इंस्पेक्टर चलाएं; एक्सेसिबिलिटी चेकर का उपयोग करें; F7 से वर्तनी जांचें; कम्पैटिबिलिटी सत्यापित करें।",
            "ડોક્યુમેન્ટ ઇન્સ્પેક્ટરથી અંગત વિગતો હટાવો; એક્સેસિબિલિટી ચેકર ચલાવો; F7 વડે સ્પેલિંગ-ગ્રામર ચકાસો; કમ્પેટીબિલિટી ચેક કરો."
        ),
        aim = LocalizedText(
            "To inspect documents for hidden personal data, accessibility barriers, typographical/grammatical errors, and backwards compatibility issues prior to final publication.",
            "अंतिम प्रकाशन से पहले छिपे व्यक्तिगत डेटा, पहुंच बाधाओं, वर्तनी/व्याकरण त्रुटियों और बैकवर्ड संगतता समस्याओं के लिए दस्तावेज़ों का निरीक्षण करना।",
            "અંતિમ પ્રકાશન પહેલાં છૂપી અંગત માહિતી, એક્સેસિબિલિટી ખામીઓ, જોડણી-વ્યાકરણની ભૂલો અને જૂના વર્ઝન સાથે કમ્પેટીબિલિટી ચકાસવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Run Document Inspector to find and strip comments, revision tracking, hidden text, and personal properties.", "टिप्पणियाँ, रिवीज़न और छिपे व्यक्तिगत डेटा को खोजने और हटाने के लिए डॉक्यूमेंट इंस्पेक्टर चलाना।", "કોમેન્ટ્સ, રિવિઝન અને છૂપી અંગત માહિતી દૂર કરવા ડોક્યુમેન્ટ ઇન્સ્પેક્ટર ચલાવવો."),
            LocalizedText("Use Accessibility Checker to resolve missing Alt Text, improper table headers, and poor color contrast.", "छवियों के ऑल्ट टेक्स्ट और तालिका शीर्षकों को ठीक करने के लिए एक्सेसिबिलिटी चेकर का उपयोग करना।", "ચિત્રોના Alt Text અને ટેબલ હેડર્સ સુધારી એક્સેસિબિલિટી સુનિશ્ચિત કરવી."),
            LocalizedText("Execute Spelling & Grammar checks (F7 / Editor) and resolve flagged errors using contextual suggestions.", "वर्तनी और व्याकरण जांच (F7) चलाना और त्रुटियों को ठीक करना।", "F7 વડે જોડણી અને વ્યાકરણની ભૂલો સુધારી શુદ્ધ લખાણ તૈયાર કરવું."),
            LocalizedText("Check document compatibility with older Word 97-2003 versions using Compatibility Checker.", "कम्पैटिबिलिटी चेकर से पुराने वर्ड 97-2003 संस्करणों के साथ संगतता जांचना।", "જૂના વર્ડ 97-2003 સાથે સુસંગતતા ચકાસવા કમ્પેટીબિલિટી ચેકર વાપરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word or LibreOffice Writer installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("A draft document containing intentionally inserted typos, unlabelled pictures, and revision comments", "टाइपो, बिना लेबल वाले चित्रों और टिप्पणियों वाला ड्राफ्ट दस्तावेज़", "ભૂલો અને કોમેન્ટ્સ ધરાવતું ડ્રાફ્ટ ડોક્યુમેન્ટ"),
            LocalizedText("Basic knowledge of proofreading conventions", "प्रूफरीडिंग का बुनियादी ज्ञान", "પ્રૂફરીડિંગની સામાન્ય સમજ")
        ),
        introduction = LocalizedText(
            "Before sharing a document outside your organization, conducting a thorough pre-flight inspection is a mandatory professional standard. Documents frequently contain hidden revision remarks, private author usernames, accessibility barriers that prevent visually impaired individuals from reading images, typographical spelling mistakes, or modern formatting that fails to render on clients using legacy software. Microsoft Word provides four specialized inspection engines to audit and sanitize files completely.",
            "किसी दस्तावेज़ को बाहर भेजने से पहले उसका गहन निरीक्षण करना एक अनिवार्य व्यावसायिक मानक है। दस्तावेजों में अक्सर छिपी टिप्पणियां, लेखक का नाम, दृष्टिबाधितों के लिए पहुंच संबंधी समस्याएं, वर्तनी की गलतियां या पुराने सॉफ्टवेयर में न खुलने वाली सुविधाएं हो सकती हैं। वर्ड इन सभी की जांच के लिए चार विशेष टूल प्रदान करता है।",
            "ડોક્યુમેન્ટ બહાર મોકલતાં પહેલાં સંપૂર્ણ તપાસ કરવી પ્રોફેશનલ નિયમ છે. ફાઇલમાં છૂપી કોમેન્ટ્સ, લેખકનું નામ, દ્રષ્ટિહીન લોકો માટે Alt Text નો અભાવ, જોડણીની ભૂલો કે જૂના વર્ઝનમાં ન ચાલતી ઇફેક્ટ્સ હોઈ શકે છે. વર્ડ આ માટે ચાર ખાસ ઇન્સ્પેક્શન ટૂલ્સ આપે છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Locate and Remove Hidden Properties and Personal Information", "1. छिपी हुई व्यक्तिगत जानकारी खोजना और हटाना", "1. છૂપી અંગત માહિતી શોધવી અને દૂર કરવી"),
                content = LocalizedText(
                    "Navigate to File > Info > Check for Issues > Inspect Document. The Document Inspector window offers checkboxes for Comments/Revisions, Document Properties and Personal Information, Task Panes, Headers/Footers, and Hidden Text. Clicking 'Inspect' performs a comprehensive scan, presenting a 'Remove All' button next to each detected issue to sanitize the document permanently.",
                    "File > Info > Check for Issues > Inspect Document पर जाएं। यह टूल टिप्पणियों, रिवीज़न, लेखक की जानकारी और छिपे हुए टेक्स्ट की जांच करता है। 'Inspect' पर क्लिक करने के बाद 'Remove All' दबाकर संवेदनशील डेटा को हमेशा के लिए हटाया जा सकता है।",
                    "File > Info > Check for Issues > Inspect Document માં જઈને 'Inspect' આપો. તે કોમેન્ટ્સ, રિવિઝન, લેખકનું નામ અને છૂપી વિગતો શોધી કાઢે છે અને 'Remove All' થી તેને હંમેશ માટે સાફ કરી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Prevents embarrassing internal email notes or client pricing discussions from leaking.", "आंतरिक टिप्पणियों या गोपनीय जानकारी को बाहर जाने से रोकता है।", "સંસ્થાની આંતરિક કે ખાનગી વિગતો બહાર લીક થતી અટકાવે છે."),
                    LocalizedText("Action cannot be undone; always inspect a duplicated copy if you need to keep comments.", "यह कार्रवाई पूर्ववत (Undo) नहीं की जा सकती; यदि टिप्पणियां रखनी हों तो हमेशा कॉपी पर काम करें।", "આ ક્રિયા Undo થતી નથી, તેથી જરૂર હોય તો ફાઇલની કોપી સાચવી રાખવી.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t4_document_inspector.jpg",
                imageCaption = LocalizedText(
                    "Document Inspector dialog box showing inspection results with 'Remove All' buttons for personal data",
                    "डॉक्यूमेंट इंस्पेक्टर संवाद बॉक्स व्यक्तिगत डेटा के लिए 'Remove All' बटन के साथ परिणाम दिखाता हुआ",
                    "ડોક્યુમેન્ટ ઇન્સ્પેક્ટર ડાયલોગ બોક્સ જેમાં અંગત માહિતી દૂર કરવા 'Remove All' બટન દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Locate and Correct Accessibility Issues", "2. पहुंच (Accessibility) संबंधी समस्याएं खोजना और ठीक करना", "2. એક્સેસિબિલિટી ખામીઓ શોધવી અને સુધારવી"),
                content = LocalizedText(
                    "Accessibility tools ensure documents are inclusive for persons with disabilities who use screen readers. Go to File > Info > Check for Issues > Check Accessibility (or Review tab > Check Accessibility). The inspection pane flags Errors (e.g., Missing alternative text on images), Warnings (e.g., Hard-to-read low contrast text), and Tips (e.g., Tables lacking designated header rows), providing direct one-click fix suggestions.",
                    "Review > Check Accessibility दृष्टिबाधित उपयोगकर्ताओं के लिए दस्तावेज़ को सुलभ बनाता है। यह टूल छवियों पर गायब ऑल्ट टेक्स्ट (Alt Text), कम कंट्रास्ट वाले टेक्स्ट और बिना हेडर वाली तालिकाओं को चिह्नित करता है और तुरंत समाधान सुझाता है।",
                    "Review > Check Accessibility દ્રષ્ટિહીન લોકો માટે સ્ક્રિન રીડર દ્વારા ફાઇલ વંચાય તે સુનિશ્ચિત કરે છે. તે ચિત્રોના Alt Text, નબળા કલર કોન્ટ્રાસ્ટ અને ટેબલ હેડર્સની ભૂલો દર્શાવીને તાત્કાલિક ઉકેલ આપે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Alt Text explains the instructional meaning of diagrams to screen reader audio software.", "ऑल्ट टेक्स्ट स्क्रीन रीडर को छवियों का अर्थ बोलकर समझाने में सक्षम बनाता है।", "Alt Text સ્ક્રિન રીડર સોફ્ટવેરને ચિત્રનો અર્થ બોલીને સમજાવવામાં મદદ કરે છે."),
                    LocalizedText("Accessible documents comply with international web accessibility guidelines (WCAG).", "सुलभ दस्तावेज अंतरराष्ट्रीय वेब पहुंच दिशानिर्देशों का अनुपालन करते हैं।", "આંતરરાષ્ટ્રીય સુલભતા ધારાધોરણોનું પાલન થાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t4_accessibility_checker.jpg",
                imageCaption = LocalizedText(
                    "Accessibility Checker pane detailing errors: Missing Alternative Text and step-by-step fix recommendations",
                    "एक्सेसिबिलिटी चेकर पैनल: ऑल्ट टेक्स्ट की अनुपस्थिति और चरणबद्ध सुधार सुझाव",
                    "એક્સેસિબિલિટી ચેકર પેનલ જેમાં મિસિંગ Alt Text અને તેના સુધારાના સ્ટેપ્સ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Spell Check and Grammar (Editor & F7)", "3. वर्तनी और व्याकरण जांच (स्पेल चेक एवं F7)", "3. સ્પેલિંગ અને ગ્રામર ચેક (F7)"),
                content = LocalizedText(
                    "Microsoft Word features continuous background proofreading. Spelling errors are underlined with a red squiggly line; grammatical or punctuation errors are underlined with a blue double line. Pressing F7 launches the Editor / Proofing pane. Users can review suggestions, choose 'Change' to substitute corrected words, 'Ignore Once' for proper nouns, or 'Add to Dictionary' for regional Indian trade terms.",
                    "वर्ड लगातार प्रूफरीडिंग करता है। वर्तनी की गलतियों के नीचे लाल लहरदार रेखा और व्याकरण की गलतियों के नीचे नीली दोहरी रेखा आती है। F7 दबाने से संपादक (Editor) खुलता है जहाँ सुझाव देखकर 'Change', 'Ignore Once' या 'Add to Dictionary' चुना जा सकता है।",
                    "વર્ડ સતત જોડણી તપાસે છે. સ્પેલિંગની ભૂલ નીચે લાલ વાંકી લાઇન અને ગ્રામરની ભૂલ નીચે વાદળી ડબલ લાઇન આવે છે. F7 દબાવવાથી Editor પેનલ ખુલે છે જેમાં સુધારા સ્વીકારી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Pressing F7 is the fastest keyboard shortcut to initiate a full-document proofing sweep.", "F7 पूर्ण दस्तावेज़ प्रूफरीडिंग शुरू करने का सबसे तेज़ शॉर्टकट है।", "F7 આખા ડોક્યુમેન્ટનું સ્પેલિંગ-ગ્રામર ચેક કરવાનો સૌથી ઝડપી શોર્ટકટ છે."),
                    LocalizedText("Right-clicking any underlined word presents instant context-menu correction choices.", "किसी भी रेखांकित शब्द पर राइट-क्लिक करके सीधे सही वर्तनी चुनी जा सकती है।", "કોઈપણ લાઇનવાળા શબ્દ પર રાઇટ ક્લિક કરીને તરત સાચો શબ્દ પસંદ કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t4_spell_grammar.jpg",
                imageCaption = LocalizedText(
                    "Spelling and Grammar checking example showing red wavy underline for misspelled words and Editor suggestions",
                    "स्पेलिंग और ग्रामर जांच: अशुद्ध शब्दों के नीचे लाल लहरदार रेखा और संपादक के सुझाव",
                    "સ્પેલિંગ અને ગ્રામર ચેકિંગ જેમાં ખોટા શબ્દ નીચે લાલ લાઇન અને સાચા શબ્દોના સૂચનો દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Locate and Correct Compatibility Issues", "4. संगतता (Compatibility) संबंधी समस्याएं खोजना और ठीक करना", "4. કમ્પેટીબિલિટી સમસ્યાઓ શોધવી અને સુધારવી"),
                content = LocalizedText(
                    "Modern Word features like SmartArt, equations, advanced drop caps, and new font effects do not exist in older binary versions. Under File > Info > Check for Issues > Check Compatibility, Word evaluates the file against target legacy versions (Word 97-2003, Word 2007, Word 2010). The dialog summarizes which features will become uneditable static images or simplified text.",
                    "स्मार्टआर्ट, उन्नत समीकरण और नई फ़ॉन्ट शैलियाँ पुराने वर्ड 97-2003 में समर्थित नहीं हैं। File > Info > Check Compatibility उपकरण यह मूल्यांकन करता है कि कौन से तत्व पुराने संस्करणों में स्थिर चित्रों में बदल जाएंगे।",
                    "સ્માર્ટઆર્ટ અને નવી ઇફેક્ટ્સ જૂના વર્ડ 97-2003 માં ચાલતી નથી. Check Compatibility ટૂલ જણાવે છે કે કયા તત્વો જૂના વર્ડમાં ખુલતાં ચિત્ર બની જશે જેથી અગાઉથી સાવચેતી રાખી શકાય."
                ),
                bulletPoints = listOf(
                    LocalizedText("Critical when exchanging files with clients or government offices using legacy software.", "पुरानी प्रणालियों वाले सरकारी कार्यालयों को फ़ाइल भेजते समय अत्यंत महत्वपूर्ण।", "જૂનું સોફ્ટવેર વાપરતી કચેરીઓ સાથે ફાઇલ શેર કરતી વખતે ખૂબ જ ઉપયોગી છે."),
                    LocalizedText("Ensures recipients can open and read files without encountering corrupted elements.", "यह सुनिश्चित करता है कि प्राप्तकर्ता बिना किसी त्रुटि के फ़ाइल खोल सकें।", "સામેની વ્યક્તિ કોઈપણ એરર વગર ફાઇલ ખોલી શકે તે સુનિશ્ચિત કરે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch7/ch7_t4_compatibility_checker.jpg",
                imageCaption = LocalizedText(
                    "Compatibility Checker dialog box detailing feature limitations when saving in Word 97-2003 format",
                    "कम्पैटिबिलिटी चेकर संवाद बॉक्स: वर्ड 97-2003 प्रारूप में सहेजने पर सुविधाओं की सीमाओं का विवरण",
                    "કમ્પેટીબિલિટી ચેકર ડાયલોગ બોક્સ જેમાં વર્ડ 97-2003 માં સેવ થતાં આવતી મર્યાદાઓ દર્શાવેલ છે"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Run Document Inspector", "डॉक्यूमेंट इंस्पेक्टर चलाएं", "ડોક્યુમેન્ટ ઇન્સ્પેક્ટર ચલાવો"), LocalizedText("Go to File > Info > Check for Issues > click 'Inspect Document'. Keep all inspection boxes checked and click 'Inspect'.", "File > Info > Check for Issues > 'Inspect Document' पर क्लिक करें। सभी बॉक्स चेक रखकर 'Inspect' दबाएं।", "File > Info > Check for Issues > 'Inspect Document' પસંદ કરી બધા બોક્સ ટીક રાખી 'Inspect' ક્લિક કરો.")),
            PracticalProcedureStep(2, LocalizedText("Remove Personal Data and Comments", "व्यक्तिगत डेटा और टिप्पणियां हटाएं", "અંગત માહિતી અને કોમેન્ટ્સ દૂર કરો"), LocalizedText("Review inspection results; click 'Remove All' next to 'Document Properties and Personal Information' and 'Comments'.", "परिणाम देखें; 'Document Properties' और 'Comments' के बगल में 'Remove All' पर क्लिक करें।", "પરિણામો ચકાસો; 'Document Properties' અને 'Comments' પાસે 'Remove All' ક્લિક કરી સાફ કરો.")),
            PracticalProcedureStep(3, LocalizedText("Run Accessibility Checker", "एक्सेसिबिलिटी चेकर चलाएं", "એક્સેસિબિલિટી ચેકર ચલાવો"), LocalizedText("Click File > Info > Check for Issues > 'Check Accessibility'. Review flagged errors in the Accessibility pane.", "File > Info > 'Check Accessibility' पर क्लिक करें। दाईं ओर एक्सेसिबिलिटी पैनल में त्रुटियां देखें।", "File > Info > 'Check Accessibility' પર ક્લિક કરી પેનલમાં આવેલી ભૂલો તપાસો.")),
            PracticalProcedureStep(4, LocalizedText("Add Missing Alt Text to Images", "चित्रों में ऑल्ट टेक्स्ट जोड़ें", "ચિત્રોમાં Alt Text ઉમેરો"), LocalizedText("Select the unlabelled image highlighted under Errors. Click the suggested fix 'Add a description', type a descriptive caption, and click Save.", "चिह्नित छवि पर क्लिक करें। 'Add a description' चुनें, वर्णनात्मक टेक्स्ट लिखें और सेव करें।", "હાઇલાઇટ થયેલા ચિત્ર પર 'Add a description' ક્લિક કરી યોગ્ય વર્ણન લખી સેવ આપો.")),
            PracticalProcedureStep(5, LocalizedText("Proofread Document (F7)", "दस्तावेज़ की वर्तनी जांचें (F7)", "ડોક્યુમેન્ટ પ્રૂફરીડ કરો (F7)"), LocalizedText("Press F7 to launch the Editor. Review spelling corrections (red underlines) and grammatical suggestions (blue underlines); accept appropriate fixes.", "F7 दबाएं। वर्तनी (लाल रेखा) और व्याकरण (नीली रेखा) सुधारों की समीक्षा करें और सही विकल्प चुनें।", "F7 દબાવો. લાલ લાઇનવાળી જોડણી અને વાદળી લાઇનવાળા વ્યાકરણના સૂચનો ચકાસી યોગ્ય સુધારો કરો.")),
            PracticalProcedureStep(6, LocalizedText("Verify Compatibility", "संगतता सत्यापित करें", "કમ્પેટીબિલિટી ચકાસો"), LocalizedText("Go to File > Info > Check for Issues > 'Check Compatibility'. Ensure 'Word 97-2003' is selected and review compatibility summary.", "File > Info > 'Check Compatibility' चुनें और वर्ड 97-2003 के साथ संगतता सारांश की समीक्षा करें।", "File > Info > 'Check Compatibility' માં જઈને જૂના વર્ઝન સાથે કમ્પેટીબિલિટી સમરી તપાસો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch7/ch7_t4_inspect_summary.jpg",
        imageCaption = LocalizedText(
            "Pre-Flight Inspection Summary: Document Inspector, Accessibility Checker, Spelling (F7), and Compatibility",
            "पूर्व-प्रकाशन निरीक्षण सारांश: डॉक्यूमेंट इंस्पेक्टर, एक्सेसिबिलिटी चेकर, स्पेलिंग (F7) और कम्पैटिबिलिटी",
            "પ્રી-ફ્લાઇટ ઇન્સ્પેક્શન સારાંશ: ડોક્યુમેન્ટ ઇન્સ્પેક્ટર, એક્સેસિબિલિટી ચેકર, સ્પેલિંગ (F7) અને કમ્પેટીબિલિટી"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Document Pre-flight Inspection Observation Table", "दस्तावेज़ पूर्व-प्रकाशन निरीक्षण अवलोकन तालिका", "ડોક્યુમેન્ટ પ્રી-ફ્લાઇટ ઇન્સ્પેક્શન અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("Inspection Engine", "निरीक्षण उपकरण", "ઇન્સ્પેક્શન ટૂલ"),
                LocalizedText("Target Condition Checked", "जांची गई स्थिति", "તપાસાયેલ બાબત"),
                LocalizedText("Flagged Warning / Error", "चिह्नित चेतावनी / त्रुटि", "મળેલી ભૂલ કે ચેતવણી"),
                LocalizedText("Remedial Action / Fix Applied", "सुधारात्मक कार्रवाई", "કરેલો સુધારો")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Document Inspector", "डॉक्यूमेंट इंस्पेक्टर", "ડોક્યુમેન્ટ ઇન્સ્પેક્ટર"),
                    LocalizedText("Personal info and internal comments", "व्यक्तिगत जानकारी और आंतरिक टिप्पणियां", "અંગત માહિતી અને આંતરિક કોમેન્ટ્સ"),
                    LocalizedText("Found author name, company Contoso, 5 comments", "लेखक का नाम और 5 टिप्पणियां पाई गईं", "લેખકનું નામ અને 5 કોમેન્ટ્સ મળી આવી"),
                    LocalizedText("Clicked 'Remove All' to permanently sanitize file", "फ़ाइल को साफ करने के लिए 'Remove All' पर क्लिक किया", "'Remove All' ક્લિક કરી બધી વિગતો કાયમ માટે સાફ કરી")
                ),
                listOf(
                    LocalizedText("Accessibility Checker", "एक्सेसिबिलिटी चेकर", "એક્સેસિબિલિટી ચેકર"),
                    LocalizedText("Assistive screen reader readiness", "स्क्रीन रीडर तैयारी", "સ્ક્રિન રીડર માટે સુલભતા"),
                    LocalizedText("Error: Picture 1 missing alternative text", "त्रुटि: चित्र 1 में ऑल्ट टेक्स्ट का अभाव", "ભૂલ: Picture 1 માં Alt Text નથી"),
                    LocalizedText("Added descriptive text 'Flowchart of office hierarchy'", "वर्णनात्मक ऑल्ट टेक्स्ट जोड़ा गया", "ચિત્રમાં વિગતવાર Alt Text ઉમેરી દીધો")
                ),
                listOf(
                    LocalizedText("Spelling & Grammar (F7)", "वर्तनी और व्याकरण (F7)", "સ્પેલિંગ અને ગ્રામર (F7)"),
                    LocalizedText("Proofreading typographical rules", "टाइपोग्राफिकल नियम", "જોડણી અને વ્યાકરણના નિયમો"),
                    LocalizedText("Red squiggly under 'reciept', blue under 'they is'", "'reciept' पर लाल और 'they is' पर नीली रेखा", "'reciept' નીચે લાલ અને 'they is' નીચે વાદળી લાઇન"),
                    LocalizedText("Selected 'receipt' and 'they are' via Editor suggestions", "संपादक सुझावों से सही शब्द चुने", "Editor માંથી સાચા શબ્દો 'receipt' અને 'they are' સ્વીકાર્યા")
                ),
                listOf(
                    LocalizedText("Compatibility Checker", "कम्पैटिबिलिटी चेकर", "કમ્પેટીબિલિટી ચેકર"),
                    LocalizedText("Backwards compatibility with Word 97-2003", "वर्ड 97-2003 के साथ संगतता", "Word 97-2003 સાથે સુસંગતતા"),
                    LocalizedText("Warning: SmartArt converted to static image in .doc", "चेतावनी: स्मार्टआर्ट स्थिर छवि में बदल जाएगा", "ચેતવણી: સ્માર્ટઆર્ટ .doc માં સ્થિર ચિત્ર બની જશે"),
                    LocalizedText("Confirmed document layout integrity or saved as modern .docx", "दस्तावेज़ लेआउट की पुष्टि की या .docx में सहेजा", "ડોક્યુમેન્ટની ચકાસણી કરી આધુનિક .docx માં જાળવી રાખ્યું")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Document Inspector permanently removes comments and personal info upon clicking 'Remove All'; maintain an uninspected archive copy if revision notes must be referenced later.", "डॉक्यूमेंट इंस्पेक्टर 'Remove All' पर क्लिक करने पर टिप्पणियों को स्थायी रूप से हटा देता है; हमेशा एक बैकअप कॉपी रखें।", "Remove All કરતાં કોમેન્ટ્સ કાયમ માટે ડિલીટ થઈ જાય છે, તેથી જરૂર હોય તો બેકઅપ ફાઇલ સાચવી રાખવી."),
            LocalizedText("When adding Alt Text for accessibility, describe the educational meaning and context of the diagram rather than writing generic words like 'image' or 'graphic'.", "ऑल्ट टेक्स्ट लिखते समय केवल 'चित्र' न लिखें, बल्कि आरेख का सही अर्थ और विवरण लिखें।", "Alt Text માં માત્ર 'ચિત્ર' ન લખતાં આકૃતિ કે ગ્રાફની સાચી શૈક્ષણિક વિગતો લખો."),
            LocalizedText("Do not blindly 'Change All' during spell check; verify technical acronyms (e.g. COPA, BIOS, SMPS) before altering them.", "स्पेल चेक के दौरान तकनीकी शब्दों (COPA, BIOS) को बिना जांचे न बदलें; उन्हें शब्दकोश में जोड़ें।", "સ્પેલ ચેકમાં COPA, BIOS જેવા ટેકનિકલ ટૂંકાક્ષરો બદલાઈ ન જાય તેનું ધ્યાન રાખો અને જરૂર પડ્યે Add to Dictionary કરો.")
        ),
        result = LocalizedText(
            "Successfully sanitized document metadata and comments using Document Inspector, resolved accessibility errors by supplying alternative text and table headers, corrected proofing mistakes via F7 Editor, and verified compatibility for legacy Word versions.",
            "डॉक्यूमेंट इंस्पेक्टर से व्यक्तिगत मेटाडेटा और टिप्पणियां सफलतापूर्वक हटाईं, ऑल्ट टेक्स्ट जोड़कर पहुंच संबंधी त्रुटियां हल कीं, F7 से वर्तनी सुधारी और पुराने संस्करणों के साथ संगतता सत्यापित की।",
            "ડોક્યુમેન્ટ ઇન્સ્પેક્ટરથી અંગત વિગતો અને કોમેન્ટ્સ દૂર કરી, Alt Text ઉમેરી એક્સેસિબિલિટી સુધારી, F7 વડે જોડણી સુધારી અને જૂના વર્ડ વર્ઝન સાથે કમ્પેટીબિલિટી સફળતાપૂર્વક ચકાસી લીધી."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the primary function of the Document Inspector?", "डॉक्यूमेंट इंस्पेक्टर का मुख्य कार्य क्या है?", "ડોક્યુમેન્ટ ઇન્સ્પેક્ટરનું મુખ્ય કાર્ય શું છે?"), LocalizedText("To detect and sanitize hidden metadata, revision remarks, comments, and personal information before sharing.", "साझा करने से पहले छिपे मेटाडेटा, रिवीज़न नोट्स और व्यक्तिगत जानकारी को हटाना।", "શેર કરતાં પહેલાં છૂપી અંગત વિગતો, કોમેન્ટ્સ અને મેટાડેટા દૂર કરવા.")),
            PracticalVivaQuestion(2, LocalizedText("Why is Alternative Text (Alt Text) important for images?", "छवियों के लिए वैकल्पिक पाठ (Alt Text) क्यों महत्वपूर्ण है?", "ચિત્રો માટે Alt Text કેમ મહત્વનો છે?"), LocalizedText("It enables screen readers to speak the description of images aloud for visually impaired individuals.", "यह स्क्रीन रीडर को दृष्टिबाधित उपयोगकर्ताओं के लिए छवियों का विवरण बोलकर सुनाने में सक्षम बनाता है।", "તે દ્રષ્ટિહીન લોકો માટે સ્ક્રિન રીડર દ્વારા ચિત્રનું વર્ણન બોલીને સમજાવે છે.")),
            PracticalVivaQuestion(3, LocalizedText("What does a red wavy underline signify under a word in Word?", "वर्ड में किसी शब्द के नीचे लाल लहरदार रेखा क्या दर्शाती है?", "શબ્દ નીચે લાલ વાંકીચૂંકી લાઇન શું દર્શાવે છે?"), LocalizedText("A potential spelling error or a word not recognized in the dictionary.", "संभावित वर्तनी त्रुटि या शब्दकोश में अनुपस्थित शब्द।", "જોડણીની ભૂલ (Spelling mistake) અથવા ડિક્શનરીમાં શબ્દ ન હોવો.")),
            PracticalVivaQuestion(4, LocalizedText("What does a blue double underline signify under text?", "टेक्स्ट के नीचे नीली दोहरी रेखा क्या दर्शाती है?", "લખાણ નીચે વાદળી ડબલ લાઇન શું દર્શાવે છે?"), LocalizedText("A grammatical error, punctuation inconsistency, or stylistic irregularity.", "व्याकरण संबंधी त्रुटि, विराम चिह्न की गलती या शैलीगत विसंगति।", "વ્યાકરણ (Grammar) ની ભૂલ કે વિરામચિહ્નની અસંગતતા.")),
            PracticalVivaQuestion(5, LocalizedText("Which function key initiates Spelling & Grammar checking in Word?", "वर्ड में वर्तनी और व्याकरण जांच शुरू करने वाली फंक्शन की कौन सी है?", "સ્પેલિંગ અને ગ્રામર ચેક શરૂ કરવા કઈ ફંક્શન કી છે?"), LocalizedText("The F7 key directly opens the Editor / Spelling & Grammar pane.", "F7 कुंजी सीधे स्पेलिंग और ग्रामर (Editor) पैनल खोलती है।", "F7 કી સીધું Editor / સ્પેલિંગ-ગ્રામર પેનલ ખોલે છે.")),
            PracticalVivaQuestion(6, LocalizedText("Can Document Inspector changes be undone with Ctrl+Z?", "क्या डॉक्यूमेंट इंस्पेक्टर के बदलावों को Ctrl+Z से पूर्ववत किया जा सकता है?", "શું ડોક્યુમેન્ટ ઇન્સ્પેક્ટરના ફેરફારો Ctrl+Z થી પાછા લાવી શકાય?"), LocalizedText("No, removing properties and comments is permanent and cannot be undone.", "नहीं, मेटाडेटा और टिप्पणियों को हटाना स्थायी होता है और इसे पूर्ववत नहीं किया जा सकता।", "ના, અંગત માહિતી અને કોમેન્ટ્સ કાયમ માટે સાફ થાય છે, તે Undo થતી નથી.")),
            PracticalVivaQuestion(7, LocalizedText("What does the Compatibility Checker do in Microsoft Word?", "माइक्रोसॉफ्ट वर्ड में कम्पैटिबिलिटी चेकर क्या करता है?", "માઈક્રોસોફ્ટ વર્ડમાં કમ્પેટીબિલિટી ચેકર શું કરે છે?"), LocalizedText("It identifies features that may be lost, degraded, or converted to static pictures in older Word versions.", "यह उन विशेषताओं की पहचान करता है जो पुराने वर्ड संस्करणों में खो सकती हैं या स्थिर चित्रों में बदल सकती हैं।", "તે જૂના વર્ડમાં સેવ કરતી વખતે નુકસાન પામી શકે તેવી નવી સુવિધાઓની ચેતવણી આપે છે.")),
            PracticalVivaQuestion(8, LocalizedText("What accessibility requirement applies to tables in Word?", "वर्ड में तालिकाओं पर कौन सी पहुंच (Accessibility) आवश्यकता लागू होती है?", "વર્ડમાં ટેબલ્સ માટે કયો એક્સેસિબિલિટી નિયમ છે?"), LocalizedText("The first row must be designated as a repeating header row and have clear column titles.", "पहली पंक्ति को हेडर रो के रूप में चिह्नित किया जाना चाहिए और स्पष्ट कॉलम शीर्षक होने चाहिए।", "પહેલી રો (Row) ને હેડર રો તરીકે નિયુક્ત કરવી જોઈએ જેથી સ્ક્રિન રીડર બરાબર વાંચી શકે.")),
            PracticalVivaQuestion(9, LocalizedText("When should you choose 'Add to Dictionary' during spell check?", "वर्तनी जांच के दौरान 'Add to Dictionary' कब चुनना चाहिए?", "સ્પેલ ચેક વખતે 'Add to Dictionary' ક્યારે સિલેક્ટ કરવું?"), LocalizedText("When a word is spelled correctly but is a proper noun, technical acronym, or regional Indian name.", "जब कोई शब्द सही हो लेकिन वह कोई तकनीकी संक्षिप्त नाम, व्यक्ति का नाम या भारतीय शब्द हो।", "જ્યારે શબ્દ સાચો હોય પણ તે ટેકનિકલ ટૂંકાક્ષર, સ્થળ કે ભારતીય નામ હોય.")),
            PracticalVivaQuestion(10, LocalizedText("Where is the 'Check for Issues' menu located in Word?", "वर्ड में 'Check for Issues' मेनू कहाँ स्थित है?", "વર્ડમાં 'Check for Issues' મેનૂ ક્યાં આવેલું છે?"), LocalizedText("Under File > Info screen, next to the Inspect Document heading.", "File > Info स्क्रीन पर, Inspect Document शीर्षक के पास।", "File > Info સ્ક્રીનમાં, Inspect Document સેક્શન પાસે."))
        ),
        importantPoints = listOf(
            LocalizedText("Always run Document Inspector on public or client-facing files to maintain institutional privacy.", "संस्थागत गोपनीयता बनाए रखने के लिए सार्वजनिक फाइलों पर हमेशा डॉक्यूमेंट इंस्पेक्टर चलाएं।", "સંસ્થાની ગુપ્તતા જાળવવા જાહેર ફાઇલો પર હંમેશા ડોક્યુમેન્ટ ઇન્સ્પેક્ટર ચલાવો."),
            LocalizedText("Accessible documents ensure equal educational access for visually impaired students using screen readers.", "सुलभ दस्तावेज दृष्टिबाधित छात्रों के लिए समान शैक्षिक पहुंच सुनिश्चित करते हैं।", "દ્રષ્ટિહીન વિદ્યાર્થીઓ સ્ક્રિન રીડરથી શીખી શકે તે માટે Alt Text ખૂબ જ મહત્વપૂર્ણ છે."),
            LocalizedText("Never submit or print an official report without performing a full F7 spelling and grammar review.", "F7 वर्तनी और व्याकरण समीक्षा किए बिना कभी भी आधिकारिक रिपोर्ट प्रस्तुत न करें।", "F7 વડે આખું લખાણ તપાસ્યા વગર ક્યારેય ફાઇનલ રિપોર્ટ સબમિટ કે પ્રિન્ટ ન કરવો.")
        )
    )
}
