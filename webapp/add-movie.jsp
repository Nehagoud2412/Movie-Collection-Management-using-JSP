<!DOCTYPE html>
<html>
<head>
<title>Add Movie</title>
<style>
body{
    background:linear-gradient(120deg,#a8e063,#56ab2f);
    font-family:Segoe UI;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}
.card{
    background:white;
    padding:35px;
    width:350px;
    border-radius:15px;
    box-shadow:0 20px 40px rgba(0,0,0,.25);
}
h2{text-align:center;color:#2e7d32;}
input{
    width:100%;
    padding:10px;
    margin:8px 0;
}
button{
    width:100%;
    padding:10px;
    background:#2e7d32;
    color:white;
    border:none;
    border-radius:6px;
}
</style>
</head>

<body>
<div class="card">
<h2>Add Movie</h2>
<form action="add-movie" method="post">
<input name="title" placeholder="Movie Title" required>
<input name="genre" placeholder="Genre" required>
<input type="number" name="year" placeholder="Year" required>
<button>Add Movie</button>
</form>
</div>
</body>
</html>
