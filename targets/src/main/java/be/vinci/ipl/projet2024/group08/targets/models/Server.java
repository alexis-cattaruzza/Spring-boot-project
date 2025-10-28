package be.vinci.ipl.projet2024.group08.targets.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity(name = "server")
public class Server {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;
  private String ipAddress;
  private int targetId;
  private ServerType serverType;
  private String technology;

  private boolean validated = false;

  public boolean invalid() {
    return ipAddress == null || ipAddress.isBlank() || targetId < 0 || serverType == null ||
        technology == null || technology.isBlank();
  }

  @JsonFormat(shape = Shape.STRING)
  public enum ServerType {
    WEB, DATABASE, BACKUP, MAIL, WORKSTATION;

    @JsonCreator
    public static ServerType fromString(String value) {
      return ServerType.valueOf(value.toUpperCase());
    }
  }
}