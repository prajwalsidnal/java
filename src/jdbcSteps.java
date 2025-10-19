import java.sql.*; // step1 : import package


public class jdbcSteps{
    public static void main(String[] args) {
        try {  // Exception Handling is compalsary


            // Step2 : Make connection, the above line creates the connection between java to Database

            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Quiz", "postgres", "12345");
            System.out.println("connection Established");

            // Step 3 : we create the statement
            Statement st = con.createStatement();

            //Step 4 : Will execute particular statement or the sql query
            ResultSet rs = st.executeQuery("select * from quizq");


            rs.next(); // it is the method which helps to run heading line to 1st row in a table


            //step5 : process , here the fetching , inserting , deleting , updateing process has to be done
            String output = rs.getString(1);
            System.out.println(output);

            // Step6 : finally close the connection
            con.close();
            System.out.println("connection closed");

        }
        catch(Exception e){
            System.out.println(e);
        }

    }
}