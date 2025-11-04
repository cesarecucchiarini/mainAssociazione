/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainassociazione;

/**
 *
 * @author cucchiarini.cesare
 */
public class Aula {
    private String codice;
    private int posti;
    private Docente docente;

    public Aula(String codice, int posti) {
        this.codice = codice;
        this.posti = posti;
    }
    
    public void assegnaDocente(Docente docente){
        this.docente=docente;
    }
    
    public void rimuoviDocente(){
        this.docente=null;
    }

    public String getCodice() {
        return codice;
    }

    @Override
    public String toString() {
        return "Aula{" + "codice=\'" + codice + "\', posti=" + posti + ", docente=" + (docente != null ? docente.getNome() : null) + '}';
    }
    
    
}
