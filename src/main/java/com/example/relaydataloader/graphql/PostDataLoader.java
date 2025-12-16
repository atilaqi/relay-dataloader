package com.example.relaydataloader.graphql;

import com.example.relaydataloader.model.Post;
import com.example.relaydataloader.repo.PostRepo;
import org.dataloader.BatchLoaderEnvironment;
import org.springframework.graphql.execution.BatchLoaderRegistry;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class PostDataLoader {

    public static final String POSTS_BY_USER_ID = "postsByUserIdLoader";

    public PostDataLoader(BatchLoaderRegistry registry, PostRepo postRepo) {

        BatchLoaderRegistry.RegistrationSpec<String, List<Post>> spec =
                registry.forName(POSTS_BY_USER_ID);

        spec.registerMappedBatchLoader((Set<String> userIds, BatchLoaderEnvironment env) ->
                Mono.fromSupplier(() -> {
                    List<String> keys = new ArrayList<>(userIds);
                    return postRepo.findPostsByUserIds(keys); // Map<String, List<Post>>
                })
        );
    }
}
