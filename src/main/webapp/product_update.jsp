<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- CRUD - Update. Rendered by ProductUpdateServlet. Both forms POST to it:
     action=load picks the product, action=update saves the changes (SQL UPDATE). --%>
<c:if test="${requestScope.products == null}"><c:redirect url="/product_update"/></c:if>
<c:set var="pageTitle" value="Update product"/>
<c:set var="adminPage" value="update"/>
<c:set var="pickerAction" value="/product_update"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/admin-header.jspf" %>
<main id="main" class="container py-5">
  <p class="eyebrow mb-1">Products &middot; Update</p>
  <h1 class="h2 mb-1">Update a product</h1>
  <p class="text-muted-kc mb-4">Choose a product, change any field, and save to update its row in the <code>product</code> table.</p>
  <%@ include file="/WEB-INF/jspf/alerts.jspf" %>
  <%@ include file="/WEB-INF/jspf/product-picker.jspf" %>

  <c:if test="${not empty product}">
    <c:choose>
      <c:when test="${not empty errors and param.action == 'update'}">
        <c:set var="v_name" value="${param.name}"/>
        <c:set var="v_description" value="${param.description}"/>
        <c:set var="v_color" value="${param.color}"/>
        <c:set var="v_size" value="${param.size}"/>
        <c:set var="v_price" value="${param.price}"/>
      </c:when>
      <c:otherwise>
        <c:set var="v_name" value="${product.name}"/>
        <c:set var="v_description" value="${product.description}"/>
        <c:set var="v_color" value="${product.color}"/>
        <c:set var="v_size" value="${product.size}"/>
        <c:set var="v_price" value="${product.price}"/>
      </c:otherwise>
    </c:choose>
    <div class="row g-4">
      <div class="col-lg-8">
        <form id="productForm" class="panel p-4" method="post" action="${ctx}/product_update" enctype="multipart/form-data">
          <input type="hidden" name="action" value="update">
          <input type="hidden" name="id" value="${product.id}">
          <h2 class="h5 mb-3">Editing product #${product.id}</h2>
          <%@ include file="/WEB-INF/jspf/product-fields.jspf" %>
          <div class="d-flex gap-2 mt-4">
            <button class="btn btn-kc px-4" type="submit">Save changes</button>
            <a class="btn btn-link" href="${ctx}/product_read">Cancel</a>
          </div>
        </form>
      </div>
      <c:if test="${hasPhoto}">
        <div class="col-lg-4">
          <div class="panel p-3 text-center sticky-lg-top" style="top: 1.5rem">
            <p class="eyebrow mb-2">Current photo</p>
            <img class="img-fluid preview-box" src="${ctx}/mug-image?id=${product.id}" alt="Photo of product #${product.id}" width="400" height="400">
            <p class="small text-muted-kc mt-2 mb-0">${hasUploadedPhoto ? 'Uploaded in the admin.' : 'Built-in store photo.'}</p>
          </div>
        </div>
      </c:if>
    </div>
  </c:if>
</main>
</body>
</html>
