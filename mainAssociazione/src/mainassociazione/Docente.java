/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainassociazione;

/**
 *
 * @author cucchiarini.cesare
 */
public class Docente {
    private String nome;
    private String materia;
    private Aula aula;

    public Docente(String nome, String materia) {
        this.nome = nome;
        this.materia = materia;
    }
    
    public void assegnaAula(Aula aula){
        if(this.aula != null)
           this.aula.rimuoviDocente();
        this.aula=aula;
        aula.assegnaDocente(this);
    }
    
    public void rimuoviAula(){
        if(this.aula != null){
            aula.rimuoviDocente();
            this.aula=null;
        }
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Docente{" + "nome=\'" + nome + "\', materia=\'" + materia + "\', aula=" + (aula != null ? aula.getCodice() : null) + '}';
    }
    
    
}
