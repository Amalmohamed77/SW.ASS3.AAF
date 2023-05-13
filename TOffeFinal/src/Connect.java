import java.sql.*;

//UsersData
//Items
//orders
//categories

/**
 * The type Connect.
 */
public class Connect {

    /**
     * The Table name.
     */
    String table_name;


    /**
     * Connect to a sample database
     *
     * @param TB_name the tb name
     * @return
     */
    public Connect (String TB_name){
        table_name = TB_name;
    }

    /**
     * Connect connection.
     *
     * @return the connection
     */
    public Connection connect() {
        Connection conn = null;
        try {
            // db parameters
            String url = "jdbc:sqlite:DataBase/tofee.db";
            // create a connection to the database  
            conn = DriverManager.getConnection(url);

            System.out.println("Connection to SQLite has been established.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
//        finally {
//            try {
//                if (conn != null) {
//                    conn.close();
//                }
//            } catch (SQLException ex) {
//                System.out.println(ex.getMessage());
//            }
//        }
        return conn;
    }


    /**
     * Insert in customer table.
     *
     * @param id          the id
     * @param firstName   the first name
     * @param lastName    the last name
     * @param address     the address
     * @param email       the email
     * @param phoneNumber the phone number
     * @param password    the password
     */
    public void insertInCustomerTable(int id, String firstName, String lastName, String address, String email, String phoneNumber, String password) {
        String sql = "INSERT INTO "+ table_name +"(id, firstName, lastName, address, email, phoneNumber, password) VALUES(?,?,?,?,?,?,?)";

        try{
            Connection conn = this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.setString(2, firstName);
            pstmt.setString(3, lastName);
            pstmt.setString(4, address);
            pstmt.setString(5, email);
            pstmt.setString(6, phoneNumber);
            pstmt.setString(7, password);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    /**
     * Insert in items table.
     *
     * @param id          the id
     * @param name        the name
     * @param price       the price
     * @param brand       the brand
     * @param category    the category
     * @param sealorloose the sealorloose
     * @param description the description
     */
    public void insertInItemsTable(int id, String name, float price, String brand, String category, String sealorloose, String description ) {
        String sql = "INSERT INTO "+ table_name +
        "(id, name, price, brand, category, sealorloose, description) VALUES(?,?,?,?,?,?,?)";

        try{
            Connection conn = this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setFloat(3, price);
            pstmt.setString(4, brand);
            pstmt.setString (5, category);
            pstmt.setString(6, sealorloose);
            pstmt.setString(7, description);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    /**
     * Insert in orders table.
     *
     * @param id            the id
     * @param customerID    the customer id
     * @param items         the items
     * @param itemsAmounts  the items amounts
     * @param paymentMethod the payment method
     * @param totalAmount   the total amount
     * @param Address       the address
     */
    public void insertInOrdersTable(int id, int customerID, String items, String itemsAmounts, String paymentMethod, float totalAmount, String Address) {
        String sql = "INSERT INTO "+ table_name +"(id, customerID, items, itemsAmounts, paymentMethod, totalAmount, Address) VALUES(?,?,?,?,?,?,?)";

        try{
            Connection conn = this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.setInt(2, customerID);
            pstmt.setString(3, items);
            pstmt.setString(4, itemsAmounts);
            pstmt.setString(5, paymentMethod);
            pstmt.setFloat(6, totalAmount);
            pstmt.setString(7, Address);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    /**
     * Select all.
     */
    public void selectAll(){
        if (table_name == "Customer"){
            selectAllFromCustomerTable();
        } else if (table_name == "Item") {
            selectAllFromItemsTable();
        } else if (table_name == "orders") {
            selectAllFromOrdersTable();
        }
    }

    private void selectAllFromCustomerTable() {
        String sql = "SELECT * FROM " + table_name;

        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // loop through the result set
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("firstName") + "\t" +
                    rs.getString("lastName") + "\t" +
                    rs.getString("address") + "\t" +
                    rs.getString("email") + "\t" +
                    rs.getString("phoneNumber") + "\t" +
                    rs.getString("password")
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void selectAllFromItemsTable() {
        String sql = "SELECT * FROM " + table_name;

        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // loop through the result set
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getFloat("price") + "\t" +
                        rs.getString("brand") + "\t" +
                        rs.getString("category") + "\t" +
                        rs.getString("sealorloose") + "\t" +
                        rs.getString("description")
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void selectAllFromOrdersTable() {
        String sql = "SELECT * FROM " + table_name;

        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // loop through the result set
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getInt("customerID") + "\t" +
                        rs.getString("items") + "\t" +
                        rs.getString("itemsAmounts") + "\t" +
                        rs.getString("paymentMethod") + "\t" +
                        rs.getFloat("totalAmount") + "\t" +
                        rs.getString("Address")
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    public void deleteFromTable(int id) {
        String sql = "DELETE FROM "+ table_name +" WHERE id = ?";

        try{
            Connection conn = this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }



    private void updateCustomerTable(int id, String colName, String newVal) {
        String sql = "UPDATE " + table_name + " SET " + colName + " = ? WHERE id = ?";

        try{
            Connection conn = this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);


            pstmt.setString(1, newVal);


            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void updateItemsTable(int id, String colName, String newVal) {
        String sql = "UPDATE " + table_name + " SET " + colName + " = ? WHERE id = ?";

        try{
            Connection conn = this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            if (colName.equals("price") ) {
                pstmt.setFloat(1, Float.parseFloat(newVal));
            } else {
                pstmt.setString(1, newVal);
            }

            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    private void updateOrdersTable(int id, String colName, String newVal) {
        String sql = "UPDATE " + table_name + " SET " + colName + " = ? WHERE id = ?";

        try{
            Connection conn = this.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);

            if (colName.equals("totalAmount")) {
                pstmt.setFloat(1, Float.parseFloat(newVal));
            } else if (colName.equals("customerID")) {
                pstmt.setInt(1, Integer.parseInt(newVal));
            } else {
                pstmt.setString(1, newVal);
            }

            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Check credentials boolean.
     *
     * @param email    the email
     * @param password the password
     * @return the boolean
     */
    public boolean checkCredentials(String email, String password) {
        String sql = "SELECT * FROM Customer WHERE email = ? AND password = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            // If there is a row that matches the provided username and password, return true
            if (rs.next()) {
                return true;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        // If there is no row that matches the provided username, email and password, return false
        return false;
    }

    /**
     * Check mail boolean.
     *
     * @param email the email
     * @return the boolean
     */
    public boolean checkMail(String email) {
        String sql = "SELECT * FROM Customer WHERE email = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            // If there is a row that matches the provided email, return true
            if (rs.next()) {
                return true;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        // If there is no row that matches the provided username and password, return false
        return false;
    }

    /**
     * Check mail id boolean.
     *
     * @param ID    the id
     * @param email the email
     * @return the boolean
     */
    public boolean checkMail_ID(int ID,String email) {
        String sql = "SELECT * FROM Customer WHERE id = ? AND email = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, ID);
            pstmt.setString(2, email);

            ResultSet rs = pstmt.executeQuery();

            // If there is a row that matches the provided email, return true
            if (rs.next()) {
                return true;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        // If there is no row that matches the provided username and password, return false
        return false;
    }

    /**
     * Search view by name.
     *
     * @param key the key
     */
    public void search_viewByName(String key){
        key = '\'' + key + '\'';
        String sql = "SELECT * FROM " + table_name + " WHERE name = " + key + " ;";

        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // loop through the result set
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getFloat("price") + "\t" +
                        rs.getString("brand") + "\t" +
                        rs.getString("category") + "\t" +
                        rs.getString("sealorloose") + "\t" +
                        rs.getString("description")
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Search view by category.
     *
     * @param key the key
     */
    public void search_viewByCategory(String key){
        key = '\'' + key + '\''; 
        String sql = "SELECT * FROM " + table_name + " WHERE categoryName = " + key + " ;";

        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // loop through the result set
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getFloat ("price") + "\t" +
                        rs.getString("brand") + "\t" +
                        rs.getString("category") + "\t" +
                        rs.getString("sealorloose") + "\t" +
                        rs.getString("description")
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Gets last user id.
     *
     * @return the last user id
     */
    public int getLastUserId() {
        int lastId = -1;

        try {
            // create a SQL statement to retrieve the max user ID from the user table
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT MAX(id) FROM "+ table_name);

            // if there is a last ID, retrieve it
            if (rs.next()) {
                lastId = rs.getInt(1);
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lastId;
    }


    public float getPriceById(int id) {
        float price = 0;

        try {
            Connection conn = this.connect();
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT price FROM " + table_name + " WHERE id = " + id );

            if (rs.next()) {
                price = rs.getFloat(1);
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return price;
    }
}
