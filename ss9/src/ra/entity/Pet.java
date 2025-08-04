package ra.entity;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public abstract class Pet {
    private static Set<String> existingIds = new HashSet<>();

    private String petId;
    private String name;
    private int age;

    public Pet() {
    }

    public Pet(String petId, String name, int age) {
        setPetId(petId);
        setName(name);
        setAge(age);
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        if (petId == null || !petId.matches("^[CD]\\d{3}$")) {
            System.out.println("Mã thú cưng không hợp lệ (phải bắt đầu bằng C hoặc D, theo sau 3 số).");
            this.petId = null;
            return;
        }
        if (existingIds.contains(petId)) {
            System.out.println("Mã thú cưng bị trùng. Vui lòng nhập mã khác.");
            this.petId = null;
            return;
        }
        if (this.petId != null) {
            existingIds.remove(this.petId);
        }
        this.petId = petId;
        existingIds.add(petId);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.length() < 20 || name.length() > 50) {
            System.out.println("Tên thú cưng phải từ 20 đến 50 ký tự.");
            this.name = null;
        } else {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("Tuổi phải lớn hơn 0.");
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    public void inputData(Scanner scanner) {
        while (true) {
            System.out.print("Nhập mã thú cưng (C hoặc D + 3 số, ví dụ C001): ");
            String id = scanner.nextLine().trim();
            setPetId(id);
            if (petId != null) break;
        }

        while (true) {
            System.out.print("Nhập tên thú cưng (20-50 ký tự): ");
            String n = scanner.nextLine().trim();
            setName(n);
            if (name != null) break;
        }

        while (true) {
            System.out.print("Nhập tuổi (>0): ");
            try {
                int a = Integer.parseInt(scanner.nextLine().trim());
                setAge(a);
                if (age > 0) break;
            } catch (NumberFormatException e) {
                System.out.println("Tuổi phải là số nguyên.");
            }
        }
    }

    public void displayData() {
        System.out.printf("Mã thú cưng: %s | Tên: %s | Tuổi: %d\n", petId, name, age);
    }

    public abstract void speak();
}
