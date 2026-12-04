package Dashboards;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.*;
import java.security.*;
import java.util.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
public final class Records {
 public static boolean email(String s){return s.matches("[^\\s,@]+@[^\\s,@]+\\.[^\\s,@]+");}
 public static boolean field(String s){return !s.contains(",")&&!s.contains("\n")&&!s.contains("\r");}
 public static boolean id(String s){return s.matches("[A-Za-z0-9_-]{1,64}")&&!s.equalsIgnoreCase("admin")&&!s.matches("(?i)(CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])");}
 private static byte[] derive(String p,byte[] salt){PBEKeySpec spec=new PBEKeySpec(p.toCharArray(),salt,210000,256);try{return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();}catch(GeneralSecurityException e){throw new IllegalStateException(e);}finally{spec.clearPassword();}}
 public static String hash(String p){byte[] salt=new byte[16];new SecureRandom().nextBytes(salt);return "pbkdf2$"+Base64.getEncoder().encodeToString(salt)+"$"+Base64.getEncoder().encodeToString(derive(p,salt));}
 public static boolean validHash(String h){try{String[] a=h.split("\\$",-1);return a.length==3&&a[0].equals("pbkdf2")&&Base64.getDecoder().decode(a[1]).length==16&&Base64.getDecoder().decode(a[2]).length==32;}catch(IllegalArgumentException e){return false;}}
 public static boolean verify(String p,String h){if(!validHash(h))return false;String[] a=h.split("\\$");return MessageDigest.isEqual(derive(p,Base64.getDecoder().decode(a[1])),Base64.getDecoder().decode(a[2]));}
 public static void write(Path path,String content)throws IOException{Path tmp=Files.createTempFile(path.toAbsolutePath().getParent(),"record-",".tmp");try{Files.write(tmp,content.getBytes(StandardCharsets.UTF_8));try{Files.move(tmp,path,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(AtomicMoveNotSupportedException e){Files.move(tmp,path,StandardCopyOption.REPLACE_EXISTING);}}finally{Files.deleteIfExists(tmp);}}
}
