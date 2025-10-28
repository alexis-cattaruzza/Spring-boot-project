package be.vinci.ipl.projet2024.group08.mockservers.models;

import be.vinci.ipl.projet2024.group08.mockservers.enums.ServerType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Server {
  private int id;
  private String ipAddress;
  private int targetId;
  private ServerType serverType;
  private String technology;
  private boolean validated;

  public Server(int id, String ipAddress, int targetId, ServerType serverType, String technology, boolean validated) {
    this.id = id;
    this.ipAddress = ipAddress;
    this.targetId = targetId;
    this.serverType = serverType;
    this.technology = technology;
    this.validated = validated;
  }

  public boolean invalid() {
    return ipAddress == null || ipAddress.isBlank() || targetId < 0 || serverType == null ||
        technology == null || technology.isBlank();
  }
}
