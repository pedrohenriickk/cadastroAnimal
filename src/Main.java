import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    JFrame tela = new JFrame("Tela de Cadastro");
    tela.setSize(800,600);
    tela.setLayout(null);



    JLabel labelNome = new JLabel("Nome");
    labelNome.setBounds(20,50,150,40);
    tela.add(labelNome);

    JTextField nomeInput = new JTextField();
    nomeInput.setBounds(20,80,150,40);
    tela.add(nomeInput);

    JLabel labelIdade = new JLabel("Idade");
    labelIdade.setBounds(20,110,150,40);
    tela.add(labelIdade);

    JTextField idadeInput = new JTextField();
    idadeInput.setBounds(20,140,50,40);
    tela.add(idadeInput);

    JLabel labelRaca = new JLabel("Raça");
    labelRaca.setBounds(20,170,150,40);
    tela.add(labelRaca);

    JComboBox<Tipo> racaInput = new JComboBox(Tipo.values());
    racaInput.setBounds(20,200,150,40);
    tela.add(racaInput);

    JLabel labelEndereco = new JLabel("Endereço");
    labelEndereco.setBounds(20,230,150,40);
    tela.add(labelEndereco);

    JTextField enderecoInput = new JTextField();
    enderecoInput.setBounds(20,260,150,40);
    tela.add(enderecoInput);

    JLabel labelTelefone = new JLabel("Telefone");
    labelTelefone.setBounds(20,290,150,40);
    tela.add(labelTelefone);

    JTextField telefoneInput = new JTextField();
    telefoneInput.setBounds(20,320,150,40);
    tela.add(telefoneInput);



    JButton enviar = new JButton("Enviar");
    enviar.setBounds(20,400,200,40);
    tela.add(enviar);

    enviar.addActionListener(e -> {
        String nome = nomeInput.getText();
        String idade = idadeInput.getText();
        String raca = racaInput.getSelectedItem().toString();
        String endereco = enderecoInput.getText();
        String telefone = telefoneInput.getText();

        String sql = "INSERT INTO animal(nome,idade,tipo,raca,endereco,telefone) VALUES (?,?,?,?,?,?)";

        try {
            // conexão com o banco
            Connection conexao = Conexao.conectar();
            PreparedStatement ps = conexao.prepareStatement(sql);
            ps.setString(1,nome);
            ps.setString(2,idade);
            ps.setString(3,raca);
            ps.setString(4,endereco);
            ps.setString(5,telefone);
            ps.setString(6,telefone);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null,"Usuario salvo com sucesso");
            ps.close();;

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }

    });





    tela.setVisible(true);







}
