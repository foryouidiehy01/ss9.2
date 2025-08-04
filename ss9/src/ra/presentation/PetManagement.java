package ra.presentation;

import ra.entity.Pet;
import ra.entity.Dog;
import ra.entity.Cat;

import java.util.ArrayList;
import java.util.Scanner;

public class PetManagement {
    private static ArrayList<Pet> petList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt("Lựa chọn của bạn: ");
            switch (choice) {
                case 1:
                    displayAllPets();
                    break;
                case 2:
                    addPet();
                    break;
                case 3:
                    callPetSpeak();
                    break;
                case 4:
                    deletePet();
                    break;
                case 5:
                    searchPetByName();
                    break;
                case 6:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 6);
    }

    private static void showMenu() {
        System.out.println("\n*********************QUẢN LÝ THÚ CƯNG********************");
        System.out.println("1. Hiển thị danh sách thú cưng");
        System.out.println("2. Thêm thú cưng");
        System.out.println("3. Gọi tiếng kêu");
        System.out.println("4. Xóa thú cưng");
        System.out.println("5. Tìm thú cưng theo tên");
        System.out.println("6. Thoát");
    }

    private static int readInt(String prompt) {
        int result;
        while (true) {
            System.out.print(prompt);
            try {
                result = Integer.parseInt(scanner.nextLine());
                return result;
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ.");
            }
        }
    }

    private static void displayAllPets() {
        if (petList.isEmpty()) {
            System.out.println("Danh sách thú cưng trống.");
            return;
        }
        System.out.println("\nDanh sách thú cưng:");
        for (Pet p : petList) {
            p.displayData();
        }
    }

    private static void addPet() {
        System.out.println("Chọn loại thú cưng muốn thêm:");
        System.out.println("1. Chó");
        System.out.println("2. Mèo");
        int choice = readInt("Lựa chọn: ");
        Pet pet = null;
        if (choice == 1) {
            pet = new Dog();
        } else if (choice == 2) {
            pet = new Cat();
        } else {
            System.out.println("Lựa chọn không hợp lệ.");
            return;
        }
        pet.inputData(scanner);
        petList.add(pet);
        System.out.println("Thêm thú cưng thành công.");
    }

    private static void callPetSpeak() {
        if (petList.isEmpty()) {
            System.out.println("Danh sách thú cưng trống.");
            return;
        }
        System.out.print("Nhập mã thú cưng để gọi tiếng kêu: ");
        String id = scanner.nextLine().trim();
        Pet pet = findPetById(id);
        if (pet == null) {
            System.out.println("Không tìm thấy thú cưng với mã: " + id);
        } else {
            System.out.print("Tiếng kêu của thú cưng " + pet.getName() + ": ");
            pet.speak();
        }
    }

    private static void deletePet() {
        if (petList.isEmpty()) {
            System.out.println("Danh sách thú cưng trống.");
            return;
        }
        System.out.print("Nhập mã thú cưng cần xóa: ");
        String id = scanner.nextLine().trim();
        Pet pet = findPetById(id);
        if (pet == null) {
            System.out.println("Không tìm thấy thú cưng với mã: " + id);
        } else {
            petList.remove(pet);
            System.out.println("Xóa thú cưng thành công.");
        }
    }

    private static void searchPetByName() {
        if (petList.isEmpty()) {
            System.out.println("Danh sách thú cưng trống.");
            return;
        }
        System.out.print("Nhập tên thú cưng cần tìm: ");
        String name = scanner.nextLine().toLowerCase();
        ArrayList<Pet> found = new ArrayList<>();
        for (Pet p : petList) {
            if (p.getName().toLowerCase().contains(name)) {
                found.add(p);
            }
        }
        if (found.isEmpty()) {
            System.out.println("Không tìm thấy thú cưng nào với tên: " + name);
        } else {
            System.out.println("Tìm thấy " + found.size() + " thú cưng:");
            for (Pet p : found) {
                p.displayData();
            }
        }
    }

    private static Pet findPetById(String id) {
        for (Pet p : petList) {
            if (p.getPetId() != null && p.getPetId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }
}
