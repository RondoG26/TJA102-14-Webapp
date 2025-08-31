<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.babymate.forum.model.*"%>
<%-- 此頁暫練習採用 Script 的寫法取值 --%>

<%
  PostVO postVO = (PostVO) request.getAttribute("postVO"); // PostServlet 存入 req 的 postVO 物件
%>

<html>
<head>
<title>貼文資料 - listOnePost.jsp</title>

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
</style>

<style>
  table {
	width: 600px;
	background-color: white;
	margin-top: 5px;
	margin-bottom: 5px;
  }
  table, th, td {
    border: 1px solid #CCCCFF;
  }
  th, td {
    padding: 5px;
    text-align: center;
  }
</style>

</head>
<body bgcolor='white'>

<h4>此頁暫練習採用 Script 的寫法取值:</h4>
<table id="table-1">
	<tr><td>
		 <h3>貼文資料 - listOnePost.jsp</h3>
		 <h4><a href="<%=request.getContextPath()%>/post/listAllPosts.jsp">
		     <img src="<%=request.getContextPath()%>/post/images/back1.gif" width="100" height="32" border="0">回列表</a></h4>
	</td></tr>
</table>

<table>
	<tr>
		<th>貼文編號</th>
		<th>標題</th>
		<th>內容</th>
		<th>版別ID</th>
		<th>會員ID</th>
		<th>發文時間</th>
		<th>修改時間</th>
		<th>狀態</th>
	</tr>
	<tr>
		<td><%=postVO.getPostId()%></td>
		<td><%=postVO.getPostTitle()%></td>
		<td><%=postVO.getPostLine()%></td>
		<td><%=postVO.getBoardId()%></td>
		<td><%=postVO.getMemberId()%></td>
		<td><%=postVO.getPostTime()%></td>
		<td><%=postVO.getPostModify()%></td>
		<td><%=postVO.getPostStatus()%></td>
	</tr>
</table>

</body>
</html>
