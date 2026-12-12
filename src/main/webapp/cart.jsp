<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- Shopping cart, rendered by CartServlet. --%>
<c:if test="${requestScope.summary == null}"><c:redirect url="/cart"/></c:if>
<c:set var="pageTitle" value="Your cart"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/shop-header.jspf" %>
<main id="main" class="container py-5">
  <h1 class="h2 mb-4">Your cart</h1>

  <c:if test="${not empty added}">
    <div class="alert alert-success d-flex align-items-center gap-3" role="status">
      <img class="thumb" src="${ctx}/mug-image?id=${added.id}" alt="" style="background:${added.tintHex}">
      <span>Added <strong><c:out value="${added.name}"/></strong> to your cart.</span>
    </div>
  </c:if>

  <c:choose>
    <c:when test="${empty summary.lines}">
      <div class="panel p-5 text-center">
        <h2 class="h4">Your cart is empty</h2>
        <p class="text-muted-kc">Find a mug you love and it will show up here.</p>
        <a class="btn btn-kc" href="${ctx}/shop#shop">Shop mugs</a>
      </div>
    </c:when>
    <c:otherwise>
      <div class="row g-4">
        <div class="col-lg-8">
          <div class="panel">
            <c:forEach var="line" items="${summary.lines}">
              <c:set var="p" value="${line.product}"/>
              <div class="d-flex flex-wrap align-items-center gap-3 p-3 border-bottom">
                <a href="${ctx}/mug?id=${p.id}"><img class="thumb thumb-lg" src="${ctx}/mug-image?id=${p.id}" alt="" style="background:${p.tintHex}"></a>
                <div class="flex-grow-1" style="min-width: 10rem">
                  <a class="fw-semibold text-body text-decoration-none" href="${ctx}/mug?id=${p.id}"><c:out value="${p.name}"/></a>
                  <div class="small text-muted-kc"><span class="swatch me-1" style="background:${p.colorHex}"></span><c:out value="${p.color}"/> &middot; ${p.sizeLabel} &middot; ${p.priceLabel} each</div>
                </div>
                <form method="post" action="${ctx}/cart" class="d-flex align-items-center gap-2 m-0">
                  <input type="hidden" name="action" value="update">
                  <input type="hidden" name="id" value="${p.id}">
                  <label class="visually-hidden" for="qty${p.id}">Quantity</label>
                  <input class="form-control form-control-sm qty-input" id="qty${p.id}" name="qty" type="number" min="0" max="99" value="${line.quantity}">
                  <button class="btn btn-sm btn-outline-kc" type="submit">Update</button>
                </form>
                <div class="fw-semibold text-end" style="min-width: 5rem">${line.lineTotalLabel}</div>
                <form method="post" action="${ctx}/cart" class="m-0">
                  <input type="hidden" name="action" value="remove">
                  <input type="hidden" name="id" value="${p.id}">
                  <button class="btn btn-sm btn-link text-danger" type="submit" aria-label="Remove ${fn:escapeXml(p.name)}">Remove</button>
                </form>
              </div>
            </c:forEach>
            <div class="d-flex justify-content-between align-items-center p-3">
              <a href="${ctx}/shop#shop">&larr; Continue shopping</a>
              <form method="post" action="${ctx}/cart" class="m-0">
                <input type="hidden" name="action" value="clear">
                <button class="btn btn-sm btn-link text-muted-kc" type="submit">Empty cart</button>
              </form>
            </div>
          </div>
        </div>
        <div class="col-lg-4">
          <div class="panel p-4">
            <h2 class="h5 mb-3">Order summary</h2>
            <div class="summary-row"><span>Items</span><span>${summary.count}</span></div>
            <div class="summary-row summary-total"><span>Total</span><span>${summary.totalLabel}</span></div>
            <a class="btn btn-kc btn-lg w-100 mt-3" href="${ctx}/checkout">Checkout</a>
          </div>
        </div>
      </div>
    </c:otherwise>
  </c:choose>
</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
