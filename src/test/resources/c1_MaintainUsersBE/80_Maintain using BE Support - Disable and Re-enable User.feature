@TS80
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain a Users through BE support for Disable and Re-enable the user from users list
    Given User navigates to Administration
	When User clicks on Users
	And User searches for SelectUser <ViewUser> 
    And User clicks on Maintain <Maintain>
    And User clicks on Enable   
    And User clicks on Save
    And User Logout from WFS Application 
    And User confirms the Logout
    And User Launches WFS Application    	
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And User captures Login cred "<UserID1>" "<Password>"	
	And User logged onto WFS
	And User navigates to Administration
	And User clicks on Users
	And User searches for SelectUser <ViewUser> 
    And User clicks on Maintain <Maintain>
    And User clicks on Enable
    And User clicks on Save
    And User Logout from WFS Application 
    And User confirms the Logout
    And User Launches WFS Application	
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And User Logout from WFS Application 
    Then User confirms the Logout
	
  
    Examples: 
      | ViewUser | Maintain| UserID  | Password  | UserID1    |
      | A_Test   | Edit    | A_Test_ | P@ssw0rd1 | BE_Support | 
