@Smoke @Functional @Regressional
Feature: Login function test for SmartBanking
Description: Validate login functions with postive and negative scenarios

Scenario Outline: As a SmartBanking user, I will validate login functions with valid and invalid credentials
Given Open browser
And Go to application page
When Enter Username "<Username>"
And Enter Password "<Password>"
And Click Login button
Then Check login should pass or fail

Examples:
|Username	|Password		|
|Batch44	|student123@	|
|Wronguser	|Wrongpass		|
|Wronguser	|student123@	|
|Batch44	|Wrongpass		|
|			|				|
|Batch44	|				|
|			|student123@	|
|Wronguser	|				|
|			|Wrongpass		|
|batch44	|student123@	|
|Batch44	|Student123@	|
