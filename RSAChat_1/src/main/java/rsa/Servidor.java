package rsa;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) throws Exception {
        BigInteger p = BigInteger.valueOf(47);
        BigInteger q = BigInteger.valueOf(61);
        BigInteger e = BigInteger.valueOf(17);

        RSA rsa = new RSA(p, q, e);
        System.out.println("Servidor iniciado. Aguardando conexão...");

        ServerSocket serverSocket = new ServerSocket(5000);
        Socket socket = serverSocket.accept();
        System.out.println("Cliente conectado!");

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String msgCriptografada = in.readLine();
        BigInteger criptografada = new BigInteger(msgCriptografada);
        BigInteger descriptografada = rsa.decrypt(criptografada);
        String mensagemOriginal = new String(descriptografada.toByteArray());

        System.out.println("Mensagem recebida (criptografada): " + criptografada);
        System.out.println("Mensagem descriptografada: " + mensagemOriginal);

        String resposta = "Mensagem recebida com sucesso!";
        BigInteger respostaCodificada = rsa.encrypt(new BigInteger(resposta.getBytes()));
        out.println(respostaCodificada.toString());

        System.out.println("Resposta enviada (criptografada): " + respostaCodificada);
        socket.close();
        serverSocket.close();
    }
}
