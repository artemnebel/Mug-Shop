<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- Friendly page for 404 and 500 errors (see web.xml). --%>
<c:set var="code" value="${pageContext.errorData.statusCode}"/>
<c:set var="pageTitle" value="${code == 404 ? 'Page not found' : 'Something went wrong'}"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/shop-header.jspf" %>
<main id="main" class="container py-5">
  <div class="panel p-5 text-center mx-auto" style="max-width: 36rem">
    <p class="eyebrow mb-2">Error ${code}</p>
    <c:choose>
      <c:when test="${code == 404}">
        <h1 class="h3">We couldn&rsquo;t find that page</h1>
        <p class="text-muted-kc">The mug or page you were looking for doesn&rsquo;t exist (or was removed).</p>
      </c:when>
      <c:otherwise>
        <h1 class="h3">Something went wrong</h1>
        <p class="text-muted-kc">Please try again in a moment.</p>
      </c:otherwise>
    </c:choose>
    <a class="btn btn-kc" href="${ctx}/shop#shop">Back to the shop</a>
  </div>
</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
