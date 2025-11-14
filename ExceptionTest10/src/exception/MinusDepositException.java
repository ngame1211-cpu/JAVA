package exception;

public class MinusDepositException extends Exception {
	private static final long serialVersionUID = 1L;
	
	public MinusDepositException(String msg) {
		super(msg);
	}
}
