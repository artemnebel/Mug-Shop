<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%-- Storefront home page, rendered by ShopServlet (mapped to / and /shop). --%>
<c:if test="${requestScope.mugs == null}"><c:redirect url="/shop"/></c:if>
<c:set var="pageTitle" value="Coffee mugs and cups"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/shop-header.jspf" %>
<main id="main">

  <section class="hero">
    <div class="container">
      <div class="row align-items-center g-5">
        <div class="col-lg-6">
          <p class="eyebrow mb-3">Stoneware, porcelain &amp; enamel</p>
          <h1 class="mb-3">A mug for every kind of morning.</h1>
          <p class="lead text-muted-kc mb-4">
            ${allCount} mugs and cups in ${fn:length(colors)} colors,
            from a ${minSize}&nbsp;oz coffee cup to a ${maxSize}&nbsp;oz latte mug.
            Hand-thrown stoneware, enamel camp mugs and everyday classics.
          </p>
          <div class="d-flex flex-wrap gap-2 mb-4">
            <a class="btn btn-kc btn-lg px-4" href="#shop">Shop the collection</a>
          </div>
          <div class="d-flex flex-wrap gap-4">
            <div class="perk"><span class="perk-dot">${allCount}</span><span><b>Mugs</b><br>in stock now</span></div>
            <div class="perk"><span class="perk-dot">${fn:length(sizes)}</span><span><b>Sizes</b><br>${minSize}&ndash;${maxSize} oz</span></div>
            <div class="perk"><span class="perk-dot">${fn:length(colors)}</span><span><b>Colors</b><br>to choose from</span></div>
          </div>
        </div>
        <div class="col-lg-6">
          <div class="hero-art" aria-hidden="true">
            <c:forEach var="f" items="${featured}" varStatus="st">
              <img class="m${st.count}" src="${ctx}/mug-image?id=${f.id}" alt="" width="400" height="400">
            </c:forEach>
          </div>
        </div>
      </div>
    </div>
  </section>

  <section id="shop" class="py-5">
    <div class="container">
      <div class="d-flex flex-wrap justify-content-between align-items-end gap-3 mb-3">
        <div>
          <p class="eyebrow mb-1">The collection</p>
          <h2 class="h1 mb-0">Shop mugs</h2>
        </div>
        <p class="text-muted-kc mb-0">Showing ${fn:length(mugs)} of ${allCount} mugs</p>
      </div>

      <form class="filter-bar mb-3" method="get" action="${ctx}/shop#shop">
       <div class="row g-2 align-items-end">
        <div class="col-md-4">
          <label class="form-label small mb-1" for="q">Search</label>
          <input class="form-control" id="q" name="q" value="${fn:escapeXml(q)}" placeholder="Enamel, stoneware, latte&hellip;">
        </div>
        <div class="col-6 col-md-2">
          <label class="form-label small mb-1" for="color">Color</label>
          <select class="form-select" id="color" name="color">
            <option value="">All colors</option>
            <c:forEach var="col" items="${colors}">
              <option value="${fn:escapeXml(col.key)}" ${fn:toLowerCase(selColor) == fn:toLowerCase(col.key) ? 'selected' : ''}><c:out value="${col.key}"/></option>
            </c:forEach>
          </select>
        </div>
        <div class="col-6 col-md-2">
          <label class="form-label small mb-1" for="size">Size</label>
          <select class="form-select" id="size" name="size">
            <option value="">All sizes</option>
            <c:forEach var="s" items="${sizes}">
              <option value="${s}" ${selSize == s ? 'selected' : ''}>${s} oz</option>
            </c:forEach>
          </select>
        </div>
        <div class="col-6 col-md-2">
          <label class="form-label small mb-1" for="sort">Sort by</label>
          <select class="form-select" id="sort" name="sort">
            <option value="">Featured</option>
            <option value="price-asc" ${sort == 'price-asc' ? 'selected' : ''}>Price: low to high</option>
            <option value="price-desc" ${sort == 'price-desc' ? 'selected' : ''}>Price: high to low</option>
            <option value="size-asc" ${sort == 'size-asc' ? 'selected' : ''}>Size: small to large</option>
            <option value="size-desc" ${sort == 'size-desc' ? 'selected' : ''}>Size: large to small</option>
            <option value="name" ${sort == 'name' ? 'selected' : ''}>Name</option>
          </select>
        </div>
        <div class="col-6 col-md-2 d-flex gap-2">
          <button class="btn btn-kc flex-fill" type="submit">Apply</button>
          <a class="btn btn-outline-kc" href="${ctx}/shop#shop" title="Clear filters">Clear</a>
        </div>
       </div>
      </form>

      <div class="d-flex flex-wrap gap-2 mb-4" aria-label="Shop by color">
        <c:forEach var="col" items="${colors}">
          <c:url var="colorUrl" value="/shop"><c:param name="color" value="${col.key}"/></c:url>
          <a class="chip ${fn:toLowerCase(selColor) == fn:toLowerCase(col.key) ? 'active' : ''}" href="${fn:escapeXml(colorUrl)}#shop">
            <span class="swatch" style="background:${col.value}"></span><c:out value="${col.key}"/>
          </a>
        </c:forEach>
      </div>

      <c:choose>
        <c:when test="${empty mugs}">
          <div class="panel p-5 text-center">
            <h3 class="h4">No mugs match those filters</h3>
            <p class="text-muted-kc">Try another color or size.</p>
            <a class="btn btn-kc" href="${ctx}/shop#shop">Show all mugs</a>
          </div>
        </c:when>
        <c:otherwise>
          <div class="row row-cols-1 row-cols-sm-2 row-cols-lg-3 row-cols-xl-4 g-4">
            <c:forEach var="m" items="${mugs}">
              <div class="col">
                <article class="mug-card">
                  <a class="mug-media" href="${ctx}/mug?id=${m.id}" style="background:${m.tintHex}" tabindex="-1" aria-hidden="true">
                    <img src="${ctx}/mug-image?id=${m.id}" alt="" loading="lazy" width="400" height="400">
                  </a>
                  <div class="p-3 d-flex flex-column flex-grow-1">
                    <h3 class="h6 mug-title mb-1"><a href="${ctx}/mug?id=${m.id}"><c:out value="${m.name}"/></a></h3>
                    <p class="small text-muted-kc mb-3">
                      <span class="swatch me-1" style="background:${m.colorHex}"></span><c:out value="${m.color}"/> &middot; ${m.sizeLabel}
                    </p>
                    <div class="mt-auto d-flex justify-content-between align-items-center gap-2">
                      <span class="price">${m.priceLabel}</span>
                      <form method="post" action="${ctx}/cart" class="m-0">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="id" value="${m.id}">
                        <input type="hidden" name="qty" value="1">
                        <button class="btn btn-sm btn-kc" type="submit">Add to cart</button>
                      </form>
                    </div>
                  </div>
                </article>
              </div>
            </c:forEach>
          </div>
        </c:otherwise>
      </c:choose>
    </div>
  </section>

</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
