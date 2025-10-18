Feature: To click the login page to forgot password link 
Scenario: To the Password is forgotten
Given Open browser and max screen
When Boom URL
When click the forgetten passwor link
When Pass the valid username 
When click search
Then close browser
