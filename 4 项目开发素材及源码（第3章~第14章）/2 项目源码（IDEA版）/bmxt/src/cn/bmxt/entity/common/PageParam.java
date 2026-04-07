package cn.bmxt.entity.common;

public class PageParam {
	private int number = 1;//页码
	private int size = 15;//每页记录数
	private String ordered_field = "id";//排序字段
	private String order = "asc";//排序方式
	
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		if(number <= 0){
			this.number = 1;
		}
		this.number = number;
	}
	public int getSize() {
		return size;
	}
	public void setSize(int size) {
		
		this.size = size;
	}

	
	/**
	 * @return the ordered_field
	 */
	public String getOrdered_field() {
		return ordered_field;
	}
	/**
	 * @param ordered_field the ordered_field to set
	 */
	public void setOrdered_field(String ordered_field) {
		this.ordered_field = ordered_field;
	}
	public String getOrder() {
		return order;
	}
	public void setOrder(String order) {
		this.order = order;
	}
}
