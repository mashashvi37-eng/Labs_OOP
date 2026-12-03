public class HeartFactory implements MedicineFactory {
    private String brand;
    private String country;
    private String licenseNumber;

    public HeartFactory(String brand, String country, String licenseNumber) {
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
        return new Pill("Валидол", 1.0, 80, 6, "овальные", true);
    }

    @Override
    public Medicine createSyrup() {
        return new Syrup("Корвалол", 3.0, 200, 50, "нейтральный", false);
    }

    public String registerBatch() {
        return "Партия сердечных лекарств зарегистрирована (лицензия " + licenseNumber + ")";
    }

    public String qualityControl() {
        return "Контроль качества сердечных лекарств пройден";
    }

    public String factoryReport() {
        return "Фабрика сердечных: " + brand + ", страна: " + country;
    }
}
