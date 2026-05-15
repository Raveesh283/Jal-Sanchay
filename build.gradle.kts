// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    id("com.android.application") version "8.13.2" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    id("com.google.devtools.ksp") version "2.0.21-1.0.28" apply false
}

// Fixed for Gradle 9.0.0 compatibility with older IDEs
allprojects {
    tasks.matching { it.name == "prepareKotlinBuildScriptModel" }.configureEach {
        // Task already exists, no need to do anything
    }
    if (tasks.findByName("prepareKotlinBuildScriptModel") == null) {
        tasks.register("prepareKotlinBuildScriptModel") {
            description = "Dummy task to satisfy legacy IDE sync requirements"
        }
    }
}
