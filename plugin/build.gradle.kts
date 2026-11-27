taboolib {
    description {
        name("ChoTenBackpack")
        desc("ChoTen Backpack plugin.")
        contributors {
            // 作者名称
            name("AkaCandyKAngel")
        }
        dependencies {
            name("PlaceHolderAPI").optional(true)
            // name("ProtocolLib").optional(true)
            // 可选依赖.
            // name("XXX").optional(true)
        }
    }


    relocate("top.maplex.arim","io.github.zzzyyylllty.backpack.library.arim")
    relocate("ink.ptms.um","io.github.zzzyyylllty.backpack.library.um")
     relocate("!com.google.gson", "!io.github.zzzyyylllty.backpack.library.google.gson")
    relocate("com.alibaba", "io.github.zzzyyylllty.backpack.library.alibaba")
    relocate("kotlinx.serialization", "kotlinx.serialization170")
    // relocate("de.tr7zw.changeme.nbtapi","io.github.zzzyyylllty.backpack.library.nbtapi")
    relocate("io.github.projectunified.uniitem","io.github.zzzyyylllty.backpack.library.uniitem")
    relocate("com.fasterxml.jackson","io.github.zzzyyylllty.backpack.library.jackson")
    relocate("cn.gtemc.itembridge","io.github.zzzyyylllty.backpack.library.itembridge")
    relocate("com.mojang.datafixers","io.github.zzzyyylllty.backpack.library.datafixers")
    relocate("io.netty.handler.codec.http", "io.github.zzzyyylllty.backpack.library.http")
    relocate("io.netty.handler.codec.rtsp", "io.github.zzzyyylllty.backpack.library.rtsp")
    relocate("io.netty.handler.codec.spdy", "io.github.zzzyyylllty.backpack.library.spdy")
    relocate("io.netty.handler.codec.http2", "io.github.zzzyyylllty.backpack.library.http2")
    relocate("org.tabooproject.fluxon","io.github.zzzyyylllty.backpack.library.fluxon")
    relocate("com.github.benmanes.caffeine","io.github.zzzyyylllty.backpack.library.caffeine")
    relocate("org.kotlincrypto","io.github.zzzyyylllty.backpack.library.kotlincrypto")
//    relocate("com.oracle.truffle","io.github.zzzyyylllty.backpack.library.truffle")
//    relocate("org.graalvm.polyglot","io.github.zzzyyylllty.backpack.library.polyglot")
}

tasks {

    val taboolibMainTask = named("taboolibMainTask")

    val baseJarFile = layout.buildDirectory.file("libs/${rootProject.name}-${rootProject.version}-Premium.jar")

    val freeJar by registering(Jar::class) {
        group = "build"
        description = "Generate FREE version jar by filtering premium classes"

        dependsOn(taboolibMainTask)

        archiveFileName.set("${rootProject.name}-${version}-Free.jar")

        // 从taboolibMainTask产物复制并过滤premium包
        from(zipTree(baseJarFile)) {
            exclude("io/github/zzzyyylllty/backpack/premium/*")
        }
    }

    named("build") {
        dependsOn(freeJar)
    }


    jar {
        archiveFileName.set("${rootProject.name}-${rootProject.version}-Premium.jar")
        rootProject.subprojects.forEach { from(it.sourceSets["main"].output) }
    }
}
