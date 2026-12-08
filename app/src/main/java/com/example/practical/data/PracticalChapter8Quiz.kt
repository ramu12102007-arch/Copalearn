package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter8Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        // ==================== Topic 1: Insert Text and Paragraphs (Questions 1 to 8) ====================
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "Which keyboard shortcut directly opens the Find and Replace dialog box in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड में फ़ाइंड एंड रिप्लेस (Find and Replace) संवाद बॉक्स सीधे खोलने के लिए कौन सा कीबोर्ड शॉर्टकट है?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં ફાઈન્ડ એન્ડ રિપ્લેસ (Find and Replace) ડાયલોગ બોક્સ સીધું ખોલવા કયો શોર્ટકટ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + H", "Ctrl + H", "Ctrl + H"),
                LocalizedText("Ctrl + F", "Ctrl + F", "Ctrl + F"),
                LocalizedText("Ctrl + R", "Ctrl + R", "Ctrl + R"),
                LocalizedText("Ctrl + G", "Ctrl + G", "Ctrl + G")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + H directly opens the Find and Replace dialog with the 'Replace' tab active.",
                hi = "Ctrl + H सीधे 'रिप्लेस' टैब के साथ फ़ाइंड एंड रिप्लेस संवाद बॉक्स खोलता है।",
                gu = "Ctrl + H દબાવવાથી રિપ્લેસ ટેબ સાથે ફાઈન્ડ એન્ડ રિપ્લેસ ડાયલોગ બોક્સ સીધું ખુલે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 1,
            question = LocalizedText(
                en = "In Find and Replace, what happens when 'Match case' is checked while searching for 'Report'?",
                hi = "फ़ाइंड एंड रिप्लेस में, 'Report' खोजते समय यदि 'Match case' चेक किया गया हो तो क्या होता है?",
                gu = "ફાઈન્ડ એન્ડ રિપ્લેસમાં, 'Report' શોધતી વખતે 'Match case' ટીક કરેલું હોય તો શું થાય છે?"
            ),
            options = listOf(
                LocalizedText("It finds 'report', 'REPORT', and 'Report' indiscriminately", "यह बिना भेद किए 'report', 'REPORT' और 'Report' को खोजता है", "તે નાના-મોટા અક્ષરોનો ભેદ રાખ્યા વગર બધા શબ્દો શોધે છે"),
                LocalizedText("It only finds exact matches with capital 'R' and lowercase 'eport' ('Report')", "यह केवल सटीक मिलान खोजता है जिसमें पहला अक्षर बड़ा 'R' हो ('Report')", "તે માત્ર કેપિટલ 'R' અને સ્મોલ 'eport' ધરાવતું ચોક્કસ 'Report' જ શોધે છે"),
                LocalizedText("It converts all letters into uppercase", "यह सभी अक्षरों को बड़े अक्षरों में बदल देता है", "બધા અક્ષરો કેપિટલ કરી નાખે છે"),
                LocalizedText("It automatically deletes the word", "यह शब्द को स्वतः हटा देता है", "શબ્દને આપોઆપ ડિલીટ કરી નાખે છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "'Match case' forces search sensitivity to exact letter casing, distinguishing capital and small letters strictly.",
                hi = "'Match case' बड़े और छोटे अक्षरों के सटीक मिलान को अनिवार्य बनाता है।",
                gu = "'Match case' કેપિટલ અને સ્મોલ અક્ષરોની ચોક્કસ સરખામણી કરીને જ શબ્દ શોધે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 1,
            question = LocalizedText(
                en = "Which popular Indian keyboard shortcut inserts the official Indian Rupee symbol (₹) in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड में आधिकारिक भारतीय रुपया प्रतीक (₹) डालने के लिए कौन सा लोकप्रिय कीबोर्ड शॉर्टकट है?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં સત્તાવાર ભારતીય રૂપિયો પ્રતીક (₹) ઉમેરવા માટે કયો કીબોર્ડ શોર્ટકટ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Alt + 4 (or AltGr + 4)", "Ctrl + Alt + 4 (या AltGr + 4)", "Ctrl + Alt + 4 (અથવા AltGr + 4)"),
                LocalizedText("Shift + 4", "Shift + 4", "Shift + 4"),
                LocalizedText("Ctrl + Shift + R", "Ctrl + Shift + R", "Ctrl + Shift + R"),
                LocalizedText("Alt + R", "Alt + R", "Alt + R")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Alt + 4 (or AltGr + 4 on keyboards with Rupee key engravings) instantly inserts the Indian Rupee symbol ₹.",
                hi = "Ctrl + Alt + 4 या AltGr + 4 दबाने से सीधे भारतीय रुपया चिन्ह (₹) प्रविष्ट होता है।",
                gu = "Ctrl + Alt + 4 અથવા AltGr + 4 દબાવવાથી ભારતીય રૂપિયાનું પ્રતીક (₹) સીધું ટાઈપ થાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 1,
            question = LocalizedText(
                en = "What is the Unicode hex value for the Indian Rupee symbol (₹) that converts to ₹ when followed by Alt + X?",
                hi = "भारतीय रुपया प्रतीक (₹) के लिए यूनिकोड हेक्स मान क्या है जो Alt + X दबाने पर ₹ में परिवर्तित होता है?",
                gu = "ભારતીય રૂપિયા પ્રતીક (₹) માટેનો યુનિકોડ હેક્સ કોડ કયો છે જેને લખીને Alt + X દબાવતાં ₹ બને છે?"
            ),
            options = listOf(
                LocalizedText("0024", "0024", "0024"),
                LocalizedText("20B9", "20B9", "20B9"),
                LocalizedText("00A9", "00A9", "00A9"),
                LocalizedText("20AC", "20AC", "20AC")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Typing '20B9' and immediately pressing Alt + X uses Word's Unicode converter to produce the official Rupee symbol ₹.",
                hi = "20B9 टाइप करके Alt + X दबाने से वर्ड का यूनिकोड कनवर्टर इसे भारतीय रुपया चिन्ह (₹) में बदल देता है।",
                gu = "20B9 લખીને Alt + X દબાવવાથી તે તુરંત જ ભારતીય રૂપિયાના પ્રતીક (₹) માં રૂપાંતરિત થાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 5,
            topicId = 1,
            question = LocalizedText(
                en = "Under which Ribbon tab is the 'Symbol' dropdown and 'More Symbols' command located in Word?",
                hi = "वर्ड में 'Symbol' ड्रॉपडाउन और 'More Symbols' कमांड किस रिबन टैब के अंतर्गत स्थित है?",
                gu = "વર્ડમાં 'Symbol' ડ્રોપડાઉન અને 'More Symbols' કમાન્ડ કયા રિબન ટેબમાં આવેલો છે?"
            ),
            options = listOf(
                LocalizedText("Insert", "इन्सर्ट (Insert)", "ઇન્સર્ટ (Insert)"),
                LocalizedText("Layout", "लेआउट (Layout)", "લેઆઉટ (Layout)"),
                LocalizedText("References", "रेफरेंसेस (References)", "રેફરન્સીસ (References)"),
                LocalizedText("Review", "रिव्यू (Review)", "રીવ્યૂ (Review)")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Insert tab > Symbols group (far right) contains the Equation and Symbol menus for special characters.",
                hi = "Insert टैब के सबसे दाहिने छोर पर Symbols समूह में विशेष वर्ण और प्रतीक जोड़ने के विकल्प होते हैं।",
                gu = "Insert ટેબમાં સૌથી જમણી બાજુ Symbols ગ્રુપમાં પ્રતીકો ઉમેરવાનો વિકલ્પ આપેલો છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 1,
            question = LocalizedText(
                en = "What shortcut inserts the Copyright symbol (©) automatically using AutoCorrect in Word?",
                hi = "वर्ड में ऑटोकॉरेक्ट का उपयोग करके कॉपीराइट प्रतीक (©) स्वचालित रूप से सम्मिलित करने के लिए क्या टाइप किया जाता है?",
                gu = "વર્ડમાં ઓટોકરેક્ટની મદદથી કોપીરાઇટ પ્રતીક (©) આપમેળે ઉમેરવા શું ટાઇપ કરવું પડે છે?"
            ),
            options = listOf(
                LocalizedText("(c)", "(c)", "(c)"),
                LocalizedText("(r)", "(r)", "(r)"),
                LocalizedText("(tm)", "(tm)", "(tm)"),
                LocalizedText("copy", "copy", "copy")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Typing '(c)' in parentheses automatically triggers Word's built-in AutoCorrect to replace it with the Copyright symbol ©.",
                hi = "कोष्ठक में (c) टाइप करने पर ऑटोकॉरेक्ट इसे तुरंत कॉपीराइट चिन्ह © में बदल देता है।",
                gu = "કૌંસમાં (c) ટાઇપ કરતાં જ ઓટોકરેક્ટ તેને આપોઆપ કોપીરાઇટ પ્રતીક © માં ફેરવી દે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 7,
            topicId = 1,
            question = LocalizedText(
                en = "What is the keyboard shortcut to repeat the last Find action (Find Next) without reopening the dialog?",
                hi = "संवाद बॉक्स को दोबारा खोले बिना अंतिम खोज कार्रवाई (Find Next) को दोहराने के लिए कीबोर्ड शॉर्टकट क्या है?",
                gu = "ડાયલોગ બોક્સ ફરી ખોલ્યા વગર છેલ્લી સર્ચ પ્રક્રિયા (Find Next) રિપીટ કરવા કઈ શોર્ટકટ કી છે?"
            ),
            options = listOf(
                LocalizedText("Shift + F4 (or Ctrl + PageDown)", "Shift + F4 (या Ctrl + PageDown)", "Shift + F4 (અથવા Ctrl + PageDown)"),
                LocalizedText("Ctrl + Z", "Ctrl + Z", "Ctrl + Z"),
                LocalizedText("Alt + Enter", "Alt + Enter", "Alt + Enter"),
                LocalizedText("F1", "F1", "F1")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Shift + F4 repeats the last Find search, jumping forward to the next match immediately.",
                hi = "Shift + F4 अंतिम सर्च शब्द को फिर से खोजकर अगले मिलान पर ले जाता है।",
                gu = "Shift + F4 છેલ્લી સર્ચનું પુનરાવર્તન કરીને આગળના શબ્દ પર કૂદકો મારે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 1,
            question = LocalizedText(
                en = "In Find and Replace, what does checking 'Find whole words only' prevent?",
                hi = "फ़ाइंड एंड रिप्लेस में, 'Find whole words only' चेक करने से क्या बचाव होता है?",
                gu = "ફાઈન્ડ એન્ડ રિપ્લેસમાં, 'Find whole words only' સિલેક્ટ કરવાથી શેનું રક્ષણ થાય છે?"
            ),
            options = listOf(
                LocalizedText("It prevents replacing partial matches, such as finding 'man' inside 'manage' or 'human'", "यह 'manage' या 'human' के अंदर 'man' जैसे आंशिक मिलानों को बदलने से रोकता है", "'manage' કે 'human' જેવા શબ્દોની અંદર છુપાયેલ 'man' આકસ્મિક બદલાઈ જતું અટકે છે"),
                LocalizedText("It prevents saving the document", "यह दस्तावेज़ को सहेजने से रोकता है", "ડોક્યુમેન્ટ સેવ થતું અટકે છે"),
                LocalizedText("It prevents typing numbers", "यह संख्याएँ टाइप करने से रोकता है", "આંકડા ટાઇપ થતાં અટકે છે"),
                LocalizedText("It disables mouse clicks", "यह माउस क्लिक को अक्षમ करता है", "માઉસ ક્લિક બંધ થઈ જાય છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "'Find whole words only' ensures that search terms match standalone words only, rather than substrings embedded inside larger words.",
                hi = "यह विकल्प केवल स्वतंत्र पूरे शब्दों को खोजता है, बड़े शब्दों के भीतर छिपे अक्षरों को नहीं बदलता।",
                gu = "આ વિકલ્પ માત્ર સ્વતંત્ર આખા શબ્દોને જ શોધે છે, જેથી અન્ય શબ્દોની અંદર રહેલા અક્ષરો ખોટી રીતે બદલાતા નથી."
            )
        ),

        // ==================== Topic 2: Format Text and Paragraphs (Questions 9 to 16) ====================
        PracticalQuizQuestion(
            id = 9,
            topicId = 2,
            question = LocalizedText(
                en = "How can a student use Format Painter to apply formatting to multiple non-contiguous text selections continuously?",
                hi = "कोई छात्र कई गैर-समीपवर्ती टेक्स्ट चयनों पर लगातार स्वरूपण लागू करने के लिए फ़ॉर्मेट पेंटर का उपयोग कैसे कर सकता है?",
                gu = "વિદ્યાર્થી એક કરતાં વધુ જગ્યાએ સતત ફોર્મેટિંગ લાગુ કરવા Format Painter નો ઉપયોગ કેવી રીતે કરી શકે?"
            ),
            options = listOf(
                LocalizedText("Single-click the Format Painter icon", "फ़ॉर्मेट पेंटर आइकन पर सिंगल-क्लिक करके", "Format Painter પર સિંગલ ક્લિક કરીને"),
                LocalizedText("Double-click the Format Painter icon", "फ़ॉर्मेट पेंटर आइकन पर डबल-ક્लिक करके", "Format Painter આઇકોન પર ડબલ ક્લિક કરીને"),
                LocalizedText("Right-click the document scrollbar", "दस्तावेज़ स्क्रॉलबार पर राइट-क्लिक करके", "ડોક્યુમેન્ટ સ્ક્રોલબાર પર રાઇટ ક્લિક કરીને"),
                LocalizedText("Hold the Tab key while typing", "टाइप करते समय Tab कुंजी दबाकर", "ટાઇપ કરતી વખતે Tab કી પકડી રાખીને")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Double-clicking Format Painter locks the brush tool active, allowing users to paint formatting across multiple paragraphs until pressing Esc.",
                hi = "फ़ॉर्मेट पेंटर पर डबल-क्लिक करने से ब्रश लॉक हो जाता है, जिससे कई जगहों पर लगातार फ़ॉर्मेटिंग लागू की जा सकती है।",
                gu = "Format Painter પર ડબલ ક્લિક કરવાથી બ્રશ લોક રહે છે અને Esc ન દબાવો ત્યાં સુધી ગમે તેટલી જગ્યાએ ફોર્મેટ લગાવી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 2,
            question = LocalizedText(
                en = "Which keyboard shortcut removes all manual character formatting (fonts, colors, sizes) and resets text back to default style?",
                hi = "कौन सा कीबोर्ड शॉर्टकट सभी मैन्युअल वर्ण स्वरूपण (फ़ॉन्ट, रंग, आकार) को हटाकर टेक्स्ट को डिफ़ॉल्ट शैली में रीसेट करता है?",
                gu = "બધા મેન્યુઅલ ફોન્ટ ફોર્મેટિંગ (રંગ, સાઇઝ, સ્ટાઇલ) દૂર કરીને લખાણને નોર્મલ સ્ટાઇલમાં રીસેટ કરવા કયો શોર્ટકટ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Spacebar", "Ctrl + Spacebar", "Ctrl + Spacebar"),
                LocalizedText("Ctrl + Backspace", "Ctrl + Backspace", "Ctrl + Backspace"),
                LocalizedText("Alt + Delete", "Alt + Delete", "Alt + Delete"),
                LocalizedText("Ctrl + Shift + C", "Ctrl + Shift + C", "Ctrl + Shift + C")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Spacebar immediately clears character-level overrides, returning text back to its base paragraph style font definitions.",
                hi = "Ctrl + Spacebar दबाने से सभी मैन्युअल फ़ॉन्ट बदलाव हट जाते हैं और टेक्स्ट डिफ़ॉल्ट नॉर्मल शैली में आ जाता है।",
                gu = "Ctrl + Spacebar દબાવવાથી તમામ વધારાના ફોન્ટ ફોર્મેટિંગ દૂર થઈને મૂળ લખાણ નોર્મલ સ્ટાઇલમાં આવી જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 2,
            question = LocalizedText(
                en = "In a 'Hanging Indent' commonly used in bibliographies and glossaries, how are the lines formatted?",
                hi = "ग्रंथसूची और शब्दावली में उपयोग किए जाने वाले 'हैंगिंग इंडेंट' (Hanging Indent) में पंक्तियाँ कैसे व्यवस्थित होती हैं?",
                gu = "સંદર્ભ સૂચિમાં વપરાતા 'Hanging Indent' માં પંક્તિઓનું ગોઠવણ કેવું હોય છે?"
            ),
            options = listOf(
                LocalizedText("The first line sits flush with the left margin, while all subsequent lines are indented inward", "पहली पंक्ति बाईं मार्जिन पर रहती है, जबकि बाद की सभी पंक्तियाँ अंदर की ओर इंडेंट होती हैं", "પ્રથમ લાઇન ડાબી બાજુ માર્જિન પર રહે છે, જ્યારે બાકીની નીચેની બધી લાઇન અંદર તરફ ખસેલી રહે છે"),
                LocalizedText("Only the first line is indented, while following lines stay at the margin", "केवल पहली पंक्ति इंडेंट होती है, बाकी मार्जिन पर रहती हैं", "માત્ર પહેલી લાઇન અંદર ખસે છે, બાકીની માર્જિન પર રહે છે"),
                LocalizedText("All lines are centered exactly", "सभी पंक्तियाँ बीच में केंद्रित होती हैं", "બધી લાઇન મધ્યમાં ગોઠવાય છે"),
                LocalizedText("Every word has a double space", "प्रत्येक शब्द में दोहरा स्पेस होता है", "દરેક શબ્દ વચ્ચે ડબલ સ્પેસ હોય છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "A hanging indent keeps line 1 at the margin and pushes line 2 and beyond to the right (e.g., 0.5 inches), highlighting author names or glossary terms.",
                hi = "हैंगिंग इंडेंट में पहली पंक्ति बाहर रहती है और बाकी पंक्तियां अंदर धंस जाती हैं, जिससे संदर्भ सूची स्पष्ट दिखती है।",
                gu = "હેંગિંગ ઇન્ડેન્ટમાં પહેલી લાઇન બહાર રહે છે અને નીચેની બધી લાઇનો જમણી બાજુ અંદર ખસેલી હોય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 2,
            question = LocalizedText(
                en = "What is the standard recommended paragraph line spacing setting in modern business documents?",
                hi = "आधुनिक व्यावसायिक और आधिकारिक दस्तावेजों में मानक अनुशंसित पैराग्राफ लाइन स्पेसिंग क्या है?",
                gu = "આધુનિક ઓફિસ અને બિઝનેસ દસ્તાવેજોમાં ભલામણ કરેલ પ્રમાણભૂત લાઇન સ્પેસિંગ કયું છે?"
            ),
            options = listOf(
                LocalizedText("Single (1.0)", "सिंगल (1.0)", "સિંગલ (1.0)"),
                LocalizedText("1.15 lines (or 1.5 lines)", "1.15 लाइन्स (या 1.5 लाइन्स)", "1.15 લાઇન્સ (અથવા 1.5 લાઇન્સ)"),
                LocalizedText("Triple (3.0)", "ट्रिपल (3.0)", "ટ્રિપલ (3.0)"),
                LocalizedText("Exactly 5 pt", "सटीक 5 pt", "ચોક્કસ 5 pt")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Line spacing of 1.15 lines with 6pt to 8pt after-paragraph spacing provides optimal readability without wasting page space.",
                hi = "1.15 लाइन स्पेसिंग पढ़ने में सबसे आरामदायक और आधुनिक आधिकारिक प्रारूपण के लिए मानक है।",
                gu = "1.15 લાઇન સ્પેસિંગ વાંચવામાં ખૂબ સરળ રહે છે અને ઓફિસ ડોક્યુમેન્ટ્સ માટે સ્ટાન્ડર્ડ ગણાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 13,
            topicId = 2,
            question = LocalizedText(
                en = "Which advanced typography feature in Word adds decorative visual outlines, outer glow, and mirror reflections to text?",
                hi = "वर्ड में कौन सी उन्नत टाइपोग्राफी सुविधा टेक्स्ट में सजावटी रूपरेखा, बाहरी चमक (Glow) और दर्पण प्रतिबिंब (Reflection) जोड़ती है?",
                gu = "વર્ડની કઈ ટાઇપોગ્રાફી સુવિધા લખાણમાં આઉટલાઇન, ગ્લો (Glow) અને મિરર રિફ્લેક્શન (Reflection) ઉમેરે છે?"
            ),
            options = listOf(
                LocalizedText("Text Effects and Typography", "टेक्स्ट इफेक्ट्स और टाइपोग्राफी (Text Effects)", "ટેક્સ્ટ ઇફેક્ટ્સ અને ટાઇપોગ્રાફી (Text Effects)"),
                LocalizedText("Superscript and Subscript", "सुपरस्क्रिप्ट और सबस्क्रिप्ट", "સુપરસ્ક્રિપ્ટ અને સબસ્ક્રિપ્ટ"),
                LocalizedText("Strikethrough", "स्ट्राइकथ्रू", "સ્ટ્રાઇકથ્રૂ"),
                LocalizedText("Bullets and Numbering", "बुलेट और नंबरिंग", "બુલેટ્સ અને નંબરિંગ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Text Effects & Typography (Home ribbon Font group) applies vector stylings such as Outline, Shadow, Reflection, and Glow to headings.",
                hi = "'Text Effects and Typography' टूल हेडिंग को आकर्षक बनाने के लिए ग्लो, शैडो और रिफ्लेक्शन जैसे प्रभाव लागू करता है।",
                gu = "'Text Effects and Typography' ટૂલ વડે હેડિંગ્સ પર શેડો, ગ્લો અને રિફ્લેક્શન જેવી સુંદર ઇફેક્ટ્સ આપી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 14,
            topicId = 2,
            question = LocalizedText(
                en = "Why is applying built-in Styles (Heading 1, Heading 2) superior to manually changing font size and bolding text?",
                hi = "फ़ॉन्ट आकार मैन्युअल रूप से बढ़ाने और बोल्ड करने की तुलना में इन-बिल्ट शैलियों (Heading 1, Heading 2) को लागू करना क्यों बेहतर है?",
                gu = "હાથેથી ફોન્ટ સાઇઝ વધારી બોલ્ડ કરવા કરતાં બિલ્ટ-ઇન સ્ટાઇલ (Heading 1, Heading 2) વાપરવી કેમ વધુ ઉત્તમ છે?"
            ),
            options = listOf(
                LocalizedText("Built-in Styles automatically generate the Table of Contents and Navigation hierarchy", "इन-बिल्ट शैलियाँ स्वचालित रूप से विषय-सूची (TOC) और नेविगेशन संरचना बनाती हैं", "બિલ્ટ-ઇન સ્ટાઇલ આપોઆપ અનુક્રમણિકા (Table of Contents) અને નેવિગેશન ટ્રી બનાવે છે"),
                LocalizedText("Built-in Styles reduce file size to zero bytes", "शैली फ़ाइल का आकार शून्य बाइट कर देती है", "તે ફાઇલ સાઇઝ શૂન્ય બાઇટ કરી દે છે"),
                LocalizedText("Built-in Styles prevent documents from being printed", "शैली दस्तावेज़ को मुद्रित होने से रोकती है", "તે ડોક્યુમેન્ટ પ્રિન્ટ થતાં અટકાવે છે"),
                LocalizedText("Built-in Styles convert paragraphs to audio files", "शैली पैराग्राफ को ऑडियो में बदल देती है", "તે પેરેગ્રાફને ઓડિયો બનાવી દે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Word relies on Heading styles to construct automated Tables of Contents, PDF bookmarks, and the Navigation Pane outline.",
                hi = "हेडिंग शैलियाँ वर्ड को स्वचालित विषय-सूची (TOC) बनाने और नेविगेशन पेन में दस्तावेज़ संरचना दिखाने में सक्षम बनाती हैं।",
                gu = "Heading સ્ટાઇલ્સથી વર્ડ આપોઆપ અનુક્રમણિકા (TOC) બનાવી શકે છે અને નેવિગેશન પેનમાં સંપૂર્ણ માળખું દેખાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 15,
            topicId = 2,
            question = LocalizedText(
                en = "Which keyboard shortcut resets paragraph formatting (indents, line spacing, margins) back to the Normal style default?",
                hi = "कौन सा कीबोर्ड शॉर्टकट पैराग्राफ स्वरूपण (इंडेंट, लाइन स्पेसिंग) को नॉर्मल शैली में रीसेट करता है?",
                gu = "કયો કીબોર્ડ શોર્ટકટ પેરેગ્રાફ ફોર્મેટિંગ (ઇન્ડેન્ટ્સ, લાઇન સ્પેસિંગ) ને નોર્મલ સ્ટાઇલમાં રીસેટ કરે છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Q", "Ctrl + Q", "Ctrl + Q"),
                LocalizedText("Ctrl + Shift + P", "Ctrl + Shift + P", "Ctrl + Shift + P"),
                LocalizedText("Ctrl + Enter", "Ctrl + Enter", "Ctrl + Enter"),
                LocalizedText("Alt + F7", "Alt + F7", "Alt + F7")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Q removes paragraph-level formatting overrides (such as indents and line spacing), restoring default style parameters.",
                hi = "Ctrl + Q पैराग्राफ स्तर के सभी बदलाव हटाकर मूल पैराग्राफ स्वरूपण पुनर्स्थापित करता है।",
                gu = "Ctrl + Q પેરેગ્રાફ પરથી વધારાના સ્પેસિંગ અને ઇન્ડેન્ટ્સ હટાવી મૂળ નોર્મલ પેરેગ્રાફમાં રીસેટ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 16,
            topicId = 2,
            question = LocalizedText(
                en = "What unit of measurement is typically used to specify 'Spacing Before' and 'Spacing After' paragraphs in Word?",
                hi = "वर्ड में पैराग्राफ के 'Spacing Before' और 'Spacing After' को निर्दिष्ट करने के लिए आमतौर पर किस माप इकाई का उपयोग किया जाता है?",
                gu = "વર્ડમાં પેરેગ્રાફની પહેલાં અને પછીની જગ્યા (Spacing Before / After) દર્શાવવા કયા માપનો એકમ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Points (pt)", "अंक (Points - pt)", "પોઇન્ટ્સ (Points - pt)"),
                LocalizedText("Kilograms (kg)", "किलोग्राम (kg)", "કિલોગ્રામ (kg)"),
                LocalizedText("Pixels per inch (ppi)", "पिक्सल प्रति इंच", "પિક્સલ્સ"),
                LocalizedText("Degrees (°)", "डिग्री (°)", "ડિગ્રી (°)")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Paragraph spacing before and after is measured in typographic points (pt), where 72 points equals 1 inch (e.g., 6pt or 12pt).",
                hi = "पैराग्राफ स्पेसिंग पॉइंट्स (pt) में मापी जाती है, जहाँ 12pt सामान्यतः एक खाली पंक्ति के बराबर होती है।",
                gu = "પેરેગ્રાફ સ્પેસિંગ પોઇન્ટ્સ (pt) માં મપાય છે, જ્યાં 12 pt આશરે એક સિંગલ લાઇન બરાબર ગણાય છે."
            )
        ),

        // ==================== Topic 3: Create and Configure Document Sections (Questions 17 to 24) ====================
        PracticalQuizQuestion(
            id = 17,
            topicId = 3,
            question = LocalizedText(
                en = "Which type of break MUST be inserted to allow a document to have both Portrait and Landscape pages in the same file?",
                hi = "एक ही फ़ाइल में पोर्ट्रेट और लैंडस्केप दोनों पृष्ठ रखने के लिए किस प्रकार का ब्रेक (Break) डाला जाना अनिवार्य है?",
                gu = "એક જ ફાઇલમાં પોટ્રેટ અને લેન્ડસ્કેપ બંને પ્રકારના પાના રાખવા માટે કયો બ્રેક મૂકવો અનિવાર્ય છે?"
            ),
            options = listOf(
                LocalizedText("Page Break (Ctrl + Enter)", "पेज ब्रेक (Ctrl + Enter)", "પેજ બ્રેક (Ctrl + Enter)"),
                LocalizedText("Section Break (Next Page)", "सेक्शन ब्रेक (Next Page)", "સેક્શન બ્રેક (Next Page)"),
                LocalizedText("Column Break (Ctrl + Shift + Enter)", "कॉलम ब्रेक", "કૉલમ બ્રેક"),
                LocalizedText("Line Break (Shift + Enter)", "लाइन ब्रेक", "લાઇન બ્રેક")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Section Break (Next Page) creates an independent document partition, allowing page setup attributes like orientation and margins to vary per section.",
                hi = "सेक्शन ब्रेक (Next Page) दस्तावेज़ को स्वतंत्र भागों में विभाजित करता है, जिससे अलग-अलग पृष्ठों पर अलग ओरिएंटेशन संभव होता है।",
                gu = "Section Break (Next Page) ડોક્યુમેન્ટનું નવું સેક્શન બનાવે છે જેથી વચ્ચેના પાનાને લેન્ડસ્કેપ અને બાકીના પાનાને પોટ્રેટ રાખી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 18,
            topicId = 3,
            question = LocalizedText(
                en = "What is the key difference between a Page Break and a Section Break in word processing?",
                hi = "वर्ड प्रोसेसिंग में पेज ब्रेक और सेक्शन ब्रेक के बीच क्या मुख्य अंतर है?",
                gu = "વર્ડ પ્રોસેસિંગમાં પેજ બ્રેક (Page Break) અને સેક્શન બ્રેક (Section Break) વચ્ચે શો મુખ્ય તફાવત છે?"
            ),
            options = listOf(
                LocalizedText("Page breaks delete text, section breaks copy text", "पेज ब्रेक टेक्स्ट हटाता है, सेक्शन ब्रेक टेक्स्ट कॉपी करता है", "પેજ બ્રેક લખાણ ભૂંસે છે, સેક્શન બ્રેક કોપી કરે છે"),
                LocalizedText("Page breaks only push text to the next page, while Section breaks allow different margins, orientation, and headers", "पेज ब्रेक केवल टेक्स्ट को अगले पेज पर भेजता है, जबकि सेक्शन ब्रेक अलग मार्जिन, ओरिएंटेशन और हेडर की अनुमति देता है", "પેજ બ્રેક માત્ર લખાણને નવા પાને મોકલે છે, જ્યારે સેક્શન બ્રેક અલગ માર્જિન, ઓરિએન્ટેશન અને હેડર રાખવાની છૂટ આપે છે"),
                LocalizedText("There is no difference between them", "उनके बीच कोई अंतर नहीं है", "બંને વચ્ચે કોઈ તફાવત નથી"),
                LocalizedText("Section breaks can only be used on computers with dual monitors", "सेक्शन ब्रेक केवल दोहरे मॉनिटर वाले कंप्यूटर पर काम करता है", "સેક્શન બ્રેક માત્ર ડબલ મોનિટર પર જ ચાલે છે")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Page breaks merely force text onto the next page under the same layout. Section breaks isolate layout settings completely.",
                hi = "पेज ब्रेक केवल पृष्ठ बदलता है; सेक्शन ब्रेक मार्जिन, हेडर/फुटर और ओरिएंटेशन जैसी लेआउट सेटिंग्स को अलग करता है।",
                gu = "પેજ બ્રેક માત્ર પેજ બદલે છે, જ્યારે સેક્શન બ્રેક પેજના માર્જિન, હેડર અને ઓરિએન્ટેશનને સ્વતંત્ર બનાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 19,
            topicId = 3,
            question = LocalizedText(
                en = "When text is formatted into two columns, which break forces text immediately to the top of the next column?",
                hi = "जब टेक्स्ट दो कॉलम में प्रारूपित हो, तो कौन सा ब्रेक टेक्स्ट को तुरंत अगले कॉलम के शीर्ष पर भेजता है?",
                gu = "જ્યારે લખાણ બે કૉલમમાં ગોઠવાયેલું હોય, ત્યારે લખાણને તુરંત બાજુની કૉલમની ટોચ પર મોકલવા કયો બ્રેક વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Column Break (Ctrl + Shift + Enter)", "कॉलम ब्रेक (Ctrl + Shift + Enter)", "કૉલમ બ્રેક (Ctrl + Shift + Enter)"),
                LocalizedText("Paragraph Return", "पैराग्राफ रिटर्न", "પેરેગ્રાફ રિટર્ન"),
                LocalizedText("Soft Line Break", "सॉफ्ट लाइन ब्रेक", "સોફ્ટ લાઇન બ્રેક"),
                LocalizedText("Continuous Section Break", "कंटीन्यूअस सेक्शन ब्रेक", "કંટીન્યુઅસ સેક્શન બ્રેક")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Shift + Enter inserts a Column Break, ending text flow in the current column and resuming at the top of the adjacent column.",
                hi = "कॉलम ब्रेक (Ctrl + Shift + Enter) वर्तमान कॉलम को समाप्त कर तुरंत अगले कॉलम के शीर्ष से लिखना शुरू करता है।",
                gu = "Column Break (Ctrl + Shift + Enter) ચાલુ કૉલમ પૂર્ણ કરી લખાણને તરત જ બાજુની કૉલમમાં મોકલે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 20,
            topicId = 3,
            question = LocalizedText(
                en = "To give a specific section a unique header without changing earlier pages, what button must be toggled OFF in Header & Footer tools?",
                hi = "पिछले पृष्ठों को बदले बिना किसी विशिष्ट सेक्शन को अनूठा हेडर देने के लिए, हेडर और फुटर टूल्स में कौन सा बटन बंद (OFF) किया जाना चाहिए?",
                gu = "અગાઉના પાના બદલ્યા વિના કોઈ ચોક્કસ સેક્શનમાં અલગ હેડર રાખવા હેડર અને ફૂટર ટૂલ્સમાં કયું બટન બંધ (OFF) કરવું પડે છે?"
            ),
            options = listOf(
                LocalizedText("Link to Previous", "पिछले से लिंक (Link to Previous)", "અગાઉના સાથે લિંક (Link to Previous)"),
                LocalizedText("Show Document Text", "दस्तावेज़ टेक्स्ट दिखाएं", "લખાણ બતાવો"),
                LocalizedText("Wrap Text", "रैप टेक्स्ट", "રેપ ટેક્સ્ટ"),
                LocalizedText("Page Numbering", "पृष्ठ क्रमांकन", "પેજ નંબરિંગ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Disabling 'Link to Previous' unlinks the active section's header from the preceding section, allowing completely unique content.",
                hi = "'Link to Previous' को बंद करने से हेडर पिछले सेक्शन से अलग हो जाता है और आप नया स्वतंत्र हेडर बना सकते हैं।",
                gu = "'Link to Previous' બટન અનસિલેક્ટ કરવાથી પાછલા સેક્શન સાથેનો સંબંધ તૂટે છે અને નવું સ્વતંત્ર હેડર બનાવી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 21,
            topicId = 3,
            question = LocalizedText(
                en = "Which Section Break type starts a new section on the exact same page without forcing a page break?",
                hi = "कौन सा सेक्शन ब्रेक प्रकार नया पृष्ठ ब्रेक किए बिना उसी पृष्ठ पर एक नया सेक्शन शुरू करता है?",
                gu = "કયો સેક્શન બ્રેક નવું પાનું શરૂ કર્યા વગર તે જ પાના પર નવું સેક્શન શરૂ કરે છે?"
            ),
            options = listOf(
                LocalizedText("Continuous Section Break", "कंटीन्यूअस सेक्शन ब्रेक (Continuous)", "કંટીન્યુઅસ સેક્શન બ્રેક (Continuous)"),
                LocalizedText("Next Page Break", "नेक्स्ट पेज ब्रेक", "નેક્સ્ટ પેજ બ્રેક"),
                LocalizedText("Even Page Break", "सम पृष्ठ ब्रेक", "બેકી પેજ બ્રેક"),
                LocalizedText("Odd Page Break", "विषम पृष्ठ ब्रेक", "એકી પેજ બ્રેક")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "A Continuous section break splits the page into independent sections on the same sheet, ideal for mixing a single-column title with multi-column text.",
                hi = "Continuous सेक्शन ब्रेक उसी पेज पर नया सेक्शन शुरू करता है, जैसे पेज के बीच में 2-कॉलम शुरू करना।",
                gu = "Continuous સેક્શન બ્રેક તે જ પાના પર નવું સેક્શન શરૂ કરે છે, દા.ત. એક જ પાના પર ઉપર હેડિંગ અને નીચે બે કૉલમ."
            )
        ),
        PracticalQuizQuestion(
            id = 22,
            topicId = 3,
            question = LocalizedText(
                en = "In the Page Setup dialog, which option ensures that margin adjustments apply only to the current active section?",
                hi = "पेज सेटअप संवाद बॉक्स में, कौन सा विकल्प यह सुनिश्चित करता है कि मार्जिन केवल वर्तमान सक्रिय सेक्शन पर लागू हो?",
                gu = "પેજ સેટઅપ ડાયલોગમાં, કયો વિકલ્પ સુનિશ્ચિત કરે છે કે માર્જિન માત્ર વર્તમાન સેક્શન પર જ લાગુ થાય?"
            ),
            options = listOf(
                LocalizedText("Apply to: Whole document", "लागू करें: संपूर्ण दस्तावेज़", "લાગુ કરો: સમગ્ર ડોક્યુમેન્ટ"),
                LocalizedText("Apply to: This section", "लागू करें: यह सेक्शन (This section)", "લાગુ કરો: આ સેક્શન (This section)"),
                LocalizedText("Cancel all changes", "सभी परिवर्तन रद्द करें", "બધા ફેરફારો રદ કરો"),
                LocalizedText("Default margins only", "केवल डिफ़ॉल्ट मार्जिन", "માત્ર ડિફોલ્ટ માર્જિન")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Setting 'Apply to: This section' isolates layout modifications strictly to the current section boundaries.",
                hi = "'Apply to: This section' चुनने से मार्जिन या ओरिएंटेशन केवल वर्तमान सेक्शन में बदलता है, बाकी दस्तावेज़ सुरक्षित रहता है।",
                gu = "'Apply to: This section' પસંદ કરવાથી માર્જિન કે પેજ લેઆઉટ માત્ર ચાલુ સેક્શનમાં જ બદલાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 23,
            topicId = 3,
            question = LocalizedText(
                en = "How can a vertical line be inserted between columns in a two-column newspaper layout in Word?",
                hi = "वर्ड में दो-कॉलम समाचार पत्र लेआउट में कॉलम के बीच एक लंबवत रेखा (Vertical Line) कैसे डाली जा सकती है?",
                gu = "વર્ડમાં બે કૉલમ વચ્ચે ઊભી વિભાજક લાઇન (Vertical Line) કેવી રીતે મૂકી શકાય છે?"
            ),
            options = listOf(
                LocalizedText("By drawing a pencil line on the screen with a stylus", "स्क्रीन पर पेंसिल से रेखा खींचकर", "સ્ક્રીન પર પેન્સિલથી દોરીને"),
                LocalizedText("Checking the 'Line between' checkbox in the More Columns dialog", "More Columns संवाद बॉक्स में 'Line between' चेकबॉक्स को चेक करके", "More Columns ડાયલોગ બોક્સમાં 'Line between' બોક્સ ટીક કરીને"),
                LocalizedText("Inserting 50 exclamation marks", "50 विस्मयादिबोधक चिन्ह डालकर", "50 ઉદ્ગારચિહ્નો મૂકીને"),
                LocalizedText("Setting margins to zero", "मार्जिन को शून्य करके", "માર્જિન શૂન્ય કરીને")
            ),
            correctAnswerIndex = 1,
            explanation = LocalizedText(
                en = "Layout tab > Columns > More Columns provides the 'Line between' option, which renders a clean vertical separator between columns automatically.",
                hi = "More Columns संवाद बॉक्स में 'Line between' विकल्प दोनों कॉलमों के बीच एक साफ लंबवत रेखा बनाता है।",
                gu = "Columns > More Columns માં 'Line between' ચેકબોક્સ ટીક કરવાથી બે કૉલમ વચ્ચે આપમેળે ઊભી રેખા આવી જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 24,
            topicId = 3,
            question = LocalizedText(
                en = "What is the primary practical purpose of inserting Section Breaks: Odd Page or Even Page in book publishing?",
                hi = "पुस्तक प्रकाशन में सेक्शन ब्रेक: Odd Page या Even Page डालने का प्राथमिक व्यावहारिक उद्देश्य क्या है?",
                gu = "પુસ્તક પ્રકાશનમાં Section Break: Odd Page કે Even Page મૂકવાનો મુખ્ય હેતુ શું છે?"
            ),
            options = listOf(
                LocalizedText("To force major chapter headings to always begin on a right-hand (odd) or left-hand (even) page", "प्रमुख अध्यायों को हमेशा दाहिने (विषम) या बाएं (सम) पृष्ठ से शुरू करने के लिए", "નવા પ્રકરણનું શીર્ષક હંમેશા જમણી બાજુના (એકી) પાના પરથી જ શરૂ થાય તે સુનિશ્ચિત કરવા"),
                LocalizedText("To delete empty paragraphs automatically", "खाली पैराग्राफ को स्वतः हटाने के लिए", "ખાલી પેરેગ્રાફ આપમેળે ડિલીટ કરવા"),
                LocalizedText("To change the language of the book", "पुस्तक की भाषा बदलने के लिए", "પુસ્તકની ભાષા બદલવા"),
                LocalizedText("To increase font size on weekends", "सप्ताहांत पर फ़ॉन्ट आकार बढ़ाने के लिए", "વીકેન્ડ પર ફોન્ટ સાઇઝ વધારવા")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Professional book standards require new chapters to start on a right-hand page (odd page). Odd Page section breaks automate this formatting rule.",
                hi = "किताबों में नए अध्याय हमेशा दाहिने (विषम) पेज से शुरू होते हैं; Odd Page ब्रेक इस नियम को स्वचालित करता है।",
                gu = "પુસ્તકોમાં નવા ચેપ્ટર હંમેશા જમણી બાજુના એકી પાનેથી શરૂ થાય છે; Odd Page સેક્શન બ્રેક આ નિયમ આપોઆપ જાળવી રાખે છે."
            )
        )
    )

    fun getRandomQuiz(): List<PracticalQuizQuestion> =
        questionBank.shuffled().take(QUIZ_QUESTION_COUNT).withBalancedOptionDistribution()

    fun getRandomQuizSession(): List<PracticalQuizQuestion> = getRandomQuiz()
}
