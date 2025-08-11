Feature: Myntra Shopping Flow

Scenario: Complete checkout and payment process on Myntra
  Given I open the browser
  When I navigate to "https://www.myntra.com"
  When I log in with phone number "<phone>" and OTP "<otp>"
  And I search for "T-shirt"
  And I add the first product to cart
  And I proceed to checkout
  And I fill delivery address details
  And I select payment method "Credit Card"
  And I enter payment details
  Then the order should be placed successfully
  And I close the browser
