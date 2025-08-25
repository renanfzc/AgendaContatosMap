package AgendaContatos;

import java.util.HashMap;
import java.util.Map;

public class AgendaContatos {
	//atributos 
	private Map<String, Integer> agendaContatoMap;
	
	public AgendaContatos() {
		super();
		this.agendaContatoMap = new HashMap<>();
	}

	public void adicionarContato(String nome, Integer telefone) {
		agendaContatoMap.put(nome, telefone); //metodo Put em MAP server tanto para adicionar como para atualizar 
	}

	public void removerContato(String nome) {
		if (!agendaContatoMap.isEmpty()) {
			agendaContatoMap.remove(nome);
		}
	}
	
	public void exibirContatos() {
		System.out.println(agendaContatoMap);
	}
	
	public Integer pesquisarPorNome(String nome) {
		Integer numeroPorNome = null;
		if(!agendaContatoMap.isEmpty()) {
			numeroPorNome = agendaContatoMap.get(nome);
		}
		return numeroPorNome;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AgendaContatos agendaContatos = new AgendaContatos();
		
		agendaContatos.adicionarContato("Renan", 123456);
		agendaContatos.adicionarContato("Renan", 5665);
		agendaContatos.adicionarContato("Renan Felipe", 1111111);
		agendaContatos.adicionarContato("Renan DIO", 654987);
		agendaContatos.adicionarContato("Maya Zavagli", 1111111);
		agendaContatos.adicionarContato("Lorenzo", 44444);
		
		agendaContatos.exibirContatos();
		
		agendaContatos.removerContato("Renan DIO");
		
		agendaContatos.exibirContatos();
		
		System.out.println("O numero é " + agendaContatos.pesquisarPorNome("Renan Felipe"));
		

	}

}
