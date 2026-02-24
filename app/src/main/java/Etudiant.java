import android.widget.Button;
import android.widget.EditText;

import java.util.ArrayList;

public class Etudiant {
    DatabaseHelper db;
    ArrayList<Etudiant> listeEtudiants;

    EditText etId, etNom, etAge;
    Button btnAjouter, btnAfficher, btnModifier, btnSupprimer;

    private int id;
    private String nom;
    private String age;

    public Etudiant(int id, String nom, String age) {
        this.id = id;
        this.nom = nom;
        this.age = age;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getAge() { return age; }

    public void setNom(String nom) { this.nom = nom; }
    public void setAge(String age) { this.age = age; }
}