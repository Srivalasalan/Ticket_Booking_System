package Ticket_Booking_System;

import java.sql.*;
import java.util.Scanner;

public class ticketBooking {

    String url;
    String userName;
    String pass;
    Connection con = null;

    public ticketBooking(String url, String userName, String pass) {
        this.url = url;
        this.userName = userName;
        this.pass = pass;

    }

    public void connectDB() throws SQLException {
        if (con == null) {
            con = DriverManager.getConnection(url, userName, pass);
            System.out.println("DB Connected......");
        }

    }

    public void createTable() throws SQLException {

        String query = "Create Table Theatre(Theatre_Name varchar(100) primary key,Theatre_Place varchar(100) not null, Screen1_Movie varchar(50) not null,"
                + "Screen2_Movie varchar(50) not null,Screen3_Movie varchar(50) not null, priceFC double precision not null, priceSC double precision not null,"
                + " priceBC double precision not null)";

        try {
            connectDB();
            Statement st = con.createStatement();
            boolean res = st.execute(query);
            if (res) {
                System.out.println("Table Created");
            } else {
                System.out.println("Table Not Created");
            }
        } catch (SQLException e) {
            System.out.println("table already exists");

        }
    }

    public void insertDetails() throws SQLException {
        connectDB();

        if (con != null) {
            String query = "Insert into Theatre(Theatre_Name,Theatre_Place,Screen1_Movie,Screen2_Movie,Screen3_Movie,priceFC,priceSC,priceBC) "
                    + "values('Sathyam Cinemas','Royapettah','Leo','Jawan','Vikram',200.0,150.0,200.0),"
                    + "('Escape Cinemas','Mount Road','Kaithi','Indian 2','Beast',100.0,190.0,200.0),"
                    + "('PVR Ampa','Aminjikarai','Thunivu','Varisu','Doctor',60.0,60.0,60.0),"
                    + "('Palazzo','Vadapalani','Kantara: A Legend Chapter-1','Idly Kadai','Nayakan',150.0,200.0,110.0),"
                    + "('Kasi Talkies','Ashok Nagar','Soorarai Pottru','Jai Bhim','Thalapathi',130.0,150.0,170.0)";

            Statement st = con.createStatement();
            int m = st.executeUpdate(query);
            System.out.println("Rows Inserted: " + m);

        }
        if (con != null) {
            con.close();
        }
    }

    public void conIsClosed() {
        try {
            if (con == null) {
                System.out.println("Connection is null");
            } else if (con.isClosed()) {
                System.out.println("Connection is already closed");
            } else {
                System.out.println("Connection is open, closing now...");
                con.close();
                System.out.println("Connection closed");
            }
        } catch (SQLException e) {
            System.out.println("Already Null");
            e.printStackTrace();

        }
    }

    public void deleteDetails() throws SQLException {

        try {
            connectDB();
        } catch (SQLException e) {

            e.printStackTrace();
        }

        Scanner scan = new Scanner(System.in);
        if (con != null) {
            boolean exit = true;
            while (exit) {
                System.out.println(
                        "\n1.Delete Theatre Name\n2.Delete Theatre Location\n3.Delete Screen1 Movie\n4.Delete Screen2 Movie\n5.Delete Screen3 Movie"
                                + "\n6.Delete priceFC\n7.Delete priceSC\n8.Delete priceBC\n9.Exit");

                System.out.print("Enter the Choice: ");
                int choice = scan.nextInt();

                switch (choice) {
                    case 1: {
                        System.out.print("\nEnter the Theatre Name: ");
                        String Tname = scan.nextLine();
                        String query = "Delete from Theatre where Theatre_Name=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setString(1, Tname);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows + " Theatre Name Deleted ");
                    }
                        break;

                    case 2: {
                        System.out.print("Enter the Theatre Place: ");
                        String Tplace = scan.nextLine();
                        String query = "Delete from Theatre where Theatre_Place=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setString(1, Tplace);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows + " Theatre Place Deleted");

                    }
                        break;

                    case 3: {
                        System.out.print("Enter the Movie Name(Scr1): ");
                        String scr1 = scan.nextLine();
                        String query = "Delete from Theatre where Screen1_Movie=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setString(1, scr1);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows + " Movie Deleted from Screen1");
                    }
                        break;
                    case 4: {
                        System.out.print("Enter the Movie Name(Scr2): ");
                        String scr2 = scan.nextLine();
                        String query = "Delete from Theatre where Screen2_Movie=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setString(1, scr2);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows + " Movie Deleted from Screen2");
                    }
                        break;
                    case 5: {
                        System.out.print("Enter the Movie Name(Scr3): ");
                        String scr3 = scan.nextLine();
                        String query = "Delete from Theatre where Screen3_Movie=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setString(1, scr3);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows + " Movie Deleted from Screen3");
                    }
                        break;
                    case 6: {
                        System.out.print("Enter the Price of First Class: ");
                        double priceFC = scan.nextDouble();
                        String query = "Delete from Theatre where priceFC=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setDouble(1, priceFC);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows + " Price Deleted from First Class");
                    }
                        break;
                    case 7: {
                        System.out.print("Enter the Price of Second Class: ");
                        double priceSC = scan.nextDouble();
                        String query = "Delete from Theatre where priceSC=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setDouble(1, priceSC);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows + " Price Deleted from Second Class");
                    }
                        break;
                    case 8: {
                        System.out.print("Enter the Price of Balcony Class: ");
                        double priceBC = scan.nextDouble();
                        String query = "Delete from Theatre where priceBC=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setDouble(1, priceBC);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows + " Price Deleted from Balcony Class");
                    }
                        break;
                    case 9: {
                        System.out.println("Thank You For Visiting....");
                        exit = false;
                    }
                        break;
                    default: {
                        System.out.print("Invalid Choice! Enter a Valid Choice: ");
                    }
                        break;
                }
            }
        }

    }

    public void updateDetails() throws SQLException {

        try {
            connectDB();
        } catch (SQLException e) {

            System.out.println("Error occured");
        }
        Scanner scan = new Scanner(System.in);
        if (con != null) {
            boolean exit = true;

            while (exit) {
                System.out.println(
                        "\n1.Update Screen1 Movie\n2.Update Screen2\n3.Update Screen3\n4.Update First Class Price\n5.Update Second Class Price"
                                + "\n6.Update Balcony Class Price\n7.Exit");
                System.out.print("Enter Your Choice: ");

                int opt = scan.nextInt();
                scan.nextLine();
                switch (opt) {
                    case 1: {
                        System.out.print("Enter the Theatre Name: ");
                        String Tname = scan.nextLine();
                        System.out.print("\nEnter New Screen1 Movie: ");
                        String nSc1 = scan.nextLine();
                        String query = "Update Theatre Set Screen1_Movie=? where Theatre_Name=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setString(1, nSc1);
                        pstmt.setString(2, Tname);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows > 0 ? "Screen1 Updated" : "No match Found");

                    }
                        break;

                    case 2: {
                        System.out.print("Enter the Theatre Name: ");
                        String Tname = scan.nextLine();
                        System.out.print("\nEnter New Screen2 Movie: ");
                        String nSc2 = scan.nextLine();
                        String query = "Update Theatre Set Screen2_Movie=? where Theatre_Name=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setString(1, nSc2);
                        pstmt.setString(2, Tname);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows > 0 ? "Screen2 Updated" : "No match Found");

                    }
                        break;

                    case 3: {

                        System.out.print("Enter the Theatre Name: ");
                        String Tname = scan.nextLine();
                        System.out.print("\nEnter New Screen3 Movie: ");
                        String nSc3 = scan.nextLine();
                        String query = "Update Theatre Set Screen3_Movie=? where Theatre_Name=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setString(1, nSc3);
                        pstmt.setString(2, Tname);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows > 0 ? "Screen3 Updated" : "No match Found");

                    }
                        break;

                    case 4: {
                        System.out.print("Enter the Theatre Name: ");
                        String Tname = scan.nextLine();
                        System.out.print("\nEnter New FC_Price for the Movie: ");
                        double nFcPrice = scan.nextDouble();
                        String query = "Update Theatre Set priceFC=? where Theatre_Name=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setDouble(1, nFcPrice);
                        pstmt.setString(2, Tname);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows > 0 ? "First Class Price Updated" : "No match Found");

                    }
                        break;

                    case 5: {
                        System.out.print("Enter the Theatre Name: ");
                        String Tname = scan.nextLine();
                        System.out.print("\nEnter New SC_Price for the Movie: ");
                        double nScPrice = scan.nextDouble();
                        String query = "Update Theatre Set priceSC=? where Theatre_Name=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setDouble(1, nScPrice);
                        pstmt.setString(2, Tname);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows > 0 ? "Second Class Price Updated" : "No match Found");

                    }
                        break;

                    case 6: {
                        System.out.print("Enter the Theatre Name: ");
                        String Tname = scan.nextLine();
                        System.out.print("\nEnter New BC_Price for the Movie: ");
                        double nBcPrice = scan.nextDouble();
                        String query = "Update Theatre Set priceBC=? where Theatre_Name=?";
                        PreparedStatement pstmt = con.prepareStatement(query);
                        pstmt.setDouble(1, nBcPrice);
                        pstmt.setString(2, Tname);
                        int rows = pstmt.executeUpdate();
                        System.out.println(rows > 0 ? "Balcony Class Price Updated" : "No match Found");

                    }
                        break;

                    case 7: {
                        System.out.println("Thanks for Visiting.........");
                        exit = false;
                    }
                        break;

                    default: {
                        System.out.print("Invalid Choice! Enter a Valid Choice: ");

                    }
                        break;
                }
            }
        }

    }

    public void viewTable() throws SQLException {
        String query = "Select * from Theatre";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        while (rs.next()) {
            System.out.println(rs.getString("Theatre_Name") + rs.getString("Theatre_Place")
                    + rs.getString("Screen1_Movie") + rs.getString("Screen2_Movie") + rs.getString("Screen3_Movie")
                    + rs.getDouble("priceFC") + rs.getDouble("priceSC") + rs.getDouble("priceBC"));

        }
    }

    public static void main(String[] args) throws SQLException {
        ticketBooking conn = new ticketBooking("jdbc:postgresql://localhost:5432/test", "postgres", "root");
        Scanner scan = new Scanner(System.in);
        try {
            conn.createTable();
        } catch (SQLException e) {
            System.out.println("Table Already Exists.....");
        }

        boolean exit = true;
        while (exit) {

            System.out.println("\n1.Insert Data \n2.Update Data \n3.Delete Data \n4.View Table \n5.Exit");
            System.out.print("Enter a Choice: ");
            int opt = scan.nextInt();

            switch (opt) {
                case 1: {
                    try {
                        conn.insertDetails();
                    } catch (Exception e) {
                        System.out.println("Data Already Inserted");
                    }

                }
                    break;

                case 2: {
                    conn.updateDetails();
                }
                    break;
                case 3: {
                    conn.deleteDetails();
                }
                    break;

                case 4: {
                    conn.viewTable();

                }
                    break;
                case 5: {
                    System.out.println("Thanks for Visiting..........");
                    exit = false;
                    conn.conIsClosed();
                    break;

                }

                default: {
                    System.out.print("Invalid Choice! Enter a Valid Choice: ");
                }
                    break;
            }
        }
        scan.close();

    }

}
