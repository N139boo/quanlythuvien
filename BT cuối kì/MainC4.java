import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class MainC4 {
    static final String FILE_NAME = "SACH.TXT";

    static void ghiFile(ArrayList<SachC2> ds) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (SachC2 s : ds) {
                bw.write(s.toString());
                bw.newLine();
            }
        }
    }

    static void docFile() throws IOException {
        File f = new File(FILE_NAME);
        if (!f.exists()) {
            System.out.println("Chua co file SACH.TXT");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            int dong = 0;
            while ((line = br.readLine()) != null) {
                dong++;
                if (line.trim().isEmpty()) continue;
                System.out.println("Dong " + dong + ": " + line);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SachC2> ds = new ArrayList<>();
        ds.add(new SachGiaoKhoa("SGK1", "Toan 12", 20000, 3, true));
        ds.add(new SachThamKhao("STK1", "Java OOP", 100000, 1, 0.1));

        while (true) {
            System.out.println("\n1.Xem DS  2.Ghi SACH.TXT  3.Doc SACH.TXT  0.Thoat");
            System.out.print("Chon: ");
            String c = sc.nextLine().trim();
            try {
                if (c.equals("1")) {
                    for (SachC2 s : ds) System.out.println(s);
                } else if (c.equals("2")) {
                    ghiFile(ds);
                    System.out.println("Da ghi SACH.TXT");
                } else if (c.equals("3")) {
                    docFile();
                } else if (c.equals("0")) {
                    break;
                }
            } catch (Exception e) {
                System.out.println("Loi file: " + e.getMessage());
            }
        }
    }
}