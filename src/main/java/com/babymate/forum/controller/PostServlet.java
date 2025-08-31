package com.babymate.forum.controller;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

import com.babymate.forum.model.PostVO;
import com.babymate.forum.service.PostService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PostServlet extends HttpServlet {

	public void doGet(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
		doPost(req, res);
	}
    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");

        // ------------------- 查單筆 -------------------
        if ("getOne_For_Display".equals(action)) { 
            List<String> errorMsgs = new LinkedList<String>();
            req.setAttribute("errorMsgs", errorMsgs);

            String str = req.getParameter("postId");
            if (str == null || str.trim().length() == 0) {
                errorMsgs.add("請輸入文章編號");
            }

            if (!errorMsgs.isEmpty()) {
                RequestDispatcher failureView = req.getRequestDispatcher("/post/select_page.jsp");
                failureView.forward(req, res);
                return;
            }

            Integer postId = null;
            try {
                postId = Integer.valueOf(str);
            } catch (Exception e) {
                errorMsgs.add("文章編號格式不正確");
            }

            if (!errorMsgs.isEmpty()) {
                RequestDispatcher failureView = req.getRequestDispatcher("/post/select_page.jsp");
                failureView.forward(req, res);
                return;
            }

            PostService postSvc = new PostService();
            PostVO postVO = postSvc.getOnePost(postId);
            if (postVO == null) {
                errorMsgs.add("查無資料");
            }

            if (!errorMsgs.isEmpty()) {
                RequestDispatcher failureView = req.getRequestDispatcher("/post/select_page.jsp");
                failureView.forward(req, res);
                return;
            }

            req.setAttribute("postVO", postVO);
            String url = "/post/listOnePost.jsp";
            RequestDispatcher successView = req.getRequestDispatcher(url);
            successView.forward(req, res);
        }

        // ------------------- 查單筆更新 -------------------
        if ("getOne_For_Update".equals(action)) { 
            List<String> errorMsgs = new LinkedList<String>();
            req.setAttribute("errorMsgs", errorMsgs);

            Integer postId = Integer.valueOf(req.getParameter("postId"));

            PostService postSvc = new PostService();
            PostVO postVO = postSvc.getOnePost(postId);

            req.setAttribute("postVO", postVO);
            String url = "/post/update_post_input.jsp";
            RequestDispatcher successView = req.getRequestDispatcher(url);
            successView.forward(req, res);
        }

        // ------------------- 修改 -------------------
        if ("update".equals(action)) { 
            List<String> errorMsgs = new LinkedList<String>();
            req.setAttribute("errorMsgs", errorMsgs);

            Integer postId = null;
            Integer boardId = null;
            Integer memberId = null;
            String title = null;
            String line = null;
            Integer status = null;

            try {
                postId = Integer.valueOf(req.getParameter("postId").trim());
                boardId = Integer.valueOf(req.getParameter("boardId").trim());
                memberId = Integer.valueOf(req.getParameter("memberId").trim());
                title = req.getParameter("postTitle");
                line = req.getParameter("postLine");
                status = Integer.valueOf(req.getParameter("postStatus").trim());
            } catch (Exception e) {
                errorMsgs.add("輸入格式錯誤");
            }

            PostVO postVO = new PostVO();
            postVO.setPostId(postId);
            postVO.setBoardId(boardId);
            postVO.setMemberId(memberId);
            postVO.setPostTitle(title);
            postVO.setPostLine(line);
            postVO.setPostStatus(status);

            if (!errorMsgs.isEmpty()) {
                req.setAttribute("postVO", postVO);
                RequestDispatcher failureView = req.getRequestDispatcher("/post/update_post_input.jsp");
                failureView.forward(req, res);
                return;
            }

            PostService postSvc = new PostService();
            postSvc.updatePost(postId, boardId, memberId, title, line, status);

            req.setAttribute("postVO", postVO);
            String url = "/post/listOnePost.jsp";
            RequestDispatcher successView = req.getRequestDispatcher(url);
            successView.forward(req, res);
        }

        // ------------------- 新增 -------------------
        if ("insert".equals(action)) {
            List<String> errorMsgs = new LinkedList<String>();
            req.setAttribute("errorMsgs", errorMsgs);

            Integer boardId = null;
            Integer memberId = null;
            String title = null;
            String line = null;

            try {
                boardId = Integer.valueOf(req.getParameter("boardId").trim());
                memberId = Integer.valueOf(req.getParameter("memberId").trim());
                title = req.getParameter("postTitle");
                line = req.getParameter("postLine");
            } catch (Exception e) {
                errorMsgs.add("輸入格式錯誤");
            }

            PostVO postVO = new PostVO();
            postVO.setBoardId(boardId);
            postVO.setMemberId(memberId);
            postVO.setPostTitle(title);
            postVO.setPostLine(line);

            if (!errorMsgs.isEmpty()) {
                req.setAttribute("postVO", postVO);
                RequestDispatcher failureView = req.getRequestDispatcher("/post/addPost.jsp");
                failureView.forward(req, res);
                return;
            }

            PostService postSvc = new PostService();
            postSvc.addPost(boardId, memberId, title, line);

            String url = "/post/listAllPosts.jsp";
            RequestDispatcher successView = req.getRequestDispatcher(url);
            successView.forward(req, res);
        }

        // ------------------- 刪除 -------------------
        if ("delete".equals(action)) {
            List<String> errorMsgs = new LinkedList<String>();
            req.setAttribute("errorMsgs", errorMsgs);

            Integer postId = Integer.valueOf(req.getParameter("postId"));

            PostService postSvc = new PostService();
            postSvc.deletePost(postId);

            String url = "/post/listAllPosts.jsp";
            RequestDispatcher successView = req.getRequestDispatcher(url);
            successView.forward(req, res);
        }
    }
}