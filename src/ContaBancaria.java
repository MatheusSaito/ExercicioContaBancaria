public class ContaBancaria {
    private double saldo;
    private double cheque_especial;

    public double getSaldo(){
        return saldo;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public double getCheque(){
        return cheque_especial;
    }

    public void setCheque(double cheque_especial){
        this.cheque_especial = cheque_especial;
    }
}