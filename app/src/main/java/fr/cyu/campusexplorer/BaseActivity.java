package fr.cyu.campusexplorer;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Ce que les 3 ecrans ont en commun ( classe mere) :
  1. le journal du cycle de vie (onCreate, onResume, onPause, onStop) dans Logcat, filtre "Lifecycle";
   2. la barre de navigation du bas ;
   3. les marges pour la barre d'etat et la barre de navigation du systeme.
 */
public abstract class BaseActivity extends AppCompatActivity {

    protected static final String LIFECYCLE = "Lifecycle";

    /** la bare du bas: les 3 onglets */
    protected enum Tab { HOME, MAP, SAVED }

    /*
     * Heritage : MainActivity, MapActivity et SavedActivity heritent de cette classe, donc
     * chacun de leurs callbacks passe aussi par ici (via super.onXxx()). getClass() renvoie la
     * classe reelle : le journal affiche "MapActivity.onPause", pas "BaseActivity.onPause".
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(LIFECYCLE, getClass().getSimpleName() + ".onCreate");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(LIFECYCLE, getClass().getSimpleName() + ".onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(LIFECYCLE, getClass().getSimpleName() + ".onResume");
    }

    @Override
    protected void onPause() {
        Log.d(LIFECYCLE, getClass().getSimpleName() + ".onPause");
        super.onPause();
    }

    @Override
    protected void onStop() {
        Log.d(LIFECYCLE, getClass().getSimpleName() + ".onStop");
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        Log.d(LIFECYCLE, getClass().getSimpleName() + ".onDestroy");
        super.onDestroy();
    }

<<<<<<< HEAD
   /* Since Android 15 (targetSdk 35 and above), the app can draw behind the system bars. We add padding to keep the content from being hidden: at the top of the main layout and at the bottom of the app's navigation bar.
 */
=======
    /**
     * Depuis Android 15 (targetSdk 35 et plus), l'appli dessine sous les barres du systeme.
     * On decale le contenu de la hauteur de ces barres : en haut sur la racine (dont la couleur
     * de fond remplit la zone de la barre d'etat), en bas sur la barre de navigation de l'appli.
     *
     * @param root      la vue racine du layout (R.id.root)
     * @param bottomNav la barre d'onglets (R.id.bottom_nav), qui recoit la marge du bas
     */
>>>>>>> 58db27830474fe0a17b923897109db5f9a819ca2
    protected void applySystemBarInsets(View root, View bottomNav) {
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, 0);
            bottomNav.setPadding(0, 0, 0, bars.bottom);
            return insets;
        });
    }

    // Remplit les 3 onglets, marque celui de cet ecran et branche les clics.
    protected void setupBottomNav(Tab current) {
        setupTab(R.id.nav_home, R.drawable.ic_home, R.string.nav_home, current == Tab.HOME, MainActivity.class);
        setupTab(R.id.nav_map, R.drawable.ic_map, R.string.nav_map, current == Tab.MAP, MapActivity.class);
        setupTab(R.id.nav_saved, R.drawable.ic_bookmark, R.string.nav_saved, current == Tab.SAVED, SavedActivity.class);
    }

<<<<<<< HEAD
    /*Sets up a bottom navigation tab by assigning its icon and label, updating its selected state and handling clicks to open the corresponding screen.*/

=======
    /**
     * Un onglet est un view_nav_item.xml inclus 3 fois dans view_bottom_nav.xml.
     * setSelected(true) active l'etat "selected" des selecteurs color/nav_item.xml (couleur).
     * L'onglet de l'ecran courant n'a pas de clic : on ne rouvre pas l'ecran deja affiche.
     *
     * @param id     identifiant de l'onglet dans le layout
     * @param target l'ecran a ouvrir au clic
     */
>>>>>>> 58db27830474fe0a17b923897109db5f9a819ca2
    private void setupTab(int id, @DrawableRes int icon, @StringRes int label, boolean selected,
                          Class<? extends BaseActivity> target) {
        View tab = findViewById(id);
        ((ImageView) tab.findViewById(R.id.nav_icon)).setImageResource(icon);
        ((TextView) tab.findViewById(R.id.nav_label)).setText(label);
        tab.setSelected(selected);
        tab.setContentDescription(getString(label));
        if (!selected) {
            tab.setOnClickListener(v -> openTab(target));
        }
    }

   /*Opens the requested screen. If the screen already exists in the activity stack, it is brought to the front. instead of creating a new instance. This prevents the back button from going through multiple copies of the same screen.
 */
    protected void openTab(Class<? extends BaseActivity> target) {
        Intent intent = new Intent(this, target);
        intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
        startActivity(intent);
        noTransition();
    }

  /*Supprime l'animation lors du passage d'un écran à un autre, overridePendingTransition est dépréciée depuis Android 14, mais elle fonctionne toujours et reste compatible avec les anciennes versions.
 */
    @SuppressWarnings("deprecation")
    protected void noTransition() {
        overridePendingTransition(0, 0);
    }
}
