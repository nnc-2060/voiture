Donne : 30 minute (Attente) / 20 Km/h(vitesse moyenne)
### Cas initial : Nbclient <= nbPLace (1 voiture disponible)

# S'il sont arriver en meme temps
# il y a aussi l'attente des nouvelle arriver avec le temps attente(si leur nbpassager est inferieur a ce qui reste ou egale, il peut attendre les 30 minutes)

### cas  : Pluisieur voiture compatibles disponibles
#### _ 1 _ min nbPlaces >= nbclients
#### _ 2 _ si le condition 1 (meme nb de place) est eu mais il y a deux voiture ou plus ,le minimum de nbtraject est pris
#### _ 3 _ si le condition 1  et 2(il ont le meme nombre de traject) est eu mais il y a deux voiture ou plus, le voiture ayant le gasoil est priorise
#### _ 4 _ si le condition 1,2 et 3(si il ont le meme gasoil) est eu mais il y a deux voiture ou plus,  le reste des nbplaces plus petit est pris
####   5 _ si toutes les 4 condition sont eules meme, la place sera random c'est a dire l'un des deux voitures

# Apres, sur le chemin vers les hotels des reserveur dans le voiture, le plus petit des chemin est pris, comme TNR -> H1(si H1 est cours), H1 -> H3(car c'est le plus cours) H3 -> H2(plus cours) enfin, le chemin du retour ou H2 -> TNR(retour au aeroport), comme il y a la vitesse moyenne qui est par heure, on peut savoir combien de temps il ira delivre ces passager 