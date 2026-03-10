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
public class Aluno extends Pessoa{
 private int Matrícula;
 private String Curso;

    public Aluno(String nome, int idade,String curso,int matrícula) {
        super(nome, idade);
        this. Curso =curso;
        this.Matrícula=matrícula;
        
    }
 public int getmatricula(){
     return Matrícula;
     
 }
 public String getcurso(){
     return Curso;     
 }
 public void setmatricula(int matricula){
     this.Matrícula=matricula;
     
 }
 public void setcurso(String curso){
     this.Curso=curso;     
 } 
}
