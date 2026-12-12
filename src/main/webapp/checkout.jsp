<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- Checkout, rendered by CheckoutServlet. Demo store: no payment details are collected. --%>
<c:if test="${requestScope.summary == null}"><c:redirect url="/checkout"/></c:if>
<c:set var="pageTitle" value="Checkout"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/shop-header.jspf" %>
<main id="main" class="container py-5">
  <h1 class="h2 mb-4">Checkout</h1>
  <%@ include file="/WEB-INF/jspf/alerts.jspf" %>
  <div class="row g-4">
    <div class="col-lg-7">
      <form class="panel p-4" method="post" action="${ctx}/checkout">
        <h2 class="h5 mb-3">Shipping details</h2>
        <div class="mb-3">
          <label class="form-label" for="name">Full name</label>
          <input class="form-control" id="name" name="name" maxlength="80" autocomplete="name" required value="${fn:escapeXml(param.name)}">
        </div>
        <div class="mb-3">
          <label class="form-label" for="email">Email</label>
          <input class="form-control" id="email" name="email" type="email" maxlength="120" autocomplete="email" required value="${fn:escapeXml(param.email)}">
        </div>
        <div class="mb-4">
          <label class="form-label" for="address">Shipping address</label>
          <textarea class="form-control" id="address" name="address" rows="3" maxlength="300" autocomplete="street-address" required><c:out value="${param.address}"/></textarea>
        </div>
        <div class="alert alert-secondary small mb-4">This is a demo store: placing an order shows a confirmation, and no payment is taken.</div>
        <button class="btn btn-kc btn-lg w-100" type="submit">Place order &middot; ${summary.totalLabel}</button>
      </form>
    </div>
    <div class="col-lg-5">
      <div class="panel p-4">
        <h2 class="h5 mb-3">Your order</h2>
        <c:forEach var="line" items="${summary.lines}">
          <div class="d-flex align-items-center gap-3 mb-3">
            <img class="thumb" src="${ctx}/mug-image?id=${line.product.id}" alt="" style="background:${line.product.tintHex}">
            <div class="flex-grow-1 small">
              <div class="fw-semibold"><c:out value="${line.product.name}"/></div>
              <div class="text-muted-kc">Qty ${line.quantity} &middot; ${line.product.sizeLabel}</div>
            </div>
            <div class="small fw-semibold">${line.lineTotalLabel}</div>
          </div>
        </c:forEach>
        <div class="summary-row summary-total"><span>Total</span><span>${summary.totalLabel}</span></div>
        <a class="small" href="${ctx}/cart">&larr; Edit cart</a>
      </div>
    </div>
  </div>
</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
