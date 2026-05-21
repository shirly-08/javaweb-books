package dao;
import java.sql.SQLException;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import javabean.Notice;
import utils.C3p0Utils;

public class NoticeDao {
	
	public Notice getLatestNotice() throws SQLException{
		QueryRunner qr = new QueryRunner(C3p0Utils.getcpds());
		String sql = "select * from notice order by n_time desc";
		Notice notice = new Notice();
		notice =qr.query(sql, new BeanHandler<Notice>(Notice.class));
		return notice;
	}
	public static void main(String[] args) {

	}

}
