<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><title>Currency Converter</title></head>
<body>
<h2>Currency Converter</h2>
<form action="convert" method="post">
    <label>Số tiền:</label>
    <input type="number" step="0.01" name="amount" required /><br/><br/>

    <label>Từ:</label>
    <select name="from">
        <c:forEach var="c" items="${currencies}">
            <option value="${c}">${c}</option>
        </c:forEach>
    </select><br/><br/>

    <label>Đến:</label>
    <select name="to">
        <c:forEach var="c" items="${currencies}">
            <option value="${c}">${c}</option>
        </c:forEach>
    </select><br/><br/>

    <button type="submit">Chuyển đổi</button>
</form>
</body>
</html>