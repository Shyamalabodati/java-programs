
    public class Substring { 
        public static void main(String[] args) {
            String str = "shyamala"; 
            int n = str.length(); 
    
            for (int i = 0; i < n; i++) {         
                for (int j = i + 1; j <= n; j++) {     
                    System.out.println(str.substring(i, j));
                }
            }
        }
    }
    

