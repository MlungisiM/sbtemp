@TS101
Feature: On board Supplier Create and Co-authorize

  Scenario Outline: On board Suppler Create and Co-authorize Using BE Administrator. 
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Supplier SubMenu
	And User clicks on Create Button
	And User Captures Main Details "<Reference ID>""<VAT Number>""<Branding>""<Invoice Language>""<Company Name>""<Trading As>""<Company Reg No>""<Region>"
	#And User clicks to Add Contact
   	And User captures Contact Details2"<Contact Type2>""<Reference2>""<Title2>""<First Name2>""<Surname2>""<Position2>""<Telephone2>""<Mobile2>""<Email2>""<preferedMethodOfContact2>"
   	And User captures Location Details"<LocationReference>""<LocationName>""<Street>""<Locality>""<Town>""<Postcode>""<Country>"
   	And User clicks on Additional Details
   	And User clicks on Add Organisation Reference
   	And User captures Details "<OrgReference>""<Type>""<LinkedOrganisationReference>""<Description>"
   	And User clicks on Add Organisation Reference
   	And User captures Details1 "<OrgReference1>""<Type1>""<LinkedOrganisationReference1>""<Description1>"
   	#And User captures General Settings "<TaxRateJurisdiction>""<BaseRateJurisdiction>"
   	And User clicks on Bank Account Tab
   	And User clicks on Add Bank Account
   	And User captures Bank Account "<BankAccountType>""<BankReference>""<SortCode>""<AccountNumber>""<AccountTitle>""<BankDescription>""<BankName>""<BranchName>""<BankAddress>""<BankTelephone>"
	Then User clicks on Global Supplier Save  Button
	
  
Examples: 
|Schema|UserID |Password|Reference ID|VAT Number|Branding|Invoice Language|Company Name|Trading As|Company Reg No|Region|ContactType2|Reference2|Title2|First Name2|Surname2|Position2|Telephone2|Mobile2|Email2|preferedMethodOfContact2|LocationReference|LocationName|Street|Locality|Town|Postcode|Country|OrgReference|Type|LinkedOrganisationReference|Description|OrgReference1|Type1|LinkedOrganisationReference1|Description1|BankAccountType|BankReference|SortCode|AccountNumber|AccountTitle|BankDescription|BankName|BranchName|BankAddress|BankTelephone|  
|SBSA  |Lufuno|P@ssw0rd|OnboardSupplierA002 |42001590918B|-|English|OnboardSupplierA02|OnboardSupplierA02|1994/003426/07B1|ZA|Main|ONBOARDMainA03|Mr|Patrick	|Maboe|Manager|0114431222|0822190301|Patl@gmail.com|Email|OnboardLocationA002 |Riverside Place|100 Main Road|Sandton|Johannesburg|2090|SA|A222200002|Organisation|SBSA|SBG BPID|A333300001B|Organisation|SBSA|VAF Supplier CodeA03|Normal|OnboardAPrime03|051001|499999998|Supplier01B Prime1|SBSA WholesaleFTest|StandardBankT|Eastgate|Shop5 EastgateMall|0860777222|   

@Assign
Scenario Outline:Assign created supplier to approver.
       Given User Launches WFS Application
        And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
        And User navigates to Work Menu
       And User clicks Work Admin Submenu	
	And User Clicks on Work category table 
	And User Clicks Edit
	And User selects Assigned To <TesterCSManager>
    And User Clicks Assign
   #And User Logout from WFS Application 
   #Then User confirms the Logout
	
	
	
 Examples: 
      | Schema | UserID    | Password|To	         |
      | SBSA   | BEManagerT| P@ssw0rd|TesterCSManager|

@Approve
Scenario Outline:Approve created supplier.
   Given User Launches WFS Application
   And User captures Login credentials "<UserID>" "<Password>"
   And User logged onto WFS
   And User navigates to Work Menu
   And User clicks Work Admin Submenu	
   And User Clicks on Work category table 
   And User Clicks Edit
   And User selects Status "<Accepted>"
   And User Clicks Change
   And User Logout from WFS Application 
   Then User confirms the Logout
   
| Schema | UserID         |Password|Status|
| SBSA   | TesterCSManager|P@ssw0rd|Accepted|


