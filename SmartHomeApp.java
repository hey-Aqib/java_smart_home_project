import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

interface Switchable {
    void turnOn();
    void turnOff();
    boolean isOn();
}

class InternetConnection {
    private boolean isConnected;

    public InternetConnection() {
        this.isConnected = false;
    }

    public InternetConnection(boolean isConnected) {
        this.isConnected = isConnected;
    }

    public void connect()                          { isConnected = true; }
    public void disconnect()                       { isConnected = false; }
    public void setConnected(boolean connected)    { isConnected = connected; }
    public boolean isConnected()                   { return isConnected; }

    @Override
    public String toString() {
        return "InternetConnection{isConnected=" + isConnected + '}';
    }
}

abstract class SmartDevice implements Switchable {
    private String name;
    private boolean isOn = false;
    private final InternetConnection connection = new InternetConnection();

    public SmartDevice()                          { this.name = "Unknown Device"; }
    public SmartDevice(String name)               { this.name = name; }
    public SmartDevice(String name, boolean isOn) { this.name = name; this.isOn = isOn; }

    public String getName()                  { return name; }
    public InternetConnection getConnection(){ return connection; }

    @Override public boolean isOn()  { return isOn; }
    @Override public void turnOn()   { isOn = true; }
    @Override public void turnOff()  { isOn = false; }

    public String getStatus()        { return isOn ? "ON" : "OFF"; }

    public abstract String getDetails();

    @Override
    public String toString() {
        return "SmartDevice{name='" + name + "', isOn=" + isOn + '}';
    }
}

class SmartLight extends SmartDevice {

    static final int MIN_BRIGHTNESS = 0;
    static final int MAX_BRIGHTNESS = 100;

    private int brightness;

    public SmartLight()                                          { super(); this.brightness = 50; }
    public SmartLight(String name)                               { super(name); this.brightness = 50; }
    public SmartLight(String name, int brightness)               { super(name); this.brightness = brightness; }
    public SmartLight(String name, boolean isOn, int brightness) { super(name, isOn); this.brightness = brightness; }
    public SmartLight(int brightness)                            { this.brightness = brightness; }

    public void setBrightness(int brightness) {
        if (brightness < MIN_BRIGHTNESS || brightness > MAX_BRIGHTNESS) {
            throw new IllegalArgumentException(
                "Brightness must be between " + MIN_BRIGHTNESS
                + " and " + MAX_BRIGHTNESS + ". Got: " + brightness
            );
        }
        this.brightness = brightness;
    }

    public int getBrightness() { return brightness; }

    @Override
    public String getDetails() {
        return getName() + " (Light)\nStatus: " + getStatus()
             + "\nBrightness: " + brightness + "%\n";
    }
}

class SmartColoredLight extends SmartLight {
    private String color;

    public SmartColoredLight(String name)                                              { super(name); this.color = "White"; }
    public SmartColoredLight(String name, String color)                                { super(name); this.color = color; }
    public SmartColoredLight(String name, int brightness, String color)                { super(name, brightness); this.color = color; }
    public SmartColoredLight(String name, boolean isOn, int brightness, String color)  { super(name, isOn, brightness); this.color = color; }
    public SmartColoredLight(int brightness, String color)                             { super(brightness); this.color = color; }

    public String getColor() { return color; }

    public void setColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Color cannot be null or empty.");
        }
        this.color = color;
    }

    @Override
    public String getDetails() {
        return getName() + " (Colored Light)\nStatus: " + getStatus()
             + "\nBrightness: " + getBrightness() + "%\nColor: " + color + "\n";
    }
}

class SmartAirConditioner extends SmartDevice {

    static final int MIN_TEMPERATURE = 16;
    static final int MAX_TEMPERATURE = 30;

    private int temperature;

    public SmartAirConditioner()                                       { super(); this.temperature = 24; }
    public SmartAirConditioner(String name)                            { super(name); this.temperature = 24; }
    public SmartAirConditioner(String name, int temperature)           { super(name); this.temperature = temperature; }
    public SmartAirConditioner(String name, boolean isOn, int temperature) { super(name, isOn); this.temperature = temperature; }
    public SmartAirConditioner(int temperature)                        { this.temperature = temperature; }

    public void setTemperature(int temperature) {
        if (temperature < MIN_TEMPERATURE || temperature > MAX_TEMPERATURE) {
            throw new IllegalArgumentException(
                "Temperature must be between " + MIN_TEMPERATURE
                + "\u00b0C and " + MAX_TEMPERATURE + "\u00b0C. Got: " + temperature
            );
        }
        this.temperature = temperature;
    }

    public int getTemperature() { return temperature; }

    @Override
    public String getDetails() {
        return getName() + " (Air Conditioner)\nStatus: " + getStatus()
             + "\nTemperature: " + temperature + "\u00b0C\n";
    }
}

class SmartCooler extends SmartDevice {

    static final int MIN_FAN_SPEED = 1;
    static final int MAX_FAN_SPEED = 5;

    private int fanSpeed;

    public SmartCooler(String name)               { super(name); this.fanSpeed = 3; }
    public SmartCooler(String name, int fanSpeed)  { super(name); this.fanSpeed = fanSpeed; }

    public void setFanSpeed(int fanSpeed) {
        if (fanSpeed < MIN_FAN_SPEED || fanSpeed > MAX_FAN_SPEED) {
            throw new IllegalArgumentException(
                "Fan speed must be between " + MIN_FAN_SPEED
                + " and " + MAX_FAN_SPEED + ". Got: " + fanSpeed
            );
        }
        this.fanSpeed = fanSpeed;
    }

    public int getFanSpeed() { return fanSpeed; }

    @Override
    public String getDetails() {
        return getName() + " (Cooler)\nStatus: " + getStatus()
             + "\nFan Speed: " + fanSpeed + "\n";
    }
}

class Room {
    private final String name;
    private final List<SmartDevice> devices = new ArrayList<>();

    public Room(String name)                  { this.name = name; }
    public String getName()                   { return name; }
    public void addDevice(SmartDevice device) { devices.add(device); }
    public List<SmartDevice> getDevices()     { return devices; }

    @Override
    public String toString() {
        return "Room{name='" + name + "', devices=" + devices + '}';
    }
}

public class SmartHomeApp {

    private JLabel statusBar;

    public static void main(String[] args) {
        SmartHomeApp app = new SmartHomeApp();
        app.printConsoleSummary();
        SwingUtilities.invokeLater(app::initializeGUI);
    }

    private void printConsoleSummary() {
        System.out.println("Smart Home Details:\n");
        for (Room room : buildAllRooms()) {
            System.out.println("Room: " + room.getName());
            for (SmartDevice device : room.getDevices()) {
                System.out.println(device.getDetails());
            }
            System.out.println("-------------------------------");
        }
    }

    public List<Room> buildAllRooms() {
        List<Room> rooms = new ArrayList<>();
        rooms.add(createLivingRoom());
        rooms.add(createKitchen());
        rooms.add(createStudy());
        rooms.add(createBedroom());
        return rooms;
    }

    public Room createLivingRoom() {
        Room room = new Room("Living Room");
        SmartColoredLight coloredLight = new SmartColoredLight("Living Room Colored Light");
        coloredLight.setColor("#FF5733");
        room.addDevice(new SmartLight("Living Room Light"));
        room.addDevice(coloredLight);
        room.addDevice(new SmartAirConditioner("Living Room AC"));
        room.addDevice(new SmartCooler("Living Room Cooler"));
        return room;
    }

    public Room createKitchen() {
        Room room = new Room("Kitchen");
        room.addDevice(new SmartLight("Kitchen Light"));
        room.addDevice(new SmartCooler("Kitchen Cooler"));
        return room;
    }

    public Room createStudy() {
        Room room = new Room("Study");
        room.addDevice(new SmartLight("Study Light"));
        room.addDevice(new SmartAirConditioner("Study AC"));
        return room;
    }

    public Room createBedroom() {
        Room room = new Room("Bedroom");
        SmartColoredLight coloredLight = new SmartColoredLight("Bedroom Colored Light");
        coloredLight.setColor("#4287F5");
        room.addDevice(coloredLight);
        room.addDevice(new SmartAirConditioner("Bedroom AC"));
        return room;
    }

    public void initializeGUI() {
        JFrame frame = new JFrame("SmartHome System");
        frame.setSize(950, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        frame.setJMenuBar(createMenuBar(frame));
        frame.add(createHeader(), BorderLayout.NORTH);
        frame.add(createRoomButtons(), BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(0, 2));
        southPanel.add(createShowAllStatusButton(), BorderLayout.CENTER);
        statusBar = new JLabel("  Ready \u2014 Smart Home Control System loaded.");
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        statusBar.setFont(new Font("Arial", Font.PLAIN, 11));
        southPanel.add(statusBar, BorderLayout.SOUTH);
        frame.add(southPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JMenuBar createMenuBar(JFrame frame) {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        JMenuItem saveAllItem = new JMenuItem("Save All Status");
        saveAllItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        saveAllItem.addActionListener(e -> {
            saveAllDeviceStatus();
            updateStatusBar("Device snapshot saved to devices.txt");
        });

        JMenuItem exportItem = new JMenuItem("Export Log...");
        exportItem.addActionListener(e -> exportLog(frame));

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, ActionEvent.CTRL_MASK));
        exitItem.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                frame, "Are you sure you want to exit?",
                "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) System.exit(0);
        });

        fileMenu.add(saveAllItem);
        fileMenu.add(exportItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_H);

        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(frame,
            "Smart Home Control System\nVersion 1.0\n\n"
            + "SCD Lab Project\n\n"
            + "Demonstrates:\n"
            + "  \u2022 Event Handling\n"
            + "  \u2022 Exception Handling\n"
            + "  \u2022 Code Refactoring\n"
            + "  \u2022 Unit Testing\n"
            + "  \u2022 Git & GitHub",
            "About", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    public void updateStatusBar(String message) {
        if (statusBar != null) {
            statusBar.setText("  " + message);
        }
    }

    public JLabel createHeader() {
        JLabel header = new JLabel("Smart Home Control Panel", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setOpaque(true);
        header.setBackground(new Color(0x333333));
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(12, 0, 12, 0));
        return header;
    }

    public JPanel createRoomButtons() {
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        for (Room room : buildAllRooms()) {
            buttonPanel.add(createRoomButton(room));
        }
        return buttonPanel;
    }

    public JButton createRoomButton(Room room) {
        JButton button = new JButton(room.getName());
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.addActionListener(e -> {
            showRoomDetails(room);
            updateStatusBar("Viewing: " + room.getName());
        });
        return button;
    }

    public JButton createShowAllStatusButton() {
        JButton btn = new JButton("Show All Device Status");
        btn.setFont(new Font("Arial", Font.PLAIN, 13));
        btn.addActionListener(e -> showAllStatus());
        return btn;
    }

    public void showRoomDetails(Room room) {
        JFrame detailsFrame = new JFrame(room.getName() + " \u2014 Devices");
        detailsFrame.setSize(520, 500);
        detailsFrame.setLocationRelativeTo(null);

        JPanel devicePanel = new JPanel();
        devicePanel.setLayout(new BoxLayout(devicePanel, BoxLayout.Y_AXIS));
        devicePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (SmartDevice device : room.getDevices()) {
            JPanel deviceContainer = new JPanel(new BorderLayout(5, 5));
            deviceContainer.setBorder(BorderFactory.createTitledBorder(device.getName()));

            JTextArea detailsArea = new JTextArea(device.getDetails());
            detailsArea.setEditable(false);
            detailsArea.setBackground(new Color(0xF5F5F5));
            deviceContainer.add(detailsArea, BorderLayout.CENTER);

            JButton editButton = new JButton("Edit");
            editButton.addActionListener(e -> editDevice(device, detailsArea));
            deviceContainer.add(editButton, BorderLayout.EAST);

            devicePanel.add(deviceContainer);
            devicePanel.add(Box.createVerticalStrut(8));
        }

        detailsFrame.add(new JScrollPane(devicePanel), BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> detailsFrame.dispose());
        detailsFrame.add(closeButton, BorderLayout.SOUTH);

        detailsFrame.setVisible(true);
    }

    public void editDevice(SmartDevice device, JTextArea detailsArea) {
        JFrame editFrame = new JFrame("Edit: " + device.getName());
        editFrame.setSize(460, 520);
        editFrame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel statusLabel = new JLabel("Status: " + device.getStatus());
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(statusLabel);
        panel.add(Box.createVerticalStrut(8));

        JButton toggleButton = new JButton("Toggle Power");
        toggleButton.addActionListener(e -> {
            try {
                if (device.isOn()) device.turnOff();
                else               device.turnOn();
                statusLabel.setText("Status: " + device.getStatus());
                detailsArea.setText(device.getDetails());
                writeToFile(device);
                updateStatusBar(device.getName() + " turned " + device.getStatus());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(editFrame,
                    "Unexpected error toggling power:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        panel.add(toggleButton);
        panel.add(Box.createVerticalStrut(14));

        if (device instanceof SmartLight light) {
            panel.add(new JLabel("Brightness (slider):"));
            JSlider brightnessSlider = new JSlider(
                SmartLight.MIN_BRIGHTNESS, SmartLight.MAX_BRIGHTNESS, light.getBrightness());
            brightnessSlider.setMajorTickSpacing(20);
            brightnessSlider.setPaintTicks(true);
            brightnessSlider.setPaintLabels(true);
            brightnessSlider.addChangeListener(e -> {
                try {
                    light.setBrightness(brightnessSlider.getValue());
                    detailsArea.setText(light.getDetails());
                    writeToFile(light);
                    updateStatusBar(light.getName() + " brightness: " + brightnessSlider.getValue() + "%");
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(editFrame,
                        ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
                }
            });
            panel.add(brightnessSlider);
            panel.add(Box.createVerticalStrut(8));

            panel.add(new JLabel("Custom Brightness (type 0\u2013100 and press Apply):"));
            JPanel customBrightPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
            JTextField customBrightField = new JTextField(7);
            JButton applyBrightBtn = new JButton("Apply");
            applyBrightBtn.addActionListener(e -> {
                String input = customBrightField.getText().trim();
                if (input.isEmpty()) {
                    JOptionPane.showMessageDialog(editFrame,
                        "Please enter a brightness value.", "Input Required", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                try {
                    int value = Integer.parseInt(input);
                    light.setBrightness(value);
                    brightnessSlider.setValue(value);
                    detailsArea.setText(light.getDetails());
                    writeToFile(light);
                    updateStatusBar(light.getName() + " brightness set to " + value + "%");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(editFrame,
                        "\"" + input + "\" is not a valid number.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(editFrame,
                        ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
                }
                customBrightField.setText("");
            });
            customBrightPanel.add(customBrightField);
            customBrightPanel.add(applyBrightBtn);
            panel.add(customBrightPanel);
            panel.add(Box.createVerticalStrut(10));
        }

        if (device instanceof SmartColoredLight coloredLight) {
            JLabel colorLabel = new JLabel("Current Color: " + coloredLight.getColor());
            JButton colorButton = new JButton("Choose Color\u2026");
            colorButton.addActionListener(e -> {
                Color chosen = JColorChooser.showDialog(editFrame, "Choose Light Color", Color.WHITE);
                if (chosen != null) {
                    try {
                        String hex = String.format("#%02X%02X%02X",
                            chosen.getRed(), chosen.getGreen(), chosen.getBlue());
                        coloredLight.setColor(hex);
                        colorLabel.setText("Current Color: " + hex);
                        detailsArea.setText(coloredLight.getDetails());
                        writeToFile(coloredLight);
                        updateStatusBar(coloredLight.getName() + " color: " + hex);
                    } catch (IllegalArgumentException ex) {
                        JOptionPane.showMessageDialog(editFrame,
                            ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
                    }
                }
            });
            panel.add(colorLabel);
            panel.add(colorButton);
            panel.add(Box.createVerticalStrut(10));
        }

        if (device instanceof SmartAirConditioner ac) {
            panel.add(new JLabel("Temperature (spinner, 16\u201330\u00b0C):"));
            JSpinner tempSpinner = new JSpinner(new SpinnerNumberModel(
                ac.getTemperature(),
                SmartAirConditioner.MIN_TEMPERATURE,
                SmartAirConditioner.MAX_TEMPERATURE, 1));
            tempSpinner.addChangeListener(e -> {
                try {
                    ac.setTemperature((int) tempSpinner.getValue());
                    detailsArea.setText(ac.getDetails());
                    writeToFile(ac);
                    updateStatusBar(ac.getName() + " temperature: " + tempSpinner.getValue() + "\u00b0C");
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(editFrame,
                        ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
                }
            });
            panel.add(tempSpinner);
            panel.add(Box.createVerticalStrut(8));

            panel.add(new JLabel("Custom Temperature (type 16\u201330 and press Apply):"));
            JPanel customTempPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
            JTextField customTempField = new JTextField(7);
            JButton applyTempBtn = new JButton("Apply");
            applyTempBtn.addActionListener(e -> {
                String input = customTempField.getText().trim();
                if (input.isEmpty()) {
                    JOptionPane.showMessageDialog(editFrame,
                        "Please enter a temperature value.", "Input Required", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                try {
                    int value = Integer.parseInt(input);
                    ac.setTemperature(value);
                    tempSpinner.setValue(value);
                    detailsArea.setText(ac.getDetails());
                    writeToFile(ac);
                    updateStatusBar(ac.getName() + " temperature set to " + value + "\u00b0C");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(editFrame,
                        "\"" + input + "\" is not a valid number.",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(editFrame,
                        ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
                }
                customTempField.setText("");
            });
            customTempPanel.add(customTempField);
            customTempPanel.add(applyTempBtn);
            panel.add(customTempPanel);
            panel.add(Box.createVerticalStrut(10));
        }

        if (device instanceof SmartCooler cooler) {
            panel.add(new JLabel("Fan Speed (1\u20135):"));
            JSlider fanSlider = new JSlider(
                SmartCooler.MIN_FAN_SPEED, SmartCooler.MAX_FAN_SPEED, cooler.getFanSpeed());
            fanSlider.setMajorTickSpacing(1);
            fanSlider.setPaintTicks(true);
            fanSlider.setPaintLabels(true);
            fanSlider.addChangeListener(e -> {
                try {
                    cooler.setFanSpeed(fanSlider.getValue());
                    detailsArea.setText(cooler.getDetails());
                    writeToFile(cooler);
                    updateStatusBar(cooler.getName() + " fan speed: " + fanSlider.getValue());
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(editFrame,
                        ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
                }
            });
            panel.add(fanSlider);
            panel.add(Box.createVerticalStrut(10));
        }

        editFrame.add(new JScrollPane(panel), BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> editFrame.dispose());
        editFrame.add(closeButton, BorderLayout.SOUTH);

        editFrame.setVisible(true);
    }

    public void writeToFile(SmartDevice device) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("devices.txt", true))) {
            writer.write(device.getDetails());
            writer.newLine();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Failed to save device state:\n" + e.getMessage(),
                "File Write Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveAllDeviceStatus() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("devices.txt", true))) {
            writer.write("=== Status Snapshot ===");
            writer.newLine();
            for (Room room : buildAllRooms()) {
                writer.write("Room: " + room.getName());
                writer.newLine();
                for (SmartDevice device : room.getDevices()) {
                    writer.write(device.getDetails());
                    writer.newLine();
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                "Failed to save snapshot:\n" + ex.getMessage(),
                "File Write Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportLog(JFrame parent) {
        File src = new File("devices.txt");
        if (!src.exists()) {
            JOptionPane.showMessageDialog(parent,
                "No log file found yet.\nEdit a device first to generate the log.",
                "No Data Available", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Export Log");
        chooser.setSelectedFile(new File("smart_home_export.txt"));
        if (chooser.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
            File dest = chooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(src));
                 BufferedWriter writer = new BufferedWriter(new FileWriter(dest))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    writer.write(line);
                    writer.newLine();
                }
                JOptionPane.showMessageDialog(parent,
                    "Log exported to:\n" + dest.getAbsolutePath(),
                    "Export Successful", JOptionPane.INFORMATION_MESSAGE);
                updateStatusBar("Log exported to: " + dest.getName());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(parent,
                    "Export failed:\n" + ex.getMessage(),
                    "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void showAllStatus() {
        JFrame statusFrame = new JFrame("All Device Status");
        statusFrame.setSize(800, 600);
        statusFrame.setLocationRelativeTo(null);

        JTextArea statusArea = new JTextArea();
        statusArea.setEditable(false);
        statusArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        File logFile = new File("devices.txt");
        if (!logFile.exists()) {
            statusArea.setText("No device state log found.\n"
                + "Edit a device and toggle power/settings to generate the log.");
        } else {
            try (BufferedReader reader = new BufferedReader(new FileReader(logFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    statusArea.append(line + "\n");
                }
            } catch (FileNotFoundException ex) {
                statusArea.setText("Log file not found:\n" + ex.getMessage());
            } catch (IOException ex) {
                statusArea.setText("Error reading log file:\n" + ex.getMessage());
                JOptionPane.showMessageDialog(statusFrame,
                    "Could not read device log:\n" + ex.getMessage(),
                    "Read Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        statusFrame.add(new JScrollPane(statusArea), BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> statusFrame.dispose());
        statusFrame.add(closeButton, BorderLayout.SOUTH);

        statusFrame.setVisible(true);
        updateStatusBar("Showing all device statuses from log.");
    }
}
