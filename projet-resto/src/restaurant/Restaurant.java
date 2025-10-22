package restaurant;

public class Restaurant {

    private Table[] tables;

    public Restaurant(){
        tables = new Table[75];
        for (int i  = 0; i < 75; i++){
            if(i < 30){
                tables[i] = new Table(2,i+1,true);
            } else if (i < 35) {
                tables[i] = new Table(2,i+1,false);
            } else if (i < 65) {
                tables[i] = new Table(4,i+1,true);
            } else {
                tables[i] = new Table(4,i+1,false);
            }
        }
    }
    public int nbTablesOccupees(){
        int cpt = 0;
        for (Table t: tables){
            if(t.isOccupe()){
                cpt++;
            }
        }
        return cpt;
    }
    public int assignerTableDispo(int taille, boolean banquette){
        int numero = 0;
        for (Table t: tables){
            if(!t.isOccupe() && t.getNbPlaces() >= taille && t.isBanquette() == banquette){
                numero = t.getNumero();
                t.setOccupe(true);
                break;
            }
        }
        return numero;
    }
    public boolean verifierSiTableoccupe(int num){
        boolean occupe = false;
        for (Table t: tables){
            if (num == t.getNumero()){
                occupe = t.isOccupe();
                break;
            }
        }
        return occupe;
    }
}
