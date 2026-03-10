/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex1_classe_pessoa_aluno;

/**
 *
 * @author crisf
 */
public class Pessoa {
    private String nome;
    private int idade;
    public Pessoa(String nome,int idade){
        this.idade=idade;
        this.nome=nome;
    }
    public String getNome(){
       return nome;
    }
    public int getIdade(){
       return idade;
    }
     public void setNome(String nome){
            this. nome =nome;
            
        }
        public void setidade(int idade){
            this.idade=idade;
            
        }
    
}
