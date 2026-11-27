plugins {
	alias(libs.plugins.kotlinMultiplatform)
	alias(libs.plugins.buildkonfig)
	alias(libs.plugins.serialization)
}

kotlin {

	jvm()
	sourceSets {
		commonMain {
			dependencies {
				implementation(libs.kotlin.stdlib)
				implementation(libs.filekit.dialogs)
				implementation(libs.koin.core)
				implementation(libs.bundles.ktor)

				implementation(projects.core.domain)
				implementation(projects.core.data)
				implementation(projects.games.domain)
			}
		}
	}
}