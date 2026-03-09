/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kuis;

/**
 *
 * @author nurul
 */
public class MobaTeam extends Team {

    private int playerCount;

    public MobaTeam(String teamName, int playerCount) {
        super(teamName);
        this.playerCount = playerCount;
    }

    @Override
    public void validateRoster() throws InvalidRosterException {
        if (playerCount != 5) {
            throw new InvalidRosterException("Tim MOBA harus memiliki tepat 5 pemain!");
        }
    }

    @Override
    public void calculateBonus() {
        if (getTotalPoints() > 50) {
            System.out.println("Bonus MOBA: Skin Eksklusif untuk " + getTeamName());
        }
    }

    @Override
    public void prepareArena() {
        System.out.println("Mempersiapkan Arena MOBA 5v5 untuk tim " + getTeamName() + "...");
    }
}
