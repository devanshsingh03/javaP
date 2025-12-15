<%@ page import="java.util.List" %>
<%
List<String> cart = (List<String>)session.getAttribute("cart");
%>
<h3>Your Cart</h3>
<% if(cart!=null){
for(String c:cart){%>
<p><%=c%></p>
<%}}%>
<a href="products">Back</a>