@TS67
Feature: To create an user BE Admin role using BE Admin profile

  Scenario Outline: Creation of an user BE Admin    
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
      | Schema | UserID    | Password | UserName      | Department | Organisation | FirstName | SurName | Email             | Position |
      | SBSA   | Lufuno    | P@ssw0rd | Test_BE_Admin | BEAdmin    | SBSA         | Admin     | BE      | BE.Admin@SBSA.com | BEAdmin  |
