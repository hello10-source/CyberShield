<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html><head><title>CyberShield | Sign In</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head>
<body class="auth-bg"><div class="auth-card"><div class="brand-mark">CS</div><p class="eyebrow">SECURITY OPERATIONS PLATFORM</p><h1>Welcome back</h1><p class="muted">Sign in to your CyberShield console.</p>
<% if(request.getAttribute("error")!=null){ %><div class="notice error"><%=request.getAttribute("error")%></div><% } %>
<% if(request.getAttribute("success")!=null){ %><div class="notice success"><%=request.getAttribute("success")%></div><% } %>
<form method="post" action="${pageContext.request.contextPath}/login"><label>Email address</label><input type="email" name="email" placeholder="admin@cybershield.local" required><label>Password</label><input type="password" name="password" placeholder="Enter your password" required><button class="btn primary full" type="submit">Sign in to console</button></form>
<div class="demo-credentials"><strong>Demo administrator</strong><br>admin@cybershield.local<br>Password: Admin@123</div>
<p class="muted center">New analyst? <a href="${pageContext.request.contextPath}/register">Create an account</a></p><p class="tiny center">CyberShield academic demonstration • Use synthetic security events only</p></div></body></html>
