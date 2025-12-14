# 🎯 Quick Start Guide

## Running the Application

### Method 1: Using Batch File (Easiest)
1. Double-click `run.bat`
2. The application will compile and launch automatically

### Method 2: Using Command Prompt
1. Open Command Prompt in the project directory
2. Run: `javac Database.java TicketMachine.java AdminPanel.java`
3. Run: `java TicketMachine`

### Method 3: Compile Only
1. Double-click `compile.bat` to test compilation
2. Check for any errors
3. If successful, run `java TicketMachine`

## 📋 System Requirements

- **Java Version**: JDK 8 or higher
- **Operating System**: Windows, Mac, or Linux
- **Display**: Minimum 1024x768 resolution recommended
- **Memory**: 512 MB RAM minimum

## 🎮 How to Use

### For Customers

#### Step 1: Browse Tickets
- View all available tickets on the main screen
- Each card shows:
  - Ticket name
  - Price
  - Description
  - Validity period

#### Step 2: Select a Ticket
- Click "Select Ticket" button on any card
- A dialog will appear

#### Step 3: Enter Quantity
- Type the number of tickets you want
- Click OK or press Enter

#### Step 4: Choose Payment Method
- Select from:
  - 💵 **Cash** - Pay with physical cash
  - 💳 **Card** - Credit/Debit card payment
  - 📱 **Mobile Wallet** - Digital wallet payment
- Or click **Cancel** to go back

#### Step 5: Get Confirmation
- View your transaction details:
  - Transaction ID
  - Ticket type and quantity
  - Amount paid
  - Payment method
- Screenshot or note down the transaction ID

#### Step 6: Reset (Optional)
- Click "🔄 Reset" button to clear and start over
- Or select another ticket to make a new purchase

### For Administrators

#### Opening Admin Panel
- Click "Admin Panel" button in the top-right corner
- The admin dashboard will open

#### Statistics Overview
Three key metrics are displayed:
1. **💰 Total Revenue** - All-time earnings
2. **🎫 Total Transactions** - Number of sales
3. **📅 Today's Revenue** - Current day earnings

#### Transaction Table
View complete transaction history with:
- Transaction ID
- Ticket name
- Quantity sold
- Amount
- Payment method used
- Date and time of purchase

#### Admin Actions

**🔄 Refresh**
- Updates statistics and table
- Use after making sales to see latest data

**📥 Export to CSV**
- Download transaction report
- Choose save location
- File includes all transaction details
- Format: `transactions_YYYY-MM-DD.csv`

**🗑️ Clear All Data**
- Removes all transaction records
- Shows confirmation dialog
- **Warning**: This cannot be undone!
- Use only for testing or end-of-period cleanup

**❌ Close**
- Exit admin panel
- Returns to main screen

## 🎨 UI Features Explained

### Color Coding
- **🔵 Blue** (Primary actions) - Main interactive buttons
- **🟢 Teal** (Success/Revenue) - Positive actions and money
- **🟣 Purple** (Admin) - Administrative functions
- **🔴 Red** (Destructive) - Delete/Clear operations

### Visual Feedback
- **Hover Effects** - Buttons change color when you hover
- **Rounded Cards** - Modern, clean design
- **Gradient Background** - Professional appearance
- **Icons** - Quick visual recognition

## 💡 Tips & Tricks

### For Best Experience
1. **Full Screen**: Maximize window for best view
2. **Quick Purchase**: Double-click flow is fast
3. **Quantity Input**: Type multiple tickets for bulk purchase
4. **Admin Check**: Regularly check admin panel for insights

### Common Tasks

**Purchase Multiple Tickets**
- Select ticket
- Enter quantity (e.g., 5)
- Complete payment
- One transaction for all

**Check Daily Sales**
- Open Admin Panel
- View "Today's Revenue" card
- Check today's transaction count in table

**Generate Report**
- Admin Panel → Export to CSV
- Choose filename and location
- Open in Excel or Google Sheets

**Start Fresh**
- Admin Panel → Clear All Data
- Confirm deletion
- System resets to zero

## 🐛 Troubleshooting

### Problem: Application won't start
**Solution**: 
- Check if Java is installed: Run `java -version`
- Install JDK if not present
- Ensure JAVA_HOME is set

### Problem: Compilation errors
**Solution**:
- Check all three files are present
- Verify Java version (needs JDK 8+)
- Run `compile.bat` to see specific errors

### Problem: Data not saving
**Solution**:
- Check write permissions in directory
- Look for `.dat` files (tickets.dat, transactions.dat)
- Don't delete these files while app is running

### Problem: Admin panel empty
**Solution**:
- Make at least one purchase first
- Click "Refresh" button
- Check if transaction completed successfully

## 📁 File Structure

```
SCopenended/
├── Database.java           # Data persistence layer
├── TicketMachine.java      # Main GUI application
├── AdminPanel.java         # Admin dashboard
├── README.md               # Full documentation
├── QUICK_START.md          # This file
├── run.bat                 # Auto compile & run
├── compile.bat             # Compile only
├── tickets.dat             # Ticket data (auto-created)
└── transactions.dat        # Transaction data (auto-created)
```

## 🎓 Learning Points

This project demonstrates:
- ✅ Java Swing GUI components
- ✅ Event handling
- ✅ Layout managers
- ✅ Custom painting
- ✅ File I/O and serialization
- ✅ Object-oriented programming
- ✅ User experience design
- ✅ Data persistence
- ✅ MVC architecture

## 🚀 Next Steps

1. **Run the Application**: Use `run.bat`
2. **Make Test Purchases**: Try all ticket types
3. **Check Admin Panel**: View your transactions
4. **Export Report**: Generate a CSV file
5. **Read Full README**: Learn advanced features

## 🆘 Need Help?

If you encounter issues:
1. Check Troubleshooting section above
2. Verify Java installation
3. Read error messages carefully
4. Check README.md for detailed info

## 🎉 Enjoy!

Your Ticket Vending Machine is ready to use!
Experience modern GUI design with Java Swing.

---

**Quick Command Reference**
```bash
# Compile
javac Database.java TicketMachine.java AdminPanel.java

# Run
java TicketMachine

# Check Java
java -version
javac -version
```
