DVG345 – labb 1, Student
UPPGIFTSMILJÖ: aktuella uppgifter är avsiktligt ofärdiga. 
JDK 17+, JUnit 5 för testerna (Eclipse-container). Själva appen saknar externa beroenden. UTF-8.
Eclipse: Import > Existing Projects into Workspace. Kör app.DrawingApp.
JUnit: högerklicka tests-junit > Run As > JUnit Test. Öppna JUNIT.html i webbläsaren.
Kör StarterTest för startmiljön och hela tests-junit för laborationens beteenden.
Python och byggskript behövs inte i studentmiljön.

Aktuella uppgiftsfiler:
src/figures/Circle.java
src/figures/Rectangle.java
src/figures/Square.java
src/app/DemoContent.java

Gestregler labb 2–4: klick/drag flyttar en figur; Shift-klick bygger flermarkering.
Rektanglar och linjer markeras nära kanten, cirklar även på insidan.
En grupp flyttas som ett objekt. Verktygsknappar visar aktivt läge.
labb 2–3 flyttar direkt; Escape avslutar flyttningen utan återställning.
labb 4 förhandsvisar i orange; Escape avbryter utan ändring.

Läs labbbladet och integrationsanvisningen före ändringar.

Studentuppgiften och dess acceptanstest ska initialt misslyckas.

DVG345 – studentstart labb 1 (förslag 2026-10-12)

JDK 17 eller senare. Appen saknar externa bibliotek; testerna använder JUnit 5 i Eclipse. UTF-8.
Eclipse: Import > Existing Projects into Workspace. Välj denna mapp.
Kör app.DrawingApp. JavaSE-17 måste peka på en installerad JDK.

Vid start syns två linjer. Circle, Rectangle och Square är avsiktligt ofärdiga.
Implementera deras konstruktorer och draw, och lägg in dem i DemoContent.
Figure är det gemensamma kontraktet som ni implementerar, inte en basklass.
Ritytan ska inte behöva ändras när en ny figurtyp tillkommer.

Läs i ordning: Figure, DrawingContext, Line, Circle, Rectangle, Square, DemoContent.
Point2 är ett oföränderligt värde (record); figurerna kommer senare att få move.
Ni behöver inte ändra DrawingPanel, AwtDrawingContext eller DrawingApp.
Listan i DemoContent är färdig infrastruktur; generics fördjupas senare.

Kontrollera startmiljön: kör grading.StarterTest med Run As > JUnit Test.
Kör hela tests-junit för uppgiften. CircleTest, RectangleTest och SquareTest
kontrollerar figurernas kontrakt. DemoContentTest kontrollerar att de tre
typerna finns i DemoContent och kan ritas. Uppgiftstesterna ska misslyckas
innan uppgifterna är implementerade. Startkontrollen kan köras separat.
Kör även app.DrawingApp: alla tre figurtyper ska synas i fönstret.
Testerna ersätter inte er förklaring och ert eget test.

Använd Point2 och ritporten; importera inte java.awt i figures.
Cirkel: null centrum avvisas med NullPointerException; icke positiv eller
icke ändlig radie med IllegalArgumentException.
Rektangel: övre vänstra hörnet, positiv ändlig bredd och höjd; beräknade hörn
måste också vara ändliga. Null avvisas som för cirkeln.
Kvadrat: Square(Point2 topLeft, double side), positiv ändlig sidlängd och
ändliga hörn. Fyra lika långa sidor; separat implementation eller komposition.
Inga setters krävs. Square behöver inte ärva från Rectangle.
Rita fyra sidor i valfri ordning/riktning. draw ändrar inte figurens geometri.

Förbered en förklaring: Var finns tillståndet? Var etableras invarianten?
Varför kan ritytan rita er figur utan att känna till dess konkreta klass?
Hur skiljer sig överlagring från att implementera draw-kontraktet?

CodeGrade: lämna hela src/ med paketmappar direkt under, inte enbart figurklasserna.
Om zip används ska src/ ligga direkt i zip-roten. Inga tests/ eller bin/.
Egna tester och CRC-kort används vid seminariet.

Figure extends Drawable. Implementera Point2 getCenter() i Circle, Rectangle och Square.
Centrum härleds ur geometrin; kör CenterTest. Line och Point2.midpoint är givna exempel.
