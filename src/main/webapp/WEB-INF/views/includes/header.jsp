<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} - Library Management System</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f0f4f8;
            color: #333;
            min-height: 100vh;
        }

        /* NAV */
        nav {
            background: linear-gradient(135deg, #1a237e 0%, #283593 100%);
            padding: 0 2rem;
            display: flex;
            align-items: center;
            justify-content: space-between;
            box-shadow: 0 2px 8px rgba(0,0,0,0.3);
            position: sticky;
            top: 0;
            z-index: 100;
        }
        .nav-brand {
            color: #fff;
            font-size: 1.4rem;
            font-weight: 700;
            text-decoration: none;
            padding: 1rem 0;
            letter-spacing: 0.5px;
        }
        .nav-brand span { color: #90caf9; }
        .nav-links { display: flex; gap: 0.5rem; }
        .nav-links a {
            color: #c5cae9;
            text-decoration: none;
            padding: 0.5rem 1rem;
            border-radius: 6px;
            font-size: 0.95rem;
            transition: all 0.2s;
        }
        .nav-links a:hover, .nav-links a.active {
            background: rgba(255,255,255,0.15);
            color: #fff;
        }

        /* CONTAINER */
        .container {
            max-width: 1200px;
            margin: 2rem auto;
            padding: 0 1.5rem;
        }

        /* PAGE HEADER */
        .page-header {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin-bottom: 1.5rem;
        }
        .page-header h1 {
            font-size: 1.8rem;
            color: #1a237e;
            font-weight: 700;
        }
        .page-header h1::after {
            content: '';
            display: block;
            width: 50px;
            height: 3px;
            background: #42a5f5;
            margin-top: 6px;
            border-radius: 2px;
        }

        /* CARDS */
        .card {
            background: #fff;
            border-radius: 12px;
            padding: 2rem;
            box-shadow: 0 2px 12px rgba(0,0,0,0.08);
            margin-bottom: 1.5rem;
        }

        /* ALERTS */
        .alert {
            padding: 0.85rem 1.2rem;
            border-radius: 8px;
            margin-bottom: 1rem;
            font-size: 0.95rem;
            display: flex;
            align-items: center;
            gap: 0.5rem;
        }
        .alert-success {
            background: #e8f5e9;
            color: #2e7d32;
            border-left: 4px solid #4caf50;
        }
        .alert-danger {
            background: #ffebee;
            color: #c62828;
            border-left: 4px solid #ef5350;
        }

        /* BUTTONS */
        .btn {
            display: inline-flex;
            align-items: center;
            gap: 0.4rem;
            padding: 0.55rem 1.2rem;
            border: none;
            border-radius: 7px;
            font-size: 0.9rem;
            font-weight: 600;
            cursor: pointer;
            text-decoration: none;
            transition: all 0.2s;
        }
        .btn-primary {
            background: #1565c0;
            color: #fff;
        }
        .btn-primary:hover { background: #0d47a1; transform: translateY(-1px); }
        .btn-success {
            background: #2e7d32;
            color: #fff;
        }
        .btn-success:hover { background: #1b5e20; transform: translateY(-1px); }
        .btn-warning {
            background: #f57f17;
            color: #fff;
        }
        .btn-warning:hover { background: #e65100; }
        .btn-secondary {
            background: #546e7a;
            color: #fff;
        }
        .btn-secondary:hover { background: #37474f; }

        /* TABLES */
        table {
            width: 100%;
            border-collapse: collapse;
            font-size: 0.92rem;
        }
        thead th {
            background: #1a237e;
            color: #fff;
            padding: 0.85rem 1rem;
            text-align: left;
            font-weight: 600;
            font-size: 0.88rem;
            text-transform: uppercase;
            letter-spacing: 0.5px;
        }
        thead th:first-child { border-radius: 8px 0 0 0; }
        thead th:last-child { border-radius: 0 8px 0 0; }
        tbody tr { border-bottom: 1px solid #e8eaf6; transition: background 0.15s; }
        tbody tr:hover { background: #e8eaf6; }
        tbody td { padding: 0.85rem 1rem; }

        /* FORMS */
        .form-group { margin-bottom: 1.2rem; }
        .form-group label {
            display: block;
            font-weight: 600;
            margin-bottom: 0.4rem;
            color: #1a237e;
            font-size: 0.9rem;
        }
        .form-control {
            width: 100%;
            padding: 0.6rem 0.9rem;
            border: 2px solid #c5cae9;
            border-radius: 7px;
            font-size: 0.95rem;
            transition: border-color 0.2s;
            outline: none;
            background: #fafafa;
        }
        .form-control:focus { border-color: #3f51b5; background: #fff; }
        .form-row { display: grid; grid-template-columns: 1fr 1fr; gap: 1rem; }
        .error-msg { color: #c62828; font-size: 0.82rem; margin-top: 0.25rem; }

        /* BADGE */
        .badge {
            display: inline-block;
            padding: 0.25rem 0.65rem;
            border-radius: 20px;
            font-size: 0.78rem;
            font-weight: 600;
        }
        .badge-genre {
            background: #e3f2fd;
            color: #1565c0;
        }
        .badge-available {
            background: #e8f5e9;
            color: #2e7d32;
        }
        .badge-nationality {
            background: #fce4ec;
            color: #880e4f;
        }

        /* FOOTER */
        footer {
            text-align: center;
            padding: 1.5rem;
            color: #78909c;
            font-size: 0.85rem;
            margin-top: 3rem;
            border-top: 1px solid #e0e0e0;
        }
    </style>
</head>
<body>
<nav>
    <a class="nav-brand" href="/books">📚 <span>Library</span> Management</a>
    <div class="nav-links">
        <a href="/books">Books</a>
        <a href="/authors">Authors</a>
        <a href="/books/add">+ Add Book</a>
        <a href="/authors/add">+ Add Author</a>
    </div>
</nav>
<div class="container">

<c:if test="${not empty successMessage}">
    <div class="alert alert-success">✅ ${successMessage}</div>
</c:if>
<c:if test="${not empty errorMessage}">
    <div class="alert alert-danger">⚠️ ${errorMessage}</div>
</c:if>
