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
public class Ex1_classe_pessoa_aluno {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Aluno a1 = new Aluno("Cristian Flores",16,"informática",234567890);
        System.out.println( "Nome: " + a1.getNome());
        System.out.println("Idade: " + a1.getIdade()); 
        System.out.println("matrícula: " + a1.getmatricula());
        System.out.println("curso: " + a1.getcurso());
                
    }
    
}
