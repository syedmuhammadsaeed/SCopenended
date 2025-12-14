# 🔐 Authentication System Guide

## Overview
The Ticket Vending Machine now features a complete authentication system with:
- **User Registration** - New users must register before purchasing tickets
- **User Login** - Registered users log in to access the ticket machine
- **Admin Password** - Protected admin panel with password verification
- **Secure Password Storage** - SHA-256 password hashing

---

## 🆕 For New Users

### Registration Process

1. **Launch the Application**
   - Run `run.bat` or `java LoginScreen`
   - You'll see the Login screen

2. **Click "Register here"**
   - Switch to registration form

3. **Fill in Registration Form**
   - **Username**: Choose a unique username (e.g., "john_doe")
   - **Email**: Your email address (e.g., "john@example.com")
   - **Phone Number**: Your contact number (e.g., "03001234567")
   - **Password**: Choose a strong password (minimum 6 characters)
   - **Confirm Password**: Re-enter your password

4. **Click "Register" Button**
   - System validates your input
   - If successful, you'll see a success message
   - You'll be automatically switched to the login screen

5. **Login with Your Credentials**
   - Enter your username and password
   - Click "Login" to access the ticket machine

### Registration Requirements
✅ All fields are mandatory
✅ Username must be unique
✅ Password must be at least 6 characters
✅ Passwords must match
✅ Email must contain @ and .
✅ Phone number is required

---

## 🔑 For Existing Users

### Login Process

1. **Enter Your Credentials**
   - **Username**: Your registered username
   - **Password**: Your account password

2. **Click "Login" Button**
   - System verifies your credentials
   - If correct, you'll access the main ticket machine
   - If incorrect, you'll see an error message

3. **Start Purchasing Tickets**
   - Your username will be displayed at the top
   - All your purchases will be tracked

### If You Forget Your Password
⚠️ Currently, there's no password recovery feature. Please remember your password or create a new account.

---

## 🎫 Using the Ticket Machine (After Login)

### Your Profile
- Your username is displayed in the header: "👤 Welcome, [YourUsername]"
- All your ticket purchases are associated with your account

### Making a Purchase
1. **Select a Ticket** - Click "Select Ticket" on any card
2. **Enter Quantity** - Specify how many tickets you need  
3. **Choose Payment** - Cash, Card, or Mobile Wallet
4. **Confirmation** - You'll receive a transaction ID

### Logout
- Click the **"Logout"** button in the top-right corner
- Confirm your action
- You'll return to the login screen

---

## 👨‍💼 Admin Panel Access

### Default Admin Password
```
Username: (Not needed - password only)
Password: admin123
```

⚠️ **IMPORTANT**: Change this password after first use!

### Accessing Admin Panel

1. **Login as a Regular User First**
   - You must be logged in

2. **Click "Admin Panel" Button**
   - Located in the top-right corner

3. **Enter Admin Password**
   - Type the admin password when prompted
   - Default: `admin123`

4. **Access Granted**
   - View all transactions from all users
   - See revenue statistics
   - Export data to CSV
   - Manage transaction history

### Admin Features
- 💰 Total Revenue
- 🎫 Total Transactions
- 📅 Today's Revenue
- 📊 Transaction History Table (shows which user made each purchase)
- 📥 Export to CSV
- 🗑️ Clear All Transactions

### Changing Admin Password
Currently, the admin password can only be changed programmatically or by deleting the `admin.dat` file to reset it to default.

---

## 🔒 Security Features

### Password Hashing
- All passwords are hashed using **SHA-256**
- Plain-text passwords are never stored
- Impossible to recover original passwords

### File-Based Security
- **users.dat** - Encrypted user data (username, hashed password, email, phone)
- **admin.dat** - Hashed admin password
- **transactions.dat** - Transaction history with usernames
- **tickets.dat** - Available ticket types

### Session Management
- Users must login to access the system
- Logout immediately ends the session
- Each transaction is tied to the logged-in user

---

## 📋Data Tracked Per User

### User Information (Stored)
- Username
- Email
- Phone Number
- Registration Date & Time
- Hashed Password

### Transaction Information (Per Purchase)
- Transaction ID
- Username (who made the purchase)
- Ticket Type
- Quantity
- Amount Paid
- Payment Method
- Date & Time

---

## 🎯 User Workflows

### First-Time User
```
1. Launch App → Login Screen
2. Click "Register here"
3. Fill registration form
4. Click "Register"
5. Switch to Login
6. Enter credentials
7. Click "Login"
8. Access Ticket Machine
9. Purchase tickets
```

### Returning User
```
1. Launch App → Login Screen
2. Enter username & password
3. Click "Login"
4. Access Ticket Machine
5. Purchase tickets
```

### Admin User
```
1. Login as regular user
2. Click "Admin Panel"
3. Enter admin password
4. View analytics
5. Perform admin tasks
```

---

## ❓ Frequently Asked Questions

### Q: Can I use the system without registering?
**A:** No, registration is mandatory. You must create an account to purchase tickets.

### Q: Is my password secure?
**A:** Yes, all passwords are hashed using SHA-256 encryption and stored securely.

### Q: Can I change my username?
**A:** Currently, usernames cannot be changed. Choose wisely during registration.

### Q: What if I forget my username?
**A:** Usernames cannot be recovered. You'll need to create a new account.

### Q: Can multiple users have the same email?
**A:** Yes, emails don't need to be unique, but usernames must be unique.

### Q: How do I view only my transactions?
**A:** Currently, individual user transaction history isn't separated. Admins can see all transactions with usernames.

### Q: Can I delete my account?
**A:** Currently, there's no account deletion feature. Contact an administrator.

---

## 🔧 Technical Details

### Authentication Flow
```
User Registration
├── Input Validation
├── Username Uniqueness Check
├── Password Hashing (SHA-256)
├── User Object Creation
└── Save to users.dat

User Login
├── Username Lookup
├── Password Hash Comparison
├── Create User Session
└── Open Ticket Machine

Admin Access
├── Password Prompt
├── Hash Comparison with admin.dat
└── Grant/Deny Access
```

### Database Files
- **tickets.dat** - Serialized List&lt;Ticket&gt;
- **transactions.dat** - Serialized List&lt;Transaction&gt;
- **users.dat** - Serialized List&lt;User&gt;
- **admin.dat** - Serialized String (hashed password)

---

## 🚨 Important Notes

1. **Default Admin Password**: Change `admin123` to something secure
2. **Backup Data**: Keep copies of `.dat` files for data safety
3. **Password Security**: Use strong passwords (8+ characters, mixed case, numbers)
4. **No Recovery**: Forgotten passwords cannot be recovered
5. **Data Persistence**: All data is saved locally in `.dat` files

---

## 📞 Support

For technical issues or questions:
- Check the main README.md
- Review QUICK_START.md
- Ensure Java is installed properly
- Verify all .dat files have write permissions

---

**Remember**: 
- 👤 **Register** before first use
- 🔑 **Login** to purchase tickets
- 🔐 **Admin password** is required for admin panel (default: admin123)
- 🎫 Happy ticket purchasing!
