Feature: Test login functionality
Scenario Outline: check login is successful with
Given open the browser
And google search page is opened
When user enters <username> and <password>
And user clicks on login
Then user is navigated to homepage

Examples:
|username||password|
|puji||1921|
|bharathi||0104|


  