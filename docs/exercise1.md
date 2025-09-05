# Aufgabenblatt 1

**Author:** Dominik Knaup
**Email:** st187468@stud.uni-stuttgart.de

## Task 1

![Aufgabe 1, Image](Aufgabe1.png)

---

## Task 2

### 2.1

**a)**

```sql
CREATE TABLE IF NOT EXISTS todos (
    id INT PRIMARY KEY,
    title VARCHAR(100),
    description VARCHAR(500)
);
```

**b)**

```sql
INSERT INTO todos (id, title, description)
VALUES (1, 'Dekorieren', 'Es ist nun endlich so weit! Mit dem 01. November wird es Zeit, zügig die Weihnachtsdekorationen auszupacken.');
```

**c)**

```sql
SELECT description
FROM todos
WHERE description LIKE '%Weihnacht%';
```

**Output:**

- "Es ist nun endlich so weit! Mit dem 01. November wird es Zeit, zügig die Weihnachtsdekorationen auszupacken."
- "Bald sollte ich Weihnachtsplaetzchen backen."

---

### 2.2

**a)**

```java
package de.pe2;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final int[] arrayIndexes = {20, 44, 50, 13, 17, 33, 41, 68, 77, 44, 29, 72, 48, 71, 37, 48, 11, 69, 5, 65, 65};
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        DatabaseConnection dbConnection = null;
        try {
            dbConnection = new DatabaseConnection();
            Dao<Letter, Integer> letterDao = DaoManager.createDao(dbConnection.getConnectionSource(), Letter.class);

            List<String> wordLetters = new ArrayList<>();
            for (int id : arrayIndexes) {
                Letter letter = letterDao.queryForId(id);
                if (letter != null) {
                    wordLetters.add(letter.getLetter());
                }
            }

            String solutionWord = String.join("", wordLetters);
            System.out.println(solutionWord);

        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Database error occurred", exception);
        } finally {
            if (dbConnection != null) {
                dbConnection.closeConnection();
            }
        }
    }
}
```

```java
package de.pe2;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "letters")
public class Letter {
    @DatabaseField(id = true)
    private Integer id;

    @DatabaseField(canBeNull = false)
    private String letter;

    // Getter and Setter for ID
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // Getter and Setter for Letter
    public String getLetter() {
        return letter;
    }

    public void setLetter(String letter) {
        this.letter = letter;
    }
}
```

```java
package de.pe2;

import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.support.ConnectionSource;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DatabaseConnection {
    private static final Logger LOGGER = Logger.getLogger(DatabaseConnection.class.getName());
    private static final String DATABASE_URL = "jdbc:mariadb://bilbao.informatik.uni-stuttgart.de/pe2-db-a1";
    private static final String USER = "pe2-nutzer";
    private static final String PASSWORD = "esJLtFm6ksCT4mCyOS";

    private ConnectionSource connectionSource;

    public DatabaseConnection() throws SQLException {
        this.connectionSource = new JdbcConnectionSource(DATABASE_URL, USER, PASSWORD);
    }

    public ConnectionSource getConnectionSource() {
        return connectionSource;
    }

    public void closeConnection() {
        if (connectionSource != null) {
            try {
                connectionSource.close();
            } catch (Exception exception) {
                LOGGER.log(Level.SEVERE, "Failed to close database connection", exception);
            }
        }
    }
}
```

Output:

EntwickLUnGPrOgrAMMII

**b)**

```java
package de.pe2;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;

import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        DatabaseConnection dbConnection = null;
        try {
            dbConnection = new DatabaseConnection();
            Dao<Letter, Integer> letterDao = DaoManager.createDao(dbConnection.getConnectionSource(), Letter.class);

            findLetterId(letterDao, "V");
            findLetterId(letterDao, "b");
            findLetterId(letterDao, "t");

        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Database error occurred", exception);
        } finally {
            if (dbConnection != null) {
                dbConnection.closeConnection();
            }
        }
    }

    private static void findLetterId(Dao<Letter, Integer> letterDao, String letter) throws SQLException {
        List<Letter> letters = letterDao.queryForEq("letter", letter);
        System.out.print("IDs für '" + letter + "' = ");
        for (Letter l : letters) {
            System.out.print(l.getId() + " ");
        }
        System.out.println();
    }
}
```

```java
package de.pe2;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "letters")
public class Letter {
    @DatabaseField(id = true)
    private Integer id;

    @DatabaseField(canBeNull = false)
    private String letter;

    // Getter and Setter for ID
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // Getter and Setter for Letter
    public String getLetter() {
        return letter;
    }

    public void setLetter(String letter) {
        this.letter = letter;
    }
}
```

```java
package de.pe2;

import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.support.ConnectionSource;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DatabaseConnection {
    private static final Logger LOGGER = Logger.getLogger(DatabaseConnection.class.getName());
    private static final String DATABASE_URL = "jdbc:mariadb://bilbao.informatik.uni-stuttgart.de/pe2-db-a1";
    private static final String USER = "pe2-nutzer";
    private static final String PASSWORD = "esJLtFm6ksCT4mCyOS";

    private ConnectionSource connectionSource;

    public DatabaseConnection() throws SQLException {
        this.connectionSource = new JdbcConnectionSource(DATABASE_URL, USER, PASSWORD);
    }

    public ConnectionSource getConnectionSource() {
        return connectionSource;
    }

    public void closeConnection() {
        if (connectionSource != null) {
            try {
                connectionSource.close();
            } catch (Exception exception) {
                LOGGER.log(Level.SEVERE, "Failed to close database connection", exception);
            }
        }
    }
}
```

Output:

IDs für 'V' = 52 78

IDs für 'b' = 9 32 58

IDs für 't' = 50 76

**c)**

```java
package de.pe2;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;

import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        DatabaseConnection dbConnection = null;
        try {
            dbConnection = new DatabaseConnection();
            Dao<Letter, Integer> letterDao = DaoManager.createDao(dbConnection.getConnectionSource(), Letter.class);

            List<Letter> letters = letterDao.queryForAll();
            int sum = letters.stream().mapToInt(Letter::getId).sum();
            double average = letters.stream().mapToInt(Letter::getId).average().orElse(0.0);

            System.out.println("Summe der IDs = " + sum);
            System.out.println("Durchschnittswert der IDs = " + average);

        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Database error occurred", exception);
        } finally {
            if (dbConnection != null) {
                dbConnection.closeConnection();
            }
        }
    }
}
```

```java
package de.pe2;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "letters")
public class Letter {
    @DatabaseField(id = true)
    private Integer id;

    @DatabaseField(canBeNull = false)
    private String letter;

    // Getter and Setter for ID
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // Getter and Setter for Letter
    public String getLetter() {
        return letter;
    }

    public void setLetter(String letter) {
        this.letter = letter;
    }
}
```

```java
package de.pe2;

import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.support.ConnectionSource;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DatabaseConnection {
    private static final Logger LOGGER = Logger.getLogger(DatabaseConnection.class.getName());
    private static final String DATABASE_URL = "jdbc:mariadb://bilbao.informatik.uni-stuttgart.de/pe2-db-a1";
    private static final String USER = "pe2-nutzer";
    private static final String PASSWORD = "esJLtFm6ksCT4mCyOS";

    private ConnectionSource connectionSource;

    public DatabaseConnection() throws SQLException {
        this.connectionSource = new JdbcConnectionSource(DATABASE_URL, USER, PASSWORD);
    }

    public ConnectionSource getConnectionSource() {
        return connectionSource;
    }

    public void closeConnection() {
        if (connectionSource != null) {
            try {
                connectionSource.close();
            } catch (Exception exception) {
                LOGGER.log(Level.SEVERE, "Failed to close database connection", exception);
            }
        }
    }
}
```

Output:

Summe der IDs = 4167

Durchschnittswert der IDs = 50.81707317073171

---

## Task 3

**a)**

Request:

https://api.chucknorris.io/jokes/random?category=history

Response Body:

```json
{
  "categories": ["history"],
  "created_at": "2020-01-05 13:42:19.576875",
  "icon_url": "https://api.chucknorris.io/img/avatar/chuck-norris.png",
  "id": "t_wyddbstys8ubos8oni4q",
  "updated_at": "2020-01-05 13:42:19.576875",
  "url": "https://api.chucknorris.io/jokes/t_wyddbstys8ubos8oni4q",
  "value": "Chuck Norris originally wrote the first dictionary. The definition for each word is as follows - A swift roundhouse kick to the face."
}
```

**b)**

POST Request:

```bash
###
POST https://postman-echo.com/post
Content-Type: application/json

{"key": "pe2ws23", "purpose": "This is a test."}
```

```json
{
  "args": {},
  "data": {
    "key": "pe2ws23",
    "purpose": "This is a test."
  },
  "files": {},
  "form": {},
  "headers": {
    "host": "postman-echo.com",
    "x-request-start": "t=1730833166.740",
    "connection": "close",
    "content-length": "48",
    "x-forwarded-proto": "https",
    "x-forwarded-port": "443",
    "x-amzn-trace-id": "Root=1-672a6b0e-32f8eb0c0b7909ff55b460c3",
    "content-type": "application/json",
    "user-agent": "IntelliJ HTTP Client/IntelliJ IDEA 2024.2.3",
    "accept-encoding": "br, deflate, gzip, x-gzip",
    "accept": "*/*",
    "cookie": "sails.sid=s%3AvbfNoTsHxtfsX84WM2h7TfZyp_yWHc7T.1xpZH43cM62HuWUZKDtQMFyBhmtS3aIAYSQcIcKspiI"
  },
  "json": {
    "key": "pe2ws23",
    "purpose": "This is a test."
  },
  "url": "https://postman-echo.com/post"
}
```

**c)**

### 1. Create a new DVD

- **Method:** `POST`
- **Path:** `/dvds`
- **Description:** Adds a new DVD to the web shop. The DVD data (e.g., title, category, age restriction) is sent in the
  request body.

---

### 2. Retrieve All DVDs (with Filters)

- **Method:** `GET`
- **Path:** `/dvds`
- **Description:** Retrieves a list of all DVDs. Optional filter parameters can be used:
    - `category`: Filters by a specific category (e.g., `?category=action`).
    - `title`: Filters by a string contained in the DVD title (e.g., `?title=Matrix`).
    - `restricted`: Filters by DVDs with age restrictions (`?restricted=true` or `?restricted=false`).

**Example:**
`GET /dvds?category=action&title=Matrix&restricted=false`

---

### 3. Retrieve a Single DVD by ID

- **Method:** `GET`
- **Path:** `/dvds/{id}`
- **Description:** Retrieves details of a single DVD based on its unique ID.

**Example:**
`GET /dvds/12345`

---

### 4. Update a DVD by ID

- **Method:** `PUT`
- **Path:** `/dvds/{id}`
- **Description:** Updates information for an existing DVD. The updated DVD data is sent in the request body.

**Example:**
`PUT /dvds/12345`

---

### 5. Delete a DVD by ID

- **Method:** `DELETE`
- **Path:** `/dvds/{id}`
- **Description:** Deletes a DVD from the web shop based on its ID.

**Example:**
`DELETE /dvds/12345`
