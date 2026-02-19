package classes;

public abstract class Handler {
	protected Handler next = null;
	
	public Handler setNext(Handler next) {
		this.next = next;
		return next;
	}

	public abstract int handle(int pos);

}
