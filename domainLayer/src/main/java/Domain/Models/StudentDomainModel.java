package Domain.Models;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class StudentDomainModel {
    Long id;
    String firstName;
    String lastName;
}