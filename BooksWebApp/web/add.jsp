<%-- 
    Document   : add
    Created on : 18 Apr 2025, 1:17:16 PM
    Author     : kadyk
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>add Page</title>
    </head>
    <body>
        <h1>Add Books!</h1>
        <form action="AddServlet" method="POST">
            <table>
                <tr>
                    <td>ISBN</td>
                    <td><input type="text" name="isbn"></td>
                </tr>
                 <tr>
                    <td>TITLE</td>
                    <td><input type="text" name="title"></td>
                </tr>
                
                 <tr>
                    <td>PUBLICATION DATE</td>
                    <td><input type="Date" name="publicationDate"></td>
                </tr>
                 <tr>
                    <td>PRICE</td>
                    <td><input type="text" name="price"></td>
                </tr>
                 <tr>
                    <td>AUTHOR NAME</td>
                    <td><input type="text" name="authorName"></td>
                </tr>
                <tr>
                    <td>AUTHOR SURNAME</td>
                    <td><input type="text" name="authorSurname"></td>
                </tr>
                 <tr>
                    <td></td>
                    <td><input type="submit" value="ADD BOOK"></td>
                </tr>
                
            </table>
        </form>
    </body>
</html>
