plugins {
    // The standard Java plugin
    id("java")
    // Application plugin lets you run main() easily
    id("application")
}

application {
    mainClass.set("com.example.dsa.Main")
}


java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}