package com.babymate.forum.service;

import java.sql.Timestamp;
import java.util.List;

import com.babymate.forum.model.PostDAO;
import com.babymate.forum.model.PostVO;

public class PostService {
	private PostDAO dao;

	public PostService() {
		dao = new PostDAO();
	}

	// 新增一篇貼文
	public PostVO addPost(Integer boardId, Integer memberId, String title, String line) {
		PostVO post = new PostVO();
		post.setBoardId(boardId);
		post.setMemberId(memberId);
		post.setPostTitle(title);
		post.setPostLine(line);
		Timestamp now = new Timestamp(System.currentTimeMillis());
		post.setPostTime(now);
		post.setPostModify(now);
		post.setPostStatus(1); // 預設為正常狀態

		dao.insert(post);
		return post;
	}

	// 修改貼文
	public void updatePost(Integer postId, Integer boardId, Integer memberId, String title, String line,
			Integer status) {
		PostVO post = new PostVO();
		post.setPostId(postId);
		post.setBoardId(boardId);
		post.setMemberId(memberId);
		post.setPostTitle(title);
		post.setPostLine(line);
		Timestamp now = new Timestamp(System.currentTimeMillis());
		post.setPostTime(now); // 可以決定要不要更新發文時間
		post.setPostModify(now); // 更新修改時間
		post.setPostStatus(status);

		dao.update(post);
	}

	// 軟刪除貼文
	public void deletePost(Integer postId) {
		dao.delete(postId);
	}

	// 查單筆
	public PostVO getOnePost(Integer postId) {
		return dao.findByPrimaryKey(postId);
	}

	// 查全部
	public List<PostVO> getAllPosts() {
		return dao.getAll();
	}
}
