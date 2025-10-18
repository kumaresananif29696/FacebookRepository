Feature: To validate login functionality in Facebook 
Scenario: To validate login with Valid username and password
Given Launch browser and max screen
When Launch URL
And Enter Username
And Enter Password
And Login Click
Then Close Browser