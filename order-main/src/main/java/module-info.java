module order.main
{
    requires order.model;
    requires order.processing;
    requires order.storage;

    // Підключаємо Faker
    requires javafaker;
    requires java.sql;

}