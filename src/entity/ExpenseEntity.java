package entity;

import exception.NotNullException;
import model.enums.SplitType;

import java.util.List;
import java.util.Objects;

public class ExpenseEntity extends BaseEntity {
    private final UserEntity payer;
    private long totalAmountPaidPaise;
    private SplitType splitType;
    private String name;
    private String description;
    private String location; // comma separated lat lng
    private List<String> imageLocations;

    public ExpenseEntity(UserEntity payer, long totalAmountPaidPaise, SplitType splitType, String name) {
        if (Objects.isNull(payer)) {
            throw new NotNullException("payer");
        }
        this.payer = payer;
        this.totalAmountPaidPaise = totalAmountPaidPaise;
        this.splitType = splitType;
        this.name = name;
    }

    public ExpenseEntity(UserEntity payer, long totalAmountPaidPaise, SplitType splitType, String name,
                         String description) {
        if (Objects.isNull(payer)) {
            throw new NotNullException("payer");
        }
        this.payer = payer;
        this.totalAmountPaidPaise = totalAmountPaidPaise;
        this.splitType = splitType;
        this.name = name;
        this.description = description;
    }

    public ExpenseEntity(UserEntity payer, long totalAmountPaidPaise, SplitType splitType, String name,
                         String description, String location) {
        if (Objects.isNull(payer)) {
            throw new NotNullException("payer");
        }
        this.payer = payer;
        this.totalAmountPaidPaise = totalAmountPaidPaise;
        this.splitType = splitType;
        this.name = name;
        this.description = description;
        this.location = location;
    }

    public ExpenseEntity(UserEntity payer, long totalAmountPaidPaise, SplitType splitType, String name,
                         List<String> imageLocations) {
        if (Objects.isNull(payer)) {
            throw new NotNullException("payer");
        }
        this.payer = payer;
        this.totalAmountPaidPaise = totalAmountPaidPaise;
        this.splitType = splitType;
        this.name = name;
        this.imageLocations = imageLocations;
    }

    public UserEntity getPayer() {
        return payer;
    }

    public long getTotalAmountPaidPaise() {
        return totalAmountPaidPaise;
    }

    public SplitType getSplitType() {
        return splitType;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public List<String> getImageLocations() {
        return imageLocations;
    }

    public void setTotalAmountPaidPaise(long totalAmountPaidPaise) {
        this.totalAmountPaidPaise = totalAmountPaidPaise;
    }

    public void setSplitType(SplitType splitType) {
        this.splitType = splitType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setImageLocations(List<String> imageLocations) {
        this.imageLocations = imageLocations;
    }

    @Override
    public String toString() {
        return "ExpenseEntity{" +
                "payer=" + payer +
                ", totalAmountPaidPaise=" + totalAmountPaidPaise +
                ", splitType=" + splitType +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", location='" + location + '\'' +
                ", imageLocations=" + imageLocations +
                '}';
    }
}
