lazy val root = (project in file(".")).
  settings(
    name := "commtest",
    organization := "com.github.pawelkrol",
    scalacOptions ++= Seq(
      "-deprecation",
      "-encoding", "UTF-8",
      "-explain",
      "-feature",
      "-language:implicitConversions",
      "-unchecked",
      "-Werror",
    ),
    scalaVersion := "3.10.1",
    version := "1.0.0-SNAPSHOT",
  )

resolvers += "Sonatype Snapshots" at "https://oss.sonatype.org/content/repositories/snapshots/"

libraryDependencies ++= Seq(
  "com.github.pawelkrol" % "cpu-6502-simulator" % "1.0.0",
  "net.imagej" % "ij" % "1.54p",
  "org.apache.commons" % "commons-lang3" % "3.22.0",
  "com.github.pawelkrol" % "afterimage" % "1.0.2",
  "org.scalatest" %% "scalatest" % "3.2.20",
)

// Disable using the Scala version in output paths and artifacts:
crossPaths := false

// Silence the unfixable upstream ScalaTest warnings:
Compile / doc / scalacOptions ++= Seq("-no-link-warnings", "-nowarn")

Test / publishArtifact := false

ThisBuild / organizationName := "Pawel Krol"
ThisBuild / organizationHomepage := Some(uri("https://github.com/pawelkrol"))

ThisBuild / scmInfo := Some(
  ScmInfo(
    uri("https://github.com/pawelkrol/Scala-CommTest"),
    "scm:git@github.com:pawelkrol/Scala-CommTest.git",
  )
)
ThisBuild / developers := List(
  Developer(
    id = "pawelkrol",
    name = "Pawel Krol",
    email = "djgruby@gmail.com",
    url = uri("https://github.com/pawelkrol"),
  )
)

ThisBuild / description := "A complete MOS 6502 CPU unit-testing framework."
ThisBuild / licenses := List(
  "Apache License, Version 2.0" -> uri("https://www.apache.org/licenses/LICENSE-2.0.txt"),
)
ThisBuild / homepage := Some(uri("https://github.com/pawelkrol/Scala-CommTest"))

// Remove all additional repository other than Maven Central from POM:
ThisBuild / pomIncludeRepository := { _ => false }
ThisBuild / publishMavenStyle := true

// New setting for the Central Portal:
ThisBuild / publishTo := {
  val centralSnapshots = "https://central.sonatype.com/repository/maven-snapshots/"
  if (isSnapshot.value)
    Some("central-snapshots" at centralSnapshots)
  else
    localStaging.value
}
