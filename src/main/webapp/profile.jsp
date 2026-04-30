<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profile Page</title>
<style>
  *{
    margin :0 ;
    padding :0 ;
     
   }
   body{
      display : flex;
      height : 100vh ;
      width : 100vw ;
      justify-content : center ;
      align-items : center ;
   }
   div{
      min-height : 50vh ;
      min-width : 50vh
      
    }
   h3{
     color : blue
   }
   a{
     text-decoration : none ; 
     color : violet;
   }
</style>
</head>
<body>
<div>
<h3>Name : ${user.name} </h3>
<h3>Email : ${user.email} </h3>
<h3>Gender : ${user.gender} </h3>
</div>
<a href = "logout" >Logout</a>
</body>
</html>