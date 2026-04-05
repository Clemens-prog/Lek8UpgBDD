Feature: Basketball homepage registration

  Scenario: Registre on homepage
    Given I am filling out the form
    When I click on confirm and join button
    Then I got confirmation

  Scenario: Registre on homepage missing last name
    Given I am filling out the form
    When I delete last name and click on confirm and join button
    Then I got confirmation missing last name

  Scenario: Registre on homepage password doesn't match
    Given I am filling out the form
    When I mismatch password and click on confirm and join button
    Then I got confirmation that password is wrong

  Scenario: Registre on homepage tearms and condition is not checked
    Given I am filling out the form
    When I uncheck terms and condition and click on confirm and join button
    Then I got confirmation that terams and condition is not checked


  Scenario Outline: Registre on homepage with different
    Given I am filling out the form with <webdriver>
    When I click on confirm and join button
    Then I got confirmation
    Examples:
      | webdriver |
      | "Firefox" |
      | "Chrome"  |
      | "Edge"    |