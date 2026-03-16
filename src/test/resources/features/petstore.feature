Feature: PetStore API CRUD Operations

  Scenario: Create, Consult, Update and Delete a pet
    Given I have a pet with id 123, name "Fluffy", and status "available"
    When I create the pet
    Then the creation response status code is 200

    When I consult the pet with id 123
    Then the consultation response status code is 200
    And the pet name in response is "Fluffy"

    When I update the pet name to "Woofy"
    Then the update response status code is 200

    When I delete the pet with id 123
    Then the deletion response status code is 200
