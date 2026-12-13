plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.spesidaler.async.AppKt"
}

dependencies {
    implementation(libs.rapids.and.rivers)
    implementation(libs.tbd.libs.azure)

    testImplementation(libs.tbd.libs.rapids.and.rivers.test)
    testImplementation(libs.tbd.libs.mock.http.client)
    testImplementation(libs.mockk)
}
