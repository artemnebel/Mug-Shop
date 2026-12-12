<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- CRUD - Delete. Rendered by ProductDeleteServlet. Both forms POST to it:
     action=load previews the product, action=delete removes its row (SQL DELETE). --%>
<c:if test="${requestScope.products == null}"><c:redirect url="/product_delete"/></c:if>
<c:set var="pageTitle" value="Delete product"/>
<c:set var="adminPage" value="delete"/>
<c:set var="pickerAction" value="/product_delete"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/admin-header.jspf" %>
<main id="main" class="container py-5">
  <p class="eyebrow mb-1">Products &middot; Delete</p>
  <h1 class="h2 mb-1">Delete a product</h1>
  <p class="text-muted-kc mb-4">Choose a product, check it, then confirm to remove its row from the <code>product</code> table.</p>
  <%@ include file="/WEB-INF/jspf/alerts.jspf" %>
  <%@ include file="/WEB-INF/jspf/product-picker.jspf" %>

  <c:if test="${not empty product}">
    <div class="panel p-4 border-danger-subtle">
      <div class="d-flex flex-column flex-md-row gap-4 align-items-md-center">
        <img class="thumb thumb-lg" style="width:160px;height:160px;background:${product.tintHex}" src="${ctx}/mug-image?id=${product.id}" alt="<c:out value='${product.name}'/>">
        <div class="flex-grow-1">
          <p class="eyebrow text-danger mb-1">You are about to delete</p>
          <h2 class="h4 mb-1">#${product.id} &middot; <c:out value="${product.name}"/></h2>
          <p class="text-muted-kc mb-2"><c:out value="${product.description}"/></p>
          <p class="mb-0 small">
            <span class="swatch me-1" style="background:${product.colorHex}"></span><c:out value="${product.color}"/>
            &middot; ${product.sizeLabel} &middot; <strong>${product.priceLabel}</strong>
          </p>
        </div>
      </div>
      <hr>
      <form method="post" action="${ctx}/product_delete" class="d-flex flex-wrap gap-2"
            onsubmit="return confirm('Delete this product permanently? This cannot be undone.');">
        <input type="hidden" name="action" value="delete">
        <input type="hidden" name="id" value="${product.id}">
        <button class="btn btn-danger px-4" type="submit">Delete product #${product.id}</button>
        <a class="btn btn-link" href="${ctx}/product_read">Cancel</a>
      </form>
    </div>
  </c:if>
</main>
</body>
</html>
