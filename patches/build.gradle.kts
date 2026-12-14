import org.gradle.jvm.tasks.Jar

group = "app.yihome"
patches {
    about {
        name = "YI Home Patches"
        description = "Independent Android patches for YI Home: interface cleanup, dark mode, cloning and live-view improvements."
        source = "https://github.com/prat89/Yi-Home-Patches"
        author = "prat89"
        contact = "https://github.com/prat89/Yi-Home-Patches/issues"
        website = "https://github.com/prat89/Yi-Home-Patches"
        license = "GPLv3"
    }
}
val safeBouncyCastleVersion = libs.versions.bouncycastle.get()
configurations.configureEach {
    resolutionStrategy.eachDependency {
        if (requested.group == "org.bouncycastle") useVersion(safeBouncyCastleVersion)
    }
}
tasks.named<Jar>("jar") {
    archiveBaseName.set("patches")
    isReproducibleFileOrder = true
    manifest.attributes["Timestamp"] = providers.gradleProperty("bundleTimestampMillis").get()
    from(rootProject.file("LICENSE")) { into("META-INF") }
    from(rootProject.file("NOTICE")) { into("META-INF") }
}
