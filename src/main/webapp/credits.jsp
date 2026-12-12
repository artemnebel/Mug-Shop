<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- Attribution for the product photos in images/mugs (Creative Commons photos from Flickr). --%>
<c:set var="pageTitle" value="Photo credits"/>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body>
<%@ include file="/WEB-INF/jspf/shop-header.jspf" %>
<main id="main" class="container py-5">
  <p class="eyebrow mb-1">About our photos</p>
  <h1 class="h2 mb-2">Photo credits</h1>
  <p class="text-muted-kc mb-4" style="max-width: 46rem">
    Our product photos are Creative Commons photos shared on Flickr. Each one was cropped to a square and resized
    for this store. Thank you to the photographers below.
  </p>
  <div class="panel">
    <ol class="list-unstyled m-0">
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=1" aria-label="View product #1"><img class="thumb thumb-lg" src="${ctx}/images/mugs/1.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #1</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/7831824@N04/50059081813" rel="noopener">Monmouth Coffee in my new Featherstone Pottery mug</a>&rdquo;
            by <a href="https://www.flickr.com/photos/7831824@N04" rel="noopener">Bex.Walton</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=2" aria-label="View product #2"><img class="thumb thumb-lg" src="${ctx}/images/mugs/2.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #2</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/147592390@N06/47661327011" rel="noopener">chocolate coffee pouring in white mug - Credit to https://myfriendscoffee.com/</a>&rdquo;
            by <a href="https://www.flickr.com/photos/147592390@N06" rel="noopener">John Beans</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=3" aria-label="View product #3"><img class="thumb thumb-lg" src="${ctx}/images/mugs/3.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #3</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/147592390@N06/40670374903" rel="noopener">black mug - Credit to https://myfriendscoffee.com/</a>&rdquo;
            by <a href="https://www.flickr.com/photos/147592390@N06" rel="noopener">John Beans</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=4" aria-label="View product #4"><img class="thumb thumb-lg" src="${ctx}/images/mugs/4.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #4</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/147592390@N06/33766649748" rel="noopener">red ceramic mug filled with coffee beside MacBook Pro on white wooden desk - Credit to https://myfriendscoffee.com/</a>&rdquo;
            by <a href="https://www.flickr.com/photos/147592390@N06" rel="noopener">John Beans</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=5" aria-label="View product #5"><img class="thumb thumb-lg" src="${ctx}/images/mugs/5.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #5</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/30760976@N04/6869833257" rel="noopener">“Many consider complexity of circumstances and motives to be precious indulgences that can wait until a better world has been achieved.” ―Albert Murray ☕️</a>&rdquo;
            by <a href="https://www.flickr.com/photos/30760976@N04" rel="noopener">anokarina</a>,
            licensed under <a href="https://creativecommons.org/licenses/by-sa/2.0/" rel="license noopener">CC BY-SA 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=6" aria-label="View product #6"><img class="thumb thumb-lg" src="${ctx}/images/mugs/6.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #6</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/28415633@N00/8413734575" rel="noopener">Cafe in Gwangju (광주), South Korea</a>&rdquo;
            by <a href="https://www.flickr.com/photos/28415633@N00" rel="noopener">Jirka Matousek</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=7" aria-label="View product #7"><img class="thumb thumb-lg" src="${ctx}/images/mugs/7.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #7</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/91374488@N07/47346044602" rel="noopener">Green Mug</a>&rdquo;
            by <a href="https://www.flickr.com/photos/91374488@N07" rel="noopener">nick.amoscato</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=8" aria-label="View product #8"><img class="thumb thumb-lg" src="${ctx}/images/mugs/8.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #8</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/147592390@N06/40691449353" rel="noopener">black liquid on white mug beside pine cones - Credit to https://myfriendscoffee.com/</a>&rdquo;
            by <a href="https://www.flickr.com/photos/147592390@N06" rel="noopener">John Beans</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=9" aria-label="View product #9"><img class="thumb thumb-lg" src="${ctx}/images/mugs/9.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #9</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/33907867@N02/4310598981" rel="noopener">CreativeTools.se - PackshotCreator - Coffee mug</a>&rdquo;
            by <a href="https://www.flickr.com/photos/33907867@N02" rel="noopener">Creative Tools</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=10" aria-label="View product #10"><img class="thumb thumb-lg" src="${ctx}/images/mugs/10.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #10</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/28974995@N04/5187038544" rel="noopener">Mug Shot</a>&rdquo;
            by <a href="https://www.flickr.com/photos/28974995@N04" rel="noopener">Bilby Summerhill</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=11" aria-label="View product #11"><img class="thumb thumb-lg" src="${ctx}/images/mugs/11.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #11</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/33899330@N00/6813477570" rel="noopener">Turkish Coffee</a>&rdquo;
            by <a href="https://www.flickr.com/photos/33899330@N00" rel="noopener">the opoponax</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=12" aria-label="View product #12"><img class="thumb thumb-lg" src="${ctx}/images/mugs/12.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #12</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/154602998@N02/44659093962" rel="noopener">Tony Barnes Moonshine Pottery Mugs</a>&rdquo;
            by <a href="https://www.flickr.com/photos/154602998@N02" rel="noopener">lucinda103</a>,
            licensed under <a href="https://creativecommons.org/licenses/by-sa/2.0/" rel="license noopener">CC BY-SA 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=13" aria-label="View product #13"><img class="thumb thumb-lg" src="${ctx}/images/mugs/13.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #13</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/78011127@N00/4382107856" rel="noopener">tea for two</a>&rdquo;
            by <a href="https://www.flickr.com/photos/78011127@N00" rel="noopener">ginnerobot</a>,
            licensed under <a href="https://creativecommons.org/licenses/by-sa/2.0/" rel="license noopener">CC BY-SA 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=14" aria-label="View product #14"><img class="thumb thumb-lg" src="${ctx}/images/mugs/14.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #14</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/39063307@N08/8357703785" rel="noopener">White mug</a>&rdquo;
            by <a href="https://www.flickr.com/photos/39063307@N08" rel="noopener">Branko Collin</a>,
            licensed under <a href="https://creativecommons.org/licenses/by-sa/2.0/" rel="license noopener">CC BY-SA 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=15" aria-label="View product #15"><img class="thumb thumb-lg" src="${ctx}/images/mugs/15.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #15</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/11455809@N06/3310870067" rel="noopener">Tea Mug Cozy</a>&rdquo;
            by <a href="https://www.flickr.com/photos/11455809@N06" rel="noopener">KnitStorm</a>,
            licensed under <a href="https://creativecommons.org/licenses/by-sa/2.0/" rel="license noopener">CC BY-SA 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=16" aria-label="View product #16"><img class="thumb thumb-lg" src="${ctx}/images/mugs/16.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #16</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/69302634@N02/8684076557" rel="noopener">Chai Latte is a blue and white mug</a>&rdquo;
            by <a href="https://www.flickr.com/photos/69302634@N02" rel="noopener">Helena Jacoba</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=17" aria-label="View product #17"><img class="thumb thumb-lg" src="${ctx}/images/mugs/17.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #17</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/78428166@N00/4094360080" rel="noopener">Coffee Mug</a>&rdquo;
            by <a href="https://www.flickr.com/photos/78428166@N00" rel="noopener">Tobyotter</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=18" aria-label="View product #18"><img class="thumb thumb-lg" src="${ctx}/images/mugs/18.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #18</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/147592390@N06/47594348481" rel="noopener">white and black mug near maple leaves and pastry on table - Credit to https://myfriendscoffee.com/</a>&rdquo;
            by <a href="https://www.flickr.com/photos/147592390@N06" rel="noopener">John Beans</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=19" aria-label="View product #19"><img class="thumb thumb-lg" src="${ctx}/images/mugs/19.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #19</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/8838038@N07/7782155288" rel="noopener">Carrot sticks &#x27;n coffee in my handmade mug from Kate. Everything tastes better in handmade mugs. #crafts #abeego #pottery</a>&rdquo;
            by <a href="https://www.flickr.com/photos/8838038@N07" rel="noopener">lindsay.dee.bunny</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
      <li class="d-flex gap-3 align-items-center p-3 border-bottom">
        <a href="${ctx}/mug?id=20" aria-label="View product #20"><img class="thumb thumb-lg" src="${ctx}/images/mugs/20.jpg" alt="" loading="lazy"></a>
        <div class="small">
          <div class="fw-semibold mb-1">Product #20</div>
          <div>&ldquo;<a href="https://www.flickr.com/photos/147592390@N06/40633810963" rel="noopener">tilt-shift photography of yellow mug on table - Credit to https://myfriendscoffee.com/</a>&rdquo;
            by <a href="https://www.flickr.com/photos/147592390@N06" rel="noopener">John Beans</a>,
            licensed under <a href="https://creativecommons.org/licenses/by/2.0/" rel="license noopener">CC BY 2.0</a>. Cropped and resized.</div>
        </div>
      </li>
    </ol>
  </div>
</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
