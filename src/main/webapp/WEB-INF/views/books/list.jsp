<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/includes/header.jsp" %>

<div class="page-header">
    <h1>📖 All Books</h1>
    <a href="/books/add" class="btn btn-success">+ Add New Book</a>
</div>

<div class="card">
    <p style="color:#546e7a; margin-bottom:1rem; font-size:0.9rem;">
        Displaying all books with their authors (INNER JOIN query)
        &mdash; <strong>${books.size()} books</strong> in the library.
    </p>
    <table>
        <thead>
            <tr>
                <th>#</th>
                <th>Title</th>
                <th>Author</th>
                <th>ISBN</th>
                <th>Year</th>
                <th>Genre</th>
                <th>Copies</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="b" items="${books}" varStatus="status">
            <tr>
                <td>${status.count}</td>
                <td><strong>${b.bookTitle}</strong></td>
                <td>
                    <a href="/authors/view/${b.authorId}" style="color:#1565c0; text-decoration:none;">
                        ${b.authorName}
                    </a>
                    <br>
                    <span class="badge badge-nationality">${b.nationality}</span>
                </td>
                <td style="font-family:monospace; font-size:0.85rem;">${b.isbn}</td>
                <td>${b.publishedYear}</td>
                <td><span class="badge badge-genre">${b.genre}</span></td>
                <td><span class="badge badge-available">${b.availableCopies}</span></td>
                <td>
                    <a href="/books/view/${b.bookId}" class="btn btn-secondary" style="padding:0.3rem 0.7rem; font-size:0.8rem;">View</a>
                    <a href="/books/edit/${b.bookId}" class="btn btn-warning" style="padding:0.3rem 0.7rem; font-size:0.8rem;">Edit</a>
                </td>
            </tr>
            </c:forEach>
            <c:if test="${empty books}">
            <tr><td colspan="8" style="text-align:center; color:#90a4ae; padding:2rem;">No books found.</td></tr>
            </c:if>
        </tbody>
    </table>
</div>

<%@ include file="/WEB-INF/views/includes/footer.jsp" %>
