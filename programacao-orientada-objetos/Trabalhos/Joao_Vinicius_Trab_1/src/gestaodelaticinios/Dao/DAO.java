package gestaodelaticinios.Dao;

public interface DAO {
  
  public boolean iniciarConexao(String arquivo);
  
//  public boolean iniciarConexao(“jdbc:postgresql:cursos”, usuario, senha);
  
  public boolean fecharConexao();
  
  public boolean inserir(Object objeto);
  
  public boolean listar(Object objeto);
  
  public boolean atualizar();
  
  public boolean excluir();
  
  public boolean recuperar();
  
  public int obterNumeroDeObjetos();
  
  public String[] obterTodosObjetos();
}
