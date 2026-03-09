/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kuis;

/**
 *
 * @author nurul
 */

public class Kuis_Hasan {

    public static void registerTeam(Team t) {
        t.prepareArena();  // polymorphism otomatis

        try {
            t.validateRoster();
            System.out.println("Registrasi tim berhasil!");
        } catch (InvalidRosterException e) {
            System.out.println("Registrasi gagal: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // =============================
        // SKENARIO 1 - NORMAL
        // =============================
        System.out.println("=== SKENARIO 1 ===");
        MobaTeam moba1 = new MobaTeam("Garuda Esports", 5);
        registerTeam(moba1);
        moba1.joinMatch("MATCH-01");
        moba1.setTotalPoints(60);
        moba1.calculateBonus();


        // =============================
        // SKENARIO 2 - CUSTOM EXCEPTION
        // =============================
        System.out.println("\n=== SKENARIO 2 ===");
        FpsTeam fps1 = new FpsTeam("Rajawali FPS", 3);
        registerTeam(fps1);


        // =============================
        // SKENARIO 3 - ENCAPSULATION EXCEPTION
        // =============================
        System.out.println("\n=== SKENARIO 3 ===");
        MobaTeam moba2 = new MobaTeam("Nusantara Legends", 5);
        registerTeam(moba2);

        try {
            moba2.setTotalPoints(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}