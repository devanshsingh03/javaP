<%@ page import="java.util.*"%>
<%@ page import="com.shop.entity.Product"%>

<%
List<Product> products =
    (List<Product>) request.getAttribute("products");
%>

<% for(Product p : products){ %>
<p>
<%= p.getName() %> - ₹<%= p.getPrice() %>
<form action="cart" method="post">
<input type="hidden" name="product" value="<%=p.getName()%>">
<button>Add to Cart</button>
</form>
</p>
<% } %>

<a href="cart.jsp">View Cart</a>
<a href="logout">Logout</a>
