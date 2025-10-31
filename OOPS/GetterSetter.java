public class GetterSetter {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.setColor("blue");
        System.out.println(p1.getcolor());
        p1.setTip(5);
        System.out.println(p1.getTip());
        // p1.setcolor ("yellow")
        p1.setColor("yellow");
        System.out.println(p1.getColor());
    }

}

class pen {
    private String color;

    String getColor() {
        return color;
    }

    void setColor(String color) {
        this.color = color;
    }

    private int tip;

    int getTip() {
        return this.tip;
    }

    void setTip(int tip) {
        this.tip = tip;
    }

}
