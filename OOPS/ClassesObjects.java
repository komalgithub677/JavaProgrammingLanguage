public class ClassesObjects {
    public static void main(String[] args) {
        pen p1 = p1.new ();
        p1.setcolor("Blue");
        System.out.println(p1.color);
        pen p2 = new pen();
        p2.setTip(5);
        System.out.println(p2.color);

        bankaccount myAcc = new bankaccount();
        myAcc.username = "Shradhha khapra";
        myAcc.setPassword("abcdefghi");

    }

    class pen {
        String color;
        int tip;

        void setcolor(String newcolor) {
            color = newcolor;
        }

        void setTip(int newTip) {
            tip = newTip;
        }

    }

    class bankaccount {
        public String username;
        private String password;

        public void setPassword(String pwd) {
            password = pwd;

        }
    }

}