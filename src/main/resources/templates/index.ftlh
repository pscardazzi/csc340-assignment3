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
                    <li class="nav-item"><a class="nav-link" href="/new-char">Add a Character</a></li>
                </ul>
    </nav>

    <!--Main content-->
    <div class="intro">
        <h2>Welcome to Fire Emblem Barracks!</h2>
        <p>Discover (or revisit) characters from througout Fire Emblem history!</p>
    </div>

    <!--Search bar-->
    <div class="search-container">
        <form action="/search" method="get" class="d-flex mb-3">
        <input class="form-control me-2" type="search" name="query" placeholder="Search by name or starting class..."
          aria-label="Search">
        <button class="btn btn-info btn-outline-success" type="submit">Search</button>
        </form>
    </div>

    <!--Character profile cards-->
    <div id="character-cards">
        <#list charaList as chara>
            <div class="card">
                <img src="${chara.imageUrl}" alt="${chara.name}" class="card-img-top">
                <div class="card-body">
                    <h5 class="card-title">${chara.name}</h5>
                    <p>Fire Emblem ${chara.debutGame}</p>
                    <p>Starting Class: ${chara.startClass}</p>
                    <p class="card-text">${chara.description}</p>
                    <a href="/chars/${chara.characterId}" class="btn btn-primary">View Details</a>
                </div>
            </div>
        </#list>
    </div>
    <!--Footer-->
    <footer class="foot">
        <p>This was created as an educational project. All images and characters belong to their respective owners.</p>
    </footer>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
  </body>
</html>