package dao;

import java.sql.SQLException;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import javabean.User;
import utils.C3p0Utils;

public class UserDao {
	//添加用户
	public void addUser(User user) throws SQLException{
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "insert into user(username,password,gender,email,telephone,introduce,activecode) values(?,?,?,?,?,?,?,)";
		qr.update(sql,user.getId(),user.getUsername(),user.getPassword(),user.getGender(),user.getEmail(),user.getTelephone(),user.getIntroduce(),user.getActiveCode(),user.getState(),user.getRole(),user.getTegistTime());
		
		}
	
	//根据ID查找用户
	public User findUser(int id) throws SQLException{
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "select * from user where id = ?";
		User user = qr.query(sql, new BeanHandler<User>(User.class),id);
		return user;
		}
	
	//用户登录检查
	public User checkUser(String username,String password) throws SQLException{
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "select * from user where username = ? and password = ?";
		User user = qr.query(sql, new BeanHandler<User>(User.class),username,password);
		return user;
		}
	public static void main(String[] args) {

	}
}
