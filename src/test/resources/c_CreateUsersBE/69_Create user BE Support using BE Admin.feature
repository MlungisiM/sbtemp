@TS69
Feature: To create an user BE Support role using BE Admin profile

  Scenario Outline: Creation of an user BE Support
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
      | UserName        | Department | Organisation | FirstName | SurName | Email             | Position |
      | Test_BE_Support | BESupport  | SBSA         | Support   | BE      | BE.Suprt@SBSA.com | BESuport |
