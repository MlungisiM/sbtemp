@TS69
Feature: To create a user BE Support role using BE Admin profile

  Scenario Outline: Creation of an user BE Support
	Given User navigates to Administration
	When User clicks on Users
	And User clicks on CreateUser
	And User captures UserName
	And Select the Department <Department>
	And User clicks on Next
	And User selects Organisation <Organisation>
	And User captures Userdetails "<FirstName>" "<SurName>" "<Position>"
	Then User clicks on Save	
	
  
    Examples:
		|  | Department | Organisation | FirstName | SurName |  | Position |
		|  | BESupport  | ABSA         | Support   | BE      |  | BESuport |
