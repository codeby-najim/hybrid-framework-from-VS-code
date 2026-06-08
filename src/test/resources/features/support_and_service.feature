@regression @functional @ui
Feature: Customer Support and Service Pages
  As a customer
  I want to access customer support resources
  So that I can get help with my questions and concerns

  Background:
    Given user is on the Ashley Furniture homepage
    And page is fully loaded

  @smoke @support
  Scenario: Access Help & Support page
    When user clicks on "Help & Support" link in footer
    Then Help & Support page should load
    And support options should display
    And contact information should be visible

  @support @functional
  Scenario: View FAQ section
    Given user is on Help & Support page
    Then FAQ section should display
    And frequently asked questions should be listed
    When user clicks on a question
    Then answer should expand/display

  @support @functional
  Scenario: Contact customer service options
    Given user is on Help & Support page
    Then multiple contact options should display:
      | Phone support       |
      | Email support       |
      | Chat support        |
      | Contact form        |

  @support @functional
  Scenario: Live chat support availability
    Given user is on any product page
    When user looks for live chat widget
    Then live chat icon should be visible in corner
    When user clicks chat icon
    Then chat window should open
    And agent availability message should show

  @support @functional
  Scenario: View shipping information
    Given user is on Help & Support page
    When user clicks on "Shipping Information"
    Then shipping page should load
    And shipping rates should display
    And delivery timeframes should show:
      | Standard Shipping  |
      | Express Shipping   |
      | Overnight Shipping |

  @support @functional
  Scenario: View return policy
    Given user is on Help & Support page
    When user clicks on "Returns Policy"
    Then returns page should load
    And return window should display (30 days)
    And return instructions should appear
    And RMA form should be available

  @support @functional
  Scenario: View warranty information
    Given user is on Help & Support page
    When user clicks on "Warranty Information"
    Then warranty page should load
    And warranty details should display
    And warranty coverage should explain what is covered

  @support @functional
  Scenario: Access store locator
    Given user is on Help & Support page
    When user clicks on "Find a Store"
    Then store locator page should load
    When user enters zip code "85001"
    And user clicks search
    Then nearby stores should display on map
    And store details should show:
      | Store address      |
      | Phone number       |
      | Store hours        |
      | Available services |

  @support @functional
  Scenario: Browse about us page
    Given user is on Help & Support page
    When user clicks on "About Ashley Furniture"
    Then About Us page should load
    And company history should display
    And mission statement should show
    And company values should display

  @support @functional
  Scenario: Access careers page
    Given user is on Help & Support page
    When user clicks on "Careers"
    Then careers page should load
    And current job openings should display
    And application instructions should appear

  @support @functional
  Scenario: View credit card options
    Given user is on Help & Support page
    When user clicks on "Financing Options"
    Then financing page should load
    And available financing programs should display
    And monthly payment calculator should appear
    And apply now link should be visible

  @support @functional
  Scenario: Subscribe to newsletter from support page
    Given user is on Help & Support page
    When user scrolls to newsletter section
    And user enters email "customer@example.com"
    And user clicks Subscribe
    Then subscription confirmation should display
    And success message should appear

  @support @functional
  Scenario: Access special programs
    Given user is on Help & Support page
    Then special programs section should display
    And available programs should show:
      | Military discount   |
      | Student discount    |
      | Senior discount     |
      | Loyalty program     |

  @support @functional
  Scenario: View frequently bought together section
    Given user is on Help & Support page
    When user views bundle deals section
    Then bundled product sets should display
    And savings amount should show
    And "Learn More" link should appear for each bundle

  @support @negative
  Scenario: Contact form validation
    Given user is on support contact form
    When user clicks Submit without filling required fields
    Then validation errors should display
    And "Name is required" message should show
    And "Email is required" message should show

  @support @functional
  Scenario: Social media links accessible
    Given user is on any page
    Then social media icons should be visible in footer
    When user clicks Facebook icon
    Then Facebook page should open in new tab
    When user clicks Instagram icon
    Then Instagram page should open in new tab

  @support @functional
  Scenario: Privacy policy accessible
    Given user is on the website
    When user clicks on "Privacy Policy" link
    Then privacy policy page should load
    And data usage practices should explain
    And cookie policy should display