-- Real product photos were added in webapp/images/mugs/{product_id}.jpg.
-- This updates the 20 seeded mugs so each row describes its photo.
-- A row is only changed while it still has its original seeded name, so edits made in the admin are kept.

UPDATE product SET product_name = 'Cobalt Drip Glaze Stoneware Mug',
    product_description = 'Hand-thrown stoneware in a deep cobalt glaze that breaks to sea green around the foot. Rounded belly, wide loop handle and a speckled satin finish. Every glaze run is one of a kind.',
    product_color = 'Cobalt', product_size = 12, product_price = 28.00
    WHERE product_id = 1 AND product_name = 'Speckled Oat Stoneware Mug';

UPDATE product SET product_name = 'Speckled White Cocoa Mug',
    product_description = 'Wide, low stoneware mug in speckled oatmeal white with a soft matte glaze. Roomy enough for hot chocolate with plenty of space left for whipped cream.',
    product_color = 'White', product_size = 14, product_price = 24.00
    WHERE product_id = 2 AND product_name = 'Midnight Galaxy Mug';

UPDATE product SET product_name = 'Adventure Begins Camp Mug',
    product_description = 'Lightweight black enamel camp mug with a white rolled rim and a mountain print that reads Adventure Begins. Made for campfires, road trips and backyard mornings.',
    product_color = 'Black', product_size = 12, product_price = 18.00
    WHERE product_id = 3 AND product_name = 'Sage Botanical Mug';

UPDATE product SET product_name = 'Red Flared Coffee Mug',
    product_description = 'Glossy tomato-red mug with a gently flared rim and a slim C-shaped handle. A bright pop of color for a minimalist desk.',
    product_color = 'Red', product_size = 12, product_price = 16.00
    WHERE product_id = 4 AND product_name = 'Terracotta Sunrise Mug';

UPDATE product SET product_name = 'Turquoise Cappuccino Mug',
    product_description = 'Big, wide-mouthed mug in glossy turquoise, made for frothy cappuccinos and two-handed mornings.',
    product_color = 'Turquoise', product_size = 16, product_price = 22.00
    WHERE product_id = 5 AND product_name = 'Ocean Wave Mug';

UPDATE product SET product_name = 'Blush "Coffee" Mug',
    product_description = 'Soft blush-pink mug with COFFEE lettered in white along the side. Simple, sweet and just the right size for a latte.',
    product_color = 'Blush Pink', product_size = 12, product_price = 18.50
    WHERE product_id = 6 AND product_name = 'Blush Polka Dot Mug';

UPDATE product SET product_name = 'Apple Green Diner Mug',
    product_description = 'Heavy diner-style mug in glossy apple green. The thick wall keeps coffee hot, and the wide handle fits the whole hand.',
    product_color = 'Apple Green', product_size = 14, product_price = 17.00
    WHERE product_id = 7 AND product_name = 'Alpine Mountain Mug';

UPDATE product SET product_name = 'Blue Rim Enamel Mug',
    product_description = 'Classic white enamel mug with a navy-blue rolled rim. Light and tough, at home on a hike or on a holiday table.',
    product_color = 'White', product_size = 10, product_price = 15.00
    WHERE product_id = 8 AND product_name = 'Breton Stripe Mug';

UPDATE product SET product_name = 'Black Dot Burst Latte Mug',
    product_description = 'Tall, tapered latte mug in matte black with hand-dotted cream starbursts and a graceful curved handle.',
    product_color = 'Black', product_size = 16, product_price = 21.00
    WHERE product_id = 9 AND product_name = 'Lavender Heart Mug';

UPDATE product SET product_name = 'Yellow Smiley Face Mug',
    product_description = 'Cheerful yellow mug with a big white smile and two round eyes. Makes the first coffee of the day a little brighter.',
    product_color = 'Sunshine Yellow', product_size = 11, product_price = 14.50
    WHERE product_id = 10 AND product_name = 'Mustard Gingham Mug';

UPDATE product SET product_name = 'Turkish Coffee Cup and Saucer',
    product_description = 'Small porcelain cup and saucer covered in a traditional floral pattern in blue, red and green. Sized for Turkish coffee or a double espresso.',
    product_color = 'Cobalt', product_size = 3, product_price = 19.00
    WHERE product_id = 11 AND product_name = 'Charcoal Espresso Cup';

UPDATE product SET product_name = 'Seafoam Hand-Thrown Mug',
    product_description = 'Hand-thrown stoneware mug with a pinched waist and layered seafoam, teal and blue glazes that pool into darker pockets. Each piece is unique.',
    product_color = 'Seafoam', product_size = 10, product_price = 34.00
    WHERE product_id = 12 AND product_name = 'Coral Two-Tone Dipped Mug';

UPDATE product SET product_name = 'Red Hearts Latte Mug',
    product_description = 'Tall, slightly tapered mug printed all over with lace-pattern red hearts on a cream background. A sweet gift for someone you love.',
    product_color = 'Red', product_size = 12, product_price = 19.50
    WHERE product_id = 13 AND product_name = 'Confetti Terrazzo Mug';

UPDATE product SET product_name = 'Classic White Mug',
    product_description = 'The everyday essential: a plain white glazed mug with straight sides and a squared handle. Goes with everything and stacks with ease.',
    product_color = 'White', product_size = 11, product_price = 12.00
    WHERE product_id = 14 AND product_name = '"Good Morning" Script Mug';

UPDATE product SET product_name = 'Knit Tea Cozy Mug',
    product_description = 'Glossy black mug wearing a hand-knit red cozy with an embroidered tea tag. Keeps your brew warm and your hands cool.',
    product_color = 'Black', product_size = 12, product_price = 23.00
    WHERE product_id = 15 AND product_name = '"But First, Coffee" Mug';

UPDATE product SET product_name = 'Cream and Navy Tapered Mug',
    product_description = 'Tapered stoneware mug in warm cream with a navy-blue rim and handle. Lovely for chai lattes and cinnamon-dusted cappuccinos.',
    product_color = 'Cream', product_size = 14, product_price = 20.00
    WHERE product_id = 16 AND product_name = 'Teal Pinstripe Latte Mug';

UPDATE product SET product_name = 'Honey Brown Drip Mug',
    product_description = 'Handmade stoneware mug with a glossy honey-brown glaze that runs down toward the base. Low, wide shape with a generous handle.',
    product_color = 'Honey Brown', product_size = 10, product_price = 30.00
    WHERE product_id = 17 AND product_name = 'Burgundy Monogram Mug';

UPDATE product SET product_name = 'Vintage Cocoa Enamel Mug',
    product_description = 'White enamel mug with a black rolled rim and a vintage-style hot chocolate print. Made for cocoa on cool autumn afternoons.',
    product_color = 'White', product_size = 12, product_price = 16.50
    WHERE product_id = 18 AND product_name = 'Mint Garden Mug';

UPDATE product SET product_name = 'Little Bird Handmade Mug',
    product_description = 'Handmade cream stoneware mug with a tiny bird perched on a fine painted line. Quiet, charming and slightly different every time.',
    product_color = 'Cream', product_size = 10, product_price = 27.00
    WHERE product_id = 19 AND product_name = 'Slate Sunset Camp Mug';

UPDATE product SET product_name = 'Sunshine Cup and Saucer',
    product_description = 'Glossy sunshine-yellow cup with a matching saucer. Just right for a flat white with breakfast in the sun.',
    product_color = 'Sunshine Yellow', product_size = 8, product_price = 17.50
    WHERE product_id = 20 AND product_name = 'Rose Gold Dot Espresso Cup';
