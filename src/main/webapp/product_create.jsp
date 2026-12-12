<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- CRUD - Create. Rendered by ProductCreateServlet; the form POSTs back to it to INSERT a product row. --%>
<c:if test="${requestScope.palette == null}"><c:redirect url="/product_create"/></c:if>
<c:set var="pageTitle" value="Create product"/>
<c:set var="adminPage" value="create"/>
<c:set var="v_name" value="${param.name}"/>
<c:set var="v_description" value="${param.description}"/>
<c:set var="v_color" value="${param.color}"/>
<c:set var="v_size" value="${param.size}"/>
<c:set var="v_price" value="${param.price}"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/admin-header.jspf" %>
<main id="main" class="container py-5">
  <p class="eyebrow mb-1">Products &middot; Create</p>
  <h1 class="h2 mb-1">Create a product</h1>
  <p class="text-muted-kc mb-4">Adds a new row to the <code>product</code> table. It appears in the shop right away.</p>
  <%@ include file="/WEB-INF/jspf/alerts.jspf" %>
  <div class="row g-4">
    <div class="col-lg-8">
      <form id="productForm" class="panel p-4" method="post" action="${ctx}/product_create" enctype="multipart/form-data">
        <%@ include file="/WEB-INF/jspf/product-fields.jspf" %>
        <div class="d-flex gap-2 mt-4">
          <button class="btn btn-kc px-4" type="submit">Create product</button>
          <a class="btn btn-link" href="${ctx}/product_read">Cancel</a>
        </div>
      </form>
    </div>
  </div>
</main>
</body>
</html>
