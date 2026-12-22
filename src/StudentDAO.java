import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {
  
  public boolean addStudent(Student student) {

    String sql = "INSERT INTO student (name, age, marks, email) VALUES (?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
        PreparedStatement pstmt = con.prepareStatement(sql)) {

        pstmt.setString(1, student.name);
        pstmt.setInt(2, student.age);
        pstmt.setInt(3, student.marks);
        pstmt.setString(4, student.email);

        int rows = pstmt.executeUpdate();

        System.out.println(rows + " student added successfully!");
        return rows > 0;
  
    } catch (SQLException e) {
        if (e.getErrorCode() == 1062){
            System.out.println("Email already exists! Please use another email.");
        } else {
            e.printStackTrace();
        }
        return false;
    }
  }

  
    public void displayStudents() {

      String sql = "SELECT * FROM student";

      try (Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()) {

          String line = "+-------+-----------------+-------+---------+---------------------------+";

          System.out.println(line);
          System.out.printf("| %-5s | %-15s | %-5s | %-7s | %-25s | %n",
              "ID", "NAME", "AGE", "MARKS", "EMAIL");
          System.out.println(line);

          while (rs.next()) {
              System.out.printf("| %-5d | %-15s | %-5d | %-7d | %-25s |%n",
                  rs.getInt("id"),
                  rs.getString("name"),
                  rs.getInt("age"),
                  rs.getInt("marks"),
                  rs.getString("email")
              );
          }
          System.out.println(line);
      
      } catch (SQLException e) {
            e.printStackTrace();
      }    
    }

    public void updateStudent(int id, int marks) {

      String sql = "UPDATE student SET marks = ? WHERE id = ?";

      try (Connection con = DBConnection.getConnection();
           PreparedStatement pstmt = con.prepareStatement(sql)) {
        
        pstmt.setInt(1, marks);
        pstmt.setInt(2, id);

        int rows = pstmt.executeUpdate();

        if (rows > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student ID not found!");
        }
        
      } catch (SQLException e) {
          e.printStackTrace();
      }
    }

    
    public void deleteStudent(int id) {

      String sql = "DELETE FROM student WHERE id = ?";

      try (Connection con = DBConnection.getConnection();
          PreparedStatement pstmt = con.prepareStatement(sql)) {

          pstmt.setInt(1, id);

          int rows = pstmt.executeUpdate();

          if (rows > 0){
            System.out.println("Student deleted successfully!");
          } else {
            System.out.println("Student ID not found");
          }

      } catch (SQLException e) {
          e.printStackTrace();
      }
    }
  }

