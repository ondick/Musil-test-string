public class Uzivatel {
    private String jmeno;
    private String prijmeni;
    private String datumNarozeni;
    private String email;
    private String heslo;

    public Uzivatel(String jmeno, String prijmeni, String datumNarozeni, String email, String heslo) {
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
        this.datumNarozeni = datumNarozeni;
        this.email = email;
        this.heslo = heslo;
    }

    public String getJmeno() {
        return jmeno;
    }

    public String getPrijmeni() {
        return prijmeni;
    }

    public String getDatumNarozeni() {
        return datumNarozeni;
    }

    public String getEmail() {
        return email;
    }

    public String getHeslo() {
        return heslo;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public void setPrijmeni(String prijmeni) {
        this.prijmeni = prijmeni;
    }

    public void setDatumNarozeni(String datumNarozeni) {
        this.datumNarozeni = datumNarozeni;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setHeslo(String heslo) {
        this.heslo = heslo;
    }

    @Override
    public String toString() {
        return "Jmeno: "+jmeno+", Prijmeni: "+prijmeni+", Datum narozeni: "+datumNarozeni+", Email: "+email+", Heslo: "+heslo;
    }
    public void spravneJmeno(){

        StringBuffer sb2 = new StringBuffer(getJmeno());
        StringBuffer noveJmeno = new StringBuffer("");
        for(int i=0;i<sb2.length();i++) {
            if(Character.isLetter(sb2.charAt(i))||Character.isWhitespace(sb2.charAt(i))) {
                noveJmeno.append(sb2.charAt(i));
            }
        }

        setJmeno(noveJmeno.toString());

    }

    public void spravnePrijmeni(){
        StringBuffer sb = new StringBuffer(getPrijmeni());
        String novePrijmeni = "";
        for(int i=0;i<sb.length();i++) {
            if(Character.isLetter(sb.charAt(i))) {
                novePrijmeni = novePrijmeni+sb.charAt(i);
            }
        }
        setPrijmeni(novePrijmeni);
    }

    //musi to uzivatel napsat ve spravnem formatu
    public void spravneDatumNarozeni(){
        StringBuffer sb = new StringBuffer(getDatumNarozeni());
        String rok ="";
        boolean prave = true;
        for(int i=6;i<sb.length();i++) {
            rok=rok+sb.charAt(i);
        }
        //if (rok<=)
    }

    public void generaceMail(String meno, int cislo){
        StringBuffer sb = new StringBuffer(meno);
        StringBuffer novyMail = new StringBuffer("");
        novyMail.append(sb.substring(0,3));
        for(int i=0;i<sb.length();i++) {
            if(sb.charAt(i)==' ') {
                novyMail.append(sb.substring(i+1,i+4));
            }
        }
        novyMail.append(cislo);
        novyMail.append("@firma.com");

        System.out.println(novyMail);
    }

    public void zastreniEmail(){
        StringBuffer sb = new StringBuffer(getEmail());
        StringBuffer noveEmail = new StringBuffer("");
            noveEmail.append(sb.substring(0,2));
            for(int i=2;i<sb.length();i++) {
                if(sb.charAt(i)=='@') {
                    for(int j=2;j<sb.indexOf("@");j++) {
                        noveEmail.append("*");
                    }
                    noveEmail.append(sb.charAt(i));
                    noveEmail.append(sb.charAt(i+1));
                }
                if (sb.charAt(i)=='.') {
                    for(int j=sb.indexOf("@")+1;j<sb.indexOf(".")-2;j++) {
                        noveEmail.append("*");
                    }

                    noveEmail.append(sb.substring(i-1,sb.length()));
                }
            }
            setEmail(noveEmail.toString());
    }
}
