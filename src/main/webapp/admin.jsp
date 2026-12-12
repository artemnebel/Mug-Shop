<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- Admin dashboard, rendered by AdminServlet. --%>
<c:if test="${requestScope.products == null}"><c:redirect url="/admin"/></c:if>
<c:set var="pageTitle" value="Admin dashboard"/>
<c:set var="adminPage" value="dashboard"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/admin-header.jspf" %>
<main id="main" class="container py-5">
  <p class="eyebrow mb-1">Signed in as <c:out value="${sessionScope.user}"/></p>
  <h1 class="h2 mb-4">Store dashboard</h1>

  <div class="row g-3 mb-5">
    <div class="col-6 col-lg-3"><div class="stat"><div class="value">${fn:length(products)}</div><div class="label">Products</div></div></div>
    <div class="col-6 col-lg-3"><div class="stat"><div class="value">${colorCount}</div><div class="label">Colors</div></div></div>
    <div class="col-6 col-lg-3"><div class="stat"><div class="value"><c:out value="${sizeRange}"/></div><div class="label">Size range</div></div></div>
    <div class="col-6 col-lg-3"><div class="stat"><div class="value"><c:out value="${averagePrice}"/></div><div class="label">Average price</div></div></div>
  </div>

  <div class="panel">
    <div class="d-flex justify-content-between align-items-center p-3 border-bottom">
      <h2 class="h6 mb-0">Newest products</h2>
      <a class="small" href="${ctx}/product_read">View all &rarr;</a>
    </div>
    <ul class="list-unstyled mb-0">
      <c:forEach var="p" items="${recent}">
        <li class="d-flex align-items-center gap-3 p-3 border-bottom">
          <img class="thumb" src="${ctx}/mug-image?id=${p.id}" alt="" style="background:${p.tintHex}">
          <div class="flex-grow-1">
            <div class="fw-semibold">#${p.id} &middot; <c:out value="${p.name}"/></div>
            <div class="small text-muted-kc"><c:out value="${p.color}"/> &middot; ${p.sizeLabel}</div>
          </div>
          <div class="fw-semibold">${p.priceLabel}</div>
        </li>
      </c:forEach>
      <c:if test="${empty recent}"><li class="p-4 text-center text-muted-kc">No products yet.</li></c:if>
    </ul>
  </div>
</main>
</body>
</html>
