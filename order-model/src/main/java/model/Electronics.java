package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true) // Враховувати поля батька при порівнянні
@ToString(callSuper = true)          // Виводити поля батька в консоль
public class Electronics extends Product
{
    private int warrantyPeriod; // Гарантія в місяцях
    private String brand;
}