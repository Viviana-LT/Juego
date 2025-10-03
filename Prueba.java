public class Prueba {
    public static void main(String[] args) {
        Soldado s1=new Soldado("Soldadin", "ofensiva", 5, true, 2);
        System.out.println(s1);
        s1.atacar();
        s1.atacar();
        System.out.println(s1);
        s1.defender();
        System.out.println(s1);
        s1.avanzar();
        System.out.println(s1);
        s1.huir();
        System.out.println(s1);
        s1.serAtacado();
        System.out.println(s1);
        s1.atacar();
        System.out.println(s1);
        
    }
    
}
