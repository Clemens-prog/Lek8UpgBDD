Feature:

  Scenario:
    Given I am at webshop
    When I click on the "book"
    Then I confirm that I have the "Demo Web Shop. Products tagged with 'book'"

  Scenario Outline:
    Given I am at webshop
    When I click on the <category>
    Then I confirm that I have the <titel>
    Examples:
      | category      | titel                        |
      | "Books"       | "Demo Web Shop. Books"       |
      | "Computers"   | "Demo Web Shop. Computers"   |
      | "Electronics" | "Demo Web Shop. Electronics" |

