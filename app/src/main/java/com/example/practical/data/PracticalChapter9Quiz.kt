package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter9Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        // Topic 1: Create Tables (Questions 1 to 8)
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "Which dialog box in Microsoft Word converts raw comma-separated text into a structured table?",
                hi = "माइक्रोसॉफ्ट वर्ड में कौन सा संवाद बॉक्स कॉमा-अलग टेक्स्ट को संरचित टेबल में बदलता है?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં કયો ડાયલોગ બોક્સ કોમા વાળા લખાણને ટેબલમાં ફેરવે છે?"
            ),
            options = listOf(
                LocalizedText("Convert Text to Table", "कन्वर्ट टेक्स्ट टू टेबल", "Convert Text to Table"),
                LocalizedText("Table Wizard", "टेबल विज़ार्ड", "Table Wizard"),
                LocalizedText("Format Cells", "फ़ॉर्मेट सेल्स", "Format Cells"),
                LocalizedText("Data Import Utility", "डेटा इम्पोर्ट", "Data Import")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Insert > Table > Convert Text to Table automatically parses comma, tab, or custom delimiters into grid columns.",
                hi = "Insert > Table > Convert Text to Table कॉमा या टैब से अलग किए गए टेक्स्ट को टेबल में बदलता है।",
                gu = "Insert > Table > Convert Text to Table કોમા કે ટેબ વાળા લખાણને આપમેળે ટેબલમાં ફેરવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 1,
            question = LocalizedText(
                en = "What is the maximum dimension of a table that can be quickly created using the visual Table Grid in Word?",
                hi = "वर्ड में विज़ुअल टेबल ग्रिड का उपयोग करके अधिकतम किस आकार की टेबल जल्दी बनाई जा सकती है?",
                gu = "વર્ડમાં વિઝ્યુઅલ ગ્રીડ સિલેક્ટરથી વધુમાં વધુ કેટલા કદનું ટેબલ સીધું બનાવી શકાય છે?"
            ),
            options = listOf(
                LocalizedText("10 columns by 8 rows", "10 कॉलम x 8 पंक्तियाँ", "૧૦ કોલમ x ૮ હરોળ"),
                LocalizedText("5 columns by 5 rows", "5 कॉलम x 5 पंक्तियाँ", "૫ કોલમ x ૫ હરોળ"),
                LocalizedText("15 columns by 10 rows", "15 कॉलम x 10 पंक्तियाँ", "૧૫ કોલમ x ૧૦ હરોળ"),
                LocalizedText("20 columns by 20 rows", "20 कॉलम x 20 पंक्तियाँ", "૨૦ કોલમ x ૨૦ હરોળ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The visual dropdown grid allows dragging mouse up to 10 columns by 8 rows; larger tables require the 'Insert Table...' dialog box.",
                hi = "विज़ुअल ग्रिड 10 कॉलम x 8 पंक्तियों तक सीमित है; बड़ी तालिकाओं के लिए Insert Table डायलॉग का उपयोग किया जाता है।",
                gu = "વિઝ્યુઅલ ગ્રીડથી ૧૦x૮ સુધીનું ટેબલ બને છે; તેનાથી મોટા ટેબલ માટે Insert Table ડાયલોગ બોક્સ વાપરવું પડે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 1,
            question = LocalizedText(
                en = "What happens when you press the Tab key while cursor is in the very last cell (bottom-right) of a Word table?",
                hi = "वर्ड टेबल के अंतिम सेल (निचले-दाएं) में Tab कुंजी दबाने पर क्या होता है?",
                gu = "વર્ડ ટેબલના સૌથી છેલ્લા સેલમાં Tab કી દબાવવાથી શું થાય છે?"
            ),
            options = listOf(
                LocalizedText("It automatically appends a new empty row at the bottom", "यह नीचे स्वतः एक नई खाली पंक्ति जोड़ता है", "તે નીચે આપમેળે નવી ખાલી હરોળ ઉમેરે છે"),
                LocalizedText("It exits the table and jumps to the next page", "यह टेबल से बाहर निकल जाता है", "તે ટેબલમાંથી બહાર નીકળી જાય છે"),
                LocalizedText("It deletes the contents of the last cell", "यह सेल की सामग्री हटा देता है", "તે છેલ્લા સેલનો ડેટા ડિલીટ કરી નાખે છે"),
                LocalizedText("It closes Microsoft Word immediately", "यह वर्ड को तुरंत बंद कर देता है", "તે વર્ડ બંધ કરી દે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Pressing Tab in the last cell automatically appends a new row at the bottom of the table.",
                hi = "अंतिम सेल में Tab दबाने से टेबल के अंत में एक नई पंक्ति स्वतः जुड़ जाती है।",
                gu = "છેલ્લા સેલમાં Tab દબાવવાથી ટેબલના અંતે આપોઆપ નવી હરોળ ઉમેરાઈ જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 1,
            question = LocalizedText(
                en = "Which icon appears at the top-left corner of a selected Word table used to move the table?",
                hi = "चयनित वर्ड टेबल के ऊपरी-बाएं कोने पर कौन सा आइकन दिखाई देता है जिसका उपयोग टेबल को स्थानांतरित करने के लिए किया जाता है?",
                gu = "ટેબલ સિલેક્ટ કરતાં ઉપર ડાબી બાજુએ ટેબલ ખસેડવા માટે કયું ચિહ્ન દેખાય છે?"
            ),
            options = listOf(
                LocalizedText("Table Move Handle (four-headed arrow icon)", "टेबल मूव हैंडल (चार-तीर आइकन)", "Table Move Handle (ચાર તીર વાળું ચિહ્ન)"),
                LocalizedText("Resize Square Handle", "रिसाइज़ स्क्वायर हैंडल", "રીસાઇઝ સ્ક્વેર હેન્ડલ"),
                LocalizedText("Pin Anchor Icon", "पिन एंकर आइकन", "પીન એન્કર આઇકન"),
                LocalizedText("Selection Lasso", "सिलेक्शन लैस्सो", "સિલેક્શન લાસો")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The Table Move Handle at the top-left allows clicking to select the whole table or dragging it across the page.",
                hi = "ऊपरी-बाएं स्थित टेबल मूव हैंडल पूरी टेबल चुनने और स्थानांतरित करने की सुविधा देता है।",
                gu = "ઉપર ડાબી બાજુનું Table Move Handle આખું ટેબલ સિલેક્ટ કરવા અને પેજ પર ગમે ત્યાં ખસેડવા માટે વપરાય છે."
            )
        ),

        // Topic 2: Modify Tables (Questions 5 to 12)
        PracticalQuizQuestion(
            id = 5,
            topicId = 2,
            question = LocalizedText(
                en = "Which keyboard shortcut instantly splits a table into two independent tables at the cursor row?",
                hi = "कर्सर पंक्ति पर टेबल को तुरंत दो अलग तालिकाओं में विभाजित करने के लिए कौन सा शॉर्टकट है?",
                gu = "કર્સર વાળી લાઈનથી ટેબલને બે અલગ ટેબલમાં વિભાજિત કરવાનો શોર્ટકટ કયો છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Shift + Enter", "Ctrl + Shift + Enter", "Ctrl + Shift + Enter"),
                LocalizedText("Alt + Shift + D", "Alt + Shift + D", "Alt + Shift + D"),
                LocalizedText("Ctrl + Enter", "Ctrl + Enter", "Ctrl + Enter"),
                LocalizedText("Shift + F7", "Shift + F7", "Shift + F7")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Shift + Enter splits the table at the active row and inserts a normal paragraph break between the two new tables.",
                hi = "Ctrl + Shift + Enter टेबल को कर्सर पंक्ति पर दो भागों में विभाजित करता है।",
                gu = "Ctrl + Shift + Enter કર્સર પોઝિશન પરથી ટેબલને વચ્ચેથી બે ભાગમાં વહેંચી નાખે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 2,
            question = LocalizedText(
                en = "Why is the 'Repeat Header Rows' feature critical when formatting long tables spanning multiple pages?",
                hi = "कई पृष्ठों तक फैलने वाली लंबी तालिकाओं को फ़ॉर्मेट करते समय 'Repeat Header Rows' क्यों आवश्यक है?",
                gu = "એક કરતાં વધુ પાનામાં લંબાતા ટેબલ માટે 'Repeat Header Rows' કેમ મહત્વનું છે?"
            ),
            options = listOf(
                LocalizedText("It automatically reprints column titles at the top of page 2 and every subsequent page", "यह पेज 2 और प्रत्येक पृष्ठ के शीर्ष पर कॉलम शीर्षक स्वतः दोहराता है", "તે બીજા પાનાથી શરૂ કરીને તમામ પાનાની ટોચ પર હેડર આપોઆપ રિપીટ કરે છે"),
                LocalizedText("It prevents students from editing the document", "यह दस्तावेज़ संपादन को रोकता है", "તે લખાણ બદલવા પર પ્રતિબંધ મૂકે છે"),
                LocalizedText("It converts the table into an Excel spreadsheet", "यह टेबल को एक्सेल में बदल देता है", "તે ટેબલને એક્સેલમાં ફેરવી નાખે છે"),
                LocalizedText("It doubles the font size of the header row", "यह हेडर का फ़ॉन्ट आकार दोगुना करता है", "તે હેડરની ફોન્ટ સાઇઝ ડબલ કરી નાખે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Repeat Header Rows ensures column labels reprint at the top of every subsequent printed page dynamically.",
                hi = "Repeat Header Rows बहु-पृष्ठ दस्तावेज़ों में प्रत्येक पृष्ठ के शीर्ष पर हेडर शीर्षक दोहराता है।",
                gu = "Repeat Header Rows લાંબા ટેબલમાં દરેક પાનાની ટોચ પર ટાઇટલ આપોઆપ પ્રિન્ટ કરે છે જેથી વાંચવામાં સરળ રહે."
            )
        ),
        PracticalQuizQuestion(
            id = 7,
            topicId = 2,
            question = LocalizedText(
                en = "In the Sort dialog box, what is the importance of checking '(•) Header row' under 'My list has'?",
                hi = "सॉर्ट संवाद बॉक्स में, 'My list has' के तहत 'Header row' चेक करने का क्या महत्व है?",
                gu = "Sort ડાયલોગ બોક્સમાં My list has હેઠળ 'Header row' સિલેક્ટ રાખવાનું શું મહત્વ છે?"
            ),
            options = listOf(
                LocalizedText("It excludes the top title row from being sorted alphabetically into the data", "यह शीर्ष पंक्ति को डेटा के साथ सॉर्ट होने से बचाता है", "તે ટાઇટલ રો ને ડેટાની સાથે આડીઅવળી સોર્ટ થતી અટકાવે છે"),
                LocalizedText("It highlights all cells in green color", "यह सभी सेल को हरे रंग में हाइलाइट करता है", "તે બધા સેલને લીલા રંગમાં બદલે છે"),
                LocalizedText("It deletes duplicate records automatically", "यह डुप्लिकेट रिकॉर्ड हटा देता है", "તે ડુપ્લીકેટ રેકોર્ડ આપોઆપ કાઢી નાખે છે"),
                LocalizedText("It creates an automatic calculation formula", "यह स्वचालित गणना फॉर्मूला बनाता है", "તે આપોઆપ સરવાળો ગણી નાખે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Selecting 'Header row' instructs Word to treat row 1 as column labels rather than sorting it as data.",
                hi = "'Header row' चुनने से वर्ड पहली पंक्ति को शीर्षक मानता है और डेटा के साथ सॉर्ट नहीं करता।",
                gu = "Header row સિલેક્ટ કરવાથી વર્ડ પહેલી લાઇનને હેડિંગ ગણે છે અને તેને ડેટા સાથે સોર્ટ કરતું નથી."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 2,
            question = LocalizedText(
                en = "What is the difference between Cell Margin and Cell Spacing in Microsoft Word tables?",
                hi = "वर्ड तालिकाओं में सेल मार्जिन और सेल स्पेसिंग के बीच क्या अंतर है?",
                gu = "વર્ડ ટેબલમાં Cell Margin અને Cell Spacing વચ્ચે શું તફાવત છે?"
            ),
            options = listOf(
                LocalizedText("Margin is internal padding inside the cell; Spacing is the gap between neighboring cells", "मार्जिन सेल के अंदर की दूरी है; स्पेसिंग सेलों के बीच की खाली जगह है", "Margin સેલની અંદરની જગ્યા છે; Spacing બે સેલ્સ વચ્ચેની ખાલી જગ્યા છે"),
                LocalizedText("Margin changes font color; Spacing changes font style", "मार्जिन रंग बदलता है; स्पेसिंग शैली बदलती है", "માર્જિન કલર બદલે છે; સ્પેસિંગ સ્ટાઇલ બદલે છે"),
                LocalizedText("Margin is for rows only; Spacing is for columns only", "मार्जिन केवल पंक्तियों के लिए है; स्पेसिंग केवल कॉलम के लिए है", "માર્જિન હરોળ માટે છે; સ્પેસિંગ કોલમ માટે છે"),
                LocalizedText("They are identical settings with no difference", "दोनों में कोई अंतर नहीं है", "બંને સરખા જ સેટિંગ્સ છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Cell Margin defines the internal padding from cell borders to text; Cell Spacing introduces visible physical gaps between distinct cells.",
                hi = "मार्जिन बॉर्डर और टेक्स्ट के बीच की आंतरिक दूरी है; स्पेसिंग सेलों के बीच का भौतिक अंतर है।",
                gu = "સેલ માર્જિન અંદરનું પેડિંગ છે જ્યારે સેલ સ્પેસિંગ બે સેલ્સ વચ્ચેની ખાલી જગ્યા છે."
            )
        ),

        // Topic 3: Create and Modify Lists (Questions 9 to 16)
        PracticalQuizQuestion(
            id = 9,
            topicId = 3,
            question = LocalizedText(
                en = "Which keyboard shortcut applies standard bullet list formatting to selected paragraphs in Word?",
                hi = "वर्ड में चयनित पैराग्राफ पर मानक बुलेट सूची लागू करने के लिए कौन सा शॉर्टकट है?",
                gu = "વર્ડમાં સિલેક્ટ કરેલા લખાણ પર બુલેટ લિસ્ટ લાગુ કરવા કયો શોર્ટકટ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Shift + L", "Ctrl + Shift + L", "Ctrl + Shift + L"),
                LocalizedText("Ctrl + Shift + B", "Ctrl + Shift + B", "Ctrl + Shift + B"),
                LocalizedText("Alt + Shift + N", "Alt + Shift + N", "Alt + Shift + N"),
                LocalizedText("Ctrl + Alt + U", "Ctrl + Alt + U", "Ctrl + Alt + U")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Shift + L instantly applies standard bullet list formatting to highlighted paragraphs.",
                hi = "Ctrl + Shift + L चयनित पैराग्राफ पर तुरंत बुलेट सूची लागू करता है।",
                gu = "Ctrl + Shift + L સિલેક્ટ કરેલા પેરેગ્રાફ પર તુરંત સ્ટાન્ડર્ડ બુલેટ લિસ્ટ લાગુ કરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 3,
            question = LocalizedText(
                en = "Which key is used to increase indentation and demote a list item to a nested sub-level (e.g., from 1 to 1.1)?",
                hi = "सूची आइटम को उप-स्तर (जैसे 1 से 1.1) में ले जाने के लिए कौन सी कुंजी का उपयोग किया जाता है?",
                gu = "લિસ્ટના મુદ્દાને પેટા-લેવલમાં (દા.ત. ૧ માંથી ૧.૧) અંદર લઈ જવા કઈ કી વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Tab key", "Tab कुंजी", "Tab કી"),
                LocalizedText("Shift key", "Shift कुंजी", "Shift કી"),
                LocalizedText("Backspace key", "Backspace कुंजी", "Backspace કી"),
                LocalizedText("Esc key", "Esc कुंजी", "Esc કી")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Pressing Tab demotes a list item to the next sub-level; pressing Shift + Tab promotes it back to a higher level.",
                hi = "Tab कुंजी सूची आइटम को उप-स्तर में ले जाती है; Shift + Tab इसे वापस लाती है।",
                gu = "Tab કી લિસ્ટના મુદ્દાને પેટા-લેવલમાં અંદર લઈ જાય છે; Shift + Tab તેને પાછું બહાર લાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 3,
            question = LocalizedText(
                en = "How can a user start a numbered question paper list directly at question number 50?",
                hi = "उपयोगकर्ता प्रश्न 50 से सीधे क्रमांकित सूची कैसे शुरू कर सकता है?",
                gu = "પ્રશ્નપત્રમાં લિસ્ટને સીધું પ્રશ્ન નંબર ૫૦ થી કેવી રીતે શરૂ કરી શકાય?"
            ),
            options = listOf(
                LocalizedText("Right-click number > Set Numbering Value > enter 50", "नंबर पर राइट-क्लिक करें > Set Numbering Value > 50 दर्ज करें", "નંબર પર રાઈટ-ક્લિક > Set Numbering Value > ૫૦ લખો"),
                LocalizedText("Manually type 50 on every line without auto numbering", "हर पंक्ति पर मैन्युअल 50 टाइप करें", "દરેક લાઈન પર જાતે ૫૦ ટાઈપ કરો"),
                LocalizedText("Press Tab 50 times on keyboard", "कीबोर्ड पर 50 बार Tab दबाएं", "કીબોર્ડ પર ૫૦ વાર Tab દબાવો"),
                LocalizedText("Change paper margins to 50 cm", "मार्जिन को 50 cm में बदलें", "માર્જિન ૫૦ cm કરો")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Right-clicking any list number and opening 'Set Numbering Value' allows setting any arbitrary starting number.",
                hi = "नंबर पर राइट-क्लिक करके 'Set Numbering Value' से कोई भी प्रारंभिक संख्या सेट की जा सकती है।",
                gu = "નંબર પર રાઈટ-ક્લિક કરી 'Set Numbering Value' માંથી ગમે તે નંબરથી લિસ્ટ શરૂ કરી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 3,
            question = LocalizedText(
                en = "In which dialog box can custom decorative bullet characters (such as checkmarks or logos) be created?",
                hi = "कस्टम सजावटी बुलेट वर्ण (जैसे चेकमार्क या लोगो) किस संवाद बॉक्स में बनाए जा सकते हैं?",
                gu = "કયા ડાયલોગ બોક્સમાંથી ખરાની નિશાની કે લોગો જેવા કસ્ટમ બુલેટ બનાવી શકાય છે?"
            ),
            options = listOf(
                LocalizedText("Define New Bullet dialog box", "डिफ़ाइन न्यू बुलेट संवाद बॉक्स", "Define New Bullet ડાયલોગ બોક્સ"),
                LocalizedText("Font Color Chooser", "फ़ॉन्ट कलर पिकर", "ફોન્ટ કલર ચૂઝર"),
                LocalizedText("Page Setup Borders", "पेज सेटअप बॉर्डर्स", "પેજ સેટઅપ બોર્ડર્સ"),
                LocalizedText("Track Changes Options", "ट्रैक चेंजेस ऑप्शंस", "ટ્રેક ચેન્જીસ ઓપ્શન્સ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Home > Bullets > Define New Bullet opens the dialog allowing selection of Symbol (Wingdings), Picture, or Font styling.",
                hi = "Bullets > Define New Bullet सिंबल (Wingdings), चित्र या फ़ॉन्ट से कस्टम बुलेट बनाने की सुविधा देता है।",
                gu = "Bullets > Define New Bullet માંથી Symbol (Wingdings) કે Picture વાપરીને કસ્ટમ બુલેટ બનાવી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 13,
            topicId = 2,
            question = LocalizedText(
                en = "Which command equalizes the widths of multiple selected columns in a Word table instantly?",
                hi = "वर्ड टेबल में कई चयनित कॉलमों की चौड़ाई को तुरंत समान बनाने वाला कमांड कौन सा है?",
                gu = "વર્ડ ટેબલમાં સિલેક્ટ કરેલી બધી કોલમની પહોળાઈ એકસરખી કરવા કયો કમાન્ડ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Distribute Columns", "डिस्ट्रीब्यूट कॉलम्स", "Distribute Columns"),
                LocalizedText("Equalize Cells", "इक्वलाइज़ सेल्स", "Equalize Cells"),
                LocalizedText("Align Margins", "अलाइन मार्जिन", "Align Margins"),
                LocalizedText("AutoSort Columns", "ऑटोसॉर्ट कॉलम्स", "AutoSort Columns")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Table Tools Layout > Cell Size > Distribute Columns divides the total width equally among selected columns.",
                hi = "Distribute Columns चयनित सभी कॉलम की चौड़ाई को समान रूप से विभाजित करता है।",
                gu = "Distribute Columns સિલેક્ટ કરેલી તમામ કોલમની પહોળાઈ એકસરખી સરખા ભાગે વહેંચી નાખે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 14,
            topicId = 3,
            question = LocalizedText(
                en = "What happens when you press Enter twice on an empty line within a numbered or bulleted list?",
                hi = "नंबर्ड या बुलेटेड सूची में खाली लाइन पर दो बार Enter दबाने से क्या होता है?",
                gu = "લિસ્ટમાં ખાલી લાઇન પર બે વાર Enter દબાવવાથી શું થાય છે?"
            ),
            options = listOf(
                LocalizedText("It automatically terminates list formatting and returns to Normal paragraph style", "यह सूची स्वरूपण समाप्त करता है और सामान्य पैराग्राफ पर लौटता है", "તે લિસ્ટ મોડ આપોઆપ બંધ કરી સામાન્ય પેરેગ્રાફ સ્ટાઇલમાં આવી જાય છે"),
                LocalizedText("It deletes the whole preceding list", "यह पिछली पूरी सूची हटा देता है", "તે આગળનું આખું લિસ્ટ ડિલીટ કરી નાખે છે"),
                LocalizedText("It switches numbering into Roman numerals", "यह रोमन अंकों में बदल जाता है", "તે રોમન અંકોમાં ફેરવાઈ જાય છે"),
                LocalizedText("It starts a new table", "यह नई टेबल शुरू करता है", "તે નવું ટેબલ શરૂ કરે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Pressing Enter on an empty bullet line removes the bullet and restores Normal paragraph formatting.",
                hi = "खाली बुलेट पर Enter दबाने से बुलेट हट जाता है और सामान्य टेक्स्ट शुरू हो जाता है।",
                gu = "ખાલી બુલેટ પર Enter દબાવવાથી બુલેટ હટી જાય છે અને સામાન્ય લખાણ મોડ શરૂ થઈ જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 15,
            topicId = 2,
            question = LocalizedText(
                en = "Which AutoFit option in Word automatically resizes table columns to tightly hug the text contents of each cell?",
                hi = "वर्ड में कौन सा ऑटो-फ़िट विकल्प प्रत्येक सेल की सामग्री के अनुसार कॉलम का आकार स्वतः बदलता है?",
                gu = "વર્ડમાં કયો AutoFit વિકલ્પ સેલના લખાણની લંબાઈ મુજબ કોલમની પહોળાઈ આપોઆપ ગોઠવે છે?"
            ),
            options = listOf(
                LocalizedText("AutoFit to Contents", "ऑटो-फ़िट टू कंटेंट्स", "AutoFit to Contents"),
                LocalizedText("AutoFit to Window", "ऑटो-फ़िट टू विंडो", "AutoFit to Window"),
                LocalizedText("Fixed Column Width", "फ़िक्स्ड कॉलम विड्थ", "Fixed Column Width"),
                LocalizedText("AutoFit to Margin", "ऑटो-फ़िट टू मार्जिन", "AutoFit to Margin")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "AutoFit to Contents shrinks or expands each column to match the longest text entry in that column.",
                hi = "AutoFit to Contents प्रत्येक कॉलम को उसमें मौजूद सबसे लंबे टेक्स्ट के अनुसार समायोजित करता है।",
                gu = "AutoFit to Contents દરેક કોલમમાં રહેલા સૌથી લાંબા લખાણ મુજબ કોલમ સાઇઝ ગોઠવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 16,
            topicId = 1,
            question = LocalizedText(
                en = "When converting a Word table back to text using 'Tabs', what is the primary benefit?",
                hi = "'Tabs' का उपयोग करके वर्ड टेबल को टेक्स्ट में बदलते समय मुख्य लाभ क्या है?",
                gu = "ટેબલમાંથી સામાન્ય લખાણ બનાવતી વખતે 'Tabs' વાપરવાનો મુખ્ય ફાયદો શું છે?"
            ),
            options = listOf(
                LocalizedText("It preserves neat column alignment in plain text editors without printing borders", "यह बॉर्डर के बिना भी सादे टेक्स्ट में कॉलम संरेखण बनाए रखता है", "તે બોર્ડર વગર પણ સાદા ટેક્સ્ટ એડિટરમાં કોલમ સીધી જાળવી રાખે છે"),
                LocalizedText("It doubles the word count automatically", "यह शब्द संख्या दोगुनी करता है", "તે શબ્દોની સંખ્યા ડબલ કરી નાખે છે"),
                LocalizedText("It permanently locks the file with a password", "यह पासवर्ड से फ़ाइल लॉक करता है", "તે ફાઈલને પાસવર્ડથી લોક કરી દે છે"),
                LocalizedText("It turns all fonts into Wingdings", "यह सभी फ़ॉन्ट को विंगडिंग्स बनाता है", "તે બધા અક્ષરોને વિંગડિંગ્સ બનાવી દે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Using Tabs as delimiter retains columnar alignment across text editors like Notepad without requiring table gridlines.",
                hi = "टैब का उपयोग करने से नोटपैड जैसे टेक्स्ट एडिटर में भी कॉलम संरेखण बना रहता है।",
                gu = "ટેબ ડીલીમીટર વાપરવાથી નોટપેડ જેવા સાદા એડિટરમાં પણ કોલમ આડીઅવળી થયા વગર સીધી રહે છે."
            )
        )
    )

    fun getRandomQuiz(): List<PracticalQuizQuestion> =
        questionBank.shuffled().take(QUIZ_QUESTION_COUNT).withBalancedOptionDistribution()

    fun getRandomQuizSession(): List<PracticalQuizQuestion> = getRandomQuiz()
}
