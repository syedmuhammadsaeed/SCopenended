# 🎉 FINAL SYSTEM - Login as User or Admin

## ✨ What's Been Implemented

### 🔐 Role-Based Authentication System

Your Ticket Machine now features a **modern split-screen design** with **role-based login**:

1. **Beautiful Split-Screen UI**
   - Left panel: Purple-to-blue gradient with branding
   - Right panel: Clean white form with modern inputs
   - Matches the design you provided!

2. **Login as User or Admin**
   - Dropdown selector to choose role
   - Separate authentication flows
   - Role-specific access control

3. **User Registration with Roles**
   - Register as Regular User
   - Register as Admin User
   - Both stored in same database with role flag

---

## 🚀 How to Use

### **For Regular Users:**

**1. Register as User**
```
- Run the application
- Click "Sign Up"
- Select "Register As: User"
- Fill in:
  * Username: john_doe
  * Email: john@example.com
  * Phone: 03001234567
  * Password: password123
  * Confirm Password: password123
- Click "Create an account"
```

**2. Login as User**
```
- Select "Login As: User"
- Enter: john_doe (or john@example.com)
- Password: password123
- Click "Login"
- Access Ticket Machine!
```

---

### **For Administrators:**

**1. Register as Admin**
```
- Run the application
- Click "Sign Up"
- Select "Register As: Admin"
- Fill in:
  * Username: admin
  * Email: admin@ticketmachine.com
  * Phone: 03009999999
  * Password: admin123
  * Confirm Password: admin123
- Click "Create an account"
```

**2. Login as Admin**
```
- Select "Login As: Admin"
- Enter: admin (or admin@ticketmachine.com)
- Password: admin123
- Click "Login"
- Direct access to Admin Panel!
```

---

## 📋 Quick Test Accounts

### Create These Accounts for Testing:

**Regular User Account:**
```
Role: User
Username: customer1
Email: customer@test.com
Phone: 03001111111
Password: test123
```

**Admin Account:**
```
Role: Admin
Username: admin
Email: admin@test.com
Phone: 03009999999
Password: admin123
```

---

## 🎨 New UI Features

### Modern Split-Screen Design
- ✅ **Left Panel**: Purple-blue gradient background
- ✅ **Right Panel**: Clean white form area
- ✅ **Gradient Buttons**: Purple-to-blue gradient
- ✅ **Modern Inputs**: Light gray backgrounds with borders
- ✅ **Role Selector**: Dropdown for User/Admin choice

### Login Screen
- Icon header (🔐)
- "Welcome Back" title
- Login As dropdown (User/Admin)
- Email/Username field
- Password field
- Gradient login button
- "Don't have an account? Sign Up" link

### Registration Screen
- Icon header (🎫)
- "Create an account" title
- Register As dropdown (User/Admin)
- Username, Email, Phone fields
- Password fields with confirmation
- Gradient register button
- "Already have an account? Login" link

---

## 🔑 Authentication Flow

### User Flow:
```
Login Screen
  ↓
Select "Login As: User"
  ↓
Enter credentials
  ↓
System checks:
• User exists?
• Password correct?
• NOT an admin account?
  ↓
Access Ticket Machine
  ↓
Buy tickets, view total, logout
```

### Admin Flow:
```
Login Screen
  ↓
Select "Login As: Admin"
  ↓
Enter credentials
  ↓
System checks:
• User exists?
• Password correct?
• IS an admin account?
  ↓
Access Admin Panel Directly
  ↓
View all transactions, analytics, export data
```

---

## 🛡️ Security Features

### Role-Based Access Control
- **Users** can only access ticket purchasing
- **Admins** can only access admin panel
- Cannot login with wrong role type
- Separate authentication flows

### Password Security
- SHA-256 hashing
- No plain-text storage
- One-way encryption

### Email Login Support
- Can login with username OR email
- Case-insensitive matching
- Flexible authentication

---

## 📁 System Structure

```
User Types:
├── Regular User
│   ├── Register with role: User
│   ├── Login as: User
│   ├── Access: Ticket Machine
│   └── Features: Buy tickets, view purchases
│
└── Admin User
    ├── Register with role: Admin
    ├── Login as: Admin
    ├── Access: Admin Panel
    └── Features: View all data, analytics, export
```

---

## ⚡ Quick Start Guide

**1. Run the Application**
```bash
# Option 1: Double-click
run.bat

# Option 2: Command line
javac Database.java LoginScreen.java TicketMachine.java AdminPanel.java
java LoginScreen
```

**2. Create Your First Admin**
- Click "Sign Up"
- Select "Register As: Admin"
- Fill the form
- Complete registration

**3. Login as Admin**
- Select "Login As: Admin"
- Enter your credentials
- Access admin panel immediately!

**4. Create Some Users**
- Logout from admin
- Register as "User"
- Login and buy tickets
- View transactions in admin panel

---

## 🎯 Key Differences

### Old System vs New System

**OLD:**
- Single login screen
- Admin password popup
- Any user could access admin with password
- No role differentiation

**NEW:**
- ✅ Modern split-screen design
- ✅ Role selection (User/Admin)
- ✅ Separate login flows
- ✅ Role-based access control
- ✅ Dedicated admin accounts
- ✅ Purple-blue gradient theme
- ✅ Professional UI/UX

---

## 📊 What Makes This Special

1. **Visual Design**
   - Matches modern web design trends
   - Split-screen layout
   - Gradient backgrounds
   - Clean, professional appearance

2. **Role-Based System**
   - Clear separation of User vs Admin
   - Dedicated admin accounts
   - Cannot cross-login (user as admin)
   - Proper access control

3. **Flexible Login**
   - Username OR email
   - Case-insensitive
   - Clear error messages
   - Form validation

4. **User Experience**
   - Smooth transitions
   - Interactive hover effects
   - Clear role indicators
   - Intuitive navigation

---

## 🎨 Color Scheme

```
Primary Purple: #6D5DFF
Accent Blue:    #4B7BEC
White:          #FFFFFF
Light Gray:     #F8F9FC
Dark Text:      #1F2937
Gray Text:      #6B7280
Border:         #E5E7EB
```

---

## 📝 Pro Tips

### For Testing:
1. Create one admin account first
2. Create 2-3 user accounts
3. Make purchases as users
4. Login as admin to view all data

### For Security:
1. Use strong passwords for admin accounts
2. Don't share admin credentials
3. Regularly check transaction history

### For Best Experience:
1. Use unique, memorable usernames
2. Provide valid email addresses
3. Remember your role when logging in

---

## 🎉 You're All Set!

Your Ticket Vending Machine now has:
- ✅ Modern split-screen UI
- ✅ Purple-blue gradient theme
- ✅ Role-based authentication (User/Admin)
- ✅ Separate login flows
- ✅ Professional design
- ✅ Complete access control

**Just run `run.bat` and enjoy!** 🚀

---

**Default Setup Recommendation:**
1. Register as Admin with username: `admin`, password: `admin123`
2. Register as User with username: `user1`, password: `user123`
3. Test both login types!

Enjoy your beautiful, secure ticket system! 🎫✨
