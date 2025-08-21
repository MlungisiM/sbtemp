@TS93
Feature: Create Dealer on WFS

  Scenario Outline:Create Dealer on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Dealer SubMenu
	And User clicks on Create Button
	And User Captures Main Details "<VAT Number>""<Branding>""<Invoice Language>""<Company Name>""<Trading As>""<CompanyRegNo>""<Region>"
	#And User clicks to Add Contact
   	And User captures contact data for dealing company "<Title>""<First Name>""<Surname>""<Position>""<Telephone>""<Mobile>""<Email>""<Street>""<Locality>""<Town>""<County>""<PostCode>""<Country>"
   	#And User captures Location Details"<LocationName>""<Street>""<Locality>""<Town>""<Postcode>""<Country>"
   	And User clicks on Additional Details
   	And User captures Additional Details "<CustomerSegment>""<DealerClassification>""<DealerType>""<AuthorisedMainDealerContact>""<BusinessUnit>"
   	#And User captures General Settings "<TaxRateJurisdiction>""<BaseRateJurisdiction>"
   	And User clicks on Bank Account Tab
   	And User clicks on Add Bank Account
   	And User captures Bank Account "<BankAccountType>""<SortCode>""<AccountNumber>""<AccountTitle>""<BankDescription>""<BankName>""<BranchName>""<BankAddress>""<BankTelephone>"
	And User clicks on Save Button
    Then User verifies that the changes are saved

	
  
Examples:
	| Schema | UserID | Password | VAT Number | Branding | Invoice Language | Company Name | Trading As       | CompanyRegNo    | Region | ContactType | Title | First Name  | Surname   | Position        | Telephone | Mobile    | Email               | preferedMethodOfContact  | LocationName | Street        | Locality | Town         | Postcode | Country | CustomerSegment | DealerClassification | DealerType | AuthorisedMainDealerContact | BusinessUnit | BankAccountType | SortCode | AccountNumber | AccountTitle   | BankDescription     | BankName      | BranchName | BankAddress        | BankTelephone |PostCode|County|
	| SBSA   | Lufuno | P@ssw0rd | 410010547T | -        | English          | Mlungisi Cars| Mlungisi Trading | 2015/000738/07T | ZA     | Main        | Ms    | Mlungisi    | Mbele     | Dealer Principal| 0114432460| 0645972982| lufunomas@yahoo.com | Email                    | Caron Place  | 98 Caron Road | Sandton  | Johannesburg | 2090     | SA      | PBB             | Non-Franchise        | Group      | lufunomas@yahoo.com         | Automotive   | Normal          | 051001   | 299999998     | LUFOCars Prime | SBSA WholesaleFTest | StandardBankT | Eastgate   | Shop5 EastgateMall | 0860777222    |12340   |N/A   |
   
