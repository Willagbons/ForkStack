# Class Activity 4 - A01 G13

## CheckoutWorkflow.java

- if (userId == null || userId.isBlank()) would be a better check, since userId should not be an empty string.
- Instead of returning “ERROR” and “INVALID_ITEMS”, the code should throw an exception instead of returning some strange string.
- The method should probably not return a string at all. Instead, the total int/double value should be returned since it is just calculating the total amount.
- The method should not be called checkout. Instead, it should be called something like calculateTotal, since that’s what it is doing.
- There should be a separate method getShippingCost to calculate the shipping cost.
- A price argument instead of hardcoding itemCount \* 5.
- Add a default false value to express so that a value doesn’t always have to be passed in the function call.

## CheckoutWorkflowTest.java

- Add a failure test for a blank userId.
- Add a failure test for a negative itemCount.
- Add a test to assert shipping values based on the express boolean.

  ```java
  String result = wf.checkout("u1", 1, false)
  assertEquals(15, result)
  result = wf.checkout("u1", 1, false)
  assertEquals(30, result)
  ```

- Add a test to assert subtotal and total values match.


## OrderService.java


- try/catch catches all exceptions and returns them into null. this is technical debt.
-  no input validation for e.g. order == null or order.getItems() == null.
- discount should not be hardcoded (0.9). should assign it to a variable.
- we could also break down the method calculateTotalWithDiscount() into totalCalculation() and applyDiscount()


## OrderServiceTest.java

- No tests that covers null orders, empty orders, orders without discounts and Invalid item prices.
- 

```java
    
    void calculatesDiscountedTotal() {
        OrderService service = new OrderService();
        OrderService.Order order = new OrderService.Order(
                List.of(new OrderService.Item(10), new OrderService.Item(5)),
                true
        );

        Double total = service.calculateTotalWithDiscount(order);

        assertEquals(13.5, total);
    }

    
    void calculatesTotalWithoutDiscount() {
        OrderService service = new OrderService();
        OrderService.Order order = new OrderService.Order(
                List.of(new OrderService.Item(10), new OrderService.Item(5)),
                false
        );

        Double total = service.calculateTotalWithDiscount(order);

        assertEquals(15.0, total);
    }

    
    void emptyOrderReturnsZero() {
        OrderService service = new OrderService();
        OrderService.Order order = new OrderService.Order(List.of(), false);

        Double total = service.calculateTotalWithDiscount(order);

        assertEquals(0.0, total);
    }

```
## TokenService.java

- if (userId == null || userId.isBlank()) would be a better check, since userId should not be an empty string.

## TokenServiceTest.java

 ```java
 
    void tokenStartsWithUserIdAndHasThreeParts() {
        TokenService service = new TokenService();

        String token = service.generateToken("abc");

        String[] parts = token.split("-");
        assertEquals(3, parts.length);
        assertEquals("abc", parts[0]);
    }

    void tokenContainsNumericTimestampAndRandomPart() {
        TokenService service = new TokenService();

        String token = service.generateToken("abc");
        String[] parts = token.split("-");

        assertEquals(3, parts.length);

        long timestamp = Long.parseLong(parts[1]);   
        int n = Integer.parseInt(parts[2]);         

        assertTrue(timestamp > 0);
        assertTrue(n >= 0 && n < 100000);
    }
 ```

## UserRegistrationManager.java

- Missing input validation. e.g. username == null || username.isBlank()
- 
- Inconsistent error handling: returns message instead of throwing 
