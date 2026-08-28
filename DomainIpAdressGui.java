/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ipaddressdomain;

/**
 *
 * @author kongolo bill
 *
 */
import javax.swing.*;
import java.awt.*;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class DomainIpAdressGui extends JFrame {

    // declare GUI components as instance variables
    private JTextField domainTextField;
    private JButton getIPButton;
    private JTextField domainDisplayField;
    private JTextField ipAddressField;
    
    private JTextField localHostNameField;
    private JTextField localIPAddressField;
    
    // constructor to initialize application
    public DomainIpAdressGui() {
        // main window setup
        setTitle("IP Address Lookup Tool");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 350);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // main container panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // section 1: domain lookup section
        JPanel domainLookupPanel = createDomainLookupPanel();
        mainPanel.add(domainLookupPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        
        // section 2: local computer info
        JPanel localInfoPanel = createLocalInfoPanel();
        mainPanel.add(localInfoPanel);
        
        add(mainPanel);
        setVisible(true);
        
        displayLocalComputerInfo();
    }
    
    // ============================================================
    // CREATE DOMAIN LOOKUP PANEL
    // ============================================================
    private JPanel createDomainLookupPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Domain Lookup"));
        
        // input label and field
        JLabel inputLabel = new JLabel("Enter Domain Name:");
        domainTextField = new JTextField(20);
        
        // get ip button
        getIPButton = new JButton("Get IP Address");
        getIPButton.addActionListener(e -> lookupDomainIP());
        
        // results label and field
        JLabel domainLabel = new JLabel("Domain:");
        domainDisplayField = new JTextField(20);
        domainDisplayField.setEditable(false);
        
        JLabel ipLabel = new JLabel("IP Address:");
        ipAddressField = new JTextField(20);
        ipAddressField.setEditable(false);
        
        // adding components
        panel.add(inputLabel);
        panel.add(domainTextField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(getIPButton);
        panel.add(Box.createVerticalStrut(15));
        panel.add(domainLabel);
        panel.add(domainDisplayField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(ipLabel);
        panel.add(ipAddressField);
        
        return panel;     
    }
    
    // ============================================================
    // CREATE LOCAL INFO PANEL
    // ============================================================
    private JPanel createLocalInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Local Computer Info"));
        
        JLabel hostNameLabel = new JLabel("Host Name:");
        localHostNameField = new JTextField(20);
        localHostNameField.setEditable(false);
        
        JLabel ipLabel = new JLabel("IP Address:");
        localIPAddressField = new JTextField(20);
        localIPAddressField.setEditable(false);
        
        // adding components to panel
        panel.add(hostNameLabel);
        panel.add(localHostNameField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(ipLabel);
        panel.add(localIPAddressField);
        
        return panel;
    }
    
    // ============================================================
    // DISPLAY LOCAL COMPUTER INFO
    // ============================================================
    private void displayLocalComputerInfo() {
        try {
            InetAddress localHost = InetAddress.getLocalHost();
            String hostName = localHost.getHostName();
            String ipAddress = localHost.getHostAddress();
            
            localHostNameField.setText(hostName);
            localIPAddressField.setText(ipAddress);

        } catch (UnknownHostException e) {
            localHostNameField.setText("Unable to retrieve");
            localIPAddressField.setText("Unable to retrieve");
            
            System.err.println("Error retrieving local host information: " + e.getMessage());
        }
    }
    
    // ============================================================
    // LOOKUP DOMAIN IP ADDRESS
    // ============================================================
    private void lookupDomainIP() {
        String domain = domainTextField.getText();
        
        if (domain == null || domain.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a domain name",
                "Input Error",
                JOptionPane.ERROR_MESSAGE);
            domainDisplayField.setText("");
            ipAddressField.setText("");
            return;
        }
        
        try {
            domain = domain.trim();
            domainDisplayField.setText(domain);
            InetAddress inetAddress = InetAddress.getByName(domain);
            String ipAddress = inetAddress.getHostAddress();
            ipAddressField.setText(ipAddress);
            
            JOptionPane.showMessageDialog(
                this,
                "IP address resolved successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (UnknownHostException e) {
            ipAddressField.setText("");
            JOptionPane.showMessageDialog(
                this,
                "Unable to resolve domain: " + domain + "\n\n" + "Error: " + e.getMessage(),
                "Domain Resolution Error",
                JOptionPane.ERROR_MESSAGE);
            
            System.err.println("Error resolving domain '" + domain + "': " + e.getMessage());
        }
    }
    

}