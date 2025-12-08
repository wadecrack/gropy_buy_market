package cn.bugstack.domain.tag.service;

/**
 * ITagService
 *
 * @author wadecrack
 * @since 2025-12-08 18:14
 **/
public interface ITagService {
    void execTagBatchJob(String tagId, String batchId);
}
