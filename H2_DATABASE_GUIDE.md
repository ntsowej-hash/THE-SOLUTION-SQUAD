# 📊 H2 Database Console Guide

## 🔍 What is H2 Database?

H2 is a lightweight, fast, in-memory database perfect for development and testing. Your Smart Garden Planner uses H2 to store:
- User accounts
- Garden layouts
- Chat messages
- Password reset tokens

---

## 🚀 How to Access H2 Console

### Step 1: Start Your Application
Make sure your Spring Boot application is running on `localhost:8080`

### Step 2: Open H2 Console
Navigate to: **http://localhost:8080/h2-console**

### Step 3: Login with These Credentials

```
JDBC URL:  jdbc:h2:mem:gardendb
User Name: sa
Password:  (leave empty)
```

Click **Connect** ✅

---

## 📋 Available Tables

Once connected, you'll see these tables in the left panel:

### 1. **USERS**
Stores user account information
```sql
SELECT * FROM USERS;
```

### 2. **GARDEN_LAYOUTS**
Stores saved garden plans
```sql
SELECT * FROM GARDEN_LAYOUTS ORDER BY CREATED_AT DESC;
```

### 3. **CHAT_MESSAGES**
Stores chat history
```sql
SELECT * FROM CHAT_MESSAGES ORDER BY CREATED_AT DESC;
```

### 4. **PASSWORD_RESET_TOKENS**
Stores password reset tokens
```sql
SELECT * FROM PASSWORD_RESET_TOKENS;
```

---

## 💡 Useful SQL Queries

### View All Tables
```sql
SHOW TABLES;
```

### Count Records in Each Table
```sql
SELECT COUNT(*) AS total_users FROM USERS;
SELECT COUNT(*) AS total_layouts FROM GARDEN_LAYOUTS;
SELECT COUNT(*) AS total_messages FROM CHAT_MESSAGES;
SELECT COUNT(*) AS total_tokens FROM PASSWORD_RESET_TOKENS;
```

### View Recent Chat Messages
```sql
SELECT SENDER, CONTENT, CREATED_AT 
FROM CHAT_MESSAGES 
WHERE MESSAGE_TYPE = 'CHAT'
ORDER BY CREATED_AT DESC 
LIMIT 20;
```

### View User's Garden Layouts
```sql
SELECT u.FULL_NAME, g.PLANT_NAME, g.TOTAL_PLANTS, g.CREATED_AT
FROM USERS u
JOIN GARDEN_LAYOUTS g ON u.ID = g.USER_ID
ORDER BY g.CREATED_AT DESC;
```

### View Active Password Reset Tokens
```sql
SELECT EMAIL, TOKEN, EXPIRY_DATE, USED
FROM PASSWORD_RESET_TOKENS
WHERE USED = FALSE AND EXPIRY_DATE > CURRENT_TIMESTAMP;
```

### Delete Old Chat Messages (older than 7 days)
```sql
DELETE FROM CHAT_MESSAGES 
WHERE CREATED_AT < DATEADD('DAY', -7, CURRENT_TIMESTAMP);
```

### Clear All Data (Reset Database)
```sql
DELETE FROM CHAT_MESSAGES;
DELETE FROM PASSWORD_RESET_TOKENS;
DELETE FROM GARDEN_LAYOUTS;
DELETE FROM USERS;
```

---

## 🔄 In-Memory vs File-Based Database

### Current Setup: **In-Memory** (Default)
```properties
spring.datasource.url=jdbc:h2:mem:gardendb
```
✅ **Pros:** Fast, no file management
❌ **Cons:** Data lost when app stops

### Alternative: **File-Based** (Persistent)
To keep data after restart, change in `application.properties`:
```properties
spring.datasource.url=jdbc:h2:file:./data/gardendb
```
✅ **Pros:** Data persists across restarts
❌ **Cons:** Slightly slower, creates files

---

## 🛠️ Common Issues & Solutions

### Issue 1: "Database not found"
**Solution:** Make sure JDBC URL is exactly: `jdbc:h2:mem:gardendb`

### Issue 2: "Table not found"
**Solution:** 
1. Make sure app is running
2. Tables are created automatically when you use features
3. Try creating a user, sending a chat message, etc.

### Issue 3: Console won't load
**Solution:** 
1. Check if app is running on port 8080
2. Verify `spring.h2.console.enabled=true` in application.properties
3. Try: http://localhost:8080/h2-console

### Issue 4: Data disappeared
**Solution:** This is normal with in-memory DB! Data is lost when app restarts.
To persist data, switch to file-based configuration (see above).

---

## 📊 Database Schema

### USERS Table
| Column      | Type         | Description           |
|-------------|--------------|----------------------|
| ID          | BIGINT       | Primary key          |
| FULL_NAME   | VARCHAR(255) | User's full name     |
| EMAIL       | VARCHAR(255) | Email (unique)       |
| PASSWORD    | VARCHAR(255) | Password (plain text)|
| CREATED_AT  | TIMESTAMP    | Account creation     |

### GARDEN_LAYOUTS Table
| Column       | Type         | Description          |
|--------------|--------------|---------------------|
| ID           | BIGINT       | Primary key         |
| USER_ID      | VARCHAR(255) | User identifier     |
| PLANT_NAME   | VARCHAR(255) | Type of plant       |
| LENGTH       | DOUBLE       | Garden length (m)   |
| WIDTH        | DOUBLE       | Garden width (m)    |
| ROWS         | INTEGER      | Number of rows      |
| COLUMNS      | INTEGER      | Number of columns   |
| TOTAL_PLANTS | INTEGER      | Total plant count   |
| CREATED_AT   | TIMESTAMP    | Creation time       |

### CHAT_MESSAGES Table
| Column       | Type         | Description          |
|--------------|--------------|---------------------|
| ID           | BIGINT       | Primary key         |
| CONTENT      | VARCHAR(255) | Message text        |
| SENDER       | VARCHAR(255) | Username            |
| MESSAGE_TYPE | VARCHAR(50)  | CHAT/JOIN/LEAVE     |
| CREATED_AT   | TIMESTAMP    | Message time        |

### PASSWORD_RESET_TOKENS Table
| Column       | Type         | Description          |
|--------------|--------------|---------------------|
| ID           | BIGINT       | Primary key         |
| TOKEN        | VARCHAR(255) | Reset token (UUID)  |
| EMAIL        | VARCHAR(255) | User email          |
| EXPIRY_DATE  | TIMESTAMP    | Token expiration    |
| USED         | BOOLEAN      | Token used flag     |
| CREATED_AT   | TIMESTAMP    | Token creation      |

---

## 🎯 Quick Tips

1. **Auto-refresh**: H2 console doesn't auto-refresh. Click "Refresh" button to see new data.

2. **SQL History**: Use ↑/↓ arrow keys to navigate previous queries.

3. **Export Data**: Click "CSV" button to export query results.

4. **Multiple Queries**: Separate queries with semicolon (;) to run multiple at once.

5. **Case Sensitivity**: Table and column names are UPPERCASE in H2.

---

## 🔒 Security Note

⚠️ **Important:** H2 console is enabled for development only!

For production:
```properties
spring.h2.console.enabled=false
```

And use a production database like PostgreSQL or MySQL.

---

## 📚 Additional Resources

- [H2 Database Documentation](http://www.h2database.com/html/main.html)
- [Spring Boot H2 Guide](https://www.baeldung.com/spring-boot-h2-database)
- [SQL Tutorial](https://www.w3schools.com/sql/)

---

**Happy Database Exploring! 🌱📊**
