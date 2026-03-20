import java.io.File

// 若未提交 local.properties，且已设置 ANDROID_HOME / ANDROID_SDK_ROOT，则自动生成 sdk.dir
val localPropertiesFile = File(settings.rootDir, "local.properties")
if (!localPropertiesFile.exists()) {
    val sdk = System.getenv("ANDROID_HOME") ?: System.getenv("ANDROID_SDK_ROOT")
    if (!sdk.isNullOrBlank()) {
        localPropertiesFile.writeText("sdk.dir=${sdk.trimEnd('/')}\n")
    }
}

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "HelloWorld"
include(":app")
