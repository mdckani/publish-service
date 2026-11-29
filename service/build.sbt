ThisBuild / scalaVersion := "2.13.14"

lazy val root = (project in file("."))
  .settings(
    name := "publication-service",
    version := "0.1.0",
    libraryDependencies ++= Seq(
      "org.springframework.boot" % "spring-boot-starter-web" % "3.3.5",
      "org.springframework.boot" % "spring-boot-starter-jdbc" % "3.3.5",
      "org.springdoc" % "springdoc-openapi-starter-webmvc-ui" % "2.6.0",
      "org.postgresql" % "postgresql" % "42.7.4",
      "org.liquibase" % "liquibase-core" % "4.27.0"
    ),
    run / fork := true,
    run / javaOptions += "-Dliquibase.duplicateFileMode=WARN"
  )
