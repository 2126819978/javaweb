package cn.edu.pzhu.javaweb.service.imp;

import java.util.List;
import cn.edu.pzhu.javaweb.dao.imp.FileMsgDaoImp;
import cn.edu.pzhu.javaweb.pojo.FileMsg;
import cn.edu.pzhu.javaweb.pojo.Result;
import cn.edu.pzhu.javaweb.service.FileService;

public class FileServiceImp implements FileService {
    private FileMsgDaoImp fileMsgDao = new FileMsgDaoImp();

    // 修改参数，增加 sortOrder
    public Result<List<FileMsg>> searchComplex(String username, String keyword, String classification, String sortField, String sortOrder, int page, int num) {
        
        int totalCount = fileMsgDao.countByCondition(username, keyword, classification);
        
        int totalPage = (totalCount - 1) / num + 1;
        if (totalPage == 0) totalPage = 1;

        if (page < 1) page = 1;
        if (page > totalPage) page = totalPage;

        // 调用 DAO，传入 sortField 和 sortOrder
        List<FileMsg> list = fileMsgDao.selectByCondition(username, keyword, classification, sortField, sortOrder, num, (page - 1) * num);
        
        return Result.success(list);
    }
    
    public int getComplexTotalPage(String username, String keyword, String classification, int num) {
        int totalCount = fileMsgDao.countByCondition(username, keyword, classification);
        int totalPage = (totalCount - 1) / num + 1;
        return totalPage == 0 ? 1 : totalPage;
    }

    public FileMsg getFileById(Integer id) { return fileMsgDao.selectById(id); }
    public void deleteFile(Integer id) { fileMsgDao.deleteById(id); }
    public void updateFile(FileMsg file) { fileMsgDao.update(file); }

    @Override
    public Result<String> shareFile(FileMsg fileMsg) {
        if (fileMsgDao.insert(fileMsg) > 0) return Result.success("分享成功");
        return Result.fail("分享失败");
    }
    
    @Override public Result<List<FileMsg>> showAllFiles() { return null; }
    @Override public Result<List<FileMsg>> showFilesByPage(int page, int num, int totalpage) { return null; }
}