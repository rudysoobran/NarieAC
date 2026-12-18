package com.example.ir

import com.example.model.AcBrand
import com.example.model.AcCodeSet
import com.example.model.ProtocolFamily
import com.example.model.ScanCandidate

object AcBrandCatalog {

    val brands: List<AcBrand> = listOf(
        AcBrand(
            id = "daikin",
            name = "Daikin",
            region = "Japan • Global",
            tagline = "ARC433 / ARC480 / Urusara / Split",
            aliases = listOf("Daikin Inverter", "ARC433", "ARC480", "ARC417", "Perfera", "Emura"),
            codeSets = listOf(
                AcCodeSet("daikin_arc433", "Daikin ARC433", "Most Daikin split & inverter models", 38000, ProtocolFamily.DAIKIN, 0),
                AcCodeSet("daikin_arc480", "Daikin ARC480 / Emura", "Emura, Perfera & newer 312-bit units", 38000, ProtocolFamily.DAIKIN, 1),
                AcCodeSet("daikin_arc417", "Daikin ARC417 / Classic", "Older non-inverter wall units", 38000, ProtocolFamily.DAIKIN, 2),
                AcCodeSet("daikin_216", "Daikin 216 / Commercial", "Ceiling cassette & ducted VRV models", 38000, ProtocolFamily.DAIKIN, 3)
            )
        ),
        AcBrand(
            id = "lg",
            name = "LG",
            region = "South Korea",
            tagline = "Dual Inverter / Artcool / AKB",
            aliases = listOf("LG Dual Inverter", "Artcool", "Goldstar", "AKB74955602", "ThinQ"),
            codeSets = listOf(
                AcCodeSet("lg_28_a", "LG 28-Bit Inverter", "Dual Inverter & Artcool models", 38000, ProtocolFamily.LG, 0),
                AcCodeSet("lg_28_b", "LG2 AKB74955602", "Modern LG AKB-series remote", 38000, ProtocolFamily.LG, 1),
                AcCodeSet("lg_split", "LG Standard Split", "Classic LG wall-mounted units", 38000, ProtocolFamily.LG, 2),
                AcCodeSet("lg_window", "LG Window / Portable", "Window & portable NEC-compatible AC", 38000, ProtocolFamily.NEC_UNIVERSAL, 1)
            )
        ),
        AcBrand(
            id = "samsung",
            name = "Samsung",
            region = "South Korea",
            tagline = "WindFree / Triangle / Digital Inverter",
            aliases = listOf("WindFree", "AR9500", "Samsung36", "Triangle"),
            codeSets = listOf(
                AcCodeSet("samsung_windfree", "Samsung WindFree", "Modern WindFree & Digital Inverter", 38000, ProtocolFamily.SAMSUNG, 0),
                AcCodeSet("samsung_triangle", "Samsung Triangle AR", "AR-series wall split units", 38000, ProtocolFamily.SAMSUNG, 1),
                AcCodeSet("samsung_36", "Samsung36 Series", "Compact 36-bit Samsung residential AC", 38000, ProtocolFamily.SAMSUNG, 2),
                AcCodeSet("samsung_legacy", "Samsung Legacy", "Older Samsung split & window units", 38000, ProtocolFamily.NEC_UNIVERSAL, 2)
            )
        ),
        AcBrand(
            id = "mitsubishi_electric",
            name = "Mitsubishi Electric",
            region = "Japan",
            tagline = "Mr. Slim / Kirigamine / MSZ",
            aliases = listOf("Mitsubishi", "Mr Slim", "MSZ", "Kirigamine"),
            codeSets = listOf(
                AcCodeSet("mitsu_msz", "MSZ / Kirigamine 144-bit", "Standard Mitsubishi Electric wall split", 38000, ProtocolFamily.MITSUBISHI, 0),
                AcCodeSet("mitsu_112", "Mitsubishi 112-bit", "Compact MSZ-AP / MSZ-HR series", 38000, ProtocolFamily.MITSUBISHI, 1),
                AcCodeSet("mitsu_slim", "Mr. Slim Commercial", "Cassette & ducted commercial units", 38000, ProtocolFamily.MITSUBISHI, 2)
            )
        ),
        AcBrand(
            id = "mitsubishi_heavy",
            name = "Mitsubishi Heavy",
            region = "Japan",
            tagline = "MHI / SRK / MP07A",
            aliases = listOf("MHI", "Mitsubishi Heavy Industries", "SRK", "MP07A"),
            codeSets = listOf(
                AcCodeSet("mhi_152", "MHI 152-bit (SRK)", "Mitsubishi Heavy Industries SRK inverter", 38000, ProtocolFamily.MITSUBISHI, 3),
                AcCodeSet("mhi_88", "MHI 88-bit Standard", "Classic MHI wall-mounted series", 38000, ProtocolFamily.MITSUBISHI, 4)
            )
        ),
        AcBrand(
            id = "panasonic",
            name = "Panasonic",
            region = "Japan",
            tagline = "nanoe-X / Etherea / National",
            aliases = listOf("National", "Etherea", "nanoe", "NKE", "CKP"),
            codeSets = listOf(
                AcCodeSet("pana_nke", "Panasonic Kaseikyo (NKE)", "Standard inverter & nanoe-X units", 36700, ProtocolFamily.PANASONIC, 0),
                AcCodeSet("pana_ckp", "Panasonic CKP 38kHz", "Alternate carrier for CKP/older units", 38000, ProtocolFamily.PANASONIC, 1),
                AcCodeSet("pana_econavi", "Panasonic EcoNavi", "EcoNavi sensor & Etherea series", 36700, ProtocolFamily.PANASONIC, 2),
                AcCodeSet("pana_ac32", "Panasonic / National AC32", "Legacy 32-bit National/Panasonic AC", 38000, ProtocolFamily.NEC_UNIVERSAL, 3)
            )
        ),
        AcBrand(
            id = "midea",
            name = "Midea",
            region = "Global OEM",
            tagline = "All Easy / Breezeless / RG57",
            aliases = listOf("RG57", "Breezeless", "Xtreme Save", "MST"),
            codeSets = listOf(
                AcCodeSet("midea_48_a", "Midea 48-Bit (RG57)", "Most Midea split & inverter units", 38000, ProtocolFamily.MIDEA, 0),
                AcCodeSet("midea_48_b", "Midea Breezeless", "Breezeless & Xtreme Save series", 38000, ProtocolFamily.MIDEA, 1),
                AcCodeSet("midea_coolix", "Midea Coolix Chassis", "Older Midea & OEM Coolix units", 38000, ProtocolFamily.COOLIX, 0)
            )
        ),
        AcBrand(
            id = "gree",
            name = "Gree",
            region = "Global OEM",
            tagline = "YAN1F / YAW1F / YAP1F / U-Crown",
            aliases = listOf("YAN1F", "YAW1F", "YAP1F", "YBOFB", "YX1FSF", "GWH", "Tosot"),
            codeSets = listOf(
                AcCodeSet("gree_yan", "Gree YAN1F / Standard", "Most Gree & Tosot split units", 38000, ProtocolFamily.GREE, 0),
                AcCodeSet("gree_yap", "Gree YAP1F / U-Crown", "U-Crown & Wi-Fi smart models", 38000, ProtocolFamily.GREE, 1),
                AcCodeSet("gree_yaw", "Gree YAW1F / YBOFB", "Lomo, Fairy & Bora series", 38000, ProtocolFamily.GREE, 2),
                AcCodeSet("gree_kelvin", "Gree Kelvinator-Alt", "Alternate Gree/YALIF OEM frame", 38000, ProtocolFamily.KELVINATOR, 0)
            )
        ),
        AcBrand(
            id = "carrier",
            name = "Carrier",
            region = "USA • Global",
            tagline = "CarrierAc64 / Carrier40 / Infinity",
            aliases = listOf("Bryant", "Payne", "Tempstar", "DuraCool", "Carrier40"),
            codeSets = listOf(
                AcCodeSet("carrier_ac64", "Carrier AC64", "Modern Carrier 64-bit inverter splits", 38000, ProtocolFamily.CARRIER_AC64, 0),
                AcCodeSet("carrier_40", "Carrier40 / Midea OEM", "Carrier ductless mini-split (Midea)", 38000, ProtocolFamily.MIDEA, 0),
                AcCodeSet("carrier_coolix", "Carrier Coolix", "Carrier XPower & Coolix series", 38000, ProtocolFamily.COOLIX, 1),
                AcCodeSet("carrier_nec", "Carrier Classic NEC", "Legacy Carrier residential units", 38000, ProtocolFamily.NEC_UNIVERSAL, 4)
            )
        ),
        AcBrand(
            id = "toshiba",
            name = "Toshiba",
            region = "Japan",
            tagline = "Shorai / Seiya / Mirai / RAS",
            aliases = listOf("Toshiba Carrier", "Shorai", "Seiya", "Mirai", "RAS"),
            codeSets = listOf(
                AcCodeSet("toshiba_72_a", "Toshiba 72-bit (Type A)", "Shorai, Seiya & Mirai split units", 38000, ProtocolFamily.TOSHIBA_AC, 0),
                AcCodeSet("toshiba_72_b", "Toshiba 72-bit (Type B)", "Alternate Toshiba RAS remote", 38000, ProtocolFamily.TOSHIBA_AC, 1),
                AcCodeSet("toshiba_midea", "Toshiba Carrier OEM", "Toshiba-Carrier Midea chassis", 38000, ProtocolFamily.MIDEA, 1)
            )
        ),
        AcBrand(
            id = "haier",
            name = "Haier",
            region = "Global",
            tagline = "Tundra / Flexis / YRW02 / HSU",
            aliases = listOf("YRW02", "HSU", "Tundra", "Flexis", "Dawn"),
            codeSets = listOf(
                AcCodeSet("haier_104", "Haier 104-bit (HSU)", "Standard Haier HSU & Tundra splits", 38000, ProtocolFamily.HAIER, 0),
                AcCodeSet("haier_yrw02", "Haier YRW02 / 176-bit", "Flexis, Dawn & newer YRW02 remotes", 38000, ProtocolFamily.HAIER, 1),
                AcCodeSet("haier_160", "Haier 160-bit", "Commercial & Pearl inverter series", 38000, ProtocolFamily.HAIER, 2)
            )
        ),
        AcBrand(
            id = "fujitsu",
            name = "Fujitsu",
            region = "Japan",
            tagline = "Halcyon / General / AR-RAH / AR-RCE",
            aliases = listOf("General", "Fuji Electric", "Halcyon", "Airstage", "AR-RCE1J"),
            codeSets = listOf(
                AcCodeSet("fujitsu_rah", "Fujitsu AR-RAH / Halcyon", "Standard Fujitsu General split systems", 38000, ProtocolFamily.FUJITSU, 0),
                AcCodeSet("fujitsu_rce", "Fujitsu AR-RCE1J", "Newer Halcyon & General wall units", 38000, ProtocolFamily.FUJITSU, 1),
                AcCodeSet("fujitsu_jw2", "Fujitsu AR-JW2 / RY", "Compact & ceiling cassette units", 38000, ProtocolFamily.FUJITSU, 2)
            )
        ),
        AcBrand(
            id = "hitachi",
            name = "Hitachi",
            region = "Japan",
            tagline = "FrostWash / airHome / Shirokuma",
            aliases = listOf("Johnson Controls", "Shirokuma", "airHome", "RAR"),
            codeSets = listOf(
                AcCodeSet("hitachi_rar", "Hitachi RAR Standard", "RAR-3U / RAR-5E series", 38000, ProtocolFamily.HITACHI, 0),
                AcCodeSet("hitachi_frost", "Hitachi FrostWash 344", "FrostWash & airHome inverter series", 38000, ProtocolFamily.HITACHI, 1)
            )
        ),
        AcBrand(
            id = "sharp",
            name = "Sharp",
            region = "Japan",
            tagline = "Plasmacluster / J-Tech / A903",
            aliases = listOf("Plasmacluster", "J-Tech", "CRMC", "A903"),
            codeSets = listOf(
                AcCodeSet("sharp_crmc", "Sharp Plasmacluster", "CRMC-A series standard remote", 38000, ProtocolFamily.SHARP, 0),
                AcCodeSet("sharp_a903", "Sharp J-Tech (A903)", "Newer J-Tech & A903 inverter series", 38000, ProtocolFamily.SHARP, 1)
            )
        ),
        AcBrand(
            id = "hisense",
            name = "Hisense",
            region = "Global",
            tagline = "Silentium / Kelon168 / Energy Pro",
            aliases = listOf("Kelon", "Kelon168", "Gorenje", "Ronshen"),
            codeSets = listOf(
                AcCodeSet("hisense_kelon", "Hisense / Kelon168", "Most Hisense & Kelon split units", 38000, ProtocolFamily.GREE, 1),
                AcCodeSet("hisense_whirl", "Hisense Alt (6th Sense)", "Alternate Whirlpool-compatible frames", 38000, ProtocolFamily.WHIRLPOOL, 1),
                AcCodeSet("hisense_coolix", "Hisense Portable (Coolix)", "Portable & window Hisense AC", 38000, ProtocolFamily.COOLIX, 2)
            )
        ),
        AcBrand(
            id = "tcl",
            name = "TCL",
            region = "Global",
            tagline = "FreshIN / GentleCool / TAC",
            aliases = listOf("TAC", "FreshIN", "GentleCool", "GYKQ"),
            codeSets = listOf(
                AcCodeSet("tcl_112", "TCL 96/112-bit Split", "GYKQ / TAC / GentleCool series", 38000, ProtocolFamily.GREE, 0),
                AcCodeSet("tcl_midea", "TCL Portable / Window", "Midea/Coolix OEM series", 38000, ProtocolFamily.MIDEA, 0)
            )
        ),
        AcBrand(
            id = "whirlpool",
            name = "Whirlpool",
            region = "USA • Global",
            tagline = "6th Sense / DG11J1 / SupremeCool",
            aliases = listOf("Maytag", "Amana", "Bauknecht", "Indesit", "DG11J1"),
            codeSets = listOf(
                AcCodeSet("whirl_6th", "Whirlpool 6th Sense", "DG11J1 / 6th Sense split AC", 38000, ProtocolFamily.WHIRLPOOL, 0),
                AcCodeSet("whirl_coolix", "Whirlpool Coolix OEM", "Portable & ductless OEM units", 38000, ProtocolFamily.COOLIX, 0),
                AcCodeSet("whirl_win", "Whirlpool Window", "Standard NEC window units", 38000, ProtocolFamily.NEC_UNIVERSAL, 0)
            )
        ),
        AcBrand(
            id = "bosch",
            name = "Bosch",
            region = "Europe • Global",
            tagline = "Climate 3000i / 5000i / 6000i",
            aliases = listOf("CL3000i", "Climate 3000i", "Buderus", "Junkers"),
            codeSets = listOf(
                AcCodeSet("bosch_144", "Bosch 144-bit (CL3000i)", "Climate 3000i / 5000i split units", 38000, ProtocolFamily.BOSCH_144, 0),
                AcCodeSet("bosch_coolix", "Bosch Coolix OEM", "Coolix-compatible Bosch units", 38000, ProtocolFamily.COOLIX, 1)
            )
        ),
        AcBrand(
            id = "electrolux",
            name = "Electrolux",
            region = "Sweden • Global",
            tagline = "Well Q / PureProtect / Coolix",
            aliases = listOf("AEG", "Zanussi", "Electrolux Portable"),
            codeSets = listOf(
                AcCodeSet("electrolux_coolix", "Electrolux Coolix", "Standard Electrolux/AEG splits", 38000, ProtocolFamily.COOLIX, 0),
                AcCodeSet("electrolux_kelvin", "Electrolux Kelvinator", "Kelvinator-shared split chassis", 38000, ProtocolFamily.KELVINATOR, 0),
                AcCodeSet("electrolux_midea", "Electrolux Midea OEM", "Newer Midea-OEM inverter series", 38000, ProtocolFamily.MIDEA, 0)
            )
        ),
        AcBrand(
            id = "kelvinator",
            name = "Kelvinator",
            region = "Australia • Global",
            tagline = "YALIF / Inverter Split & Window",
            aliases = listOf("YALIF", "Kelvinator Split"),
            codeSets = listOf(
                AcCodeSet("kelvinator_yalif", "Kelvinator YALIF", "Standard 128-bit Kelvinator split", 38000, ProtocolFamily.KELVINATOR, 0),
                AcCodeSet("kelvinator_coolix", "Kelvinator Coolix", "Compact & window Kelvinator units", 38000, ProtocolFamily.COOLIX, 2)
            )
        ),
        AcBrand(
            id = "airton",
            name = "Airton",
            region = "France • Europe",
            tagline = "ReadyClim / RD1A1 Inverter",
            aliases = listOf("RD1A1", "ReadyClim"),
            codeSets = listOf(
                AcCodeSet("airton_rd1a1", "Airton RD1A1", "Standard Airton ReadyClim splits", 38000, ProtocolFamily.COOLIX, 1),
                AcCodeSet("airton_gree", "Airton Gree-OEM", "Alternate Airton Gree-chassis", 38000, ProtocolFamily.GREE, 0)
            )
        ),
        AcBrand(
            id = "airwell",
            name = "Airwell",
            region = "France • Global",
            tagline = "RC04 / RC08W / Electra",
            aliases = listOf("RC04", "RC08W", "Emailia"),
            codeSets = listOf(
                AcCodeSet("airwell_rc", "Airwell RC04 / RC08W", "Standard Airwell Electra protocol", 38000, ProtocolFamily.ELECTRA_AC, 0),
                AcCodeSet("airwell_coolix", "Airwell Coolix OEM", "Coolix-compatible Airwell units", 38000, ProtocolFamily.COOLIX, 2)
            )
        ),
        AcBrand(
            id = "amcor",
            name = "Amcor",
            region = "Europe • USA",
            tagline = "Portable & Wall Split Series",
            aliases = listOf("Goodweather", "Amcor Portable"),
            codeSets = listOf(
                AcCodeSet("amcor_64", "Amcor 64-bit", "Standard Amcor portable/split AC", 38000, ProtocolFamily.AMCOR, 0)
            )
        ),
        AcBrand(
            id = "argo",
            name = "Argo",
            region = "Italy • Europe",
            tagline = "Ulisse 13 DCI / Relax / Milo",
            aliases = listOf("Ulisse", "Technibel", "Clima Butler", "Remko"),
            codeSets = listOf(
                AcCodeSet("argo_ulisse", "Argo Ulisse 96-bit", "Argo Ulisse, Technibel & Remko", 38000, ProtocolFamily.ARGO, 0),
                AcCodeSet("argo_coolix", "Argo Portable OEM", "Coolix-compatible portable AC", 38000, ProtocolFamily.COOLIX, 0)
            )
        ),
        AcBrand(
            id = "aux",
            name = "AUX",
            region = "Global OEM",
            tagline = "Freedom / J-Smart / YKR",
            aliases = listOf("YKR", "AUX Freedom", "AlpicAir", "Sinclair"),
            codeSets = listOf(
                AcCodeSet("aux_electra", "AUX Standard (Electra)", "Most AUX & YKR split units", 38000, ProtocolFamily.ELECTRA_AC, 1),
                AcCodeSet("aux_gree", "AUX Gree-OEM", "Gree-compatible AUX chassis", 38000, ProtocolFamily.GREE, 1)
            )
        ),
        AcBrand(
            id = "beko",
            name = "Beko",
            region = "Turkey • Europe",
            tagline = "ProSmart Inverter / Coolix",
            aliases = listOf("Arcelik", "Blomberg", "Grundig"),
            codeSets = listOf(
                AcCodeSet("beko_coolix", "Beko Coolix", "Standard Beko / Arcelik splits", 38000, ProtocolFamily.COOLIX, 0),
                AcCodeSet("beko_vestel", "Beko Vestel-OEM", "Vestel-compatible Beko units", 38000, ProtocolFamily.VESTEL_AC, 0)
            )
        ),
        AcBrand(
            id = "bluestar",
            name = "Blue Star",
            region = "India • Middle East",
            tagline = "Precision Cooling / Inverter",
            aliases = listOf("BlueStar", "5-in-1 Convertible"),
            codeSets = listOf(
                AcCodeSet("bluestar_whirl", "Blue Star Standard", "Standard Indian & Gulf split units", 38000, ProtocolFamily.WHIRLPOOL, 0),
                AcCodeSet("bluestar_midea", "Blue Star Midea-OEM", "Inverter Midea chassis", 38000, ProtocolFamily.MIDEA, 0)
            )
        ),
        AcBrand(
            id = "chigo",
            name = "Chigo",
            region = "Global OEM",
            tagline = "ZH/JT / Inverter Split",
            aliases = listOf("ZH/JT", "Chigo OEM"),
            codeSets = listOf(
                AcCodeSet("chigo_kelvin", "Chigo Standard", "Kelvinator/Gree compatible Chigo", 38000, ProtocolFamily.KELVINATOR, 1),
                AcCodeSet("chigo_coolix", "Chigo Coolix", "Coolix-compatible Chigo series", 38000, ProtocolFamily.COOLIX, 2)
            )
        ),
        AcBrand(
            id = "comfee",
            name = "Comfee / MrCool",
            region = "USA • Europe",
            tagline = "DIY Mini-Split / Portable",
            aliases = listOf("Comfee", "MrCool", "DIY", "Arctic King"),
            codeSets = listOf(
                AcCodeSet("comfee_midea", "Comfee / MrCool (Midea)", "Midea RG57 / DIY mini-splits", 38000, ProtocolFamily.MIDEA, 0),
                AcCodeSet("comfee_coolix", "Comfee Portable", "Coolix-48 portable & window", 38000, ProtocolFamily.COOLIX, 0)
            )
        ),
        AcBrand(
            id = "cooper_hunter",
            name = "Cooper & Hunter",
            region = "USA • Europe",
            tagline = "Sophia / Mia / Hyper Heat",
            aliases = listOf("C&H", "Cooper Hunter", "Olivia", "Mia"),
            codeSets = listOf(
                AcCodeSet("ch_gree_yaw", "C&H Gree YAW1F", "Sophia, Mia & Hyper Heat splits", 38000, ProtocolFamily.GREE, 2),
                AcCodeSet("ch_gree_yan", "C&H Gree YAN1F", "Standard Gree-OEM C&H units", 38000, ProtocolFamily.GREE, 0),
                AcCodeSet("ch_midea", "C&H Midea-OEM", "Oliva & newer Midea chassis", 38000, ProtocolFamily.MIDEA, 0)
            )
        ),
        AcBrand(
            id = "corona",
            name = "Corona",
            region = "Japan",
            tagline = "ReLaLa / Window & Split",
            aliases = listOf("Corona Japan", "ReLaLa"),
            codeSets = listOf(
                AcCodeSet("corona_72", "Corona / Sanyo 72-bit", "Standard Japanese Corona AC", 38000, ProtocolFamily.SANYO_AC, 1)
            )
        ),
        AcBrand(
            id = "danby",
            name = "Danby",
            region = "North America",
            tagline = "Window / Portable / Silencer",
            aliases = listOf("Danby Portable", "Danby Window"),
            codeSets = listOf(
                AcCodeSet("danby_midea", "Danby Midea-OEM", "Standard Danby portable/window", 38000, ProtocolFamily.MIDEA, 0),
                AcCodeSet("danby_coolix", "Danby Coolix", "Older Danby portable series", 38000, ProtocolFamily.COOLIX, 1)
            )
        ),
        AcBrand(
            id = "delonghi",
            name = "De'Longhi",
            region = "Italy • Global",
            tagline = "Pinguino Portable AC",
            aliases = listOf("Delonghi", "Pinguino", "PAC"),
            codeSets = listOf(
                AcCodeSet("delonghi_64", "De'Longhi Pinguino 64", "Standard Pinguino PAC portable AC", 38000, ProtocolFamily.DELONGHI_AC, 0),
                AcCodeSet("delonghi_whirl", "De'Longhi Alt", "Alternate Whirlpool-OEM PAC", 38000, ProtocolFamily.WHIRLPOOL, 1)
            )
        ),
        AcBrand(
            id = "electra",
            name = "Electra",
            region = "Israel • Europe",
            tagline = "Classic / Inverter / Airwell",
            aliases = listOf("Tadiran", "Elco", "Electra RC"),
            codeSets = listOf(
                AcCodeSet("electra_104", "Electra 104-bit", "Standard Electra & Tadiran units", 38000, ProtocolFamily.ELECTRA_AC, 0),
                AcCodeSet("electra_gree", "Electra Gree-OEM", "Newer Gree-based Electra splits", 38000, ProtocolFamily.GREE, 0)
            )
        ),
        AcBrand(
            id = "frigidaire",
            name = "Frigidaire",
            region = "USA • Canada",
            tagline = "Gallery / Cool Connect / Window",
            aliases = listOf("Electrolux USA", "Cool Connect", "White-Westinghouse"),
            codeSets = listOf(
                AcCodeSet("frigidaire_midea", "Frigidaire Midea-OEM", "Modern Frigidaire window & splits", 38000, ProtocolFamily.MIDEA, 0),
                AcCodeSet("frigidaire_coolix", "Frigidaire Coolix", "Gallery & Cool Connect series", 38000, ProtocolFamily.COOLIX, 0),
                AcCodeSet("frigidaire_nec", "Frigidaire Classic", "Legacy NEC window units", 38000, ProtocolFamily.NEC_UNIVERSAL, 5)
            )
        ),
        AcBrand(
            id = "ge",
            name = "GE Appliances",
            region = "USA",
            tagline = "ClearView / Profile / Window & Split",
            aliases = listOf("GE", "Hotpoint", "Haier USA"),
            codeSets = listOf(
                AcCodeSet("ge_haier", "GE Haier-OEM", "Modern GE Profile & mini-splits", 38000, ProtocolFamily.HAIER, 0),
                AcCodeSet("ge_midea", "GE Midea-OEM", "GE window & portable series", 38000, ProtocolFamily.MIDEA, 0),
                AcCodeSet("ge_nec", "GE Classic Window", "Older GE window AC units", 38000, ProtocolFamily.NEC_UNIVERSAL, 6)
            )
        ),
        AcBrand(
            id = "goodweather",
            name = "Goodweather",
            region = "Asia • Global",
            tagline = "Wall Split & Cassette",
            aliases = listOf("Goodweather AC"),
            codeSets = listOf(
                AcCodeSet("goodweather_64", "Goodweather Standard", "Amcor/Goodweather 64-bit", 38000, ProtocolFamily.AMCOR, 1)
            )
        ),
        AcBrand(
            id = "kenmore",
            name = "Kenmore",
            region = "USA",
            tagline = "Elite / Window & Portable",
            aliases = listOf("Sears", "Kenmore Elite"),
            codeSets = listOf(
                AcCodeSet("kenmore_lg", "Kenmore LG-OEM", "LG-built Kenmore window/split", 38000, ProtocolFamily.LG, 2),
                AcCodeSet("kenmore_midea", "Kenmore Midea-OEM", "Midea-built Kenmore portable", 38000, ProtocolFamily.MIDEA, 0)
            )
        ),
        AcBrand(
            id = "lennox",
            name = "Lennox",
            region = "USA • Global",
            tagline = "Mini-Split & Ductless Heat Pump",
            aliases = listOf("Allied", "Ducane"),
            codeSets = listOf(
                AcCodeSet("lennox_coolix", "Lennox Coolix", "Lennox ductless mini-splits", 38000, ProtocolFamily.COOLIX, 0),
                AcCodeSet("lennox_midea", "Lennox Midea-OEM", "Midea-built Lennox heat pumps", 38000, ProtocolFamily.MIDEA, 1)
            )
        ),
        AcBrand(
            id = "mirage",
            name = "Mirage",
            region = "Mexico • Latin America",
            tagline = "Magnum / X32 / Life12",
            aliases = listOf("Magnum", "Life12", "X32", "Mabe"),
            codeSets = listOf(
                AcCodeSet("mirage_120", "Mirage 120-bit", "Magnum, X32 & Life12 inverter units", 38000, ProtocolFamily.MIRAGE, 0),
                AcCodeSet("mirage_midea", "Mirage Midea-OEM", "Midea-chassis Mirage splits", 38000, ProtocolFamily.MIDEA, 0),
                AcCodeSet("mirage_gree", "Mirage Gree-OEM", "Gree-chassis Mirage splits", 38000, ProtocolFamily.GREE, 0)
            )
        ),
        AcBrand(
            id = "neoclima",
            name = "Neoclima",
            region = "Europe",
            tagline = "Alaska / Therminator",
            aliases = listOf("Therminator", "Ecoclim"),
            codeSets = listOf(
                AcCodeSet("neoclima_coolix", "Neoclima Standard", "Coolix-compatible Neoclima splits", 38000, ProtocolFamily.COOLIX, 1),
                AcCodeSet("neoclima_gree", "Neoclima Gree-OEM", "Gree-chassis Neoclima units", 38000, ProtocolFamily.GREE, 0)
            )
        ),
        AcBrand(
            id = "pioneer",
            name = "Pioneer / Senville",
            region = "USA • Canada",
            tagline = "Diamante / Aura / Leto Mini-Split",
            aliases = listOf("Pioneer", "Senville", "Diamante", "Aura", "Leto", "Della"),
            codeSets = listOf(
                AcCodeSet("pioneer_midea", "Pioneer / Senville (Midea)", "Diamante, Aura & Leto mini-splits", 38000, ProtocolFamily.MIDEA, 0),
                AcCodeSet("pioneer_coolix", "Pioneer Coolix", "Older Pioneer/Senville series", 38000, ProtocolFamily.COOLIX, 0)
            )
        ),
        AcBrand(
            id = "sanyo",
            name = "Sanyo",
            region = "Japan",
            tagline = "Sap / Shiki Sai / Eco-i",
            aliases = listOf("Sanyo Japan", "Zepeal"),
            codeSets = listOf(
                AcCodeSet("sanyo_72", "Sanyo 72-bit", "Classic Sanyo & Zepeal splits", 38000, ProtocolFamily.SANYO_AC, 0),
                AcCodeSet("sanyo_pana", "Sanyo Panasonic-OEM", "Newer Panasonic-built Sanyo units", 36700, ProtocolFamily.PANASONIC, 0)
            )
        ),
        AcBrand(
            id = "trotec",
            name = "Trotec",
            region = "Germany • Europe",
            tagline = "PAC Portable / Eurom",
            aliases = listOf("Eurom", "Duux", "Trotec PAC"),
            codeSets = listOf(
                AcCodeSet("trotec_72", "Trotec / Eurom 72-bit", "PAC-series portable AC", 38000, ProtocolFamily.TROTEC, 0),
                AcCodeSet("trotec_electra", "Trotec Electra-OEM", "Alternate portable Trotec chassis", 38000, ProtocolFamily.ELECTRA_AC, 0)
            )
        ),
        AcBrand(
            id = "vestel",
            name = "Vestel",
            region = "Turkey • Europe",
            tagline = "Flora / Bio / Finlux",
            aliases = listOf("Finlux", "Seg", "Regal", "Teco"),
            codeSets = listOf(
                AcCodeSet("vestel_56", "Vestel 56-bit", "Standard Vestel, Finlux & Teco splits", 38000, ProtocolFamily.VESTEL_AC, 0),
                AcCodeSet("vestel_coolix", "Vestel Coolix-OEM", "Coolix-compatible Vestel models", 38000, ProtocolFamily.COOLIX, 1)
            )
        ),
        AcBrand(
            id = "voltas",
            name = "Voltas / Lloyd",
            region = "India • Middle East",
            tagline = "Maha Adjustable / Godrej / IFB",
            aliases = listOf("Voltas", "Lloyd", "Godrej", "IFB", "Onida", "Videocon"),
            codeSets = listOf(
                AcCodeSet("voltas_whirl", "Voltas / Lloyd Standard", "Standard Indian inverter splits", 38000, ProtocolFamily.WHIRLPOOL, 0),
                AcCodeSet("voltas_midea", "Voltas Midea-OEM", "Midea-chassis Voltas & Godrej", 38000, ProtocolFamily.MIDEA, 0),
                AcCodeSet("voltas_gree", "Voltas Gree-OEM", "Gree-chassis Lloyd & IFB units", 38000, ProtocolFamily.GREE, 0)
            )
        ),
        AcBrand(
            id = "york",
            name = "York / Trane",
            region = "USA • Commercial",
            tagline = "York / Trane / Rheem / Ruud",
            aliases = listOf("York", "Trane", "Rheem", "Ruud", "Johnson Controls"),
            codeSets = listOf(
                AcCodeSet("york_nec", "York / Trane Universal", "Standard NEC-AC commercial/split", 38000, ProtocolFamily.NEC_UNIVERSAL, 0),
                AcCodeSet("york_coolix", "York Coolix-OEM", "York ductless inverter splits", 38000, ProtocolFamily.COOLIX, 0),
                AcCodeSet("york_gree", "York Gree-OEM", "Gree-chassis York & Trane splits", 38000, ProtocolFamily.GREE, 0)
            )
        )
    )

    val allScanCandidates: List<ScanCandidate> by lazy {
        var idx = 0
        brands.flatMap { brand ->
            brand.codeSets.map { codeSet ->
                ScanCandidate(brand = brand, codeSet = codeSet, globalIndex = idx++)
            }
        }
    }

    fun scanCandidatesFor(brandId: String?): List<ScanCandidate> {
        if (brandId == null) return allScanCandidates
        val brand = findBrand(brandId)
        return brand.codeSets.mapIndexed { idx, codeSet ->
            ScanCandidate(brand = brand, codeSet = codeSet, globalIndex = idx)
        }
    }

    fun findBrand(brandId: String): AcBrand =
        brands.find { it.id == brandId } ?: brands.first()

    fun findCodeSet(brandId: String, codeSetId: String): AcCodeSet {
        val brand = findBrand(brandId)
        return brand.codeSets.find { it.id == codeSetId } ?: brand.codeSets.first()
    }
}
