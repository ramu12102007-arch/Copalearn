package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter7Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        // ==================== Topic 1: Navigate Within Documents (Questions 1 to 6) ====================
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "Which keyboard shortcut opens the Navigation Pane or Find panel in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड में नेविगेशन पेन या फ़ाइंड पैनल खोलने के लिए कौन सा कीबोर्ड शॉर्टकट उपयोग किया जाता है?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં નેવિગેશન પેન અથવા ફાઇન્ડ પેનલ ખોલવા માટે કયો કીબોર્ડ શોર્ટકટ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + F", "Ctrl + F", "Ctrl + F"),
                LocalizedText("Ctrl + H", "Ctrl + H", "Ctrl + H"),
                LocalizedText("Ctrl + P", "Ctrl + P", "Ctrl + P"),
                LocalizedText("Ctrl + N", "Ctrl + N", "Ctrl + N")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + F opens the Navigation Pane on the left side of the screen, allowing users to search text, headings, and browse pages.",
                hi = "Ctrl + F स्क्रीन के बाईं ओर नेविगेशन पेन खोलता है, जिससे उपयोगकर्ता टेक्स्ट और शीर्षक खोज सकते हैं।",
                gu = "Ctrl + F સ્ક્રીનની ડાબી બાજુએ નેવિગેશન પેન ખોલે છે, જેથી હેડિંગ અને લખાણ ઝડપથી શોધી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 1,
            question = LocalizedText(
                en = "In the Insert Hyperlink dialog, which target option allows linking directly to a specific Heading or Bookmark inside the current document?",
                hi = "इन्सर्ट हाइपरलिंक डायलॉग में, कौन सा विकल्प वर्तमान दस्तावेज़ के भीतर किसी विशिष्ट शीर्षक या बुकमार्क से लिंक करने की अनुमति देता है?",
                gu = "ઇન્સર્ટ હાઇપરલિંક ડાયલોગમાં, કયો વિકલ્પ વર્તમાન ડોક્યુમેન્ટના ચોક્કસ હેડિંગ અથવા બુકમાર્ક સાથે લિંક કરવાની મંજૂરી આપે છે?"
            ),
            options = listOf(
                LocalizedText("Existing File or Web Page", "मौजूदा फ़ाइल या वेब पेज", "હયાત ફાઇલ અથવા વેબ પેજ"),
                LocalizedText("Place in This Document", "इस दस्तावेज़ में स्थान (Place in This Document)", "આ ડોક્યુમેન્ટમાં સ્થાન (Place in This Document)"),
                LocalizedText("Create New Document", "नया दस्तावेज़ बनाएं", "નવું ડોક્યુમેન્ટ બનાવો"),
                LocalizedText("E-mail Address", "ई-मेल पता", "ઇ-મેઇલ સરનામું")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "'Place in This Document' displays the outline tree of all headings and custom bookmarks created in the active document.",
                hi = "'Place in This Document' विकल्प दस्तावेज़ के सभी शीर्षकों और बुकमार्क की सूची प्रदर्शित करता है।",
                gu = "'Place in This Document' વિકલ્પથી ડોક્યુમેન્ટના કોઈપણ હેડિંગ કે બુકમાર્ક પર સીધી લિંક બનાવી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 1,
            question = LocalizedText(
                en = "Which non-printing formatting mark represents a hard paragraph return (Enter key) in word processing?",
                hi = "वर्ड प्रोसेसिंग में कौन सा गैर-मुद्रण योग्य प्रतीक पैराग्राफ़ की समाप्ति (Enter कुंजी) को दर्शाता है?",
                gu = "વર્ડ પ્રોસેસિંગમાં કયો નોન-પ્રિન્ટિંગ સિમ્બોલ પેરેગ્રાફ પૂરો થવાની નિશાની (Enter કી) દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("Small middle dot (·)", "छोटा बिंदु (·)", "નાનું બિંદુ (·)"),
                LocalizedText("Right-pointing arrow (→)", "दाईं ओर तीर (→)", "જમણી બાજુનો તીર (→)"),
                LocalizedText("Pilcrow symbol (¶)", "पिलक्रो प्रतीक (¶)", "પિલ્ક્રો પ્રતીક (¶)"),
                LocalizedText("Wavy underline (~)", "लहराती रेखा (~)", "વાંકીચૂંકી લાઇન (~)")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "The Pilcrow symbol (¶) denotes the end of a paragraph where the Enter key was pressed, holding paragraph formatting information.",
                hi = "पिलक्रो चिन्ह (¶) दर्शाता है कि उपयोगकर्ता ने Enter कुंजी दबाकर नया पैराग्राफ शुरू किया है।",
                gu = "પિલ્ક્રો સિમ્બોલ (¶) એ પેરેગ્રાફના અંત અને Enter કી દબાવ્યાનું સૂચક છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 1,
            question = LocalizedText(
                en = "What does a right-pointing horizontal arrow (→) indicate when formatting symbols are displayed?",
                hi = "प्रारूपण प्रतीक प्रदर्शित होने पर दाईं ओर का क्षैतिज तीर (→) क्या दर्शाता है?",
                gu = "ફોર્મેટિંગ સિમ્બોલ ચાલુ હોય ત્યારે જમણી બાજુ નિર્દેશ કરતો તીર (→) શું દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("Spacebar was pressed", "स्पेसबार दबाया गया था", "સ્પેસબાર દબાવવામાં આવી હતી"),
                LocalizedText("Tab key was pressed", "टैब कुंजी दबाई गई थी", "ટેબ (Tab) કી દબાવવામાં આવી હતી"),
                LocalizedText("Page break inserted", "पृष्ठ विराम डाला गया", "પેજ બ્રેક ઉમેરાયો"),
                LocalizedText("Hyperlink anchor", "हाइपरलिंक एंकर", "હાઇપરલિંક એન્કર")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "A horizontal arrow (→) indicates a Tab stop character, showing indentations and table column alignment spaces.",
                hi = "एक क्षैतिज तीर (→) टैब कुंजी के उपयोग और टैब स्टॉप को दर्शाता है।",
                gu = "આડો તીર (→) એ ટેબ કી દબાવવાનું અને ટેબ સ્પેસનું સૂચન કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 5,
            topicId = 1,
            question = LocalizedText(
                en = "Which keyboard shortcut toggles the visibility of hidden formatting marks on and off?",
                hi = "छिपे हुए प्रारूपण चिह्नों को चालू और बंद करने के लिए कौन सा कीबोर्ड शॉर्टकट उपयोग किया जाता है?",
                gu = "છુપા ફોર્મેટિંગ પ્રતીકોને ચાલુ અથવા બંધ કરવા કયો કીબોર્ડ શોર્ટકટ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Shift + 8 (or Ctrl + *)", "Ctrl + Shift + 8 (या Ctrl + *)", "Ctrl + Shift + 8 (અથવા Ctrl + *)"),
                LocalizedText("Ctrl + Shift + F", "Ctrl + Shift + F", "Ctrl + Shift + F"),
                LocalizedText("Alt + F4", "Alt + F4", "Alt + F4"),
                LocalizedText("Ctrl + Alt + V", "Ctrl + Alt + V", "Ctrl + Alt + V")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Shift + 8 (which produces the asterisk *) toggles all non-printing formatting marks like paragraph marks, spaces, and tabs.",
                hi = "Ctrl + Shift + 8 (Ctrl + *) दबाकर पैराग्राफ, स्पेस और टैब जैसे सभी नॉन-प्रिंटिंग प्रतीकों को दिखाया या छिपाया जा सकता है।",
                gu = "Ctrl + Shift + 8 શોર્ટકટ વડે નોન-પ્રિન્ટિંગ ફોર્મેટિંગ માર્ક્સ તરત જ દૃશ્યમાન અથવા છુપાવી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 1,
            question = LocalizedText(
                en = "In the Word Navigation Pane, how can a user instantly browse all Tables or Graphics in a long document?",
                hi = "वर्ड नेविगेशन पेन में, उपयोगकर्ता किसी लंबे दस्तावेज़ में सभी तालिकाओं या चित्रों को तुरंत कैसे ब्राउज़ कर सकता है?",
                gu = "લાંબા ડોક્યુમેન્ટમાં બધા કોષ્ટકો (Tables) અથવા ચિત્રોને એકસાથે બ્રાઉઝ કરવા માટે નેવિગેશન પેનમાં શું કરવું જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Pressing Esc continuously", "Esc कुंजी दबाते रहना", "સતત Esc કી દબાવવી"),
                LocalizedText("Selecting 'Tables' or 'Graphics' from the Browse by Object search options", "ऑब्जेक्ट विकल्प से 'Tables' या 'Graphics' चुनना", "સર્ચ વિકલ્પમાંથી 'Tables' કે 'Graphics' ઓબ્જેક્ટ પસંદ કરવું"),
                LocalizedText("Printing the document to PDF", "दस्तावेज़ को पीडीएफ में प्रिंट करना", "ડોક્યુમેન્ટ પીડીએફ પ્રિન્ટ કરવું"),
                LocalizedText("Deleting all paragraph marks", "सभी पैराग्राफ प्रतीकों को हटाना", "બધા પેરેગ્રાફ માર્ક્સ ડિલીટ કરવા")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The search options dropdown in the Navigation Pane allows filtering searches directly by document objects such as Headings, Pages, Tables, and Graphics.",
                hi = "नेविगेशन पेन में सर्च विकल्प तालिकाओं, चित्रों, पाद-टिप्पणियों और टिप्पणियों जैसे विशिष्ट ऑब्जेक्ट्स द्वारा नेविगेट करने की अनुमति देता है।",
                gu = "નેવિગેશન પેનના સર્ચ મેનૂમાંથી Tables કે Graphics પસંદ કરવાથી ડોક્યુમેન્ટના બધા ઓબ્જેક્ટ્સ વચ્ચે ઝડપથી નેવિગેટ કરી શકાય છે."
            )
        ),

        // ==================== Topic 2: Format Documents (Questions 7 to 12) ====================
        PracticalQuizQuestion(
            id = 7,
            topicId = 2,
            question = LocalizedText(
                en = "What are the standard dimensions of an international A4 paper size commonly used in Indian ITI offices?",
                hi = "भारतीय आईटीआई और कार्यालयों में आमतौर पर उपयोग किए जाने वाले अंतरराष्ट्रीय A4 पेपर का मानक आकार क्या है?",
                gu = "ભારતીય આઈટીઆઈ અને કચેરીઓમાં વપરાતા આંતરરાષ્ટ્રીય A4 કાગળનું પ્રમાણભૂત માપ શું છે?"
            ),
            options = listOf(
                LocalizedText("8.5 x 11 inches", "8.5 x 11 इंच", "8.5 x 11 ઇંચ"),
                LocalizedText("210 x 297 mm (8.27 x 11.69 inches)", "210 x 297 मिमी (8.27 x 11.69 इंच)", "210 x 297 મીમી (8.27 x 11.69 ઇંચ)"),
                LocalizedText("8.5 x 14 inches", "8.5 x 14 इंच", "8.5 x 14 ઇંચ"),
                LocalizedText("148 x 210 mm", "148 x 210 मिमी", "148 x 210 મીમી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Standard A4 paper measures 210 mm wide by 297 mm tall (approximately 8.27 x 11.69 inches), whereas US Letter is 8.5 x 11 inches.",
                hi = "अंतरराष्ट्रीय A4 पेपर 210 x 297 मिमी का होता है, जो भारत और अधिकांश देशों में आधिकारिक दस्तावेजों के लिए मानक है।",
                gu = "A4 પેપરનું પ્રમાણિત માપ 210 x 297 mm છે, જે તમામ શૈક્ષણિક અને સરકારી કામકાજ માટે માન્ય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 2,
            question = LocalizedText(
                en = "What is the primary advantage of applying a built-in Style Set from the Design tab in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड के डिज़ाइन टैब से इन-बिल्ट स्टाइल सेट (Style Set) लागू करने का मुख्य लाभ क्या है?",
                gu = "માઈક્રોસોફ્ટ વર્ડના ડિઝાઇન ટેબમાંથી બિલ્ટ-ઇન સ્ટાઇલ સેટ લાગુ કરવાનો મુખ્ય ફાયદો શો છે?"
            ),
            options = listOf(
                LocalizedText("It converts text into a spreadsheet", "यह टेक्स्ट को स्प्रेडशीट में बदल देता है", "લખાણને સ્પ્રેડશીટમાં ફેરવી નાખે છે"),
                LocalizedText("It coordinates fonts, colors, and paragraph spacing across the entire document in one click", "यह एक क्लिक में पूरे दस्तावेज़ में फ़ॉन्ट, रंग और स्पेसिंग को सुसंगत बनाता है", "એક જ ક્લિકમાં સમગ્ર ડોક્યુમેન્ટના ફોન્ટ, કલર અને સ્પેસિંગને સુમેળપૂર્ણ બનાવે છે"),
                LocalizedText("It encrypts the document with a password", "यह दस्तावेज़ को पासवर्ड से सुरक्षित करता है", "ડોક્યુમેન્ટને પાસવર્ડથી પ્રોટેક્ટ કરે છે"),
                LocalizedText("It deletes all images automatically", "यह सभी चित्रों को स्वतः हटा देता है", "બધા ચિત્રોને આપમેળે દૂર કરે છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Style Sets provide professionally designed combinations of title, heading, and body font schemes along with complementary color themes for cohesive document design.",
                hi = "स्टाइल सेट पूरे दस्तावेज़ के शीर्षकों, बॉडी टेक्स्ट और रंगों को पेशेवर और सुसंगत रूप प्रदान करता है।",
                gu = "સ્ટાઇલ સેટ વડે સમગ્ર ડોક્યુમેન્ટની ડિઝાઇનમાં એકરૂપતા અને પ્રોફેશનલ દેખાવ તરત જ આવી જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 9,
            topicId = 2,
            question = LocalizedText(
                en = "Which Header & Footer option prevents the header content from appearing on the document's cover page?",
                hi = "कौन सा हेडर और फुटर विकल्प हेडर सामग्री को दस्तावेज़ के मुख्य कवर पेज पर प्रदर्शित होने से रोकता है?",
                gu = "કયો હેડર અને ફૂટર વિકલ્પ કવર પેજ પર હેડર દેખાતું અટકાવે છે?"
            ),
            options = listOf(
                LocalizedText("Different First Page", "प्रथम पृष्ठ भिन्न (Different First Page)", "પ્રથમ પેજ અલગ (Different First Page)"),
                LocalizedText("Different Odd & Even Pages", "विषम और सम पृष्ठ भिन्न", "એકી અને બેકી પેજ અલગ"),
                LocalizedText("Show Document Text", "दस्तावेज़ टेक्स्ट दिखाएं", "ડોક્યુમેન્ટ લખાણ બતાવો"),
                LocalizedText("Align to Margin", "मार्जिन से संरेखित करें", "માર્જિન સાથે ગોઠવો")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Checking 'Different First Page' gives page 1 a distinct header/footer area, keeping cover pages clean of running headers and page numbers.",
                hi = "'Different First Page' चेकबॉक्स पहले पेज को एक अलग हेडर देता है, जिससे कवर पेज साफ रहता है।",
                gu = "'Different First Page' વિકલ્પ સિલેક્ટ કરવાથી પ્રથમ પેજ (કવર પેજ) પર હેડર કે પેજ નંબર દેખાતા નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 2,
            question = LocalizedText(
                en = "Where is a faint diagonal text or image Watermark positioned relative to the document text?",
                hi = "दस्तावेज़ टेक्स्ट के सापेक्ष एक हल्का तिरछा टेक्स्ट या छवि वाटरमार्क (Watermark) कहाँ स्थित होता है?",
                gu = "ડોક્યુમેન્ટ લખાણના સંદર્ભમાં હળવો ત્રાસો વોટરમાર્ક (Watermark) ક્યાં સ્થાન લે છે?"
            ),
            options = listOf(
                LocalizedText("Floating in front of text, obscuring all words", "टेक्स्ट के सामने तैरता हुआ, सभी शब्दों को छुपाता हुआ", "લખાણની આગળ, શબ્દો ઢાંકી દેતો"),
                LocalizedText("Behind the text as a background element on every page", "हर पृष्ठ पर पृष्ठभूमि तत्व के रूप में टेक्स्ट के पीछे", "દરેક પેજ પર લખાણની પાછળ બેકગ્રાઉન્ડ તરીકે"),
                LocalizedText("Only inside the footer margins", "केवल फुटर मार्जिन के अंदर", "માત્ર ફૂટર માર્જિનની અંદર"),
                LocalizedText("Inside table cells exclusively", "विशेष रूप से तालिका कक्षों के अंदर", "માત્ર ટેબલના ખાનામાં")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "A watermark rests on the background layer behind normal text so the document remains fully readable while clearly displaying status like CONFIDENTIAL or DRAFT.",
                hi = "वाटरमार्क टेक्स्ट के पीछे पृष्ठभूमि में प्रदर्शित होता है ताकि पाठ आसानी से पढ़ा जा सके और गोपनीयता की स्थिति स्पष्ट रहे।",
                gu = "વોટરમાર્ક લખાણની પાછળ બેકગ્રાઉન્ડ તરીકે રહે છે જેથી લખાણ વંચાય પણ ખરું અને CONFIDENTIAL જેવી સ્થિતિ સ્પષ્ટ થાય."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 2,
            question = LocalizedText(
                en = "Which dialog box in Word allows configuring artistic borders, shading, and box border lines around page edges?",
                hi = "वर्ड में कौन सा संवाद बॉक्स पृष्ठ के किनारों पर कलात्मक बॉर्डर, छायांकन और बॉक्स बॉर्डर लाइन कॉन्फ़िगर करने की अनुमति देता है?",
                gu = "પેજના કિનારે આર્ટિસ્ટિક બોર્ડર, શેડિંગ અને બોક્સ બોર્ડર સેટ કરવા માટે કયો ડાયલોગ બોક્સ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Page Setup", "पेज सेटअप", "પેજ સેટઅપ"),
                LocalizedText("Borders and Shading (Page Border tab)", "बॉर्डर और शेडिंग (Page Border टैब)", "બોર્ડર્સ અને શેડિંગ (Page Border ટેબ)"),
                LocalizedText("Font Formatting", "फ़ॉन्ट स्वरूपण", "ફોન્ટ ફોર્મેટિંગ"),
                LocalizedText("Paragraph Indents", "पैराग्राफ इंडेंट", "પેરેગ્રાફ ઇન્ડેન્ટ")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "The Page Border tab inside the Borders and Shading dialog provides options for line styles, colors, width, and creative Art borders around the perimeter of pages.",
                hi = "'Borders and Shading' संवाद बॉक्स का 'Page Border' टैब पृष्ठों के चारों ओर विभिन्न शैलियों की बॉर्डर लगाने की सुविधा देता है।",
                gu = "'Borders and Shading' ડાયલોગ બોક્સનું Page Border ટેબ કાગળની ફરતે સુંદર આર્ટ કે લાઇન બોર્ડર લગાવવાની સુવિધા આપે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 2,
            question = LocalizedText(
                en = "Why is it recommended to use Page Number fields instead of typing numbers manually in the footer?",
                hi = "फुटर में संख्याएँ मैन्युअल रूप से टाइप करने के बजाय पेज नंबर फ़ील्ड (Page Number) का उपयोग करने की अनुशंसा क्यों की जाती है?",
                gu = "ફૂટરમાં હાથેથી પેજ નંબર લખવાને બદલે Page Number ફીલ્ડ વાપરવાની કેમ ભલામણ કરવામાં આવે છે?"
            ),
            options = listOf(
                LocalizedText("Manual numbers automatically increment on all pages", "मैन्युअल संख्याएं स्वतः सभी पृष्ठों पर बदल जाती हैं", "મેન્યુઅલ નંબર આપોઆપ વધી જાય છે"),
                LocalizedText("Typing manual numbers repeats the same exact digit on every page, while Page Number fields update dynamically", "मैन्युअल टाइप करने से हर पेज पर वही नंबर दोहराया जाता है, जबकि फ़ील्ड गतिशील रूप से अपडेट होती है", "હાથેથી લખતાં દરેક પેજ પર એક જ નંબર છપાય છે, જ્યારે ફીલ્ડ આપોઆપ ક્રમશઃ અપડેટ થાય છે"),
                LocalizedText("Word does not allow typing digits in footers", "वर्ड फुटर में अंक टाइप करने की अनुमति नहीं देता", "વર્ડ ફૂટરમાં આંકડા લખવા દેતું નથી"),
                LocalizedText("Page number fields prevent saving the file", "पेज नंबर फ़ील्ड फ़ाइल सहेजने से रोकती हैं", "પેજ નંબર ફીલ્ડ ફાઇલ સેવ થવા દેતી નથી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Headers and footers repeat across pages. Typing a manual '1' prints '1' on every page, whereas dynamic Page Number fields evaluate the current page index automatically.",
                hi = "हेडर/फुटर दोहराए जाते हैं; यदि आप '1' लिखेंगे तो हर पृष्ठ पर '1' आएगा। फ़ील्ड कोड स्वचालित रूप से 1, 2, 3 गणना करता है।",
                gu = "જો હાથેથી '1' લખવામાં આવે તો દરેક પાના પર '1' જ દેખાશે. જ્યારે પેજ નંબર ફીલ્ડ દરેક પેજ મુજબ 1, 2, 3 આપમેળે ગણે છે."
            )
        ),

        // ==================== Topic 3: Save and Share Documents (Questions 13 to 18) ====================
        PracticalQuizQuestion(
            id = 13,
            topicId = 3,
            question = LocalizedText(
                en = "Which file format should be selected in 'Save As' when distributing a document that preserves exact layout and prevents accidental editing?",
                hi = "'Save As' में कौन सा फ़ाइल प्रारूप चुना जाना चाहिए जब ऐसा दस्तावेज़ वितरित करना हो जो सटीक लेआउट बनाए रखे और अनपेक्षित संपादन को रोके?",
                gu = "ચોક્કસ લેઆઉટ જળવાઈ રહે અને કોઈ ભૂલથી ફેરફાર ન કરી શકે તે માટે 'Save As' માં કયો ફોર્મેટ પસંદ કરવો જોઈએ?"
            ),
            options = listOf(
                LocalizedText("Plain Text (*.txt)", "सादा पाठ (*.txt)", "પ્લેઇન ટેક્સ્ટ (*.txt)"),
                LocalizedText("PDF Document (*.pdf)", "पीडीएफ दस्तावेज़ (*.pdf)", "પીડીએફ ડોક્યુમેન્ટ (*.pdf)"),
                LocalizedText("Rich Text Format (*.rtf)", "रिच टेक्स्ट फॉर्मेट (*.rtf)", "રિચ ટેક્સ્ટ ફોર્મેટ (*.rtf)"),
                LocalizedText("Word Template (*.dotx)", "वर्ड टेम्पलेट (*.dotx)", "વર્ડ ટેમ્પલેટ (*.dotx)")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Portable Document Format (PDF) freezes fonts, images, and formatting across all operating systems and mobile devices without shifting elements.",
                hi = "पीडीएफ (PDF) प्रारूप फोंट और लेआउट को स्थिर रखता है जिससे किसी भी डिवाइस पर खोलने पर दस्तावेज़ विकृत नहीं होता।",
                gu = "પીડીએફ (PDF) ફોર્મેટ કોઈપણ કોમ્પ્યુટર કે ફોનમાં ખોલવા છતાં ફોન્ટ કે લેઆઉટ બગાડ્યા વગર અસલ સ્વરૂપે દેખાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 14,
            topicId = 3,
            question = LocalizedText(
                en = "Where can an author configure basic document metadata like Title, Subject, Author, and Tags in Word?",
                hi = "वर्ड में कोई लेखक शीर्षक, विषय, लेखक और टैग जैसे बुनियादी दस्तावेज़ मेटाडेटा कहाँ कॉन्फ़िगर कर सकता है?",
                gu = "વર્ડમાં ડોક્યુમેન્ટનું શીર્ષક, વિષય, લેખક અને ટેગ્સ જેવી મેટાડેટા વિગતો ક્યાંથી સેટ કરી શકાય છે?"
            ),
            options = listOf(
                LocalizedText("File > Info > Properties panel", "फ़ाइल > जानकारी > गुण पैनल (File > Info > Properties)", "ફાઇલ > ઇન્ફો > પ્રોપર્ટીઝ પેનલ (File > Info > Properties)"),
                LocalizedText("Home > Font Dialog Box", "होम > फ़ॉन्ट संवाद बॉक्स", "હોમ > ફોન્ટ ડાયલોગ બોક્સ"),
                LocalizedText("Review > Word Count", "समीक्षा > शब्द गणना", "રીવ્યૂ > વર્ડ કાઉન્ટ"),
                LocalizedText("View > Zoom Settings", "दृश्य > ज़ૂમ सेटिंग्स", "વ્યૂ > ઝૂમ સેટિંગ્સ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "File > Info displays the Properties summary pane on the right side, where authors can set Title, Subject, Tags, Company, and Manager metadata.",
                hi = "File > Info स्क्रीन पर Properties पैनल में दस्तावेज़ का शीर्षक, विषय, लेखक और टैग जोड़े जा सकते हैं।",
                gu = "File > Info માં પ્રોપર્ટીઝ વિભાગમાં જઈને ડોક્યુમેન્ટના શીર્ષક, લેખક અને ટેગ્સ સરળતાથી દર્શાવી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 15,
            topicId = 3,
            question = LocalizedText(
                en = "What does the 'Collated' setting (1,2,3  1,2,3) do when printing multiple copies of a multi-page document?",
                hi = "बहु-पृष्ठ दस्तावेज़ की कई प्रतियां मुद्रित करते समय 'Collated' सेटिंग (1,2,3  1,2,3) क्या करती है?",
                gu = "બહુ-પાનાના દસ્તાવેજની ઘણી નકલો કાઢતી વખતે 'Collated' (1,2,3 1,2,3) સેટિંગ શું કરે છે?"
            ),
            options = listOf(
                LocalizedText("Prints all copies of page 1 first, then page 2", "पहले पेज 1 की सभी प्रतियां प्रिंट करता है, फिर पेज 2 की", "પહેલા પેજ 1 ની બધી નકલો પ્રિન્ટ કરે છે, પછી પેજ 2 ની"),
                LocalizedText("Prints each complete set from page 1 to the end before printing the next set", "अगला सेट शुरू करने से पहले प्रत्येक पूर्ण सेट (पेज 1 से अंत तक) प्रिंट करता है", "આખો સેટ (પેજ 1 થી છેલ્લે સુધી) ક્રમમાં છાપ્યા પછી જ બીજો સેટ છાપે છે"),
                LocalizedText("Prints only even numbered pages", "केवल सम संख्या वाले पृष्ठ प्रिंट करता है", "માત્ર બેકી સંખ્યાવાળા પેજ પ્રિન્ટ કરે છે"),
                LocalizedText("Shrinks all pages onto one single sheet", "सभी पृष्ठों को एक ही शीट पर सिकोड़ देता है", "બધા પાના એક જ પેજ પર સંકોચી દે છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Collated printing prints complete multi-page document sets sequentially (1, 2, 3... then 1, 2, 3...) so pages do not require manual sorting after printing.",
                hi = "Collated सेटिंग पूरे सेट को क्रम से (1, 2, 3) प्रिंट करती है जिससे छपाई के बाद पन्नों को हाथ से छांटने की जरूरत नहीं होती।",
                gu = "Collated સેટિંગથી આખો ડોક્યુમેન્ટ 1, 2, 3 ક્રમમાં સેટ વાઇઝ પ્રિન્ટ થાય છે, જેથી પાછળથી પેજ ગોઠવવાની મહેનત બચી જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 16,
            topicId = 3,
            question = LocalizedText(
                en = "How does sharing a document via OneDrive cloud link benefit multiple team members compared to sending email attachments?",
                hi = "ईमेल अटैचमेंट भेजने की तुलना में वनड्राइव (OneDrive) क्लाउड लिंक के माध्यम से दस्तावेज़ साझा करने से टीम के सदस्यों को क्या लाभ होता है?",
                gu = "ઇમેઇલ એટેચમેન્ટ મોકલવા કરતાં OneDrive ક્લાઉડ લિંક શેર કરવાથી ટીમ સભ્યોને શો મોટો ફાયદો થાય છે?"
            ),
            options = listOf(
                LocalizedText("It enables real-time co-authoring without creating conflicting copy versions", "यह विरोधाभासी प्रतियां बनाए बिना रीयल-टाइम सह-लेखन सक्षम बनाता है", "અલગ-અલગ નકલો બન્યા વિના એક જ સમયે સાથે મળીને કામ (Co-authoring) કરી શકાય છે"),
                LocalizedText("It converts all text into an uneditable image", "यह सभी टेक्स्ट को असंपूर्ण छवि में बदल देता है", "લખાણને ચિત્રમાં ફેરવી દે છે"),
                LocalizedText("It removes all formatting from the document", "यह दस्तावेज़ से सभी प्रारूपण हटा देता है", "ડોક્યુમેન્ટનું ફોર્મેટિંગ હટાવી દે છે"),
                LocalizedText("It requires deleting the local file", "इसके लिए स्थानीय फ़ाइल को हटाना आवश्यक है", "લોકલ ફાઇલ ડિલીટ કરવી પડે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Cloud link sharing maintains a single source of truth where multiple users can view, comment, and co-author simultaneously in real time.",
                hi = "क्लाउड लिंक से एक ही फ़ाइल पर कई सदस्य एक साथ काम कर सकते हैं, जिससे अलग-अलग संस्करणों का भ्रम नहीं होता।",
                gu = "ક્લાઉડ લિંક શેરિંગથી બધા વિદ્યાર્થીઓ એક જ ફાઇલ પર એકસાથે લાઇવ કામ કરી શકે છે અને વર્ઝન ક્લેશ થતો નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 17,
            topicId = 3,
            question = LocalizedText(
                en = "What is the file extension of a legacy Microsoft Word 97-2003 document format?",
                hi = "माइक्रोसॉफ्ट वर्ड 97-2003 दस्तावेज़ प्रारूप का फ़ाइल एक्सटेंशन क्या है?",
                gu = "માઈક્રોસોફ્ટ વર્ડ 97-2003 જૂના ડોક્યુમેન્ટ ફોર્મેટનું ફાઇલ એક્સટેન્શન શું છે?"
            ),
            options = listOf(
                LocalizedText(".docx", ".docx", ".docx"),
                LocalizedText(".doc", ".doc", ".doc"),
                LocalizedText(".dotx", ".dotx", ".dotx"),
                LocalizedText(".rtf", ".rtf", ".rtf")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Legacy Word 97-2003 binary files use the .doc extension, while modern XML-based documents use .docx.",
                hi = "वर्ड 97-2003 का पारंपरिक एक्सटेंशन .doc है, जबकि आधुनिक एक्सएमएल-आधारित प्रारूप .docx है।",
                gu = "જૂનું વર્ડ 97-2003 ફોર્મેટ .doc વાપરતું હતું, જ્યારે આધુનિક વર્ડ .docx વાપરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 18,
            topicId = 3,
            question = LocalizedText(
                en = "Which print setting should be used to print only pages 3, 5, 6, 7, and 8 of a 20-page document?",
                hi = "20 पृष्ठों के दस्तावेज़ में से केवल पृष्ठ 3, 5, 6, 7 और 8 को प्रिंट करने के लिए किस कस्टम रेंज का उपयोग किया जाएगा?",
                gu = "20 પેજના ડોક્યુમેન્ટમાંથી માત્ર પેજ 3, 5, 6, 7 અને 8 છાપવા માટે કઈ કસ્ટમ રેન્જ ટાઇપ કરશો?"
            ),
            options = listOf(
                LocalizedText("3-8", "3-8", "3-8"),
                LocalizedText("3, 5-8", "3, 5-8", "3, 5-8"),
                LocalizedText("3; 5; 6; 7; 8", "3; 5; 6; 7; 8", "3; 5; 6; 7; 8"),
                LocalizedText("Page 3 and Pages 5 to 8", "Page 3 and Pages 5 to 8", "Page 3 and Pages 5 to 8")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "In Word's Custom Range field, commas separate individual pages and hyphens denote ranges; '3, 5-8' prints page 3 followed by pages 5 through 8.",
                hi = "कस्टम रेंज में अल्पविराम (,) अलग-अलग पृष्ठों के लिए और हाइफन (-) पृष्ठ सीमा के लिए उपयोग होता है, जैसे '3, 5-8'।",
                gu = "કસ્ટમ પ્રિન્ટ રેન્જમાં અલ્પવિરામ (,) અલગ પેજ માટે અને ડેશ (-) સળંગ રેન્જ માટે વપરાય છે, એટલે કે '3, 5-8'."
            )
        ),

        // ==================== Topic 4: Inspect Documents for Issues (Questions 19 to 24) ====================
        PracticalQuizQuestion(
            id = 19,
            topicId = 4,
            question = LocalizedText(
                en = "What is the primary function of the Document Inspector tool in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड में डॉक्यूमेंट इंस्पेक्टर (Document Inspector) टूल का मुख्य कार्य क्या है?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં ડોક્યુમેન્ટ ઇન્સ્પેક્ટર (Document Inspector) ટૂલનું મુખ્ય કાર્ય શું છે?"
            ),
            options = listOf(
                LocalizedText("To scan for viruses and malware on the hard drive", "हार्ड ड्राइव पर वायरस और मैलवेयर को स्कैन करना", "હાર્ડ ડ્રાઇવમાં વાયરસ સ્કેન કરવો"),
                LocalizedText("To find and remove hidden personal information, comments, and document metadata before sharing", "साझा करने से पहले छिपी हुई व्यक्तिगत जानकारी, टिप्पणियां और मेटाडेटा खोजना और हटाना", "શેર કરતાં પહેલાં અંગત વિગતો, છૂપી કોમેન્ટ્સ અને મેટાડેટા શોધીને દૂર કરવા"),
                LocalizedText("To translate the document into different regional languages", "दस्तावेज़ का विभिन्न क्षेत्रीय भाषाओं में अनुवाद करना", "ડોક્યુમેન્ટનું ભાષાંતર કરવું"),
                LocalizedText("To compress large video files inside the document", "दस्तावेज़ में बड़ी वीडियो फ़ाइलों को संपीड़ित करना", "મોટી વિડીયો ફાઇલ સંકોચવી")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Document Inspector scans for and cleans sensitive data such as author names, internal revision notes, hidden text, and personal properties.",
                hi = "डॉक्यूमेंट इंस्पेक्टर फाइलों से लेखक का नाम, संशोधन टिप्पणियां और छिपी हुई व्यक्तिगत जानकारी हटाने में मदद करता है।",
                gu = "ડોક્યુમેન્ટ ઇન્સ્પેક્ટર ફાઇલમાંથી લેખકનું નામ, છૂપી કોમેન્ટ્સ અને અંગત માહિતી શોધીને કાઢી નાખવામાં મદદ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 20,
            topicId = 4,
            question = LocalizedText(
                en = "Which accessibility error is flagged by the Accessibility Checker when a student inserts an image without descriptive text?",
                hi = "जब कोई छात्र वर्णनात्मक टेक्स्ट के बिना कोई चित्र सम्मिलित करता है, तो एक्सेसिबिलिटी चेकर द्वारा कौन सी त्रुटि दिखाई जाती है?",
                gu = "જ્યારે કોઈ વિદ્યાર્થી વિગતો વગર ચિત્ર મૂકે ત્યારે એક્સેસિબિલિટી ચેકર કઈ ભૂલ દર્શાવે છે?"
            ),
            options = listOf(
                LocalizedText("Missing Alternative Text (Alt Text)", "वैकल्पिक पाठ का अभाव (Missing Alternative Text)", "વૈકલ્પિક લખાણનો અભાવ (Missing Alt Text)"),
                LocalizedText("File Size Too Large", "फ़ाइल का आकार बहुत बड़ा है", "ફાઇલ સાઈઝ બહુ મોટી છે"),
                LocalizedText("Incorrect DPI Resolution", "गलत डीपीआई रिज़ॉल्यूशन", "ખોટી ડીપીઆઇ રીઝોલ્યુશન"),
                LocalizedText("Unregistered Image Format", "अपंजीकृत छवि प्रारूप", "અમાન્ય ઇમેજ ફોર્મેટ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Screen readers for visually impaired users rely on Alternative Text (Alt Text) to describe image contents audibly.",
                hi = "दृष्टिबाधित उपयोगकर्ताओं के स्क्रीन रीडर छवियों को समझने के लिए ऑल्ट टेक्स्ट (Alt Text) पर निर्भर होते हैं।",
                gu = "દ્રષ્ટિહીન લોકો માટે સ્ક્રિન રીડર સોફ્ટવેર ચિત્રનું વર્ણન કરવા માટે Alt Text નો ઉપયોગ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 21,
            topicId = 4,
            question = LocalizedText(
                en = "In standard Microsoft Word proofing, what does a red wavy underline beneath a word signify?",
                hi = "मानक वर्ड प्रूफिंग में, किसी शब्द के नीचे लाल रंग की लहरदार रेखा क्या दर्शाती है?",
                gu = "સામાન્ય વર્ડ પ્રૂફિંગમાં, શબ્દની નીચે લાલ વાંકીચૂંકી અંડરલાઇન શું સૂચવે છે?"
            ),
            options = listOf(
                LocalizedText("Grammar or punctuation inconsistency", "व्याकरण या विराम चिह्न की असंगति", "વ્યાકરણ કે વિરામચિહ્નની ભૂલ"),
                LocalizedText("Possible spelling error or word not found in the dictionary", "संभावित वर्तनी त्रुटि या शब्दकोश में न मिलने वाला शब्द", "શબ્દ જોડણીની ભૂલ (Spelling Error) અથવા ડિક્શનરીમાં ન હોવો"),
                LocalizedText("Active hyperlink anchor", "सक्रिय हाइपरलिंक एंकर", "સક્રિય હાઇપરલિંક"),
                LocalizedText("Tracked insertion by another user", "अन्य उपयोगकर्ता द्वारा किया गया बदलाव", "અન્ય યુઝરે કરેલો ફેરફાર")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Red wavy underlines indicate spelling errors, while blue double underlines denote potential grammar or styling inconsistencies.",
                hi = "लाल लहरदार रेखा वर्तनी (Spelling) की गलती दर्शाती है, जबकि नीली रेखा व्याकरण (Grammar) की गलती दर्शाती है।",
                gu = "લાલ વાંકીચૂંકી લાઇન જોડણીની ભૂલ દર્શાવે છે, જ્યારે વાદળી લાઇન વ્યાકરણની ભૂલ દર્શાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 22,
            topicId = 4,
            question = LocalizedText(
                en = "Which function key is the universal keyboard shortcut to start Spelling & Grammar checking in Word?",
                hi = "वर्ड में स्पेलिंग और ग्रामर चेकिंग शुरू करने के लिए कौन सी फंक्शन की (Function Key) सार्वभौमिक शॉर्टकट है?",
                gu = "વર્ડમાં સ્પેલિંગ અને ગ્રામર ચેકિંગ શરૂ કરવા માટે કઈ ફંક્શન કી સાર્વત્રિક શોર્ટકટ છે?"
            ),
            options = listOf(
                LocalizedText("F1", "F1", "F1"),
                LocalizedText("F5", "F5", "F5"),
                LocalizedText("F7", "F7", "F7"),
                LocalizedText("F12", "F12", "F12")
            ),
            correctAnswerIndex = 2,
            explanation = LocalizedText(
                en = "Pressing F7 immediately opens the Editor or Spelling & Grammar pane to review all flagged proofing errors.",
                hi = "F7 कुंजी दबाने से सीधे स्पेलिंग और ग्रामर (Editor) पैनल खुल जाता है।",
                gu = "F7 કી દબાવવાથી સ્પેલિંગ અને ગ્રામર ચેકિંગ પેનલ તરત ખુલી જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 23,
            topicId = 4,
            question = LocalizedText(
                en = "What is the purpose of the Compatibility Checker tool in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड में कम्पैटिबिलिटी चेकर (Compatibility Checker) टूल का क्या उद्देश्य है?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં કમ્પેટીબિલિટી ચેકર (Compatibility Checker) ટૂલનો હેતુ શું છે?"
            ),
            options = listOf(
                LocalizedText("To test if computer hardware has sufficient RAM", "यह जांचना कि हार्डवेयर में पर्याप्त रैम है या नहीं", "કમ્પ્યુટરમાં પૂરતી રેમ છે કે નહીં તે ચકાસવું"),
                LocalizedText("To identify modern features that may be lost or degraded when saving in older Word formats (e.g. Word 97-2003)", "उन आधुनिक सुविधाओं की पहचान करना जो पुराने वर्ड प्रारूपों में सहेजने पर खो सकती हैं", "જૂના વર્ડ ફોર્મેટમાં સેવ કરતી વખતે નુકસાન પામી શકે તેવી આધુનિક સુવિધાઓ શોધવી"),
                LocalizedText("To check internet bandwidth connection speed", "इंटरनेट कनेक्शन की गति जांचना", "ઇન્ટરનેટ સ્પીડ ચેક કરવી"),
                LocalizedText("To monitor printer ink and toner cartridges", "प्रिंटर स्याही और टोनर कार्ट्रिज की निगरानी करना", "પ્રિન્ટરની ઇંકનું પ્રમાણ માપવું")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Compatibility Checker warns users if modern features like SmartArt, equations, or advanced font effects will convert to uneditable static images in earlier Word versions.",
                hi = "कम्पैटिबिलिटी चेकर चेतावनी देता है कि क्या आधुनिक विशेषताएं पुराने वर्ड 97-2003 में खोलने पर अप्रभावी हो जाएंगी।",
                gu = "કમ્પેટીબિલિટી ચેકર ચેતવણી આપે છે કે જૂના વર્ડમાં ફાઇલ સેવ કરવાથી સ્માર્ટઆર્ટ કે નવી ઇફેક્ટ્સ સ્થિર ચિત્રમાં ફેરવાઈ શકે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 24,
            topicId = 4,
            question = LocalizedText(
                en = "To ensure a table is accessible for screen readers, what key requirement must be configured in Table Properties?",
                hi = "स्क्रीन पाठकों के लिए एक तालिका को सुलभ सुनिश्चित करने के लिए, तालिका गुणों (Table Properties) में कौन सी मुख्य आवश्यकता कॉन्फ़िगर की जानी चाहिए?",
                gu = "સ્ક્રીન રીડર સોફ્ટવેર માટે ટેબલ યોગ્ય રીતે વંચાય તે માટે Table Properties માં શું સેટ કરવું જરૂરી છે?"
            ),
            options = listOf(
                LocalizedText("Fill all cells with dark red background color", "सभी कक्षों को गहरे लाल रंग से भरना", "બધા ખાનામાં ઘાટો લાલ રંગ ભરવો"),
                LocalizedText("Enable 'Repeat as header row at the top of each page'", "प्रत्येक पृष्ठ के शीर्ष पर 'शीर्षक पंक्ति के रूप में दोहराएं' सक्षम करना", "દરેક પેજની ટોચ પર 'Repeat as header row' સક્ષમ કરવું"),
                LocalizedText("Remove all borders from the table entirely", "तालिका से सभी बॉर्डर पूरी तरह हटाना", "ટેબલમાંથી બધી બોર્ડર હટાવી દેવી"),
                LocalizedText("Convert table numbers into Roman numerals", "तालिका संख्याओं को रोमन अंकों में बदलना", "ટેબલના આંકડાને રોમન લિપિમાં ફેરવવા")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Defining the first row as a repeating Header Row allows accessibility tools and screen readers to identify column headers accurately for every data cell.",
                hi = "पहली पंक्ति को हैडर रो (Header Row) के रूप में चिह्नित करने से स्क्रीन रीडर हर सेल के लिए सही कॉलम शीर्षक पढ़ पाते हैं।",
                gu = "પ્રથમ રો (Row) ને હેડર રો તરીકે નિયુક્ત કરવાથી દ્રષ્ટિહીન યુઝર્સ માટે સ્ક્રિન રીડર દરેક ડેટા સેલનું શીર્ષક સાચું વાંચી શકે છે."
            )
        )
    )

    fun getRandomQuiz(): List<PracticalQuizQuestion> =
        questionBank.shuffled().take(QUIZ_QUESTION_COUNT).withBalancedOptionDistribution()

    fun getRandomQuizSession(): List<PracticalQuizQuestion> = getRandomQuiz()
}
