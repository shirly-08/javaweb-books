package javabean;

public class Notice {
	private Notice notice;
	public String details = "在Notice.java下初始化的字符串";
	public void setNotice(Notice notice) {
		// TODO Auto-generated method stub
		this.notice = notice;
	}
	public Notice getNotice() {
		// TODO Auto-generated method stub
		return notice;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
		}
	}
