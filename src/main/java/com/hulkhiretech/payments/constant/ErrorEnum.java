package com.hulkhiretech.payments.constant;

import lombok.Getter;

@Getter
public enum ErrorEnum {

    // ✅ Enum constants with two string values
    CUSTOMER_ID_MISSING("10001", "Customer ID is missing."),
    GenericError("10000", "Please try again later");

    // ✅ Fields to store error code and message
    private final String errorCode;
    private final String errorMessage;

    // ✅ Constructor — automatically called for each constant
    ErrorEnum(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    //useeee getter annotation
    // ✅ Getter for errorCode
    //public String getErrorCode() {
        //return errorCode;
   // }

    // ✅ Getter for errorMessage
   // public String getErrorMessage() {
      //  return errorMessage;
   // }
}
