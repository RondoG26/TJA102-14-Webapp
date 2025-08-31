package com.babymate.forum.model;

import java.util.List;

public interface PostDAO_interface {
    // 新增一篇文章
    public void insert(PostVO post);

    // 修改文章
    public void update(PostVO post);

    // 刪除文章
    public void delete(Integer postId);

    // 用主鍵查單篇文章
    public PostVO findByPrimaryKey(Integer postId);

    // 查所有文章
    public List<PostVO> getAll();
}
