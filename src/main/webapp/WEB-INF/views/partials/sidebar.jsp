<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>

<aside class="sidebar">

    <!-- BRAND -->
    <div class="brand">
        <div class="brand-mark small">CS</div>

        <div>
            <b>CYBERSHIELD</b>
            <small>THREAT INTELLIGENCE</small>
        </div>
    </div>

    <!-- NAVIGATION -->
    <div class="nav-label">WORKSPACE</div>

    <a class="nav-item" href="${pageContext.request.contextPath}/dashboard">
        <span class="nav-icon">[D]</span>
        <span>Overview</span>
    </a>

    <a class="nav-item" href="${pageContext.request.contextPath}/events">
        <span class="nav-icon">[E]</span>
        <span>Security Events</span>
    </a>

    <a class="nav-item" href="${pageContext.request.contextPath}/alerts">
        <span class="nav-icon">[A]</span>
        <span>Threat Alerts</span>
    </a>

    <a class="nav-item" href="${pageContext.request.contextPath}/users">
        <span class="nav-icon">[U]</span>
        <span>User Directory</span>
    </a>

    <!-- USER PROFILE -->
    <div class="sidebar-bottom">

        <div class="mini-profile">

            <div class="avatar">CS</div>

            <div>
                <b><%= session.getAttribute("userName") %></b>

                <small>
                    <%= session.getAttribute("userRole") %>
                </small>
            </div>

        </div>

        <!-- LOGOUT -->
        <a class="nav-item" href="${pageContext.request.contextPath}/logout">
            <span class="nav-icon">[X]</span>
            <span>Sign out</span>
        </a>

    </div>

</aside>