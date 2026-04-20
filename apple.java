class Chair {
   String material;
   boolean hasArmRest;
}


class Apple {
   public static void main(String[] args) {
       Chair chair = new Chair();


       chair.material = "Wood";
       chair.hasArmRest = true;


       System.out.println(chair.material);
       System.out.println(chair.hasArmRest);
   }
}
