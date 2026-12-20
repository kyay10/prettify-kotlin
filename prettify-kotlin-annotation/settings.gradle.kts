pluginManagement {
    includeBuild("../convention-plugins")
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("com.gradleup.nmcp.settings") version "1.4.4"
}

nmcpSettings {
    centralPortal {
        username = providers.gradleProperty("sonatypeUsername").orNull
        password = providers.gradleProperty("sonatypePassword").orNull
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

rootProject.name = "prettify-kotlin-annotation"
