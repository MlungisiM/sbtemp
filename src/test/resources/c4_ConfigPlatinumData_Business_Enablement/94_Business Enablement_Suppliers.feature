@TS94
Feature: Create Supplier on WFS

  Scenario Outline:Create Supplier on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Supplier SubMenu
	And User clicks on Create Button
	And User Captures Main Details "<VAT Number>""<Branding>""<Invoice Language>""<Company Name>""<Trading As>""<Company Reg No>""<Region>"
    And User captures contact data "<Title>""<First Name>""<Surname>""<Position>""<Telephone>""<Mobile>""<Email>""<Street>""<Locality>""<Town>""<County>""<PostCode>""<Country>"
   	And User captures Location Details"<LocationName>""<Street>""<Locality>""<Town>""<Postcode>""<Country>"
   	And User clicks on Additional Details
	  And User clicks on Add Organisation Reference
	  And User captures Details1 "<Type1>""<LinkedOrganisationReference1>""<Description1>"
	  And User clicks on Bank Account Tab
	  And User clicks on Add Bank Account
	  And User captures Bank Account "<BankAccountType>""<SortCode>""<AccountNumber>""<AccountTitle>""<BankDescription>""<BankName>""<BranchName>""<BankAddress>""<BankTelephone>"
      And User clicks on supplier Save
      Then User verifies that the changes are saved

Examples:
	| Schema | UserID | Password | VAT Number   | Branding | Invoice Language | Company Name | Trading As | Company Reg No  | Region | Title  | First Name  | Surname    | Position  | Telephone  | Mobile     | Email              | preferedMethodOfContact  | LocationName    | Street          | Locality | Town         | Postcode | Country | OrgReference | Type         | LinkedOrganisationReference | Description | OrgReference  | Type1        | LinkedOrganisationReference1 | Description1      | BankAccountType | SortCode | AccountNumber | AccountTitle     | BankDescription     | BankName      | BranchName | BankAddress        | BankTelephone |County|PostCode|
	| SBSA   | Lufuno | P@ssw0rd | 46001590918T | -        | English          | TATASATest   | TATASATest | 1994/003426/07T | ZA     | Mr     | Lerato      | Mashiloane | Manager   | 0114402222 | 0822190101 | leratoml@gmail.com | Email                    | Riverside Place | 222 Jenner Road | Sandton  | Johannesburg | 2090     | SA      | 2222200000   | Organisation | SBSA                        | SBG BPID    | 3333300000    | Organisation | SBSA                         | VAF Supplier Code | Normal          | 051001   | 499999998     | TATASATest Prime | SBSA WholesaleFTest | StandardBankT | Eastgate   | Shop5 EastgateMall | 0860777222    |N/A   |1234    |
   
