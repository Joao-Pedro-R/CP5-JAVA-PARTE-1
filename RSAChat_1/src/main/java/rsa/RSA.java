package rsa;

import java.math.BigInteger;

public class RSA {
    private final BigInteger n;
    private final BigInteger e;
    private final BigInteger d;

    public RSA(BigInteger p, BigInteger q, BigInteger e) {
        this.n = p.multiply(q);
        BigInteger phi = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));
        this.e = e;
        this.d = e.modInverse(phi);
    }

    public BigInteger encrypt(BigInteger message) {
        return message.modPow(e, n);
    }

    public BigInteger decrypt(BigInteger encrypted) {
        return encrypted.modPow(d, n);
    }

    public BigInteger getN() {
        return n;
    }

    public BigInteger getE() {
        return e;
    }

    public BigInteger getD() {
        return d;
    }

    public static void main(String[] args) {
        BigInteger p = BigInteger.valueOf(47);
        BigInteger q = BigInteger.valueOf(61);
        BigInteger e = BigInteger.valueOf(17);

        RSA rsa = new RSA(p, q, e);

        System.out.println("===== CHAVES RSA =====");
        System.out.println("n = " + rsa.getN());
        System.out.println("e = " + rsa.getE());
        System.out.println("d = " + rsa.getD());

        String texto = "FIAP";
        BigInteger mensagem = new BigInteger(texto.getBytes());
        BigInteger criptografado = rsa.encrypt(mensagem);
        BigInteger descriptografado = rsa.decrypt(criptografado);

        System.out.println("\nTexto original: " + texto);
        System.out.println("Criptografado: " + criptografado);
        System.out.println("Descriptografado: " + new String(descriptografado.toByteArray()));
    }
}

