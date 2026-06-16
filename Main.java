public class Main {

    public static void main(String[] args) {

        ContaCorrente cc = new ContaCorrente(
                "Vinicius", 1000, 500);

        ContaPoupanca cp = new ContaPoupanca(
                "Lisciani", 1500, 0.05);

        cc.depositar(200);
        cc.sacar(1400);

        cp.depositar(300);
        cp.renderJuros();

        ContaBancaria[] contas = {cc, cp};

        System.out.println("\n===== EXTRATOS =====");

        for (ContaBancaria conta : contas) {

            System.out.println("-----------------");
            System.out.println(conta.extrato());
        }
    }
}