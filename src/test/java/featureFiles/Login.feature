#Author: Shama
Feature: Login to NinzaCRM
Scenario: Login with valid credentials

Given I want to launch the browser
And I want to load the URL
When Login page is displayed, enter valid un and pwd
And click on login button
Then Validate home page