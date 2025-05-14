@TS73
Feature: To create an user DealerManager role using BE Admin profile

  Scenario Outline: Creation of an user Dealer Manager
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
      | UserName            | Department    | Organisation | FirstName | SurName | Email             | Position |
      | Arnol_DealerManager | DealerManager | ArnoldChatz  | Admin     | Dealer  | DE.Admin@SBSA.com | DEAdmin  |
