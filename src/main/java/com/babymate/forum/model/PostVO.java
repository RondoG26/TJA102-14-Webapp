package com.babymate.forum.model;

import java.sql.Timestamp;

public class PostVO {

    private int postId;
    private int boardId;
    private int memberId;
    private String postTitle;
    private String postLine;
    private Timestamp postTime;
    private Timestamp postModify;
    private int postStatus;
    
    
	public PostVO() {

	}

    public PostVO(int postId, int boardId, int memberId, String postTitle, String postLine,
            Timestamp postTime, Timestamp postModify, int postStatus) {
    this.postId = postId;
    this.boardId = boardId;
    this.memberId = memberId;
    this.postTitle = postTitle;
    this.postLine = postLine;
    this.postTime = postTime;
    this.postModify = postModify;
    this.postStatus = postStatus;
}
	
	public int getPostId() {
		return postId;
	}


	public void setPostId(int postId) {
		this.postId = postId;
	}


	public int getBoardId() {
		return boardId;
	}


	public void setBoardId(int boardId) {
		this.boardId = boardId;
	}


	public int getMemberId() {
		return memberId;
	}


	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}


	public String getPostTitle() {
		return postTitle;
	}


	public void setPostTitle(String postTitle) {
		this.postTitle = postTitle;
	}


	public String getPostLine() {
		return postLine;
	}


	public void setPostLine(String postLine) {
		this.postLine = postLine;
	}


	public Timestamp getPostTime() {
		return postTime;
	}


	public void setPostTime(Timestamp postTime) {
		this.postTime = postTime;
	}


	public Timestamp getPostModify() {
		return postModify;
	}


	public void setPostModify(Timestamp postModify) {
		this.postModify = postModify;
	}


	public int getPostStatus() {
		return postStatus;
	}


	public void setPostStatus(int postStatus) {
		this.postStatus = postStatus;
	}
}


