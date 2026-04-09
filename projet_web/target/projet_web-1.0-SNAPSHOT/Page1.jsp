<%@ page import="model.UserBean" %>
<%
  UserBean user = (UserBean) session.getAttribute("user");
%>

<!DOCTYPE html>
<html>
<head>
  <title>Page1</title>
</head>
<body>

<h2>Welcome <%= user.getLogin() %></h2>

<form action="ActionUn.perform" method="post">
  Attribut 2: <input type="text" name="attr2" value="<%= user.getAttribut2() %>"><br>
  Attribut 3: <input type="text" name="attr3" value="<%= user.getAttribut3() %>"><br>
  <input type="submit" value="OK">
</form>

<br>
<a href="Logout.perform">Logout</a>

</body>
</html>