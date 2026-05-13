import java.util.*;

public class ZooDirectory {
    private static Scanner scanner = new Scanner(System.in);
    private static Directory dir = new Directory();
    
    public static void main(String[] args) {
        dir.load();
        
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
        
        while (true) {
            System.out.println("\n===== ZOO DIRECTORY =====");
            System.out.println("1. Show all monkeys (with sorting)");
            System.out.println("2. Show all enclosures (with sorting)");
            System.out.println("3. Narrow-nosed monkeys in enclosures without pool");
            System.out.println("4. Great apes (sorted by volume per monkey)");
            System.out.println("5. Add new monkey (receive from another zoo)");
            System.out.println("6. Send monkey away");
            System.out.println("7. Move monkey");
            System.out.println("8. Save and exit");
            System.out.print("Your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            if (choice == 1) {
                System.out.print("Sort by (name/height/weight/genus/tail/aggressive/enclosure): ");
                String sort = scanner.nextLine();
                dir.showAllMonkeys(sort);
            } else if (choice == 2) {
                System.out.print("Sort by (volume/pool/count/aggressive): ");
                String sort = scanner.nextLine();
                dir.showAllEnclosures(sort);
            } else if (choice == 3) {
                dir.showNarrowNosedWithoutPool();
            } else if (choice == 4) {
                dir.showGreatApesByVolume();
            } else if (choice == 5) {
                // Add new monkey
                System.out.print("Name: ");
                String name = scanner.nextLine();
                
                System.out.print("Height: ");
                double height = scanner.nextDouble();
                
                System.out.print("Weight: ");
                double weight = scanner.nextDouble();
                scanner.nextLine();
                
                String family = "";
                boolean familyOk = false;
                while (!familyOk) {
                    System.out.print("Family (shirokonosye/uzkonosye/chelovekoobraznye): ");
                    family = scanner.nextLine();
                    if (family.equals("shirokonosye") || family.equals("uzkonosye") || family.equals("chelovekoobraznye")) {
                        familyOk = true;
                    } else {
                        System.out.println("ERROR! Family must be: shirokonosye, uzkonosye, or chelovekoobraznye");
                    }
                }
                
                System.out.print("Genus: ");
                String genus = scanner.nextLine();
                
                boolean hasTail = false;
                boolean tailOk = false;
                while (!tailOk) {
                    System.out.print("Has tail? (true/false): ");
                    String tailInput = scanner.nextLine();
                    if (tailInput.equals("true")) {
                        hasTail = true;
                        tailOk = true;
                    } else if (tailInput.equals("false")) {
                        hasTail = false;
                        tailOk = true;
                    } else {
                        System.out.println("ERROR! Enter true or false");
                    }
                }
                
                boolean isAggressive = false;
                boolean aggressiveOk = false;
                while (!aggressiveOk) {
                    System.out.print("Is aggressive? (true/false): ");
                    String aggressiveInput = scanner.nextLine();
                    if (aggressiveInput.equals("true")) {
                        isAggressive = true;
                        aggressiveOk = true;
                    } else if (aggressiveInput.equals("false")) {
                        isAggressive = false;
                        aggressiveOk = true;
                    } else {
                        System.out.println("ERROR! Enter true or false");
                    }
                }
                
                int encNum = -1;
                boolean encOk = false;
                while (!encOk) {
                    System.out.print("Enclosure number: ");
                    if (scanner.hasNextInt()) {
                        encNum = scanner.nextInt();
                        scanner.nextLine();
                        
                        boolean enclosureExists = false;
                        for (int i = 0; i < dir.getAllEnclosures().size(); i++) {
                            if (dir.getAllEnclosures().get(i).getNumber() == encNum) {
                                enclosureExists = true;
                                break;
                            }
                        }
                        
                        if (enclosureExists) {
                            encOk = true;
                        } else {
                            System.out.println("ERROR! Enclosure #" + encNum + " does not exist!");
                            System.out.print("Existing enclosures: ");
                            for (int i = 0; i < dir.getAllEnclosures().size(); i++) {
                                System.out.print(dir.getAllEnclosures().get(i).getNumber() + " ");
                            }
                            System.out.println();
                        }
                    } else {
                        System.out.println("ERROR! Please enter a valid number");
                        scanner.next();
                        scanner.nextLine();
                    }
                }
                
                Monkey newMonkey = null;
                
                if (family.equals("shirokonosye")) {
                    boolean feature = false;
                    boolean featureOk = false;
                    while (!featureOk) {
                        System.out.print("Has grasping tail? (true/false): ");
                        String featureInput = scanner.nextLine();
                        if (featureInput.equals("true")) {
                            feature = true;
                            featureOk = true;
                        } else if (featureInput.equals("false")) {
                            feature = false;
                            featureOk = true;
                        } else {
                            System.out.println("ERROR! Enter true or false");
                        }
                    }
                    newMonkey = new ShirokonosyeMonkey(name, height, weight, genus, hasTail, isAggressive, encNum, feature);
                } else if (family.equals("uzkonosye")) {
                    boolean feature = false;
                    boolean featureOk = false;
                    while (!featureOk) {
                        System.out.print("Likes to swim? (true/false): ");
                        String featureInput = scanner.nextLine();
                        if (featureInput.equals("true")) {
                            feature = true;
                            featureOk = true;
                        } else if (featureInput.equals("false")) {
                            feature = false;
                            featureOk = true;
                        } else {
                            System.out.println("ERROR! Enter true or false");
                        }
                    }
                    newMonkey = new UzkonosyeMonkey(name, height, weight, genus, hasTail, isAggressive, encNum, feature);
                } else {
                    boolean feature = false;
                    boolean featureOk = false;
                    while (!featureOk) {
                        System.out.print("Needs large space? (true/false): ");
                        String featureInput = scanner.nextLine();
                        if (featureInput.equals("true")) {
                            feature = true;
                            featureOk = true;
                        } else if (featureInput.equals("false")) {
                            feature = false;
                            featureOk = true;
                        } else {
                            System.out.println("ERROR! Enter true or false");
                        }
                    }
                    newMonkey = new ChelovekoobraznyeMonkey(name, height, weight, genus, hasTail, isAggressive, encNum, feature);
                }
                
                dir.addMonkey(newMonkey, encNum);
            } else if (choice == 6) {
                System.out.print("Monkey name to send: ");
                String name = scanner.nextLine();
                dir.sendMonkey(name);
            } else if (choice == 7) {
                System.out.print("Monkey name: ");
                String name = scanner.nextLine();
                
                int newNum = -1;
                boolean numOk = false;
                while (!numOk) {
                    System.out.print("New enclosure number: ");
                    if (scanner.hasNextInt()) {
                        newNum = scanner.nextInt();
                        scanner.nextLine();
                        
                        boolean enclosureExists = false;
                        for (int i = 0; i < dir.getAllEnclosures().size(); i++) {
                            if (dir.getAllEnclosures().get(i).getNumber() == newNum) {
                                enclosureExists = true;
                                break;
                            }
                        }
                        
                        if (enclosureExists) {
                            numOk = true;
                        } else {
                            System.out.println("ERROR! Enclosure #" + newNum + " does not exist!");
                            System.out.print("Existing enclosures: ");
                            for (int i = 0; i < dir.getAllEnclosures().size(); i++) {
                                System.out.print(dir.getAllEnclosures().get(i).getNumber() + " ");
                            }
                            System.out.println();
                        }
                    } else {
                        System.out.println("ERROR! Please enter a valid number");
                        scanner.next();
                        scanner.nextLine();
                    }
                }
                
                dir.moveMonkey(name, newNum);
            } else if (choice == 8) {
                dir.save();
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }
}