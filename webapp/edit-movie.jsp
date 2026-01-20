<%@ page import="com.codegnan.model.Movie" %>
<%
Movie m = (Movie)request.getAttribute("movie");
%>
<!DOCTYPE html>
<html>
<head>
<title>Edit Movie</title>
<style>
body{
    background:linear-gradient(120deg,#ffb347,#ffcc33);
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
}
button{
    width:100%;
    padding:10px;
    background:#ef6c00;
    color:white;
    border:none;
}
</style>
</head>

<body>
<div class="card">
<h2>Edit Movie</h2>
<form action="edit-movie" method="post">
<input type="hidden" name="id" value="<%=m.getId()%>">
<input name="title" value="<%=m.getTitle()%>" required>
<input name="genre" value="<%=m.getGenre()%>" required>
<input type="number" name="year" value="<%=m.getYear()%>" required>
<button>Update Movie</button>
</form>
</div>
</body>
</html>
