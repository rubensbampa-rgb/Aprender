import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args){
        while (true) {
            String usuario = JOptionPane.showInputDialog("Usuario:");
            String senha = JOptionPane.showInputDialog("Senha:");
            if (usuario.equalsIgnoreCase("admin") && senha.equals("admin")) {
                JOptionPane.showMessageDialog(null, "Acesso Permitido");

                JOptionPane.showInputDialog("digite o nome do aluno:");

                for (int i = 1; i < 2; i++) {
                    Aluno aluno = new Aluno();
                    String nome = JOptionPane.showInputDialog("Digite o nome do aluno:");
                    
                    aluno.setNome(nome);
                }


                
            } else {
                JOptionPane.showMessageDialog(null, "Acesso Negado");
            }
        }
    }
}
