package com.example.practical.data

import com.example.lesson.model.LocalizedText
import com.example.practical.model.PracticalExplanationSection
import com.example.practical.model.PracticalObservationTable
import com.example.practical.model.PracticalProcedureStep
import com.example.practical.model.PracticalTopic
import com.example.practical.model.PracticalVivaQuestion

object PracticalChapter6Data {

    // Topic 1: Installation of Ubuntu Linux Operating System
    private val topic1 = PracticalTopic(
        id = 1,
        topicNumber = "6.1",
        title = LocalizedText(
            "Installation of Ubuntu Linux Operating System",
            "उबंटू लिनक्स ऑपरेटिंग सिस्टम की स्थापना",
            "ઉબુન્ટુ લિનક્સ ઓપરેટિંગ સિસ્ટમનું ઇન્સ્ટોલેશન"
        ),
        shortDescription = LocalizedText(
            "Install Ubuntu Linux in a safe virtual machine (VirtualBox) or dual-boot lab environment, configure language, timezone, user accounts, and verify first login.",
            "सुरक्षित वर्चुअल मशीन (VirtualBox) में उबंटू लिनक्स स्थापित करें, भाषा, समय क्षेत्र, उपयोगकर्ता खाता कॉन्फ़िगर करें और पहले लॉगिन को सत्यापित करें।",
            "સુરક્ષિત વર્ચ્યુઅલ મશીન (VirtualBox) માં ઉબુન્ટુ લિનક્સ ઇન્સ્ટોલ કરો, ભાષા, ટાઈમઝોન, યુઝર એકાઉન્ટ સેટ કરો અને પ્રથમ લોગિન ચકાસો."
        ),
        aim = LocalizedText(
            "To install the Ubuntu Linux operating system in a safe educational virtual machine or demonstration PC, configure installation options, create an administrative user account, and complete initial desktop setup.",
            "सुरक्षित शैक्षणिक वर्चुअल मशीन या प्रदर्शन पीसी में उबंटू लिनक्स ऑपरेटिंग सिस्टम स्थापित करना, संस्थापन विकल्पों को कॉन्फ़िगर करना, प्रशासनिक खाता बनाना और प्रारंभिक डेस्कटॉप सेटअप पूर्ण करना।",
            "શૈક્ષણિક વર્ચ્યુઅલ મશીન અથવા લેબ પીસીમાં ઉબુન્ટુ લિનક્સ ઓએસ ઇન્સ્ટોલ કરવું, ઇન્સ્ટોલેશન વિકલ્પો સેટ કરવા, એડમિન યુઝર બનાવવું અને ડેસ્કટોપ સેટઅપ પૂર્ણ કરવું."
        ),
        learningObjectives = listOf(
            LocalizedText("Understand the open-source Linux kernel and Ubuntu LTS distribution model.", "ओपन-सोर्स लिनक्स कर्नेल और उबंटू एलटीएस वितरण मॉडल को समझें।", "ઓપન-સોર્સ લિનક્સ કર્નલ અને ઉબુન્ટુ LTS ડિસ્ટ્રિબ્યુશન મોડલ સમજો."),
            LocalizedText("Configure VM hardware parameters (25 GB virtual storage, 4 GB RAM, UEFI/BIOS).", "वर्चुअल मशीन हार्डवेयर पैरामीटर (25 GB स्टोरेज, 4 GB रैम) कॉन्फ़िगर करें।", "વર્ચ્યુઅલ મશીનના હાર્ડવેર સેટિંગ્સ (25 GB સ્ટોરેજ, 4 GB રેમ) સેટ કરો."),
            LocalizedText("Select installation options (Minimal vs Normal, third-party media codecs).", "संस्थापन विकल्प (न्यूनतम बनाम सामान्य, तृतीय-पक्ष कोडेक) चुनें।", "ઇન્સ્ટોલેશન વિકલ્પો (Normal vs Minimal, મીડિયા કોડેક્સ) પસંદ કરો."),
            LocalizedText("Configure disk partitioning, Indian timezone (IST / Kolkata), and user credentials.", "डिस्क विभाजन, भारतीय समय क्षेत्र (IST) और उपयोगकर्ता क्रेडेंशियल कॉन्फ़िगर करें।", "ડિસ્ક પાર્ટીશન, ઇન્ડિયન ટાઈમઝોન અને યુઝર આઈડી પાસવર્ડ સેટ કરો."),
            LocalizedText("Complete first login to the GNOME desktop environment and verify system responsiveness.", "GNOME डेस्कटॉप पर पहला लॉगिन पूरा करें और सिस्टम प्रतिक्रियाशीलता सत्यापित करें।", "GNOME ડેસ્કટોપ પર સફળતાપૂર્વક પ્રથમ લોગિન કરી સિસ્ટમ ચકાસો.")
        ),
        requirements = listOf(
            LocalizedText("PC with 64-bit multi-core processor and hardware virtualization (VT-x/AMD-V) enabled", "वर्चुअलाइजेशन सक्षम 64-बिट मल्टी-कोर पीसी", "વર્ચ્યુઅલાઇઝેશન સક્ષમ 64-બીટ પીસી"),
            LocalizedText("Oracle VM VirtualBox or VMware Workstation Player software", "ओरेकल वीएम वर्चुअल बॉक्स या वीएमवेयर वर्कस्टेशन", "Oracle VM VirtualBox અથવા VMware સોફ્ટવેર"),
            LocalizedText("Official Ubuntu 22.04 LTS / 24.04 LTS 64-bit Desktop ISO image file", "आधिकारिक उबंटू डेस्कटॉप ISO छवि फ़ाइल", "સત્તાવાર ઉબુન્ટુ ડેસ્કટોપ 64-બીટ ISO ફાઇલ"),
            LocalizedText("At least 4 GB RAM and 25 GB free disk storage space", "कम से कम 4 GB रैम और 25 GB खाली डिस्क स्थान", "ઓછામાં ઓછી 4 GB રેમ અને 25 GB ખાલી સ્ટોરેજ જગ્યા")
        ),
        introduction = LocalizedText(
            "Ubuntu is an open-source, Debian-based Linux operating system widely celebrated for its stability, rock-solid security, and intuitive GNOME desktop interface. Developed by Canonical and a global community, Ubuntu Long Term Support (LTS) releases provide 5 years of enterprise security updates without licensing fees. Practicing installation inside a virtual machine ensures complete safety without risking pre-existing Windows OS files or personal student project data.",
            "उबंटू एक ओपन-सोर्स, डेबियन-आधारित लिनक्स ऑपरेटिंग सिस्टम है जो अपनी स्थिरता, मजबूत सुरक्षा और उपयोगकर्ता के अनुकूल GNOME डेस्कटॉप के लिए जाना जाता है। कैनोनिकल द्वारा विकसित, उबंटू एलटीएस संस्करण बिना किसी लाइसेंस शुल्क के 5 वर्षों तक सुरक्षा अपडेट प्रदान करते हैं। वर्चुअल मशीन में अभ्यास करने से मौजूदा विंडोज़ डेटा को कोई खतरा नहीं होता है।",
            "ઉબુન્ટુ એ ઓપન-સોર્સ અને ડેબિયન આધારિત વિશ્વસનીય લિનક્સ ઓપરેટિંગ સિસ્ટમ છે જે તેની સ્થિરતા, ઉત્કૃષ્ટ સુરક્ષા અને GNOME ડેસ્કટોપ માટે લોકપ્રિય છે. કેનોનિકલ દ્વારા તૈયાર થયેલ LTS વર્ઝન 5 વર્ષ માટે ફ્રી અપડેટ્સ આપે છે. વર્ચ્યુઅલ મશીનમાં પ્રેક્ટિસ કરવાથી મૂળ વિન્ડોઝ ફાઇલો કે ડેટાને કોઈ નુકસાન થતું નથી."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("Features of Ubuntu Linux & Open Source Architecture", "उबंटू लिनक्स की विशेषताएं और ओपन सोर्स आर्किटेक्चर", "ઉબુન્ટુ લિનક્સની વિશેષતાઓ અને ઓપન સોર્સ માળખું"),
                content = LocalizedText(
                    "• Linux Kernel: High performance, multi-user, multi-tasking core managing hardware drivers and memory.\n• Complete Independence: Zero software license fees, open source source-code transparency, and virus immunity.\n• GNOME Desktop: Clean visual workflow with Dash Dock, Activities Overview, and top system panel.\n• Comprehensive Repository: Over 50,000 tested packages available via APT and Snap Store.\n• Enterprise LTS Stability: Five years of guaranteed security patches and kernel maintenance.",
                    "• लिनक्स कर्नेल: हार्डवेयर ड्राइवर और मेमोरी का प्रबंधन करने वाला उच्च प्रदर्शन, बहु-उपयोगकर्ता कोर।\n• पूर्ण स्वतंत्रता: शून्य लाइसेंस शुल्क, ओपन सोर्स पारदर्शिता और वायरस से सुरक्षा।\n• GNOME डेस्कटॉप: डैश डॉक, गतिविधियां ओवरव्यू और शीर्ष सिस्टम पैनल के साथ आधुनिक इंटरफ़ेस।\n• सॉफ्टवेयर रिपॉजिटरी: APT और स्नैप स्टोर द्वारा 50,000 से अधिक सुरक्षित सॉफ्टवेयर पैकेज।\n• 5 वर्ष एलटीएस समर्थन: दीर्घकालिक उद्यम सुरक्षा अद्यतन।",
                    "• લિનક્સ કર્નલ: હાર્ડવેર અને મેમરી નિયંત્રિત કરતું પાવરફુલ, મલ્ટી-યુઝર અને મલ્ટી-ટાસ્કિંગ મુખ્ય એન્જિન.\n• લાયસન્સ ફ્રી: કોઈ લાયસન્સ ફી નહીં, પારદર્શક કોડ અને વાયરસ સામે કુદરતી રક્ષણ.\n• GNOME ડેસ્કટોપ: ડેશ ડોક, એક્ટિવિટીઝ અને ટોપ પેનલ સાથે આધુનિક ઈન્ટરફેસ.\n• વિશાળ રિપોઝિટરી: APT અને સ્નેપ સ્ટોર દ્વારા હજારો ફ્રી સોફ્ટવેર ઉપલબ્ધ.\n• 5 વર્ષ LTS સપોર્ટ: નિયમિત સિક્યોરિટી અપડેટ્સની ખાતરી."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t1_ubuntu_desktop.jpg",
                imageCaption = LocalizedText("Ubuntu Linux GNOME Desktop Environment: Dock, Top Bar, and Wallpaper", "उबंटू लिनक्स GNOME डेस्कटॉप वातावरण: डॉक, टॉप बार और वॉलपेपर", "ઉબુન્ટુ લિનક્સ GNOME ડેસ્કટોપ એન્વાયરમેન્ટ: ડોક, ટોપ બાર અને વોલપેપર")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("Installation Options & Wizard Selection", "संस्थापन विकल्प और विज़ार्ड चयन", "ઇન્સ્ટોલેશન વિકલ્પો અને વિઝાર્ડ સિલેક્શન"),
                content = LocalizedText(
                    "• Welcome Screen: Offers 'Try Ubuntu' (Live CD demonstration without changing disk) or 'Install Ubuntu'.\n• Keyboard Layout: Default English (US) with Indian Rupee and multilingual symbol mapping.\n• Updates and Other Software: 'Normal Installation' provides web browser, LibreOffice, games, and media players; 'Minimal Installation' provides core browser and basic system utilities only.\n• Third-Party Software Checkbox: Installs proprietary Wi-Fi firmware and MP3/H.264 multimedia codecs.",
                    "• वेलकम स्क्रीन: 'Try Ubuntu' (बिना बदलाव के लाइव चलाएँ) या 'Install Ubuntu' (हार्ड डिस्क में स्थापित करें)।\n• कीबोर्ड लेआउट: डिफ़ॉल्ट English (US)।\n• सॉफ्टवेयर प्रकार: 'Normal Installation' (ब्राउज़र, लिब्रेऑफिस, मीडिया प्लेयर) या 'Minimal Installation' (केवल मुख्य टूल्स)।\n• थर्ड-पार्टी सॉफ्टवेयर: वाई-फाई ड्राइवर और मल्टीमीडिया कोडेक्स स्थापित करने का विकल्प।",
                    "• વેલકમ સ્ક્રીન: 'Try Ubuntu' (હાર્ડ ડિસ્કમાં ફેરફાર વગર લાઈવ ચલાવો) અથવા 'Install Ubuntu' (કાયમી ઇન્સ્ટોલ કરો).\n• કીબોર્ડ લેઆઉટ: English (US) પસંદ કરો.\n• સોફ્ટવેર પ્રકાર: Normal Installation (બધા જરૂરી સોફ્ટવેર સાથે) અથવા Minimal Installation.\n• થર્ડ પાર્ટી ડ્રાઇવર: વાઇ-ફાઇ અને મલ્ટીમીડિયા કોડેક્સ સપોર્ટ."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t1_install_welcome.jpg",
                imageCaption = LocalizedText("Ubuntu Linux Installation Welcome Screen with Language Selection", "उबंटू लिनक्स संस्थापन स्वागत स्क्रीन (भाषा चयन के साथ)", "ઉબુન્ટુ લિનક્સ ઇન્સ્ટોલેશન વેલકમ સ્ક્રીન અને ભાષા પસંદગી")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("Safe Disk Partitioning & User Credential Configuration", "सुरक्षित डिस्क विभाजन और उपयोगकर्ता क्रेडेंशियल कॉन्फ़िगरेशन", "સુરક્ષિત ડિસ્ક પાર્ટીશન અને યુઝર એકાઉન્ટ સેટિંગ્સ"),
                content = LocalizedText(
                    "• Installation Type:\n  - 'Erase disk and install Ubuntu': Safe on dedicated Virtual Machines; completely allocates the virtual hard disk.\n  - 'Something else': Manual partition creation (ext4 root '/' partition, swap area, /home partition) for advanced dual-boot setups.\n• Who Are You? (User Profile):\n  - Your Name: Display label (e.g., COPA Student).\n  - Your Computer's Name: Network hostname (e.g., copa-vm).\n  - Username: Lowercase login identifier (e.g., student).\n  - Password: Secure passphrase with required confirmation.",
                    "• संस्थापन का प्रकार:\n  - 'Erase disk and install Ubuntu': वर्चुअल मशीन पर पूरी तरह सुरक्षित; वर्चुअल डिस्क आवंटित करता है।\n  - 'Something else': मैन्युअल विभाजन (ext4 रूट '/', स्वैप, /home)।\n• उपयोगकर्ता प्रोफ़ाइल (Who are you):\n  - आपका नाम, कंप्यूटर नाम (होस्टनेम), उपयोगकर्ता नाम (लॉगिन आईडी) और मजबूत पासवर्ड।",
                    "• ઇન્સ્ટોલેશન ટાઈપ:\n  - 'Erase disk and install Ubuntu': વર્ચ્યુઅલ મશીન માટે એકદમ સેફ વિકલ્પ.\n  - 'Something else': જાતે ext4 રૂટ '/' અને swap પાર્ટીશન બનાવવા માટે.\n• યુઝર માહિતી: નામ, કમ્પ્યુટર નેમ, યુઝરનેમ અને સિક્યોર પાસવર્ડ સેટ કરો."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t1_install_options.jpg",
                imageCaption = LocalizedText("Ubuntu Installation Type: Normal/Minimal and Disk Allocation Options", "उबंटू संस्थापन प्रकार: सामान्य/न्यूनतम और डिस्क आवंटन विकल्प", "ઉબુન્ટુ ઇન્સ્ટોલેશન ટાઈપ: Normal/Minimal અને ડિસ્ક પસંદગી")
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Configure Virtual Machine", "वर्चुअल मशीन कॉन्फ़िगर करें", "વર્ચ્યુઅલ મશીન બનાવો"), LocalizedText("Open VirtualBox. Click 'New', name it 'Ubuntu-COPA', set Type: Linux, Version: Ubuntu (64-bit), RAM: 4096 MB, Hard Disk: 25 GB VDI.", "VirtualBox खोलें। 'New' क्लिक करें, नाम 'Ubuntu-COPA' रखें, 4096 MB रैम और 25 GB वर्चुअल हार्ड डिस्क असाइन करें।", "VirtualBox માં New ક્લિક કરી 4096 MB રેમ અને 25 GB સ્ટોરેજ સાથે Ubuntu મશીન બનાવો.")),
            PracticalProcedureStep(2, LocalizedText("Attach ISO & Start Boot", "ISO संलग्न करें और बूट शुरू करें", "ISO ફાઇલ જોડી બૂટ કરો"), LocalizedText("Select VM > Settings > Storage > Optical Drive > choose Ubuntu ISO. Click Start to launch the installer.", "सेटिंग्स > स्टोरेज में जाकर उबंटू ISO चुनें। इंस्टॉलर शुरू करने के लिए Start पर क्लिक करें।", "સેટિંગ્સમાં જઈ ISO ફાઇલ સિલેક્ટ કરી Start બટન દબાવો.")),
            PracticalProcedureStep(3, LocalizedText("Select Welcome Option", "स्वागत विकल्प चुनें", "વેલકમ સ્ક્રીન પસંદ કરો"), LocalizedText("Select language 'English'. Click 'Install Ubuntu' to proceed to system deployment.", "भाषा 'English' चुनें। 'Install Ubuntu' पर क्लिक करें।", "'English' ભાષા પસંદ કરી 'Install Ubuntu' પર ક્લિક કરો.")),
            PracticalProcedureStep(4, LocalizedText("Configure Keyboard & Software", "कीबोर्ड और सॉफ्टवेयर कॉन्फ़िगर करें", "કીબોર્ડ અને સોફ્ટવેર સેટ કરો"), LocalizedText("Select English (US) layout. Choose 'Normal installation' and check 'Download updates while installing Ubuntu'.", "English (US) चुनें। 'Normal installation' चुनें और अपडेट चेकबॉक्स सक्षम करें।", "English (US) પસંદ કરી Normal Installation પર ટીક રાખો.")),
            PracticalProcedureStep(5, LocalizedText("Set Partition & Timezone", "विभाजन और समय क्षेत्र सेट करें", "પાર્ટીશન અને ટાઈમઝોન સેટ કરો"), LocalizedText("Select 'Erase disk and install Ubuntu' (virtual disk). Click 'Install Now' and 'Continue'. Select 'Kolkata' on the world map.", "'Erase disk' (वर्चुअल डिस्क) चुनें। 'Install Now' क्लिक करें। समय क्षेत्र में 'Kolkata' चुनें।", "વર્ચ્યુઅલ ડિસ્ક માટે Erase disk પસંદ કરી આગળ વધો અને ટાઈમઝોનમાં Kolkata સિલેક્ટ કરો.")),
            PracticalProcedureStep(6, LocalizedText("Create User & Complete Install", "उपयोगकर्ता बनाएँ और स्थापना पूर्ण करें", "યુઝર બનાવી ઇન્સ્ટોલેશન પૂરું કરો"), LocalizedText("Enter user name 'COPA Student', username 'copa', and secure password. Wait for file copy (100%), reboot VM, and log in to GNOME desktop.", "उपयोगकर्ता नाम और पासवर्ड दर्ज करें। फ़ाइल प्रतिलिपि पूरी होने पर रीबूट करें और डेस्कटॉप पर लॉगिन करें।", "યુઝરનેમ અને પાસવર્ડ આપી ઇન્સ્ટોલેશન પૂરું થવા દો. રીબૂટ કરી પ્રથમ લોગિન કરો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch6/ch6_t1_install_user_setup.jpg",
        imageCaption = LocalizedText("Ubuntu Installer 'Who Are You?' Account & Hostname Configuration Step", "उबंटू इंस्टॉलर 'Who Are You?' उपयोगकर्ता खाता और होस्टनेम कॉन्फ़िगरेशन चरण", "ઉબુન્ટુ ઇન્સ્ટોલર 'Who Are You?' યુઝર એકાઉન્ટ અને હોસ્ટનેમ સેટઅપ સ્ક્રીન"),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Ubuntu Linux VM Hardware & Installation Observations", "उबंटू लिनक्स वीएम हार्डवेयर और संस्थापन अवलोकन", "ઉબુન્ટુ લિનક્સ VM હાર્ડવેર અને ઇન્સ્ટોલેશન અવલોકન"),
            headers = listOf(
                LocalizedText("Configuration Parameter", "कॉन्फ़िगरेशन पैरामीटर", "પેરામીટર"),
                LocalizedText("Assigned Learning Value", "निर्दिष्ट मान", "સેટ કરેલ કિંમત"),
                LocalizedText("Verification Status", "सत्यापन स्थिति", "સ્થિતિ")
            ),
            rows = listOf(
                listOf(LocalizedText("Allocated Memory (RAM)", "आवंटित मेमोरी (रैम)", "રેમ મેમરી"), LocalizedText("4096 MB (4 GB)", "4096 MB (4 GB)", "4096 MB (4 GB)"), LocalizedText("Verified Active", "सत्यापित", "સફળ")),
                listOf(LocalizedText("Virtual Disk Capacity", "वर्चुअल डिस्क क्षमता", "વર્ચ્યુઅલ સ્ટોરેજ"), LocalizedText("25 GB (VDI dynamically allocated)", "25 GB (डायनामिक VDI)", "25 GB VDI"), LocalizedText("Verified Active", "सत्यापित", "સફળ")),
                listOf(LocalizedText("Root Filesystem Format", "रूट फ़ाइल सिस्टम प्रारूप", "ફાઇલ સિસ્ટમ ફોર્મેટ"), LocalizedText("ext4 (Extended Filesystem 4)", "ext4 फ़ाइल सिस्टम", "ext4"), LocalizedText("Formatted OK", "सत्यापित", "સફળ")),
                listOf(LocalizedText("Timezone & Locale", "समय क्षेत्र एवं स्थान", "ટાઈમઝોન"), LocalizedText("Asia/Kolkata (IST +5:30)", "एशिया/कोलकाता (IST)", "Asia/Kolkata"), LocalizedText("Synchronized", "सिंक्रनाइज़", "સફળ"))
            )
        ),
        precautions = listOf(
            LocalizedText("DATA LOSS HAZARD: Never select 'Erase disk and install Ubuntu' on a physical computer without instructor supervision and a complete external data backup.", "डेटा हानि चेतावनी: प्रशिक्षक की देखरेख और बाहरी डेटा बैकअप के बिना वास्तविक कंप्यूटर पर 'Erase disk' का चयन कभी न करें।", "ચેતવણી: વાસ્તવિક કમ્પ્યુટર પર શિક્ષકની મંજૂરી અને બેકઅપ વગર 'Erase disk' પસંદ ન કરવું; ડેટા કાયમી ભૂંસાઈ જશે."),
            LocalizedText("Always practice Linux installation using isolated VirtualBox or VMware virtual machines in educational lab sessions.", "शैक्षणिक लैब सत्रों में हमेशा वर्चुअल बॉक्स का उपयोग करके लिनक्स संस्थापन का अभ्यास करें।", "હંમેશા વર્ચ્યુઅલ બોક્સ જેવા સોફ્ટવેરમાં જ સેફ પ્રેક્ટિસ કરવી."),
            LocalizedText("Ensure uninterrupted power supply (online UPS) to avoid virtual disk image corruption during file extraction.", "फ़ाइल निष्कर्षण के दौरान वर्चुअल डिस्क खराब होने से बचाने के लिए निर्बाध बिजली आपूर्ति (UPS) सुनिश्चित करें।", "ઇન્સ્ટોલેશન દરમિયાન કમ્પ્યુટર બંધ ન થાય તે માટે UPS ચાલુ રાખવું.")
        ),
        result = LocalizedText(
            "Successfully installed Ubuntu Linux operating system in a safe virtual machine environment, configured language, timezone, user account, and verified seamless login to the GNOME desktop.",
            "सुरक्षित वर्चुअल मशीन वातावरण में उबंटू लिनक्स ऑपरेटिंग सिस्टम को सफलतापूर्वक स्थापित किया गया, उपयोगकर्ता खाता कॉन्फ़िगर किया गया और GNOME डेस्कटॉप पर लॉगिन सत्यापित किया गया।",
            "સુરક્ષિત વર્ચ્યુઅલ મશીનમાં ઉબુન્ટુ લિનક્સ સફળતાપૂર્વક ઇન્સ્ટોલ કર્યું, એકાઉન્ટ સેટ કર્યું અને GNOME ડેસ્કટોપ પર લોગિન સફળતાપૂર્વક પૂર્ણ કર્યું."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is Ubuntu Linux?", "उबंटू लिनक्स क्या है?", "ઉબુન્ટુ લિનક્સ શું છે?"), LocalizedText("Ubuntu is an open-source, Debian-based Linux operating system developed by Canonical.", "उबंटू कैनोनिकल द्वारा विकसित एक ओपन-सोर्स, डेबियन-आधारित लिनक्स ऑपरेटिंग सिस्टम है।", "ઉબુન્ટુ એ કેનોનિકલ કંપની દ્વારા વિકસિત ઓપન-સોર્સ અને ડેબિયન આધારિત લિનક્સ ઓએસ છે.")),
            PracticalVivaQuestion(2, LocalizedText("What does 'LTS' stand for in Ubuntu releases?", "उबंटू संस्करणों में 'LTS' का क्या अर्थ है?", "ઉબુન્ટુમાં 'LTS' નો અર્થ શું થાય છે?"), LocalizedText("LTS stands for Long Term Support, providing 5 years of free maintenance and security updates.", "LTS का अर्थ लॉन्ग टर्म सपोर्ट है, जो 5 वर्षों के मुफ्त सुरक्षा अपडेट प्रदान करता है।", "LTS એટલે Long Term Support, જે 5 વર્ષ સુધી મફત સિક્યોરિટી અપડેટ્સ આપે છે.")),
            PracticalVivaQuestion(3, LocalizedText("What is the default desktop environment used in modern Ubuntu?", "आधुनिक उबंटू में डिफ़ॉल्ट डेस्कटॉप वातावरण कौन सा है?", "આધુનિક ઉબુન્ટુમાં ડિફોલ્ટ ડેસ્કટોપ એન્વાયરમેન્ટ કયું છે?"), LocalizedText("GNOME (GNU Network Object Model Environment).", "GNOME (ग्नॉम)।", "GNOME ડેસ્કટોપ એન્વાયરમેન્ટ.")),
            PracticalVivaQuestion(4, LocalizedText("What is the default root filesystem format used by Ubuntu Linux?", "उबंटू लिनक्स द्वारा उपयोग किया जाने वाला डिफ़ॉल्ट रूट फ़ाइल सिस्टम कौन सा है?", "ઉબુન્ટુ લિનક્સ કઈ ડિફોલ્ટ ફાઇલ સિસ્ટમ વાપરે છે?"), LocalizedText("ext4 (Fourth Extended Filesystem).", "ext4 (चौथा विस्तारित फ़ाइल सिस्टम)।", "ext4 (ફોર્થ એક્સટેન્ડેડ ફાઇલ સિસ્ટમ).")),
            PracticalVivaQuestion(5, LocalizedText("What is the purpose of the 'Try Ubuntu' option on the live installer?", "लाइव इंस्टॉलर पर 'Try Ubuntu' विकल्प का क्या उद्देश्य है?", "ઇન્સ્ટોલરમાં 'Try Ubuntu' વિકલ્પનું શું કામ છે?"), LocalizedText("It boots Ubuntu entirely into RAM, allowing testing without modifying the physical hard drive.", "यह हार्ड डिस्क में कोई बदलाव किए बिना रैम से लाइव लिनक्स का परीक्षण करने देता है।", "હાર્ડ ડિસ્કને અડ્યા વગર રેમમાંથી સીધું ઉબુન્ટુ ચલાવી ટેસ્ટ કરવા માટે.")),
            PracticalVivaQuestion(6, LocalizedText("What is Swap space in Linux?", "लिनक्स में स्वैप (Swap) स्पेस क्या है?", "લિનક્સમાં Swap સ્પેસ એટલે શું?"), LocalizedText("Swap space is dedicated disk storage used as virtual memory when physical RAM becomes exhausted.", "स्वैप स्पेस डिस्क पर वर्चुअल मेमोरी है जिसका उपयोग रैम भर जाने पर किया जाता है।", "જ્યારે રેમ ભરાઈ જાય ત્યારે હાર્ડ ડિસ્કનો જે ભાગ વર્ચ્યુઅલ મેમરી તરીકે વપરાય તેને Swap કહે છે.")),
            PracticalVivaQuestion(7, LocalizedText("What is the difference between Normal and Minimal installation?", "सामान्य और न्यूनतम संस्थापन में क्या अंतर है?", "Normal અને Minimal ઇન્સ્ટોલેશન વચ્ચે શું તફાવત છે?"), LocalizedText("Normal includes full office suite and media tools, while Minimal installs only web browser and basic utilities.", "सामान्य में ऑफिस सूट और मीडिया टूल्स शामिल हैं, जबकि न्यूनतम में केवल ब्राउज़र और बेसिक टूल्स होते हैं।", "Normal માં ઓફિસ અને મીડિયા પ્લેયર સહિત બધું આવે છે, જ્યારે Minimal માં ફક્ત વેબ બ્રાઉઝર અને બેઝિક ટૂલ્સ હોય છે.")),
            PracticalVivaQuestion(8, LocalizedText("Which account in Linux holds unrestricted administrative privileges?", "लिनक्स में अप्रतिबंधित प्रशासनिक अधिकार किस खाते के पास होते हैं?", "લિનક્સમાં સર્વોચ્ચ એડમિનિસ્ટ્રેટિવ હકો કયા એકાઉન્ટ પાસે હોય છે?"), LocalizedText("The 'root' superuser account.", "'root' सुपरयूज़र खाता।", "'root' સુપરયુઝર એકાઉન્ટ પાસે.")),
            PracticalVivaQuestion(9, LocalizedText("Why is virtualization recommended for students learning OS installation?", "ओएस संस्थापन सीखने वाले छात्रों के लिए वर्चुअलाइजेशन की सिफारिश क्यों की जाती है?", "વિદ્યાર્થીઓ માટે વર્ચ્યુઅલ મશીનમાં શીખવું કેમ સલાહભર્યું છે?"), LocalizedText("It isolates installation inside a virtual file, completely protecting host OS and personal data from deletion.", "यह मूल सिस्टम और व्यक्तिगत डेटा को हटाए जाने के जोखिम से पूरी तरह सुरक्षित रखता है।", "તે મૂળ કમ્પ્યુટરના ડેટાને કોઈ નુકસાન કર્યા વગર સલામત રીતે શીખવાની સુવિધા આપે છે.")),
            PracticalVivaQuestion(10, LocalizedText("How do you shut down Ubuntu safely from the desktop?", "डेस्कटॉप से उबंटू को सुरक्षित रूप से कैसे बंद करें?", "ઉબુન્ટુ કમ્પ્યુટર સુરક્ષિત રીતે કેવી રીતે બંધ કરવું?"), LocalizedText("Click top-right Quick Settings menu > Power icon > select 'Power Off / Log Out' > 'Power Off'.", "ऊपरी दाएँ मेनू पर क्लिक करें > पावर आइकन > 'Power Off' चुनें।", "ટોપ-રાઇટ સિસ્ટમ મેનુમાં પાવર આઇકોન પર ક્લિક કરી 'Power Off' પસંદ કરવું."))
        ),
        importantPoints = listOf(
            LocalizedText("Ubuntu releases updates every 6 months, and an LTS release every 2 years in April (even years: 20.04, 22.04, 24.04).", "उबंटू हर 6 महीने में अपडेट और हर 2 साल में अप्रैल में एलटीएस संस्करण जारी करता है।", "ઉબુન્ટુ દર 2 વર્ષે એપ્રિલ મહિનામાં નવું LTS વર્ઝન બહાર પાડે છે."),
            LocalizedText("The default command shell interpreter in Ubuntu Linux is GNU Bash (Bourne Again Shell).", "उबंटू में डिफ़ॉल्ट कमांड शेल GNU Bash है।", "ઉબુન્ટુમાં ડિફોલ્ટ કમાન્ડ શેલ GNU Bash હોય છે.")
        ),
        dosAndDonts = listOf(
            Pair(
                LocalizedText("Record your administrative username and password in a safe laboratory notebook.", "अपनी नोटबुक में व्यवस्थापक उपयोगकर्ता नाम और पासवर्ड नोट करें।", "તમારું યુઝરનેમ અને પાસવર્ડ સુરક્ષિત નોંધી રાખો."),
                LocalizedText("Do not abruptly force-close the VirtualBox window while the installation bar is writing files.", "फ़ाइल लिखते समय वर्चुअल बॉक्स विंडो को जबरन बंद न करें।", "ઇન્સ્ટોલેશન ચાલુ હોય ત્યારે મશીન અચાનક બંધ ન કરવું.")
            )
        ),
        isDestructiveOperation = true,
        destructiveWarning = LocalizedText(
            "DATA SAFETY WARNING: Partitioning a physical drive permanently wipes existing files. Conduct this practical inside VirtualBox or under instructor supervision.",
            "डेटा सुरक्षा चेतावनी: वास्तविक हार्ड ड्राइव को विभाजित करने से मौजूदा डेटा हमेशा के लिए मिट जाएगा। इसे हमेशा VirtualBox में करें।",
            "ડેટા સેફ્ટી વોર્નિંગ: કમ્પ્યુટરની હાર્ડ ડ્રાઇવ ફોર્મેટ કરવાથી જૂનો બધો ડેટા ભૂંસાઈ જશે. આ પ્રેક્ટિકલ હંમેશા VirtualBox માં જ કરવું."
        )
    )

    // Topic 2: Install Necessary Application Software for Linux
    private val topic2 = PracticalTopic(
        id = 2,
        topicNumber = "6.2",
        title = LocalizedText(
            "Install Necessary Application Software for Linux",
            "लिनक्स के लिए आवश्यक एप्लिकेशन सॉफ़्टवेयर स्थापित करना",
            "લિનક્સ માટે જરૂરી એપ્લિકેશન સોફ્ટવેર ઇન્સ્ટોલ કરવા"
        ),
        shortDescription = LocalizedText(
            "Install LibreOffice suite, Evince PDF Reader, and VLC Media Player via Ubuntu Software Center (GUI) and APT package management.",
            "उबंटू सॉफ्टवेयर सेंटर (GUI) और APT पैकेज प्रबंधन के माध्यम से लिब्रेऑफिस, पीडीएफ रीडर और वीएलसी मीडिया प्लेयर स्थापित करें।",
            "ઉબુન્ટુ સોફ્ટવેર સેન્ટર (GUI) અને APT કમાન્ડ્સ દ્વારા લિબ્રેઓફિસ, PDF રીડર અને VLC મીડિયા પ્લેયર ઇન્સ્ટોલ કરવા."
        ),
        aim = LocalizedText(
            "To search, install, configure, and verify essential everyday application software packages in Ubuntu Linux, including LibreOffice suite, Document Viewer (PDF), and VLC Media Player using graphical and command-line methods.",
            "ग्राफिकल और कमांड-लाइन विधियों का उपयोग करके उबंटू लिनक्स में लिब्रेऑफिस, पीडीएफ रीडर और वीएलसी मीडिया प्लेयर सहित आवश्यक एप्लिकेशन सॉफ़्टवेयर स्थापित और सत्यापित करना।",
            "GUI અને કમાન્ડ-લાઇન દ્વારા ઉબુન્ટુ લિનક્સમાં લિબ્રેઓફિસ, પીડીએફ રીડર અને VLC મીડિયા પ્લેયર જેવા જરૂરી સોફ્ટવેર ઇન્સ્ટોલ અને ચકાસણી કરવા."
        ),
        learningObjectives = listOf(
            LocalizedText("Navigate and search applications in the Ubuntu Software Center / Snap Store.", "उबंटू सॉफ्टवेयर सेंटर / स्नैप स्टोर में एप्लिकेशन खोजें।", "ઉબુન્ટુ સોફ્ટવેર સેન્ટરમાંથી એપ્સ શોધવી."),
            LocalizedText("Install office applications (LibreOffice Writer, Calc, Impress).", "कार्यालय एप्लिकेशन (लिब्रेऑफिस राइटर, कैल्क) स्थापित करें।", "ઓફિસ સોફ્ટવેર લિબ્રેઓફિસ ઇન્સ્ટોલ અને ઉપયોગ કરવો."),
            LocalizedText("Configure Document Viewer (Evince) for viewing and printing PDF technical documents.", "पीडीएफ दस्तावेज़ देखने के लिए डॉक्यूमेंट व्यूअर (Evince) कॉन्फ़िगर करें।", "PDF ફાઇલો વાંચવા Evince ડોક્યુમેન્ટ વ્યુઅર સેટ કરવું."),
            LocalizedText("Install and verify VLC Media Player for universal audio and video playback.", "ऑडियो और वीडियो प्लेबैक के लिए वीएलसी मीडिया प्लेयर स्थापित करें।", "ઓડિયો/વિડિયો પ્લેબેક માટે VLC મીડિયા પ્લેયર ઇન્સ્ટોલ કરવું."),
            LocalizedText("Understand package management basics (APT repos, deb packages, Snap sandboxing).", "पैकेज प्रबंधन की मूल बातें (APT, deb पैकेज, स्नैप) समझें।", "પેકેજ મેનેજમેન્ટ (APT, deb પેકેજ અને Snap) ની સમજ મેળવવી.")
        ),
        requirements = listOf(
            LocalizedText("Ubuntu Linux computer with internet connectivity", "इंटरनेट कनेक्टिविटी वाला उबंटू लिनक्स कंप्यूटर", "ઇન્ટરનેટ કનેક્શન ધરાવતું ઉબુન્ટુ કમ્પ્યુટર"),
            LocalizedText("User account with sudo (administrative) privileges", "sudo अधिकारों वाला उपयोगकर्ता खाता", "sudo (એડમિન) હકો ધરાવતું યુઝર એકાઉન્ટ"),
            LocalizedText("Sample PDF documents and MP4/MP3 media files for testing", "परीक्षण के लिए नमूना पीडीएफ और मीडिया फ़ाइलें", "ટેસ્ટિંગ માટે સેમ્પલ PDF અને વિડિયો ફાઇલો")
        ),
        introduction = LocalizedText(
            "In Linux, software distribution is fundamentally secure and centralized. Unlike Windows where users often download risky `.exe` installers from unverified websites, Ubuntu manages software through vetted cryptographic repositories. Applications can be installed with a single click using the graphical Ubuntu Software Center or through the powerful Advanced Package Tool (APT). Every installed package receives automated security updates alongside the operating system.",
            "लिनक्स में सॉफ्टवेयर वितरण सुरक्षित और केंद्रीकृत है। विंडोज़ के विपरीत जहाँ उपयोगकर्ता अविश्वसनीय वेबसाइटों से .exe फ़ाइलें डाउनलोड करते हैं, उबंटू में सॉफ़्टवेयर सत्यापित रिपॉजिटरी से प्राप्त होता है। एप्लिकेशन को उबंटू सॉफ्टवेयर सेंटर से एक क्लिक में या शक्तिशाली APT टूल से स्थापित किया जा सकता है।",
            "લિનક્સમાં સોફ્ટવેર ઇન્સ્ટોલેશન અત્યંત સુરક્ષિત અને કેન્દ્રીયકૃત હોય છે. વિન્ડોઝની જેમ અજાણી સાઇટ્સ પરથી .exe ફાઇલો ડાઉનલોડ કરવાને બદલે, ઉબુન્ટુમાં સત્તાવાર સ્ટોર અથવા APT પેકેજ મેનેજર દ્વારા સોફ્ટવેર મેળવાય છે જે વાયરસ મુક્ત હોય છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("LibreOffice Productivity Suite (Writer, Calc, Impress)", "लिब्रेऑफिस उत्पादकता सूट (राइटर, कैल्क, इम्प्रेस)", "લિબ્રેઓફિસ પ્રોડક્ટિવિટી સ્યુટ (Writer, Calc, Impress)"),
                content = LocalizedText(
                    "• Comprehensive Office Suite: Open-source equivalent to Microsoft Office.\n• LibreOffice Writer: Advanced word processor (.odt, .docx compatible) with spell-checking, tables, and PDF export.\n• LibreOffice Calc: Powerful spreadsheet tool (.ods, .xlsx compatible) supporting mathematical formulas and charts.\n• LibreOffice Impress: Presentation tool (.odp, .pptx compatible) with animation and slide master capabilities.\n• Pre-installed on default Ubuntu Normal Installation.",
                    "• ओपन-सोर्स ऑफिस सूट: माइक्रोसॉफ्ट ऑफिस का निःशुल्क समकक्ष।\n• LibreOffice Writer: वर्ड प्रोसेसर (.odt, .docx संगत) जो पीडीएफ निर्यात की सुविधा देता है।\n• LibreOffice Calc: स्प्रेडशीट टूल (.ods, .xlsx संगत) जो सूत्रों और चार्ट का समर्थन करता है।\n• LibreOffice Impress: प्रेजेंटेशन टूल। उबंटू में पहले से शामिल।",
                    "• માઇક્રોસોફ્ટ ઓફિસ જેવો જ ફ્રી ઓપન સોર્સ સોફ્ટવેર સેટ.\n• LibreOffice Writer: ડોક્યુમેન્ટ અને રિપોર્ટ ટાઇપ કરવા માટે વર્ડ પ્રોસેસર.\n• LibreOffice Calc: હિસાબ અને ગણતરીઓ માટે સ્પ્રેડશીટ ટૂલ.\n• LibreOffice Impress: પ્રેઝન્ટેશન સ્લાઇડ્સ બનાવવા માટેનું ટૂલ."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t2_libreoffice.jpg",
                imageCaption = LocalizedText("LibreOffice Writer Word Processor Interface on Ubuntu Linux", "उबंटू लिनक्स पर लिब्रेऑफिस राइटर वर्ड प्रोसेसर इंटरफ़ेस", "ઉબુન્ટુ લિનક્સ પર લિબ્રેઓફિસ રાઇટર વર્ડ પ્રોસેસર")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("PDF Readers & Evince Document Viewer", "पीडीएफ रीडर और Evince डॉक्यूमेंट व्यूअर", "PDF રીડર અને Evince ડોક્યુમેન્ટ વ્યુઅર"),
                content = LocalizedText(
                    "• Evince (Document Viewer): The fast, lightweight default PDF reader in GNOME.\n• Supports PDF, PostScript, djvu, tiff, and dvi formats.\n• Features thumbnail navigation sidebar, continuous scroll, text search (`Ctrl + F`), zoom controls, and form filling.\n• Secure PDF viewing without the vulnerability overhead associated with third-party browser plugins.",
                    "• Evince (डॉक्यूमेंट व्यूअर): उबंटू में तेज़ और हल्का डिफ़ॉल्ट पीडीएफ रीडर।\n• थंबनेल नेविगेशन, टेक्स्ट खोज (Ctrl + F), ज़ूम और फ़ॉर्म भरने का समर्थन करता है।\n• मैलवेयर और सुरक्षा कमजोरियों से पूरी तरह सुरक्षित।",
                    "• Evince એ ઉબુન્ટુમાં ડિફોલ્ટ અને ઝડપી PDF રીડર છે.\n• તે થમ્બનેલ સાઇડબાર, ટેક્સ્ટ સર્ચ અને સુરક્ષિત પ્રિન્ટિંગની સુવિધા આપે છે."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t2_pdf_reader.jpg",
                imageCaption = LocalizedText("Evince Document Viewer Displaying a PDF Document with Thumbnail Sidebar", "थंबनेल साइडबार के साथ पीडीएफ दस्तावेज़ प्रदर्शित करता Evince व्यूअर", "થમ્બનેલ સાઇડબાર સાથે PDF વાંચતો Evince ડોક્યુમેન્ટ વ્યુઅર")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("VLC Media Player Universal Playback", "वीएलसी मीडिया प्लेयर यूनिवर्सल प्लेबैक", "VLC મીડિયા પ્લેયર યુનિવર્સલ પ્લેબેક"),
                content = LocalizedText(
                    "• Universal Media Player: Plays virtually all video and audio formats (MP4, MKV, AVI, MP3, FLAC, AAC) out-of-the-box.\n• Built-in Codecs: Requires no separate codec pack installations.\n• Subtitle Synchronization & Audio Equalizer: Fine-tune educational multimedia lectures.\n• Open source, ad-free, and fully cross-platform.",
                    "• यूनिवर्सल मीडिया प्लेयर: बिना किसी अतिरिक्त कोडेक के सभी वीडियो और ऑडियो प्रारूपों को चलाता है।\n• एमपी4, एमकेवी, एमपी3 का समर्थन। सबटाइटल और ऑडियो इक्वलाइज़र की सुविधा।\n• विज्ञापनों से मुक्त और पूरी तरह ओपन-सोर्स।",
                    "• તમામ પ્રકારના વિડિયો અને ઓડિયો ફોર્મેટ્સ (MP4, MKV, MP3) પ્લે કરતું બેસ્ટ પ્લેયર.\n• કોઈ વધારાના કોડેક્સ ઇન્સ્ટોલ કરવાની જરૂર નથી પડતી."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t2_vlc_player.jpg",
                imageCaption = LocalizedText("VLC Media Player Interface Running on Ubuntu Linux Desktop", "उबंटू लिनक्स डेस्कटॉप पर वीएलसी मीडिया प्लेयर इंटरफ़ेस", "ઉબુન્ટુ લિનક્સ ડેસ્કટોપ પર VLC મીડિયા પ્લેયર")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("Ubuntu Software Center & APT Package Management", "उबंटू सॉफ्टवेयर सेंटर और एपीटी पैकेज प्रबंधन", "ઉબુન્ટુ સોફ્ટવેર સેન્ટર અને APT પેકેજ મેનેજમેન્ટ"),
                content = LocalizedText(
                    "• Ubuntu Software Center (GUI): Browse curated categories (Productivity, Audio/Video, Development, Graphics) and click 'Install'.\n• Advanced Package Tool (CLI):\n  - Refresh repository indices: `sudo apt update`\n  - Install package: `sudo apt install vlc libreoffice`\n  - Remove package: `sudo apt remove <package-name>`\n  - Update all software: `sudo apt upgrade`\n• Snap Packages: Sandboxed, auto-updating containerized applications directly from upstream developers.",
                    "• उबंटू सॉफ्टवेयर सेंटर (GUI): श्रेणियों को ब्राउज़ करें और 'Install' पर क्लिक करें।\n• APT कमांड लाइन टूल:\n  - इंडेक्स अपडेट: sudo apt update\n  - सॉफ्टवेयर इंस्टॉल: sudo apt install vlc\n  - सॉफ्टवेयर हटाना: sudo apt remove\n• स्नैप पैकेज: सुरक्षित कंटेनर में चलने वाले एप्लिकेशन।",
                    "• સોફ્ટવેર સેન્ટર (GUI): મોબાઇલ પ્લેસ્ટોરની જેમ સર્ચ કરી એક ક્લિકથી ઇન્સ્ટોલ કરો.\n• APT કમાન્ડ્સ: sudo apt update અને sudo apt install vlc વડે કમાન્ડ લાઇનથી સોફ્ટવેર નાખો."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t2_software_center.jpg",
                imageCaption = LocalizedText("Ubuntu Software Center: Featured Apps, Categories, and Installed Management", "उबंटू सॉफ्टवेयर सेंटर: विशेष रुप से प्रदर्शित ऐप्स, श्रेणियां और प्रबंधन", "ઉબુન્ટુ સોફ્ટવેર સેન્ટર: વિવિધ એપ્સ કેટેગરીઝ અને ઇન્સ્ટોલેશન સ્ટોર")
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Launch Software Center", "सॉफ्टवेयर सेंटर खोलें", "સોફ્ટવેર સેન્ટર ખોલો"), LocalizedText("Click the orange suitcase icon (Ubuntu Software) on the Dock.", "डॉक पर नारंगी सूटकेस आइकन (Ubuntu Software) पर क्लिक करें।", "ડોક પર આપેલા ઓરેન્જ બેગ આઇકોન (Ubuntu Software) પર ક્લિક કરો.")),
            PracticalProcedureStep(2, LocalizedText("Search & Install VLC Player", "वीएलसी खोजें और स्थापित करें", "VLC શોધી ઇન્સ્ટોલ કરો"), LocalizedText("Click search icon. Type 'VLC'. Select 'VLC' from results > click green 'Install' button > authenticate with user password.", "खोज आइकन पर क्लिक करें। 'VLC' लिखें, परिणाम चुनें और 'Install' पर क्लिक करें। पासवर्ड दर्ज करें।", "સર્ચમાં 'VLC' લખો, પરિણામમાંથી પસંદ કરી Install બટન દબાવો અને પાસવર્ડ આપો.")),
            PracticalProcedureStep(3, LocalizedText("Install Application via APT (CLI)", "APT (CLI) द्वारा एप्लिकेशन स्थापित करें", "APT કમાન્ડ વડે ઇન્સ્ટોલ કરો"), LocalizedText("Press Ctrl + Alt + T to open Terminal. Type `sudo apt update` followed by Enter. Then type `sudo apt install evince` and press 'Y' to confirm.", "Ctrl + Alt + T से टर्मिनल खोलें। 'sudo apt update' और 'sudo apt install evince' चलाएँ।", "Ctrl + Alt + T દબાવી ટર્મિનલ ખોલો અને 'sudo apt update' પછી 'sudo apt install evince' ચલાવો.")),
            PracticalProcedureStep(4, LocalizedText("Launch and Verify LibreOffice", "लिब्रेऑफिस खोलें और सत्यापित करें", "લિબ્રેઓફિસ ખોલી ચકાસો"), LocalizedText("Click the 9-dot Application Grid at the bottom of the Dock. Click 'LibreOffice Writer'. Create and save a test document 'copa_test.odt'.", "एप्लिकेशन ग्रिड पर क्लिक करें। 'LibreOffice Writer' खोलें। 'copa_test.odt' दस्तावेज़ बनाएँ और सहेजें।", "એપ્લિકેશન ગ્રીડમાંથી LibreOffice Writer ખોલો અને એક નવો ડોક્યુમેન્ટ સેવ કરો.")),
            PracticalProcedureStep(5, LocalizedText("Test Media Playback in VLC", "वीएलसी में मीडिया प्लेबैक का परीक्षण करें", "VLC માં વિડિયો ચલાવી ટેસ્ટ કરો"), LocalizedText("Open VLC Media Player. Open Media > Open File > pick a sample video file to verify smooth audio and video output.", "VLC खोलें। Media > Open File से एक नमूना वीडियो चलाकर प्लेबैक सत्यापित करें।", "VLC પ્લેયર ખોલી એક વિડિયો ફાઇલ પ્લે કરી ચકાસો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch6/ch6_t2_apt_install_terminal.jpg",
        imageCaption = LocalizedText("Ubuntu Terminal APT Package Installation Workflow (sudo apt update & install)", "उबंटू टर्मिनल APT पैकेज इंस्टॉलेशन प्रक्रिया (sudo apt update और install)", "ઉબુન્ટુ ટર્મિનલમાં APT પેકેજ ઇન્સ્ટોલેશન પ્રક્રિયા (sudo apt update અને install)"),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Linux Application Software Deployment Observations", "लिनक्स एप्लिकेशन सॉफ़्टवेयर स्थापना अवलोकन", "લિનક્સ એપ્લિકેશન સોફ્ટવેર ઇન્સ્ટોલેશન અવલોકન"),
            headers = listOf(
                LocalizedText("Application Name", "एप्लिकेशन का नाम", "સોફ્ટવેર નામ"),
                LocalizedText("Software Category", "सॉफ्टवेयर श्रेणी", "કેટેગરી"),
                LocalizedText("Installation Channel", "स्थापना माध्यम", "ઇન્સ્ટોલ માધ્યમ"),
                LocalizedText("Execution Status", "निष्पादन स्थिति", "સ્થિતિ")
            ),
            rows = listOf(
                listOf(LocalizedText("LibreOffice Writer", "लिब्रेऑफिस राइटर", "LibreOffice Writer"), LocalizedText("Office Productivity", "कार्यालय उत्पादकता", "ઓફિસ પ્રોડક્ટિવિટી"), LocalizedText("Pre-installed / APT", "APT पैकेज", "APT પેકેજ"), LocalizedText("Operational (.odt)", "कार्यरत", "સફળ")),
                listOf(LocalizedText("Evince Document Viewer", "Evince डॉक्यूमेंट व्यूअर", "Evince PDF Reader"), LocalizedText("PDF / Technical Reader", "दस्तावेज़ रीडर", "ડોક્યુમેન્ટ રીડર"), LocalizedText("APT (`evince`)", "APT", "APT"), LocalizedText("Operational (.pdf)", "कार्यरत", "સફળ")),
                listOf(LocalizedText("VLC Media Player", "वीएलसी मीडिया प्लेयर", "VLC Media Player"), LocalizedText("Universal Multimedia", "मल्टीमीडिया", "મલ્ટીમીડિયા"), LocalizedText("Ubuntu Software Center", "सॉफ्टवेयर सेंटर", "સોફ્ટવેર સેન્ટર"), LocalizedText("Operational (.mp4)", "कार्यरत", "સફળ"))
            )
        ),
        precautions = listOf(
            LocalizedText("Never download unknown binary tarballs or execute random shell scripts downloaded from untrusted websites without instructor approval.", "अविश्वसनीय वेबसाइटों से डाउनलोड की गई अज्ञात बाइनरी या स्क्रिप्ट को कभी न चलाएं।", "અજાણી સાઇટ્સ પરથી ડાઉનલોડ કરેલી સ્ક્રિપ્ટ્સ કે સોફ્ટવેર એડમિન તરીકે ક્યારેય રન ન કરવા."),
            LocalizedText("Always run `sudo apt update` prior to `sudo apt install` to synchronize with current cryptographic repository manifests.", "रिपॉजिटरी इंडेक्स सिंक करने के लिए सॉफ़्टवेयर स्थापित करने से पहले हमेशा 'sudo apt update' चलाएँ।", "નવા સોફ્ટવેર ઇન્સ્ટોલ કરતા પહેલા હંમેશા 'sudo apt update' કમાન્ડ ચલાવવો."),
            LocalizedText("Do not interrupt the package manager while it is unpacking and configuring `.deb` dependencies to prevent broken package state (`dpkg --configure -a`).", "पैकेज स्थापित करते समय प्रक्रिया को बीच में न रोकें।", "સોફ્ટવેર ઇન્સ્ટોલ થતું હોય ત્યારે ટર્મિનલ વચ્ચેથી બંધ ન કરવું.")
        ),
        result = LocalizedText(
            "Successfully installed and configured essential productivity application packages in Ubuntu Linux, including LibreOffice, Evince PDF Reader, and VLC Media Player via GUI and CLI package management.",
            "उबंटू लिनक्स में लिब्रेऑफिस, पीडीएफ रीडर और वीएलसी मीडिया प्लेयर सहित आवश्यक एप्लिकेशन को सफलतापूर्वक स्थापित और सत्यापित किया गया।",
            "ઉબુન્ટુ લિનક્સમાં લિબ્રેઓફિસ, Evince PDF રીડર અને VLC મીડિયા પ્લેયર GUI અને કમાન્ડ લાઇન દ્વારા સફળતાપૂર્વક ઇન્સ્ટોલ કરી ટેસ્ટ કર્યા."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the primary package format used in Debian and Ubuntu Linux?", "डेबियन और उबंटू लिनक्स में प्रयुक्त प्राथमिक पैकेज प्रारूप क्या है?", "ડેબિયન અને ઉબુન્ટુ લિનક્સમાં વપરાતું મુખ્ય પેકેજ ફોર્મેટ કયું છે?"), LocalizedText("The `.deb` (Debian package) format.", ".deb (डेबियन पैकेज) प्रारूप।", ".deb (Debian Package) ફોર્મેટ.")),
            PracticalVivaQuestion(2, LocalizedText("What does 'APT' stand for in Ubuntu Linux?", "उबंटू लिनक्स में 'APT' का क्या अर्थ है?", "લિનક્સમાં 'APT' નું પૂરું નામ શું છે?"), LocalizedText("Advanced Package Tool.", "एडवांस्ड पैकेज टूल (Advanced Package Tool)।", "Advanced Package Tool.")),
            PracticalVivaQuestion(3, LocalizedText("What does the command `sudo apt update` actually do?", "`sudo apt update` कमांड वास्तव में क्या करता है?", "`sudo apt update` કમાન્ડ શું કાર્ય કરે છે?"), LocalizedText("It downloads the latest package list and version indices from configured software repositories without upgrading installed software.", "यह सॉफ्टवेयर को अपग्रेड किए बिना रिपॉजिटरी से नवीनतम पैकेज सूचियों को ताज़ा करता है।", "તે ઇન્સ્ટોલ કરેલા સોફ્ટવેરને બદલ્યા વગર રીપોઝીટરીમાંથી નવું પેકેજ લિસ્ટ ડાઉનલોડ કરે છે.")),
            PracticalVivaQuestion(4, LocalizedText("What is the difference between `apt update` and `apt upgrade`?", "`apt update` और `apt upgrade` में क्या अंतर है?", "`apt update` અને `apt upgrade` વચ્ચે શો તફાવત છે?"), LocalizedText("`update` refreshes package lists; `upgrade` actually downloads and installs the newer versions of installed packages.", "`update` सूची ताज़ा करता है; `upgrade` वास्तव में नए संस्करणों को स्थापित करता है।", "`update` માત્ર લિસ્ટ અપડેટ કરે છે; `upgrade` જૂના સોફ્ટવેરને નવા વર્ઝનમાં અપગ્રેડ કરે છે.")),
            PracticalVivaQuestion(5, LocalizedText("Which component of LibreOffice is equivalent to Microsoft Excel?", "माइक्रोसॉफ्ट एक्सेल के समकक्ष लिब्रेऑफिस का कौन सा घटक है?", "માઇક્રોસોફ્ટ એક્સેલ જેવું લિબ્રેઓફિસનું કયું ટૂલ છે?"), LocalizedText("LibreOffice Calc.", "LibreOffice Calc (कैल्क)।", "LibreOffice Calc.")),
            PracticalVivaQuestion(6, LocalizedText("What is the default open document format used by LibreOffice Writer?", "LibreOffice Writer द्वारा उपयोग किया जाने वाला डिफ़ॉल्ट प्रारूप क्या है?", "LibreOffice Writer નું ડિફોલ્ટ ફાઇલ ફોર્મેટ કયું છે?"), LocalizedText("`.odt` (OpenDocument Text).", ".odt (ओपनडॉक्यूमेंट टेक्स्ट)।", "`.odt` (OpenDocument Text).")),
            PracticalVivaQuestion(7, LocalizedText("What is a Snap package in Ubuntu?", "उबंटू में स्नैप (Snap) पैकेज क्या है?", "ઉબુન્ટુમાં Snap પેકેજ એટલે શું?"), LocalizedText("A containerized software package bundled with all its dependencies, running in an isolated sandbox across any Linux distribution.", "सभी निर्भरताओं के साथ एक कंटेनराइज्ड पैकेज जो किसी भी लिनक्स वितरण पर सुरक्षित रूप से चलता है।", "તમામ ડિપેન્ડન્સી સાથે સેન્ડબોક્સમાં ચાલતું સુરક્ષિત કન્ટેનરાઇઝ્ડ પેકેજ.")),
            PracticalVivaQuestion(8, LocalizedText("Why does VLC Media Player not require separate codec installations?", "वीएलसी मीडिया प्लेयर को अलग कोडेक की आवश्यकता क्यों नहीं होती?", "VLC પ્લેયરમાં અલગથી કોડેક કેમ નથી નાખવા પડતા?"), LocalizedText("VLC contains built-in open-source decoder libraries (FFmpeg) that natively decode almost all audio/video formats.", "वीएलसी में इन-बिल्ट ओपन-सोर्स डिकोडर (FFmpeg) शामिल हैं जो सभी वीडियो प्रारूपों का समर्थन करते हैं।", "કારણ કે VLC માં ઇન-બિલ્ટ FFmpeg ડીકોડર હોય છે જે તમામ વિડિયો ફોર્મેટ્સ સપોર્ટ કરે છે.")),
            PracticalVivaQuestion(9, LocalizedText("Which command removes an installed application package in Ubuntu?", "उबंटू में स्थापित एप्लिकेशन को हटाने का कमांड क्या है?", "ઉબુન્ટુમાં ઇન્સ્ટોલ કરેલો સોફ્ટવેર અનઇન્સ્ટોલ કરવાનો કમાન્ડ કયો છે?"), LocalizedText("`sudo apt remove <package-name>`.", "`sudo apt remove <पैकेज-नाम>`।", "`sudo apt remove <પેકેજ-નેમ>`.")),
            PracticalVivaQuestion(10, LocalizedText("What is the purpose of the 'Software Updater' utility in Ubuntu?", "उबंटू में 'सॉफ्टवेयर अपडेटर' उपयोगिता का क्या उद्देश्य है?", "ઉબુન્ટુમાં 'Software Updater' ટૂલનું શું કામ છે?"), LocalizedText("It checks for security patches, bug fixes, and Linux kernel upgrades, keeping the system protected.", "यह सुरक्षा पैच और कर्नेल अपग्रेड की जाँच करके सिस्टम को सुरक्षित रखता है।", "તે સિક્યોરિટી પેચીસ અને નવા અપડેટ્સ ચેક કરી સિસ્ટમ અપ-ટુ-ડેટ રાખે છે."))
        ),
        importantPoints = listOf(
            LocalizedText("Software in Ubuntu is digitally signed with GPG keys; unauthorized or tampered packages are automatically rejected by APT.", "उबंटू में सॉफ्टवेयर GPG कुंजियों से हस्ताक्षरित होता है; अनधिकृत पैकेज स्वचालित रूप से खारिज हो जाते हैं।", "ઉબુન્ટુમાં તમામ પેકેજીસ GPG કી દ્વારા પ્રમાણિત હોય છે જેથી કોઈ વાયરસ આવી શકતો નથી."),
            LocalizedText("The configuration files for APT repositories are located in `/etc/apt/sources.list` and `/etc/apt/sources.list.d/`.", "APT रिपॉजिटरी कॉन्फ़िगरेशन फ़ाइलें `/etc/apt/sources.list` में स्थित हैं।", "APT રિપોઝિટરીની ફાઇલ `/etc/apt/sources.list` માં સચવાયેલી હોય છે.")
        ),
        dosAndDonts = listOf(
            Pair(
                LocalizedText("Verify application license terms and permissions before installing from third-party sources.", "तृतीय-पक्ष स्रोतों से इंस्टॉल करने से पहले लाइसेंस शर्तों की जांच करें।", "કોઈપણ થર્ડ પાર્ટી સોફ્ટવેર નાખતા પહેલા લાયસન્સ તપાસો."),
                LocalizedText("Do not install packages with `sudo pip` directly into system Python directories without virtual environments.", "वर्चुअल वातावरण के बिना सीधे सिस्टम पायथन में पैकेज न डालें।", "સિસ્ટમ પાયથોન ડિરેક્ટરીમાં સીધું sudo pip ન વાપરવું.")
            )
        )
    )

    // Topic 3: Use Basic Linux Commands
    private val topic3 = PracticalTopic(
        id = 3,
        topicNumber = "6.3",
        title = LocalizedText(
            "Use Basic Linux Commands for Directory Listing, File and Folder Management, Password etc.",
            "डायरेक्टरी लिस्टिंग, फ़ाइल और फ़ोल्डर प्रबंधन, पासवर्ड आदि के लिए बेसिक लिनक्स कमांड का उपयोग",
            "ડિરેક્ટરી લિસ્ટિંગ, ફાઇલ અને ફોલ્ડર મેનેજમેન્ટ, પાસવર્ડ માટે બેઝિક લિનક્સ કમાન્ડ્સ"
        ),
        shortDescription = LocalizedText(
            "Master the Linux Terminal shell, execute pwd, ls, cd, mkdir, rmdir, touch, cp, mv, cat, clear, whoami, date, man, and passwd securely.",
            "लिनक्स टर्मिनल शेल में महारत हासिल करें, pwd, ls, cd, mkdir, rmdir, touch, cp, mv, cat, clear, whoami, date, man और passwd कमांड चलाएँ।",
            "લિનક્સ ટર્મિનલ કમાન્ડ્સ: pwd, ls, cd, mkdir, rmdir, touch, cp, mv, cat, clear, whoami, date, man અને passwd નો પ્રેક્ટિકલ ઉપયોગ."
        ),
        aim = LocalizedText(
            "To operate the Linux GNOME Terminal interface, understand POSIX command syntax, navigate directory trees with relative and absolute paths, execute file management commands, and manage user passwords securely.",
            "लिनक्स GNOME टर्मिनल इंटरफ़ेस का संचालन करना, कमांड सिंटैक्स को समझना, सापेक्ष और पूर्ण पथों के साथ डायरेक्टरी नेविगेट करना, फ़ाइल प्रबंधन कमांड चलाना और पासवर्ड प्रबंधित करना।",
            "લિનક્સ ટર્મિનલ ચલાવવું, કમાન્ડ સિન્ટેક્સ સમજવું, ફાઇલ અને ફોલ્ડર બનાવવા, કોપી, મૂવ, રિનિમ કરવા અને પાસવર્ડ બદલવાની પ્રેક્ટિસ કરવી."
        ),
        learningObjectives = listOf(
            LocalizedText("Understand Bash shell prompts (`user@hostname:~$`) and standard command syntax.", "बैश शेल प्रॉम्प्ट और मानक कमांड सिंटैक्स को समझें।", "Bash શેલ પ્રોમ્પ્ટ અને કમાન્ડ સિન્ટેક્સ સમજવું."),
            LocalizedText("Print working directory (`pwd`) and list directory contents (`ls -l`, `ls -la`).", "वर्तमान डायरेक्टरी प्रिंट करें (pwd) और सामग्री सूचीबद्ध करें (ls -la)।", "હાલની ડિરેક્ટરી જોવી (pwd) અને ફાઇલો લિસ્ટ કરવી (ls -la)."),
            LocalizedText("Navigate paths (`cd`, `cd ..`, `cd ~`, `cd /`) using relative and absolute paths.", "सापेक्ष और पूर्ण पथों का उपयोग करके डायरेक्टरी नेविगेट करें।", "પાથ નેવિગેશન (cd, cd .., cd ~) કરવું."),
            LocalizedText("Create, copy, move, rename, and concatenate files (`mkdir`, `touch`, `cp`, `mv`, `cat`).", "फ़ाइलें बनाएँ, कॉपी करें, नाम बदलें और पढ़ें (mkdir, touch, cp, mv, cat)।", "ફોલ્ડર અને ફાઇલ બનાવવી, કોપી કરવી અને લખાણ વાંચવું."),
            LocalizedText("Query system parameters and manage user passwords (`whoami`, `date`, `man`, `passwd`).", "सिस्टम समय, उपयोगकर्ता और पासवर्ड प्रबंधित करें (whoami, date, man, passwd)।", "યુઝર માહિતી જોવી અને પાસવર્ડ બદલવો (whoami, date, passwd).")
        ),
        requirements = listOf(
            LocalizedText("Ubuntu Linux PC with GNOME Terminal (`gnome-terminal`)", "GNOME टर्मिनल युक्त उबंटू लिनक्स पीसी", "GNOME ટર્મિનલ ધરાવતું ઉબુન્ટુ પીસી"),
            LocalizedText("Standard non-root user shell account", "मानक गैर-रूट उपयोगकर्ता शेल खाता", "સામાન્ય નોન-રૂટ યુઝર એકાઉન્ટ")
        ),
        introduction = LocalizedText(
            "The Linux Terminal is the most direct and potent tool in a systems operator's toolkit. Built on GNU Bash, every Linux command follows the standardized format: `command [options] [arguments]`. Unlike Windows which relies on drive letters (C:, D:), Linux structures all storage under a single unified hierarchical inverted tree starting at the root directory (`/`). Operating the CLI allows fast automation, script authoring, and remote server administration.",
            "लिनक्स टर्मिनल सिस्टम ऑपरेटर के लिए सबसे शक्तिशाली उपकरण है। GNU Bash पर आधारित, प्रत्येक लिनक्स कमांड एक मानक प्रारूप का पालन करता है: 'command [options] [arguments]'। विंडोज़ के विपरीत, लिनक्स में सभी फ़ाइलें रूट ('/') से शुरू होने वाले एक एकल पेड़ में व्यवस्थित होती हैं।",
            "લિનક્સ ટર્મિનલ એ કમ્પ્યુટરનું સૌથી શક્તિશાળી કંટ્રોલ સેન્ટર છે. Bash શેલમાં દરેક કમાન્ડ 'command [options] [arguments]' ફોર્મેટમાં ચાલે છે. લિનક્સમાં C કે D ડ્રાઇવને બદલે તમામ ફાઇલો રૂટ ('/') ડિરેક્ટરીથી શરૂ થતા સિંગલ ટ્રી માળખામાં ગોઠવાય છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("Terminal Prompt & Directory Listing (`pwd`, `ls`)", "टर्मिनल प्रॉम्प्ट और डायरेक्टरी लिस्टिंग (pwd, ls)", "ટર્મિનલ પ્રોમ્પ્ટ અને ડિરેક્ટરી લિસ્ટિંગ (pwd, ls)"),
                content = LocalizedText(
                    "• Shell Prompt Breakdown: `student@copa-vm:~$ `\n  - student: Current logged-in user\n  - copa-vm: Host machine name\n  - ~ (tilde): Current user's home directory (`/home/student`)\n  - $: Standard user shell (# indicates root superuser)\n• `pwd`: Print Working Directory (displays absolute path).\n• `ls`: List files in current folder.\n• `ls -l`: Long listing showing permissions (`-rw-r--r--`), owner, group, file size, and timestamp.\n• `ls -la`: Long listing including hidden dot files (e.g. `.bashrc`, `.profile`).",
                    "• प्रॉम्प्ट संरचना: user@hostname:~$ (उपयोगकर्ता, कंप्यूटर नाम, वर्तमान फ़ोल्डर और $ मानक शेल)।\n• pwd: वर्तमान डायरेक्टरी का पूरा पथ दिखाता है।\n• ls: फ़ाइलों की सूची।\n• ls -l: विस्तृत सूची (अनुमतियाँ, स्वामी, आकार, समय)।\n• ls -la: छिपी हुई (.dot) फ़ाइलों सहित सभी फ़ाइलें दिखाता है।",
                    "• શેલ પ્રોમ્પ્ટ: user@hostname:~$ (યુઝર, મશીન નેમ, ફોલ્ડર અને $ સાઇન).\n• pwd: હાલ કયા ફોલ્ડરમાં છો તે બતાવે છે.\n• ls: ફાઇલોની યાદી બતાવે છે.\n• ls -l: પરમિશન, સાઇઝ અને તારીખ સાથે વિસ્તૃત લિસ્ટ આપે છે.\n• ls -la: છુપાયેલી (.dot) ફાઇલો સહિત તમામ ફાઇલો દર્શાવે છે."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t3_ls_listing.jpg",
                imageCaption = LocalizedText("Ubuntu Terminal Long Listing `ls -la` Displaying Permissions and Hidden Files", "उबंटू टर्मिनल विस्तृत लिस्टिंग `ls -la` (अनुमतियों और छिपी फ़ाइलों के साथ)", "ઉબુન્ટુ ટર્મિનલ `ls -la` લિસ્ટિંગ: ફાઇલ પરમિશન્સ અને હિડન ફાઇલો")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("Directory Navigation & Folder Operations (`cd`, `mkdir`, `rmdir`)", "डायरेक्टरी नेविगेशन और फ़ोल्डर संचालन (cd, mkdir, rmdir)", "ડિરેક્ટરી નેવિગેશન અને ફોલ્ડર ઓપરેશન્સ (cd, mkdir, rmdir)"),
                content = LocalizedText(
                    "• `cd <dir>`: Change current working directory to specified folder.\n• `cd ..`: Move up one level to parent directory.\n• `cd ~` or `cd`: Jump directly to user's home directory.\n• `cd /`: Jump directly to system root directory.\n• `mkdir <foldername>`: Make a new directory.\n• `mkdir -p dir1/dir2/dir3`: Create nested directory hierarchy in one step.\n• `rmdir <foldername>`: Remove an empty directory (fails if folder contains files for safety).",
                    "• cd: डायरेक्टरी बदलें (cd .. ऊपर जाने के लिए, cd ~ होम के लिए, cd / रूट के लिए)।\n• mkdir: नया फ़ोल्डर बनाएँ (नेस्टेड फ़ोल्डर के लिए mkdir -p)।\n• rmdir: केवल खाली फ़ोल्डर हटाएँ।",
                    "• cd: ફોલ્ડર બદલો (cd .. પાછળ જવા, cd ~ હોમ માટે, cd / રૂટ માટે).\n• mkdir: નવું ફોલ્ડર બનાવો (નેસ્ટેડ માટે mkdir -p).\n• rmdir: ખાલી ફોલ્ડર ડીલીટ કરો."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t3_terminal_commands.jpg",
                imageCaption = LocalizedText("Ubuntu Terminal Shell Executing `mkdir`, `cd`, and Directory Creation Commands", "उबंटू टर्मिनल शेल में `mkdir` और `cd` कमांड निष्पादित करना", "ઉબુન્ટુ ટર્મિનલમાં `mkdir` અને `cd` કમાન્ડ્સનું એક્ઝિક્યુશન")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("File Creation, Manipulation & Passwords (`touch`, `cp`, `mv`, `cat`, `passwd`)", "फ़ाइल निर्माण, हेरफेर और पासवर्ड प्रबंधन", "ફાઇલ બનાવવી, કોપી, મૂવ અને પાસવર્ડ સેટિંગ્સ"),
                content = LocalizedText(
                    "• `touch file.txt`: Creates an empty file or updates access timestamp.\n• `cat file.txt`: Concatenate and print file content to terminal.\n• `cat > file.txt`: Write text directly from keyboard (Press `Ctrl + D` to save EOF).\n• `cp source.txt target.txt`: Copies a file without removing source.\n• `cp -r folder1 folder2`: Recursively copies an entire directory.\n• `mv old.txt new.txt`: Renames or moves a file to a new location.\n• `clear`: Clears the terminal screen (`Ctrl + L`).\n• `whoami`: Displays active user account.\n• `date`: Displays system date, time, and timezone.\n• `man <command>`: Opens the official Unix manual pager (Press `q` to exit).\n• `passwd`: Changes current user password (prompts for current and double-verifies new password without echo).",
                    "• touch: खाली फ़ाइल बनाएँ।\n• cat: फ़ाइल सामग्री देखें या लिखें (Ctrl + D से सहेजें)।\n• cp: फ़ाइल कॉपी करें (फ़ोल्डर के लिए cp -r)।\n• mv: फ़ाइल का नाम बदलें या स्थान बदलें।\n• clear: स्क्रीन साफ करें।\n• whoami: सक्रिय उपयोगकर्ता नाम।\n• date: सिस्टम दिनांक व समय।\n• man: मैनुअल गाइड (q से बाहर निकलें)।\n• passwd: उपयोगकर्ता पासवर्ड सुरक्षित रूप से बदलें।",
                    "• touch: ખાલી ફાઇલ બનાવો.\n• cat: ફાઇલનું લખાણ વાંચો અથવા ટાઇપ કરી Ctrl + D વડે સેવ કરો.\n• cp: ફાઇલની કોપી બનાવો (ફોલ્ડર માટે cp -r).\n• mv: ફાઇલ રીનેમ કરો અથવા ખસેડો.\n• clear: સ્ક્રીન સાફ કરો.\n• whoami: કયા યુઝરથી લોગિન છો તે બતાવે.\n• passwd: પાસવર્ડ બદલવા માટેનો કમાન્ડ."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t3_passwd_mgmt.jpg",
                imageCaption = LocalizedText("Ubuntu Terminal `passwd` Command Executing Secure User Password Modification", "उबंटू टर्मिनल `passwd` कमांड द्वारा सुरक्षित पासवर्ड परिवर्तन", "ઉબુન્ટુ ટર્મિનલ `passwd` કમાન્ડ વડે પાસવર્ડ બદલવાની પ્રક્રિયા")
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Launch GNOME Terminal", "GNOME टर्मिनल लॉन्च करें", "GNOME ટર્મિનલ ખોલો"), LocalizedText("Press shortcut Ctrl + Alt + T to invoke the terminal window. Observe shell prompt.", "टर्मिनल खोलने के लिए Ctrl + Alt + T दबाएँ। शेल प्रॉम्प्ट का निरीक्षण करें।", "Ctrl + Alt + T દબાવી ટર્મિનલ ખોલો અને પ્રોમ્પ્ટ જુઓ.")),
            PracticalProcedureStep(2, LocalizedText("Check Working Directory", "वर्तमान डायरेक्टरी जाँचें", "હાલની ડિરેક્ટરી તપાસો"), LocalizedText("Type `pwd` and press Enter. Verify output displays `/home/<username>`.", "'pwd' टाइप करें और एंटर दबाएँ। पुष्टि करें कि यह /home/user दिखाता है।", "'pwd' ટાઇપ કરી એન્ટર કરો; તે /home/username બતાવશે.")),
            PracticalProcedureStep(3, LocalizedText("Create Practice Directories", "अभ्यास डायरेक्टरी बनाएँ", "પ્રેક્ટિસ ફોલ્ડર બનાવો"), LocalizedText("Type `mkdir -p ~/copa_lab/batch1` and press Enter. Then navigate: `cd ~/copa_lab/batch1`.", "'mkdir -p ~/copa_lab/batch1' चलाएँ और फिर 'cd ~/copa_lab/batch1' करें।", "'mkdir -p ~/copa_lab/batch1' કમાન્ડ ચલાવી અંદર જવા 'cd ~/copa_lab/batch1' કરો.")),
            PracticalProcedureStep(4, LocalizedText("Create & Read Files", "फ़ाइलें बनाएँ और पढ़ें", "ફાઇલ બનાવી વાંચો"), LocalizedText("Type `touch notes.txt`. Then type `cat > notes.txt` > type: 'Welcome to COPA Linux Lab' > press Ctrl + D. Run `cat notes.txt`.", "'touch notes.txt' करें। 'cat > notes.txt' से टेक्स्ट लिखें, Ctrl + D दबाएँ और 'cat notes.txt' से देखें।", "'touch notes.txt' કરી 'cat > notes.txt' થી લખાણ લખી Ctrl + D દબાવો અને 'cat notes.txt' થી વાંચો.")),
            PracticalProcedureStep(5, LocalizedText("Copy & Rename Files", "फ़ाइलें कॉपी और नाम बदलें", "ફાઇલ કોપી અને રીનેમ કરો"), LocalizedText("Run `cp notes.txt backup.txt`. Run `mv backup.txt archive.txt`. Verify with `ls -l`.", "'cp notes.txt backup.txt' और 'mv backup.txt archive.txt' चलाएँ। 'ls -l' से सत्यापित करें।", "'cp notes.txt backup.txt' કરી 'mv backup.txt archive.txt' કરો અને 'ls -l' થી ચકાસો.")),
            PracticalProcedureStep(6, LocalizedText("Practice Password Update", "पासवर्ड अपडेट का अभ्यास करें", "પાસવર્ડ બદલવાની પ્રેક્ટિસ કરો"), LocalizedText("Type `passwd` and press Enter. Enter current password (keystrokes invisible for security), enter new password twice. Verify success.", "'passwd' टाइप करें। वर्तमान और नया पासवर्ड दर्ज करें (सुरक्षा के लिए कीस्ट्रोक्स छिपे रहते हैं)।", "'passwd' ટાઇપ કરી જૂનો અને નવો પાસવર્ડ દાખલ કરી અપડેટ પૂર્ણ કરો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch6/ch6_t3_chmod_permissions_summary.jpg",
        imageCaption = LocalizedText("Linux File Permissions (chmod rwx) & Essential Shell Commands Quick Reference", "लिनक्स फ़ाइल अनुमतियाँ (chmod rwx) और आवश्यक शेल कमांड संदर्भ मार्गदर्शिका", "લિનક્સ ફાઇલ પરમિશન્સ (chmod rwx) અને જરૂરી શેલ કમાન્ડ્સ સંદર્ભ માર્ગદર્શિકા"),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Linux Command Execution & Syntax Observations", "लिनक्स कमांड निष्पादन और सिंटैक्स अवलोकन", "લિનક્સ કમાન્ડ એક્ઝિક્યુશન અને સિન્ટેક્સ અવલોકન"),
            headers = listOf(
                LocalizedText("Linux Command", "लिनक्स कमांड", "કમાન્ડ"),
                LocalizedText("Purpose / Functionality", "उद्देश्य / कार्य", "કાર્ય / હેતુ"),
                LocalizedText("Test Argument Used", "प्रयुक्त तर्क", "સેમ્પલ આર્ગ્યુમેન્ટ"),
                LocalizedText("Observed Execution Result", "परिणाम", "પરિણામ")
            ),
            rows = listOf(
                listOf(LocalizedText("pwd", "pwd", "pwd"), LocalizedText("Print working directory", "वर्तमान डायरेक्टरी देखना", "હાલનો પાથ જોવો"), LocalizedText("None", "कोई नहीं", "None"), LocalizedText("/home/copa", "/home/copa", "/home/copa")),
                listOf(LocalizedText("mkdir", "mkdir", "mkdir"), LocalizedText("Make new directory", "नया फ़ोल्डर बनाना", "નવું ફોલ્ડર બનાવવું"), LocalizedText("-p lab/test", "-p lab/test", "-p lab/test"), LocalizedText("Directory created", "फ़ोल्डर बना", "ફોલ્ડર બન્યું")),
                listOf(LocalizedText("touch", "touch", "touch"), LocalizedText("Create empty file", "खाली फ़ाइल बनाना", "ખાલી ફાઇલ બનાવવી"), LocalizedText("file.txt", "file.txt", "file.txt"), LocalizedText("File created (0 bytes)", "फ़ाइल बनी", "ફાઇલ બની")),
                listOf(LocalizedText("cp", "cp", "cp"), LocalizedText("Copy file contents", "फ़ाइल कॉपी करना", "ફાઇલ કોપી કરવી"), LocalizedText("file.txt copy.txt", "file.txt copy.txt", "file.txt copy.txt"), LocalizedText("Duplicate created", "कॉपी बनी", "કોપી બની")),
                listOf(LocalizedText("mv", "mv", "mv"), LocalizedText("Move / Rename file", "नाम / स्थान बदलना", "રીનેમ / ખસેડવું"), LocalizedText("copy.txt final.txt", "copy.txt final.txt", "copy.txt final.txt"), LocalizedText("File renamed", "नाम बदला", "રીનેમ થયું")),
                listOf(LocalizedText("whoami", "whoami", "whoami"), LocalizedText("Display active username", "सक्रिय उपयोगकर्ता नाम", "ચાલુ યુઝર જોવું"), LocalizedText("None", "कोई नहीं", "None"), LocalizedText("copa", "copa", "copa"))
            )
        ),
        precautions = listOf(
            LocalizedText("CASE SENSITIVITY: Linux is strictly case-sensitive. 'Report.txt', 'report.txt', and 'REPORT.TXT' represent three completely distinct files.", "केस संवेदनशीलता: लिनक्स केस-संवेदनशील है। 'Report.txt' और 'report.txt' दो अलग फ़ाइलें हैं।", "લિનક્સમાં કેસ સેન્સિટિવિટી હોય છે: 'File.txt' અને 'file.txt' બંને અલગ ફાઇલો ગણાય છે."),
            LocalizedText("DESTRUCTIVE COMMAND DANGER: Commands like `rm -rf` permanently erase directories without moving to Trash. Never run `rm` commands with wildcards (`*`) without verifying paths.", "विनाशकारी कमांड चेतावनी: 'rm' रीसायकल बिन में भेजे बिना स्थायी रूप से हटा देता है। सावधानी से उपयोग करें।", "કાયમી ડીલીટ વોર્નિંગ: 'rm' કમાન્ડ આપવાથી ફાઇલ કાયમ માટે ભૂંસાઈ જાય છે; કાળજીપૂર્વક વાપરવો."),
            LocalizedText("Never execute terminal commands prefixed with `sudo` unless you fully understand their system-wide impact.", "'sudo' वाले कमांड तभी चलाएँ जब आप उनके प्रभाव को पूरी तरह समझते हों।", "અજાણ્યા કમાન્ડ્સ ક્યારેય 'sudo' લગાવીને ચલાવવા નહીં.")
        ),
        result = LocalizedText(
            "Successfully operated the Linux GNOME Terminal interface, executed navigation and directory listing commands, performed file creation, copy, and rename operations, and practiced secure password updating.",
            "लिनक्स GNOME टर्मिनल पर नेविगेशन, डायरेक्टरी लिस्टिंग, फ़ाइल निर्माण, कॉपी और नाम बदलने के कमांड का सफलतापूर्वक अभ्यास किया गया और पासवर्ड अपडेट किया गया।",
            "GNOME ટર્મિનલ પર ડિરેક્ટરી લિસ્ટિંગ, ફાઇલ બનાવવા, કોપી અને રીનેમ કરવાના લિનક્સ કમાન્ડ્સ અને પાસવર્ડ બદલવાની કામગીરી સફળતાપૂર્વક પૂર્ણ કરી."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the role of the shell in Linux?", "लिनक्स में शेल (Shell) की क्या भूमिका है?", "લિનક્સમાં શેલ (Shell) નું શું કાર્ય છે?"), LocalizedText("The shell is a command language interpreter that reads human commands from the terminal and translates them into kernel system calls.", "शेल एक कमांड दुभाषिया है जो उपयोगकर्ता कमांड को कर्नेल के लिए सिस्टम कॉल में अनुवाद करता है।", "શેલ એ કમાન્ડ ઇન્ટરપ્રિટર છે જે યુઝરના કમાન્ડ્સ વાંચીને કર્નલને સમજાવે છે.")),
            PracticalVivaQuestion(2, LocalizedText("What does the tilde `~` symbol represent in a Linux file path?", "लिनक्स फ़ाइल पथ में टिल्ड `~` प्रतीक क्या दर्शाता है?", "લિનક્સમાં `~` (tilde) નું નિશાન શું દર્શાવે છે?"), LocalizedText("It represents the current logged-in user's home directory (`/home/<username>`).", "यह वर्तमान उपयोगकर्ता की होम डायरेक्टरी (`/home/user`) का प्रतिनिधित्व करता है।", "તે ચાલુ યુઝરની હોમ ડિરેક્ટરી (`/home/username`) દર્શાવે છે.")),
            PracticalVivaQuestion(3, LocalizedText("What is the difference between relative and absolute paths in Linux?", "लिनक्स में सापेक्ष (Relative) और पूर्ण (Absolute) पथ में क्या अंतर है?", "Relative અને Absolute પાથ વચ્ચે શું તફાવત છે?"), LocalizedText("An absolute path starts from the system root (`/`), while a relative path starts from the current working directory.", "पूर्ण पथ रूट ('/') से शुरू होता है; सापेक्ष पथ वर्तमान डायरेक्टरी से शुरू होता है।", "Absolute પાથ રૂટ ('/') થી શરૂ થાય છે, જ્યારે Relative પાથ હાલના ફોલ્ડરથી શરૂ થાય છે.")),
            PracticalVivaQuestion(4, LocalizedText("Which command is used to remove an empty directory in Linux?", "लिनक्स में खाली डायरेक्टरी हटाने के लिए किस कमांड का उपयोग किया जाता है?", "લિનક્સમાં ખાલી ફોલ્ડર ડીલીટ કરવા કયો કમાન્ડ વપરાય છે?"), LocalizedText("`rmdir <directory-name>`.", "`rmdir <डायरेक्टरी-नाम>`।", "`rmdir <ડિરેક્ટરી-નેમ>`.")),
            PracticalVivaQuestion(5, LocalizedText("What does the `touch` command do if the specified file already exists?", "यदि निर्दिष्ट फ़ाइल पहले से मौजूद है, तो `touch` कमांड क्या करता है?", "જો ફાઇલ પહેલેથી બનેલી હોય તો `touch` કમાન્ડ શું કરે છે?"), LocalizedText("It updates the file's last modified access timestamp without altering its contents.", "यह सामग्री को बदले बिना फ़ाइल के अंतिम संशोधन समय को अपडेट करता है।", "તે લખાણ બદલ્યા વગર ફાઇલની તારીખ અને સમય અપડેટ કરે છે.")),
            PracticalVivaQuestion(6, LocalizedText("How do you copy a directory along with all its subdirectories in Linux?", "लिनक्स में सभी सब-डायरेक्टरी सहित डायरेक्टरी को कैसे कॉपी करें?", "આખું ફોલ્ડર તેની અંદરની તમામ ફાઇલો સાથે કોપી કરવા કયો સ્વિચ વપરાય છે?"), LocalizedText("Using the recursive switch `-r` with `cp` (e.g. `cp -r source/ destination/`).", "`cp -r` (रिकर्सिव स्विच) का उपयोग करके।", "`cp -r` (રિકર્સિવ સ્વિચ) વડે.")),
            PracticalVivaQuestion(7, LocalizedText("What does `cd ..` do?", "`cd ..` कमांड क्या करता है?", "`cd ..` કમાન્ડ શું કાર્ય કરે છે?"), LocalizedText("It moves the working directory one level up into the parent directory.", "यह वर्किंग डायरेक्टरी को एक स्तर ऊपर पैरेंट डायरेक्टरी में ले जाता है।", "તે ડિરેક્ટરી ટ્રીમાં એક સ્ટેપ પાછળ પેરેન્ટ ફોલ્ડરમાં જાય છે.")),
            PracticalVivaQuestion(8, LocalizedText("Why are keystrokes completely invisible when typing a password in Linux terminal?", "लिनक्स टर्मिनल में पासवर्ड टाइप करते समय कीस्ट्रोक्स पूरी तरह अदृश्य क्यों होते हैं?", "ટર્મિનલમાં પાસવર્ડ ટાઇપ કરતી વખતે અક્ષરો કેમ નથી દેખાતા?"), LocalizedText("It is a security feature (shoulder-surfing prevention) so onlookers cannot determine password length.", "यह सुरक्षा सुविधा है ताकि कोई पासवर्ड की लंबाई या वर्ण न देख सके।", "સુરક્ષા ખાતર, જેથી પાછળ ઉભેલી કોઈ વ્યક્તિ પાસવર્ડ કે તેની લંબાઈ જાણી ન શકે.")),
            PracticalVivaQuestion(9, LocalizedText("How do you exit from the `man` command manual pager?", "`man` कमांड गाइड से बाहर कैसे निकलें?", "`man` મેન્યુઅલમાંથી બહાર નીકળવા કઈ કી દબાવવી?"), LocalizedText("Press the lowercase letter `q` (quit).", "अक्षर 'q' (Quit) दबाएँ।", "'q' (Quit) કી દબાવવી.")),
            PracticalVivaQuestion(10, LocalizedText("Which command shows the current user logged into the shell session?", "शेल सत्र में सक्रिय उपयोगकर्ता दिखाने वाला कमांड कौन सा है?", "શેલ સત્રમાં ચાલુ યુઝર જોવા કયો કમાન્ડ વપરાય છે?"), LocalizedText("`whoami`.", "`whoami`।", "`whoami`."))
        ),
        importantPoints = listOf(
            LocalizedText("In Linux CLI, pressing `Tab` automatically autocompletes directory and file names.", "लिनक्स सीएलआई में Tab दबाने से फ़ाइल और फ़ोल्डर के नाम स्वतः पूरे हो जाते हैं।", "લિનક્સ ટર્મિનલમાં Tab કી દબાવવાથી ફાઇલ કે ફોલ્ડરનું નામ આપોઆપ પૂરું થઈ જાય છે."),
            LocalizedText("The `cat` command can combine multiple files: `cat file1.txt file2.txt > combined.txt`.", "'cat' कमांड कई फ़ाइलों को जोड़ सकता है: `cat file1.txt file2.txt > combined.txt`।", "'cat' કમાન્ડ વડે બે અલગ ફાઇલો ભેગી કરીને ત્રીજી નવી ફાઇલ બનાવી શકાય છે.")
        ),
        dosAndDonts = listOf(
            Pair(
                LocalizedText("Use `Tab` completion aggressively to prevent typing errors in long directory paths.", "टाइपिंग त्रुटियों से बचने के लिए Tab ऑटोकंप्लीट का उपयोग करें।", "લાંબા પાથમાં ટાઇપિંગ ભૂલો રોકવા Tab કી વાપરો."),
                LocalizedText("Do not use spaces in Linux file names; use underscores (e.g. `copa_notes.txt`).", "फ़ाइल नामों में स्पेस का उपयोग न करें; अंडरस्कोर (_) का उपयोग करें।", "લિનક્સ ફાઇલ નામોમાં જગ્યા (space) છોડવાને બદલે અંડરસ્કોર (_) વાપરો.")
            )
        )
    )

    // Topic 4: Use Linux Graphical User Interface (GUI)
    private val topic4 = PracticalTopic(
        id = 4,
        topicNumber = "6.4",
        title = LocalizedText(
            "Use the Linux Graphical User Interface for File and Folder Management, Exploring the System etc.",
            "फ़ाइल और फ़ोल्डर प्रबंधन और सिस्टम एक्सप्लोर करने के लिए लिनक्स जीयूआई का उपयोग",
            "ફાઇલ/ફોલ્ડર મેનેજમેન્ટ અને સિસ્ટમ જોવા માટે લિનક્સ GUI નો ઉપયોગ"
        ),
        shortDescription = LocalizedText(
            "Navigate Ubuntu GNOME desktop, manage files and folders with Nautilus Files manager, explore storage, and use the Application Menu.",
            "उबंटू GNOME डेस्कटॉप नेविगेट करें, नॉटिलस फ़ाइल मैनेजर से फ़ाइलें प्रबंधित करें, स्टोरेज देखें और एप्लिकेशन मेनू का उपयोग करें।",
            "GNOME ડેસ્કટોપ, નોટિલસ ફાઇલ મેનેજર વડે ફોલ્ડર મેનેજમેન્ટ, ડ્રાઇવ્સ અને એપ્લિકેશન મેનુ એક્સપ્લોર કરવું."
        ),
        aim = LocalizedText(
            "To interact with the Ubuntu GNOME Desktop Graphical User Interface, perform comprehensive file and folder management using the Nautilus Files application, restore deleted items from the Trash, and explore system storage locations.",
            "उबंटू GNOME डेस्कटॉप जीयूआई के साथ इंटरैक्ट करना, नॉटिलस फ़ाइल मैनेजर का उपयोग करके फ़ाइल/फ़ोल्डर प्रबंधन करना, ट्रैश से पुनर्स्थापित करना और स्टोरेज एक्सप्लोर करना।",
            "GNOME ગ્રાફિકલ યુઝર ઇન્ટરફેસ (GUI) નો ઉપયોગ કરવો, નોટિલસ ફાઇલ મેનેજરથી ફાઇલો/ફોલ્ડર્સનું સંચાલન કરવું અને ટ્રેશમાંથી રીસ્ટોર કરવું."
        ),
        learningObjectives = listOf(
            LocalizedText("Identify primary GNOME desktop interface elements (Top Panel, Dash/Dock, Activities).", "GNOME डेस्कटॉप के मुख्य तत्वों (टॉप पैनल, डॉक, गतिविधियां) की पहचान करें।", "ટોપ પેનલ, ડેશ ડોક અને એક્ટિવિટીઝ જેવા GUI ભાગો ઓળખવા."),
            LocalizedText("Open and navigate Nautilus Files Manager (Home, Documents, Downloads, Other Locations).", "नॉटिलस फ़ाइल मैनेजर को नेविगेट करें।", "Nautilus ફાઇલ મેનેજર નેવિગેટ કરવું."),
            LocalizedText("Create, copy, move, and rename files and directories using GUI context menus.", "राइट-क्लिक मेनू से फ़ाइलें और फ़ोल्डर बनाएँ, कॉपी करें और नाम बदलें।", "રાઇટ-ક્લિક મેનુથી ફાઇલો/ફોલ્ડર્સ બનાવવા, કોપી અને રીનેમ કરવા."),
            LocalizedText("Safely delete items to Trash and perform recovery restorations.", "फ़ाइलों को ट्रैश में हटाएँ और सुरक्षित रूप से पुनर्स्थापित करें।", "ફાઇલને Trash માં મોકલવી અને જરૂર પડે રીસ્ટોર કરવી."),
            LocalizedText("Explore mounted drives, USB flash drives, and the root filesystem tree.", "माउंट की गई ड्राइव, USB पेन ड्राइव और रूट फ़ाइल सिस्टम को एक्सप्लोर करें।", "USB ડ્રાઇવ્સ અને સિસ્ટમ સ્ટોરેજ લોકેશન્સ તપાસવા.")
        ),
        requirements = listOf(
            LocalizedText("Ubuntu Linux computer with active GNOME desktop session", "सक्रिय GNOME सत्र वाला उबंटू लिनक्स कंप्यूटर", "સક્રિય GNOME સત્ર ધરાવતું ઉબુન્ટુ કમ્પ્યુટર"),
            LocalizedText("USB Flash Drive for removable media exploration", "हटाने योग्य मीडिया परीक्षण के लिए USB फ्लैश ड्राइव", "ટેસ્ટિંગ માટે USB પેન ડ્રાઇવ")
        ),
        introduction = LocalizedText(
            "Ubuntu features GNOME Shell as its flagship Graphical User Interface (GUI), designed to provide a productive, clutter-free environment. Nautilus is the official file manager for GNOME, providing tabbed browsing, icon and list view layouts, powerful full-text search, and seamless drag-and-drop file operations. Managing files graphically complements command-line proficiency, giving students dual capabilities in modern IT workflows.",
            "उबंटू में GNOME शेल इसका मुख्य ग्राफिकल यूजर इंटरफेस है। नॉटिलस इसका आधिकारिक फ़ाइल मैनेजर है जो टैब ब्राउज़िंग, आइकन/सूची दृश्य, शक्तिशाली खोज और ड्रैग-एंड-ड्रॉप संचालन प्रदान करता है। ग्राफिकल रूप से फ़ाइलों को प्रबंधित करना छात्रों को आधुनिक आईटी वातावरण में बहुमुखी बनाता है।",
            "ઉબુન્ટુમાં GNOME Shell મુખ્ય GUI તરીકે કામ કરે છે. તેનું Nautilus ફાઇલ મેનેજર સરળ ટેબ બ્રાઉઝિંગ, સર્ચ, લિસ્ટ વ્યૂ અને ડ્રેગ-એન્ડ-ડ્રોપ ફીચર્સ આપે છે. કમાન્ડ લાઇન સાથે GUI ફાઇલ મેનેજમેન્ટ શીખવું પણ એટલું જ મહત્વપૂર્ણ છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("GNOME Desktop Interface Elements & Nautilus Navigation", "GNOME डेस्कटॉप इंटरफ़ेस तत्व और नॉटिलस नेविगेशन", "GNOME ડેસ્કટોપ એલિમેન્ટ્સ અને નોટિલસ નેવિગેશન"),
                content = LocalizedText(
                    "• Top Panel: Displays 'Activities' button, active application menu, Clock/Calendar, and Quick Settings (volume, Wi-Fi, power).\n• Dash / Dock: Left-hand bar holding pinned favorites and running applications.\n• Nautilus File Manager:\n  - Places Sidebar: Home, Desktop, Documents, Downloads, Music, Pictures, Videos, Trash.\n  - Path Bar: Interactive breadcrumb navigation at the top of the window.\n  - View Toggle: Grid view (large icons) vs List view (detailed columns for size, type, modified date).\n  - Search: Press `Ctrl + F` or click magnifying glass to instantly search file contents.",
                    "• टॉप पैनल: गतिविधियां (Activities), घड़ी/कैलेंडर और त्वरित सेटिंग्स (ध्वनि, वाई-फाई, पावर)।\n• डॉक: पिन किए गए पसंदीदा ऐप्स और चल रहे प्रोग्राम।\n• नॉटिलस फ़ाइल मैनेजर: होम, दस्तावेज़, डाउनलोड, संगीत, चित्र और ट्रैश साइडबार। पथ पट्टी और खोज (Ctrl + F)।",
                    "• ટોપ પેનલ: એક્ટિવિટીઝ, ઘડિયાળ અને ક્વિક સેટિંગ્સ.\n• ડોક: ડાબી બાજુએ પિન કરેલી એપ્સ.\n• નોટિલસ ફાઇલ મેનેજર: હોમ, ડોક્યુમેન્ટ્સ, ડાઉનલોડ્સ, પિક્ચર્સ અને ટ્રેશ સાઇડબાર. સર્ચ (Ctrl + F) અને લિસ્ટ વ્યૂ."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t4_file_manager.jpg",
                imageCaption = LocalizedText("Ubuntu Nautilus Files Manager Showing Standard Home Folder Directories", "उबंटू नॉटिलस फ़ाइल मैनेजर (होम फ़ोल्डर निर्देशिकाओं के साथ)", "ઉબુન્ટુ નોટિલસ ફાઇલ મેનેજર: હોમ ફોલ્ડર ડિરેક્ટરીઝ અને સાઇડબાર")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("File Operations, Trash Management & Application Grid", "फ़ाइल संचालन, ट्रैश प्रबंधन और एप्लिकेशन ग्रिड", "ફાઇલ ઓપરેશન્સ, ટ્રેશ મેનેજમેન્ટ અને એપ્લિકેશન ગ્રીડ"),
                content = LocalizedText(
                    "• Creating Items: Right-click empty space > 'New Folder' (Shortcut: `Ctrl + Shift + N`).\n• Copying & Moving: Select file > `Ctrl + C` (Copy) or `Ctrl + X` (Cut) > navigate to destination > `Ctrl + V` (Paste).\n• Renaming: Select file > press `F2` or right-click > 'Rename'.\n• Deleting to Trash: Press `Delete`. The file is moved to Trash without permanent destruction.\n• Restoring Files: Open Trash > select file > click 'Restore' (returns item to its original location).\n• Permanent Deletion: Press `Shift + Delete` (bypasses Trash - use with caution!).\n• Application Menu (App Grid): Click the 9 dots at the bottom of the Dock or press the Super (Windows) key twice.",
                    "• नया फ़ोल्डर: राइट-क्लिक > New Folder (Ctrl + Shift + N)।\n• कॉपी और मूव: Ctrl + C, Ctrl + X और Ctrl + V। नाम बदलना: F2 दबाएँ।\n• ट्रैश में हटाना: Delete दबाएँ। ट्रैश से 'Restore' करके वापस लाएँ। स्थायी हटाने हेतु Shift + Delete।\n• एप्लिकेशन ग्रिड: डॉक के नीचे 9-डॉट आइकन पर क्लिक करें।",
                    "• નવું ફોલ્ડર: રાઇટ-ક્લિક > New Folder (Ctrl + Shift + N).\n• કોપી/મૂવ: Ctrl + C અને Ctrl + V. નામ બદલવા F2.\n• ડીલીટ: Delete કી દબાવી Trash માં મોકલો. પાછું લાવવા 'Restore' કરો. કાયમી ડીલીટ માટે Shift + Delete.\n• એપ્લિકેશન ગ્રીડ: નીચે આપેલા 9-ડોટ્સ આઇકોન પર ક્લિક કરો."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t4_app_menu.jpg",
                imageCaption = LocalizedText("Ubuntu GNOME Fullscreen Applications Grid Showing Installed Programs", "स्थापित प्रोग्राम प्रदर्शित करता उबंटू GNOME फुलस्क्रीन एप्लिकेशन ग्रिड", "ઉબુન્ટુ GNOME એપ્લિકેશન ગ્રીડ: ઇન્સ્ટોલ કરેલા તમામ સોફ્ટવેર લિસ્ટ")
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Open Files Manager", "फ़ाइल मैनेजर खोलें", "ફાઇલ મેનેજર ખોલો"), LocalizedText("Click the 'Files' icon on the Dock or press Super key and type 'Files'.", "डॉक पर 'Files' आइकन पर क्लिक करें।", "ડોક પર આપેલા Files આઇકોન પર ક્લિક કરો.")),
            PracticalProcedureStep(2, LocalizedText("Create New Directory", "नई डायरेक्टरी बनाएँ", "નવું ફોલ્ડર બનાવો"), LocalizedText("In Documents, press Ctrl + Shift + N. Name the folder 'COPA_Practical' and press Enter.", "Documents में Ctrl + Shift + N दबाएँ। फ़ोल्डर का नाम 'COPA_Practical' रखें।", "Documents માં Ctrl + Shift + N દબાવી 'COPA_Practical' નામનું ફોલ્ડર બનાવો.")),
            PracticalProcedureStep(3, LocalizedText("Copy and Rename Files", "फ़ाइलें कॉपी और नाम बदलें", "ફાઇલ કોપી અને રીનેમ કરો"), LocalizedText("Create a document inside. Select it, press Ctrl + C, press Ctrl + V. Select duplicate, press F2, rename to 'report_final.txt'.", "फ़ाइल बनाएँ। Ctrl + C और Ctrl + V से कॉपी करें। F2 दबाकर नाम 'report_final.txt' रखें।", "ફાઇલ કોપી કરવા Ctrl + C અને Ctrl + V કરો. F2 દબાવી નામ 'report_final.txt' રાખો.")),
            PracticalProcedureStep(4, LocalizedText("Test Trash & Restore", "ट्रैश और पुनर्स्थापना का परीक्षण करें", "Trash અને Restore ચકાસો"), LocalizedText("Select 'report_final.txt' and press Delete. Open 'Trash' from sidebar. Right-click the file and click 'Restore from Trash'.", "फ़ाइल चुनकर Delete दबाएँ। ट्रैश खोलें। राइट-क्लिक करके 'Restore from Trash' चुनें।", "ફાઇલ પસંદ કરી Delete દબાવો. સાઇડબારમાંથી Trash ખોલી ફાઇલ પર રાઇટ-ક્લિક કરી 'Restore' કરો.")),
            PracticalProcedureStep(5, LocalizedText("Explore Other Locations", "अन्य स्थान एक्सप्लोर करें", "અન્ય લોકેશન્સ જુઓ"), LocalizedText("Click 'Other Locations' in sidebar. Click 'Computer' to view system root folders (/bin, /etc, /home, /usr, /var).", "साइडबार में 'Other Locations' पर क्लिक करें। 'Computer' पर क्लिक करके सिस्टम रूट फ़ोल्डर देखें।", "સાઇડબારમાં 'Other Locations' પર ક્લિક કરી કમ્પ્યુટરનું રૂટ ફોલ્ડર (/etc, /home) જુઓ."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch6/ch6_t4_trash_properties.jpg",
        imageCaption = LocalizedText("Ubuntu Files Trash Recovery & File Properties Permissions Dialog", "उबंटू फाइल्स ट्रैश पुनर्स्थापना और फ़ाइल गुण अनुमतियाँ संवाद", "ઉબુન્ટુ ફાઇલ્સ ટ્રેશ રીસ્ટોર અને ફાઇલ પ્રોપર્ટીઝ પરમિશન ડાયલોગ"),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Nautilus GUI File Management Actions Observation Table", "नॉटिलस जीयूआई फ़ाइल प्रबंधन क्रियाएं अवलोकन तालिका", "નોટિલસ GUI ફાઇલ મેનેજમેન્ટ અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("GUI Operation", "जीयूआई ऑपरेशन", "GUI ક્રિયા"),
                LocalizedText("Keyboard / Mouse Trigger", "शॉर्टकट / माउस क्रिया", "શોર્ટકટ કી / ટ્રિગર"),
                LocalizedText("Observed Result", "परिणाम", "પરિણામ")
            ),
            rows = listOf(
                listOf(LocalizedText("Create New Directory", "नया फ़ोल्डर बनाना", "નવું ફોલ્ડર"), LocalizedText("Ctrl + Shift + N", "Ctrl + Shift + N", "Ctrl + Shift + N"), LocalizedText("Folder 'COPA_Practical' created", "फ़ोल्डर बना", "સફળતાપૂર્વક બન્યું")),
                listOf(LocalizedText("Rename Selected Item", "नाम बदलना", "નામ બદલવું"), LocalizedText("F2", "F2", "F2"), LocalizedText("Editable text field activated", "नाम बदला", "રીનેમ ફીલ્ડ ઓપન")),
                listOf(LocalizedText("Send Item to Trash", "ट्रैश में भेजना", "Trash માં મોકલવું"), LocalizedText("Delete key", "Delete", "Delete"), LocalizedText("Moved to Trash folder", "ट्रैश में गया", "Trash માં ગયું")),
                listOf(LocalizedText("Restore from Trash", "ट्रैश से पुनर्स्थापना", "રીસ્ટોર કરવું"), LocalizedText("Right-click > Restore", "Restore विकल्प", "Right-click > Restore"), LocalizedText("Restored to original folder", "मूल स्थान पर लौटा", "મૂળ ફોલ્ડરમાં પાછું આવ્યું"))
            )
        ),
        precautions = listOf(
            LocalizedText("EMPTY TRASH CAUTION: Emptying the Trash permanently deletes all files contained inside without any recovery opportunity.", "ट्रैश खाली करने पर सभी फ़ाइलें स्थायी रूप से नष्ट हो जाती हैं; खाली करने से पहले सामग्री की जाँच करें।", "સાવચેતી: Trash ખાલી કરતા પહેલા અંદરની ફાઇલો ચકાસી લો; એકવાર ખાલી થયા પછી ડેટા પાછો નહીં મળે."),
            LocalizedText("Never modify or delete files located inside system root folders (`/etc`, `/boot`, `/usr`) without explicit instructor guidance.", "प्रशिक्षक के मार्गदर्शन के बिना सिस्टम रूट फ़ोल्डरों में फ़ाइलों को न बदलें।", "શિક્ષકની પરવાનગી વગર /etc કે /boot જેવા સિસ્ટમ ફોલ્ડરમાં છેડછાડ ન કરવી.")
        ),
        result = LocalizedText(
            "Successfully navigated the Ubuntu GNOME desktop environment, managed files and folders using Nautilus, executed Trash deletion and restorations, and explored system filesystem locations.",
            "उबंटू GNOME डेस्कटॉप और नॉटिलस फ़ाइल मैनेजर द्वारा फ़ाइलों और फ़ोल्डरों का सफलतापूर्वक प्रबंधन किया गया और ट्रैश रिकवरी का परीक्षण किया गया।",
            "ઉબુન્ટુ GNOME ડેસ્કટોપ અને નોટિલસ ફાઇલ મેનેજર દ્વારા ફોલ્ડર બનાવવા, ફાઇલ કોપી કરવા, Trash માંથી રીસ્ટોર કરવા અને સિસ્ટમ એક્સપ્લોર કરવાની કામગીરી સફળતાપૂર્વક પૂર્ણ કરી."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is Nautilus in Ubuntu Linux?", "उबंटू लिनक्स में नॉटिलस क्या है?", "ઉબુન્ટુ લિનક્સમાં Nautilus શું છે?"), LocalizedText("Nautilus is the default official graphical file manager for the GNOME desktop environment.", "नॉटिलस GNOME डेस्कटॉप वातावरण के लिए डिफ़ॉल्ट ग्राफिकल फ़ाइल मैनेजर है।", "Nautilus એ GNOME ડેસ્કટોપ માટેનું સત્તાવાર ગ્રાફિકલ ફાઇલ મેનેજર સોફ્ટવેર છે.")),
            PracticalVivaQuestion(2, LocalizedText("What is the keyboard shortcut to create a new folder in Nautilus?", "नॉटिलस में नया फ़ोल्डर बनाने का शॉर्टकट क्या है?", "Nautilus માં નવું ફોલ્ડર બનાવવાની શોર્ટકટ કી કઈ છે?"), LocalizedText("Ctrl + Shift + N.", "Ctrl + Shift + N.", "Ctrl + Shift + N.")),
            PracticalVivaQuestion(3, LocalizedText("What keyboard shortcut allows renaming a selected file or folder?", "चयनित फ़ाइल का नाम बदलने का शॉर्टकट क्या है?", "પસંદ કરેલી ફાઇલ રીનેમ કરવા કઈ કી દબાવવી?"), LocalizedText("F2.", "F2.", "F2.")),
            PracticalVivaQuestion(4, LocalizedText("What is the difference between pressing Delete versus Shift + Delete in Nautilus?", "Delete और Shift + Delete में क्या अंतर है?", "Delete અને Shift + Delete વચ્ચે શો તફાવત છે?"), LocalizedText("Delete moves files to the Trash for safe recovery; Shift + Delete permanently deletes files immediately.", "Delete फ़ाइल को ट्रैश में भेजता है; Shift + Delete इसे तुरंत स्थायी रूप से मिटा देता है।", "Delete ફાઇલને Trash માં મોકલે છે; Shift + Delete તરત જ કાયમ માટે ડીલીટ કરી નાખે છે.")),
            PracticalVivaQuestion(5, LocalizedText("Where are deleted files stored in Ubuntu before permanent removal?", "स्थायी रूप से हटाए जाने से पहले हटाई गई फ़ाइलें कहाँ संग्रहीत होती हैं?", "કાયમી ડીલીટ થતા પહેલા ફાઇલો ક્યાં સચવાય છે?"), LocalizedText("In the Trash folder (`~/.local/share/Trash`).", "ट्रैश (Trash) फ़ोल्डर में।", "Trash ફોલ્ડરમાં.")),
            PracticalVivaQuestion(6, LocalizedText("What happens when you click 'Restore from Trash' on a deleted item?", "ट्रैश में 'Restore' पर क्लिक करने पर क्या होता है?", "Trash માં 'Restore' ક્લિક કરવાથી શું થાય છે?"), LocalizedText("The file is moved back to the exact original directory from which it was deleted.", "फ़ाइल उसी मूल डायरेक्टरी में वापस लौट जाती है जहाँ से उसे हटाया गया था।", "ફાઇલ જ્યાંથી ડીલીટ થઈ હતી તે જ મૂળ ફોલ્ડરમાં પાછી આવી જાય છે.")),
            PracticalVivaQuestion(7, LocalizedText("How do you toggle between Grid View and List View in Nautilus?", "नॉटिलस में ग्रिड और सूची दृश्य के बीच कैसे स्विच करें?", "Nautilus માં Grid View અને List View વચ્ચે કેવી રીતે સ્વિચ કરવું?"), LocalizedText("By clicking the view toggle icons in the top-right corner of the Nautilus window.", "शीर्ष दाएँ कोने में दृश्य टॉगल आइकन पर क्लिक करके।", "વિન્ડોના ટોપ-રાઇટ ખૂણામાં આપેલા View આઇકોન પર ક્લિક કરીને.")),
            PracticalVivaQuestion(8, LocalizedText("How can you open the GNOME Applications Grid using the keyboard?", "कीबोर्ड से GNOME एप्लिकेशन ग्रिड कैसे खोलें?", "કીબોર્ડ વડે એપ્લિકેશન ગ્રીડ કેવી રીતે ખોલવી?"), LocalizedText("Press the Super (Windows) key twice, or press Super + A.", "Super (विंडोज़) कुंजी को दो बार दबाएँ या Super + A दबाएँ।", "Super (Windows) કી બે વાર દબાવો અથવા Super + A દબાવો.")),
            PracticalVivaQuestion(9, LocalizedText("What does 'Other Locations' in the Nautilus sidebar represent?", "साइडबार में 'Other Locations' क्या दर्शाता है?", "સાઇડબારમાં 'Other Locations' શું દર્શાવે છે?"), LocalizedText("It displays physical computer storage drives, partitions, network shares, and the root filesystem.", "यह कंप्यूटर स्टोरेज ड्राइव, विभाजन, नेटवर्क शेयर और रूट सिस्टम दिखाता है।", "તે હાર્ડ ડિસ્કના વિવિધ પાર્ટીશન્સ, નેટવર્ક ફોલ્ડર્સ અને રૂટ સિસ્ટમ બતાવે છે.")),
            PracticalVivaQuestion(10, LocalizedText("Which shortcut triggers the instant file search bar in Nautilus?", "नॉटिलस में त्वरित खोज बार खोलने का शॉर्टकट क्या है?", "Nautilus માં સર્ચ બાર ખોલવા કઈ શોર્ટકટ કી છે?"), LocalizedText("Ctrl + F.", "Ctrl + F.", "Ctrl + F."))
        ),
        importantPoints = listOf(
            LocalizedText("Hidden files can be viewed graphically in Nautilus by pressing the shortcut `Ctrl + H`.", "नॉटिलस में छिपी हुई फ़ाइलें देखने के लिए `Ctrl + H` दबाएँ।", "Nautilus માં હિડન ફાઇલો જોવા માટે `Ctrl + H` શોર્ટકટ કી વપરાય છે."),
            LocalizedText("Nautilus supports tabbed browsing: press `Ctrl + T` to open multiple folders in one window.", "નૉટિલસ ટેબ્સ સપોર્ટ કરે છે: `Ctrl + T` દબાવી એક જ વિન્ડોમાં અનેક ફોલ્ડર ખોલી શકાય છે.", "नॉटिलस में एक ही विंडो में कई फ़ोल्डर खोलने के लिए `Ctrl + T` दबाएँ।")
        ),
        dosAndDonts = listOf(
            Pair(
                LocalizedText("Use descriptive and standardized naming conventions for student practical project directories.", "छात्र प्रोजेक्ट फ़ोल्डरों के लिए वर्णनात्मक नामों का उपयोग करें।", "પ્રેક્ટિકલ ફોલ્ડર્સના સ્પષ્ટ અને સુવાચ્ય નામો રાખો."),
                LocalizedText("Do not bypass Trash using Shift + Delete unless you are positive the file is no longer required.", "जब तक आप निश्चित न हों कि फ़ाइल की आवश्यकता नहीं है, Shift + Delete का उपयोग न करें।", "ખાતરી ન હોય ત્યાં સુધી Shift + Delete ક્યારેય ન વાપરવું.")
            )
        )
    )

    // Topic 5: Customize Desktop Settings and Manage User Accounts
    private val topic5 = PracticalTopic(
        id = 5,
        topicNumber = "6.5",
        title = LocalizedText(
            "Customize Desktop Settings and Manage User Accounts in Linux",
            "लिनक्स में डेस्कटॉप सेटिंग्स को कस्टमाइज़ करना और उपयोगकर्ता खाते प्रबंधित करना",
            "લિનક્સમાં ડેસ્કટોપ સેટિંગ્સ કસ્ટમાઇઝ કરવા અને યુઝર એકાઉન્ટ્સ મેનેજ કરવા"
        ),
        shortDescription = LocalizedText(
            "Customize Ubuntu wallpaper, Dark theme, accent colors, dock layout, and configure Standard vs Administrator user accounts.",
            "उबंटू वॉलपेपर, डार्क थीम, एक्सेंट रंग, डॉक लेआउट कस्टमाइज़ करें और मानक बनाम प्रशासक उपयोगकर्ता खाते कॉन्फ़िगर करें।",
            "વોલપેપર બદલવું, ડાર્ક થીમ, કલર એક્સેન્ટ, ડોક સેટિંગ્સ અને Standard તથા Administrator યુઝર એકાઉન્ટ્સ મેનેજ કરવા."
        ),
        aim = LocalizedText(
            "To personalize the Ubuntu desktop appearance, configure display and sound options, understand Linux user privilege structures, and create and administer Standard and Administrator user profiles.",
            "उबंटू डेस्कटॉप उपस्थिति को निजीकृत करना, डिस्प्ले और ध्वनि विकल्प कॉन्फ़िगर करना, लिनक्स उपयोगकर्ता विशेषाधिकार संरचनाओं को समझना और मानक व व्यवस्थापक खाते प्रबंधित करना।",
            "ઉબુન્ટુ ડેસ્કટોપનો દેખાવ બદલવો, ડિસ્પ્લે અને સાઉન્ડ સેટિંગ્સ કરવા અને લિનક્સમાં સ્ટાન્ડર્ડ તથા એડમિનિસ્ટ્રેટર યુઝર એકાઉન્ટ્સ બનાવતા શીખવું."
        ),
        learningObjectives = listOf(
            LocalizedText("Access and navigate Ubuntu GNOME System Settings.", "उबंटू GNOME सिस्टम सेटिंग्स तक पहुंचें।", "GNOME સિસ્ટમ સેટિંગ્સ ખોલવા અને વાપરવા."),
            LocalizedText("Customize desktop style (Light vs Dark mode), accent colors, and custom wallpapers.", "डेस्कटॉप स्टाइल (लाइट/डार्क मोड), एक्सेंट रंग और वॉलपेपर कस्टमाइज़ करें।", "લાઇટ/ડાર્ક મોડ, કલર એક્સેન્ટ અને વોલપેપર બદલવા."),
            LocalizedText("Configure dock behavior (Icon size, auto-hide, position on screen).", "डॉक व्यवहार (आकार, ऑटो-हाइड, स्क्रीन स्थिति) कॉन्फ़िगर करें।", "ડોકનું કદ, ઓટો-હાઇડ અને સ્ક્રીન પોઝિશન સેટ કરવી."),
            LocalizedText("Distinguish between Standard users and Administrator (`sudo`) privileges.", "मानक उपयोगकर्ता और व्यवस्थापक विशेषाधिकारों के बीच अंतर करें।", "Standard યુઝર અને Administrator (sudo) વચ્ચેનો તફાવત સમજવો."),
            LocalizedText("Add a new user account, configure password authentication, and verify login.", "नया उपयोगकर्ता खाता जोड़ें, पासवर्ड कॉन्फ़िगर करें और लॉगिन सत्यापित करें।", "નવું યુઝર એકાઉન્ટ બનાવવું અને પાસવર્ડ સેટ કરવો.")
        ),
        requirements = listOf(
            LocalizedText("Ubuntu Linux computer with administrator account credentials", "व्यवस्थापक क्रेडेंशियल वाला उबंटू लिनक्स कंप्यूटर", "એડમિન ક્રેડેન્શિયલ ધરાવતું ઉબુન્ટુ કમ્પ્યુટર")
        ),
        introduction = LocalizedText(
            "Ubuntu Linux provides an integrated GNOME Control Center (Settings) that unifies desktop personalization with enterprise-grade system administration. Desktop appearance can be tailored with dark mode, accent palettes, and dock auto-hiding. Furthermore, Linux's multi-user security architecture cleanly isolates regular user environments: Standard users can access their own home folders and launch applications, while system configuration changes and software updates require administrative authentication.",
            "उबंटू लिनक्स एक एकीकृत सेटिंग्स पैनल प्रदान करता है जो डेस्कटॉप निजीकरण को सिस्टम प्रशासन के साथ जोड़ता है। डार्क मोड, रंग पट्टियाँ और डॉक ऑटो-हाइडिंग को आसानी से बदला जा सकता है। इसके अलावा, लिनक्स की बहु-उपयोगकर्ता वास्तुकला मानक उपयोगकर्ताओं और व्यवस्थापकों को अलग करती है, जिससे सिस्टम पूरी तरह सुरक्षित रहता है।",
            "ઉબુન્ટુમાં સેન્ટ્રલાઈઝ્ડ Settings પેનલ મળે છે. તેમાં ડાર્ક થીમ, કલર્સ અને ડોકને કસ્ટમાઇઝ કરી શકાય છે. લિનક્સમાં મલ્ટી-યુઝર સિક્યોરિટી હોવાથી Standard યુઝર્સ માત્ર પોતાના ફોલ્ડર વાપરી શકે છે, જ્યારે સિસ્ટમમાં ફેરફાર કરવા માટે Administrator પાસવર્ડની જરૂર પડે છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("Appearance & Dock Customization", "उपस्थिति और डॉक अनुकूलन", "દેખાવ અને ડોક કસ્ટમાઇઝેશન"),
                content = LocalizedText(
                    "• Style: Choose between 'Light' (crisp white window frames) and 'Dark' (ergonomic dark slate theme for eye comfort).\n• Accent Colors: Select from 10 vibrant accent highlights (Orange, Blue, Green, Purple, Red, Slate).\n• Wallpaper: Choose from pre-installed nature wallpapers or click 'Add Picture...' to import a custom desktop background.\n• Dock Settings:\n  - Auto-hide the Dock: Automatically slides dock off-screen when windows overlap.\n  - Icon Size: Adjust slider from 16px to 64px.\n  - Position: Left (default), Bottom, or Right edge of screen.",
                    "• स्टाइल: लाइट और डार्क मोड के बीच चयन करें।\n• एक्सेंट रंग: 10 आकर्षक रंगों में से चुनें (जैसे नीला, नारंगी)।\n• वॉलपेपर: पहले से मौजूद वॉलपेपर चुनें या कस्टम चित्र जोड़ें।\n• डॉक सेटिंग्स: ऑटो-हाइड सक्षम करें, आइकन आकार बदलें (16px-64px) और स्थिति (बाएँ, नीचे, दाएँ) सेट करें।",
                    "• સ્ટાઇલ: Light અથવા Dark મોડ પસંદ કરો.\n• કલર એક્સેન્ટ: 10 કલર્સમાંથી બ્લૂ, ઓરેન્જ વગેરે પસંદ કરો.\n• વોલપેપર: મનપસંદ વોલપેપર સેટ કરો.\n• ડોક સેટિંગ્સ: Auto-hide ઓન કરો અને આઇકોનની સાઇઝ નાની-મોટી કરો."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t5_appearance_settings.jpg",
                imageCaption = LocalizedText("Ubuntu Settings Appearance Panel: Dark Mode, Color Themes, and Dock Layout", "उबंटू सेटिंग्स उपस्थिति पैनल: डार्क मोड, रंग थीम और डॉक लेआउट", "ઉબુન્ટુ સેટિંગ્સ Appearance પેનલ: ડાર્ક મોડ અને ડોક કસ્ટમાઇઝેશન")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("Managing User Accounts (Standard vs Administrator)", "उपयोगकर्ता खाते प्रबंधित करना (मानक बनाम व्यवस्थापक)", "યુઝર એકાઉન્ટ્સ મેનેજ કરવા (Standard vs Administrator)"),
                content = LocalizedText(
                    "• Standard Account: Ideal for day-to-day student work. Cannot install software globally, alter network drivers, or modify `/etc` system configuration files.\n• Administrator Account: Member of the `sudo` group. Can execute administrative tasks by providing their password.\n• Account Creation Procedure:\n  - Navigate to Settings > Users.\n  - Click the orange 'Unlock...' button in the top right corner and enter your administrative password.\n  - Click '+ Add User...'.\n  - Select Account Type: 'Standard' (or 'Administrator').\n  - Enter Full Name and Username.\n  - Set Password now or allow user to set password at next login.\n  - Click 'Add' to finalize profile creation.",
                    "• मानक खाता (Standard): छात्रों के दैनिक कार्य के लिए। सिस्टम फ़ाइलों या सॉफ़्टवेयर को प्रभावित नहीं कर सकता।\n• व्यवस्थापक खाता (Administrator): 'sudo' समूह का सदस्य जो प्रशासनिक कार्य कर सकता है।\n• खाता निर्माण: Settings > Users > Unlock बटन दबाएँ > Add User पर क्लिक करें > प्रकार (Standard) चुनें और पासवर्ड सेट करें।",
                    "• Standard એકાઉન્ટ: રોજિંદા ઉપયોગ માટે. તે સિસ્ટમ સેટિંગ્સ કે નવા સોફ્ટવેર જાતે ઇન્સ્ટોલ ન કરી શકે.\n• Administrator એકાઉન્ટ: 'sudo' પાવર ધરાવતું એકાઉન્ટ જે તમામ ફેરફાર કરી શકે.\n• એકાઉન્ટ બનાવવું: Settings > Users > Unlock પર ક્લિક કરી એડમિન પાસવર્ડ આપો > Add User પર ક્લિક કરી વિગતો ભરો."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t5_user_accounts.jpg",
                imageCaption = LocalizedText("Ubuntu Settings Users Panel for Managing Standard and Administrator Accounts", "मानक और व्यवस्थापक खातों के प्रबंधन के लिए उबंटू उपयोगकर्ता सेटिंग्स", "ઉબુન્ટુ સેટિંગ્સ Users પેનલ: સ્ટાન્ડર્ડ અને એડમિન એકાઉન્ટ્સ મેનેજમેન્ટ")
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Open System Settings", "सिस्टम सेटिंग्स खोलें", "સિસ્ટમ સેટિંગ્સ ખોલો"), LocalizedText("Click top-right system status menu and click the gear 'Settings' icon.", "ऊपरी दाएँ सिस्टम मेनू पर क्लिक करें और गियर 'Settings' आइकन चुनें।", "ટોપ-રાઇટ સિસ્ટમ મેનુમાંથી Settings (ગિયર આઇકોન) ખોલો.")),
            PracticalProcedureStep(2, LocalizedText("Configure Appearance", "उपस्थिति कॉन्फ़िगर करें", "Appearance સેટ કરો"), LocalizedText("Select 'Appearance'. Click 'Dark' style. Select 'Blue' accent color. Toggle 'Auto-hide the Dock' on and observe behavior.", "'Appearance' चुनें। 'Dark' स्टाइल और 'Blue' एक्सेंट रंग चुनें। 'Auto-hide' चालू करें।", "Appearance માં Dark સ્ટાઇલ અને Blue કલર પસંદ કરો. Auto-hide ડોક ચાલુ કરી જુઓ.")),
            PracticalProcedureStep(3, LocalizedText("Unlock Users Management", "उपयोगकर्ता प्रबंधन अनलॉक करें", "Users પેનલ અનલોક કરો"), LocalizedText("Scroll left navigation pane and select 'Users'. Click the orange 'Unlock...' button in the header bar. Type your sudo password.", "बाएँ फलक से 'Users' चुनें। शीर्ष पट्टी पर 'Unlock' बटन क्लिक करें और पासवर्ड दर्ज करें।", "Users મેનુ પસંદ કરી ટોપ-રાઇટ પર આપેલા Unlock બટન પર ક્લિક કરી પાસવર્ડ નાખો.")),
            PracticalProcedureStep(4, LocalizedText("Add Standard Student Account", "मानक छात्र खाता जोड़ें", "નવું સ્ટુડન્ટ એકાઉન્ટ બનાવો"), LocalizedText("Click '+ Add User...'. Select 'Standard'. Enter Full Name 'COPA Student', Username 'student2', set a strong password, and click 'Add'.", "'+ Add User' पर क्लिक करें। 'Standard' चुनें। नाम 'COPA Student', यूजरनेम 'student2' रखें और पासवर्ड सेट करें।", "'+ Add User' પર ક્લિક કરી Standard પસંદ કરો. નામ અને પાસવર્ડ આપી Add કરો.")),
            PracticalProcedureStep(5, LocalizedText("Verify User in System", "सिस्टम में उपयोगकर्ता सत्यापित करें", "યુઝર એકાઉન્ટ ચકાસો"), LocalizedText("Verify the new user appears in the user list. Lock the panel by clicking the Lock icon.", "पुष्टि करें कि नया उपयोगकर्ता सूची में दिखाई दे रहा है। लॉक आइकन दबाकर पैनल लॉक करें।", "લિસ્ટમાં નવું એકાઉન્ટ આવી ગયું છે તેની ખાતરી કરી Lock બટન દબાવો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch6/ch6_t5_add_user_dialog.jpg",
        imageCaption = LocalizedText("Ubuntu GNOME Settings: Add New Standard/Administrator User Account Dialog", "उबंटू GNOME सेटिंग्स: नया मानक/व्यवस्थापक उपयोगकर्ता खाता जोड़ने का संवाद", "ઉબુન્ટુ GNOME સેટિંગ્સ: નવું Standard/Administrator યુઝર એકાઉન્ટ ઉમેરવાનો ડાયલોગ"),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Desktop Settings Customization & Account Verification Table", "डेस्कटॉप सेटिंग्स अनुकूलन और खाता सत्यापन तालिका", "ડેસ્કટોપ સેટિંગ્સ અને યુઝર એકાઉન્ટ અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("Setting Area", "सेटिंग क्षेत्र", "વિભાગ"),
                LocalizedText("Parameter Configured", "कॉन्फ़िगर पैरामीटर", "સેટિંગ પેરામીટર"),
                LocalizedText("Applied Value", "लागू मान", "સેટ કરેલ કિંમત"),
                LocalizedText("Status", "स्थिति", "સ્થિતિ")
            ),
            rows = listOf(
                listOf(LocalizedText("Appearance Style", "थीम स्टाइल", "થીમ સ્ટાઇલ"), LocalizedText("Color Scheme", "रंग योजना", "કલર સ્કીમ"), LocalizedText("Dark Theme Active", "डार्क थीम", "Dark Theme"), LocalizedText("Applied", "सत्यापित", "સફળ")),
                listOf(LocalizedText("Accent Palette", "एक्सेंट रंग", "કલર એક્સેન્ટ"), LocalizedText("Highlight Color", "हाइलाइट रंग", "હાઇલાઇટ"), LocalizedText("Blue / Slate", "नीला", "Blue"), LocalizedText("Applied", "सत्यापित", "સફળ")),
                listOf(LocalizedText("Dock Behavior", "डॉक व्यवहार", "ડોક સેટિંગ"), LocalizedText("Auto-hide Feature", "ऑटो-हाइड", "Auto-hide"), LocalizedText("Enabled (Hides on overlap)", "सक्षम", "ઓન"), LocalizedText("Functional", "कार्यरत", "સફળ")),
                listOf(LocalizedText("User Profile", "उपयोगकर्ता प्रोफ़ाइल", "યુઝર પ્રોફાઇલ"), LocalizedText("Account Privileges", "विशेषाधिकार", "હકો"), LocalizedText("Standard Non-Root", "मानक खाता", "Standard"), LocalizedText("Created OK", "सत्यापित", "સફળ"))
            )
        ),
        precautions = listOf(
            LocalizedText("Never grant Administrator rights to untrusted or shared guest accounts; doing so allows accidental or malicious system changes.", "अविश्वसनीय उपयोगकर्ताओं को कभी भी व्यवस्थापक अधिकार न दें।", "અજાણ્યા કે ગેસ્ટ એકાઉન્ટ્સને ક્યારેય એડમિનિસ્ટ્રેટર અધિકાર ન આપવા."),
            LocalizedText("Always remember or safely record the master root/sudo password; resetting it requires booting into GRUB single-user mode.", "हमेशा व्यवस्थापक पासवर्ड याद रखें या सुरक्षित रखें; इसे रीसेट करने के लिए रिकवरी मोड की आवश्यकता होती है।", "મુખ્ય એડમિન પાસવર્ડ ક્યારેય ભૂલવો નહીં; તેને રીસેટ કરવા માટે GRUB રિકવરી કરવી પડે છે.")
        ),
        result = LocalizedText(
            "Successfully configured Ubuntu GNOME desktop appearance, dark mode, accent palettes, dock positioning, and created a secure standard user account.",
            "उबंटू GNOME डेस्कटॉप पर डार्क मोड, एक्सेंट रंग और डॉक सेटिंग्स को सफलतापूर्वक बदला गया और एक नया मानक उपयोगकर्ता खाता बनाया गया।",
            "ઉબુન્ટુ ડેસ્કટોપ થીમ, ડાર્ક મોડ, ડોક સેટિંગ્સ સફળતાપૂર્વક કસ્ટમાઇઝ કર્યા અને નવું સ્ટાન્ડર્ડ યુઝર એકાઉન્ટ સુરક્ષિત રીતે બનાવ્યું."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("Where is Ubuntu system settings accessed in the GNOME interface?", "GNOME इंटरफ़ेस में उबंटू सिस्टम सेटिंग्स कहाँ से खोली जाती हैं?", "GNOME માં સિસ્ટમ સેટિંગ્સ ક્યાંથી ખોલી શકાય છે?"), LocalizedText("From the top-right System Menu (Quick Settings) or by launching 'Settings' from the Dock/App Grid.", "शीर्ष दाएँ सिस्टम मेनू से या डॉक/एप्लिकेशन ग्रिड से 'Settings' खोलकर।", "ટોપ-રાઇટ સિસ્ટમ મેનુમાંથી અથવા એપ્લિકેશન ગ્રીડમાંથી 'Settings' ખોલી શકાય છે.")),
            PracticalVivaQuestion(2, LocalizedText("What are the two primary desktop window theme styles in Ubuntu?", "उबंटू में दो प्राथमिक डेस्कटॉप विंडो थीम कौन सी हैं?", "ઉબુન્ટુમાં કઈ બે મુખ્ય થીમ સ્ટાઇલ મળે છે?"), LocalizedText("'Light' and 'Dark' themes.", "लाइट (Light) और डार्क (Dark) थीम।", "Light અને Dark થીમ્સ.")),
            PracticalVivaQuestion(3, LocalizedText("What is the difference between a Standard user and an Administrator in Ubuntu?", "मानक उपयोगकर्ता और व्यवस्थापक में क्या अंतर है?", "Standard અને Administrator યુઝર વચ્ચે શો તફાવત છે?"), LocalizedText("Administrators can use `sudo` to perform system-level tasks and software updates; Standard users are restricted to their own home folder.", "व्यवस्थापक 'sudo' का उपयोग कर सकते हैं; मानक उपयोगकर्ता केवल अपने होम फ़ोल्डर तक सीमित होते हैं।", "Administrator એકાઉન્ટ 'sudo' વાપરીને સિસ્ટમ ફેરફાર કરી શકે છે; Standard યુઝર માત્ર પોતાના ફોલ્ડરમાં જ કામ કરી શકે છે.")),
            PracticalVivaQuestion(4, LocalizedText("Why must you click the 'Unlock' button in Settings > Users before adding a user?", "उपयोगकर्ता जोड़ने से पहले 'Unlock' बटन पर क्लिक करना क्यों आवश्यक है?", "Users પેનલમાં નવો યુઝર ઉમેરતા પહેલા 'Unlock' કેમ કરવું પડે છે?"), LocalizedText("To authenticate with administrator credentials (PolicyKit/sudo), preventing unauthorized account modifications.", "अनधिकृत खाता परिवर्तनों को रोकने के लिए व्यवस्थापक पासवर्ड से प्रमाणित करने हेतु।", "સુરક્ષા ખાતર એડમિન પાસવર્ડ આપી પેનલ પ્રમાણિત કરવા માટે.")),
            PracticalVivaQuestion(5, LocalizedText("What happens when you enable 'Auto-hide the Dock' in Ubuntu?", "उबंटू में 'Auto-hide the Dock' चालू करने पर क्या होता है?", "ઉબુન્ટુમાં 'Auto-hide the Dock' ચાલુ કરવાથી શું થાય છે?"), LocalizedText("The dock automatically slides off-screen when an active application window overlaps its area, maximizing screen space.", "जब कोई विंडो डॉक के ऊपर आती है तो डॉक स्क्रीन से छिप जाता है।", "જ્યારે કોઈ વિન્ડો ડોકની ઉપર આવે ત્યારે ડોક આપમેળે છુપાઈ જાય છે જેથી વધુ જગ્યા મળે છે.")),
            PracticalVivaQuestion(6, LocalizedText("How can you import a custom wallpaper in Ubuntu Settings?", "उबंटू सेटिंग्स में कस्टम वॉलपेपर कैसे जोड़ें?", "ઉબુન્ટુ સેટિંગ્સમાં પોતાનો ફોટો વોલપેપર તરીકે કેવી રીતે મુકવો?"), LocalizedText("Go to Settings > Appearance, click 'Add Picture...', browse to your image, and select it.", "Settings > Appearance में 'Add Picture' पर क्लिक करके अपनी छवि चुनें।", "Settings > Appearance માં જઈ 'Add Picture' ક્લિક કરી ફોટો સિલેક્ટ કરવો.")),
            PracticalVivaQuestion(7, LocalizedText("Which configuration file stores local user account records in Linux?", "लिनक्स में स्थानीय उपयोगकर्ता खातों का रिकॉर्ड किस फ़ाइल में होता है?", "લિનક્સમાં સ્થાનિક યુઝર એકાઉન્ટ્સની યાદી કઈ ફાઇલમાં સચવાય છે?"), LocalizedText("`/etc/passwd`.", "`/etc/passwd` फ़ाइल में।", "`/etc/passwd` ફાઇલમાં.")),
            PracticalVivaQuestion(8, LocalizedText("Where are user password hashes securely stored in Linux?", "लिनक्स में उपयोगकर्ता पासवर्ड हैश कहाँ सुरक्षित रूप से संग्रहीत होते हैं?", "લિનક્સમાં એન્ક્રિપ્ટેડ પાસવર્ડ્સ કઈ ફાઇલમાં સુરક્ષિત રહે છે?"), LocalizedText("`/etc/shadow` (readable only by root).", "`/etc/shadow` (केवल रूट द्वारा पठनीय)।", "`/etc/shadow` (માત્ર root જ વાંચી શકે છે).")),
            PracticalVivaQuestion(9, LocalizedText("What does 'Night Light' in Ubuntu Displays settings do?", "उबंटू डिस्प्ले सेटिंग्स में 'Night Light' क्या करता है?", "ઉબુન્ટુ ડિસ્પ્લે સેટિંગ્સમાં 'Night Light' નું શું કાર્ય છે?"), LocalizedText("It shifts screen color to warmer tones at night, reducing blue light emission to ease eye strain.", "यह स्क्रीन से नीली रोशनी कम करके आँखों के तनाव को कम करता है।", "તે રાત્રે બ્લૂ લાઈટ ઓછી કરી સ્ક્રીન કલર વોર્મ કરે છે જેથી આંખો પર તાણ ન પડે.")),
            PracticalVivaQuestion(10, LocalizedText("How do you switch between logged-in user accounts in Ubuntu?", "उबंटू में उपयोगकर्ताओं के बीच कैसे स्विच करें?", "ઉબુન્ટુમાં બીજા યુઝર એકાઉન્ટમાં કેવી રીતે સ્વિચ કરવું?"), LocalizedText("Click top-right Quick Settings menu > Power button > select 'Switch User' or 'Log Out'.", "ऊपरी दाएँ सिस्टम मेनू > पावर बटन > 'Switch User' चुनें।", "ટોપ-રાઇટ સિસ્ટમ મેનુમાં પાવર બટન પર ક્લિક કરી 'Switch User' પસંદ કરવું."))
        ),
        importantPoints = listOf(
            LocalizedText("Linux user IDs (UIDs) for human regular users begin at 1000 in Ubuntu.", "उबंटू में नियमित उपयोगकर्ताओं के लिए यूज़र आईडी (UID) 1000 से शुरू होती है।", "લિનક્સમાં સામાન્ય યુઝર્સ માટે User ID (UID) ૧૦૦૦ થી શરૂ થાય છે."),
            LocalizedText("The `sudoers` file located at `/etc/sudoers` defines which users and groups have administrative authority.", "प्रशासनिक विशेषाधिकार `/etc/sudoers` फ़ाइल द्वारा परिभाषित किए जाते हैं।", "એડમિનિસ્ટ્રેટિવ અધિકારો `/etc/sudoers` ફાઇલમાં વ્યાખ્યાયિત હોય છે.")
        ),
        dosAndDonts = listOf(
            Pair(
                LocalizedText("Configure a strong alphanumeric password with at least 8 to 12 characters for all user profiles.", "सभी खातों के लिए कम से कम 8-12 वर्णों का मजबूत पासवर्ड सेट करें।", "બધા એકાઉન્ટ્સ માટે ઓછામાં ઓછા ૮ થી ૧૨ અક્ષરોનો મજબૂત પાસવર્ડ રાખો."),
                LocalizedText("Do not enable 'Automatic Login' on computers shared by multiple lab students.", "साझा लैब कंप्यूटरों पर 'Automatic Login' चालू न करें।", "લેબના કમ્પ્યુટર્સમાં 'Automatic Login' ચાલુ ન રાખવું.")
            )
        )
    )

    // Topic 6: View System Properties and Manage System Settings
    private val topic6 = PracticalTopic(
        id = 6,
        topicNumber = "6.6",
        title = LocalizedText(
            "View System Properties and Manage System Settings in Linux",
            "लिनक्स में सिस्टम गुण देखना और सिस्टम सेटिंग्स प्रबंधित करना",
            "લિનક્સમાં સિસ્ટમ પ્રોપર્ટીઝ જોવી અને સિસ્ટમ સેટિંગ્સ મેનેજ કરવા"
        ),
        shortDescription = LocalizedText(
            "Inspect Ubuntu OS version, processor, RAM, storage utilization, monitor system performance in real-time, and check software updates.",
            "उबंटू ओएस संस्करण, प्रोसेसर, रैम, स्टोरेज उपयोग का निरीक्षण करें, रीयल-टाइम में सिस्टम प्रदर्शन की निगरानी करें और सॉफ़्टवेयर अपडेट देखें।",
            "ઉબુન્ટુ OS વર્ઝન, પ્રોસેસર, રેમ, સ્ટોરેજ વપરાશ તપાસવો, રીઅલ-ટાઇમ સિસ્ટમ મોનિટર અને સોફ્ટવેર અપડેટ્સ મેનેજ કરવા."
        ),
        aim = LocalizedText(
            "To inspect detailed Ubuntu hardware and operating system specifications using GUI About panels and command-line diagnostics, analyze real-time CPU, RAM, and network utilization using System Monitor, and verify update status.",
            "GUI और कमांड-लाइन का उपयोग करके उबंटू हार्डवेयर और ओएस विनिर्देशों का निरीक्षण करना, सिस्टम मॉनिटर से सीपीयू और रैम उपयोग का विश्लेषण करना और अपडेट सत्यापित करना।",
            "GUI અને કમાન્ડ-લાઇન દ્વારા કમ્પ્યુટર હાર્ડવેર, લિનક્સ વર્ઝન અને સ્ટોરેજ તપાસવું તથા System Monitor વડે CPU અને મેમરી વપરાશનું વિશ્લેષણ કરવું."
        ),
        learningObjectives = listOf(
            LocalizedText("View Ubuntu OS edition, GNOME version, and hardware architecture in Settings > About.", "Settings > About में उबंटू संस्करण और हार्डवेयर विवरण देखें।", "Settings > About માં જઈ OS વર્ઝન અને હાર્ડવેર વિગતો જોવી."),
            LocalizedText("Inspect system hardware using CLI commands (`lscpu`, `free -h`, `df -h`, `uname -r`).", "कमांड लाइन (lscpu, free -h, df -h) से हार्डवेयर की जाँच करें।", "CLI કમાન્ડ્સ (lscpu, free -h, df -h) વડે હાર્ડવેર તપાસવું."),
            LocalizedText("Monitor live CPU core utilization and memory history using Ubuntu System Monitor.", "सिस्टम मॉनिटर से लाइव सीपीयू और मेमोरी उपयोग की निगरानी करें।", "System Monitor વડે CPU અને રેમનો લાઈવ ગ્રાફ જોવો."),
            LocalizedText("Analyze active system processes and resource consumption.", "सक्रिय प्रक्रियाओं और संसाधन खपत का विश्लेषण करें।", "ચાલતી પ્રોસેસીસ અને તેમનો મેમરી વપરાશ સમજવો."),
            LocalizedText("Check repository update channels using Software Updater.", "सॉफ्टवेयर अपडेटर का उपयोग करके अपडेट चैनलों की जाँच करें।", "Software Updater વડે સિક્યોરિટી અપડેટ્સ ચકાસવા.")
        ),
        requirements = listOf(
            LocalizedText("Ubuntu Linux computer system with active graphical environment", "सक्रिय ग्राफिकल वातावरण वाला उबंटू लिनक्स कंप्यूटर", "ઉબુન્ટુ લિનક્સ કમ્પ્યુટર સિસ્ટમ")
        ),
        introduction = LocalizedText(
            "A core competence of every Computer Operator is knowing how to inspect system hardware and diagnose performance bottlenecks. Ubuntu delivers both high-level graphical overviews and granular terminal telemetry. The 'About' panel displays processor specifications, total RAM, graphics hardware, and OS build info. Complementing this, 'Ubuntu System Monitor' functions like Windows Task Manager, providing real-time color-coded graphs of multi-core CPU loads, memory footprint, and network throughput.",
            "प्रत्येक कंप्यूटर ऑपरेटर के लिए हार्डवेयर का निरीक्षण करना और सिस्टम प्रदर्शन का निदान करना आवश्यक है। उबंटू में 'About' पैनल प्रोसेसर, रैम, ग्राफिक्स और ओएस संस्करण दिखाता है। इसके अलावा, 'उबंटू सिस्टम मॉनिटर' विंडोज़ टास्क मैनेजर की तरह काम करता है, जो रीयल-टाइम सीपीयू लोड, मेमोरी उपयोग और नेटवर्क ग्राफ़ प्रदर्शित करता है।",
            "કમ્પ્યુટર ઓપરેટર માટે સિસ્ટમનું હાર્ડવેર અને પર્ફોર્મન્સ તપાસવું ખૂબ જરૂરી છે. Settings માં આપેલ 'About' પેનલ પ્રોસેસર, રેમ અને લિનક્સ વર્ઝન દર્શાવે છે. ઉપરાંત 'System Monitor' ટૂલ વિન્ડોઝના ટાસ્ક મેનેજરની જેમ CPU, રેમ અને નેટવર્કનો લાઈવ ગ્રાફ બતાવે છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("About System Hardware & OS Properties", "सिस्टम हार्डवेयर और ओएस गुण", "સિસ્ટમ હાર્ડવેર અને OS પ્રોપર્ટીઝ"),
                content = LocalizedText(
                    "• Device Name: Hostname identifier on the local network.\n• Memory: Total installed physical RAM (e.g., 8.0 GiB or 16.0 GiB).\n• Processor: CPU manufacturer, model, clock speed, and core count (e.g. Intel Core i5 / AMD Ryzen).\n• Graphics: GPU model (Intel UHD, NVIDIA GeForce, AMD Radeon).\n• Disk Capacity: Total internal non-volatile physical storage.\n• OS Name: e.g. Ubuntu 22.04.4 LTS / Ubuntu 24.04 LTS (64-bit).\n• GNOME Version: Window manager revision.\n• Windowing System: Wayland (modern default) or X11 (legacy compatibility).",
                    "• डिवाइस का नाम: नेटवर्क पर पहचान।\n• मेमोरी: कुल स्थापित भौतिक रैम (जैसे 8.0 GiB या 16.0 GiB)।\n• प्रोसेसर: सीपीयू मॉडल, क्लॉक स्पीड और कोर की संख्या।\n• डिस्क क्षमता: कुल स्टोरेज।\n• ओएस का नाम: उबंटू एलटीएस (64-बिट)।\n• विंडोइंग सिस्टम: वेयलैंड (Wayland) या X11।",
                    "• Device Name: કમ્પ્યુટરનું નેટવર્ક નામ.\n• Memory: કુલ ફિઝિકલ રેમ (દા.ત. 8 GB કે 16 GB).\n• Processor: CPU મોડલ અને સ્પીડ.\n• Disk Capacity: કુલ હાર્ડ ડિસ્ક સ્ટોરેજ.\n• OS Name: ઉબુન્ટુ વર્ઝન (64-બીટ).\n• Windowing System: Wayland અથવા X11."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t6_system_properties.jpg",
                imageCaption = LocalizedText("Ubuntu Settings About Panel Displaying Hardware Specs, Memory, and OS Build", "उबंटू सेटिंग्स About पैनल: हार्डवेयर विनिर्देश, मेमोरी और ओएस विवरण", "ઉબુન્ટુ સેટિંગ્સ About પેનલ: હાર્ડવેર વિગતો, મેમરી અને OS વર્ઝન")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("Live Resource Monitoring & CLI Diagnostics", "लाइव संसाधन निगरानी और सीएलआई डायग्नोस्टिक्स", "લાઇવ રિસોર્સ મોનિટરિંગ અને CLI કમાન્ડ્સ"),
                content = LocalizedText(
                    "• Ubuntu System Monitor (GUI):\n  - Processes Tab: Lists active tasks with Process Name, User, % CPU, ID, and Memory footprint.\n  - Resources Tab: Dynamic multi-color line graphs for CPU cores, Memory and Swap History, and Network upload/download speeds.\n  - File Systems Tab: Lists drive devices, directory mount points, filesystem types (ext4, vfat), and % space used.\n• Powerful Diagnostic CLI Commands:\n  - `uname -r`: Kernel release version.\n  - `lscpu`: Comprehensive CPU microarchitecture, cache sizes, and thread count.\n  - `free -h`: Human-readable RAM summary (Total, Used, Free, Available).\n  - `df -h`: Disk free statistics for all mounted partitions.",
                    "• उबंटू सिस्टम मॉनिटर (GUI):\n  - Processes: चल रहे प्रोग्राम, सीपीयू% और मेमोरी खपत।\n  - Resources: सीपीयू कोर, मेमोरी और नेटवर्क का रीयल-टाइम ग्राफ़।\n  - File Systems: पार्टीशन और डिस्क उपयोग%।\n• उपयोगी सीएलआई कमांड:\n  - uname -r (कर्नेल संस्करण), lscpu (सीपीयू विवरण), free -h (रैम उपयोग), df -h (डिस्क स्पेस)।",
                    "• System Monitor: પ્રોસેસીસ, CPU હિસ્ટ્રી, રેમ વપરાશ અને નેટવર્ક સ્પીડનો લાઈવ ગ્રાફ બતાવે છે.\n• CLI કમાન્ડ્સ:\n  - uname -r: લિનક્સ કર્નલ વર્ઝન બતાવે.\n  - free -h: કુલ અને વપરાયેલી રેમ બતાવે.\n  - df -h: કઈ ડ્રાઇવમાં કેટલી જગ્યા ખાલી છે તે બતાવે."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t6_system_monitor.jpg",
                imageCaption = LocalizedText("Ubuntu System Monitor: Real-Time CPU History, Memory Graphs, and Network Throughput", "उबंटू सिस्टम मॉनिटर: रीयल-टाइम सीपीयू इतिहास, मेमोरी ग्राफ़ और नेटवर्क", "ઉબુન્ટુ સિસ્ટમ મોનિટર: CPU, મેમરી અને નેટવર્કનો રીઅલ-ટાઇમ ગ્રાફ")
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Open About Panel", "About पैनल खोलें", "About પેનલ ખોલો"), LocalizedText("Go to Settings > scroll to the bottom of the left sidebar > click 'About'.", "Settings खोलें > बाएँ साइडबार में नीचे स्क्रॉल करें > 'About' पर क्लिक करें।", "Settings માં જઈ નીચે આપેલા 'About' પર ક્લિક કરો.")),
            PracticalProcedureStep(2, LocalizedText("Record Hardware Specs", "हार्डवेयर विनिर्देश नोट करें", "હાર્ડવેર વિગતો નોંધી લો"), LocalizedText("Note down Device Name, Memory (RAM), Processor model, Graphics, Disk Capacity, and OS Name in your observation sheet.", "डिवाइस का नाम, मेमोरी (रैम), प्रोसेसर मॉडल, डिस्क क्षमता और ओएस का नाम नोट करें।", "મેમરી (રેમ), પ્રોસેસર મોડલ, સ્ટોરેજ અને OS વર્ઝન નોંધી લો.")),
            PracticalProcedureStep(3, LocalizedText("Run CLI Hardware Queries", "कमांड लाइन से हार्डवेयर जाँचें", "CLI કમાન્ડ્સ ચલાવો"), LocalizedText("Open Terminal (Ctrl + Alt + T). Run `lscpu | head -n 15`. Run `free -h`. Run `df -h /`.", "टर्मिनल खोलें। 'lscpu', 'free -h' और 'df -h /' चलाकर परिणाम देखें।", "ટર્મિનલ ખોલી 'lscpu', 'free -h' અને 'df -h /' કમાન્ડ્સ રન કરી વિગતો જુઓ.")),
            PracticalProcedureStep(4, LocalizedText("Launch System Monitor", "सिस्टम मॉनिटर खोलें", "System Monitor ખોલો"), LocalizedText("Click Application Grid > launch 'System Monitor'. Click the 'Resources' tab to observe live CPU spikes and RAM utilization.", "एप्लिकेशन ग्रिड से 'System Monitor' खोलें। 'Resources' टैब पर क्लिक करके लाइव सीपीयू ग्राफ़ देखें।", "System Monitor ખોલી 'Resources' ટેબમાં CPU અને રેમનો ગ્રાફ જુઓ.")),
            PracticalProcedureStep(5, LocalizedText("Inspect Process Table", "प्रक्रिया तालिका का निरीक्षण करें", "પ્રોસેસ ટેબલ તપાસો"), LocalizedText("Click the 'Processes' tab. Sort by '% CPU' descending to see which application consumes the most compute cycles.", "'Processes' टैब पर क्लिक करें। '% CPU' पर क्लिक करके क्रमबद्ध करें और संसाधन खपत देखें।", "'Processes' ટેબમાં જઈ સૌથી વધુ CPU વાપરતા પ્રોગ્રામ્સ જુઓ."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch6/ch6_t6_cli_diagnostics.jpg",
        imageCaption = LocalizedText("Ubuntu CLI Hardware Diagnostics Output: lscpu, free -h, df -h, and uname -a", "उबंटू सीएलआई हार्डवेयर निदान आउटपुट: lscpu, free -h, df -h और uname -a", "ઉબુન્ટુ CLI હાર્ડવેર ડાયગ્નોસ્ટિક્સ આઉટપુટ: lscpu, free -h, df -h અને uname -a"),
        observationTable = PracticalObservationTable(
            title = LocalizedText("System Properties & Live Hardware Telemetry Observation Table", "सिस्टम गुण और लाइव हार्डवेयर टेलीमेट्री तालिका", "સિસ્ટમ પ્રોપર્ટીઝ અને હાર્ડવેર માહિતી અવલોકન કોષ્ટક"),
            headers = listOf(
                LocalizedText("System Property", "सिस्टम गुण", "પ્રોપર્ટી"),
                LocalizedText("Detection Source", "स्रोत", "માધ્યમ"),
                LocalizedText("Observed Telemetry Value", "मापा गया मान", "કિંમત / પરિણામ"),
                LocalizedText("Status", "स्थिति", "સ્થિતિ")
            ),
            rows = listOf(
                listOf(LocalizedText("OS Release", "ओएस संस्करण", "OS વર્ઝન"), LocalizedText("Settings > About", "About पैनल", "About પેનલ"), LocalizedText("Ubuntu 22.04 LTS / 24.04 LTS", "उबंटू एलटीएस", "Ubuntu LTS"), LocalizedText("Verified", "सत्यापित", "સફળ")),
                listOf(LocalizedText("Kernel Version", "कर्नेल संस्करण", "કર્નલ વર્ઝન"), LocalizedText("CLI (`uname -r`)", "टर्मिनल", "CLI"), LocalizedText("Linux 5.15 / 6.8 x86_64", "लिनक्स कर्नेल", "Linux Kernel"), LocalizedText("Verified", "सत्यापित", "સફળ")),
                listOf(LocalizedText("Installed RAM", "स्थापित रैम", "રેમ મેમરી"), LocalizedText("CLI (`free -h`)", "टर्मिनल", "CLI"), LocalizedText("Total: 4.0 GiB (Available: 2.8 GiB)", "4.0 GiB", "4.0 GiB"), LocalizedText("Healthy", "सत्यापित", "સફળ")),
                listOf(LocalizedText("Root Partition Space", "रूट डिस्क स्पेस", "ડિસ્ક જગ્યા"), LocalizedText("CLI (`df -h /`)", "टर्मिनल", "CLI"), LocalizedText("Size: 25G, Used: 8.5G, Avail: 15G", "15G उपलब्ध", "15G ખાલી"), LocalizedText("Healthy", "सत्यापित", "સફળ")),
                listOf(LocalizedText("Peak CPU Load", "सीपीयू लोड", "CPU લોડ"), LocalizedText("System Monitor", "सिस्टम मॉनिटर", "System Monitor"), LocalizedText("< 25% across all cores", "25% से कम", "< 25%"), LocalizedText("Optimal", "सत्यापित", "સફળ"))
            )
        ),
        precautions = listOf(
            LocalizedText("PROCESS TERMINATION CAUTION: In System Monitor, 'End Process' or 'Kill Process' on GNOME shell components will abruptly terminate your desktop session.", "सिस्टम मॉनिटर में अज्ञात सिस्टम प्रक्रियाओं को बंद न करें; इससे डेस्कटॉप क्रैश हो सकता है।", "પ્રોસેસ કિલ સાવચેતી: સિસ્ટમ મોનિટરમાં અજાણી પ્રોસેસ બંધ કરવાથી કમ્પ્યુટર સત્ર અચાનક બંધ થઈ શકે છે."),
            LocalizedText("Do not run intensive benchmarking or stress-testing scripts without ensuring adequate CPU cooling fan operation.", "पर्याप्त कूलिंग के बिना सीपीयू स्ट्रेस टेस्ट न चलाएं।", "પૂરતા કૂલિંગ વગર અતિશય ભારે પ્રોસેસ ચલાવવી નહીં.")
        ),
        result = LocalizedText(
            "Successfully inspected Ubuntu operating system build parameters, queried hardware via CLI commands (uname, lscpu, free, df), analyzed real-time multi-core CPU and memory load in System Monitor, and verified system health.",
            "उबंटू ओएस मापदंडों का सफलतापूर्वक निरीक्षण किया गया, कमांड लाइन (uname, lscpu, free, df) से हार्डवेयर की जाँच की गई और सिस्टम मॉनिटर से लाइव सीपीयू/रैम लोड का विश्लेषण किया गया।",
            "ઉબુન્ટુ OS અને હાર્ડવેર માહિતી GUI અને CLI દ્વારા સફળતાપૂર્વક તપાસી, System Monitor વડે CPU અને રેમ વપરાશનું વિશ્લેષણ કર્યું અને સિસ્ટમની તંદુરસ્તી ચકાસી."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("Which Linux command outputs the active Linux kernel version?", "सक्रिय लिनक्स कर्नेल संस्करण प्रदर्शित करने वाला कमांड कौन सा है?", "ચાલુ લિનક્સ કર્નલ વર્ઝન જોવા કયો કમાન્ડ વપરાય છે?"), LocalizedText("`uname -r` (or `uname -a` for complete system architecture).", "`uname -r` (या पूरी जानकारी के लिए `uname -a`)।", "`uname -r` (અથવા `uname -a`).")),
            PracticalVivaQuestion(2, LocalizedText("What is the function of the `free -h` command?", "`free -h` कमांड का क्या कार्य है?", "`free -h` કમાન્ડનું કાર્ય શું છે?"), LocalizedText("It displays total, used, and available physical RAM and swap space in human-readable units (GiB/MiB).", "यह मानव-पठनीय इकाइयों (GiB/MiB) में कुल, प्रयुक्त और उपलब्ध रैम और स्वैप दिखाता है।", "તે સરળતાથી વંચાય તેવા એકમો (GB/MB) માં કુલ, વપરાયેલી અને ખાલી રેમ દર્શાવે છે.")),
            PracticalVivaQuestion(3, LocalizedText("What does the `df -h` command report?", "`df -h` कमांड क्या रिपोर्ट करता है?", "`df -h` કમાન્ડ શું માહિતી આપે છે?"), LocalizedText("Disk Free: reports total size, used space, available space, and percentage utilization for all mounted file systems.", "डिस्क फ्री: सभी माउंट किए गए फ़ाइल सिस्टम के लिए कुल आकार, प्रयुक्त स्थान और प्रतिशत उपयोग की रिपोर्ट करता है।", "ડિસ્ક ફ્રી: તમામ સ્ટોરેજ ડ્રાઇવ્સમાં કેટલી જગ્યા વપરાયેલી છે અને કેટલી ખાલી છે તે બતાવે છે.")),
            PracticalVivaQuestion(4, LocalizedText("Which command details CPU microarchitecture, cores, threads, and cache?", "सीपीयू आर्किटेक्चर, कोर और कैश का विवरण देने वाला कमांड कौन सा है?", "CPU મોડલ, કોર અને કેશ મેમરીની વિગતો આપતો કમાન્ડ કયો છે?"), LocalizedText("`lscpu`.", "`lscpu`।", "`lscpu`.")),
            PracticalVivaQuestion(5, LocalizedText("What are the two modern display windowing servers used in Ubuntu?", "उबंटू में उपयोग किए जाने वाले दो आधुनिक डिस्प्ले विंडोइंग सिस्टम कौन से हैं?", "ઉબુન્ટુમાં વપરાતા બે મુખ્ય ડિસ્પ્લે વિન્ડોઇંગ સિસ્ટમ્સ કયા છે?"), LocalizedText("Wayland (modern secure default) and X11 (X.Org legacy server).", "वेयलैंड (Wayland) और X11 (X.Org)।", "Wayland અને X11.")),
            PracticalVivaQuestion(6, LocalizedText("What information is visible in Ubuntu Settings > About?", "उबंटू सेटिंग्स > About में क्या जानकारी दिखाई देती है?", "Settings > About માં કઈ વિગતો જોવા મળે છે?"), LocalizedText("Device Name, Memory (RAM), Processor, Graphics card model, Disk capacity, OS Name, and GNOME version.", "डिवाइस का नाम, मेमोरी (रैम), प्रोसेसर, ग्राफिक्स कार्ड, डिस्क क्षमता और ओएस संस्करण।", "કમ્પ્યુટર નામ, રેમ, પ્રોસેસર, ગ્રાફિક્સ, ડિસ્ક ક્ષમતા અને લિનક્સ વર્ઝન.")),
            PracticalVivaQuestion(7, LocalizedText("What does the 'Resources' tab in Ubuntu System Monitor display?", "उबंटू सिस्टम मॉनिटर में 'Resources' टैब क्या प्रदर्शित करता है?", "System Monitor માં 'Resources' ટેબ શું બતાવે છે?"), LocalizedText("Real-time dynamic line graphs showing CPU core history, Memory/Swap allocation, and Network data upload/download rates.", "सीपीयू कोर इतिहास, मेमोरी/स्वैप और नेटवर्क डेटा गति के रीयल-टाइम ग्राफ़।", "CPU હિસ્ટ્રી, રેમ/સ્વેપ વપરાશ અને નેટવર્ક સ્પીડનો રીઅલ-ટાઇમ ગ્રાફ.")),
            PracticalVivaQuestion(8, LocalizedText("What does a high Swap usage percentage in System Monitor indicate?", "सिस्टम मॉनिटर में उच्च स्वैप (Swap) उपयोग क्या दर्शाता है?", "System Monitor માં વધુ પડતો Swap વપરાશ શું દર્શાવે છે?"), LocalizedText("Physical RAM is full, causing the system to swap memory pages to the slower hard drive, leading to performance sluggishness.", "भौतिक रैम भर गई है, जिससे सिस्टम धीमा हो सकता है।", "ફિઝિકલ રેમ ભરાઈ ગઈ છે અને કમ્પ્યુટર ધીમું પડી શકે છે.")),
            PracticalVivaQuestion(9, LocalizedText("Which command displays the Linux distribution release name and version?", "लिनक्स वितरण रिलीज का नाम और संस्करण दिखाने वाला कमांड कौन सा है?", "લિનક્સ ડિસ્ટ્રિબ્યુશનનું નામ અને વર્ઝન દર્શાવતો કમાન્ડ કયો છે?"), LocalizedText("`lsb_release -a` or `cat /etc/os-release`.", "`lsb_release -a` या `cat /etc/os-release`।", "`lsb_release -a` અથવા `cat /etc/os-release`.")),
            PracticalVivaQuestion(10, LocalizedText("How do you check IP address configuration using the Linux terminal?", "लिनक्स टर्मिनल से आईपी एड्रेस कैसे जांचें?", "લિનક્સ ટર્મિનલ દ્વારા કમ્પ્યુટરનો IP એડ્રેસ કેવી રીતે જોવો?"), LocalizedText("`ip a` (or `ip addr show` / `hostname -I`).", "`ip a` या `hostname -I`।", "`ip a` અથવા `hostname -I`."))
        ),
        importantPoints = listOf(
            LocalizedText("The `/proc` virtual directory acts as an interface to internal kernel data structures (e.g. `/proc/cpuinfo`, `/proc/meminfo`).", "`/proc` डायरेक्टरी कर्नेल डेटा संरचनाओं (जैसे cpuinfo, meminfo) का एक इंटरफ़ेस है।", "`/proc` ફોલ્ડરમાં કમ્પ્યુટર હાર્ડવેરની તમામ આંતરિક વિગતો (cpuinfo, meminfo) સચવાયેલી હોય છે."),
            LocalizedText("The `top` or `htop` terminal commands provide real-time interactive process monitoring inside the terminal.", "'top' या 'htop' कमांड टर्मिनल के अंदर रीयल-टाइम प्रक्रिया निगरानी प्रदान करते हैं।", "'top' અથવા 'htop' કમાન્ડ ટર્મિનલની અંદર ચાલતી પ્રોસેસીસનું લાઈવ મોનિટરિંગ આપે છે.")
        ),
        dosAndDonts = listOf(
            Pair(
                LocalizedText("Regularly check disk space using `df -h` to ensure the root partition does not exceed 90% utilization.", "रूट पार्टीशन को 90% से अधिक भरने से रोकने के लिए `df -h` से डिस्क स्पेस नियमित जांचें।", "ડિસ્ક ૯૦% થી વધુ ભરાઈ ન જાય તે માટે સમયાંતરે `df -h` થી સ્પેસ ચેક કરો."),
                LocalizedText("Do not leave heavy compute processes running indefinitely in background tabs in the lab.", "प्रयोगशाला में बैकग्राउंड में भारी प्रक्रियाएं अनावश्यक रूप से चालू न छोड़ें।", "લેબમાં બિનજરૂરી ભારે પ્રોસેસીસ બેકગ્રાઉન્ડમાં ચાલુ ન મુકવી.")
            )
        )
    )

    // Topic 7: Use the Internet (A: Browse, B: Email, C: Social Media, D: Mobile Internet)
    private val topic7 = PracticalTopic(
        id = 7,
        topicNumber = "6.7",
        title = LocalizedText(
            "Use the Internet",
            "इंटरनेट का उपयोग (ब्राउज़िंग, ई-मेल, सोशल मीडिया, मोबाइल डेटा)",
            "ઇન્ટરનેટનો ઉપયોગ (વેબ બ્રાઉઝિંગ, ઇ-મેઇલ, સોશિયલ મીડિયા, મોબાઇલ ઇન્ટરનેટ)"
        ),
        shortDescription = LocalizedText(
            "Master web browsing in Firefox, compose and manage emails with attachments, apply social media privacy settings, and configure smartphone mobile internet safely.",
            "फ़ायरफ़ॉक्स में सुरक्षित वेब ब्राउज़िंग, अटैचमेंट के साथ ईमेल भेजना, सोशल मीडिया गोपनीयता सेटिंग्स और स्मार्टफ़ोन मोबाइल इंटरनेट कॉन्फ़िगर करना।",
            "Firefox માં સુરક્ષિત વેબ બ્રાઉઝિંગ, એટેચમેન્ટ સાથે ઇમેઇલ મોકલવો, સોશિયલ મીડિયા પ્રાઇવસી અને સ્માર્ટફોન મોબાઇલ ઇન્ટરનેટ વાપરવું."
        ),
        aim = LocalizedText(
            "To practice safe internet browsing using Mozilla Firefox on Linux, compose and manage professional emails with attachments using demonstration accounts, implement social media digital privacy controls, and configure smartphone Wi-Fi and mobile data settings securely.",
            "मोज़िला फ़ायरफ़ॉक्स का उपयोग करके सुरक्षित ब्राउज़िंग का अभ्यास करना, प्रदर्शन खातों से अटैचमेंट सहित ईमेल भेजना, सोशल मीडिया गोपनीयता नियंत्रण लागू करना और स्मार्टफ़ोन डेटा सेटिंग्स कॉन्फ़िगर करना।",
            "Mozilla Firefox વડે સુરક્ષિત વેબ બ્રાઉઝિંગ કરવું, એટેચમેન્ટ સાથે ઇમેઇલ મોકલવો, સોશિયલ મીડિયા ડિજિટલ પ્રાઇવસી સેટ કરવી અને સ્માર્ટફોન વાઇ-ફાઇ/મોબાઇલ ડેટા કોન્ફિગર કરવો."
        ),
        learningObjectives = listOf(
            LocalizedText("Navigate web browsers, understand URLs, HTTPS security locks, and search engine query techniques.", "वेब ब्राउज़र नेविगेट करें, URL, HTTPS सुरक्षा और खोज तकनीकों को समझें।", "વેબ બ્રાઉઝર, URLs, HTTPS સિક્યોરિટી અને સર્ચ એન્જિન ક્વેરીઝ સમજવી."),
            LocalizedText("Compose professional emails, distinguish To/Cc/Bcc, attach files, and recognize phishing scams.", "पेशेवर ईमेल लिखें, To/Cc/Bcc में अंतर करें, फ़ाइलें संलग्न करें और फ़िशिंग से बचें।", "પ્રોફેશનલ ઇમેઇલ લખવો, To/Cc/Bcc નો તફાવત, ફાઇલ એટેચ કરવી અને ફિશિંગથી બચવું."),
            LocalizedText("Configure social media privacy settings, manage digital footprint, and prevent cyberbullying.", "सोशल मीडिया गोपनीयता सेटिंग्स कॉन्फ़िगर करें और डिजिटल फ़ुटप्रिंट सुरक्षित रखें।", "સોશિયલ મીડિયા પ્રાઇવસી સેટિંગ્સ, ડિજિટલ ફૂટપ્રિન્ટ અને સાયબર સુરક્ષા સમજવી."),
            LocalizedText("Configure smartphone internet connectivity (Wi-Fi networks, mobile data, hotspot tethering).", "स्मार्टफ़ोन इंटरनेट कनेक्टिविटी (वाई-फाई, मोबाइल डेटा, हॉटस्पॉट) कॉन्फ़िगर करें।", "સ્માર્ટફોન ઇન્ટરનેટ (વાઇ-ફાઇ, મોબાઇલ ડેટા અને હોટસ્પોટ) સેટ કરવું."),
            LocalizedText("Adopt strict cybersecurity hygiene (strong passwords, 2-Factor Authentication, privacy controls).", "मजबूत पासवर्ड, 2FA और गोपनीयता नियंत्रण के साथ साइबर सुरक्षा अपनाएँ।", "મજબૂત પાસવર્ડ્સ, 2FA અને પ્રાઇવસી સેટિંગ્સનું પાલન કરવું.")
        ),
        requirements = listOf(
            LocalizedText("Ubuntu Linux computer with active internet connection and Mozilla Firefox", "इंटरनेट कनेक्शन और मोज़िला फ़ायरफ़ॉक्स वाला कंप्यूटर", "ઇન્ટરનેટ અને Mozilla Firefox ધરાવતું કમ્પ્યુટર"),
            LocalizedText("Demonstration email account provided by instructor for educational practice", "शैक्षणिक अभ्यास के लिए डेमो ईमेल खाता", "ડેમોસ્ટ્રેશન શૈક્ષણિક ઇમેઇલ એકાઉન્ટ"),
            LocalizedText("Android smartphone for Wi-Fi and mobile data demonstration", "वाई-फाई और मोबाइल डेटा प्रदर्शन के लिए स्मार्टफ़ोन", "વાઇ-ફાઇ અને મોબાઇલ ડેટા ડેમો માટે સ્માર્ટફોન")
        ),
        introduction = LocalizedText(
            "The internet is the cornerstone of modern communications, business, and education. Proficiency in navigating web resources, communicating via professional email, managing digital footprints on social media, and configuring mobile connectivity represents core curriculum in the COPA trade. Practicing strict cyber-safety habits—such as verifying HTTPS certificates, avoiding phishing traps, enforcing Two-Factor Authentication (2FA), and shielding personal identifiable information (PII)—ensures students become responsible, security-conscious digital citizens.",
            "इंटरनेट आधुनिक संचार, व्यवसाय और शिक्षा का आधार है। वेब संसाधनों को नेविगेट करना, पेशेवर ईमेल भेजना, सोशल मीडिया पर डिजिटल उपस्थिति प्रबंधित करना और मोबाइल कनेक्टिविटी सेट करना कोपा पाठ्यक्रम का मुख्य हिस्सा है। HTTPS सत्यापन, फ़िशिंग से बचाव और 2-फैक्टर ऑथेंटिकेशन (2FA) जैसी सुरक्षित आदतें अपनाना अत्यंत महत्वपूर्ण है।",
            "ઇન્ટરનેટ એ આધુનિક શિક્ષણ અને વ્યવસાયનું અનિવાર્ય અંગ છે. વેબ બ્રાઉઝિંગ, પ્રોફેશનલ ઇમેઇલ મોકલવો, સોશિયલ મીડિયા પ્રાઇવસી સાચવવી અને સ્માર્ટફોન ડેટા કનેક્ટિવિટી સમજવી એ COPA ના મુખ્ય વિષયો છે. HTTPS સિક્યોરિટી, ફિશિંગથી બચવું અને 2FA વાપરવાથી ડિજિટલ સુરક્ષા જળવાય છે."
        ),
        detailedExplanation = listOf(
            PracticalExplanationSection(
                heading = LocalizedText("Subtopic A: Browse the Internet (Mozilla Firefox & Search Operators)", "उपविषय A: इंटरनेट ब्राउज़ करना (मोज़िला फ़ायरफ़ॉक्स और खोज तकनीक)", "સબટોપિક A: ઇન્ટરનેટ બ્રાઉઝિંગ (Mozilla Firefox અને સર્ચ ટેકનિક્સ)"),
                content = LocalizedText(
                    "• Web Browser: Application translating HTML/CSS/JavaScript web code into visual pages.\n• URL Anatomy: `https://www.bharatskills.gov.in/courses`\n  - https://: Hypertext Transfer Protocol Secure (encrypted via TLS/SSL; padlock icon indicates security).\n  - www: Subdomain\n  - bharatskills.gov.in: Domain name and Top-Level Domain (.gov.in indicates official Indian government portal).\n  - /courses: Directory path to specific webpage.\n• Smart Search Querying: Use quotation marks for exact phrase (\"COPA practical syllabus\"), minus sign to exclude terms (python -snake), site: operator (site:gov.in copa).\n• Safe Browsing: Never enter passwords or financial information on HTTP (non-secure) websites.",
                    "• वेब ब्राउज़र: वेब कोड को विज़ुअल पेजों में बदलने वाला एप्लिकेशन।\n• URL संरचना: https:// (सुरक्षित एन्क्रिप्टेड प्रोटोकॉल), डोमेन नाम (bharatskills.gov.in), और फ़ाइल पथ। पैडलॉक आइकन सुरक्षा दर्शाता है।\n• स्मार्ट खोज: सटीक वाक्यांश के लिए उद्धरण चिह्न (\" \") का उपयोग करें।\n• सुरक्षित ब्राउज़िंग: असुरक्षित (HTTP) साइटों पर कभी पासवर्ड न डालें।",
                    "• વેબ બ્રાઉઝર: વેબ પેજીસ ખોલવા માટેનું સોફ્ટવેર (Mozilla Firefox).\n• URL માળખું: https:// (એન્ક્રિપ્ટેડ સિક્યોરિટી લોક), ડોમેન નેમ (bharatskills.gov.in) અને પાથ.\n• સ્માર્ટ સર્ચ: ચોક્કસ શબ્દો શોધવા ડબલ કોટ્સ (\" \") નો ઉપયોગ કરવો.\n• સાવચેતી: તાળાનું નિશાન (HTTPS) ન હોય તેવી વેબસાઇટ પર પાસવર્ડ ન નાખવો."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t7_browser_email.jpg",
                imageCaption = LocalizedText("Mozilla Firefox Web Browser and Webmail Inbox Interface on Ubuntu Linux", "मोज़िला फ़ायरफ़ॉक्स वेब ब्राउज़र और वेबमेल इनबॉक्स इंटरफ़ेस", "Mozilla Firefox વેબ બ્રાઉઝર અને ઇમેઇલ ઇનબોક્સ ઇન્ટરફેસ")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("Subtopic B: Electronic Mail (Email) Management", "उपविषय B: इलेक्ट्रॉनिक मेल (ईमेल) प्रबंधन", "સબટોપિક B: ઇલેક્ટ્રોનિક મેઇલ (ઇમેઇલ) મેનેજમેન્ટ"),
                content = LocalizedText(
                    "• Email Structure:\n  - Inbox: Incoming messages from senders.\n  - Sent: Record of successfully transmitted messages.\n  - Drafts: Incomplete messages saved automatically for later editing.\n  - Spam / Junk: Filtered suspected promotional or fraudulent emails.\n• Composing Fields:\n  - To: Primary recipient(s) expected to take action.\n  - Cc (Carbon Copy): Secondary recipients kept informed; all recipients can see these addresses.\n  - Bcc (Blind Carbon Copy): Confidential recipients hidden from all other recipients.\n  - Subject Line: Concise, professional summary of message purpose (e.g. 'Leave Application - COPA Student').\n• Attachments: Attaching resumes, reports, and code files (limit usually 25 MB).\n• Email Safety: Never click unsolicited links or download attachments from unknown addresses (.exe, .zip, .scr) to prevent ransomware.",
                    "• ईमेल संरचना: इनबॉक्स (आने वाले संदेश), सेंट (भेजे गए संदेश), ड्राफ्ट्स (अधूरे संदेश), स्पैम (संदिग्ध संदेश)।\n• प्राप्तकर्ता फ़ील्ड: To (मुख्य प्राप्तकर्ता), Cc (कार्बन कॉपी - सभी को दिखाई देती है), Bcc (ब्लाइंड कार्बन कॉपी - गोपनीय)।\n• विषय (Subject): संक्षिप्त और पेशेवर शीर्षक।\n• अटैचमेंट: दस्तावेज़ और चित्र संलग्न करना (अधिकतम 25 MB)।\n• सुरक्षा: अज्ञात ईमेल लिंक या अटैचमेंट पर कभी क्लिक न करें।",
                    "• ઇમેઇલ માળખું: Inbox (આવેલા મેઇલ), Sent (મોકલેલા મેઇલ), Drafts (અધૂરા મેઇલ), Spam (શંકાસ્પદ મેઇલ).\n• To (મુખ્ય રીસીવર), Cc (Carbon Copy - બધાને દેખાય), Bcc (Blind Carbon Copy - ગુપ્ત રહે).\n• Subject: સ્પષ્ટ અને ટૂંકો વિષય લખવો.\n• Attachment: ફાઇલો જોડવી (સામાન્ય રીતે 25 MB ની મર્યાદા).\n• સાવચેતી: અજાણ્યા મેઇલની લિંક્સ કે એટેચમેન્ટ ક્યારેય ન ખોલવા."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t7_webmail_compose.jpg",
                imageCaption = LocalizedText("Webmail Compose Window: To, Cc, Bcc, Subject Line, and File Attachment Controls", "वेबमेल कम्पोज़ विंडो: To, Cc, Bcc, विषय पंक्ति और फ़ाइल अटैचमेंट नियंत्रण", "વેબમેઇલ કમ્પોઝ વિન્ડો: To, Cc, Bcc, વિષય અને ફાઇલ એટેચમેન્ટ નિયંત્રણો")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("Subtopic C: Social Media Privacy & Digital Citizenship", "उपविषय C: सोशल मीडिया गोपनीयता और डिजिटल नागरिकता", "સબટોપિક C: સોશિયલ મીડિયા પ્રાઇવસી અને ડિજિટલ સિટિઝનશિપ"),
                content = LocalizedText(
                    "• Privacy Settings: Set personal profiles to 'Private / Friends Only' to prevent stalkers and data harvesting bots from compiling personal dossiers.\n• Strong Passwords & 2FA: Use passphrases (12+ characters, uppercase, numbers, symbols) and enable Two-Factor Authentication via SMS or authenticator apps.\n• Guarding PII: Never broadcast date of birth, home address, phone numbers, or live travel locations.\n• Responsible Online Conduct: Treat others with dignity, reject cyberbullying, respect copyright, and verify news facts before sharing.",
                    "• गोपनीयता सेटिंग्स: अपनी प्रोफ़ाइल को 'निजी / केवल मित्र' पर सेट करें।\n• मजबूत पासवर्ड और 2FA: कम से कम 12 वर्णों का पासवर्ड और 2-फैक्टर ऑथेंटिकेशन सक्षम करें।\n• व्यक्तिगत जानकारी की सुरक्षा: जन्मतिथि, पता या लाइव लोकेशन कभी सार्वजनिक रूप से साझा न करें।\n• जिम्मेदार आचरण: साइबर बुलिंग से बचें और ऑनलाइन शिष्टाचार का पालन करें।",
                    "• પ્રાઇવસી સેટિંગ્સ: પ્રોફાઇલ હંમેશા 'Private / Friends Only' રાખવી.\n• 2FA ઓન કરવું: પાસવર્ડ ઉપરાંત મોબાઇલ OTP સિક્યોરિટી (Two-Factor Authentication) ચાલુ રાખવું.\n• અંગત માહિતી: ઘરનું સરનામું, જન્મતારીખ કે ફોન નંબર જાહેરમાં શેર ન કરવો.\n• સાયબર બુલિંગ: સોશિયલ મીડિયા પર કોઈને હેરાન ન કરવા અને અફવાઓ ન ફેલાવવી."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t7_social_privacy.jpg",
                imageCaption = LocalizedText("Educational Infographic on Social Media Safety, Privacy Shield, and Digital Citizenship", "सोशल मीडिया सुरक्षा, गोपनीयता शील्ड और डिजिटल नागरिकता पर इन्फोग्राफिक", "સોશિયલ મીડિયા સેફ્ટી, ડિજિટલ પ્રાઇવસી અને ઓનલાઇન સુરક્ષા ઇન્ફોગ્રાફિક")
            ),
            PracticalExplanationSection(
                heading = LocalizedText("Subtopic D: Smartphone Internet Connectivity (Wi-Fi, Mobile Data, Hotspot)", "उपविषय D: स्मार्टफ़ोन इंटरनेट कनेक्टिविटी (वाई-फाई, मोबाइल डेटा, हॉटस्पॉट)", "સબટોપિક D: સ્માર્ટફોન ઇન્ટરનેટ કનેક્ટિવિટી (વાઇ-ફાઇ, મોબાઇલ ડેટા, હોટસ્પોટ)"),
                content = LocalizedText(
                    "• Mobile Data (4G / 5G): Cellular high-speed internet managed by telecom SIM card.\n• Wi-Fi Connectivity: Wireless LAN connecting to nearby access point router (WPA2/WPA3 password protected).\n• Personal Hotspot Tethering: Allows a smartphone to broadcast its cellular data connection as a Wi-Fi router for a student laptop.\n• Mobile Internet Safety: Always configure a strong WPA2 Personal Hotspot passphrase, monitor daily mobile data usage quotas, and avoid public unsecured open Wi-Fi without VPN.",
                    "• मोबाइल डेटा (4G / 5G): सिम कार्ड द्वारा प्रदान किया जाने वाला सेलुलर इंटरनेट।\n• वाई-फाई कनेक्टिविटी: राउटर से वायरलेस लैन कनेक्शन।\n• पोर्टेबल हॉटस्पॉट: अपने मोबाइल डेटा को लैपटॉप के साथ वाई-फाई द्वारा साझा करना।\n• सुरक्षा: हॉटस्पॉट पर हमेशा मजबूत पासवर्ड रखें और खुले सार्वजनिक वाई-फाई पर बैंकिंग न करें।",
                    "• મોબાઇલ ડેટા (4G / 5G): સિમ કાર્ડ આધારિત સેલ્યુલર ઇન્ટરનેટ.\n• વાઇ-ફાઇ: વાયરલેસ રાઉટર સાથે કનેક્ટ થવું.\n• પર્સનલ હોટસ્પોટ: મોબાઇલનું ઇન્ટરનેટ લેપટોપ સાથે શેર કરવું.\n• સાવચેતી: હોટસ્પોટ પર મજબૂત પાસવર્ડ રાખવો અને પબ્લિક વાઇ-ફાઇ પર સાવચેત રહેવું."
                ),
                imageAssetPath = "file:///android_asset/practical/ch6/ch6_t7_smartphone_hotspot.jpg",
                imageCaption = LocalizedText("Smartphone Network Settings: Wi-Fi, 5G Mobile Data, and WPA2 Portable Hotspot Tethering", "स्मार्टफ़ोन नेटवर्क सेटिंग्स: वाई-फाई, 5G मोबाइल डेटा और WPA2 पोर्टेबल हॉटस्पॉट", "સ્માર્ટફોન નેટવર્ક સેટિંગ્સ: વાઇ-ફાઇ, 5G મોબાઇલ ડેટા અને WPA2 પોર્ટેબલ હોટસ્પોટ")
            )
        ),
        procedureSteps = listOf(
            PracticalProcedureStep(1, LocalizedText("Browse Educational Web Portal", "शैक्षणिक वेब पोर्टल ब्राउज़ करें", "શૈક્ષણિક પોર્ટલ ખોલો"), LocalizedText("Open Mozilla Firefox. Type `https://bharatskills.gov.in` in the address bar. Verify the green/gray padlock icon. Press Ctrl + D to bookmark.", "फ़ायरफ़ॉक्स खोलें। एड्रेस बार में 'bharatskills.gov.in' दर्ज करें। पैडलॉक सुरक्षा जांचें और बुकमार्क करें।", "Firefox ખોલી એડ્રેસ બારમાં bharatskills.gov.in લખો. સિક્યોરિટી લોક ચકાસી Ctrl + D થી બુકમાર્ક કરો.")),
            PracticalProcedureStep(2, LocalizedText("Compose Educational Email", "शैक्षणिक ईमेल लिखें", "ઇમેઇલ કમ્પોઝ કરો"), LocalizedText("Open demonstration webmail. Click 'Compose'. Enter instructor email in 'To', classmate in 'Cc'. Enter subject: 'COPA Practical Chapter 6 Submission'.", "वेबमेल खोलें। 'Compose' पर क्लिक करें। To और Cc फ़ील्ड भरें, विषय दर्ज करें और अभिवादन लिखें।", "ડેમો ઇમેઇલ ખોલી 'Compose' પર ક્લિક કરો. To અને Cc માં એડ્રેસ લખી Subject દાખલ કરો.")),
            PracticalProcedureStep(3, LocalizedText("Attach Document & Send", "दस्तावेज़ संलग्न करें और भेजें", "ડોક્યુમેન્ટ એટેચ કરી મોકલો"), LocalizedText("Click paperclip attachment icon. Browse and select a sample practical report text file. Click 'Send'. Verify message moves to 'Sent' folder.", "अटैचमेंट आइकन पर क्लिक करें। नमूना रिपोर्ट फ़ाइल चुनें। 'Send' पर क्लिक करें और Sent फ़ोल्डर में सत्यापित करें।", "પેપરક્લિપ આઇકોન પર ક્લિક કરી સેમ્પલ ફાઇલ સિલેક્ટ કરો. Send દબાવી Sent ફોલ્ડરમાં ચેક કરો.")),
            PracticalProcedureStep(4, LocalizedText("Audit Social Media Privacy", "सोशल मीडिया गोपनीयता की समीक्षा करें", "સોશિયલ મીડિયા પ્રાઇવસી તપાસો"), LocalizedText("Open account privacy checklist. Verify: Profile visibility = Friends only, Search engine indexing = Off, 2-Factor Authentication = Enabled.", "गोपनीयता चेकलिस्ट खोलें: प्रोफ़ाइल दृश्यता केवल मित्रों के लिए सेट करें और 2FA सक्षम करें।", "પ્રાઇવસી ચેકલિસ્ટ મુજબ પ્રોફાઇલ Friends Only અને 2FA સક્ષમ કરેલું છે તે ચકાસો.")),
            PracticalProcedureStep(5, LocalizedText("Configure Smartphone Hotspot", "स्मार्टफ़ोन हॉटस्पॉट कॉन्फ़िगर करें", "મોબાઇલ હોટસ્પોટ સેટ કરો"), LocalizedText("On smartphone, navigate to Settings > Portable Hotspot. Set Hotspot Name 'COPA_Student_Net', Security: WPA2 PSK, and enter strong passphrase.", "स्मार्टफ़ोन सेटिंग्स > हॉटस्पॉट में जाएँ। WPA2 सुरक्षा और मजबूत पासवर्ड सेट करें।", "સ્માર્ટફોનમાં Settings > Hotspot માં જઈ WPA2 સિક્યોરિટી અને મજબૂત પાસવર્ડ સેટ કરો."))
        ),
        imageAssetPath = "file:///android_asset/practical/ch6/ch6_t7_internet_safety_checklist.jpg",
        imageCaption = LocalizedText("Digital Citizenship & Internet Safety Checklist: HTTPS, 2FA, Phishing & Wi-Fi Security", "डिजिटल नागरिकता और इंटरनेट सुरक्षा चेकलिस्ट: HTTPS, 2FA, फ़िशिंग और वाई-फाई सुरक्षा", "ડિજિટલ સિટિઝનશિપ અને ઇન્ટરનેટ સુરક્ષા ચેકલિસ્ટ: HTTPS, 2FA, ફિશિંગ અને વાઇ-ફાઇ સુરક્ષા"),
        observationTable = PracticalObservationTable(
            title = LocalizedText("Internet Navigation & Communication Audit Table", "इंटरनेट नेविगेशन और संचार ऑडिट तालिका", "ઇન્ટરનેટ નેવિગેશન અને કોમ્યુનિકેશન ઓડિટ ટેબલ"),
            headers = listOf(
                LocalizedText("Online Activity", "ऑनलाइन गतिविधि", "ઓનલાઇન પ્રવૃત્તિ"),
                LocalizedText("Application / Protocol", "अनुप्रयोग / प्रोटोकॉल", "એપ્લિકેશન / પ્રોટોકોલ"),
                LocalizedText("Security Check Verified", "सत्यापित सुरक्षा जांच", "ચકાસાયેલ સુરક્ષા"),
                LocalizedText("Outcome", "परिणाम", "પરિણામ")
            ),
            rows = listOf(
                listOf(LocalizedText("Website Browsing", "वेबसाइट ब्राउज़िंग", "વેબસાઇટ બ્રાઉઝિંગ"), LocalizedText("Mozilla Firefox (HTTPS)", "फ़ायरफ़ॉक्स (HTTPS)", "Mozilla Firefox (HTTPS)"), LocalizedText("TLS Padlock Valid", "सत्यापित पैडलॉक", "વેલિડ સિક્યોરિટી લોક"), LocalizedText("Secure Connection", "सुरक्षित", "સફળ")),
                listOf(LocalizedText("Email Transmission", "ईमेल प्रेषण", "ઇમેઇલ ટ્રાન્સમિશન"), LocalizedText("Webmail (SMTP/IMAP)", "वेबमेल (SMTP/IMAP)", "Webmail (SMTP/IMAP)"), LocalizedText("Attachment Virus Scan OK", "अटैचमेंट स्कैन पूर्ण", "વાયરસ સ્કેન ઓકે"), LocalizedText("Delivered to Sent", "सफलतापूर्वक प्रेषित", "મોકલાયું")),
                listOf(LocalizedText("Social Privacy Audit", "सोशल प्राइवेसी ऑडिट", "સોશિયલ પ્રાઇવસી ઓડિટ"), LocalizedText("Profile Security Panel", "प्रोफ़ाइल सुरक्षा", "પ્રોફાઇલ સિક્યોરિટી"), LocalizedText("2FA + Friends Only", "2FA और निजी प्रोफ़ाइल", "2FA સક્રિય"), LocalizedText("Hardened Profile", "सुरक्षित", "સફળ")),
                listOf(LocalizedText("Mobile Tethering", "मोबाइल टेदरिंग", "મોબાઇલ ટેધરિંગ"), LocalizedText("Wi-Fi Hotspot (802.11)", "हॉटस्पॉट (WPA2)", "Wi-Fi Hotspot (WPA2)"), LocalizedText("WPA2 AES Password Set", "मजबूत पासवर्ड सेट", "WPA2 પાસવર્ડ સેટ"), LocalizedText("Connected Laptop", "कनेक्टेड", "સફળ"))
            )
        ),
        precautions = listOf(
            LocalizedText("PHISHING & MALWARE WARNING: Never click links inside unsolicited emails asking for passwords or banking credentials. Always inspect sender domain carefully.", "फ़िशिंग चेतावनी: पासवर्ड या बैंकिंग जानकारी मांगने वाले संदिग्ध ईमेल लिंक पर कभी क्लिक न करें। हमेशा प्रेषक की जाँच करें।", "ફિશિંગ ચેતવણી: પાસવર્ડ કે બેંકિંગ વિગતો માંગતા અજાણ્યા ઇમેઇલ્સની લિંક પર ક્યારેય ક્લિક ન કરવું."),
            LocalizedText("NEVER broadcast personal identity documents (Aadhaar, PAN, Passport, Bank OTP) across social media channels or insecure chat groups.", "सोशल मीडिया या असुरक्षित चैट समूहों पर आधार, पैन या बैंक ओटीपी कभी साझा न करें।", "આધાર કાર્ડ, પાન કાર્ડ કે બેંક OTP સોશિયલ મીડિયા પર ક્યારેય શેર ન કરવા."),
            LocalizedText("Do not conduct financial transactions over public, unencrypted Wi-Fi networks in airports or cafes without a trusted VPN.", "हवाई अड्डों या कैफे में खुले, असुरक्षित सार्वजनिक वाई-फाई पर कभी वित्तीय लेन-देन न करें।", "જાહેર કે અસુરક્ષિત વાઇ-ફાઇ પર ઓનલાઇન પેમેન્ટ કે બેંકિંગ વ્યવહારો ન કરવા.")
        ),
        result = LocalizedText(
            "Successfully browsed secure educational websites via Firefox, composed and transmitted emails with attachments using proper To/Cc etiquette, audited social media digital privacy controls, and configured secure smartphone mobile connectivity.",
            "फ़ायरफ़ॉक्स द्वारा सुरक्षित वेबसाइटों को सफलतापूर्वक ब्राउज़ किया गया, अटैचमेंट सहित ईमेल भेजे गए, सोशल मीडिया गोपनीयता नियंत्रणों की समीक्षा की गई और स्मार्टफ़ोन कनेक्टिविटी कॉन्फ़िगर की गई।",
            "Firefox વડે શૈક્ષણિક વેબસાઇટ્સ બ્રાઉઝ કરી, એટેચમેન્ટ સાથે ઇમેઇલ મોકલ્યો, સોશિયલ મીડિયા પ્રાઇવસી ઓડિટ કરી અને સ્માર્ટફોન ઇન્ટરનેટ કનેક્ટિવિટી સફળતાપૂર્વક પૂર્ણ કરી."
        ),
        vivaQuestions = listOf(
            PracticalVivaQuestion(1, LocalizedText("What is the difference between HTTP and HTTPS?", "HTTP और HTTPS में क्या अंतर है?", "HTTP અને HTTPS વચ્ચે શું તફાવત છે?"), LocalizedText("HTTPS encrypts communication using TLS/SSL, securing passwords and data against interception, whereas HTTP sends plaintext.", "HTTPS संचार को एन्क्रिप्ट करता है जिससे डेटा सुरक्षित रहता है, जबकि HTTP सादा टेक्स्ट भेजता है।", "HTTPS તમામ ડેટા એન્ક્રિપ્ટ કરીને મોકલે છે જેથી સુરક્ષિત રહે છે, જ્યારે HTTP માં સાદો ટેક્સ્ટ જાય છે.")),
            PracticalVivaQuestion(2, LocalizedText("What does the 'Cc' field mean in an email client?", "ईमेल में 'Cc' फ़ील्ड का क्या अर्थ है?", "ઇમેઇલમાં 'Cc' નું પૂરું નામ શું છે?"), LocalizedText("'Cc' stands for Carbon Copy; secondary recipients receive a visible copy for their information.", "Cc का अर्थ कार्बन कॉपी है; द्वितीयक प्राप्तकर्ताओं को जानकारी के लिए प्रतिलिपि मिलती है।", "Cc એટલે Carbon Copy; માહિતી માટે અન્ય વ્યક્તિઓને મોકલવા.")),
            PracticalVivaQuestion(3, LocalizedText("What does 'Bcc' mean, and when should it be used?", "Bcc का क्या अर्थ है और इसका उपयोग कब किया जाना चाहिए?", "Bcc એટલે શું અને તેનો ઉપયોગ ક્યારે થાય છે?"), LocalizedText("'Bcc' stands for Blind Carbon Copy; recipient addresses are kept secret and invisible from all other recipients.", "Bcc का अर्थ ब्लाइंड कार्बन कॉपी है; इसके प्राप्तकर्ताओं के पते अन्य सभी प्राप्तकर्ताओं से छिपे रहते हैं।", "Bcc એટલે Blind Carbon Copy; અન્ય લોકોને ખબર ન પડે તે રીતે ગુપ્ત રાખવા.")),
            PracticalVivaQuestion(4, LocalizedText("What is a Phishing attack?", "फ़िशिंग हमला (Phishing Attack) क्या है?", "ફિશિંગ એટેક એટલે શું?"), LocalizedText("A fraudulent attempt to steal usernames, passwords, or banking details by impersonating a trustworthy entity in an email.", "एक विश्वसनीय संस्था का रूप धारण करके पासवर्ड या बैंकिंग विवरण चुराने का धोखाधड़ी वाला प्रयास।", "વિશ્વાસુ કંપની કે બેંકના નામે નકલી ઇમેઇલ મોકલી પાસવર્ડ ચોરવાની છેતરપિંડી.")),
            PracticalVivaQuestion(5, LocalizedText("What is Two-Factor Authentication (2FA)?", "टू-फैक्टर ऑथेंटिकेशन (2FA) क्या है?", "Two-Factor Authentication (2FA) શું છે?"), LocalizedText("A security mechanism requiring two verification methods: something you know (password) and something you have (phone OTP / authenticator).", "एक सुरक्षा प्रणाली जिसमें दो सत्यापन विधियों की आवश्यकता होती है: पासवर्ड और फोन ओटीपी।", "સુરક્ષાની બેવડી પદ્ધતિ: જેમાં પાસવર્ડ ઉપરાંત મોબાઇલ OTP અથવા એપ કોડ જરૂરી બને છે.")),
            PracticalVivaQuestion(6, LocalizedText("What is digital footprint?", "डिजिटल फ़ुटप्रिंट क्या है?", "ડિજિટલ ફૂટપ્રિન્ટ એટલે શું?"), LocalizedText("The trail of data, search history, social media posts, and IP logs left behind by a user on the internet.", "इंटरनेट का उपयोग करते समय किसी उपयोगकर्ता द्वारा पीछे छोड़े गए डेटा और गतिविधि का निशान।", "ઇન્ટરનેટ વાપરતી વખતે વપરાશકર્તા દ્વારા ઓનલાઇન છૂટી જતી પ્રવૃત્તિઓની માહિતી.")),
            PracticalVivaQuestion(7, LocalizedText("What is Personal Hotspot Tethering on a smartphone?", "स्मार्टफ़ोन पर पर्सनल हॉटस्पॉट टेदरिंग क्या है?", "સ્માર્ટફોનમાં પર્સનલ હોટસ્પોટ ટેધરિંગ એટલે શું?"), LocalizedText("Sharing the smartphone's cellular internet connection with laptops and tablets via a local Wi-Fi network.", "स्थानीय वाई-फाई नेटवर्क के माध्यम से लैपटॉप के साथ मोबाइल का इंटरनेट साझा करना।", "મોબાઇલના ઇન્ટરનેટને વાઇ-ફાઇ દ્વારા લેપટોપ કે અન્ય ડિવાઇસ સાથે જોડવું.")),
            PracticalVivaQuestion(8, LocalizedText("What is the typical maximum attachment file size limit in webmail services like Gmail?", "जीमेल जैसी वेबमेल सेवाओं में अधिकतम अटैचमेंट आकार सीमा क्या है?", "Gmail જેવી ઇમેઇલ સર્વિસમાં સામાન્ય રીતે ફાઇલ એટેચમેન્ટની સાઇઝ કેટલી હોય છે?"), LocalizedText("25 Megabytes (MB).", "25 मेगाबाइट (MB)।", "25 Megabytes (MB).")),
            PracticalVivaQuestion(9, LocalizedText("Why is it dangerous to conduct net banking on open public Wi-Fi?", "खुले सार्वजनिक वाई-फाई पर नेट बैंकिंग करना खतरनाक क्यों है?", "જાહેર પબ્લિક વાઇ-ફાઇ પર નેટ બેંકિંગ કરવું કેમ જોખમી છે?"), LocalizedText("Unencrypted networks allow attackers on the same local network to sniff packets and intercept credentials (Man-in-the-Middle attacks).", "असुरक्षित नेटवर्क पर हैकर्स डेटा पैकेट को इंटरसेप्ट करके पासवर्ड चुरा सकते हैं।", "જાહેર વાઇ-ફાઇ પર હેકર્સ વચ્ચે રહીને ડેટા ચોરી (Man-in-the-Middle) કરી શકે છે.")),
            PracticalVivaQuestion(10, LocalizedText("What keyboard shortcut opens a new Private / Incognito window in Mozilla Firefox?", "मोज़िला फ़ायरफ़ॉक्स में नई प्राइवेट विंडो खोलने का शॉर्टकट क्या है?", "Mozilla Firefox માં પ્રાઇવેટ વિન્ડો ખોલવાની શોર્ટકટ કી કઈ છે?"), LocalizedText("Ctrl + Shift + P.", "Ctrl + Shift + P.", "Ctrl + Shift + P."))
        ),
        importantPoints = listOf(
            LocalizedText("Always inspect the browser address bar for 'https://' and a valid security certificate padlock before submitting sensitive data.", "संवेदनशील डेटा दर्ज करने से पहले हमेशा 'https://' और पैडलॉक की पुष्टि करें।", "કોઈપણ સાઇટ પર પાસવર્ડ નાખતા પહેલા 'https://' અને તાળાનું નિશાન અચૂક તપાસો."),
            LocalizedText("Cyberbullying, identity theft, and transmitting obscene content online are criminal offenses under the Indian Information Technology (IT) Act, 2000.", "साइबर अपराध भारतीय सूचना प्रौद्योगिकी अधिनियम, 2000 के तहत दंडनीय हैं।", "સાયબર ક્રાઇમ અને ઓનલાઇન છેતરપિંડી ભારતીય IT એક્ટ ૨૦૦૦ હેઠળ સજાપાત્ર ગુનો છે.")
        ),
        dosAndDonts = listOf(
            Pair(
                LocalizedText("Always log out of your email and web accounts when working on shared computers in the COPA computer laboratory.", "कोपा कंप्यूटर लैब में साझा कंप्यूटरों पर काम करते समय हमेशा अपने खातों से लॉग आउट करें।", "કોપા લેબના કમ્પ્યુટરમાં કામ પૂરું થાય એટલે હંમેશા લોગ આઉટ કરવું."),
                LocalizedText("Do not save passwords on public shared browser dialogs when prompted with 'Save Password?'.", "'Save Password?' पूछे जाने पर सार्वजनिक ब्राउज़र में कभी पासवर्ड न सहेजें।", "શેર કરેલા કમ્પ્યુટરમાં પાસવર્ડ સેવ (Save Password) ન કરવો.")
            )
        )
    )

    fun getTopics(): List<PracticalTopic> = listOf(
        topic1,
        topic2,
        topic3,
        topic4,
        topic5,
        topic6,
        topic7
    )
}
