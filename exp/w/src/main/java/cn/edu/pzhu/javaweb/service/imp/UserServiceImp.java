package cn.edu.pzhu.javaweb.service.imp;

import java.sql.Connection;
import java.sql.SQLException;
import cn.edu.pzhu.javaweb.dao.UserDao;
import cn.edu.pzhu.javaweb.dao.imp.UserDaoImp;
import cn.edu.pzhu.javaweb.dao.UserinfoDao;
import cn.edu.pzhu.javaweb.dao.imp.UserinfoDaoImp;
import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.pojo.User;
import cn.edu.pzhu.javaweb.pojo.Userinfo;
import cn.edu.pzhu.javaweb.service.UserService;
import cn.edu.pzhu.javaweb.util.DBUtils;
import cn.edu.pzhu.javaweb.util.EmailUtil;

public class UserServiceImp implements UserService {
    private UserDao userDao = new UserDaoImp();
    private UserinfoDao userinfoDao = new UserinfoDaoImp();

    // 供CheckUsernameServlet查询用户名状态
    public User queryUserByUsername(String username) {
        if (username == null || username.isEmpty()) {
            return null;
        }
        return userDao.selectById(username);
    }

    @Override
    public Result<String> regist(User user, Userinfo userinfo) {
        // 参数校验
        if (user == null || user.getUsername() == null || user.getPassword() == null ||
                user.getUsername().isEmpty() || user.getPassword().isEmpty()) {
            return Result.fail("用户账户信息数据异常！");
        }
        if (userinfo == null || userinfo.getUsername() == null || userinfo.getEmail() == null || userinfo.getType() == null ||
                userinfo.getUsername().isEmpty() || userinfo.getEmail().isEmpty() || userinfo.getType().isEmpty()) {
            return Result.fail("用户详细信息数据异常！");
        }
        if (!user.getUsername().equals(userinfo.getUsername())) {
            return Result.fail("账号信息与详情信息用户名不一致！");
        }

        Connection con = null;
        try {
            con = DBUtils.getConnection();
            con.setAutoCommit(false); // 开启事务

            User dbuser = userDao.selectById(user.getUsername());
            if (dbuser == null) {
                // 场景1：用户不存在 → 新增注册
                int userRows = userDao.insert(user, con);
                int infoRows = userinfoDao.insert(userinfo, con);
               
                if (userRows == 1 && infoRows == 1) {
                    con.commit();
                    return Result.success("注册成功！");
                } else {
                    con.rollback();
                    return Result.fail("注册失败！");
                }
            } else if (dbuser.getStatus() == 0) {
                // 场景2：用户已注销 → 恢复注册
                int pwdRows = userDao.updatePassword(user.getUsername(), user.getPassword(), con);
                int statusRows = userDao.updateStatus(user.getUsername(), 1, con);
                int infoRows = userinfoDao.update(userinfo, con);

                if (pwdRows == 1 && statusRows == 1 && infoRows == 1) {
                    con.commit();
                    return Result.success("账号恢复成功！");
                } else {
                    con.rollback();
                    return Result.fail("账号恢复失败！");
                }
            } else if (dbuser.getStatus() == 1)  {
                // 场景3：用户已正常注册 → 禁止重复注册
                return Result.fail("此用户已经被注册！");
            }
        } catch (SQLException e) {
            try {
                if (con != null) con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return Result.fail("注册过程异常！" + e.getMessage());
        } finally {
            DBUtils.close(con);
        }
		return Result.fail("未知错误！");
    }

    // 原有业务方法（保持不变）
    @Override
    public Result<String> login(User user) {
        if (user == null || user.getUsername() == null || user.getPassword() == null ||
                user.getUsername().isEmpty() || user.getPassword().isEmpty()) {
            return Result.fail("登录数据异常");
        }
        User dbuser = userDao.selectById(user.getUsername());
        if (dbuser == null) {
            return Result.fail("用户不存在！");
        }
        if (!dbuser.getPassword().equals(user.getPassword())) {
            return Result.fail("密码错误！");
        }
        if (dbuser.getStatus() == 0) {
            return Result.fail("此账号已经被注销！");
        }
        return Result.success("登录成功！");
    }

    @Override
    public Result<Userinfo> showUserInfo(String username) {
        if (username == null || username.isEmpty()) {
            return Result.fail("用户信息不完整！");
        }
        User dbuser = userDao.selectById(username);
        if (dbuser == null) {
            return Result.fail("用户不存在！");
        }
        if (dbuser.getStatus() == 0) {
            return Result.fail("此账号已经被注销，无法查询信息！");
        }
        Userinfo userinfo = userinfoDao.selectById(username);
        if (userinfo == null) {
            return Result.fail("查询用户信息不存在！");
        }
        return Result.success("查询成功！", userinfo);
    }

    @Override
    public Result<String> changeUserInfo(Userinfo userinfo) {
        if (userinfo == null || userinfo.getUsername() == null || userinfo.getUsername().isEmpty()) {
            return Result.fail("用户名不能为空！");
        }
        if (userinfo.getEmail() == null || userinfo.getEmail().isEmpty() ||
                userinfo.getType() == null || userinfo.getType().isEmpty()) {
            return Result.fail("邮箱和用户类型不能为空！");
        }
        User dbuser = userDao.selectById(userinfo.getUsername());
        if (dbuser == null) {
            return Result.fail("用户不存在！");
        }
        if (dbuser.getStatus() == 0) {
            return Result.fail("此账号已经被注销，无法修改信息！");
        }

        Connection con = null;
        try {
            con = DBUtils.getConnection();
            int rows = userinfoDao.update(userinfo, con);
            if (rows == 1) {
                return Result.success("修改用户信息成功！");
            } else {
                return Result.fail("修改用户信息失败！");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return Result.fail("修改用户信息异常！");
        } finally {
            DBUtils.close(con);
        }
    }

    @Override
    public Result<String> changePassword(String username, String oldpwd, String newpwd) {
        if (username == null || username.isEmpty() || oldpwd == null || oldpwd.isEmpty() ||
                newpwd == null || newpwd.isEmpty()) {
            return Result.fail("用户名、旧密码、新密码不能为空！");
        }
        if (newpwd.length() < 6) {
            return Result.fail("新密码长度不能少于6位！");
        }
        if (oldpwd.equals(newpwd)) {
            return Result.fail("新密码不能与旧密码相同！");
        }
        User dbuser = userDao.selectById(username);
        if (dbuser == null) {
            return Result.fail("用户不存在！");
        }
        if (dbuser.getStatus() == 0) {
            return Result.fail("此账号已经被注销，无法修改密码！");
        }
        if (!dbuser.getPassword().equals(oldpwd)) {
            return Result.fail("旧密码输入错误！");
        }

        Connection con = null;
        try {
            con = DBUtils.getConnection();
            int rows = userDao.updatePassword(username, newpwd, con);
            if (rows == 1) {
                return Result.success("修改密码成功！请重新登录！");
            } else {
                return Result.fail("修改密码失败！");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return Result.fail("修改密码异常！");
        } finally {
            DBUtils.close(con);
        }
    }

    @Override
    public Result<String> destroyUser(String username) {
        if (username == null || username.isEmpty()) {
            return Result.fail("用户名不能为空！");
        }
        User dbuser = userDao.selectById(username);
        if (dbuser == null) {
            return Result.fail("用户不存在！");
        }
        if (dbuser.getStatus() == 0) {
            return Result.fail("此账号已经被注销！");
        }

        Connection con = null;
        try {
            con = DBUtils.getConnection();
            con.setAutoCommit(false);
            int userRows = userDao.updateStatus(username, 0, con);
            if (userRows == 1) {
                con.commit();
                return Result.success("账号注销成功！");
            } else {
                con.rollback();
                return Result.fail("账号注销失败！");
            }
        } catch (SQLException e) {
            try {
                if (con != null) con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return Result.fail("账号注销异常！");
        } finally {
            DBUtils.close(con);
        }
    }

	@Override
	public Result<String> sendEmail(String username, String email) {
		// TODO Auto-generated method stub
		if(username==null  || email ==null || username.isEmpty() || email.isEmpty()) {
			return Result.fail("用户信息不完整!");
		}
		User dbUser = userDao.selectById(username);
		if(dbUser==null) {
			return Result.fail("此用户没有注册!");
			}
		if(dbUser.getStatus()==0) {
		return Result.fail("此用户已经注销!");
		}
		Userinfo dbuerUserinfo = userinfoDao.selectById(username);
		if(!dbuerUserinfo.getEmail().equals(email)) {
		return Result.fail("邮箱与注册邮箱不一致!");
		}
		return new EmailUtil().sendEmail(email);
		
	
	}
}