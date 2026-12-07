<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html><head><title>CyberShield | Register</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"></head>
<body class="auth-bg"><div class="auth-card"><div class="brand-mark">CS</div><p class="eyebrow">ANALYST ACCESS</p><h1>Create account</h1><p class="muted">Register as a CyberShield analyst.</p>
<% if(request.getAttribute("error")!=null){ %><div class="notice error"><%=request.getAttribute("error")%></div><% } %>
<form method="post" action="${pageContext.request.contextPath}/register"><label>Full name</label><input name="fullName" required><label>Email address</label><input type="email" name="email" required><label>Password</label><input type="password" name="password" minlength="8" required><button class="btn primary full">Create account</button></form>
<p class="muted center"><a href="${pageContext.request.contextPath}/login">Back to sign in</a></p></div></body></html>
