package Controller;

import Model.Estudante;
import Model.GerenciadorDeEstudantes;
import View.Janela;

public class ControllerEstudantes {
    Janela view;
    GerenciadorDeEstudantes gerenciadorModel;
    int indiceEstudante;

    public ControllerEstudantes() {
        this.gerenciadorModel = new GerenciadorDeEstudantes();
        this.indiceEstudante = 0;
    }

    public String testaLimites() {
        if(indiceEstudante == 0) {
            return "inicio";
        }
        if(indiceEstudante == gerenciadorModel.getEstudantesSize()-1) {
            return "final";
        }
        return "meio";
    }

    public void increaseIndex() {
        this.indiceEstudante++;
    }

    public void decreaseIndex() {
        this.indiceEstudante--;
    }

    public int getIndiceEstudante() {
        return this.indiceEstudante;
    }

    public void setView(Janela view) {
        this.view = view;
    }

    public Estudante getEstudante() {
        return this.gerenciadorModel.getEstudante(indiceEstudante);
    }

    public int getEstudantesSize() {
        return this.gerenciadorModel.getEstudantesSize();
    }
}
