package be.vinci.ipl.projet2024.group08.targets.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
@Entity(name = "target")
public class Target {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @Column(name = "company_name", nullable = false)
  private String companyName;

  @Column(nullable = false)
  private String domain;

  @Column(nullable = false)
  private String location;

  @Column(nullable = false)
  private int employees;

  @Column(nullable = false)
  private int servers = 0;

  @Column(nullable = false)
  private double revenue;

  public boolean valid() {
    return companyName != null && !companyName.trim().isEmpty() &&
        domain != null && !domain.trim().isEmpty() &&
        location != null && !location.trim().isEmpty() &&
        employees > 0 &&
        servers >= 0 &&
        revenue > 0;
  }
}
