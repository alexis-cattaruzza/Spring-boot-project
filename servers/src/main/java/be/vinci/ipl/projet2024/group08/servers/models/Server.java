package be.vinci.ipl.projet2024.group08.servers.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Entity(name = "server")
public class Server {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @Column(name = "ip_address", nullable = false)
  private String ipAddress;

  @Column(name = "target_id", nullable = false)
  private int targetId;

  @Enumerated
  @Column(name = "server_type", nullable = false)
  private ServerType serverType;

  @Column(nullable = false)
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
