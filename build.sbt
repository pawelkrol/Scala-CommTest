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

publishTo := {
  val nexus = "https://oss.sonatype.org/"
  if (isSnapshot.value)
    Some("snapshots" at nexus + "content/repositories/snapshots")
  else
    Some("releases" at nexus + "service/local/staging/deploy/maven2")
}

publishMavenStyle := true

Test / publishArtifact := false

pomIncludeRepository := { _ => false }

pomExtra := (
  <url>https://github.com/pawelkrol/Scala-CommTest</url>
  <licenses>
    <license>
      <name>Apache License, Version 2.0</name>
      <url>https://www.apache.org/licenses/LICENSE-2.0</url>
      <distribution>repo</distribution>
    </license>
  </licenses>
  <scm>
    <url>git://github.com/pawelkrol/Scala-CommTest</url>
    <connection>scm:git:git://github.com/pawelkrol/Scala-CommTest.git</connection>
  </scm>
  <developers>
    <developer>
      <id>pawelkrol</id>
      <name>Pawel Krol</name>
      <url>https://github.com/pawelkrol/Scala-CommTest</url>
    </developer>
  </developers>
)
