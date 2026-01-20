Sovellusta avattaessa näkyy oletus tehtävälista (lähimmäiset tehtävät opinnoissani).

Tehtäviä voi merkitä tehdyksi ja painikkeesta näyttää vain tehdyt tehtävät. Lisäksi pystyy tehtäviä suodattaa päivämäärän mukaan.
Käyttäjä voi lisätä tehtävän kuvauksineen. Oletuksena sovellus lisää 'New task...' nimisen tehtävän. Lisätyt tehtävät eivät tallennu, vaan sovelluksen käynnistäessä uudelleen näkyvät taas oletustehtävät.

## Datamalli

Task - int id, string title, string description, LocalDate dueDate, int priority, boolean done

Task dataluokka säilöö tiedon tehtävän nimestä, selityksestä, päiväyksestä, tärkeydestä, sekä 
tilasta (tehty vai tekemättä).

## Funktiot

- addTask - Lisää tehtävän
- toggleDone - Tehtävän tilan muuttaminen tehtyksi ja tekemättömän välillä
- filterByDone - Suodattaa tehdyt tehtävät
- sortByDueDate - Lajittelee tehtävät päiväyksen mukaan
- removeTask - Poistaa tehtävän

## Composable-tilanhallinta

Composablen käyttö parantaa sovelluksen testattavuutta. Composable voi ajatella rakennuspalikkoina, joita voi uudelleenkäyttää sovelluksessa. Vain tilan muutoksista riippuvat Composablet piirretään uudelleen. Kirjoitetun koodin määrä on vähäisempää.

## ViewModel

On osa MVVM (Model-View-ViewModel) -arkkitehtuuria, jossa järjestelmän toiminnallisuus erotetaan käyttöliittymästä. Tämä parantaa jälleen testattavuutta. Erityisesti mobiilikehityksessä ViewModelin käyttö on suositeltavaa, sillä se säilyy konfiguraatiomuutoksissaa ja säilyttää sovelluksen tilan vielä paremmin kuin remember-delegaatit. Tyypillinen esimerkki tästä on ruudun kiertäminen, jossa ViewModelin tila säilyy muuttumattomana.