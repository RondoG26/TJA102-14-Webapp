<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.*"%>
<%@ page import="com.babymate.forum.model.*"%>
<%@ page import="com.babymate.forum.service.*"%>

<%-- 取得全部貼文 --%>
<%
// 假設你自己算好起始頁與每頁筆數
int pageIndex = 0; // 第一頁從 0 開始
int rowsPerPage = 10; // 每頁顯示 10 筆
pageContext.setAttribute("pageIndex", pageIndex);
pageContext.setAttribute("rowsPerPage", rowsPerPage);

PostService postSvc = new PostService();
List<PostVO> list = postSvc.getAllPosts();
pageContext.setAttribute("list", list);
%>

<html>
<head>
<title>所有貼文資料 - listAllPost.jsp</title>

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
	width: 900px;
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

	<h4>此頁顯示所有貼文資料:</h4>
	<table id="table-1">
		<tr>
			<td>
				<h3>所有貼文資料 - listAllPost.jsp</h3>
				<h4>
					<a href="select_page.jsp"><img src="images/back1.gif"
						width="100" height="32" border="0">回首頁</a>
				</h4>
			</td>
		</tr>
	</table>

	<table>
		<tr>
			<th>貼文編號</th>
			<th>看板ID</th>
			<th>會員ID</th>
			<th>標題</th>
			<th>內容</th>
			<th>發文時間</th>
			<th>修改時間</th>
			<th>狀態</th>
			<th>修改</th>
			<th>刪除</th>
		</tr>

		<c:forEach var="postVO" items="${list}" begin="${pageIndex}"
			end="${pageIndex + rowsPerPage - 1}">
			<tr>
				<td>${postVO.postId}</td>
				<td>${postVO.boardId}</td>
				<td>${postVO.memberId}</td>
				<td>${postVO.postTitle}</td>
				<td>${postVO.postLine}</td>
				<td>${postVO.postTime}</td>
				<td>${postVO.postModify}</td>
				<td>${postVO.postStatus}</td>
				<td>
					<FORM METHOD="post"
						ACTION="<%=request.getContextPath()%>/post/post.do"
						style="margin-bottom: 0px;">
						<input type="submit" value="修改"> <input type="hidden"
							name="postId" value="${postVO.postId}"> <input
							type="hidden" name="action" value="getOne_For_Update">
					</FORM>
				</td>
				<td>
					<FORM METHOD="post"
						ACTION="<%=request.getContextPath()%>/post/post.do"
						style="margin-bottom: 0px;">
						<input type="submit" value="刪除"> <input type="hidden"
							name="postId" value="${postVO.postId}"> <input
							type="hidden" name="action" value="delete">
					</FORM>
				</td>
			</tr>
		</c:forEach>
	</table>

</body>
</html>
