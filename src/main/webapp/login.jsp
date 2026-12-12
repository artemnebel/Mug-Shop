<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- Admin sign-in. The form POSTs to LoginServlet. --%>
<c:set var="pageTitle" value="Admin sign in"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/shop-header.jspf" %>
<main id="main" class="container py-5">
  <div class="row justify-content-center">
    <div class="col-md-7 col-lg-5">
      <div class="panel p-4 p-md-5">
        <p class="eyebrow mb-2">Store admin</p>
        <h1 class="h2 mb-1">Sign in</h1>
        <p class="text-muted-kc mb-4">Manage the mugs in the shop.</p>
        <c:if test="${param.error eq '1'}">
          <div class="alert alert-danger" role="alert">Invalid username or password.</div>
        </c:if>
        <c:if test="${param.loggedOut eq '1'}">
          <div class="alert alert-success" role="status">You have been logged out.</div>
        </c:if>
        <form action="${ctx}/login" method="post">
          <div class="mb-3">
            <label class="form-label" for="username">Username</label>
            <input class="form-control" id="username" name="username" autocomplete="username" required>
          </div>
          <div class="mb-4">
            <label class="form-label" for="password">Password</label>
            <input class="form-control" id="password" type="password" name="password" autocomplete="current-password" required>
          </div>
          <button class="btn btn-kc w-100 py-2" type="submit">Sign in</button>
        </form>
        <p class="text-center small mt-4 mb-0"><a href="${ctx}/">&larr; Back to the shop</a></p>
      </div>
    </div>
  </div>
</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
