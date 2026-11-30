package com.example.globetrotter.data

import com.example.globetrotter.models.Voyage

object VoyageRepository {
    val listeVoyages = listOf(
        Voyage(
            id = "1",
            titre = "Bali Paradise Escape",
            pays = "Bali, Indonésie",
            prix = 2150.0,
            duree = "7 Jours / 6 Nuits",
            placesDispo = 12,
            description = "Bali est une île paradisiaque d'Indonésie réputée pour ses montagnes volcaniques boisées, ses rizières emblématiques en terrasses, ses plages de sable fin et ses récifs coralliens.",
            imageUrl = "https://images.unsplash.com/photo-1537996194471-e657df975ab4?w=800&q=80",
            itineraire = listOf(
                "Jour 1 : Arrivée à Denpasar et transfert à Ubud",
                "Jour 2 : Rizières de Tegallalang et forêt des singes",
                "Jour 3 : Temple Tanah Lot et plages de Nusa Dua"
            ),
            rating = 4.9f,
            reviewsCount = 412,
            galerieImages = listOf(
                "https://images.unsplash.com/photo-1518548419970-58e3b4079ab2?w=600&q=80",
                "https://images.unsplash.com/photo-1555400038-63f5ba517a47?w=600&q=80",
                "https://images.unsplash.com/photo-1573790387438-4da905039392?w=600&q=80"
            )
        ),
        Voyage(
            id = "2",
            titre = "Maldives Luxury Water Villa",
            pays = "Atoll de Baa, Maldives",
            prix = 2790.0,
            duree = "5 Jours / 4 Nuits",
            placesDispo = 8,
            description = "Séjour tout compris dans un bungalow sur pilotis au-dessus d'un lagon turquoise cristallin, idéal pour la plongée et la détente absolue.",
            imageUrl = "https://images.unsplash.com/photo-1514282401047-d79a71a590e8?w=800&q=80",
            itineraire = listOf(
                "Jour 1 : Arrivée à Malé et transfert en hydravion",
                "Jour 2 : Plongée libre dans le récif corallien",
                "Jour 3 : Croisière au coucher du soleil et dîner sur la plage"
            ),
            rating = 4.9f,
            reviewsCount = 528,
            galerieImages = listOf(
                "https://images.unsplash.com/photo-1573843981267-be1999ff37cd?w=600&q=80",
                "https://images.unsplash.com/photo-1544551763-46a013bb70d5?w=600&q=80",
                "https://images.unsplash.com/photo-1512100356356-de1b84283e18?w=600&q=80"
            )
        ),
        Voyage(
            id = "3",
            titre = "USA New York et West Coast",
            pays = "New York, États-Unis",
            prix = 3550.0,
            duree = "8 Jours / 7 Nuits",
            placesDispo = 15,
            description = "Explorez l'effervescence de Manhattan, Times Square, Central Park ainsi que les paysages grandioses de l'Ouest américain.",
            imageUrl = "https://images.unsplash.com/photo-1496442226666-8d4d0e62e6e9?w=800&q=80",
            itineraire = listOf(
                "Jour 1 : Arrivée à New York et soirée à Times Square",
                "Jour 2 : Statue de la Liberté, Central Park et Empire State Building",
                "Jour 3 : Excursion vers les grands parcs nationaux"
            ),
            rating = 4.7f,
            reviewsCount = 385,
            galerieImages = listOf(
                "https://images.unsplash.com/photo-1534430480872-3498386e7856?w=600&q=80",
                "https://images.unsplash.com/photo-1485871981521-5b1fd3805eee?w=600&q=80",
                "https://images.unsplash.com/photo-1501594907352-04cda38ebc29?w=600&q=80"
            )
        ),
        Voyage(
            id = "4",
            titre = "Winter Getaway et Ski Resort",
            pays = "Zermatt, Suisse",
            prix = 2950.0,
            duree = "6 Jours / 5 Nuits",
            placesDispo = 10,
            description = "Forfait ski complet au pied du Cervin, chalet panoramique en bois et détente au spa thermal au cœur des montagnes enneigées.",
            imageUrl = "https://images.unsplash.com/photo-1551524559-8af4e6624178?w=800&q=80",
            itineraire = listOf(
                "Jour 1 : Arrivée dans les Alpes et installation au chalet",
                "Jour 2 : Journée complète de ski et téléphérique panoramique",
                "Jour 3 : Détente au spa alpin et soirée traditionnelle"
            ),
            rating = 4.8f,
            reviewsCount = 264,
            galerieImages = listOf(
                "https://images.unsplash.com/photo-1519681393784-d120267933ba?w=600&q=80",
                "https://images.unsplash.com/photo-1483921020237-2ff51e8e4b22?w=600&q=80",
                "https://images.unsplash.com/photo-1518602164578-cd0074062767?w=600&q=80"
            )
        ),
        Voyage(
            id = "5",
            titre = "Istanbul Impériale et Bosphore",
            pays = "Istanbul, Turquie",
            prix = 1490.0,
            duree = "6 Jours / 5 Nuits",
            placesDispo = 18,
            description = "Plongez entre Orient et Occident : Sainte-Sophie, la Mosquée Bleue, le Grand Bazar et une croisière inoubliable sur le Bosphore.",
            imageUrl = "https://images.unsplash.com/photo-1524231757912-21f4fe3a7200?w=800&q=80",
            itineraire = listOf(
                "Jour 1 : Arrivée à Istanbul et promenade à Sultanahmet",
                "Jour 2 : Sainte-Sophie, Mosquée Bleue et Palais de Topkapi",
                "Jour 3 : Croisière sur le Bosphore et Grand Bazar"
            ),
            rating = 4.8f,
            reviewsCount = 490,
            galerieImages = listOf(
                "https://images.unsplash.com/photo-1541432901042-2d8bd64b4a9b?w=600&q=80",
                "https://images.unsplash.com/photo-1527838832700-5059252407fa?w=600&q=80",
                "https://images.unsplash.com/photo-1558271736-cd043ef2e855?w=600&q=80"
            )
        ),
        Voyage(
            id = "6",
            titre = "Cappadocia Magique et Montgolfières",
            pays = "Göreme, Turquie",
            prix = 1750.0,
            duree = "5 Jours / 4 Nuits",
            placesDispo = 11,
            description = "Survolez les cheminées de fées en montgolfière au lever du soleil, séjournez dans un hôtel troglodyte et explorez les vallées sculptées.",
            imageUrl = "https://images.unsplash.com/photo-1641128324972-af3212f0f6bd?w=800&q=80",
            itineraire = listOf(
                "Jour 1 : Arrivée en Cappadoce et hôtel troglodyte",
                "Jour 2 : Vol en montgolfière à l'aube et vallée de Göreme",
                "Jour 3 : Villes souterraines et vallée de l'Amour"
            ),
            rating = 4.9f,
            reviewsCount = 615,
            galerieImages = listOf(
                "https://images.unsplash.com/photo-1570939274717-7eda259b50ed?w=600&q=80",
                "https://images.unsplash.com/photo-1526711657229-e7e080ed7aa1?w=600&q=80",
                "https://images.unsplash.com/photo-1604928141064-207cea6f571f?w=600&q=80"
            )
        ),
        Voyage(
            id = "7",
            titre = "Mardin Cité de Pierre",
            pays = "Mardin, Turquie",
            prix = 1620.0,
            duree = "5 Jours / 4 Nuits",
            placesDispo = 9,
            description = "Découvrez les maisons dorées en pierre calcaire sculptée de Mardin, la Madrasa Zinciriye, les monastères millénaires et les vues panoramiques sur les plaines de Mésopotamie.",
            imageUrl = "https://images.unsplash.com/photo-1589561454226-796a8aa89b05?w=800&q=80",
            itineraire = listOf(
                "Jour 1 : Arrivée à Mardin et balade dans les ruelles en pierre dorée",
                "Jour 2 : Visite de la Madrasa Zinciriye et du monastère Deyrulzafaran",
                "Jour 3 : Excursion à Midyat et dégustation de la gastronomie mésopotamienne"
            ),
            rating = 4.7f,
            reviewsCount = 198,
            galerieImages = listOf(
                "https://images.unsplash.com/photo-1589561454226-796a8aa89b05?w=600&q=80",
                "https://images.unsplash.com/photo-1564507592333-c60657eea523?w=600&q=80",
                "https://images.unsplash.com/photo-1548013146-72479768bada?w=600&q=80"
            )
        ),
        Voyage(
            id = "8",
            titre = "Trabzon et Perles de la Mer Noire",
            pays = "Trabzon, Turquie",
            prix = 1680.0,
            duree = "6 Jours / 5 Nuits",
            placesDispo = 14,
            description = "Évadez-vous vers les montagnes verdoyantes d'Uzungöl, le célèbre monastère de Sumela accroché à la falaise et les plateaux d'Ayder.",
            imageUrl = "https://images.unsplash.com/photo-1596394516093-501ba68a0ba6?w=800&q=80",
            itineraire = listOf(
                "Jour 1 : Arrivée à Trabzon et découverte du lac d'Uzungöl",
                "Jour 2 : Visite du monastère de Sumela",
                "Jour 3 : Hauts plateaux verdoyants d'Ayder"
            ),
            rating = 4.8f,
            reviewsCount = 276,
            galerieImages = listOf(
                "https://images.unsplash.com/photo-1501785888041-af3ef285b470?w=600&q=80",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=600&q=80",
                "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?w=600&q=80"
            )
        )
    )
}