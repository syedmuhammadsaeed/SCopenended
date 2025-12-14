# 🎫 Java Ticket Vending Machine - GUI Application

## LAB 13: Open-Ended Lab - Graphical User Interface

A modern, feature-rich ticket vending machine application built with Java Swing, featuring a beautiful gradient UI inspired by bookkaru.com.

## ✨ Features

### Frontend (GUI)
- **Modern Gradient Design**: Beautiful color scheme with deep blues, teals, and purples
- **Intuitive User Interface**: Easy-to-use ticket selection and purchase workflow
- **Multiple Ticket Types**: 8 different ticket options (Standard, Premium, Student, Senior, VIP)
- **Responsive Cards**: Interactive ticket cards with hover effects
- **Multiple Payment Methods**: Cash, Card, and Mobile Wallet options
- **Real-time Total Calculation**: Dynamic price updates

### Backend (Data Management)
- **File-based Database**: Custom Database class using serialization (no SQL server required)
- **Transaction Management**: Complete transaction history with timestamps
- **Data Persistence**: All data automatically saved to disk
- **Revenue Analytics**: Track total and daily revenue

### Admin Panel
- **Transaction History**: View all past transactions in a table
- **Revenue Statistics**: Real-time analytics dashboard
- **Export to CSV**: Download transaction reports
- **Data Management**: Clear all transactions (with confirmation)

## 🎨 Color Scheme (Inspired by bookkaru.com)

```java
Primary Dark:   #023669 (Deep Blue)
Primary Light:  #0d6efd (Bright Blue)
Accent Teal:    #20c997 (Teal)
Accent Purple:  #6f42c1 (Purple)
Background:     #0f172a (Dark Slate)
Card BG:        #1e293b (Card Background)
Text Primary:   #f8fafc (Light Text)
Text Secondary: #94a3b8 (Gray Text)
```

## 🏗️ Architecture

### Component Hierarchy
```
JFrame (TicketMachine)
├── GradientPanel (Main Container)
│   ├── Header Panel
│   │   ├── Title & Subtitle
│   │   └── Admin Button
│   ├── Ticket Area (Center)
│   │   └── Ticket Cards (Grid)
│   │       ├── Ticket Card 1
│   │       ├── Ticket Card 2
│   │       └── ... (8 cards)
│   └── Footer Panel
│       ├── Total Label
│       └── Reset Button
│
└── JDialog (Purchase Dialog)
    ├── Purchase Details
    └── Payment Buttons
```

### Class Structure
- **TicketMachine.java**: Main GUI application
- **Database.java**: Data persistence layer
- **AdminPanel.java**: Admin dashboard
- **Ticket.java**: Ticket model (inner class)
- **Transaction.java**: Transaction model (inner class)
- **GradientPanel.java**: Custom gradient background (inner class)
- **RoundedPanel.java**: Rounded corner panels (inner class)

## 📋 Available Tickets

| ID | Name | Price | Description |
|----|------|-------|-------------|
| T001 | Standard - Single Journey | Rs. 50.00 | Valid for 1 journey |
| T002 | Standard - Day Pass | Rs. 150.00 | Unlimited rides for 1 day |
| T003 | Premium - Weekly Pass | Rs. 500.00 | Unlimited rides for 7 days |
| T004 | Premium - Monthly Pass | Rs. 1500.00 | Unlimited rides for 30 days |
| T005 | Student - Single Journey | Rs. 30.00 | Valid for 1 journey (Student) |
| T006 | Student - Monthly Pass | Rs. 800.00 | Unlimited rides for 30 days (Student) |
| T007 | Senior Citizen - Day Pass | Rs. 100.00 | Unlimited rides for 1 day (Senior) |
| T008 | VIP - Annual Pass | Rs. 15000.00 | Unlimited rides for 365 days |

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command Prompt or Terminal

### Compilation
```bash
javac *.java
```

### Execution
```bash
java TicketMachine
```

## 💡 User Workflow

### Customer Purchase Flow
1. **Launch Application**: Start the ticket machine
2. **Browse Tickets**: View all available ticket options
3. **Select Ticket**: Click "Select Ticket" on desired card
4. **Enter Quantity**: Input number of tickets needed
5. **Choose Payment**: Select payment method (Cash/Card/Mobile Wallet)
6. **Receive Confirmation**: Get transaction ID and receipt

### Admin Flow
1. **Open Admin Panel**: Click "Admin Panel" button in header
2. **View Statistics**: See total revenue, transaction count, today's revenue
3. **Review Transactions**: Browse complete transaction history
4. **Export Data**: Download CSV report
5. **Manage Data**: Clear all transactions if needed

## 📦 Data Storage

The application uses file-based storage:
- **tickets.dat**: Serialized ticket data
- **transactions.dat**: Serialized transaction history

Data is automatically:
- **Saved** after each transaction
- **Loaded** on application startup
- **Backed up** with serialization

## 🎯 GUI Components Used

### Java Swing Components
- `JFrame` - Main window
- `JPanel` - Container panels
- `JButton` - Action buttons
- `JLabel` - Text labels
- `JScrollPane` - Scrollable areas
- `JTable` - Transaction table
- `JDialog` - Modal dialogs
- `JOptionPane` - Message dialogs
- `JFileChooser` - File selection

### Layout Managers
- `BorderLayout` - Main layout
- `GridLayout` - Ticket grid, button groups
- `BoxLayout` - Vertical stacking
- `FlowLayout` - Button rows

### Custom Components
- `GradientPanel` - Custom painted gradient background
- `RoundedPanel` - Rounded corner containers

## 🎨 UI Features

### Visual Effects
- **Gradient Backgrounds**: Smooth color transitions
- **Rounded Corners**: Modern card design
- **Hover Effects**: Interactive feedback
- **Color Coding**: Different colors for different actions
- **Icons**: Emoji icons for visual clarity

### Responsive Design
- **Scrollable Areas**: Handle overflow content
- **Dynamic Sizing**: Adapts to content
- **Modal Dialogs**: Focused user interactions

## 📊 Admin Panel Features

### Statistics Dashboard
- 💰 **Total Revenue**: All-time earnings
- 🎫 **Total Transactions**: Number of completed sales
- 📅 **Today's Revenue**: Current day earnings

### Transaction Table
- Transaction ID
- Ticket Name
- Quantity Purchased
- Total Amount
- Payment Method
- Date & Time

### Actions
- 🔄 **Refresh**: Update statistics and table
- 📥 **Export to CSV**: Download transaction report
- 🗑️ **Clear All Data**: Remove all transactions (with confirmation)
- ❌ **Close**: Exit admin panel

## 🔒 Data Integrity

- **Serialization**: Java object serialization for data persistence
- **Atomic Saves**: Data saved after each transaction
- **Error Handling**: Graceful error management
- **Unique IDs**: Transaction IDs generated using timestamps

## 🎓 Learning Objectives Covered

✅ **GUI Components**: JFrame, JPanel, JButton, JLabel, etc.
✅ **Containers**: Frame, Panel, Dialog
✅ **Layout Managers**: BorderLayout, GridLayout, FlowLayout
✅ **Event Handling**: ActionListener, MouseListener
✅ **Custom Painting**: paintComponent() override
✅ **Data Persistence**: File I/O with serialization
✅ **Object-Oriented Design**: Models, Controllers, Views
✅ **User Experience**: Intuitive workflow and feedback

## 🌟 Advanced Features

- **Custom Graphics**: Gradient painting with Graphics2D
- **Anti-aliasing**: Smooth rendering
- **Color Management**: Consistent color scheme
- **Responsive UI**: Dynamic updates
- **Modal Dialogs**: Focused interactions
- **File Export**: CSV generation
- **Data Analytics**: Revenue tracking

## 🐛 Error Handling

- Input validation for quantity
- File I/O error handling
- Null checks for selections
- Confirmation dialogs for destructive actions

## 📝 Code Quality

- **Comments**: Comprehensive JavaDoc comments
- **Organization**: Logical class separation
- **Naming**: Clear, descriptive names
- **Formatting**: Consistent code style
- **Modularity**: Reusable components

## 🎯 Assignment Requirements Met

✅ Import packages (javax.swing, java.awt)
✅ Setup top-level container (JFrame)
✅ Apply layouts (BorderLayout, GridLayout, FlowLayout)
✅ Add components (Button, Label, Panel, etc.)
✅ Register listeners (ActionListener, MouseListener)
✅ Functional application with complete workflow
✅ Database class instead of SQL server
✅ Custom color theme (bookkaru.com inspired)
✅ Both frontend (GUI) and backend (Database) implemented

## 📸 Screenshots Placeholder

When running:
- Main ticket selection screen with gradient background
- Purchase confirmation dialog
- Admin panel with transaction history
- Success confirmation messages

## 🔮 Future Enhancements

- Print ticket receipts
- QR code generation
- Multi-language support
- Touch screen optimization
- Real-time payment gateway integration
- Discount codes and promotions
- User registration and loyalty program

## 👨‍💻 Developer Notes

This application demonstrates:
- Modern Java Swing GUI development
- Custom component creation
- File-based data persistence
- Professional UI/UX design principles
- Complete CRUD operations
- Analytics and reporting

---

**Created for**: LAB 13 - Open-Ended Lab (GUI in Java)
**Technology**: Java Swing, AWT
**Design Inspiration**: bookkaru.com color palette
**Author**: Student Project
**Date**: 2025
