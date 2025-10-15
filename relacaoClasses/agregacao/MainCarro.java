package relacaoClasses.agregacao;

public class MainCarro {
	public static void main(String[] args) {
		Motor motor = new Motor("V8");
		Carro carro = new Carro("BMW", motor);
		
		System.out.println("Carro é: " + carro.getModelo() + " Motor:" + motor.getTipo());
		
	}
}
