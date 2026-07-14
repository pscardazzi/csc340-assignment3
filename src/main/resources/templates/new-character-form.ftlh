<!doctype html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Fire Emblem Barracks</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <link rel="stylesheet" href="style.css">
  </head>
  <body>
    <!--Navigation bar-->
    <nav class="navbar">
        <a class="navbig" href="/index">Fire Emblem Barracks</a>
                <ul class="baritems">
                    <li class="nav-item"><a class="nav-link active" href="/index">Home</a></li>
                    <li class="nav-item"><a class="nav-link" href="/about">About</a></li>
                    <li class="nav-item"><a class="nav-link" href="/new-char">Add a Character</a>
                </li>
             </ul>
    </nav>
    <!--Main content-->
    <div class="intro">
      <h2>Add a new character!</h2>
      <p>Find anyone we missed? Help Fire Emblem Barracks and add them here!</p>
    </div>
    <!--Character form-->
    <form action="/save-char" method="post" id="character-form">
        <label for="name" class="form-label">Character Name:</label>
        <input class="form-control" type="text" id="name" name="name" required><br><br>

        <label for="debutGame" class="form-label">Debut Game:</label>
        <input class="form-control" type="text" id="debutGame" name="debutGame" required><br><br>

        <label for="startClass" class="form-label">Starting Class:</label>
        <input class="form-control" type="text" id="startClass" name="startClass" required><br><br>

        <label for="description" class="form-label">Short Description:</label><br>
        <textarea class="form-control" id="description" name="description" rows="4" cols="50" required></textarea><br><br>

        <label for="imageUrl" class="form-label">Image URL:</label>
        <input type="url" class="form-control" id="imageUrl" name="imageUrl" required><br><br>

        <label for="backstory" class="form-label">Backstory:</label><br>
        <textarea class="form-control" id="backstory" name="backstory" rows="4" cols="50" required></textarea><br><br>

        <label for="personality" class="form-label">Personality:</label><br>
        <textarea class="form-control" id="personality" name="personality" rows="4" cols="50" required></textarea><br><br>

        <input type="submit" value="Submit" class="btn btn-primary">
    </form>
    <!--Footer-->
    <footer class="foot">
        <p>This was created as an educational project. All images and characters belong to their respective owners.</p>
    </footer>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
  </body>
</html>