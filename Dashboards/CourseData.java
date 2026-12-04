package Dashboards;
import java.io.*;
import java.util.*;
public class CourseData {
 private final List<String[]> courses=new ArrayList<>();
 public CourseData(){try(BufferedReader r=new BufferedReader(new FileReader("data/Courses/courses.txt"))){Set<String> seen=new HashSet<>();String line;while((line=r.readLine())!=null){String[] row=parse(line);if(row!=null && seen.add(row[1].toUpperCase(Locale.ROOT)))courses.add(row);}}catch(IOException e){throw new UncheckedIOException(e);}}
 public static String[] parse(String line){String[] a=line.split(",",-1);if(a.length!=3)return null;for(int i=0;i<a.length;i++)a[i]=a[i].trim();if(a[0].isEmpty()||a[1].isEmpty())return null;try{if(Integer.parseInt(a[2])<=0)return null;}catch(NumberFormatException e){return null;} if(!a[1].matches("[A-Za-z0-9_-]+"))return null;return new String[]{a[0],a[1],a[2]};}
 public List<String[]> find(String q){List<String[]> out=new ArrayList<>();String s=q.trim().toLowerCase(Locale.ROOT);for(String[] a:courses)if(a[0].toLowerCase(Locale.ROOT).contains(s)||a[1].toLowerCase(Locale.ROOT).contains(s))out.add(a.clone());return out;}
 public String[] searchCourse(String q){List<String[]> a=find(q);return a.isEmpty()?null:a.get(0);}
}
