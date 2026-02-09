package in.kce.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import in.kce.book.bean.BookBean;
import in.kce.book.dao.AuthorDAO;
import in.kce.book.util.DBUtil;

public class BookDAO {
	Connection connection=DBUtil.getDBConnection();
	public int createBook(BookBean bookBean) {
		try {
			
		    String query1="insert into book_tbl values(?,?,?,?,?)";
		    PreparedStatement ps2;
			ps2 = connection.prepareStatement(query1);
			ps2.setString(1,bookBean.getIsbn());
			ps2.setString(2,bookBean.getBookName());
			ps2.setInt(4,bookBean.getAuthor().getAuthorCode());
			ps2.setString(3,String.valueOf(bookBean.getBookType()));
			ps2.setFloat(5,bookBean.getCost());
			int isadd=ps2.executeUpdate();
		
			if(isadd>0) {
				return 1;
			}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			return 0;
		
	}
 public 	BookBean fetchBook(String isbn) {
		Connection connection=DBUtil.getDBConnection();
		String q1 = "SELECT * FROM Book_tbl where ISBN=?";
		try{
			PreparedStatement preparedStatement=connection.prepareStatement(q1);
			preparedStatement.setString(1,isbn);
			ResultSet rs = preparedStatement.executeQuery();
			if(rs.next()) {
				BookBean bookbean = new BookBean();
				bookbean.setIsbn(rs.getString(1));
				bookbean.setBookName(rs.getString(2));
				bookbean.setBookType(rs.getString(3).charAt(0));
				bookbean.setAuthor(new AuthorDAO().getAuthor(rs.getInt(4)));
				bookbean.setCost(rs.getFloat(5));
				return bookbean;
					
			}
		
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return null;
	
	}

}