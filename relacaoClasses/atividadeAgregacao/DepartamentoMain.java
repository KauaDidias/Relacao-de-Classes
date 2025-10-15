package relacaoClasses.atividadeAgregacao;

public class DepartamentoMain {
	public static void main(String[] args) {
		Departamento departamento = new Departamento("Oi");
		Empresa empresa = new Empresa("Bora", departamento);
		
		System.out.println("Departamento: " + departamento.getNome());
		System.out.println("Empresa: " + empresa.getNome());
	}
}
