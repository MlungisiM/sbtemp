@TS71
Feature: To create an user CSManager role using BE Admin profile

  Scenario Outline: Creation of an user CS Manager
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
		|  | Department | Organisation | FirstName | SurName |  | Position  |
		|  | CSManager  | ABSA         | Manager   | CS      |  | CSManager |
