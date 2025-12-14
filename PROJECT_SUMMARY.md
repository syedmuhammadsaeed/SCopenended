# 🎫 Ticket Vending Machine - Complete Authentication System

## 🎉 System Overview

Your Ticket Vending Machine now features a **complete authentication system** with user registration, login, and admin password protection - all stored in a custom Database class (no SQL server needed).

---

## ✨ What's New

### ✅ User Authentication
- **Registration System** - New users must register with username, email, phone, and password
- **Login System** - Users must log in before purchasing tickets
- **Password Security** - SHA-256 password hashing for secure storage
- **Session Management** - Each user session tracks purchases

### ✅ Admin Security
- **Password Protection** - Admin panel requires password
- **Default Password**: `admin123` (change after first use)
- **Secure Access** - Only authorized users can view analytics

### ✅ Transaction Tracking
- **User Association** - Every ticket purchase is linked to the user
- **Complete History** - View which user made which purchase
- **Revenue Analytics** - Track sales by user

---

## 📁 Project Files

### Java Source Files
1. **Database.java** 🗄️
   - User management (register, login, authentication)
   - Admin password storage and verification
   - Transaction tracking with usernames
   - File-based persistence with serialization
   - Password hashing (SHA-256)

2. **LoginScreen.java** 🔐
   - Beautiful login/registration interface
   - Form validation
   - Password confirmation
   - Seamless switching between login and register

3. **TicketMachine.java** 🎫  
   - Main ticket purchasing interface
   - Displays logged-in username
   - Logout functionality
   - Admin panel access (with password)
   - Associates purchases with users

4. **AdminPanel.java** 👨‍💼
   - Transaction history with usernames
   - Revenue statistics
   - CSV export
   - Data management

### Batch Files
- **run.bat** - Compile and run (starts with LoginScreen)
- **compile.bat** - Compile only
- **check_java.bat** - Verify Java installation

### Documentation
- **README.md** - Main documentation (original features)
- **QUICK_START.md** - Quick start guide
- **AUTHENTICATION.md** - Complete authentication guide
- **PROJECT_SUMMARY.md** - This file

### Data Files (Auto-created)
- **users.dat** - Registered users (username, hashed password, email, phone)
- **admin.dat** - Admin password (SHA-256 hashed)
- **tickets.dat** - Available ticket types
- **transactions.dat** - Purchase history with usernames

---

## 🚀 How to Run

### Method 1: Double-Click (Easiest)
```
1. Double-click `run.bat`
2. Application compiles and launches
3. You'll see the Login screen
```

### Method 2: Command Line
```bash
# Navigate to directory
cd C:\Users\User\Desktop\SCopenended

# Compile all files
javac Database.java LoginScreen.java TicketMachine.java AdminPanel.java

# Run the application
java LoginScreen
```

---

## 👤 User Journey

### For New Users
```
1. Launch Application
   ↓
2. See Login Screen
   ↓
3. Click "Register here"
   ↓
4. Fill Registration Form
   - Username: your_username
   - Email: your@email.com
   - Phone: 03001234567
   - Password: ******** (min 6 characters)
   - Confirm Password: ********
   ↓
5. Click "Register" Button
   ↓
6. Success! Automatically switched to Login
   ↓
7. Enter Username & Password
   ↓
8. Click "Login"
   ↓
9. Welcome to Ticket Machine! 🎫
   - Your username appears at top: "👤 Welcome, your_username"
   - Select tickets and make purchases
   - All transactions linked to your account
```

### For Returning Users
```
1. Launch Application
   ↓
2. Enter Username & Password
      ↓
3. Click "Login"
   ↓
4. Access Ticket Machine
   - Make purchases
   - View total
   - Logout when done
```

### For Administrators
```
1. Login as regular user  
   ↓
2. Click "Admin Panel" button (top-right)
   ↓
3. Enter Admin Password
   - Default: admin123
   ↓
4. Access Admin Dashboard
   - View all transactions (with usernames)
   - See revenue statistics
   - Export to CSV
   - Manage data
```

---

## 🔑 Default Credentials

### Admin Password
```
Password: admin123
```

⚠️ **IMPORTANT**: This is the default admin password. It's recommended to change it after first use (currently requires modifying the `admin.dat` file).

### Test User (Create Your Own)
You can create a test user:
```
Username: testuser
Email: test@example.com
Phone: 03001234567
Password: test123
```

---

## 🎨 UI Features

### Login Screen
- Deep blue gradient background (bookkaru.com inspired)
- Centered login card with rounded corners
- Username and password fields
- Teal "Login" button
- "Register here" link

### Registration Screen  
- Same elegant design
- 5 input fields (username, email, phone, password, confirm password)
- Blue "Register" button
- "Login here" link
- Form validation

### Main Ticket Machine
- User welcome message: "👤 Welcome, [username]"
- 8 ticket cards with prices and descriptions
- Logout button (red)
- Admin Panel button (purple)
- Real-time total calculation

### Admin Panel
- 3 statistics cards:
  - 💰 Total Revenue
  - 🎫 Total Transactions
  - 📅 Today's Revenue
- Transaction table showing usernames
- Action buttons (Refresh, Export, Clear, Close)

---

## 🔒 Security Features

### Password Security
- **SHA-256 Hashing**: All passwords are encrypted
- **No Plain Text**: Plain passwords never stored
- **One-Way Encryption**: Cannot reverse-engineer passwords

### Access Control
- **Mandatory Login**: Must register and login to use
- **Session-Based**: Each login creates a session
- **Admin Protection**: Admin panel requires separate password
- **Logout**: Securely end session

### Data Protection
- **File-Based Storage**: All data in `.dat` files
- **Serialization**: Java object serialization
- **Local Only**: No external dependencies

---

## 📊 What's Tracked

### Per User
- Username (unique identifier)
- Email address
- Phone number
- Registration date & time
- Hashed password

### Per Transaction
- Transaction ID
- **Username** (who made the purchase)
- Ticket type
- Quantity
- Amount paid
- Payment method (Cash/Card/Mobile Wallet)
- Date & time

### Admin Analytics
- Total revenue (all users)
- Total transactions (all purchases)
- Today's revenue
- Complete transaction history with user attribution

---

## 💡 Key Features

### User Management
✅ User registration with validation
✅ Secure login authentication
✅ Password encryption (SHA-256)
✅ Unique username enforcement
✅ Email and phone validation

### Ticket Purchasing
✅ 8 different ticket types
✅ Quantity selection
✅ 3 payment methods
✅ Transaction confirmation
✅ Real-time total calculation

### Admin Functions
✅ Password-protected access
✅ Revenue dashboard
✅ Transaction history with usernames
✅ CSV export functionality
✅ Data management tools

### UI/UX
✅ Beautiful gradient design
✅ Responsive cards
✅ Smooth transitions
✅ Form validation feedback
✅ User-friendly error messages

---

## 📋 File Structure

```
SCopenended/
├── Database.java              # Core database with auth
├── LoginScreen.java           # Login/Register UI
├── TicketMachine.java         # Main ticket UI  
├── AdminPanel.java            # Admin dashboard
├── run.bat                    # Auto compile & run
├── compile.bat                # Compile only
├── check_java.bat             # Check Java
├── README.md                  # Main docs
├── QUICK_START.md             # Quick guide
├── AUTHENTICATION.md          # Auth guide
├── PROJECT_SUMMARY.md         # This file
├── users.dat                  # User database
├── admin.dat                  # Admin password
├── tickets.dat                # Ticket types
└── transactions.dat           # Transaction history
```

---

## 🎯 Assignment Requirements ✅

### Requirements Met
✅ **Sign-in option** - Complete login/registration system
✅ **Admin password in database class** - Stored in Database.java with SHA-256 hashing
✅ **User registration** - Users must register before booking
✅ **User login** - Users must login after registration
✅ **Frontend GUI** - Beautiful Swing interface with gradient design
✅ **Backend logic** - Complete data management
✅ **Database class** - File-based persistence (no SQL server)
✅ **Color gradient** - bookkaru.com inspired theme

### Additional Features
🎁 Password encryption (SHA-256)
🎁 Form validation
🎁 Admin panel protection
🎁 Transaction tracking by user
🎁 Logout functionality
🎁 Revenue analytics
🎁 CSV export

---

## 🐛 Troubleshooting

### Cannot Login
- Ensure you've registered first
- Check username spelling  (case-insensitive)
- Verify password is correct
- Minimum password length is 6 characters

### Cannot Access Admin Panel
- Login as a regular user first
- Enter admin password when prompted
- Default password: `admin123`

### Registration Failed
- Username might already exist
- Check all fields are filled
- Passwords must match
- Email must contain @ and .
- Password must be 6+ characters

### Compilation Errors
- Ensure Java JDK is installed
- Run `check_java.bat` to verify
- All 4 Java files must be present
- Check for syntax errors

---

## 🎓 Learning Outcomes

This project demonstrates:
- ✅ Java Swing GUI components
- ✅ Layout managers (BorderLayout, GridLayout, FlowLayout)
- ✅ Event handling (ActionListener, MouseListener)
- ✅ Custom painting (GradientPanel, RoundedPanel)
- ✅ File I/O and serialization
- ✅ Password hashing (SHA-256)
- ✅ User authentication
- ✅ MVC architecture
- ✅ Object-oriented programming
- ✅ Data validation
- ✅ Session management

---

## 📞 Quick Reference

### Default Credentials
- **Admin Password**: `admin123`

### Common Actions
- **Register**: LoginScreen → Click "Register here" → Fill form
- **Login**: LoginScreen → Enter credentials → Click "Login"
- **Buy Ticket**: Select ticket → Enter quantity → Choose payment
- **View Admin**: Click "Admin Panel" → Enter admin password
- **Logout**: Click "Logout" button → Confirm

### File Locations
- **Source Code**: `.java` files in main directory
- **Compiled Classes**: `.class` files (auto-generated)
- **Data Files**: `.dat` files (auto-created on first run)
- **Batch Scripts**: `.bat` files for easy execution

---

## 🌟 Highlights

### What Makes This Special
1. **Complete Authentication System** - Not just a login screen, but full user management
2. **Security First** - SHA-256 password hashing, no plain-text storage
3. **Beautiful Design** - Gradient UI inspired by modern web design
4. **User Experience** - Smooth transitions, validation feedback, intuitive flow
5. **Real-World Ready** - Session management, transaction tracking, admin analytics
6. **No Dependencies** - File-based storage, no SQL server needed
7. **Production Quality** - Error handling, data persistence, comprehensive docs

---

## 🎉 Ready to Use!

Your Ticket Vending Machine is now complete with:
- ✅ User registration
- ✅ Secure login
- ✅ Password protection
- ✅ Admin access control
- ✅ Transaction tracking
- ✅ Revenue analytics
- ✅ Data persistence
- ✅ Beautiful UI

**Just run `run.bat` and start using!**

Default admin password: `admin123`

Enjoy your secure ticket vending system! 🎫🔐

---

**Created for**: LAB 13 - Open-Ended Lab (GUI in Java)
**Features**: Authentication, Registration, Login, Admin Password
**Database**: File-based with Database.java class
**Design**: bookkaru.com inspired gradient theme
**Date**: December 2025
