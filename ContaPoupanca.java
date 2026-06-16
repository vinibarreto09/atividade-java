public class ContaPoupanca extends ContaBancaria {

    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public void renderJuros() {

        double rendimento = getSaldo() * taxaRendimento;

        setSaldo(getSaldo() + rendimento);

        System.out.println("Rendimento aplicado.");
    }

    @Override
    public String extrato() {
        return super.extrato() +
                "\nTaxa de rendimento: " + (taxaRendimento * 100) + "%";
    }
}