<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Checkout</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #eef2f3;
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            background: #ffffff;
            width: 420px;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
        }

        h2 {
            margin-top: 0;
            text-align: center;
            color: #333;
        }

        label {
            display: block;
            font-size: 15px;
            margin-bottom: 6px;
            color: #444;
            font-weight: bold;
        }

        textarea,
        select {
            width: 100%;
            padding: 10px;
            font-size: 14px;
            border: 1px solid #bbb;
            border-radius: 6px;
            resize: none;
            margin-bottom: 15px;
        }

        textarea:focus,
        select:focus {
            border-color: #007bff;
            outline: none;
            transition: 0.2s;
        }

        input[type="submit"] {
            width: 100%;
            background: #28a745;
            color: white;
            font-size: 17px;
            padding: 12px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            margin-top: 10px;
        }

        input[type="submit"]:hover {
            background: #218838;
        }
        body {
    font-family: Arial, sans-serif;
    background: linear-gradient(120deg, rgba(255,175,189,0.7), rgba(255,195,160,0.7)), 
                url('https://images.unsplash.com/photo-1600891964599-f61ba0e24092') no-repeat center center/cover;
    margin: 0;
    padding: 0;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}
        
    </style>
</head>

<body>

    <div class="container">
        <h2>Checkout</h2>

        <form action="checkout" method="post">

            <label for="address">Delivery Address:</label>
            <textarea id="address" name="address" required></textarea>

            <label>Payment Method:</label>
            <select name="paymentMethod" required>
                <option value="Credit Card">UPI</option>
                <option value="Cash on Delivery">Cash on Delivery</option>
                <option value="Debit Card">Debit Card</option>
            </select>

            <input type="submit" value="Place Order">

        </form>
    </div>

</body>
</html>
    