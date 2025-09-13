<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Transaction Result</title>
  <link rel="stylesheet" href="<%=request.getContextPath()%>/styles.css">
</head>
<body>
  <div class="card">
    <h1>Result</h1>
    <p><%= request.getAttribute("message") %></p>
    <a href="<%=request.getContextPath()%>/index.html">
      <button>Back</button>
    </a>
  </div>
</body>
</html>
