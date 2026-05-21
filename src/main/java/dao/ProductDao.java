package dao;
import java.sql.SQLException;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;

import javabean.Product;
import utils.C3p0Utils;

//根据id查询商品
public class ProductDao {
	public Product findProductById(String id) throws SQLException {
		String sql = "select * from products where id=?";
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		Product product=qr.query(sql, new BeanHandler<Product>(Product.class), id);
		return product;
	}
	public static void main(String[] args) {
		// TODO 自动生成的方法存根

	}

}
