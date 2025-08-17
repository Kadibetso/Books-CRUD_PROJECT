/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.bl.BookFacadeLocal;
import za.ac.tut.enities.Author;
import za.ac.tut.enities.Book;

/**
 *
 * @author kadyk
 */
@WebServlet(name = "AddServlet", urlPatterns = {"/AddServlet"})
public class AddServlet extends HttpServlet {

   
  @EJB
  private BookFacadeLocal bfl;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Long isbn= Long.parseLong(request.getParameter("isbn"));
            String title=request.getParameter("title");
            String publicationDate=request.getParameter("publicationDate");
            SimpleDateFormat pdate= new SimpleDateFormat("yyyy-mm-dd");
            Date publicatioD=pdate.parse(publicationDate);
            Double price=Double.parseDouble(request.getParameter("price"));
            String name = request.getParameter("authorName");
            String surname = request.getParameter("authorSurname");
             Book book=createBook(isbn, title, publicatioD, price, name, surname);
             bfl.create(book);
             
              RequestDispatcher rd = request.getRequestDispatcher("add_output.jsp");
              rd.forward(request, response);
             
        } catch (ParseException ex) {
            Logger.getLogger(AddServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
       
       
    }
    private  Book createBook(Long isbn,String title,Date publicatioD,Double price,String name,String surname){
        Book b= new Book();
        Author a= new Author();
        b.setId(isbn);
        b.setTitle(title);
        a.setName(name);
        a.setSurname(surname);
        b.setAuthor(a);
        b.setPublicationDate(publicatioD);
        b.setPrice(price);
        b.setCreationDate(new Date());
      return b;
        
    }

}
