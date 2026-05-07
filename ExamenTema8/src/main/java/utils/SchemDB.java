package utils;

public interface SchemDB {
    //TABLAS:
    String TAB_ALUMNOS = "alumnos";
    String TAB_CICLOS = "ciclos";
    //COLUMNAS:
        //ALUMNO:
    String COL_ID_ALUMNO = "id";
    String COL_NAME_ALUMNO = "nombre";
    String COL_SURNAME_ALUMNO = "apellido";
    String COL_MAIL_ALUMNO = "correo";
    String COL_NOTA_ALUMNO = "nota";
    String COL_CALIFICADO_ALUMNO = "calificado";
    String COL_ID_CURSO_ALUMNO = "id_curso";
    //CICLOS:
    String COL_ID_CICLO = "id";
    String COL_NAME_CICLO = "nombre";
    String COL_SIGLAS_CICLO  = "siglas";



}
