
package com.example.dymsystem;

public class CatalogFilterState {

    public static String selectedChimneyType = "Все";
    public static String selectedGrade = "Все";
    public static String selectedThickness = "Все";
    public static String selectedCasing = "Все";
    public static String selectedDiameter = "Все";
    public static String selectedType = "Все";

    public static void reset() {
        selectedChimneyType = "Все";
        selectedGrade = "Все";
        selectedThickness = "Все";
        selectedCasing = "Все";
        selectedDiameter = "Все";
        selectedType = "Все";
    }
}
