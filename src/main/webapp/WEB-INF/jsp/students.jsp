<%@ taglib prefix="s" uri="/struts-tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Students</title>
</head>
<body>
<h1>Students</h1>
<ul>
    <s:iterator value="students">
        <li><s:property value="id" /> - <s:property value="name" /></li>
    </s:iterator>
</ul>
<p><a href="/">Voltar</a></p>
</body>
</html>
