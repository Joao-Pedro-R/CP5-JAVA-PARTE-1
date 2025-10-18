package rsa;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.net.Socket;

public class Cliente {
    public static void main(String[] args) throws Exception {
        BigInteger p = BigInteger.valueOf(47);
        BigInteger q = BigInteger.valueOf(61);
        BigInteger e = BigInteger.valueOf(17);

        RSA rsa = new RSA(p, q, e);
        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String mensagem = "Olá, servidor!";
        BigInteger codificada = rsa.encrypt(new BigInteger(mensagem.getBytes()));
        out.println(codificada.toString());

        System.out.println("Mensagem enviada (criptografada): " + codificada);

        String respostaCriptografada = in.readLine();
        BigInteger resposta = new BigInteger(respostaCriptografada);
        BigInteger respostaDescriptografada = rsa.decrypt(resposta);

        System.out.println("Resposta recebida (criptografada): " + resposta);
        System.out.println("Resposta descriptografada: " + new String(respostaDescriptografada.toByteArray()));

        socket.close();
    }
}
