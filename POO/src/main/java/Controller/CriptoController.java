package com.ejemplo.cripto.Controller;

import com.ejemplo.cripto.dto.CredencialDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.*;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@RestController
public class CriptoController {
    @GetMapping("/hola")
    public String hola(){
        return "Hola mundo";
    }

    @PostMapping("/cifrar")
    public String cifrarDES(@RequestBody CredencialDTO credDTO) throws Exception {

        String texto= credDTO.getEncryptText();
        String clave= credDTO.getKey();

        // Se asegura que la clave tenga al menos 8 bytes (DES usa 64 bits)
        byte[] claveBytes = clave.substring(0, 8).getBytes("UTF-8");

        // Genera una clave DES válida
        DESKeySpec desKeySpec = new DESKeySpec(claveBytes);
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
        SecretKey secretKey = keyFactory.generateSecret(desKeySpec);

        // Configura el cifrador DES en modo ECB y con padding estándar
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        // Cifra el texto
        byte[] textoCifrado = cipher.doFinal(texto.getBytes("UTF-8"));

        // Devuelve el texto cifrado en Base64
        return Base64.getEncoder().encodeToString(textoCifrado);
    }
}
