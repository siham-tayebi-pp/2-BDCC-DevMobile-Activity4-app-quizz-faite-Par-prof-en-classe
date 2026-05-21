# 📱 Quiz Application — Documentation Complète

> Application Android de Quiz avec authentification Firebase (Register / Login / Logout)

---

## 📋 Table des Matières

1. [Structure du Projet](#structure-du-projet)
2. [Dépendances](#dépendances)
3. [CircleImageView — Explication Détaillée](#circleimageview)
4. [Firebase — Configuration](#firebase-configuration)
5. [Register.java — Explication Détaillée](#registerjava)
6. [MainActivity.java (Login) — Mise à jour avec Firebase](#mainactivityjava-login)
7. [Question1.java — Page Après Login](#question1java)
8. [Logout — Comment l'Ajouter](#logout)
9. [Résumé des Erreurs à Corriger](#résumé-des-erreurs-à-corriger)

---

## 🗂️ Structure du Projet

```
quiz_application/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/quiz_application/
│   │   │   ├── MainActivity.java       ← Page Login
│   │   │   ├── Register.java           ← Page Register
│   │   │   ├── Question1.java          ← 1ère Question
│   │   │   └── Question2.java          ← 2ème Question...
│   │   └── res/layout/
│   │       ├── activity_main.xml       ← Layout Login
│   │       ├── activity_register.xml   ← Layout Register
│   │       └── activity_question1.xml
│   └── build.gradle                    ← Dépendances
├── build.gradle
└── google-services.json                ← ⚠️ Fichier Firebase (obligatoire)
```

---

## 📦 Dépendances

### `app/build.gradle` — Fichier complet à utiliser

```gradle
plugins {
    id 'com.android.application'
    id 'com.google.gms.google-services'   // ← Plugin Firebase
}

android {
    compileSdk 34

    defaultConfig {
        applicationId "com.example.quiz_application"
        minSdk 24
        targetSdk 34
    }
}

dependencies {
    // Firebase Authentication
    implementation platform('com.google.firebase:firebase-bom:32.7.0')
    implementation 'com.google.firebase:firebase-auth'

    // CircleImageView
    implementation 'de.hdodenhof:circleimageview:3.1.0'

    // AndroidX
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.11.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
}
```

### `build.gradle` (projet — niveau racine)

```gradle
plugins {
    id 'com.google.gms.google-services' version '4.4.1' apply false
}
```

---

## 🔵 CircleImageView

### C'est quoi ?

`CircleImageView` est une bibliothèque Android externe créée par **Henning Dodenhof**.
Elle permet d'afficher une image **en forme de cercle** avec une bordure personnalisable,
ce qui est impossible nativement avec le composant `ImageView` standard d'Android.

### La dépendance

```gradle
implementation 'de.hdodenhof:circleimageview:3.1.0'
```

| Élément | Signification |
|---|---|
| `de.hdodenhof` | L'auteur de la bibliothèque (son identifiant Maven) |
| `circleimageview` | Le nom de la bibliothèque |
| `3.1.0` | La version utilisée |

### Utilisation dans le XML (activity_register.xml)

```xml
<de.hdodenhof.circleimageview.CircleImageView
    android:layout_width="200dp"
    android:layout_height="200dp"
    android:layout_gravity="center"
    android:layout_margin="20dp"
    android:src="@drawable/logo"
    app:civ_border_color="@color/colorPrimaryDark"
    app:civ_border_width="8dp" />
```

| Attribut | Rôle |
|---|---|
| `android:src="@drawable/logo"` | L'image à afficher (le logo de l'app) |
| `app:civ_border_color` | Couleur de la bordure du cercle |
| `app:civ_border_width="8dp"` | Épaisseur de la bordure |
| `android:layout_gravity="center"` | Centre le cercle horizontalement |

> ⚠️ Pour utiliser `app:civ_border_color`, il faut que le namespace `app` soit déclaré
> en haut du fichier XML : `xmlns:app="http://schemas.android.com/apk/res-auto"`

---

## 🔥 Firebase — Configuration

### Étape 1 : Créer un projet Firebase

1. Aller sur [https://console.firebase.google.com](https://console.firebase.google.com)
2. Cliquer sur **"Ajouter un projet"**
3. Donner un nom : ex. `QuizApplication`
4. Désactiver Google Analytics (pas obligatoire)
5. Cliquer sur **"Créer le projet"**

### Étape 2 : Ajouter l'app Android

1. Dans le projet Firebase, cliquer sur l'icône **Android**
2. Entrer le **nom du package** : `com.example.quiz_application`
3. Télécharger le fichier **`google-services.json`**
4. Le placer dans le dossier **`app/`** de votre projet Android Studio

### Étape 3 : Activer l'authentification par Email

1. Dans Firebase Console → **Authentication** → **Sign-in method**
2. Activer **Email/Password**
3. Enregistrer

---

## 📝 Register.java — Explication Détaillée

### Code complet corrigé

```java
package com.example.quiz_application;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class Register extends AppCompatActivity {

    // Déclaration des composants de l'interface
    EditText etMail, etPassword, etPassword1;
    Button bRegister;
    FirebaseAuth myAuth;   // Objet pour gérer l'authentification Firebase

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialise Firebase (obligatoire avant tout appel Firebase)
        FirebaseApp.initializeApp(getApplicationContext());

        // Lier cette classe au fichier XML activity_register.xml
        setContentView(R.layout.activity_register);

        // Récupérer les composants XML par leur ID
        etMail     = (EditText) findViewById(R.id.etEmail);         // Champ email
        etPassword = (EditText) findViewById(R.id.etPassword);      // Champ mot de passe
        etPassword1= (EditText) findViewById(R.id.etPasswordConfirm); // Confirmation mdp
        bRegister  = (Button)   findViewById(R.id.btnRegister);     // Bouton Register

        // Obtenir l'instance FirebaseAuth (singleton — une seule instance partagée)
        myAuth = FirebaseAuth.getInstance();

        // Définir ce qui se passe quand on clique sur le bouton Register
        bRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Lire le texte saisi par l'utilisateur
                String mail      = etMail.getText().toString();
                String password  = etPassword.getText().toString();
                String password1 = etPassword1.getText().toString();

                // ---- Validations ----

                // Vérifier que l'email n'est pas vide
                if (TextUtils.isEmpty(mail)) {
                    Toast.makeText(getApplicationContext(),
                        "Please fill in the required fields",
                        Toast.LENGTH_SHORT).show();
                    return; // Arrêter l'exécution si condition non remplie
                }

                // Vérifier que le mot de passe n'est pas vide
                if (TextUtils.isEmpty(password)) {
                    Toast.makeText(getApplicationContext(),
                        "Please fill in the required fields",
                        Toast.LENGTH_SHORT).show();
                    return;
                }

                // Vérifier que la confirmation n'est pas vide
                if (TextUtils.isEmpty(password1)) {
                    Toast.makeText(getApplicationContext(),
                        "Please confirm your password",
                        Toast.LENGTH_SHORT).show();
                    return;
                }

                // Vérifier que le mot de passe a au moins 6 caractères
                // (exigé par Firebase Authentication)
                if (password.length() < 6) {
                    Toast.makeText(getApplicationContext(),
                        "Password must be at least 6 characters",
                        Toast.LENGTH_SHORT).show();
                    return;
                }

                // Vérifier que les deux mots de passe sont identiques
                if (!password.equals(password1)) {
                    Toast.makeText(getApplicationContext(),
                        "Please enter correct password",
                        Toast.LENGTH_SHORT).show();
                    return;
                }

                // Tout est valide → appeler la méthode d'inscription
                signUp(mail, password);
            }
        });
    }

    /**
     * Méthode qui crée un compte Firebase avec email + mot de passe.
     * Firebase envoie la requête au serveur et nous notifie via un Listener.
     */
    public void signUp(String mail, String password) {
        myAuth.createUserWithEmailAndPassword(mail, password)
            .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {

                    if (task.isSuccessful()) {
                        // ✅ Inscription réussie
                        Toast.makeText(getApplicationContext(),
                            "Registration Successful!",
                            Toast.LENGTH_LONG).show();

                        // Rediriger vers MainActivity (page Login)
                        startActivity(new Intent(Register.this, MainActivity.class));
                        finish(); // Fermer l'activité Register (elle ne sera plus dans la pile)

                    } else {
                        // ❌ Inscription échouée (email déjà utilisé, réseau, etc.)
                        Toast.makeText(getApplicationContext(),
                            "Sign up failed: " + task.getException().getMessage(),
                            Toast.LENGTH_LONG).show();
                    }
                }
            });
    }
}
```

### Schéma du flux Register

```
Utilisateur remplit le formulaire
           ↓
     Clic sur "Register"
           ↓
   Validations locales
   (email vide ? mdp < 6 ? mdp ≠ confirm ?)
           ↓
     signUp(mail, password)
           ↓
  Firebase.createUserWithEmailAndPassword()
           ↓
    ┌──────┴──────┐
  Succès        Échec
    ↓              ↓
MainActivity    Toast d'erreur
(Login page)
```

---

## 🔐 MainActivity.java (Login) — Mise à jour avec Firebase

### ⚠️ Problème dans le code actuel

Le login actuel compare l'email/mot de passe à des valeurs **codées en dur** :

```java
// ❌ MAUVAIS — mot de passe hardcodé
if (eMail.getText().toString().equals("siham") &&
    ePsswd.getText().toString().equals("2026")) {
    // ...
}
```

Cela ne fonctionne que pour un seul utilisateur et n'est **pas sécurisé**.

### ✅ MainActivity.java corrigé avec Firebase

```java
package com.example.quiz_application;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    EditText eMail, ePsswd;
    Button btnLogin;
    TextView txtRegister;
    FirebaseAuth myAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseApp.initializeApp(getApplicationContext());
        setContentView(R.layout.activity_main);

        eMail       = findViewById(R.id.etMail);
        ePsswd      = findViewById(R.id.etPwd);
        txtRegister = findViewById(R.id.txtRegister);
        btnLogin    = findViewById(R.id.btnSignIn);

        myAuth = FirebaseAuth.getInstance();

        // ✅ Vérifier si l'utilisateur est déjà connecté
        // Si oui, passer directement à Question1
        if (myAuth.getCurrentUser() != null) {
            startActivity(new Intent(MainActivity.this, Question1.class));
            finish();
            return;
        }

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String mail     = eMail.getText().toString();
                String password = ePsswd.getText().toString();

                // Validations
                if (TextUtils.isEmpty(mail)) {
                    Toast.makeText(MainActivity.this,
                        "Please enter your email", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(password)) {
                    Toast.makeText(MainActivity.this,
                        "Please enter your password", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Connexion Firebase
                signIn(mail, password);
            }
        });

        // Clic sur "Register" → aller à la page Register
        txtRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), Register.class));
            }
        });
    }

    /**
     * Connexion via Firebase Authentication
     */
    public void signIn(String mail, String password) {
        myAuth.signInWithEmailAndPassword(mail, password)
            .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if (task.isSuccessful()) {
                        // ✅ Connexion réussie → aller à Question1
                        Toast.makeText(getApplicationContext(),
                            "Login Successful!", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(MainActivity.this, Question1.class));
                        finish();
                    } else {
                        // ❌ Connexion échouée
                        Toast.makeText(getApplicationContext(),
                            "Login failed: " + task.getException().getMessage(),
                            Toast.LENGTH_LONG).show();
                    }
                }
            });
    }
}
```

---

## ❓ Question1.java

La page `Question1` s'affiche après un login réussi. Pas de changement nécessaire dans la logique métier. Elle passe le score à `Question2` via un `Intent`.

```java
// Passer le score à la question suivante
Intent i1 = new Intent(getApplicationContext(), Question2.class);
i1.putExtra("score", score);
startActivity(i1);
```

> La page de résultats finale récupère le score avec :
> `int score = getIntent().getIntExtra("score", 0);`

---

## 🚪 Logout — Comment l'Ajouter

### Option 1 : Bouton Logout dans une activité

Dans n'importe quelle activité après le login (par exemple la page de résultats) :

#### Dans le XML (ex: `activity_result.xml`)

```xml
<Button
    android:id="@+id/btnLogout"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:text="Logout"
    android:backgroundTint="#FF0000"
    android:textColor="#FFFFFF" />
```

#### Dans le Java

```java
Button btnLogout = findViewById(R.id.btnLogout);

btnLogout.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        // Déconnecter l'utilisateur de Firebase
        FirebaseAuth.getInstance().signOut();

        // Rediriger vers le Login
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);

        // Ces flags vident la pile d'activités (l'utilisateur ne peut pas revenir en arrière)
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        startActivity(intent);
    }
});
```

### Option 2 : Logout dans le Menu (recommandé)

#### Dans `res/menu/menu_main.xml` (créer le fichier)

```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android">
    <item
        android:id="@+id/action_logout"
        android:title="Logout"
        android:orderInCategory="100" />
</menu>
```

#### Dans l'activité Java

```java
@Override
public boolean onCreateOptionsMenu(Menu menu) {
    getMenuInflater().inflate(R.menu.menu_main, menu);
    return true;
}

@Override
public boolean onOptionsItemSelected(MenuItem item) {
    if (item.getItemId() == R.id.action_logout) {
        FirebaseAuth.getInstance().signOut();
        startActivity(new Intent(this, MainActivity.class));
        finish();
        return true;
    }
    return super.onOptionsItemSelected(item);
}
```

---

## ✅ Résumé des Erreurs à Corriger

### 1. IDs XML vs Java ne correspondent pas

Dans votre `activity_register.xml`, les IDs sont :
```xml
android:id="@+id/etName"          ← existe dans XML
android:id="@+id/etEmail"         ← existe dans XML
android:id="@+id/etPassword"      ← existe dans XML
android:id="@+id/etPasswordConfirm" ← existe dans XML
android:id="@+id/btnRegister"     ← existe dans XML
```

Dans votre `Register.java`, le code utilise :
```java
etMail = findViewById(R.id.etEmail);            // ✅ correspond
etPassword = findViewById(R.id.etPassword);     // ✅ correspond
etPassword1 = findViewById(R.id.etPasswordConfirm); // ✅ correspond
bRegister = findViewById(R.id.btnRegister);     // ✅ correspond
```

> ⚠️ Si vous utilisez les IDs `etMail`, `etPassword1`, `bRegister` dans le Java,
> vous devez mettre **exactement** ces mêmes IDs dans le XML.

### 2. Le champ `etName` n'est pas utilisé dans Register.java

Dans votre XML, il y a un champ **Nom** (`etName`) mais il n'est pas lié dans le Java.
Firebase Authentication ne stocke pas le nom — pour le sauvegarder, il faut utiliser
**Firebase Realtime Database** ou **Firestore** (sujet avancé).

### 3. Login hardcodé à remplacer

```java
// ❌ À supprimer
if (eMail.getText().toString().equals("siham") && ...)

// ✅ Remplacer par
myAuth.signInWithEmailAndPassword(mail, password)...
```

---

## 🗺️ Flux Complet de l'Application

```
Lancement de l'app
       ↓
  MainActivity (Login)
  ┌────────────────────┐
  │  Email + Password  │
  │  [Se connecter]    │
  │  [S'inscrire] ─────┼──→ Register
  └────────────────────┘          │
       ↓ (Login OK)               │ (Register OK)
  Question1                       ↓
       ↓                     MainActivity
  Question2
       ↓
  Question3 ...
       ↓
  ResultActivity
  [Logout] → MainActivity
```

---

## 📌 Points Clés à Retenir

| Concept | Explication |
|---|---|
| `FirebaseAuth.getInstance()` | Récupère l'objet Auth Firebase (singleton) |
| `createUserWithEmailAndPassword()` | Crée un nouveau compte |
| `signInWithEmailAndPassword()` | Connecte un utilisateur existant |
| `signOut()` | Déconnecte l'utilisateur |
| `getCurrentUser()` | Retourne `null` si personne n'est connecté |
| `task.isSuccessful()` | Vérifie si l'opération Firebase a réussi |
| `finish()` | Ferme l'activité courante |
| `TextUtils.isEmpty()` | Vérifie si un champ est vide (null ou "") |
| `return` dans `onClick` | Arrête l'exécution si une validation échoue |
