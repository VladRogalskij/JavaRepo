package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder // Дозволяє білдеру працювати з успадкуванням
@NoArgsConstructor
@AllArgsConstructor
public abstract class Product
{
    private int id;
    private String name;
    private double price;
}