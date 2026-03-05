public class TestaSmatTv{

    public static void main(String[] args){
        //cria uma instância de SmartTv
        SmartTv s1 = new SmartTv();
        s1.setVolume(-40);
        s1.setVolume(120);
        s1.setVolume(30);
        System.out.println("Volume de s1 " + s1.getVolume());

        SmartTv s2 = new SmartTv("Samsung", "Qled de 45 polegadas", 0);

        SmartTv S3 = new SmartTv("LG", "WideScreen 65", -30);
    }
}
