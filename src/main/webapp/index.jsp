<html>
<body>
<h2>Hello World!</h2>
<c:if test="${not empty errorMessage}">
    <p style="color:red;">${errorMessage}</p>
</c:if>
<a href="add-books" colour=btn-blue>Add Books</a>
</body>
</html>
