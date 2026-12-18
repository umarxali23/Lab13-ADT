# Lab 13: Abstract Data Type (ADT)

SE-314 Software Construction — weighted directed Graph.

## Eclipse

1. Extract the ZIP completely, keeping the `Lab13-ADT` folder and its hidden `.git` directory.
2. In Eclipse, choose File > Import > General > Existing Projects into Workspace.
3. Select the extracted folder `Lab13-ADT` as the root directory. Select the project, leave "Copy projects into workspace" unchecked if you want to use this Git folder, and click Finish.
4. The project uses Java 8+ and JUnit 4. If Eclipse shows missing JUnit, right-click the project > Build Path > Add Libraries > JUnit > JUnit 4 > Finish. If prompted, select your installed JDK.
5. Under `test/graph`, right-click each file and choose Run As > JUnit Test.

| Test file | Expected runs | Errors | Failures |
| --- | ---: | ---: | ---: |
| GraphStaticTest.java | 2/2 | 0 | 0 |
| ConcreteEdgesGraphTest.java | 20/20 | 0 | 0 |
| ConcreteVerticesGraphTest.java | 20/20 | 0 | 0 |
| Total | 42/42 | 0 | 0 |

Do not run GraphInstanceTest.java directly: it is abstract. Each concrete test class inherits its 13 shared tests.

Then right-click `src/graph/GraphDemo.java` > Run As > Java Application.

## Screenshot checklist

- Screenshot 1: GraphStaticTest green JUnit result (2/2).
- Screenshot 2: ConcreteEdgesGraphTest green JUnit result (20/20).
- Screenshot 3: ConcreteVerticesGraphTest green JUnit result (20/20).
- Screenshot 4: Console result for both implementations. Enlarge the Console panel to show all lines.
- Screenshot 5: GitHub repository after push, showing the files and commit history (optional).

Paste each screenshot into the matching placeholder in the Word report. Use your own Eclipse/GitHub screenshots, not the expected output below.

## Expected console output

```text
=== ConcreteEdgesGraph ===
Add A: true
Add A again: false
Set A -> B (5), old: 0
Set B -> C (3), old: 0
Update A -> B (7), old: 5
Sources of B: {A=7}
Targets of A: {B=7}
Vertices: [A, B, C]
Edges: [A -> B (7), B -> C (3)]
Delete A -> B, old: 7
Remove B: true
Vertices: [A, C]
Edges: []

=== ConcreteVerticesGraph ===
Add A: true
Add A again: false
Set A -> B (5), old: 0
Set B -> C (3), old: 0
Update A -> B (7), old: 5
Sources of B: {A=7}
Targets of A: {B=7}
Vertices: [A, B, C]
Edges: [A -> B (7), B -> C (3)]
Delete A -> B, old: 7
Remove B: true
Vertices: [A, C]
Edges: []
```

## Git and GitHub

The local Git repository is already initialized on branch `main`; commits for Task 1, Task 2.1, Task 2.2, and the demo are included. Show hidden files if you need to check that `.git` was extracted.

1. Open Git Bash (Windows), Terminal (macOS/Linux) or Eclipse Terminal in the extracted `Lab13-ADT` folder.
2. Check the local repository:

   ```sh
   git status
   git log --oneline
   ```

3. Configure your own Git identity for future commits, replacing the example values:

   ```sh
   git config user.name "YOUR NAME"
   git config user.email "YOUR EMAIL"
   ```

4. On GitHub, create a new repository called `Lab13-ADT`. Do not initialize it with a README, .gitignore, or license. Choose visibility that allows your lab evaluator to access it; for a private repo, grant the evaluator access.
5. Copy its HTTPS repository URL, substitute it for the example below, and push:

   ```sh
   git remote add origin https://github.com/YOUR-USERNAME/Lab13-ADT.git
   git push -u origin main
   ```

   Sign in if Git asks you to authenticate. If you previously added origin, use `git remote set-url origin URL` instead.

6. Paste the URL (without .git) into the Word report and into `GIT_LINK.txt`. Commit the updated link and push:

   ```sh
   git add GIT_LINK.txt
   git commit -m "Add submission repository link"
   git push
   ```

7. ZIP the project folder again (include source, tests, README, Eclipse project files, and GIT_LINK.txt; omit generated bin/ if present). Upload the ZIP and the completed Word document to LMS.

## Design

- ConcreteEdgesGraph: a set of labels and list of immutable Edge objects.
- ConcreteVerticesGraph: a list of mutable Vertex objects, with an outgoing neighbor-to-weight map per vertex.
- All Graph tests and the demonstration use String labels. The two implementations are generic internally so the original generic Graph.empty() signature can also be preserved. Their storage structures and independent methods follow Tasks 1–2.
- Abstraction functions, representation invariants, and rep-exposure protection are documented beside the relevant fields. Each representation uses checkRep(), and has a human-readable toString().
- An Edge helper accepts nonnegative weight, while actual graph edges always have positive weight. Graph.set(..., 0) removes an edge.

Reference: MIT 6.005 Problem Set 2, Problems 1–2 and Graph API specification:
https://ocw.mit.edu/ans7870/6/6.005/s16/psets/ps2/
