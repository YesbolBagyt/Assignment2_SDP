public class Server implements Computer {
    @Override
    public String getType() {
        return "Server";
    }

    @Override
    public String getCPU() {
        return "Xeon";
    }

    @Override
    public String getRAM() {
        return "64GB";
    }

    @Override
    public String getStorage() {
        return "4TB SSD";
    }

    @Override
    public String toString() {
        return getType() + " [CPU=" + getCPU() + ", RAM=" + getRAM() + ", Storage=" + getStorage() + "]";
    }
}
