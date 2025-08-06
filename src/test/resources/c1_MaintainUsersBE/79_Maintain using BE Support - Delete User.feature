@TS79
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain a Users through BE support for Delete the user from the list 
    Given User navigates to Administration
	When User clicks on Users	
    And User searches for SelectUser <ViewUser> 
    Then User clicks on Maintain <Maintain>
      
    Examples: 
      | ViewUser | Maintain |
      | Entry_10   | Delete   |
