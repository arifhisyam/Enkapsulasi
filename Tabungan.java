package XIRPL;

public class Tabungan {
    public int saldo;

    public Tabungan(int initsaldo) {
        saldo = initsaldo;
    }

    public int getSaldo() {
        return saldo;
    }

    public void simpanUang(int jumlah) {
        saldo += jumlah;
    }

    public boolean ambilUang(int jumlah) {
            if (jumlah <= saldo) {
            saldo = saldo - jumlah;
            return true;
        } else {
            return false;
        }
        
    }
}