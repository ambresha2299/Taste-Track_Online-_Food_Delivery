<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Food Delivery - User Registration</title>

    <!-- Bootstrap -->
    <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <style>
        body {
            background: linear-gradient(135deg, #ff512f, #dd2476);
            height: 100vh;
            margin: 0;
            font-family: 'Poppins', sans-serif;
        }

        .register-card {
            background: #ffffff;
            padding: 35px;
            border-radius: 20px;
            box-shadow: 0px 6px 25px rgba(0, 0, 0, 0.25);
        }

        h3 {
            font-weight: 700;
            color: #333;
        }

        .form-label {
            font-weight: 600;
        }

        .form-control {
            border-radius: 10px;
            padding: 10px;
        }

        .btn-custom {
            background: #ff512f;
            border: none;
            color: #fff;
            padding: 12px;
            border-radius: 10px;
            font-weight: 600;
            transition: 0.3s;
        }

        .btn-custom:hover {
            background: #d94127;
        }

        a {
            color: #dd2476;
            font-weight: 600;
            text-decoration: none;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>

</head>

<body>

<div class="container d-flex justify-content-center align-items-center h-100">
    <div class="col-md-5">

        <div class="register-card">

            <h3 class="text-center mb-4">Create Your Account</h3>

            <form action="register" method="post">

                <div class="mb-3">
                    <label class="form-label">Full Name</label>
                    <input type="text" name="name" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Username</label>
                    <input type="text" name="username" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" name="password" class="form-control" required minlength="6">
                </div>

                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Address</label>
                    <textarea name="address" class="form-control" rows="2" required></textarea>
                </div>

                <div class="mb-3">
                    <label class="form-label">Phone Number (India)</label>
                    <input type="text" name="phone" class="form-control"
                           pattern="[6-9][0-9]{9}"
                           maxlength="10"
                           title="Enter valid Indian 10-digit mobile number starting with 6/7/8/9"
                           required>
                </div>

                <button type="submit" class="btn btn-custom w-100">Register</button>
            </form>

            <div class="mt-3 text-center">
                <a href="user_login.jsp">Already have an account? Login</a>
            </div>

        </div>
    </div>
</div>

</body>
</html>
