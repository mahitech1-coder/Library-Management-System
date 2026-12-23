<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Book</title>
</head>
<body>

    <h2>Update Book Details</h2>
    <c:if test="${not empty errorMessage}">
    <p style="color:red;">${errorMessage}</p>
</c:if>
    

    <form action="${pageContext.request.contextPath}/update"
          method="post">

        <input type="hidden" name="bookId"
               value="${library.bookId}">

        Book Name:
        <input type="text" name="bookName"
               value="${library.bookName}" required>
        <br><br>

        Author Name:
        <input type="text" name="authorName"
               value="${library.authorName}" required>
        <br><br>

        Category:
        <input type="text" name="category"
               value="${library.category}">
        <br><br>

        ISBN:
        <input type="text" name="isbn"
               value="${library.isbn}">
        <br><br>

        Publisher:
        <input type="text" name="publisher"
               value="${library.publisher}">
        <br><br>

        Price:
        <input type="number" step="0.01" name="price"
               value="${library.price}">
        <br><br>

        Quantity:
        <input type="number" name="quantity"
               value="${library.quantity}">
        <br><br>

        Published Year:
        <input type="number" name="publishedYear"
               value="${library.publishedYear}">
        <br><br>

        <button type="submit">Update Book</button>

    </form>

</body>
</html>
