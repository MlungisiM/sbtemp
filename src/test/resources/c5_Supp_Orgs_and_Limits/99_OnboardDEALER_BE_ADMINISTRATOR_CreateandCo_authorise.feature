@TS99
Feature: On board Dealer Create and Co-authorize

  Scenario Outline: On board Dealer Create and Co-authorize Using BE Administrator. 
    Given User navigates to Administration
    When User clicks on Dealer SubMenu
	And User clicks on Create Button
	And User Captures Main Details "<Reference ID>""<VAT Number>""<Branding>""<Invoice Language>""<Company Name>""<Trading As>""<Company Reg No>""<Region>"
	#And User clicks to Add Contact
   	And User captures Contact Details1"<Contact Type1>""<Reference1>""<Title1>""<First Name1>""<Surname1>""<Position1>""<Telephone1>""<Mobile1>""<Email1>""<preferedMethodOfContact1>"
   	And User captures Location Details"<LocationReference>""<LocationName>""<Street>""<Locality>""<Town>""<Postcode>""<Country>"
   	And User clicks on Additional Details
   	And User captures Additional Details "<CustomerSegment>""<DealerClassification>""<DealerType>""<AuthorisedMainDealerContact>""<BusinessUnit>"
   	#And User captures General Settings "<TaxRateJurisdiction>""<BaseRateJurisdiction>"
   	And User clicks on Bank Account Tab
   	And User clicks on Add Bank Account
   	And User captures Bank Account "<BankAccountType>""<BankReference>""<SortCode>""<AccountNumber>""<AccountTitle>""<BankDescription>""<BankName>""<BranchName>""<BankAddress>""<BankTelephone>"
	Then User clicks on Save Button	    
  
Examples:
  |  |  |  | Reference ID      | VAT Number  | Branding | Invoice Language | Company Name      | Trading As        | Company Reg No   | Region | ContactType1 | Reference1     | Title1 | First Name1 | Surname1 | Position1      | Telephone1 | Mobile1    | Email1               | preferedMethodOfContact1 | LocationReference   | LocationName | Street       | Locality | Town         | Postcode | Country | CustomerSegment | DealerClassification | DealerType | AuthorisedMainDealerContact | BusinessUnit | BankAccountType | BankReference    | SortCode | AccountNumber | AccountTitle      | BankDescription     | BankName        | BranchName | BankAddress        | BankTelephone |
  |  |  |  | OnboardDealerB05a | 429999999B1 | -        | English          | OnboardDealerAB1a | OnboardDealerAB4a | 2023/000555/01BS | ZA     | Main         | SBSAWFMainAB4a | Mrs    | Paula       | Harris   | Dealer Manager | 0118822460 | 0728381490 | lufunoP@onboardt.com | Email                    | OnboardLocationAB4a | Barron Place | 90 Main Road | Sandton  | Johannesburg | 2090     | SA      | PBB             | Non-Franchise        | Group      | lufuno@onboardt.com         | Automotive   | Normal          | OnboardTPrime02A | 051001   | 029999999     | Onboard0AD Prime1 | SBSA WholesaleFTest | StandardBankA21 | Eastgate   | Shop5 EastgateMall | 0860777222    |


#user journey is the issue, there is no edit
@Assign
Scenario Outline:Assign created dealer to approver.
       Given User Launches WFS Application
       And User captures Login credentials "<UserID>" "<Password>"
	   And User logged onto WFS
       And User navigates to Work Menu
       And User clicks Work Admin Submenu	
	   And User selects work category
	   And User Clicks Edit
	   And User selects assigned to <To>
       And User Clicks Assign

		
 Examples:
   |  | UserID | Password | To              |
   |  | Lufuno | P@ssw0rd | TesterCSManager |


  #User journey is the issue, there is no edit
  @Approve
Scenario Outline:Approve created dealer.
   Given User navigates to Work Menu
   And User clicks Work Admin Submenu	
   And User selects work category
   And User Clicks Edit
   And User selects Status "<Status>"
   And User Clicks Change
   And User Logout from WFS Application 
   Then User confirms the Logout

    Examples:
      | Status |


