<%@ page language="java"
 contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Books</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f4f7;
        margin: 0;
        padding: 30px;
    }

    .container {
        width: 450px;
        margin: auto;
        background: white;
        padding: 25px;
        border-radius: 10px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    }

    h2 {
        text-align: center;
        color: #263b59;
    }

    label {
        display: block;
        margin-top: 12px;
        font-weight: bold;
    }

    input {
        width: 100%;
        padding: 9px;
        margin-top: 5px;
        box-sizing: border-box;
        border: 1px solid #ccc;
        border-radius: 5px;
    }

    button {
        width: 100%;
        padding: 12px;
        margin-top: 20px;
        background-color: #263b59;
        color: white;
        border: none;
        border-radius: 5px;
        cursor: pointer;
    }

    button:hover {
        background-color: #172a43;
    }
</style>
</head>

<body>

<div class="container">

    <h2>Add New Book</h2>
    <c:if test="${not empty errorMessage}">
    <p style="color:red;">${errorMessage}</p>
</c:if>

     <form action="${pageContext.request.contextPath}/add" method="post">

    <label>Book Name:</label>
    <input type="text" name="bookName" required>

    <label>Author Name:</label>
    <input type="text" name="authorName" required>

    <label>Category:</label>
    <input type="text" name="category">

    <label>ISBN:</label>
    <input type="text" name="isbn">

    <label>Publisher:</label>
    <input type="text" name="publisher">

    <label>Price:</label>
    <input type="number" name="price" step="0.01">

    <label>Quantity:</label>
    <input type="number" name="quantity">

    <label>Published Year:</label>
    <input type="number" name="publishedYear">

    <button type="submit">Add Book</button>

</form>
</div>

</body>
</html>
