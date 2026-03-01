package ti.too.cap10.excecao;

/**
 * Exceção definida para indicar que a raiz quadrada com um número negativo  não pode ser efetuada. 
 */
public class RaizQuadradaException extends ArithmeticException {

	public RaizQuadradaException() {
		super("Raiz quadrada de número negativo.");
	}

	public RaizQuadradaException(String mensagem) {
		super(mensagem);
	}
}