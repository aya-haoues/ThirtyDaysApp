package com.example.thirtydaysapp.data

import com.example.thirtydaysapp.R

object DataSource {
    val tips = listOf(
        Tip(
            id = 1,
            title = "Jour 1 : Fais 10 minutes d’étirements",
            description = "Commence ta journée en douceur avec quelques étirements pour réveiller ton corps et améliorer ta souplesse.",
            imageRes = R.drawable.tip1
        ),
        Tip(
            id = 2,
            title = "Jour 2 : Bois plus d’eau",
            description = "Hydrate-toi tout au long de la journée. Ton corps et ton esprit t’en remercieront.",
            imageRes = R.drawable.tip2
        ),
        Tip(
            id = 3,
            title = "Jour 3 : Fais une promenade",
            description = "Prends 15 minutes pour marcher à l’extérieur et profiter de l’air frais.",
            imageRes = R.drawable.tip3
        ),
        Tip(
            id = 4,
            title = "Jour 4 : Note tes gratitudes",
            description = "Écris 3 choses pour lesquelles tu es reconnaissant aujourd’hui.",
            imageRes = R.drawable.tip4
        )
    )
}
