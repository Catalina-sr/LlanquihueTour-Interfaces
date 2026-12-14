package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.model.*;
import cl.duoc.llanquihuetour.data.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.time.format.DateTimeFormatter;

public class VentanaPrincipal extends JFrame {

    private final GestorEntidades gestor = new GestorEntidades();
    //private final List<Registrable> listaEntidades;

    private JComboBox<String> selectorTipo;
    private JButton botonRegistrar;
    private JPanel panelCampos;
    private JTextArea areaRegistros;
    private Map<String, JTextField> campos = new LinkedHashMap<>();
    private final Color lineColor = new Color(255, 220, 225);

    public VentanaPrincipal() {

        gestor.crearEntidades();
        //listaEntidades = new ArrayList<>();

        setTitle("Llanquihue Tour");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // PANEL PRINCIPAL
        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBackground(lineColor);
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 25, 25, 25));

        // TÍTULO SUPERIOR
        JLabel titulo = new JLabel("Llanquihue Tour", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // PANEL IZQUIERDO (FORMULARIO + BOTÓN)
        JPanel panelFormulario = new JPanel(new BorderLayout(10, 10));
        panelFormulario.setBackground(lineColor);
        panelFormulario.setPreferredSize(new Dimension(460, 0));

        // SELECTOR TIPO DE ENTIDAD
        selectorTipo = new JComboBox<>(new String[]{
                "Empleado", "Cliente", "Guía Turístico", "Operador", "Vehículo",
                "Ruta Gastronómica", "Paseo Lacustre", "Excursión Cultural"
        });
        selectorTipo.setBackground(Color.WHITE);
        selectorTipo.addActionListener(e -> actualizarCampos());

        // CONTENEDOR DE CAMPOS DINÁMICOS
        panelCampos = new JPanel();
        panelCampos.setLayout(new BoxLayout(panelCampos, BoxLayout.Y_AXIS));
        panelCampos.setBackground(lineColor);
        panelCampos.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // BOTÓN REGISTRAR
        botonRegistrar = new JButton("Registrar");
        botonRegistrar.setFont(new Font("Arial", Font.BOLD, 14));
        botonRegistrar.setBackground(Color.WHITE);

        botonRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    DateTimeFormatter formatoChile = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                    for (JTextField caja : campos.values()) {
                        if (caja.getText().trim().isEmpty()) {
                            JOptionPane.showMessageDialog(VentanaPrincipal.this, "Faltan datos.");
                            return;
                        }
                    }

                    String tipo = (String) selectorTipo.getSelectedItem();

                    // Creamos objeto según la entidad seleccionada
                    switch (tipo) {
                        case "Empleado": {
                            Direccion direccion1 = new Direccion(
                                    campos.get("Calle").getText(),
                                    Integer.parseInt(campos.get("Número").getText().trim()),
                                    campos.get("Comuna").getText(),
                                    campos.get("Región").getText()
                            );

                            gestor.agregarEntidad(new Empleado(
                                    campos.get("Nombre").getText(),
                                    LocalDate.parse(campos.get("Fecha de nacimiento").getText().trim(), formatoChile),
                                    campos.get("RUT").getText(),
                                    direccion1,
                                    Integer.parseInt(campos.get("ID").getText().trim()),
                                    campos.get("Cargo").getText()
                            ));
                            break;
                        }
                        case "Cliente": {
                            Direccion direccion2 = new Direccion(
                                    campos.get("Calle").getText(),
                                    Integer.parseInt(campos.get("Número").getText().trim()),
                                    campos.get("Comuna").getText(),
                                    campos.get("Región").getText()
                            );

                            gestor.agregarEntidad(new Cliente(
                                    campos.get("Nombre").getText(),
                                    LocalDate.parse(campos.get("Fecha de nacimiento").getText().trim(), formatoChile),
                                    campos.get("RUT").getText(),
                                    direccion2,
                                    campos.get("Teléfono").getText(),
                                    campos.get("Correo").getText(),
                                    campos.get("Nacionalidad").getText(),
                                    campos.get("Contacto de emergencia").getText(),
                                    campos.get("Relación contacto").getText()
                            ));
                            break;
                        }
                        case "Guía Turístico": {
                            Direccion direccionGuia = new Direccion(
                                    campos.get("Calle").getText(),
                                    Integer.parseInt(campos.get("Número").getText().trim()),
                                    campos.get("Comuna").getText(),
                                    campos.get("Región").getText()
                            );

                            gestor.agregarEntidad(new GuiaTuristico(
                                    campos.get("Nombre").getText(),
                                    LocalDate.parse(campos.get("Fecha de nacimiento").getText().trim(), formatoChile),
                                    campos.get("RUT").getText(),
                                    direccionGuia,
                                    Integer.parseInt(campos.get("ID").getText().trim()),
                                    campos.get("Idiomas").getText(),
                                    campos.get("Especialidad").getText()
                            ));
                            break;
                        }
                        case "Operador": {
                            Direccion direccion3 = new Direccion(
                                    campos.get("Calle").getText(),
                                    Integer.parseInt(campos.get("Número").getText().trim()),
                                    campos.get("Comuna").getText(),
                                    campos.get("Región").getText()
                            );

                            gestor.agregarEntidad(new Operador(
                                    campos.get("Nombre").getText(),
                                    LocalDate.parse(campos.get("Fecha de nacimiento").getText().trim(), formatoChile),
                                    campos.get("RUT").getText(),
                                    direccion3,
                                    Integer.parseInt(campos.get("ID").getText().trim()),
                                    campos.get("Empresa").getText(),
                                    campos.get("Servicio ofrecido").getText()
                            ));
                            break;
                        }
                        case "Vehículo":
                            gestor.agregarEntidad(new Vehiculo(
                                    campos.get("Patente").getText(),
                                    campos.get("Marca").getText(),
                                    campos.get("Modelo").getText(),
                                    Integer.parseInt(campos.get("Capacidad").getText().trim())
                            ));
                            break;

                        case "Ruta Gastronómica":
                            gestor.agregarEntidad(new RutaGastronomica(
                                    campos.get("Nombre").getText(),
                                    Integer.parseInt(campos.get("Precio").getText().trim()),
                                    Double.parseDouble(campos.get("Duración").getText().trim()),
                                    Integer.parseInt(campos.get("Número de paradas").getText().trim())
                            ));
                            break;

                        case "Paseo Lacustre":
                            gestor.agregarEntidad(new PaseoLacustre(
                                    campos.get("Nombre").getText(),
                                    Integer.parseInt(campos.get("Precio").getText().trim()),
                                    Double.parseDouble(campos.get("Duración").getText().trim()),
                                    campos.get("Tipo de embarcación").getText()
                            ));
                            break;

                        case "Excursión Cultural":
                            gestor.agregarEntidad(new ExcursionCultural(
                                    campos.get("Nombre").getText(),
                                    Integer.parseInt(campos.get("Precio").getText().trim()),
                                    Double.parseDouble(campos.get("Duración").getText().trim()),
                                    campos.get("Lugar").getText()
                            ));
                            break;
                    }

                    // Limpiamos todas las cajas
                    for (JTextField caja : campos.values()) {
                        caja.setText("");
                    }

                    // Mostramos la lista completa separando cada tipo con instanceof
                    areaRegistros.setText("----- ENTRADAS REGISTRADAS -----\n");
                    for (Registrable r : gestor.getListaEntidades()) {
                       if (r instanceof Empleado){
                           areaRegistros.append("\nEMPLEADO\n");
                       } else if (r instanceof Cliente){
                           areaRegistros.append("\nCLIENTE\n");
                       } else if (r instanceof GuiaTuristico){
                           areaRegistros.append("\nGUÍA TURÍSTICO\n");
                       } else if (r instanceof Operador) {
                           areaRegistros.append("\nOPERADOR\n");
                       } else if (r instanceof Vehiculo) {
                           areaRegistros.append("\nVEHÍCULO\n");
                       } else if (r instanceof RutaGastronomica) {
                           areaRegistros.append("\nRUTA GASTRONÓMICA\n");
                       } else if (r instanceof PaseoLacustre) {
                           areaRegistros.append("\nPASEO LACUSTRE\n");
                       } else if (r instanceof ExcursionCultural) {
                           areaRegistros.append("\nEXCURSIÓN CULTURAL\n");
                       }
                        areaRegistros.append(r.toString() + "\n------------------------------\n");
                        r.mostrarResumen();
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "Error en los datos: " + ex.getMessage());
                }
            }
        });


        panelFormulario.add(selectorTipo, BorderLayout.NORTH);
        panelFormulario.add(panelCampos, BorderLayout.CENTER);
        panelFormulario.add(botonRegistrar, BorderLayout.SOUTH);

        // PANEL DERECHO (ÁREA DE REGISTROS)
        areaRegistros = new JTextArea();
        areaRegistros.setEditable(false);
        areaRegistros.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaRegistros.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollRegistros = new JScrollPane(areaRegistros);
        scrollRegistros.setBorder(BorderFactory.createTitledBorder("Registros Ingresados"));
        scrollRegistros.setBackground(lineColor);

        // AGREGAR SECCIONES AL PANEL PRINCIPAL
        panelPrincipal.add(panelFormulario, BorderLayout.WEST);
        panelPrincipal.add(scrollRegistros, BorderLayout.CENTER);

        actualizarCampos();

        gestor.crearEntidades();

        add(panelPrincipal);
    }

    private void agregarCampo(String nombre) {
        JPanel fila = new JPanel(new BorderLayout(10, 0));
        fila.setBackground(lineColor);
        fila.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        fila.setMaximumSize(new Dimension(460, 32));

        JLabel etiqueta = new JLabel(nombre + ":");
        etiqueta.setPreferredSize(new Dimension(160, 24));

        JTextField campo = new JTextField();

        fila.add(etiqueta, BorderLayout.WEST);
        fila.add(campo, BorderLayout.CENTER);

        panelCampos.add(fila);
        campos.put(nombre, campo);
    }

    private void actualizarCampos() {
        panelCampos.removeAll();
        campos.clear();

        String tipo = (String) selectorTipo.getSelectedItem();

        switch (tipo) {
            case "Empleado":
                agregarCampo("Nombre");
                agregarCampo("Fecha de nacimiento");
                agregarCampo("RUT");
                agregarCampo("Calle");
                agregarCampo("Número");
                agregarCampo("Comuna");
                agregarCampo("Región");
                agregarCampo("ID");
                agregarCampo("Cargo");
                break;

            case "Cliente":
                agregarCampo("Nombre");
                agregarCampo("Fecha de nacimiento");
                agregarCampo("RUT");
                agregarCampo("Calle");
                agregarCampo("Número");
                agregarCampo("Comuna");
                agregarCampo("Región");
                agregarCampo("Teléfono");
                agregarCampo("Correo");
                agregarCampo("Nacionalidad");
                agregarCampo("Contacto de emergencia");
                agregarCampo("Relación contacto");
                break;

            case "Guía Turístico":
                agregarCampo("Nombre");
                agregarCampo("Fecha de nacimiento");
                agregarCampo("RUT");
                agregarCampo("Calle");
                agregarCampo("Número");
                agregarCampo("Comuna");
                agregarCampo("Región");
                agregarCampo("ID");
                agregarCampo("Idiomas");
                agregarCampo("Especialidad");
                break;

            case "Operador":
                agregarCampo("Nombre");
                agregarCampo("Fecha de nacimiento");
                agregarCampo("RUT");
                agregarCampo("Calle");
                agregarCampo("Número");
                agregarCampo("Comuna");
                agregarCampo("Región");
                agregarCampo("ID");
                agregarCampo("Empresa");
                agregarCampo("Servicio ofrecido");
                break;

            case "Vehículo":
                agregarCampo("Patente");
                agregarCampo("Marca");
                agregarCampo("Modelo");
                agregarCampo("Capacidad");
                break;

            case "Ruta Gastronómica":
                agregarCampo("Nombre");
                agregarCampo("Precio");
                agregarCampo("Duración");
                agregarCampo("Número de paradas");
                break;

            case "Paseo Lacustre":
                agregarCampo("Nombre");
                agregarCampo("Precio");
                agregarCampo("Duración");
                agregarCampo("Tipo de embarcación");
                break;

            case "Excursión Cultural":
                agregarCampo("Nombre");
                agregarCampo("Precio");
                agregarCampo("Duración");
                agregarCampo("Lugar");
                break;
        }

        panelCampos.revalidate();
        panelCampos.repaint();
    }

    }


