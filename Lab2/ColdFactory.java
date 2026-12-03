public class ColdFactory implements MedicineFactory {
    private String brand;
    private String country;
    private String licenseNumber;

    public ColdFactory(String brand, String country, String licenseNumber) {
        setBrand(brand);
        setCountry(country);
        setLicenseNumber(licenseNumber);
    }

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        if (brand != null && !brand.isBlank()) {
            this.brand = brand;
        } else {
            throw new IllegalArgumentException("Бренд не может быть пустым");
        }
    }

    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        if (country != null && !country.isBlank()) {
            this.country = country;
        } else {
            throw new IllegalArgumentException("Страна не может быть пустой");
        }
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber != null && !licenseNumber.isBlank()) {
            this.licenseNumber = licenseNumber;
        } else {
            throw new IllegalArgumentException("Номер лицензии не может быть пустым");
        }
    }

    @Override
    public Medicine createPill() {
        return new Pill("Парацетамол", 1.0, 150, 10, "круглые", false);
    }

    @Override
    public Medicine createSyrup() {
        return new Syrup("Коделак", 5.0, 300, 100, "малиновый", true);
    }

    public String registerBatch() {
        return "Партия простудных лекарств зарегистрирована (лицензия " + licenseNumber + ")";
    }

    public String qualityControl() {
        return "Контроль качества простудных лекарств пройден";
    }

    public String factoryReport() {
        return "Фабрика простудных: " + brand + ", страна: " + country;
    }
}
