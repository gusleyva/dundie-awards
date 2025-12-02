## Change log

## DONE
### General changes
- Implemented @RestController instead of @Controller and @ResponseBody

### Open API documentation
- Adding dependency to gradle build file
- Implementing Open API configuration class
- Adding schema to model classes
- Adding API documentation in employee controller

## TODO
### General
- Add testing
- Add ExceptionHandler -> @ControllerAdvice. Example ResourceNotFoundException.
- Implement Authentication and Authorization
- Implement CORS
- Implement rate limiting
- Implement logging

### TODO Employee
- Add JsonManagedReference to avoid infinite loop in JSON response
- Add equals and hashCode methods
- Add employee DTO validation - @Valid, @NotNull, etc.
- Add employee service layer
- What is the dundie award functionallity?
- PUT - Dundie award update missed
- Add lombok
- DELETE - Implement logical delete instead of physical delete

- POST /employees/{id}/awards -> Implement dundie award logic
- GET /employees?sortBy=dundieAwards  // Ranking
- Add pagination for employee list

### TODO Activity
- Add activity controller
- Add activity service layer
- Do we have activity logic?