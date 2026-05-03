<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="/WEB-INF/views/includes/header.jsp" %>

<div class="page-header">
    <h1>${book.id == null ? '➕ Add New Book' : '✏️ Edit Book'}</h1>
    <a href="/books" class="btn btn-secondary">← Back to Books</a>
</div>

<div class="card" style="max-width:750px; margin:0 auto;">
    <form:form method="post"
               action="${book.id == null ? '/books/add' : '/books/edit/'.concat(book.id)}"
               modelAttribute="book">

        <div class="form-group">
            <label for="title">Book Title *</label>
            <form:input path="title" id="title" cssClass="form-control" placeholder="e.g. The Great Gatsby"/>
            <form:errors path="title" cssClass="error-msg"/>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="isbn">ISBN *</label>
                <form:input path="isbn" id="isbn" cssClass="form-control" placeholder="e.g. 978-0743273565"/>
                <form:errors path="isbn" cssClass="error-msg"/>
            </div>
            <div class="form-group">
                <label for="publishedYear">Published Year</label>
                <form:input path="publishedYear" id="publishedYear" cssClass="form-control"
                            type="number" placeholder="e.g. 1997"/>
                <form:errors path="publishedYear" cssClass="error-msg"/>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="genre">Genre</label>
                <form:select path="genre" id="genre" cssClass="form-control">
                    <form:option value="" label="-- Select Genre --"/>
                    <form:option value="Fiction" label="Fiction"/>
                    <form:option value="Non-Fiction" label="Non-Fiction"/>
                    <form:option value="Fantasy" label="Fantasy"/>
                    <form:option value="Mystery" label="Mystery"/>
                    <form:option value="Dystopian" label="Dystopian"/>
                    <form:option value="Romance" label="Romance"/>
                    <form:option value="Historical Fiction" label="Historical Fiction"/>
                    <form:option value="Magical Realism" label="Magical Realism"/>
                    <form:option value="Literary Fiction" label="Literary Fiction"/>
                    <form:option value="Political Satire" label="Political Satire"/>
                    <form:option value="Philosophical Fiction" label="Philosophical Fiction"/>
                    <form:option value="Biography" label="Biography"/>
                    <form:option value="Science Fiction" label="Science Fiction"/>
                    <form:option value="Horror" label="Horror"/>
                </form:select>
                <form:errors path="genre" cssClass="error-msg"/>
            </div>
            <div class="form-group">
                <label for="availableCopies">Available Copies</label>
                <form:input path="availableCopies" id="availableCopies" cssClass="form-control"
                            type="number" placeholder="e.g. 3"/>
                <form:errors path="availableCopies" cssClass="error-msg"/>
            </div>
        </div>

        <div class="form-group">
            <label for="authorId">Author *</label>
            <form:select path="author.id" id="authorId" cssClass="form-control">
                <form:option value="" label="-- Select an Author --"/>
                <c:forEach var="a" items="${authors}">
                    <form:option value="${a.id}" label="${a.name} (${a.nationality})"/>
                </c:forEach>
            </form:select>
        </div>

        <div style="display:flex; gap:1rem; margin-top:1.5rem;">
            <button type="submit" class="btn btn-primary">
                ${book.id == null ? '✅ Save Book' : '💾 Update Book'}
            </button>
            <a href="/books" class="btn btn-secondary">Cancel</a>
        </div>
    </form:form>
</div>

<%@ include file="/WEB-INF/views/includes/footer.jsp" %>
