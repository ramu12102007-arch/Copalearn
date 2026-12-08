package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter4Data {

    fun getTopics(): List<PracticalTopic> = listOf(
        // Topic 1: BIOS Settings
        PracticalTopic(
            id = 1,
            topicNumber = "4.1",
            title = LocalizedText(
                "View the BIOS settings and their modifications",
                "BIOS सेटिंग्स और उनके संशोधनों को देखना",
                "BIOS સેટિંગ્સ અને તેના ફેરફારો જોવા"
            ),
            shortDescription = LocalizedText(
                "Access BIOS/UEFI setup (Del/F2), configure boot order, enable Secure Boot, set supervisor passwords, and manage virtualisation.",
                "BIOS/UEFI सेटअप खोलें, बूट प्राथमिकता कॉन्फ़िगर करें, सिक्योर बूट सक्षम करें और वर्चुअलाइजेशन सेटिंग्स बदलें।",
                "BIOS/UEFI સેટઅપ ખોલો, બૂટ પ્રાથમિકતા બદલો, સિક્યોર બૂટ ચાલુ કરો અને સેટિંગ્સ સમજો."
            ),
            aim = LocalizedText(
                "To access system firmware (BIOS/UEFI setup utility), navigate setup menus, configure boot device priority, review hardware health, and understand firmware settings in a safe simulation mode.",
                "सुरक्षित सिमुलेशन मोड में सिस्टम फ़र्मवेयर (BIOS/UEFI सेटअप उपयोगिता) तक पहुंचना, बूट डिवाइस प्राथमिकता कॉन्फ़िगर करना और हार्डवेयर स्वास्थ्य का निरीक्षण करना।",
                "સિસ્ટમ ફર્મવેર (BIOS/UEFI) માં પ્રવેશ કરવો, બૂટ પ્રાથમિકતા સેટ કરવી અને હાર્ડવેર સેટિંગ્સ સુરક્ષિત રીતે સમજવા."
            ),
            learningObjectives = listOf(
                LocalizedText("Identify BIOS hotkeys during POST (Del, F2, F10, F12, Esc).", "POST के दौरान BIOS हॉटकीज़ (Del, F2, F10, F12) की पहचान करें।", "POST દરમિયાન BIOS કીઝ (Del, F2, F12) ઓળખો."),
                LocalizedText("Configure Boot Priority order (USB flash drive, Internal SSD, Optical Drive).", "बूट प्राथमिकता क्रम (USB, SSD) कॉन्फ़िगर करें।", "બૂટ ઓર્ડર (USB ડ્રાઇવ, SSD) સેટ કરો."),
                LocalizedText("Enable CPU Virtualization (VT-x / AMD-V) and review CPU temperatures.", "CPU वर्चुअलाइजेशन सक्षम करें और तापमान की समीक्षा करें।", "CPU વર્ચ્યુઅલાઇઝેશન અને તાપમાન તપાસો.")
            ),
            requirements = listOf(
                LocalizedText("Computer Motherboard with UEFI/BIOS firmware", "UEFI/BIOS युक्त कंप्यूटर मदरबोर्ड", "UEFI/BIOS ફર્મવેર ધરાવતું કમ્પ્યુટર"),
                LocalizedText("Safe Demonstration / Learning Simulator mode", "सुरक्षित सिमुलेशन / प्रदर्शन मोड", "સુરક્ષિત ડેમોન્સ્ટ્રેશન / સિમ્યુલેશન મોડ")
            ),
            introduction = LocalizedText(
                "BIOS (Basic Input/Output System) and modern UEFI (Unified Extensible Firmware Interface) are non-volatile firmware embedded on a motherboard ROM/Flash chip. It initializes hardware during POST (Power-On Self-Test) and launches the OS bootloader.",
                "BIOS और आधुनिक UEFI मदरबोर्ड ROM/फ्लैश चिप में स्थित फ़र्मवेयर हैं। यह POST के दौरान हार्डवेयर प्रारंभ करता है और ऑपरेटिंग सिस्टम बूटलोडर लोड करता है।",
                "BIOS અને આધુનિક UEFI મધરબોર્ડ ચિપ પર રહેલું ફર્મવેર છે જે કમ્પ્યુટર ચાલુ થતાં હાર્ડવેર ચેક કરી ઓપરેટિંગ સિસ્ટમ શરૂ કરે છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("BIOS/UEFI Setup Sections", "BIOS/UEFI सेटअप अनुभाग", "BIOS/UEFI સેટઅપ વિભાગો"),
                    content = LocalizedText(
                        "• Main: Displays system clock, BIOS version, CPU model, and installed RAM capacity.\n• Advanced: CPU configuration, Intel Virtualization Technology (VT-x) or AMD-V, SATA mode (AHCI).\n• Boot: Boot Option Priorities (sets which drive boots first; e.g. USB drive for OS installation).\n• Security: Supervisor and User passwords, TPM 2.0 / PTT, Secure Boot state.\n• Save & Exit: F10 saves changes and resets; Esc discards changes.",
                        "• Main: सिस्टम घड़ी, BIOS संस्करण, CPU मॉडल और रैम क्षमता दिखाता है।\n• Advanced: CPU कॉन्फ़िगरेशन, वर्चुअलाइजेशन (VT-x/AMD-V), SATA मोड (AHCI)।\n• Boot: बूट प्राथमिकता (जैसे OS स्थापना के लिए USB ड्राइव)।\n• Security: सुपरवाइजर पासवर्ड, TPM 2.0, सिक्योर बूट।\n• Save & Exit: F10 परिवर्तनों को सहेजता है; Esc रद्द करता है।",
                        "• Main: સિસ્ટમ ઘડિયાળ, CPU અને RAM વિગતો.\n• Advanced: વર્ચ્યુઅલાઇઝેશન (VT-x/AMD-V) અને SATA AHCI મોડ.\n• Boot: કઈ ડ્રાઇવ પહેલા શરૂ થશે તેનો ક્રમ.\n• Security: એડમિન પાસવર્ડ, TPM 2.0 અને સિક્યોર બૂટ.\n• Save & Exit: F10 સેવ કરે છે અને રીસ્ટાર્ટ કરે છે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch4/ch4_t1_bios_uefi.jpg",
                    imageCaption = LocalizedText("BIOS Firmware Setup Utility: Main System Info, CPU Temp, Boot & Security Menus", "BIOS फ़र्मवेयर सेटअप उपयोगिता: मुख्य सिस्टम जानकारी, CPU तापमान एवं बूट मेनू", "BIOS ફર્મવેર સેટઅપ યુટિલિટી: મુખ્ય સિસ્ટમ માહિતી, CPU તાપમાન અને બૂટ મેનૂ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Power On and Press Hotkey", "पावर चालू करें और हॉटकी दबाएँ", "ચાલુ કરી હોટકી દબાવો"), LocalizedText("Turn on the PC. Immediately press 'Del' or 'F2' repeatedly before Windows logo appears.", "पीसी चालू करें। विंडोज़ लोगो आने से पहले बार-बार 'Del' या 'F2' दबाएँ।", "પીસી ચાલુ કરી તરત 'Del' અથવા 'F2' કી દબાવો.")),
                PracticalProcedureStep(2, LocalizedText("Review Hardware Diagnostics", "हार्डवेयर डायग्नोस्टिक्स की समीक्षा करें", "હાર્ડવેર ડાયગ્નોસ્ટિક્સ તપાસો"), LocalizedText("In 'Main' or 'Hardware Monitor', check CPU Temperature (typically 35°C - 50°C idle) and Fan RPM.", "CPU तापमान (35°C - 50°C) और फैन आरपीएम की जाँच करें।", "CPU તાપમાન અને પંખાની સ્પીડ (RPM) તપાસો.")),
                PracticalProcedureStep(3, LocalizedText("Change Boot Order", "बूट क्रम बदलें", "બૂટ ઓર્ડર બદલો"), LocalizedText("Navigate to 'Boot' menu. Move 'UEFI USB Flash Drive' to Boot Option #1.", "'Boot' मेनू पर जाएँ। 'UEFI USB Flash Drive' को Boot Option #1 पर सेट करें।", "'Boot' મેનૂમાં જઈ USB ડ્રાઇવને પહેલા નંબરે ગોઠવો.")),
                PracticalProcedureStep(4, LocalizedText("Save Configuration (F10)", "कॉन्फ़िगरेशन सहेजें (F10)", "સેવ કરો (F10)"), LocalizedText("Press F10 to 'Save Changes and Reset'. Select 'Yes' to restart into bootable USB.", "F10 दबाएँ और 'Save Changes and Reset' में 'Yes' चुनें।", "F10 દબાવી 'Save Changes and Reset' પર 'Yes' આપો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch4/ch4_t1_uefi_boot_order.jpg",
            imageCaption = LocalizedText("Modern UEFI Graphical Boot Priority Order & UEFI vs Legacy BIOS Comparison", "आधुनिक UEFI ग्राफिकल बूट प्राथमिकता क्रम एवं UEFI बनाम Legacy BIOS तुलना", "આધુનિક UEFI ગ્રાફિકલ બૂટ પ્રાથમિકતા ક્રમ અને UEFI વિરુદ્ધ Legacy BIOS સરખામણી"),
            precautions = listOf(
                LocalizedText("DATA & SYSTEM INTEGRITY WARNING: Altering unknown voltage/frequency settings can damage hardware or prevent boot. Always use Safe Demonstration mode.", "डेटा व सिस्टम चेतावनी: अज्ञात वोल्टेज सेटिंग्स बदलने से हार्डवेयर क्षतिग्रस्त हो सकता है। हमेशा सुरक्षित प्रदर्शन मोड का उपयोग करें।", "સિસ્ટમ વોર્નિંગ: અજાણ્યા વોલ્ટેજ કે ફ્રીક્વન્સી સેટિંગ્સ બદલશો નહીં; હાર્ડવેર ખરાબ થઈ શકે છે."),
                LocalizedText("Never power off or disconnect power supply during a BIOS/UEFI firmware flash update; doing so bricks the motherboard.", "BIOS फ़र्मवेयर अपडेट के दौरान कभी भी पावर बंद न करें; ऐसा करने से मदरबोर्ड खराब हो जाता है।", "BIOS અપડેટ ચાલુ હોય ત્યારે પાવર ક્યારેય બંધ ન કરવો; મધરબોર્ડ બિનઉપયોગી બની જશે.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Record previous BIOS values before making any modifications.", "कोई भी संशोधन करने से पहले पिछले BIOS मानों को नोट करें।", "કોઈપણ ફેરફાર કરતા પહેલા જૂના સેટિંગ્સ નોંધી રાખો."),
                    LocalizedText("Do not forget supervisor passwords set in BIOS; resetting may require CMOS jumper clearing.", "BIOS सुपरवाइजर पासवर्ड न भूलें; रीसेट के लिए CMOS जम्पर की आवश्यकता होगी।", "BIOS પાસવર્ડ ક્યારેય ભૂલવો નહીં.")
                )
            ),
            result = LocalizedText(
                "Successfully navigated system BIOS/UEFI firmware, adjusted boot priority order, and verified CPU hardware health parameters in safe learning mode.",
                "सिस्टम BIOS/UEFI फ़र्मवेयर को सफलतापूर्वक नेविगेट किया गया और सुरक्षित शिक्षण मोड में बूट प्राथमिकता को समायोजित किया गया।",
                "BIOS/UEFI ફર્મવેર નેવિગેટ કરી બૂટ પ્રાથમિકતા બદલવાનો સુરક્ષિત અભ્યાસ સફળતાપૂર્વક પૂર્ણ કર્યો."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What does BIOS stand for?", "BIOS का पूर्ण रूप क्या है?", "BIOS નું પૂરું નામ શું છે?"), LocalizedText("Basic Input/Output System.", "बेसिक इनपुट/आउटपुट सिस्टम।", "Basic Input/Output System.")),
                PracticalVivaQuestion(2, LocalizedText("Which key is universally used to Save and Exit BIOS?", "BIOS को सहेजने और बाहर निकलने के लिए कौन सी कुंजी सार्वभौमिक है?", "BIOS સેવ કરીને બહાર નીકળવા માટે કઈ કી વપરાય છે?"), LocalizedText("F10 saves changes and resets the computer.", "F10 परिवर्तनों को सहेजता है और कंप्यूटर को पुनरारंभ करता है।", "F10 કી સેવ કરી કમ્પ્યુટર રીસ્ટાર્ટ કરે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("UEFI supports GPT partitioning and Secure Boot, preventing rootkit malware during startup.", "UEFI जीपीटी विभाजन और सिक्योर बूट का समर्थन करता है।", "UEFI સિક્યોર બૂટ અને GPT પાર્ટીશન સપોર્ટ કરે છે."),
                LocalizedText("CMOS battery (CR2032 3V) maintains Real-Time Clock (RTC) and BIOS memory when powered off.", "CMOS बैटरी बंद होने पर सिस्टम घड़ी और सेटिंग्स बनाए रखती है।", "CR2032 3V બેટરી કમ્પ્યુટર બંધ હોય ત્યારે તારીખ અને સમય સાચવે છે.")
            ),
            isDestructiveOperation = true,
            destructiveWarning = LocalizedText(
                "SAFETY WARNING: Modifying system BIOS settings directly on live lab computers can prevent the operating system from booting or damage components. This practical is operated in Safe Interactive Demonstration Mode.",
                "सुरक्षा चेतावनी: लाइव लैब कंप्यूटरों पर सीधे BIOS सेटिंग्स बदलने से कंप्यूटर बूट होना बंद हो सकता है। यह प्रैक्टिकल सुरक्षित इंटरएक्टिव प्रदर्शन मोड में संचालित किया जाता है।",
                "સુરક્ષા ચેતવણી: લાઈવ કમ્પ્યુટર પર ખોટા BIOS સેટિંગ્સ કરવાથી સિસ્ટમ બૂટ થતી અટકી શકે છે. આ પ્રેક્ટિકલ સેફ ડેમોન્સ્ટ્રેશન મોડમાં રજૂ કરેલ છે."
            )
        ),

        // Topic 2: Install Windows operating system
        PracticalTopic(
            id = 2,
            topicNumber = "4.2",
            title = LocalizedText(
                "Install Windows operating system",
                "विंडोज़ ऑपरेटिंग सिस्टम स्थापित करना",
                "વિન્ડોઝ ઓપરેટિંગ સિસ્ટમ ઇન્સ્ટોલ કરવી"
            ),
            shortDescription = LocalizedText(
                "Boot from UEFI USB installation media, select language/edition, format OS partition, complete Windows setup, and create initial user profile.",
                "बूट करने योग्य USB से बूट करें, संस्करण चुनें, विभाजन प्रारूपित करें, विंडोज़ स्थापित करें और उपयोगकर्ता प्रोफ़ाइल बनाएँ।",
                "બૂટેબલ USB ડ્રાઇવથી બૂટ કરી વિન્ડોઝ ઇન્સ્ટોલેશન વિઝાર્ડ પૂર્ણ કરવું."
            ),
            aim = LocalizedText(
                "To perform a clean installation of Windows 10/11 operating system from a bootable USB drive, complete setup phases, and configure initial user environment safely.",
                "बूट करने योग्य USB ड्राइव से विंडोज़ 10/11 का स्वच्छ संस्थापन (Clean Installation) करना और प्रारंभिक उपयोगकर्ता वातावरण कॉन्फ़िगर करना।",
                "બૂટેબલ USB ડ્રાઇવ વડે કમ્પ્યુટરમાં વિન્ડોઝ ઓપરેટિંગ સિસ્ટમ સુરક્ષિત રીતે ઇન્સ્ટોલ કરવાની પદ્ધતિ શીખવી."
            ),
            learningObjectives = listOf(
                LocalizedText("Boot into Windows Setup environment using F12/Boot Menu.", "F12/बूट मेनू द्वारा विंडोज़ सेटअप वातावरण में बूट करें।", "F12 બૂટ મેનૂ વડે વિન્ડોઝ સેટઅપમાં બૂટ થાઓ."),
                LocalizedText("Understand System Requirements (TPM 2.0, Secure Boot, 64-bit CPU, 4GB+ RAM, 64GB SSD).", "विंडोज़ सिस्टम आवश्यकताओं को समझें।", "વિન્ડોઝ સિસ્ટમ જરૂરિયાતો (TPM 2.0, 64-bit CPU, 4GB RAM) સમજો."),
                LocalizedText("Complete OOBE (Out-of-Box Experience) setup wizard.", "OOBE सेटअप विઝાર્ડ पूरा करें।", "OOBE વિઝાર્ડ દ્વારા યુઝર પ્રોફાઇલ સેટ કરો.")
            ),
            requirements = listOf(
                LocalizedText("PC meeting Windows hardware requirements", "विंडोज़ आवश्यकताओं को पूरा करने वाला पीसी", "વિન્ડોઝ સિસ્ટમ ધરાવતું કમ્પ્યુટર"),
                LocalizedText("8GB+ Bootable Windows 10/11 Flash Drive", "8GB+ बूट करने योग्य विंडोज़ फ्लैश ड्राइव", "8GB+ વિન્ડોઝ બૂટેબલ પેન ડ્રાઇવ"),
                LocalizedText("Safe Demonstration Learning Mode", "सुरक्षित प्रदर्शन शिक्षण मोड", "સેફ ડેમોન્સ્ટ્રેશન મોડ")
            ),
            introduction = LocalizedText(
                "Operating System installation prepares hard drive storage, installs system kernels, registers drivers, and configures security services. A clean install wipes pre-existing OS errors and optimizes PC performance.",
                "ऑपरेटिंग सिस्टम संस्थापन हार्ड ड्राइव को तैयार करता है, सिस्टम कर्नेल स्थापित करता है और ड्राइवरों को पंजीकृत करता है। क्लीन इंस्टाल सिस्टम त्रुटियों को समाप्त करता है।",
                "ઓપરેટિંગ સિસ્ટમ ઇન્સ્ટોલેશન હાર્ડ ડ્રાઇવમાં સિસ્ટમ ફાઇલો અને ડ્રાઇવર્સ સ્થાપિત કરે છે જેથી કમ્પ્યુટર યોગ્ય રીતે ચાલે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Windows Setup Stages", "विंडोज़ सेटअप के चरण", "વિન્ડોઝ સેટઅપના તબક્કા"),
                    content = LocalizedText(
                        "1. Pre-installation: Set BIOS to UEFI mode, connect bootable USB, press F12 Boot Menu.\n2. Windows Setup GUI: Choose Language, Time & Keyboard (English - India).\n3. Product Key & Edition: Select 'I don't have a product key' (activate later) > Select Windows Edition (Pro).\n4. Type of Installation: Choose 'Custom: Install Windows only (advanced)' for clean install.\n5. Copying & Expanding: Setup copies files, installs features/updates, and reboots.\n6. Out-of-Box-Experience (OOBE): Select region, create local account, set password, and reach Desktop.",
                        "1. पूर्व-संस्थापन: BIOS को UEFI मोड पर सेट करें, बूट करने योग्य USB कनेक्ट करें।\n2. सेटअप GUI: भाषा, समय और कीबोर्ड (English - India) चुनें।\n3. संस्करण: Windows Pro चुनें।\n4. प्रकार: स्वच्छ संस्थापन के लिए 'Custom: Install Windows only' चुनें।\n5. कॉपी और विस्तार: फ़ाइलें कॉपी होती हैं और सिस्टम पुनरारंभ होता है।\n6. OOBE: क्षेत्र चुनें, खाता बनाएँ और डेस्कटॉप पर पहुँचें।",
                        "1. પ્રારંભ: BIOS માં UEFI સેટ કરી USB જોડો.\n2. સેટઅપ GUI: ભાષા અને કીબોર્ડ પસંદ કરો.\n3. એડિશન: Windows Pro સિલેક્ટ કરો.\n4. ઇન્સ્ટોલેશન પ્રકાર: Custom (Advanced) પસંદ કરો.\n5. ફાઇલ કોપી: સિસ્ટમ ફાઇલો ઇન્સ્ટોલ કરી રીબૂટ થશે.\n6. OOBE: યુઝર એકાઉન્ટ બનાવી ડેસ્કટોપ શરૂ કરો."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch4/ch4_t2_os_install.jpg",
                    imageCaption = LocalizedText("Windows 11 Setup Wizard: Language, Time Currency Format & Keyboard Selection", "विंडोज़ 11 सेटअप विज़ार्ड: भाषा, समय प्रारूप एवं कीबोर्ड चयन", "વિન્ડોઝ 11 સેટઅપ વિઝાર્ડ: ભાષા, સમય ફોર્મેટ અને કીબોર્ડ પસંદગી")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Connect Media & Boot", "मीडिया कनेक्ट करें और बूट करें", "USB જોડી બૂટ કરો"), LocalizedText("Insert bootable USB drive into USB 3.0 port. Power on and tap F12 (Boot Menu). Select 'UEFI: SanDisk / Kingston USB'.", "बूट करने योग्य USB ड्राइव प्लग करें। F12 दबाएँ और UEFI USB चुनें।", "USB પેન ડ્રાઇવ જોડી F12 દબાવો અને UEFI USB પસંદ કરો.")),
                PracticalProcedureStep(2, LocalizedText("Initial Language Setup", "प्रारंभिक भाषा सेटअप", "પ્રારંભિક ભાષા સેટઅપ"), LocalizedText("Select Language to install: English (United States), Time & Currency: English (India), Keyboard: US. Click 'Install Now'.", "भाषा और कीबोर्ड चुनें। 'Install Now' पर क्लिक करें।", "ભાષા અને કીબોર્ડ પસંદ કરી 'Install Now' પર ક્લિક કરો.")),
                PracticalProcedureStep(3, LocalizedText("Select Target Drive", "लक्षित ड्राइव चुनें", "ડ્રાઇવ પસંદ કરો"), LocalizedText("Choose 'Custom: Install Windows only (advanced)'. Select Drive 0 Unallocated Space (or Primary Partition) and click 'Next'.", "'Custom: Install Windows only' चुनें। प्राथमिक विभाजन चुनें और 'Next' क्लिक करें।", "Custom ઇન્સ્ટોલેશન પસંદ કરી યોગ્ય પાર્ટીશન સિલેક્ટ કરી 'Next' આપો.")),
                PracticalProcedureStep(4, LocalizedText("Complete Setup & Account", "सेटअप और खाता पूर्ण करें", "એકાઉન્ટ સેટ કરી પૂર્ણ કરો"), LocalizedText("Wait for files installation (100%). Remove USB drive when PC restarts. Create username 'COPA_Student' and password.", "स्थापना पूर्ण होने की प्रतीक्षा करें। रीस्टार्ट होने पर USB निकालें और प्रोफ़ाइल बनाएँ।", "ઇન્સ્ટોલેશન ૧૦૦% થાય ત્યાં સુધી રાહ જુઓ. રીસ્ટાર્ટ થતાં USB કાઢી યુઝર એકાઉન્ટ બનાવો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch4/ch4_t2_win_installing.jpg",
            imageCaption = LocalizedText("Installing Windows Progress Screen: Copying Files, Features, Updates & OOBE Reboot", "विंडोज़ संस्थापन प्रगति स्क्रीन: फ़ाइलें कॉपी करना, सुविधाएँ, अपडेट एवं OOBE रीबूट", "વિન્ડોઝ ઇન્સ્ટોલેશન પ્રગતિ સ્ક્રીન: ફાઇલ કોપી, ફીચર્સ, અપડેટ્સ અને OOBE રીબૂટ"),
            precautions = listOf(
                LocalizedText("DESTRUCTIVE OPERATION WARNING: Installing Windows on an incorrect drive will permanently erase all partitions and student data. Back up all files before clean installations.", "विनाशकारी संचालन चेतावनी: गलत ड्राइव पर विंडोज़ स्थापित करने से सभी डेटा स्थायी रूप से मिट जाएगा। हमेशा बैकअप लें।", "ડેટા લોસ વોર્નિંગ: ખોટી ડ્રાઇવ પર વિન્ડોઝ નાખવાથી તમામ ડેટા ભૂંસાઈ જશે. હંમેશા બેકઅપ લેવું."),
                LocalizedText("Remove the bootable USB drive during the first automatic reboot to prevent looping back into the installation setup.", "पहले रीबूट के दौरान USB निकालें ताकि सिस्टम दोबारा सेटअप में न जाए।", "પ્રથમ રીસ્ટાર્ટ વખતે USB ડ્રાઇવ કાઢી લો જેથી ફરી સેટઅપ ચાલુ ન થાય.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Ensure uninterrupted power through an online UPS during OS installation.", "ओएस स्थापना के दौरान निर्बाध बिजली (UPS) सुनिश्चित करें।", "ઇન્સ્ટોલેશન દરમિયાન પાવર ન જાય તે માટે UPS ચાલુ રાખો."),
                    LocalizedText("Do not select 'Format' on secondary data partitions containing student project files.", "प्रोजेक्ट फ़ाइलों वाले द्वितीयक डेटा विभाजन को कभी फ़ॉर्मेट न करें।", "પ્રોજેક્ટ ફાઇલો વાળા ડી કે ઈ ડ્રાઇવને ભૂલથી પણ ફોર્મેટ ન કરો.")
                )
            ),
            result = LocalizedText(
                "Successfully completed full installation of Windows operating system, configured regional settings, and deployed a working desktop environment in safe demonstration mode.",
                "विंडोज़ ऑपरेटिंग सिस्टम का पूर्ण संस्थापन सफलतापूर्वक पूरा किया गया और सुरक्षित प्रदर्शन मोड में एक कार्यशील डेस्कटॉप वातावरण तैयार किया गया।",
                "વિન્ડોઝ ઓપરેટિંગ સિસ્ટમનું સુરક્ષિત ઇન્સ્ટોલેશન સફળતાપૂર્વક પૂર્ણ કર્યું."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the difference between 'Upgrade' and 'Custom' Windows installation?", "विंडोज़ संस्थापन में 'Upgrade' और 'Custom' में क्या अंतर है?", "વિન્ડોઝ ઇન્સ્ટોલેશનમાં 'Upgrade' અને 'Custom' વચ્ચે શું તફાવત છે?"), LocalizedText("Upgrade retains existing files and apps; Custom performs a fresh clean installation, allowing full drive partitioning.", "Upgrade मौजूदा फ़ाइलों को रखता है; Custom एक नया स्वच्छ संस्थापन करता है।", "Upgrade જૂની ફાઇલો સાચવે છે જ્યારે Custom નવી ફ્રેશ સિસ્ટમ ઇન્સ્ટોલ કરે છે.")),
                PracticalVivaQuestion(2, LocalizedText("Why should the USB drive be unplugged upon the first restart?", "पहले रीस्टार्ट पर USB ड्राइव को क्यों अनप्लग किया जाना चाहिए?", "પ્રથમ રીસ્ટાર્ટ થતાં જ USB ડ્રાઇવ કેમ કાઢી લેવી જોઈએ?"), LocalizedText("To prevent the BIOS from booting back into the USB setup wizard repeatedly.", "ताकि कंप्यूटर बार-बार USB सेटअप में बूट न हो।", "જેથી કમ્પ્યુટર ફરીથી USB માંથી સેટઅપ શરૂ ન કરી દે."))
            ),
            importantPoints = listOf(
                LocalizedText("Windows 11 mandates TPM 2.0 and Secure Boot enabled in UEFI firmware.", "विंडोज़ 11 के लिए TPM 2.0 और सिक्योर बूट अनिवार्य है।", "વિન્ડોઝ 11 માટે TPM 2.0 અને સિક્યોર બૂટ ફરજિયાત છે."),
                LocalizedText("GPT partition style is required for UEFI booting; MBR was used for legacy BIOS.", "UEFI बूटिंग के लिए GPT विभाजन शैली की आवश्यकता होती है।", "UEFI બૂટિંગ માટે GPT પાર્ટીશન સ્ટાઇલ જરૂરી છે.")
            ),
            isDestructiveOperation = true,
            destructiveWarning = LocalizedText(
                "CRITICAL DATA LOSS WARNING: Performing an OS installation formats storage disks. Confirmation is strictly required before any destructive partition writing. Learning demonstration mode is utilized here to ensure safe practical training.",
                "गंभीर डेटा हानि चेतावनी: ओएस स्थापना स्टोरेज डिस्क को प्रारूपित करती है। सुरक्षित व्यावहारिक प्रशिक्षण सुनिश्चित करने के लिए यहाँ प्रदर्शन सिमुलेशन मोड का उपयोग किया गया है।",
                "ગંભીર ડેટા લોસ ચેતવણી: OS ઇન્સ્ટોલેશનથી ડ્રાઇવ ફોર્મેટ થાય છે. વિદ્યાર્થીઓના હિતમાં આ પ્રેક્ટિકલ સેફ ડેમોન્સ્ટ્રેશન મોડમાં રજૂ કરેલ છે."
            )
        ),

        // Topic 3: Format hard disk and create partition
        PracticalTopic(
            id = 3,
            topicNumber = "4.3",
            title = LocalizedText(
                "Format hard disk and create partition",
                "हार्ड डिस्क को प्रारूपित करना और विभाजन बनाना",
                "હાર્ડ ડિસ્ક ફોર્મેટ કરવી અને પાર્ટીશન બનાવવું"
            ),
            shortDescription = LocalizedText(
                "Use Disk Management (diskmgmt.msc) and Diskpart command to shrink, create Simple Volumes, format with NTFS/exFAT, and assign drive letters.",
                "डिस्क प्रबंधन (diskmgmt.msc) और Diskpart का उपयोग करके वॉल्यूम छोटा करें, नया विभाजन बनाएँ और NTFS से प्रारूपित करें।",
                "ડિસ્ક મેનેજમેન્ટ (diskmgmt.msc) અને Diskpart વડે વોલ્યુમ શ્રિંક કરવું, નવું પાર્ટીશન બનાવવું અને NTFS ફોર્મેટ કરવું."
            ),
            aim = LocalizedText(
                "To understand hard drive partitioning, create primary partitions/simple volumes using Windows Disk Management and Diskpart command, format with NTFS file system, and assign drive letters safely.",
                "हार्ड ड्राइव विभाजन को समझना, डिस्क प्रबंधन और डिस्कपार्ट का उपयोग करके नए विभाजन बनाना, NTFS फ़ाइल सिस्टम के साथ प्रारूपित करना और ड्राइव अक्षर निर्दिष्ट करना।",
                "ડિસ્ક મેનેજમેન્ટ ટૂલ દ્વારા નવું પાર્ટીશન બનાવવું, NTFS વડે ફોર્મેટ કરવું અને ડ્રાઇવ લેટર આપવાનો સુરક્ષિત અભ્યાસ કરવો."
            ),
            learningObjectives = listOf(
                LocalizedText("Launch Windows Disk Management utility via diskmgmt.msc.", "diskmgmt.msc के माध्यम से डिस्क प्रबंधन उपयोगिता लॉन्च करें।", "diskmgmt.msc દ્વારા ડિસ્ક મેનેજમેન્ટ ખોલો."),
                LocalizedText("Differentiate MBR (Master Boot Record) and GPT (GUID Partition Table).", "MBR और GPT विभाजन शैलियों में अंतर समझें।", "MBR અને GPT પાર્ટીશન ટેબલ વચ્ચેનો તફાવત સમજો."),
                LocalizedText("Shrink existing volumes and create new NTFS simple volumes with drive letters.", "मौजूदा वॉल्यूम को सिकोड़ें और ड्राइव अक्षर के साथ नया NTFS वॉल्यूम बनाएँ।", "વોલ્યુમ શ્રિંક કરી નવું NTFS ડ્રાઇવ પાર્ટીશન બનાવો.")
            ),
            requirements = listOf(
                LocalizedText("PC running Windows 10/11 with secondary unallocated space", "द्वितीयक अनअलोकेटेड स्पेस वाला विंडोज़ पीसी", "વિન્ડોઝ સિસ્ટમ ધરાવતું કમ્પ્યુટર"),
                LocalizedText("Safe Interactive Simulation Mode", "सुरक्षित इंटरएक्टिव सिमुलेशन मोड", "સુરક્ષિત ઇન્ટરેક્ટિવ સિમ્યુલેશન મોડ")
            ),
            introduction = LocalizedText(
                "Partitioning divides a physical storage disk (HDD or NVMe SSD) into distinct logical drives (C:, D:, E:). This protects user data from operating system crashes and organizes multimedia and applications separately.",
                "विभाजन (Partitioning) भौतिक डिस्क को अलग तार्किक ड्राइव (C:, D:) में विभाजित करता है। यह उपयोगकर्ता डेटा को ओएस क्रैश से सुरक्षित रखता है।",
                "પાર્ટીશનિંગ એટલે ભૌતિક હાર્ડ ડ્રાઇવને લોજિકલ ભાગો (C:, D:, E:) માં વહેંચવું જેથી ડેટા સુરક્ષિત અને વ્યવસ્થિત રહે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Partition Schemes & File Systems", "विभाजन योजनाएँ और फ़ाइल सिस्टम", "પાર્ટીશન સ્કીમ્સ અને ફાઇલ સિસ્ટમ્સ"),
                    content = LocalizedText(
                        "• GPT (GUID Partition Table): Modern standard, supports drives > 2 TB, allows up to 128 partitions, integrates with UEFI.\n• MBR (Master Boot Record): Legacy standard, max 2 TB disk size, max 4 primary partitions.\n• NTFS: Windows standard file system featuring file compression, BitLocker encryption, file permissions (ACL), and journaling.\n• Quick Format: Removes file allocation table pointers in seconds without scanning sectors.\n• Full Format: Cleans disk completely and scans every sector for bad sectors.",
                        "• GPT: आधुनिक मानक, 2 टीबी से बड़े डिस्क का समर्थन, 128 विभाजन तक।\n• MBR: पुराना मानक, अधिकतम 2 टीबी, 4 प्राथमिक विभाजन।\n• NTFS: विंडोज़ फ़ाइल सिस्टम, संपीड़न, एन्क्रिप्शन और सुरक्षा अनुमतियाँ।\n• Quick Format: सेकंड में फ़ाइल तालिका मिटाता है।\n• Full Format: खराब सेक्टरों को स्कैन करता है।",
                        "• GPT: આધુનિક સ્ટાન્ડર્ડ, 2 TB થી મોટી ડ્રાઇવ અને 128 પાર્ટીશન્સ સપોર્ટ કરે છે.\n• MBR: જૂનું સ્ટાન્ડર્ડ, વધુમાં વધુ 2 TB અને 4 પ્રાઇમરી પાર્ટીશન.\n• NTFS: વિન્ડોઝ ફાઇલ સિસ્ટમ જેમાં સિક્યુરિટી અને જર્નલિંગ હોય છે.\n• Quick Format: સેકન્ડોમાં ફાઇલ ટેબલ ક્લિયર કરે છે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch4/ch4_t3_disk_partitioning.jpg",
                    imageCaption = LocalizedText("Windows Disk Management (diskmgmt.msc): GPT Drives, NTFS Volumes & Unallocated Space", "विंडोज़ डिस्क प्रबंधन (diskmgmt.msc): GPT ड्राइव, NTFS वॉल्यूम एवं अनअलोकेटेड स्पेस", "વિન્ડોઝ ડિસ્ક મેનેજમેન્ટ (diskmgmt.msc): GPT ડ્રાઇવ, NTFS વોલ્યુમ અને ખાલી જગ્યા")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Open Disk Management", "डिस्क प्रबंधन खोलें", "ડિસ્ક મેનેજમેન્ટ ખોલો"), LocalizedText("Press Win + X, select 'Disk Management' (or type diskmgmt.msc in Run dialog).", "Win + X दबाएँ, 'Disk Management' चुनें।", "Win + X દબાવી 'Disk Management' પસંદ કરો.")),
                PracticalProcedureStep(2, LocalizedText("Shrink Existing Volume", "मौजूदा वॉल्यूम सिकोड़ें", "વોલ્યુમ શ્રિંક કરો"), LocalizedText("Right-click Volume C: or D: > select 'Shrink Volume'. Enter 20480 MB (20 GB) to release unallocated space.", "वॉल्यूम पर राइट-क्लिक करें > 'Shrink Volume' चुनें। 20 GB अनअलोकेटेड स्पेस खाली करने हेतु 20480 दर्ज करें।", "ડ્રાઇવ પર રાઇટ-ક્લિક કરી 'Shrink Volume' કરો અને 20 GB જગ્યા મુક્ત કરો.")),
                PracticalProcedureStep(3, LocalizedText("New Simple Volume Wizard", "नया सरल वॉल्यूम विज़ार्ड", "નવું વોલ્યુમ બનાવો"), LocalizedText("Right-click the black 'Unallocated' space > select 'New Simple Volume' > click Next.", "काले 'Unallocated' स्थान पर राइट-क्लिक करें > 'New Simple Volume' चुनें।", "બ્લેક અનએલોકેટેડ સ્પેસ પર રાઇટ-ક્લિક કરી 'New Simple Volume' પસંદ કરો.")),
                PracticalProcedureStep(4, LocalizedText("Format with NTFS", "NTFS से प्रारूपित करें", "NTFS વડે ફોર્મેટ કરો"), LocalizedText("Assign drive letter 'E:'. Choose File system: NTFS, Allocation unit size: Default, Volume label: 'DATA_PROJECT'. Check 'Perform a quick format' and Finish.", "ड्राइव अक्षर 'E:' निर्दिष्ट करें। File system: NTFS चुनें, वॉल्यूम लेबल 'DATA_PROJECT' लिखें और Finish क्लिक करें।", "ડ્રાઇવ લેટર 'E:' આપી NTFS ફાઇલ સિસ્ટમ પસંદ કરો અને ફોર્મેટ કરી Finish કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch4/ch4_t3_new_partition_wizard.jpg",
            imageCaption = LocalizedText("New Simple Volume Wizard: Assign Drive Letter E:, NTFS Format & Quick Format", "न्यू सिंपल वॉल्यूम विज़ार्ड: ड्राइव अक्षर E:, NTFS प्रारूप एवं क्विक फॉर्मेट", "ન્યૂ સિમ્પલ વોલ્યુમ વિઝાર્ડ: ડ્રાઇવ લેટર E:, NTFS અને ક્વિક ફોર્મેટ"),
            precautions = listOf(
                LocalizedText("DATA LOSS WARNING: Formatting or deleting an existing active partition destroys all files immediately. Never format Drive C: (System Partition).", "डेटा हानि चेतावनी: सक्रिय विभाजन को प्रारूपित करने से सभी फ़ाइलें तुरंत नष्ट हो जाती हैं। ड्राइव C: को कभी फ़ॉर्मेट न करें।", "ડેટા લોસ વોર્નિંગ: પાર્ટીશન ડિલીટ કે ફોર્મેટ કરવાથી બધો ડેટા જતો રહે છે. C: ડ્રાઇવને ક્યારેય ફોર્મેટ ન કરવી.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Separate OS partition (C:) from personal data storage partitions (D:, E:).", "ओएस विभाजन (C:) को व्यक्तिगत डेटा विभाजनों (D:, E:) से हमेशा अलग रखें।", "ઓપરેટિંગ સિસ્ટમ (C:) અને ડેટા પાર્ટીશન (D:, E:) હંમેશા અલગ રાખો."),
                    LocalizedText("Do not abruptly interrupt formatting while progress percentage is running.", "फ़ॉर्मेटिंग प्रक्रिया के दौरान सिस्टम को कभी बंद न करें।", "ફોર્મેટિંગ ચાલુ હોય ત્યારે ક્યારેય કમ્પ્યુટર બંધ કરશો નહીં.")
                )
            ),
            result = LocalizedText(
                "Successfully navigated Disk Management, shrunk partition storage, created a new simple volume, formatted with NTFS, and assigned drive letters safely.",
                "डिस्क प्रबंधन को सफलतापूर्वक नेविगेट किया गया, नया साधारण वॉल्यूम बनाया गया, NTFS से प्रारूपित किया गया और ड्राइव अक्षर निर्दिष्ट किया गया।",
                "ડિસ્ક મેનેજમેન્ટ દ્વારા નવું વોલ્યુમ બનાવી NTFS ફોર્મેટિંગ અને ડ્રાઇવ લેટર આપવાનો અભ્યાસ સફળતાપૂર્વક પૂર્ણ કર્યો."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the command to open Disk Management?", "डिस्क प्रबंधन खोलने की कमांड क्या है?", "ડિસ્ક મેનેજમેન્ટ ખોલવાનો કમાન્ડ કયો છે?"), LocalizedText("diskmgmt.msc opens the Disk Management MMC snap-in.", "diskmgmt.msc डिस्क प्रबंधन खोलता है।", "diskmgmt.msc સીધું ડિસ્ક મેનેજમેન્ટ ખોલે છે.")),
                PracticalVivaQuestion(2, LocalizedText("What is the maximum disk size supported by MBR partitioning?", "MBR विभाजन द्वारा समर्थित अधिकतम डिस्क आकार क्या है?", "MBR પાર્ટીશન વધુમાં વધુ કેટલી સાઇઝ સપોર્ટ કરે છે?"), LocalizedText("MBR supports up to 2 Terabytes (TB) per disk.", "MBR प्रति डिस्क अधिकतम 2 टेराबाइट (TB) का समर्थन करता है।", "MBR મહત્તમ 2 TB સુધીની ડ્રાઇવ સપોર્ટ કરે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("GPT supports disk drives up to 9.4 Zettabytes and 128 primary partitions.", "GPT 9.4 ज़ेटाबाइट और 128 प्राथमिक विभाजनों का समर्थन करता है।", "GPT 128 પ્રાઇમરી પાર્ટીશન્સ અને વિશાળ ડ્રાઇવ્સ સપોર્ટ કરે છે."),
                LocalizedText("Unallocated space is raw storage capacity that has not yet been assigned to any partition.", "अनअलोकेटेड स्पेस वह स्टोरेज है जो अभी तक किसी विभाजन को नहीं सौंपा गया है।", "અનએલોકેટેડ સ્પેસ એ ન વપરાયેલી ખાલી ડિસ્ક જગ્યા છે.")
            ),
            isDestructiveOperation = true,
            destructiveWarning = LocalizedText(
                "DATA LOSS WARNING: Modifying partitions, deleting volumes, or formatting hard drives erases all stored data irrecoverably. Confirmation is strictly enforced. Simulation Mode protects your system.",
                "डेटा हानि चेतावनी: विभाजन बदलने या डिस्क प्रारूपित करने से सभी संग्रहीत डेटा स्थायी रूप से नष्ट हो जाता है। पुष्टि आवश्यक है। सिमुलेशन मोड आपकी रक्षा करता है।",
                "ડેટા લોસ ચેતવણી: હાર્ડ ડ્રાઇવ ફોર્મેટ કરવાથી બધો ડેટા નાશ પામે છે. આ પ્રેક્ટિકલ સુરક્ષિત સિમ્યુલેશન મોડમાં રજૂ કરવામાં આવ્યો છે."
            )
        ),

        // Topic 4: Identify and rectify common hardware and software issues during OS installation
        PracticalTopic(
            id = 4,
            topicNumber = "4.4",
            title = LocalizedText(
                "Identify and rectify common hardware and software issues during OS installation",
                "ओएस संस्थापन के दौरान सामान्य हार्डवेयर और सॉफ़्टवेयर समस्याओं की पहचान और सुधार",
                "OS ઇન્સ્ટોલેશન દરમિયાન સામાન્ય હાર્ડવેર અને સોફ્ટવેર ખામીઓની ઓળખ અને નિવારણ"
            ),
            shortDescription = LocalizedText(
                "Troubleshoot 'No bootable device found', GPT vs MBR errors, RAM faults, missing SATA/RAID storage drivers, and Blue Screen (BSOD) halts.",
                "'No bootable device', GPT vs MBR त्रुटि, रैम दोष, गायब स्टोरेज ड्राइवर और ब्लू स्क्रीन (BSOD) का निवारण करें।",
                "'No bootable device', GPT/MBR એરર્સ, RAM ફોલ્ટ અને BSOD બ્લૂ સ્ક્રીનનું નિવારણ કરો."
            ),
            aim = LocalizedText(
                "To diagnose, troubleshoot, and rectify common installation errors, partition format mismatches, RAM hardware faults, missing storage drivers, and thermal throttling during operating system deployment.",
                "ऑपरेटिंग सिस्टम संस्थापन के दौरान सामान्य त्रुटियों, विभाजन बेमेल, रैम दोष, गायब स्टोरेज ड्राइवर और थर्मल समस्याओं का निदान और समाधान करना।",
                "ઓપરેટિંગ સિસ્ટમ ઇન્સ્ટોલેશન દરમિયાન આવતી ખામીઓ જેમ કે ડ્રાઇવર મિસિંગ, બૂટ એરર અને રેમ ફોલ્ટ ઓળખી તેનું નિવારણ કરવું."
            ),
            learningObjectives = listOf(
                LocalizedText("Resolve 'Windows cannot be installed to this disk. The selected disk has an MBR partition table'.", "'चयनित डिस्क में MBR विभाजन तालिका है' त्रुटि का समाधान करें।", "MBR vs GPT પાર્ટીશન એરર ઉકેલો."),
                LocalizedText("Troubleshoot 'No drive found' by loading Intel VMD / RST storage controller drivers.", "स्टोरेज ड्राइवर लोड करके 'कोई ड्राइव नहीं मिली' समस्या हल करें।", "સ્ટોરેજ ડ્રાઇવર લોડ કરી હાર્ડ ડ્રાઇવ ડિટેક્ટ કરો."),
                LocalizedText("Diagnose installation crashes and BSODs caused by faulty RAM sticks or CPU overheating.", "दोषपूर्ण रैम या सीपीयू ओवरहीटिंग के कारण होने वाले क्रैश का निदान करें।", "ખરાબ RAM અથવા ઓવરહિટીંગને લીધે થતા ક્રેશ ઓળખો.")
            ),
            requirements = listOf(
                LocalizedText("PC experiencing installation troubleshooting scenarios", "समस्या निवारण परिदृश्यों वाला पीसी", "ઇન્સ્ટોલેશન સમસ્યા નિવારણ પીસી"),
                LocalizedText("USB drive containing Intel Rapid Storage (RST) and AHCI drivers", "स्टोरेज ड्राइवर युक्त USB ड्राइव", "સ્ટોરેજ ડ્રાઇવર્સ ધરાવતી USB ડ્રાઇવ")
            ),
            introduction = LocalizedText(
                "During operating system installations, technicians frequently encounter hardware incompatibility, partition style mismatches, corrupted installation media, or missing storage drivers. Knowing exact diagnostic steps resolves downtime rapidly.",
                "ओएस संस्थापन के दौरान हार्डवेयर असंगति, विभाजन शैली बेमेल या गायब ड्राइवरों का सामना करना पड़ता है। सटीक नैदानिक चरण समस्याओं को शीघ्र हल करते हैं।",
                "OS ઇન્સ્ટોલેશન વખતે ડ્રાઇવ ન દેખાવી, ફાઇલ કરપ્ટ થવી કે બૂટ ન થવું જેવી સામાન્ય તકલીફોના યોગ્ય ઉકેલ શીખવા ખૂબ જરૂરી છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Troubleshooting Matrix", "समस्या निवारण मैट्रिक्स", "ટ્રબલશૂટિંગ મેટ્રિક્સ"),
                    content = LocalizedText(
                        "1. 'No Bootable Device Found': Check USB boot priority in BIOS, disable Secure Boot temporarily, or re-create USB media using Rufus (GPT/UEFI scheme).\n2. 'Windows cannot be installed on MBR disk': Press Shift + F10 > type 'diskpart' > 'list disk' > 'select disk 0' > 'clean' > 'convert gpt'.\n3. 'We couldn't find any drives': Intel 11th-14th Gen platforms require Intel VMD / RST storage driver copied onto the USB drive; click 'Load driver'.\n4. Sudden Restart / Blue Screen (BSOD): Test RAM sticks individually with MemTest86, verify CPU cooler contact, and replace faulty thermal paste.",
                        "1. 'No Bootable Device': BIOS में बूट प्राथमिकता जांचें, Rufus से USB दोबारा बनाएँ।\n2. 'MBR डिस्क त्रुटि': Shift + F10 दबाएँ > 'diskpart' > 'clean' > 'convert gpt' चलाएँ।\n3. 'ड्राइव नहीं मिली': USB में Intel VMD ड्राइवर कॉपी करें और 'Load driver' क्लिक करें।\n4. अचानक पुनरारंभ/BSOD: MemTest86 से रैम का परीक्षण करें और सीपीयू कूलर की जाँच करें।",
                        "1. No Bootable Device: BIOS માં USB પ્રાથમિકતા તપાસો અથવા Rufus થી USB ફરી બનાવો.\n2. MBR vs GPT: Shift + F10 દબાવી diskpart માં convert gpt કરો.\n3. ડ્રાઇવ ન મળવી: Intel RST સ્ટોરેજ ડ્રાઇવર લોડ કરો.\n4. BSOD / ક્રેશ: એક-એક RAM ટેસ્ટ કરો અને કૂલિંગ ફેન તપાસો."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch4/ch4_t4_os_troubleshooting.jpg",
                    imageCaption = LocalizedText("OS Installation Fault Diagnostics Matrix: MBR/GPT, Missing NVMe & Boot Errors", "ओएस संस्थापन दोष निदान मैट्रिक्स: MBR/GPT, गायब NVMe एवं बूट त्रुटियाँ", "OS ઇન્સ્ટોલેશન ખામી નિદાન મેટ્રિક્સ: MBR/GPT, NVMe ડ્રાઇવર અને બૂટ એરર્સ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Identify Error Code", "त्रुटि कोड की पहचान करें", "એરર કોડ ઓળખો"), LocalizedText("Observe setup error screen. Distinguish between storage detection, partition table, or memory dump issues.", "सेटअप त्रुटि स्क्रीन का निरीक्षण करें। समस्या के प्रकार को पहचानें।", "એરર મેસેજ કાળજીપૂર્વક વાંચી સમસ્યા નક્કી કરો.")),
                PracticalProcedureStep(2, LocalizedText("Open Setup Command Prompt", "सेटअप कमांड प्रॉम्प्ट खोलें", "કમાન્ડ પ્રોમ્પ્ટ ખોલો"), LocalizedText("On any setup screen, press Shift + F10 to invoke an administrative Command Prompt window.", "प्रशासनिक कमांड प्रॉम्प्ट खोलने के लिए Shift + F10 दबाएँ।", "સેટઅપ સ્ક્રીન પર Shift + F10 દબાવી કમાન્ડ પ્રોમ્પ્ટ ખોલો.")),
                PracticalProcedureStep(3, LocalizedText("Convert Disk to GPT", "डिस्क को GPT में बदलें", "ડિસ્કને GPT માં કન્વર્ટ કરો"), LocalizedText("Type 'diskpart', 'list disk', 'select disk 0', 'clean', and 'convert gpt'. Type 'exit' and refresh setup.", "diskpart चलाएँ, 'clean' और 'convert gpt' करें। फिर सेटअप रिफ्रेश करें।", "diskpart માં જઈ select disk 0 કરી convert gpt કમાન્ડ આપો.")),
                PracticalProcedureStep(4, LocalizedText("Load Missing Controller Driver", "गायब नियंत्रक ड्राइवर लोड करें", "ડ્રાઇવર લોડ કરો"), LocalizedText("If NVMe drive is invisible, click 'Load driver' > Browse to USB containing Intel VMD RST driver > Click Next to detect SSD.", "यदि SSD दिखाई नहीं दे रही है, तो 'Load driver' पर क्लिक करें और USB से ड्राइवर चुनें।", "જો SSD ન દેખાય તો Load Driver પર ક્લિક કરી પેન ડ્રાઇવમાંથી ડ્રાઇવર સિલેક્ટ કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch4/ch4_t4_bootrec_sfc_cmd.jpg",
            imageCaption = LocalizedText("Windows Recovery Console (Shift + F10): Diskpart GPT Conversion, Bootrec & SFC Repair", "विंडोज़ रिकवरी कंसोल (Shift + F10): Diskpart GPT रूपांतरण, Bootrec एवं SFC मरम्मत", "વિન્ડોઝ રિકવરી કન્સોલ (Shift + F10): Diskpart GPT કન્વર્ઝન, Bootrec અને SFC રિપેર"),
            precautions = listOf(
                LocalizedText("Running 'clean' in diskpart erases the entire drive instantly. Confirm the correct disk number (e.g. Disk 0 vs Disk 1) using 'list disk'.", "diskpart में 'clean' चलाने से पूरी डिस्क मिट जाती है। 'list disk' से डिस्क नंबर सत्यापित करें।", "diskpart માં clean કમાન્ડ આપતા પહેલા ડ્રાઇવ નંબર કાળજીપૂર્વક ચકાસી લો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Always create bootable USB installation media with verified official ISO images.", "हमेशा सत्यापित आधिकारिक ISO छवियों के साथ बूट करने योग्य USB बनाएँ।", "હંમેશા સત્તાવાર ISO ફાઇલ વડે બૂટેબલ પેન ડ્રાઇવ બનાવો."),
                    LocalizedText("Do not attempt installation on a PC with loose RAM sticks or failing power supply.", "ढीली रैम या खराब बिजली आपूर्ति वाले पीसी पर संस्थापन का प्रयास न करें।", "રેમ લૂઝ હોય કે પાવર સપ્લાય નબળો હોય ત્યારે ઇન્સ્ટોલેશન ન કરવું.")
                )
            ),
            result = LocalizedText(
                "Successfully identified, diagnosed, and resolved critical OS installation bottlenecks including MBR/GPT partition conflicts and storage driver omissions.",
                "विभाजन बेमेल और स्टोरेज ड्राइवर जैसी महत्वपूर्ण ओएस संस्थापन बाधाओं की पहचान और समाधान सफलतापूर्वक किया गया।",
                "OS ઇન્સ્ટોલેશન દરમિયાન આવતી સામાન્ય અને જટિલ ખામીઓનું સફળતાપૂર્વક નિવારણ કર્યું."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("How do you open a Command Prompt during Windows Setup?", "विंडोज़ सेटअप के दौरान कमांड प्रॉम्प्ट कैसे खोलते हैं?", "વિન્ડોઝ સેટઅપ દરમિયાન કમાન્ડ પ્રોમ્પ્ટ કેવી રીતે ખુલે છે?"), LocalizedText("Shift + F10 opens Command Prompt at any installation stage.", "Shift + F10 किसी भी चरण में कमांड प्रॉम्प्ट खोलता है।", "Shift + F10 દબાવવાથી સીધું કમાન્ડ પ્રોમ્પ્ટ ખુલે છે.")),
                PracticalVivaQuestion(2, LocalizedText("What causes 'Windows cannot be installed to this disk (MBR)'?", "विंडोज़ इस डिस्क (MBR) पर स्थापित नहीं हो सकता, इसका क्या कारण है?", "MBR ડિસ્ક પર વિન્ડોઝ ઇન્સ્ટોલ કેમ નથી થતું?"), LocalizedText("UEFI boot mode requires GPT partition tables; MBR is incompatible with UEFI booting.", "UEFI बूट मोड के लिए GPT की आवश्यकता होती है; MBR इसके साथ असंगत है।", "UEFI બૂટ મોડ માટે GPT પાર્ટીશન જરૂરી છે, MBR સપોર્ટ થતું નથી."))
            ),
            importantPoints = listOf(
                LocalizedText("The 'clean' command in Diskpart wipes partition headers, converting disk to unallocated space.", "Diskpart में 'clean' विभाजन हेडर मिटाकर डिस्क को अनअलोकेटेड स्पेस में बदलता है।", "Diskpart માં clean કમાન્ડ તમામ પાર્ટીશન્સ ડિલીટ કરી દે છે."),
                LocalizedText("Intel Rapid Storage Technology (RST) drivers must be extracted into loose files on USB to load via GUI.", "GUI से लोड करने के लिए RST ड्राइवर USB में अनज़िप होने चाहिए।", "RST ડ્રાઇવર્સ અનઝિપ કરેલી ફાઇલો સ્વરૂપે USB માં હોવા જરૂરી છે.")
            )
        ),

        // Topic 5: Install application software (Office, PDF reader, Media Player)
        PracticalTopic(
            id = 5,
            topicNumber = "4.5",
            title = LocalizedText(
                "Install application software (Office, PDF reader, Media Player)",
                "अनुप्रयोग सॉफ़्टवेयर स्थापित करना (Office, PDF रीडर, मीडिया प्लेयर)",
                "એપ્લિકેશન સોફ્ટવેર ઇન્સ્ટોલ કરવા (Office, PDF રીડર, મીડિયા પ્લેયર)"
            ),
            shortDescription = LocalizedText(
                "Download verified setups (.exe / .msi), run installer wizards, handle license agreements, and configure default application associations.",
                "सत्यापित सेटअप डाउनलोड करें, इंस्टॉलर विज़ार्ड चलाएँ, लाइसेंस स्वीकार करें और डिफ़ॉल्ट ऐप कॉन्फ़िगर करें।",
                "સત્તાવાર સેટઅપ ફાઇલો ડાઉનલોડ કરી ઇન્સ્ટોલ કરવી અને ડિફોલ્ટ એપ્લિકેશન સેટ કરવી."
            ),
            aim = LocalizedText(
                "To safely install, update, and manage essential desktop productivity and utility software (Office suite, Adobe Acrobat Reader, VLC media player) and configure file extensions.",
                "आवश्यक डेस्कटॉप उत्पादकता सॉफ़्टवेयर (Office सूट, PDF रीडर, VLC प्लेयर) को सुरक्षित रूप से स्थापित और अद्यतन करना तथा फ़ाइल एसोसिएशन कॉन्फ़िगर करना।",
                "રોજિંદા ઉપયોગ માટેના એપ્લિકેશન સોફ્ટવેર (ઓફિસ, પીડીએફ રીડર, VLC પ્લેયર) યોગ્ય રીતે ઇન્સ્ટોલ કરી ડિફોલ્ટ પ્રોગ્રામ સેટ કરવા."
            ),
            learningObjectives = listOf(
                LocalizedText("Differentiate .exe and .msi setup installers.", ".exe और .msi इंस्टॉलर में अंतर समझें।", ".exe અને .msi ઇન્સ્ટોલર વચ્ચેનો તફાવત સમજો."),
                LocalizedText("Uncheck bundled adware and optional telemetry bloatware during installation.", "संस्थापन के दौरान अवांछित ऐडवेयर और ब्लोटवेयर को अनचेક करें।", "ઇન્સ્ટોલેશન દરમિયાન બિનજરૂરી એડવેર અનચેક કરો."),
                LocalizedText("Set default apps via Settings > Apps > Default apps for .pdf and .mp4 extensions.", "सेटिंग्स > ऐप्स में .pdf और .mp4 के लिए डिफ़ॉल्ट ऐप सेट करें।", "Settings માં જઈ .pdf અને .mp4 માટે ડિફોલ્ટ એપ સેટ કરો.")
            ),
            requirements = listOf(
                LocalizedText("Windows PC connected to Internet or with software setup repositories", "सॉफ़्टवेयर सेटअप वाला विंडोज़ पीसी", "ઇન્ટરનેટ અથવા સોફ્ટવેર સેટઅપ ધરાવતું પીસી"),
                LocalizedText("Legitimate offline setup files (LibreOffice/MS Office, Adobe Reader, VLC Player)", "वैध ऑफ़लाइन सेटअप फ़ाइलें (LibreOffice, Adobe Reader, VLC)", "ઓફલાઇન સેટઅપ ફાઇલો (Office, Adobe Reader, VLC)")
            ),
            introduction = LocalizedText(
                "Application software empowers users to author documents, compute spreadsheets, review digital PDF manuals, and play training audio/video media. Installing clean, official packages ensures security and system stability.",
                "अनुप्रयोग सॉफ़्टवेयर उपयोगकर्ताओं को दस्तावेज़ बनाने, स्प्रेडशीट की गणना करने, पीडीएफ पढ़ने और मीडिया चलाने में सक्षम बनाता है। स्वच्छ पैकेज सुरक्षा सुनिश्चित करते हैं।",
                "એપ્લિકેશન સોફ્ટવેર વપરાશકર્તાને દસ્તાવેજ બનાવવા, ગણતરી કરવા અને વિડિયો જોવા માટે સક્ષમ બનાવે છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Application Management Principles", "अनुप्रयोग प्रबंधन सिद्धांत", "એપ્લિકેશન મેનેજમેન્ટ સિદ્ધાંતો"),
                    content = LocalizedText(
                        "• Program Files: 64-bit applications install to C:\\Program Files; 32-bit legacy apps install to C:\\Program Files (x86).\n• EULA: End User License Agreement dictates legal conditions of software usage.\n• Windows Package Manager (winget): Modern command line tool to install apps silently (e.g. winget install VideoLAN.VLC).\n• Uninstalling: Always remove apps via Settings > Installed apps or Control Panel > Programs and Features, never by simply deleting folder.",
                        "• Program Files: 64-बिट ऐप्स C:\\Program Files में; 32-बिट C:\\Program Files (x86) में।\n• EULA: उपयोग की कानूनी शर्तें।\n• winget: कमांड लाइन से ऐप स्थापित करने का टूल।\n• अनइंस्टॉल: हमेशा Settings > Installed apps से हटाएं, फ़ोल्डर डिलीટ न करें।",
                        "• Program Files: 64-બીટ એપ્સ Program Files માં અને 32-બીટ એપ્સ Program Files (x86) માં સેવ થાય છે.\n• winget: કમાન્ડ લાઇન દ્વારા સીધું સોફ્ટવેર ઇન્સ્ટોલ કરવા માટે.\n• અનઇન્સ્ટોલ: હંમેશા Settings > Installed Apps માંથી જ પ્રોગ્રામ દૂર કરવો."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch4/ch4_t5_application_software.jpg",
                    imageCaption = LocalizedText("Application Setup Wizard: Custom Install, Digital Signature & EULA Verification", "एप्लिकेशन सेटअप विज़ार्ड: कस्टम संस्थापन, डिजिटल हस्ताक्षर एवं EULA सत्यापन", "એપ્લિકેશન સેટઅપ વિઝાર્ડ: કસ્ટમ ઇન્સ્ટોલ, ડિજિટલ સાઇન અને EULA ચકાસણી")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Verify Installer Hash", "इंस्टॉलर हैश सत्यापित करें", "સેટઅપ ફાઇલ ચકાસો"), LocalizedText("Right-click setup file > Properties > Digital Signatures. Ensure verified publisher name (e.g. VideoLAN, Adobe).", "सेटअप पर राइट-क्लिक करें > Properties > Digital Signatures में प्रकाशक सत्यापित करें।", "સેટઅપ ફાઇલ પર રાઇટ-ક્લિક કરી પબ્લિશરની સત્તાવાર ડિજિટલ સાઇન તપાસો.")),
                PracticalProcedureStep(2, LocalizedText("Execute Installer", "इंस्टॉलर चलाएँ", "ઇન્સ્ટોલર રન કરો"), LocalizedText("Double click setup.exe. Click 'Yes' on UAC prompt. Accept License Agreement.", "setup.exe चलाएँ। UAC पर 'Yes' क्लिक करें और लाइसेंस स्वीकार करें।", "setup.exe ચલાવી UAC પર Yes આપી લાયસન્સ સ્વીકારો.")),
                PracticalProcedureStep(3, LocalizedText("Custom Installation Choices", "कस्टम संस्थापन विकल्प", "કસ્ટમ વિકલ્પો પસંદ કરો"), LocalizedText("Choose 'Custom' installation. Uncheck optional browser toolbars or bundled third-party trial software.", "'Custom' चुनें। अवांछित टूलबार या बंडल किए गए सॉफ़्टवेयर को अनचेक करें।", "Custom પસંદ કરી સાથે આવતા બિનજરૂરી ટૂલબાર અનચેક કરો.")),
                PracticalProcedureStep(4, LocalizedText("Associate File Extensions", "फ़ाइल एक्सटेंशन संबद्ध करें", "ડિફોલ્ટ પ્રોગ્રામ સેટ કરો"), LocalizedText("Go to Settings > Apps > Default apps. Set VLC as default for .mp4/.mkv, and Adobe Reader for .pdf.", "Settings > Default apps में जाकर .mp4 के लिए VLC और .pdf के लिए Adobe Reader सेट करें।", "Settings > Default Apps માં જઈ .pdf માટે Adobe Reader અને .mp4 માટે VLC સેટ કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch4/ch4_t5_installed_apps.jpg",
            imageCaption = LocalizedText("Windows Settings > Installed Apps & Default File Type Associations (.pdf, .mp4)", "विंडोज़ सेटिंग्स > स्थापित ऐप्स एवं डिफ़ॉल्ट फ़ाइल प्रकार एसोसिएशन (.pdf, .mp4)", "વિન્ડોઝ સેટિંગ્સ > ઇન્સ્ટોલ કરેલ એપ્સ અને ડિફોલ્ટ ફાઇલ એસોસિએશન (.pdf, .mp4)"),
            precautions = listOf(
                LocalizedText("Never download pirated 'cracked' software or keygens; they invariably deliver trojans, ransomware, and spyware.", "कभी भी पायरेटेड या 'क्रैक' सॉफ़्टवेयर डाउनलोड न करें; इनमें रैनसमवेयर और वायरस होते हैं।", "ક્યારેય પાઇરેટેડ કે ક્રેક સોફ્ટવેર ડાઉનલોડ ન કરવા; તેમાં ખતરનાક વાયરસ હોઈ શકે છે.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Download application software exclusively from official developer websites.", "हमेशा आधिकारिक डेवलपर वेबसाइटों से ही सॉफ़्टवेयर डाउनलोड करें।", "હંમેશા સત્તાવાર વેબસાઇટ પરથી જ સોફ્ટવેર ડાઉનલોડ કરો."),
                    LocalizedText("Do not click 'Next' blindly without inspecting checked third-party bundle checkboxes.", "चेकबॉक्स का निरीक्षण किए बिना आंख मूंदकर 'Next' पर क्लिक न करें।", "વાંચ્યા વગર આડેધડ Next Next દબાવશો નહીં.")
                )
            ),
            result = LocalizedText(
                "Successfully installed office productivity, document reader, and multimedia playback applications, and established default file type associations.",
                "कार्यालय उत्पादकता, दस्तावेज़ रीडर और मल्टीमीडिया एप्लिकेशन को सफलतापूर्वक स्थापित किया गया।",
                "ઓફિસ, પીડીએફ રીડર અને મલ્ટીમીડિયા સોફ્ટવેર સફળતાપૂર્વક ઇન્સ્ટોલ કરી ડિફોલ્ટ સેટિંગ્સ પૂર્ણ કર્યા."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("Where are 32-bit applications installed on a 64-bit Windows OS?", "64-बिट विंडोज़ में 32-बिट ऐप कहाँ स्थापित होते हैं?", "64-બીટ વિન્ડોઝમાં 32-બીટ સોફ્ટવેર કયા ફોલ્ડરમાં જાય છે?"), LocalizedText("In C:\\Program Files (x86).", "C:\\Program Files (x86) फ़ोल्डर में।", "C:\\Program Files (x86) ફોલ્ડરમાં.")),
                PracticalVivaQuestion(2, LocalizedText("How should software be properly uninstalled from Windows?", "विंडोज़ से सॉफ़्टवेयर को सही तरीके से कैसे अनइंस्टॉल किया जाना चाहिए?", "વિન્ડોઝમાંથી પ્રોગ્રામને સાચી રીતે કેવી રીતે અનઇન્સ્ટોલ કરાય?"), LocalizedText("Via Settings > Apps > Installed apps, or Control Panel > Programs and Features.", "सेटिंग्स > स्थापित ऐप्स या कंट्रोल पैनल > प्रोग्राम और सुविधाएँ से।", "Settings > Installed Apps અથવા કંટ્રોલ પેનલમાંથી અનઇન્સ્ટોલ કરવું."))
            ),
            importantPoints = listOf(
                LocalizedText("MSI installers support quiet unattended network deployment using msiexec /qn.", "MSI इंस्टॉलर नेटवर्क पर स्वचालित तैनाती का समर्थन करते हैं।", "MSI ઇન્સ્ટોલર આપમેળે ઇન્સ્ટોલેશન માટે ઉત્તમ છે."),
                LocalizedText("Open-source tools like LibreOffice and VLC Media Player provide full functionality without licensing costs.", "LibreOffice और VLC जैसे ओपन-सोर्स टूल बिना लाइसेंस लागत के पूर्ण कार्यक्षमता प्रदान करते हैं।", "LibreOffice અને VLC જેવા ઓપન સોર્સ સોફ્ટવેર તદ્દન મફત અને સુરક્ષિત છે.")
            )
        ),

        // Topic 6: Configure Bluetooth and Wi-Fi
        PracticalTopic(
            id = 6,
            topicNumber = "4.6",
            title = LocalizedText(
                "Configure Bluetooth and Wi-Fi",
                "ब्लूटूथ और वाई-फाई कॉन्फ़िगर करना",
                "બ્લૂટૂથ અને વાઇ-ફાઇ કોન્ફિગરેશન કરવું"
            ),
            shortDescription = LocalizedText(
                "Scan Wi-Fi networks, connect using WPA2/WPA3 pre-shared key, pair Bluetooth peripherals (keyboard/mouse/headphones), and manage Airplane mode.",
                "वाई-फाई नेटवर्क स्कैन करें, WPA2/WPA3 पासवर्ड से कनेक्ट करें, ब्लूटूथ डिवाइस जोड़े और एयरप्लेन मोड प्रबंधિત करें।",
                "વાઇ-ફાઇ નેટવર્ક કનેક્ટ કરવું, બ્લૂટૂથ ડિવાઇસ પેર કરવું અને નેટવર્ક સેટિંગ્સ સંભાળવા."
            ),
            aim = LocalizedText(
                "To scan for wireless local area networks (WLAN/Wi-Fi), enter authentication security keys, pair Bluetooth peripheral accessories, and configure wireless connectivity settings in Windows.",
                "वायरलेस लैन (वाई-फाई) स्कैन करना, सुरक्षा कुंजियाँ दर्ज करना, ब्लूटूथ एक्सेसरीज़ को जोड़ना और विंडोज़ में वायरलेस कनेक्टिविटी कॉन्फ़िगर करना।",
                "વાઇ-ફાઇ કનેક્શન સેટ કરવું, સુરક્ષા પાસવર્ડ દાખલ કરવો અને બ્લૂટૂથ કીબોર્ડ/હેડફોન પેર કરવાનું શીખવું."
            ),
            learningObjectives = listOf(
                LocalizedText("Connect to secured Wi-Fi networks using WPA2-Personal / WPA3 encryption.", "WPA2/WPA3 एन्क्रिप्शन का उपयोग करके सुरक्षित वाई-फाई से कनेक्ट करें।", "WPA2/WPA3 સિક્યોરિટી વાળા વાઇ-ફાઇ સાથે કનેક્ટ થાઓ."),
                LocalizedText("Pair Bluetooth devices with passkey confirmation and manage connected devices.", "पासकी पुष्टि के साथ ब्लूटूथ डिवाइस जोड़ें और प्रबंधित करें।", "પાસકી કન્ફર્મેશન સાથે બ્લૂટૂથ ડિવાઇસ જોડો."),
                LocalizedText("Toggle Wi-Fi, Bluetooth, and Airplane Mode via Windows Action Center (Win + A).", "एक्शन सेंटर (Win + A) द्वारा वाई-फाई और ब्लूटूथ टॉगल करें।", "એક્શન સેન્ટર (Win + A) દ્વારા વાયરલેસ કનેક્શન્સ ઓન/ઓફ કરો.")
            ),
            requirements = listOf(
                LocalizedText("Windows PC equipped with Wi-Fi adapter (802.11ac/ax) and Bluetooth (4.2/5.0+)", "वाई-फाई और ब्लूटूथ एडेप्टर वाला विंडोज़ पीसी", "વાઇ-ફાઇ અને બ્લૂટૂથ ધરાવતું વિન્ડોઝ કમ્પ્યુટર"),
                LocalizedText("Available Wi-Fi SSID network and Bluetooth wireless mouse or headset", "उपलब्ध वाई-फाई नेटवर्क और ब्लूटूथ माउस/हेडसेट", "વાઇ-ફાઇ રાઉટર અને બ્લૂટૂથ ડિવાઇસ")
            ),
            introduction = LocalizedText(
                "Wireless connectivity eliminates cabling mess and provides mobility. Wi-Fi (IEEE 802.11) provides high-speed local network and internet access, while Bluetooth (IEEE 802.15.1) connects short-range wireless peripherals (up to 10 meters).",
                "वायरलेस कनेक्टिविटी केबलों से मुक्ति और गतिशीलता प्रदान करती है। वाई-फाई उच्च गति इंटरनेट देता है, जबकि ब्लूटूथ 10 मीटर तक छोटी दूरी के उपकरणों को जोड़ता है।",
                "વાયરલેસ નેટવર્કિંગ કેબલ વગર ઇન્ટરનેટ અને ડિવાઇસ જોડાણ આપે છે. વાઇ-ફાઇ ઇન્ટરનેટ માટે અને બ્લૂટૂથ નજીકના સાધનો માટે વપરાય છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Wireless Standards & Security", "वायरलेस मानक और सुरक्षा", "વાયરલેસ સ્ટાન્ડર્ડ્સ અને સિક્યોરિટી"),
                    content = LocalizedText(
                        "• Wi-Fi Frequencies: 2.4 GHz (longer range, passes through walls) vs 5 GHz (higher speed, less interference).\n• Security Protocols: WPA2-AES / WPA3-SAE (secure pre-shared key protocols; WEP is obsolete and insecure).\n• Bluetooth Pairing: Initiates a cryptographic handshake and stores link key for automatic reconnection.\n• Airplane Mode: Disables all radio frequency transmissions (Wi-Fi, Bluetooth, Cellular) simultaneously.",
                        "• वाई-फाई आवृत्तियाँ: 2.4 GHz (लंबी दूरी) बनाम 5 GHz (उच्च गति)।\n• सुरक्षा: WPA2/WPA3 (सुरक्षित); WEP असुरक्षित है।\n• ब्लूटूथ पेयरिंग: डिवाइसों के बीच लिंक कुंजी स्थापित करता है।\n• एयरप्लेन मोड: सभी रेडियो ट्रांसमिशन एक साथ बंद करता है।",
                        "• વાઇ-ફાઇ ફ્રીક્વન્સી: 2.4 GHz (લાંબી રેન્જ) અને 5 GHz (ઝડપી સ્પીડ).\n• સિક્યોરિટી: WPA2 અને WPA3 સિક્યોર પ્રોટોકોલ છે.\n• બ્લૂટૂથ પેરિંગ: બંને સાધનો વચ્ચે સિક્યોર કનેક્શન બનાવે છે.\n• એરપ્લેન મોડ: તમામ વાયરલેસ સિગ્નલ એકસાથે બંધ કરે છે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch4/ch4_t6_wifi_bluetooth.jpg",
                    imageCaption = LocalizedText("Windows Wi-Fi Settings: Scanning SSIDs, WPA2/WPA3 Security Key & 2.4/5 GHz Bands", "विंडोज़ वाई-फाई सेटिंग्स: SSID स्कैन, WPA2/WPA3 सुरक्षा कुंजी एवं 2.4/5 GHz बैंड", "વિન્ડોઝ વાઇ-ફાઇ સેટિંગ્સ: SSID સ્કેન, WPA2/WPA3 પાસવર્ડ અને 2.4/5 GHz બેન્ડ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Open Quick Settings", "त्वरित सेटिंग्स खोलें", "ક્વિક સેટિંગ્સ ખોલો"), LocalizedText("Press Win + A to bring up Action Center / Quick Settings. Verify Wi-Fi and Bluetooth icons are toggled On.", "Win + A दबाएँ। वाई-फाई और ब्लूटूथ चालू होने की पुष्टि करें।", "Win + A દબાવી Quick Settings ખોલી વાઇ-ફાઇ અને બ્લૂટૂથ ઓન કરો.")),
                PracticalProcedureStep(2, LocalizedText("Scan & Connect Wi-Fi", "वाई-फाई स्कैन करें और कनेक्ट करें", "વાઇ-ફાઇ સાથે કનેક્ટ થાઓ"), LocalizedText("Click arrow next to Wi-Fi icon. Select 'COPA_LAB_WIFI', check 'Connect automatically', enter security key, and click Next.", "वाई-फाई सूची से नेटवर्क चुनें, पासवर्ड दर्ज करें और कनेक्ट करें।", "નેટવર્ક લિસ્ટમાંથી વાઇ-ફાઇ પસંદ કરી પાસવર્ડ નાખી કનેક્ટ કરો.")),
                PracticalProcedureStep(3, LocalizedText("Pair Bluetooth Device", "ब्लूटूथ डिवाइस जोड़ें", "બ્લૂટૂથ ડિવાઇસ પેર કરો"), LocalizedText("Turn on Bluetooth headset/mouse in discovery mode. Go to Settings > Bluetooth & devices > 'Add device' > 'Bluetooth'.", "ब्लूटूथ हेडसेट चालू करें। Settings > Bluetooth > 'Add device' चुनें।", "ડિવાઇસ ઓન કરી Settings > Bluetooth > Add Device પર ક્લિક કરો.")),
                PracticalProcedureStep(4, LocalizedText("Complete Pairing", "पेयरिंग पूर्ण करें", "પેરિંગ પૂર્ણ કરો"), LocalizedText("Select discovered device name. Confirm PIN if prompted. Verify status changes to 'Connected audio / mic'.", "खोजे गए डिवाइस पर क्लिक करें। स्थिति 'Connected' होने की पुष्टि करें।", "લિસ્ટમાંથી ડિવાઇસ પસંદ કરી પેરિંગ પૂર્ણ કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch4/ch4_t6_bluetooth_pair.jpg",
            imageCaption = LocalizedText("Windows Bluetooth & Devices: Adding & Pairing Wireless Headset, Mouse & Keyboard", "विंडोज़ ब्लूटूथ और डिवाइस: वायरलेस हेडसेट, माउस एवं कीबोर्ड पेयरिंग कंसोल", "વિન્ડોઝ બ્લૂટૂથ અને ડિવાઇસ: વાયરલેસ હેડસેટ, માઉસ અને કીબોર્ડ પેરિંગ"),
            precautions = listOf(
                LocalizedText("Never connect to open, unencrypted public Wi-Fi without a trusted VPN; traffic can be intercepted.", "विश्वसनीय वीपीएन के बिना खुले, असुरक्षित सार्वजनिक वाई-फाई से कभी न जुड़ें।", "પાસવર્ડ વગરના અજાણ્યા પબ્લિક વાઇ-ફાઇ સાથે ક્યારેય બેંકિંગ કામ ન કરવું.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Turn off Bluetooth in public transit when not in active use to avoid bluejacking.", "उपयोग में न होने पर सार्वजनिक स्थानों पर ब्लूटूथ बंद रखें।", "જરૂર ન હોય ત્યારે પબ્લિક પ્લેસમાં બ્લૂટૂથ બંધ રાખો."),
                    LocalizedText("Do not save Wi-Fi passwords on public shared loaner computers.", "सार्वजनिक साझा कंप्यूटरों पर वाई-फाई पासवर्ड न सहेजें।", "લેબના કમ્પ્યુટરમાં પર્સનલ વાઇ-ફાઇ પાસવર્ડ સેવ ન કરવો.")
                )
            ),
            result = LocalizedText(
                "Successfully configured Wi-Fi wireless networking, verified internet connectivity, and paired Bluetooth wireless peripheral accessories.",
                "वाई-फाई वायरलेस नेटवर्किंग सफलतापूर्वक कॉन्फ़िगर की गई और ब्लूटूथ बाह्य उपकरणों को जोड़ा गया।",
                "વાઇ-ફાઇ નેટવર્ક કનેક્શન અને બ્લૂટૂથ ડિવાઇસ પેરિંગ સફળતાપૂર્વક પૂર્ણ કર્યું."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is the typical range of a Class 2 Bluetooth device?", "क्लास 2 ब्लूटूथ डिवाइस की सामान्य सीमा क्या है?", "ક્લાસ 2 બ્લૂટૂથની સામાન્ય રેન્જ કેટલી હોય છે?"), LocalizedText("Approximately 10 meters (33 feet).", "लगभग 10 मीटर (33 फीट)।", "આશરે 10 મીટર (33 ફીટ).")),
                PracticalVivaQuestion(2, LocalizedText("What is the shortcut to open Action Center / Quick Settings?", "क्विक सेटिंग्स खोलने का शॉर्टकट क्या है?", "ક્વિક સેટિંગ્સ પેનલ ખોલવાનો શોર્ટકટ કયો છે?"), LocalizedText("Win + A opens Quick Settings.", "Win + A त्वरित सेटिंग्स खोलता है।", "Win + A સીધું ક્વિક સેટિંગ્સ પેનલ ખોલે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("5 GHz Wi-Fi provides much faster data transfer rates compared to crowded 2.4 GHz bands.", "5 GHz वाई-फाई 2.4 GHz की तुलना में बहुत तेज़ डेटा दर प्रदान करता है।", "5 GHz વાઇ-ફાઇ 2.4 GHz કરતા વધુ સ્પીડ આપે છે."),
                LocalizedText("WPA3 provides individualized data encryption even on open networks via OWE.", "WPA3 बेहतर डेटा एन्क्रिप्शन प्रदान करता है।", "WPA3 એ સૌથી આધુનિક અને સુરક્ષિત એન્ક્રિપ્શન છે.")
            )
        ),

        // Topic 7: Install Drivers for printer, scanner, webcam, DVD
        PracticalTopic(
            id = 7,
            topicNumber = "4.7",
            title = LocalizedText(
                "Install Drivers for printer, scanner, webcam, DVD",
                "प्रिंटर, स्कैनर, वेबकैम और डीवीडी के लिए ड्राइवर स्थापित करना",
                "પ્રિન્ટર, સ્કેનર, વેબકેમ અને DVD માટે ડ્રાઇવર્સ ઇન્સ્ટોલ કરવા"
            ),
            shortDescription = LocalizedText(
                "Locate manufacturer INF/setup packages, install drivers via Device Manager, update firmware, and resolve device errors.",
                "निर्माता INF/सेटअप पैकेज स्थापित करें, डिवाइस मैनेजर द्वारा ड्राइवर अपडेट करें और त्रुटियों का समाधान करें।",
                "ડિવાઇસ મેનેજર વડે પ્રિન્ટર, સ્કેનર અને વેબકેમના ડ્રાઇવર્સ યોગ્ય રીતે ઇન્સ્ટોલ કરવા."
            ),
            aim = LocalizedText(
                "To install, update, and manage hardware device drivers for peripheral devices (printers, flatbed scanners, USB webcams, optical DVD drives) using Windows Update and Device Manager.",
                "विंडोज़ अपडेट और डिवाइस मैनेजर का उपयोग करके प्रिंटर, स्कैनर, वेबकैम और डीवीडी ड्राइव के लिए हार्डवेयर डिवाइस ड्राइवरों को स्थापित और प्रबंधित करना।",
                "પ્રિન્ટર, સ્કેનર અને વેબકેમ જેવા હાર્ડવેર પાર્ટ્સના ડ્રાઇવર્સ ડિવાઇસ મેનેજર દ્વારા ઇન્સ્ટોલ અને અપડેટ કરવાનું શીખવું."
            ),
            learningObjectives = listOf(
                LocalizedText("Understand device driver role as hardware abstraction software.", "हार्डवेयर और ओएस के बीच अनुवादक के रूप में डिवाइस ड्राइवर की भूमिका समझें।", "હાર્ડવેર અને OS વચ્ચે ડ્રાઇવરની ભૂમિકા સમજો."),
                LocalizedText("Identify missing drivers indicated by yellow exclamation marks in Device Manager.", "डिवाइस मैनेजर में पीले विस्मयादिबोधक चिह्न द्वारा अज्ञात डिवाइस पहचानें।", "ડિવાઇસ મેનેજરમાં પીળા ચિહ્ન વાળા અનનોન ડિવાઇસ ઓળખો."),
                LocalizedText("Install drivers manually using 'Have Disk' / INF files or automated vendor executables.", "INF फ़ाइलों या स्वचालित निष्पादन योग्य फ़ाइलों से ड्राइवर स्थापित करें।", "INF ફાઇલો અથવા સેટઅપ ફાઇલ દ્વારા ડ્રાઇવર ઇન્સ્ટોલ કરો.")
            ),
            requirements = listOf(
                LocalizedText("PC running Windows 10/11", "विंडोज़ 10/11 युक्त पीसी", "વિન્ડોઝ 10/11 ધરાવતું કમ્પ્યુટર"),
                LocalizedText("External USB Printer/Scanner or Webcam hardware", "प्रिंटर/स्कैनर या वेबकैम हार्डवेयर", "USB પ્રિન્ટર/સ્કેનર અથવા વેબકેમ"),
                LocalizedText("Driver installation CD/DVD or downloaded manufacturer packages (.inf/.exe)", "निर्माता ड्राइवर पैकेज", "ડ્રાઇવર સેટઅપ પેકેજ")
            ),
            introduction = LocalizedText(
                "A device driver is specialized software that enables the operating system to communicate with hardware peripherals. Without an appropriate driver, Windows cannot control printer motors, scanner sensors, or webcam video chips.",
                "डिवाइस ड्राइवर विशेष सॉफ़्टवेयर है जो ऑपरेटिंग सिस्टम को हार्डवेयर बाह्य उपकरणों के साथ संवाद करने में सक्षम बनाता है। बिना ड्राइवर के हार्डवेयर काम नहीं कर सकता।",
                "ડ્રાઇવર એ કમ્પ્યુટર અને હાર્ડવેર પાર્ટ્સ વચ્ચે વાતચીત કરાવતો ખાસ પ્રોગ્રામ છે. ડ્રાઇવર વગર પ્રિન્ટર કે વેબકેમ ચાલુ થતા નથી."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Driver Architecture & Rollback", "ड्राइवर आर्किटेक्चर और रोलबैक", "ડ્રાઇવર આર્કિટેક્ચર અને રોલબેક"),
                    content = LocalizedText(
                        "• INF File: Plain text setup information file containing hardware IDs (VEN_xxxx&DEV_xxxx) and registry directions.\n• WHQL (Windows Hardware Quality Labs): Microsoft certified digitally signed drivers.\n• Driver Roll Back: Reverts a recently updated driver to its prior working state if instability occurs.\n• Windows Update Optional Updates: Driver updates provided automatically under Settings > Windows Update > Advanced options.",
                        "• INF फ़ाइल: हार्डवेयर आईडी युक्त टेक्स्ट फ़ाइल।\n• WHQL: माइक्रोसॉफ्ट प्रमाणित डिजिटल हस्ताक्षरित ड्राइवर।\n• Roll Back Driver: अस्थिरता होने पर ड्राइवर को पुरानी कार्यशील स्थिति में लौटाता है।\n• Windows Update: वैकल्पिक ड्राइवर अपडेट प्रदान करता है।",
                        "• INF ફાઇલ: હાર્ડવેર આઇડી ધરાવતી સેટઅપ ફાઇલ.\n• WHQL: માઇક્રોસોફ્ટ સર્ટિફાઇડ ડ્રાઇવર.\n• Roll Back Driver: નવો ડ્રાઇવર બગડે તો જૂનો ડ્રાઇવર પાછો લાવવા માટે.\n• Windows Update માંથી પણ ડ્રાઇવર અપડેટ થઈ શકે છે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch4/ch4_t7_device_drivers.jpg",
                    imageCaption = LocalizedText("Windows Device Manager (devmgmt.msc): Hardware Tree, Warning Icons & Driver Update", "विंडोज़ डिवाइस मैनेजर (devmgmt.msc): हार्डवेयर ट्री, चेतावनी चिह्न एवं ड्राइवर अपडेट", "વિન્ડોઝ ડિવાઇસ મેનેજર (devmgmt.msc): હાર્ડવેર ટ્રી, વોર્નિંગ આઇકોન અને ડ્રાઇવર અપડેટ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Inspect Device Manager", "डिवाइस मैनेजर का निरीक्षण करें", "ડિવાઇસ મેનેજર તપાસો"), LocalizedText("Plug in hardware. Open devmgmt.msc. Look under 'Other devices' or 'Imaging devices' for yellow warning icon.", "हार्डवेयर कनेक्ट करें। devmgmt.msc खोलें। पीले चेतावनी आइकन की जाँच करें।", "હાર્ડવેર જોડી devmgmt.msc ખોલો અને પીળા આઇકોન વાળી એરર જુઓ.")),
                PracticalProcedureStep(2, LocalizedText("Run Driver Update Wizard", "ड्राइवर अपडेट विज़ार्ड चलाएँ", "ડ્રાઇવર અપડેટ વિઝાર્ડ ચલાવો"), LocalizedText("Right-click device > select 'Update driver'. Choose 'Browse my computer for drivers'.", "डिवाइस पर राइट-क्लिक करें > 'Update driver' > 'Browse my computer' चुनें।", "ડિવાઇસ પર રાઇટ-ક્લિક કરી 'Update driver' > 'Browse my computer' પસંદ કરો.")),
                PracticalProcedureStep(3, LocalizedText("Locate Driver Folder", "ड्राइवर फ़ोल्डर का चयन करें", "ડ્રાઇવર ફોલ્ડર બતાવો"), LocalizedText("Click 'Browse', point to the unzipped driver folder containing .inf files, check 'Include subfolders', and click Next.", "ड्राइवर फ़ोल्डर चुनें, 'Include subfolders' चेक करें और Next क्लिक करें।", "Browse કરી ડ્રાઇવર ફોલ્ડર પસંદ કરી Next આપો.")),
                PracticalProcedureStep(4, LocalizedText("Verify Device Operation", "डिवाइस संचालन सत्यापित करें", "ડિવાઇસ ચકાસો"), LocalizedText("Ensure device shifts to clean category (e.g. 'Print queues' or 'Cameras') without warning icons. Test device.", "सुनिश्चित करें कि डिवाइस बिना चेतावनी के सही श्रेणी में आ गया है। परीक्षण करें।", "ડિવાઇસ યોગ્ય કેટેગરીમાં આવી ગયું છે તેની ખાતરી કરી ટેસ્ટ કરો."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch4/ch4_t7_printer_driver_install.jpg",
            imageCaption = LocalizedText("Peripheral Driver Properties & INF Installation: Printer, Scanner, Webcam & Rollback", "पेरिफेरल ड्राइवर गुण एवं INF संस्थापन: प्रिंटर, स्कैनर, वेबकैम एवं रोलबैक", "પેરિફેરલ ડ્રાઇવર પ્રોપર્ટીઝ અને INF ઇન્સ્ટોલેશન: પ્રિન્ટર, સ્કેનર, વેબકેમ અને રોલબેક"),
            precautions = listOf(
                LocalizedText("Never download drivers from shady third-party driver-updater tools; they often install trojans and corrupted drivers.", "संदेहास्पद तृतीय-पक्ष ड्राइवर-अपडेटर टूल से कभी ड्राइवर न लें।", "અજાણી વેબસાઇટ્સ પરથી ડ્રાઇવર સોફ્ટવેર ડાઉનલોડ કરશો નહીં.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Download device drivers strictly from the official manufacturer support portal (HP, Canon, Logitech, etc.).", "हमेशा आधिकारिक निर्माता सहायता पोर्टल से ही ड्राइवर डाउनलोड करें।", "હંમેશા કંપનીની સત્તાવાર વેબસાઇટ પરથી જ ડ્રાઇવર ડાઉનલોડ કરો."),
                    LocalizedText("Do not unplug peripheral cables while driver installation or firmware update is active.", "ड्राइवर स्थापना के दौरान केबल कभी न निकालें।", "ડ્રાઇવર ઇન્સ્ટોલેશન ચાલુ હોય ત્યારે કેબલ ખેંચશો નહીં.")
                )
            ),
            result = LocalizedText(
                "Successfully identified hardware devices in Device Manager, installed appropriate device drivers, and verified peripheral functionality.",
                "डिवाइस मैनेजर में हार्डवेयर की पहचान की गई, ड्राइवर स्थापित किए गए और कार्यक्षमता सत्यापित की गई।",
                "ડિવાઇસ મેનેજર દ્વારા વિવિધ હાર્ડવેર પાર્ટ્સના ડ્રાઇવર્સ સફળતાપૂર્વક ઇન્સ્ટોલ અને ચકાસણી કર્યા."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What does a yellow exclamation mark in Device Manager indicate?", "डिवाइस मैनेजर में पीला विस्मयादिबोधक चिह्न क्या दर्शाता है?", "ડિવાઇસ મેનેજરમાં પીળું એક્સક્લેમેશન ચિહ્ન શું દર્શાવે છે?"), LocalizedText("It indicates the device has a driver problem, missing driver, or resource conflict.", "यह दर्शाता है कि डिवाइस में ड्राइवर की समस्या या गायब ड्राइवर है।", "તે દર્શાવે છે કે આ હાર્ડવેરનો ડ્રાઇવર ઇન્સ્ટોલ કરેલો નથી અથવા ખામીયુક્ત છે.")),
                PracticalVivaQuestion(2, LocalizedText("What is the function of 'Roll Back Driver'?", "'Roll Back Driver' का क्या कार्य है?", "Roll Back Driver નું કાર્ય શું છે?"), LocalizedText("It uninstalls the current driver and restores the previously working version.", "यह वर्तमान ड्राइवर को हटाकर पिछले कार्यशील संस्करण को पुनर्स्थापित करता है।", "તે નવા અપડેટ થયેલા ડ્રાઇવરને હટાવી જૂનો ડ્રાઇવર પાછો લાવે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("Plug and Play (PnP) enables Windows to automatically detect new hardware when plugged in.", "प्लग एंड प्ले (PnP) कनेक्ट होने पर विंडोज़ को स्वचालित रूप से हार्डवेयर का पता लगाने देता है।", "Plug and Play વડે કમ્પ્યુટર આપમેળે નવું હાર્ડવેર શોધી લે છે."),
                LocalizedText("Hardware IDs (Vendor ID and Device ID) can be checked in Device Properties > Details tab.", "हार्डवेयर आईडी को डिवाइस गुण > विवरण टैब में देखा जा सकता है।", "હાર્ડવેર આઇડી Details ટેબમાંથી મેળવી શકાય છે.")
            )
        ),

        // Topic 8: ISO image creation – Flash drive
        PracticalTopic(
            id = 8,
            topicNumber = "4.8",
            title = LocalizedText(
                "ISO image creation – Flash drive",
                "ISO छवि निर्माण - फ्लैश ड्राइव",
                "ISO ઇમેજ બનાવવી - ફ્લેશ ડ્રાઇવ"
            ),
            shortDescription = LocalizedText(
                "Create bootable USB drives from Windows ISO files using Rufus or Media Creation Tool with UEFI/GPT partition schemes.",
                "Rufus या मीडिया क्रिएशन टूल का उपयोग करके Windows ISO से बूट करने योग्य USB ड्राइव बनाएँ।",
                "Rufus અથવા મીડિયા ક્રિએશન ટૂલ વડે ISO ફાઇલમાંથી બૂટેબલ USB પેન ડ્રાઇવ બનાવવી."
            ),
            aim = LocalizedText(
                "To create a UEFI bootable USB flash drive from an official operating system ISO image file using Rufus utility, configure GPT partition schemes, and verify bootability.",
                "Rufus उपयोगिता का उपयोग करके आधिकारिक ओएस ISO फ़ाइल से एक बूट करने योग्य USB ड्राइव बनाना, GPT विभाजन योजना कॉन्फ़िगर करना और बूट क्षमता सत्यापित करना।",
                "Rufus ટૂલ દ્વારા ISO ફાઇલમાંથી બૂટેબલ પેન ડ્રાઇવ બનાવવી અને GPT/UEFI સેટિંગ્સ સમજી બૂટ ચકાસવું."
            ),
            learningObjectives = listOf(
                LocalizedText("Understand ISO disc image container format (.iso).", "ISO डिस्क छवि प्रारूप (.iso) को समझें।", "ISO ડિસ્ક ઇમેજ ફાઇલ ફોર્મેટ (.iso) સમજો."),
                LocalizedText("Configure Rufus: Partition scheme (GPT), Target system (UEFI non-CSM), and File system (NTFS/FAT32).", "Rufus कॉन्फ़िगर करें: GPT, UEFI, और फ़ाइल सिस्टम।", "Rufus માં GPT અને UEFI સેટિંગ્સ કરો."),
                LocalizedText("Test created flash drive via Boot Selection Menu (F12/Esc).", "बूट मेनू द्वारा बनाई गई फ्लैश ड्राइव का परीक्षण करें।", "બૂટ મેનૂ (F12) માં પેન ડ્રાઇવ બૂટેબલ છે કે નહીં તે ચકાસો.")
            ),
            requirements = listOf(
                LocalizedText("Windows PC with administrator privileges", "व्यवस्थापक अधिकारों वाला विंडोज़ पीसी", "એડમિન હકો ધરાવતું વિન્ડોઝ પીસી"),
                LocalizedText("8GB or 16GB USB 3.0 Flash Drive (empty / formatted)", "8GB या 16GB USB फ्लैश ड्राइव", "8GB અથવા 16GB USB પેન ડ્રાઇવ"),
                LocalizedText("Windows 10/11 ISO file and Rufus executable utility", "Windows ISO फ़ाइल और Rufus उपयोगिता", "Windows ISO ફાઇલ અને Rufus ટૂલ")
            ),
            introduction = LocalizedText(
                "An ISO image is an exact digital archive sector-by-sector copy of an optical disc. Flashing an ISO file to a USB pen drive using tools like Rufus or Microsoft Media Creation Tool creates a bootable drive required for PC building and OS repair.",
                "ISO छवि ऑप्टिकल डिस्क की सटीक डिजिटल प्रतिलिपि है। Rufus जैसे टूल द्वारा USB ड्राइव में ISO फ़्लैश करने से बूट करने योग्य ड्राइव बनती है।",
                "ISO ફાઇલ સમગ્ર ઓપરેટિંગ સિસ્ટમનો ડિજિટલ સેટઅપ સંગ્રહ છે. Rufus ટૂલ વડે તેને પેન ડ્રાઇવમાં રાઇટ કરીને બૂટેબલ બનાવી શકાય છે."
            ),
            detailedExplanation = listOf(
                PracticalExplanationSection(
                    heading = LocalizedText("Rufus Configuration Matrix", "Rufus कॉन्फ़िगरेशन मैट्रिक्स", "Rufus કોન્ફિગરેશન મેટ્રિક્સ"),
                    content = LocalizedText(
                        "• Device: Target USB pen drive (Caution: will be fully formatted!).\n• Boot selection: Click 'SELECT' and browse to the downloaded Windows ISO file.\n• Partition scheme: Select 'GPT' for modern UEFI computers; select 'MBR' only for legacy BIOS systems older than 2012.\n• Target system: 'UEFI (non CSM)'.\n• Volume label: e.g. 'WIN11_INSTALL'.\n• File system: Automatically set (Large FAT32 or NTFS).",
                        "• Device: लक्षित USB पेन ड्राइव (सावधानी: यह पूरी तरह से फ़ॉर्मेट हो जाएगी!)।\n• Boot selection: 'SELECT' पर क्लिक करें और Windows ISO फ़ाइल चुनें।\n• Partition scheme: आधुनिक UEFI कंप्यूटर के लिए 'GPT' चुनें; पुराने BIOS के लिए 'MBR'।\n• Target system: 'UEFI (non CSM)'।\n• Volume label: जैसे 'WIN11_INSTALL'।",
                        "• Device: ટાર્ગેટ USB પેન ડ્રાઇવ (બધો ડેટા ફોર્મેટ થશે!).\n• Boot selection: SELECT પર ક્લિક કરી ISO ફાઇલ પસંદ કરો.\n• Partition scheme: આધુનિક PC માટે GPT પસંદ કરો; જૂના PC માટે MBR.\n• Target system: UEFI (non CSM).\n• START પર ક્લિક કરતા બૂટેબલ પેન ડ્રાઇવ બનશે."
                    ),
                    imageAssetPath = "file:///android_asset/practical/ch4/ch4_t8_iso_bootable_usb.jpg",
                    imageCaption = LocalizedText("Rufus Bootable USB Utility: Windows ISO Selection, GPT Partition & UEFI Target", "Rufus बूट करने योग्य USB उपयोगिता: Windows ISO चयन, GPT विभाजन एवं UEFI लक्ष्य", "Rufus બૂટેબલ USB ટૂલ: Windows ISO પસંદગી, GPT પાર્ટીશન અને UEFI ટાર્ગેટ")
                )
            ),
            procedureSteps = listOf(
                PracticalProcedureStep(1, LocalizedText("Insert Flash Drive & Launch Rufus", "फ्लैश ड्राइव डालें और Rufus लॉन्च करें", "પેન ડ્રાઇવ જોડી Rufus ખોલો"), LocalizedText("Plug in 16GB flash drive. Run 'rufus.exe' as Administrator. Verify Device shows your flash drive.", "16GB पेन ड्राइव प्लग करें। 'rufus.exe' चलाएँ। डिवाइस में अपनी पेन ड्राइव की पुष्टि करें।", "16GB પેન ડ્રાઇવ જોડી rufus.exe એડમિન તરીકે ચલાવો.")),
                PracticalProcedureStep(2, LocalizedText("Select ISO Image", "ISO छवि का चयन करें", "ISO ફાઇલ પસંદ કરો"), LocalizedText("Click 'SELECT' button. Browse and pick the Windows 10/11 official ISO image.", "'SELECT' पर क्लिक करें और विंडोज़ आधिकारिक ISO छवि चुनें।", "'SELECT' બટન દબાવી ડાઉનલોડ કરેલ વિન્ડોઝ ISO ફાઇલ પસંદ કરો.")),
                PracticalProcedureStep(3, LocalizedText("Set GPT & UEFI Target", "GPT और UEFI लक्ष्य सेट करें", "GPT અને UEFI સેટ કરો"), LocalizedText("Ensure 'Partition scheme' is set to GPT, and Target system is 'UEFI (non CSM)'.", "सुनिश्चित करें कि विभाजन योजना GPT और लक्ष्य UEFI है।", "પાર્ટીશન સ્કીમ GPT અને ટાર્ગેટ સિસ્ટમ UEFI રાખો.")),
                PracticalProcedureStep(4, LocalizedText("Flash Image to USB", "छवि को USB में फ्लैश करें", "ઇમેજ રાઇટ કરો"), LocalizedText("Click 'START'. Read warning that all USB data will be destroyed. Click OK. Wait for progress bar to reach 100% 'READY'.", "'START' पर क्लिक करें। चेतावनी पर OK करें। प्रगति बार 100% 'READY' होने तक प्रतीक्षा करें।", "'START' પર ક્લિક કરો. વોર્નિંગ પર OK આપો. ૧૦૦% 'READY' થાય એટલે USB તૈયાર છે."))
            ),
            imageAssetPath = "file:///android_asset/practical/ch4/ch4_t8_iso_verify_mount.jpg",
            imageCaption = LocalizedText("Verifying Bootable USB Contents (EFI/boot, sources/install.wim) & F12 Boot Menu", "बूट करने योग्य USB सामग्री (EFI/boot, install.wim) एवं F12 बूट मेनू सत्यापन", "બૂટેબલ USB ફાઇલો (EFI/boot, install.wim) અને F12 બૂટ મેનૂ ચકાસણી"),
            precautions = listOf(
                LocalizedText("DATA LOSS WARNING: Writing an ISO completely formats the USB flash drive, erasing all pre-existing files on it. Double check selected drive letter before clicking START.", "डेटा हानि चेतावनी: ISO लिखने से USB ड्राइव पूरी तरह से प्रारूपित हो जाती है। START दबाने से पहले ड्राइव अक्षर दोबारा जांचें।", "ડેટા લોસ ચેતવણી: ISO રાઇટ કરવાથી પેન ડ્રાઇવનો જૂનો તમામ ડેટા ભૂંસાઈ જશે. યોગ્ય ડ્રાઇવ લેટર પસંદ કરો.")
            ),
            dosAndDonts = listOf(
                Pair(
                    LocalizedText("Always choose GPT partition scheme when making installers for modern laptops and PCs.", "आधुनिक कंप्यूटरों के लिए हमेशा GPT विभाजन योजना चुनें।", "આધુનિક કમ્પ્યુટર્સ માટે હંમેશા GPT પાર્ટીશન સ્કીમ પસંદ કરો."),
                    LocalizedText("Do not unplug the USB drive midway while Rufus is writing blocks.", "Rufus द्वारा लिखते समय USB ड्राइव को कभी बीच में न निकालें।", "Rufus પ્રોસેસ ચાલુ હોય ત્યારે પેન ડ્રાઇવ ક્યારેય ખેંચશો નહીં.")
                )
            ),
            result = LocalizedText(
                "Successfully created a UEFI bootable USB flash drive from an operating system ISO file using Rufus, and verified boot menu recognition.",
                "Rufus का उपयोग करके ओएस ISO फ़ाइल से एक बूट करने योग्य USB ड्राइव सफलतापूर्वक बनाई गई और बूट मेनू में सत्यापित की गई।",
                "ISO ફાઇલમાંથી બૂટેબલ પેન ડ્રાઇવ બનાવવાની પદ્ધતિ સફળતાપૂર્વક પૂર્ણ કરી અને બૂટિંગ ચકાસ્યું."
            ),
            vivaQuestions = listOf(
                PracticalVivaQuestion(1, LocalizedText("What is an ISO file?", "ISO फ़ाइल क्या है?", "ISO ફાઇલ શું છે?"), LocalizedText("An ISO image is an exact digital archive file replicating an entire optical disc.", "ISO छवि एक ऑप्टिकल डिस्क की पूरी डिजिटल प्रतिलिपि है।", "ISO એ આખી ડિસ્કનો સંગ્રહ કરતી સિંગલ ડિજિટલ ઇમેજ ફાઇલ છે.")),
                PracticalVivaQuestion(2, LocalizedText("Why is GPT partition scheme preferred over MBR in Rufus for new PCs?", "नए पीसी के लिए Rufus में MBR की तुलना में GPT को प्राथमिकता क्यों दी जाती है?", "નવા કમ્પ્યુટર્સ માટે Rufus માં GPT કેમ પસંદ કરવામાં આવે છે?"), LocalizedText("Modern computers use UEFI firmware with Secure Boot, which requires GPT boot partitions.", "आधुनिक कंप्यूटर सिक्योर बूट वाले UEFI फ़र्मवेयर का उपयोग करते हैं, जिसके लिए GPT आवश्यक है।", "આધુનિક PC માં UEFI અને સિક્યોર બૂટ હોય છે જે ફક્ત GPT સપોર્ટ કરે છે."))
            ),
            importantPoints = listOf(
                LocalizedText("Microsoft Media Creation Tool creates bootable USB drives directly without needing separate ISO download.", "मीडिया क्रिएशन टूल बिना अलग ISO डाउनलोड के सीधे बूट करने योग्य USB बनाता है।", "Media Creation Tool સીધી ઇન્ટરનેટ પરથી બૂટેબલ પેન ડ્રાઇવ બનાવી આપે છે."),
                LocalizedText("Ventoy is a multi-boot tool that allows booting multiple different ISOs by simply copying files.", "Ventoy एक मल्टी-बूट टूल है जो फ़ाइलों को कॉपी करके कई ISO बूट करने की अनुमति देता है।", "Ventoy વડે એક જ પેન ડ્રાઇવમાં એકથી વધુ ISO ફાઇલો રાખી શકાય છે.")
            )
        )
    )

    fun getTopicById(id: Int): PracticalTopic? = getTopics().find { it.id == id }
}
