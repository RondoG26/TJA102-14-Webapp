<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="com.babymate.forum.model.PostVO"%>

<% 
   // 從 request scope 取得輸入格式錯誤時的 postVO
   PostVO postVO = (PostVO) request.getAttribute("postVO");
%>

<html>
<head>
<meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1"/>
<title>新增貼文 - addPost.jsp</title>

<style>
  table#table-1 {
	background-color: #CCCCFF;
    border: 2px solid black;
    text-align: center;
  }
  table#table-1 h4 {
    color: red;
    display: block;
    margin-bottom: 1px;
  }
  h4 {
    color: blue;
    display: inline;
  }
  table {
	width: 500px;
	background-color: white;
	margin-top: 1px;
	margin-bottom: 1px;
  }
  table, th, td {
    border: 0px solid #CCCCFF;
  }
  th, td {
    padding: 1px;
  }
</style>

</head>
<body bgcolor='white'>

<table id="table-1">
	<tr>
		<td><h3>新增貼文 - addPost.jsp</h3></td>
		<td><h4><a href="listAllPosts.jsp">回貼文列表</a></h4></td>
	</tr>
</table>

<h3>資料新增:</h3>

<c:if test="${not empty errorMsgs}">
	<font style="color:red">請修正以下錯誤:</font>
	<ul>
		<c:forEach var="message" items="${errorMsgs}">
			<li style="color:red">${message}</li>
		</c:forEach>
	</ul>
</c:if>

<form method="post" action="post.do" name="form1">
<table>
	<tr>
		<td>板塊ID:</td>
		<td><input type="text" name="boardId" value="<%= (postVO==null)? "" : postVO.getBoardId() %>" size="45"/></td>
	</tr>
	<tr>
		<td>會員ID:</td>
		<td><input type="text" name="memberId" value="<%= (postVO==null)? "" : postVO.getMemberId() %>" size="45"/></td>
	</tr>
	<tr>
		<td>標題:</td>
		<td><input type="text" name="postTitle" value="<%= (postVO==null)? "" : postVO.getPostTitle() %>" size="45"/></td>
	</tr>
	<tr>
		<td>內容:</td>
		<td><textarea name="postLine" rows="5" cols="50"><%= (postVO==null)? "" : postVO.getPostLine() %></textarea></td>
	</tr>
</table>

<br>
<input type="hidden" name="action" value="insert">
<input type="submit" value="送出新增">
</form>

</body>
</html>
