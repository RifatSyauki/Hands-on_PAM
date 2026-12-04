rootProject.name = "p8-exceptions"

listOf("handson1-latihan", "handson2-latihan", "handson3-latihan")
    .filter { file(it).isDirectory }
    .forEach { include(it) }
