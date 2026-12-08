package fr.cyu.campusexplorer;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.core.splashscreen.SplashScreen;

import java.util.List;

import fr.cyu.campusexplorer.data.Place;
import fr.cyu.campusexplorer.data.Places;

/*Ecran d'accueil de l'application.Permet d'accéder à la carte, de choisir une catégorie et de découvrir quelques lieux du campus.
 */
public class MainActivity extends BaseActivity {

    /** l'ecran de lancement reste au moins ce temps, sinon il disparait avant qu'on le voie */
    private static final long SPLASH_MIN_MS = 700;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // AVANT super.onCreate : affiche l'ecran de lancement jaune, puis applique le theme de l'accueil
        SplashScreen splash = SplashScreen.installSplashScreen(this);
        if (savedInstanceState == null) {
            // seulement au lancement, pas apres une rotation de l'ecran
            long shownAt = SystemClock.uptimeMillis();
            splash.setKeepOnScreenCondition(() -> SystemClock.uptimeMillis() - shownAt < SPLASH_MIN_MS);
        }
        super.onCreate(savedInstanceState);
<<<<<<< HEAD
         // Charge la mise en page de l'écran d'accueil.
=======
        // le layout XML devient l'arbre de vues de l'ecran ; findViewById y retrouve les vues par id
>>>>>>> 58db27830474fe0a17b923897109db5f9a819ca2
        setContentView(R.layout.activity_main);
            // Ajuste l'écran pour que son contenu ne passe pas sous les barres système.
        applySystemBarInsets(findViewById(R.id.root), findViewById(R.id.bottom_nav));
         // Configure la navigation du bas en indiquant que l'accueil est sélectionné.
        
        setupBottomNav(Tab.HOME);
// Les deux boutons ouvrent la carte avec tous les lieux
        findViewById(R.id.btn_explore).setOnClickListener(v -> openMap(null, -1));
        findViewById(R.id.btn_see_all).setOnClickListener(v -> openMap(null, -1));
            // Ouvre l'écran qui contient les lieux enregistrés.
        findViewById(R.id.btn_saved).setOnClickListener(v -> openTab(SavedActivity.class));
// Ajoute les cartes des catégories et les lieux de la section découverte.
        fillCategories();
        fillDiscovery();
    }

    /** Ajoute les quatre catégories à l'écran d'accueil.
     * Chaque carte permet d'ouvrir la carte avec la catégorie correspondante.*/

    private void fillCategories() {
          // Récupère la grille dans laquelle les cartes seront affichées.
        GridLayout grid = findViewById(R.id.category_grid);
           // Permet de créer les cartes à partir de leur fichier XML.
        LayoutInflater inflater = getLayoutInflater();
           // Ajoute chaque catégorie avec son texte, son icône et sa position.
        addCategory(grid, inflater, Place.Category.BUILDINGS, R.string.cat_buildings, 0);
        addCategory(grid, inflater, Place.Category.LIBRARY, R.string.cat_library, 1);
        addCategory(grid, inflater, Place.Category.FOOD, R.string.cat_food, 2);
        addCategory(grid, inflater, Place.Category.SERVICES, R.string.cat_services_long, 3);
    }

<<<<<<< HEAD
       /*Crée une carte de catégorie et la place dans la grille.Son apparence et son comportement dépendent de la catégorie choisie.
     */

    private void addCategory(GridLayout grid, LayoutInflater inflater, Place.Category category,
                             @StringRes int label, int index) {
           // Crée une carte à partir du layout XML, sans l'ajouter tout de suite à la grille.                      
=======
    /**
     * Cree une carte de categorie a partir de item_category.xml et la place dans la grille.
     *
     * @param index position 0 a 3 : ligne = index / 2, colonne = index % 2 (grille 2 x 2)
     */
    private void addCategory(GridLayout grid, LayoutInflater inflater, Place.Category category,
                             @StringRes int label, int index) {
        // inflate(layout, parent, false) : la vue prend les parametres du parent sans y etre
        // encore ajoutee ; on l'ajoute nous-memes avec grid.addView a la fin
>>>>>>> 58db27830474fe0a17b923897109db5f9a819ca2
        View card = inflater.inflate(R.layout.item_category, grid, false);
         // Affiche le nom et l'icône correspondant à la catégorie.
        ((TextView) card.findViewById(R.id.category_label)).setText(label);
        ((ImageView) card.findViewById(R.id.category_icon)).setImageResource(category.icon);
        // Chaque catégorie possède une couleur de fond différente pour son cercle ( on alterne pour les couleurs)
        int[] soft = {R.color.cyan_soft, R.color.yellow_soft, R.color.green_soft, R.color.cyan_soft};
        card.findViewById(R.id.category_circle).setBackgroundTintList(
                ColorStateList.valueOf(ContextCompat.getColor(this, soft[index])));

        // 2 colonnes de largeur egale, 9dp d'ecart (gap: 9px)
        // conversion dp -> pixels : pixels = dp x densite de l'ecran (ex. 9 x 2,625 = 24 px)
        int gap = Math.round(9 * getResources().getDisplayMetrics().density);
           // Place les cartes sur deux colonnes de même largeur.
        // La division donne la ligne et le modulo donne la colonne.
        GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                GridLayout.spec(index / 2), GridLayout.spec(index % 2, 1f));
               // La largeur est répartie automatiquement entre les deux colonnes.     
        params.width = 0;
        params.setMargins(index % 2 == 0 ? 0 : gap / 2, index < 2 ? 0 : gap,
                index % 2 == 0 ? gap / 2 : 0, 0);
        card.setLayoutParams(params);

        card.setOnClickListener(v -> openMap(category, -1));
        grid.addView(card);
    }

  /*Affiche les trois premiers lieux dans la section découverte. Chaque lieu est présenté avec un numéro, sa catégorie et sa description.
     */
    private void fillDiscovery() {
         // Récupère le conteneur dans lequel les cartes des lieux seront ajoutées.

        LinearLayout list = findViewById(R.id.discovery_list);
         // Récupère la liste des lieux disponibles dans l'application.
        List<Place> places = Places.all();
          // Les numéros des trois lieux utilisent chacun une couleur différente.
        int[] colors = {R.color.yellow, R.color.number_green, R.color.number_cyan};
           // Affiche au maximum trois lieux, sans dépasser le nombre de lieux disponibles.
        for (int i = 0; i < 3 && i < places.size(); i++) {
                // Récupère le lieu correspondant à la position actuelle.
            Place place = places.get(i);
             // Crée une carte à partir du layout prévu pour la section découverte.
            View card = getLayoutInflater().inflate(R.layout.item_discovery, list, false);
            TextView number = card.findViewById(R.id.place_number);
            number.setText(getString(R.string.place_number, i + 1));
            number.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, colors[i])));
            ((TextView) card.findViewById(R.id.place_category)).setText(place.shortCategory);
            ((TextView) card.findViewById(R.id.place_name)).setText(place.name);
            ((TextView) card.findViewById(R.id.place_description)).setText(place.description);
            card.setOnClickListener(v -> openMap(null, place.id));
            list.addView(card);
        }
    }

<<<<<<< HEAD
    /*Intent explicite vers la carte. L'identifiant du lieu (ou la categorie) voyage.Ouvre la carte en lui transmettant éventuellement une catégorie ou un lieu précis.Ces informations permettront à MapActivity d'adapter ce qu'elle affiche.*/

=======
    /**
     * Intent explicite vers la carte. L'identifiant du lieu (ou la categorie) voyage
     * dans les extras, comme le prevoit la declaration du projet.
     *
     * @param category categorie a filtrer, ou null pour toutes ; lue par MapActivity.handleIntent
     * @param placeId  lieu dont ouvrir la fiche, ou -1 pour aucun
     */
>>>>>>> 58db27830474fe0a17b923897109db5f9a819ca2
    private void openMap(Place.Category category, int placeId) {
            // Prépare la navigation vers l'écran de la carte.
        Intent intent = new Intent(this, MapActivity.class);
         // Si la carte existe déjà dans la pile des écrans, elle est ramenée au premier plan.
        intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
         // Transmet la catégorie uniquement si une catégorie a été sélectionnée.
        if (category != null) intent.putExtra(MapActivity.EXTRA_CATEGORY, category.key);
           // Transmet l'identifiant uniquement si un lieu précis a été sélectionné.
        if (placeId > 0) intent.putExtra(MapActivity.EXTRA_PLACE_ID, placeId);
        // Lance l'écran de la carte avec les informations préparées.
        startActivity(intent);
        // Passe à la carte sans afficher d'animation de transition.
        noTransition();
    }
}
