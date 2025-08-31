package com.babymate.forum.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



public class PostDAO implements PostDAO_interface {
	// 連線用的指令
	String driver = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/babymate_forum?serverTimezone=Asia/Taipei";
	String userid = "root";
	String passwd = "123456";
	// sql指令
	private static final String INSERT_STMT = "INSERT INTO posts (board_id,member_id,post_title,post_line,post_time,post_modify,post_status) VALUES (?, ?, ?, ?, ?, ?,?)";
	private static final String GET_ALL_STMT = "SELECT post_id,board_id,member_id,post_title,post_line,post_time,post_modify,post_status FROM posts order by post_id";
	private static final String GET_ONE_STMT = "SELECT post_id,board_id,member_id,post_title,post_line,post_time,post_modify,post_status FROM posts where post_id = ?";
	private static final String SOFT_DELETE = "UPDATE posts SET post_status=? WHERE post_id = ?";
	private static final String UPDATE = "UPDATE posts set board_id=?, member_id=?, post_title=?, post_line=?, post_time=?, post_modify=?, post_status=? where post_id = ?";

	@Override
	public void insert(PostVO postVO) {
		Connection con = null;
		PreparedStatement pstmt = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(INSERT_STMT);

			pstmt.setInt(1, postVO.getBoardId());
			pstmt.setInt(2, postVO.getMemberId());
			pstmt.setString(3, postVO.getPostTitle());
			pstmt.setString(4, postVO.getPostLine());
			pstmt.setTimestamp(5, postVO.getPostTime());
			pstmt.setTimestamp(6, postVO.getPostModify());
			pstmt.setInt(7, postVO.getPostStatus());

			pstmt.executeUpdate();

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

	}

	

	@Override
	public void update(PostVO postVO) {
		Connection con = null;
		PreparedStatement pstmt = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(UPDATE);

			pstmt.setInt(1, postVO.getBoardId());
			pstmt.setInt(2, postVO.getMemberId());
			pstmt.setString(3, postVO.getPostTitle());
			pstmt.setString(4, postVO.getPostLine());
			pstmt.setTimestamp(5, postVO.getPostTime());
			pstmt.setTimestamp(6, postVO.getPostModify());
			pstmt.setInt(7, postVO.getPostStatus());
			pstmt.setInt(8, postVO.getPostId());

			pstmt.executeUpdate();

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. "
					+ e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. "
					+ se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
	}

	@Override
	public void delete(Integer postId) {
		Connection con = null;
		PreparedStatement pstmt = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(SOFT_DELETE);

			pstmt.setInt(1, 0);
			pstmt.setInt(2, postId);
			pstmt.executeUpdate();

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. "
					+ e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. "
					+ se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

	}


	

	@Override
	public PostVO findByPrimaryKey(Integer postId) {
		PostVO postVO = null;
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ONE_STMT);

			pstmt.setInt(1, postId);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				// empVo 也稱為 Domain objects
				postVO = new PostVO();
				postVO.setPostId(rs.getInt("post_id"));
				postVO.setBoardId(rs.getInt("board_id"));
				postVO.setMemberId(rs.getInt("member_id"));
				postVO.setPostTitle(rs.getString("post_title"));
				postVO.setPostLine(rs.getString("post_line"));
				postVO.setPostTime(rs.getTimestamp("post_time"));
				postVO.setPostModify(rs.getTimestamp("post_modify"));
				postVO.setPostStatus(rs.getInt("post_status"));
			}

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. "
					+ e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. "
					+ se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
		return postVO;
	}
	

	@Override
	public List<PostVO> getAll() {
		List<PostVO> list = new ArrayList<PostVO>();
		PostVO postVO = null;

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ALL_STMT);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				// empVO 也稱為 Domain objects
				postVO = new PostVO();
				postVO.setPostId(rs.getInt("post_id"));
				postVO.setBoardId(rs.getInt("board_id"));
				postVO.setMemberId(rs.getInt("member_id"));
				postVO.setPostTitle(rs.getString("post_title"));
				postVO.setPostLine(rs.getString("post_line"));
				postVO.setPostTime(rs.getTimestamp("post_time"));
				postVO.setPostModify(rs.getTimestamp("post_modify"));
				postVO.setPostStatus(rs.getInt("post_status"));
				list.add(postVO); // Store the row in the list
			}

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. "
					+ e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. "
					+ se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
		return list;
	}

}
