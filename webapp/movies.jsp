<%@ page import="java.util.*,com.codegnan.model.Movie" %>
<!DOCTYPE html>
<html>
<head>
<title>Movies</title>
<style>
body{
    font-family:Segoe UI, sans-serif;
    background:#f4f6f9;
    padding:30px;
}
h1{
    text-align:center;
    color:#333;
}
table{
    width:90%;
    margin:auto;
    border-collapse:collapse;
    background:white;
    box-shadow:0 15px 30px rgba(0,0,0,.15);
}
th{
    background:#343a40;
    color:white;
    padding:12px;
}
td{
    padding:10px;
    text-align:center;
}
tr:hover{
    background:#e3f2fd;
}
a.btn{
    padding:10px 15px;
    background:#28a745;
    color:white;
    text-decoration:none;
    border-radius:6px;
    margin:10px;
    display:inline-block;
}
.logout{
    background:#dc3545;
}
button{
    padding:6px 12px;
    border:none;
    border-radius:4px;
    cursor:pointer;
}
.edit{background:#ffc107;}
.delete{background:#dc3545;color:white;}
</style>
</head>

<body>
<h1>Movie Dashboard</h1>

<center>
<a href="add-movie" class="btn">Add Movie</a>

</center>

<table>
<tr>
<th>ID</th><th>Title</th><th>Genre</th><th>Year</th><th>Actions</th>
</tr>

<%
List<Movie> movies = (List<Movie>)request.getAttribute("movies");
for(Movie m : movies){
%>
<tr>
<td><%=m.getId()%></td>
<td><%=m.getTitle()%></td>
<td><%=m.getGenre()%></td>
<td><%=m.getYear()%></td>
<td>
<form action="edit-movie" method="get" style="display:inline">
<input type="hidden" name="id" value="<%=m.getId()%>">
<button class="edit">Edit</button>
</form>
<form action="delete-movie" method="post" style="display:inline">
<input type="hidden" name="id" value="<%=m.getId()%>">
<button class="delete">Delete</button>
</form>
</td>
</tr>
<% } %>
</table>
</body>
</html>
