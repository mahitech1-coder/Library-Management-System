<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>View Books</title>
</head>
<body>

    <h2>Library Books</h2>
    <c:if test="${not empty errorMessage}">
    <p style="color:red;">${errorMessage}</p>
</c:if>

    <table border="1" cellpadding="10">
     
        <tr>
            <th>Book ID</th>
            <th>Book Name</th>
            <th>Author Name</th>
            <th>Category</th>
            <th>ISBN</th>
            <th>Publisher</th>
            <th>Price</th>
            <th>Quantity</th>
            <th>Published Year</th>
            <th>Edit</th>
            <th>Delete</th>
        </tr>
         

        <c:forEach var="book" items="${books}">
            <tr>
                <td>${book.bookId}</td>
                <td>${book.bookName}</td>
                <td>${book.authorName}</td>
                <td>${book.category}</td>
                <td>${book.isbn}</td>
                <td>${book.publisher}</td>
                <td>${book.price}</td>
                <td>${book.quantity}</td>
                <td>${book.publishedYear}</td>
                <!-- Edit Button -->
                <td>
                <a href="${pageContext.request.contextPath}/edit-books/${book.bookId}">
        Edit
    </a>
</td>
<td>
    <form action="${pageContext.request.contextPath}/delete"
          method="post">

        <input type="hidden"
               name="bookId"
               value="${book.bookId}">

        <button type="submit">Delete</button>

    </form>
</td>
            </tr>
           
        </c:forEach>
       

    </table>
    <h2>Search Book By ID</h2>

<form action="${pageContext.request.contextPath}/searchById"
      method="get">

    <input type="number" name="bookId"
           placeholder="Enter Book ID" required>

    <button type="submit">Search</button>

</form>

</body>
</html>
