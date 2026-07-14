<!doctype html>
<html lang="en">
  <head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Fire Emblem Barracks</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <link rel="stylesheet" href="/style.css">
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
    <main>
    <a href ="/index" class="btn btn-secondary">&larr; Back to Gallery</a>
    <div class="details-wrapper">
      <div id="character-details">
          <img src="${chara.imageUrl}" alt="${chara.name}" class="character-image">
          <h2>${chara.name}</h2>
          <h5>Debut Game:</h5>
          <p>Fire Emblem ${chara.debutGame}</p>
          <h5>Starting class:</h5>
          <p>${chara.startClass}</p>
      </div>
      <div class="details-text">
        <h3>Backstory</h3>
        <p>${chara.backstory}</p>
        <h3>Personality</h3>
        <p>${chara.personality}</p>
      </div> 
    </div>
    <hr>
      <div class="alert alert-primary" role="alert" style="margin-top: 10px;">Edit Character </div>
        <form action="/update-char/${chara.characterId}" method="post" enctype="multipart/form-data" id="character-form">
        <div>
          <label for="characterId" class="form-label">ID</label>
          <input type="text" class="form-control" name="id" value="${chara.characterId?c}" readonly>
        </div>
        <div class="mb-3">
          <label for="name" class="form-label">Name</label>
          <input type="text" class="form-control" id="name" name="name" value="${chara.name}" required>
        </div>
        <div class="mb-3">
          <label for="debutGame" class="form-label">Debut Game</label>
          <input type="text" class="form-control" id="debutGame" name="debutGame" value="${chara.debutGame}" required>
        </div>
        <div class="mb-3">
          <label for="startClass" class="form-label">Starting Class</label>
          <input type="text" class="form-control" id="startClass" name="startClass" value="${chara.startClass}" required>
        </div>
        <div class="mb-3">
          <label for="imageUrl" class="form-label">Image URL</label>
          <input type="url" class="form-control" id="imageUrl" name="imageUrl" value="${chara.imageUrl}" required>
        </div>
        <div class="mb-3">
          <label for="description" class="form-label">Short Description</label>
          <textarea class="form-control" id="description" name="description" rows="3" required>${chara.description}</textarea>
        </div>
        <div class="mb-3">
          <label for="backstory" class="form-label">Backstory</label>
          <textarea class="form-control" id="backstory" name="backstory" rows="3" required>${chara.backstory}</textarea>
        </div>
        <div class="mb-3">
          <label for="personality" class="form-label">Personality</label>
          <textarea class="form-control" id="personality" name="personality" rows="3" required>${chara.personality}</textarea>
        </div>
        <div class="mb-3">
        <button type="submit" class="btn btn-primary">Submit</button>
        </form>
    <hr>
      <div class="alert alert-danger" role="alert">
      Delete Character
      <a style="float: right;" href="/delete/${chara.characterId}" class="btn btn-danger">Delete</a>
    </div>
    </main>
    <!--Footer-->
    <footer class="foot">
        <p>This was created as an educational project. All images and characters belong to their respective owners.</p>
    </footer>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
  </body>
</html>