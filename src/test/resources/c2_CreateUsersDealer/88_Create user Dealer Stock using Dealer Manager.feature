@TS88
Feature: Create Users using Dealer Manager

  Scenario Outline: Creation of an user Dealer Stock
    Given User navigates to Administration
	When User clicks on Users
	And User clicks on CreateUser
	And User captures UserName <UserName>
	And Select the Department <Department>
	And User clicks on Next
	And User selects Organisation <Organisation>
	And User captures Userdetails "<FirstName>" "<SurName>" "<Email>" "<Position>"
	Then User clicks on Save	
	
  
    Examples: 
      | UserName         | Department  | Organisation | FirstName | SurName | Email             | Position |
      | Test_DealerStock | DealerStock | ArnoldChatz  | Stock     | Dealer  | DE.Stock@SBSA.com | DEStock  |
