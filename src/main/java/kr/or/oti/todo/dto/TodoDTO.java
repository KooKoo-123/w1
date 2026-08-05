package kr.or.oti.todo.dto;

public class TodoDTO { //주받는데
	private Long tid;
	private String title;
	private LocalDate dueDate;
	private boolean finished;
	public Long getTid() {
		return tid;
	}
	public void setTid(Long tid) {
		this.tid = tid;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public LocalDate getDueDate() {
		return dueDate;
	}
	@Override
	public String toString() {
		return "TodoDTO {tid=" + tid + ", title=" + title + ", finished=" + finished + "}";
	}
	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}
	public boolean isFinished() {
		return finished;
	}
	public void setFinished(boolean finished) {
		this.finished = finished;
	}
	
}
