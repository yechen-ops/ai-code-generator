package top.ruanlitao.aicodegenerator.controller;

import com.mybatisflex.core.paginate.Page;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.ruanlitao.aicodegenerator.common.APITemplate;
import top.ruanlitao.aicodegenerator.common.R;
import top.ruanlitao.aicodegenerator.exception.BusinessException;
import top.ruanlitao.aicodegenerator.exception.ErrorCode;
import top.ruanlitao.aicodegenerator.exception.ThrowUtil;
import top.ruanlitao.aicodegenerator.model.dto.user.UserLoginRequestDTO;
import top.ruanlitao.aicodegenerator.model.dto.user.UserRegisterRequestDTO;
import top.ruanlitao.aicodegenerator.model.entity.User;
import top.ruanlitao.aicodegenerator.model.vo.user.LoginUserVO;
import top.ruanlitao.aicodegenerator.service.UserService;

import java.util.List;

/**
 * 用户 控制层。
 *
 * @author yechen
 * @since 2025-08-28
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户注册
     *
     * @param userRegisterRequest 用户注册请求
     * @return 注册结果
     */
    @PostMapping("register")
    public R<Long> userRegister(@RequestBody UserRegisterRequestDTO userRegisterRequest) {
        return new APITemplate<Long>() {
            @Override
            protected void checkParams() throws IllegalArgumentException {
                ThrowUtil.throwIf(userRegisterRequest == null, ErrorCode.PARAMS_ERROR);
            }

            @Override
            protected Long process() throws BusinessException {
                String userAccount = userRegisterRequest.getUserAccount();
                String userPassword = userRegisterRequest.getUserPassword();
                String checkPassword = userRegisterRequest.getCheckPassword();
                return userService.userRegister(userAccount, userPassword, checkPassword);
            }
        }.execute();
    }

    /**
     * 用户登录
     *
     * @param userLoginRequest 用户登录请求
     * @param request          请求
     * @return 登录用户信息
     */
    @PostMapping("/login")
    public R<LoginUserVO> userLogin(@RequestBody UserLoginRequestDTO userLoginRequest, HttpServletRequest request) {

        return new APITemplate<LoginUserVO>() {
            @Override
            protected void checkParams() throws IllegalArgumentException {
                ThrowUtil.throwIf(userLoginRequest == null, ErrorCode.PARAMS_ERROR);
            }

            @Override
            protected LoginUserVO process() throws BusinessException {
                String userAccount = userLoginRequest.getUserAccount();
                String userPassword = userLoginRequest.getUserPassword();
                return userService.userLogin(userAccount, userPassword, request);
            }
        }.execute();
    }

    /**
     * 获取当前登录用户信息
     *
     * @param request 请求
     * @return 登录用户信息
     */
    @GetMapping("/get/login")
    public R<LoginUserVO> getLoginUser(HttpServletRequest request) {

        return new APITemplate<LoginUserVO>() {
            @Override
            protected void checkParams() throws IllegalArgumentException {
                ThrowUtil.throwIf(request == null, ErrorCode.PARAMS_ERROR);
            }

            @Override
            protected LoginUserVO process() throws BusinessException {
                return userService.getLoginUserVO(userService.getLoginUser(request));
            }
        }.execute();
    }

    /**
     * 用户退出登录
     *
     * @param request 请求
     * @return 退出登录结果
     */
    @PostMapping("/logout")
    public R<Boolean> userLogout(HttpServletRequest request) {

        return new APITemplate<Boolean>() {
            @Override
            protected void checkParams() throws IllegalArgumentException {
                ThrowUtil.throwIf(request == null, ErrorCode.PARAMS_ERROR);
            }

            @Override
            protected Boolean process() throws BusinessException {
                return userService.userLogout(request);
            }
        }.execute();
    }


    /**
     * 保存用户。
     *
     * @param user 用户
     * @return {@code true} 保存成功，{@code false} 保存失败
     */
    @PostMapping("save")
    public boolean save(@RequestBody User user) {
        return userService.save(user);
    }

    /**
     * 根据主键删除用户。
     *
     * @param id 主键
     * @return {@code true} 删除成功，{@code false} 删除失败
     */
    @DeleteMapping("remove/{id}")
    public boolean remove(@PathVariable Long id) {
        return userService.removeById(id);
    }

    /**
     * 根据主键更新用户。
     *
     * @param user 用户
     * @return {@code true} 更新成功，{@code false} 更新失败
     */
    @PutMapping("update")
    public boolean update(@RequestBody User user) {
        return userService.updateById(user);
    }

    /**
     * 查询所有用户。
     *
     * @return 所有数据
     */
    @GetMapping("list")
    public List<User> list() {
        return userService.list();
    }

    /**
     * 根据主键获取用户。
     *
     * @param id 用户主键
     * @return 用户详情
     */
    @GetMapping("getInfo/{id}")
    public User getInfo(@PathVariable Long id) {
        return userService.getById(id);
    }

    /**
     * 分页查询用户。
     *
     * @param page 分页对象
     * @return 分页对象
     */
    @GetMapping("page")
    public Page<User> page(Page<User> page) {
        return userService.page(page);
    }

}
