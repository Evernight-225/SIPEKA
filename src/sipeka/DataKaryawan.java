/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sipeka;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;


public class DataKaryawan {
    static final ArrayList<String[]> Karyawan = new ArrayList<>();
    static String IDkar, TglExpire, errGagalcsv;
    private static final String CSV = "karyawan.csv";

    public static void cetakCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV))) {
            pw.println("nama,id,posisi,shift,tipe,masa_berlaku");
            for (String[] k : Karyawan) {
                pw.println(String.join(", ", k));
            }
        } 
        catch (IOException e) {
              errGagalcsv = "Gagal menyimpan CSV: " + e.getMessage();
        }
    }
    
    public static void loadCSV() {
        errGagalcsv = null;
        Karyawan.clear();

        File f = new File(CSV);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String header = br.readLine(); // lewati header
            if (header == null) return;

            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                Karyawan.add(line.split(",", -1));
                }
              }
            } 
        
        catch (IOException e) {
            errGagalcsv = "Gagal memuat CSV: " + e.getMessage();
        }
    }
    
    public static String[] cekKaryawan(String namakaryawan, String posisi, String shift, String tipe) {
    if (namakaryawan == null || posisi == null || shift == null || tipe == null) {
        return null;
    }

    for (String[] CekKar : Karyawan) {
        if (CekKar == null || CekKar.length < 5) {
            continue;
        }

        boolean namaSama = CekKar[0] != null && CekKar[0].equalsIgnoreCase(namakaryawan);
        if (!namaSama) {
            continue;
        }

        boolean posisiSama = CekKar[2] != null && CekKar[2].equalsIgnoreCase(posisi);
        if (!posisiSama) {
            continue;
        }

        boolean shiftSama = CekKar[3] != null && CekKar[3].equalsIgnoreCase(shift);
        if (!shiftSama) {
            continue;
        }

        boolean tipeSama = CekKar[4] != null && CekKar[4].equalsIgnoreCase(tipe);
        if (tipeSama) {
            //return CekKar;
            IDkar = CekKar[1];
            TglExpire = CekKar[5];
            return CekKar;
        }
    }
    return null;
    }
    
    public static ArrayList<String[]> cariKaryawan(String mode, String key) {
        ArrayList<String[]> hasil = new ArrayList<>();
        key = key.toLowerCase();
        if (key.isEmpty()) return hasil;

        if (mode.equals("nama") && key.length() >= 3) {
            for (String[] r : Karyawan)
                if (r[0].toLowerCase().contains(key)) hasil.add(r);
            } 
            else if (mode.equals("id")) {
                for (String[] r : Karyawan)
                    if (r[1].trim().equals(key.trim())) hasil.add(r);
                    } 
                    else if (mode.equals("index")) {
             int i = Integer.parseInt(key);
            if (i >= 0 && i < Karyawan.size()) hasil.add(Karyawan.get(i));
        }
        return hasil;
    }
    
    public static String[] getKaryawan(int index) {
        synchronized (Karyawan) {
            if (index < 0 || index >= Karyawan.size() || Karyawan.get(index) == null) {
                return null;
            }
            return Arrays.copyOfRange(Karyawan.get(index), 0, 6);
        }
    }
}

