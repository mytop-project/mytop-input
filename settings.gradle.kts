rootProject.name = "mytop-input"

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

// Which family a pad's buttons belong to, from SDL's ids (plain JVM).
include(":pads")

// The controls engine: a layout's bindings resolved against a pad's physical inputs, Steam's key names, and the
// layout file format (plain JVM; key codes are Android's written out as ints).
include(":mapping")
