Feature: Login to saucedemo application

Background:
Given user is on saucedemoLogin page "https://www.saucedemo.com/"

@ValidCredentials
Scenario: Login with valid credentials
When user enters username as "standard_user" and password as "secret_sauce"
Then user should be able to login sucessfully and new page opened

@MissingUsername
Scenario: Login with blank username
When user enters username as "" and password as "secret_sauce"
Then user should not be able to login 


