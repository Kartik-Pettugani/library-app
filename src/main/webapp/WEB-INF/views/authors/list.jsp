<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/includes/header.jsp" %>

<div class="page-header">
    <h1>✍️ All Authors</h1>
    <a href="/authors/add" class="btn btn-success">+ Add New Author</a>
</div>

<div class="card">
    <p style="color:#546e7a; margin-bottom:1rem; font-size:0.9rem;">
        <strong>${authors.size()} authors</strong> registered in the system.
    </p>
    <table>
        <thead>
            <tr>
                <th>#</th>
                <th>Name</th>
                <th>Nationality</th>
                <th>Birth Year</th>
                <th>Bio</th>
                <th>Books</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="a" items="${authors}" varStatus="status">
            <tr>
                <td>${status.count}</td>
                <td><strong>${a.name}</strong></td>
                <td><span class="badge badge-nationality">${a.nationality}</span></td>
                <td>${a.birthYear}</td>
                <td style="max-width:300px; color:#546e7a; font-size:0.88rem;">
                    <c:choose>
                        <c:when test="${a.bio.length() > 80}">${a.bio.substring(0,80)}...</c:when>
                        <c:otherwise>${a.bio}</c:otherwise>
                    </c:choose>
                </td>
                <td><span class="badge badge-available">${a.books.size()}</span></td>
                <td>
                    <a href="/authors/view/${a.id}" class="btn btn-secondary" style="padding:0.3rem 0.7rem; font-size:0.8rem;">View</a>
                    <a href="/authors/edit/${a.id}" class="btn btn-warning" style="padding:0.3rem 0.7rem; font-size:0.8rem;">Edit</a>
                </td>
            </tr>
            </c:forEach>
            <c:if test="${empty authors}">
            <tr><td colspan="7" style="text-align:center; color:#90a4ae; padding:2rem;">No authors found.</td></tr>
            </c:if>
        </tbody>
    </table>
</div>

<%@ include file="/WEB-INF/views/includes/footer.jsp" %>
