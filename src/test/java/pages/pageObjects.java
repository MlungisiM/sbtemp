package pages;

import common.base;
import org.openqa.selenium.WebDriver;

public class pageObjects extends base {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();

    /******************************************************************************************************************************
     * ******************************************************* OBJECT REPOSITORY **************************************************
     ******************************************************************************************************************************/

    ////////////////////////// Application Log-on: //////////////////////////
    public static final String OBJ_UserID_TEXTBOX = "|id|mainForm:userName";
    public static final String OBJ_Password_TEXTBOX = "|id|mainForm:password";
    public static final String OBJ_DealingCompany_Dropdown = "|id|mainForm:partition";
    public static final String OBJ_DealingCompany_SBSA = "|xpath|//option[@value='1']";
    public static final String OBJ_DealingCompany_SBNA = "|xpath|//option[@value='2']";
    public static final String OBJ_DealingCompany_SBSZ = "|xpath|//option[@value='3' and text() = 'Wholesale Finance (Eswatini)']";
    public static final String OBJ_DealingCompany_SBSAIA = "|xpath|//option[@value='4' and text() = 'Interim Agreements (South Africa)']";
    public static final String OBJ_DealingCompany_SBKE = "|xpath|//option[@value='5']";
    public static final String OBJ_DealingCompany_SBBW = "|xpath|//option[@value='6']";
    public static final String OBJ_ForgotPassword_Link = "|id|mainForm:forgottenPasswordLink";
    public static final String OBJ_Proceed_BUTTON = "|id|mainForm:requestResetButton";
    public static final String OBJ_SecretQnA_TEXTBOX = "|id|mainForm:question0answer";
    public static final String OBJ_Submit_BUTTON = "|id|mainForm:submitSecurityQuestion";
    public static final String OBJ_Back_BUTTON = "|id|mainForm:backButton";
    public static final String OBJ_Login_BUTTON = "|id|mainForm:login";
    public static final String OBJ_DiscardChanges_Link = "|id|mainForm:discardUnsavedChanges";
    public static final String OBJ_LockedOut_Message = "|id|mainForm:loginMessages";
    public static final String OBJ_LastUser_Link = "|id|mainForm:usersTable:99:idColumn";


    //////////////////////////Administration: /////////////////////////////////////
    public static final String OBJ_Administration_Menu = "|xpath|//*[@id=\"topnav\"]/li[2]/a";
    public static final String OBJ_dealers_SubMenu = "|id|dealers";
    //public static final String OBJ_administration= "|xpath|//body/form[@id='mainForm']/div[1]/div[4]/div[1]/ul[1]/li[2]/a[1]";
    public static final String OBJ_Users_SubMenu = "|id|users";
    public static final String OBJ_Dealing_Companies_SubMenu = "|id|dealing_companies";
    public static final String OBJ_finance_Plans_SubMenu = "|id|finance_plans";
    public static final String OBJ_Create_Button = "|id|mainForm:createButton";
    public static final String OBJ_CreateUser_Button = "|id|mainForm:createUser";
    public static final String OBJ_supplier_Group = "|id|mainForm:supplierGroup";
    public static final String OBJ_UserName_TEXTBOX = "|id|mainForm:newUserName";
    public static final String OBJ_Department_Dropdown = "|id|mainForm:departmentList";
    public static final String OBJ_UserDepartment_Dropdown = "|id|mainForm:departmentId";
    public static final String OBJ_Department_BEAdmin = "|xpath|//option[text() = 'Business Enablement Administrator']";
    public static final String OBJ_Department_BEManager = "|xpath|//option[text()='Business Enablement Manager']";
    public static final String OBJ_Department_BESupport = "|xpath|//option[text() = 'Business Enablement Support']";
    public static final String OBJ_Department_CSAgent = "|xpath|//option[text() = 'Customer Service Agent']";
    public static final String OBJ_Department_CSManager = "|xpath|//option[text() = 'Customer Service Manager']";
    public static final String OBJ_Department_DealerAdmin = "|xpath|//option[text() = 'Dealer Admin']";
    public static final String OBJ_Department_DealerView = "|xpath|//option[text() = 'Dealer View']";
    public static final String OBJ_Department_DealerFinance = "|xpath|//option[text()='Dealer Finance']";
    public static final String OBJ_Department_DealerManager = "|xpath|//option[text() = 'Dealer Manager']";
    public static final String OBJ_Department_DealerStock = "|xpath|//option[text() = 'Dealer Stock']";
    public static final String OBJ_Department_SupplierAdmin = "|xpath|//option[text() = 'Supplier Administrator']";
    public static final String OBJ_Next_Button = "|id|mainForm:createNewUser";
    public static final String OBJ_Organisationlist_Dropdown = "|id|mainForm:organisationTable:pageSizeSelection";
    public static final String OBJ_OrgSelection_SBSA = "|xpath|//a[@title='SBSA']";
    public static final String OBJ_OrgSelection_ABSA = "|id|mainForm:dealerTable:1:idColumn";
    public static final String OBJ_OrgSelection_FordSA = "|xpath|//a[@title='FORDSA']";
    public static final String OBJ_OrgSelection_HyundaiSA = "|xpath|//a[@title='HyundaiSA']";
    public static final String OBJ_OrgSelection_SASA = "|xpath|//a[@title='SASA']";
    public static final String SelectDealer_button = "|id|mainForm:selectDealer";
    public static final String OBJ_FirstName_TEXTBOX = "|id|mainForm:userInformation_firstName";
    public static final String OBJ_SurName_TEXTBOX = "|id|mainForm:userInformation_surname";
    public static final String OBJ_Email_TEXTBOX = "|id|mainForm:userInformation_email";
    public static final String OBJ_Position_TEXTBOX = "|id|mainForm:userInformation_surname";
    public static final String OBJ_Language_Dropdown = "|id|mainForm:locale";
    public static final String OBJ_Language_EngZA = "|xpath|//option[@value='en_ZA']";
    public static final String OBJ_ResetPassword_Button = "|id|mainForm:resetPassword";
    public static final String OBJ_Save_Button = "|id|mainForm:updateUser";
    public static final String OBJ_Userslist_Dropdown = "|id|mainForm:usersTable:pageSizeSelection";
    public static final String OBJ_Users_EsbeMatthysen = "|xpath|//span[normalize-space()='Esbe.Matthysen']";
    public static final String OBJ_Users_Entry10 = "|id|mainForm:usersTable:9:idColumn";
    public static final String OBJ_UserSearch_TEXTBOX = "|id|mainForm:usersTable:globalSearch";
    public static final String OBJ_UserSelect_Entry_1 = "|id|mainForm:usersTable:0:idColumn";
    public static final String User_Aubrey = "|xpath|//span[normalize-space()='Aubrey.Matlabe']";
    public static final String OBJ_UserSelect_BEAdmin = "|xpath|//a[@title='BE_Admin']";
    public static final String OBJ_UserSelect_ATest = "|xpath|//a[@title='A_Test_']";
    public static final String OBJ_UserSelect_CarolNolo = "|xpath|//a[@title='Carol.Nolo']";
    public static final String SelectedUser_CharneTerblance = "|xpath|//span[normalize-space()='Charne.Terblanche']";
    public static final String OBJ_Edit_Button = "|id|mainForm:editUser";
    public static final String OBJ_View_Button = "|id|mainForm:viewUser";
    public static final String OBJ_Delete_Button = "|id|mainForm:deleteUser";
    public static final String OBJ_EnableUser_Checkbox = "|id|mainForm:enabled";
    public static final String lastuser = "|id|mainForm:usersTable:99:idColumn";

    //////////////////////////Dealing Company General Details: //////////////////////////
    public static final String OBJ_Generalreference = "|id|mainForm:reference";
    public static final String OBJ_companyVATNumber = "|id|mainForm:companyVATNumber";
    public static final String OBJ_branding= "|id|mainForm:branding";
    public static final String OBJ_invoiceLanguage = "|id|mainForm:invoiceLanguage";
    //public static final String OBJ_currency = "|id|mainForm:currency";
    public static final String OBJ_companyName = "|id|mainForm:companyName";
    public static final String OBJ_tradingName = "|id|mainForm:tradingName";
    public static final String OBJ_companyRegistrationNumber = "|id|mainForm:companyRegistrationNumber";
    public static final String OBJ_region = "|id|mainForm:region";
    //////////////////////////Dealing Company Contact Details: //////////////////////////
    public static final String OBJ_contactsFullSet = "|id|mainForm:contactsFullSet:0:j_id_4a_hiddenlink";
    public static final String OBJ_contactType = "|xpath|//select[@id='mainForm:contactsFullSet:0:contactType']";
    public static final String OBJ_Contactreference = "|id|mainForm:contactsFullSet:0:reference";
    public static final String OBJ_title= "|id|mainForm:contactsFullSet:0:title";
    public static final String OBJ_firstName = "|id|mainForm:contactsFullSet:0:firstName";
    public static final String OBJ_surname = "|id|mainForm:contactsFullSet:0:surname";
    public static final String OBJ_position = "|id|mainForm:contactsFullSet:0:position";
    public static final String OBJ_telephoneNo = "|id|mainForm:contactsFullSet:0:telephoneNo";
    public static final String OBJ_mobileNo = "|id|mainForm:contactsFullSet:0:mobileNo";
    public static final String OBJ_email = "|id|mainForm:contactsFullSet:0:email";
    public static final String OBJ_preferedMethodOfContact = "|id|mainForm:contactsFullSet:0:preferedMethodOfContact";
    public static final String OBJ_address_reference = "|id|mainForm:contactsFullSet:0:address_reference";
    public static final String OBJ_address_locationName = "|id|mainForm:contactsFullSet:0:address_locationName";
    public static final String OBJ_address_defaultLocation = "|id|mainForm:contactsFullSet:0:address_defaultLocation";
    public static final String OBJ_address_addressLine1 = "|id|mainForm:contactsFullSet:0:address_addressLine1";
    public static final String OBJ_address_addressLine2= "|id|mainForm:contactsFullSet:0:address_addressLine2";
    public static final String OBJ_address_addressLine3 = "|id|mainForm:contactsFullSet:0:address_addressLine3";
    public static final String OBJ_address_postcode = "|id|mainForm:contactsFullSet:0:address_postcode";
    public static final String OBJ_address_country = "|id|mainForm:contactsFullSet:0:address_country";
    public static final String OBJ_address_invoiceAddress = "|id|mainForm:contactsFullSet:0:address_invoiceAddress";
    public static final String Global_DealerSave_Button = "|id|mainForm:globalDealerSave";


    //////////////////////////////////Payment MethodsDealing Company/////////////////////////////////
    public static final String PaymentProcessing_tab = "|id|mainForm:apakmegamenu";
    public static final String OBJ_paymentMethodTab_anchor = "|id|paymentMethodTab_anchor";
    public static final String defaultPaymentMethodsSubTab_anchor = "|id|defaultPaymentMethodsSubTab_anchor";
    public static final String OBJ_addPaymentMethod = "|id|mainForm:addPaymentMethod";
    public static final String  OBJ_methodReference  = "|id|mainForm:methodReference";
    public static final String  OBJ_debitCreditType  = "|id|mainForm:debitCreditType";
    public static final String  OBJ_interfaceType  = "|id|mainForm:interfaceType";
    public static final String  OBJ_paymentMethodApprovalType  = "|id|mainForm:paymentMethodApprovalType";
    public static final String  OBJ_paymentSplitter  = "|id|mainForm:paymentSplitter";
    public static final String  OBJ_applyPaymentMethodChanges  = "|id|mainForm:applyPaymentMethodChanges";
    public static final String OBJ_dealerDebitPaymentMethod = "|id|mainForm:paymentMethodDefaultsWrappers:0:dealerDebitPaymentMethod";
    public static final String OBJ_supplierDebitPaymentMethod = "|id|mainForm:paymentMethodDefaultsWrappers:0:supplierDebitPaymentMethod";
    public static final String OBJ_thirdPartyDebitPaymentMethod = "|id|mainForm:paymentMethodDefaultsWrappers:0:thirdPartyDebitPaymentMethod";
    public static final String customerDebitPaymentMethod= "|id|mainForm:paymentMethodDefaultsWrappers:0:customerDebitPaymentMethod";
    public static final String OBJ_dealerCreditPaymentMethod= "|id|mainForm:paymentMethodDefaultsWrappers:0:dealerCreditPaymentMethod";
    public static final String OBJ_supplierCreditPaymentMethod = "|id|mainForm:paymentMethodDefaultsWrappers:0:supplierCreditPaymentMethod";
    public static final String OBJ_thirdPartyCreditPaymentMethod = "|id|mainForm:paymentMethodDefaultsWrappers:0:thirdPartyCreditPaymentMethod";
    public static final String OBJ_customerCreditPaymentMethod = "|id|mainForm:paymentMethodDefaultsWrappers:0:customerCreditPaymentMethod";

    //////////////////////////Additional Details from Dealers////////////////////////////////////////////
    public static final String OBJ_additionalDetails_Tab ="|id|additionalDetailsTab_anchor";
    public static final String AddOrganisationReference_link ="|id|mainForm:addOrganisationReference";
    public static final String OBJ_Customer_Segment ="|id|mainForm:userDefinedFields_Customer_Segment";
    public static final String OBJ_Dealer_Classification="|id|mainForm:userDefinedFields_Dealer_Classification";
    public static final String OBJ_Dealer_Type ="|id|mainForm:userDefinedFields_Dealer_Type";
    public static final String OBJ_Authorised_Main_Dealer_Contact="|id|mainForm:userDefinedFields_Authorised_Main_Dealer_Contact";
    public static final String OBJ_Business_Unit ="|id|mainForm:userDefinedFields_Business_Unit";
    public static final String OBJ_globalDealerSave ="|id|mainForm:globalDealerSave";

    //////////////////////////Dealing Company Settings Details: //////////////////////////
    public static final String OBJ_settingsTab_anchor = "|id|settingsTab_anchor";
    public static final String OBJ_settingsGeneralTab_anchor = "|id|settingsGeneralTab_anchor";
    public static final String OBJ_taxRateJurisdiction = "|id|mainForm:taxRateJurisdiction";
    public static final String OBJ_baseRateJurisdiction = "|id|mainForm:baseRateJurisdiction";
    public static final String OBJ_relationshipIndicator = "|id|mainForm:relationshipIndicator";

    //////////////////////////Dealing Company Bank Details: //////////////////////////
    public static final String DealerBankAccount_tab = "|id|bankTab_anchor";
    public static final String OBJ_addBankAccount = "|id|mainForm:addBankAccount";
    public static final String OBJ_bankAccountType = "|id|mainForm:bankAccountsSet:0:bankAccountType";
    public static final String OBJ_Bank_reference = "|id|mainForm:bankAccountsSet:0:reference";
    public static final String OBJ_bankSortCode = "|id|mainForm:bankAccountsSet:0:bankSortCode";
    public static final String OBJ_accountNumber = "|id|mainForm:bankAccountsSet:0:accountNumber";
    public static final String OBJ_accountName = "|id|mainForm:bankAccountsSet:0:accountName";
    public static final String OBJ_primaryAccount = "|id|mainForm:bankAccountsSet:0:primaryAccount";
    public static final String OBJ_bankdescription = "|id|mainForm:bankAccountsSet:0:description";
    public static final String OBJ_bankName = "|id|mainForm:bankAccountsSet:0:bankBranchName";
    public static final String OBJ_bankBranchName = "|id|mainForm:bankAccountsSet:0:bankBranchName";
    public static final String OBJ_bankAddress = "|id|mainForm:bankAccountsSet:0:bankAddress";
    public static final String OBJ_bankTelephone = "|id|mainForm:bankAccountsSet:0:bankTelephone";
    public static final String DealerContact_PlusIcon = "|id|mainForm:contactsFullSet:0:j_id_4h_hiddenlink";
    public static final String DealerContactForDealingCompany_PlusIcon = "|id|mainForm:contactsFullSet:0:j_id_4j_hiddenlink";


    //////////////////////////System Admin///////////////////////////////////
    public static final String OBJ_DealingCompanySelection = "|id|dealing_company_selection";
    public static final String OBJ_OrganisationIdColumn = "|id|mainForm:organisationTable:0:idColumn";
    public static final String OBJ_incrementSystemDate_Button = "|id|mainForm:incrementSystemDateButton";


    ////////////////////////// Loan Management: //////////////////////////
    public static final String OBJ_LoanManagement_Menu = "|xpath|//ul/li[8]/a";
    public static final String OBJ_CreateLoan_SubMenu = "|id|create_loan";
    public static final String OBJ_StockList_SubMenu = "|id|stock_list";
    public static final String OBJ_No_Supplier= "|id|mainForm:noSupplierButton";
    public static final String OBJ_credit_approval ="|id|credit_approval";
    public static final String OBJ_skipButton ="|id|mainForm:skipButton";

    ////////////////////////// Loan Creation from Loan Management: //////////////////////////
    // SBSA Dealer Selection List:
    public static final String OBJ_Dealerslist_Dropdown = "|id|mainForm:organisationTable:pageSizeSelection";


    //////////////////////////Loan Creation from Loan Management: //////////////////////////
// SBSA Supplier Selection List:
    public static final String OBJ_RenaultSA ="|id|mainForm:organisationTable:0:idColumn";
    public static final String OBJ_TACSA ="|id|mainForm:organisationTable:2:idColumn";
    public static final String OBJ_RefMahindraSA ="|id|mainForm:organisationTable:1:idColumn";
    public static final String OBJ_RefHavalSA ="|id|mainForm:organisationTable:9:idColumn";

    //public static final String OBJ_Dealerslist_Dropdown = "|id|mainForm:organisationTable:pageSizeSelection";
    public static final String OBJ_DealerSelection_AfricaTruck = "||//a[@title='AfricaTruck']";      //Africa Truck (Demo-C & New-C, Commercial)
    public static final String OBJ_DealerSelection_ArnoldChatz = "||//a[@title='ArnoldChatz']";
    public static final String OBJ_DealerSelection_AstonCars = "||//a[@title='AstonCars']";   		//Aston Cars (Courtesy-P & Used-P, Passenger)
    public static final String OBJ_DealerSelection_AutoMania = "||//a[@title='AutoMania']";
    public static final String OBJ_DealerSelection_Avura = "||//a[@title='Avura']";
    public static final String OBJ_DealerSelection_TiffanyCars = "||//a[@title='TiffanyCars']";


    // Finance Plan Selection List:
    public static final String OBJ_FPS_New = "|xpath|//span[normalize-space()='NEW_WHOLESALE']";
    public static final String OBJ_FPS_Demo = "|id|mainForm:selectionTable:3:reference";
    public static final String OBJ_FPS_LCV = "|id|mainForm:selectionTable:8:reference";
    public static final String OBJ_FPS_Courtesy = "|id|mainForm:selectionTable:1:reference";
    public static final String OBJ_FPS_Used = "|xpath|//span[normalize-space()='USED_WHOLESALE']";
    public static final String OBJ_FinancePlanList_Dropdown = "|id|mainForm:selectionTable:pageSizeSelection";
    //public static final String OBJ_HavalDemoP_Link = "||//a[@title='HavalDem-P']";
    public static final String OBJ_HavalDemoP = "|id|mainForm:selectionTable:5:reference";
    public static final String OBJ_HavalDemoPlan = "|id|mainForm:selectionTable:0:reference";
    public static final String OBJ_HavalNewP = "|id|mainForm:selectionTable:7:reference";
    public static final String OBJ_HavalNewPlan = "|id|mainForm:selectionTable:2:reference";
    public static final String OBJ_MahindraDemoP = "|id|mainForm:selectionTable:1:reference";
    public static final String MahindraNewPlan_FP = "|xpath|//span[normalize-space()='MahindraNew-P']";
    public static final String OBJ_UsedP = "|xpath|//span[normalize-space()='Courtesy-UsedP']";
    public static final String OBJ_UsedPlan = "|id|mainForm:selectionTable:12:reference";
    public static final String OBJ_Used_Plan = "|id|mainForm:selectionTable:11:reference";
    public static final String SelectOrganisation_button = "|id|mainForm:selectOrganisationButton";
    public static final String OBJ_selectionTable = "|id|mainForm:selectionTable:pageSizeSelection";
    public static final String OBJ_Select_Button = "|id|mainForm:selectButton";
    public static final String OBJ_reference ="|id|mainForm:reference";
    public static final String OBJ_description ="|id|mainForm:description";
    public static final String OBJ_assetType ="|id|mainForm:assetType";
    public static final String OBJ_facility ="|id|mainForm:facility";
    public static final String OBJ_currency ="|id|mainForm:currency";
    public static final String OBJ_PlanAvailabilityType ="|id|mainForm:dealerPlanAvailabilityType";
    public static final String OBJ_termType ="|id|mainForm:termType";
    public static final String businessProcessPermissions_dropdown ="|id|mainForm:businessProcessPermissions";
    public static final String OBJ_documentProduction ="|id|mainForm:documentProduction";
    public static final String OBJ_business_Process_Permissions="|xpath|//select[@id='mainForm:businessProcessPermissions']";
    public static final String OBJ_document_Production="|xpath|//select[@id='mainForm:documentProduction']";
    public static final String OBJ_addInvoiceButton ="|id|mainForm:addInvoiceButton";
    public static final String OBJ_InvoiceeditButton ="|id|mainForm:invoiceTableplanItem:0:editButton";
    public static final String OBJ_InteresteditButton ="|id|mainForm:interestItemTableplanItem:0:editButton";
    public static final String OBJ_chargingProfile ="|id|mainForm:chargingProfile";
    public static final String OBJ_ItemTableplan_editButton ="|id|mainForm:mainItemTableplanItem:0:editButton";
    public static final String OBJ_businessRules ="|id|mainForm:businessRules";
    public static final String OBJ_interestItemHolder ="|id|mainForm:interestItemHolder";
    public static final String OBJ_collectionNett ="|id|mainForm:scheduleProfile_collectionNett";
    public static final String OBJ_collectionTax ="|id|mainForm:scheduleProfile_collectionTax";
    public static final String FinanceTermsSelect_button ="|id|mainForm:invoiceTableplanItem:0:innerItemTable:0:selectItem";
    public static final String OBJ_addInterestItemButton ="|id|mainForm:addInterestItemButton";
    public static final String OBJ_interestItemTableplanItem ="|id|mainForm:interestItemTableplanItem:0:innerItemTable:0:selectItem";
    public static final String OBJ_addMainItemButton ="|id|mainForm:addMainItemButton";
    public static final String OBJ_mainItemTableplanItem ="|id|mainForm:mainItemTableplanItem:0:innerItemTable:0:selectItem";
    public static final String OBJ_mainItemTableplanItem1 ="|id|mainForm:mainItemTableplanItem:0:innerItemTable:1:selectItem";
    public static final String OBJ_Used_Commercial ="|id|mainForm:mainItemTableplanItem:0:innerItemTable:1:selectItem";
    public static final String OBJ_innerItemTable1="|id|mainForm:additionalItemTableplanItem:0:innerItemTable:1:selectItem";
    public static final String OBJ_innerItemTable2="|id|mainForm:additionalItemTableplanItem:0:innerItemTable:2:selectItem";
    public static final String OBJ_innerItemTable3="|id|mainForm:additionalItemTableplanItem:0:innerItemTable:3:selectItem";
    public static final String OBJ_innerItemTable6="|id|mainForm:additionalItemTableplanItem:1:innerItemTable:6:selectItem";
    public static final String OBJ_innerItemTable7="|id|mainForm:additionalItemTableplanItem:0:innerItemTable:7:selectItem";
    public static final String OBJ_innerItemTable01="|id|mainForm:additionalItemTableplanItem:1:innerItemTable:1:selectItem";
    public static final String OBJ_addDocumentSettingsButton ="|id|mainForm:addDocumentSettingsButton";
    public static final String OBJ_addButton ="|id|mainForm:addButton";
    public static final String OBJ_Invoice="|xpath|//tbody/tr[1]/td[1]/a[1]/span[1]/i[1]";
    public static final String OBJ_applyDocumentChanges ="|id|mainForm:applyDocumentChanges";
    public static final String OBJ_applyButton ="|id|mainForm:applyButton";
    public static final String OBJ_addAdditionalItemButton ="|id|mainForm:addAdditionalItemButton";
    public static final String OBJ_additionalItemTableplanItem ="|id|mainForm:additionalItemTableplanItem:0:innerItemTable:3:selectItem";
    public static final String OBJ_updateButton = "|id|mainForm:updateButton";
    public static final String OBJ_Skip_Button = "|id|mainForm:skipButton";
    public static final String OBJ_InvoiceNumber_TEXTBOX = "|id|mainForm:agreementInvoices:0:invoiceNumber";
    public static final String OBJ_Organisation = "|id|mainForm:organisation";
    public static final String newpassenger_hyperlink = "|id|mainForm:items:0:itemLink";
    public static final String OBJ_Make_Dropdown = "|id|mainForm:j_id_22_2_1_4_1_1_2";
    public static final String OBJ_Model_Dropdown = "|id|mainForm:j_id_22_2_1_4_2_1_2";
    public static final String OBJ_Variant_Dropdown = "|id|mainForm:j_id_22_2_1_4_3_1_2";
    public static final String OBJ_Year_Dropdown = "|id|mainForm:j_id_22_2_1_4_4_1_2";
    public static final String OBJ_MMCodeSelect_HyperLink = "|id|mainForm:j_id_22_2_1_4_5_1_1:0:j_id_22_2_1_4_5_1_2_1_1";
    public static final String OBJ_Populate_Button = "|xpath|//input[@value='Populate']";
    public static final String OBJ_NewWholesale_link = "|xpath|//span[normalize-space()='New Wholesale']";
    public static final String Kelston_dealer = "|id|mainForm:organisationTable:3:idColumn";

    // Item Details of Car:
    public static final String model_textbox = "|id|mainForm:model";
    public static final String make_textbox = "//input[@id='mainForm:make']";
    public static final String derivative_textbox = "|id|mainForm:derivative";

    // Descriptive Data Details of Car:
    public static final String OBJ_Vin_TEXTBOX = "|id|mainForm:data_vin";
    public static final String OBJ_RegistrationNumber_TEXTBOX = "|id|mainForm:data_vrm";
    public static final String OBJ_ModelYear_TEXTBOX = "|id|mainForm:data_modelYear";
    public static final String OBJ_Kilometres = "|id|mainForm:data_mileage";

    // Finance Details of Car:
    public static final String OBJ_GrossCost_TEXTBOX = "|id|mainForm:grossCost";
    public static final String OBJ_TitleReference_TEXTBOX = "|id|mainForm:title_reference"; //For Only Used_Commercial cars

    // Schedules:
    public static final String OBJ_Override_CHECKBOX = "|id|mainForm:alerts:0:alert_override";
    public static final String OBJ_Narrative_TEXTBOX = "|id|mainForm:alerts:0:narrative";
    public static final String OBJ_Accept_BUTTON = "|id|mainForm:update";
    public static final String OBJ_alert_status_Dropdown = "|id|mainForm:alerts:0:alert_status"; //ACTIVE, OVERRIDDEN

    // Loan Confirmation:
    public static final String OBJ_ConfirmLoan_BUTTON ="|id|mainForm:confirmLoan";
    public static final String OBJ_AcceptForFunding_BUTTON = "|id|mainForm:acceptForFunding";
    public static final String OBJ_Details_TAB = "|xpath|//span[@class='SelectedTab FirstTab' and text() = 'Details']";
    public static final String OBJ_TransactionDetails_TAB = "|id|allTransactionHistoryTab_anchor";

    ////////////////////////// Stock List from Loan Management: //////////////////////////
    public static final String OBJ_AssetClear_BUTTON = "|id|stockSearch_apakTableClearButton";
    public static final String OBJ_StockSearch_TEXTBOX = "|id|mainForm:globalSearchInput";
    public static final String OBJ_apakTableClear_Button = "|id|mainForm:stockSearch_apakTableClearButton";
    public static final String OBJ_Remove_Filter = "|xpath|//body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[3]/tbody[1]/tr[1]/td[3]/i[1]";
    public static final String StockSearchIdentification_filter = "|id|stockSearch_identificationFilter";
    public static final String StockDealer_filter = "|id|stockSearch_dealerFilter";
    public static final String OBJ_stockSearchFilter_Input = "|id|stockSearch_identificationFilter_Input";
    public static final String OBJ_identification_Filter = "|xpath|//input[@id='stockSearch_identificationFilter_Input']";
    public static final String OBJ_identification_Tab = "|xpath|//body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[13]/tbody[1]/tr[1]/td[1]";
    public static final String OBJ_identificationFilter_Input = "|xpath|/html[1]/body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[13]/tbody[1]/tr[1]/td[2]/input[1]";
    public static final String OBJ_identification_Input = "|id|stockSearch_identificationFilter_Input";
    public static final String OBJ_closeFilter="|xpath|//body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[3]/tbody[1]/tr[1]/td[3]/i[1]";
    public static final String OBJ_StockSelect_LIST = "|id|mainForm:stockSearch:0:apakTableMultiSelectCheckbox";
    public static final String OBJ_ViewAgreement_BUTTON = "|id|mainForm:viewAgreementButton";
    public static final String Settle_Loan_BUTTON = "|id|mainForm:appropriateAgreementButton";
    public static final String MainSettleLoan_BUTTON = "|id|mainForm:appropriateButton";
    public static final String StockSearchDealer_filter = "|xpath|//td[normalize-space()='Identification:']";
    public static final String StockSearchDealer_Input = "|xpath|//input[@name='stockSearch_identificationFilter_Input']";
    public static final String OBJ_ReverseSettle_BUTTON = "|xpath|//input[@value='Reverse']"; //mainForm:reverseAgreementButton
    public static final String Reverse_button = "|id|mainForm:reverseAgreementButton";
    public static final String OBJ_Deconsign_BUTTON = "|xpath|//input[@value='Deconsign']";
    public static final String OBJ_deconsignAgreement_BUTTON = "|id|mainForm:deconsignAgreementButton";
    public static final String OBJ_Rescind_BUTTON = "|xpath|//input[@value='Rescind']";
    public static final String OBJ_PlanTransfer_BUTTON = "|id|mainForm:transferAgreementButton";
    public static final String OBJ_rescindAgreement_BUTTON = "|id|mainForm:rescindAgreementButton";
    public static final String OBJ_ReceivePayment_BUTTON = "|id|mainForm:paymentReceivedButton"; //From Loan screen
    public static final String SubmitReview_button = "|id|mainForm:submitForReviewButton";

    ////////////////////////// Payment Processing for a Loan: //////////////////////////
    public static final String OBJ_PaymentProcessing_MENU = "|xpath|//ul/li[5]/a[@href='#']";
    public static final String OBJ_QuickReceivePayment_SubMenu = "|id|quick_receive_payment";
    public static final String OBJ_QuickRequestPayment_SubMenu = "|id|quick_request";
    public static final String OBJ_QuickWriteOff_SubMenu = "|id|quick_write_off";
    public static final String OBJ_PaymentOrgType_Dropdown = "|id|mainForm:postingPaymentOrgType"; //Customer, Dealer, Supplier & Third Party
    public static final String OBJ_paymentCategory_Dropdown = "|id|mainForm:paymentCategory";
    public static final String OBJ_effective_Date = "|id|mainForm:effectiveDate";
    public static final String OBJ_paymentCategory= "|xpath|//select[@id='mainForm:paymentCategory']";
    public static final String OBJ_OrgSupplierSearch_BUTTON = "|id|mainForm:autoCompleteSupplier:cashPostingSearchOrgButton";
    public static final String OBJ_OrgDealerSearch_BUTTON = "|id|mainForm:autoCompleteDealer:cashPostingSearchOrgButton";
    public static final String OBJ_SelectSupplier_HavalSA = "|xpath|//a[@title='HavalSA']";
    public static final String OBJ_SelectSupplier_MahindraSA = "|xpath|//a[@title='MahindraSA']";
    public static final String OBJ_Select_BUTTON = "|id|mainForm:selectOrganisationButton";
    public static final String OBJ_Done_BUTTON = "|xpath|//button[contains(text(),'Done')]";
    public static final String OBJ_DebitCredit_Dropdown = "|id|mainForm:debitCredit"; //Debit, Credit
    //public static final String OBJ_GoodwillrrecoverableOther_Dropdown = "|id|mainForm:debitCredit"; //Good will,Irrecoverable,Other
    public static final String OBJ_PaymentSource_Dropdown = "|id|mainForm:paymentSource"; //MVP2 Disbursements - TACSAPrime - Organisation Default
    public static final String CashPosting_textbox = "|id|mainForm:postingAmount";
    public static final String OBJ_WriteOffAmount_TEXTBOX = "|id|mainForm:postingAmount";
    public static final String OBJ_globalSearch_filterTable = "|id|mainForm:cashPostingTransactionTable_globalSearch.filterTable.selected";
    public static final String OBJ_globalSearch ="|id|mainForm:cashPostingTransactionTable:globalSearch.singleInputFilter";
    //public static final String OBJ_SubHeader = "|class|subHeader"; //Available Transactions
    public static final String OBJ_PostingReference_TEXTBOX = "|id|mainForm:postingReference";
    public static final String OBJ_cashPostingTransaction_Table="|xpath|=//input[@id='mainForm:cashPostingTransactionTable:globalSearch']";
    public static final String OBJ_GlobalSearch_Tab= "|xpath|\"//*[@id=\\\"mainForm:internalAccountTransactionTable_globalSearch_Input\\\"]/tbody/tr/td[1]\"";
    public static final String OBJ_GlobalSearch_Table="|xpath|=//html/body/form/div/div[6]/div[5]/div[2]/div[9]/table/thead/tr[2]/td/table/tbody/tr/td[1]/table/tbody/tr/td[1]";//Global Search
    public static final String OBJ_GlobalSearch_Posting= "|id|mainForm:cashPostingTransactionTable:globalSearch";
    public static final String OBJ_GlobalSearch= "|xpath|////input[@globalSearch='Button'])[3]";
    public static final String OBJ_WriteOffPayment = "|id|mainForm:paymentWriteOffButton";
    public static final String AvailableTransactionsGlobalSearch_textbox = "|id|mainForm:cashPostingTransactionTable_globalSearch_Input";
    //public static final String OBJ_GlobalSearch_TEXTBOX = "|xpath|//html/body/form/div/div[6]/div[5]/div/div[13]/table/thead/tr[2]/td/table/tbody/tr/td[1]/table[1]/tbody/tr/td[1]";
    public static final String AvailableTransactionsGlobalSearch_label = "|xpath|/html/body/form/div/main/div[2]/div[10]/table/thead/tr[2]/td/table/tbody/tr/td[1]/table[1]/tbody/tr/td[1]";
    public static final String AvailableTransactionsGlobalSearchbox_textbox = "|id|mainForm:cashPostingTransactionTable:globalSearch";
    public static final String OBJ_SelectAllTransaction_CHECKBOX = "|id|cashPostingTransactionTable_apakTableSelectAllButton";
    //public static final String OBJ_TransactionSelect_CHECKBOX1 = "|xpath|//html/body/form/div/div[6]/div[5]/div/div[13]/table/tbody/tr[1]/td[1]/a/span/i";
    //public static final String OBJ_TransactionSelect_CHECKBOX2 = "|xpath|//html/body/form/div/div[6]/div[5]/div/div[13]/table/tbody/tr[2]/td[1]/a/span/i";
    public static final String AvailableTransaction_checbox1 = "|id|mainForm:cashPostingTransactionTable:0:apakTableMultiSelectCheckbox";
    public static final String AvailableTransaction_checbox2 = "|id|mainForm:cashPostingTransactionTable:1:apakTableMultiSelectCheckbox";
    public static final String AddReceivePayment_button = "|id|mainForm:addTransactionButton";
    public static final String PostReceivePayment_button = "|id|mainForm:cashPostingPostBatchButton";
    public static final String Utilised_label = "|id|mainForm:j_id_4w";

    //////////////////////////CoAuthorization for a Loan: //////////////////////////
    public static final String OBJ_CoAuthorisation_MENU = "|xpath|//ul/li[6]/a[@href='#']";
    public static final String OBJ_ReferralSuspense_SubMenu = "|id|agreement_suspense";
    public static final String OBJ_AlertOverride_SubMenu = "|id|alert_override";
    //public static final String OBJ_Identification_TextBox = "|id|stockSearch_identificationFilter_Input";
    //public static final String OBJ_Identification = "|xpath|//html[1]/body[1]/form[1]/div[1]/main[1]/div[2]/div[8]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[11]/tbody[1]/tr[1]/td[2]/input[1]";
    //public static final String OBJ_stockSearch_Identification= "|cssSelector|#stockSearch_identificationFilter_Input";
    public static final String OBJ_stockSearch_Identification = "|xpath|//input[@id='stockSearch_identificationFilter_Input']";
    public static final String OBJ_Continue_Button="|id|mainForm:completeLoadButton";
    public static final String OBJ_businessProcessReview0 = "|id|mainForm:businessProcessReview:0:apakTableMultiSelectCheckbox";
    public static final String OBJ_AlertItemSelect_CHECKBOX1 = "|xpath|//html/body/form/div/div[6]/div[6]/div[1]/table/thead/tr[1]/td/table/tbody/tr/td[1]/table[1]/tbody/tr/td[1]";
    public static final String OBJ_reProcess_Button = "|id|mainForm:reProcessButton";
    public static final String OBJ_businessProcessReview_Button = "|id|mainForm:businessProcessReview_apakTableClearButton";
    public static final String OBJ_businessProcessReview_Search = "|id|mainForm:businessProcessReview:globalSearch";
    public static final String OBJ_BusinessProcessReview_SubMenu = "|id|business_process_review";
    public static final String OBJ_SelectAllAlertItems_CHECKBOX = "|id|susenseItems_apakTableSelectAllButton";
    public static final String OBJ_filtertable_globalsearch = "|xpath|//html/body/form/div/div[6]/div[6]/div[1]/table/tbody/tr[1]/td[1]/a/span/i";
    public static final String OBJ_AlertStatus_Dropdown = "|id|mainForm:alerts:0:alert_status";
    public static final String OBJ_OverrideAlert_Button = "|id|mainForm:overrideAlertsButton";
    public static final String OBJ_OverrideAll_CHECKBOX = "|id|mainForm:overrideAll";
    public static final String OBJ_NarrativeAll_TEXTBOX = "|id|mainForm:narrativeForAll";
    public static final String OBJ_ApproverComments_TEXTBOX = "|id|mainForm:alerts:0:alert_approverComments";
    public static final String OBJ_ApplyNarrativeAll_Button = "|id|mainForm:applyNarrativeToAllButton";
    public static final String OBJ_ReSubmit_Button = "|id|mainForm:resubmitButton";
    public static final String OBJ_SelectRescindTrans_LIST = "|id|mainForm:businessProcessReview:0:j_id_23";
    public static final String OBJ_ReProcess_Button = "|id|mainForm:reProcessButton";
    public static final String OBJ_Rescind_Button = "|id|mainForm:rescindButton";

    //////////////////////////System Administration for all Functions: //////////////////////////
    public static final String OBJ_SystemAdmin_MENU = "|xpath|//ul/li[4]/a[@href='#']";
    public static final String OBJ_DayEndRunner_SubMenu = "|id|day_end_runner";
    public static final String OBJ_CloseSystem_Button = "|id|mainForm:closeSystemButton";
    public static final String OBJ_DaysToAdvance_TEXTBOX = "|id|mainForm:daysToAdvance";
    public static final String OBJ_IncrementSystemDate_Button = "|id|mainForm:incrementSystemDateButton";
    public static final String OBJ_Progress_Bar = "|xpath|//html/body/form/div/div[6]/div[6]/div/div/div";
    public static final String OBJ_OpenSystem_Button = "|id|mainForm:openSystemButton";
    public static final String OBJ_Opensys_Button ="|xpath|//input[@value='Open System']";

    ////////////////////////LoanSearch////////////////////////////////////////////////////////////////////
    public static final String OBJ_StockSearch_TextBox ="|id|=mainForm:globalSearchInput";
    public static final String OBJ_Search_Button= "|id|=mainForm:globalSearch";
    public static final String OBJ_stockHeader="|class|=stockHeader";
    public static final String OBJ_Options_Link = "|class|=stockSearchMenuItem";
    public static final String OBJ_stockSearchMenuItem= "|id|=optionsLink";
    public static final String OBJ_GLHistory_Button= "|id|=mainForm:glHistoryButton";
    public static final String OBJ_sauAgreement_Button= "|id|=mainForm:sauAgreementButton";
    public static final String OBJ_Reverse_SAU_Options= "|xpath|//input[@id='mainForm:primaryButton']";
    public static final String OBJ_Reverse_Button= "|xpath|//input[@id='mainForm:reverseButton']";
    public static final String OBJ_ReverseSAU_Button= "|id|=mainForm:reverseSauAgreementButton";
    public static final String OBJ_transferAgreement_Button= "|id|=mainForm:transferAgreementButton";
    public static final String OBJ_Demo_ItemLink= "|id|=mainForm:items:0:itemLink";
    public static final String OBJ_Accept= "|id|=mainForm:update";
    //public static final String OBJ_DemoAsset_Button= "|id|=mainForm:selectionTable:0:j_id_36";
    public static final String OBJ_UsedAsset= "|id|=mainForm:selectionTable:0:j_id_3b";
    public static final String OBJ_DemoAsset = "|id|mainForm:selectionTable:0:reference";
    public static final String OBJ_Demo_Asset = "|id|mainForm:selectionTable:1:reference";
    public static final String OBJ_transfer_Button= "|id|=mainForm:transferButton";
    //public static final String OBJ_summaryDisplayDescNomRadio= "|id|=mainForm:summaryDisplayDescNomRadio:1";
    public static final String OBJ_LivestockHeader= "|xpath|//body/form[@id='mainForm']/div[1]/main[1]/div[2]/div[5]/div[2]/div[4]/div[1]/div[1]/div[3]/span[1]";
    public static final String OBJ_DetailsRadio= "|xpath|//body/form[@id='mainForm']/div[1]/main[1]/div[2]/div[4]/div[1]/div[1]/div[2]/div[1]/input[1]";
    public static final String OBJ_trialBalanceSearchButtonLink="|name|=mainForm:trialBalanceSearchButton";
    public static final String OBJ_SearchButtonLink="|id|=mainForm:trialBalanceSearchButtonLink";


    ////////////////////////SundryCreation////////////////////////////////////////////////////////////////////
    public static final String OBJ_Payment_Processing_Menu = "|xpath|//body/form[@id='mainForm']/div[1]/div[4]/div[1]/ul[1]/li[4]/a[1]";
    public static final String OBJ_ReferenceID_Column="|xpath|//thead/tr[3]/th[1]/a[1]";
    public static final String OBJ_dealerTable_page="|xpath|//select[@id='mainForm:dealerTable:pageSizeSelection']";
    public static final String OBJ_SelectOrganisation ="|xpath|//input[@id='mainForm:selectOrganisation']";
    public static final String OBJ_ReferenceID3_HavalSA ="|id|mainForm:dealerTable:3:idColumn";
    public static final String OBJ_ReferenceID2_MahindraSA ="|id|mainForm:dealerTable:2:idColumn";
    public static final String OBJ_StockSearch_apakTableClear_Button ="|id|=mainForm:stockSearch_apakTableClearButton";
    public static final String OBJ_StockSearch="|id|=mainForm:stockSearch:0:j_id_2i";
    public static final String OBJ_Organisation_Selection="|xpath|//select[@id='mainForm:organisationSelection']";
    public static final String OBJ_Sundry_SubMenu = "|id|sundry";
    public static final String OBJ_ReferenceID6_Motolink ="|id|mainForm:dealerTable:6:idColumn";
    public static final String OBJ_ReferenceID4_AstonCars ="|id|mainForm:dealerTable:4:idColumn";
    public static final String OBJ_ReferenceID5_AfricaTruck="|id|mainForm:dealerTable:5:idColumn";
    public static final String OBJ_ReferenceID7_TiffanyCars ="|id|mainForm:dealerTable:7:idColumn";
    public static final String OBJ_InvoiceNumber ="|xpath|//input[@id='mainForm:invoiceNumber']";
    //public static final String OBJ_sundryAgreement_Button="|id|=mainForm:sundryAgreementButton";
    public static final String OBJ_Sundry_BUTTON ="|xpath|//a[@id='mainForm:sundryAgreementButton']";
    public static final String OBJ_LoanManagement="|xpath|//body/form[@id='mainForm']/div[1]/div[4]/div[1]/ul[1]/li[7]/a[1]";
    public static final String OBJ_Options1="|xpath|//html[1]/body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[1]/div[1]/ul[1]/li[1]/div[1]/span[1]']";
    //public static final String OBJ_sundryAgreement_Button = "|xpath|//input[@id='mainForm:sundryAgreementButton']";
    public static final String OBJ_debitCredit="|xpath|//select[@id='mainForm:debitCreditSelection']";//Debit,Credit
    public static final String OBJ_taxSelection_Dropdown="|xpath|//select[@id='mainForm:taxSelection']";//No,Yes
    public static final String OBJ_timingSelection_Dropdown="|xpath|//select[@id='mainForm:timingSelection']";//Immediate/On Acceptance,WithinRollup
    public static final String OBJ_itemCategorySelection_Dropdown="|id|=mainForm:itemCategorySelection";
    public static final String OBJ_costInput="|xpath|//input[@id='mainForm:costInput']";
    public static final String OBJ_addItemButton="|xpath|//input[@id='mainForm:addItemButton']";
    public static final String OBJ_Apply="|xpath|=//input[@id='mainForm:applyButton']";
    public static final String OBJ_Submit_for_Review_Button="|id|mainForm:submitForReviewButton";


    ////////////////////////Dealer Payment///////////////////////////////////////////////////////////////////////////////////////////
    public static final String OBJ_PaymentProcessing ="|id|payment_processing";
    public static final String OBJ_DealerPayment_SubMenu ="|id|dealer_payment";
    public static final String OBJ_Create_BUTTON="|id|mainForm:createCashPostingBatchButton"; //Dealer,
    //public static final String OBJ_globalSearch_OrganisationTable="|id|mainForm:organisationTable:globalSearch";// Global Search";
    //public static final String OBJ_globalSearch_OrganisationTable="|id|mainForm:organisationTable_globalSearch";// Global Search";
    public static final String OBJ_globalSearch_OrganisationTable="|id|mainForm:organisationTable_globalSearch_Input";
    public static final String OBJ_globalSearch_TextBox="|id|mainForm:organisationTable:globalSearch";
    //public static final String OBJ_globalSearch_OrganisationTable="|xpath|/html[1]/body[1]/form[1]/div[1]/main[1]/div[2]/div[4]/div[1]/table[1]/thead[1]/tr[2]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/table[1]/tbody[1]/tr[1]/td[2]/input[1]";
    public static final String OBJ_internalAccount_TextBox="|id|mainForm:internalAccountTransactionTable:globalSearch";
    public static final String OBJ_DealerName_TEXTBOX = "|id|mainForm:data_DealerName";//driver.get().findElement(By.xpath("xpath")).sendKeys(Keys.ENTER);
    public static final String OBJ_organisationTable_apakTableSearchButton="|id|=mainForm:organisationTable_apakTableSearchButton";
    public static final String OBJ_Table_SizeSelection = "|id|mainForm:organisationSelectionTable:pageSizeSelection";
    public static final String MahindraSA_supplier = "|id|mainForm:organisationTable:0:idColumn";
    //public static final String OBJ_idColumn_List="|id|idColumn";
    public static final String OBJ_organisationTable_companyNameColumn="|id|mainForm:organisationTable:0:companyNameColumn";
    public static final String OBJ_tradingName_Column="|id|tradingNameColumn";
    public static final String OBJ_selectOrganisation_BUTTON = "|id|mainForm:selectOrganisationButton";
    public static final String OBJ_pageSizeSelection="|id|mainForm:OutstandingDetailed:pageSizeSelection";
    public static final String OBJ_SelectDealer_PentaMenlyn="|id|mainForm:selectOrganisationButton";
    public static final String OBJ_SelectDealer_HERTZ="|id|mainForm:selectOrganisationButton";
    public static final String OBJ_PageRecordsInfo="|class|PageRecordsInfo";
    public static final String OBJ_addSelectedItems_Button="|name|mainForm:addSelectedItemsButton";
    public static final String OBJ_paymentConfirm_Button="|id|mainForm:paymentConfirmButton";
    public static final String OBJ_PageSizeSelection_Dropdown="|id|mainForm:OutstandingDetailed:pageSizeSelection";//100
    public static final String OBJ_MessageText= "|id|= mainForm:MessageText";

    ////////////////////////Attaching of same name Document//////////////////////////
    public static final String OBJ_globalSearch_Input ="|id|=mainForm:globalSearchInput";
    public static final String OBJ_globalSearch_field_Button ="|id|mainForm:globalSearch.fieldButton";
    public static final String OBJ_viewAgreement_Button ="|id|mainForm:viewAgreementButton";
    public static final String OBJ_agreementViewloanNotesadd_Button ="|id|mainForm:agreementViewloanNotesaddButton";
    public static final String OBJ_loanNotesnoteFileUpload_trigger_Button ="|id|loanNotesnoteFileUpload_trigger";
    public static final String OBJ_agreementViewnotesFileUpload_Button = "|xpath|//input[@id='mainForm:agreementViewloanNotesnotes:0:agreementViewnotesFileUpload:loanNotesnoteFileUpload_trigger']";
    public static final String OBJ_DialogueBox ="|id|DialogueBox";
    public static final String OBJ_AddFile_Button = "|xpath|//input[@value='AddFile']";
    public static final String OBJ_Filename = "|xpath|//input[@value='Filename']";
    public static final String OBJ_loanNotessave_Button ="|id|mainForm:agreementViewloanNotesnotes:0:loanNotessaveButton";


    /////////////////////////////Reporting//////////////////////////////////////////////
    public static final String OBJ_Reports_Menu ="|xpath|//ul/li[7]/a";
    public static final String OBJ_Reporting_SubMenu ="|id|reporting";
    public static final String OBJ_DailyReports="|class|SelectedTab FirstTab";
    public static final String OBJ_LMSReport ="|id|mainForm:stock_movement_report_group_global:LOAN_MOVEMENT_SUMMARY_REPORT:download_EXCEL";
    public static final String OBJ_SMSReport ="|id|mainForm:stock_movement_report_group_global:STOCK_MOVEMENT_SUMMARY:download_EXCEL";
    public static final String OBJ_DAAReport ="|id|mainForm:arrears_report_group_global:DELINQUENCY_AND_AGEING:download_EXCEL";
    public static final String OBJ_RAReport ="|id|mainForm:cash_management_report_group_global:REMITTANCE_ADVICE:download_PDF";
    public static final String OBJ_RADCReport ="|id|mainForm:cash_management_report_group_global:REMITTANCE_ADVICE_DEALER_CREDIT_ONLY:download_PDF";
    public static final String OBJ_CUEReport ="|id|mainForm:credit_risk_report_group_global:CREDIT_UTILISATION_EXTRACT:download_EXCEL";
    public static final String OBJ_generated_Status ="|id|mainForm:reportQueueTableId:0:generationStatus";
    public static final String OBJ_generationStatus ="|id|mainForm:dailyGlobal:reportQueueTableId:0:generationStatus";
    public static final String OBJ_download_buttonid ="|id|mainForm:dailyGlobal:downloadFromQueueButtonId";
    public static final String PassengerServiceFeeSelect_button ="|id|mainForm:additionalItemTableplanItem:0:innerItemTable:3:selectItem";
    public static final String BikerServiceFeeSelect_button ="|id|mainForm:additionalItemTableplanItem:0:innerItemTable:6:j_id_lh_2_1";


    /////////////////////////////Credit Approval//////////////////////////////////////////////
    public static final String OBJ_createButton1 ="|id|mainForm:createButton";
    public static final String motorlink_link ="|id|mainForm:organisationSelectionTable:40:idColumn";//Motolink
    public static final String OBJ_idColumn7="|id|mainForm:organisationTable:7:idColumn";//Kelston
    /////////////////////////////Suppliers on Credit Approval//////////////////////////////////////
    public static final String OBJ_idColumn0="|id|mainForm:organisationTable:0:idColumn";//RenaultSA
    public static final String OBJ_idColumn1="|id|mainForm:organisationTable:1:idColumn";//TACSA
    public static final String OBJ_idColumn2="|id|mainForm:organisationTable:2:idColumn";//MahindraSA
    public static final String OBJ_idColumn3="|id|mainForm:organisationTable:3:idColumn";//HavalSA
    public static final String OBJ_idColumn4="|id|mainForm:organisationTable:4:idColumn";//HyundaiSA
    public static final String OBJ_idColumn5="|id|mainForm:organisationTable:5:idColumn";//PeugeotCitroenSA
    //public static final String OBJ_columnHeader ="|class|columnHeader apakTableTD";
    public static final String OBJ_DealerSelection_Motolink = "|xpath|//a[@title='Motolink']";
    public static final String OBJ_idColumn0_Motolink ="|id|mainForm:organisationTable:0:idColumn";
    public static final String KelstonQ_Dealer ="|xpath|//span[normalize-space()='KelstonQ']";
    public static final String BMWDealerGroup ="|xpath|//span[normalize-space()='BMW Group']";
    public static final String OBJ_idColumn9_AstonCars ="|id|mainForm:organisationTable:9:idColumn";
    public static final String OBJ_idColumn5_Avura ="|id|mainForm:organisationTable:5:idColumn";
    public static final String OBJ_idColumn1_TiffanyCars ="|id|mainForm:organisationTable:1:idColumn";
    public static final String OBJ_idColumn8_MadibengAuto ="|id|mainForm:dealerTable:8:idColumn";
    public static final String OBJ_GROUP1AUTO ="|id|mainForm:organisationTable:92:idColumn";
    public static final String OBJ_planRefId4 ="|id|mainForm:id_planTable:4:planRefId";
    public static final String OBJ_planRefId ="|id|mainForm:id_planTable:0:planRefId";//Mahindra-CourtesyP
    public static final String OBJ_planRefId1 ="|id|mainForm:id_planTable:1:planRefId";//MahindraDem-P
    public static final String OBJ_planRefId2 ="|id|mainForm:id_planTable:2:planRefId";//MahindraDemo-LCV
    public static final String OBJ_planRefId11 ="|id|mainForm:id_planTable:11:planRefId";
    public static final String OBJ_planRefId5 ="|id|mainForm:id_planTable:5:planRefId";
    public static final String OBJ_idColumn15 ="|id|mainForm:organisationTable:15:idColumn";
    public static final String OBJ_idColumn11 ="|id|mainForm:organisationTable:11:idColumn";
    public static final String OBJ_idplanTable_globalSearch ="|id|mainForm:id_planTable:globalSearch";
    public static final String OBJ_vrm_TEXTBOX ="|id|mainForm:data_vrm";
    public static final String OBJ_selectButton ="|id|mainForm:selectButton";
    public static final String OBJ_SupplierName_TEXTBOX = "|id|mainForm:data_SupplierName";//driver.get().findElement(By.xpath("xpath")).sendKeys(Keys.ENTER);
    public static final String OBJ_Update_button ="|id|mainForm:update";
    public static final String OBJ_main ="|id|main";

    /////////////////////////////Dealer Portal//////////////////////////////////////////////
    public static final String OBJ_AccountEnquiry_Menu = "|xpath|//ul/li[9]/a";
    public static final String OBJ_DealerSelection_SubMenu ="|id|dealer_selection";
    public static final String OBJ_DealerSelection_WOODFORD = "|xpath|//a[@title='WOODFORD']";
    public static final String OBJ_IdColumn48 ="|id|mainForm:organisationTable:48:idColumn";
    public static final String OBJ_IdColumn44 ="|id|mainForm:organisationTable:44:idColumn";
    public static final String OBJ_IdColumn60 ="|id|mainForm:organisationTable:60:idColumn";//PACECARRENTAL
    public static final String OBJ_IdColumn62 ="|id|//*[@id=\"mainForm:organisationTable:60:companyNameColumn\"]";//ONBOARDDEALERT3
    public static final String OBJ_IdColumn63 ="|id|mainForm:organisationTable:63:idColumn";//LUFOCARSTEST
    public static final String OBJ_organisationTable ="|id|mainForm:organisationTable";
    public static final String OBJ_LUFUNOCARSTEST= "|xpath|//span[@id='mainForm:organisationTable:62:idColumn']";
    public static final String OBJ_LUFUCARSTEST_01="|xpath|(//span[text()='LUFOCARSTEST'])[1]";
    public static final String OBJ_LUFUCARS="|xpath|/html[1]/body[1]/form[1]/div[1]/main[1]/div[2]/div[3]/table[1]/tbody[1]/tr[63]/td[2]/a[1]/span[1]";
    public static final String OBJ_SelectCheckbox60 ="|id|mainForm:organisationTable:60:apakTableMultiSelectCheckbox";
    public static final String OBJ_IdColumn61 ="|id|mainForm:organisationTable:61:idColumn";
    public static final String OBJ_IdColumn27 ="|id|mainForm:organisationSelectionTable:27:idColumn";
    public static final String OBJ_IdColumn30 ="|id|mainForm:organisationSelectionTable:30:idColumn";
    public static final String OBJ_NextButton ="|id|apakTableGoNextButton";
    public static final String OBJ_amendButton ="|id|mainForm:amendButton";
    public static final String OBJ_ReferenceId ="|id|idColumn";
    public static final String OBJ_idColumn_Link ="|id|mainForm:organisationTable:52:idColumn_Link";
    public static final String OBJ_organisationTable_nameFilter_Input="|id|organisationTable_nameFilter_Input";
    public static final String OBJ_createCashPostingButton ="|id|mainForm:createCashPostingBatchButton";
    public static final String OBJ_paymentConfirmButton ="|id|mainForm:paymentConfirmButton";
    //public static final String OBJ_organisationTable_idFilter_Input ="|id|organisationTable_idFilter_Input";
    //public static final String OBJ_companyNameColumn ="|id|mainForm:organisationTable:52:companyNameColumn";

    /////////////////////////////Supplier Portal//////////////////////////////////////////////
    public static final String OBJ_Supplier_SubMenu ="|id|suppliers";
    public static final String OBJ_contactFS4a ="|xpath|//a[@id='mainForm:contactsFullSet:0:j_id_4a_hiddenlink']";
    public static final String SupplierContact_PlusIcon ="|id|mainForm:contactsFullSet:0:j_id_4g_hiddenlink";
    public static final String OBJ_addOrganisation_Reference ="|id|mainForm:addOrganisationReference";
    public static final String OBJ_Org_reference ="|id|mainForm:organisationReferencesSet:0:reference";
    public static final String OBJ_referenceType ="|id|mainForm:organisationReferencesSet:0:referenceType";
    public static final String OBJ_referencingOrg ="|id|mainForm:organisationReferencesSet:0:referencingOrg";
    public static final String OBJ_Org_description ="|id|mainForm:organisationReferencesSet:0:description";
    public static final String OBJ_globalSupplierSave ="|id|mainForm:globalSupplierSave";
    public static final String OBJ_SupplierListDrop_down ="|id|mainForm:organisationTable:pageSizeSelection";
    public static final String OBJ_idColum0_Supplier ="|id|mainForm:organisationTable:0:idColumn";//RenaultSA
    public static final String OBJ_idColum1_Supplier ="|id|mainForm:organisationTable:1:idColumn";//TACSA
    public static final String OBJ_idColum2_Supplier ="|id|mainForm:organisationTable:2:idColumn";//MahindraSA
    public static final String OBJ_idColum3_Supplier ="|id|mainForm:organisationTable:3:idColumn";//HavalSA
    public static final String OBJ_idColum4_Supplier ="|id|mainForm:organisationTable:4:idColumn";//HyundaiSA
    public static final String OBJ_idColum33_Supplier ="|id|mainForm:organisationTable:33:idColumn";//TATASATest


    ////////////////////////////////////////////Dealer_Supplier Group////////////////////////////////////////////////
    public static final String OBJ_groups ="|id|groups";
    public static final String OBJ_createGroup ="|id|mainForm:createGroup";
    public static final String OBJ_editMembers_Button ="|id|mainForm:editMembersButton";
    public static final String OBJ_descriptiveName ="|id|mainForm:descriptiveName";
    public static final String GroupType_dropdown ="|id|mainForm:type";
    public static final String OBJ_organisationType ="|id|mainForm:organisationType";
    public static final String OBJ_accept ="|id|mainForm:acceptButton";
    public static final String GroupUpdateSave_button ="|id|mainForm:updateButton";

    ////////////////////////////////////////////////Dealing Company from Wizard////////////////////////////////////////////////
    public static final String OBJ_createByWizard_Button ="|id|mainForm:createByWizardButton";
    public static final String Region_dropdown ="|id|mainForm:region";
    public static final String OBJ_CURRENCIES_1="|id|mainForm:CURRENCIES_1";
    public static final String OBJ_Currencies1="|class|=ui-icon ui-icon-triangle-2-n-s";
    public static final String OBJ_Currencies01="|name|=mainForm:CURRENCIES_1";
    public static final String OBJ_Currencies ="|xpath|//tbody/tr[2]/td[2]/span[1]/button[1]/span[1]";
    public static final String OBJ_Option_ZAR="|id|ui-multiselect-mainForm:CURRENCIES_1-option-ZAR";
    public static final String OBJ_Outside_box="|id|main";
    public static final String DealerCompanyReference_textbox ="|id|mainForm:reference";
    public static final String DealerCompanyName_textbox ="|id|mainForm:companyName";
    public static final String DealerTradingAs_textbox ="|id|mainForm:tradingName";
    public static final String DealerCompanyReg_textbox ="|id|mainForm:companyRegistrationNumber";
    public static final String DealerCompanyVAT ="|id|mainForm:companyVATNumber";
    public static final String OBJ_company_VATNumber ="|id|mainForm:companyVATNumber";
    public static final String OBJ_trading_Name ="|id|mainForm:tradingName";
    public static final String OBJ_button_0 ="|id|mainForm:button-0";
    public static final String DealerContactHonorific_textbox ="|id|mainForm:contactsFullSet:0:title";
    public static final String DealerContactFirstName_textbox ="|id|mainForm:contactsFullSet:0:firstName";
    public static final String DealerContactSurname_textbox ="|id|mainForm:contactsFullSet:0:surname";
    public static final String DealerContactPosition ="|id|mainForm:contactsFullSet:0:position";
    public static final String DealerContactPhoneNumber_textbox ="|id|mainForm:contactsFullSet:0:telephoneNo";
    public static final String DealerContactMobileNumber_textbox ="|id|mainForm:contactsFullSet:0:mobileNo";
    public static final String DealerContactEmail_textbox ="|id|mainForm:contactsFullSet:0:email";
    public static final String DealerContactStreet_textbox ="|id|mainForm:contactsFullSet:0:address_addressLine1";
    public static final String DealerContactLocality_textbox ="|id|mainForm:contactsFullSet:0:address_addressLine2";
    public static final String DealerContactTown_textbox ="|id|mainForm:contactsFullSet:0:address_addressLine3";
    public static final String DealerContactCounty_textbox ="|id|mainForm:contactsFullSet:0:address_addressLine4";
    public static final String DealerContactPostCode_textbox ="|id|mainForm:contactsFullSet:0:address_postcode";
    public static final String DealerContactCountry_textbox ="|id|mainForm:contactsFullSet:0:address_country";
    public static final String OBJ_button_2="|id|mainForm:button-2";
    public static final String BankSortCode_textbox ="|id|mainForm:bankAccountsSet:0:bankSortCode";
    public static final String BankAccountNumber_textbox ="|id|mainForm:bankAccountsSet:0:accountNumber";
    public static final String BankName_textbox ="|id|mainForm:bankAccountsSet:0:bankName";
    public static final String BankAccountReference_textbox ="|id|mainForm:bankAccountsSet:0:reference";
    public static final String BankAccountName_textbox ="|id|mainForm:bankAccountsSet:0:accountName";
    public static final String OBJ_PROCESSING_REFERENCE_5_0 ="|id|mainForm:question-PROCESSING_REFERENCE_5_0";
    public static final String OBJ_PROCESSING_REFERENCE_TYPE_6_0 ="|id|mainForm:question-PROCESSING_REFERENCE_TYPE_6_0";
    public static final String OBJ_button_2_Next ="|id|mainForm:button-2";
    public static final String OBJ_Skip_button ="|id|mainForm:button-2";
    public static final String OBJ_button_1_Next="|id|mainForm:button-1";
    public static final String OBJ_partition ="|id|mainForm:partition";
    public static final String OBJ_button_1_Apply ="|id|mainForm:button-1";
    public static final String OBJ_Confirm_Apply ="|xpath|//input[@id='mainForm:button-1']";
    public static final String OBJ_Apply_Button="|name|=mainForm:button-1";

    /////////////////////////////Work//////////////////////////////////////////////
    public static final String OBJ_Work_Menu = "|xpath|//body/form[@id='mainForm']/div[1]/div[4]/div[1]/ul[1]/li[3]/a[1]";
    public static final String OBJ_WorkMenu = "|xpath|//body/form[@id='mainForm']/div[1]/div[5]/div[1]/ul[1]/li[3]/a[1]";
    public static final String OBJ_work ="|id|work";
    public static final String OBJ_workadmin_SubMenu ="|id|work_admin";
    public static final String OBJ_edit_button ="|id|mainForm:editButton";
    public static final String WorkCategory_DropDown ="|id|mainForm:filterWorkCategory";
    public static final String OBJ_assignedTo_Dropdown ="|id|mainForm:filterAssignedTo";
    public static final String OBJ_assignedTo_TesterCSManager = "|xpath|//option[text() = 'TesterCSManager']";
    public static final String OBJ_assignedTo_BEManagerT = "|xpath|//option[text() = 'BEManagerT']";
    public static final String OBJ_Assign ="|id|mainForm:assign";
    public static final String OBJ_Status_Dropdown ="|id|mainForm:status";
    public static final String OBJ_Change_button ="|id|mainForm:changeButton";

    ////////////////////////TermManagement////////////////////////////////////////////////////////////////////
    public static final String OBJ_Charging_Profile_Amend ="|id|mainForm:adhocAgreementButton";
    public static final String OBJ_Charging_Timing="|id|mainForm:chargingTimingsList:0:startDate";
    //public static final String OBJ_Date="|xpath|//body[1]/div[2]/div[1]/table[1]/tbody[1]/tr[4]/td[3]/a[1]";
    public static final String OBJ_selectDay ="|xpath|//td[@data-handler='selectDay']/a[text()='20']";
    public static final String OBJ_Next ="|xpath|//td[@data-handler='Next']";
    //public static final String OBJ_selectMonth ="|xpath|//body/div[@id='ui-datepicker-div']/div[1]/div[1]/div[1]/select[1]";
    public static final String OBJ_Month="|class|=ui-datepicker-month";
    public static final String OBJ_Year="|class|=ui-datepicker-year";
    public static final String OBJ_Extension_button="|id|mainForm:agreementExtensionButton";
    public static final String OBJ_termExtension_Length="|id|mainForm:termExtensionLength";
    public static final String OBJ_Apply_term ="|id|mainForm:termExtensionLengthButton";
    public static final String OBJ_Extend ="|id|mainForm:extensionButton";
    //public static final String OBJ_Next="|class|=ui-icon ui-icon-circle-triangle-e";
    //public static final String OBJ_Month ="|xpath|//td[@data-handler='selectMonth'/a[text()='June']";
    //public static final String OBJ_Year ="|xpath|//td[@data-handler='selectYear']/a[text()='2025']";
    //public static final String OBJ_selectYear ="|xpath|//body/div[@id='ui-datepicker-div']/div[1]/div[1]/div[1]/select[2]";


    ////////////////////////////////////Credit Line////////////////////////////////////////////////
    public static final String OBJ_credit_line_tab ="|id|creditLimitTab_anchor";
    public static final String OBJ_creditLimit_Create_Button="|id|mainForm:creditLimitCreateButton";
    public static final String OBJ_creditreference = "|id|mainForm:reference";
    public static final String OBJ_creditcurrency = "|id|mainForm:currency";
    public static final String OBJ_creditlimit = "|id|mainForm:limit";
    public static final String OBJ_creditlimit_Top_Overview = "|id|mainForm:creditLimitOverview:0:name";
    public static final String OBJ_creditlimit_Overview = "|id|mainForm:creditLimitOverview:1:name";
    public static final String OBJ_creditLine_Edit_Button = "|id|mainForm:creditLineEditButton";
    public static final String OBJ_ValueYesButton = "|id|NegativeCreditlineValueYesButton";
    public static final String OBJ_name = "|id|mainForm:name";
    public static final String OBJ_Type = "|id|mainForm:calculationType";
    public static final String OBJ_startDate = "|id|mainForm:startDate";
    public static final String OBJ_endDate = "|id|mainForm:endDate";
    public static final String OBJ_reviewDate = "|id|mainForm:reviewDate";
    public static final String OBJ_datepicker_month="|class|=ui-datepicker-month";
    public static final String OBJ_datepicker_year="|class|=ui-datepicker-year";
    public static final String OBJ_multiselect="|class|ui-multiselect ui-widget ui-state-default ui-corner-all";
    public static final String OBJ_Facilities="|xpath|//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]";
    //public static final String OBJ_Asset_Type="|xpath|//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]";
    public static final String OBJ_DEMO = "|id|ui-multiselect-mainForm:facilities-option-DEMO";
    public static final String OBJ_NEW = "|id|ui-multiselect-mainForm:facilities-option-NEW";
    public static final String OBJ_USED = "|id|ui-multiselect-mainForm:facilities-option-USED";
    public static final String OBJ_Car = "|id|ui-multiselect-mainForm:assetTypes-option-Car";
    public static final String OBJ_HCV = "|id|ui-multiselect-mainForm:assetTypes-option-HCV";
    public static final String OBJLCV = "|id|ui-multiselect-mainForm:assetTypes-option-LCV";
    public static final String OBJ_assetDiv = "|id|mainForm:assetDiv";
    public static final String OBJ_PRI = "|id|ui-multiselect-mainForm:tagsSortedSet-option-PRI";
    public static final String OBJ_applyRisk = "|id|mainForm:applyRisk";
    public static final String OBJ_NonSupplierLoans = "|id|mainForm:validForNonSupplierLoans";
    public static final String OBJ_TATASATest= "|id|ui-multiselect-mainForm:suppliers-option-TATASATest";
    public static final String OBJ_HavalSA = "|id|ui-multiselect-mainForm:suppliers-option-HavalSA";
    public static final String OBJ_MahindraSA= "|id|mainForm:organisationTable:1:companyNameColumn";
    public static final String OBJ_AssetTypes="|xpath|//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[2]/td[2]/span[1]/button[1]/span[2]";
    public static final String OBJ_Tags="|xpath|//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[1]/table[1]/tbody[1]/tr[3]/td[2]/span[1]/button[1]/span[2]";
    //public static final String OBJ_Suppliers="|class|=ui-multiselect ui-widget ui-state-default ui-corner-all";
    public static final String OBJ_Suppliers="|xpath|//body[1]/form[1]/div[1]/main[1]/div[2]/div[5]/div[2]/div[3]/div[2]/div[2]/table[1]/tbody[1]/tr[1]/td[2]/span[1]/button[1]/span[2]";
    public static final String OBJ_creditLine_Create_Button="|id|mainForm:creditLineCreateButton";
    public static final String OBJ_creditLimit_SaveLimit="|id|mainForm:creditLimitSaveLimit";



    ////////////////////////////Supp Orgs and Limits////////////////////////////////////
    public static final String OBJ_companyNameColumn1="|id|mainForm:organisationTable:1:companyNameColumn";
    //public static final String OBJ_Column62="|id|mainForm:organisationTable:62:idColunm";
    public static final String OBJ_companyNameColumn62="|id|mainForm:organisationTable:62:companyNameColumn";
    public static final String OBJ_companyNameColumn3="|id|mainForm:organisationTable:3:companyNameColumn";
    public static final String OBJ_companyNameColumn5="|id|mainForm:organisationTable:5:companyNameColumn";
    public static final String OBJ_companyNameColumn4="|id|mainForm:organisationTable:4:companyNameColumn";

    ////////////////////////// Application Logout //////////////////////////
    public static final String OBJ_Logout_BUTTON = "|id|mainForm:logout";

}
