/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemapessoa;

/**
 *
 * @author 
 * 
 * A propriedade “kp” é estática e deve nos informar quantas pessoas distintas
foram “setadas”, deve funcionar como um contador;
Para digitar os dados relativos a uma pessoa crie o FormPessoa conforme layout:
O campo “Numero” não deve estar acessível à digitação;
Os campos “Nome”, “Sexo” e “Idade” são de preenchimento obrigatório.O campo “Sexo” só deve aceitar “M” ou “F”.
Quando se pressionar o botão “OK” os dados digitados deverão ser transferidos
ao objeto “UmaPessoa”, uma instância da classe Pessoa.
Quando se pressionar o botão “Mostrar” descarregar os dados do objeto
“UmaPessoa” inclusive o contador “kp”.
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

    public class FormPessoaVersao1 extends JFrame implements ActionListener {
    
    private JTextField txtNumero, txtNome, txtSexo, txtIdade;
    private JButton btnOK, btnLimpar, btnMostrar, btnSair;
    private Pessoa umaPessoa;
    
    public FormPessoaVersao1() {
        criarFormularioComTextField();
    }
    
    private void criarFormularioComTextField() {
        setTitle("Cadastro de Pessoa - Versão 1");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        JPanel painelCampos = new JPanel(new GridLayout(4, 2, 10, 10));
        JPanel painelBotoes = new JPanel(new FlowLayout());
        
        txtNumero = new JTextField();
        txtNumero.setEditable(false);
        txtNumero.setText("0");
        
        txtNome = new JTextField();
        txtSexo = new JTextField();
        txtIdade = new JTextField();
        
        painelCampos.add(new JLabel("Número:"));
        painelCampos.add(txtNumero);
        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Sexo (M/F):"));
        painelCampos.add(txtSexo);
        painelCampos.add(new JLabel("Idade:"));
        painelCampos.add(txtIdade);
        
        btnOK = new JButton("OK");
        btnLimpar = new JButton("Limpar");
        btnMostrar = new JButton("Mostrar");
        btnSair = new JButton("Sair");
        
        btnOK.addActionListener(this);
        btnLimpar.addActionListener(this);
        btnMostrar.addActionListener(this);
        btnSair.addActionListener(this);
        
        painelBotoes.add(btnOK);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnMostrar);
        painelBotoes.add(btnSair);
        
        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
        
        umaPessoa = null;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnOK) {
            cadastrarPessoa();
        } else if (e.getSource() == btnLimpar) {
            limparCampos();
        } else if (e.getSource() == btnMostrar) {
            mostrarPessoa();
        } else if (e.getSource() == btnSair) {
            System.exit(0);
        }
    }
    
    private void cadastrarPessoa() {
        try {
            if (txtNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome é obrigatório!");
                txtNome.requestFocus();
                return;
            }
            
            if (txtSexo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sexo é obrigatório!");
                txtSexo.requestFocus();
                return;
            }
            
            if (txtIdade.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Idade é obrigatória!");
                txtIdade.requestFocus();
                return;
            }
            
            String sexo = txtSexo.getText().trim().toUpperCase();
            if (!sexo.equals("M") && !sexo.equals("F")) {
                JOptionPane.showMessageDialog(this, "Sexo deve ser M ou F!");
                txtSexo.requestFocus();
                txtSexo.selectAll();
                return;
            }
            
            int idade = Integer.parseInt(txtIdade.getText().trim());
            if (idade < 0 || idade > 150) {
                JOptionPane.showMessageDialog(this, "Idade deve ser entre 0 e 150!");
                txtIdade.requestFocus();
                txtIdade.selectAll();
                return;
            }
            
            umaPessoa = new Pessoa(txtNome.getText().trim(), sexo.charAt(0), idade);
            txtNumero.setText(String.valueOf(Pessoa.getKp()));
            
            JOptionPane.showMessageDialog(this, "Pessoa cadastrada com sucesso!\n" +
                    "Número: " + Pessoa.getKp() + "\n" +
                    "Nome: " + umaPessoa.getNome() + "\n" +
                    "Sexo: " + umaPessoa.getSexo() + "\n" +
                    "Idade: " + umaPessoa.getIdade());
            
            limparCampos();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Idade deve ser um número válido!");
            txtIdade.requestFocus();
            txtIdade.selectAll();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
    
    private void mostrarPessoa() {
        if (umaPessoa == null) {
            JOptionPane.showMessageDialog(this, 
                "Nenhuma pessoa cadastrada ainda!\n" +
                "Total de pessoas no sistema: " + Pessoa.getKp() + "\n" +
                "Clique em OK para cadastrar a primeira pessoa.");
            return;
        }
        
        String dados = "=== DADOS DA PESSOA ===\n" +
                      "Número: " + Pessoa.getKp() + "\n" +
                      "Nome: " + umaPessoa.getNome() + "\n" +
                      "Sexo: " + umaPessoa.getSexo() + "\n" +
                      "Idade: " + umaPessoa.getIdade() + "\n" +
                      "Total de pessoas cadastradas: " + Pessoa.getKp() + "\n" +
                      "======================";
        JOptionPane.showMessageDialog(this, dados);
    }
    
    private void limparCampos() {
        txtNome.setText("");
        txtSexo.setText("");
        txtIdade.setText("");
        txtNome.requestFocus();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormPessoaVersao1().setVisible(true);
            }
        });
    }
}