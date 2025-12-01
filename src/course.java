public class course {
        private String code;
        private String name;
        private int sks;
        private String lecturer;
        private boolean heavy;

        public course(String code, String name, int sks, String lecturer, boolean heavy) {
            this.code = code;
            this.name = name;
            this.sks = sks;
            this.lecturer = lecturer;
            this.heavy = heavy;
        }
    }

    public void setcode(String code){
        System.out.println("Code: ");
    }
    public void setname(String name){
        System.out.println("Nama tidak boleh kosong!");
    }
    public void setsks(String sks){
        System.out.println("Sks: ");
    }
    public void setlecturer(double lecturer){
        System.out.println("Lecturer: ");
    }
    public void setheavy(int heavy){
        System.out.println("Heavy: ");
    }

}


}
