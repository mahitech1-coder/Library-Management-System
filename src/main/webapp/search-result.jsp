<%@ page isELIgnored="false" %>

<html>
<head>
    <title>Search Result</title>
</head>
<body>

    <h2>Search Result</h2>

    <table border="1" cellpadding="10">

        <tr>
            <th>Book ID</th>
            <th>Book Name</th>
            <th>Author</th>
            <th>Category</th>
            <th>Price</th>
            <th>Quantity</th>
        </tr>

        <tr>
            <td>${library.bookId}</td>
            <td>${library.bookName}</td>
            <td>${library.authorName}</td>
            <td>${library.category}</td>
            <td>${library.price}</td>
            <td>${library.quantity}</td>
        </tr>

    </table>

    <br>

    <a href="${pageContext.request.contextPath}/">
        Back to Home
    </a>

</body>
</html>
