RSA Escape Room

Et lille spil i fem niveauer, hvor man gennem RSA's trin finder en adgangskode og slipper ud. Algoritmerne er skrevet i Java, og brugerfladen er en webside.

Sådan kører du programmet

Gå ind i mappen src, kompilér og kør testene:

    cd rsa/src
    javac Rsa.java Spil.java Server.java RsaTest.java SpilTest.java
    java RsaTest
    java SpilTest

Start spillet og åbn derefter http://localhost:8080 i en browser:

    java Server

Stop serveren med Ctrl+C. Eksempel på en løsning: p = 17, q = 19, e = 5, d = 173, adgangskoden står i den dekrypterede besked.

Opbygning

Algoritmer og brugerflade er adskilt. Rsa.java indeholder RSA-algoritmerne og kender intet til spillet. Spil.java indeholder spillets regler (er p og q primtal, er e gyldig, passer d). Server.java er en lille webserver, der kun sender kald videre til Spil og Rsa. web/index.html er brugerfladen. Brugerfladen og serveren er lavet med hjælp fra en AI, som opgaven tillader.

Algoritmerne og deres kompleksitet

Primtalstjek prøver at dividere med 2, 3, 4 og så videre op til kvadratroden af tallet. Det er O(√n). Til store tal bruges i praksis Miller-Rabin, som er langt hurtigere.

Største fælles divisor bruger Euklids algoritme: gcd(a, b) er det samme som gcd(b, a mod b), indtil resten er nul. Det er O(log n), fordi tallene hurtigt bliver mindre. Vi bruger den til at tjekke, at e og φ(n) ikke har fælles divisorer.

Modulær potens beregner base^eksponent mod modulus ved at kvadrere basen og halvere eksponenten. Det er O(log e) trin. Alternativet er at gange basen med sig selv e gange, som er O(e), og som desuden ville give kæmpestore mellemresultater. Her tager vi rest efter hvert trin, så tallene aldrig bliver større end n².

Modulær invers finder d ved at prøve d = 1, 2, 3 og så videre, til (e × d) mod φ(n) er 1. Det er O(φ(n)), men nemt at forstå og fint til små tal. Det hurtigere alternativ er udvidet Euklid, som er O(log φ(n)), og som man ville bruge til store nøgler.

Hvorfor RSA, og hvad er alternativet

RSA er asymmetrisk: den offentlige nøgle krypterer, og kun den private nøgle dekrypterer, så to personer kan kommunikere uden først at dele en hemmelighed. Sikkerheden hviler på, at det er nemt at gange to store primtal, men meget svært at finde dem igen ud fra produktet n. I spillet bruger vi små primtal, så n kan faktoriseres på et øjeblik, og spillet er kun en demonstration og ikke sikkert.

Symmetrisk kryptering, fx AES, bruger samme nøgle til at kryptere og dekryptere. Den er meget hurtigere end RSA, men afsenderen og modtageren skal på forhånd have delt nøglen på en sikker måde. I praksis kombinerer man dem: RSA bruges til at sende en AES-nøgle sikkert, og derefter krypteres selve beskederne med AES.

Test

RsaTest tester algoritmerne (primtal, gcd, modulær potens, invers, kryptering og dekryptering) og SpilTest tester spillets regler. Outputtet fra en kørsel ligger i mappen output.
