<%@page contentType="text/html" import="java.sql.*,db.DB" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <%  try {
            Statement st = DB.statement();
            HttpSession s = request.getSession(true);
            String email = (String) s.getAttribute("email");
            if(email==null){response.sendRedirect("Login.html");return;} 

     %>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>User Profile Setup</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f5f7fa;
            background-image: url(https://img.freepik.com/premium-photo/woman-practice-yoga-template-white-green-namaste-copy-space_759575-11182.jpg?w=1480);
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            background-repeat: no-repeat;
            background-size: cover;
            background-attachment: fixed;
            backdrop-filter: blur(1px);
        }

        .container {
            border-radius: 12px;
            box-shadow: 0 4px 15px #7fb69657;
            max-width: 600px;
            width: 100%;
            padding: 30px;
            margin-top: 50px;
            backdrop-filter: blur(3px);
            background-attachment: fixed;
            transition: 0.8s;
        }

        .container:hover {
            box-shadow: 0 4px 15px #7fb69657,
                        0 4px 15px #7fb69657,
                        0 4px 15px #7fb69657,
                        0 4px 15px #7fb69657,
                        0 4px 15px #7fb69657,
                        0 4px 15px #7fb69657,
                        0 4px 15px #7fb69657,
                        0 4px 15px #7fb69657;
            transition: 0.8s;
        }

        h2 {
            text-align: center;
            color: #1d601f;
            margin-bottom: 20px;
        }

        label {
            display: block;
            margin-bottom: 6px;
            font-weight: 500;
            color: #94b58f;
            transition: 0.8s;
        }

        input[type="text"],
        input[type="email"],
        input[type="number"],
        input[type="date"],
        select {
            width: 90%;
            padding: 12px;
            margin-bottom: 15px;
            border-radius: 8px;
            font-size: 1em;
            background-color: #7fb69657;
            color: rgb(21, 21, 21);
            outline: none;
            border: none;
            transition: 0.8s;
        }

        input:focus,
        select:focus {
            outline: none;
        }

        .radio-group {
            display: flex;
            flex-wrap: wrap;
            gap: 20px;
            margin-bottom: 15px;
        }

        .radio-group label {
            display: flex;
            align-items: center;
            gap: 8px;
            cursor: pointer;
        }

        .submit-btn {
            background-color: #1d601f;
            color: white;
            font-weight: bold;
            padding: 14px;
            width: 25%;
            text-align: center;
            margin-left: 30%;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 1em;
            transition: background-color 0.3s;
        }

        .submit-btn:hover {
            background-color: #2f8133;
        }

        @media (max-width: 600px) {
            .radio-group {
                flex-direction: column;
            }

            .container {
                padding: 0;
                background-color: white;
            }

            input {
                height: 20px;
            }

            body {
                color: white;
            }
        }
    </style>
</head>
<body>
    <%
       
            ResultSet rs = st.executeQuery(
                "SELECT full_name, age, gender FROM user_profile WHERE email='" + email + "'"
            );

            if (rs.next()) {
                String name = rs.getString(1);
                String age = rs.getString(2);
                String gende = rs.getString(3);
    %>

    <div class="Parent-Div">
        <div class="container">
            <h2>User Profile Setup</h2>
            <form action="profile" method="post">
                <label for="fullname">Full Name</label>
                <input type="text" id="fullname" name="fullname" value="<%= name %>" readonly>

                <label for="email">Email</label>
                <input type="text" id="email" name="email" value="<%= email %>" readonly>

                <label for="phoneno">Phone</label>
                <input type="text" id="phone" name="phone" placeholder="Enter phone number">

                <label for="dob">Age</label>
                <input type="text" name="age" value="<%= age %>" readonly>

               

                <label>Gender</label>
                <div class="radio-group" readonly>
                    <label><input type="radio" name="gender" value="Male" <%= "Male".equals(gende)?"checked":"" %>> Male</label>
                    <label><input type="radio" name="gender" value="Female" <%= "Female".equals(gende)?"checked":"" %>> Female</label>
                    <label><input type="radio" name="gender" value="Other" <%= "Other".equals(gende)?"checked":"" %>> Other</label>
                </div>

                <label for="height">Height (cm)</label>
                <input type="number" id="height" name="height" placeholder="E.g., 170">

                <label for="weight">Weight (kg)</label>
                <input type="number" id="weight" name="weight" placeholder="E.g., 65">

                <label for="bmi">Body Mass Index (BMI)</label>
                <input type="text" id="bmi" name="bmi" placeholder="BMI can be calculated">

                <label for="activity-level">Activity Level</label>
                <select id="activity-level" name="activity-level">
                    <option value="Sedentary">Sedentary</option>
                    <option value="Moderate">Moderate</option>
                    <option value="Active">Active</option>
                </select>

                <label for="medical-conditions">Known Medical Conditions</label>
                <input type="text" id="medical-conditions" name="medical-conditions" placeholder="E.g., Diabetes">

                <label for="allergies">Allergies</label>
                <input type="text" id="allergies" name="allergies" placeholder="E.g., Pollen, Nuts">

                <label for="fitness-goals">Fitness Goals</label>
                <input type="text" id="fitness-goals" name="fitness-goals" placeholder="E.g., Build muscle">

                <label>Fitness Goal Type</label>
                <div class="radio-group">
                    <label><input type="radio" name="fitness-goal-type" value="Weight loss"> Weight loss</label>
                    <label><input type="radio" name="fitness-goal-type" value="Muscle gain"> Muscle gain</label>
                    <label><input type="radio" name="fitness-goal-type" value="General fitness"> General fitness</label>
                    <label><input type="radio" name="fitness-goal-type" value="Mental wellness"> Mental wellness</label>
                </div>

                <button type="submit" class="submit-btn">Submit</button>
            </form>
        </div>
    </div>

    <%
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    %>
</body>
</html>
