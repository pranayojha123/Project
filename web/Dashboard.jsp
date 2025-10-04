<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>
    <% 
            HttpSession s = request.getSession(true);
            String email = (String) s.getAttribute("email");
            if(email==null){response.sendRedirect("Login.html");return;} 
        
     %>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Health & Wellness Dashboard</title>
    <link rel="stylesheet" href="styles.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Arial', sans-serif;
            background-color: #f0f4f8;
            color: #333;
            background-repeat: no-repeat;
            background-size: cover;
            background-attachment: fixed;
            backdrop-filter: blur(1px);
            background-image: url(https://img.freepik.com/premium-photo/woman-practice-yoga-template-white-green-namaste-copy-space_759575-11182.jpg?w=1480);
        }

        .container {
            max-width: 1200px;
            margin: auto;
            padding: 20px;
            text-align: center;
            margin-top: 150px;
        }

        h1 {
            font-size: 2rem;
            margin-bottom: 30px;
            color: #2c3e50;
        }

        .grid {
            display: grid;
            grid-template-columns: auto auto auto;
            gap: 50px;
        }

        .card {
            background-color: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
            cursor: pointer;
            border: none;
            width: 100%;
        }

        .card i {
            font-size: 2.5rem;
            color: #7fb696de;
            margin-bottom: 10px;
        }

        .card span {
            font-size: 1.1rem;
            font-weight: 500;
        }

        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
            background-color: #caffdfc5;
            color: #244d35;
        }

        @media (max-width: 600px) {
            .card {
                padding: 20px;
            }

            h1 {
                font-size: 1.5rem;
            }
        }
    </style>
</head>

<body>
    <div class="container">
        <h1><i class="fas fa-leaf"></i> Health & Wellness Dashboard</h1>

        <form action="DashboardHandler" method="post">
            <div class="grid">
                <button type="submit" name="action" value="profile" class="card">
                    <i class="fas fa-user"></i><span>Profile Setup</span>
                </button>

                <button type="submit" name="action" value="biometric" class="card">
                    <i class="fas fa-heartbeat"></i><span>Biometric Dashboard</span>
                </button>

                <button type="submit" name="action" value="ai" class="card">
                    <i class="fas fa-brain"></i><span>AI Recommendations</span>
                </button>

                <button type="submit" name="action" value="progress" class="card">
                    <i class="fas fa-chart-line"></i><span>Progress Tracking</span>
                </button>

                <button type="submit" name="action" value="community" class="card">
                    <i class="fas fa-users"></i><span>Community</span>
                </button>

                <button type="submit" name="action" value="experts" class="card">
                    <i class="fas fa-user-md"></i><span>Gamification</span>
                </button>
            </div>
        </form>
    </div>
</body>

</html>
