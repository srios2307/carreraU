package Model;

import java.util.ArrayList;

public record Programa(int codigo, String nombre, int numeroH, int nuneroC, String semestre,ArrayList<Materia> listasMaterias,ArrayList<Profesor> listasProfesores, ArrayList<Estudiante> listasestudiantes) {

    //Buscar materia
    public Materia buscarMateria(int codigoMateira) {
        String resultado = "";
        for(Materia materia : listasMaterias) {
            if(materia.getCodigo() == codigoMateira) {
                System.out.println(" materia encontrada");
                return materia;
            }
            else{
                System.out.println(" materia no encontrada");
            }
        }
        return null;
    }

    public Materia registrarMateria(int codigo, String nombre, int numeroH, int nuneroC, String semestre) {
        Materia encontrada=buscarMateria(codigo);
        if(encontrada==null) {
            System.out.println("Materia no encontrada registrela");
            listasMaterias.add(new Materia(codigo, nombre, numeroH, nuneroC, semestre));
        }
        else {
            System.out.println("Materia ya ah sido registrada anteriormente");
        }
        return null;
    }















    // Buscar profesor
    public Profesor buscarProfesor(int identificadorProfesor) {
        for(Profesor profesor : listasProfesores) {
            if(profesor.getIdentificadorProfesor() == identificadorProfesor) {
                return profesor;
            }
        }
        return null;

    }




    public Materia registarMateria() {
        ArrayList<Materia> listaMateriasP = new ArrayList<>();
        ArrayList<Materia> listaMateriasC = new ArrayList<>();



        return null;
    }

}

