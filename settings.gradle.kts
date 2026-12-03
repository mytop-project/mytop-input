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

// The pointer side of a desktop input seat: a view's touch mapped onto a compositor output, and which output a surface's
// pointer motion goes to (plain JVM). Droidtop's :input-seat keeps its Android and host-bridge parts.
include(":seat")
