Sovellusta avattaessa näkyy oletus tehtävälista (lähimmäiset tehtävät opinnoissani).

Tehtäviä voi merkitä tehdyksi ja painikkeesta näyttää vain tehdyt tehtävät. Lisäksi pystyy tehtäviä suodattaa päivämäärän mukaan.
Käyttäjä voi lisätä tehtävän kuvauksineen. Oletuksena sovellus lisää 'New task...' nimisen tehtävän. Lisätyt tehtävät eivät tallennu, vaan sovelluksen käynnistäessä uudelleen näkyvät taas oletustehtävät.

Datamalli

Task - int id, string title, string description, LocalDate dueDate, int priority, boolean done

Task dataluokka säilöö tiedon tehtävän nimestä, selityksestä, päiväyksestä, tärkeydestä, sekä 
tilasta (tehty vai tekemättä).

Funktiot

- addTask - Lisää tehtävän
- toggleDone - Tehtävän tilan muuttaminen tehtyksi ja tekemättömän välillä
- filterByDone - Suodattaa tehdyt tehtävät
- sortByDueDate - Lajittelee tehtävät päiväyksen mukaan
- removeTask - Poistaa tehtävän

