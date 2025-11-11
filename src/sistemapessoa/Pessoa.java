/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author melin
 */
package sistemapessoa;

public class Pessoa {
    private static int kp = 0;
    private String nome;
    private char sexo;
    private int idade;
    
    public Pessoa() {
        kp++;
    }
    
    public Pessoa(String nome, char sexo, int idade) {
        this();
        this.nome = nome;
        this.sexo = sexo;
        this.idade = idade;
    }
    
    public static int getKp() {
        return kp;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public char getSexo() {
        return sexo;
    }
    
    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
    
    public int getIdade() {
        return idade;
    }
    
    public void setIdade(int idade) {
        this.idade = idade;
    }
}