public class Laptop implements Computer {
    @Override
    public String getType() {
        return "Laptop";
    }

    @Override
    public String getCPU() {
        return "Intel i5";
    }

    @Override
    public String getRAM() {
        return "8GB";
    }

    @Override
    public String getStorage() {
        return "256GB SSD";
    }

    @Override
    public String toString() {
        return getType() + " [CPU=" + getCPU() + ", RAM=" + getRAM() + ", Storage=" + getStorage() + "]";
    }
}
