package stepdefinitions;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(
	features="src/test/resources/features"
,glue= {"stepdefinitions"},monochrome=true,
tags="@run"
	)
public class Testrunner1 {

}
