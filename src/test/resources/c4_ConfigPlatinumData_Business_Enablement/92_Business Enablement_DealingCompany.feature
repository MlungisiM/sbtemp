@TS92
Feature: Create Dealing Company on WFS

  Scenario Outline:Create Dealing Company on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration
    When User clicks on Dealer SubMenu
	And User clicks on Create Button
	And User Captures Basic Details "<Region>""<CompanyName>""<TradingAs>"
    And User captures contact data for dealing company "<Title>""<First Name>""<Surname>""<Position>""<Telephone>""<Mobile>""<Email>""<Street>""<Locality>""<Town>""<County>""<PostCode>""<Country>"
    And User clicks on Additional Details
    And User captures Additional Details "<CustomerSegment>""<DealerType>""<DealerClassification>""<AuthorisedMainDealerContact>""<BusinessUnit>"
   	And User clicks on Bank Account Tab
    And User clicks on Add Bank Account
    And User captures Bank Data "<SortCode>""<AccountNumber>""<BankName>""<AccountReference>""<AccountName>""<Processing Reference>""<Processing Reference Type>"
    Then User clicks on Save Button
    Then User verifies that the changes are saved



    Examples:
  | Schema | UserID | Password | CompanyName  | TradingAs    | Region            | Title | First Name | Surname    | Position                  | Telephone  | Mobile     | Email              | Street          | Locality | Town         | County  | PostCode | Country | SortCode | AccountNumber | AccountReference | AccountName | BankName      | Processing Reference | Processing Reference Type | CustomerSegment | DealerClassification | DealerType | AuthorisedMainDealerContact | BusinessUnit | SortCode | AccountNumber |  BankName      |
  | SBSA   | Lufuno | P@ssw0rd | SBSA LtdTest | SBSA LtdTest | ZA - South Africa | Mrs   | Lufuno     | Mashiloane | VAF Wholesale FinanceTest | 0116364750 | 0728381490 | lufunots@gmail.com | 33 Baker Street | Rosebank | Johannesburg | Gauteng | 2196     | SA      | 051001   | 999999999     | LUTESTB2         | LUPRIME ACC | StandardBankT | TESTAU2              | TESTREF2                  | PBB             | Non-Franchise        | Group      | Mlungisi Mbele              | Automotive   | 051001   | 299999998     |  StandardBankT |
   

