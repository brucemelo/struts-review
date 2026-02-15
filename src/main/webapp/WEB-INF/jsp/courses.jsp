<%@ taglib prefix="s" uri="/struts-tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Courses</title>
</head>
<body>
<h1>Courses</h1>
<ul>
    <s:iterator value="courses">
        <li><s:property value="id" /> - <s:property value="title" /></li>
    </s:iterator>
</ul>
<p><a href="/">Voltar</a></p>
</body>
</html>
