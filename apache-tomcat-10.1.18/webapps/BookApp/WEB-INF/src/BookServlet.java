import java.io.IOException;// Its used to handle input output errors//
import java.io.PrintWriter;// Its used to send output to the browser //
import java.sql.Connection;// to connect with postgresql*/
import java.sql.DriverManager;//its used to established database connection //
import java.sql.PreparedStatement;//its executes parametrized sql queries(Prevent sql injection) //
import java.sql.ResultSet;/*its store the data return from the select query */
import jakarta.servlet.http.HttpServlet;//its require to create http servlets //
import jakarta.servlet.http.HttpServletRequest;/*its is use to get the data from client request */
import jakarta.servlet.http.HttpServletResponse;/*send response to the client */
public class BookServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest req,HttpServletResponse res) /* doGet method help to hANDEL GET REQUEST FROM THE BROWSER */                                                                                      
        throws IOException{
            res.setContentType("text/html");/*response is text or html */
            PrintWriter out=res.getWriter();/*res.getWriter() its used to create outputstream to write html to the browser  */
            String key=req.getParameter("key");/*req.getParameter("key") used to  read search keyword send from the html form input name key */
            try{
                Class.forName("org.postgresql.Driver");// it help to you load postgresql driver class into memory

                Connection con=DriverManager.getConnection(
                    "jdbc:postgresql://aws-1-ap-south-1.pooler.supabase.com:5432/postgres?",
                    "postgres.uzxomuedohioizswcyxy",
                    "Rupsha124@#"
                    );/*DriverManager.getConnection() method is used to establish a connection to the database using the provided URL, username, and password. */
                String sql="SELECT * FROM public.books WHERE title ILIKE ? OR author ILIKE ?";//its selects all columns from books table ilike is used for case insensitive search in postgresql and ? is used as a placeholder for the search keyword 
                PreparedStatement ps=con.prepareStatement(sql);//use to compile sql query
                ps.setString(1,"%"+key+"%");//that require for partial matching
                   ps.setString(2,"%"+key+"%");//that require for partial matching
                   ResultSet rs=ps.executeQuery();//this line use to execute select query and store the result in the resultdset
                   out.println("<h2>Book List</h2>");//used to display result or output in html format
                   out.println("<table border='1'>");//used to display result or output in html format
                   out.println("<tr><th>Title</th><th>Author</th><th>Price</th></tr>");//used to display result or output in html format  
                   while(rs.next()){
                    //used to retrive column vaalue from database and store in resultset
                    out.println("<tr>");//used to display result or output in html format
                    out.println("<td>"+rs.getString("title")+"</td>");//used to display result or output in html format 

                     out.println("<td>"+rs.getString("author")+"</td>"); //this used to fetch data from database and display in html format
                     out.println("<td>"+rs.getInt("price")+"</td>");
                     out.println("</tr>");

         }
         out.println("</table>");//used to display result or output in html format
                   con.close();//close the connection
            }
            catch(Exception e){
                out.println("<p>Error: "+e+"</p>");
            }

    }
}
