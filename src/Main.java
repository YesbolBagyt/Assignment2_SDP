public class Main {
    public static void main(String[] args) {
        Computer laptop = ComputerFactory.createComputer("laptop");
        Computer desktop = ComputerFactory.createComputer("desktop");
        Computer server = ComputerFactory.createComputer("server");

        System.out.println("Simple Factory:");
        System.out.println(laptop);
        System.out.println(desktop);
        System.out.println(server);

        Computer afLaptop = ComputerFactoryProvider.getComputer(new LaptopFactory());
        Computer afDesktop = ComputerFactoryProvider.getComputer(new DesktopFactory());
        Computer afServer = ComputerFactoryProvider.getComputer(new ServerFactory());

        System.out.println("\nAbstract Factory:");
        System.out.println(afLaptop);
        System.out.println(afDesktop);
        System.out.println(afServer);
    }
}
