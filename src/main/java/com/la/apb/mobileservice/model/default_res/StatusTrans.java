package com.la.apb.mobileservice.model.default_res;

import com.la.apb.mobileservice.exceptions.NotFoundException;

public enum StatusTrans {
    SUCCESS(1, "01"),
    HOLD(2, "02"),
    REFUND(3, "03"),
    ERROR(4, "04");

    public final int number;
    public final String value;

    StatusTrans(int number, String value) {
        this.number = number;
        this.value = value;
    }

    public int getNumber() {
        return number;
    }

    public String getValue() {
        return value;
    }

    public static StatusTrans findByName(String name) {
        for (StatusTrans transType : values()) {
            if (transType.name().equalsIgnoreCase(name)) {
                return transType;
            }
        }
        throw new NotFoundException("Transaction type [" + name + "] was not found");
    }

}
