package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter11Data {

    fun getTopics(): List<PracticalTopic> = listOf(
        topic1,
        topic2,
        topic3,
        topic4
    )

    // =========================================================================
    // TOPIC 1: Insert Illustrations and Text Boxes
    // =========================================================================
    private val topic1 = PracticalTopic(
        id = 1,
        topicNumber = "11.1",
        title = LocalizedText(
            "Insert Illustrations and Text Boxes",
            "चित्र और टेक्स्ट बॉक्स सम्मिलित करना (Insert Illustrations and Text Boxes)",
            "ચિત્રો અને ટેક્સ્ટ બોક્સ ઉમેરવા (Insert Illustrations and Text Boxes)"
        ),
        shortDescription = LocalizedText(
            "Insert shapes, pictures, 3D models, SmartArt graphics, screenshots and screen clippings, and pre-formatted text boxes.",
            "आकृतियाँ, चित्र, 3D मॉडल, स्मार्टआर्ट ग्राफिक्स, स्क्रीनशॉट और स्क्रीन क्लिपिंग, और टेक्स्ट बॉक्स सम्मिलित करें।",
            "આકારો, ચિત્રો, 3D મોડલ્સ, સ્માર્ટઆર્ટ ગ્રાફિક્સ, સ્ક્રીનશોટ અને સ્ક્રીન ક્લિપિંગ, તથા ટેક્સ્ટ બોક્સ ઉમેરો."
        ),
        aim = LocalizedText(
            "To learn inserting diverse visual elements into Microsoft Word documents including geometric shapes, photos, 3D models, SmartArt diagrams, desktop screen clippings, and floating text boxes.",
            "वर्ड दस्तावेज़ों में ज्यामितीय आकृतियाँ, फ़ोटो, 3D मॉडल, स्मार्टआर्ट आरेख, डेस्कटॉप स्क्रीन क्लिपिंग और टेक्स्ट बॉक्स सम्मिलित करने की तकनीक सीखना।",
            "વર્ડ ડોક્યુમેન્ટમાં વિવિધ આકારો, ફોટો, 3D મોડલ્સ, સ્માર્ટઆર્ટ, સ્ક્રીનશોટ અને ટેક્સ્ટ બોક્સ ઉમેરવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Insert geometric shapes (lines, flowchart, callouts) and adjust yellow handles.", "ज्यामितीय आकृतियाँ डालना और पीले हैंडल से समायोजन करना।", "વિવિધ આકારો ઉમેરવા અને પીળા હેન્ડલથી ખૂણા બદલવા."),
            LocalizedText("Insert pictures from local drive (This Device), Stock Images, and Online Bing search.", "लोकल ड्राइव, स्टॉक इमेज और ऑनलाइन सर्च से चित्र सम्मिलित करना।", "કમ્પ્યુટર, સ્ટોક ઇમેજ અને ઓનલાઇન સર્ચમાંથી ચિત્રો ઉમેરવા."),
            LocalizedText("Insert interactive 3D models with 360-degree rotation widget.", "360-डिग्री रोटेशन विजेट के साथ 3D मॉडल डालना।", "૩૬૦ ડિગ્રી ફેરવી શકાય તેવા 3D મોડલ્સ ઉમેરવા."),
            LocalizedText("Insert SmartArt diagrams (List, Process, Cycle, Hierarchy).", "स्मार्टआर्ट आरेख (सूची, प्रक्रिया, चक्र, पदानुक्रम) सम्मिलित करना।", "સ્માર્ટઆર્ટ આકૃતિઓ (લિસ્ટ, પ્રોસેસ, સાયકલ) ઉમેરવી."),
            LocalizedText("Capture desktop windows and customized screen clippings directly into Word.", "डेस्कटॉप विंडो और स्क्रीन क्लिपिंग सीधे वर्ड में कैप्चर करना।", "કમ્પ્યુટર સ્ક્રીનશોટ અને સ્નિપિંગ સીધા વર્ડમાં કેપ્ચર કરવા."),
            LocalizedText("Insert pre-formatted gallery text boxes and precision Draw Text Box.", "गैलरी टेक्स्ट बॉक्स और ड्रॉ टेक्स्ट बॉक्स टूल से टेक्स्ट बॉक्स सम्मिलित करना।", "ટેક્સ્ટ બોક્સ ગેલેરી અને ડ્રો ટેક્સ્ટ બોક્સ વાપરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word 2021 or 365 installed", "वर्ड 2021 या 365 युक्त कंप्यूटर", "Word 2021 અથવા 365 સાથેનો કમ્પ્યુટર"),
            LocalizedText("Practice document requiring diagrams, screenshots, and graphic callouts", "आरेख और स्क्रीनशॉट वाला अभ्यास दस्तावेज़", "ગ્રાફિક્સ ઉમેરવા માટેનું પ્રેક્ટિસ ડોક્યુમેન્ટ")
        ),
        introduction = LocalizedText(
            "Visual illustrations significantly improve document readability, comprehension, and professional impact. Word provides an extensive suite of illustration tools on the Insert tab: Shapes for diagrams and flowcharts, Pictures for photographic evidence, 3D Models for interactive technical concepts, SmartArt for structured processes, Screenshots for software tutorials, and Text Boxes for floating pull-quotes and sidebars.",
            "दृश्य चित्र दस्तावेज़ की पठनीयता और प्रभाव को काफी बढ़ाते हैं। वर्ड आकृतियों, चित्रों, 3D मॉडल, स्मार्टआर्ट, स्क्रीनशॉट और टेक्स्ट बॉक्स के माध्यम से समृद्ध दृश्य दस्तावेज़ीकरण प्रदान करता है।",
            "ગ્રાફિક્સ અને ચિત્રો ડોક્યુમેન્ટને વાંચવામાં ખૂબ આકર્ષક અને સ્પષ્ટ બનાવે છે. વર્ડમાં શેપ્સ, ચિત્રો, 3D મોડલ્સ, સ્માર્ટઆર્ટ, સ્ક્રીનશોટ અને ટેક્સ્ટ બોક્સ ઉમેરવાની ઉત્તમ સુવિધાઓ છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Insert Shapes", "1. आकृतियाँ (Shapes) सम्मिलित करना", "1. આકારો (Shapes) ઉમેરવા"),
                content = LocalizedText(
                    "Navigate to Insert tab > Illustrations group > Shapes. The gallery categorizes shapes into Lines, Rectangles, Basic Shapes, Block Arrows, Equation Shapes, Flowcharts, Stars and Banners, and Callouts. Click a shape and drag on the page to draw. Holding SHIFT while dragging constrains proportions, drawing a perfect Circle or Square. Yellow adjustment handles modify specific curvature, point depth, or arrowheads.",
                    "Insert > Shapes पर जाएं। श्रेणियां: Lines, Rectangles, Basic Shapes, Block Arrows, Flowcharts, Stars और Callouts। आकृति चुनें और पेज पर खींचें। SHIFT दबाकर खींचने से पूर्ण वृत्त या वर्ग बनता है। पीले हैंडल कोने या तीर का आकार बदलते हैं।",
                    "Insert > Shapes માં જાઓ. તેમાં Lines, Rectangles, Flowcharts, Arrows અને Callouts જેવી શ્રેણીઓ છે. આકાર પસંદ કરી પેજ પર ડ્રેગ કરો. SHIFT દબાવી રાખીને ડ્રેગ કરવાથી ચોરસ કે ગોળ એકદમ પરફેક્ટ બનશે. પીળા હેન્ડલથી ખૂણા વાળી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("White circular handles scale width/height; top circular arrow rotates 360 degrees.", "सफेद हैंडल आकार बदलते हैं; शीर्ष हैंडल 360 डिग्री घुमाता है।", "સફેદ હેન્ડલ સાઇઝ બદલે છે; ઉપરનું ગોળ હેન્ડલ ૩૬૦ ડિગ્રી ફેરવે છે."),
                    LocalizedText("Yellow diamond handles fine-tune corner radius, point thickness, and callout tails.", "पीले हैंडल कोने की गोलाई और तीर की मोटाई को समायोजित करते हैं।", "પીળા હેન્ડલ ખૂણાની ગોળાઈ અને એરોની જાડાઈ એડજસ્ટ કરે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t1_insert_shapes.jpg",
                imageCaption = LocalizedText(
                    "Insert Shapes gallery categorized into flowcharts, banners, callouts, and yellow adjustment handles",
                    "इन्सर्ट शेप्स गैलरी: फ्लोचार्ट, बैनर, कॉलआउट और पीले समायोजन हैंडल",
                    "ઇન્સર્ટ શેપ્સ ગેલેરી: ફ્લોચાર્ટ, બેનર્સ, કોલઆઉટ અને પીળા એડજસ્ટમેન્ટ હેન્ડલ્સ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Insert Pictures", "2. चित्र (Pictures) सम्मिलित करना", "2. ચિત્રો (Pictures) ઉમેરવા"),
                content = LocalizedText(
                    "Go to Insert tab > Illustrations > Pictures. Word offers three options: 1. This Device...: Select JPG, PNG, or SVG images from local hard drives or USB media; 2. Stock Images...: Access Microsoft's searchable library of high-resolution royalty-free photos and stickers; 3. Online Pictures...: Search Bing directly within Word with Creative Commons licensing filters.",
                    "Insert > Pictures पर जाएं। तीन विकल्प: 1. This Device: कंप्यूटर हार्ड ड्राइव से JPG, PNG, SVG चित्र चुनें; 2. Stock Images: रॉयल्टी-मुक्त स्टॉक फ़ोटो की लाइब्रेरी; 3. Online Pictures: बिंग सर्च से सीधे वेब चित्र सम्मिलित करें।",
                    "Insert > Pictures માં ૩ વિકલ્પો છે: ૧. This Device: કમ્પ્યુટર હાર્ડ ડ્રાઇવમાંથી JPG, PNG કે SVG ફોટા ઉમેરવા; ૨. Stock Images: રોયલ્ટી ફ્રી સ્ટોક ફોટો લાઈબ્રેરી; ૩. Online Pictures: બિંગ સર્ચમાંથી ઓનલાઇન ફોટા શોધવા."
                ),
                bulletPoints = listOf(
                    LocalizedText("SVG vector format provides infinite crispness without pixelation on high-res prints.", "SVG प्रारूप बिना फटे उच्च रिज़ॉल्यूशन प्रिंटिंग प्रदान करता है।", "SVG વેક્ટર ફોર્મેટ ગમે તેટલું મોટું કરો તો પણ ફોટો ફાટતો નથી."),
                    LocalizedText("PNG files support transparent backgrounds, ideal for institutional logos.", "PNG फाइलें पारदर्शी पृष्ठभूमि का समर्थन करती हैं।", "PNG ફાઇલો પારદર્શક બેકગ્રાઉન્ડ ધરાવે છે જે લોગો માટે શ્રેષ્ઠ છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t1_insert_pictures.jpg",
                imageCaption = LocalizedText(
                    "Inserting images from This Device, Stock Images, or Online Bing Search with format guide",
                    "लोकल डिवाइस, स्टॉक इमेज या ऑनलाइन सर्च से चित्र सम्मिलित करने के विकल्प",
                    "કમ્પ્યુટર, સ્ટોક ઇમેજ કે ઓનલાઇન સર્ચમાંથી ચિત્રો ઉમેરવાની પદ્ધતિઓ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Insert 3D Models", "3. 3D मॉडल सम्मिलित करना", "3. 3D મોડલ્સ ઉમેરવા"),
                content = LocalizedText(
                    "Go to Insert > Illustrations > 3D Models. Users can insert 3D objects (.GLB, .OBJ, .FBX) from local storage or browse the curated Stock 3D Models gallery (Electronics, Biology, Industrial Equipment, Animated models). Once inserted, click and drag the central 3D Control Widget to rotate the object 360 degrees in any direction, providing perspective angles impossible with flat 2D images.",
                    "Insert > 3D Models पर जाएं। लोकल फ़ाइलों (.GLB, .OBJ) से या स्टॉक 3D मॉडल्स (इलेक्ट्रॉनिक्स, उपकरण) से चुनें। सम्मिलित करने के बाद, वस्तु को 360 डिग्री घुमाने के लिए केंद्र में 3D विजेट को खींचें।",
                    "Insert > 3D Models માં જાઓ. હાર્ડ ડ્રાઇવમાંથી અથવા સ્ટોક મોડલ્સમાંથી 3D ઓબ્જેક્ટ ઉમેરો. વચ્ચે આવેલા 3D કંટ્રોલ વિજેટને માઉસથી ફેરવીને મોડલને ૩૬૦ ડિગ્રી ગમે તે ખૂણેથી જોઈ શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("The 3D Model Views ribbon gallery provides 12 preset camera perspective angles.", "3D Model Views रिबन 12 पूर्व-निर्धारित कैमरा कोण प्रदान करता है।", "3D Model Views માં ૧૨ અલગ અલગ કેમેરા એંગલ્સ આપેલા છે."),
                    LocalizedText("Pan & Zoom tool allows zooming into specific micro-components within the 3D frame.", "Pan & Zoom टूल 3D फ्रेम के भीतर सूक्ष्म घटकों पर ज़ूम करने देता है।", "Pan & Zoom ટૂલથી 3D મોડલના ચોક્કસ ભાગ પર ઝૂમ કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t1_insert_3d_models.jpg",
                imageCaption = LocalizedText(
                    "Inserting interactive 3D models with 360-degree rotation widget and camera presets",
                    "360-डिग्री रोटेशन विजेट और कैमरा प्रीसेट के साथ इंटरएक्टिव 3D मॉडल डालना",
                    "૩૬૦ ડિગ્રી રોટેશન વિજેટ અને કેમેરા પ્રીસેટ્સ સાથે 3D મોડલ ઉમેરવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Insert SmartArt Graphics", "4. स्मार्टआर्ट ग्राफिक्स सम्मिलित करना", "4. સ્માર્ટઆર્ટ ગ્રાફિક્સ ઉમેરવા"),
                content = LocalizedText(
                    "Navigate to Insert tab > Illustrations > SmartArt. The gallery categorizes diagrams into: List (non-sequential data), Process (linear workflow e.g. computer boot sequence), Cycle (recurring lifecycle), Hierarchy (organizational chart), Relationship (Venn diagram), Matrix, Pyramid, and Picture. Click OK to insert. Type directly into the linked Text Pane (fly-out outline drawer); Word auto-sizes fonts and graphic nodes dynamically.",
                    "Insert > SmartArt पर जाएं। श्रेणियां: List, Process, Cycle, Hierarchy, Relationship, Matrix, Pyramid और Picture। टेक्स्ट पेन (आउटलाइन ड्रॉअर) में टाइप करें; वर्ड फ़ॉन्ट और बॉक्स का आकार स्वतः संतुलित करता है।",
                    "Insert > SmartArt માં જાઓ. તેમાં List, Process, Cycle, Hierarchy અને Pyramid જેવા પ્રકારો છે. Text Pane માં લખાણ ટાઈપ કરતાં જ વર્ડ આપોઆપ ફોન્ટ અને બોક્સનું કદ સેટ કરી દે છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Pressing Enter in the Text Pane adds a new node box; pressing Tab demotes node to sub-level.", "टेक्स्ट पेन में Enter दबाने से नया बॉक्स जुड़ता है; Tab दबाने से उप-स्तर बनता है।", "Text Pane માં Enter દબાવવાથી નવું બોક્સ ઉમેરાય છે; Tab થી પેટા-બોક્સ બને છે."),
                    LocalizedText("Switch SmartArt categories anytime (e.g. List to Process) without re-typing textual content.", "टेक्स्ट दोबारा टाइप किए बिना कभी भी स्मार्टआर्ट लेआउट बदलें।", "લખાણ ફરી ટાઈપ કર્યા વગર સ્માર્ટઆર્ટનો લેઆઉટ ગમે ત્યારે બદલી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t1_insert_smartart.jpg",
                imageCaption = LocalizedText(
                    "Choose a SmartArt Graphic dialog featuring List, Process, Cycle, Hierarchy, and Pyramid categories",
                    "स्मार्टआर्ट ग्राफिक संवाद: सूची, प्रक्रिया, चक्र, पदानुक्रम और पिरामिड श्रेणियां",
                    "SmartArt ડાયલોગ બોક્સ જેમાં List, Process, Cycle અને Hierarchy શ્રેણીઓ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("5. Insert Screenshots and Screen Clippings", "5. स्क्रीनशॉट और स्क्रीन क्लिपिंग सम्मिलित करना", "5. સ્ક્રીનશોટ અને સ્ક્રીન ક્લિપિંગ ઉમેરવા"),
                content = LocalizedText(
                    "Click Insert tab > Illustrations > Screenshot. The menu displays live thumbnails of all active unminimized desktop applications under 'Available Windows'—clicking any thumbnail snaps that full window into Word instantly. For custom partial regions, click 'Screen Clipping': Word minimizes temporarily, the screen turns frosted white with crosshairs (+), and dragging a box captures that exact region directly into the document.",
                    "Insert > Screenshot पर जाएं। 'Available Windows' सभी खुली विंडोज़ के थंबनेल दिखाता है; किसी पर क्लिक करते ही पूरी विंडो आ जाती है। विशिष्ट क्षेत्र के लिए 'Screen Clipping' चुनें: स्क्रीन सफेद हो जाती है, बॉक्स खींचकर मनचाहा भाग सीधे वर्ड में कैप्चर करें।",
                    "Insert > Screenshot માં જાઓ. Available Windows માં ખુલ્લી વિન્ડોઝના થંબનેલ દેખાય છે જેના પર ક્લિક કરતાં જ આખો સ્ક્રીનશોટ આવી જાય છે. ચોક્કસ ભાગ માટે Screen Clipping પસંદ કરો અને માઉસથી બોક્સ દોરીને સ્ક્રીનશોટ લો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Eliminates external snipping utilities or saving intermediate screenshot files.", "बाहरी स्निपिंग टूल या फ़ाइल सेव करने की आवश्यकता समाप्त करता है।", "બહારના સ્નિપિંગ ટૂલ કે ફોટો સેવ કરવાની માથાકૂટ વગર સીધો સ્ક્રીનશોટ આવે છે."),
                    LocalizedText("Ensure the target application is NOT minimized to the taskbar, or it won't appear in gallery.", "सुनिश्चित करें कि लक्षित ऐप टास्कबार में मिनिमाइज़ नहीं है।", "જે વિન્ડોનો સ્ક્રીનશોટ લેવો હોય તે ટાસ્કબારમાં મિનિમાઇઝ હોવી જોઈએ નહીં.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t1_insert_screenshots.jpg",
                imageCaption = LocalizedText(
                    "Screenshot menu showing Available Windows thumbnails and the interactive Screen Clipping crosshair tool",
                    "स्क्रीनशॉट मेनू: उपलब्ध विंडो थंबनेल और इंटरएक्टिव स्क्रीन क्लिपिंग टूल",
                    "Screenshot મેનૂ જેમાં Available Windows અને Screen Clipping ટૂલ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("6. Insert Text Boxes", "6. टेक्स्ट बॉक्स सम्मिलित करना", "6. ટેક્સ્ટ બોક્સ ઉમેરવા"),
                content = LocalizedText(
                    "Go to Insert tab > Text group > Text Box. Choose from pre-formatted designer styles (Simple Text Box, Austin Quote, Annual Sidebar) or click 'Draw Text Box'. With Draw Text Box, cursor turns into crosshairs (+)—drag anywhere on the page to create an independent floating text container that can be layered over pictures, rotated vertically, or placed in document margins.",
                    "Insert > Text Box पर जाएं। डिज़ाइनर शैलियों (Simple Text Box, Sidebar) में से चुनें या 'Draw Text Box' पर क्लिक करें। कर्सर (+) बन जाता है; पेज पर कहीं भी खींचकर स्वतंत्र टेक्स्ट कंटेनर बनाएं जिसे चित्रों के ऊपर रखा जा सकता है।",
                    "Insert > Text Box માં જાઓ. પૂર્વ-ડિઝાઇન કરેલા બોક્સ પસંદ કરો અથવા Draw Text Box પર ક્લિક કરો. માઉસ ફેરવીને પેજ પર ગમે ત્યાં ટેક્સ્ટ બોક્સ દોરી શકાય છે જેને ફોટા ઉપર કે માર્જિનમાં મૂકી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Text boxes float independently of body text paragraphs.", "टेक्स्ट बॉक्स सामान्य पैराग्राफ से स्वतंत्र रूप से तैरते हैं।", "ટેક્સ્ટ બોક્સ સામાન્ય લખાણથી સ્વતંત્ર રીતે ગમે ત્યાં ફરી શકે છે."),
                    LocalizedText("Set Shape Outline to 'No Outline' and Shape Fill to 'No Fill' for borderless transparent text.", "पारदर्शी टेक्स्ट के लिए No Outline और No Fill सेट करें।", "બોર્ડર વગરના લખાણ માટે No Outline અને No Fill પસંદ કરવું.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t1_insert_text_boxes.jpg",
                imageCaption = LocalizedText(
                    "Insert Text Box gallery and the precision Draw Text Box cursor tool",
                    "इन्सर्ट टेक्स्ट बॉक्स गैलरी और सटीक ड्रॉ टेक्स्ट बॉक्स कर्सर टूल",
                    "Text Box ગેલેરી અને પેજ પર ગમે ત્યાં ટેક્સ્ટ બોક્સ દોરવાનું Draw Text Box ટૂલ"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Insert Flowchart Shape", "फ्लोचार्ट आकृति डालें", "ફ્લોચાર્ટ શેપ ઉમેરો"), LocalizedText("Go to Insert > Shapes > Flowchart: Process (Rectangle). Drag on page. Hold Shift to verify square constraint.", "Insert > Shapes > Flowchart से प्रोसेस रेक्टेंगल चुनें और पेज पर खींचें।", "Insert > Shapes > Flowchart માંથી લંબચોરસ શેપ ઉમેરી પેજ પર દોરો.")),
            PracticalProcedureStep(2, LocalizedText("Insert Stock Photo", "स्टॉक फ़ोटो डालें", "સ્ટોક ફોટો ઉમેરો"), LocalizedText("Click Insert > Pictures > Stock Images. Search 'Computer' and insert high-res laptop photo.", "Insert > Pictures > Stock Images चुनें, 'Computer' खोजें और फ़ोटो डालें।", "Insert > Pictures > Stock Images માંથી કમ્પ્યુટરનો ફોટો શોધી ઉમેરો.")),
            PracticalProcedureStep(3, LocalizedText("Insert SmartArt Process", "स्मार्टआर्ट प्रोसेस डालें", "સ્માર્ટઆર્ટ પ્રોસેસ ઉમેરો"), LocalizedText("Click Insert > SmartArt > Process > Basic Chevron Process. In Text Pane, type 'Input', 'Process', and 'Output'.", "Insert > SmartArt > Process > Basic Chevron चुनें और टेक्स्ट पेन में चरण टाइप करें।", "Insert > SmartArt > Process માં Chevron પ્રોસેસ લઈ Input, Process, Output લખો.")),
            PracticalProcedureStep(4, LocalizedText("Capture Screen Clipping", "स्क्रीन क्लिपिंग लें", "સ્ક્રીન ક્લિપિંગ લો"), LocalizedText("Click Insert > Screenshot > Screen Clipping. Drag crosshair over desktop taskbar and confirm captured image snaps into Word.", "Insert > Screenshot > Screen Clipping चुनें और डेस्कटॉप का भाग कैप्चर करें।", "Insert > Screenshot > Screen Clipping લઈ સ્ક્રીન પર બોક્સ દોરી ફોટો લો.")),
            PracticalProcedureStep(5, LocalizedText("Draw Floating Text Box", "टेक्स्ट बॉक्स बनाएं", "ટેક્સ્ટ બોક્સ બનાવો"), LocalizedText("Click Insert > Text Box > Draw Text Box. Drag in right margin and type 'NOTE: COPA Practical'. Remove outline.", "Insert > Text Box > Draw Text Box चुनें, मार्जिन में बॉक्स बनाएं और नोट लिखें।", "Draw Text Box થી માર્જિનમાં બોક્સ બનાવી અંદર નોંધ લખો અને બોર્ડર હટાવો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch11/ch11_t1_insert_illustrations_summary.jpg",
        imageCaption = LocalizedText(
            "Insert Illustrations Summary: Shapes, Pictures, 3D Models, SmartArt, Screen Clippings, and Text Boxes",
            "चित्रण सम्मिलन सारांश: आकृतियाँ, चित्र, 3D मॉडल, स्मार्टआर्ट, स्क्रीन क्लिपिंग और टेक्स्ट बॉक्स",
            "ઇલસ્ટ્રેશન સારાંશ: શેપ્સ, પિક્ચર્સ, 3D મોડલ્સ, સ્માર્ટઆર્ટ, સ્ક્રીન ક્લિપિંગ અને ટેક્સ્ટ બોક્સ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Illustration Elements Verification Matrix", "चित्रण तत्व सत्यापन मैट्रिक्स", "ગ્રાફિક તત્વો વેરિફિકેશન મેટ્રિક્સ"),
            headers = listOf(
                LocalizedText("Illustration Tool", "टूल", "ટૂલ"),
                LocalizedText("Ribbon Group", "रिबन समूह", "રીબન ગ્રૂપ"),
                LocalizedText("Primary Use Case", "उपयोग", "ઉપયોગ"),
                LocalizedText("Key Formatting Handle", "नियंत्रण हैंडल", "કંટ્રોલ હેન્ડલ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Shapes", "Shapes", "Shapes"),
                    LocalizedText("Insert > Illustrations", "इन्सर्ट > इलस्ट्रेशन", "Insert > Illustrations"),
                    LocalizedText("Diagrams, flowcharts, callout speech", "फ्लोचार्ट, आरेख", "ફ્લોચાર્ટ, ડાયાગ્રામ"),
                    LocalizedText("Yellow diamond curvature handle", "पीला एडजस्टमेंट हैंडल", "પીળું એડજસ્ટમેન્ટ હેન્ડલ")
                ),
                listOf(
                    LocalizedText("SmartArt", "SmartArt", "SmartArt"),
                    LocalizedText("Insert > Illustrations", "इन्सर्ट > इलस्ट्रेशन", "Insert > Illustrations"),
                    LocalizedText("Organizational trees, timelines, lifecycles", "पदानुक्रम, टाइमलाइन", "ઓર્ગેનાઇઝેશન ચાર્ટ, પ્રોસેસ"),
                    LocalizedText("Text Pane outline drawer", "टेक्स्ट पेन आउटलाइन", "Text Pane આઉટલાઇન")
                ),
                listOf(
                    LocalizedText("Screen Clipping", "Screen Clipping", "Screen Clipping"),
                    LocalizedText("Insert > Screenshot", "स्क्रीनशॉट", "Insert > Screenshot"),
                    LocalizedText("Instant software tutorials and error captures", "ट्यूटोरियल स्क्रीनशॉट", "સોફ્ટવેર ટ્યુટોરીયલ સ્ક્રીનશોટ"),
                    LocalizedText("Crosshair selection box", "क्रॉसहेयर चयन", "ક્રોસહેર સિલેક્શન")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Always hold SHIFT when drawing shapes to avoid distorted ovals and oblong rectangles.", "आकृतियाँ खींचते समय हमेशा SHIFT दबाएं ताकि अनुपात न बिगड़े।", "શેપ્સ દોરતી વખતે SHIFT દબાવી રાખવું જેથી લંબગોળ કે અનિયમિત આકાર ન બને."),
            LocalizedText("Do not minimize background windows to taskbar before attempting to capture screenshots.", "स्क्रीनशॉट लेने से पहले लक्षित विंडो को टास्कबार में मिनिमाइज़ न करें।", "સ્ક્રીનશોટ લેતાં પહેલાં જે તે વિન્ડોને મિનિમાઇઝ ન કરવી.")
        ),
        result = LocalizedText(
            "Successfully mastered inserting shapes with yellow adjustment handles, pictures from local and online sources, interactive 3D models, SmartArt workflow diagrams, desktop screen clippings, and floating text boxes.",
            "आकृतियों, चित्रों, 3D मॉडल, स्मार्टआर्ट आरेखों, स्क्रीन क्लिपिंग और टेक्स्ट बॉक्स को सम्मिलित करने का अभ्यास सफलतापूर्वक पूर्ण हुआ।",
            "શેપ્સ, પિક્ચર, 3D મોડલ્સ, સ્માર્ટઆર્ટ પ્રોસેસ ડાયાગ્રામ, સ્ક્રીન ક્લિપિંગ અને ટેક્સ્ટ બોક્સ ઉમેરવાનો અભ્યાસ સફળતાપૂર્વક પૂર્ણ થયો."
        ),
        importantPoints = listOf(
            LocalizedText("Holding Shift while dragging creates perfect circles and squares.", "Shift दबाकर खींचने से पूर्ण वृत्त और वर्ग बनते हैं।", "Shift સાથે ડ્રેગ કરવાથી એકદમ ગોળ અને ચોરસ આકાર બને છે."),
            LocalizedText("SmartArt Text Pane dynamically auto-scales font sizes as text expands.", "स्मार्टआर्ट टेक्स्ट पेन टेक्स्ट बढ़ने पर फ़ॉन्ट आकार स्वतः संतुलित करता है।", "SmartArt Text Pane લખાણ વધવા સાથે ફોન્ટ સાઇઝ આપોઆપ નાની-મોટી કરે છે.")
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the purpose of the yellow diamond handle on a Word shape?", "वर्ड आकृति पर पीले हीरे के हैंडल का क्या उद्देश्य है?", "વર્ડ શેપ પર આવેલા પીળા ડાયમંડ હેન્ડલનું શું કામ છે?"), LocalizedText("It modifies specific geometric characteristics like corner roundness, arrow width, or callout tail angle.", "यह कोने की गोलाई या तीर की मोटाई जैसी विशिष्ट ज्यामितीय विशेषताओं को समायोजित करता है।", "તે ખૂણાની ગોળાઈ કે એરોની જાડાઈ જેવી ચોક્કસ રચના બદલવા માટે વપરાય છે.")),
            PracticalVivaQuestion(2, LocalizedText("What is the advantage of SVG vector images over standard JPEG in Word?", "वर्ड में मानक JPEG की तुलना में SVG वेक्टर छवियों का क्या लाभ है?", "વર્ડમાં JPEG કરતાં SVG ઇમેજનો શું ફાયદો છે?"), LocalizedText("SVG images can be scaled to any size without pixelation or loss of clarity, and individual path colors can be edited in Word.", "SVG छवियों को बिना फटे किसी भी आकार में बड़ा किया जा सकता है और उनके रंग बदले जा सकते हैं।", "SVG ચિત્ર ગમે તેટલું મોટું કરો તો પણ ફાટતું નથી અને તેની સ્પષ્ટતા જળવાઈ રહે છે.")),
            PracticalVivaQuestion(3, LocalizedText("How do you add an additional step into an existing SmartArt process diagram?", "मौजूदा स्मार्टआर्ट प्रक्रिया आरेख में अतिरिक्त चरण कैसे जोड़ें?", "સ્માર્ટઆર્ટ પ્રોસેસ ડાયાગ્રામમાં નવું સ્ટેપ કેવી રીતે ઉમેરવું?"), LocalizedText("Open the Text Pane and press ENTER, or click 'Add Shape' on the SmartArt Design ribbon tab.", "टेक्स्ट पेन में Enter दबाएं, या SmartArt Design टैब पर 'Add Shape' पर क्लिक करें।", "Text Pane માં Enter દબાવો અથવા SmartArt Design ટેબ પર Add Shape ક્લિક કરો."))
        )
    )

    // =========================================================================
    // TOPIC 2: Format Illustrations and Text Boxes
    // =========================================================================
    private val topic2 = PracticalTopic(
        id = 2,
        topicNumber = "11.2",
        title = LocalizedText(
            "Format Illustrations and Text Boxes",
            "चित्रों और टेक्स्ट बॉक्स को स्वरूपित करना (Format Illustrations and Text Boxes)",
            "ચિત્રો અને ટેક્સ્ટ બોક્સને ફોર્મેટ કરવું (Format Illustrations and Text Boxes)"
        ),
        shortDescription = LocalizedText(
            "Apply artistic effects; apply picture styles and 3D effects; remove picture backgrounds; format shape fills and outlines; style SmartArt graphics; format 3D model camera views.",
            "कलात्मक प्रभाव लागू करें; चित्र शैलियाँ और 3D प्रभाव लागू करें; पृष्ठभूमि हटाएं; आकृति फ़िल और आउटलाइन स्वरूपित करें; स्मार्टआर्ट और 3D मॉडल कैमरा दृश्य स्वरूपित करें।",
            "આર્ટિસ્ટિક ઇફેક્ટ્સ આપો; પિક્ચર સ્ટાઇલ અને 3D ઇફેક્ટ આપો; બેકગ્રાઉન્ડ હટાવો; શેપ ફિલ અને આઉટલાઇન બદલો; સ્માર્ટઆર્ટ અને 3D કેમેરા વ્યુ ફોર્મેટ કરો."
        ),
        aim = LocalizedText(
            "To master formatting and enhancing visual illustrations in Microsoft Word including artistic effect filters, picture style framing, background removal, shape fills/outlines, SmartArt styling, and 3D model camera manipulation.",
            "वर्ड में चित्रों को स्वरूपित करने, कलात्मक फ़िल्टर लगाने, बैकग्राउंड हटाने, आकृतियों को रंगने, स्मार्टआर्ट स्टाइलिंग और 3D मॉडल कैमरा कोण नियंत्रित करने में महारत हासिल करना।",
            "વર્ડમાં ચિત્રો ફોર્મેટ કરવા, આર્ટિસ્ટિક ફિલ્ટર્સ આપવા, બેકગ્રાઉન્ડ રીમુવ કરવું, શેપ ફિલ-આઉટલાઇન સેટ કરવી, સ્માર્ટઆર્ટ સ્ટાઇલ અને 3D કેમેરા વ્યુ બદલવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Apply 27 non-destructive artistic effect filters (Pencil, Watercolor, Blur, Glass).", "27 कलात्मक प्रभाव फ़िल्टर (पेंसिल, वॉटरकलर, ब्लर, ग्लास) लागू करना।", "૨૭ આર્ટિસ્ટિક ફિલ્ટર્સ (પેન્સિલ, વોટરકલર, ગ્લાસ) લાગુ કરવા."),
            LocalizedText("Apply pre-packaged Picture Styles (Metal Frame, Soft Edge Oval, Drop Shadow) and custom effects.", "चित्र शैलियाँ (फ़्रेम, सॉफ्ट एज ओवल, ड्रॉप शैडो) और प्रभाव लागू करना।", "પિક્ચર સ્ટાઇલ્સ (ફ્રેમ, સોફ્ટ એજ, ડ્રોપ શેડો) અને ઇફેક્ટ્સ આપવી."),
            LocalizedText("Remove picture backgrounds using Mark Areas to Keep (+) and Mark Areas to Remove (-).", "मार्क एरियाज़ टू कीप (+) और रिमूव (-) का उपयोग करके पृष्ठभूमि हटाना।", "Mark Areas to Keep (+) અને Remove (-) વડે ફોટોનું બેકગ્રાઉન્ડ હટાવવું."),
            LocalizedText("Format shape properties using solid, gradient, and picture fills, dashed outlines, and Edit Shape.", "आकृति फ़िल (ठोस, ग्रेडिएंट, चित्र), आउटलाइन और एडिट शेप स्वरूपित करना।", "શેપ ફિલ (કલર, ગ્રેડિયન્ટ, પિક્ચર), આઉટલાઇન અને એડિટ શેપ્સ સેટ કરવા."),
            LocalizedText("Style SmartArt graphics using Change Colors palettes and 3D polished styles.", "कलर पैलेट और 3D पॉलिश शैलियों का उपयोग करके स्मार्टआर्ट को स्टाइल करना।", "કલર પેલેટ અને 3D પોલિશ્ડ સ્ટાઇલ વડે સ્માર્ટઆર્ટ સજાવવું."),
            LocalizedText("Format 3D models using preset camera views and the Pan & Zoom tool.", "कैमरा व्यू और Pan & Zoom टूल का उपयोग करके 3D मॉडल स्वरूपित करना।", "કેમેરા પ્રીસેટ્સ અને Pan & Zoom થી 3D મોડલ ફોર્મેટ કરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("A practice document containing various pictures, shapes, and diagrams", "चित्रों और आकृतियों वाला अभ्यास दस्तावेज़", "ફોટા અને શેપ્સ ધરાવતું પ્રેક્ટિસ ડોક્યુમેન્ટ")
        ),
        introduction = LocalizedText(
            "Raw images and basic shapes often look unfinished. Microsoft Word includes built-in photo editing capabilities that rival dedicated graphics software: Removing backgrounds without Photoshop, applying painterly artistic filters, framing pictures with beveled metal borders and ground reflections, transforming flat shapes with rich gradients, styling SmartArt with 3D glass finishes, and positioning 3D models with exact camera angles.",
            "साधारण चित्र और आकृतियाँ अक्सर अधूरी लगती हैं। वर्ड में इनबिल्ट फोटो एडिटिंग क्षमताएं शामिल हैं: बैकग्राउंड हटाना, कलात्मक फ़िल्टर लगाना, फ़्रेम और परछाई जोड़ना, और 3D मॉडल को सटीक कोणों पर प्रदर्शित करना।",
            "સાદા ચિત્રો કરતાં ફોર્મેટ કરેલા ચિત્રો ખૂબ આકર્ષક લાગે છે. વર્ડમાં ફોટોશોપ વગર બેકગ્રાઉન્ડ હટાવવાની, આર્ટિસ્ટિક ફિલ્ટર્સ આપવાની, ફ્રેમ અને શેડો મૂકવાની, તથા સ્માર્ટઆર્ટ અને 3D મોડલને શાનદાર લુક આપવાની સુવિધાઓ છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Apply Artistic Effects", "1. कलात्मक प्रभाव (Artistic Effects) लागू करना", "1. આર્ટિસ્ટિક ઇફેક્ટ્સ લાગુ કરવી"),
                content = LocalizedText(
                    "Select a picture and go to Picture Format tab > Adjust group > Artistic Effects. Word offers 27 creative filters including Pencil Grayscale, Line Drawing, Watercolor Sponge, Film Grain, Mosiac Bubbles, and Glass. Hovering mouse previews the filter live. Clicking an effect transforms the photo into artwork instantly without modifying the original image file (non-destructive).",
                    "चित्र चुनें और Picture Format > Artistic Effects पर जाएं। 27 फ़िल्टर उपलब्ध हैं: Pencil Grayscale, Watercolor Sponge, Film Grain, Mosiac Bubbles आदि। माउस ले जाने से लाइव पूर्वावलोकन दिखता है। क्लिक करने पर प्रभाव तुरंत लागू हो जाता है।",
                    "ચિત્ર સિલેક્ટ કરી Picture Format > Artistic Effects માં જાઓ. તેમાં ૨૭ ફિલ્ટર્સ છે જેવા કે Pencil Grayscale, Watercolor Sponge, Glass વગેરે. માઉસ ફેરવીને પ્રિવ્યૂ જોઈ શકાય છે અને ક્લિક કરતાં જ ફોટો પેઇન્ટિંગ જેવો બની જાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Reset Picture button restores original unaltered photograph at any time.", "Reset Picture बटन किसी भी समय मूल फ़ोटो को वापस लाता है।", "Reset Picture બટન દબાવવાથી મૂળ ફોટો પાછો આવી જાય છે."),
                    LocalizedText("Artistic Effects Options dialog allows fine-tuning pencil stroke size and transparency.", "डायलॉग बॉक्स से पेंसिल स्ट्रोक आकार और पारदर्शिता को बारीक समायोजित करें।", "ડાયલોગ બોક્સમાંથી પેન્સિલ સ્ટ્રોકની સાઇઝ અને પારદર્શકતા સેટ કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t2_apply_artistic_effects.jpg",
                imageCaption = LocalizedText(
                    "Artistic Effects gallery featuring Pencil Grayscale, Watercolor Sponge, Blur, and Glass filters",
                    "कलात्मक प्रभाव गैलरी: पेंसिल ग्रेस्केल, वॉटरकलर स्पंज, ब्लर और ग्लास फ़िल्टर",
                    "આર્ટિસ્ટિક ઇફેક્ટ્સ ગેલેરી જેમાં પેન્સિલ, વોટરકલર, બ્લર અને ગ્લાસ ફિલ્ટર્સ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Apply Picture Effects and Picture Styles", "2. चित्र शैलियाँ और प्रभाव लागू करना", "2. પિક્ચર સ્ટાઇલ અને ઇફેક્ટ્સ આપવી"),
                content = LocalizedText(
                    "Select a photo and open the Picture Styles gallery on the Picture Format tab. Styles combine borders, shadows, reflections, and 3D tilts in one click (e.g. Simple Frame White, Metal Frame, Soft Edge Oval, Rotated White). For granular manual styling, use the adjacent 'Picture Effects' button to customize: Presets, Shadow (ground drop shadow), Reflection (shiny surface), Glow (colored neon border), Soft Edges, and 3D Rotation.",
                    "Picture Format > Picture Styles से तैयार स्टाइल चुनें (जैसे मेटल फ़्रेम, सॉफ्ट एज ओवल, ड्रॉप शैडो)। अलग से कस्टमाइज़ करने के लिए 'Picture Effects' का उपयोग करें: शैडो (परछाई), रिफ्लेक्शन (प्रतिबिंब), ग्लो (चमकदार बॉर्डर) और 3D रोटेशन।",
                    "Picture Format > Picture Styles માંથી તૈયાર ફ્રેમ સ્ટાઇલ પસંદ કરો (જેવા કે Metal Frame, Soft Edge Oval). પોતાની રીતે સેટ કરવા Picture Effects માંથી Shadow (પડછાયો), Reflection (પ્રતિબિંબ), Glow (ચમકતી બોર્ડર) અને 3D Rotation સેટ કરો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Soft Edges feathers photo borders from 1pt up to 50pt for gentle vignette blending.", "सॉफ्ट एज फ़ोटो किनारों को 50pt तक धुंधला करके पेज में मिला देता है।", "Soft Edges કિનારીઓને બ્લર કરીને પેજ સાથે કુદરતી રીતે ભેળવી દે છે."),
                    LocalizedText("Picture Border sets custom outline color, line weight (1/4 pt to 6 pt), and dash styling.", "Picture Border से बॉर्डर का रंग और मोटाई (6 pt तक) सेट करें।", "Picture Border થી ફ્રેમનો કલર અને જાડાઈ સેટ થાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t2_picture_effects_styles.jpg",
                imageCaption = LocalizedText(
                    "Applying Picture Styles (Frames, Ovals, Tilts) and custom effects (Glow, Shadow, 3D Rotation)",
                    "चित्र शैलियों (फ़्रेम, ओवल, झुकाव) और कस्टम प्रभावों (ग्लो, शैडो, 3D रोटेशन) का अनुप्रयोग",
                    "પિક્ચર સ્ટાઇલ્સ (ફ્રેમ, ઓવલ) અને કસ્ટમ ઇફેક્ટ્સ (ગ્લો, શેડો, 3D રોટેશન) આપવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Remove Picture Backgrounds", "3. चित्र की पृष्ठभूमि हटाना (Remove Background)", "3. ફોટોનું બેકગ્રાઉન્ડ હટાવવું"),
                content = LocalizedText(
                    "Select an image and click Picture Format tab > Adjust group > 'Remove Background'. Word automatically covers unwanted background in Magenta color. A dedicated ribbon tab appears with two precision tools: 1. Mark Areas to Keep (+ green pencil): Draw lines over subject areas mistakenly covered in magenta; 2. Mark Areas to Remove (- red pencil): Draw lines over leftover background items. Click 'Keep Changes' to complete cutout with true transparency.",
                    "चित्र चुनें और Picture Format > Remove Background पर जाएं। वर्ड पृष्ठभूमि को मैजेंटा (बैंगनी) रंग से ढक देता है। दो मुख्य टूल: 1. Mark Areas to Keep (+ हरा): जिसे रखना है उस पर रेखा खींचें; 2. Mark Areas to Remove (- लाल): जिसे हटाना है उस पर रेखा खींचें। 'Keep Changes' पर क्लिक करें।",
                    "ચિત્ર પસંદ કરી Picture Format > Remove Background પર ક્લિક કરો. વર્ડ નકામા બેકગ્રાઉન્ડ પર મેજેન્ટા (ગુલાબી) કલર લગાવી દેશે. Mark Areas to Keep (+) થી જે ભાગ રાખવો હોય તેના પર લાઈન દોરો અને Mark Areas to Remove (-) થી નકામો ભાગ કાપો. Keep Changes આપતાં જ બેકગ્રાઉન્ડ હટી જશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Output cutout graphic has true alpha transparency and sits naturally over any page color.", "कटआउट चित्र पारदर्शी होता है और किसी भी पृष्ठभूमि पर फिट बैठता है।", "કટઆઉટ ફોટો પારદર્શક બની જાય છે જેથી ગમે તેવા કલર વાળા પેજ પર મૂકી શકાય છે."),
                    LocalizedText("Click 'Discard All Changes' if the automatic background selection was erroneous.", "यदि चयन गलत हो तो 'Discard All Changes' पर क्लिक करें।", "જો સિલેક્શન ખોટું થાય તો Discard All Changes થી ફરી શરૂ કરી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t2_remove_background.jpg",
                imageCaption = LocalizedText(
                    "Background Removal interface showing Mark Areas to Keep (+), Mark Areas to Remove (-), and Magenta mask",
                    "बैकग्राउंड रिमूवल इंटरफ़ेस: मार्क कीप (+), मार्क रिमूव (-) और मैजेंटा मास्क",
                    "Remove Background ઇન્ટરફેસ જેમાં Mark to Keep (+), Mark to Remove (-) અને મેજેન્ટા માસ્ક દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("4. Format Graphic Elements (Shapes)", "4. आकृतियों को स्वरूपित करना", "4. શેપ્સને ફોર્મેટ કરવું"),
                content = LocalizedText(
                    "Select a shape to activate the 'Shape Format' tab. Controls include: 1. Shape Fill: Solid theme color, No Fill (transparent interior), Gradient Fill, Picture/Texture Fill; 2. Shape Outline: Line color, weight (thickness), and dashed patterns; 3. Shape Effects: Shadows, reflections, bevels, and 3D extrusion; 4. Edit Shape > Change Shape: Morph existing shape into another (e.g. rectangle into banner) while preserving typed text.",
                    "Shape Format टैब के मुख्य नियंत्रण: 1. Shape Fill: ठोस रंग, नो फ़िल, ग्रेडिएंट, या चित्र फ़िल; 2. Shape Outline: लाइन का रंग, मोटाई और डैश; 3. Shape Effects: शैडो, बेवल, 3D; 4. Edit Shape > Change Shape: टेक्स्ट खोए बिना आकृति का प्रकार बदलें (जैसे आयत से तीर)।",
                    "Shape Format ટેબના નિયંત્રણો: ૧. Shape Fill: સોલિડ કલર, No Fill, ગ્રેડિયન્ટ કે પિક્ચર ફિલ; ૨. Shape Outline: બોર્ડર કલર, જાડાઈ અને ડેશ; ૩. Shape Effects: શેડો, ગ્લો અને 3D ઇફેક્ટ; ૪. Edit Shape > Change Shape: અંદરનું લખાણ ગુમાવ્યા વગર શેપનો પ્રકાર બદલવો (દા.ત. લંબચોરસમાંથી એરો)."
                ),
                bulletPoints = listOf(
                    LocalizedText("Edit Points tool exposes black anchor vertices to sculpt custom irregular shapes.", "Edit Points टूल कस्टम आकृतियाँ बनाने के लिए काले एंकर बिंदु दिखाता है।", "Edit Points ટૂલથી કાળા પોઇન્ટ્સ ખેંચીને મનપસંદ અનિયમિત આકાર બનાવી શકાય છે."),
                    LocalizedText("Gradient fills support linear angles, radial bursts, and multi-stop color transitions.", "ग्रेडिएंट फ़िल कई रंगों के सहज बदलाव का समर्थन करता है।", "ગ્રેડિયન્ટ ફિલ એક કરતાં વધુ કલરના સુંદર મિશ્રણ વાળી ડિઝાઇન બનાવે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t2_format_shapes_graphics.jpg",
                imageCaption = LocalizedText(
                    "Formatting shapes using solid/gradient fills, outline weights, shape effects, and Edit Points",
                    "सॉलिड/ग्रेडिएंट फ़िल, आउटलाइन मोटाई, शेप प्रभाव और एडिट पॉइंट्स से आकृतियों को स्वरूपित करना",
                    "સોલિડ/ગ્રેડિયન્ટ ફિલ, આઉટલાઇન જાડાઈ, શેપ ઇફેક્ટ્સ અને Edit Points વડે શેપ્સ ફોર્મેટ કરવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("5. Format SmartArt Graphics", "5. स्मार्टआर्ट ग्राफिक्स को स्वरूपित करना", "5. સ્માર્ટઆર્ટ ગ્રાફિક્સ ફોર્મેટ કરવું"),
                content = LocalizedText(
                    "Select a SmartArt diagram to open two contextual tabs: 1. SmartArt Design: Click 'Change Colors' to apply dynamic theme palettes (Primary, Colorful Accent, Muted); Click 'SmartArt Styles' to choose 3D Polished, Inset, Cartoon, or Brick finishes; 2. SmartArt Format: Select individual node shapes to adjust Shape Fill, Shape Outline, or click 'Change Shape' to highlight a specific milestone box with a star or oval.",
                    "स्मार्टआर्ट चुनने पर दो टैब खुलते हैं: 1. SmartArt Design: 'Change Colors' से रंगीन पैलेट लागू करें; 'SmartArt Styles' से 3D पॉलिश या कार्टून फ़िनिश चुनें; 2. SmartArt Format: किसी एक बॉक्स का रंग बदलने या उसे स्टार/ओवल में बदलने के लिए उपयोग करें।",
                    "SmartArt સિલેક્ટ કરતાં બે ટેબ્સ ખુલે છે: ૧. SmartArt Design: Change Colors માંથી કલરફુલ થીમ પેલેટ આપો; SmartArt Styles માંથી 3D Polished કે ઇન્સેટ લુક આપો; ૨. SmartArt Format: કોઈ એક ખાસ બોક્સનો કલર કે શેપ બદલવા માટે વાપરો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Change Colors palette automatically applies coordinated accent tones.", "Change Colors पैलेट स्वतः समन्वित रंग लागू करता है।", "Change Colors પેલેટ આપોઆપ સુંદર મેચિંગ કલર્સ લાગુ કરે છે."),
                    LocalizedText("Click 'Reset Graphic' on ribbon if custom formatting causes visual errors.", "यदि फॉर्मेटिंग बिगड़ जाए तो 'Reset Graphic' से सब ठीक करें।", "જો ડિઝાઇન બગડી જાય તો Reset Graphic ક્લિક કરવાથી મૂળ સેટિંગ્સ પાછી આવી જાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t2_format_smartart.jpg",
                imageCaption = LocalizedText(
                    "SmartArt Design tools applying Change Colors palettes and 3D polished styles",
                    "स्मार्टआर्ट डिज़ाइन टूल: चेंज कलर्स पैलेट और 3D पॉलिश शैलियों का अनुप्रयोग",
                    "SmartArt Design ટૂલ્સ વડે Change Colors પેલેટ અને 3D પોલિશ્ડ સ્ટાઇલ આપવાનું પ્રદર્શન"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("6. Format 3D Models", "6. 3D मॉडल को स्वरूपित करना", "6. 3D મોડલ્સ ફોર્મેટ કરવા"),
                content = LocalizedText(
                    "Select a 3D model to access the '3D Model' ribbon tab. Key features include: 1. 3D Model Views: 12 preset camera perspectives (Top, Bottom, Front, Back, Isometric Above Left); 2. Pan & Zoom tool: Click to display a magnifying glass icon—drag up/down to zoom inside model details without changing bounding box size; 3. Reset 3D Model: Restores original factory dimensions and camera perspective instantly.",
                    "3D मॉडल चुनने पर '3D Model' टैब खुलता है: 1. 3D Model Views: 12 कैमरा दृष्टिकोण (शीर्ष, सामने, आइसोमेट्रिक); 2. Pan & Zoom: बॉक्स का आकार बदले बिना मॉडल के आंतरिक विवरण पर ज़ूम करें; 3. Reset 3D Model: मूल कैमरा कोण और आकार को तुरंत पुनर्स्थापित करता है।",
                    "3D મોડલ સિલેક્ટ કરતાં 3D Model ટેબ ખુલે છે: ૧. 3D Model Views: ૧૨ કેમેરા પ્રીસેટ્સ (Top, Front, Isometric); ૨. Pan & Zoom: ફ્રેમ બદલ્યા વગર મોડલની અંદર ઝૂમ કરવું; ૩. Reset 3D Model: મૂળ કેમેરા એંગલ અને સાઇઝ પાછી લાવવા માટે."
                ),
                bulletPoints = listOf(
                    LocalizedText("The central 3D Rotation widget rotates model freely in 3 dimensions.", "केंद्रीय 3D रोटेशन विजेट मॉडल को 3 आयामों में स्वतंत्र रूप से घुमाता है।", "વચ્ચેનું 3D રોટેશન વિજેટ મોડલને ગમે તે દિશામાં ૩ પરિમાણમાં ફેરવે છે."),
                    LocalizedText("Combine with Text Wrapping to float 3D hardware illustrations beside text.", "3D हार्डवेयर चित्रों को टेक्स्ट के पास रखने के लिए टेक्स्ट रैपिंग जोड़ें।", "ટેક્સ્ટ રેપિંગ સાથે વાપરીને 3D મોડલને લખાણની બાજુમાં સુંદર રીતે ગોઠવી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t2_format_3d_models.jpg",
                imageCaption = LocalizedText(
                    "Formatting 3D models using 12 camera perspective views, Pan & Zoom, and rotation widgets",
                    "12 कैमरा परिप्रेक्ष्य दृश्यों, पैन एंड ज़ूम और रोटेशन विजेट का उपयोग करके 3D मॉडल को स्वरूपित करना",
                    "૧૨ કેમેરા વ્યુ, Pan & Zoom અને રોટેશન વિજેટ વડે 3D મોડલ ફોર્મેટ કરવાનું પ્રદર્શન"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Apply Artistic Filter", "कलात्मक फ़िल्टर लगाएं", "આર્ટિસ્ટિક ફિલ્ટર આપો"), LocalizedText("Select photo, click Picture Format > Artistic Effects > choose 'Pencil Grayscale'. Observe immediate sketch conversion.", "फ़ोटो चुनें, Picture Format > Artistic Effects > Pencil Grayscale चुनें।", "ફોટો સિલેક્ટ કરી Picture Format > Artistic Effects > Pencil Grayscale આપો.")),
            PracticalProcedureStep(2, LocalizedText("Apply Picture Style & Glow", "पिक्चर स्टाइल और ग्लो लगाएं", "પિક્ચર સ્ટાઇલ અને ગ્લો આપો"), LocalizedText("Select photo, choose 'Soft Edge Rectangle' from Picture Styles gallery. Go to Picture Effects > Glow > select 11pt Blue Glow.", "Picture Styles से सॉफ्ट एज चुनें और Picture Effects > Glow से नीला ग्लो लगाएं।", "Picture Styles માંથી Soft Edge Rectangle અને Picture Effects માંથી Blue Glow આપો.")),
            PracticalProcedureStep(3, LocalizedText("Remove Picture Background", "बैकग्राउंड हटाएं", "બેકગ્રાઉન્ડ હટાવો"), LocalizedText("Select a photo with solid background, click Picture Format > Remove Background. Use (+) to preserve subject, click Keep Changes.", "चित्र चुनें, Remove Background पर क्लिक करें, (+) से विषय को सुरक्षित रखें और Keep Changes दबाएं।", "ફોટો સિલેક્ટ કરી Remove Background આપો, (+) થી જરૂરી ભાગ રાખી Keep Changes આપો.")),
            PracticalProcedureStep(4, LocalizedText("Format Shape with Gradient", "ग्रेडिएंट से आकृति रंगें", "શેપમાં ગ્રેડિયન્ટ કલર પૂરો"), LocalizedText("Select a rectangle shape, go to Shape Format > Shape Fill > Gradient > choose Linear Down. Set Shape Outline to 2pt Dark Blue.", "आकृति चुनें, Shape Fill > Gradient चुनें और आउटलाइन 2pt डार्क ब्लू सेट करें।", "શેપ સિલેક્ટ કરી Shape Fill > Gradient માંથી કલર પૂરો અને બોર્ડર ૨pt ડાર્ક બ્લુ રાખો.")),
            PracticalProcedureStep(5, LocalizedText("Style SmartArt in 3D", "स्मार्टआर्ट 3D स्टाइल करें", "સ્માર્ટઆર્ટ 3D સ્ટાઇલ કરો"), LocalizedText("Select SmartArt diagram, click SmartArt Design > Change Colors > Colorful Accent Colors. Choose 'Polished' 3D style.", "स्मार्टआर्ट चुनें, Change Colors से रंगीन पैलेट लें और 3D में 'Polished' स्टाइल चुनें।", "SmartArt માં Change Colors થી કલરફુલ થીમ અને 3D માં Polished સ્ટાઇલ પસંદ કરો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch11/ch11_t2_format_graphics_summary.jpg",
        imageCaption = LocalizedText(
            "Format Graphics Summary: Artistic Effects, Picture Styles, Background Removal, SmartArt & 3D Views",
            "ग्राफिक स्वरूपण सारांश: कलात्मक प्रभाव, पिक्चर स्टाइल, बैकग्राउंड हटाना, स्मार्टआर्ट और 3D दृश्य",
            "ગ્રાફિક્સ ફોર્મેટિંગ સારાંશ: આર્ટિસ્ટિક ઇફેક્ટ્સ, પિક્ચર સ્ટાઇલ, બેકગ્રાઉન્ડ રીમુવલ, સ્માર્ટઆર્ટ અને 3D વ્યુ"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Formatting Tools Application Matrix", "स्वरूपण टूल अनुप्रयोग मैट्रिक्स", "ફોર્મેટિંગ ટૂલ્સ એપ્લિકેશન મેટ્રિક્સ"),
            headers = listOf(
                LocalizedText("Graphic Element", "ग्राफिक तत्व", "ગ્રાફિક તત્વ"),
                LocalizedText("Applied Format Tool", "लागू टूल", "લાગુ કરેલ ટૂલ"),
                LocalizedText("Contextual Ribbon Tab", "रिबन टैब", "રીબન ટેબ"),
                LocalizedText("Visual Transformation", "दृश्य परिवर्तन", "દ્રશ્ય પરિવર્તન")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Photograph", "फ़ोटो", "ફોટોગ્રાફ"),
                    LocalizedText("Remove Background", "Remove Background", "Remove Background"),
                    LocalizedText("Picture Format > Adjust", "Picture Format", "Picture Format > Adjust"),
                    LocalizedText("Subject isolated with transparent background", "पारदर्शी बैकग्राउंड बना", "બેકગ્રાઉન્ડ વગરનો પારદર્શક ફોટો બન્યો")
                ),
                listOf(
                    LocalizedText("Shape", "आकृति", "શેપ"),
                    LocalizedText("Gradient Fill + Glow", "Gradient Fill + Glow", "Gradient Fill + Glow"),
                    LocalizedText("Shape Format > Shape Styles", "Shape Format", "Shape Format > Shape Styles"),
                    LocalizedText("Smooth two-tone color blend with halo", "आकर्षक दो-रंग शेड", "બે રંગોનું સુંદર મિશ્રણ અને ચમકતી બોર્ડર")
                ),
                listOf(
                    LocalizedText("3D Model", "3D मॉडल", "3D મોડલ"),
                    LocalizedText("Isometric Perspective View", "Isometric View", "Isometric Perspective View"),
                    LocalizedText("3D Model > Views", "3D Model", "3D Model > Views"),
                    LocalizedText("Depth-rendered technical component angle", "3D तकनीकी कोण", "ઊંડાણ વાળો ટેકનિકલ 3D એંગલ")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("When removing background, zoom into 200% to place (+) and (-) lines with high precision around edges.", "बैकग्राउंड हटाते समय सटीक किनारों के लिए 200% ज़ूम करके रेखाएं खींचें।", "બેકગ્રાઉન્ડ હટાવતી વખતે ૨૦૦% ઝૂમ કરીને ચોકસાઈપૂર્વક (+) અને (-) લાઈનો દોરો."),
            LocalizedText("Avoid applying excessive heavy 3D bevels and neon glows simultaneously, which decreases print readability.", "अत्यधिक 3D प्रभाव और तेज चमक एक साथ न लगाएं जिससे छपाई प्रभावित हो।", "ખૂબ વધારે 3D અને ગ્લો ઇફેક્ટ એકસાથે ન આપવી જેથી પ્રિન્ટિંગમાં લખાણ ચોખ્ખું વંચાય.")
        ),
        result = LocalizedText(
            "Successfully mastered applying artistic effects, picture styles, removing backgrounds with transparency, styling shapes with gradient fills, applying 3D SmartArt finishes, and manipulating 3D model camera perspectives.",
            "कलात्मक प्रभाव, पिक्चर स्टाइल लगाने, बैकग्राउंड हटाने, आकृतियों में ग्रेडिएंट भरने, 3D स्मार्टआर्ट और 3D मॉडल कैमरा कोण सेट करने का अभ्यास पूर्ण हुआ।",
            "આર્ટિસ્ટિક ઇફેક્ટ્સ, પિક્ચર સ્ટાઇલ, બેકગ્રાઉન્ડ રીમુવલ, શેપ ગ્રેડિયન્ટ ફિલ, 3D સ્માર્ટઆર્ટ અને 3D કેમેરા વ્યુ સેટ કરવાની પ્રેક્ટિસ સફળતાપૂર્વક પૂર્ણ થઈ."
        ),
        importantPoints = listOf(
            LocalizedText("Artistic effects are non-destructive and can be reverted anytime via Reset Picture.", "कलात्मक प्रभाव गैर-विनाशकारी हैं और Reset Picture से कभी भी हटाए जा सकते हैं।", "Artistic effects મૂળ ફોટો બગાડતા નથી અને Reset Picture થી ગમે ત્યારે હટાવી શકાય છે."),
            LocalizedText("Edit Shape > Change Shape morphs shapes without deleting the text typed inside them.", "Change Shape से अंदर का टेक्स्ट हटाए बिना आकृति का प्रकार बदल जाता है।", "Change Shape અંદરનું લખાણ ડિલીટ કર્યા વગર શેપનો આકાર બદલી આપે છે.")
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What color overlay does Word use to indicate areas marked for deletion in Background Removal?", "बैकग्राउंड रिमूवल में हटाए जाने वाले क्षेत्र को वर्ड किस रंग से दिखाता है?", "Background Removal માં જે ભાગ કાપવાનો હોય તે કયા કલરમાં દેખાય છે?"), LocalizedText("Word covers areas marked for removal with a bright Magenta overlay.", "वर्ड हटाए जाने वाले क्षेत्र को चमकीले मैजेंटा (बैंगनी) रंग से ढकता है।", "વર્ડ કાપવાના ભાગ પર ચમકતો મેજેન્ટા (ગુલાબી) કલર લગાવે છે.")),
            PracticalVivaQuestion(2, LocalizedText("Which ribbon button restores an image back to its original unedited state?", "कौन सा रिबन बटन चित्र को उसकी मूल स्थिति में वापस लाता है?", "ચિત્રને તેની મૂળ સ્થિતિમાં પાછું લાવવા કયું બટન વપરાય છે?"), LocalizedText("'Reset Picture' on the Picture Format tab removes all artistic effects, styles, and cropping.", "Picture Format टैब पर 'Reset Picture' सभी प्रभाव हटाकर मूल फ़ोटो लाता है।", "Picture Format ટેબ પરનું 'Reset Picture' બટન બધી ઇફેક્ટ્સ હટાવી મૂળ ફોટો લાવે છે.")),
            PracticalVivaQuestion(3, LocalizedText("How do you morph an existing rectangle shape into an arrow without losing typed text?", "अंदर का टेक्स्ट खोए बिना आयत को तीर में कैसे बदलें?", "અંદરનું લખાણ ગુમાવ્યા વગર લંબચોરસ શેપને એરોમાં કેવી રીતે બદલવો?"), LocalizedText("Select shape > Shape Format > Edit Shape > Change Shape > select Block Arrow.", "Shape Format > Edit Shape > Change Shape से तीर चुनें।", "Shape Format > Edit Shape > Change Shape માંથી એરો પસંદ કરો."))
        )
    )

    // =========================================================================
    // TOPIC 3: Add Text to Graphic Elements
    // =========================================================================
    private val topic3 = PracticalTopic(
        id = 3,
        topicNumber = "11.3",
        title = LocalizedText(
            "Add Text to Graphic Elements",
            "ग्राफिक तत्वों में टेक्स्ट जोड़ना (Add Text to Graphic Elements)",
            "ગ્રાફિક તત્વોમાં લખાણ ઉમેરવું (Add Text to Graphic Elements)"
        ),
        shortDescription = LocalizedText(
            "Add and modify text in text boxes; add and modify text inside shapes; edit and format text hierarchy inside SmartArt graphics using the Text Pane.",
            "टेक्स्ट बॉक्स में टेक्स्ट जोड़ें और संशोधित करें; आकृतियों के अंदर टेक्स्ट जोड़ें; टेक्स्ट पेन का उपयोग करके स्मार्टआर्ट ग्राफिक्स में टेक्स्ट संपादित करें।",
            "ટેક્સ્ટ બોક્સમાં લખાણ ઉમેરો અને સુધારો; શેપ્સની અંદર લખાણ લખો; Text Pane વડે સ્માર્ટઆર્ટ ગ્રાફિક્સમાં લખાણ એડિટ અને ફોર્મેટ કરો."
        ),
        aim = LocalizedText(
            "To master entering, formatting, aligning, and organizing text inside graphic containers in Microsoft Word including floating text boxes, geometric shapes, and dynamic SmartArt outline nodes.",
            "वर्ड में ग्राफिक कंटेनरों (टेक्स्ट बॉक्स, आकृतियों और स्मार्टआर्ट आरेखों) के अंदर टेक्स्ट दर्ज करने, स्वरूपित करने और संरेखित करने की तकनीक सीखना।",
            "વર્ડમાં ગ્રાફિક્સની અંદર (ટેક્સ્ટ બોક્સ, શેપ્સ અને સ્માર્ટઆર્ટમાં) લખાણ ઉમેરવાની, ગોઠવવાની અને ફોર્મેટ કરવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Control text orientation inside text boxes using Text Direction (Horizontal, Rotate 90°, Rotate 270°).", "टेक्स्ट डायरेक्शन (क्षैतिज, 90° और 270° रोटेशन) से टेक्स्ट दिशा नियंत्रित करना।", "Text Direction વડે લખાણને આડું કે ઊભું (૯૦°, ૨૭૦°) ફેરવવું."),
            LocalizedText("Align text vertically (Top, Middle, Bottom) inside text containers.", "टेक्स्ट बॉक्स के अंदर लंबवत संरेखण (शीर्ष, मध्य, नीचे) सेट करना।", "કન્ટેનરની અંદર લખાણને ઉપર, વચ્ચે કે નીચે (Vertical Alignment) ગોઠવવું."),
            LocalizedText("Link multiple text boxes using Create Link for automated story overflow.", "स्वचालित टेक्स्ट प्रवाह के लिए Create Link से टेक्स्ट बॉक्स जोड़ना।", "Create Link વડે એક બોક્સ ભરાઈ જતાં લખાણ બીજા બોક્સમાં આપોઆપ વહે તેવું કરવું."),
            LocalizedText("Add and edit text directly inside geometric shapes with internal margin auto-fit.", "आकृतियों के अंदर सीधे टेक्स्ट जोड़ना और आंतरिक मार्जिन सेट करना।", "શેપ્સની અંદર સીધું લખાણ લખવું અને માર્જિન ઓટો-ફિટ કરવું."),
            LocalizedText("Edit SmartArt textual content and hierarchy using the synced Text Pane outline drawer.", "सिंक किए गए टेक्स्ट पेन से स्मार्टआर्ट टेक्स्ट और पदानुक्रम संपादित करना।", "Text Pane વડે સ્માર્ટઆર્ટનું લખાણ અને ક્રમ આપમેળે સેટ કરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("Practice document requiring technical diagrams and callout annotations", "तकनीकी आरेख और कॉलआउट वाला अभ्यास दस्तावेज़", "ટેકનિકલ ડાયાગ્રામ અને કોલઆઉટ ધરાવતું પ્રેક્ટિસ ડોક્યુમેન્ટ")
        ),
        introduction = LocalizedText(
            "Modern technical documents combine shapes with explanatory labels. Placing plain text near shapes often becomes misaligned during editing; embedding text directly inside shapes and text boxes guarantees that labels move, rotate, and scale perfectly with the graphic element. Furthermore, SmartArt graphics sync with a dedicated Text Pane outline, ensuring professional typographic layout without manual resizing.",
            "तकनीकी दस्तावेज़ों में आकृतियों के साथ व्याख्यात्मक लेबल होना आवश्यक है। आकृतियों के अंदर टेक्स्ट एम्बेड करने से यह सुनिश्चित होता है कि लेबल हमेशा आकृति के साथ ही रहे। स्मार्टआर्ट टेक्स्ट पेन के साथ सिंक होकर टेक्स्ट को स्वतः प्रबंधित करता है।",
            "ટેકનિકલ ડોક્યુમેન્ટમાં આકૃતિઓની અંદર લખાણ લખવું ખૂબ જરૂરી છે. શેપ કે ટેક્સ્ટ બોક્સની અંદર સીધું લખવાથી આકાર ખસેડતી વખતે લખાણ પણ સાથે જ ફરે છે. સ્માર્ટઆર્ટ Text Pane સાથે જોડાઈને લખાણ આપમેળે બેલેન્સ કરે છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Add and Modify Text in Text Boxes", "1. टेक्स्ट बॉक्स में टेक्स्ट जोड़ना और संशोधित करना", "1. ટેક્સ્ટ બોક્સમાં લખાણ ઉમેરવું અને ગોઠવવું"),
                content = LocalizedText(
                    "Click inside any text box to type or edit text. Use standard Home tab controls for font, size, and color. Under the Shape Format tab > Text group, three specialized tools appear: 1. Text Direction: Rotate text 90° or 270° for vertical margins; 2. Align Text: Vertically position text at Top, Middle, or Bottom; 3. Create Link: Click Text Box 1 > Create Link > click Text Box 2; overflowing text automatically streams from Box 1 to Box 2 like newspaper columns.",
                    "टेक्स्ट बॉक्स में क्लिक करके टाइप करें। Shape Format > Text समूह में तीन टूल हैं: 1. Text Direction: टेक्स्ट को 90° या 270° लंबवत घुमाएं; 2. Align Text: लंबवत रूप से Top, Middle या Bottom पर सेट करें; 3. Create Link: बॉक्स 1 से बॉक्स 2 में टेक्स्ट प्रवाह के लिए लिंक बनाएं।",
                    "ટેક્સ્ટ બોક્સમાં ક્લિક કરીને લખાણ ટાઈપ કરો. Shape Format > Text માં ૩ મહત્વના ટૂલ્સ છે: ૧. Text Direction: લખાણને ઊભું ૯૦° કે ૨૭૦° ફેરવવું; ૨. Align Text: લખાણને બોક્સમાં ઉપર, વચ્ચે કે નીચે રાખવું; ૩. Create Link: બોક્સ ૧ ભરાઈ જતાં લખાણ બોક્સ ૨ માં આપોઆપ વહી જાય તેવું સેટ કરવું."
                ),
                bulletPoints = listOf(
                    LocalizedText("Create Link is the standard desktop publishing tool for multi-column brochures.", "Create Link बहु-कॉलम ब्रोशर के लिए मानक डेस्कटॉप पब्लिशिंग टूल है।", "Create Link ન્યૂઝપેપર કે બ્રોશર જેવી મલ્ટી-કોલમ ડિઝાઇન માટે ઉત્તમ છે."),
                    LocalizedText("Deleting text in Box 1 automatically pulls text backward from Box 2 seamlessly.", "बॉक्स 1 से टेक्स्ट हटाने पर बॉक्स 2 का टेक्स्ट स्वतः पीछे आ जाता है।", "બોક્સ ૧ માંથી લખાણ ભૂંસતાં બોક્સ ૨ નું લખાણ આપમેળે પાછું ખેંચાઈ આવે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t3_text_in_text_boxes.jpg",
                imageCaption = LocalizedText(
                    "Text Box tools showing Text Direction, Vertical Alignment, and Linked Box story flow",
                    "टेक्स्ट बॉक्स टूल: टेक्स्ट डायरेक्शन, लंबवत संरेखण और लिंक्ड बॉक्स प्रवाह",
                    "Text Box ટૂલ્સ જેમાં Text Direction, Vertical Alignment અને Linked Boxes દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Add and Modify Text in Shapes", "2. आकृतियों (Shapes) के अंदर टेक्स्ट जोड़ना", "2. શેપ્સની અંદર લખાણ લખવું"),
                content = LocalizedText(
                    "In modern Word, simply select any shape and begin typing on the keyboard immediately—text embeds directly inside the shape center. Alternatively, right-click the shape and choose 'Add Text' or 'Edit Text'. The shape boundary acts as a container: Text wraps automatically at borders. Open Format Shape > Text Options > Textbox to configure internal left/right/top/bottom margins, or check 'Resize shape to fit text'.",
                    "आकृति चुनें और सीधे कीबोर्ड से टाइप करना शुरू करें—टेक्स्ट स्वतः आकृति के केंद्र में आ जाता है। या राइट-क्लिक करके 'Add Text' चुनें। टेक्स्ट विकल्पों में आंतरिक मार्जिन सेट करें या 'Resize shape to fit text' चेक करें ताकि टेक्स्ट के साथ आकृति बढ़े।",
                    "શેપ સિલેક્ટ કરી સીધું કીબોર્ડથી ટાઈપ કરવાનું શરૂ કરો - લખાણ આપોઆપ શેપની વચ્ચે આવી જશે. અથવા રાઇટ-ક્લિક કરી 'Add Text' આપો. Format Shape માંથી અંદરનું માર્જિન સેટ કરી શકાય છે અથવા લખાણ વધવા સાથે શેપ મોટો થાય તેવું કરી શકાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Text automatically rotates if the shape's rotation handle is turned.", "आकृति घुमाने पर उसके अंदर का टेक्स्ट भी साथ में घूमता है।", "શેપને ફેરવતાં અંદરનું લખાણ પણ તેની સાથે જ ફરે છે."),
                    LocalizedText("Enabling 'Resize shape to fit text' expands shape automatically as more words are typed.", "'Resize shape to fit text' अधिक शब्द टाइप करने पर आकृति को बड़ा करता है।", "Resize shape to fit text થી લખાણ વધતાં શેપ આપોઆપ મોટો થઈ જાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t3_text_inside_shapes.jpg",
                imageCaption = LocalizedText(
                    "Typing text directly inside geometric shapes with auto-wrapping and internal margin controls",
                    "आकृतियों के अंदर ऑटो-रैपिंग और आंतरिक मार्जिन के साथ सीधे टेक्स्ट टाइप करना",
                    "શેપ્સની અંદર સીધું લખાણ ટાઈપ કરવું, ઓટો-રેપિંગ અને ઇન્ટરનલ માર્જિન કંટ્રોલ"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Add and Modify SmartArt Graphic Content", "3. स्मार्टआर्ट ग्राफिक सामग्री को संपादित करना", "3. સ્માર્ટઆર્ટમાં લખાણ એડિટ કરવું"),
                content = LocalizedText(
                    "While text can be typed directly into SmartArt shape boxes, the fastest professional method is using the synced 'Text Pane' (click the small chevron arrow on the left border of the SmartArt frame, or click 'Text Pane' on the SmartArt Design tab). The Text Pane presents a hierarchical bullet outline: Typing a bullet updates the corresponding shape node; pressing ENTER generates a new node box; pressing TAB creates an indented sub-node.",
                    "स्मार्टआर्ट के बाएं किनारे पर छोटे तीर પર क्लिक करके 'Text Pane' खोलें। यह आउटलाइन सूची दिखाता है: यहां टाइप करने से बॉक्स अपडेट होते हैं; ENTER दबाने से नया बॉक्स बनता है; TAB दबाने से उप-बॉक्स बनता है। फ़ॉन्ट आकार स्वतः संतुलित होता है।",
                    "SmartArt ના ડાબા કિનારે આવેલા નાના એરો પર ક્લિક કરી Text Pane ખોલો. આ આઉટલાઇન લિસ્ટ છે: અહીં લખાણ લખતાં જ બોક્સમાં દેખાય છે; ENTER દબાવતાં નવું બોક્સ ઉમેરાય છે; TAB દબાવતાં પેટા-બોક્સ બને છે. ફોન્ટ આપોઆપ સેટ થાય છે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Text Pane eliminates clicking tiny individual shape boxes on complex diagrams.", "टेक्स्ट पेन जटिल आरेखों में अलग-अलग छोटे बॉक्स पर क्लिक करने की परेशानी हटाता है।", "Text Pane થી નાના-નાના બોક્સમાં ક્લિક કર્યા વગર સળંગ સ્પીડમાં ટાઇપિંગ કરી શકાય છે."),
                    LocalizedText("Promote and Demote buttons on the ribbon shift structural hierarchy instantly.", "रिबन पर प्रमोट और डिमोट बटन पदानुक्रम को तुरंत बदलते हैं।", "Promote અને Demote બટનથી લિસ્ટના લેવલ તરત બદલાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t3_text_in_smartart.jpg",
                imageCaption = LocalizedText(
                    "Editing SmartArt hierarchy and content using the synchronized Text Pane outline drawer",
                    "सिंक्रनाइज़ किए गए टेक्स्ट पेन आउटलाइन से स्मार्टआर्ट सामग्री और पदानुक्रम को संपादित करना",
                    "સિંક કરેલા Text Pane વડે સ્માર્ટઆર્ટનું લખાણ અને હાયરાર્કી એડિટ કરવાનું પ્રદર્શન"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Add Text to Shape", "आकृति में टेक्स्ट जोड़ें", "શેપમાં લખાણ લખો"), LocalizedText("Insert a Rounded Rectangle shape. Click it and type 'Central Processing Unit (CPU)'. Set font to Bold, 14pt.", "राउंडेड रेक्टेंगल डालें, उस पर क्लिक करके 'CPU' टाइप करें।", "Rounded Rectangle શેપ ઉમેરી તેમાં 'CPU' ટાઈપ કરી બોલ્ડ ૧૪pt કરો.")),
            PracticalProcedureStep(2, LocalizedText("Change Text Direction", "टेक्स्ट दिशा बदलें", "લખાણની દિશા બદલો"), LocalizedText("Insert a narrow Text Box on the left margin. Go to Shape Format > Text Direction > select 'Rotate all text 90°'. Observe vertical text.", "मार्जिन में टेक्स्ट बॉक्स डालें, Text Direction > 90° चुनें।", "ડાબી બાજુ ટેક્સ્ટ બોક્સ મૂકી Text Direction માં ૯૦° વર્ટિકલ કરો.")),
            PracticalProcedureStep(3, LocalizedText("Link Two Text Boxes", "दो टेक्स्ट बॉक्स लिंक करें", "બે ટેક્સ્ટ બોક્સ લિંક કરો"), LocalizedText("Draw Text Box 1 and Text Box 2. Select Box 1, click Shape Format > Create Link, and click Box 2. Paste long paragraph into Box 1 and observe overflow into Box 2.", "दो टेक्स्ट बॉक्स बनाएं, बॉक्स 1 से Create Link चुनकर बॉक्स 2 पर क्लिक करें। टेक्स्ट प्रवाह देखें।", "બે ટેક્સ્ટ બોક્સ બનાવી બોક્સ ૧ માંથી Create Link આપી બોક્સ ૨ પર ક્લિક કરો. લખાણ આપોઆપ બોક્સ ૨ માં જશે.")),
            PracticalProcedureStep(4, LocalizedText("Populate SmartArt via Text Pane", "टेक्स्ट पेन से स्मार्टआर्ट भरें", "Text Pane થી સ્માર્ટઆર્ટ ભરો"), LocalizedText("Insert a Hierarchy Organization Chart. Open Text Pane. Type 'Principal', press Enter, press Tab, type 'HOD COPA', press Enter, type 'Instructor'.", "Hierarchy चार्ट डालें, टेक्स्ट पेन खोलें और पदानुक्रम टाइप करें।", "Hierarchy ચાર્ટ લઈ Text Pane માં ક્રમશઃ હોદ્દાઓ ટાઈપ કરી ચાર્ટ બનાવો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch11/ch11_t3_graphic_text_summary.jpg",
        imageCaption = LocalizedText(
            "Graphic Text Summary: Linked Text Boxes, Vertical Text Direction, Shape Labels, and SmartArt Text Pane",
            "ग्राफिक टेक्स्ट सारांश: लिंक्ड टेक्स्ट बॉक्स, लंबवत टेक्स्ट दिशा, आकृति लेबल और स्मार्टआर्ट टेक्स्ट पेन",
            "ગ્રાફિક ટેક્સ્ટ સારાંશ: લિંક્ડ ટેક્સ્ટ બોક્સ, વર્ટિકલ ટેક્સ્ટ દિશા, શેપ લેબલ્સ અને સ્માર્ટઆર્ટ Text Pane"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Graphic Text Properties Observation Log", "ग्राफिक टेक्स्ट गुण अवलोकन लॉग", "ગ્રાફિક ટેક્સ્ટ પ્રોપર્ટીઝ લોગ"),
            headers = listOf(
                LocalizedText("Container Type", "कंटेनर प्रकार", "કન્ટેનર પ્રકાર"),
                LocalizedText("Text Entry Method", "प्रविष्टि विधि", "લખાણ લખવાની રીત"),
                LocalizedText("Special Alignment Feature", "संरेखण सुविधा", "અલાઈનમેન્ટ ફીચર"),
                LocalizedText("Key DTP Capability", "मुख्य क्षमता", "મુખ્ય ક્ષમતા")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Text Box", "टेक्स्ट बॉक्स", "Text Box"),
                    LocalizedText("Direct typing", "सीधा टाइपिंग", "સીધું ટાઇપિંગ"),
                    LocalizedText("Rotate 90° / 270°", "लंबवत रोटेशन", "૯૦° / ૨૭૦° રોટેશન"),
                    LocalizedText("Create Link story flow between multiple boxes", "लिंक्ड बॉक्स प्रवाह", "બે બોક્સ વચ્ચે લખાણનો ઓટો ફ્લો")
                ),
                listOf(
                    LocalizedText("Shape", "आकृति", "Shape"),
                    LocalizedText("Click shape & type", "क्लिक करके टाइप करें", "ક્લિક કરી સીધું ટાઇપિંગ"),
                    LocalizedText("Center / Middle", "मध्य संरेखण", "સેન્ટર / મિડલ"),
                    LocalizedText("Resize shape to fit text automatically", "टेक्स्ट के अनुसार आकार", "લખાણ મુજબ શેપ આપોઆપ મોટો થાય")
                ),
                listOf(
                    LocalizedText("SmartArt", "स्मार्टआर्ट", "SmartArt"),
                    LocalizedText("Text Pane outline drawer", "टेक्स्ट पेन आउटलाइन", "Text Pane આઉટલાઇન"),
                    LocalizedText("Auto-fit font balancing", "ऑटो-फ़िट फ़ॉन्ट", "ઓટો-ફિટ ફોન્ટ બેલેન્સ"),
                    LocalizedText("Tab demotes level; Enter adds new node box", "Tab उप-स्तर बनाता है", "Tab થી પેટા-બોક્સ; Enter થી નવું બોક્સ")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("When linking text boxes, ensure Target Box 2 is completely empty; Word cannot link to a box that already contains text.", "टेक्स्ट बॉक्स लिंक करते समय लक्ष्य बॉक्स 2 खाली होना चाहिए।", "બે બોક્સ લિંક કરતી વખતે બીજું બોક્સ સાવ ખાલી હોવું જોઈએ; તેમાં પહેલેથી લખાણ હશે તો લિંક નહીં થાય."),
            LocalizedText("Do not manually reduce font size in SmartArt; the Text Pane balances node font scales automatically.", "स्मार्टआर्ट में मैन्युअल रूप से फ़ॉन्ट आकार न घटाएं; यह स्वतः संतुलित होता है।", "સ્માર્ટઆર્ટમાં જાતે ફોન્ટ નાના ન કરવા; Text Pane આપોઆપ ફોન્ટ બેલેન્સ કરી લે છે.")
        ),
        result = LocalizedText(
            "Successfully mastered managing text inside text boxes with direction and linking, typing inside geometric shapes with auto-fit margins, and structuring SmartArt hierarchies using the synced Text Pane.",
            "टेक्स्ट बॉक्स में टेक्स्ट डायरेक्शन और लिंकिंग, आकृतियों में टेक्स्ट टाइपिंग और टेक्स्ट पेन से स्मार्टआर्ट पदानुक्रम बनाने का अभ्यास पूर्ण हुआ।",
            "ટેક્સ્ટ બોક્સમાં લખાણ ફેરવવાની અને લિંક કરવાની, શેપ્સની અંદર સીધું લખવાની અને Text Pane વડે સ્માર્ટઆર્ટ ગોઠવવાની પ્રેક્ટિસ સફળતાપૂર્વક પૂર્ણ થઈ."
        ),
        importantPoints = listOf(
            LocalizedText("Create Link streams text from one text box to another like newspaper columns.", "Create Link अखबार के कॉलम की तरह टेक्स्ट को एक बॉक्स से दूसरे में बहाता है।", "Create Link ન્યૂઝપેપરની જેમ એક બોક્સમાંથી બીજા બોક્સમાં લખાણ લઈ જાય છે."),
            LocalizedText("Text Pane outline view provides the fastest way to populate complex SmartArt diagrams.", "टेक्स्ट पेन जटिल स्मार्टआर्ट आरेखों को भरने का सबसे तेज़ तरीका है।", "Text Pane સ્માર્ટઆર્ટ ભરવાની સૌથી ઝડપી અને ચોક્કસ રીત છે.")
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("How do you rotate text vertically (90 degrees) inside a text box?", "टेक्स्ट बॉक्स के अंदर टेक्स्ट को लंबवत (90 डिग्री) कैसे घुमाएं?", "ટેક્સ્ટ બોક્સમાં લખાણને ઊભું (૯૦ ડિગ્રી) કેવી રીતે ફેરવવું?"), LocalizedText("Select the text box > Shape Format tab > Text group > click 'Text Direction' > choose 'Rotate all text 90°'.", "Shape Format > Text Direction > Rotate all text 90° चुनें।", "Shape Format > Text Direction માંથી 'Rotate all text 90°' પસંદ કરો.")),
            PracticalVivaQuestion(2, LocalizedText("What is the function of 'Create Link' between two text boxes in Word?", "वर्ड में दो टेक्स्ट बॉक्स के बीच 'Create Link' का क्या कार्य है?", "બે ટેક્સ્ટ બોક્સ વચ્ચે 'Create Link' શું કામ કરે છે?"), LocalizedText("It connects the two boxes so that when Text Box 1 is completely filled, overflowing text automatically flows into Text Box 2.", "यह दोनों बॉक्स को जोड़ता है ताकि बॉक्स 1 भरने पर अतिरिक्त टेक्स्ट स्वतः बॉक्स 2 में चला जाए।", "તે બંને બોક્સને જોડે છે જેથી બોક્સ ૧ ભરાઈ જતાં વધારાનું લખાણ આપોઆપ બોક્સ ૨ માં વહી જાય.")),
            PracticalVivaQuestion(3, LocalizedText("How do you add a sub-level branch to an existing SmartArt node using the keyboard?", "कीबोर्ड का उपयोग करके स्मार्टआर्ट नोड में उप-शाखा कैसे जोड़ें?", "કીબોર્ડથી સ્માર્ટઆર્ટમાં પેટા-શાખા કેવી રીતે ઉમેરવી?"), LocalizedText("In the Text Pane, press ENTER to create a new item, then press TAB to demote it into a sub-level node.", "टेक्स्ट पेन में Enter दबाकर नई लाइन बनाएं, फिर Tab दबाकर उप-स्तर बनाएं।", "Text Pane માં Enter દબાવી નવી લાઈન લો અને પછી Tab દબાવી પેટા-શાખા બનાવો."))
        )
    )

    // =========================================================================
    // TOPIC 4: Modify Graphic Elements
    // =========================================================================
    private val topic4 = PracticalTopic(
        id = 4,
        topicNumber = "11.4",
        title = LocalizedText(
            "Modify Graphic Elements",
            "ग्राफिक तत्वों को संशोधित करना (Modify Graphic Elements)",
            "ગ્રાફિક તત્વોમાં ફેરફાર કરવો (Modify Graphic Elements)"
        ),
        shortDescription = LocalizedText(
            "Position objects using 9 preset page grid locations; apply text-wrapping layouts (In Line, Square, Tight, Through, Behind, In Front); add Alternative Text (Alt Text) for accessibility.",
            "9 पूर्व-निर्धारित ग्रिड स्थानों का उपयोग करके वस्तुओं को रखें; टेक्स्ट-रैपिंग लेआउट (स्क्वायर, टाइट, बिहाइंड, इन फ्रंट) लागू करें; पहुंच (Accessibility) के लिए वैकल्पिक टेक्स्ट (Alt Text) जोड़ें।",
            "૯ પ્રીસેટ પેજ ગ્રીડ પોઝિશન પર ઓબ્જેક્ટ મૂકો; ટેક્સ્ટ-રેપિંગ લેઆઉટ્સ (Square, Tight, Behind, In Front) આપો; ઍક્સેસિબિલિટી માટે Alternative Text (Alt Text) ઉમેરો."
        ),
        aim = LocalizedText(
            "To master positioning, text wrapping, and accessibility standards for visual graphic elements in Microsoft Word including grid coordinates, anchor locking, text-wrapping flow modes, and WCAG Alt Text.",
            "वर्ड में ग्राफिक तत्वों की स्थिति, टेक्स्ट रैपिंग और एक्सेसिबिलिटी मानकों (Alt Text) में महारत हासिल करना।",
            "વર્ડમાં ગ્રાફિક્સનું સ્થાન નક્કી કરવું, ટેક્સ્ટ રેપિંગ આપવું અને દિવ્યાંગ વિદ્યાર્થીઓ માટે Alt Text ઉમેરવાની પદ્ધતિઓ શીખવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Position graphics accurately using 9 preset page grid locations (Top Left to Bottom Right).", "9 पूर्व-निर्धारित ग्रिड स्थानों का उपयोग करके ग्राफिक्स को सही स्थिति में रखना।", "૯ પ્રીસેટ પેજ ગ્રીડ પોઝિશન્સ વડે ગ્રાફિક્સનું ચોક્કસ સ્થાન નક્કી કરવું."),
            LocalizedText("Lock anchors and set relative positioning to margins, pages, and paragraphs.", "एंकर लॉक करना और मार्जिन व पैराग्राफ के सापेक्ष स्थिति सेट करना।", "એન્કર લોક કરવું અને માર્જિન કે પેરેગ્રાફ મુજબ સ્થાન ફિક્સ કરવું."),
            LocalizedText("Apply and compare the 7 text wrapping layouts: In Line with Text, Square, Tight, Through, Top/Bottom, Behind, In Front.", "7 टेक्स्ट रैपिंग लेआउट (स्क्वायर, टाइट, बिहाइंड, इन फ्रंट आदि) लागू करना और तुलना करना।", "૭ ટેક્સ્ટ રેપિંગ લેઆઉટ્સ (Square, Tight, Behind, In Front વગેરે) લાગુ કરવા."),
            LocalizedText("Sculpt custom wrap contours around transparent irregular shapes using 'Edit Wrap Points'.", "'Edit Wrap Points' से पारदर्शी आकृतियों के चारों ओर कस्टम टेक्स्ट बहाव बनाना।", "Edit Wrap Points વડે અનિયમિત આકારની ફરતે લખાણનો પ્રવાહ ગોઠવવો."),
            LocalizedText("Add descriptive Alternative Text (Alt Text) in compliance with digital accessibility standards.", "डिजिटल एक्सेसिबिलिटी मानकों के अनुसार वर्णनात्मक ऑल्ट टेक्स्ट (Alt Text) जोड़ना।", "સ્ક્રીન રીડર માટે Alternative Text (Alt Text) ઉમેરવું.")
        ),
        requirements = listOf(
            LocalizedText("Computer with Microsoft Word installed", "वर्ड सॉफ्टवेयर युक्त कंप्यूटर", "Word સોફ્ટવેર સાથેનો કમ્પ્યુટર"),
            LocalizedText("A multi-paragraph document with embedded illustrations requiring layout wrapping", "चित्रों और पैराग्राफ वाला अभ्यास दस्तावेज़", "લખાણ અને ફોટા ધરાવતું પ્રેક્ટિસ ડોક્યુમેન્ટ")
        ),
        introduction = LocalizedText(
            "Inserting an image or graphic is incomplete without proper integration into document text. By default, Word treats pictures as 'In Line with Text' (like giant typed characters), creating awkward white gaps in paragraphs. Positioning tools lock images to precise grid locations, Text Wrapping modes (Square, Tight, Behind Text) let prose flow gracefully around visual subjects, and Alt Text ensures screen reader accessibility for visually impaired readers.",
            "चित्र डालने के बाद उसे टेक्स्ट के साथ सही ढंग से एकीकृत करना आवश्यक है। डिफ़ॉल्ट रूप से चित्र 'In Line with Text' होता है जिससे पैराग्राफ में खाली जगह बन जाती है। स्थिति और टेक्स्ट रैपिंग टूल (Square, Tight) टेक्स्ट को चित्रों के चारों ओर प्रवाहित करते हैं, और Alt Text एक्सेसिबिलिटी सुनिश्चित करता है।",
            "માત્ર ફોટો મૂકવાથી કામ પૂરું થતું નથી; તેને લખાણ સાથે સરસ રીતે ગોઠવવો પડે છે. ટેક્સ્ટ રેપિંગ (Square, Tight) થી લખાણ ફોટાની આજુબાજુ સુંદર રીતે વહે છે અને Alt Text થી અંધ કે ઓછું જોનારા વિદ્યાર્થીઓ સ્ક્રીન રીડર દ્વારા ફોટો સમજી શકે છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("1. Position Objects", "1. वस्तुओं की स्थिति (Position) निर्धारित करना", "1. ઓબ્જેક્ટનું સ્થાન (Position) નક્કી કરવું"),
                content = LocalizedText(
                    "Select a graphic or picture and go to Picture/Shape Format tab > Arrange group > Position. Word offers two main sections: 1. In Line with Text (moves along with surrounding text); 2. With Text Wrapping (9 Preset Grid Positions): Top Left, Top Center, Top Right, Middle Left, Middle Center, Middle Right, Bottom Left, Bottom Center, Bottom Right. Selecting a preset snaps the graphic to that exact page margin coordinate instantly.",
                    "Picture/Shape Format > Position पर जाएं। दो मुख्य विकल्प: 1. In Line with Text; 2. With Text Wrapping (9 ग्रिड स्थान): ऊपरी-बाएं, ऊपरी-मध्य, ऊपरी-दाएं, मध्य-बाएं, बिल्कुल केंद्र, मध्य-दाएं, निचले-बाएं, निचले-मध्य, निचले-दाएं। किसी प्रीसेट पर क्लिक करते ही चित्र तुरंत उस स्थान पर लॉक हो जाता है।",
                    "Picture/Shape Format > Position માં જાઓ. તેમાં બે ભાગ છે: ૧. In Line with Text; ૨. ૯ પ્રીસેટ પોઝિશન્સ: ઉપર-ડાબે, ઉપર-વચ્ચે, ઉપર-જમણે, સેન્ટર, નીચે-ડાબે, નીચે-જમણે વગેરે. ક્લિક કરતાં જ ફોટો પેજ પર તે ચોક્કસ જગ્યાએ લોક થઈ જશે."
                ),
                bulletPoints = listOf(
                    LocalizedText("Click 'More Layout Options...' to enter exact horizontal and vertical centimeter coordinates.", "'More Layout Options' से सटीक सेंटीमीटर या इंच दूरी दर्ज करें।", "More Layout Options માંથી ચોક્કસ સેન્ટીમીટર માપ આપીને ફોટો મૂકી શકાય છે."),
                    LocalizedText("Check 'Lock anchor' to ensure the object stays bound to a specific document section.", "'Lock anchor' चेक करने से चित्र उसी सेक्शन में बंधा रहता है।", "Lock anchor ટીક કરવાથી ઓબ્જેક્ટ જે તે સેક્શન સાથે કાયમ જોડાયેલો રહે છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t4_position_objects.jpg",
                imageCaption = LocalizedText(
                    "Position in Page menu showing 9 preset grid coordinates and anchor layout options",
                    "पोजीशन इन पेज मेनू: 9 पूर्व-निर्धारित ग्रिड निर्देशांक और एंकर लेआउट विकल्प",
                    "Position in Page મેનૂ જેમાં ૯ પ્રીસેટ ગ્રીડ પોઝિશન્સ અને એન્કર સેટિંગ્સ દર્શાવેલ છે"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("2. Wrap Text Around Objects", "2. वस्तुओं के चारों ओर टेक्स्ट लपेटना (Text Wrapping)", "2. ચિત્રની આજુબાજુ લખાણ ગોઠવવું (Wrap Text)"),
                content = LocalizedText(
                    "Click the small Layout Options icon floating beside any selected picture, or go to Format tab > Wrap Text. The 7 wrapping styles are: 1. In Line with Text (Default; behaves like a typed character); 2. Square (Text wraps around rectangular bounding frame); 3. Tight (Text contours closely along irregular transparent silhouettes); 4. Through (Text flows into interior transparent hollows); 5. Top and Bottom (Text ceases above and resumes beneath); 6. Behind Text (Watermark style); 7. In Front of Text (Floats over text).",
                    "चित्र के पास फ़्लोटिंग लेआउट आइकन पर क्लिक करें या Format > Wrap Text पर जाएं। 7 मुख्य शैलियाँ: 1. In Line with Text; 2. Square (चौकोर फ्रेम के चारों ओर); 3. Tight (चित्र की वास्तविक आकृति के चारों ओर); 4. Through (पारदर्शी छिद्रों के अंदर); 5. Top and Bottom (ऊपर और नीचे); 6. Behind Text (टेक्स्ट के पीछे); 7. In Front of Text (टेक्स्ट के ऊपर)।",
                    "ચિત્રની બાજુના Layout Options આઇકન પર ક્લિક કરો અથવા Format > Wrap Text માં જાઓ. ૭ મુખ્ય પ્રકારો: ૧. In Line with Text; ૨. Square (ચોરસ ફ્રેમની ફરતે); ૩. Tight (ચિત્રના વાંકાચૂંકા આકાર મુજબ); ૪. Through (અંદરના ખાલી ભાગમાં); ૫. Top and Bottom (ઉપર અને નીચે); ૬. Behind Text (પાછળ વોટરમાર્ક જેવું); ૭. In Front of Text (લખાણની ઉપર)."
                ),
                bulletPoints = listOf(
                    LocalizedText("Square and Tight are the most widely used wrapping styles in professional publishing.", "Square और Tight पेशेवर प्रकाशन में सबसे अधिक उपयोग की जाने वाली शैलियाँ हैं।", "Square અને Tight મેગેઝિન અને પુસ્તકોમાં સૌથી વધુ વપરાતી સ્ટાઇલ છે."),
                    LocalizedText("Click 'Edit Wrap Points' to drag red boundary handles and sculpt custom text margins.", "'Edit Wrap Points' से लाल बिंदुओं को खींचकर टेक्स्ट की दूरी को मनचाहा आकार दें।", "Edit Wrap Points વડે લાલ પોઇન્ટ્સ ખેંચીને લખાણનું અંતર મનપસંદ રીતે ગોઠવી શકાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t4_wrap_text_layouts.jpg",
                imageCaption = LocalizedText(
                    "Comparison of 7 text wrapping layouts (Square, Tight, Through, Top/Bottom, Behind, In Front)",
                    "7 टेक्स्ट रैपिंग लेआउट्स की तुलना (स्क्वायर, टाइट, थ्रू, टॉप/बॉटम, बिहाइंड, इन फ्रंट)",
                    "૭ ટેક્સ્ટ રેપિંગ લેઆઉટ્સની સરખામણી (Square, Tight, Through, Top/Bottom, Behind, In Front)"
                )
            ),
            PracticalExplanationSection(
                heading = LocalizedText("3. Add Alternative Text (Alt Text) for Accessibility", "3. एक्सेसिबिलिटी के लिए ऑल्ट टेक्स्ट (Alt Text) जोड़ना", "3. ઍક્સેસિબિલિટી માટે Alt Text ઉમેરવું"),
                content = LocalizedText(
                    "Digital accessibility is a mandatory requirement for government and educational documentation (WCAG 2.1). Screen reader software (NVDA, JAWS, Android TalkBack) cannot interpret images without written descriptions. To add Alt Text: Right-click any image or shape > select 'View Alt Text...'. In the Alt Text task pane, write 1-2 descriptive sentences explaining the content and purpose of the visual. If the graphic is purely cosmetic (e.g. decorative divider), check 'Mark as decorative'.",
                    "डिजिटल पहुंच (Accessibility) सरकारी और शैक्षिक दस्तावेज़ों के लिए अनिवार्य है। स्क्रीन रीडर सॉफ्टवेयर (जैसे TalkBack) चित्रों को बिना विवरण के नहीं पढ़ सकते। Alt Text जोड़ने के लिए: चित्र पर राइट-क्लिक करें > 'View Alt Text...' चुनें। टास्क पेन में 1-2 वर्णनात्मक वाक्य लिखें। यदि ग्राफिक केवल सजावटी है, तो 'Mark as decorative' चेक करें।",
                    "ડિજિટલ ઍક્સેસિબિલિટી એ સરકારી ડોક્યુમેન્ટ્સ માટે ફરજિયાત છે. દિવ્યાંગ વિદ્યાર્થીઓના સ્ક્રીન રીડર (TalkBack) ફોટોનું લખાણ વાંચી શકતા નથી. ફોટો પર રાઇટ-ક્લિક કરી 'View Alt Text...' પસંદ કરો. બોક્સમાં ૧-૨ વાક્યમાં ફોટાનું વર્ણન લખો. જો માત્ર ડેકોરેશન માટે લાઈન દોરેલી હોય તો 'Mark as decorative' ટીક કરી દો."
                ),
                bulletPoints = listOf(
                    LocalizedText("Alt Text enables visually impaired students to understand diagrams via speech synthesizer.", "ऑल्ट टेक्स्ट दृष्टिबाधित छात्रों को स्पीच सिंथेसाइज़र के माध्यम से आरेख समझने में सक्षम बनाता है।", "Alt Text અંધ વિદ્યાર્થીઓને કમ્પ્યુટર અવાજ દ્વારા ચિત્ર સમજવામાં મદદ કરે છે."),
                    LocalizedText("Use Review tab > Check Accessibility to audit entire document for missing Alt Text.", "पूरे दस्तावेज़ में छूटे हुए Alt Text की जांच के लिए Review > Check Accessibility का उपयोग करें।", "Review > Check Accessibility થી આખા ડોક્યુમેન્ટમાં ક્યાંય Alt Text બાકી નથી ને તે ચેક થાય છે.")
                ),
                imageAssetPath = "file:///android_asset/practical/ch11/ch11_t4_add_alt_text_accessibility.jpg",
                imageCaption = LocalizedText(
                    "Alt Text task pane describing image contents for screen readers and digital accessibility",
                    "ऑल्ट टेक्स्ट टास्क पेन: स्क्रीन रीडर्स और डिजिटल एक्सेसिबिलिटी के लिए चित्र विवरण",
                    "Alt Text ટાસ્ક પેન જેમાં સ્ક્રીન રીડર્સ માટે ચિત્રનું વર્ણન લખેલું દર્શાવેલ છે"
                )
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Set Preset Grid Position", "प्रीसेट ग्रिड स्थिति सेट करें", "પ્રીસેટ ગ્રીડ પોઝિશન આપો"), LocalizedText("Insert a picture. Go to Picture Format > Position > select 'Position in Top Right with Square Text Wrapping'. Confirm image locks to margin.", "चित्र चुनें, Picture Format > Position > Top Right with Square Wrapping चुनें।", "ફોટો સિલેક્ટ કરી Position માંથી 'Top Right with Square Text Wrapping' આપી ટોચ પર જમણે લોક કરો.")),
            PracticalProcedureStep(2, LocalizedText("Apply Tight Text Wrapping", "टाइट टेक्स्ट रैपिंग लगाएं", "Tight Text Wrapping આપો"), LocalizedText("Insert a circular shape. Click Layout Options > select 'Tight'. Observe paragraph text contour snugly around circular border.", "गोल आकृति डालें, Layout Options > 'Tight' चुनें और टेक्स्ट को किनारे के चारों ओर बहते हुए देखें।", "ગોળ શેપ મૂકી Layout Options માંથી 'Tight' સિલેક્ટ કરો; લખાણ ગોળ આકારની ફરતે વહેશે.")),
            PracticalProcedureStep(3, LocalizedText("Send Graphic Behind Text", "ग्राफिक को टेक्स्ट के पीछे भेजें", "ચિત્રને લખાણની પાછળ મૂકો"), LocalizedText("Insert a pale watermarked logo shape. Set Wrap Text to 'Behind Text'. Verify document text remains fully readable on top of graphic.", "Shape डालें, Wrap Text को 'Behind Text' सेट करें और टेक्स्ट को इसके ऊपर पढ़ते हुए देखें।", "વોટરમાર્ક શેપ મૂકી Wrap Text માં 'Behind Text' આપો જેથી લખાણ તેની ઉપર દેખાય.")),
            PracticalProcedureStep(4, LocalizedText("Add Accessible Alt Text", "एक्सेसिबल ऑल्ट टेक्स्ट जोड़ें", "Accessible Alt Text ઉમેરો"), LocalizedText("Right-click a technical diagram > select 'View Alt Text...'. In task pane, type 'Block diagram of Computer CPU, ALU, and Memory Units'. Close pane.", "आरेख पर राइट-क्लिक करें > View Alt Text > विवरण टाइप करें और पेन बंद करें।", "ડાયાગ્રામ પર રાઇટ-ક્લિક કરી View Alt Text માં 'Block diagram of Computer CPU' લખી પેન બંધ કરો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch11/ch11_t4_modify_graphics_summary.jpg",
        imageCaption = LocalizedText(
            "Modify Graphics Summary: 9-Point Page Position Grid, 7 Text Wrapping Modes, and WCAG Alt Text",
            "ग्राफिक संशोधन सारांश: 9-बिंदु पेज पोजीशन ग्रिड, 7 टेक्स्ट रैपिंग मोड और WCAG ऑल्ट टेक्स्ट",
            "ગ્રાફિક્સ મોડિફિકેશન સારાંશ: ૯-પોઇન્ટ પેજ પોઝિશન ગ્રીડ, ૭ ટેક્સ્ટ રેપિંગ મોડ્સ અને WCAG Alt Text"
        ),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Text Wrapping & Layout Observation Log", "टेक्स्ट रैपिंग और लेआउट अवलोकन लॉग", "ટેક્સ્ટ રેપિંગ અને લેઆઉટ અવલોકન લોગ"),
            headers = listOf(
                LocalizedText("Wrapping Mode", "रैपिंग मोड", "રેપિંગ મોડ"),
                LocalizedText("Text Behavior Around Graphic", "टेक्स्ट व्यवहार", "લખાણનું વર્તન"),
                LocalizedText("Page Movability", "स्थानांतरण क्षमता", "ખસેડવાની ક્ષમતા"),
                LocalizedText("Recommended Publishing Use", "उपयोग", "ઉપયોગ")
            ),
            rows = listOf(
                listOf(
                    LocalizedText("Square", "Square", "Square"),
                    LocalizedText("Flows around rectangular bounding frame", "चौकोर फ्रेम के चारों ओर", "ચોરસ ફ્રેમની ચારે બાજુ લખાણ વહે છે"),
                    LocalizedText("Free floating to any margin/coordinate", "स्वतंत्र रूप से गतिशील", "પેજ પર ગમે ત્યાં ફ્રી મુવમેન્ટ"),
                    LocalizedText("Standard articles and textbooks", "मानक लेख और पाठ्यपुस्तकें", "લેખો અને પાઠ્યપુસ્તકો માટે સ્ટાન્ડર્ડ")
                ),
                listOf(
                    LocalizedText("Behind Text", "Behind Text", "Behind Text"),
                    LocalizedText("Text types directly on top of the image", "टेक्स्ट चित्र के ऊपर रहता है", "લખાણ સીધું ફોટાની ઉપર છપાય છે"),
                    LocalizedText("Free floating background layer", "बैकग्राउंड लेयर", "બેકગ્રાઉન્ડ લેયરમાં મુવમેન્ટ"),
                    LocalizedText("Watermarks, faded organizational crests", "वॉटरमार्क, लोगो", "વોટરમાર્ક અને ઝાંખા લોગો માટે")
                ),
                listOf(
                    LocalizedText("Top and Bottom", "Top and Bottom", "Top and Bottom"),
                    LocalizedText("Text stops above and resumes below image", "ऊपर और नीचे रहता है", "લખાણ ઉપર અને નીચે રહે છે; બાજુમાં નહીં"),
                    LocalizedText("Floats centered horizontally", "केंद्रित स्थिति", "વચ્ચે સેન્ટરમાં મુવમેન્ટ"),
                    LocalizedText("Wide banners and multi-column tables", "चौड़े बैनर", "પહોળા બેનર્સ અને ટેકનિકલ ચાર્ટ્સ માટે")
                )
            )
        ),
        precautions = listOf(
            LocalizedText("Never use 'Behind Text' with dark photographs, as document text becomes completely unreadable.", "गहरे चित्रों पर 'Behind Text' न लगाएं क्योंकि टेक्स्ट पढ़ना असंभव हो जाता है।", "ઘાટા ફોટા પર Behind Text ન રાખવું કારણ કે લખાણ વાંચવું અશક્ય બની જશે."),
            LocalizedText("Always audit documents using Review > Check Accessibility before exporting to PDF.", "PDF निर्यात करने से पहले हमेशा Check Accessibility से दस्तावेज़ की जांच करें।", "પીડીએફ બનાવતાં પહેલાં Check Accessibility થી ચકાસણી કરી લેવી.")
        ),
        result = LocalizedText(
            "Successfully mastered positioning graphics using 9 preset grid locations, applying 7 distinct text wrapping modes, sculpting custom wrap contours with Edit Wrap Points, and adding WCAG-compliant Alt Text descriptions for screen reader accessibility.",
            "9 ग्रिड स्थानों पर ग्राफिक्स रखने, 7 टेक्स्ट रैपिंग मोड लागू करने, एडिट रैप पॉइंट्स का उपयोग करने और स्क्रीन रीडर्स के लिए ऑल्ट टेक्स्ट जोड़ने का अभ्यास पूर्ण हुआ।",
            "૯ ગ્રીડ સ્થાનો પર ઓબ્જેક્ટ મૂકવાની, ૭ ટેક્સ્ટ રેપિંગ મોડ્સ લાગુ કરવાની, Edit Wrap Points થી કસ્ટમ રેપિંગ કરવાની અને Alt Text ઉમેરવાની પ્રેક્ટિસ સફળતાપૂર્વક પૂર્ણ થઈ."
        ),
        importantPoints = listOf(
            LocalizedText("Square and Tight text wrapping allow text to flow gracefully around graphics.", "Square और Tight रैपिंग टेक्स्ट को चित्रों के चारों ओर सुरुचिपूर्ण ढंग से बहने देती है।", "Square અને Tight રેપિંગથી લખાણ ફોટાની આજુબાજુ સુંદર રીતે ગોઠવાય છે."),
            LocalizedText("Alternative Text (Alt Text) is a mandatory accessibility feature for government IT reports.", "सरकारी आईटी रिपोर्टों के लिए ऑल्ट टेक्स्ट एक अनिवार्य एक्सेसिबिलिटी सुविधा है।", "Alt Text સરકારી અને શૈક્ષણિક રિપોર્ટ્સ માટે ફરજિયાત ઍક્સેસિબિલિટી ફીચર છે.")
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the default text wrapping style applied when a picture is first inserted into Word?", "वर्ड में पहली बार चित्र डालने पर डिफ़ॉल्ट रूप से कौन सी टेक्स्ट रैपिंग लागू होती है?", "વર્ડમાં નવો ફોટો ઉમેરતાં ડિફોલ્ટ રીતે કઈ ટેક્સ્ટ રેપિંગ સ્ટાઇલ લાગે છે?"), LocalizedText("'In Line with Text' is the default wrapping mode, treating the picture like a single character of text.", "'In Line with Text' डिफ़ॉल्ट मोड है जो चित्र को एक अक्षर की तरह मानता है।", "'In Line with Text' ડિફોલ્ટ મોડ છે જે ફોટાને લખાણના એક અક્ષરની જેમ ગણે છે.")),
            PracticalVivaQuestion(2, LocalizedText("What is the purpose of Alternative Text (Alt Text) on an image?", "चित्र पर ऑल्ट टेक्स्ट (Alt Text) का क्या उद्देश्य है?", "ચિત્ર પર Alternative Text (Alt Text) આપવાનો હેતુ શો છે?"), LocalizedText("It provides a written text description read aloud by screen reader software for visually impaired users.", "यह दृष्टिबाधित उपयोगकर्ताओं के लिए स्क्रीन रीडर द्वारा जोर से पढ़े जाने वाला विवरण प्रदान करता है।", "તે અંધ કે ઓછું જોનારા દિવ્યાંગ વિદ્યાર્થીઓ માટે સ્ક્રીન રીડર દ્વારા બોલીને સંભળાવવામાં આવતું વર્ણન છે.")),
            PracticalVivaQuestion(3, LocalizedText("How many preset grid positions are available under the 'Position' dropdown menu?", "'Position' मेनू में कितने पूर्व-निर्धारित ग्रिड स्थान उपलब्ध हैं?", "Position મેનૂમાં કેટલી પ્રીસેટ ગ્રીડ પોઝિશન્સ આપેલી છે?"), LocalizedText("There are 9 preset grid positions (3 horizontal columns: Left, Center, Right across 3 vertical rows: Top, Middle, Bottom).", "9 पूर्व-निर्धारित स्थितियाँ हैं (शीर्ष, मध्य और नीचे के लिए बाएं, केंद्र और दाएं)।", "૯ પ્રીસેટ ગ્રીડ પોઝિશન્સ છે (ટોપ, મિડલ અને બોટમ માટે ડાબે, વચ્ચે અને જમણે)."))
        )
    )
}
