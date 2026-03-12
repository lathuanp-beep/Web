<%-- 
    Document   : createAccount
    Created on : Mar 2, 2026, 3:41:19 PM
    Author     : tandu
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Create</title>
    </head>
    <body>
        <h1>Create New Account</h1>
        <form action="MainController" method = "Post">
            <c:set var = "errors" value ="${requestScope.CREATE_ERRORS}"/>
            Username* <input type="text" name="textUsername" value="" />(e.g from 6 to 20 chars) <br/>
            <c:if test ="${not empty errors.usernameLengthErr}">
                <font color ="red">
                ${errors.usernameLengthErr}
                </font><br/>
            </c:if><br/>
            <c:if test ="${not empty errors.usernameIsExisted}">
                <font color ="red">
                ${errors.usernameIsExisted}
                </font><br/>
            </c:if><br/>
            Password* <input type="password" name="txtPassword" value="" />(e.g from 6 to 30 chars) <br/>
            <c:if test ="${not empty errors.passwordLengthErr}">
                <font color ="red">
                ${errors.passwordLengthErr}
                </font><br/>
            </c:if><br/>
            Confirm* <input type="password" name="txtConfirm" value="" /> <br/>
            <c:if test ="${not empty errors.confirmNotMatched}">
                <font color ="red">
                ${errors.confirmNotMatched}
                </font><br/>
            </c:if><br/>
            Fullname* <input type="text" name="txtFullname" value="" />(e.g from 6 to 50 chars) <br/>
            <c:if test ="${not empty errors.fullnameLengthErr}">
                <font color ="red">
                ${errors.fullnameLengthErr}
                </font><br/>
            </c:if><br/>
            <input type="submit" value="Create New Account" name ="action" />
            <input type="reset" value="Reset" />

        </form>
    </body>
</html>
