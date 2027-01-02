package com.iut.hub.util;
import org.mindrot.jbcrypt.BCrypt;
import java.security.NoSuchAlgorithmException;

public class PasswordHasher {
    public static final int WORK_FACTOR=10;
    public static String hash(String rawPassword){
       return BCrypt.hashpw(rawPassword,BCrypt.gensalt(WORK_FACTOR));
    }
    public static boolean verify(String rawPassword,String storedHash){
        if(storedHash==null||storedHash.isEmpty()){
            return false;
        }
        return BCrypt.checkpw(rawPassword,storedHash);
    }
}
