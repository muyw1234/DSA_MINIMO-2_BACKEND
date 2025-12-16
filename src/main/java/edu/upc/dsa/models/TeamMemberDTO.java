package edu.upc.dsa.models;

public class TeamMemberDTO {
    private String name;
    private String avatar;
    private int points;

    public TeamMemberDTO() {}

    public TeamMemberDTO(String name, String avatar, int points) {
        this.name = name;
        this.avatar = avatar;
        this.points = points;
    }

    public String getName() { return name; }
    public String getAvatar() { return avatar; }
    public int getPoints() { return points; }
}
