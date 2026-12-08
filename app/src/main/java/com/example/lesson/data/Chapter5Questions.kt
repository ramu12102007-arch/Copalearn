package com.example.lesson.data

import com.example.lesson.model.LocalizedList
import com.example.lesson.model.LocalizedText
import com.example.lesson.model.Question

object Chapter5Questions {
    val allQuestions: List<Question> = listOf(
        // Topic 1: Introduction to Word Processing (c5_q1 to c5_q3)
        Question(
            id = "c5_q1",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the primary definition of Word Processing?",
                hi = "वर्ड प्रोसेसिंग की मूल परिभाषा क्या है?",
                gu = "વર્ડ પ્રોસેસિંગની મૂળ વ્યાખ્યા શું છે?"
            ),
            options = LocalizedList(
                en = listOf("Using a computer to create, edit, format, and print text documents", "Creating mathematical slide animations", "Editing audio tracks and sound frequencies", "Compiling machine assembly code"),
                hi = listOf("कंप्यूटर का उपयोग करके टेक्स्ट दस्तावेज बनाना, संपादित करना, सजाना और प्रिंट करना", "गणितीय स्लाइड एनिमेशन बनाना", "ऑडियो ट्रैक और साउंड फ्रीक्वेंसी संपादित करना", "मशीन असेंबली कोड कंपाइल करना"),
                gu = listOf("કોમ્પ્યુટર વડે દસ્તાવેજ તૈયાર કરવા, સુધારવા, ફોર્મેટ કરવા અને પ્રિન્ટ કરવા", "એનિમેશન બનાવવું", "ઓડિયો એડિટિંગ કરવું", "કોડિંગ કરવું")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q2",
            chapterId = 5,
            question = LocalizedText(
                en = "Which of the following is a major advantage of electronic word processing over manual mechanical typewriters?",
                hi = "पारंपरिक मैनुअल टाइपराइटर की तुलना में इलेक्ट्रॉनिक वर्ड प्रोसेसिंग का सबसे बड़ा लाभ क्या है?",
                gu = "સામાન્ય ટાઇપરાઇટરની સરખામણીમાં ઇલેક્ટ્રોનિક વર્ડ પ્રોસેસિંગનો સૌથી મોટો ફાયદો કયો છે?"
            ),
            options = LocalizedList(
                en = listOf("Ability to correct mistakes easily without retyping the entire page", "Storing documents digitally for future reuse", "Applying rich fonts, colors, and spell-checking", "All of the above"),
                hi = listOf("पूरा पन्ना दोबारा टाइप किए बिना गलतियों को आसानी से सुधारना", "भविष्य के लिए दस्तावेजों को डिजिटल रूप से सहेजना", "फॉन्ट, रंग और स्पेलिंग चेक की सुविधा", "उपरोक्त सभी"),
                gu = listOf("ફરીથી ટાઇપ કર્યા વિના ભૂલો સુધારવી", "ડિજિટલ ફાઇલ સંગ્રહ", "સ્પેલિંગ ચેક અને ફોન્ટ ફોર્મેટિંગ", "આપેલ તમામ")
            ),
            correctOptionIndex = 3
        ),
        Question(
            id = "c5_q3",
            chapterId = 5,
            question = LocalizedText(
                en = "Which of the following is an open-source free alternative to commercial word processors?",
                hi = "व्यावसायिक वर्ड प्रोसेसर का ओपन-सोर्स मुफ्त विकल्प कौन सा है?",
                gu = "નીચેનામાંથી કયો ઓપન સોર્સ ફ્રી વર્ડ પ્રોસેસર છે?"
            ),
            options = LocalizedList(
                en = listOf("LibreOffice Writer", "CorelDRAW", "Adobe Photoshop", "AutoCAD"),
                hi = listOf("लिब्रेऑफिस राइटर (LibreOffice Writer)", "कोरल ड्रॉ", "एडोब फोटोशॉप", "ऑटोकेड"),
                gu = listOf("લિબ્રેઓફિસ રાઇટર (LibreOffice Writer)", "કોરલ ડ્રો", "ફોટોશોપ", "ઓટોકેડ")
            ),
            correctOptionIndex = 0
        ),

        // Topic 2: Introduction to MS-Word (c5_q4 to c5_q6)
        Question(
            id = "c5_q4",
            chapterId = 5,
            question = LocalizedText(
                en = "Which company develops and markets Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड का विकास और विपणन किस कंपनी द्वारा किया जाता है?",
                gu = "માઈક્રોસોફ્ટ વર્ડ કઈ કંપની દ્વારા બનાવવામાં આવ્યું છે?"
            ),
            options = LocalizedList(
                en = listOf("Microsoft Corporation", "Google LLC", "Apple Inc.", "Oracle Corporation"),
                hi = listOf("माइक्रोसॉफ्ट कॉर्पोरेशन (Microsoft Corporation)", "गूगल", "एप्पल", "ओरेकल"),
                gu = listOf("માઈક્રોસોફ્ટ કોર્પોરેશન (Microsoft Corporation)", "ગૂગલ", "એપલ", "ઓરેકલ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q5",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the default file extension of modern MS-Word documents (Word 2007 and newer)?",
                hi = "आधुनिक एमएस-वर्ड दस्तावेजों (वर्ड 2007 और नए) का डिफ़ॉल्ट फाइल एक्सटेंशन क्या है?",
                gu = "આધુનિક MS-Word દસ્તાવેજોનું ડિફોલ્ટ ફાઇલ એક્સટેન્શન શું છે?"
            ),
            options = LocalizedList(
                en = listOf(".docx", ".xlsx", ".pptx", ".txt"),
                hi = listOf(".docx", ".xlsx", ".pptx", ".txt"),
                gu = listOf(".docx", ".xlsx", ".pptx", ".txt")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q6",
            chapterId = 5,
            question = LocalizedText(
                en = "Which run command in the Windows Run dialog (Win + R) launches MS-Word immediately?",
                hi = "विंडोज रन डायलॉग (Win + R) में कौन सा रन कमांड टाइप करने पर एमएस-वर्ड तुरंत खुल जाता है?",
                gu = "Windows Run બોક્સમાં કયો કમાન્ડ લખવાથી MS-Word સીધું ખુલે છે?"
            ),
            options = LocalizedList(
                en = listOf("winword", "msword", "word", "wordpad"),
                hi = listOf("winword", "msword", "word", "wordpad"),
                gu = listOf("winword", "msword", "word", "wordpad")
            ),
            correctOptionIndex = 0
        ),

        // Topic 3: Features and Uses of MS-Word (c5_q7 to c5_q9)
        Question(
            id = "c5_q7",
            chapterId = 5,
            question = LocalizedText(
                en = "Which of the following is commonly created using Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड का उपयोग करके आमतौर पर क्या तैयार किया जाता है?",
                gu = "MS Word નો ઉપયોગ કરીને સામાન્ય રીતે શું બનાવવામાં આવે છે?"
            ),
            options = LocalizedList(
                en = listOf("Resumes, official letters, and project reports", "Relational database SQL schemas", "3D architectural floor plans", "Operating system kernels"),
                hi = listOf("बायोडाटा (Resume), आधिकारिक पत्र और प्रोजेक्ट रिपोर्ट्स", "रिलेशनल डेटाबेस SQL स्कीमा", "3D आर्किटेक्चरल फ्लोर प्लान", "ऑपरेटिंग सिस्टम कर्नेल"),
                gu = listOf("રિઝ્યુમ, સત્તાવાર પત્રો અને પ્રોજેક્ટ રિપોર્ટસ", "ડેટાબેઝ", "3D નકશા", "કર્નલ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q8",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the WYSIWYG feature provided by MS-Word?",
                hi = "एमएस-वर्ड द्वारा प्रदान की जाने वाली WYSIWYG सुविधा का क्या अर्थ है?",
                gu = "MS Word ની WYSIWYG સુવિધાનો અર્થ શું છે?"
            ),
            options = LocalizedList(
                en = listOf("What You See Is What You Get", "When You Send It Writes Graphs", "Word Yields Standard Input Writing", "Window System Input Output Yield"),
                hi = listOf("What You See Is What You Get (जैसा स्क्रीन पर दिखता है वैसा ही प्रिंट होता है)", "When You Send It Writes Graphs", "Word Yields Standard Input Writing", "Window System Input Output Yield"),
                gu = listOf("What You See Is What You Get (જેવું સ્ક્રીન પર દેખાય તેવું જ પ્રિન્ટ થાય)", "When You Send...", "Word Yields...", "Window System...")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q9",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the maximum zoom percentage supported in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड में अधिकतम ज़ूम प्रतिशत कितना समर्थित है?",
                gu = "Microsoft Word માં મહત્તમ ઝૂમ (Zoom) ટકાવારી કેટલી હોય છે?"
            ),
            options = LocalizedList(
                en = listOf("500%", "400%", "200%", "1000%"),
                hi = listOf("500%", "400%", "200%", "1000%"),
                gu = listOf("500%", "400%", "200%", "1000%")
            ),
            correctOptionIndex = 0
        ),

        // Topic 4: MS-Word Interface and Ribbon (c5_q10 to c5_q12)
        Question(
            id = "c5_q10",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the broad horizontal panel at the top of MS Word containing tabs and command groups called?",
                hi = "एमएस वर्ड में शीर्ष पर स्थित चौड़ी पट्टी क्या कहलाती है जिसमें विभिन्न टैब्स और कमांड समूह होते हैं?",
                gu = "MS Word માં ટોચ પર આવેલી આડી પટ્ટી જેમાં ટેબ્સ અને ટૂલ્સ હોય છે તેને શું કહેવાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Ribbon", "Formula Bar", "Status Bar", "Taskbar"),
                hi = listOf("रिबन (Ribbon)", "फॉर्मूला बार", "स्टेटस बार", "टास्कबार"),
                gu = listOf("રિબન (Ribbon)", "ફોર્મ્યુલા બાર", "સ્ટેટસ બાર", "ટાસ્કબાર")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q11",
            chapterId = 5,
            question = LocalizedText(
                en = "Which bar is located at the very bottom of the Word window displaying page numbers and word count?",
                hi = "वर्ड विंडो के सबसे नीचे कौन सी बार स्थित होती है जो पेज नंबर और कुल शब्द गणना प्रदर्शित करती है?",
                gu = "વર્ડ વિન્ડોની સૌથી નીચે આવેલી બાર કઈ છે જે પેજ નંબર અને શબ્દોની સંખ્યા દર્શાવે છે?"
            ),
            options = LocalizedList(
                en = listOf("Status Bar", "Title Bar", "Scroll Bar", "Quick Access Toolbar"),
                hi = listOf("स्टेटस बार (Status Bar)", "टाइटल बार", "स्क्रॉल बार", "क्विक एक्सेस टूलबार"),
                gu = listOf("સ્ટેટસ બાર (Status Bar)", "ટાઇટલ બાર", "સ્ક્રોલ બાર", "ક્વિક એક્સેસ ટૂલબાર")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q12",
            chapterId = 5,
            question = LocalizedText(
                en = "Which customizable toolbar sits above or below the Ribbon providing 1-click access to Save, Undo, and Redo?",
                hi = "रिबन के ऊपर कौन सा कस्टमाइजेबल टूलबार होता है जो सेव, अनडू और रीडू के त्वरित बटन प्रदान करता है?",
                gu = "રિબન પાસે આવેલું કયું ટૂલબાર Save, Undo, Redo ના ઝડપી બટન આપે છે?"
            ),
            options = LocalizedList(
                en = listOf("Quick Access Toolbar (QAT)", "Menu Bar", "Control Strip", "Mini Toolbar"),
                hi = listOf("क्विक एक्सेस टूलबार (Quick Access Toolbar - QAT)", "मेन्यू बार", "कंट्रोल स्ट्रिप", "मिनी टूलबार"),
                gu = listOf("ક્વિક એક્સેસ ટૂલબાર (Quick Access Toolbar - QAT)", "મેનુ બાર", "કંટ્રોલ સ્ટ્રીપ", "મિની ટૂલબાર")
            ),
            correctOptionIndex = 0
        ),

        // Topic 5: Creating, Opening and Saving Documents (c5_q13 to c5_q15)
        Question(
            id = "c5_q13",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the standard keyboard shortcut to create a New blank document in MS-Word?",
                hi = "एमएस-वर्ड में नया खाली दस्तावेज (New Document) खोलने का मानक कीबोर्ड शॉर्टकट क्या है?",
                gu = "MS Word માં નવો કોરો દસ્તાવેજ બનાવવાનો શોર્ટકટ કયો છે?"
            ),
            options = LocalizedList(
                en = listOf("Ctrl + N", "Ctrl + O", "Ctrl + S", "Ctrl + M"),
                hi = listOf("Ctrl + N", "Ctrl + O", "Ctrl + S", "Ctrl + M"),
                gu = listOf("Ctrl + N", "Ctrl + O", "Ctrl + S", "Ctrl + M")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q14",
            chapterId = 5,
            question = LocalizedText(
                en = "Which function key directly opens the 'Save As' dialog box in MS-Word?",
                hi = "एमएस-वर्ड में सीधे 'Save As' डायलॉग बॉक्स खोलने वाली फंक्शन की (Function Key) कौन सी है?",
                gu = "MS Word માં સીધું 'Save As' ડાયલોગ બોક્સ ખોલવા કઈ ફંક્શન કી વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("F12", "F5", "F7", "F1"),
                hi = listOf("F12", "F5", "F7", "F1"),
                gu = listOf("F12", "F5", "F7", "F1")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q15",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the key difference between 'Save' (Ctrl + S) and 'Save As' (F12)?",
                hi = "'Save' (Ctrl + S) और 'Save As' (F12) के बीच मुख्य अंतर क्या है?",
                gu = "'Save' (Ctrl + S) અને 'Save As' (F12) વચ્ચે મુખ્ય તફાવત શું છે?"
            ),
            options = LocalizedList(
                en = listOf("Save updates the current file; Save As allows saving with a new name, location, or file type", "Save deletes the file; Save As prints it", "Save closes Word; Save As opens Excel", "There is no difference"),
                hi = listOf("Save वर्तमान फाइल को अपडेट करता है; Save As नए नाम, स्थान या फाइल प्रारूप में सहेजने देता है", "Save फाइल मिटाता है", "Save वर्ड बंद करता है", "दोनों में कोई अंतर नहीं है"),
                gu = listOf("Save ફાઇલને અપડેટ કરે છે; Save As નવા નામે કે સ્થાને સેવ કરવાની મંજૂરી આપે છે", "Save ડિલીટ કરે છે", "Save બંધ કરે છે", "કોઈ તફાવત નથી")
            ),
            correctOptionIndex = 0
        ),

        // Topic 6: Editing and Selecting Text (c5_q16 to c5_q18)
        Question(
            id = "c5_q16",
            chapterId = 5,
            question = LocalizedText(
                en = "In MS-Word, what is selected when you Double-Click on a word with the mouse?",
                hi = "एमएस-वर्ड में माउस से किसी शब्द पर डबल-क्लिक (Double-Click) करने पर क्या चुना जाता है?",
                gu = "MS Word માં કોઈ શબ્દ પર ડબલ-ક્લિક કરવાથી શું સિલેક્ટ થાય છે?"
            ),
            options = LocalizedList(
                en = listOf("The entire single word", "The entire paragraph", "The entire document", "The current sentence only"),
                hi = listOf("वह पूरा एक शब्द (The entire single word)", "पूरा पैराग्राफ", "संपूर्ण दस्तावेज", "केवल चालू वाक्य"),
                gu = listOf("તે આખો શબ્દ (The entire single word)", "આખો પેરાગ્રાફ", "આખો દસ્તાવેજ", "માત્ર વાક્ય")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q17",
            chapterId = 5,
            question = LocalizedText(
                en = "What action selects an entire paragraph at once in MS-Word?",
                hi = "एमएस-वर्ड में एक साथ पूरा पैराग्राफ चुनने के लिए क्या किया जाता है?",
                gu = "MS Word માં આખો પેરાગ્રાફ એક સાથે સિલેક્ટ કરવા શું કરવું પડે?"
            ),
            options = LocalizedList(
                en = listOf("Triple-clicking anywhere inside the paragraph", "Right-clicking the text", "Pressing Ctrl + Backspace", "Scrolling the mouse wheel"),
                hi = listOf("पैराग्राफ के अंदर कहीं भी तीन बार क्लिक (Triple-click) करना", "टेक्स्ट पर राइट-क्लिक करना", "Ctrl + Backspace दबाना", "माउस व्हील घुमाना"),
                gu = listOf("પેરાગ્રાફમાં ૩ વાર ક્લિક (Triple-click) કરવું", "રાઇટ ક્લિક કરવું", "Ctrl + Backspace દબાવવું", "વ્હીલ ફેરવવું")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q18",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the shortcut key to select the entire document from start to finish?",
                hi = "दस्तावेज के शुरुआत से अंत तक संपूर्ण टेक्स्ट को एक साथ चुनने का शॉर्टकट क्या है?",
                gu = "સમગ્ર દસ્તાવેજને એક સાથે સિલેક્ટ કરવાનો શોર્ટકટ કયો છે?"
            ),
            options = LocalizedList(
                en = listOf("Ctrl + A", "Ctrl + S", "Ctrl + C", "Ctrl + Z"),
                hi = listOf("Ctrl + A (Select All)", "Ctrl + S", "Ctrl + C", "Ctrl + Z"),
                gu = listOf("Ctrl + A (Select All)", "Ctrl + S", "Ctrl + C", "Ctrl + Z")
            ),
            correctOptionIndex = 0
        ),

        // Topic 7: Text Formatting – Font, Size, Colour and Styles (c5_q19 to c5_q21)
        Question(
            id = "c5_q19",
            chapterId = 5,
            question = LocalizedText(
                en = "What are the keyboard shortcuts for Bold, Italic, and Underline formatting respectively?",
                hi = "बोल्ड, इटैलिक और अंडरलाइन फॉर्मेटिंग के कीबोर्ड शॉर्टकट क्रमशः क्या हैं?",
                gu = "Bold, Italic અને Underline ફોર્મેટિંગના શોર્ટકટ્સ અનુક્રમે કયા છે?"
            ),
            options = LocalizedList(
                en = listOf("Ctrl + B, Ctrl + I, Ctrl + U", "Ctrl + D, Ctrl + K, Ctrl + L", "Alt + B, Alt + I, Alt + U", "Shift + B, Shift + I, Shift + U"),
                hi = listOf("Ctrl + B, Ctrl + I, Ctrl + U", "Ctrl + D, Ctrl + K, Ctrl + L", "Alt + B, Alt + I, Alt + U", "Shift + B, Shift + I, Shift + U"),
                gu = listOf("Ctrl + B, Ctrl + I, Ctrl + U", "Ctrl + D, Ctrl + K, Ctrl + L", "Alt + B, Alt + I, Alt + U", "Shift + B, Shift + I, Shift + U")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q20",
            chapterId = 5,
            question = LocalizedText(
                en = "Which feature formats text to appear slightly below the normal baseline, such as writing '2' in H₂O?",
                hi = "कौन सी सुविधा टेक्स्ट को सामान्य लाइन से थोड़ा नीचे लिखती है, जैसे H₂O में '2' लिखना?",
                gu = "H₂O માં '2' લખવા માટે સામાન્ય લાઇનથી સહેજ નીચે લખાણ દર્શાવતી સુવિધા કઈ છે?"
            ),
            options = LocalizedList(
                en = listOf("Subscript (Ctrl + =)", "Superscript (Ctrl + Shift + +)", "Strikethrough", "Shadow"),
                hi = listOf("सबस्क्रिप्ट (Subscript - Ctrl + =)", "सुपरस्क्रिप्ट (Ctrl + Shift + +)", "स्ट्राइकथ्रू", "शैडो"),
                gu = listOf("સબસ્ક્રિપ્ટ (Subscript - Ctrl + =)", "સુપરસ્ક્રિપ્ટ", "સ્ટ્રાઇકથ્રૂ", "શેડો")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q21",
            chapterId = 5,
            question = LocalizedText(
                en = "Which shortcut cycles selected text through Sentence case, UPPERCASE, and lowercase?",
                hi = "चुने हुए टेक्स्ट को सेंटेंस केस, अपरकेस और लोअरकेस में बदलने का कीबोर्ड शॉर्टकट कौन सा है?",
                gu = "લખાણને કેપિટલ કે સ્મોલ અક્ષરોમાં ફેરવવા (Change Case) કયો શોર્ટકટ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Shift + F3", "Ctrl + F3", "Alt + F3", "F3 only"),
                hi = listOf("Shift + F3", "Ctrl + F3", "Alt + F3", "केवल F3"),
                gu = listOf("Shift + F3", "Ctrl + F3", "Alt + F3", "માત્ર F3")
            ),
            correctOptionIndex = 0
        ),

        // Topic 8: Paragraph Formatting – Alignment, Indentation and Spacing (c5_q22 to c5_q24)
        Question(
            id = "c5_q22",
            chapterId = 5,
            question = LocalizedText(
                en = "Which paragraph alignment flushes text evenly against both the left and right margins, like books and newspapers?",
                hi = "कौन सा पैराग्राफ अलाइनमेंट किताबों और समाचार पत्रों की तरह टेक्स्ट को बाएं और दाएं दोनों किनारों से एकदम सीधा बराबर करता है?",
                gu = "પુસ્તકોની જેમ કયું એલાઇનમેન્ટ લખાણને બંને કિનારીઓથી એકસરખું સીધું રાખે છે?"
            ),
            options = LocalizedList(
                en = listOf("Justify (Ctrl + J)", "Align Left (Ctrl + L)", "Center (Ctrl + E)", "Align Right (Ctrl + R)"),
                hi = listOf("जस्टिफाई (Justify - Ctrl + J)", "लेफ्ट (Ctrl + L)", "सेंटर (Ctrl + E)", "राइट (Ctrl + R)"),
                gu = listOf("જસ્ટિફાય (Justify - Ctrl + J)", "Left (Ctrl + L)", "Center (Ctrl + E)", "Right (Ctrl + R)")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q23",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the keyboard shortcut for Center Alignment in MS-Word?",
                hi = "एमएस-वर्ड में सेंटर अलाइनमेंट (बीच में संरेखण) का कीबोर्ड शॉर्टकट क्या है?",
                gu = "MS Word માં સેન્ટર એલાઇનમેન્ટ (Center Alignment) નો શોર્ટકટ કયો છે?"
            ),
            options = LocalizedList(
                en = listOf("Ctrl + E", "Ctrl + C", "Ctrl + M", "Ctrl + R"),
                hi = listOf("Ctrl + E", "Ctrl + C", "Ctrl + M", "Ctrl + R"),
                gu = listOf("Ctrl + E", "Ctrl + C", "Ctrl + M", "Ctrl + R")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q24",
            chapterId = 5,
            question = LocalizedText(
                en = "What does 'Line Spacing' refer to in paragraph formatting?",
                hi = "पैराग्राफ फॉर्मेटिंग में 'लाइन स्पेसिंग' (Line Spacing) से क्या तात्पर्य है?",
                gu = "પેરાગ્રાફ ફોર્મેટિંગમાં 'લાઇન સ્પેસિંગ' એટલે શું?"
            ),
            options = LocalizedList(
                en = listOf("The vertical distance between lines of text within a paragraph", "The space between two letters", "The width of the page margins", "The number of paragraphs on a page"),
                hi = listOf("एक पैराग्राफ के अंदर दो पंक्तियों के बीच की लंबवत दूरी", "दो अक्षरों के बीच की दूरी", "पेज मार्जिन की चौड़ाई", "एक पेज पर पैराग्राफों की संख्या"),
                gu = listOf("પેરાગ્રાફની બે લીટીઓ વચ્ચેની ઊભી જગ્યા", "બે અક્ષરો વચ્ચેની જગ્યા", "માર્જિનની પહોળાઈ", "પાના પરના પેરાગ્રાફ")
            ),
            correctOptionIndex = 0
        ),

        // Topic 9: Bullets and Numbering (c5_q25 to c5_q27)
        Question(
            id = "c5_q25",
            chapterId = 5,
            question = LocalizedText(
                en = "When is a Bulleted List preferred over a Numbered List in MS-Word?",
                hi = "एमएस-वर्ड में नंबरिंग सूची के बजाय बुलेटेड (Bulleted) सूची को कब प्राथमिकता दी जाती है?",
                gu = "MS Word માં નંબરિંગના બદલે બુલેટ્સ (Bulleted List) ક્યારે વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("When the sequence or order of items is not important", "When listing step-by-step cooking recipes", "When ranking sports teams by points", "When printing formal chronological invoices"),
                hi = listOf("जब बिंदुओं का क्रम या प्राथमिकता महत्वपूर्ण न हो", "जब चरणबद्ध रेसिपी लिखी जा रही हो", "जब रैंकिंग की जा रही हो", "जब क्रमिक चालान बन रहा हो"),
                gu = listOf("જ્યારે મુદ્દાઓનો કોઈ ચોક્કસ ક્રમ મહત્વનો ન હોય", "પગલાંવાર પદ્ધતિ માટે", "રેન્કિંગ આપવા", "ઇનવોઇસ માટે")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q26",
            chapterId = 5,
            question = LocalizedText(
                en = "Which key demotes a list item to create an indented sub-bullet?",
                hi = "सूची में किसी बिंदु को आगे खिसकाकर सब-बुलेट (उप-बिंदु) बनाने के लिए कौन सी की दबाई जाती है?",
                gu = "સબ-બુલેટ (પેટા મુદ્દો) બનાવવા માટે કઈ કી દબાવવામાં આવે છે?"
            ),
            options = LocalizedList(
                en = listOf("Tab", "Shift", "Alt", "Esc"),
                hi = listOf("Tab की", "Shift", "Alt", "Esc"),
                gu = listOf("Tab કી", "Shift", "Alt", "Esc")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q27",
            chapterId = 5,
            question = LocalizedText(
                en = "What type of list allows organizing complex documents into hierarchical levels (e.g., 1 -> 1.1 -> 1.1.1)?",
                hi = "कौन सी सूची जटिल दस्तावेजों को पदानुक्रमित स्तरों (जैसे 1 -> 1.1 -> 1.1.1) में व्यवस्थित करने की अनुमति देती है?",
                gu = "પેટા-સ્તરો (જેમ કે 1 -> 1.1 -> 1.1.1) બનાવવા કઈ યાદી વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Multilevel List", "Flat List", "Bullet Grid", "Roman Only List"),
                hi = listOf("मल्टीलेवल लिस्ट (Multilevel List)", "फ्लैट लिस्ट", "बुलेट ग्रिड", "रोमन लिस्ट"),
                gu = listOf("મલ્ટીલેવલ લિસ્ટ (Multilevel List)", "ફ્લેટ લિસ્ટ", "બુલેટ ગ્રીડ", "રોમન લિસ્ટ")
            ),
            correctOptionIndex = 0
        ),

        // Topic 10: Page Layout – Margins, Orientation and Size (c5_q28 to c5_q30)
        Question(
            id = "c5_q28",
            chapterId = 5,
            question = LocalizedText(
                en = "What are the two standard Page Orientations available in MS-Word?",
                hi = "एमएस-वर्ड में उपलब्ध दो मानक पेज ओरिएंटेशन कौन से हैं?",
                gu = "MS Word માં કયા બે મુખ્ય પેજ ઓરિએન્ટેશન હોય છે?"
            ),
            options = LocalizedList(
                en = listOf("Portrait (vertical) and Landscape (horizontal)", "Header and Footer", "Top and Bottom", "Letter and Legal"),
                hi = listOf("पोर्ट्रेट (Portrait - सीधा खड़ा) और लैंडस्केप (Landscape - आड़ा)", "हेडर और फुटर", "टॉप और बॉटम", "लेटर और लीगल"),
                gu = listOf("Portrait (ઊભું) અને Landscape (આડું)", "હેડર અને ફૂટર", "ટોપ અને બોટમ", "લેટર અને લીગલ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q29",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the universal standard paper size widely used in Indian offices and schools?",
                hi = "भारतीय कार्यालयों और स्कूलों में व्यापक रूप से उपयोग होने वाला मानक कागज आकार कौन सा है?",
                gu = "ભારતીય ઓફિસો અને શાળાઓમાં સૌથી વધુ વપરાતી પ્રમાણભૂત કાગળ સાઇઝ કઈ છે?"
            ),
            options = LocalizedList(
                en = listOf("A4 (210 x 297 mm)", "Letter (8.5 x 11 inches)", "Executive", "A3"),
                hi = listOf("A4 (210 x 297 मिमी)", "Letter", "Executive", "A3"),
                gu = listOf("A4 (210 x 297 mm)", "Letter", "Executive", "A3")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q30",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the additional margin space added to the binding side of a document called?",
                hi = "किताब की जिल्दसाजी (बाइंडिंग) के लिए छोड़े जाने वाले अतिरिक्त खाली स्थान को क्या कहा जाता है?",
                gu = "પુસ્તક બાઇન્ડિંગ માટે છોડવામાં આવતી વધારાની માર્જિન જગ્યાને શું કહેવાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Gutter Margin", "Mirror Margin", "Negative Margin", "Blank Margin"),
                hi = listOf("गटर मार्जिन (Gutter Margin)", "मिरर मार्जिन", "नेगेटिव मार्जिन", "ब्लैंक मार्जिन"),
                gu = listOf("ગટર માર્જિન (Gutter Margin)", "મિરર માર્જિન", "નેગેટિવ માર્જિન", "બ્લેન્ક માર્જિન")
            ),
            correctOptionIndex = 0
        ),

        // Topic 11: Inserting Tables and Formatting Tables (c5_q31 to c5_q33)
        Question(
            id = "c5_q31",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the rectangular intersection of a row and a column in an MS Word table called?",
                hi = "एमएस वर्ड टेबल में पंक्ति (Row) और स्तंभ (Column) का कटान बिंदु क्या कहलाता है?",
                gu = "ટેબલમાં આડી રો અને ઊભા કોલમના કાપતા ચોરસ ભાગને શું કહેવાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Cell", "Block", "Grid", "Box"),
                hi = listOf("सेल (Cell)", "ब्लॉक", "ग्रिड", "बॉक्स"),
                gu = listOf("સેલ (Cell)", "બ્લોક", "ગ્રીડ", "બોક્સ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q32",
            chapterId = 5,
            question = LocalizedText(
                en = "Which operation combines two or more adjacent selected cells into a single larger cell?",
                hi = "कौन सी प्रक्रिया दो या दो से अधिक चुनी हुई सेलों को मिलाकर एक बड़ी सेल में बदल देती है?",
                gu = "બે કે તેથી વધુ સેલ્સને જોડીને એક મોટી સેલ બનાવવાની પ્રક્રિયાને શું કહે છે?"
            ),
            options = LocalizedList(
                en = listOf("Merge Cells", "Split Cells", "AutoFit", "Group Rows"),
                hi = listOf("मर्ज सेल्स (Merge Cells)", "स्प्लिट सेल्स", "ऑटोफिट", "ग्रुप रो"),
                gu = listOf("મર્જ સેલ્સ (Merge Cells)", "સ્પ્લિટ સેલ્સ", "ઓટોફિટ", "ગ્રૂપ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q33",
            chapterId = 5,
            question = LocalizedText(
                en = "In a table, pressing the 'Tab' key from the very last cell of the final row does what?",
                hi = "टेबल की अंतिम पंक्ति की अंतिम सेल में 'Tab' की दबाने पर क्या होता है?",
                gu = "ટેબલની છેલ્લી રોની છેલ્લી સેલમાં Tab કી દબાવતાં શું થાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Automatically inserts a brand new blank row at the bottom", "Exits MS Word immediately", "Deletes the entire table", "Splits the table into two"),
                hi = listOf("टेबल के नीचे स्वतः एक नई खाली पंक्ति (New Row) जुड़ जाती है", "वर्ड बंद हो जाता है", "पूरी टेबल मिट जाती है", "टेबल दो भागों में बंट जाती है"),
                gu = listOf("આપમેળે નીચે નવી ખાલી રો (Row) ઉમેરાઈ જાય છે", "વર્ડ બંધ થઈ જાય છે", "ટેબલ ડિલીટ થાય છે", "ટેબલ વિભાજિત થાય છે")
            ),
            correctOptionIndex = 0
        ),

        // Topic 12: Inserting Pictures, Shapes and Symbols (c5_q34 to c5_q36)
        Question(
            id = "c5_q34",
            chapterId = 5,
            question = LocalizedText(
                en = "Under which Ribbon tab are Pictures, Shapes, Icons, and Charts inserted in MS-Word?",
                hi = "एमएस-वर्ड में चित्र, आकृतियां (Shapes), आइकन और चार्ट किस रिबन टैब से जोड़े जाते हैं?",
                gu = "MS Word માં ફોટો, આકારો અને ચાર્ટ કયા ટેબમાંથી ઉમેરવામાં આવે છે?"
            ),
            options = LocalizedList(
                en = listOf("Insert Tab", "Home Tab", "View Tab", "Review Tab"),
                hi = listOf("Insert टैब", "Home टैब", "View टैब", "Review टैब"),
                gu = listOf("Insert ટેબ", "Home ટેબ", "View ટેબ", "Review ટેબ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q35",
            chapterId = 5,
            question = LocalizedText(
                en = "Which tool is used to cut away or trim unwanted outer edges of an inserted photograph?",
                hi = "किसी डाले गए चित्र के अनचाहे बाहरी किनारों को काटने या छांटने के लिए किस टूल का उपयोग किया जाता है?",
                gu = "ફોટાના નકામા ભાગને કાપવા માટે કયું ટૂલ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Crop Tool", "Cut Tool", "Delete Key", "Erase Pen"),
                hi = listOf("क्रॉप टूल (Crop Tool)", "कट टूल", "डिलीट की", "इरेज़र"),
                gu = listOf("ક્રોપ ટૂલ (Crop Tool)", "કટ ટૂલ", "ડિલીટ", "ઇરેઝર")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q36",
            chapterId = 5,
            question = LocalizedText(
                en = "Which Wrap Text setting flows paragraph sentences neatly along the rectangular contour of an image?",
                hi = "कौन सा Wrap Text विकल्प चित्र के चारों ओर आयताकार रूप में पैराग्राफ को सुंदर ढंग से लपेटता है?",
                gu = "ચિત્રની આસપાસ લખાણને વ્યવસ્થિત ગોઠવવા કયો વિકલ્પ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Square", "In Front of Text", "Behind Text", "Top and Bottom only"),
                hi = listOf("Square (स्क्वायर)", "In Front of Text", "Behind Text", "Top and Bottom"),
                gu = listOf("Square (સ્ક્વેર)", "In Front of Text", "Behind Text", "Top and Bottom")
            ),
            correctOptionIndex = 0
        ),

        // Topic 13: Header, Footer and Page Numbers (c5_q37 to c5_q39)
        Question(
            id = "c5_q37",
            chapterId = 5,
            question = LocalizedText(
                en = "What is a 'Header' in an MS-Word document?",
                hi = "एमएस-वर्ड दस्तावेज में 'हेडर' (Header) क्या होता है?",
                gu = "MS Word માં 'હેડર' (Header) એટલે શું?"
            ),
            options = LocalizedList(
                en = listOf("Text or graphics appearing automatically in the top margin of every page", "The first word of each sentence", "The largest font on screen", "The bottom margin signature block"),
                hi = listOf("प्रत्येक पन्ने के ऊपरी मार्जिन में स्वतः दिखने वाला टेक्स्ट या लोगो", "प्रत्येक वाक्य का पहला शब्द", "स्क्रीन का सबसे बड़ा फॉन्ट", "निचले मार्जिन का हस्ताक्षर ब्लॉक"),
                gu = listOf("દરેક પાનાની ટોચ પર આપમેળે દેખાતું લખાણ કે લોગો", "પ્રથમ શબ્દ", "મોટા ફોન્ટ", "સહીની જગ્યા")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q38",
            chapterId = 5,
            question = LocalizedText(
                en = "Where does the 'Footer' appear in a printed document?",
                hi = "प्रिंट होने वाले दस्तावेज में 'फुटर' (Footer) कहाँ दिखाई देता है?",
                gu = "દસ્તાવેજમાં 'ફૂટર' (Footer) ક્યાં દેખાય છે?"
            ),
            options = LocalizedList(
                en = listOf("In the bottom margin of every page", "In the top right corner", "In the center of page 1 only", "Behind inserted shapes"),
                hi = listOf("प्रत्येक पन्ने के निचले मार्जिन में (Bottom Margin)", "शीर्ष दाएं कोने में", "केवल पहले पेज के बीच में", "आकृतियों के पीछे"),
                gu = listOf("દરેક પાનાના નીચેના માર્જિનમાં", "ઉપરના ખૂણામાં", "માત્ર પહેલા પેજ પર", "આકારોની પાછળ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q39",
            chapterId = 5,
            question = LocalizedText(
                en = "Which option in Header & Footer tools allows keeping the cover page clean without headers or page number 1?",
                hi = "हेडर और फुटर में कौन सा विकल्प पहले कवर पेज को बिना हेडर और बिना पेज नंबर के साफ रखने देता है?",
                gu = "હેડર-ફૂટરમાં પહેલા પેજ પર નંબર ન આવે તે માટે કયો વિકલ્પ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Different First Page", "Different Odd & Even Pages", "Hide Page 1", "Suppress Header"),
                hi = listOf("Different First Page (डिफरेंट फर्स्ट पेज)", "Different Odd & Even Pages", "Hide Page 1", "Suppress Header"),
                gu = listOf("Different First Page (ડિફરન્ટ ફર્સ્ટ પેજ)", "Different Odd & Even", "Hide Page 1", "Suppress")
            ),
            correctOptionIndex = 0
        ),

        // Topic 14: Find and Replace (c5_q40 to c5_q42)
        Question(
            id = "c5_q40",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the keyboard shortcut to open the 'Find' navigation pane in MS-Word?",
                hi = "एमएस-वर्ड में 'Find' (खोजने वाला) पैनल खोलने का कीबोर्ड शॉर्टकट क्या है?",
                gu = "MS Word માં શબ્દ શોધવા માટે 'Find' ખોલવાનો શોર્ટકટ કયો છે?"
            ),
            options = LocalizedList(
                en = listOf("Ctrl + F", "Ctrl + H", "Ctrl + G", "Ctrl + K"),
                hi = listOf("Ctrl + F", "Ctrl + H", "Ctrl + G", "Ctrl + K"),
                gu = listOf("Ctrl + F", "Ctrl + H", "Ctrl + G", "Ctrl + K")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q41",
            chapterId = 5,
            question = LocalizedText(
                en = "Which keyboard shortcut opens the 'Find and Replace' dialog box directly?",
                hi = "सीधे 'Find and Replace' (खोजें और बदलें) डायलॉग बॉक्स खोलने का शॉर्टकट कौन सा है?",
                gu = "'Find and Replace' ડાયલોગ બોક્સ સીધું ખોલવા કયો શોર્ટકટ વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Ctrl + H", "Ctrl + F", "Ctrl + R", "Ctrl + Shift + F"),
                hi = listOf("Ctrl + H", "Ctrl + F", "Ctrl + R", "Ctrl + Shift + F"),
                gu = listOf("Ctrl + H", "Ctrl + F", "Ctrl + R", "Ctrl + Shift + F")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q42",
            chapterId = 5,
            question = LocalizedText(
                en = "Which button in Find and Replace substitutes every occurrence of the search word throughout the document simultaneously?",
                hi = "Find and Replace में कौन सा बटन पूरे दस्तावेज में खोजे गए शब्द की सभी प्रविष्टियों को एक साथ बदल देता है?",
                gu = "સમગ્ર દસ્તાવેજમાં તમામ શબ્દો એક સાથે બદલવા કયું બટન દબાવવું પડે?"
            ),
            options = LocalizedList(
                en = listOf("Replace All", "Replace", "Find Next", "Change Complete"),
                hi = listOf("Replace All (रिप्लेस ऑल)", "Replace", "Find Next", "Change Complete"),
                gu = listOf("Replace All (રિપ્લેસ ઓલ)", "Replace", "Find Next", "Change")
            ),
            correctOptionIndex = 0
        ),

        // Topic 15: Spelling and Grammar Check (c5_q43 to c5_q45)
        Question(
            id = "c5_q43",
            chapterId = 5,
            question = LocalizedText(
                en = "Which function key starts the Spelling and Grammar check tool in MS-Word?",
                hi = "एमएस-वर्ड में स्पेलिंग और ग्रामर चेक टूल शुरू करने वाली फंक्शन की कौन सी है?",
                gu = "MS Word માં સ્પેલિંગ અને ગ્રામર ચેક શરૂ કરવા કઈ ફંક્શન કી વપરાય છે?"
            ),
            options = LocalizedList(
                en = listOf("F7", "F5", "F1", "F12"),
                hi = listOf("F7", "F5", "F1", "F12"),
                gu = listOf("F7", "F5", "F1", "F12")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q44",
            chapterId = 5,
            question = LocalizedText(
                en = "What does a RED wavy underline beneath a word indicate in MS-Word?",
                hi = "एमएस-वर्ड में किसी शब्द के नीचे लाल रंग की लहरदार रेखा (Red Wavy Underline) क्या दर्शाती है?",
                gu = "શબ્દની નીચે લાલ લહેરિયાંવાળી લીટી (Red Wavy Line) શું દર્શાવે છે?"
            ),
            options = LocalizedList(
                en = listOf("Possible spelling error or unrecognized word", "Grammar or punctuation mistake", "Hyperlink to internet website", "Superscript mathematical formula"),
                hi = listOf("संभावित वर्तनी (Spelling) की गलती या शब्दकोश में अनुपस्थित शब्द", "व्याकरण (Grammar) की गलती", "इंटरनेट हाइपरलिंक", "गणितीय फॉर्मूला"),
                gu = listOf("સ્પેલિંગની ભૂલ (Spelling Mistake)", "ગ્રામરની ભૂલ", "વેબસાઇટ લિંક", "ગણિતનું સૂત્ર")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q45",
            chapterId = 5,
            question = LocalizedText(
                en = "What does a BLUE wavy underline beneath a sentence or phrase indicate in modern MS-Word?",
                hi = "आधुनिक एमएस-वर्ड में वाक्य के नीचे नीली लहरदार रेखा (Blue Wavy Underline) क्या दर्शाती है?",
                gu = "આધુનિક MS Word માં વાક્ય નીચે વાદળી લીટી (Blue Wavy Line) શું દર્શાવે છે?"
            ),
            options = LocalizedList(
                en = listOf("Potential grammatical or contextual usage error", "Spelling mistake", "Deleted paragraph", "Secured locked word"),
                hi = listOf("व्याकरण संबंधी गलती या संदर्भ की त्रुटि (Grammar error)", "वर्तनी (Spelling) की त्रुटि", "हटाया गया पैराग्राफ", "सुरक्षित लॉक शब्द"),
                gu = listOf("ગ્રામર અથવા વાક્યરચનાની ભૂલ", "સ્પેલિંગની ભૂલ", "ડિલીટ કરેલો ફકરો", "લોક કરેલો શબ્દ")
            ),
            correctOptionIndex = 0
        ),

        // Topic 16: Mail Merge (c5_q46 to c5_q48)
        Question(
            id = "c5_q46",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the primary purpose of the 'Mail Merge' feature in Microsoft Word?",
                hi = "माइक्रोसॉफ्ट वर्ड में 'मेल मर्ज' (Mail Merge) सुविधा का मुख्य उद्देश्य क्या है?",
                gu = "Microsoft Word માં 'મેઇલ મર્જ' (Mail Merge) સુવિધાનો મુખ્ય ઉદ્દેશ્ય શું છે?"
            ),
            options = LocalizedList(
                en = listOf("To create personalized mass letters, envelopes, or certificates by merging a main document with a recipient data source", "To compress email attachments", "To format tables automatically", "To encrypt word files with password"),
                hi = listOf("एक मुख्य पत्र को प्राप्तकर्ताओं की सूची से जोड़कर सैकड़ों लोगों के लिए व्यक्तिगत पत्र या प्रमाण पत्र तैयार करना", "ईमेल अटैचमेंट को कंप्रेस करना", "टेबल को स्वतः सजाना", "पासवर्ड से फाइल लॉक करना"),
                gu = listOf("એક જ પત્રને સેંકડો લોકો માટે વ્યક્તિગત નામો સાથે આપમેળે તૈયાર કરવો", "ઇમેઇલ કમ્પ્રેસ કરવું", "ટેબલ સજાવવું", "પાસવર્ડ આપવો")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q47",
            chapterId = 5,
            question = LocalizedText(
                en = "Which two primary files are required to complete a Mail Merge operation?",
                hi = "मेल मर्ज प्रक्रिया को पूरा करने के लिए किन दो मुख्य फाइलों की आवश्यकता होती है?",
                gu = "મેઇલ મર્જ પ્રક્રિયા માટે કઈ બે મુખ્ય ફાઇલો જરૂરી છે?"
            ),
            options = LocalizedList(
                en = listOf("Main Document and Data Source (e.g., Excel recipient list)", "Header file and Footer file", "Source code and Compiler", "Word file and PowerPoint slides"),
                hi = listOf("मुख्य दस्तावेज (Main Document) और डेटा स्रोत (Data Source जैसे एक्सेल सूची)", "हेडर फाइल और फुटर फाइल", "सोर्स कोड और कंपाइलर", "वर्ड फाइल और पावरपॉइंट स्लाइड"),
                gu = listOf("Main Document (મુખ્ય પત્ર) અને Data Source (નામોની યાદી)", "હેડર અને ફૂટર", "સોર્સ કોડ અને કમ્પાઇલર", "વર્ડ અને પાવરપોઇન્ટ")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q48",
            chapterId = 5,
            question = LocalizedText(
                en = "What is a placeholder like «First_Name» inserted into a Mail Merge letter called?",
                hi = "मेल मर्ज पत्र में डाला गया «First_Name» जैसा प्लेसहोल्डर क्या कहलाता है?",
                gu = "મેઇલ મર્જ પત્રમાં ઉમેરેલું «First_Name» જેવું પ્લેસહોલ્ડર શું કહેવાય છે?"
            ),
            options = LocalizedList(
                en = listOf("Merge Field", "Macro Code", "Formula Marker", "Script Tag"),
                hi = listOf("मर्ज फील्ड (Merge Field)", "मैक्रो कोड", "फॉर्मूला मार्कर", "स्क्रिप्ट टैग"),
                gu = listOf("મર્જ ફીલ્ડ (Merge Field)", "મેક્રો", "ફોર્મ્યુલા માર્કર", "સ્ક્રિપ્ટ ટેગ")
            ),
            correctOptionIndex = 0
        ),

        // Topic 17: Printing and Print Preview (c5_q49 to c5_q51)
        Question(
            id = "c5_q49",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the standard keyboard shortcut to open the Print screen in MS-Word?",
                hi = "एमएस-वर्ड में प्रिंट स्क्रीन खोलने का मानक कीबोर्ड शॉर्टकट क्या है?",
                gu = "MS Word માં પ્રિન્ટ કરવા માટેનો માનક શોર્ટકટ કયો છે?"
            ),
            options = LocalizedList(
                en = listOf("Ctrl + P (or Ctrl + F2)", "Ctrl + S", "Ctrl + B", "Ctrl + J"),
                hi = listOf("Ctrl + P (या Ctrl + F2)", "Ctrl + S", "Ctrl + B", "Ctrl + J"),
                gu = listOf("Ctrl + P (અથવા Ctrl + F2)", "Ctrl + S", "Ctrl + B", "Ctrl + J")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q50",
            chapterId = 5,
            question = LocalizedText(
                en = "Why is checking 'Print Preview' critical before sending a job to the physical printer?",
                hi = "कागज पर प्रिंट निकालने से पहले 'Print Preview' देखना क्यों अत्यंत महत्वपूर्ण है?",
                gu = "પ્રિન્ટ કાઢતાં પહેલાં 'Print Preview' જોવું શા માટે અત્યંત જરૂરી છે?"
            ),
            options = LocalizedList(
                en = listOf("To verify margins, page breaks, and layout alignment to prevent paper wastage", "To increase printer ink quality", "To translate document into another language", "To save the file to cloud"),
                hi = listOf("मार्जिन, पेज ब्रेक और लेआउट की जांच करने के लिए ताकि गलत छपाई और कागज की बर्बादी न हो", "इंक की गुणवत्ता बढ़ाने के लिए", "भाषा बदलने के लिए", "क्लाउड पर सेव करने के लिए"),
                gu = listOf("માર્જિન, પેજ બ્રેક અને લેઆઉટ ચકાસીને કાગળનો બગાડ અટકાવવા", "શાહી વધારવા", "ભાષાંતર કરવા", "સેવ કરવા")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q51",
            chapterId = 5,
            question = LocalizedText(
                en = "How do you specify printing only pages 3, 5, and 8 through 12 in the Pages box?",
                hi = "प्रिंट डायलॉग में केवल पेज 3, 5 और 8 से 12 तक प्रिंट करने के लिए कैसे लिखा जाता है?",
                gu = "પ્રિન્ટ ડાયલોગમાં માત્ર પાના નંબર 3, 5 અને 8 થી 12 પ્રિન્ટ કરવા કેવી રીતે લખાશે?"
            ),
            options = LocalizedList(
                en = listOf("3, 5, 8-12", "3 and 5 to 12", "3+5+8:12", "3/5/8..12"),
                hi = listOf("3, 5, 8-12", "3 and 5 to 12", "3+5+8:12", "3/5/8..12"),
                gu = listOf("3, 5, 8-12", "3 and 5 to 12", "3+5+8:12", "3/5/8..12")
            ),
            correctOptionIndex = 0
        ),

        // Topic 18: Creating a Professional Document (c5_q52 to c5_q54)
        Question(
            id = "c5_q52",
            chapterId = 5,
            question = LocalizedText(
                en = "What is the recommended design practice regarding font families in a formal professional report?",
                hi = "एक औपचारिक पेशेवर रिपोर्ट में फॉन्ट परिवारों के संबंध में अनुशंसित डिजाइन नियम क्या है?",
                gu = "વ્યાવસાયિક રિપોર્ટમાં ફોન્ટ્સ અંગેની ઉત્તમ પદ્ધતિ કઈ છે?"
            ),
            options = LocalizedList(
                en = listOf("Limit to maximum 2 complementary professional fonts (e.g., Calibri/Arial for headings, Times/Calibri for body)", "Use at least 10 different decorative fancy fonts", "Change font color in every single line", "Make all paragraphs bold and underlined"),
                hi = listOf("अधिकतम 2 पूरक पेशेवर फॉन्ट तक सीमित रखें (जैसे हेडिंग के लिए Arial/Calibri और टेक्स्ट के लिए Times/Calibri)", "कम से कम 10 अलग-अलग सजावटी फॉन्ट का उपयोग करें", "हर लाइन में अलग रंग का उपयोग करें", "सभी पैराग्राफ को बोल्ड और अंडरलाइन करें"),
                gu = listOf("વધુમાં વધુ ૨ યોગ્ય ફોન્ટ્સ વાપરવા (જેમ કે Arial અને Calibri)", "૧૦ અલગ અલગ ફેન્સી ફોન્ટ્સ વાપરવા", "દરેક લીટીમાં અલગ કલર કરવો", "બધું બોલ્ડ રાખવું")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q53",
            chapterId = 5,
            question = LocalizedText(
                en = "Which feature automatically generates a page-numbered Table of Contents based on applied Heading styles?",
                hi = "लागू की गई हेडिंग स्टाइल (Heading 1, 2) के आधार पर पेज नंबर सहित विषय-सूची (Table of Contents) अपने आप बनाने वाली सुविधा कौन सी है?",
                gu = "Heading styles ના આધારે આપમેળે અનુક્રમણિકા (Table of Contents) બનાવતી સુવિધા કઈ છે?"
            ),
            options = LocalizedList(
                en = listOf("Table of Contents (References Tab)", "Index Generator (Home Tab)", "Bookmark List (Insert Tab)", "Outline View (View Tab)"),
                hi = listOf("Table of Contents (References टैब)", "Index Generator", "Bookmark List", "Outline View"),
                gu = listOf("Table of Contents (References ટેબ)", "Index Generator", "Bookmark", "Outline View")
            ),
            correctOptionIndex = 0
        ),
        Question(
            id = "c5_q54",
            chapterId = 5,
            question = LocalizedText(
                en = "Which universally accepted document format should a finalized MS-Word file be exported to before sending to clients or printing outside?",
                hi = "क्लाइंट को भेजने या बाहर प्रिंट कराने से पहले अंतिम वर्ड फाइल को किस सार्वभौमिक प्रारूप में एक्सपोर्ट (Export) करना सबसे सुरक्षित होता है?",
                gu = "અંતિમ ફાઇલ મોકલવા કે બહાર પ્રિન્ટ કરાવવા માટે કયા ફોર્મેટમાં એક્સપોર્ટ કરવી સૌથી યોગ્ય છે?"
            ),
            options = LocalizedList(
                en = listOf("PDF (Portable Document Format)", ".TXT (Plain text)", ".BMP (Bitmap image)", ".BAT (Batch file)"),
                hi = listOf("PDF (Portable Document Format)", ".TXT", ".BMP", ".BAT"),
                gu = listOf("PDF (Portable Document Format)", ".TXT", ".BMP", ".BAT")
            ),
            correctOptionIndex = 0
        )
    )
}
