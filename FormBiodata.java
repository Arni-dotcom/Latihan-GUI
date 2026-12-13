import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FormBiodata extends JFrame implements ActionListener {

    private JTextField tfNim;
    private JTextField tfNama;
    private JTextField tfEmail;
    private JTextArea taHasil;
    private JButton btnSimpan;
    private JButton btnReset;

    public FormBiodata() {
        setTitle("Form Biodata Mahasiswa");
        setSize(450, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelJudul = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel lblJudul = new JLabel("FORM BIODATA MAHASISWA");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
        panelJudul.add(lblJudul);

        JPanel panelForm = new JPanel(new GridLayout(3, 2, 5, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        tfNim = new JTextField();
        tfNama = new JTextField();
        tfEmail = new JTextField();
        panelForm.add(new JLabel("NIM"));
        panelForm.add(tfNim);
        panelForm.add(new JLabel("Nama"));
        panelForm.add(tfNama);
        panelForm.add(new JLabel("Email"));
        panelForm.add(tfEmail);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSimpan = new JButton("Simpan");
        btnReset = new JButton("Reset");
        panelTombol.add(btnSimpan);
        panelTombol.add(btnReset);

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        taHasil = new JTextArea(6, 20);
        taHasil.setEditable(false);
        JScrollPane scrollHasil = new JScrollPane(taHasil);
        scrollHasil.setBorder(BorderFactory.createTitledBorder("Data Tersimpan"));

        add(panelJudul, BorderLayout.NORTH);
        add(panelAtas, BorderLayout.CENTER);
        add(scrollHasil, BorderLayout.SOUTH);

        btnSimpan.addActionListener(this);
        btnReset.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSimpan) {
            String nim = tfNim.getText().trim();
            String nama = tfNama.getText().trim();
            String email = tfEmail.getText().trim();

            if (nim.isEmpty() || nama.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "NIM, Nama, dan Email tidak boleh kosong!",
                        "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(this,
                        "Format email tidak valid!",
                        "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            taHasil.append("NIM: " + nim + " | Nama: " + nama + " | Email: " + email + "\n");
            tfNim.setText("");
            tfNama.setText("");
            tfEmail.setText("");
        } else if (e.getSource() == btnReset) {
            tfNim.setText("");
            tfNama.setText("");
            tfEmail.setText("");
            taHasil.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormBiodata().setVisible(true));
    }
}
