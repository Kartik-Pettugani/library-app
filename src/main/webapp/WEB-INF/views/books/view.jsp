<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/includes/header.jsp" %>

<div class="page-header">
    <h1>📘 Book Details</h1>
    <div>
        <a href="/books/edit/${book.id}" class="btn btn-warning">✏️ Edit</a>
        <a href="/books" class="btn btn-secondary" style="margin-left:0.5rem;">← Back</a>
    </div>
</div>

<div class="card" style="max-width:650px;">
    <table style="width:100%;">
        <tbody>
            <tr>
                <td style="padding:0.7rem; font-weight:600; color:#1a237e; width:35%;">Title</td>
                <td style="padding:0.7rem; font-size:1.1rem; font-weight:700;">${book.title}</td>
            </tr>
            <tr style="background:#f5f5f5;">
                <td style="padding:0.7rem; font-weight:600; color:#1a237e;">ISBN</td>
                <td style="padding:0.7rem; font-family:monospace;">${book.isbn}</td>
            </tr>
            <tr>
                <td style="padding:0.7rem; font-weight:600; color:#1a237e;">Author</td>
                <td style="padding:0.7rem;">
                    <a href="/authors/view/${book.author.id}" style="color:#1565c0; font-weight:600;">
                        ${book.author.name}
                    </a>
                </td>
            </tr>
            <tr style="background:#f5f5f5;">
                <td style="padding:0.7rem; font-weight:600; color:#1a237e;">Published Year</td>
                <td style="padding:0.7rem;">${book.publishedYear}</td>
            </tr>
            <tr>
                <td style="padding:0.7rem; font-weight:600; color:#1a237e;">Genre</td>
                <td style="padding:0.7rem;"><span class="badge badge-genre">${book.genre}</span></td>
            </tr>
            <tr style="background:#f5f5f5;">
                <td style="padding:0.7rem; font-weight:600; color:#1a237e;">Available Copies</td>
                <td style="padding:0.7rem;"><span class="badge badge-available">${book.availableCopies} copies</span></td>
            </tr>
        </tbody>
    </table>
</div>

<%@ include file="/WEB-INF/views/includes/footer.jsp" %>
