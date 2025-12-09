package DataAccess.Models;

import lombok.Data;

@Data
public class TeacherDTO {
    private Long id;
    private String firstName;
    private String lastName;

    private String login;
    private String passwordHash;
}
