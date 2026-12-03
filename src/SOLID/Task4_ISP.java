package SOLID;

interface IPrinter {
    void print();
}

interface IScanner {
    void scan();
}

interface IFax {
    void fax();
}

class Printer implements IPrinter {
    @Override
    public void print() {
        System.out.println("Принтер друкує документ.");
    }
}

class MultiFunctionDevice implements IPrinter, IScanner, IFax {
    @Override
    public void print() {
        System.out.println("БФП друкує документ.");
    }

    @Override
    public void scan() {
        System.out.println("БФП сканує документ.");
    }

    @Override
    public void fax() {
        System.out.println("БФП надсилає факс.");
    }
}

public class Task4_ISP {
    public static void main(String[] args) {
        Printer simplePrinter = new Printer();
        simplePrinter.print();

        System.out.println("---");

        MultiFunctionDevice mfd = new MultiFunctionDevice();
        mfd.print();
        mfd.scan();
        mfd.fax();
    }
}