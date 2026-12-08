package com.example.lesson.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.lesson.model.AppLanguage

data class VisualCardData(
    val icon: ImageVector,
    val bannerColor: Color,
    val title: String,
    val subtitle: String
)

object EducationalCardHelper {

    fun getCardData(
        chapterId: Int,
        topicNumber: Int,
        language: AppLanguage
    ): VisualCardData {
        return when (chapterId) {
            3 -> getChapter3Card(topicNumber, language)
            4 -> getChapter4Card(topicNumber, language)
            5 -> getChapter5Card(topicNumber, language)
            2 -> getChapter2Card(topicNumber, language)
            1 -> getChapter1Card(topicNumber, language)
            else -> getDefaultCard(chapterId, topicNumber, language)
        }
    }

    private fun getChapter3Card(topicNumber: Int, language: AppLanguage): VisualCardData {
        return when (topicNumber) {
            1 -> VisualCardData(
                Icons.Default.Computer,
                Color(0xFF2563EB),
                when (language) {
                    AppLanguage.HINDI -> "ग्राफिकल यूजर इंटरफेस (GUI)"
                    AppLanguage.GUJARATI -> "ગ્રાફિકલ યુઝર ઇન્ટરફેસ (GUI)"
                    AppLanguage.ENGLISH -> "Graphical User Interface (GUI)"
                },
                when (language) {
                    AppLanguage.HINDI -> "WIMP सिद्धांत: Windows, Icons, Menus, Pointer द्वारा आसान संचालन।"
                    AppLanguage.GUJARATI -> "WIMP સિદ્ધાંત: Windows, Icons, Menus અને Pointer વડે સરળ કામગીરી."
                    AppLanguage.ENGLISH -> "WIMP Paradigm: Intuitive operation using Windows, Icons, Menus & Pointer."
                }
            )
            2 -> VisualCardData(
                Icons.Default.Star,
                Color(0xFF0D9488),
                when (language) {
                    AppLanguage.HINDI -> "विंडोज के संस्करण और मल्टीटास्किंग"
                    AppLanguage.GUJARATI -> "Windows ની આવૃત્તિઓ અને મલ્ટીટાસ્કિંગ"
                    AppLanguage.ENGLISH -> "Windows Evolution & Multitasking"
                },
                when (language) {
                    AppLanguage.HINDI -> "विंडोज 95 से विंडोज 11 तक; प्लग एंड प्ले और प्रीएम्प्टिव मल्टीटास्किंग।"
                    AppLanguage.GUJARATI -> "Windows 95 થી Windows 11 સુધી; પ્લગ એન્ડ પ્લે અને મલ્ટીટાસ્કિંગ."
                    AppLanguage.ENGLISH -> "From Windows 95 to Windows 11; Plug and Play with true Multitasking."
                }
            )
            3 -> VisualCardData(
                Icons.Default.DesktopWindows,
                Color(0xFF7C3AED),
                when (language) {
                    AppLanguage.HINDI -> "विंडोज डेस्कटॉप कार्यक्षेत्र"
                    AppLanguage.GUJARATI -> "Windows ડેસ્કટોપ કાર્યસ્થળ"
                    AppLanguage.ENGLISH -> "Windows Desktop Workspace"
                },
                when (language) {
                    AppLanguage.HINDI -> "वॉलपेपर, शॉर्टकट आइकन और नीचे स्थित टास्कबार का मुख्य केंद्र।"
                    AppLanguage.GUJARATI -> "વૉલપેપર, શૉર્ટકટ્સ અને ટાસ્કબાર ધરાવતી મુખ્ય સ્ક્રીન."
                    AppLanguage.ENGLISH -> "Primary interactive workspace holding wallpaper, icons, and taskbar."
                }
            )
            4 -> VisualCardData(
                Icons.Default.Menu,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "स्टार्ट मेन्यू और टास्कबार"
                    AppLanguage.GUJARATI -> "સ્ટાર્ટ મેનુ અને ટાસ્કબાર"
                    AppLanguage.ENGLISH -> "Start Menu & Taskbar Controls"
                },
                when (language) {
                    AppLanguage.HINDI -> "एप्लिकेशन सर्च, सिस्टम ट्रे, घड़ी और चालू ऐप्स के त्वरित बटन।"
                    AppLanguage.GUJARATI -> "એપ્લિકેશન સર્ચ, સિસ્ટમ ટ્રે, ઘડિયાળ અને ચાલુ એપ્લિકેશન્સ."
                    AppLanguage.ENGLISH -> "Search apps, pinned taskbar icons, system tray clock & notifications."
                }
            )
            5 -> VisualCardData(
                Icons.Default.Palette,
                Color(0xFFEA580C),
                when (language) {
                    AppLanguage.HINDI -> "आइकन और डेस्कटॉप अनुकूलन"
                    AppLanguage.GUJARATI -> "આઇકોન્સ અને ડેસ્કટોપ કસ્ટમાઇઝેશન"
                    AppLanguage.ENGLISH -> "Desktop Icons & Customization"
                },
                when (language) {
                    AppLanguage.HINDI -> "सिस्टम आइकन (This PC, Recycle Bin) और मनपसंद थीम व वॉलपेपर सेटिंग्स।"
                    AppLanguage.GUJARATI -> "સિસ્ટમ આઇકોન્સ (This PC, Recycle Bin) અને થીમ સેટિંગ્સ."
                    AppLanguage.ENGLISH -> "System icons (This PC, Recycle Bin) with dark/light themes and wallpapers."
                }
            )
            6 -> VisualCardData(
                Icons.Default.Folder,
                Color(0xFFD97706),
                when (language) {
                    AppLanguage.HINDI -> "फाइल और फोल्डर प्रबंधन"
                    AppLanguage.GUJARATI -> "ફાઇલ અને ફોલ્ડર મેનેજમેન્ટ"
                    AppLanguage.ENGLISH -> "File & Folder Architecture"
                },
                when (language) {
                    AppLanguage.HINDI -> "फाइलें डेटा रखती हैं; फोल्डर (डायरेक्टरी) फाइलों को व्यवस्थित रखते हैं।"
                    AppLanguage.GUJARATI -> "ફાઇલો ડેટા રાખે છે; ફોલ્ડર્સ તેને વ્યવસ્થિત ગોઠવે છે."
                    AppLanguage.ENGLISH -> "Files store data with extensions; folders organize files hierarchically."
                }
            )
            7 -> VisualCardData(
                Icons.Default.AccountTree,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "विंडोज फाइल एक्सप्लोरर (Win + E)"
                    AppLanguage.GUJARATI -> "Windows ફાઇલ એક્સપ્લોરર (Win + E)"
                    AppLanguage.ENGLISH -> "Windows File Explorer (Win + E)"
                },
                when (language) {
                    AppLanguage.HINDI -> "नेविगेशन पेन, एड्रेस बार और ड्राइव्स (C:, D:) के बीच फाइलों का ब्राउज़िंग।"
                    AppLanguage.GUJARATI -> "ડ્રાઇવ્સ અને ફાઇલો બ્રાઉઝ કરવા માટેનું મુખ્ય ટૂલ."
                    AppLanguage.ENGLISH -> "Browse disk drives (C:, D:), folders, ribbons and search bar."
                }
            )
            8 -> VisualCardData(
                Icons.Default.ContentCopy,
                Color(0xFF4338CA),
                when (language) {
                    AppLanguage.HINDI -> "कॉपी, मूव और रीनेम (F2)"
                    AppLanguage.GUJARATI -> "કોપી, મૂવ અને રીનેમ (F2)"
                    AppLanguage.ENGLISH -> "Copy (Ctrl+C), Cut (Ctrl+X) & Rename"
                },
                when (language) {
                    AppLanguage.HINDI -> "कॉपी प्रतिलिपि बनाती है; कट स्थानांतरित करती है; F2 नाम बदलती है।"
                    AppLanguage.GUJARATI -> "કોપી નકલ બનાવે છે; કટ ખસેડે છે; F2 નામ બદલે છે."
                    AppLanguage.ENGLISH -> "Copy duplicates; Cut moves; F2 instantly renames selected file."
                }
            )
            9 -> VisualCardData(
                Icons.Default.Delete,
                Color(0xFFDC2626),
                when (language) {
                    AppLanguage.HINDI -> "रीसायकल बिन और फाइल रिकवरी"
                    AppLanguage.GUJARATI -> "રિસાયકલ બિન અને ફાઇલ પુનઃપ્રાપ્તિ"
                    AppLanguage.ENGLISH -> "Recycle Bin & Shift + Delete"
                },
                when (language) {
                    AppLanguage.HINDI -> "साधारण डिलीट से फाइल रीसायकल बिन में जाती है; Shift + Delete स्थायी हटाती है।"
                    AppLanguage.GUJARATI -> "ડિલીટ કરેલી ફાઇલ રિસાયકલ બિનમાં જાય છે; Shift + Delete કાયમી હટાવે છે."
                    AppLanguage.ENGLISH -> "Delete moves to Recycle Bin (can restore); Shift+Delete purges permanently."
                }
            )
            10 -> VisualCardData(
                Icons.Default.Settings,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "कंट्रोल पैनल और विंडोज सेटिंग्स"
                    AppLanguage.GUJARATI -> "કંટ્રોલ પેનલ અને સેટિંગ્સ"
                    AppLanguage.ENGLISH -> "Control Panel & Windows Settings (Win+I)"
                },
                when (language) {
                    AppLanguage.HINDI -> "हार्डवेयर, नेटवर्क, डिस्प्ले, माउस और सिस्टम का केंद्रीय नियंत्रण केंद्र।"
                    AppLanguage.GUJARATI -> "હાર્ડવેર, નેટવર્ક, પ્રિન્ટર અને ડિસ્પ્લેનું નિયંત્રણ કેન્દ્ર."
                    AppLanguage.ENGLISH -> "Central management hub for hardware, printers, sound, networks and display."
                }
            )
            11 -> VisualCardData(
                Icons.Default.People,
                Color(0xFF7C3AED),
                when (language) {
                    AppLanguage.HINDI -> "यूजर अकाउंट प्रबंधन"
                    AppLanguage.GUJARATI -> "યુઝર એકાઉન્ટ મેનેજમેન્ટ"
                    AppLanguage.ENGLISH -> "User Accounts: Admin vs Standard"
                },
                when (language) {
                    AppLanguage.HINDI -> "एडमिनिस्ट्रेटर को पूर्ण नियंत्रण; स्टैंडर्ड यूजर केवल अपने ऐप्स चला सकता है।"
                    AppLanguage.GUJARATI -> "એડમિનિસ્ટ્રેટર સંપૂર્ણ નિયંત્રણ ધરાવે છે; સ્ટાન્ડર્ડ યુઝર મર્યાદિત છે."
                    AppLanguage.ENGLISH -> "Administrator holds full system privileges; Standard user has safe isolation."
                }
            )
            12 -> VisualCardData(
                Icons.Default.Build,
                Color(0xFF0D9488),
                when (language) {
                    AppLanguage.HINDI -> "सिस्टम टूल्स और टास्क मैनेजर"
                    AppLanguage.GUJARATI -> "સિસ્ટમ ટૂલ્સ અને ટાસ્ક મેનેજર"
                    AppLanguage.ENGLISH -> "Windows Tools & Task Manager (Ctrl+Shift+Esc)"
                },
                when (language) {
                    AppLanguage.HINDI -> "डिस्क क्लीनअप, डिफ्रैग्मेंटर और हैंग हुए ऐप्स को बंद करने वाला टास्क मैनेजर।"
                    AppLanguage.GUJARATI -> "ડિસ્ક ક્લીનઅપ, ડીફ્રેગમેન્ટેશન અને ટાસ્ક મેનેજર."
                    AppLanguage.ENGLISH -> "Disk Cleanup, Defrag, and Task Manager to terminate unresponsive programs."
                }
            )
            13 -> VisualCardData(
                Icons.Default.Apps,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "सॉफ्टवेयर इंस्टॉलेशन और अनइंस्टॉलेशन"
                    AppLanguage.GUJARATI -> "સોફ્ટવેર ઇન્સ્ટોલેશન અને અનઇન્સ્ટોલેશન"
                    AppLanguage.ENGLISH -> "Software Installation & Clean Removal"
                },
                when (language) {
                    AppLanguage.HINDI -> "सेटअप विज़ार्ड से इंस्टॉल करें; सेटिंग्स या कंट्रोल पैनल से अनइंस्टॉल करें।"
                    AppLanguage.GUJARATI -> "સેટઅપ ફાઇલથી ઇન્સ્ટોલ અને સેટિંગ્સમાંથી અનઇન્સ્ટોલ."
                    AppLanguage.ENGLISH -> "Run setup.exe; always uninstall cleanly via Settings/Control Panel."
                }
            )
            else -> VisualCardData(
                Icons.Default.Shield,
                Color(0xFF16A34A),
                when (language) {
                    AppLanguage.HINDI -> "विंडोज सुरक्षा और ट्रबलशूटिंग"
                    AppLanguage.GUJARATI -> "Windows સુરક્ષા અને સમસ્યા નિવારણ"
                    AppLanguage.ENGLISH -> "Windows Security & Basic Troubleshooting"
                },
                when (language) {
                    AppLanguage.HINDI -> "विंडोज डिफेंडर एंटीवायरस, फ़ायरवॉल और सेफ मोड ट्रबलशूटिंग।"
                    AppLanguage.GUJARATI -> "Windows Defender એન્ટીવાયરસ, ફાયરવોલ અને સેફ મોડ."
                    AppLanguage.ENGLISH -> "Windows Defender antivirus, Firewall and Safe Mode diagnostic boot."
                }
            )
        }
    }

    private fun getChapter4Card(topicNumber: Int, language: AppLanguage): VisualCardData {
        return when (topicNumber) {
            1 -> VisualCardData(
                Icons.Default.SettingsSuggest,
                Color(0xFF2563EB),
                when (language) {
                    AppLanguage.HINDI -> "ऑपरेटिंग सिस्टम का मूल सिद्धांत"
                    AppLanguage.GUJARATI -> "ઓપરેટિંગ સિસ્ટમનો સિદ્ધાંત"
                    AppLanguage.ENGLISH -> "Operating System Fundamentals"
                },
                when (language) {
                    AppLanguage.HINDI -> "हार्डवेयर और यूजर के बीच मास्टर सॉफ्टवेयर जो मेमोरी और सीपीयू संभालता है।"
                    AppLanguage.GUJARATI -> "હાર્ડવેર અને યુઝર વચ્ચેનું માસ્ટર સિસ્ટમ સોફ્ટવેર."
                    AppLanguage.ENGLISH -> "Master system software bridging hardware, memory, tasks and user interaction."
                }
            )
            2 -> VisualCardData(
                Icons.Default.Terminal,
                Color(0xFF0D9488),
                when (language) {
                    AppLanguage.HINDI -> "MS-DOS 1981 और CLI"
                    AppLanguage.GUJARATI -> "MS-DOS 1981 અને CLI"
                    AppLanguage.ENGLISH -> "MS-DOS 1981 & Command Line"
                },
                when (language) {
                    AppLanguage.HINDI -> "16-बिट सिंगल-यूजर सिस्टम जहां कीबोर्ड से कमांड टाइप करके काम होता था।"
                    AppLanguage.GUJARATI -> "16-બીટ સિંગલ-યુઝર સિસ્ટમ જે માત્ર ટાઇપ કરેલા કમાન્ડથી ચાલતી હતી."
                    AppLanguage.ENGLISH -> "16-bit single-user CLI operating system controlled strictly via text commands."
                }
            )
            3 -> VisualCardData(
                Icons.Default.Block,
                Color(0xFFDC2626),
                when (language) {
                    AppLanguage.HINDI -> "640 KB रैम और 8.3 फाइल सीमा"
                    AppLanguage.GUJARATI -> "640 KB મેમરી અને 8.3 ફાઇલ મર્યાદા"
                    AppLanguage.ENGLISH -> "640 KB RAM Limit & 8.3 File Names"
                },
                when (language) {
                    AppLanguage.HINDI -> "अधिकतम 8 अक्षर का नाम + 3 अक्षर का एक्सटेंशन (जैसे FILENAME.TXT); कोई मल्टीटास्किंग नहीं।"
                    AppLanguage.GUJARATI -> "મહત્તમ 8 અક્ષરનું નામ અને 3 અક્ષરનું એક્સટેન્શન; મલ્ટીટાસ્કિંગનો અભાવ."
                    AppLanguage.ENGLISH -> "8.3 naming convention (FILE0001.DAT) with single-tasking constraint."
                }
            )
            4 -> VisualCardData(
                Icons.Default.Code,
                Color(0xFF7C3AED),
                when (language) {
                    AppLanguage.HINDI -> "डॉस प्रॉम्प्ट (C:\\>)"
                    AppLanguage.GUJARATI -> "DOS પ્રોમ્પ્ટ (C:\\>)"
                    AppLanguage.ENGLISH -> "DOS Command Prompt (C:\\>)"
                },
                when (language) {
                    AppLanguage.HINDI -> "सक्रिय ड्राइव और डायरेक्टरी सूचक; ड्राइव बदलने के लिए 'D:' टाइप करें।"
                    AppLanguage.GUJARATI -> "સક્રિય ડ્રાઇવ દર્શાવે છે; ડ્રાઇવ બદલવા 'D:' લખો."
                    AppLanguage.ENGLISH -> "Indicates active drive and readiness to accept keyboard command input."
                }
            )
            5 -> VisualCardData(
                Icons.Default.Storage,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "इंटरनल बनाम एक्सटर्नल कमांड"
                    AppLanguage.GUJARATI -> "ઇન્ટર્નલ વિરુદ્ધ એક્સટર્નલ કમાન્ડ્સ"
                    AppLanguage.ENGLISH -> "Internal vs External Commands"
                },
                when (language) {
                    AppLanguage.HINDI -> "इंटरनल (COMMAND.COM/RAM में: DIR, CLS); एक्सटर्नल (डिस्क पर .EXE/.COM: FORMAT, CHKDSK)।"
                    AppLanguage.GUJARATI -> "ઇન્ટર્નલ RAM માં (DIR, CLS); એક્સટર્નલ ડિસ્ક પર (FORMAT, CHKDSK)."
                    AppLanguage.ENGLISH -> "Internal reside in RAM (COMMAND.COM); External exist as standalone disk files."
                }
            )
            6 -> VisualCardData(
                Icons.Default.FactCheck,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "महत्वपूर्ण डॉस कमांड्स"
                    AppLanguage.GUJARATI -> "મહત્વપૂર્ણ DOS કમાન્ડ્સ"
                    AppLanguage.ENGLISH -> "Crucial DOS Commands: DIR, CD, MD, RD"
                },
                when (language) {
                    AppLanguage.HINDI -> "MD (नया फोल्डर), CD (अंदर जाना), COPY CON (फाइल बनाना), ATTRIB +H +R (सुरक्षित करना)।"
                    AppLanguage.GUJARATI -> "MD (નવું ફોલ્ડર), CD (અંદર જવું), COPY CON (ફાઇલ બનાવવી), ATTRIB (પરમિશન)."
                    AppLanguage.ENGLISH -> "MD makes directory; CD navigates; COPY CON creates text files; ATTRIB sets flags."
                }
            )
            7 -> VisualCardData(
                Icons.Default.Lan,
                Color(0xFF4338CA),
                when (language) {
                    AppLanguage.HINDI -> "यूनिक्स (UNIX) 1969 - AT&T बेल लैब्स"
                    AppLanguage.GUJARATI -> "UNIX 1969 - AT&T બેલ લેબ્સ"
                    AppLanguage.ENGLISH -> "UNIX History: 1969 Bell Labs & C Language"
                },
                when (language) {
                    AppLanguage.HINDI -> "केन थॉम्पसन और डेनिस रिची द्वारा निर्मित; 1973 में C भाषा में लिखा गया बहु-उपयोगकर्ता सिस्टम।"
                    AppLanguage.GUJARATI -> "ડેનિસ રિચી અને કેન થોમ્પસન દ્વારા C ભાષામાં પુનર્લેખિત મલ્ટી-યુઝર સિસ્ટમ."
                    AppLanguage.ENGLISH -> "Created by Ken Thompson & Dennis Ritchie; rewritten in C for unmatched portability."
                }
            )
            8 -> VisualCardData(
                Icons.Default.Layers,
                Color(0xFFEA580C),
                when (language) {
                    AppLanguage.HINDI -> "यूनिक्स आर्किटेक्चर: कर्नेल और शेल"
                    AppLanguage.GUJARATI -> "UNIX આર્કિટેક્ચર: કર્નલ અને શેલ"
                    AppLanguage.ENGLISH -> "UNIX Architecture: Kernel & Shell Layers"
                },
                when (language) {
                    AppLanguage.HINDI -> "हार्डवेयर -> कर्नेल (हृदय) -> शेल (कमांड इंटरप्रेटर) -> यूजर एप्लिकेशन।"
                    AppLanguage.GUJARATI -> "હાર્ડવેર -> કર્નલ (મુખ્ય ભાગ) -> શેલ (કમાન્ડ ઇન્ટરપ્રિટર) -> એપ્લિકેશન."
                    AppLanguage.ENGLISH -> "Hardware -> Kernel (Core hardware manager) -> Shell ($ or #) -> User Tools."
                }
            )
            9 -> VisualCardData(
                Icons.Default.AccountTree,
                Color(0xFFD97706),
                when (language) {
                    AppLanguage.HINDI -> "यूनिक्स डायरेक्टरी ट्री (Root /)"
                    AppLanguage.GUJARATI -> "UNIX ડિરેક્ટરી ટ્રી (Root /)"
                    AppLanguage.ENGLISH -> "UNIX Directory Tree Root (/)"
                },
                when (language) {
                    AppLanguage.HINDI -> "सर्वोच्च डायरेक्टरी फॉरवर्ड स्लैश '/' है; /bin (टूल्स), /etc (सेटिंग्स), /home (यूजर)।"
                    AppLanguage.GUJARATI -> "સૌથી ઉપર '/' રૂટ છે; /bin (કમાન્ડ્સ), /etc (સેટિંગ્સ), /home (યુઝર ફાઇલો)."
                    AppLanguage.ENGLISH -> "Single inverted tree starting at '/'; /bin (binaries), /etc (config), /home (users)."
                }
            )
            10 -> VisualCardData(
                Icons.Default.Public,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "लिनक्स 1991 और लाइनस टॉर्वाल्ड्स"
                    AppLanguage.GUJARATI -> "Linux 1991 અને લાઇનસ ટોર્વાલ્ડ્સ"
                    AppLanguage.ENGLISH -> "Linux 1991 & Linus Torvalds"
                },
                when (language) {
                    AppLanguage.HINDI -> "टक्स पेंगुइन शुभंकर; GNU GPL लाइसेंस के तहत पूर्णतः मुफ्त और ओपन-सोर्स।"
                    AppLanguage.GUJARATI -> "ટક્સ પેંગ્વિન પ્રતીક; GNU GPL હેઠળ સંપૂર્ણ ફ્રી અને ઓપન સોર્સ."
                    AppLanguage.ENGLISH -> "Tux Penguin mascot; 100% Free & Open Source under the GNU General Public License."
                }
            )
            11 -> VisualCardData(
                Icons.Default.Apps,
                Color(0xFF7C3AED),
                when (language) {
                    AppLanguage.HINDI -> "लिनक्स डिस्ट्रिब्यूशन्स (Distros)"
                    AppLanguage.GUJARATI -> "Linux ડિસ્ટ્રિબ્યુશન્સ (Distros)"
                    AppLanguage.ENGLISH -> "Linux Distributions (Ubuntu, RedHat, Kali)"
                },
                when (language) {
                    AppLanguage.HINDI -> "उबंटू (शुरुआती हेतु), रेड हैट (RHEL), डेबियन (.deb), फेडोरा और काली लिनक्स।"
                    AppLanguage.GUJARATI -> "Ubuntu (સરળ), Red Hat (એન્ટરપ્રાઇઝ), Debian અને Kali Linux."
                    AppLanguage.ENGLISH -> "Packaged operating systems: Ubuntu, Debian (.deb), Red Hat (.rpm) and Kali."
                }
            )
            12 -> VisualCardData(
                Icons.Default.DesktopWindows,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "लिनक्स डेस्कटॉप: GNOME व KDE"
                    AppLanguage.GUJARATI -> "Linux ડેસ્કટોપ: GNOME અને KDE"
                    AppLanguage.ENGLISH -> "Linux Desktops: GNOME, KDE & Terminal"
                },
                when (language) {
                    AppLanguage.HINDI -> "आधुनिक ग्राफिक्स; टर्मिनल खोलने का शॉर्टकट: Ctrl + Alt + T।"
                    AppLanguage.GUJARATI -> "આધુનિક ગ્રાફિક્સ; ટર્મિનલ શોર્ટકટ: Ctrl + Alt + T."
                    AppLanguage.ENGLISH -> "Modular GUIs (GNOME, KDE Plasma) + Terminal Emulator (Ctrl+Alt+T)."
                }
            )
            13 -> VisualCardData(
                Icons.Default.FolderSpecial,
                Color(0xFFDC2626),
                when (language) {
                    AppLanguage.HINDI -> "लिनक्स केस सेंसिटिविटी नियम"
                    AppLanguage.GUJARATI -> "Linux કેસ-સેન્સિટિવ નિયમ"
                    AppLanguage.ENGLISH -> "Strict Case Sensitivity in Linux"
                },
                when (language) {
                    AppLanguage.HINDI -> "'file.txt' और 'File.txt' दो अलग स्वतंत्र फाइलें मानी जाती हैं।"
                    AppLanguage.GUJARATI -> "'file.txt' અને 'File.txt' બે સંપૂર્ણ અલગ ફાઇલો ગણાય છે."
                    AppLanguage.ENGLISH -> "Uppercase and lowercase are strictly distinct ('file.txt' != 'File.txt')."
                }
            )
            14 -> VisualCardData(
                Icons.Default.Terminal,
                Color(0xFF0D9488),
                when (language) {
                    AppLanguage.HINDI -> "बुनियादी लिनक्स कमांड्स"
                    AppLanguage.GUJARATI -> "મૂળભૂત Linux કમાન્ડ્સ"
                    AppLanguage.ENGLISH -> "Essential Linux Commands: pwd, ls, chmod, grep"
                },
                when (language) {
                    AppLanguage.HINDI -> "pwd (पाथ), ls -la (सूची), cd (बदलना), chmod 755 (अनुमतियां), grep (खोजना)।"
                    AppLanguage.GUJARATI -> "pwd (પાથ), ls (યાદી), chmod (પરમિશન), grep (લખાણ શોધવું)."
                    AppLanguage.ENGLISH -> "pwd prints directory; ls lists files; chmod modifies permissions; grep searches text."
                }
            )
            else -> VisualCardData(
                Icons.Default.CompareArrows,
                Color(0xFF16A34A),
                when (language) {
                    AppLanguage.HINDI -> "तुलना: डॉस vs यूनिक्स vs लिनक्स"
                    AppLanguage.GUJARATI -> "સરખામણી: DOS vs UNIX vs Linux"
                    AppLanguage.ENGLISH -> "Comparison: DOS vs UNIX vs Linux"
                },
                when (language) {
                    AppLanguage.HINDI -> "डॉस: सिंगल-टास्क (C:\\); यूनिक्स: व्यावसायिक (/); लिनक्स: ओपन सोर्स व बहु-उपयोगकर्ता (/)।"
                    AppLanguage.GUJARATI -> "DOS સિંગલ-ટાસ્ક (C:\\); UNIX કોમર્શિયલ (/); Linux ઓપન સોર્સ મલ્ટી-યુઝર (/)."
                    AppLanguage.ENGLISH -> "DOS: Single-user CLI; UNIX: Enterprise Multi-user; Linux: 100% Free Open Source."
                }
            )
        }
    }

    private fun getChapter5Card(topicNumber: Int, language: AppLanguage): VisualCardData {
        return when (topicNumber) {
            1 -> VisualCardData(
                Icons.Default.Description,
                Color(0xFF2563EB),
                when (language) {
                    AppLanguage.HINDI -> "वर्ड प्रोसेसिंग की क्रांति"
                    AppLanguage.GUJARATI -> "વર્ડ પ્રોસેસિંગ ક્રાંતિ"
                    AppLanguage.ENGLISH -> "Word Processing Revolution"
                },
                when (language) {
                    AppLanguage.HINDI -> "टाइपराइटर की जगह डिजिटल लेखन; बिना पन्ना बदले तुरंत गलतियां सुधारें।"
                    AppLanguage.GUJARATI -> "ટાઇપરાઇટરના સ્થાને ડિજિટલ દસ્તાવેજ; સરળ ભૂલ સુધારણા."
                    AppLanguage.ENGLISH -> "Replaced manual typewriters with automated digital document production."
                }
            )
            2 -> VisualCardData(
                Icons.Default.Apps,
                Color(0xFF0D9488),
                when (language) {
                    AppLanguage.HINDI -> "माइक्रोसॉफ्ट वर्ड (.docx)"
                    AppLanguage.GUJARATI -> "માઈક્રોસોફ્ટ વર્ડ (.docx)"
                    AppLanguage.ENGLISH -> "Microsoft Word (.docx & 'winword')"
                },
                when (language) {
                    AppLanguage.HINDI -> "रन कमांड: 'winword'; डिफ़ॉल्ट फाइल एक्सटेंशन: .docx; पहला पन्ना: Document1।"
                    AppLanguage.GUJARATI -> "રન કમાન્ડ: 'winword'; ડિફોલ્ટ એક્સટેન્શન: .docx."
                    AppLanguage.ENGLISH -> "Launch via 'winword'; saved natively as OpenXML '.docx' format."
                }
            )
            3 -> VisualCardData(
                Icons.Default.AutoAwesome,
                Color(0xFF7C3AED),
                when (language) {
                    AppLanguage.HINDI -> "WYSIWYG और वर्ड रैप"
                    AppLanguage.GUJARATI -> "WYSIWYG અને વર્ડ રેપ"
                    AppLanguage.ENGLISH -> "WYSIWYG & Auto Word Wrap"
                },
                when (language) {
                    AppLanguage.HINDI -> "जैसा स्क्रीन पर दिखता है वैसा ही प्रिंट होता है; लाइन खत्म होने पर स्वतः अगली पंक्ति।"
                    AppLanguage.GUJARATI -> "જેવું સ્ક્રીન પર દેખાય તેવું જ પ્રિન્ટ; આપમેળે નવી લીટી."
                    AppLanguage.ENGLISH -> "What You See Is What You Get; automatic line breaking without manual Enter."
                }
            )
            4 -> VisualCardData(
                Icons.Default.Tab,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "वर्ड रिबन और स्टेटस बार"
                    AppLanguage.GUJARATI -> "વર્ડ રિબન અને સ્ટેટસ બાર"
                    AppLanguage.ENGLISH -> "MS-Word Ribbon & Status Bar"
                },
                when (language) {
                    AppLanguage.HINDI -> "शीर्ष पर Home, Insert, Layout टैब; नीचे कुल शब्द व पृष्ठ संख्या।"
                    AppLanguage.GUJARATI -> "ઉપર રિબન ટેબ્સ; નીચે શબ્દોની ગણતરી અને પેજ નંબર."
                    AppLanguage.ENGLISH -> "Organized functional Ribbon tabs above; live page and word count below."
                }
            )
            5 -> VisualCardData(
                Icons.Default.Save,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "सहेजना (Save) बनाम Save As (F12)"
                    AppLanguage.GUJARATI -> "Save (Ctrl+S) વિરુદ્ધ Save As (F12)"
                    AppLanguage.ENGLISH -> "Save (Ctrl+S) vs Save As (F12)"
                },
                when (language) {
                    AppLanguage.HINDI -> "Ctrl + S चालू फाइल अपडेट करता है; F12 नए नाम या PDF में सेव करता है।"
                    AppLanguage.GUJARATI -> "Ctrl + S ફાઇલ અપડેટ કરે છે; F12 નવા નામે કે PDF માં સેવ કરે છે."
                    AppLanguage.ENGLISH -> "Ctrl + S overwrites ongoing file; F12 exports to new filename or PDF."
                }
            )
            6 -> VisualCardData(
                Icons.Default.ContentCut,
                Color(0xFF4338CA),
                when (language) {
                    AppLanguage.HINDI -> "टेक्स्ट चयन शॉर्टकट्स"
                    AppLanguage.GUJARATI -> "ટેક્સ્ટ સિલેક્શન શોર્ટકટ્સ"
                    AppLanguage.ENGLISH -> "Text Selection: Double & Triple Click"
                },
                when (language) {
                    AppLanguage.HINDI -> "डबल क्लिक = शब्द; ट्रिपल क्लिक = पैराग्राफ; Ctrl + A = पूरा डॉक्यूमेंट।"
                    AppLanguage.GUJARATI -> "ડબલ ક્લિક = શબ્દ; ટ્રિપલ ક્લિક = આખો પેરાગ્રાફ; Ctrl + A = સમગ્ર ફાઇલ."
                    AppLanguage.ENGLISH -> "Double-click selects word; Triple-click selects whole paragraph; Ctrl+A all."
                }
            )
            7 -> VisualCardData(
                Icons.Default.FormatBold,
                Color(0xFFEA580C),
                when (language) {
                    AppLanguage.HINDI -> "फॉन्ट फॉर्मेटिंग: H₂O और X²"
                    AppLanguage.GUJARATI -> "ફોન્ટ ફોર્મેટિંગ: H₂O અને X²"
                    AppLanguage.ENGLISH -> "Font Formatting: Subscript & Superscript"
                },
                when (language) {
                    AppLanguage.HINDI -> "बोल्ड (Ctrl+B), इटैलिक (Ctrl+I), सबस्क्रिप्ट H₂O (Ctrl+=), सुपरस्क्रिप्ट X²।"
                    AppLanguage.GUJARATI -> "બોલ્ડ (Ctrl+B), ઇટાલિક (Ctrl+I), સબસ્ક્રિપ્ટ H₂O, સુપરસ્ક્રિપ્ટ X²."
                    AppLanguage.ENGLISH -> "Bold (Ctrl+B), Italic (Ctrl+I), Subscript H₂O (Ctrl+=), Superscript X²."
                }
            )
            8 -> VisualCardData(
                Icons.Default.FormatAlignJustify,
                Color(0xFFD97706),
                when (language) {
                    AppLanguage.HINDI -> "जस्टिफाई अलाइनमेंट (Ctrl + J)"
                    AppLanguage.GUJARATI -> "જસ્ટિફાય એલાઇનમેન્ટ (Ctrl + J)"
                    AppLanguage.ENGLISH -> "Justify Alignment (Ctrl + J)"
                },
                when (language) {
                    AppLanguage.HINDI -> "किताबों और अखबारों की तरह दोनों किनारों को सीधा रखता है।"
                    AppLanguage.GUJARATI -> "પુસ્તકોની જેમ બંને બાજુથી લખાણ એકસરખું સીધું રાખે છે."
                    AppLanguage.ENGLISH -> "Flushes text evenly against both left and right margins for book layouts."
                }
            )
            9 -> VisualCardData(
                Icons.Default.FormatListBulleted,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "बुलेट्स और मल्टीलेवल लिस्ट"
                    AppLanguage.GUJARATI -> "બુલેટ્સ અને મલ્ટીલેવલ લિસ્ટ"
                    AppLanguage.ENGLISH -> "Bullets, Numbering & Tab Sub-levels"
                },
                when (language) {
                    AppLanguage.HINDI -> "बिंदुओं के लिए बुलेट्स; प्रक्रियाओं के लिए 1, 2, 3; Tab से उप-बिंदु बनता है।"
                    AppLanguage.GUJARATI -> "મુદ્દાઓ માટે બુલેટ્સ; ક્રમ માટે નંબરિંગ; Tab થી સબ-પોઇન્ટ."
                    AppLanguage.ENGLISH -> "Unordered bullets, ordered 1-2-3 numbering, and Tab-indented sub-items."
                }
            )
            10 -> VisualCardData(
                Icons.Default.CropPortrait,
                Color(0xFFDC2626),
                when (language) {
                    AppLanguage.HINDI -> "पेज लेआउट और गटर मार्जिन"
                    AppLanguage.GUJARATI -> "પેજ લેઆઉટ અને ગટર માર્જિન"
                    AppLanguage.ENGLISH -> "Page Setup: Portrait vs Landscape"
                },
                when (language) {
                    AppLanguage.HINDI -> "A4 मानक कागज; पोर्ट्रेट (सीधा), लैंडस्केप (आड़ा); बाइंडिंग हेतु गटर मार्जिन।"
                    AppLanguage.GUJARATI -> "A4 કાગળ; Portrait (ઊભું), Landscape (આડું); બાઇન્ડિંગ માટે ગટર માર્જિન."
                    AppLanguage.ENGLISH -> "A4 standard size; Portrait vs Landscape; Gutter margin for book binding."
                }
            )
            11 -> VisualCardData(
                Icons.Default.TableChart,
                Color(0xFF7C3AED),
                when (language) {
                    AppLanguage.HINDI -> "टेबल और मर्ज सेल्स (Merge Cells)"
                    AppLanguage.GUJARATI -> "ટેબલ અને મર્જ સેલ્સ (Merge Cells)"
                    AppLanguage.ENGLISH -> "Tables: Rows, Columns & Merge Cells"
                },
                when (language) {
                    AppLanguage.HINDI -> "पंक्तियों और कॉलमों का जाल; मर्ज सेल्स से सेलों को जोड़कर शीर्षक बनाएं।"
                    AppLanguage.GUJARATI -> "આડી રો અને ઊભા કોલમ; Merge Cells થી સેલ્સ જોડવા."
                    AppLanguage.ENGLISH -> "Grid of rows and columns; Merge Cells binds adjacent cells into titles."
                }
            )
            12 -> VisualCardData(
                Icons.Default.Image,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "चित्र और रैप टेक्स्ट (Wrap Text)"
                    AppLanguage.GUJARATI -> "ચિત્રો અને રેપ ટેક્સ્ટ (Wrap Text)"
                    AppLanguage.ENGLISH -> "Pictures, Shapes & Wrap Text Square"
                },
                when (language) {
                    AppLanguage.HINDI -> "Crop से चित्र छांटे; 'Square' रैप टेक्स्ट से पैराग्राफ चित्र के चारों तरफ सुंदर बैठता है।"
                    AppLanguage.GUJARATI -> "Crop થી ફોટો કાપો; 'Square' થી લખાણ ફોટાની આસપાસ ગોઠવાય છે."
                    AppLanguage.ENGLISH -> "Crop tool trims photo boundaries; Wrap Text Square flows text cleanly."
                }
            )
            13 -> VisualCardData(
                Icons.Default.VerticalAlignTop,
                Color(0xFF0D9488),
                when (language) {
                    AppLanguage.HINDI -> "हेडर, फुटर और पेज नंबर"
                    AppLanguage.GUJARATI -> "હેડર, ફૂટર અને પેજ નંબર"
                    AppLanguage.ENGLISH -> "Header, Footer & Page Numbers"
                },
                when (language) {
                    AppLanguage.HINDI -> "शीर्ष पर शीर्षक हेडर; नीचे पेज नंबर फुटर; 'Different First Page' से कवर पेज साफ।"
                    AppLanguage.GUJARATI -> "ઉપર હેડર; નીચે ફૂટર; 'Different First Page' કવર પેજ માટે."
                    AppLanguage.ENGLISH -> "Top margin header, bottom footer; Different First Page keeps cover page clean."
                }
            )
            14 -> VisualCardData(
                Icons.Default.FindReplace,
                Color(0xFF4338CA),
                when (language) {
                    AppLanguage.HINDI -> "फाइंड (Ctrl+F) व रिप्लेस (Ctrl+H)"
                    AppLanguage.GUJARATI -> "ફાઇન્ડ (Ctrl+F) અને રિપ્લેસ (Ctrl+H)"
                    AppLanguage.ENGLISH -> "Find (Ctrl+F) & Replace All (Ctrl+H)"
                },
                when (language) {
                    AppLanguage.HINDI -> "'Replace All' एक क्लिक में पूरे 100 पन्नों के शब्दों को बदल देता है।"
                    AppLanguage.GUJARATI -> "'Replace All' એક જ ક્લિકમાં આખા દસ્તાવેજના શબ્દો બદલે છે."
                    AppLanguage.ENGLISH -> "Replace All globally updates words across entire multi-page documents instantly."
                }
            )
            15 -> VisualCardData(
                Icons.Default.Spellcheck,
                Color(0xFFDC2626),
                when (language) {
                    AppLanguage.HINDI -> "स्पेलिंग (लाल रेखा) व ग्रामर (F7)"
                    AppLanguage.GUJARATI -> "સ્પેલિંગ (લાલ લીટી) અને ગ્રામર (F7)"
                    AppLanguage.ENGLISH -> "Spelling (Red Line) & Grammar (F7)"
                },
                when (language) {
                    AppLanguage.HINDI -> "लाल लहरदार रेखा: स्पेलिंग गलती; नीली रेखा: व्याकरण त्रुटि; F7 से जांचें।"
                    AppLanguage.GUJARATI -> "લાલ લીટી: સ્પેલિંગ ભૂલ; વાદળી લીટી: ગ્રામર ભૂલ; F7 થી ચેક કરો."
                    AppLanguage.ENGLISH -> "Red wavy line signals spelling mistake; Blue indicates grammar; F7 launches proofing."
                }
            )
            16 -> VisualCardData(
                Icons.Default.MarkEmailRead,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "मेल मर्ज (Mail Merge) तकनीक"
                    AppLanguage.GUJARATI -> "મેઇલ મર્જ (Mail Merge) પદ્ધતિ"
                    AppLanguage.ENGLISH -> "Mail Merge with Excel Data Source"
                },
                when (language) {
                    AppLanguage.HINDI -> "एक पत्र को एक्सेल शीट से जोड़कर सैकड़ों लोगों के प्रवेश पत्र या प्रमाण पत्र बनाएं।"
                    AppLanguage.GUJARATI -> "એક પત્રને Excel સાથે જોડી સેંકડો લોકો માટે એડમિટ કાર્ડ બનાવવા."
                    AppLanguage.ENGLISH -> "Merges Main Document letter with Excel recipient spreadsheet in seconds."
                }
            )
            17 -> VisualCardData(
                Icons.Default.Print,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "प्रिंट प्रीव्यू और प्रिंट (Ctrl + P)"
                    AppLanguage.GUJARATI -> "પ્રિન્ટ પ્રિવ્યૂ અને પ્રિન્ટ (Ctrl + P)"
                    AppLanguage.ENGLISH -> "Print Preview & Printing (Ctrl + P)"
                },
                when (language) {
                    AppLanguage.HINDI -> "कागज बर्बाद होने से पहले स्क्रीन पर छपाई की जांच करना।"
                    AppLanguage.GUJARATI -> "કાગળનો બગાડ અટકાવવા પ્રિન્ટ પ્રિવ્યૂ જોઈને ખાતરી કરવી."
                    AppLanguage.ENGLISH -> "Inspect page layout before sending to printer to avoid paper wastage."
                }
            )
            else -> VisualCardData(
                Icons.Default.AssignmentTurnedIn,
                Color(0xFF16A34A),
                when (language) {
                    AppLanguage.HINDI -> "पेशेवर दस्तावेज और PDF एक्सपोर्ट"
                    AppLanguage.GUJARATI -> "વ્યાવસાયિક દસ્તાવેજ અને PDF"
                    AppLanguage.ENGLISH -> "Professional Publishing & PDF Export"
                },
                when (language) {
                    AppLanguage.HINDI -> "कवर पेज, स्वचालित विषय-सूची (Table of Contents) और PDF में सुरक्षित निर्यात।"
                    AppLanguage.GUJARATI -> "કવર પેજ, અનુક્રમણિકા અને PDF માં સુરક્ષિત એક્સપોર્ટ."
                    AppLanguage.ENGLISH -> "Cover page, automated Table of Contents from styles, and pristine PDF export."
                }
            )
        }
    }

    private fun getChapter2Card(topicNumber: Int, language: AppLanguage): VisualCardData {
        return when (topicNumber) {
            1 -> VisualCardData(
                Icons.Default.Computer,
                Color(0xFF2563EB),
                when (language) {
                    AppLanguage.HINDI -> "IPO चक्र (Input -> Process -> Output)"
                    AppLanguage.GUJARATI -> "IPO ચક્ર (Input -> Process -> Output)"
                    AppLanguage.ENGLISH -> "IPO Cycle (Input -> Process -> Output)"
                },
                when (language) {
                    AppLanguage.HINDI -> "डेटा इनपुट होता है, CPU प्रोसेस करता है, और परिणाम आउटपुट होता है।"
                    AppLanguage.GUJARATI -> "ડેટા ઇનપુટ થાય છે, CPU પ્રક્રિયા કરે છે, અને પરિણામ આઉટપુટ થાય છે."
                    AppLanguage.ENGLISH -> "Raw data is inputted, CPU processes it, and meaningful information is outputted."
                }
            )
            2 -> VisualCardData(
                Icons.Default.Memory,
                Color(0xFF0D9488),
                when (language) {
                    AppLanguage.HINDI -> "उच्च गति, सटीकता और अथक परिश्रम"
                    AppLanguage.GUJARATI -> "ઉચ્ચ ગતિ, ચોકસાઈ અને સતત કાર્યક્ષમતા"
                    AppLanguage.ENGLISH -> "High Speed, 100% Accuracy & Diligence"
                },
                when (language) {
                    AppLanguage.HINDI -> "कंप्यूटर नैनोसेकंड में अरबों निर्देश निष्पादित करता है और कभी नहीं थकता।"
                    AppLanguage.GUJARATI -> "કોમ્પ્યુટર નેનોસેકન્ડમાં અબજો સૂચનાઓ અમલમાં મૂકે છે અને ક્યારેય થાકતું નથી."
                    AppLanguage.ENGLISH -> "Computers execute billions of instructions per second without fatigue or mistakes."
                }
            )
            3 -> VisualCardData(
                Icons.Default.Star,
                Color(0xFFD97706),
                when (language) {
                    AppLanguage.HINDI -> "कंप्यूटर की 5 पीढ़ियां (5 Generations)"
                    AppLanguage.GUJARATI -> "કોમ્પ્યુટરની 5 પેઢીઓ (5 Generations)"
                    AppLanguage.ENGLISH -> "5 Generations of Computers"
                },
                when (language) {
                    AppLanguage.HINDI -> "वैक्यूम ट्यूब (1st) -> ट्रांजिस्टर (2nd) -> IC (3rd) -> VLSI (4th) -> ULSI व AI (5th)।"
                    AppLanguage.GUJARATI -> "વેક્યુમ ટ્યુબ (1st) -> ટ્રાન્ઝિસ્ટર (2nd) -> IC (3rd) -> VLSI (4th) -> ULSI અને AI (5th)."
                    AppLanguage.ENGLISH -> "Vacuum Tubes (1st) -> Transistors (2nd) -> ICs (3rd) -> VLSI (4th) -> ULSI & AI (5th)."
                }
            )
            4 -> VisualCardData(
                Icons.Default.Computer,
                Color(0xFF7C3AED),
                when (language) {
                    AppLanguage.HINDI -> "आकार और क्षमता अनुसार वर्गीकरण"
                    AppLanguage.GUJARATI -> "કદ અને ક્ષમતા મુજબ વર્ગીકરણ"
                    AppLanguage.ENGLISH -> "Classification by Size & Capacity"
                },
                when (language) {
                    AppLanguage.HINDI -> "माइक्रो (PC/लैपटॉप) < मिनी < मेनफ्रेम (सर्वर) < सुपरकंप्यूटर (PARAM)।"
                    AppLanguage.GUJARATI -> "માઈક્રો (PC/લેપટોપ) < મિની < મેઈનફ્રેમ (સર્વર) < સુપરકોમ્પ્યુટર (PARAM)."
                    AppLanguage.ENGLISH -> "Micro (PC/Laptops) < Mini < Mainframe (Enterprise) < Supercomputers (PARAM)."
                }
            )
            5 -> VisualCardData(
                Icons.Default.Memory,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "कंप्यूटर सिस्टम का ब्लॉक आरेख"
                    AppLanguage.GUJARATI -> "કોમ્પ્યુટર સિસ્ટમનો બ્લોક આરેખ"
                    AppLanguage.ENGLISH -> "Computer System Block Diagram"
                },
                when (language) {
                    AppLanguage.HINDI -> "इनपुट यूनिट -> CPU (CU + ALU + Registers) -> आउटपुट यूनिट व सेकेंडरी स्टोरेज।"
                    AppLanguage.GUJARATI -> "ઇનપુટ યુનિટ -> CPU (CU + ALU + Registers) -> આઉટપુટ યુનિટ અને ગૌણ સંગ્રહ."
                    AppLanguage.ENGLISH -> "Input Unit -> CPU (ALU + Control Unit + Registers) -> Output Unit & Storage."
                }
            )
            6 -> VisualCardData(
                Icons.Default.Keyboard,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "प्रमुख इनपुट उपकरण"
                    AppLanguage.GUJARATI -> "મુખ્ય ઇનપુટ સાધનો"
                    AppLanguage.ENGLISH -> "Essential Input Devices"
                },
                when (language) {
                    AppLanguage.HINDI -> "कीबोर्ड, माउस, स्कैनर, OCR, OMR, MICR (बैंक चेक) और बारकोड रीडर।"
                    AppLanguage.GUJARATI -> "કીબોર્ડ, માઉસ, સ્કેનર, OCR, OMR, MICR (બેંક ચેક) અને બારકોડ રીડર."
                    AppLanguage.ENGLISH -> "Keyboard, Mouse, Optical Scanners, OCR, OMR, MICR (Bank Cheques) & BCR."
                }
            )
            7 -> VisualCardData(
                Icons.Default.Computer,
                Color(0xFFDC2626),
                when (language) {
                    AppLanguage.HINDI -> "प्रमुख आउटपुट उपकरण"
                    AppLanguage.GUJARATI -> "મુખ્ય આઉટપુટ સાધનો"
                    AppLanguage.ENGLISH -> "Essential Output Devices"
                },
                when (language) {
                    AppLanguage.HINDI -> "VDU (मॉनिटर), इंकजेट व लेजर प्रिंटर (DPI), प्लॉटर (इंजीनियरिंग ड्राइंग) और स्पीकर।"
                    AppLanguage.GUJARATI -> "VDU (મોનિટર), ઇંકજેટ અને લેસર પ્રિન્ટર (DPI), પ્લોટર અને સ્પીકર."
                    AppLanguage.ENGLISH -> "VDU (Monitors), Inkjet & Laser Printers (DPI), Plotters & Sound Speakers."
                }
            )
            8 -> VisualCardData(
                Icons.Default.Memory,
                Color(0xFF4338CA),
                when (language) {
                    AppLanguage.HINDI -> "CPU आर्किटेक्चर (कंप्यूटर का मस्तिष्क)"
                    AppLanguage.GUJARATI -> "CPU આર્કિટેક્ચર (કોમ્પ્યુટરનું મગજ)"
                    AppLanguage.ENGLISH -> "CPU Architecture (Brain of Computer)"
                },
                when (language) {
                    AppLanguage.HINDI -> "ALU (गणना), CU (सिंक और नियंत्रण), और रजिस्टर्स (अति तीव्र अस्थाई मेमोरी)।"
                    AppLanguage.GUJARATI -> "ALU (ગણતરી), CU (નિયંત્રણ), અને રજિસ્ટર્સ (અતિ ઝડપી મેમરી)."
                    AppLanguage.ENGLISH -> "Arithmetic Logic Unit (ALU), Control Unit (CU) & High-speed Registers."
                }
            )
            9 -> VisualCardData(
                Icons.Default.Storage,
                Color(0xFF0D9488),
                when (language) {
                    AppLanguage.HINDI -> "प्राइमरी मेमोरी: RAM बनाम ROM"
                    AppLanguage.GUJARATI -> "પ્રાથમિક મેમરી: RAM વિરુદ્ધ ROM"
                    AppLanguage.ENGLISH -> "Primary Memory: RAM vs ROM"
                },
                when (language) {
                    AppLanguage.HINDI -> "RAM अस्थिर (Volatile) है; ROM गैर-अस्थिर (Non-volatile BIOS चिप) है।"
                    AppLanguage.GUJARATI -> "RAM અસ્થિર (Volatile) છે; ROM કાયમી (Non-volatile BIOS) છે."
                    AppLanguage.ENGLISH -> "RAM is Volatile (working memory); ROM is Non-Volatile (stores BIOS firmware)."
                }
            )
            10 -> VisualCardData(
                Icons.Default.Storage,
                Color(0xFF2563EB),
                when (language) {
                    AppLanguage.HINDI -> "मेमोरी मापन इकाइयाँ (Storage Units)"
                    AppLanguage.GUJARATI -> "મેમરી માપનના એકમો (Storage Units)"
                    AppLanguage.ENGLISH -> "Memory Measurement Units Hierarchy"
                },
                when (language) {
                    AppLanguage.HINDI -> "1 Byte = 8 Bits, 1 KB = 1024 B, 1 MB = 1024 KB, 1 GB = 1024 MB, 1 TB = 1024 GB।"
                    AppLanguage.GUJARATI -> "1 Byte = 8 Bits, 1 KB = 1024 B, 1 MB = 1024 KB, 1 GB = 1024 MB, 1 TB = 1024 GB."
                    AppLanguage.ENGLISH -> "1 Byte = 8 Bits, 1 KB = 1024 Bytes, 1 MB = 1024 KB, 1 GB = 1024 MB, 1 TB = 1024 GB."
                }
            )
            11 -> VisualCardData(
                Icons.Default.Description,
                Color(0xFF475569),
                when (language) {
                    AppLanguage.HINDI -> "हार्डवेयर और सॉफ्टवेयर का संबंध"
                    AppLanguage.GUJARATI -> "હાર્ડવેર અને સોફ્ટવેરનો સંબંધ"
                    AppLanguage.ENGLISH -> "Hardware & Software Relationship"
                },
                when (language) {
                    AppLanguage.HINDI -> "हार्डवेयर भौतिक संरचना है; सॉफ्टवेयर वह निर्देश हैं जो हार्डवेयर को चलाते हैं।"
                    AppLanguage.GUJARATI -> "હાર્ડવેર ભૌતિક શરીર છે; સોફ્ટવેર એ સૂચનાઓ છે જે તેને ચલાવે છે."
                    AppLanguage.ENGLISH -> "Hardware is physical; Software contains programs and instructions to operate it."
                }
            )
            12 -> VisualCardData(
                Icons.Default.Star,
                Color(0xFFEA580C),
                when (language) {
                    AppLanguage.HINDI -> "सिस्टम सॉफ्टवेयर बनाम एप्लिकेशन सॉफ्टवेयर"
                    AppLanguage.GUJARATI -> "સિસ્ટમ સોફ્ટવેર વિરુદ્ધ એપ્લિકેશન સોફ્ટવેર"
                    AppLanguage.ENGLISH -> "System Software vs Application Software"
                },
                when (language) {
                    AppLanguage.HINDI -> "सिस्टम सॉफ्टवेयर (OS, कंपाइलर) मशीन चलाता है; एप्लिकेशन (MS Office, Tally) कार्य करता है।"
                    AppLanguage.GUJARATI -> "સિસ્ટમ સોફ્ટવેર (OS) મશીન ચલાવે છે; એપ્લિકેશન (MS Office) વપરાશકર્તાનું કામ કરે છે."
                    AppLanguage.ENGLISH -> "System Software (OS, BIOS) manages hardware; Application Software performs user tasks."
                }
            )
            13 -> VisualCardData(
                Icons.Default.CheckCircle,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "ऑपरेटिंग सिस्टम की भूमिका (OS)"
                    AppLanguage.GUJARATI -> "ઓપરેટિંગ સિસ્ટમની ભૂમિકા (OS)"
                    AppLanguage.ENGLISH -> "Role of the Operating System"
                },
                when (language) {
                    AppLanguage.HINDI -> "उपयोगकर्ता और हार्डवेयर के बीच मुख्य पुल; मेमोरी, प्रोसेस और फाइलों का नियंत्रण।"
                    AppLanguage.GUJARATI -> "વપરાશકર્તા અને હાર્ડવેર વચ્ચે મુખ્ય સેતુ; મેમરી, પ્રોસેસ અને ફાઈલ નિયંત્રણ."
                    AppLanguage.ENGLISH -> "Master bridge between user and hardware; manages memory, tasks, files and security."
                }
            )
            else -> VisualCardData(
                Icons.Default.Lightbulb,
                Color(0xFF7C3AED),
                when (language) {
                    AppLanguage.HINDI -> "संख्या प्रणालियाँ और रेडिक्स (Radix)"
                    AppLanguage.GUJARATI -> "સંખ્યા પદ્ધતિઓ અને રેડિક્સ (Radix)"
                    AppLanguage.ENGLISH -> "Number Systems & Base Radix"
                },
                when (language) {
                    AppLanguage.HINDI -> "बाइनरी (Base 2: 0,1), ऑक्टल (Base 8), दशमलव (Base 10), हेक्साडेसिमल (Base 16: 0-F)।"
                    AppLanguage.GUJARATI -> "બાઈનરી (Base 2: 0,1), ઓક્ટલ (Base 8), દશાંશ (Base 10), હેક્ઝાડેસિમલ (Base 16)."
                    AppLanguage.ENGLISH -> "Binary (Base 2), Octal (Base 8), Decimal (Base 10) & Hexadecimal (Base 16)."
                }
            )
        }
    }

    private fun getChapter1Card(topicNumber: Int, language: AppLanguage): VisualCardData {
        return when (topicNumber) {
            1 -> VisualCardData(
                Icons.Default.Security,
                Color(0xFF2563EB),
                when (language) {
                    AppLanguage.HINDI -> "सुरक्षा प्रथम नियम"
                    AppLanguage.GUJARATI -> "સલામતી પ્રથમ નિયમ"
                    AppLanguage.ENGLISH -> "Safety First Principle"
                },
                when (language) {
                    AppLanguage.HINDI -> "खतरों को पहचानें और हमेशा उपयुक्त PPE पहनें।"
                    AppLanguage.GUJARATI -> "જોખમો ઓળખો અને હંમેશા યોગ્ય PPE પહેરો."
                    AppLanguage.ENGLISH -> "Identify workplace hazards and always wear suitable PPE."
                }
            )
            2 -> VisualCardData(
                Icons.Default.ElectricBolt,
                Color(0xFFDC2626),
                when (language) {
                    AppLanguage.HINDI -> "विद्युत सुरक्षा प्रोटोकॉल"
                    AppLanguage.GUJARATI -> "વિદ્યુત સલામતી પ્રોટોકોલ"
                    AppLanguage.ENGLISH -> "Electrical Safety Protocol"
                },
                when (language) {
                    AppLanguage.HINDI -> "3-पिन अर्थिंग अनिवार्य है; कभी भी गीले हाथों से न छुएं।"
                    AppLanguage.GUJARATI -> "3-પિન અર્થિંગ ફરજિયાત છે; ભીના હાથે ક્યારેય ન અડવું."
                    AppLanguage.ENGLISH -> "3-Pin Earthing is mandatory; never touch with wet hands."
                }
            )
            3 -> VisualCardData(
                Icons.Default.Info,
                Color(0xFF0D9488),
                when (language) {
                    AppLanguage.HINDI -> "एर्गोनोमिक पोस्चर गाइड"
                    AppLanguage.GUJARATI -> "અર્ગોનોમિક મુદ્રા માર્ગદર્શિકા"
                    AppLanguage.ENGLISH -> "Ergonomic Posture Guide"
                },
                when (language) {
                    AppLanguage.HINDI -> "मॉनिटर आंखों के स्तर पर और 20-20-20 नियम का पालन करें।"
                    AppLanguage.GUJARATI -> "મોનિટર આંખની સમાંતર અને 20-20-20 નિયમ પાળો."
                    AppLanguage.ENGLISH -> "Monitor at eye level and follow the 20-20-20 rule."
                }
            )
            4 -> VisualCardData(
                Icons.Default.CleaningServices,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "5S कार्यस्थल स्वच्छता"
                    AppLanguage.GUJARATI -> "5S કાર્યસ્થળ સ્વચ્છતા"
                    AppLanguage.ENGLISH -> "5S Workplace Cleanliness"
                },
                when (language) {
                    AppLanguage.HINDI -> "कंप्यूटर के पास कोई भोजन/तरल नहीं; धूल से सुरक्षित रखें।"
                    AppLanguage.GUJARATI -> "કોમ્પ્યુટર પાસે ખાવા-પીવું નહીં; ધૂળથી સુરક્ષિત રાખો."
                    AppLanguage.ENGLISH -> "Zero food/drinks near PCs; keep heatsinks dust-free."
                }
            )
            5 -> VisualCardData(
                Icons.Default.LocalFireDepartment,
                Color(0xFFEA580C),
                when (language) {
                    AppLanguage.HINDI -> "अग्नि सुरक्षा और PASS नियम"
                    AppLanguage.GUJARATI -> "અગ્નિ સલામતી અને PASS નિયમ"
                    AppLanguage.ENGLISH -> "Fire Safety & PASS Rule"
                },
                when (language) {
                    AppLanguage.HINDI -> "इलेक्ट्रिकल आग पर कभी पानी न डालें; CO2 अग्निशामक का प्रयोग करें।"
                    AppLanguage.GUJARATI -> "વીજળીની આગ પર પાણી ન નાખો; CO2 અગ્નિશામક વાપરો."
                    AppLanguage.ENGLISH -> "Never use water on electrical fires; use CO2 extinguishers."
                }
            )
            6 -> VisualCardData(
                Icons.Default.MedicalServices,
                Color(0xFFE11D48),
                when (language) {
                    AppLanguage.HINDI -> "प्राथमिक उपचार निर्देश"
                    AppLanguage.GUJARATI -> "પ્રાથમિક સારવાર માર્ગદર્શિકા"
                    AppLanguage.ENGLISH -> "Emergency First Aid Guide"
                },
                when (language) {
                    AppLanguage.HINDI -> "करंट लगने पर पहले बिजली काटें; 108/112 पर कॉल करें।"
                    AppLanguage.GUJARATI -> "કરંટ લાગે ત્યારે પહેલાં પાવર કાપો; 108/112 પર કૉલ કરો."
                    AppLanguage.ENGLISH -> "Cut power first in electric shocks; call 108/112."
                }
            )
            7 -> VisualCardData(
                Icons.Default.Memory,
                Color(0xFF7C3AED),
                when (language) {
                    AppLanguage.HINDI -> "ESD और हार्डवेयर सुरक्षा"
                    AppLanguage.GUJARATI -> "ESD અને હાર્ડવેર સલામતી"
                    AppLanguage.ENGLISH -> "ESD & Hardware Protection"
                },
                when (language) {
                    AppLanguage.HINDI -> "रैम को केवल किनारों से पकड़ें; एंटीस्टैटिक स्ट्रैप पहनें।"
                    AppLanguage.GUJARATI -> "રેમને માત્ર કિનારીઓથી પકડો; એન્ટિસ્ટેટિક સ્ટ્રેપ પહેરો."
                    AppLanguage.ENGLISH -> "Hold RAM only by edges; wear an ESD wrist strap."
                }
            )
            8 -> VisualCardData(
                Icons.Default.Security,
                Color(0xFF475569),
                when (language) {
                    AppLanguage.HINDI -> "व्यावसायिक लैब अनुशासन"
                    AppLanguage.GUJARATI -> "વ્યાવસાયિક લેબ શિસ્ત"
                    AppLanguage.ENGLISH -> "Professional Lab Conduct"
                },
                when (language) {
                    AppLanguage.HINDI -> "लैब में दौड़ना सख्त मना है; निर्धारित वर्कस्टेशन पर ही बैठें।"
                    AppLanguage.GUJARATI -> "લેબમાં દોડાદોડ સખત મનાઈ છે; સોંપેલ જગ્યાએ જ કામ કરો."
                    AppLanguage.ENGLISH -> "Zero horseplay in aisles; respect assigned workstations."
                }
            )
            9 -> VisualCardData(
                Icons.Default.Recycling,
                Color(0xFF16A34A),
                when (language) {
                    AppLanguage.HINDI -> "ई-कचरा और 3R सिद्धांत"
                    AppLanguage.GUJARATI -> "ઈ-વેસ્ટ અને 3R સિદ્ધાંત"
                    AppLanguage.ENGLISH -> "E-Waste & 3R Principle"
                },
                when (language) {
                    AppLanguage.HINDI -> "Reduce, Reuse, Recycle - प्रमाणित रिसाइकलर को ही दें।"
                    AppLanguage.GUJARATI -> "Reduce, Reuse, Recycle - પ્રમાણિત રિસાયકલરને જ આપો."
                    AppLanguage.ENGLISH -> "Reduce, Reuse, Recycle - hand over to certified recyclers."
                }
            )
            10 -> VisualCardData(
                Icons.Default.CloudDone,
                Color(0xFF0284C7),
                when (language) {
                    AppLanguage.HINDI -> "3-2-1 बैकअप रणनीति"
                    AppLanguage.GUJARATI -> "3-2-1 બેકઅપ પદ્ધતિ"
                    AppLanguage.ENGLISH -> "3-2-1 Backup Strategy"
                },
                when (language) {
                    AppLanguage.HINDI -> "3 प्रतियां, 2 मीडिया, 1 क्लाउड; पेन ड्राइव को हमेशा Eject करें।"
                    AppLanguage.GUJARATI -> "3 નકલ, 2 માધ્યમ, 1 ક્લાઉડ; પેન ડ્રાઈવ હંમેશા Eject કરો."
                    AppLanguage.ENGLISH -> "3 copies, 2 media, 1 offsite cloud copy; safely eject USB."
                }
            )
            11 -> VisualCardData(
                Icons.Default.Security,
                Color(0xFF4338CA),
                when (language) {
                    AppLanguage.HINDI -> "साइबर सुरक्षा और 2FA"
                    AppLanguage.GUJARATI -> "સાયબર સુરક્ષા અને 2FA"
                    AppLanguage.ENGLISH -> "Cyber Security & 2FA"
                },
                when (language) {
                    AppLanguage.HINDI -> "फ़िशिंग लिंक से सावधान रहें; 2FA प्रमाणीकरण सक्रिय करें।"
                    AppLanguage.GUJARATI -> "ફિશિંગ લિંકથી સાવધ રહો; 2FA સિક્યોરિટી ચાલુ કરો."
                    AppLanguage.ENGLISH -> "Beware of phishing scams; activate 2FA authentication."
                }
            )
            else -> VisualCardData(
                Icons.Default.Description,
                Color(0xFF059669),
                when (language) {
                    AppLanguage.HINDI -> "लैब SOP और उचित शटडाउन"
                    AppLanguage.GUJARATI -> "લેબ SOP અને યોગ્ય શટડાઉન"
                    AppLanguage.ENGLISH -> "Lab SOP & Graceful Shutdown"
                },
                when (language) {
                    AppLanguage.HINDI -> "स्टार्ट मेन्यू से शटडाउन करें; कुर्सी को व्यवस्थित रखें।"
                    AppLanguage.GUJARATI -> "સ્ટાર્ટ મેનુથી શટડાઉન કરો; ખુરશી વ્યવસ્થિત ગોઠવો."
                    AppLanguage.ENGLISH -> "Shut down via OS Start Menu; leave workstations tidy."
                }
            )
        }
    }

    private fun getDefaultCard(chapterId: Int, topicNumber: Int, language: AppLanguage): VisualCardData {
        return VisualCardData(
            Icons.Default.School,
            Color(0xFF2563EB),
            when (language) {
                AppLanguage.HINDI -> "पाठ्यक्रम विषय $topicNumber"
                AppLanguage.GUJARATI -> "અભ્યાસક્રમ વિષય $topicNumber"
                AppLanguage.ENGLISH -> "Curriculum Topic $topicNumber"
            },
            when (language) {
                AppLanguage.HINDI -> "आईटीआई कोपा अध्याय $chapterId का मुख्य तकनीकी सिद्धांत और अवधारणा।"
                AppLanguage.GUJARATI -> "ITI COPA પ્રકરણ $chapterId નો મુખ્ય તકનીકી સિદ્ધાંત."
                AppLanguage.ENGLISH -> "Core technical concept and learning objective for ITI COPA Chapter $chapterId."
            }
        )
    }
}
