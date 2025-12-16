package com.example.relaydataloader.repo;

import com.example.relaydataloader.model.Post;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class PostRepo {

    private final List<Post> posts = List.of(
            new Post("p1", "1", "Alice post A"),
            new Post("p2", "1", "Alice post B"),
            new Post("p3", "2", "Bob post A"),
            new Post("p4", "3", "Carol post A"),
            new Post("p5", "3", "Carol post B"),
            new Post("p6", "3", "Carol post C"),
            new Post("p7", "5", "Eve post A")
    );

    /** Batch query: load posts for many userIds in one go. */
    public Map<String, List<Post>> findPostsByUserIds(List<String> userIds) {
        Set<String> wanted = new HashSet<>(userIds);
        Map<String, List<Post>> grouped = posts.stream()
                .filter(p -> wanted.contains(p.userId()))
                .collect(Collectors.groupingBy(Post::userId));

        // Ensure every requested key exists (DataLoader likes total mapping)
        for (String id : userIds) {
            grouped.computeIfAbsent(id, __ -> List.of());
        }
        return grouped;
    }
}
