/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kuis;

/**
 *
 * @author nurul
 */
public abstract class Team implements Playable {

    private String teamName;
    private int totalPoints;

    public Team(String teamName) {
        this.teamName = teamName;
        this.totalPoints = 0;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(int totalPoints) {
        if (totalPoints < 0) {
            throw new IllegalArgumentException("Poin tidak boleh minus!");
        }
        this.totalPoints = totalPoints;
    }

    @Override
    public void joinMatch(String matchId) {
        System.out.println(teamName + " bergabung ke match " + matchId);
    }

    public abstract void calculateBonus();
    public abstract void validateRoster() throws InvalidRosterException;
    public abstract void prepareArena();
}
