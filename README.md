# csc340-assignment3

## Link to Render site
https://csc340-assignment3-bq0g.onrender.com

## API Endpoints
- GET /api/chars: Displays all characters, including characterId, name, description, debut game and starting class.
- GET /api/chars/{id}: Display the character with the specified characterId.
- GET /api/chars/search?query={name}: Return character(s) that match the string given as a name. Not case-sensitive.
- GET /api/chars/class?startClass={startClass}: Return charatcer(s) that match the string given as a starting class. Not case-sensitive.
- POST /api/chars: Inserts a new character in the table. No characterId needed.
- PUT /api/chars/{id}: Edits information of an existing character in the table. All information needed to avoid errors.
- DELETE /api/chars/{id}: Deletes the character specified by characterId.