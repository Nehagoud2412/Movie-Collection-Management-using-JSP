<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>
<style>
body{
    margin:0;
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    font-family:Segoe UI, sans-serif;
    background:linear-gradient(120deg,#667eea,#764ba2);
}
.card{
    background:white;
    padding:40px;
    width:320px;
    border-radius:15px;
    box-shadow:0 20px 40px rgba(0,0,0,.3);
}
h2{
    text-align:center;
    color:#5a4fcf;
}
input{
    width:100%;
    padding:10px;
    margin:10px 0;
    border-radius:6px;
    border:1px solid #ccc;
}
button{
    width:100%;
    padding:10px;
    background:#5a4fcf;
    color:white;
    border:none;
    border-radius:6px;
    font-size:16px;
    cursor:pointer;
}
button:hover{
    background:#4834d4;
}
.error{
    color:red;
    text-align:center;
}
</style>
</head>

<body>
<div class="card">
    <h2>Movie Login</h2>

    <form action="login" method="post">
        <input type="text" name="username" placeholder="Username" required>
        <input type="password" name="password" placeholder="Password" required>
        <button>Login</button>
    </form>

    <% if(request.getParameter("error")!=null){ %>
        <p class="error">Invalid Username or Password</p>
    <% } %>
</div>
</body>
</html>
