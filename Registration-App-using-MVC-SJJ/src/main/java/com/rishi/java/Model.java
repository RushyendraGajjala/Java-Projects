package com.rishi.java;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Model {
	private String uname;
	private String city;
	private String mail;
	private String pass;
	private Connection conn = null;
	private PreparedStatement stmt = null;
	private int row = 0;
	ResultSet rs = null;
	
	
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	
	public int register() {
		try {
			
			String sql = "INSERT INTO USER_REGISTRATION(USERNAME, CITY, MAIL, PASSWORD) VALUES(?, ?, ?, ?)";

			conn = JdbcUtil.getConnection();
			stmt = conn.prepareStatement(sql);
			
			stmt.setString(1, uname);
			stmt.setString(2, city);
			stmt.setString(3, mail);
			stmt.setString(4, pass);
			
			row = stmt.executeUpdate();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			
			try {
				JdbcUtil.closeResource(conn, stmt);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
		}
		
		return row;
	}
	
	public Object[] login(String mail, String pass) {
		Object[] data = null;
		try {
			
			conn = JdbcUtil.getConnection();
			
			String sql = "SELECT USERNAME, CITY, MAIL FROM USER_REGISTRATION WHERE MAIL=? AND PASSWORD = ?";
			stmt = conn.prepareStatement(sql);
			
			stmt.setString(1, mail);
			stmt.setString(2, pass);
			
			rs = stmt.executeQuery();
			
			if(rs.next()) {
				data = new Object[3];
				
				data[0] = rs.getString(1);
				data[1] = rs.getString(2);
				data[2] = rs.getString(3);
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				JdbcUtil.closeResource(conn, stmt);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		return data;
	}
	
	@Override
	public String toString() {
		return "Model [uname=" + uname + ", city=" + city + ", mail=" + mail + ", pass=" + pass + "]";
	}
	
}