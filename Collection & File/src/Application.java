import java.io.*;
import java.util.*;

public class Application {
    public static void main(String[] args) {
        // 1. BufferedReader diye file read kore ArrayList a rakha
        List<String> idList = new ArrayList<String>();
        List<Double> cgpaList = new ArrayList<Double>();
        List<String> deptList = new ArrayList<String>();
        String line;

        // Age file read, tarpor BufferedReader (try-catch er vitore)
        try {

            // ID FILE READING
            FileReader idFileReader = new FileReader("Files/ID.txt");
            BufferedReader idReader = new BufferedReader(idFileReader);

            String idLine;

            while ((idLine = idReader.readLine()) != null) {
                idList.add(idLine.trim());
            }

            idReader.close();
            idFileReader.close();


            // CGPA FILE READING
            FileReader cgpaFileReader = new FileReader("Files/CGPA.txt");
            BufferedReader cgpaReader = new BufferedReader(cgpaFileReader);

            String cgpaLine;

            while ((cgpaLine = cgpaReader.readLine()) != null) {
                cgpaList.add(Double.parseDouble(cgpaLine.trim()));
            }

            cgpaReader.close();
            cgpaFileReader.close();


            // DEPARTMENT FILE READING
            FileReader departmentFileReader =
                    new FileReader("Files/Department.txt");

            BufferedReader departmentReader =
                    new BufferedReader(departmentFileReader);

            String departmentLine;

            while ((departmentLine = departmentReader.readLine()) != null) {
                deptList.add(departmentLine.trim());
            }

            departmentReader.close();
            departmentFileReader.close();

        } catch (IOException e) {

            System.out.println("File Reading Error: " + e.getMessage());
            return;

        }


        // 2. ID-CGPA Map
        Map<String, Double> idCgpaMap = new HashMap<String, Double>();
        for(int index = 0; index < idList.size(); index++){
            idCgpaMap.put(idList.get(index), cgpaList.get(index));
        }

        // Map ke direct sort kora jay na, tai key gulo List a niye sort
        List<String> keyList = new ArrayList<String>(idCgpaMap.keySet());

        System.out.println("|-------------------------------------------------------|");
        System.out.println("|                ID-CGPA (Ascending)                    |");
        System.out.println("|-------------------------------------------------------|");
        Collections.sort(keyList);
        for(String key: keyList){
            System.out.println("| {Key: " + key + ", Value: " + idCgpaMap.get(key) + "}");
        }

        System.out.println("|-------------------------------------------------------|");
        System.out.println("|                ID-CGPA (Descending)                   |");
        System.out.println("|-------------------------------------------------------|");
        Collections.sort(keyList, Collections.reverseOrder());
        for(String key: keyList){
            System.out.println("| {Key: " + key + ", Value: " + idCgpaMap.get(key) + "}");
        }

        System.out.println("|-------------------------------------------------------|");
        System.out.println("|                ID-CGPA (Shuffle)                      |");
        System.out.println("|-------------------------------------------------------|");
        Collections.shuffle(keyList);
        for(String key: keyList){
            System.out.println("| {Key: " + key + ", Value: " + idCgpaMap.get(key) + "}");
        }

        // 3. ID er sathe Department milano
        Map<String, String> idDeptMap = new HashMap<String, String>();
        for(int index = 0; index < idList.size(); index++){
            idDeptMap.put(idList.get(index), deptList.get(index));
        }

        // 4. Set a rakhle duplicate department chole jabe
        Set<String> deptSet = new HashSet<String>(idDeptMap.values());

        System.out.println("|-------------------------------------------------------|");
        System.out.println("|                 Unique Departments                    |");
        System.out.println("|-------------------------------------------------------|");
        for(String dept: deptSet){
            System.out.println("| " + dept);
        }

        // 5. Frequency Map
        Map<String, Integer> deptFrequencyMap = new HashMap<String, Integer>();
        for(String dept: deptSet){
            deptFrequencyMap.put(dept, Collections.frequency(idDeptMap.values(), dept));
        }

        System.out.println("|-------------------------------------------------------|");
        System.out.println("|                Department Frequency                   |");
        System.out.println("|-------------------------------------------------------|");
        for(Map.Entry<String, Integer> entry: deptFrequencyMap.entrySet()){
            System.out.println("| {Key: " + entry.getKey() + ", Value: " + entry.getValue() + "}");
        }

        // 6. Sort kore Key ar Value print
        List<String> deptKeyList = new ArrayList<String>(deptFrequencyMap.keySet());
        Collections.sort(deptKeyList);

        System.out.println("|-------------------------------------------------------|");
        System.out.println("|             Sorted Department Frequency               |");
        System.out.println("|-------------------------------------------------------|");
        for(String key: deptKeyList){
            System.out.println("| {Key: " + key + ", Value: " + deptFrequencyMap.get(key) + "}");
        }
        System.out.println("|-------------------------------------------------------|");
    }
}