package sio.devoir1;

import com.sun.source.tree.Tree;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import sio.devoir1.model.Equipe;
import java.net.URL;
import java.util.HashMap;
import java.util.ResourceBundle;
import java.util.TreeMap;

public class Devoir1Controller implements Initializable
{
    // Clé = Nom du tournoi
    // Value = Une TreeMap qui stocke :
    // Clé = nom de l'équipe
    // Value = l'objet EQUIPE avec ses scores
    private HashMap<String, TreeMap<String, Equipe>> tournois;

    @javafx.fxml.FXML
    private TextField txtScore;
    @javafx.fxml.FXML
    private Label lblResultat;
    @javafx.fxml.FXML
    private TextField txtEquipe;
    @javafx.fxml.FXML
    private TreeView tvTournois;
    @javafx.fxml.FXML
    private ComboBox cbTournois;
    @javafx.fxml.FXML
    private ComboBox cbEquipes;

    @Override
    public void initialize(URL location, ResourceBundle resources)
    {
        tournois = new HashMap<>();
        chargerDonnees();
        // À vous de jouer

        cbTournois.getItems().addAll(tournois.keySet());

    }

    private void chargerDonnees()
    {
        // Voici au départ le jeu d'essais

        // 2 tournois : Robotique et Cyber
        tournois.put("Robotique", new TreeMap<>());
        tournois.put("Cyber", new TreeMap<>());

        // Les 3 équipes du tournoi "Robotique"
        Equipe e1 = new Equipe("Team Eclipse");
        e1.getScores().add(50);
        e1.getScores().add(40);
        e1.getScores().add(30);

        Equipe e2 = new Equipe("Team Alpha");
        e2.getScores().add(20);
        e2.getScores().add(25);
        e2.getScores().add(35);

        Equipe e3 = new Equipe("Team Nova");
        e3.getScores().add(60);
        e3.getScores().add(10);

        tournois.get("Robotique").put(e1.getNom(), e1);
        tournois.get("Robotique").put(e2.getNom(), e2);
        tournois.get("Robotique").put(e3.getNom(), e3);

        // Les 2 équipes du tournoi "Cyber"
        Equipe e4 = new Equipe("Phoenix");
        e4.getScores().add(35);
        e4.getScores().add(45);

        Equipe e5 = new Equipe("Titans");
        e5.getScores().add(50);
        e5.getScores().add(40);

        tournois.get("Cyber").put(e4.getNom(), e4);
        tournois.get("Cyber").put(e5.getNom(), e5);
    }

    private void chargerTreeView()
    {
        // À vous de jouer


        TreeItem racine = new TreeItem("Tournois");
        racine.setExpanded(true);

        for (String nomTournoi : tournois.keySet())
        {

            TreeItem noeudTournoi = new TreeItem(nomTournoi);
            noeudTournoi.setExpanded(true);

            for (Equipe uneEquipe : tournois.get(nomTournoi).values())
            {

                TreeItem noeudEquipe = new TreeItem(uneEquipe.getNom()+ " : " + uneEquipe.getTotalPoints() +" points");
                noeudTournoi.getChildren().add(noeudEquipe);

            }

            racine.getChildren().add(noeudTournoi);

        }
        tvTournois.setRoot(racine);

    }

    private void chargerEquipes()
    {
        // À vous de jouer

        cbEquipes.getItems().clear();
        if(cbTournois.getSelectionModel().getSelectedItem() != null)
        {
            String nomTournoi = cbTournois.getSelectionModel().getSelectedItem().toString();

            cbEquipes.getItems().addAll(tournois.get(nomTournoi).keySet());


        }

    }

    @javafx.fxml.FXML
    public void ajouterEquipe(ActionEvent actionEvent)
    {
        // À vous de jouer

        String tournoi =cbTournois.getValue().toString();

        String equipe = txtEquipe.getText();

        Equipe e =new Equipe(equipe);
        tournois.get(tournoi).put(equipe, e);


        chargerTreeView();

    }

    @javafx.fxml.FXML
    public void ajouterScore(ActionEvent actionEvent)
    {
        // À vous de jouer


        String tournoi = cbTournois.getValue().toString();
        String equipe = cbEquipes.getValue().toString();

        int score = Integer.parseInt(txtScore.getText());


        tournois.get(tournoi).get(equipe).getScores().add(score);


        chargerTreeView();



    }

    @javafx.fxml.FXML
    public void calculTotalTournoi(ActionEvent actionEvent)
    {
        // À vous de jouer

        String tournoi = cbTournois.getValue().toString();

        int total = 0;

        for(Equipe e : tournois.get(tournoi).values())
        {
            total += e.getTotalPoints();


        }

        lblResultat.setText("Le score totale du tournoi est de " + total);

    }

    @javafx.fxml.FXML
    public void meilleureEquipe(ActionEvent actionEvent)
    {
        // À vous de jouer
        Equipe meilleur = null;

        for(TreeMap<String, Equipe> tournoi : tournois.values())
        {

            for (Equipe e : tournoi.values())
            {
                if (meilleur == null)
                {

                    meilleur = e;

                }
                else if(e.getTotalPoints()> meilleur.getTotalPoints())
                {
                    meilleur = e;

                }

            }


        }

        lblResultat.setText("La meilleur équipe est " + meilleur.getNom() + " avec " + meilleur.getTotalPoints());



    }

    @javafx.fxml.FXML
    public void renommerEquipe(ActionEvent actionEvent)
    {
        // À vous de jouer

        String tournoi = cbTournois.getValue().toString();


        String ancienNom = cbEquipes.getValue().toString();

        String nouveauNom = txtEquipe.getText();

        Equipe e = tournois.get(tournoi).get(ancienNom);

        tournois.get(tournoi).remove(ancienNom);

        e.setNom(nouveauNom);

        tournois.get(tournoi).put(nouveauNom, e);

        chargerTreeView();
        chargerEquipes();



    }

    @javafx.fxml.FXML
    public void chargerEquipes(ActionEvent actionEvent)
    {

        chargerEquipes();
        // À vous de jouer
    }
}
