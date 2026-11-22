Datastrukturer og kompleksitet

Jeg har målt med System.nanoTime() i Java. Hver måling er kørt fem gange, og første kørsel er opvarmning. Tallene svinger fra gang til gang, så det er størrelsen der tæller og ikke de præcise tal. n er antal elementer.


Del 1: arraylist og linkedlist (500.000 elementer)

Målinger, cirka:
get(250000): arraylist 2 til 30 mikrosekunder, linkedlist 1 til 4 millisekunder.
add(250000, 99): arraylist cirka 40 mikrosekunder, linkedlist 1 til 2 millisekunder.
remove(250000): arraylist cirka 50 mikrosekunder, linkedlist cirka 1 millisekund.
add(0, 99) 10.000 gange: arraylist cirka 0,5 sekund, linkedlist cirka 1 millisekund.

Kompleksitet for arraylist: get(i) er O(1), add midt i er O(n), remove midt i er O(n) og add forrest er O(n).
Kompleksitet for linkedlist: get(i) er O(n), add midt i er O(n), remove midt i er O(n) og add forrest er O(1).

En arraylist er bygget på et array, elementerne ligger i en sammenhængende blok. Plads nummer i ligger på adressen start + i × størrelse, så den kan hoppe direkte derhen. Derfor er get(i) O(1).

En linkedlist er en kæde af noder, hvor hver node peger på den næste og den forrige. Der er ingen plads nummer 250.000 at hoppe til, så den må følge pegere fra den nærmeste ende og tælle sig frem. Derfor er get(i) O(n), og midten er det værste sted.

Når man sætter ind eller sletter midt i en arraylist, skal alle elementerne efter pladsen rykkes et hak. Det er O(n). I en linkedlist er selve indsættelsen O(1), fordi man bare ændrer et par pegere, men man skal først finde stedet, og det er O(n). Så samlet er det også O(n).

Overraskende nok var arraylist hurtigere end linkedlist midt i listen, selvom begge er O(n). Et array flytter elementer med en hurtig blokkopiering, mens linkedlist skal følge 250.000 pegere rundt i hukommelsen. Big O siger noget om hvordan tiden vokser, ikke hvem der er hurtigst for en bestemt n.

Når man sætter ind forrest 10.000 gange, skal en arraylist rykke cirka 500.000 elementer hver gang, så det tager cirka et halvt sekund. En linkedlist laver bare en ny node og sætter to pegere, så den bruger kun et par millisekunder.

Begge implementerer List, men de gemmer data forskelligt. Arraylist er bedst når man læser meget på indeks. Linkedlist er bedst når man ofte sætter ind og fjerner i enderne.


Del 2: contains i arraylist og hashset (500.000 elementer)

Målinger, cirka:
Element forrest: arraylist 2 til 10 mikrosekunder, hashset 2 til 5 mikrosekunder.
Element bagerst: arraylist 0,5 til 5 millisekunder, hashset 2 til 3 mikrosekunder.
Element der ikke findes: arraylist 0,5 til 3 millisekunder, hashset 1 til 4 mikrosekunder.

Kompleksitet for arraylist: forrest O(1), bagerst O(n) og findes ikke O(n).
Kompleksitet for hashset: O(1) i alle tre tilfælde.

En arraylist ved ikke hvor et element ligger, så contains kigger på elementerne et ad gangen fra starten. Ligger elementet forrest, er den færdig med det samme. Ligger det bagerst, skal den igennem alle n.

Worst case for listen er når elementet ikke findes. Så skal hele listen igennem, og først til sidst kan den sige nej.

Et hashset bruger elementets hashCode til at regne ud hvilken spand det ligger i, og kigger kun i den spand. Derfor er det O(1) i gennemsnit, uanset hvor elementet ligger, og om det findes. Med en god hashCode havner kun få elementer i samme spand.

For element forrest er listen ikke langsommere end hashset. Fordelen ved hashset kommer først når elementet ikke ligger helt forrest.


Del 3: Comparable, equals og hashCode med treeset og hashset

Koden ligger i Student.java og SetBenchmark.java. Student har et id og et navn, og equals, hashCode og compareTo bruger kun id.

Målinger med 200.000 objekter, cirka:
add: treeset 110 til 145 millisekunder, hashset 20 til 30 millisekunder.
contains: treeset 95 til 125 millisekunder, hashset 8 til 10 millisekunder.
remove: treeset 95 til 115 millisekunder, hashset cirka 10 millisekunder.

Kompleksitet for treeset: tilføj, fjern og find er alle O(log n).
Kompleksitet for hashset: tilføj, fjern og find er alle O(1) i gennemsnit.

Treeset bruger kun compareTo. Det er et sorteret søgetræ, og for at finde, indsætte eller fjerne sammenligner det med noder og går til venstre eller højre. Hver sammenligning halverer området, derfor O(log n). To objekter er ens hvis compareTo giver 0. Treeset bruger ikke equals eller hashCode.

Hashset bruger hashCode til at finde den rigtige spand, og derefter equals til at se om objektet allerede ligger der. Det bruger ikke compareTo.

Det vigtige når man implementerer dem: hvis a.equals(b) er sand, skal a.hashCode() være lig b.hashCode(). Ellers kan to ens objekter ende i forskellige spande, og hashset kan få dubletter eller ikke finde et objekt der ligger der. Derfor overskriver man altid equals og hashCode sammen.

CompareTo bør passe sammen med equals, så compareTo giver 0 hvis og kun hvis equals er sand. Ellers opfører treeset og hashset sig forskelligt for de samme objekter.

HashCode bør kun bruge felter der ikke ændrer sig, her id. Ændres et objekt mens det ligger i et hashset, ligger det i den forkerte spand, og man kan ikke finde det igen.

CompareTo skal også være konsistent. Hvis a er mindre end b og b er mindre end c, så skal a være mindre end c.

Demoen nederst i SetBenchmark viser to forskellige objekter med samme id. Begge sæt ender med størrelse 1.


Del 4: priorityqueue og arraydeque

Objekterne er sat ind i rækkefølgen 5, 1, 4, 2, 3. Priorityqueue giver 1 2 3 4 5, altså det mindste først. Arraydeque som kø giver 5 1 4 2 3, altså det ældste først. Arraydeque som stak giver 3 2 4 1 5, altså det nyeste først.

Kompleksitet:
Priorityqueue: sætte ind O(log n), tage ud O(log n).
Arraydeque som kø: sætte ind O(1) amortized, tage ud O(1).
Arraydeque som stak: sætte ind O(1) amortized, tage ud O(1).

Med en million elementer tog det cirka 0,5 til 0,6 sekunder at tømme en priorityqueue og cirka 1 til 2 millisekunder at tømme en arraydeque. Tiderne for at sætte ind svinger mere.

Amortized betyder at det meste af tiden tager en indsættelse konstant tid. Af og til er det underliggende array fuldt, og så skal det udvides ved at kopiere alle n elementer over i et større array. Den ene indsættelse koster så O(n). Men arrayet fordobles, så det sker meget sjældent, og fordeler man prisen over alle indsættelserne, bliver gennemsnittet O(1).

Hvilket element tager vi ud? Fra en kø tager vi det ældste, fra en stak det nyeste, og fra en priorityqueue det mindste, uanset hvornår det blev sat ind.

Arraydeque ligger i et cirkulært array med to indeks, et for starten og et for slutningen. Den kigger ikke på værdierne. At sætte ind og tage ud er bare at flytte et indeks og læse eller skrive én plads, så det er O(1).

Priorityqueue er en binær heap, et næsten fuldt træ gemt i et array, hvor forælderen altid er mindre end sine børn. Det mindste står derfor altid i toppen. Når man sætter et element ind, lægges det nederst og bobler op til det er på plads. Ved udtag fjernes toppen, det sidste element flyttes op i toppen og synker ned til sin plads. Begge dele er højst træets højde, altså log n skridt. Det er prisen for at det mindste altid står klar.

Forskellen på dem er at arraydeque ordner efter hvornår elementerne kom ind, mens priorityqueue ordner efter værdi. Så priorityqueue skal holde orden hver gang der kommer noget nyt, og det koster O(log n). I Dijkstra og A* skal vi have den billigste node først, derfor priorityqueue. I BFS og DFS er rækkefølgen bare ankomsttidspunktet, derfor er arraydeque nok, som kø til BFS og som stak til DFS.
