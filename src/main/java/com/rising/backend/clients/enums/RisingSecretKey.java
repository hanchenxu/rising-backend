package com.rising.backend.clients.enums;

public class RisingSecretKey {
    public static String SECRET_KEY  = System.getProperty("jasypt.encryptor.password"); //请求密钥，从配置文件中读取
}
