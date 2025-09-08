package top.ruanlitao.aicodegenerator.common;

import lombok.extern.slf4j.Slf4j;
import top.ruanlitao.aicodegenerator.exception.BusinessException;

/**
 * @author heyuan
 * @create 2025/9/4 16:20
 * @description Controller 处理流程模板类
 * @param <T> 响应结果类型
 */
@Slf4j
public abstract class APITemplate<T> {

    /**
     * 业务执行时间默认阀值(10秒)
     */
    public static final long THRESHOLD = 10_000L;

    protected APITemplate() {

    }

    /**
     * 业务入参合法性校验
     *
     * @throws IllegalArgumentException 参数校验异常
     */
    protected void checkParams() throws IllegalArgumentException {

    }

    /**
     * 业务方法执行入口，业务异常时抛出 BusinessException
     *
     * @return 业务执行结果信息返回
     * @throws BusinessException 业务执行异常
     */
    protected abstract T process() throws BusinessException;

    /**
     * 后置处理器
     */
    protected void afterProcess() {

    }

    /**
     * 业务处理成功回调函数
     */
    protected void onSuccess() {

    }

    /**
     * 业务处理执行异常回调
     *
     * @param e 业务执行异常
     */
    protected void onError(Throwable e) {
        if (log.isErrorEnabled()) {
            log.error("API Error while execute", e);
        }
    }

    /**
     * 执行业务,返回统一的JSON格式(R)
     *
     * @return 业务执行返回R格式
     */
    public R<T> execute() {
        try {
            checkParams();
        } catch (IllegalArgumentException e) {
            if (log.isInfoEnabled()) {
                log.info("param check error", e);
            }
            throw e;
        } catch (BusinessException e) {
            onError(e);
            return ResultUtil.error(e.getCode(), e.getMessage());
        }
        long sTime = System.currentTimeMillis();
        try {
            T r = process();
            onSuccess();
            return ResultUtil.success(r);
        } catch (BusinessException be) {
            onError(be);
            return ResultUtil.error(be.getCode(), be.getMessage());
        } catch (Throwable e) {
            onError(e);
            if (e instanceof RuntimeException) {
                throw (RuntimeException) e;
            }
            throw new RuntimeException(e);
        } finally {
            afterProcess();
            long costTime = System.currentTimeMillis() - sTime;
            if (costTime > THRESHOLD) {
                if (log.isWarnEnabled()) {
                    log.warn("this api method execute cost too long time, please optimize it:{} ms", costTime);
                }
            }
        }
    }
}
