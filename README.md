# Supermarket Billing System

A comprehensive **single-file Java console application** implementing a complete supermarket billing system with authentication, product management, shopping cart, checkout processing, rewards system, and administrative reports.

## 🎯 Features

### A. Authentication Module
- Email & password validation
- Role-based access control (Admin/Customer)
- Session management

### B. Admin Operations
- **Product Management**: Add, modify, delete, view, search products
- **User Management**: Create admin/customer accounts, manage roles
- **Credit Management**: Topup customer account balance
- **Reporting**: Low stock items, unsold products, top customers, top admin sales

### C. Customer Operations
- **Browse**: View all available products
- **Shopping Cart**: Add items, view cart, edit quantities, remove items
- **Checkout**: Complete purchase with automatic reward processing
- **History**: View all past purchases with bill details
- **Rewards**: Earn points (1 pt/₹100), redeem for discounts, track credit

### D. Payment & Rewards System
- Pre-loaded ₹1000 credit for all customers
- Automatic rewards: Bill ≥ ₹5000 → +₹100 credit bonus
- Reward points: 1 point per ₹100 spent
- Point redemption: 50 points → ₹100 discount (optional at checkout)
- Real-time inventory tracking and stock deduction

### E. Administrative Reports
- Low stock products (< 10 units)
- Unsold products (quantity = initial quantity)
- Top 3 customers by total spending
- Top 3 admins by sales volume (tracks admin email)

## 📋 Sample Data

### Pre-configured Accounts

**Admin Accounts:**
```
Email: admin@test.com
Password: admin

Email: admin2@test.com
Password: admin123
```

**Customer Account:**
```
Email: customer1@test.com
Password: cust123
Initial Credit: ₹1000.00
```

### Sample Products
```
1. Milk - ₹60 (50 units)
2. Bread - ₹40 (45 units)
3. Eggs (Dozen) - ₹120 (30 units)
4. Rice (1kg) - ₹80 (35 units)
5. Sugar (1kg) - ₹50 (40 units)
```

## 🚀 Quick Start

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command-line terminal (PowerShell, CMD, or Bash)

### Compilation
```bash
cd SupermarketBilling
javac Main.java
```

### Execution
```bash
java Main
```

## 📖 User Guide

### Admin Menu
```
1. Add Product          - Add new items to inventory
2. Modify Product       - Update product details
3. Delete Product       - Remove products from inventory
4. View All Products    - List all available products
5. Search Product       - Find products by name
6. Add User             - Create new user accounts
7. Topup Customer Credit - Add balance to customer accounts
8. View Reports         - Access sales analytics
0. Logout               - Exit admin session
```

### Customer Menu
```
1. View Products        - Browse available items
2. Add to Cart          - Select items and quantities
3. View Cart            - Review cart contents
4. Edit Cart            - Modify quantities or remove items
5. Checkout             - Process purchase & payment
6. Purchase History     - View previous orders
0. Logout               - Exit customer session
```

## 💻 Technical Details

### Architecture
- **Single File**: Complete monolithic Java application
- **Static Collections**: In-memory data storage
  - `List<Product> products` - Product inventory
  - `Map<String, User> users` - User accounts
  - `Map<String, List<Purchase>> purchases` - Purchase history
  - `HashMap<Integer, Integer> cart` - Per-session shopping cart

### Classes
```java
User(email, password, role, credit, rewardPoints)
Product(id, name, price, quantity, initialQty)
PurchaseItem(productId, productName, quantity, price, total)
Purchase(billId, date, total, discount, items, adminEmail)
```

### Data Flow
```
Login → Authentication → Role Check → Menu Display → 
Action Processing → Repeat/Logout
```

## 🔒 Security Features
- Email format validation (regex pattern)
- Password minimum length requirement
- Duplicate account prevention
- Input validation on all operations
- Insufficient credit checks before purchase
- Stock availability verification

## 📊 Reporting & Analytics
- **Low Stock Alert**: Products with less than 10 units
- **Unsold Tracking**: Products never purchased (original qty = current qty)
- **Customer Analytics**: Sorted by total spending
- **Admin Performance**: Tracked by sale volume
- **Admin Attribution**: Each purchase tracks creating admin's email

## ⚠️ Error Handling
- Comprehensive input validation
- Exception handling for all operations
- User-friendly error messages
- Graceful failure recovery
- Inventory constraint enforcement

## 💡 Features Highlights

✅ **Production-Ready Code**
- Clean, well-structured implementation
- Comprehensive error handling
- Input validation on all fields
- Professional UI with formatted output

✅ **Complete Functionality**
- All specified requirements implemented
- Role-based access control
- Session-based shopping cart
- Real-time inventory management
- Automated reward processing

✅ **Data Management**
- Persistent during session
- Automatic stock deduction
- Purchase history tracking
- Admin sales attribution

## 📝 Sample Workflow

### Admin: Adding a Product
```
1. Login as: admin@test.com / admin
2. Select: 1 (Add Product)
3. Enter: Coffee Beans
4. Enter: 200 (price in ₹)
5. Enter: 25 (quantity)
Result: ✓ Product added! ID: 6
```

### Customer: Shopping & Checkout
```
1. Login as: customer1@test.com / cust123
2. Select: 1 (View Products)
3. Select: 2 (Add to Cart)
   - ID: 1 (Milk)
   - Qty: 2
4. Select: 5 (Checkout)
   - Subtotal: ₹120
   - Reward Points: 1
   - Total: ₹120
   - Confirm: y
Result: ✓ Bill #1001 | Credit: ₹880 remaining
```

## 📱 Output Examples

### Bill Receipt Format
```
==================================================
                    BILL RECEIPT
==================================================
Bill ID: 1001
Date: 2026-03-22
Customer: customer1@test.com
--------------------------------------------------
Milk x2 @ ₹60.00 = ₹120.00
--------------------------------------------------
Subtotal: ₹120.00
Discount: ₹0.00
Total Amount: ₹120.00
Remaining Credit: ₹880.00
==================================================
Thank you for your purchase!
==================================================
```

## 🔧 Customization

Edit `Main.java` to modify:
- Initial product catalog (lines ~90-95)
- User accounts (lines ~84-88)
- Promotion thresholds (₹5000 limit)
- Reward point rates (1pt/₹100)
- Initial customer credit (₹1000)

## 📦 Files Included
- `Main.java` - Complete system implementation (650+ lines)
- `Main.class` - Compiled bytecode
- `README.md` - This documentation
- `TEST_REPORT.txt` - Comprehensive test scenarios

## 🐛 Known Limitations
- In-memory storage (data resets on program exit)
- No persistent database
- Single-threaded console interface
- Case-sensitive email/password

## 🚀 Future Enhancements
- Database integration (MySQL/PostgreSQL)
- GUI interface (Swing/JavaFX)
- Multi-user concurrency
- Payment gateway integration
- Email notifications
- Advanced analytics dashboard

## 📄 License
Open source - Free to use and modify

## 👨‍💻 Author
Supermarket Billing System Development Team

---

**Last Updated:** March 22, 2026  
**Version:** 1.0 (Production Ready)  
**Status:** ✅ Fully Functional & Tested
