package org.educatiom.backup;

import java.io.IOException;

/**
 * Clase de utilidad para realizar copias de seguridad (backup) de una base de datos PostgreSQL.
 */
public class Backup {

    private static Backup instance;

    /**
     * Crea un archivo de respaldo de la base de datos de PostgreSQL.
     * <p>
     * Este método ejecuta el comando 'pg_dump' del sistema operativo, proporcionando
     * las credenciales de la base de datos a través de la variable de entorno PGPASSWORD
     * para una autenticación segura. Espera a que el proceso termine y verifica
     * el código de salida para confirmar si la operación fue exitosa.
     * </p>
     *
     * @throws IOException          si ocurre un error al ejecutar el comando del sistema.
     * @throws InterruptedException si el proceso es interrumpido mientras espera.
     * @throws RuntimeException     si el proceso de pg_dump falla con un código de salida distinto de 0.
     */
    public void createBackup() throws IOException, InterruptedException {
        String pgDumpPath = "C:\\Program Files\\PostgreSQL\\17\\bin\\pg_dump.exe";
        String backupPath = "C:\\Users\\SaulHernandoEcheverr\\Documents\\Proyectos\\Ejercicios La Tecnologia Avanza logic-and-java-practice\\Java BD Backup exercise\\Documentacion\\backupBD-clientes.sql";
        String dbName = "bd_person_la_tec_avanz";
        String userName = "postgres";
        String password = "1234";

        String command = String.format("\"%s\" -U %s -f \"%s\" %s", pgDumpPath, userName, backupPath, dbName);

        ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", command);
        pb.environment().put("PGPASSWORD", password);

        Process process = pb.start();

        int exitCode = process.waitFor();

        if (exitCode != 0) {
            throw new IOException("El proceso de psql falló con código de salida: " + exitCode);
        }
    }

    /**
     * Retorna la instancia única de la clase Backup (patrón Singleton).
     *
     * @return La instancia de la clase Backup.
     */
    public static Backup getInstance() {
        if (instance == null) {
            instance = new Backup();
        }
        return instance;
    }
}