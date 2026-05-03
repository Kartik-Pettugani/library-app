<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/includes/header.jsp" %>

<div class="page-header">
    <h1>👤 Author Details</h1>
    <div>
        <a href="/authors/edit/${author.id}" class="btn btn-warning">✏️ Edit</a>
        <a href="/authors" class="btn btn-secondary" style="margin-left:0.5rem;">← Back</a>
    </div>
</div>

<div class="card" style="max-width:650px; margin-bottom:1.5rem;">
    <table style="width:100%;">
        <tbody>
            <tr>
                <td style="padding:0.7rem; font-weight:600; color:#1a237e; width:35%;">Name</td>
                <td style="padding:0.7rem; font-size:1.1rem; font-weight:700;">${author.name}</td>
            </tr>
            <tr style="background:#f5f5f5;">
                <td style="padding:0.7rem; font-weight:600; color:#1a237e;">Nationality</td>
                <td style="padding:0.7rem;"><span class="badge badge-nationality">${author.nationality}</span></td>
            </tr>
            <tr>
                <td style="padding:0.7rem; font-weight:600; color:#1a237e;">Birth Year</td>
                <td style="padding:0.7rem;">${author.birthYear}</td>
            </tr>
            <tr style="background:#f5f5f5;">
                <td style="padding:0.7rem; font-weight:600; color:#1a237e;">Bio</td>
                <td style="padding:0.7rem; color:#546e7a;">${author.bio}</td>
            </tr>
        </tbody>
    </table>
</div>

<div class="page-header">
    <h1 style="font-size:1.3rem;">Books by ${author.name}</h1>
</div>
<div class="card">
    <table>
        <thead>
            <tr>
                <th>Title</th>
                <th>ISBN</th>
                <th>Year</th>
                <th>Genre</th>
                <th>Copies</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="b" items="${author.books}">
            <tr>
                <td><strong>${b.title}</strong></td>
                <td style="font-family:monospace; font-size:0.85rem;">${b.isbn}</td>
                <td>${b.publishedYear}</td>
                <td><span class="badge badge-genre">${b.genre}</span></td>
                <td><span class="badge badge-available">${b.availableCopies}</span></td>
                <td>
                    <a href="/books/view/${b.id}" class="btn btn-secondary" style="padding:0.3rem 0.7rem; font-size:0.8rem;">View</a>
                    <a href="/books/edit/${b.id}" class="btn btn-warning" style="padding:0.3rem 0.7rem; font-size:0.8rem;">Edit</a>
                </td>
            </tr>
            </c:forEach>
            <c:if test="${empty author.books}">
            <tr><td colspan="6" style="text-align:center; color:#90a4ae; padding:2rem;">No books by this author.</td></tr>
            </c:if>
        </tbody>
    </table>
</div>

<%@ include file="/WEB-INF/views/includes/footer.jsp" %>
