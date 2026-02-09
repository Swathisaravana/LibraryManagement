package in.kce.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import in.kce.book.bean.AuthorBean;
import in.kce.book.util.DBUtil;


public class AuthorDAO {
  public AuthorBean getAuthor(int authorCode) {
	 // AuthorBean author = null;
	  Connection con = DBUtil.getDBConnection();  
      String q1 = "SELECT * FROM Author_tbl WHERE Author_code = ?";
	    try {
	        PreparedStatement ps = con.prepareStatement(q1);
	        ps.setInt(1, authorCode);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	         AuthorBean    author = new AuthorBean();
	            author.setAuthorCode(rs.getInt("Author_code"));
	            author.setAuthorName(rs.getString("Author_name"));
	            author.setContactNo(rs.getLong("Contact_no"));
	            return author;
	        }
	        else {
	        	return null;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
  
  }
   public AuthorBean getAuthor(String authorName) {
	   
	   Connection con = DBUtil.getDBConnection();  
	      String q1 = "SELECT * FROM Author_tbl WHERE Author_name = ?";
		    try {
		        PreparedStatement ps = con.prepareStatement(q1);
		        ps.setString(1, authorName);
		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		         AuthorBean    author = new AuthorBean();
		            author.setAuthorCode(rs.getInt("Author_code"));
		            author.setAuthorName(rs.getString("Author_name"));
		            author.setContactNo(rs.getLong("Contact_no"));
		            return author;
		        }
		        else {
		        	return null;
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		        return null;
		    }
   }
}
