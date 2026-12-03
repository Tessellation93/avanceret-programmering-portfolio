Autopiloten der kører i ring

Programmet finder ud af, om en rute gennem rum har en ring, hvor ringen starter, og hvor lang den er. Ruten er en linkedlist, hvor hvert rum er en node med et navn og en next-forbindelse.

Sådan kører du programmet

Gå ind i mappen src og kompilér:

    cd floyd/src
    javac Rum.java Floyd.java FloydStille.java Logbog.java Tilfaelde.java Sammenlign.java

Kør derefter de tre programmer, ét ad gangen:

    java Floyd
    java Tilfaelde
    java Sammenlign

Floyd viser opgave 1, 2 og 3 trin for trin. Tilfaelde viser de fire specialtilfælde. Sammenlign måler Floyd mod HashSet. Outputtet fra en kørsel ligger i mappen output.

Hvad filerne gør

Rum.java er en node med et navn og en next. Floyd.java er algoritmen med udskrift af hvert trin. FloydStille.java er den samme algoritme uden udskrift, så den kan køre på en million rum. Logbog.java er versionen med HashSet. Tilfaelde.java kører specialtilfældene. Sammenlign.java bygger store stationer og måler tid og hukommelse.

Opgave 1 og 2

Skildpadden flytter ét rum ad gangen og haren to. Begge starter i A, og vi sammenligner først, efter de har flyttet sig. På stationen mødes de i D efter tre iterationer. Når den ene markør lægges tilbage i A, og begge flytter ét rum ad gangen, mødes de i C efter to trin. C er ringens første rum. Ringen er C, D og E, så den er 3 rum lang, og halen (A og B) er 2 rum lang.

Opgave 3

Når E peger på F i stedet for C, ender haren uden for ruten, og programmet siger, at der ingen ring er.

En tom rute (head er null): løkken kører slet ikke, fordi haren er null, og programmet siger, at der ingen ring er.

Ét rum der peger på sig selv: efter første iteration står begge markører i A. Ringen er 1 rum lang, og halen er 0.

To rum med samme navn: markørerne sammenlignes med == og ikke med navnene. Efter første iteration står de begge i et rum, der hedder B, men det er to forskellige rum, så de har ikke mødt hinanden. Havde vi sammenlignet navne, ville programmet have stoppet for tidligt. De mødes først efter iteration 2.

Uden ring og lige antal rum: haren ender i intet, når den hopper ud over det sidste rum. Uden ring og ulige antal rum: haren står i det sidste rum, og dets next er null, så løkken stopper. Begge steder er svaret, at der ingen ring er.

Opgave 4

HashSet-versionen husker hvert rum, den har været i, og siger ring, når add giver false, altså når rummet allerede er i sættet. Jeg byggede stationer med 1.000 op til 1.000.000 rum med ringen i midten og målte begge versioner (se output/sammenlign_output.txt). Floyd var cirka 10 til 20 gange hurtigere ved 1.000.000 rum, og HashSet brugte omkring 30 til 40 MB ekstra hukommelse, mens Floyd næsten ingen brugte.

Begge versioner bruger O(n) tid, fordi de i værste fald går hele ruten igennem. HashSet er langsommere, fordi hvert rum skal hashes og lægges i sættet. Forskellen i hukommelse er den vigtigste: HashSet bruger O(n) hukommelse, fordi den gemmer op til n rum, mens Floyd bruger O(1), fordi den kun har to referencer, lige meget hvor lang ruten er.

Opgave 5

Floyd bygger på, at hvert rum har højst én udgang, så der kun er én vej at følge. Hvis B har to døre, én til C og én til F, kan skildpadden og haren vælge forskellige veje. Går markørerne ind i F og ender i intet, siger programmet, at der ingen ring er, selvom ringen C, D og E findes på den anden gren. Floyd kan derfor ikke bruges direkte på en graf, hvor et rum kan have flere forbindelser.
