@TS75
Feature: To create an user DealerAdmin role using BE Admin profile

  Scenario Outline: Creation of an user Dealer Admin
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
      | UserName          | Department  | Organisation | FirstName | SurName | Email             | Position |
      | Arnol_DealerAdmin | DealerAdmin | ArnoldChatz  | Admin     | Dealer  | De.Admin@SBSA.com | DEAdmin  |
