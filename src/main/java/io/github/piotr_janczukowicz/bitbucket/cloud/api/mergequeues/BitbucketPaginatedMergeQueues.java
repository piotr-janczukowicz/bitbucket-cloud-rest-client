package io.github.piotr_janczukowicz.bitbucket.cloud.api.mergequeues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.bitbucket.cloud.api.common.BitbucketMergeQueue;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BitbucketPaginatedMergeQueues(
        @Nullable Integer page,
        @Nullable Integer size,
        @Nullable Integer pagelen,
        @Nullable List<BitbucketMergeQueue> values,
        @Nullable String next) {}
