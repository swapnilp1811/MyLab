package com.clinic.lab.dto;
import lombok.*; import java.util.List; import java.math.BigDecimal;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UpdateReportRequest {
  private List<Item> items; // required
  private boolean approve;  // optional: approve after save

  @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
  public static class Item {
    private Long parameterId;
    private BigDecimal valueNumeric;
    private String valueText;
    private String units; // optional override for effectiveUnits
  }
}
