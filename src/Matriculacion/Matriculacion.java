package Matriculacion;

import java.util.*;

public class Matriculacion {
	
	private String codigoAsignatura, alumno, nif;
	private int nota;
	private static Matriculacion[] matriculacion;
	
	public Matriculacion(String codigoAsignatura, String alumno, String nif, int nota) {
		this.codigoAsignatura = codigoAsignatura;
		this.alumno = alumno;
		this.nif = nif;
		this.nota = nota;
	}

	//public Matriculacion[]

	public String getCodigoAsignatura() {
		return codigoAsignatura;
	}

	public void setCodigoAsignatura(String codigoAsignatura) {
		this.codigoAsignatura = codigoAsignatura;
	}

	public String getAlumno() {
		return alumno;
	}

	public void setAlumno(String alumno) {
		this.alumno = alumno;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public int getNota() {
		return nota;
	}

	public void setNota(int nota) {
		this.nota = nota;
	}
	
	
	public Matriculacion m1 = new Matriculacion("2", "andres", "03954949F", 27);
	public Matriculacion m2 = new Matriculacion("1", "andres", "03954949F", 63);
	public Matriculacion m3 = new Matriculacion("2", "andres", "03954949F", 50);
	public Matriculacion m4 = new Matriculacion("2", "roland", "31524867X", 51);
	public Matriculacion m5 = new Matriculacion("1", "roland", "31524867X", 98);
	{
	matriculacion = new Matriculacion[5];
	matriculacion[0] = m1;
	matriculacion[1] = m2;
    matriculacion[2] = m3;
    matriculacion[3] = m4;
    matriculacion[4] = m5;
	}
	
	public static void main(String args[]) {
		System.out.println(matriculacion[0]);
	}
	
	
}