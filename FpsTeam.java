/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kuis;

/**
 *
 * @author nurul
 */
public class FpsTeam extends Team {

    private int playerCount;

    public FpsTeam(String teamName, int playerCount) {
        super(teamName);
        this.playerCount = playerCount;
    }

    @Override
    public void validateRoster() throws InvalidRosterException {
        if (playerCount < 4 || playerCount > 5) {
            throw new InvalidRosterException("Tim FPS harus memiliki 4-5 pemain!");
        }
    }

    @Override
    public void calculateBonus() {
        if (getTotalPoints() > 50) {
            System.out.println("Bonus FPS: Senjata Emas untuk " + getTeamName());
        }
    }

    @Override
    public void prepareArena() {
        System.out.println("Mempersiapkan Map Taktikal FPS untuk tim " + getTeamName() + "...");
    }
}
