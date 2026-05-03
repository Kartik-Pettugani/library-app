<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="/WEB-INF/views/includes/header.jsp" %>

<div class="page-header">
    <h1>${author.id == null ? '➕ Add New Author' : '✏️ Edit Author'}</h1>
    <a href="/authors" class="btn btn-secondary">← Back to Authors</a>
</div>

<div class="card" style="max-width:650px; margin:0 auto;">
    <form:form method="post"
               action="${author.id == null ? '/authors/add' : '/authors/edit/'.concat(author.id)}"
               modelAttribute="author">

        <div class="form-group">
            <label for="name">Full Name *</label>
            <form:input path="name" id="name" cssClass="form-control" placeholder="e.g. George Orwell"/>
            <form:errors path="name" cssClass="error-msg"/>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="nationality">Nationality</label>
                <form:input path="nationality" id="nationality" cssClass="form-control" placeholder="e.g. British"/>
                <form:errors path="nationality" cssClass="error-msg"/>
            </div>
            <div class="form-group">
                <label for="birthYear">Birth Year</label>
                <form:input path="birthYear" id="birthYear" cssClass="form-control"
                            type="number" placeholder="e.g. 1903"/>
                <form:errors path="birthYear" cssClass="error-msg"/>
            </div>
        </div>

        <div class="form-group">
            <label for="bio">Biography</label>
            <form:textarea path="bio" id="bio" cssClass="form-control"
                           rows="4" placeholder="Brief bio of the author..."/>
            <form:errors path="bio" cssClass="error-msg"/>
        </div>

        <div style="display:flex; gap:1rem; margin-top:1.5rem;">
            <button type="submit" class="btn btn-primary">
                ${author.id == null ? '✅ Save Author' : '💾 Update Author'}
            </button>
            <a href="/authors" class="btn btn-secondary">Cancel</a>
        </div>
    </form:form>
</div>

<%@ include file="/WEB-INF/views/includes/footer.jsp" %>
