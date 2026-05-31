package entity;

import exception.NotNullException;

import java.util.Objects;

public class UserBalanceEntity extends BaseEntity {
    private final UserEntity debtor;
    private final UserEntity creditor;

    private long amountPaise;

    public UserBalanceEntity(UserEntity debtor, UserEntity creditor, long amountPaise) {
        if (Objects.isNull(debtor)) {
            throw new NotNullException("debtor");
        }
        if (Objects.isNull(creditor)) {
            throw new NotNullException("creditor");
        }
        this.debtor = debtor;
        this.creditor = creditor;
        this.amountPaise = amountPaise;
    }

    public UserEntity getDebtor() {
        return debtor;
    }

    public UserEntity getCreditor() {
        return creditor;
    }

    public long getAmountPaise() {
        return amountPaise;
    }

    public void setAmountPaise(long amountPaise) {
        this.amountPaise = amountPaise;
    }

    @Override
    public String toString() {
        return "UserBalanceEntity{" +
                "debtor=" + debtor +
                ", creditor=" + creditor +
                ", amountPaise=" + amountPaise +
                '}';
    }
}
