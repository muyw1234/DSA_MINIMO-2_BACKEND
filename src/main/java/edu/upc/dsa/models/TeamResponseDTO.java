package edu.upc.dsa.models;

import java.util.List;

public class TeamResponseDTO {
    private String team;
    private List<TeamMemberDTO> members;

    public TeamResponseDTO() {}

    public TeamResponseDTO(String team, List<TeamMemberDTO> members) {
        this.team = team;
        this.members = members;
    }

    public String getTeam() { return team; }
    public List<TeamMemberDTO> getMembers() { return members; }
}
