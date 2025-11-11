import javax.swing.*;
import java.awt.*;

public class TaschenrechnerErweitert extends JFrame {

    private JTextField tfZahl1, tfZahl2;
    private JLabel lblErgebnis;
    private JRadioButton rbAdd, rbSub, rbMul, rbDiv;
    private JButton btnBerechnen;

    public TaschenrechnerErweitert() {
        setTitle("Taschenrechner mit Menü");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLayout(new BorderLayout(10, 10));

        // Menüleiste erstellen
        createMenuBar();

        // ===== Eingabefelder =====
        JPanel panelEingabe = new JPanel(new GridLayout(2, 2, 5, 5));
        panelEingabe.setBorder(BorderFactory.createTitledBorder("Eingabe"));
        panelEingabe.add(new JLabel("Zahl 1:"));
        tfZahl1 = new JTextField();
        panelEingabe.add(tfZahl1);
        panelEingabe.add(new JLabel("Zahl 2:"));
        tfZahl2 = new JTextField();
        panelEingabe.add(tfZahl2);

        // ===== Operationsfelder =====
        JPanel panelOperationen = new JPanel(new GridLayout(2, 2, 5, 5));
        panelOperationen.setBorder(BorderFactory.createTitledBorder("Operation"));
        rbAdd = new JRadioButton("+");
        rbSub = new JRadioButton("-");
        rbMul = new JRadioButton("*");
        rbDiv = new JRadioButton("/");

        ButtonGroup gruppe = new ButtonGroup();
        gruppe.add(rbAdd);
        gruppe.add(rbSub);
        gruppe.add(rbMul);
        gruppe.add(rbDiv);
        rbAdd.setSelected(true);

        panelOperationen.add(rbAdd);
        panelOperationen.add(rbSub);
        panelOperationen.add(rbMul);
        panelOperationen.add(rbDiv);

        // ===== Ergebnisanzeige =====
        JPanel panelErgebnis = new JPanel(new FlowLayout(FlowLayout.CENTER));
        lblErgebnis = new JLabel("Ergebnis: ");
        lblErgebnis.setFont(new Font("Arial", Font.BOLD, 16));
        panelErgebnis.add(lblErgebnis);

        // ===== Berechnen-Button =====
        btnBerechnen = new JButton("Berechnen");
        btnBerechnen.addActionListener(e -> berechneErgebnis());

        // ===== Layout zusammensetzen =====
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.add(panelEingabe);
        centerPanel.add(panelOperationen);

        add(panelErgebnis, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(btnBerechnen, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ==== Menüleiste erstellen ====
    private void createMenuBar() {
        JMenuBar menueLeiste = new JMenuBar();

        // --- Menü "Datei" ---
        JMenu menueDatei = new JMenu("Datei");

        // Optional: kleine Icons (müssen im Projektverzeichnis liegen)
        // z. B. Icon zurücksetzen = "reset.png", beenden = "exit.png"
        // Wenn keine Icons da sind, einfach null lassen
        ImageIcon iconReset = null;
        ImageIcon iconExit = null;

        // Versuche Icons zu laden (optional)
        try {
            iconReset = new ImageIcon("icons/new24.gif");
            iconExit = new ImageIcon("icons/new24.gif");
        } catch (Exception e) {
            // ignorieren, wenn keine Icons vorhanden sind
        }

        JMenuItem itemZuruecksetzen = new JMenuItem("Zurücksetzen", iconReset);
        JMenuItem itemBeenden = new JMenuItem("Beenden", iconExit);

        // Aktionen für Menüeinträge
        itemZuruecksetzen.addActionListener(e -> zuruecksetzen());
        itemBeenden.addActionListener(e -> System.exit(0));

        // Menü zusammenbauen
        menueDatei.add(itemZuruecksetzen);
        menueDatei.addSeparator();
        menueDatei.add(itemBeenden);

        menueLeiste.add(menueDatei);
        setJMenuBar(menueLeiste);
    }

    // ==== Methode: Eingabefelder zurücksetzen ====
    private void zuruecksetzen() {
        tfZahl1.setText("");
        tfZahl2.setText("");
        lblErgebnis.setText("Ergebnis: ");
        rbAdd.setSelected(true);
    }

    // ==== Methode: Berechnung ====
    private void berechneErgebnis() {
        try {
            double zahl1 = Double.parseDouble(tfZahl1.getText());
            double zahl2 = Double.parseDouble(tfZahl2.getText());
            double erg = 0;

            if (rbAdd.isSelected()) erg = zahl1 + zahl2;
            else if (rbSub.isSelected()) erg = zahl1 - zahl2;
            else if (rbMul.isSelected()) erg = zahl1 * zahl2;
            else if (rbDiv.isSelected()) {
                if (zahl2 == 0) {
                    JOptionPane.showMessageDialog(this, "Division durch 0 nicht erlaubt!",
                            "Fehler", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                erg = zahl1 / zahl2;
            }

            lblErgebnis.setText(String.format("Ergebnis: %.2f", erg));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Bitte gültige Zahlen eingeben!",
                    "Eingabefehler", JOptionPane.ERROR_MESSAGE);
        }
    }
}