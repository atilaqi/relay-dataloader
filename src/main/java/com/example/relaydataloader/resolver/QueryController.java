package com.example.relaydataloader.resolver;

import com.example.relaydataloader.model.User;
import com.example.relaydataloader.repo.UserRepo;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

@Controller
public class QueryController {

    private final UserRepo userRepo;

    public QueryController(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @QueryMapping
    public UserConnection users(@Argument int first, @Argument String after) {
        List<User> all = userRepo.findAll();

        int startIndex = decodeCursorToIndex(after); // 0-based
        int from = Math.min(startIndex, all.size());
        int to = Math.min(from + first, all.size());

        List<User> slice = all.subList(from, to);

        List<UserEdge> edges = slice.stream()
                .map((u) -> new UserEdge(encodeIndexToCursor(all.indexOf(u) + 1), u))
                .toList();

        boolean hasNextPage = to < all.size();
        String endCursor = edges.isEmpty() ? null : edges.get(edges.size() - 1).cursor();

        return new UserConnection(edges, new PageInfo(hasNextPage, endCursor));
    }

    /** Cursor encodes "next start index". If after is null => start at 0. */
    private int decodeCursorToIndex(String after) {
        if (after == null || after.isBlank()) return 0;
        byte[] decoded = Base64.getDecoder().decode(after);
        String s = new String(decoded, StandardCharsets.UTF_8); // e.g. "idx:3"
        if (!s.startsWith("idx:")) return 0;
        return Integer.parseInt(s.substring("idx:".length()));
    }

    private String encodeIndexToCursor(int nextIndex) {
        String raw = "idx:" + nextIndex;
        return Base64.getEncoder().encodeToString(raw.getBytes(StandardCharsets.UTF_8));
    }

    // Relay-ish DTOs exposed to GraphQL
    public record UserConnection(List<UserEdge> edges, PageInfo pageInfo) {}
    public record UserEdge(String cursor, User node) {}
    public record PageInfo(boolean hasNextPage, String endCursor) {}
}
