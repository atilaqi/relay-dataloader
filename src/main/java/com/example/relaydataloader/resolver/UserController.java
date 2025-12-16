package com.example.relaydataloader.resolver;

import com.example.relaydataloader.graphql.PostDataLoader;
import com.example.relaydataloader.model.Post;
import com.example.relaydataloader.model.User;
import org.dataloader.DataLoader;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import graphql.schema.DataFetchingEnvironment;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Controller
public class UserController {

//    @SchemaMapping(typeName = "User", field = "posts")
//    public CompletableFuture<List<Post>> posts(User user,
//                                               @Argument Integer first,
//                                               DataFetchingEnvironment env) {
//
//        DataLoader<String, List<Post>> loader = env.getDataLoader(PostDataLoader.POSTS_BY_USER_ID);
//
//        // DataLoader batches all users' post loads into ONE batch call.
//        return loader.load(user.id())
//                .thenApply(posts -> posts.subList(0, Math.min(first == null ? 20 : first, posts.size())));
//    }

    @SchemaMapping(typeName = "User", field = "posts")
    public CompletableFuture<List<Post>> posts(User user, DataFetchingEnvironment env) {
        DataLoader<String, List<Post>> loader = env.getDataLoader(PostDataLoader.POSTS_BY_USER_ID);
        return loader.load(user.id());
    }

}
