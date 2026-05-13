import java.io.*;
import java.util.*;

public class Directory {
    private ArrayList<Monkey> allMonkeys = new ArrayList<Monkey>();
    private ArrayList<BaseEnclosure> allEnclosures = new ArrayList<BaseEnclosure>();
    private String dataFile = "zoo_data.txt";
    
    // Getters for ZooDirectory
    public ArrayList<Monkey> getAllMonkeys() { return allMonkeys; }
    public ArrayList<BaseEnclosure> getAllEnclosures() { return allEnclosures; }
    
    public void load() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(dataFile));
            String line;
            
            int enclosureCount = Integer.parseInt(br.readLine());
            for (int i = 0; i < enclosureCount; i++) {
                line = br.readLine();
                String[] parts = line.split(";");
                int number = Integer.parseInt(parts[0]);
                double volume = Double.parseDouble(parts[1]);
                boolean hasPool = Boolean.parseBoolean(parts[2]);
                
                if (hasPool) {
                    double poolVolume = Double.parseDouble(parts[3]);
                    allEnclosures.add(new PoolEnclosure(number, volume, poolVolume));
                } else {
                    allEnclosures.add(new NoPoolEnclosure(number, volume));
                }
            }
            
            int monkeyCount = Integer.parseInt(br.readLine());
            for (int i = 0; i < monkeyCount; i++) {
                line = br.readLine();
                String[] parts = line.split(";");
                String name = parts[0];
                double height = Double.parseDouble(parts[1]);
                double weight = Double.parseDouble(parts[2]);
                String family = parts[3];
                String genus = parts[4];
                boolean hasTail = Boolean.parseBoolean(parts[5]);
                boolean isAggressive = Boolean.parseBoolean(parts[6]);
                int enclosureNumber = Integer.parseInt(parts[7]);
                boolean feature = Boolean.parseBoolean(parts[8]);
                
                Monkey m = null;
                if (family.equals("shirokonosye")) {
                    m = new ShirokonosyeMonkey(name, height, weight, genus, hasTail, isAggressive, enclosureNumber, feature);
                } else if (family.equals("uzkonosye")) {
                    m = new UzkonosyeMonkey(name, height, weight, genus, hasTail, isAggressive, enclosureNumber, feature);
                } else {
                    m = new ChelovekoobraznyeMonkey(name, height, weight, genus, hasTail, isAggressive, enclosureNumber, feature);
                }
                
                allMonkeys.add(m);
                
                for (int j = 0; j < allEnclosures.size(); j++) {
                    if (allEnclosures.get(j).getNumber() == enclosureNumber) {
                        allEnclosures.get(j).addMonkey(m);
                        break;
                    }
                }
            }
            br.close();
            System.out.println("Data loaded from file.");
        } catch (IOException e) {
            System.out.println("File not found. Creating new directory.");
        }
    }
    
    public void save() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(dataFile));
            
            bw.write(allEnclosures.size() + "\n");
            for (int i = 0; i < allEnclosures.size(); i++) {
                BaseEnclosure e = allEnclosures.get(i);
                bw.write(e.getNumber() + ";" + e.getVolume() + ";" + e.hasPool() + ";");
                if (e.hasPool()) {
                    PoolEnclosure pe = (PoolEnclosure) e;
                    bw.write(pe.getPoolVolume() + "\n");
                } else {
                    bw.write("0\n");
                }
            }
            
            bw.write(allMonkeys.size() + "\n");
            for (int i = 0; i < allMonkeys.size(); i++) {
                Monkey m = allMonkeys.get(i);
                String feature = "false";
                if (m instanceof ShirokonosyeMonkey) {
                    feature = String.valueOf(((ShirokonosyeMonkey)m).hasGraspingTail());
                } else if (m instanceof UzkonosyeMonkey) {
                    feature = String.valueOf(((UzkonosyeMonkey)m).likesToSwim());
                } else if (m instanceof ChelovekoobraznyeMonkey) {
                    feature = String.valueOf(((ChelovekoobraznyeMonkey)m).needsLargeSpace());
                }
                bw.write(m.getName() + ";" + m.getHeight() + ";" + m.getWeight() + ";" +
                        m.getFamily() + ";" + m.getGenus() + ";" + m.hasTail() + ";" +
                        m.isAggressive() + ";" + m.getEnclosureNumber() + ";" + feature + "\n");
            }
            
            bw.close();
            System.out.println("Data saved to file.");
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }
    
    public void addMonkey(Monkey m, int enclosureNumber) {
        for (int i = 0; i < allEnclosures.size(); i++) {
            if (allEnclosures.get(i).getNumber() == enclosureNumber) {
                allEnclosures.get(i).addMonkey(m);
                allMonkeys.add(m);
                System.out.println("Monkey " + m.getName() + " added to enclosure #" + enclosureNumber);
                return;
            }
        }
        System.out.println("Enclosure not found!");
    }
    
    public void sendMonkey(String name) {
        for (int i = 0; i < allMonkeys.size(); i++) {
            if (allMonkeys.get(i).getName().equals(name)) {
                Monkey m = allMonkeys.get(i);
                for (int j = 0; j < allEnclosures.size(); j++) {
                    if (allEnclosures.get(j).getNumber() == m.getEnclosureNumber()) {
                        allEnclosures.get(j).removeMonkey(m);
                        break;
                    }
                }
                allMonkeys.remove(i);
                System.out.println("Monkey " + name + " sent away.");
                return;
            }
        }
        System.out.println("Monkey not found!");
    }
    
    public void moveMonkey(String name, int newEnclosureNumber) {
        Monkey target = null;
        for (int i = 0; i < allMonkeys.size(); i++) {
            if (allMonkeys.get(i).getName().equals(name)) {
                target = allMonkeys.get(i);
                break;
            }
        }
        
        if (target == null) {
            System.out.println("Monkey not found!");
            return;
        }
        
        for (int i = 0; i < allEnclosures.size(); i++) {
            if (allEnclosures.get(i).getNumber() == target.getEnclosureNumber()) {
                allEnclosures.get(i).removeMonkey(target);
                break;
            }
        }
        
        for (int i = 0; i < allEnclosures.size(); i++) {
            if (allEnclosures.get(i).getNumber() == newEnclosureNumber) {
                allEnclosures.get(i).addMonkey(target);
                System.out.println("Monkey " + name + " moved to enclosure #" + newEnclosureNumber);
                return;
            }
        }
        System.out.println("New enclosure not found!");
    }
    
    public void showAllMonkeys(String sortBy) {
        ArrayList<Monkey> copy = new ArrayList<Monkey>();
        for (int i = 0; i < allMonkeys.size(); i++) {
            copy.add(allMonkeys.get(i));
        }
        
        if (sortBy.equals("name")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getName().compareTo(copy.get(j).getName()) > 0) {
                        Monkey temp = copy.get(i);
                        copy.set(i, copy.get(j));
                        copy.set(j, temp);
                    }
                }
            }
        } else if (sortBy.equals("height")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getHeight() > copy.get(j).getHeight()) {
                        Monkey temp = copy.get(i);
                        copy.set(i, copy.get(j));
                        copy.set(j, temp);
                    }
                }
            }
        } else if (sortBy.equals("weight")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getWeight() > copy.get(j).getWeight()) {
                        Monkey temp = copy.get(i);
                        copy.set(i, copy.get(j));
                        copy.set(j, temp);
                    }
                }
            }
        } else if (sortBy.equals("genus")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getGenus().compareTo(copy.get(j).getGenus()) > 0) {
                        Monkey temp = copy.get(i);
                        copy.set(i, copy.get(j));
                        copy.set(j, temp);
                    }
                }
            }
        } else if (sortBy.equals("tail")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).hasTail() != copy.get(j).hasTail()) {
                        if (copy.get(i).hasTail() == false && copy.get(j).hasTail() == true) {
                            Monkey temp = copy.get(i);
                            copy.set(i, copy.get(j));
                            copy.set(j, temp);
                        }
                    }
                }
            }
        } else if (sortBy.equals("aggressive")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).isAggressive() != copy.get(j).isAggressive()) {
                        if (copy.get(i).isAggressive() == false && copy.get(j).isAggressive() == true) {
                            Monkey temp = copy.get(i);
                            copy.set(i, copy.get(j));
                            copy.set(j, temp);
                        }
                    }
                }
            }
        } else if (sortBy.equals("enclosure")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getEnclosureNumber() > copy.get(j).getEnclosureNumber()) {
                        Monkey temp = copy.get(i);
                        copy.set(i, copy.get(j));
                        copy.set(j, temp);
                    }
                }
            }
        }
        
        System.out.println("\n--- All Monkeys (sorted by " + sortBy + ") ---");
        for (int i = 0; i < copy.size(); i++) {
            copy.get(i).print();
        }
    }
    
    public void showAllEnclosures(String sortBy) {
        ArrayList<BaseEnclosure> copy = new ArrayList<BaseEnclosure>();
        for (int i = 0; i < allEnclosures.size(); i++) {
            copy.add(allEnclosures.get(i));
        }
        
        if (sortBy.equals("volume")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getVolume() > copy.get(j).getVolume()) {
                        BaseEnclosure temp = copy.get(i);
                        copy.set(i, copy.get(j));
                        copy.set(j, temp);
                    }
                }
            }
        } else if (sortBy.equals("pool")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).hasPool() != copy.get(j).hasPool()) {
                        if (copy.get(i).hasPool() == false && copy.get(j).hasPool() == true) {
                            BaseEnclosure temp = copy.get(i);
                            copy.set(i, copy.get(j));
                            copy.set(j, temp);
                        }
                    }
                }
            }
        } else if (sortBy.equals("count")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getMonkeyCount() > copy.get(j).getMonkeyCount()) {
                        BaseEnclosure temp = copy.get(i);
                        copy.set(i, copy.get(j));
                        copy.set(j, temp);
                    }
                }
            }
        } else if (sortBy.equals("aggressive")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getAggressiveCount() > copy.get(j).getAggressiveCount()) {
                        BaseEnclosure temp = copy.get(i);
                        copy.set(i, copy.get(j));
                        copy.set(j, temp);
                    }
                }
            }
        }
        
        System.out.println("\n--- All Enclosures (sorted by " + sortBy + ") ---");
        for (int i = 0; i < copy.size(); i++) {
            copy.get(i).print();
        }
    }
    
    public void showNarrowNosedWithoutPool() {
        System.out.println("\n--- Narrow-nosed monkeys in enclosures without pool ---");
        for (int i = 0; i < allEnclosures.size(); i++) {
            BaseEnclosure e = allEnclosures.get(i);
            if (e.hasPool() == false) {
                ArrayList<Monkey> monkeysList = e.getMonkeys();
                for (int j = 0; j < monkeysList.size(); j++) {
                    Monkey m = monkeysList.get(j);
                    if (m.getFamily().equals("uzkonosye")) {
                        m.print();
                    }
                }
            }
        }
    }
    
    public void showGreatApesByVolume() {
        System.out.println("\n--- Great apes (sorted by volume per monkey) ---");
        ArrayList<Monkey> greatApes = new ArrayList<Monkey>();
        for (int i = 0; i < allMonkeys.size(); i++) {
            if (allMonkeys.get(i).getFamily().equals("chelovekoobraznye")) {
                greatApes.add(allMonkeys.get(i));
            }
        }
        
        for (int i = 0; i < greatApes.size() - 1; i++) {
            for (int j = i + 1; j < greatApes.size(); j++) {
                double volA = 0;
                double volB = 0;
                
                for (int k = 0; k < allEnclosures.size(); k++) {
                    if (allEnclosures.get(k).getNumber() == greatApes.get(i).getEnclosureNumber()) {
                        volA = allEnclosures.get(k).getVolume() / allEnclosures.get(k).getMonkeyCount();
                    }
                    if (allEnclosures.get(k).getNumber() == greatApes.get(j).getEnclosureNumber()) {
                        volB = allEnclosures.get(k).getVolume() / allEnclosures.get(k).getMonkeyCount();
                    }
                }
                
                if (volA > volB) {
                    Monkey temp = greatApes.get(i);
                    greatApes.set(i, greatApes.get(j));
                    greatApes.set(j, temp);
                }
            }
        }
        
        for (int i = 0; i < greatApes.size(); i++) {
            Monkey m = greatApes.get(i);
            double volumePerMonkey = 0;
            for (int k = 0; k < allEnclosures.size(); k++) {
                if (allEnclosures.get(k).getNumber() == m.getEnclosureNumber()) {
                    volumePerMonkey = allEnclosures.get(k).getVolume() / allEnclosures.get(k).getMonkeyCount();
                    break;
                }
            }
            System.out.print(m.getName() + " (enclosure #" + m.getEnclosureNumber() +
                           ", volume per monkey: " + volumePerMonkey + ") -> ");
            m.print();
        }
    }
}