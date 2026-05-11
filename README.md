# NM-EX4h2
run command : mvn spring-boot:run , 

check output in postman using : 
step 1 add products : POST http://localhost:8080/products 
body - > raw -> json (add more products)

//
{
  "name": "Laptop",
  "category": "Electronics",
  "price": 50000
}
//

view output in postman by:
for paging:
GET http://localhost:8080/products?page=0&size=2 

page=0 mean page 0 if page=1 next page , size=2 displays 2 items 

for sorting:
GET http://localhost:8080/products?page=0&size=5&sort=price 

sort=price sorts the price , sort=name sorts the name
