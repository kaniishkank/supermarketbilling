SUPERMARKET BILLING SYSTEM - USER GUIDE
========================================

✓ Program successfully compiled and ready to run!

QUICK START:
-----------
1. Navigate to: c:\Users\Kaushikan\Desktop\SupermarketBilling
2. Run: java Main

TEST CREDENTIALS:
-----------------
ADMINS:
  Email: admin@test.com
  Password: admin

  Email: admin2@test.com
  Password: admin123

CUSTOMERS:
  Email: customer1@test.com
  Password: cust123

SAMPLE PRODUCTS (Pre-loaded):
-----------------------------
1. Milk - ₹60 (50 units)
2. Bread - ₹40 (45 units)
3. Eggs (Dozen) - ₹120 (30 units)
4. Rice (1kg) - ₹80 (35 units)
5. Sugar (1kg) - ₹50 (40 units)

ADMIN FEATURES:
---------------
1. Add Product - Add new products to inventory
2. Modify Product - Change product name, price, or quantity
3. Delete Product - Remove products from inventory
4. View All Products - List all products in stock
5. Search Product - Find product by name
6. Add User - Create new admin or customer accounts
7. Topup Customer Credit - Add credit to customer accounts
8. View Reports - 
   - Low stock products (< 10 units)
   - Unsold products (never ordered)
   - Top 3 customers by spending
   - Top 3 admins by sales
9. Logout - Exit admin menu

CUSTOMER FEATURES:
------------------
1. View Products - Browse available products
2. Add to Cart - Select products and quantities
3. View Cart - See items and subtotal
4. Edit Cart - Modify quantities or remove items
5. Checkout - Process payment with rewards
6. Purchase History - View past transactions
7. Logout - Exit customer menu

REWARD SYSTEM:
--------------
✓ Starting Credit: ₹1000 for new customers
✓ Spending Rewards:
  - Bill ≥ ₹5000 → +₹100 instant credit
  - 1 Reward Point per ₹100 spent
  - 50 Points → ₹100 discount (redeemable at checkout)

PAYMENT FLOW:
-------------
1. Add items to cart
2. View and edit cart if needed
3. Proceed to checkout
4. Review bill with rewards applied
5. Confirm payment
6. Print receipt with bill details
7. Purchase saved to history

FEATURES IMPLEMENTED:
---------------------
✓ Authentication with email/password validation
✓ Role-based access (Admin/Customer)
✓ Comprehensive product management
✓ Shopping cart with quantity management
✓ Dynamic reward points and credit system
✓ Purchase history with bill details
✓ Real-time inventory tracking
✓ Stock deduction on checkout
✓ Admin sales reports
✓ Exception handling & input validation
✓ Formatted bill printing
✓ User-friendly menus with clear navigation

DATABASE:
---------
- Products: Stored in static List with auto-incrementing IDs
- Users: Stored in static HashMap (email → User)
- Purchase History: Stored in static HashMap (email → Purchases list)
- Shopping Cart: Stored in static HashMap per session

All data is in-memory and resets when the program closes.
