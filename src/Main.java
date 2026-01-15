void main() {
  Uzivatel uzivatel = new Uzivatel("O5n,dra M5i.chal","M5 .6usil","14.01.2008","musond12@gmail.cz","12345678");

    uzivatel.spravneJmeno();
    uzivatel.spravnePrijmeni();
    uzivatel.spravneDatumNarozeni();
    uzivatel.zastreniEmail();

    System.out.println(uzivatel);

    uzivatel.generaceMail("Pepa Novak",12);








}
