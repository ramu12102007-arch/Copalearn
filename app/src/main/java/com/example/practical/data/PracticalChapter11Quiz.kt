package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalQuizQuestion
import com.example.practical.model.withBalancedOptionDistribution

object PracticalChapter11Quiz {

    const val PASSING_SCORE = 10
    const val QUIZ_QUESTION_COUNT = 12

    val questionBank: List<PracticalQuizQuestion> = listOf(
        // Topic 1: Insert Illustrations and Text Boxes (Questions 1 to 4)
        PracticalQuizQuestion(
            id = 1,
            topicId = 1,
            question = LocalizedText(
                en = "Which key should be held down while drawing a shape (e.g., Rectangle or Oval) in Word to constrain its proportions to a perfect square or circle?",
                hi = "वर्ड में कोई आकार (जैसे आयत या अंडाकार) बनाते समय पूर्ण वर्ग या वृत्त बनाने के लिए कौन सी कुंजी दबाकर रखनी चाहिए?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં લંબચોરસ કે અંડાકાર દોરતી વખતે તેને ચોરસ કે ગોળ રાખવા કઈ કી દબાવી રાખવી પડે છે?"
            ),
            options = listOf(
                LocalizedText("Shift", "Shift", "Shift"),
                LocalizedText("Ctrl", "Ctrl", "Ctrl"),
                LocalizedText("Alt", "Alt", "Alt"),
                LocalizedText("Tab", "Tab", "Tab")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Holding Shift while dragging constrains shapes to equal height and width, creating perfect squares, circles, and straight lines.",
                hi = "Shift दबाकर खींचने से ऊंचाई और चौड़ाई बराबर रहती है, जिससे सटीक वर्ग और वृत्त बनते हैं।",
                gu = "Shift કી દબાવી રાખીને ડ્રેગ કરવાથી ઊંચાઈ અને પહોળાઈ સરખી રહે છે, જેથી સાચો ચોરસ કે ગોળ બને છે."
            )
        ),
        PracticalQuizQuestion(
            id = 2,
            topicId = 1,
            question = LocalizedText(
                en = "What is the primary purpose of a SmartArt graphic in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड में स्मार्टआर्ट ग्राफ़िक का प्राथमिक उद्देश्य क्या है?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં SmartArt ગ્રાફિકનો મુખ્ય ઉપયોગ શું છે?"
            ),
            options = listOf(
                LocalizedText("To visually represent processes, hierarchies, relationships, and lists", "प्रक्रियाओं, पदानुक्रमों, संबंधों और सूचियों को दृश्य रूप से दर्शाने के लिए", "પ્રક્રિયાઓ, વંશવેલો (Hierarchy), સંબંધો અને યાદીઓને ચિત્ર રૂપે દર્શાવવા"),
                LocalizedText("To check document spelling and grammar errors automatically", "वर्तनी और व्याकरण की जाँच के लिए", "સ્પેલિંગ અને ગ્રામર ચેક કરવા"),
                LocalizedText("To compress large files into ZIP archives", "फ़ाइलों को ज़िप में कंप्रेस करने के लिए", "ફાઇલને ઝીપમાં કમ્પ્રેસ કરવા"),
                LocalizedText("To print documents in landscape mode", "दस्तावेज़ को लैंडस्केप में प्रिंट करने के लिए", "ડોક્યુમેન્ટને લેન્ડસ્કેપ પ્રિન્ટ કરવા")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "SmartArt converts complex textual information into structured diagrams like organization charts, process cycles, and pyramids.",
                hi = "स्मार्टआर्ट जटिल जानकारी को फ्लोचार्ट, संगठन चार्ट और पिरामिड जैसे डायग्राम में बदलता है।",
                gu = "SmartArt જટિલ લખાણને ફ્લોચાર્ટ, ઓર્ગેનાઇઝેશન ચાર્ટ અને પિરામિડ જેવા ડાયાગ્રામમાં ફેરવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 3,
            topicId = 1,
            question = LocalizedText(
                en = "Which type of text box is best suited for magazine callouts, sidebars, or quotes that can be positioned anywhere on a page?",
                hi = "पत्रिका के कॉलआउट, साइडबार या उद्धरणों के लिए कौन सा टेक्स्ट बॉक्स सबसे उपयुक्त है जिसे पृष्ठ पर कहीं भी ले जाया जा सकता है?",
                gu = "મેગેઝીન જેવા કોલઆઉટ, સાઇડબાર કે અવતરણો પાના પર ગમે ત્યાં ખસેડવા કયું ટેક્સ્ટ બોક્સ ઉત્તમ છે?"
            ),
            options = listOf(
                LocalizedText("Drawing Text Box (Floating Container)", "ड्रॉइंग टेक्स्ट बॉक्स (फ़्लोटिंग कंटेनर)", "Draw Text Box (ફ્લોટિંગ બોક્સ)"),
                LocalizedText("Table of Contents Field", "विषय सूची फ़ील्ड", "ટેબલ ઓફ કન્ટેન્ટ્સ"),
                LocalizedText("Footnote Area", "फ़ुटनोट क्षेत्र", "ફૂટનોટ એરિયા"),
                LocalizedText("Header and Footer section", "हेडर और फुटर अनुभाग", "હેડર-ફૂટર")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "A Text Box acts as an independent floating graphical container that can be placed, resized, rotated, and formatted anywhere in the document.",
                hi = "टेक्स्ट बॉक्स एक स्वतंत्र फ़्लोटिंग कंटेनर है जिसे दस्तावेज़ में कहीं भी रखा, घुमाया और स्टाइल किया जा सकता है।",
                gu = "ટેક્સ્ટ બોક્સ એક સ્વતંત્ર બોક્સ છે જેને ડોક્યુમેન્ટમાં કોઈપણ જગ્યાએ મૂકી, ફેરવી અને સજાવી શકાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 4,
            topicId = 1,
            question = LocalizedText(
                en = "From which tab in Microsoft Word can you insert Shapes, Pictures, 3D Models, and SmartArt?",
                hi = "माइक्रोसॉफ्ट वर्ड में किस टैब से आप आकृतियाँ, चित्र, 3D मॉडल और स्मार्टआर्ट डाल सकते हैं?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં કયા ટેબમાંથી Shapes, Pictures, 3D Models અને SmartArt ઉમેરી શકાય છે?"
            ),
            options = listOf(
                LocalizedText("Insert Tab", "Insert टैब", "Insert ટેબ"),
                LocalizedText("View Tab", "View टैब", "View ટેબ"),
                LocalizedText("Home Tab", "Home टैब", "Home ટેબ"),
                LocalizedText("Review Tab", "Review टैब", "Review ટેબ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The Insert tab hosts the Illustrations group containing Shapes, Pictures, 3D Models, SmartArt, and Charts.",
                hi = "Insert टैब में Illustrations समूह होता है जिसमें Shapes, Pictures, 3D Models और SmartArt शामिल हैं।",
                gu = "Insert ટેબમાં Illustrations ગ્રૂપ આવેલું છે જેમાં આકારો, ચિત્રો, 3D મોડેલ અને SmartArt હોય છે."
            )
        ),

        // Topic 2: Format Illustrations and Text Boxes (Questions 5 to 8)
        PracticalQuizQuestion(
            id = 5,
            topicId = 2,
            question = LocalizedText(
                en = "Which Text Wrapping option wraps paragraph text tightly around the exact irregular contours of an image or transparent PNG cutout?",
                hi = "कौन सा टेक्स्ट रैपिंग विकल्प किसी छवि या पारदर्शी पीएनजी कटआउट के अनियमित किनारों के चारों ओर कसकर टेक्स्ट लपेटता है?",
                gu = "કયો ટેક્સ્ટ રેપિંગ વિકલ્પ ચિત્ર કે પારદર્શક PNG ના વાંકાચૂંકા કિનારાઓ સાથે લખાણને બરોબર ગોઠવે છે?"
            ),
            options = listOf(
                LocalizedText("Tight Wrap", "Tight रैप", "Tight રેપ"),
                LocalizedText("In Line with Text", "In Line with Text", "In Line with Text"),
                LocalizedText("Behind Text", "Behind Text", "Behind Text"),
                LocalizedText("Top and Bottom", "Top and Bottom", "Top and Bottom")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Tight text wrapping follows the actual vector silhouette and contour of the graphic rather than a rectangular bounding box.",
                hi = "Tight टेक्स्ट रैपिंग आयताकार बॉक्स के बजाय ग्राफ़िक के वास्तविक सिल्हूट और किनारों का अनुसरण करती है।",
                gu = "Tight ટેક્સ્ટ રેપિંગ ચિત્રના સાચા આકાર અને કિનારી મુજબ લખાણને ગોઠવે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 6,
            topicId = 2,
            question = LocalizedText(
                en = "What is the default text wrapping style applied to newly inserted pictures in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड में नए डाले गए चित्रों पर लागू होने वाली डिफ़ॉल्ट टेक्स्ट रैपिंग शैली क्या है?",
                gu = "વર્ડમાં નવું ચિત્ર ઉમેરતી વખતે ડિફોલ્ટ રીતે કઈ ટેક્સ્ટ રેપિંગ સ્ટાઇલ લાગુ પડે છે?"
            ),
            options = listOf(
                LocalizedText("In Line with Text", "In Line with Text (टेक्स्ट के अनुरूप)", "In Line with Text"),
                LocalizedText("Square", "Square (चौकोर)", "Square"),
                LocalizedText("In Front of Text", "In Front of Text (टेक्स्ट के ऊपर)", "In Front of Text"),
                LocalizedText("Through", "Through (पारगामी)", "Through")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "By default, Word treats images as 'In Line with Text', behaving like an oversized single character on the current text line.",
                hi = "डिफ़ॉल्ट रूप से, वर्ड चित्रों को 'In Line with Text' मानता है, जो टेक्स्ट पंक्ति पर एक बड़े अक्षर की तरह व्यवहार करता है।",
                gu = "ડિફોલ્ટ રીતે વર્ડ ચિત્રને 'In Line with Text' તરીકે રાખે છે, જેથી તે લખાણની લાઈનમાં એક અક્ષરની જેમ બેસે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 7,
            topicId = 2,
            question = LocalizedText(
                en = "What does the 'WordArt' tool in Microsoft Word provide?",
                hi = "माइक्रोसॉफ्ट वर्ड में 'WordArt' टूल क्या प्रदान करता है?",
                gu = "માઈક્રોસોફ્ટ વર્ડમાં 'WordArt' ટૂલ શું સુવિધા આપે છે?"
            ),
            options = listOf(
                LocalizedText("Decorative typographical text styles with gradient fills, glowing contours, and 3D bevels", "ग्रैडिએન્ટ फिल, ग्लोइंग आउटलाइन और 3D बेवल के साथ सजावटी टेक्स्ट शैलियाँ", "ગ્રેડિયન્ટ કલર, ચમકદાર આઉટલાઇન અને 3D ઇફેક્ટ સાથે આકર્ષક ડેકોરેટિવ ટાઇટલ્સ"),
                LocalizedText("An automatic dictionary for spelling correction", "वर्तनी सुधार के लिए शब्दकोश", "સ્પેલિંગ માટે ડિક્શનરી"),
                LocalizedText("A compiler for writing Python code", "पायथन कोड लिखने के लिए कंपाइलर", "પાયથોન કોડિંગ"),
                LocalizedText("A spreadsheet calculator for payroll", "वेतन गणना के लिए स्प्रेडशीट", "પગાર ગણતરી માટે કેલ્ક્યુલેટર")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "WordArt applies decorative typography effects like gradients, glow, drop shadows, and 3D transforms to emphasize titles and banners.",
                hi = "वर्डआर्ट शीर्षकों और पोस्टरों को आकर्षक बनाने के लिए ग्रैडिएंट, चमक, ड्रॉप शैडो जैसी शैलियाँ लागू करता है।",
                gu = "WordArt ટાઇટલ અને બેનરને આકર્ષક બનાવવા રંગબેરંગી ગ્રેડિયન્ટ, શેડો અને 3D ઇફેક્ટ્સ આપે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 8,
            topicId = 2,
            question = LocalizedText(
                en = "How can you change an existing shape (e.g., from an Oval to a 5-Point Star) without losing its existing size, fill color, and formatting?",
                hi = "किसी मौजूदा आकार (जैसे ओवल से 5-पॉइंट स्टार) को उसके मौजूदा आकार, रंग और प्रारूप को खोए बिना कैसे बदला जा सकता है?",
                gu = "હાલના આકારને (દા.ત. ઓવલમાંથી સ્ટાર) તેની સાઈઝ અને રંગ ગુમાવ્યા વગર કેવી રીતે બદલી શકાય?"
            ),
            options = listOf(
                LocalizedText("Shape Format tab -> Edit Shape -> Change Shape", "Shape Format टैब -> Edit Shape -> Change Shape", "Shape Format ટેબ -> Edit Shape -> Change Shape"),
                LocalizedText("Delete the shape and start over from scratch", "आकार हटाएं और फिर से शुरू करें", "શેપ ડિલીટ કરી નવેસરથી બનાવો"),
                LocalizedText("Press Ctrl + Z ten times", "Ctrl + Z दस बार दबाएं", "Ctrl + Z દસ વાર દબાવો"),
                LocalizedText("Right-click desktop and click Refresh", "डेस्कटॉप पर राइट-क्लिक करके रिफ्रेश करें", "ડેસ્કટોપ રિફ્રેશ કરો")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Clicking Edit Shape -> Change Shape swaps the vector geometry instantly while preserving size, fill, border, effects, and text.",
                hi = "Edit Shape -> Change Shape पर क्लिक करने से आकार, रंग और टेक्स्ट को बनाए रखते हुए ज्यामिति तुरंत बदल जाती है।",
                gu = "Edit Shape -> Change Shape વિકલ્પ પસંદ કરવાથી કલર અને લખાણ જળવાઈ રહે છે અને માત્ર આકાર બદલાઈ જાય છે."
            )
        ),

        // Topic 3: Add Text to Graphic Elements (Questions 9 to 12)
        PracticalQuizQuestion(
            id = 9,
            topicId = 3,
            question = LocalizedText(
                en = "How do you add text inside a drawn shape (like a Rectangle or Rounded Box) in Microsoft Word?",
                hi = "वर्ड में किसी खींची गई आकृति (जैसे आयत) के अंदर टेक्स्ट कैसे जोड़ा जाता है?",
                gu = "વર્ડમાં દોરેલા આકાર (જેમ કે લંબચોરસ) ની અંદર લખાણ કેવી રીતે ઉમેરી શકાય?"
            ),
            options = listOf(
                LocalizedText("Select the shape and simply begin typing on the keyboard (or Right-Click -> Add Text)", "आकृति का चयन करें और टाइप करना शुरू करें (या राइट-क्लिक -> Add Text)", "શેપ સિલેક્ટ કરીને સીધું ટાઈપ કરો (અથવા રાઇટ-ક્લિક -> Add Text)"),
                LocalizedText("Open MS Paint and draw text as a bitmap", "MS Paint खोलें और टेक्स्ट बनाएं", "MS Paint માં જઈને ચિત્ર બનાવો"),
                LocalizedText("Convert the shape into a PDF file first", "पहले आकार को पीडीएफ में बदलें", "પહેલા PDF માં ફેરવો"),
                LocalizedText("You cannot write text inside shapes in Word", "वर्ड में आकृतियों के अंदर टेक्स्ट नहीं लिखा जा सकता", "આકારમાં ક્યારેય લખાણ લખી શકાતું નથી")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Word shapes have built-in text containers; selecting a shape and typing automatically anchors text centered inside it.",
                hi = "वर्ड आकृतियों में टेक्स्ट कंटेनर अंतर्निहित होता है; आकृति चुनकर सीधे टाइप करने से टेक्स्ट केंद्र में आ जाता है।",
                gu = "વર્ડ શેપ્સમાં અંદર ટેક્સ્ટ સમાવવાની સુવિધા હોય છે; શેપ સિલેક્ટ કરી સીધું ટાઇપ કરતાં જ લખાણ અંદર ઉમેરાઈ જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 10,
            topicId = 3,
            question = LocalizedText(
                en = "What powerful feature allows excess text that overflows Box 1 to automatically spill over into Box 2 across columns or pages?",
                hi = "कौन सी शक्तिशाली सुविधा बॉक्स 1 से अतिरिक्त टेक्स्ट को कॉलम या पृष्ठों पर स्वचालित रूप से बॉक्स 2 में प्रवाहित करने की अनुमति देती है?",
                gu = "કયું ફીચર બોક્સ ૧ માંથી વધારાનું લખાણ આપોઆપ બોક્સ ૨ માં આગળ ધપાવવાની સુવિધા આપે છે?"
            ),
            options = listOf(
                LocalizedText("Linked Text Boxes (Shape Format -> Create Link)", "लिंक किए गए टेक्स्ट बॉक्स (Create Link)", "Linked Text Boxes (Create Link)"),
                LocalizedText("AutoCorrect replacement", "स्वतः सुधार (AutoCorrect)", "ઓટો-કરેક્ટ"),
                LocalizedText("Merge Cells in Tables", "टेबल में सेल मर्ज करना", "મર્જ સેલ્સ"),
                LocalizedText("Save As dialog", "Save As संवाद", "સેવ એઝ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The Create Link tool connects two empty text boxes into a continuous thread, ideal for multi-column magazine newsletters.",
                hi = "Create Link टूल दो टेक्स्ट बॉक्स को एक सतत थ्रेड में जोड़ता है, जो समाचार पत्रों के लिए आदर्श है।",
                gu = "Create Link ટૂલ બે ટેક્સ્ટ બોક્સને જોડે છે, જેથી મેગેઝીન કે ન્યૂઝલેટરમાં લખાણ આપોઆપ એકમાંથી બીજા બોક્સમાં વહી જાય છે."
            )
        ),
        PracticalQuizQuestion(
            id = 11,
            topicId = 3,
            question = LocalizedText(
                en = "What is the fastest way to add or edit bulleted items and sub-levels in a SmartArt diagram?",
                hi = "स्मार्टआर्ट आरेख में बुलेटेड आइटम और उप-स्तरों को जोड़ने या संपादित करने का सबसे तेज़ तरीका क्या है?",
                gu = "SmartArt ડાયાગ્રામમાં મુદ્દાઓ ઉમેરવા કે સુધારવા સૌથી ઝડપી રીત કઈ છે?"
            ),
            options = listOf(
                LocalizedText("Using the SmartArt Text Pane flyout (Type Your Text Here)", "स्मार्टआर्ट टेक्स्ट पेन फ्लाईआउट (Type Your Text Here) का उपयोग करके", "SmartArt Text Pane (Type Your Text Here) ફ્લાયઆઉટ વાપરીને"),
                LocalizedText("Typing one character at a time with a hex editor", "हेक्स एडिटर से एक-एक अक्षर टाइप करके", "હેક્સ એડિટરમાં જઈને"),
                LocalizedText("Drawing each box manually by hand", "प्रत्येक बॉक्स को हाथ से अलग से बनाकर", "હાથેથી દરેક બોક્સ દોરીને"),
                LocalizedText("Printing and writing with a pen", "प्रिंट करके पेन से लिखकर", "કાગળ પર પેનથી લખીને")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The Text Pane provides an outline list where pressing Enter adds a new shape and Tab demotes it to a sub-branch automatically.",
                hi = "टेक्स्ट पेन एक आउटलाइन सूची प्रदान करता है जहाँ Enter नई आकृति जोड़ता है और Tab उसे उप-शाखा में बदलता है।",
                gu = "ટેક્સ્ટ પેન આઉટલાઇન લિસ્ટ આપે છે જ્યાં Enter દબાવતાં નવો શેપ ઉમેરાય છે અને Tab દબાવતાં પેટા-શાખા બને છે."
            )
        ),
        PracticalQuizQuestion(
            id = 12,
            topicId = 3,
            question = LocalizedText(
                en = "Which setting in Format Shape allows text inside a box to wrap naturally onto multiple lines instead of spilling past borders?",
                hi = "Format Shape में कौन सी सेटिंग बॉक्स के अंदर के टेक्स्ट को बॉर्डर से बाहर जाने के बजाय कई पंक्तियों पर लपेटने की अनुमति देती है?",
                gu = "Format Shape માં કયો વિકલ્પ બોક્સની બહાર લખાણ જવાને બદલે નવી લીટીમાં આપોઆપ વાળે છે?"
            ),
            options = listOf(
                LocalizedText("Wrap text in shape", "Wrap text in shape (आकृति में टेक्स्ट लपेटें)", "Wrap text in shape"),
                LocalizedText("Do not autofit", "Do not autofit", "Do not autofit"),
                LocalizedText("Shrink document margin", "दस्तावेज़ मार्जिन छोटा करें", "માર્જિન નાનું કરો"),
                LocalizedText("Strike through font", "स्ट्राइकथ्रू फ़ॉन्ट", "સ્ટ્રાઈકથ્રૂ")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "'Wrap text in shape' ensures sentences break gracefully at word boundaries inside the bounding perimeter of the graphic.",
                hi = "'Wrap text in shape' यह सुनिश्चित करता है कि वाक्य ग्राफ़िक की परिधि के भीतर खूबसूरती से मुड़ें।",
                gu = "'Wrap text in shape' સુનિશ્ચિત કરે છે કે વાક્યો શેપની અંદર જ નવી લાઈનમાં યોગ્ય રીતે ગોઠવાય."
            )
        ),

        // Topic 4: Modify Graphic Elements (Questions 13 to 16)
        PracticalQuizQuestion(
            id = 13,
            topicId = 4,
            question = LocalizedText(
                en = "What is the primary accessibility purpose of adding 'Alt Text' (Alternative Text) to graphics and diagrams in Word?",
                hi = "वर्ड में ग्राफ़िक्स और डायग्राम में 'Alt Text' (वैकल्पिक टेक्स्ट) जोड़ने का प्राथमिक सुगमता (एक्सेसिबिलिटी) उद्देश्य क्या है?",
                gu = "વર્ડમાં ચિત્રો અને ગ્રાફિક્સમાં 'Alt Text' ઉમેરવાનો મુખ્ય હેતુ શું છે?"
            ),
            options = listOf(
                LocalizedText("It enables screen readers to read a spoken description to visually impaired users", "यह स्क्रीन रीडर को दृष्टिबाधित उपयोगकर्ताओं के लिए विवरण पढ़कर सुनाने में सक्षम बनाता है", "તે દૃષ્ટિહીન વિદ્યાર્થીઓ માટે સ્ક્રીન રીડર દ્વારા ચિત્રનું વર્ણન બોલીને સંભળાવે છે"),
                LocalizedText("It makes the image rotate 360 degrees when clicked", "यह छवि को क्लिक करने पर 360 डिग्री घुमाता है", "તે ચિત્રને ગોળ ફેરવે છે"),
                LocalizedText("It automatically prints the graphic in ultra-high DPI", "यह ग्राफ़िक को स्वचालित रूप से उच्च गुणवत्ता में प्रिंट करता है", "તે આપોઆપ હાઇ ક્વોલિટી પ્રિન્ટ કરે છે"),
                LocalizedText("It protects the file with an encrypted password", "यह फ़ाइल को पासवर्ड से सुरक्षित करता है", "તે પાસવર્ડ પ્રોટેક્શન આપે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Alt Text describes images for screen-reading assistive technologies, ensuring visually impaired readers comprehend document visuals.",
                hi = "Alt Text स्क्रीन रीडर के लिए छवियों का वर्णन करता है ताकि दृष्टिबाधित पाठक भी दृश्य सामग्री को समझ सकें।",
                gu = "Alt Text સ્ક્રીન રીડર સોફ્ટવેરને ચિત્રનું વર્ણન વાંચવાની સુવિધા આપે છે જેથી દૃષ્ટિહીન લોકો પણ તે સમજી શકે."
            )
        ),
        PracticalQuizQuestion(
            id = 14,
            topicId = 4,
            question = LocalizedText(
                en = "What is the keyboard shortcut to Group multiple selected shapes into a single unified object in Word?",
                hi = "वर्ड में एकाधिक चयनित आकृतियों को एक एकीकृत वस्तु में समूहित (Group) करने का शॉर्टकट क्या है?",
                gu = "વર્ડમાં સિલેક્ટ કરેલા ઘણા આકારોને એકસાથે ગ્રૂપ (Group) કરવાનો કયો શોર્ટકટ છે?"
            ),
            options = listOf(
                LocalizedText("Ctrl + G", "Ctrl + G", "Ctrl + G"),
                LocalizedText("Ctrl + Shift + U", "Ctrl + Shift + U", "Ctrl + Shift + U"),
                LocalizedText("Ctrl + B", "Ctrl + B", "Ctrl + B"),
                LocalizedText("Alt + G", "Alt + G", "Alt + G")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Ctrl + G groups selected drawing objects together; Ctrl + Shift + G ungroups them back into distinct components.",
                hi = "Ctrl + G चयनित वस्तुओं को समूहित करता है; Ctrl + Shift + G उन्हें वापस अलग (Ungroup) करता है।",
                gu = "Ctrl + G સિલેક્ટ કરેલા તમામ શેપ્સને જોડીને એક બનાવી દે છે (ગ્રૂપ કરે છે)."
            )
        ),
        PracticalQuizQuestion(
            id = 15,
            topicId = 4,
            question = LocalizedText(
                en = "Which tool in the Arrange group evenly distributes multiple objects across the page horizontally or vertically with equal gaps?",
                hi = "Arrange समूह में कौन सा टूल पृष्ठ पर समान अंतराल के साथ कई वस्तुओं को क्षैतिज या लंबवत रूप से समान दूरी पर वितरित करता है?",
                gu = "Arrange ગ્રૂપમાં કયું ટૂલ તમામ ઓબ્જેક્ટ્સ વચ્ચે એકસરખી જગ્યા રાખીને આડા કે ઊભા સમાન અંતરે ગોઠવે છે?"
            ),
            options = listOf(
                LocalizedText("Distribute Horizontally / Distribute Vertically", "Distribute Horizontally / Distribute Vertically", "Distribute Horizontally / Distribute Vertically"),
                LocalizedText("Bring Forward", "Bring Forward", "Bring Forward"),
                LocalizedText("Wrap Through", "Wrap Through", "Wrap Through"),
                LocalizedText("Crop to Shape", "Crop to Shape", "Crop to Shape")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "Distribute Horizontally and Vertically automatically balance the spacing between three or more selected items.",
                hi = "Distribute Horizontally और Vertically तीन या अधिक चयनित वस्तुओं के बीच की दूरी को स्वचालित रूप से संतुलित करते हैं।",
                gu = "Distribute Horizontally અને Vertically ત્રણ કે તેથી વધુ શેપ્સ વચ્ચેની ખાલી જગ્યાને આપોઆપ એકસરખી વહેંચી દે છે."
            )
        ),
        PracticalQuizQuestion(
            id = 16,
            topicId = 4,
            question = LocalizedText(
                en = "In the Selection Pane, what does clicking the Eye icon next to an illustration do?",
                hi = "Selection Pane में किसी चित्र के बगल में आँख के आइकन पर क्लिक करने से क्या होता है?",
                gu = "Selection Pane માં ચિત્ર કે આકારની બાજુમાં આપેલી આંખના આઇકન પર ક્લિક કરવાથી શું થાય છે?"
            ),
            options = listOf(
                LocalizedText("Toggles visibility (Hides or Shows the graphic without deleting it)", "दृश्यता बदलता है (ग्राफ़िक को हटाए बिना छुपाता या दिखाता है)", "તે ચિત્રને ડિલીટ કર્યા વગર અદૃશ્ય (Hide) કે દૃશ્યમાન (Show) કરે છે"),
                LocalizedText("Permanently deletes the graphic from the hard drive", "हार्ड ड्राइव से ग्राफ़िक को स्थायी रूप से हटा देता है", "હાર્ડ ડ્રાઇવમાંથી ચિત્ર ભૂંસી નાખે છે"),
                LocalizedText("Inverts color channels into photographic negatives", "रंगों को निगेटिव में बदलता है", "કલર ઊંધા કરી નાખે છે"),
                LocalizedText("Prints the graphic on glossy photographic paper", "ग्लॉसी पेपर पर प्रिंट करता है", "ગ્લોસી પેપર પર પ્રિન્ટ કરે છે")
            ),
            correctAnswerIndex = 0,
            explanation = LocalizedText(
                en = "The Selection Pane eye icon hides or displays individual layers on the canvas, helping users work on overlapping elements.",
                hi = "Selection Pane में आंख का आइकन परतों को छुपाता या दिखाता है, जिससे ओवरलैपिंग तत्वों पर काम करना आसान होता है।",
                gu = "Selection Pane માં આંખનું ચિહ્ન કોઈપણ લેયર કે ચિત્રને ડિલીટ કર્યા વિના હાઈડ કે શો કરવાની સુવિધા આપે છે."
            )
        )
    )

    fun getRandomQuiz(): List<PracticalQuizQuestion> =
        questionBank.shuffled().take(QUIZ_QUESTION_COUNT).withBalancedOptionDistribution()

    fun getRandomQuizSession(): List<PracticalQuizQuestion> = getRandomQuiz()
}
