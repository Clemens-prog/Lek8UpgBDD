Feature: TodoList
  One should be able to add task to a list and be able to check task that have been done
  Background: Start every test with
    Given I have a list
    #Given I have a task "Handla"

  Scenario: User should be able to add a task to the list
   # Given I have a task "Handla"
    When I add a task to the list
    Then I got a task in the list

    Scenario: User should be able to finish a task
     # Given I have a task "Handla"
      When I add a task to the list
      When I checked the task 0
      Then I got a task in 0 the list checked

      Scenario: User add several tasks to the list
        Given I have a list
        When I add "Laga bil" to the list
        And I add "Laga bil" to the list
        And I add "Göra läxa" to the list
        And I add "Träna" to the list
        Then I check how many item have been added
        Then I check how many item have been added

  Scenario: User add several tasks to the list and check done tasks
    Given I have a list
    When I add "Laga mat" to the list
    And I add "Laga bil" to the list
    And I add "Göra läxa" to the list
    And I add "Träna" to the list
    Then I check done task 1
    And I check done task 3
    And I check which task I have done

  Scenario: User add several tasks to the list and check done
    Given I have a list
    When I add "Laga mat" to the list
    And I add "Laga bil" to the list
    And I add "Göra läxa" to the list
    And I add "Träna" to the list
    Then I check done task 1
    And I check done task 3
    And I check done task 3
    And I check which task I have done
    And I check which task I have done

  Scenario: User add several tasks to the list and check done item
    Given I have a list
    When I add "Laga mat" to the list
    And I add "Laga bil" to the list
    And I add "Göra läxa" to the list
    And I add "Träna" to the list
    Then I check done task 1
    And I check done task 0
    And I check done task 2
    And I check done task 3
    And I check which task I have done
    And I got a task in 4 the list checked

  Scenario: How many finished task have been done
    Given I have a list
    When I add "Laga mat" to the list
    And I add "Laga bil" to the list
    And I add "Göra läxa" to the list
    And I add "Träna" to the list
    Then I check done task 1
    And I check done task 0
    And I check done task 2
    And I check done task 3
    And I check how many finished task have been done

    Scenario: Delete one task
      #Given I have task "cooking"
      #And I have task "cleaning house"
      #And I have task "making homework"
      Given I have a list
      When I add "cooking" to the list
      And I add "cleaning house" to the list
      And I add "making homework" to the list
      #Then I got a task in the list
      When I delete task 1 from the list
      And I delete task 1 from the list
      Then My list is this

Scenario: Add task two times
  Given I have task "Home work"
  And I have task "Take a shower"
  And I have task "Cleaning car"
  When I checked the task 1
  And I checked the task 1
  Then I check which task I have done

  #Uppgift 5 slide7
  Scenario: The user should be able to see how many task have been added
    Given I add "Home work" to the list
    And I add "Take a shower" to the list
    And I add "Cleaning car" to the list
    When I check the number of task
    Then I got 3 task in my list

  Scenario: The user should be able to see how many task have been checked
    Given I add "Home work" to the list
    And I add "Take a shower" to the list
    And I add "Cleaning car" to the list
    Then My list is this
    When I checked the task 1
    When I checked the task 2
    Then I check how many finished task have been done
    Then My list is this

      #Uppgift 6 slide8
  Scenario: If the user check the same task two times what happen
    Given I add "Home work" to the list
    And I add "Take a shower" to the list
    And I add "Cleaning car" to the list
    Then My list is this
    When I checked the task 1
    When I checked the task 1
    Then I check how many finished task have been done
    Then My list is this

  Scenario: Complete the list but do one even more task
    Given I add "Home work" to the list
    And I add "Take a shower" to the list
    And I add "Cleaning car" to the list
    Then My list is this
    When I checked the task 0
    When I checked the task 1
    When I checked the task 2
    When I checked the task 3
    When I checked the task 4
    Then I check how many finished task have been done
    Then My list is this
    When I delete task 1 from the list
    Then My list is this

  Scenario: Filter out completed tasks
    Given I add "Home work" to the list
    And I add "Take a shower" to the list
    And I add "Cleaning car" to the list
    Then My list is this
    When I checked the task 1
    When I checked the task 2
    When I filter to get done tasks
    Then My list is this

    Then My list is this

    Scenario: Open up homepage and go to books and verifie things there
      Given I am at Tricentis homepage
      When  I click on books category
      Then I veryfy something there


  Scenario: Open up homepage and go to books and verifie things there General
    Given I am at "https://demowebshop.tricentis.com/" homepage
    When  I click on "books" category
    Then I veryfy "Demo Web Shop. Books" there

  Scenario Outline: Open up homepage and go to books and verifie things there
    Given I am at <hompage> homepage
    When  I click on <category> category
    Then I veryfy <title> there
    Examples:
      | hompage                              | category        | title                            |  |
      | "https://demowebshop.tricentis.com/" | "books"         | "Demo Web Shop. Books"           |  |
      | "https://demowebshop.tricentis.com/" | "computers"     | "Demo Web Shop. Computers"       |  |
      | "https://demowebshop.tricentis.com/" | "electronics"   | "Demo Web Shop. Electronics"     |  |
      | "https://demowebshop.tricentis.com/" | "apparel-shoes" | "Demo Web Shop. Apparel & Shoes" |  |





