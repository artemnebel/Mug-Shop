<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- Order confirmation. CheckoutServlet stores the order in the session as lastOrder, then redirects here. --%>
<c:set var="order" value="${sessionScope.lastOrder}"/>
<c:set var="pageTitle" value="Order confirmed"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/shop-header.jspf" %>
<main id="main" class="container py-5">
  <c:choose>
    <c:when test="${empty order}">
      <div class="panel p-5 text-center">
        <h1 class="h3">No recent order</h1>
        <p class="text-muted-kc">Orders you place will be confirmed here.</p>
        <a class="btn btn-kc" href="${ctx}/shop#shop">Shop mugs</a>
      </div>
    </c:when>
    <c:otherwise>
      <div class="row justify-content-center">
        <div class="col-lg-8">
          <div class="panel p-4 p-md-5">
            <div class="text-center mb-4">
              <div class="success-mark mb-3">
                <svg width="30" height="30" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true"><path d="M5 12l5 5L20 7"/></svg>
              </div>
              <h1 class="h2 mb-1">Thank you, <c:out value="${order.customerName}"/>!</h1>
              <p class="text-muted-kc mb-0">Order <strong class="text-body">${order.number}</strong> &middot; placed ${order.placedAt}</p>
            </div>

            <c:forEach var="line" items="${order.summary.lines}">
              <div class="d-flex align-items-center gap-3 py-2 border-bottom">
                <img class="thumb" src="${ctx}/mug-image?id=${line.product.id}" alt="" style="background:${line.product.tintHex}">
                <div class="flex-grow-1">
                  <div class="fw-semibold"><c:out value="${line.product.name}"/></div>
                  <div class="small text-muted-kc"><c:out value="${line.product.color}"/> &middot; ${line.product.sizeLabel} &middot; Qty ${line.quantity}</div>
                </div>
                <div class="fw-semibold">${line.lineTotalLabel}</div>
              </div>
            </c:forEach>
            <div class="ms-auto mt-3" style="max-width: 20rem">
              <div class="summary-row summary-total"><span>Total</span><span>${order.summary.totalLabel}</span></div>
            </div>

            <div class="row g-3 mt-4 small">
              <div class="col-sm-6">
                <div class="text-muted-kc">Shipping to</div>
                <div class="pre-line"><c:out value="${order.address}"/></div>
              </div>
              <div class="col-sm-6">
                <div class="text-muted-kc">Confirmation email</div>
                <div><c:out value="${order.email}"/></div>
              </div>
            </div>
            <p class="small text-muted-kc mt-4 mb-0">Demo store: no payment was taken and no email is sent.</p>
            <div class="text-center mt-4">
              <a class="btn btn-kc px-4" href="${ctx}/shop#shop">Keep shopping</a>
            </div>
          </div>
        </div>
      </div>
    </c:otherwise>
  </c:choose>
</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
