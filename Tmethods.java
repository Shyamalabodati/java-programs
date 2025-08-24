class Th extends Thread {
    public void run(){
        for(int i=0;i<5;i++ ){
        System.out.println(i);
    }
}
}
    class Tmethods{
        public static void main(String[] args) {
            Th t1 = new Th();
            t1.start();
            System.out.println(t1.getId());
            System.out.println(t1.getName());
            t1.setName("shyamala");
            System.out.println(t1.getName());
            
        }
        }
        
        
    

