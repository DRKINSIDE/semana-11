// Importa las librerías necesarias para la interfaz gráfica
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// La clase principal extiende JFrame para crear una ventana
public class prueba extends JFrame {
    // Constructor de la clase
    public prueba() {
        // Título de la ventana
        super("Formulario con botón Enviar");
        // Cierra la aplicación al cerrar la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Establece el tamaño de la ventana
        setSize(350, 150);
        // Centra la ventana en la pantalla
        setLocationRelativeTo(null);

        // Crea un panel para organizar los componentes
        JPanel panel = new JPanel();
        // Usa un FlowLayout para centrar el botón
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));

        // Crea el botón "Enviar"
        JButton botonEnviar = new JButton("Enviar");
        // Agrega un ActionListener para manejar el clic en el botón
        botonEnviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Muestra un mensaje cuando se presiona el botón
                JOptionPane.showMessageDialog(prueba.this, "Formulario enviado", "Enviado", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Añade el botón al panel
        panel.add(botonEnviar);
        // Añade el panel a la ventana
        add(panel);
    }

    // Método principal para ejecutar la aplicación
    public static void main(String[] args) {
        // Ejecuta la creación de la ventana en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new prueba().setVisible(true);
            }
        });
    }
}
