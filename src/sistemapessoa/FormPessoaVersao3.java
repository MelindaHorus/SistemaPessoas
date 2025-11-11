/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemapessoa;

/**
 *
 * @author melin
 * 
 * agora usando um componente do tipo
“JRadioButton”.
 * 
 * 
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormPessoaVersao3 extends JFrame implements ActionListener {
    
    private JTextField txtNumero, txtNome, txtIdade;
    private JRadioButton rbMasculino, rbFeminino;
    private ButtonGroup grupoSexo;
    private JButton btnOK, btnLimpar, btnMostrar, btnSair;
    private Pessoa umaPessoa;
    
    public FormPessoaVersao3() {
        criarFormularioComRadioButton();
    }
    
    private void criarFormularioComRadioButton() {
        setTitle("Cadastro de Pessoa - Versão 3");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        JPanel painelCampos = new JPanel(new GridLayout(4, 2, 10, 10));
        JPanel painelBotoes = new JPanel(new FlowLayout());
        
        txtNumero = new JTextField();
        txtNumero.setEditable(false);
        txtNumero.setText("0");
        
        txtNome = new JTextField();
        
        rbMasculino = new JRadioButton("Masculino");
        rbFeminino = new JRadioButton("Feminino");
        
        grupoSexo = new ButtonGroup();
        grupoSexo.add(rbMasculino);
        grupoSexo.add(rbFeminino);
        
        JPanel painelSexo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelSexo.add(rbMasculino);
        painelSexo.add(rbFeminino);
        
        txtIdade = new JTextField();
        
        painelCampos.add(new JLabel("Número:"));
        painelCampos.add(txtNumero);
        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Sexo:"));
        painelCampos.add(painelSexo);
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
            
            if (!rbMasculino.isSelected() && !rbFeminino.isSelected()) {
                JOptionPane.showMessageDialog(this, "Sexo é obrigatório!\nSelecione Masculino ou Feminino.");
                return;
            }
            
            if (txtIdade.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Idade é obrigatória!");
                txtIdade.requestFocus();
                return;
            }
            
            int idade = Integer.parseInt(txtIdade.getText().trim());
            if (idade < 0 || idade > 150) {
                JOptionPane.showMessageDialog(this, "Idade deve ser entre 0 e 150!");
                txtIdade.requestFocus();
                return;
            }
            
            char sexo;
            if (rbMasculino.isSelected()) {
                sexo = 'M';
            } else {
                sexo = 'F';
            }
            
            umaPessoa = new Pessoa(txtNome.getText().trim(), sexo, idade);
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
        grupoSexo.clearSelection();
        txtIdade.setText("");
        txtNome.requestFocus();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormPessoaVersao3().setVisible(true);
            }
        });
    }
}
