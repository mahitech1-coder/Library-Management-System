<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Search Result</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            margin: 40px;
        }

        h2 {
            color: #333;
        }

        table {
            margin: 20px auto;
            border-collapse: collapse;
            width: 80%;
        }

        th, td {
            border: 1px solid #ccc;
            padding: 12px;
        }

        th {
            background-color: #333;
            color: white;
        }

        .success {
            color: green;
        }

        .error {
            color: red;
        }

        .home-btn {
            display: inline-block;
            padding: 10px 20px;
            background-color: #333;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
    </style>
</head>
<body>
<c:if test="${not empty message}">
    <h3 style="color:red;">${message}</h3>
</c:if>
<c:if test="${not empty library}">

    <!-- Keep your existing book details table here -->


    <h2>Search Result</h2>
    <h2>Search Book By ID</h2>

<form action="${pageContext.request.contextPath}/searchById"
      method="get">

    <label>Enter Book ID:</label>

    <input type="number"
           name="bookId"
           min="1"
           required>

    <button type="submit">Search Book</button>

</form>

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

<a href="${pageContext.request.contextPath}/edit-books/${library.bookId}">
    <button type="button">Edit Book</button>
</a>
<br>
<br>
<form action="${pageContext.request.contextPath}/delete"
      method="post"
      onsubmit="return confirm('Are you sure you want to delete this book?');">

    <input type="hidden" name="bookId" value="${library.bookId}">

    <button type="submit">Delete Book</button>

</form>
<br>

<a href="${pageContext.request.contextPath}/">
    <button type="button">Back to Search</button>
</a>
    </c:if>

    <br>

    <a href="${pageContext.request.contextPath}/">
        Back to Home
    </a>

</body>
</html>
