// build.gradle.kts (프레임업 프로젝트 루트 폴더)

// 💡 1. 빌드 스크립트가 필요한 플러그인을 찾을 저장소 지정
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    // 💡 2. buildscript에 필요한 의존성 정의 (선택 사항이지만 안전을 위해 추가)
    dependencies {
        // Android Gradle Plugin (AGP)의 메타데이터를 로드하기 위해 필요
        classpath("com.android.tools.build:gradle:8.13.1")
    }
}

// 💡 3. 플러그인 정의 (버전은 명시하고, apply false는 유지)
plugins {
    id("com.android.application") version "8.13.1" apply false
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false
}
