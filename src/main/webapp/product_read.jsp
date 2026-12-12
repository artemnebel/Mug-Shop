<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- CRUD - Read. Rendered by ProductReadServlet; the search form POSTs back to it to SELECT product rows. --%>
<c:if test="${requestScope.products == null}"><c:redirect url="/product_read"/></c:if>
<c:set var="pageTitle" value="Read products"/>
<c:set var="adminPage" value="read"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/admin-header.jspf" %>
<main id="main" class="container py-5">
  <p class="eyebrow mb-1">Products &middot; Read</p>
  <h1 class="h2 mb-1">Read products</h1>
  <p class="text-muted-kc mb-4">Look up one product by <code>product_id</code>, search by keyword, or list every row in the <code>product</code> table.</p>
  <%@ include file="/WEB-INF/jspf/alerts.jspf" %>

  <form class="panel p-4 mb-4" method="post" action="${ctx}/product_read">
   <div class="row g-3 align-items-end">
    <div class="col-sm-4 col-lg-2">
      <label class="form-label" for="id">Product ID</label>
      <input class="form-control" id="id" name="id" type="number" min="1" value="${fn:escapeXml(searchId)}" placeholder="e.g. 7">
    </div>
    <div class="col-sm-8 col-lg-6">
      <label class="form-label" for="keyword">Keyword</label>
      <input class="form-control" id="keyword" name="keyword" maxlength="60" value="${fn:escapeXml(keyword)}" placeholder="Name, color or description">
    </div>
    <div class="col-lg-4 d-flex gap-2">
      <button class="btn btn-kc flex-fill" type="submit" name="mode" value="search">Search</button>
      <button class="btn btn-outline-kc flex-fill" type="submit" name="mode" value="all">Show all</button>
    </div>
   </div>
  </form>

  <div class="panel">
    <div class="d-flex flex-wrap justify-content-between align-items-center gap-2 p-3 border-bottom">
      <h2 class="h6 mb-0">
        ${fn:length(products)} ${fn:length(products) == 1 ? 'product' : 'products'}
        <c:if test="${searched}"><span class="text-muted-kc fw-normal">matching your search</span></c:if>
      </h2>
      <a class="btn btn-sm btn-kc" href="${ctx}/product_create">+ New product</a>
    </div>
    <div class="table-responsive">
      <table class="table table-kc align-middle mb-0">
        <thead>
        <tr>
          <th scope="col">Image</th>
          <th scope="col">product_id</th>
          <th scope="col">product_name</th>
          <th scope="col">product_description</th>
          <th scope="col">product_color</th>
          <th scope="col">product_size</th>
          <th scope="col">product_price</th>
          <th scope="col" class="text-end">Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="p" items="${products}">
          <tr>
            <td><img class="thumb" src="${ctx}/mug-image?id=${p.id}" alt="" style="background:${p.tintHex}" loading="lazy"></td>
            <td class="fw-semibold">${p.id}</td>
            <td><a href="${ctx}/mug?id=${p.id}"><c:out value="${p.name}"/></a></td>
            <td class="small text-muted-kc" style="min-width: 16rem"><c:out value="${p.description}"/></td>
            <td class="text-nowrap"><span class="swatch me-1" style="background:${p.colorHex}"></span><c:out value="${p.color}"/></td>
            <td class="text-nowrap">${p.sizeLabel}</td>
            <td class="text-nowrap fw-semibold">${p.priceLabel}</td>
            <td class="text-end text-nowrap">
              <a class="btn btn-sm btn-outline-kc" href="${ctx}/product_update?id=${p.id}">Edit</a>
              <a class="btn btn-sm btn-outline-danger" href="${ctx}/product_delete?id=${p.id}">Delete</a>
            </td>
          </tr>
        </c:forEach>
        <c:if test="${empty products}">
          <tr><td colspan="8" class="text-center text-muted-kc py-5">No products found.</td></tr>
        </c:if>
        </tbody>
      </table>
    </div>
  </div>
</main>
</body>
</html>
