package org.educatiom.restore;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de utilidad para restaurar una base de datos de PostgreSQL a partir de un archivo de respaldo.
 */
public class Restore {

    private static Restore instance;

    /**
     * Restaura una base de datos de PostgreSQL desde un archivo de respaldo.
     * <p>
     * Este método ejecuta el comando 'psql' del sistema operativo, utilizando el archivo de
     * respaldo como entrada. Las credenciales se pasan a través de la variable de entorno
     * PGPASSWORD. El método captura y muestra los errores de la salida estándar del proceso
     * para una depuración más fácil.
     * </p>
     *
     * @throws IOException          si ocurre un error al ejecutar el comando del sistema.
     * @throws InterruptedException si el proceso es interrumpido mientras espera.
     * @throws RuntimeException     si el proceso de psql falla con un código de salida distinto de 0.
     */
    public void createRestore() throws IOException, InterruptedException {
        String psqlPath = "C:\\Program Files\\PostgreSQL\\17\\bin\\psql.exe";
        String backupPath = "C:\\Users\\SaulHernandoEcheverr\\Documents\\Proyectos\\Ejercicios La Tecnologia Avanza logic-and-java-practice\\Java BD Backup exercise\\Documentacion\\backupBD-clientes.sql";
        String dbName = "backup_bd_person_la_tec_avanz";
        String userName = "postgres";
        String password = "1234";

        List<String> commandList = new ArrayList<>();
        commandList.add(psqlPath);
        commandList.add("-U");
        commandList.add(userName);
        commandList.add("-d");
        commandList.add(dbName);
        commandList.add("-f");
        commandList.add(backupPath);

        ProcessBuilder pb = new ProcessBuilder(commandList);
        pb.environment().put("PGPASSWORD", password);

        pb.redirectErrorStream(true);

        Process process = pb.start();

        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
        }

        int exitCode = process.waitFor();

        if (exitCode != 0) {
            String errorMessage = "El proceso de psql falló con código de salida: " + exitCode + "\nDetalles:\n" + output.toString();
            throw new IOException(errorMessage);
        }
    }

    /**
     * Retorna la instancia única de la clase Restore (patrón Singleton).
     *
     * @return La instancia de la clase Restore.
     */
    public static Restore getInstance() {
        if (instance == null) {
            instance = new Restore();
        }
        return instance;
    }
}