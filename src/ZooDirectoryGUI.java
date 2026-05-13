import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.PrintStream;

public class ZooDirectoryGUI extends JFrame {
    private Directory dir;
    private JTextArea textArea;
    private JTextField inputField;
    private JPanel mainPanel;
    private JPanel menuPanel;
    private JPanel outputPanel;
    private String currentAction = "";
    
    public ZooDirectoryGUI() {
        dir = new Directory();
        dir.load();
        
        initTestData();
        initUI();
    }
    
    private void initTestData() {
        if (dir.getAllEnclosures().isEmpty()) {
            dir.getAllEnclosures().add(new PoolEnclosure(1, 100, 30));
            dir.getAllEnclosures().add(new NoPoolEnclosure(2, 50));
            dir.getAllEnclosures().add(new PoolEnclosure(3, 200, 80));
        }
        
        if (dir.getAllMonkeys().isEmpty()) {
            dir.addMonkey(new UzkonosyeMonkey("Babun", 1.2, 45, "makaki", true, true, 1, true), 1);
            dir.addMonkey(new ChelovekoobraznyeMonkey("Gorilla", 1.8, 180, "gorilly", false, true, 3, true), 3);
            dir.addMonkey(new ChelovekoobraznyeMonkey("Chimpanzee", 1.5, 70, "chimpanzee", false, false, 2, true), 2);
            dir.addMonkey(new ShirokonosyeMonkey("Marmoset", 0.3, 0.5, "marmosets", true, false, 2, true), 2);
            dir.addMonkey(new UzkonosyeMonkey("Guenon", 0.6, 8, "guenons", true, true, 2, true), 2);
        }
    }
    
    private void initUI() {
        setTitle("ZOO DIRECTORY");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        mainPanel = new JPanel(new BorderLayout());
        
        // Menu panel - knopki v stolbik
        menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton btnMonkeys = new JButton("1. Show all monkeys");
        JButton btnEnclosures = new JButton("2. Show all enclosures");
        JButton btnNarrow = new JButton("3. Narrow-nosed monkeys without pool");
        JButton btnGreat = new JButton("4. Great apes by volume");
        JButton btnAdd = new JButton("5. Add new monkey");
        JButton btnSend = new JButton("6. Send monkey away");
        JButton btnMove = new JButton("7. Move monkey");
        JButton btnSave = new JButton("8. Save and exit");
        
        // Odinakovyy razmer dlya vseh knopok
        Dimension buttonSize = new Dimension(300, 35);
        btnMonkeys.setMaximumSize(buttonSize);
        btnEnclosures.setMaximumSize(buttonSize);
        btnNarrow.setMaximumSize(buttonSize);
        btnGreat.setMaximumSize(buttonSize);
        btnAdd.setMaximumSize(buttonSize);
        btnSend.setMaximumSize(buttonSize);
        btnMove.setMaximumSize(buttonSize);
        btnSave.setMaximumSize(buttonSize);
        
        btnMonkeys.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEnclosures.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnNarrow.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnGreat.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAdd.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSend.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnMove.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSave.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        menuPanel.add(Box.createVerticalGlue());
        menuPanel.add(btnMonkeys);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnEnclosures);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnNarrow);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnGreat);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnAdd);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnSend);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnMove);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnSave);
        menuPanel.add(Box.createVerticalGlue());
        
        // Output panel
        outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        // Input panel for add/send/move
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputField = new JTextField(20);
        JButton btnSendInput = new JButton("OK");
        
        inputPanel.add(new JLabel("Input: "));
        inputPanel.add(inputField);
        inputPanel.add(btnSendInput);
        inputPanel.setVisible(false);
        
        outputPanel.add(scrollPane, BorderLayout.CENTER);
        outputPanel.add(inputPanel, BorderLayout.SOUTH);
        
        mainPanel.add(menuPanel, BorderLayout.WEST);
        mainPanel.add(outputPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        
        // Knopka 1 - Show all monkeys
        btnMonkeys.addActionListener(e -> {
            textArea.setText("");
            String sort = JOptionPane.showInputDialog(this, "Sort by (name/height/weight/genus/tail/aggressive/enclosure):");
            if (sort != null) {
                PrintStream ps = new PrintStream(new TextAreaOutputStream(textArea));
                PrintStream old = System.out;
                System.setOut(ps);
                dir.showAllMonkeys(sort);
                System.setOut(old);
            }
        });
        
        // Knopka 2 - Show all enclosures
        btnEnclosures.addActionListener(e -> {
            textArea.setText("");
            String sort = JOptionPane.showInputDialog(this, "Sort by (volume/pool/count/aggressive):");
            if (sort != null) {
                PrintStream ps = new PrintStream(new TextAreaOutputStream(textArea));
                PrintStream old = System.out;
                System.setOut(ps);
                dir.showAllEnclosures(sort);
                System.setOut(old);
            }
        });
        
        // Knopka 3 - Narrow-nosed without pool
        btnNarrow.addActionListener(e -> {
            textArea.setText("");
            PrintStream ps = new PrintStream(new TextAreaOutputStream(textArea));
            PrintStream old = System.out;
            System.setOut(ps);
            dir.showNarrowNosedWithoutPool();
            System.setOut(old);
        });
        
        // Knopka 4 - Great apes by volume
        btnGreat.addActionListener(e -> {
            textArea.setText("");
            PrintStream ps = new PrintStream(new TextAreaOutputStream(textArea));
            PrintStream old = System.out;
            System.setOut(ps);
            dir.showGreatApesByVolume();
            System.setOut(old);
        });
        
        // Knopka 5 - Add monkey (s dialogom)
        btnAdd.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Name:");
            if (name == null) return;
            String heightStr = JOptionPane.showInputDialog(this, "Height:");
            if (heightStr == null) return;
            String weightStr = JOptionPane.showInputDialog(this, "Weight:");
            if (weightStr == null) return;
            String family = JOptionPane.showInputDialog(this, "Family (shirokonosye/uzkonosye/chelovekoobraznye):");
            if (family == null) return;
            String genus = JOptionPane.showInputDialog(this, "Genus:");
            if (genus == null) return;
            String tailStr = JOptionPane.showInputDialog(this, "Has tail? (true/false):");
            if (tailStr == null) return;
            String aggressiveStr = JOptionPane.showInputDialog(this, "Is aggressive? (true/false):");
            if (aggressiveStr == null) return;
            String encStr = JOptionPane.showInputDialog(this, "Enclosure number:");
            if (encStr == null) return;
            
            try {
                double height = Double.parseDouble(heightStr);
                double weight = Double.parseDouble(weightStr);
                boolean hasTail = Boolean.parseBoolean(tailStr);
                boolean isAggressive = Boolean.parseBoolean(aggressiveStr);
                int encNum = Integer.parseInt(encStr);
                
                Monkey newMonkey = null;
                if (family.equals("shirokonosye")) {
                    String featureStr = JOptionPane.showInputDialog(this, "Has grasping tail? (true/false):");
                    boolean feature = Boolean.parseBoolean(featureStr);
                    newMonkey = new ShirokonosyeMonkey(name, height, weight, genus, hasTail, isAggressive, encNum, feature);
                } else if (family.equals("uzkonosye")) {
                    String featureStr = JOptionPane.showInputDialog(this, "Likes to swim? (true/false):");
                    boolean feature = Boolean.parseBoolean(featureStr);
                    newMonkey = new UzkonosyeMonkey(name, height, weight, genus, hasTail, isAggressive, encNum, feature);
                } else {
                    String featureStr = JOptionPane.showInputDialog(this, "Needs large space? (true/false):");
                    boolean feature = Boolean.parseBoolean(featureStr);
                    newMonkey = new ChelovekoobraznyeMonkey(name, height, weight, genus, hasTail, isAggressive, encNum, feature);
                }
                
                dir.addMonkey(newMonkey, encNum);
                textArea.setText("Monkey " + name + " added!\n");
            } catch (NumberFormatException ex) {
                textArea.setText("Error: Invalid number format!\n");
            }
        });
        
        // Knopka 6 - Send monkey
        btnSend.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Monkey name to send:");
            if (name != null) {
                dir.sendMonkey(name);
                textArea.setText("Monkey " + name + " sent away.\n");
            }
        });
        
        // Knopka 7 - Move monkey
        btnMove.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Monkey name:");
            if (name == null) return;
            String numStr = JOptionPane.showInputDialog(this, "New enclosure number:");
            if (numStr == null) return;
            try {
                int newNum = Integer.parseInt(numStr);
                dir.moveMonkey(name, newNum);
                textArea.setText("Monkey " + name + " moved to enclosure #" + newNum + "\n");
            } catch (NumberFormatException ex) {
                textArea.setText("Error: Invalid number!\n");
            }
        });
        
        // Knopka 8 - Save and exit
        btnSave.addActionListener(e -> {
            dir.save();
            System.exit(0);
        });
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ZooDirectoryGUI().setVisible(true));
    }
}