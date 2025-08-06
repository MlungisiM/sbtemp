@TS92
Feature: Create Dealing Company on WFS

  Scenario Outline:Create Dealing Company on WFS
  Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Administration2
    When User clicks on Dealer SubMenu
	#And User clicks on Create Button
	And User clicks on Create Button
	#And User Captures Main Details "<Reference ID>""<VAT Number>""<Branding>""<Invoice Language>""<Company Name>""<Trading As>""<Company Reg No>""<Region>"
	And User Captures Basic Details "<Region>""<CompanyName>""<TradingAs>"
	#And User clicks to Add Contact
   	#And User captures Contact Details"<Contact Type>""<Reference>""<Title>""<First Name>""<Surname>""<Position>""<Telephone>""<Mobile>""<Email>""<preferedMethodOfContact>"
    And User captures Contact Data"<Title>""<First Name>""<Surname>""<Position>""<Telephone>""<Mobile>""<Email>""<Street>""<Locality>""<Town>""<County>""<PostCode>""<Country>"
   	And User clicks on Bank Account Tab
    And User clicks on Add Bank Account
    And User captures Bank Data "<SortCode>""<AccountNumber>""<BankName>""<AccountReference>""<AccountName>""<Processing Reference>""<Processing Reference Type>"
   	#And User captures Location Details"<LocationReference>""<LocationName>""<Street>""<Locality>""<Town>""<Postcode>""<Country>"
   	#And User clicks on Payment Methods
   	#And User clicks on Add Payment Method
   	#And User captures Payment Method "<methodReference>""<debitCreditType>""<interfaceType>""<paymentMethodApprovalType>""<paymentSplitter>"
   	#And User clicks on Apply
   	#And User clicks on Add Payment Method
   	#And User captures Payment Method "<methodReference1>""<debitCreditType1>""<interfaceType1>""<paymentMethodApprovalType>""<paymentSplitter1>"
   	#And User clicks on Organisation Default Settings
   	#And User captures Payment Methods "<dealerDebitPaymentMethod>""<supplierDebitPaymentMethod>""<thirdPartyDebitPaymentMethod>""<customerDebitPaymentMethod>""<dealerCreditPaymentMethod>""<supplierCreditPaymentMethod>""<thirdPartyCreditPaymentMethod>""<customerCreditPaymentMethod>"
   	#And User clicks on Bank Account Tab
   	#And User clicks on Add Bank Account
   	#And User captures Bank Account "<BankAccountType>""<BankReference>""<SortCode>""<AccountNumber>""<AccountTitle>""<BankDescription>""<BankName>""<BranchName>""<BankAddress>""<BankTelephone>"
	#Then User clicks on Save Button1	
    Then User clicks on Save Button
    Then User verifies that the changes are saved



    Examples:
  | Schema | UserID | Password | Reference ID | CompanyReference | VATNumber  | Branding    | Invoice Language | CompanyName  | TradingAs    | CompanyRegNo.   | Region            | Currencies | ContactType | Reference   | Title | First Name | Surname    | Position                  | Telephone  | Mobile     | Email              | preferedMethodOfContact | LocationReference | LocationName | Street          | Locality | Town         | County  | PostCode | Country | methodReference | debitCreditType | interfaceType       | paymentMethodApprovalType | paymentSplitter | methodReference1 | debitCreditType1               | interfaceType1 | paymentMethodApprovalType1 | paymentSplitter1 | dealerDebitPaymentMethod | supplierDebitPaymentMethod | thirdPartyDebitPaymentMethod | customerDebitPaymentMethod | dealerCreditPaymentMethod | supplierCreditPaymentMethod | thirdPartyCreditPaymentMethod | customerCreditPaymentMethod | BankAccountType | BankReference       | SortCode | AccountNumber | AccountTitle | AccountReference | AccountName | BankDescription     | BankName      | BranchName | BankAddress        | BankTelephone | Processing Reference | Processing Reference Type | CustomerSegment | DealerClassification | DealerType | AuthorisedMainDealerContact | BusinessUnit | BankAccountType | BankReference | SortCode | AccountNumber | AccountTitle   | BankDescription     | BankName      | BranchName | BankAddress        | BankTelephone |
  | SBSA   | Lufuno | P@ssw0rd | SBSATest1    | LUFOSATEST1      | 410010546T | SBSA_WFTest | English          | SBSA LtdTest | SBSA LtdTest | 1962/000738/06T | ZA - South Africa | ZAR        | Main        | SBSAWFMainT | Mrs   | Lufuno     | Mashiloane | VAF Wholesale FinanceTest | 0116364750 | 0728381490 | lufunots@gmail.com | Email                   | SBSALocationT     | 33_ BakerT   | 33 Baker Street | Rosebank | Johannesburg | Gauteng | 2196     | SA      | PassiveDebit    | Debit           | EOM Billing Payment | Never                     | Manual Payout   | Credit           | Manual Payment No Bank Details | Never          | PassiveDebit               | PassiveDebit     | PassiveDebit             | PassiveDebit               | Manual Payout                | Manual Payout              | Manual Payout             | Manual Payout               | Manual Payout                 | Manual Payout               | SBSAPayoutT     | SBSA WholesaleFTest | 051001   | 999999999     | SBSA PayoutT | LUTESTB2         | LUPRIME ACC | SBSA WholesaleFTest | StandardBankT | Eastgate   | Shop5 EastgateMall | 0860777222    | TESTAU2              | TESTREF2                  | PBB             | Non-Franchise        | Group      | lufunomas@yahoo.com         | Automotive   | Normal          | LUFOCARSPrime | 051001   | 299999998     | LUFOCars Prime | SBSA WholesaleFTest | StandardBankT | Eastgate   | Shop5 EastgateMall | 0860777222    |
   

