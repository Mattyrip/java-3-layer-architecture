package Domain.Models;

import lombok.Builder;
import lombok.ToString;
import lombok.Value;

@Value
@Builder
@ToString
public class TeacherDomainModel {
    Long id;
    String firstName;
    String lastName;
    String login;
}