RESCUELINK | Smart Disaster Relief & Humanitarian Aid Management System
Al-Aqsa University | ITCS2321 | Academic year 2026/2027

REQUIREMENTS
Java 17 or newer (JDK for compiling; Java runtime for running). No external
libraries, JavaFX, database, or online service required. Option B: Console.

RUN (Windows / macOS / Linux)
1. Extract the ZIP file.
2. Open a terminal or Command Prompt inside the RescueLink folder.
3. Run: java -jar dist/RescueLink.jar
   On Windows you may double-click run.bat (requires Java on PATH).

REBUILD / TEST (Apache Ant, optional)
  ant clean jar
  ant test
Without Ant (PowerShell):
  New-Item -ItemType Directory -Force build/classes | Out-Null
  $files = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName
  javac --release 17 -d build/classes $files
  jar --create --file dist/RescueLink.jar --main-class rescuelink.Main -C build/classes .
Without Ant (Linux/macOS):
  mkdir -p build/classes dist
  javac --release 17 -d build/classes $(find src -name '*.java')
  jar --create --file dist/RescueLink.jar --main-class rescuelink.Main -C build/classes .

NETBEANS (optional)
Create a Java with Ant > Java Free-Form Project from the existing build.xml,
then select src as the source directory and map Build to jar, Clean to clean,
and Run to run. Or create a Java Project with Existing Sources using src.
Main class: rescuelink.Main. The runnable JAR requires no IDE.

DEMO WALKTHROUGH
- Menu 1: register ID 1004, name Nour Ali, area North Area, phone 01000000004,
  family size 2; search ID 1004; show all three BST traversals.
- Menu 2: create requests 1001 Medical priority 1 quantity 5; 1002 Food
  priority 3 quantity 8; 1003 Water priority 3 quantity 10. Display pending,
  process three times, display archive, search R501. The priority request
  is processed first, then R502 and R503 in FIFO order.
- Menu 7: confirm warehouse stock decreases and center stock increases.
- Menu 4: advance distribution turns, remove a center and add it back,
  load packages at both ends and remove packages from both ends.
- Menu 5: assign volunteer repeatedly to show rotation wraps.
- Menu 3: add/search/remove a tag; try negative stock.
- Menu 6: show, peek and pop history. Popping does not undo operations.
- Try duplicate IDs, empty requests or a nonnumeric menu choice.

DESIGN NOTES
Data are in memory; restarting resets all sample data. Center stock represents
supplies transferred from a warehouse, not final household consumption.
A global volunteer rotation is used; it is not restricted to a selected center.
A pending request that exceeds stock/capacity remains at the queue head until
resolved; requests are not silently skipped. Bag tags can be arbitrary, but
requests require a supported supply category. Capacities: tags 20, urgent 50,
center queue 3, history 100. Fixed-array operations guard full/empty cases.

SUBMISSION
src/ contains all Java source files; tests/ contains an automated test driver.
report/RescueLink_Report.pdf includes analysis and actual execution screenshots.
report/test-results.txt contains 25 successful automated checks.
Fill in student/team name and university ID on the report cover before submission.
Read the implementation and rehearse the demonstration; be ready to explain it.
