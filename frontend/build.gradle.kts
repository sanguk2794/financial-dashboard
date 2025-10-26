plugins {
    id("com.github.node-gradle.node") version "7.0.1"
}

node {
    version.set("18.0.0")
    npmVersion.set("8.0.0")
    download.set(true)
}