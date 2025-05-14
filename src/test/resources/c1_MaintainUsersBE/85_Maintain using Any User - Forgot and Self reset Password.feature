@TS85
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain any Users and Forgot and self reset password
    Given User clicks on ForgotPassword	
    When User captures username <UserID>   
	And User captures SecreteQnA <SecreteQnA> 	
	Then User clicks on Submit
	
  
    Examples: 
      | UserID  | SecreteQnA |
      | A_Test_ | JHB        |
