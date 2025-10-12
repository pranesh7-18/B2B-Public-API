# API ENDPOINTS DOCUMENTATION

Before this please read:
[readme.md](README.md)

The full OpenAPI specification is available at:
[api-docs.json](api-docs.json)

## Endpoints

### Authentication
![auth](images/auth.png)
### User
![user](images/user.png)
### Vendors
![vendor](images/vendor.png)
### Products
![products](images/product.png)
### Orders
![orders](images/order.png)
### Carts
![cart](images/cart.png)

## Home Page (without login to display products) guide for frontend developers

1. To fetch a product GET /api/product/{productId}
2. To fetch list of products GET /api/products
3. To Advance search like filter products or search by keyword GET /api/products/search

## User guide for frontend developers

1. Create account by POST /api/users/register
2. Login to account by POST /auth/login and if valid token is generated and must be stored in localStorage/cookie in frontend because it must be sent in Bearer Token for each authorized request
3. The edit the details given while creating account PATCH /api/users/profile
4. To see details/profile visit GET /api/users/profile
5. To delete account DELETE /api/users/delete
6. To see cart GET /api/cart
7. To add product to cart POST /api/cart/{productId}
8. To remove product from cart DELETE /api/cart/{productId}
9. To clear/empty your cart PATCH /api/cart/clear
10. To see all your orders GET /api/orders
11. To create order POST /api/orders
12. To add product to a order (only if status is pending) PATCH /api/orders
13. To delete product to a order (only if status is pending) DELETE /api/orders
14. To checkout order (only if status is pending) POST /api/orders/checkout/{orderId}
15. To see a single order GET /api/orders/{orderId}
16. To delete a order (only if status is pending) DELETE /api/orders/{orderId}

## Vendor guide for frontend developers

1. Create account by POST /api/users/register
2. Register as vendor by POST /api/vendors/register
3. To see/edit/delete profile or user details same endpoints of User is used since Vendor is just a User with role "vendor".
4. To edit company name PATCH /api/vendors
5. To see all products owned by a vendor GET /api/vendors/products
6. To see a single product owned by a vendor GET /api/vendors/products/{productId}
7. To unregister as vendor DELETE /api/vendors/delete ,this makes them back as "user" and creates a empty cart and also deletes the product owned by them.
8. To create a product POST /api/products/create
9. To create list of products POST /api/products/createall
10. To replace your product PUT /api/products/{productId}
11. To edit your products PATCH /api/products/{productId}
12. To delete a product DELETE /api/products/{productId}

## Admin guide (Note admin cannot be registerd and manually insert user with role "admin" in DB direcly)

1. To see all users GET /api/users
2. To create list of users POST /api/users
3. To delete a user DELETE /api/users/{userId}

