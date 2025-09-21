public class Desktop implements Computer {
    @Override
    public String getType() {
        return "Desktop";
    }

    @Override
    public String getCPU() {
        return "Intel i7";
    }

    @Override
    public String getRAM() {
        return "16GB";
    }

    @Override
    public String getStorage() {
        return "1TB HDD";
    }

    @Override
    public String toString() {
        return getType() + " [CPU=" + getCPU() + ", RAM=" + getRAM() + ", Storage=" + getStorage() + "]";
    }
}
