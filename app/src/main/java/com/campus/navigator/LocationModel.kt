package com.campus.navigator

data class LocationModel(
    val id: Int,
    val name: String,
    val shortDescription: String,
    val fullDescription: String,
    val operationalHours: String,
    val iconResId: Int,
    val latitude: Double,
    val longitude: Double
)

object LocationData {
    val locations: List<LocationModel> = listOf(
        LocationModel(
            id = 1,
            name = "Library",
            shortDescription = "Books, journals & quiet study spaces.",
            fullDescription = "The campus library houses over 50,000 volumes covering engineering, science, humanities and management. It offers dedicated reading halls, group-study rooms, e-resource terminals, a newspaper section and 24-hour Wi-Fi. Students can borrow up to 5 books at a time and access thousands of online journals through the institutional portal.",
            operationalHours = "Mon-Fri: 8:00 AM - 9:00 PM | Sat: 9:00 AM - 5:00 PM | Sun: Closed",
            iconResId = R.drawable.ic_library,
            latitude = 12.9716,
            longitude = 77.5946
        ),
        LocationModel(
            id = 2,
            name = "Canteen",
            shortDescription = "Hot meals, snacks and beverages daily.",
            fullDescription = "The main canteen serves a wide variety of freshly prepared meals throughout the day. Offering both vegetarian and non-vegetarian options, it caters to diverse dietary preferences. The menu rotates weekly and includes regional cuisine, continental dishes, beverages and healthy snack bars. Cashless payment via student ID card is supported.",
            operationalHours = "Mon-Sat: 7:30 AM - 9:00 PM | Sun: 8:00 AM - 4:00 PM",
            iconResId = R.drawable.ic_canteen,
            latitude = 12.9720,
            longitude = 77.5950
        ),
        LocationModel(
            id = 3,
            name = "Computer Lab",
            shortDescription = "High-speed PCs with internet access.",
            fullDescription = "Equipped with 120 high-performance desktop computers running Windows 11 and Linux dual-boot, the lab supports courses in programming, data science, networking and multimedia. Licensed software including MATLAB, AutoCAD and the JetBrains suite is available. Lab assistants are on duty during all operating hours to assist students.",
            operationalHours = "Mon-Fri: 8:00 AM - 8:00 PM | Sat: 9:00 AM - 3:00 PM | Sun: Closed",
            iconResId = R.drawable.ic_computer_lab,
            latitude = 12.9718,
            longitude = 77.5948
        ),
        LocationModel(
            id = 4,
            name = "Admin Block",
            shortDescription = "Admissions, fees and student services.",
            fullDescription = "The Admin Block is the administrative nerve centre of the university. It houses the Registrar's office, Finance department, Examination cell, Admissions office and the Dean's office. Students can apply for certificates, transcripts, fee receipts and scholarships here. An online portal mirrors most services for remote access.",
            operationalHours = "Mon-Fri: 9:00 AM - 5:00 PM | Sat: 9:00 AM - 1:00 PM | Sun: Closed",
            iconResId = R.drawable.ic_admin,
            latitude = 12.9714,
            longitude = 77.5944
        ),
        LocationModel(
            id = 5,
            name = "Sports Ground",
            shortDescription = "Outdoor fields for cricket, football & athletics.",
            fullDescription = "The sprawling sports ground features a 400-metre athletics track, a football pitch, two cricket pitches, volleyball and basketball courts. Qualified coaches are available for training sessions. The ground hosts inter-college tournaments throughout the academic year. Equipment can be borrowed from the sports office adjacent to the ground.",
            operationalHours = "Mon-Sat: 6:00 AM - 8:00 PM | Sun: 7:00 AM - 6:00 PM",
            iconResId = R.drawable.ic_sports,
            latitude = 12.9722,
            longitude = 77.5952
        ),
        LocationModel(
            id = 6,
            name = "Health Centre",
            shortDescription = "On-campus medical care and first aid.",
            fullDescription = "The Health Centre provides primary healthcare services to students and staff. It is staffed by a full-time doctor and two nurses. Services include general consultations, first-aid, pharmacy, health screenings and counselling referrals. An ambulance is on standby for emergencies. All treatments for registered students are subsidised.",
            operationalHours = "Mon-Sat: 8:00 AM - 6:00 PM | Emergency: 24 hours | Sun: 10:00 AM - 2:00 PM",
            iconResId = R.drawable.ic_health,
            latitude = 12.9712,
            longitude = 77.5942
        )
    )
}







