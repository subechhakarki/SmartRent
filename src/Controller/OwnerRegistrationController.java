/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author ASUS
 */
import DAO.OwnerRegistrationDAO;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import Model.OwnerRegistration;
import java.awt.HeadlessException;
import view.OwnerRegistrationPage;

/**
 *
 * @author Bibek Bidari
 */
public class OwnerRegistrationController {
    private final OwnerRegistrationPage ownerView;
    public OwnerRegistrationController(OwnerRegistrationPage ownerView) {
        this.ownerView = ownerView;
        ownerView.addCreateAccountListener(new CreateAccountListener());
    }
    public void open() {
        this.ownerView.setVisible(true);
    }
    public void close() {
        this.ownerView.dispose();
        new view.LoginView().setVisible(true);
    }
    class CreateAccountListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String fullName = ownerView.getFullNameField().getText();
                String email = ownerView.getEmailField().getText();
                String phoneNumber = ownerView.getPhoneNumberField().getText();
                String address = ownerView.getAddressField().getText();
                String businessName = ownerView.getBusinessNameField().getText();
                String registrationNumber = ownerView.getRegistrationNumberField().getText();
                String businessAddress = ownerView.getBusinessAddressField().getText();
                String businessEmail = ownerView.getBusinessEmailField().getText();
                String password = new String(ownerView.getPasswordField().getPassword());
                String confirmPassword = new String(ownerView.getConfirmPasswordField().getPassword());
                
                OwnerRegistration owner = new OwnerRegistration(
                fullName, email, phoneNumber, address,
                businessName, registrationNumber,
                businessAddress, businessEmail,
                password, password
                );
                
                if (!password.equals(confirmPassword)) {
                    JOptionPane.showMessageDialog(ownerView, "Passwords do not match");
                    return;
                }
                
                String result = new AuthController().registerOwner(
                        owner.getFullName().trim(), owner.getEmail().trim(), owner.getPhoneNumber().trim(), password);
                if ("SUCCESS".equals(result)) {
                    JOptionPane.showMessageDialog(ownerView, "Account created successfully. An admin must approve it before you can log in.");
                    close();
                } else {
                    JOptionPane.showMessageDialog(ownerView, result, "Registration Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (HeadlessException ex) {
                System.out.println("Error adding owner: " + ex.getMessage());
            }
        }
    }
    
}
