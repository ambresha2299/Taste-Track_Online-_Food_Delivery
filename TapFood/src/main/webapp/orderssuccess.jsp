<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Order Successful</title>

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: "Poppins", sans-serif;
            background: #f0f4ff;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .success-container {
            background: #ffffff;
            padding: 40px 60px;
            border-radius: 20px;
            text-align: center;
            box-shadow: 0 10px 25px rgba(0,0,0,0.1);
            animation: pop 0.8s ease-out;
        }

        @keyframes pop {
            0% { transform: scale(0.5); opacity: 0; }
            100% { transform: scale(1); opacity: 1; }
        }

        .checkmark {
            width: 110px;
            height: 110px;
            border-radius: 50%;
            background: #4CAF50;
            margin: 0 auto 20px;
            position: relative;
            animation: scaleIn 0.5s ease forwards;
        }

        @keyframes scaleIn {
            0% { transform: scale(0); }
            100% { transform: scale(1); }
        }

        .checkmark::after {
            content: "";
            position: absolute;
            left: 32px;
            top: 55px;
            width: 25px;
            height: 50px;
            border: solid white;
            border-width: 0 10px 10px 0;
            transform: rotate(45deg);
            animation: draw 0.6s ease-out 0.5s forwards;
            opacity: 0;
        }

        @keyframes draw {
            0% { opacity: 0; height: 0; }
            100% { opacity: 1; height: 50px; }
        }

        h1 {
            color: #333;
            font-size: 28px;
            margin-top: 10px;
        }

        p {
            color: #555;
            font-size: 18px;
        }

        .home-btn {
            margin-top: 25px;
            padding: 12px 28px;
            background: #4CAF50;
            color: white;
            font-size: 18px;
            border: none;
            border-radius: 30px;
            cursor: pointer;
            transition: 0.3s;
            text-decoration: none;
            display: inline-block;
        }

        .home-btn:hover {
            background: #43a047;
            transform: scale(1.05);
        }
    </style>
</head>
<body>

    <div class="success-container">
        <div class="checkmark"></div>

        <h1>Order Placed Successfully!</h1>
        <p>Your delicious food is being prepared 🎉</p>

        <a href="home" class="home-btn">Go to Home</a>
    </div>

</body>
</html>
