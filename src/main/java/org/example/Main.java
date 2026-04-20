package org.example;

import org.example.model.AstraPay;
import org.example.model.DokuPay;
import org.example.model.Karyawan;
import org.example.model.Manager;
import org.example.model.Payment;
import org.example.util.CurrencyHelper;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int panjang = 10;
        int lebar = 5;
        int nilai = 50;
        if (nilai >= 85) {
            System.out.println("Grade A");
        } else if (nilai >= 70) {
            System.out.println("Grade B");
        } else {
            System.out.println("Grade C");
        }


        for (int i = 10; i > 0 ; i--) {
            System.out.println(i);
        }

        int i = 0;
        int j = 0;
        while (i < 100) {
            i++;
            j += i;
            if (j >= 4000) {
                System.out.println(j);
                break;
            }
        }
        String[] array = {"a", "b", "c", "d"};
        Arrays.sort(array);
        System.out.println("Sorted Array: " + Arrays.toString(array));


        Set<String> treeset = new TreeSet<>();
        treeset.add("Mitshubisi");
        treeset.add("Audi");
        treeset.add("Toyota");

        System.out.println(treeset);
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Mitshubisi");
        hashSet.add("Audi");
        hashSet.add("Toyota");
        System.out.println(hashSet);

        TreeMap<String, String> courseTeacher = new TreeMap<String, String>();

        // Add keys and values (CourseNames, Teacher)
        courseTeacher.put("History", "Ben");
        courseTeacher.put("Mathematics", "Jeanette");
        courseTeacher.put("Physics", "Lily");

        System.out.println(courseTeacher);
        Karyawan karyawan = new Karyawan("121212", "Abdi", "Setiawan", 12000000.00);
        Karyawan manager = new Manager("121212", "Abdi", "Setiawan", 12000000.00, 200000.00);

        System.out.println("Nama Depan: "+ karyawan.getNamaDepan() + ". Gaji: " + CurrencyHelper.formatRupiah(karyawan.getGajiDasar()));
        System.out.println("Nama Depan: "+ manager.getNamaDepan() + ". Gaji: " + CurrencyHelper.formatRupiah(manager.getGajiDasar()));

        Double nominalPembayaran = 150000.00;
        Payment dokuPay = new DokuPay();
        Payment astraPay = new AstraPay();

        System.out.println("Provider: " + dokuPay.providerName());
        System.out.println(dokuPay.pay(nominalPembayaran));

        System.out.println("Provider: " + astraPay.providerName());
        System.out.println(astraPay.pay(nominalPembayaran));
    }
}
