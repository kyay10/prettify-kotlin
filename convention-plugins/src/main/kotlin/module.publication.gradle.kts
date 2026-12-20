plugins {
  id("com.vanniktech.maven.publish")
}

mavenPublishing {
  pom {
    name.set("Prettify Kotlin")
    description.set(
      "Provides annotations defining how Kotlin declarations display appear in IDE"
    )
    url.set("https://github.com/kyay10/prettify-kotlin")

    licenses {
      license {
        name.set("Apache-2.0")
        url.set("https://opensource.org/license/apache-2-0")
      }
    }
    developers {
      developer {
        id.set("kyay10")
        name.set("Youssef Shoaib")
      }
    }
    scm {
      url.set("https://github.com/kyay10/prettify-kotlin")
    }
  }
}
