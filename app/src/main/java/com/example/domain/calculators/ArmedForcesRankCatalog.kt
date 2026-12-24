package com.example.domain.calculators

import com.example.model.ArmedForcesRank
import com.example.model.ForceType
import com.example.model.RankCategory

object ArmedForcesRankCatalog {

    val allRanks: List<ArmedForcesRank> = listOf(
        // Defence Forces - JCOs and Other Ranks (ORs)
        ArmedForcesRank(
            id = "sepoy",
            title = "Sepoy / Rifleman / Sowar / Seaman / Aircraftman",
            category = RankCategory.DEFENCE_JCO_OR,
            payLevel = "Level 3",
            payMatrixRange = "₹21,700 - ₹69,100",
            defaultBasicPay = 38500.0,
            standardMsp = 5200.0,
            typicalServiceYears = 17,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "naik",
            title = "Naik / Lance Dafadar / Leading Seaman / Corporal",
            category = RankCategory.DEFENCE_JCO_OR,
            payLevel = "Level 4",
            payMatrixRange = "₹25,500 - ₹81,100",
            defaultBasicPay = 46000.0,
            standardMsp = 5200.0,
            typicalServiceYears = 22,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "havildar",
            title = "Havildar / Dafadar / Petty Officer / Sergeant",
            category = RankCategory.DEFENCE_JCO_OR,
            payLevel = "Level 5",
            payMatrixRange = "₹29,200 - ₹92,300",
            defaultBasicPay = 54000.0,
            standardMsp = 5200.0,
            typicalServiceYears = 24,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "naib_subedar",
            title = "Naib Subedar / Chief Petty Officer / JWO",
            category = RankCategory.DEFENCE_JCO_OR,
            payLevel = "Level 6",
            payMatrixRange = "₹35,400 - ₹1,12,400",
            defaultBasicPay = 68000.0,
            standardMsp = 5200.0,
            typicalServiceYears = 26,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "subedar",
            title = "Subedar / Master Chief PO-II / Warrant Officer",
            category = RankCategory.DEFENCE_JCO_OR,
            payLevel = "Level 7",
            payMatrixRange = "₹44,900 - ₹1,42,400",
            defaultBasicPay = 84000.0,
            standardMsp = 5200.0,
            typicalServiceYears = 28,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "subedar_major",
            title = "Subedar Major / Master Chief PO-I / Master WO",
            category = RankCategory.DEFENCE_JCO_OR,
            payLevel = "Level 8",
            payMatrixRange = "₹47,600 - ₹1,51,100",
            defaultBasicPay = 96000.0,
            standardMsp = 5200.0,
            typicalServiceYears = 32,
            maxCommutationPercent = 50.0
        ),

        // Defence Forces - Commissioned Officers
        ArmedForcesRank(
            id = "lieutenant",
            title = "Lieutenant / Sub Lieutenant / Flying Officer",
            category = RankCategory.DEFENCE_OFFICER,
            payLevel = "Level 10",
            payMatrixRange = "₹56,100 - ₹1,77,500",
            defaultBasicPay = 95000.0,
            standardMsp = 15500.0,
            typicalServiceYears = 20,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "captain",
            title = "Captain / Lieutenant (Navy) / Flight Lieutenant",
            category = RankCategory.DEFENCE_OFFICER,
            payLevel = "Level 10B",
            payMatrixRange = "₹61,300 - ₹1,93,900",
            defaultBasicPay = 118000.0,
            standardMsp = 15500.0,
            typicalServiceYears = 20,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "major",
            title = "Major / Lt Commander / Squadron Leader",
            category = RankCategory.DEFENCE_OFFICER,
            payLevel = "Level 12",
            payMatrixRange = "₹78,800 - ₹2,09,200",
            defaultBasicPay = 145000.0,
            standardMsp = 15500.0,
            typicalServiceYears = 22,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "lt_colonel",
            title = "Lt Colonel / Commander / Wing Commander",
            category = RankCategory.DEFENCE_OFFICER,
            payLevel = "Level 12A",
            payMatrixRange = "₹1,21,200 - ₹2,12,400",
            defaultBasicPay = 178000.0,
            standardMsp = 15500.0,
            typicalServiceYears = 26,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "colonel",
            title = "Colonel / Captain (Navy) / Group Captain",
            category = RankCategory.DEFENCE_OFFICER,
            payLevel = "Level 13",
            payMatrixRange = "₹1,30,600 - ₹2,15,900",
            defaultBasicPay = 198000.0,
            standardMsp = 15500.0,
            typicalServiceYears = 30,
            maxCommutationPercent = 50.0
        ),
        ArmedForcesRank(
            id = "brigadier",
            title = "Brigadier / Commodore / Air Commodore",
            category = RankCategory.DEFENCE_OFFICER,
            payLevel = "Level 13A",
            payMatrixRange = "₹1,39,600 - ₹2,17,600",
            defaultBasicPay = 211000.0,
            standardMsp = 15500.0,
            typicalServiceYears = 34,
            maxCommutationPercent = 50.0
        ),

        // CAPF & Paramilitary / Police Ranks
        ArmedForcesRank(
            id = "capf_constable",
            title = "Constable / GD (CRPF/BSF/CISF/ITBP/SSB)",
            category = RankCategory.CAPF_SUBORDINATE,
            payLevel = "Level 3",
            payMatrixRange = "₹21,700 - ₹69,100",
            defaultBasicPay = 37000.0,
            standardMsp = 0.0,
            typicalServiceYears = 30,
            maxCommutationPercent = 40.0
        ),
        ArmedForcesRank(
            id = "capf_head_constable",
            title = "Head Constable (HC / GD)",
            category = RankCategory.CAPF_SUBORDINATE,
            payLevel = "Level 4",
            payMatrixRange = "₹25,500 - ₹81,100",
            defaultBasicPay = 45000.0,
            standardMsp = 0.0,
            typicalServiceYears = 32,
            maxCommutationPercent = 40.0
        ),
        ArmedForcesRank(
            id = "capf_asi",
            title = "Assistant Sub Inspector (ASI)",
            category = RankCategory.CAPF_SUBORDINATE,
            payLevel = "Level 5",
            payMatrixRange = "₹29,200 - ₹92,300",
            defaultBasicPay = 53000.0,
            standardMsp = 0.0,
            typicalServiceYears = 32,
            maxCommutationPercent = 40.0
        ),
        ArmedForcesRank(
            id = "capf_si",
            title = "Sub Inspector (SI / Inspector Rank)",
            category = RankCategory.CAPF_SUBORDINATE,
            payLevel = "Level 6",
            payMatrixRange = "₹35,400 - ₹1,12,400",
            defaultBasicPay = 66000.0,
            standardMsp = 0.0,
            typicalServiceYears = 34,
            maxCommutationPercent = 40.0
        ),
        ArmedForcesRank(
            id = "capf_inspector",
            title = "Inspector (CAPF / State Police)",
            category = RankCategory.CAPF_SUBORDINATE,
            payLevel = "Level 7",
            payMatrixRange = "₹44,900 - ₹1,42,400",
            defaultBasicPay = 82000.0,
            standardMsp = 0.0,
            typicalServiceYears = 34,
            maxCommutationPercent = 40.0
        ),
        ArmedForcesRank(
            id = "capf_ac",
            title = "Assistant Commandant (AC / DSP)",
            category = RankCategory.CAPF_GAZETTED,
            payLevel = "Level 10",
            payMatrixRange = "₹56,100 - ₹1,77,500",
            defaultBasicPay = 92000.0,
            standardMsp = 0.0,
            typicalServiceYears = 30,
            maxCommutationPercent = 40.0
        ),
        ArmedForcesRank(
            id = "capf_dc",
            title = "Deputy Commandant (DC / Addl SP)",
            category = RankCategory.CAPF_GAZETTED,
            payLevel = "Level 11",
            payMatrixRange = "₹67,700 - ₹2,08,700",
            defaultBasicPay = 116000.0,
            standardMsp = 0.0,
            typicalServiceYears = 32,
            maxCommutationPercent = 40.0
        ),
        ArmedForcesRank(
            id = "capf_2ic",
            title = "Second-in-Command (2IC / SP)",
            category = RankCategory.CAPF_GAZETTED,
            payLevel = "Level 12",
            payMatrixRange = "₹78,800 - ₹2,09,200",
            defaultBasicPay = 142000.0,
            standardMsp = 0.0,
            typicalServiceYears = 33,
            maxCommutationPercent = 40.0
        ),
        ArmedForcesRank(
            id = "capf_commandant",
            title = "Commandant (CO / SSP / DIG)",
            category = RankCategory.CAPF_GAZETTED,
            payLevel = "Level 13",
            payMatrixRange = "₹1,30,600 - ₹2,15,900",
            defaultBasicPay = 182000.0,
            standardMsp = 0.0,
            typicalServiceYears = 35,
            maxCommutationPercent = 40.0
        )
    )

    fun getRankById(id: String): ArmedForcesRank {
        return allRanks.find { it.id.equals(id, ignoreCase = true) } ?: allRanks[2] // Default Havildar
    }

    fun getRanksForForce(forceType: ForceType): List<ArmedForcesRank> {
        return if (forceType.isDefenceTriService) {
            allRanks.filter { it.category == RankCategory.DEFENCE_JCO_OR || it.category == RankCategory.DEFENCE_OFFICER }
        } else {
            allRanks.filter { it.category == RankCategory.CAPF_SUBORDINATE || it.category == RankCategory.CAPF_GAZETTED }
        }
    }
}
