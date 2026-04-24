@tag
Feature: Title of your feature
  I want to use this template for my feature file

  @tag1
  Scenario Outline: Title of your scenario
    Given launch the browser and open the application
    When user enter the username "<username>"
    And user enter the password "<password>"
    Then user click on the login button
    
    Examples: 
      | username  | password |
      #| Admin     | admin123 |
      | admin123  |  Admin   |
      #| adm@##123 |  Admi1234   |
    
    
    
    
    


  