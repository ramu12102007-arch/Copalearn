package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter10Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        // Topic 1: Create and Manage Reference Elements (Questions 1 to 8)
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "Which keyboard shortcut inserts a Footnote at the bottom of the current page in Microsoft Word?",
                hi = "वर्ड में वर्तमान पृष्ठ के निचले भाग में फ़ुटनोट डालने के लिए कौन सा शॉर्टकट है?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં પાનાના તળિયે ફૂટનોટ ઉમેરવા કયો શોર્ટકટ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Alt + F", "Ctrl + Alt + F", "Ctrl + Alt + F"),
                LocalizedText("Ctrl + Alt + D", "Ctrl + Alt + D", "Ctrl + Alt + D"),
                LocalizedText("Ctrl + Shift + F", "Ctrl + Shift + F", "Ctrl + Shift + F"),
                LocalizedText("Alt + F4", "Alt + F4", "Alt + F4")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Alt + F inserts a footnote at the bottom of the current page; Ctrl + Alt + D inserts an endnote.",
                hi = "Ctrl + Alt + F फ़ुटनोट डालता है; Ctrl + Alt + D एंडनोट डालता है।",
                gu = "Ctrl + Alt + F ફૂટનોટ ઉમેરે છે જ્યારે Ctrl + Alt + D એન્ડનોટ ઉમેરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 1,
            question = LocalizedText(
                en = "What is the primary difference between a Footnote and an Endnote in Word?",
                hi = "वर्ड में फ़ुटनोट और एंडनोट के बीच प्राथमिक अंतर क्या है?",
                gu = "વર્ડમાં ફૂટનોટ અને એન્ડનોટ વચ્ચે મુખ્ય તફાવત શો છે?"
            ),
            options = listOf(
                LocalizedText("Footnotes appear at the bottom of the same page; Endnotes appear at the very end of the document", "फ़ुटनोट उसी पेज के नीचे दिखता है; एंडनोट दस्तावेज़ के बिल्कुल अंत में दिखता है", "ફૂટનોટ તે જ પાનાના તળિયે આવે છે; એન્ડનોટ આખા ડોક્યુમેન્ટના સૌથી છેલ્લે આવે છે"),
                LocalizedText("Footnotes are in color; Endnotes are in black and white", "फ़ुटनोट रंगीन होते हैं; एंडनोट काले-सफेद", "ફૂટનોટ કલર વાળી હોય છે; એન્ડનોટ બ્લેક એન્ડ વ્હાઇટ"),
                LocalizedText("Footnotes cannot be printed; Endnotes can be printed", "फ़ुटनोट प्रिंट नहीं हो सकते; एंडनोट प्रिंट हो सकते हैं", "ફૂટનોટ પ્રિન્ટ નથી થતી; એન્ડનોટ પ્રિન્ટ થાય છે"),
                LocalizedText("Footnotes require an internet connection", "फ़ुटनोट के लिए इंटरनेट चाहिए", "ફૂટનોટ માટે ઇન્ટરનેટ જરૂરી છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Footnotes are placed at the bottom of the page containing the reference; Endnotes are grouped at the conclusion of the entire document or section.",
                hi = "फ़ुटनोट उसी पृष्ठ के नीचे रखे जाते हैं; एंडनोट पूरे दस्तावेज़ या अनुभाग के अंत में होते हैं।",
                gu = "ફૂટનોટ જે તે પાનાના તળિયે હોય છે જ્યારે એન્ડનોટ આખા ડોક્યુમેન્ટના છેલ્લે મૂકવામાં આવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 1,
            question = LocalizedText(
                en = "Which keyboard shortcut inserts an Endnote at the end of the document in Microsoft Word?",
                hi = "वर्ड में दस्तावेज़ के अंत में एंडनोट डालने के लिए कौन सा शॉर्टकट है?",
                gu = "વર્ડમાં ડોક્યુમેન્ટના છેલ્લે એન્ડનોટ ઉમેરવા કયો શોર્ટકટ વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + Alt + D", "Ctrl + Alt + D", "Ctrl + Alt + D"),
                LocalizedText("Ctrl + Alt + E", "Ctrl + Alt + E", "Ctrl + Alt + E"),
                LocalizedText("Ctrl + Shift + E", "Ctrl + Shift + E", "Ctrl + Shift + E"),
                LocalizedText("Alt + Shift + D", "Alt + Shift + D", "Alt + Shift + D")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + Alt + D places an endnote at the end of the document formatted with Roman numerals (i, ii, iii) by default.",
                hi = "Ctrl + Alt + D दस्तावेज़ के अंत में रोमन अंकों के साथ एंडनोट डालता है।",
                gu = "Ctrl + Alt + D ડોક્યુમેન્ટના અંતે રોમન અંકો સાથે એન્ડનોટ મૂકે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 1,
            question = LocalizedText(
                en = "In Word's Source Manager, what is the role of the 'Master List'?",
                hi = "वर्ड के सोर्स मैनेजर में 'मास्टर लिस्ट' की क्या भूमिका है?",
                gu = "વર્ડના સોર્સ મેનેજરમાં 'માસ્ટર લિસ્ટ' નું શું કામ છે?"
            ),
            options = listOf(
                LocalizedText("It retains citation sources across all Word documents on that PC permanently", "यह उस पीसी पर सभी वर्ड दस्तावेज़ों में उद्धरण स्रोतों को स्थायी रूप से सुरक्षित रखता है", "તે કમ્પ્યુટરની તમામ વર્ડ ફાઇલો માટે સાયટેશન સોર્સ કાયમ સેવ રાખે છે"),
                LocalizedText("It deletes citations that are older than one month", "यह पुराने उद्धरणों को हटा देता है", "તે એક મહિના જૂના સંદર્ભો ડિલીટ કરી નાખે છે"),
                LocalizedText("It sends citation metadata to the printer", "यह प्रिंटर को डेटा भेजता है", "તે પ્રિન્ટરને ડેટા મોકલે છે"),
                LocalizedText("It counts total words typed in the document", "यह कुल शब्दों की गणना करता है", "તે કુલ શબ્દો ગણે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The Master List is a persistent database on the computer allowing reuse of bibliography sources across multiple files.",
                hi = "मास्टर लिस्ट कंप्यूटर पर एक स्थायी डेटाबेस है जो कई फाइलों में स्रोतों के पुनः उपयोग की अनुमति देती है।",
                gu = "માસ્ટર લિસ્ટ કમ્પ્યુટરમાં કાયમી રહેતો સોર્સ ડેટાબેઝ છે જેથી વારંવાર લેખકની વિગતો ટાઈપ કરવી ન પડે."
            )
        ),

        // Topic 2: Create and Manage Reference Tables (Questions 5 to 12)
        PracticalQuizQuestion(
            id = 5,
            topicId = 2,
            question = LocalizedText(
                en = "Which paragraph styles does Word scan by default to build an automatic Table of Contents?",
                hi = "स्वचालित विषय-सूची बनाने के लिए वर्ड डिफ़ॉल्ट रूप से किन शैलियों को स्कैन करता है?",
                gu = "ઓટોમેટિક TOC બનાવવા માટે વર્ડ ડિફોલ્ટ રીતે કઈ સ્ટાઇલ્સ સ્કેન કરે છે?"
            ),
            options = listOf(
                LocalizedText("Heading 1, Heading 2, and Heading 3", "Heading 1, Heading 2 और Heading 3", "Heading 1, Heading 2 અને Heading 3"),
                LocalizedText("Normal, Title, and Subtitle", "Normal, Title और Subtitle", "Normal, Title અને Subtitle"),
                LocalizedText("Strong, Emphasis, and Quote", "Strong, Emphasis और Quote", "Strong, Emphasis અને Quote"),
                LocalizedText("List Bullet and List Number", "List Bullet और List Number", "List Bullet અને List Number")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Automatic Tables of Contents scan Heading 1, 2, and 3 styles by default to construct hierarchical chapter listings.",
                hi = "स्वचालित TOC डिफ़ॉल्ट रूप से Heading 1, 2 और 3 शैलियों को स्कैन करती है।",
                gu = "ઓટોમેટિક TOC ડિફોલ્ટ રીતે Heading 1, 2 અને 3 સ્ટાઇલ્સ સ્કેન કરીને પ્રકરણોનું લિસ્ટ બનાવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 2,
            question = LocalizedText(
                en = "Which function key is used to update an existing Table of Contents or Bibliography in Word?",
                hi = "वर्ड में मौजूदा विषय-सूची या ग्रंथ सूची को अपडेट करने के लिए कौन सी फ़ंक्शन कुंजी है?",
                gu = "વર્ડમાં TOC અથવા બિબ્લિયોગ્રાફી અપડેટ કરવા કઈ ફંક્શન કી વપરાય છે?"
            ),
            options = listOf(
                LocalizedText("F9", "F9", "F9"),
                LocalizedText("F5", "F5", "F5"),
                LocalizedText("F7", "F7", "F7"),
                LocalizedText("F12", "F12", "F12")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Pressing F9 updates selected fields, tables of contents, and bibliographies immediately.",
                hi = "F9 दबाने से चयनित फ़ील्ड, विषय-सूची और ग्रंथ सूची तुरंत अपडेट हो जाती है।",
                gu = "F9 ફંક્શન કી દબાવવાથી TOC, ફિલ્ડ્સ અને બિબ્લિયોગ્રાફી તુરંત રિફ્રેશ થઈ જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 7,
            topicId = 2,
            question = LocalizedText(
                en = "What is a 'Tab Leader' in a custom Table of Contents?",
                hi = "कस्टम विषय-सूची में 'टैब लीडर' क्या है?",
                gu = "કસ્ટમ Table of Contents માં 'Tab Leader' શું છે?"
            ),
            options = listOf(
                LocalizedText("A visual line of dots, dashes, or solids connecting chapter titles to their page numbers", "अध्याय के शीर्षक और पेज नंबर को जोड़ने वाली डॉट्स या डैश की रेखा", "પ્રકરણના ટાઇટલ અને પાના નંબર વચ્ચે દોરાયેલી ટપકાં કે ડેશ વાળી લાઇન"),
                LocalizedText("The font size of the main heading", "मुख्य शीर्षक का फ़ॉन्ट आकार", "મુખ્ય હેડિંગની ફોન્ટ સાઇઝ"),
                LocalizedText("The margin width of the document", "दस्तावेज़ की मार्जिन चौड़ाई", "ડોક્યુમેન્ટનું માર્જિન"),
                LocalizedText("The username of the document author", "लेखक का उपयोगकर्ता नाम", "ડોક્યુમેન્ટ બનાવનારનું નામ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Tab leaders fill the empty horizontal gap between chapter names and right-aligned page numbers with dots, dashes, or solid rules.",
                hi = "टैब लीडर शीर्षक और पेज नंबर के बीच की खाली जगह को डॉट्स या डैश से भरता है।",
                gu = "ટેબ લીડર પ્રકરણના નામ અને જમણી બાજુના પાના નંબર વચ્ચેની ખાલી જગ્યામાં ટપકાં (...) કે ડેશ (---) ભરે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 2,
            question = LocalizedText(
                en = "What is a 'Hanging Indent' in academic reference and bibliography formatting?",
                hi = "अकादमिक संदर्भ और ग्रंथ सूची स्वरूपण में 'हैंगिंग इंडेंट' क्या है?",
                gu = "અકાદમિક રેફરન્સ અને બિબ્લિયોગ્રાફીમાં 'Hanging Indent' એટલે શું?"
            ),
            options = listOf(
                LocalizedText("First line is flush against left margin; subsequent lines indent by 0.5 inches", "पहली पंक्ति बाईं ओर संरेखित होती है; अगली पंक्तियाँ 0.5 इंच इंडेंट होती हैं", "પહેલી લાઈન ડાબેથી શરૂ થાય છે; બીજી અને પછીની લાઈનો ૦.૫ ઇંચ અંદર રહે છે"),
                LocalizedText("All lines are centered on the page", "सभी पंक्तियाँ बीच में होती हैं", "બધી લાઈનો વચ્ચે સેન્ટરમાં રહે છે"),
                LocalizedText("Text is printed upside down", "टेक्स्ट उल्टा छपता है", "લખાણ ઊંધું છપાય છે"),
                LocalizedText("Every word begins with a capital letter", "प्रत्येक शब्द बड़े अक्षर से शुरू होता है", "દરેક શબ્દ કેપિટલ થાય છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "In a hanging indent, the first line starts at the left margin, and second/subsequent lines of the entry are indented by 0.5 inches (1.27 cm).",
                hi = "हैंगिंग इंडेंट में पहली पंक्ति बाईं ओर रहती है और बाद की पंक्तियाँ 0.5 इंच अंदर खिसकी होती हैं।",
                gu = "Hanging Indent માં પહેલી લાઈન ડાબી સરહદે રહે છે અને તે પછીની લાઈનો ૦.૫ ઇંચ અંદર ખસેલી હોય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 9,
            topicId = 1,
            question = LocalizedText(
                en = "Which academic style standard formats in-text citations as (Author, Year) like '(Sharma, 2024)'?",
                hi = "कौन सी मानक शैली इन-टेक्स्ट उद्धरण को (लेखक, वर्ष) जैसे '(Sharma, 2024)' के रूप में दर्शाती है?",
                gu = "કઈ અકાદમિક સ્ટાઇલમાં ઇન-ટેક્સ્ટ સાયટેશન (લેખક, વર્ષ) જેવું કે '(Sharma, 2024)' લખાય છે?"
            ),
            options = listOf(
                LocalizedText("APA Style (American Psychological Association)", "APA शैली", "APA Style"),
                LocalizedText("IEEE Style (Institute of Electrical and Electronics Engineers)", "IEEE शैली", "IEEE Style"),
                LocalizedText("ISO 690 Numerical", "ISO 690 संख्यात्मक", "ISO 690"),
                LocalizedText("Chicago Full Note", "शिकागो फ़ुल नोट", "Chicago Style")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "APA style uses author-date parenthetical citations like (Sharma, 2024); IEEE uses bracketed numbers like [1].",
                hi = "APA शैली (लेखक, वर्ष) का उपयोग करती है; IEEE [1] जैसे कोष्ठक संख्या का उपयोग करती है।",
                gu = "APA સ્ટાઇલમાં (લેખક, વર્ષ) જેમ કે (Sharma, 2024) લખાય છે જ્યારે IEEE માં [1] જેવો નંબર વપરાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 2,
            question = LocalizedText(
                en = "How can a reader navigate directly to a chapter listed in a Word Table of Contents?",
                hi = "पाठक वर्ड विषय-सूची में सूचीबद्ध अध्याय पर सीधे कैसे नेविगेट कर सकता है?",
                gu = "વાંચક Word Table of Contents માં આપેલા પ્રકરણ પર સીધો કેવી રીતે જઈ શકે છે?"
            ),
            options = listOf(
                LocalizedText("Hold Ctrl key and Click the chapter title in the TOC", "Ctrl कुंजी दबाकर रखें और TOC में शीर्षक पर क्लिक करें", "Ctrl કી દબાવી રાખીને TOC માં પ્રકરણ પર ક્લિક કરો"),
                LocalizedText("Double-click the page number with right mouse button", "दाएं बटन से पेज नंबर पर डबल-क्लिक करें", "રાઈટ માઉસ બટનથી ડબલ ક્લિક કરો"),
                LocalizedText("Press Alt + F4", "Alt + F4 दबाएं", "Alt + F4 દબાવો"),
                LocalizedText("Re-type the document from scratch", "दस्तावेज़ को दोबारा टाइप करें", "ડોક્યુમેન્ટ ફરીથી ટાઈપ કરો")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Word TOC entries are built with hyperlinks; holding Ctrl while clicking any entry jumps directly to that document heading.",
                hi = "TOC प्रविष्टियाँ हाइपरलिंक होती हैं; Ctrl + Click से सीधे उस हेडिंग पर पहुंचा जा सकता है।",
                gu = "TOC હાઇપરલિંક ધરાવે છે; Ctrl સાથે ક્લિક કરવાથી સીધા તે પ્રકરણ પર પહોંચી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 1,
            question = LocalizedText(
                en = "What does the 'Convert...' button do in the Footnote and Endnote dialog box?",
                hi = "फ़ुटनोट और एंडनोट संवाद बॉक्स में 'Convert...' बटन क्या करता है?",
                gu = "Footnote and Endnote ડાયલોગ બોક્સમાં 'Convert...' બટન શું કામ કરે છે?"
            ),
            options = listOf(
                LocalizedText("It converts all footnotes into endnotes, or all endnotes into footnotes instantly", "यह सभी फ़ुटनोट को एंडनोट में या एंडनोट को फ़ुटनोट में बदलता है", "તે બધી ફૂટનોટને એન્ડનોટમાં અથવા એન્ડનોટને ફૂટનોટમાં ફેરવી નાખે છે"),
                LocalizedText("It converts English text into Hindi", "यह अंग्रेजी को हिंदी में बदलता है", "તે ભાષા બદલે છે"),
                LocalizedText("It converts footnotes into pictures", "यह फ़ुटनोट को चित्रों में बदलता है", "તે નોંધને ફોટામાં ફેરવે છે"),
                LocalizedText("It deletes all citations permanently", "यह सभी उद्धरणों को मिटा देता है", "તે બધી નોંધ ડિલીટ કરી નાખે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The Convert button allows swapping footnotes to endnotes or vice-versa across the whole document with one click.",
                hi = "Convert बटन पूरे दस्तावेज़ में फ़ुटनोट और एंडनोट को आपस में बदलने की अनुमति देता है।",
                gu = "Convert બટન એક ક્લિકમાં બધી ફૂટનોટને એન્ડનોટમાં કે એન્ડનોટને ફૂટનોટમાં ફેરવી દે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 2,
            question = LocalizedText(
                en = "When updating a Table of Contents (F9), when should you choose 'Update page numbers only'?",
                hi = "TOC अपडेट करते समय 'Update page numbers only' कब चुनना चाहिए?",
                gu = "TOC અપડેટ કરતી વખતે 'Update page numbers only' ક્યારે પસંદ કરવું જોઈએ?"
            ),
            options = listOf(
                LocalizedText("When text paragraphs changed length but no headings were added or renamed", "जब केवल टेक्स्ट की लंबाई बदली हो लेकिन कोई नई हेडिंग न जोड़ी गई हो", "જ્યારે લખાણની લંબાઈ બદલાઈ હોય પણ કોઈ નવું હેડિંગ ઉમેર્યું કે બદલ્યું ન હોય"),
                LocalizedText("When you added five new chapter titles", "जब आपने पांच नए अध्याय जोड़े हों", "જ્યારે પાંચ નવા પ્રકરણો ઉમેર્યા હોય"),
                LocalizedText("When you want to delete the whole document", "जब आप दस्तावेज़ हटाना चाहते हों", "જ્યારે આખો ડોક્યુમેન્ટ ડિલીટ કરવો હોય"),
                LocalizedText("When switching printer models", "प्रिंटर मॉडल बदलते समय", "પ્રિન્ટર બદલતી વખતે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "'Update page numbers only' is much faster and retains custom TOC styling when heading text has not changed.",
                hi = "'Update page numbers only' तेज़ होता है और कस्टम फॉर्मेटिंग बनाए रखता है जब शीर्षक नहीं बदले हों।",
                gu = "જ્યારે હેડિંગ બદલાયા ન હોય પણ લખાણ ઉમેરાવાથી પાના નંબર બદલાયા હોય ત્યારે Update page numbers only ઝડપી રહે છે."
            )
        )
    )

    fun getRandomQuiz(): List<PracticalQuizQuestion> =
        questionBank.shuffled().take(QUIZ_QUESTION_COUNT).withBalancedOptionDistribution()

    fun getRandomQuizSession(): List<PracticalQuizQuestion> = getRandomQuiz()
}
