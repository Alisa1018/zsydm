package cn.bmxt.entity.common;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
public class Page<T> implements Serializable {
	private static final long serialVersionUID = 1L;
	private int number = 1; // 当前页号
	private int size = 10; // 每页要显示的记录条数
	private long total = 0; // 数据的总条数
	private int pages = 1; // 总页数,根据每页要显示的记录数和总记录数来计算得出
	private int prev = 1;
	private int next = 1;
	private List<T> items = new ArrayList<T>(); // 存放当前页数据的集合
	public Page() {
		super();
	}
	/** 构造函数 */
	public Page(int number, int size, long total) {
		super();
		this.number = number > 0 ? number : 1;
		this.size = size > 0 ? size : 10;
		this.total = total;
		this.setPages();
		this.setPrev();
		this.setNext();
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public int getSize() {
		return size;
	}
	public void setSize(int size) {
		this.size = size;
	}
	public long getTotal() {
		return total;
	}
	public void setTotal(long total) {
		this.total = total;
	}
	public int getPages() {
		return pages;
	}
	public void setPages() { /** 根据数据的总条数和每页要显示的记录条数计算出 */
		if (total == 0) {
			pages = 1;
		} else {
			pages =  (int)((total % size == 0) ? total / size : total / size + 1);
		}
	}
	public int getPrev() {
		return prev;
	}
	public void setPrev() {
		prev = number > 1 ? number - 1 : 1;
	}
	public int getNext() {
		return next;
	}
	public void setNext() {
		next = number < pages ? number + 1 : pages;
	}
	public List<T> getItems() {
		return items;
	}
	public void setItems(List<T> items) {
		this.items = items;
	}
}
