package enumdemo;

public enum TestEnum {
//    RED,WHITE,GREEN,BLACK;
    RED(0, "RED"), WHITE(1, "WHITE"), GREEN(2, "GREEN"), BLACK(3, "BLACK");

    public int ordinal;
    public String color;

    private TestEnum(int ordinal, String color){
        this.ordinal = ordinal;
        this.color = color;
    }

    public static void main(String[] args) {
//        TestEnum testEnum = RED;
//        switch(testEnum){
//            case RED:
//                System.out.println("RED");
//                break;
//            case BLACK:
//                System.out.println("BLACK");
//                break;
//            case GREEN:
//                System.out.println("GREEN");
//                break;
//            case WHITE:
//                System.out.println("WHITE");
//                break;
//            default:
//                System.out.println("No Match...");
//                break;
//        }
        TestEnum[] testEnums = TestEnum.values();
        for(int i = 0; i < testEnums.length; i++){
            System.out.println(testEnums[i] + ":" + testEnums[i].ordinal());
        }
        TestEnum testEnum = TestEnum.valueOf("WHITE");
        System.out.println(testEnum);

        System.out.println(WHITE.compareTo(GREEN));
    }
}
