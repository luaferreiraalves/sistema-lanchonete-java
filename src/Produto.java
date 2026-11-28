public class Produto {
    // Classe responsável pelos atributos de um produto.

    private int id;
    private String name;
    private double valor;

    // Getters = Dão acesso ao valor armazenado. 

    public Produto() {
        
    }
    public Produto(int id, String name, double valor){
        this.id = id;
        this.name = name;
        this.valor = valor;
    }


    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getValor() {
        return valor;
    }

    // Setters = Permitem alterar o valor armazenado. 
    
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }

    // Método toString = Vitrine da classe para o desenvolvedor. 
    // Segurança: Dados sensíveis (como senhas ou tokens) nunca devem ir para o toString(), pois acabam vazando em arquivos de log.


    @Override
    public String toString() {
        return "Produto [id=" + id + ", name=" + name + ", valor=" + valor + "]";
    }

    
    
}
