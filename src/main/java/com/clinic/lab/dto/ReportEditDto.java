package com.clinic.lab.dto;
import lombok.*; import java.util.List; import java.math.BigDecimal;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ReportEditDto {
  private Long reportId;
  private Long patientId;
  private String testName;
  private String status;
  private List<ParamValue> parameters;

  @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
  public static class ParamValue {
    private Long parameterId;
    private String name;
    private String units;
    private BigDecimal refMin;
    private BigDecimal refMax;
    private String refText;
    private BigDecimal valueNumeric;
    private String valueText;
  }
}
