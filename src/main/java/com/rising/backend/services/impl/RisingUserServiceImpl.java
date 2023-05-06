package com.rising.backend.services.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.github.yulichang.query.MPJLambdaQueryWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.mysql.cj.util.StringUtils;
import com.rising.backend.clients.dto.RisingRoleDAO;
import com.rising.backend.clients.dto.RisingUserDAO;
import com.rising.backend.clients.request.QueryUsersReq;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.CurrentUser;
import com.rising.backend.clients.response.R;
import com.rising.backend.mappers.RisingRoleMapper;
import com.rising.backend.mappers.RisingUserMapper;
import com.rising.backend.services.RisingUserService;
import com.rising.backend.utils.UserTokenOperate;
import com.rising.backend.utils.UserTokenDES;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RisingUserServiceImpl extends MPJBaseServiceImpl<RisingUserMapper, RisingUserDAO> implements RisingUserService {

    @Autowired
    private RisingUserMapper risingUserMapper;

    @Autowired
    private RisingRoleMapper risingRoleMapper;
    @Override
    public R checkToken(Map<String, String> userToken) throws Exception {
        return new UserTokenOperate().checkToken(userToken.get("token"));
    }

    @Override
    public R userLogin(UserLoginRequest userLoginRequest) throws Exception {
        String username = userLoginRequest.getUsername();
        String password = userLoginRequest.getPassword();
        QueryWrapper<RisingUserDAO> wrapper = new QueryWrapper<>();
        wrapper.eq("username",username);
        wrapper.eq("password",password);
        wrapper.eq("user_state",1);
        List<RisingUserDAO> users = risingUserMapper.selectList(wrapper);
        if(users.size() == 0){
            return R.error().message("账号或密码错误！");
        }
        return R.ok().data("token",new UserTokenOperate().createToken(users.get(0).getId().toString()));
    }

    @Override
    public R queryCurrentUser(Map<String, String> userToken) throws Exception {
        UserTokenDES userTokenDES = new UserTokenDES();
        String[] tokenArr = userTokenDES.decrypt(userToken.get("token")).split("-");
        Integer userId = Integer.valueOf(tokenArr[1]);
        RisingUserDAO risingUserDAO = risingUserMapper.selectById(userId);
        CurrentUser currentUser = new CurrentUser();
        BeanUtils.copyProperties(risingUserDAO,currentUser);

        RisingRoleDAO risingRoleDAO = risingRoleMapper.selectById(risingUserDAO.getRoleId());
        currentUser.setRoleName(risingRoleDAO.getRoleName());
        return R.ok().data("currentUser",currentUser);
    }

    @Override
    public R registerUser(RisingUserDAO risingUserDAO) {
        risingUserDAO.setRoleId(1);
        risingUserMapper.insert(risingUserDAO);
        return R.ok();
    }

    @Override
    public R queryUserList(QueryUsersReq queryUsersReq) {
        Integer current = queryUsersReq.getCurrent();
        Integer pageSize = queryUsersReq.getPageSize();
        String username = queryUsersReq.getUsername();
        String nickname = queryUsersReq.getNickname();
        Integer roleId = queryUsersReq.getRoleId();
        Integer userState = queryUsersReq.getUserState();

        MPJLambdaWrapper<RisingUserDAO> wrapper = new MPJLambdaWrapper<RisingUserDAO>()
                .selectAll(RisingUserDAO.class)
                .select(RisingRoleDAO::getRoleName)
                .leftJoin(RisingRoleDAO.class,RisingRoleDAO::getId,RisingUserDAO::getRoleId)
                .like(!StringUtils.isNullOrEmpty(username),RisingUserDAO::getUsername,username)
                .like(!StringUtils.isNullOrEmpty(nickname),RisingUserDAO::getNickname,nickname)
                .eq(roleId!= null,RisingRoleDAO::getId,roleId)
                .eq(userState!=null,RisingUserDAO::getUserState,userState);
        IPage<RisingUserDAO> userDAOPage = risingUserMapper.selectJoinPage(new Page<>(current,pageSize),RisingUserDAO.class,wrapper);
        return R.ok().data("total",userDAOPage.getTotal()).data("users",userDAOPage.getRecords());
    }

    @Override
    public R updateUser(CurrentUser user) {
        Long userId = user.getId();
        RisingUserDAO userDAO = risingUserMapper.selectById(userId);
        BeanUtils.copyProperties(user,userDAO);
        risingUserMapper.updateById(userDAO);
        return R.ok();
    }
}
