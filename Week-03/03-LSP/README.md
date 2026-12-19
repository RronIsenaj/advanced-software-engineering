# LSP · PARA · Rezervimi i kursit Java Advanced

Zgjidhni një gjuhë. Hapni terminalin në dosjen përkatëse brenda PARA.

| Dosja | Mjedisi | Komandat sipas radhës |
|---|---|---|
| Java | JDK 21 | `javac -encoding UTF-8 -d out "@sources.txt"` pastaj `java -cp out lab.LspLab` |
| CSharp | .NET SDK 8 | `dotnet run` |
| Python | Python 3.10+ | `python main.py` ose `python3 main.py` |

Në këtë simulim ofruesi i pagesës pranon çdo shumë pozitive në centë dhe refuzon zero e vlerat negative. Nuk kryhen pagesa reale.

Student1 rezervon vendin e fundit me kartë. Student2 kërkon të njëjtin vend. Për provën e bursës krijohet një kurs i ri dhe Student2 paguan me kupon.

Programi duhet të dështojë fillimisht te kontrata e pagesës. Identifikoni dy hyrjet me SHKELJE, korrigjoni implementimin dhe ekzekutoni sërish pa ndryshuar testet.

Pikat e hyrjes janë Java/lab/LspLab.java, CSharp/Program.cs dhe Python/main.py. Krahasoni Card me Voucher dhe ndiqni rrjedhën në ReservationService. Ruani në RAPORT.md daljen para dhe pas, arsyetimin për LSP dhe një rast shtesë kufitar.
