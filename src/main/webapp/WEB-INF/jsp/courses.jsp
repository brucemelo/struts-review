<%@ taglib prefix="s" uri="/struts-tags" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Courses</title>
</head>
<body>
<h1>Courses</h1>
<h2>Add a course</h2>
<s:form action="addCourse" method="post">
    <label for="id">ID (optional)</label>
    <s:textfield id="id" name="id" />
    <label for="title">Title</label>
    <s:textfield id="title" name="title" required="true" />
    <s:submit value="Add course" />
</s:form>
<h2>Course list</h2>
<ul>
    <s:iterator value="courses">
        <li><s:property value="id" /> - <s:property value="title" /></li>
    </s:iterator>
</ul>
<p><a href="/">Back</a></p>
</body>
</html>
