rootProject.name = "p6-parallel-concurrent"

listOf("handson1-latihan", "handson2-latihan", "handson3-latihan")
    .filter { file(it).isDirectory }
    .forEach { include(it) }
