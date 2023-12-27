description :

// /* == A FAIRE

# Lancement de jeu :

    - affichage Menu
    - appuie bouton jouer
    - joueur contre joueur

    - Parametrage : Play JCJ()
    - Main : initializeGame(false, false)
    - Main : StartGame()

    - Show : NextTurn() // Turn a monster
    - Show : afficherLabyrinthe() // Aux Monstre

    - MonsterVue : afficherScene() // scene du monstre afficher

# Tour du Monstre :

Clique sur une case

    - Case : isValidMove(this.cell.getCoordinate())
    - Monster : notifyObservers(Coordinate)
    - MonsterVue : update {
        Changement case:

        /* Afficher Vue Hunter en envoyant signal au Main
    }

# Tour du Hunter :