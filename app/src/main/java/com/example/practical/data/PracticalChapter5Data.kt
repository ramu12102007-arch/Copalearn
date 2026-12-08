package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter5Data {

    fun getTopics(): List<PracticalTopic> = listOf(
        // Topic 1
        PracticalTopic(
            id = 1,
            topicNumber = "5.1",
            title = LocalizedText(
                "Use basic DOS commands for directory listing",
                "डायरेक्टरी लिस्टिंग के लिए बुनियादी डॉस (DOS) कमांड",
                "ડિરેક્ટરી લિસ્ટિંગ માટે મૂળભૂત ડોસ (DOS) કમાન્ડ્સ"
            ),
            shortDescription = LocalizedText(
                "Launch cmd.exe, navigate directory tree (DIR, CD, CLS, VER, VOL, HELP, TREE), and use switches (/P, /W, /S).",
                "cmd.exe खोलें, डायरेक्टरी नेविगेट करें (DIR, CD, CLS, VER, TREE) और स्विच (/P, /W) का उपयोग करें।",
                "cmd.exe ખોલો, ડિરેક્ટરી લિસ્ટ જુઓ (DIR, CD, CLS, VER, TREE) અને સ્વિચ (/P, /W) વાપરો."
            ),
            aim = LocalizedText(
                "To practice command-line fundamentals using Windows Command Prompt (cmd.exe), execute internal directory navigation commands, and inspect directory trees.",
                "विंडोज़ कमांड प्रॉम्प्ट (cmd.exe) का उपयोग करके कमांड-लाइन मूल सिद्धांतों का अभ्यास करना और डायरेक्टरी ट्री का निरीक्षण करना।",
                "વિન્ડોઝ કમાન્ડ પ્રોમ્પ્ટ (cmd.exe) દ્વારા ડિરેક્ટરી લિસ્ટિંગ અને નેવિગેશન કમાન્ડ્સ શીખવા."
            ),
            learningObjectives = listOf(
                LocalizedText("Differentiate Internal commands (resident in command.com / cmd.exe) and External commands.", "आंतरिक और बाहरी कमांड में अंतर समझें।", "ઇન્ટરનલ અને એક્સટર્નલ કમાન્ડ વચ્ચેનો તફાવત સમજો."),
                LocalizedText("Use DIR switches: DIR /P (pause page-by-page), DIR /W (wide view), DIR /O (sorted order).", "DIR स्विच का उपयोग करें: DIR /P, DIR /W, DIR /O।", "DIR સ્વિચ વાપરો: DIR /P, DIR /W, DIR /O."),
                LocalizedText("Navigate folder paths using CD, CD .., and CD \\.", "CD, CD .. और CD \\ का उपयोग करके फ़ोल्डर नेविगेट करें।", "CD, CD .. અને CD \\ દ્વારા ફોલ્ડર નેવિગેટ કરો.")
            ),
            requirements = listOf(
                LocalizedText("Windows PC with Command Prompt (cmd.exe)", "कमांड प्रॉम्प्ट युक्त विंडोज़ पीसी", "વિન્ડોઝ કમાન્ડ પ્રોમ્પ્ટ ધરાવતું કમ્પ્યુટર")
            ),
            introduction = LocalizedText(
                "MS-DOS (Microsoft Disk Operating System) was the primary operating system before graphical Windows. Today, the Windows Command Prompt (cmd.exe) retains full compatibility with MS-DOS commands for rapid administration and script automation.",
                "MS-DOS ग्राफिकल विंडोज़ से पहले का मुख्य ऑपरेटिंग सिस्टम था। आज विंडोज़ कमांड प्रॉम्प्ट (cmd.exe) स्वचालन के लिए डॉस कमांड के साथ पूर्ण संगतता रखता है।",
                "ગ્રાફિકલ વિન્ડોઝ પહેલાં MS-DOS મુખ્ય ઓપરેટિંગ સિસ્ટમ હતી. આજે પણ cmd.exe માં તમામ ડોસ કમાન્ડ્સ સપોર્ટ થાય છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Internal Directory Commands", "आंतरिक डायरेक्टरी कमांड", "મૂળભૂત ડિરેક્ટરી કમાન્ડ્સ"),
                    content = LocalizedText(
                        "• DIR: Displays list of files and subdirectories.\n• DIR /P: Pauses after each screen of information.\n• DIR /W: Displays wide format listing with 5 columns.\n• CD (ChDir): Changes the current directory (e.g. CD COPA).\n• CD ..: Moves up one parent level in the directory hierarchy.\n• CD \\: Moves directly to the root of the active drive.\n• CLS: Clears the terminal screen buffer.\n• VER: Displays the installed Windows / DOS version.\n• TREE: Graphically displays the folder structure of a drive or path.",
                        "• DIR: फ़ाइलों और सब-डायरेक्टरी की सूची दिखाता है।\n• DIR /P: स्क्रीन भरने पर रुकता है।\n• DIR /W: 5 कॉलम में चौड़ा दृश्य दिखाता है।\n• CD: वर्तमान डायरेक्टरी बदलता है (जैसे CD COPA)।\n• CD ..: मूल पैरेंट फ़ोल्डर में एक स्तर ऊपर जाता है।\n• CD \\: रूट ड्राइव पर सीधे जाता है।\n• CLS: स्क्रीन साफ करता है।\n• VER: संस्करण प्रदर्शित करता है।\n• TREE: ग्राफिकल फ़ोल्डर ट्री दिखाता है।",
                        "• DIR: ફાઇલો અને ફોલ્ડર્સની યાદી બતાવે છે.\n• DIR /P: એક-એક પેજ અટકાવીને બતાવે છે.\n• DIR /W: પહોળા ફોર્મેટમાં બતાવે છે.\n• CD: ડિરેક્ટરી બદલે છે.\n• CD ..: એક લેવલ પાછળ જાય છે.\n• CD \\: સીધું રૂટ ડિરેક્ટરીમાં જાય છે.\n• CLS: સ્ક્રીન સાફ કરે છે.\n• VER: વર્ઝન બતાવે છે.\n• TREE: ફોલ્ડરનું વૃક્ષ માળખું બતાવે છે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch5/ch5_t1_dos_dir.jpg",
                    imageCaption = LocalizedText("DOS Command Prompt: DIR, DIR /W, VER & Directory Listing Output", "डॉस कमांड प्रॉम्प्ट: DIR, DIR /W, VER और डायरेक्टरी लिस्टिंग आउटपुट", "ડોસ કમાન્ડ પ્રોમ્પ્ટ: DIR, DIR /W, VER અને ડિરેક્ટરી લિસ્ટિંગ આઉટપુટ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Open Command Prompt", "कमांड प्रॉम्प्ट खोलें", "કમાન્ડ પ્રોમ્પ્ટ ખોલો"), LocalizedText("Press Win + R, type 'cmd', and press Enter to launch command interpreter.", "Win + R दबाएँ, 'cmd' टाइप करें और एंटर दबाएँ।", "Win + R માં cmd લખી એન્ટર કરો.")),
                PracticalProcedureStep(2, LocalizedText("Check OS Version & Clear", "ओएस संस्करण जाँचें और साफ करें", "વર્ઝન જુઓ અને સ્ક્રીન ક્લિયર કરો"), LocalizedText("Type 'VER' and press Enter to view OS build. Then type 'CLS' and press Enter to clear the screen.", "'VER' टाइप करें। फिर स्क्रीन साफ करने के लिए 'CLS' टाइप करें।", "VER ટાઇપ કરી વર્ઝન જુઓ, પછી CLS લખી સ્ક્રીન ક્લિયર કરો.")),
                PracticalProcedureStep(3, LocalizedText("List Files with Switches", "स्विच के साथ फ़ाइलें सूचीबद्ध करें", "સ્વિચ સાથે ફાઇલો જુઓ"), LocalizedText("Type 'DIR' to inspect directory contents. Then type 'DIR /W' and 'DIR /P' to observe output variations.", "'DIR' टाइप करें। फिर 'DIR /W' और 'DIR /P' चलाकर अंतर देखें।", "DIR, DIR /W અને DIR /P કમાન્ડ્સ રન કરી આઉટપુટ જુઓ.")),
                PracticalProcedureStep(4, LocalizedText("Navigate Directory Tree", "डायरेक्टरी ट्री नेविगेट करें", "ડિરેક્ટરી નેવિગેટ કરો"), LocalizedText("Type 'CD ..' to ascend to parent folder. Type 'CD \\' to jump to root (C:\\). Type 'TREE' to see graphical branches.", "'CD ..' और 'CD \\' चलाकर नेविगेशन का अभ्यास करें। 'TREE' चलाएँ।", "CD .. અને CD \\ ચલાવો, પછી TREE કમાન્ડથી માળખું જુઓ."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch5/ch5_t1_dos_wildcards_tree.jpg",
            imageCaption = LocalizedText("DOS Wildcards (*, ?), TREE Graphical Folder Structure & CD Navigation", "डॉस वाइल्डकार्ड (*, ?), TREE फ़ोल्डर संरचना और CD नेविगेशन", "ડોસ વાઇલ્ડકાર્ડ્સ (*, ?), TREE ફોલ્ડર માળખું અને CD નેવિગેશન"),
            observationTable = PracticalObservationTable(
                title = LocalizedText("DOS Navigation Command Observations", "डॉस नेविगेशन कमांड अवलोकन", "ડોસ નેવિગેશન કમાન્ડ અવલોકન"),
                headers = listOf(
                    LocalizedText("Command", "कमांड", "કમાન્ડ"),
                    LocalizedText("Function / Purpose", "कार्य / उद्देश्य", "કાર્ય / હેતુ"),
                    LocalizedText("Output Result", "परिणाम", "પરિણામ")
                ),
                rows = listOf(
                    listOf(LocalizedText("DIR /P", "DIR /P", "DIR /P"), LocalizedText("Page-by-page screen pause", "पेज-दर-पेज स्क्रीन रोक", "એક-એક પેજ પોઝ"), LocalizedText("Press any key to continue...", "जारी रखने के लिए कोई कुंजी दबाएं...", "Press any key to continue...")),
                    listOf(LocalizedText("CD ..", "CD ..", "CD .."), LocalizedText("Go up one directory level", "एक स्तर ऊपर जाएँ", "એક લેવલ પાછળ"), LocalizedText("Prompt prompt shifts to parent folder", "प्रॉम्प्ट पैरेंट फ़ोल्डर में बदलता है", "પ્રોમ્પ્ટ પેરેન્ટ ફોલ્ડરમાં જાય છે")),
                    listOf(LocalizedText("CLS", "CLS", "CLS"), LocalizedText("Clear terminal buffer", "स्क्रीन साफ करें", "સ્ક્રીન સાફ કરવી"), LocalizedText("Terminal screen wiped clean", "स्क्रीन साफ हो गई", "સ્ક્રીન ચોખ્ખી થઈ ગઈ"))
                )
            ),
            precautions = listOf(
                LocalizedText("Case sensitivity: DOS commands in Windows are case-insensitive (e.g. dir is identical to DIR).", "डॉस कमांड केस-असंवेदनशील हैं (dir और DIR समान हैं)।", "ડોસ કમાન્ડ્સમાં કેપિટલ કે સ્મોલ અક્ષરોથી કોઈ ફેર પડતો નથી.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Use 'HELP <command>' or '<command> /?' to view available command switches.", "कमांड स्विच देखने के लिए 'HELP <command>' या '/?' का उपयोग करें।", "કોઈપણ કમાન્ડની મદદ માટે /? અથવા HELP વાપરો."),
                    LocalizedText("Do not close cmd by terminating with Task Manager; use the standard 'exit' command.", "cmd को बंद करने के लिए टास्क मैनेजर का उपयोग न करें; 'exit' टाइप करें।", "કમાન્ડ પ્રોમ્પ્ટ બંધ કરવા 'exit' કમાન્ડ વાપરો.")
                )
            ),
            result = LocalizedText(
                "Successfully executed basic DOS directory listing commands, switches, and navigation controls in Command Prompt.",
                "कमांड प्रॉम्प्ट में बुनियादी डॉस डायरेक्टरी लिस्टिंग कमांड और नेविगेशन नियंत्रण का सफलतापूर्वक अभ्यास किया गया।",
                "કમાન્ડ પ્રોમ્પ્ટમાં મૂળભૂત ડિરેક્ટરી લિસ્ટિંગ અને નેવિગેશન કમાન્ડ્સનો સફળતાપૂર્વક અભ્યાસ પૂર્ણ થયો."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the difference between Internal and External DOS commands?", "आंतरिक और बाहरी डॉस कमांड में क्या अंतर है?", "ઇન્ટરનલ અને એક્સટર્નલ ડોસ કમાન્ડમાં શું તફાવત છે?"), LocalizedText("Internal commands (like DIR, CD, CLS) are built into cmd.exe memory; External commands (like FORMAT, DISKCOPY) exist as separate .exe files on disk.", "आंतरिक कमांड cmd.exe मेमोरी में अंतर्निहित हैं; बाहरी कमांड डिस्क पर अलग फ़ाइलें हैं।", "ઇન્ટરનલ કમાન્ડ્સ cmd.exe માં પહેલેથી હોય છે જ્યારે એક્સટર્નલ કમાન્ડ્સ અલગ ફાઇલ તરીકે હોય છે.")),
                PracticalVivaQuestion(2, LocalizedText("What does the command 'CD \\' do?", "'CD \\' कमांड क्या करता है?", "CD \\ કમાન્ડ શું કરે છે?"), LocalizedText("It instantly changes the current directory to the root directory of the current drive.", "यह तुरंत वर्तमान ड्राइव की रूट डायरेक्टरी पर ले जाता है।", "તે સીધું ડ્રાઇવની રૂટ ડિરેક્ટરી (C:\\) માં લઈ જાય છે."))
            ),
            importantPoints = listOf(
                LocalizedText("DIR /A shows hidden and system files that are normally invisible.", "DIR /A छिपी हुई और सिस्टम फ़ाइलें दिखाता है।", "DIR /A છુપાયેલી (Hidden) ફાઇલો પણ દર્શાવે છે."),
                LocalizedText("Tab completion auto-completes long folder names when typing in cmd.", "Tab कुंजी फ़ोल्डर नामों को स्वचालित रूप से पूरा करती है।", "Tab કી દબાવવાથી ફોલ્ડરનું નામ આપમેળે પૂરું થાય છે.")
            )
        ),

        // Topic 2: Manage files & folders using DOS commands
        PracticalTopic(
            id = 2,
            topicNumber = "5.2",
            title = LocalizedText(
                "Manage files and folders using DOS commands",
                "डॉस कमांड का उपयोग करके फ़ाइलों और फ़ोल्डरों का प्रबंधन",
                "ડોસ કમાન્ડ્સ વડે ફાઇલો અને ફોલ્ડર્સનું સંચાલન કરવું"
            ),
            shortDescription = LocalizedText(
                "Create folders (MD/MKDIR), remove folders (RD/RMDIR), create files (COPY CON), copy (COPY), move (MOVE), rename (REN), delete (DEL), and manage attributes (ATTRIB).",
                "फ़ोल्डर बनाएँ (MD), हटाएँ (RD), फ़ाइल बनाएँ (COPY CON), कॉपी, मूव, रीनेम और गुण (ATTRIB) बदलें।",
                "ફોલ્ડર બનાવો (MD), ડિલીટ કરો (RD), ફાઇલ બનાવો (COPY CON), કોપી, મૂવ, રિનિમ અને ATTRIB મેનેજ કરો."
            ),
            aim = LocalizedText(
                "To create, modify, copy, move, rename, delete, and protect files and directory hierarchies using DOS command-line syntax.",
                "डॉस कमांड-लाइन सिंटैक्स का उपयोग करके फ़ाइलों और डायरेक्टरी को बनाना, संशोधित करना, कॉपी करना, स्थानांतरित करना और सुरक्षित करना।",
                "ડોસ કમાન્ડ લાઇન દ્વારા ફાઇલો અને ફોલ્ડર્સ બનાવવા, કોપી કરવા, ખસેડવા, નામ બદલવા અને એટ્રિબ્યુટ્સ સેટ કરવા."
            ),
            learningObjectives = listOf(
                LocalizedText("Create directories using MD (Make Directory) and remove empty directories using RD (Remove Directory).", "MD द्वारा डायरेक्टरी बनाएँ और RD द्वारा हटाएँ।", "MD વડે ફોલ્ડર બનાવો અને RD વડે ડિલીટ કરો."),
                LocalizedText("Create text files using COPY CON and close writing with Ctrl + Z.", "COPY CON से टेक्स्ट फ़ाइल बनाएँ और Ctrl + Z से सहेजें।", "COPY CON થી ફાઇલ બનાવી Ctrl + Z થી સેવ કરો."),
                LocalizedText("Set file attributes using ATTRIB +R (Read-only), +H (Hidden), and view using ATTRIB.", "ATTRIB +R और +H द्वारा फ़ाइल गुणों को सुरक्षित करें।", "ATTRIB +R અને +H વડે ફાઇલને સુરક્ષિત કે હિડન કરો.")
            ),
            requirements = listOf(
                LocalizedText("Windows PC with Command Prompt", "कमांड प्रॉम्प्ट वाला विंडोज़ पीसी", "કમાન્ડ પ્રોમ્પ્ટ ધરાવતું કમ્પ્યુટર")
            ),
            introduction = LocalizedText(
                "File management via command line is essential for scripting, batch file development (.bat), and headless server administration. Knowing DOS file commands allows technicians to manipulate thousands of files in seconds.",
                "कमांड लाइन से फ़ाइल प्रबंधन बैच फ़ाइलों (.bat) और सर्वर प्रशासन के लिए आवश्यक है। यह सेकंड में हजारों फ़ाइलों को प्रबंधित करने में सक्षम बनाता है।",
                "કમાન્ડ લાઇન દ્વારા ફાઇલ મેનેજમેન્ટ બેચ સ્ક્રિપ્ટીંગ અને સિસ્ટમ એડમિનિસ્ટ્રેશન માટે ખૂબ જ ઝડપી અને શક્તિશાળી સાધન છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Core File & Directory Commands", "मुख्य फ़ाइल और डायरेक्टरी कमांड", "મુખ્ય ફાઇલ કમાન્ડ્સ"),
                    content = LocalizedText(
                        "• MD or MKDIR: Creates a new directory (e.g. MD COPA_PRACTICAL).\n• RD or RMDIR: Removes an empty directory. Use RD /S /Q to remove non-empty trees.\n• COPY CON filename.txt: Creates a new text file directly from console; press Ctrl+Z followed by Enter to save.\n• TYPE filename.txt: Displays contents of a text file on console.\n• COPY source destination: Copies file to new location.\n• MOVE source destination: Moves/relocates file.\n• REN oldname newname: Renames a file without moving.\n• DEL or ERASE: Deletes one or more files.\n• ATTRIB: Displays or sets file attributes (+R Read-only, +H Hidden, +A Archive, +S System).",
                        "• MD / MKDIR: नई डायरेक्टरी बनाता है।\n• RD / RMDIR: डायरेक्टरी हटाता है।\n• COPY CON: कंसोल से सीधे टेक्स्ट फ़ाइल बनाता है (Ctrl+Z से सेव करें)।\n• TYPE: फ़ाइल की सामग्री स्क्रीन पर दिखाता है।\n• COPY: फ़ाइल कॉपी करता है।\n• MOVE: फ़ाइल स्थानांतरित करता है।\n• REN: फ़ाइल का नाम बदलता है।\n• DEL: फ़ाइल हटाता है।\n• ATTRIB: +R (केवल पढ़ने योग्य), +H (छिपा हुआ) गुण सेट करता है।",
                        "• MD: નવું ફોલ્ડર બનાવે છે.\n• RD: ફોલ્ડર ડિલીટ કરે છે.\n• COPY CON: સીધી નવી ફાઇલ બનાવે છે (Ctrl+Z થી સેવ થાય છે).\n• TYPE: ફાઇલનું લખાણ વાંચવા માટે.\n• COPY: ફાઇલ કોપી કરવા.\n• MOVE: ફાઇલ ખસેડવા.\n• REN: ફાઇલનું નામ બદલવા.\n• DEL: ફાઇલ ડિલીટ કરવા.\n• ATTRIB: ફાઇલને રીડ-ઓન્લી (+R) કે હિડન (+H) કરવા માટે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch5/ch5_t2_dos_files.jpg",
                    imageCaption = LocalizedText("DOS File & Directory Creation: MD, COPY CON, TYPE, COPY & REN Console", "डॉस फ़ाइल एवं डायरेक्टरी निर्माण: MD, COPY CON, TYPE, COPY और REN कंसोल", "ડોસ ફાઇલ અને ડિરેક્ટરી નિર્માણ: MD, COPY CON, TYPE, COPY અને REN કન્સોલ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Create Practice Directory", "अभ्यास डायरेक्टरी बनाएँ", "પ્રેક્ટિસ ફોલ્ડર બનાવો"), LocalizedText("Open cmd. Type 'MD C:\\TEST_COPA' and press Enter. Then type 'CD C:\\TEST_COPA'.", "'MD C:\\TEST_COPA' चलाएँ और फिर 'CD C:\\TEST_COPA' करें।", "MD C:\\TEST_COPA ચલાવી CD C:\\TEST_COPA કરો.")),
                PracticalProcedureStep(2, LocalizedText("Create Text File with COPY CON", "COPY CON से फ़ाइल बनाएँ", "COPY CON થી ફાઇલ બનાવો"), LocalizedText("Type 'COPY CON note.txt' > Enter > Type: 'Welcome to ITI COPA Lab' > Press Ctrl + Z > Enter (Outputs '1 file(s) copied').", "'COPY CON note.txt' चलाएँ, टेक्स्ट लिखें, Ctrl + Z दबाएँ और एंटर करें।", "COPY CON note.txt લખી ટેક્સ્ટ લખો, પછી Ctrl + Z દબાવી એન્ટર કરો.")),
                PracticalProcedureStep(3, LocalizedText("Read and Copy File", "फ़ाइल पढ़ें और कॉपी करें", "ફાઇલ વાંચો અને કોપી કરો"), LocalizedText("Type 'TYPE note.txt' to view text. Then type 'COPY note.txt backup.txt'.", "'TYPE note.txt' से पढ़ें। फिर 'COPY note.txt backup.txt' चलाएँ।", "TYPE note.txt થી લખાણ જુઓ અને COPY note.txt backup.txt કરો.")),
                PracticalProcedureStep(4, LocalizedText("Set Attributes and Clean Up", "गुण सेट करें और साफ करें", "એટ્રિબ્યુટ્સ સેટ કરી ડિલીટ કરો"), LocalizedText("Type 'ATTRIB +R +H note.txt' to hide and protect. Type 'DIR' (file hidden). Type 'ATTRIB -H -R note.txt'. Type 'DEL *.*' to clean up.", "'ATTRIB +R +H note.txt' से छिपाएँ। फिर 'DEL *.*' से साफ़ करें।", "ATTRIB +R +H note.txt કરી હિડન કરો, પછી DEL *.* થી સાફ કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch5/ch5_t2_dos_xcopy_attrib.jpg",
            imageCaption = LocalizedText("DOS File Protection & Maintenance: ATTRIB (+R/+H), XCOPY, MOVE & DEL", "डॉस फ़ाइल सुरक्षा और रखरखाव: ATTRIB (+R/+H), XCOPY, MOVE और DEL", "ડોસ ફાઇલ સુરક્ષા અને મેનેજમેન્ટ: ATTRIB (+R/+H), XCOPY, MOVE અને DEL"),
            precautions = listOf(
                LocalizedText("Wildcard danger: 'DEL *.*' deletes all files in the active directory without sending to the Recycle Bin.", "'DEL *.*' रीसायकल बिन में भेजे बिना सभी फ़ाइलें तुरंत मिटा देता है। सावधानी बरतें।", "DEL *.* આપતા પહેલા ચકાસો કારણ કે બધી ફાઈલો કાયમી ડિલીટ થઈ જશે.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Use quotation marks around folder names containing spaces (e.g. CD \"My Documents\").", "रिक्त स्थान वाले फ़ोल्डर नामों के चारों ओर उद्धरण चिह्न (\" \") लगाएँ।", "જગ્યા વાળા ફોલ્ડર નામો માટે ડબલ કોટ્સ (\" \") વાપરો."),
                    LocalizedText("Do not attempt to delete a read-only file with DEL without running ATTRIB -R first or using DEL /F.", "DEL /F या ATTRIB -R के बिना केवल-पठनीय फ़ाइल को हटाने का प्रयास न करें।", "રીડ-ઓન્લી ફાઇલને હટાવવા પહેલાં ATTRIB -R કરો.")
                )
            ),
            result = LocalizedText(
                "Successfully created directories, authored files using COPY CON, executed copy/move/rename commands, and manipulated file attributes.",
                "डायरेक्टरी बनाने, COPY CON से फ़ाइल लिखने, कॉपी/मूव/रीनेम और फ़ाइल गुणों को बदलने का सफलतापूर्वक अभ्यास किया गया।",
                "ડોસ કમાન્ડ્સ દ્વારા ફોલ્ડર બનાવવા, ફાઇલ લખવા, કોપી, રિનિમ અને એટ્રિબ્યુટ બદલવાનો સફળતાપૂર્વક અભ્યાસ પૂર્ણ થયો."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("How do you save and exit a file created with COPY CON?", "COPY CON से बनाई गई फ़ाइल को कैसे सहेजते हैं?", "COPY CON માં ફાઇલ સેવ કરવા કઈ કી દબાવવી?"), LocalizedText("Press Ctrl + Z (which inserts an EOF marker ^Z) followed by Enter.", "Ctrl + Z दबाएँ (जो EOF मार्क करता है) और एंटर दबाएँ।", "Ctrl + Z દબાવી એન્ટર આપવાથી ફાઇલ સેવ થાય છે.")),
                PracticalVivaQuestion(2, LocalizedText("What does the command 'ATTRIB +H file.txt' do?", "'ATTRIB +H file.txt' कमांड क्या करता है?", "ATTRIB +H file.txt કમાન્ડ શું કરે છે?"), LocalizedText("It sets the Hidden attribute on file.txt, hiding it from standard directory listings.", "यह फ़ाइल पर हिडन विशेषता सेट करता है जिससे यह सामान्य सूची से छिप जाती है।", "તે ફાઇલને હિડન (છુપાયેલી) બનાવે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("RD can only delete an empty folder unless the /S switch (subdirectories) is appended.", "RD केवल खाली फ़ोल्डर हटा सकता है जब तक कि /S स्विच न लगाया जाए।", "RD માત્ર ખાલી ફોલ્ડર જ ડિલીટ કરે છે; ભરેલા ફોલ્ડર માટે RD /S વપરાય છે."),
                LocalizedText("Wildcards: '?' substitutes single character, '*' substitutes any string of characters.", "वाइल्डकार्ड: '?' एकल वर्ण को बदलता है, '*' किसी भी वर्ण स्ट्रिंग को बदलता है।", "'?' એક અક્ષર માટે અને '*' ગમે તેટલા અક્ષરો માટે વપરાય છે.")
            )
        ),

        // Topic 3: Practice basic PowerShell cmdlet
        PracticalTopic(
            id = 3,
            topicNumber = "5.3",
            title = LocalizedText(
                "Practice basic PowerShell cmdlets",
                "बुनियादी पॉवरशेल (PowerShell) cmdlets का अभ्यास",
                "મૂળભૂત પાવરશેલ (PowerShell) cmdlets નો અભ્યાસ"
            ),
            shortDescription = LocalizedText(
                "Understand Verb-Noun syntax, execute Get-Process, Stop-Process, Get-Service, Start-Service, Get-ChildItem, and pipeline (|) filtering.",
                "Verb-Noun सिंटैक्स समझें, Get-Process, Get-Service, Get-ChildItem और पाइपलाइन (|) का अभ्यास करें।",
                "Verb-Noun ફોર્મેટ સમજો, Get-Process, Get-Service, Get-ChildItem અને પાઇપલાઇન (|) વાપરો."
            ),
            aim = LocalizedText(
                "To understand modern task automation using Windows PowerShell, master Verb-Noun cmdlet architecture, inspect running processes and system services, and practice object piping.",
                "विंडोज़ पॉवरशेल का उपयोग करके आधुनिक टास्क ऑटोमेशन को समझना, Verb-Noun cmdlet आर्किटेक्चर में महारत हासिल करना और पाइपिंग का अभ्यास करना।",
                "વિન્ડોઝ પાવરશેલ દ્વારા સિસ્ટમ ઓટોમેશન, Verb-Noun cmdlets, પ્રોસેસ અને સર્વિસીસ મેનેજમેન્ટ શીખવું."
            ),
            learningObjectives = listOf(
                LocalizedText("Master PowerShell Verb-Noun naming convention (Get-, Set-, New-, Remove-, Start-, Stop-).", "पॉवरशेल Verb-Noun नामकरण परंपरा में महारत हासिल करें।", "પાવરશેલ Verb-Noun નામકરણ પદ્ધતિ સમજો."),
                LocalizedText("List and filter running processes using Get-Process and Stop-Process.", "Get-Process और Stop-Process का उपयोग करके प्रक्रियाओं को प्रबंधित करें।", "Get-Process અને Stop-Process વડે ચાલતા પ્રોગ્રામ્સ મેનેજ કરો."),
                LocalizedText("Inspect Windows services status using Get-Service.", "Get-Service का उपयोग करके विंडोज़ सेवाओं की स्थिति का निरीक्षण करें।", "Get-Service વડે સિસ્ટમ સર્વિસીસ તપાસો."),
                LocalizedText("Pass structured objects across cmdlets using the Pipeline (|) operator.", "पाइपलाइन (|) ऑपरेटर द्वारा ऑब्जेक्ट्स को फ़िल्टर करें।", "પાઇપલાઇન (|) ઓપરેટર વડે પરિણામો ફિલ્ટર કરો.")
            ),
            requirements = listOf(
                LocalizedText("Windows PC with Windows PowerShell 5.1 / PowerShell 7", "विंडोज़ पॉवरशेल वाला पीसी", "વિન્ડોઝ પાવરશેલ ધરાવતું કમ્પ્યુટર")
            ),
            introduction = LocalizedText(
                "PowerShell is a task automation framework and scripting language developed by Microsoft. Unlike text-based legacy DOS cmd.exe, PowerShell is built on the .NET framework and passes rich structured objects between cmdlets through pipelines.",
                "पॉवरशेल माइक्रोसॉफ्ट द्वारा विकसित एक आधुनिक टास्क ऑटोमेशन फ्रेमवर्क और स्क्रिप्टिंग भाषा है। डॉस के विपरीत, यह .NET ऑब्जेक्ट्स पास करता है।",
                "પાવરશેલ એ માઇક્રોસોફ્ટ દ્વારા વિકસિત આધુનિક સ્ક્રિપ્ટીંગ અને એડમિનિસ્ટ્રેશન ટૂલ છે જે ટેક્સ્ટને બદલે .NET ઓબ્જેક્ટ્સ પર કામ કરે છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Fundamental PowerShell Cmdlets", "मौलिक पॉवरशेल cmdlets", "મુખ્ય પાવરશેલ cmdlets"),
                    content = LocalizedText(
                        "• Verb-Noun Pattern: Every cmdlet follows standard verbs: Get (retrieve), Set (modify), New (create), Remove (delete), Start/Stop (lifecycle).\n• Get-Process (gps): Lists all active CPU/memory tasks.\n• Stop-Process -Name notepad: Terminates application.\n• Get-Service (gsv): Lists background system services (Running / Stopped).\n• Get-ChildItem (gci / ls / dir): Lists folder items as rich file objects.\n• Get-Help <cmdlet>: Provides syntax, parameter description, and practical examples.\n• Pipeline (|): Sends output object of one command as input to the next (e.g. Get-Process | Sort-Object CPU -Descending | Select-Object -First 5).",
                        "• Verb-Noun पैटर्न: Get (प्राप्त करें), Set (संशोधित करें), New (बनाएँ), Start/Stop (शुरू/बंद करें)।\n• Get-Process: सभी सक्रिय CPU/मेमोरी कार्यों की सूची।\n• Stop-Process: एप्लिकेशन को समाप्त करता है।\n• Get-Service: पृष्ठभूमि सेवाओं की स्थिति।\n• Get-ChildItem: फ़ोल्डर आइटम की सूची।\n• Get-Help: सिंटैक्स और उदाहरण प्रदान करता है।\n• पाइपलाइन (|): एक कमांड के आउटपुट को दूसरे में इनपुट के रूप में भेजता है।",
                        "• Verb-Noun પેટર્ન: Get (મેળવવું), Set (બદલવું), New (બનાવવું), Stop (બંધ કરવું).\n• Get-Process: ચાલતા પ્રોગ્રામ્સની યાદી.\n• Stop-Process: પ્રોગ્રામ બંધ કરવો.\n• Get-Service: બેકગ્રાઉન્ડ સર્વિસીસનું સ્ટેટસ.\n• Get-ChildItem: ફાઇલોની યાદી.\n• પાઇપલાઇન (|): એક કમાન્ડનું પરિણામ બીજા કમાન્ડમાં મોકલે છે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch5/ch5_t3_powershell.jpg",
                    imageCaption = LocalizedText("Windows PowerShell Console: Get-ChildItem, Start-Process & Stop-Process", "विंडोज़ पॉवरशेल कंसोल: Get-ChildItem, Start-Process एवं Stop-Process", "વિન્ડોઝ પાવરશેલ કન્સોલ: Get-ChildItem, Start-Process અને Stop-Process")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Launch Windows PowerShell", "विंडोज़ पॉवरशेल लॉन्च करें", "પાવરશેલ ઓપન કરો"), LocalizedText("Press Win + X > select 'Terminal' or 'Windows PowerShell'. Verify blue/black prompt.", "Win + X दबाएँ > 'Windows PowerShell' चुनें।", "Win + X દબાવી 'Windows PowerShell' ખોલો.")),
                PracticalProcedureStep(2, LocalizedText("Inspect Running Processes", "चल रही प्रक्रियाओं का निरीक्षण करें", "ચાલતી પ્રોસેસ જુઓ"), LocalizedText("Type 'Get-Process' and press Enter. Notice CPU(s), NPM, PM, and ProcessName columns.", "'Get-Process' टाइप करें। CPU, मेमोरी और प्रोसेस नाम देखें।", "Get-Process ટાઇપ કરી એન્ટર કરો અને CPU/મેમરી વપરાશ જુઓ.")),
                PracticalProcedureStep(3, LocalizedText("Launch and Stop Process", "प्रक्रिया शुरू और बंद करें", "પ્રોસેસ શરૂ કરી બંધ કરો"), LocalizedText("Type 'Start-Process notepad'. Verify Notepad opens. Then type 'Stop-Process -Name notepad' to terminate it.", "'Start-Process notepad' चलाएँ। फिर 'Stop-Process -Name notepad' चलाकर इसे बंद करें।", "Start-Process notepad થી નોટપેડ ખોલો, પછી Stop-Process -Name notepad થી બંધ કરો.")),
                PracticalProcedureStep(4, LocalizedText("Inspect System Services via Pipeline", "पाइपलाइन द्वारा सेवाओं का निरीक्षण करें", "પાઇપલાઇન વડે સર્વિસ ફિલ્ટર કરો"), LocalizedText("Type 'Get-Service | Where-Object {${'$'}_.Status -eq \"Running\"} | Select-Object -First 10' to view running services.", "रनिंग सेवाओं को फ़िल्टर करने के लिए पाइपलाइन कमांड चलाएँ।", "ચાલુ સર્વિસીસ જોવા માટે પાઇપલાઇન કમાન્ડ રન કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch5/ch5_t3_powershell_pipeline.jpg",
            imageCaption = LocalizedText("Windows PowerShell Object Pipeline (|), Sort-Object, Where-Object & Get-Help", "विंडोज़ पॉवरशेल ऑब्जेक्ट पाइपलाइन (|), Sort-Object, Where-Object और Get-Help", "વિન્ડોઝ પાવરશેલ ઓબ્જેક્ટ પાઇપલાઇન (|), Sort-Object, Where-Object અને Get-Help"),
            observationTable = PracticalObservationTable(
                title = LocalizedText("PowerShell Cmdlet vs DOS Equivalent Comparison", "पॉवरशेल बनाम डॉस तुलना", "પાવરશેલ અને ડોસ સરખામણી"),
                headers = listOf(
                    LocalizedText("Task", "कार्य", "કાર્ય"),
                    LocalizedText("DOS Command", "डॉस कमांड", "ડોસ કમાન્ડ"),
                    LocalizedText("PowerShell Cmdlet", "पॉवरशेल cmdlet", "પાવરશેલ cmdlet")
                ),
                rows = listOf(
                    listOf(LocalizedText("List files", "फ़ाइलें सूचीबद्ध करें", "ફાઇલોની યાદી"), LocalizedText("DIR", "DIR", "DIR"), LocalizedText("Get-ChildItem", "Get-ChildItem", "Get-ChildItem")),
                    listOf(LocalizedText("Change directory", "डायरेक्टरी बदलें", "ડિરેક્ટરી બદલવી"), LocalizedText("CD", "CD", "CD"), LocalizedText("Set-Location", "Set-Location", "Set-Location")),
                    listOf(LocalizedText("Clear screen", "स्क्रीन साफ करें", "સ્ક્રીન સાફ કરવી"), LocalizedText("CLS", "CLS", "CLS"), LocalizedText("Clear-Host", "Clear-Host", "Clear-Host"))
                )
            ),
            precautions = listOf(
                LocalizedText("Administrative Rights: Commands that stop critical system services require running PowerShell as Administrator.", "महत्वपूर्ण सिस्टम सेवाओं को रोकने वाले कमांड के लिए व्यवस्थापक के रूप में पॉवरशेल चलाना आवश्यक है।", "સિસ્ટમ સર્વિસીસ સંભાળવા માટે પાવરશેલ એડમિનિસ્ટ્રેટર તરીકે ખોલવું જરૂરી છે.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Use Tab completion aggressively to complete cmdlet names and parameters quickly.", "cmdlet नाम और पैरामीटर शीघ्र पूरा करने के लिए Tab कुंजी का उपयोग करें।", "કમાન્ડ્સ અને પેરામીટર્સ ઝડપથી લખવા Tab કીનો ઉપયોગ કરો."),
                    LocalizedText("Do not terminate system-critical processes like csrss.exe, svchost.exe, or lsass.exe.", "महत्वपूर्ण सिस्टम प्रक्रियाओं (svchost, lsass) को कभी बंद न करें।", "svchost કે lsass જેવી મહત્વની સિસ્ટમ પ્રોસેસ ક્યારેય બંધ ન કરવી.")
                )
            ),
            result = LocalizedText(
                "Successfully executed modern PowerShell cmdlets using Verb-Noun syntax, inspected running processes/services, and applied pipeline filtering.",
                "Verb-Noun सिंटैक्स के साथ आधुनिक पॉवरशेल cmdlets का सफलतापूर्वक अभ्यास किया गया और प्रक्रियाओं/सेवाओं का निरीक्षण किया गया।",
                "પાવરશેલ Verb-Noun cmdlets, પ્રોસેસ અને સર્વિસીસ મેનેજમેન્ટનો સફળતાપૂર્વક અભ્યાસ પૂર્ણ કર્યો."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the naming convention followed by PowerShell cmdlets?", "पॉवरशेल cmdlets किस नामकरण परंपरा का पालन करते हैं?", "પાવરશેલ cmdlets કયા ફોર્મેટમાં લખાય છે?"), LocalizedText("They follow a 'Verb-Noun' pattern, such as Get-Process, Start-Service, or New-Item.", "वे 'Verb-Noun' पैटर्न का पालन करते हैं, जैसे Get-Process या Start-Service।", "તેઓ 'Verb-Noun' પેટર્નમાં હોય છે જેમ કે Get-Process, Start-Service વગેરે.")),
                PracticalVivaQuestion(2, LocalizedText("What makes PowerShell fundamentally different from traditional DOS cmd.exe?", "पॉवरशेल पारंपरिक डॉस cmd.exe से मौलिक रूप से भिन्न क्यों है?", "પાવરશેલ જૂના ડોસ કરતા કઈ રીતે અલગ છે?"), LocalizedText("DOS passes plain text streams, whereas PowerShell passes rich .NET objects with properties and methods.", "डॉस सादा पाठ पास करता है, जबकि पॉवरशेल गुणों और विधियों वाले .NET ऑब्जेक्ट पास करता है।", "ડોસ ફક્ત સાદું લખાણ મોકલે છે જ્યારે પાવરશેલ .NET ઓબ્જેક્ટ્સ પર કામ કરે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("The pipe operator (|) takes the output object of one cmdlet and feeds it directly into the next.", "पाइप ऑपरेटर (|) एक cmdlet के आउटपुट को दूसरे में इनपुट के रूप में भेजता है।", "પાઇપલાઇન (|) એક કમાન્ડનું આઉટપુટ બીજા કમાન્ડમાં ઇનપુટ તરીકે આપે છે."),
                LocalizedText("Get-Help <cmdlet> -Online opens the latest official Microsoft documentation in your browser.", "Get-Help -Online ब्राउज़र में नवीनतम आधिकारिक माइक्रोसॉफ्ट दस्तावेज़ खोलता है।", "Get-Help -Online બ્રાઉઝરમાં સત્તાવાર માઇક્રોસોફ્ટ ડોક્યુમેન્ટેશન ખોલે છે.")
            )
        )
    )

    fun getTopicById(id: Int): PracticalTopic? = getTopics().find { it.id == id }
}
