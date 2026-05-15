package src;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;

public class SistemaEmpleadosV1 {

    static RandomAccessFile raf;

    static final String FILE_NAME =
            "data/EMPLEADOS.DAT";

    static final int W_ESTADO = 1;
    static final int W_CODIGO = 4;
    static final int W_NOMBRE = 20;
    static final int W_SUELDO = 8;

    static final int RECORD_SIZE =
            W_ESTADO
                    + W_CODIGO
                    + W_NOMBRE
                    + W_SUELDO;

    // =====================================================
    // UTILIDADES
    // =====================================================

    public static String replicate(char c, int n) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {

            sb.append(c);
        }

        return sb.toString();
    }

    public static String fixedLength(
            String text,
            int length) {

        if (text.length() > length) {

            return text.substring(0, length);
        }

        return text
                + replicate(
                ' ',
                length - text.length());
    }

    public static String readField(int size)
            throws IOException {

        byte[] buffer = new byte[size];

        raf.readFully(buffer);

        return new String(
                buffer,
                StandardCharsets.UTF_8);
    }

    public static void ensureDataFolder() {

        File folder = new File("data");

        if (!folder.exists()) {

            folder.mkdirs();
        }
    }

    public static void closeRaf() {

        if (raf != null) {

            try {

                raf.close();

            } catch (IOException ignored) {
            }
        }
    }

    // =====================================================
    // EXISTE CODIGO
    // =====================================================

    public static boolean existeCodigo(
            String codigoBuscado)
            throws IOException {

        if (codigoBuscado == null
                || codigoBuscado.isBlank()) {

            return false;
        }

        codigoBuscado =
                codigoBuscado.trim();

        ensureDataFolder();

        try {

            raf = new RandomAccessFile(
                    FILE_NAME,
                    "rw");

            long total =
                    raf.length()
                            / RECORD_SIZE;

            for (long i = 0; i < total; i++) {

                raf.seek(
                        i * RECORD_SIZE);

                String estado =
                        readField(W_ESTADO);

                String codigo =
                        readField(W_CODIGO)
                                .trim();

                readField(W_NOMBRE);
                readField(W_SUELDO);

                if (!estado.equals("*")
                        && codigo.equalsIgnoreCase(
                        codigoBuscado)) {

                    return true;
                }
            }

            return false;

        } finally {

            closeRaf();
        }
    }

    // =====================================================
    // REGISTRAR EMPLEADO
    // =====================================================

    public static boolean registrarEmpleado(
            String codigo,
            String nombre,
            double sueldo)
            throws IOException {

        // =========================
        // VALIDACIONES
        // =========================

        if (codigo == null
                || codigo.isBlank()) {

            return false;
        }

        if (nombre == null
                || nombre.isBlank()) {

            return false;
        }

        codigo = codigo.trim();
        nombre = nombre.trim();

        if (codigo.length()
                > W_CODIGO) {

            return false;
        }

        if (nombre.length()
                > W_NOMBRE) {

            return false;
        }

        if (sueldo < 0) {

            return false;
        }

        if (existeCodigo(codigo)) {

            return false;
        }

        String sueldoTexto =
                String.format("%.2f",
                        sueldo);

        if (sueldoTexto.length()
                > W_SUELDO) {

            return false;
        }

        // =========================
        // GUARDAR
        // =========================

        ensureDataFolder();

        try {

            raf = new RandomAccessFile(
                    FILE_NAME,
                    "rw");

            String estado = "A";

            String codFix =
                    fixedLength(
                            codigo,
                            W_CODIGO);

            String nomFix =
                    fixedLength(
                            nombre,
                            W_NOMBRE);

            String sueldoFix =
                    fixedLength(
                            sueldoTexto,
                            W_SUELDO);

            raf.seek(raf.length());

            raf.writeBytes(estado);

            raf.writeBytes(codFix);

            raf.writeBytes(nomFix);

            raf.writeBytes(sueldoFix);

            return true;

        } finally {

            closeRaf();
        }
    }

    // =====================================================
    // LISTAR EMPLEADOS
    // =====================================================

    public static String listarEmpleados()
            throws IOException {

        ensureDataFolder();

        try {

            raf = new RandomAccessFile(
                    FILE_NAME,
                    "rw");

            long total =
                    raf.length()
                            / RECORD_SIZE;

            StringBuilder sb =
                    new StringBuilder();

            sb.append(
                    "CODIGO\tNOMBRE\t\tSUELDO\n");

            sb.append(
                    "--------------------------------------\n");

            boolean hay = false;

            for (long i = 0; i < total; i++) {

                raf.seek(
                        i * RECORD_SIZE);

                String estado =
                        readField(W_ESTADO);

                String codigo =
                        readField(W_CODIGO)
                                .trim();

                String nombre =
                        readField(W_NOMBRE)
                                .trim();

                String sueldo =
                        readField(W_SUELDO)
                                .trim();

                if (!estado.equals("*")) {

                    sb.append(codigo)
                            .append("\t")
                            .append(nombre)
                            .append("\t")
                            .append(sueldo)
                            .append("\n");

                    hay = true;
                }
            }

            if (!hay) {

                return "No hay empleados registrados.";
            }

            return sb.toString();

        } finally {

            closeRaf();
        }
    }

    // =====================================================
    // BUSCAR EMPLEADO
    // =====================================================

    public static String buscarEmpleado(
            String buscado)
            throws IOException {

        if (buscado == null
                || buscado.isBlank()) {

            return "Codigo invalido.";
        }

        buscado = buscado.trim();

        ensureDataFolder();

        try {

            raf = new RandomAccessFile(
                    FILE_NAME,
                    "rw");

            long total =
                    raf.length()
                            / RECORD_SIZE;

            for (long i = 0; i < total; i++) {

                raf.seek(
                        i * RECORD_SIZE);

                String estado =
                        readField(W_ESTADO);

                String codigo =
                        readField(W_CODIGO)
                                .trim();

                String nombre =
                        readField(W_NOMBRE)
                                .trim();

                String sueldo =
                        readField(W_SUELDO)
                                .trim();

                if (!estado.equals("*")
                        && codigo.equalsIgnoreCase(
                        buscado)) {

                    return "CODIGO : "
                            + codigo
                            + "\nNOMBRE : "
                            + nombre
                            + "\nSUELDO : "
                            + sueldo;
                }
            }

            return "Empleado no encontrado.";

        } finally {

            closeRaf();
        }
    }

    // =====================================================
    // MODIFICAR SUELDO
    // =====================================================

    public static boolean modificarSueldo(
            String buscado,
            double nuevoSueldo)
            throws IOException {

        // =========================
        // VALIDACIONES
        // =========================

        if (buscado == null
                || buscado.isBlank()) {

            return false;
        }

        buscado = buscado.trim();

        if (nuevoSueldo < 0) {

            return false;
        }

        String sueldoTexto =
                String.format("%.2f",
                        nuevoSueldo);

        if (sueldoTexto.length()
                > W_SUELDO) {

            return false;
        }

        // =========================
        // MODIFICAR
        // =========================

        ensureDataFolder();

        try {

            raf = new RandomAccessFile(
                    FILE_NAME,
                    "rw");

            long total =
                    raf.length()
                            / RECORD_SIZE;

            for (long i = 0; i < total; i++) {

                long posRegistro =
                        i * RECORD_SIZE;

                raf.seek(posRegistro);

                String estado =
                        readField(W_ESTADO);

                String codigo =
                        readField(W_CODIGO)
                                .trim();

                readField(W_NOMBRE);
                readField(W_SUELDO);

                if (!estado.equals("*")
                        && codigo.equalsIgnoreCase(
                        buscado)) {

                    String sueldoFix =
                            fixedLength(
                                    sueldoTexto,
                                    W_SUELDO);

                    long posSueldo =
                            posRegistro
                                    + W_ESTADO
                                    + W_CODIGO
                                    + W_NOMBRE;

                    raf.seek(posSueldo);

                    raf.writeBytes(sueldoFix);

                    return true;
                }
            }

            return false;

        } finally {

            closeRaf();
        }
    }

    // =====================================================
    // ELIMINAR EMPLEADO
    // =====================================================

    public static boolean eliminarEmpleado(
            String buscado)
            throws IOException {

        if (buscado == null
                || buscado.isBlank()) {

            return false;
        }

        buscado = buscado.trim();

        ensureDataFolder();

        try {

            raf = new RandomAccessFile(
                    FILE_NAME,
                    "rw");

            long total =
                    raf.length()
                            / RECORD_SIZE;

            for (long i = 0; i < total; i++) {

                long posRegistro =
                        i * RECORD_SIZE;

                raf.seek(posRegistro);

                String estado =
                        readField(W_ESTADO);

                String codigo =
                        readField(W_CODIGO)
                                .trim();

                readField(W_NOMBRE);
                readField(W_SUELDO);

                if (!estado.equals("*")
                        && codigo.equalsIgnoreCase(
                        buscado)) {

                    raf.seek(posRegistro);

                    raf.writeBytes("*");

                    return true;
                }
            }

            return false;

        } finally {

            closeRaf();
        }
    }

    // =====================================================
    // CONTEO CATEGORIAS
    // =====================================================

    public static String conteoCategorias()
            throws IOException {

        ensureDataFolder();

        try {

            raf = new RandomAccessFile(
                    FILE_NAME,
                    "rw");

            long total =
                    raf.length()
                            / RECORD_SIZE;

            int n1 = 0;
            int n2 = 0;
            int n3 = 0;
            int n4 = 0;

            for (long i = 0; i < total; i++) {

                raf.seek(
                        i * RECORD_SIZE);

                String estado =
                        readField(W_ESTADO);

                readField(W_CODIGO);

                readField(W_NOMBRE);

                String sueldoStr =
                        readField(W_SUELDO)
                                .trim();

                if (!estado.equals("*")) {

                    double sueldo =
                            Double.parseDouble(
                                    sueldoStr);

                    if (sueldo < 5000) {

                        n1++;

                    } else if (sueldo < 10000) {

                        n2++;

                    } else if (sueldo < 15000) {

                        n3++;

                    } else {

                        n4++;
                    }
                }
            }

            return "Menos de 5000 : "
                    + n1
                    + "\n5000 a 9999 : "
                    + n2
                    + "\n10000 a 14999 : "
                    + n3
                    + "\n15000 a mas : "
                    + n4;

        } finally {

            closeRaf();
        }
    }

    // =====================================================
    // TOTAL REGISTROS FISICOS
    // =====================================================

    public static long getNumberOfRecords()
            throws IOException {

        ensureDataFolder();

        try {

            raf = new RandomAccessFile(
                    FILE_NAME,
                    "rw");

            return raf.length()
                    / RECORD_SIZE;

        } finally {

            closeRaf();
        }
    }

    // =====================================================
    // TOTAL REGISTROS ACTIVOS
    // =====================================================

    public static long getActiveRecordsCount()
            throws IOException {

        ensureDataFolder();

        try {

            raf = new RandomAccessFile(
                    FILE_NAME,
                    "rw");

            long total =
                    raf.length()
                            / RECORD_SIZE;

            long activos = 0;

            for (long i = 0; i < total; i++) {

                raf.seek(
                        i * RECORD_SIZE);

                String estado =
                        readField(W_ESTADO);

                if (!estado.equals("*")) {

                    activos++;
                }
            }

            return activos;

        } finally {

            closeRaf();
        }
    }
}