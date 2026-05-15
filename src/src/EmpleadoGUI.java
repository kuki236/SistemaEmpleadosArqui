package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class EmpleadoGUI extends JFrame {

    private JTextArea area;

    // COLORES
    private final Color FONDO = new Color(24, 24, 28);
    private final Color PANEL = new Color(34, 34, 40);
    private final Color BOTON = new Color(58, 134, 255);
    private final Color BOTON_HOVER = new Color(37, 99, 235);
    private final Color TEXTO = Color.WHITE;

    public EmpleadoGUI() {

        setTitle("Sistema de Empleados");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel principal = new JPanel(new BorderLayout(20, 20));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // =====================================================
        // TITULO
        // =====================================================

        JLabel titulo =
                new JLabel("SISTEMA DE EMPLEADOS");

        titulo.setHorizontalAlignment(
                SwingConstants.CENTER);

        titulo.setFont(
                new Font("Segoe UI", Font.BOLD, 30));

        titulo.setForeground(Color.WHITE);

        principal.add(titulo, BorderLayout.NORTH);

        // =====================================================
        // PANEL CENTRAL
        // =====================================================

        JPanel centro = new JPanel(new GridLayout(
                4,
                2,
                15,
                15));

        centro.setBackground(FONDO);

        JButton btnRegistrar =
                crearBoton("Registrar");

        JButton btnListar =
                crearBoton("Listar");

        JButton btnBuscar =
                crearBoton("Buscar");

        JButton btnModificar =
                crearBoton("Modificar");

        JButton btnEliminar =
                crearBoton("Eliminar");

        JButton btnConteo =
                crearBoton("Categorias");

        JButton btnCantidad =
                crearBoton("Cantidad");

        JButton btnSalir =
                crearBoton("Salir");

        centro.add(btnRegistrar);
        centro.add(btnListar);
        centro.add(btnBuscar);
        centro.add(btnModificar);
        centro.add(btnEliminar);
        centro.add(btnConteo);
        centro.add(btnCantidad);
        centro.add(btnSalir);

        principal.add(centro, BorderLayout.CENTER);

        // =====================================================
        // AREA RESULTADOS
        // =====================================================

        area = new JTextArea();

        area.setEditable(false);

        area.setFont(
                new Font("Consolas", Font.PLAIN, 15));

        area.setBackground(PANEL);

        area.setForeground(Color.WHITE);

        area.setCaretColor(Color.WHITE);

        area.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scroll = new JScrollPane(area);

        scroll.setPreferredSize(
                new Dimension(800, 220));

        scroll.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                BOTON,
                                2),
                        "Resultados"));

        principal.add(scroll, BorderLayout.SOUTH);

        add(principal);

        // =====================================================
        // EVENTOS
        // =====================================================

        btnRegistrar.addActionListener(
                e -> registrarEmpleado());

        btnListar.addActionListener(
                e -> listar());

        btnBuscar.addActionListener(
                e -> buscar());

        btnModificar.addActionListener(
                e -> modificar());

        btnEliminar.addActionListener(
                e -> eliminar());

        btnConteo.addActionListener(
                e -> conteo());

        btnCantidad.addActionListener(
                e -> cantidad());

        btnSalir.addActionListener(
                e -> System.exit(0));
    }

    // =====================================================
    // BOTONES BONITOS
    // =====================================================

    private JButton crearBoton(String texto) {

        JButton btn = new JButton(texto);

        btn.setFocusPainted(false);

        btn.setFont(
                new Font("Segoe UI", Font.BOLD, 16));

        btn.setForeground(TEXTO);

        btn.setBackground(BOTON);

        btn.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        btn.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        20,
                        15,
                        20));

        // HOVER
        btn.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    public void mouseEntered(
                            java.awt.event.MouseEvent evt) {

                        btn.setBackground(BOTON_HOVER);
                    }

                    public void mouseExited(
                            java.awt.event.MouseEvent evt) {

                        btn.setBackground(BOTON);
                    }
                });

        return btn;
    }

    // =====================================================
    // REGISTRAR
    // =====================================================

    private void registrarEmpleado() {

        try {

            String codigo;

            while (true) {

                codigo =
                        JOptionPane.showInputDialog(
                                this,
                                "Ingrese codigo (max 4):");

                if (codigo == null) {
                    return;
                }

                codigo = codigo.trim();

                if (codigo.isBlank()) {

                    mostrarError(
                            "El codigo no puede estar vacio");

                    continue;
                }

                if (codigo.length() > 4) {

                    mostrarError(
                            "Maximo 4 caracteres");

                    continue;
                }

                if (SistemaEmpleadosV1
                        .existeCodigo(codigo)) {

                    mostrarError(
                            "Ese codigo ya existe");

                    continue;
                }

                break;
            }

            String nombre;

            while (true) {

                nombre =
                        JOptionPane.showInputDialog(
                                this,
                                "Ingrese nombre:");

                if (nombre == null) {
                    return;
                }

                nombre = nombre.trim();

                if (nombre.isBlank()) {

                    mostrarError(
                            "El nombre no puede estar vacio");

                    continue;
                }

                break;
            }

            double sueldo;

            while (true) {

                String sueldoTexto =
                        JOptionPane.showInputDialog(
                                this,
                                "Ingrese sueldo:");

                if (sueldoTexto == null) {
                    return;
                }

                sueldoTexto = sueldoTexto.trim();

                try {

                    sueldo =
                            Double.parseDouble(
                                    sueldoTexto);

                } catch (Exception e) {

                    mostrarError(
                            "Ingrese un numero valido");

                    continue;
                }

                if (sueldo < 0) {

                    mostrarError(
                            "El sueldo no puede ser negativo");

                    continue;
                }

                break;
            }

            boolean ok =
                    SistemaEmpleadosV1
                            .registrarEmpleado(
                                    codigo,
                                    nombre,
                                    sueldo);

            if (ok) {

                mostrarInfo(
                        "Empleado registrado correctamente");

                listar();

            } else {

                mostrarError(
                        "No se pudo registrar");
            }

        } catch (Exception ex) {

            mostrarError(
                    ex.getMessage());
        }
    }

    // =====================================================
    // LISTAR
    // =====================================================

    private void listar() {

        try {

            area.setText(
                    SistemaEmpleadosV1
                            .listarEmpleados());

        } catch (Exception ex) {

            area.setText(
                    "Error: " + ex.getMessage());
        }
    }

    // =====================================================
    // BUSCAR
    // =====================================================

    private void buscar() {

        try {

            String codigo =
                    JOptionPane.showInputDialog(
                            this,
                            "Ingrese codigo:");

            if (codigo == null) {
                return;
            }

            area.setText(
                    SistemaEmpleadosV1
                            .buscarEmpleado(codigo));

        } catch (Exception ex) {

            mostrarError(
                    ex.getMessage());
        }
    }

    // =====================================================
    // MODIFICAR
    // =====================================================

    private void modificar() {

        try {

            String codigo =
                    JOptionPane.showInputDialog(
                            this,
                            "Codigo:");

            if (codigo == null) {
                return;
            }

            String sueldoTexto =
                    JOptionPane.showInputDialog(
                            this,
                            "Nuevo sueldo:");

            if (sueldoTexto == null) {
                return;
            }

            double sueldo =
                    Double.parseDouble(
                            sueldoTexto);

            boolean ok =
                    SistemaEmpleadosV1
                            .modificarSueldo(
                                    codigo,
                                    sueldo);

            if (ok) {

                mostrarInfo(
                        "Sueldo actualizado");

                listar();

            } else {

                mostrarError(
                        "Empleado no encontrado");
            }

        } catch (Exception ex) {

            mostrarError(
                    ex.getMessage());
        }
    }

    // =====================================================
    // ELIMINAR
    // =====================================================

    private void eliminar() {

        try {

            String codigo =
                    JOptionPane.showInputDialog(
                            this,
                            "Codigo:");

            if (codigo == null) {
                return;
            }

            int opcion =
                    mostrarConfirmacion(
                            "¿Eliminar empleado?");

            if (opcion != JOptionPane.YES_OPTION) {
                return;
            }

            boolean ok =
                    SistemaEmpleadosV1
                            .eliminarEmpleado(codigo);

            if (ok) {

                mostrarInfo(
                        "Empleado eliminado");

                listar();

            } else {

                mostrarError(
                        "Empleado no encontrado");
            }

        } catch (Exception ex) {

            mostrarError(
                    ex.getMessage());
        }
    }

    // =====================================================
    // CONTEO
    // =====================================================

    private void conteo() {

        try {

            area.setText(
                    SistemaEmpleadosV1
                            .conteoCategorias());

        } catch (Exception ex) {

            mostrarError(
                    ex.getMessage());
        }
    }

    // =====================================================
    // CANTIDAD
    // =====================================================

    private void cantidad() {

        try {

            long total =
                    SistemaEmpleadosV1
                            .getActiveRecordsCount();

            area.setText(
                    "EMPLEADOS ACTIVOS: "
                            + total);

        } catch (Exception ex) {

            mostrarError(
                    ex.getMessage());
        }
    }

    // =====================================================
    // MENSAJES
    // =====================================================

    private void mostrarError(String msg) {

        UIManager.put(
                "OptionPane.background",
                PANEL);

        UIManager.put(
                "Panel.background",
                PANEL);

        UIManager.put(
                "OptionPane.messageForeground",
                Color.WHITE);

        UIManager.put(
                "Button.background",
                BOTON);

        UIManager.put(
                "Button.foreground",
                Color.WHITE);

        UIManager.put(
                "Button.font",
                new Font("Segoe UI", Font.BOLD, 13));

        UIManager.put(
                "OptionPane.messageFont",
                new Font("Segoe UI", Font.PLAIN, 14));

        JOptionPane.showMessageDialog(
                this,
                msg,
                "ERROR",
                JOptionPane.ERROR_MESSAGE);
    }

    private void mostrarInfo(String msg) {

        UIManager.put(
                "OptionPane.background",
                PANEL);

        UIManager.put(
                "Panel.background",
                PANEL);

        UIManager.put(
                "OptionPane.messageForeground",
                Color.WHITE);

        UIManager.put(
                "Button.background",
                BOTON);

        UIManager.put(
                "Button.foreground",
                Color.WHITE);

        UIManager.put(
                "Button.font",
                new Font("Segoe UI", Font.BOLD, 13));

        UIManager.put(
                "OptionPane.messageFont",
                new Font("Segoe UI", Font.PLAIN, 14));

        JOptionPane.showMessageDialog(
                this,
                msg,
                "INFORMACION",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private int mostrarConfirmacion(String msg) {

        UIManager.put(
                "OptionPane.background",
                PANEL);

        UIManager.put(
                "Panel.background",
                PANEL);

        UIManager.put(
                "OptionPane.messageForeground",
                Color.WHITE);

        UIManager.put(
                "Button.background",
                BOTON);

        UIManager.put(
                "Button.foreground",
                Color.WHITE);

        UIManager.put(
                "Button.font",
                new Font("Segoe UI", Font.BOLD, 13));

        UIManager.put(
                "OptionPane.messageFont",
                new Font("Segoe UI", Font.PLAIN, 14));

        return JOptionPane.showConfirmDialog(
                this,
                msg,
                "CONFIRMACION",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
    }
    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new EmpleadoGUI().setVisible(true);

        });
    }
}