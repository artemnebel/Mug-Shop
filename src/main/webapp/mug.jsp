<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- Product detail page, rendered by MugServlet (/mug?id=N). --%>
<c:if test="${requestScope.product == null}"><c:redirect url="/shop"/></c:if>
<c:set var="pageTitle" value="${product.name}"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/shop-header.jspf" %>
<main id="main" class="container py-5">
  <nav aria-label="breadcrumb" class="mb-4">
    <ol class="breadcrumb small mb-0">
      <li class="breadcrumb-item"><a href="${ctx}/shop#shop">Shop</a></li>
      <li class="breadcrumb-item active" aria-current="page"><c:out value="${product.name}"/></li>
    </ol>
  </nav>

  <div class="row g-5 align-items-center">
    <div class="col-lg-6">
      <div class="detail-media" style="background:${product.tintHex}">
        <img src="${ctx}/mug-image?id=${product.id}" alt="<c:out value='${product.name}'/>, ${fn:escapeXml(product.color)}, ${product.sizeLabel}" width="400" height="400">
      </div>
    </div>
    <div class="col-lg-6">
      <p class="eyebrow mb-2"><c:out value="${product.color}"/> &middot; ${product.sizeLabel}</p>
      <h1 class="display-6 fw-bold mb-2"><c:out value="${product.name}"/></h1>
      <p class="fs-3 fw-semibold mb-3">${product.priceLabel}</p>
      <p class="lead text-muted-kc mb-4"><c:out value="${product.description}"/></p>

      <dl class="row spec mb-4">
        <dt class="col-4">Color</dt>
        <dd class="col-8"><span class="swatch me-2" style="background:${product.colorHex}"></span><c:out value="${product.color}"/></dd>
        <dt class="col-4">Capacity</dt>
        <dd class="col-8">${product.size} fl oz</dd>
        <dt class="col-4">Product ID</dt>
        <dd class="col-8">#${product.id}</dd>
      </dl>

      <form method="post" action="${ctx}/cart" class="d-flex flex-wrap align-items-end gap-2 mb-3">
        <input type="hidden" name="action" value="add">
        <input type="hidden" name="id" value="${product.id}">
        <div>
          <label class="form-label small mb-1" for="qty">Quantity</label>
          <input class="form-control qty-input" id="qty" name="qty" type="number" min="1" max="99" value="1" required>
        </div>
        <button class="btn btn-kc btn-lg px-4" type="submit">Add to cart</button>
      </form>
    </div>
  </div>

  <c:if test="${not empty related}">
    <section class="mt-5 pt-4">
      <h2 class="h3 mb-4">You might also like</h2>
      <div class="row row-cols-2 row-cols-lg-4 g-4">
        <c:forEach var="r" items="${related}">
          <div class="col">
            <article class="mug-card">
              <a class="mug-media" href="${ctx}/mug?id=${r.id}" style="background:${r.tintHex}" tabindex="-1" aria-hidden="true">
                <img src="${ctx}/mug-image?id=${r.id}" alt="" loading="lazy" width="400" height="400">
              </a>
              <div class="p-3">
                <h3 class="h6 mug-title mb-1"><a href="${ctx}/mug?id=${r.id}"><c:out value="${r.name}"/></a></h3>
                <p class="small text-muted-kc mb-0"><c:out value="${r.color}"/> &middot; ${r.sizeLabel} &middot; <strong class="text-body">${r.priceLabel}</strong></p>
              </div>
            </article>
          </div>
        </c:forEach>
      </div>
    </section>
  </c:if>
</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
