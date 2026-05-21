package utils;
import java.sql.*;
import javax.sql.DataSource;
import com.mchange.v2.c3p0.ComboPooledDataSource;


public class C3p0Utils {
	public static DataSource ds =null;
	static{
		ComboPooledDataSource cp = new ComboPooledDataSource("");//itcast
		ds = cp;
		}
	public static DataSource getcpds() {
		return ds;
	}
	public static void main(String[] args) throws SQLException{
		System.out.println(ds.getConnection());
}
	
	
	

}
