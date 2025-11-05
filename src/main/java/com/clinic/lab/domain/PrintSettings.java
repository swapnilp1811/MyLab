package com.clinic.lab.domain;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
class PrintSettings {
    private String pageSize; // A4, A5, 80mm, 60mm
    private Integer marginTopMm;
    private Integer marginRightMm;
    private Integer marginBottomMm;
    private Integer marginLeftMm;
    private Boolean showLetterhead; // toggle letterhead overlay
    private Boolean showQrCode; // include QR on reports
}