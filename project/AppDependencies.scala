import sbt.*

object AppDependencies {

  private val bootstrapVersion = "10.10.0"
  private val playVersion      = "play-30"
  private val mongoVersion     = "2.15.0"

  val mailDependencies: Seq[ModuleID] = Seq(
    "jakarta.mail" % "jakarta.mail-api" % "2.1.5",
    "org.eclipse.angus" % "angus-mail" % "2.0.5"
  )

  val compile: Seq[ModuleID] = Seq(
    play.sbt.PlayImport.ws,
    "uk.gov.hmrc"       %% s"bootstrap-frontend-$playVersion"            % bootstrapVersion,
    "uk.gov.hmrc"       %% s"play-frontend-hmrc-$playVersion"            % "13.19.0",
    "uk.gov.hmrc"       %% s"play-conditional-form-mapping-$playVersion" % "3.5.0"
  ) ++ mailDependencies

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"          %% s"bootstrap-test-$playVersion"  % bootstrapVersion % Test,
    "org.scalatestplus"    %% "scalacheck-1-17"               % "3.2.18.0"       % Test,
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo-test-$playVersion"    % mongoVersion,
    "io.github.wolfendale" %% "scalacheck-gen-regexp"         % "1.1.0"
  ) ++ mailDependencies.map(_ % Test)

  def apply(): Seq[ModuleID] = compile ++ test

}
