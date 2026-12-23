<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Books By ISBN</title>
</head>
<body>

    <h2>Search Books By ISBN</h2>

    <form action="${pageContext.request.contextPath}/searchByIsbn"
          method="get">

        <input type="text" name="isbn"
               placeholder="Enter ISBN" required>

        <button type="submit">Search</button>
    </form>

    <h3>Search Results for ISBN: ${isbn}</h3>
    <h3>Search Results for: ${authorName}</h3>
    <c:if test="${not empty message}">
    <h3 style="color:red;">
        ${message}
    </h3>
</c:if>
<c:if test="${not empty books}">
    <!-- Keep your existing table and c:forEach here -->
    <table border="1">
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
            </tr>
        </c:forEach>
    </table>
    </c:if>

    <br>

    <a href="${pageContext.request.contextPath}/index">
        Back to Book List
    </a>

</body>
</html>
