<%-- 
    Document   : get_list_output
    Created on : 18 Apr 2025, 2:32:09 PM
    Author     : kadyk
--%>

<%@page import="java.util.List"%>
<%@page import="za.ac.tut.enities.Book"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>get list output Page</title>
    </head>
    <body>
        <h1>Get Book List!</h1>
        <%
           List<Book> list = (List<Book>)request.getAttribute("list");
           for (int i = 0; i < list.size(); i++) {
                   Book b = list.get(i);
                   %>
                   <table>
                       <th>Title</th><th>Author Name</th><th>Author Surname</th>
                       <tr><td><%=b.getTitle()%></td>
                           <td><%=b.getAuthor().getName()%></td>
                           <td><%=b.getAuthor().getSurname()%></td></tr>
                       
                   </table>
                   <%
               }
        %>
    </body>
</html>
