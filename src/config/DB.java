package config;

import java.sql.*;

import static config.Constants.*;

public class DB {
    private Connection cnx; //Pour la connexion à la base de données
    private PreparedStatement pstm; //Pour les requetes préparées
    private ResultSet rs; //Pour les résultats des requétes de type consultation (SELECT)
    private int ok; //Pour les résultats des requétes de type mise à jour (INSERT INTO, UPDATE et DELETE)

    private void connect(){
        try {
            Class.forName(DRIVER);// Charge le driver JDBC
            cnx = DriverManager.getConnection(URL, USER, PASSWORD);// Établit la connexion
            System.out.println("Connected to database successfully");
        }catch(Exception e){
            System.out.println("Error in connecting to database."+e.getMessage());
            e.printStackTrace();
        }
    }

    //- Crée une PreparedStatement. C’est une requête SQL précompilée avec des “?” comme paramètres.
    public void initPrepar(String sql){/*Ouvre une connexion.Prépare une requête SQL avec paramètres (?) et la stocke dans pstm*/
        try{
            connect();
            pstm = cnx.prepareStatement(sql);
        }catch (Exception e){
            e.printStackTrace();//Ici, on affiche la trace de l’erreur avec e.printStackTrace() (utile pour le débogage).

        }
    }

    //- Exécute une requête de type lecture (SELECT) et retourne un ResultSet (cursor sur les lignes).
    public ResultSet executeSelect(){
        rs = null;
        try{
            rs = pstm.executeQuery();
        }catch (Exception e){
            e.printStackTrace();
        }
        return rs;
    }
     //- Exécute une mise à jour (INSERT, UPDATE, DELETE) et retourne un entier (nombre de lignes affectées).

    public int executeMaj(){
        try{
            ok = pstm.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }
        return ok;
    }

    //- Ferme la connexion proprement. Indispensable pour éviter les fuites de ressources.
    public void closeConnection(){
        try{
            if (cnx != null)//Vérifie que la connexion existe
                cnx.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    //- Donne accès à la PreparedStatement pour setter les paramètres.
    public PreparedStatement getPstm() {
        return pstm;
    }

}