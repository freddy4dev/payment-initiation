package com.example.paymentinit.openapi.model;

import java.net.URI;
import java.util.Objects;
import com.example.paymentinit.openapi.model.AccountRef;
import com.example.paymentinit.openapi.model.Amount;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PaymentOrderDetails
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-18T23:32:22.858932-05:00[America/Guayaquil]", comments = "Generator version: 7.6.0")
public class PaymentOrderDetails {

  private String paymentOrderId;

  private String externalReference;

  private AccountRef debtorAccount;

  private AccountRef creditorAccount;

  private Amount instructedAmount;

  private String remittanceInformation;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate requestedExecutionDate;

  private String status;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime lastUpdate;

  public PaymentOrderDetails paymentOrderId(String paymentOrderId) {
    this.paymentOrderId = paymentOrderId;
    return this;
  }

  /**
   * Get paymentOrderId
   * @return paymentOrderId
  */
  
  @Schema(name = "paymentOrderId", example = "PO-0001", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("paymentOrderId")
  public String getPaymentOrderId() {
    return paymentOrderId;
  }

  public void setPaymentOrderId(String paymentOrderId) {
    this.paymentOrderId = paymentOrderId;
  }

  public PaymentOrderDetails externalReference(String externalReference) {
    this.externalReference = externalReference;
    return this;
  }

  /**
   * Get externalReference
   * @return externalReference
  */
  
  @Schema(name = "externalReference", example = "EXT-123", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("externalReference")
  public String getExternalReference() {
    return externalReference;
  }

  public void setExternalReference(String externalReference) {
    this.externalReference = externalReference;
  }

  public PaymentOrderDetails debtorAccount(AccountRef debtorAccount) {
    this.debtorAccount = debtorAccount;
    return this;
  }

  /**
   * Get debtorAccount
   * @return debtorAccount
  */
  @Valid 
  @Schema(name = "debtorAccount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("debtorAccount")
  public AccountRef getDebtorAccount() {
    return debtorAccount;
  }

  public void setDebtorAccount(AccountRef debtorAccount) {
    this.debtorAccount = debtorAccount;
  }

  public PaymentOrderDetails creditorAccount(AccountRef creditorAccount) {
    this.creditorAccount = creditorAccount;
    return this;
  }

  /**
   * Get creditorAccount
   * @return creditorAccount
  */
  @Valid 
  @Schema(name = "creditorAccount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("creditorAccount")
  public AccountRef getCreditorAccount() {
    return creditorAccount;
  }

  public void setCreditorAccount(AccountRef creditorAccount) {
    this.creditorAccount = creditorAccount;
  }

  public PaymentOrderDetails instructedAmount(Amount instructedAmount) {
    this.instructedAmount = instructedAmount;
    return this;
  }

  /**
   * Get instructedAmount
   * @return instructedAmount
  */
  @Valid 
  @Schema(name = "instructedAmount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("instructedAmount")
  public Amount getInstructedAmount() {
    return instructedAmount;
  }

  public void setInstructedAmount(Amount instructedAmount) {
    this.instructedAmount = instructedAmount;
  }

  public PaymentOrderDetails remittanceInformation(String remittanceInformation) {
    this.remittanceInformation = remittanceInformation;
    return this;
  }

  /**
   * Get remittanceInformation
   * @return remittanceInformation
  */
  
  @Schema(name = "remittanceInformation", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("remittanceInformation")
  public String getRemittanceInformation() {
    return remittanceInformation;
  }

  public void setRemittanceInformation(String remittanceInformation) {
    this.remittanceInformation = remittanceInformation;
  }

  public PaymentOrderDetails requestedExecutionDate(LocalDate requestedExecutionDate) {
    this.requestedExecutionDate = requestedExecutionDate;
    return this;
  }

  /**
   * Get requestedExecutionDate
   * @return requestedExecutionDate
  */
  @Valid 
  @Schema(name = "requestedExecutionDate", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("requestedExecutionDate")
  public LocalDate getRequestedExecutionDate() {
    return requestedExecutionDate;
  }

  public void setRequestedExecutionDate(LocalDate requestedExecutionDate) {
    this.requestedExecutionDate = requestedExecutionDate;
  }

  public PaymentOrderDetails status(String status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
  */
  
  @Schema(name = "status", example = "SETTLED", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("status")
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public PaymentOrderDetails lastUpdate(OffsetDateTime lastUpdate) {
    this.lastUpdate = lastUpdate;
    return this;
  }

  /**
   * Get lastUpdate
   * @return lastUpdate
  */
  @Valid 
  @Schema(name = "lastUpdate", example = "2025-10-30T16:25:30Z", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("lastUpdate")
  public OffsetDateTime getLastUpdate() {
    return lastUpdate;
  }

  public void setLastUpdate(OffsetDateTime lastUpdate) {
    this.lastUpdate = lastUpdate;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaymentOrderDetails paymentOrderDetails = (PaymentOrderDetails) o;
    return Objects.equals(this.paymentOrderId, paymentOrderDetails.paymentOrderId) &&
        Objects.equals(this.externalReference, paymentOrderDetails.externalReference) &&
        Objects.equals(this.debtorAccount, paymentOrderDetails.debtorAccount) &&
        Objects.equals(this.creditorAccount, paymentOrderDetails.creditorAccount) &&
        Objects.equals(this.instructedAmount, paymentOrderDetails.instructedAmount) &&
        Objects.equals(this.remittanceInformation, paymentOrderDetails.remittanceInformation) &&
        Objects.equals(this.requestedExecutionDate, paymentOrderDetails.requestedExecutionDate) &&
        Objects.equals(this.status, paymentOrderDetails.status) &&
        Objects.equals(this.lastUpdate, paymentOrderDetails.lastUpdate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(paymentOrderId, externalReference, debtorAccount, creditorAccount, instructedAmount, remittanceInformation, requestedExecutionDate, status, lastUpdate);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaymentOrderDetails {\n");
    sb.append("    paymentOrderId: ").append(toIndentedString(paymentOrderId)).append("\n");
    sb.append("    externalReference: ").append(toIndentedString(externalReference)).append("\n");
    sb.append("    debtorAccount: ").append(toIndentedString(debtorAccount)).append("\n");
    sb.append("    creditorAccount: ").append(toIndentedString(creditorAccount)).append("\n");
    sb.append("    instructedAmount: ").append(toIndentedString(instructedAmount)).append("\n");
    sb.append("    remittanceInformation: ").append(toIndentedString(remittanceInformation)).append("\n");
    sb.append("    requestedExecutionDate: ").append(toIndentedString(requestedExecutionDate)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    lastUpdate: ").append(toIndentedString(lastUpdate)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

