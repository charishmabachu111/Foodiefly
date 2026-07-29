<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.Models.User,com.tap.Models.Cart" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Profile - Foodiefly</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="profile.css">
    <link rel="icon" type="image/x-icon" href="images/favicon.ico">
</head>
<body>
    <header>
        <nav>
            <div class="logo">
            <a href="homePage"><img src="images/foodieFlyU.jpg" alt="Logo"></a>
            </div>
            <div class="nav-items">
                <div class="location">
                    <span>Location</span>
                    <p>Bangalore, Karnataka, India</p>
                </div>
                <div class="nav-links">
                    <a href="#"><i class="fas fa-search"></i> Search</a>
                    <a href="#"><i class="fas fa-percent"></i> Offers</a>
                    <div class="dropdown">
                        <a href="#"><i class="fas fa-user"></i> Account</a>
                        <div class="dropdown-content">
                            <a href="profile.jsp">Profile</a>
                            <a href="#">Orders</a>
                            <a href="#">Favorites</a>
                            <a href="#">Settings</a>
                            <a href="signin.jsp">Log out</a>
                        </div>
                    </div>
                    <a href="cart.jsp"><i class="fas fa-shopping-cart"></i> Cart</a>
                </div>
            </div>
        </nav>
    </header>

    <div class="container">
        <aside class="sidebar">
            <ul>
                <li><a href="#">Profile</a></li>
                <li><a href="#">Orders</a></li>
                <li><a href="#">Favourites</a></li>
                <li><a href="#">Settings</a></li>
            </ul>
        </aside>
        
        <%
        User user = (User) session.getAttribute("user");
        if(user == null) {
    	%>    	

    	<p>Session expired please Login again</p>
		<form action="signin.jsp">
		<input type="submit" value="Signin" class="">
		</form>
    	<% 
        }
        %>
        
        <div class="content">
            <h2>Past Orders</h2>
            <div class="order-card">
                <div class="order-header">
                    <div class="restaurant-info">
                        <img src="images/restaurant.jpg" alt="Restaurant" class="restaurant-img">
                        <div>
                            <h3>Mourya Biryani Point-Arundelpet</h3>
                            <p>Arundelpet</p>
                            <p class="order-id">ORDER #201455340058868 | Thu, Mar 20, 2025, 09:19 PM</p>
                        </div>
                    </div>
                    <div class="delivery-status">
                        <p>Delivered on Thu, Mar 20, 2025, 09:45 PM</p>
                        <i class="fas fa-check-circle delivered"></i>
                    </div>
                </div>
                <div class="order-details">
                    <p>Special Chicken Fried Rice x 1</p>
                    <p class="total">Total Paid: ₹ 305</p>
                </div>
                <div class="order-actions">
                    <button class="btn-reorder">REORDER</button>
                    <button class="btn-help">HELP</button>
                    <a href="#" class="view-details">VIEW DETAILS</a>
                </div>
            </div>
        </div> 
        
    </div>
</body>
</html>
