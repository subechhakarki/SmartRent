package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

/** Step 3 of the rental application: a reference and a supporting document, both optional. */
public class ApplicationFormStep3Dialog extends JDialog {

    public final JTextField txtReferenceName = new JTextField();
    public final JTextField txtRelationship = new JTextField();
    public final JTextField txtReferenceContact = new JTextField();
    public final JTextField txtDocument = new JTextField();
    public final JButton btnBrowse = new JButton("Browse");
    public final JButton btnBack = new JButton("Back");
    public final JButton btnSubmit = new JButton("Submit Application");

    public ApplicationFormStep3Dialog(JFrame parent) {
        super(parent, "SmartRent - Submit Application Step 3", true);
        JPanel content = new JPanel(null);
        content.setBackground(Color.WHITE);
        content.setPreferredSize(new java.awt.Dimension(520, 420));

        JLabel lblHeader = new JLabel("3. Reference & Documents (optional)");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblHeader.setBounds(20, 15, 480, 30);
        content.add(lblHeader);

        addField(content, "Reference Name", txtReferenceName, 60, 480);
        addField(content, "Relationship to You", txtRelationship, 130, 480);
        addField(content, "Reference Phone or Email", txtReferenceContact, 200, 480);
        addField(content, "Supporting Document (PDF, PNG or JPG)", txtDocument, 270, 370);
        txtDocument.setEditable(false);

        styleButton(btnBrowse, new Color(210, 210, 210), new Color(51, 51, 51));
        btnBrowse.setBounds(400, 295, 100, 35);
        styleButton(btnBack, new Color(210, 210, 210), new Color(51, 51, 51));
        btnBack.setBounds(20, 360, 120, 40);
        btnBack.addActionListener(e -> setVisible(false));
        styleButton(btnSubmit, new Color(46, 134, 210), Color.WHITE);
        btnSubmit.setBounds(300, 360, 200, 40);
        content.add(btnBrowse);
        content.add(btnBack);
        content.add(btnSubmit);

        setContentPane(content);
        setResizable(false);
        pack();
        setLocationRelativeTo(parent);
    }

    private void addField(JPanel panel, String label, JTextField field, int y, int width) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setBounds(20, y, 480, 20);
        panel.add(lbl);
        field.setBounds(20, y + 25, width, 35);
        panel.add(field);
    }

    private void styleButton(JButton button, Color background, Color foreground) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(background);
        button.setForeground(foreground);
    }
}
