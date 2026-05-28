package com.jupiter.gcash.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;


public class Transaction {
    
    private Long id;
    private BigDecimal amount;
    private String name;
    private Long accountId;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate date;
    private Long transferToId;
    private Long transferFromId;
    
    public Transaction() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getTransferToId() {
        return transferToId;
    }

    public void setTransferToId(Long transferToId) {
        this.transferToId = transferToId;
    }

    public Long getTransferFromId() {
        return transferFromId;
    }

    public void setTransferFromId(Long transferFromId) {
        this.transferFromId = transferFromId;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((amount == null) ? 0 : amount.hashCode());
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((accountId == null) ? 0 : accountId.hashCode());
        result = prime * result + ((date == null) ? 0 : date.hashCode());
        result = prime * result + ((transferToId == null) ? 0 : transferToId.hashCode());
        result = prime * result + ((transferFromId == null) ? 0 : transferFromId.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Transaction other = (Transaction) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (amount == null) {
            if (other.amount != null)
                return false;
        } else if (!amount.equals(other.amount))
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (accountId == null) {
            if (other.accountId != null)
                return false;
        } else if (!accountId.equals(other.accountId))
            return false;
        if (date == null) {
            if (other.date != null)
                return false;
        } else if (!date.equals(other.date))
            return false;
        if (transferToId == null) {
            if (other.transferToId != null)
                return false;
        } else if (!transferToId.equals(other.transferToId))
            return false;
        if (transferFromId == null) {
            if (other.transferFromId != null)
                return false;
        } else if (!transferFromId.equals(other.transferFromId))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Transaction [id=" + id + ", amount=" + amount + ", name=" + name + ", accountId=" + accountId
                + ", date=" + date + ", transferToId=" + transferToId + ", transferFromId=" + transferFromId + "]";
    }


    
}
