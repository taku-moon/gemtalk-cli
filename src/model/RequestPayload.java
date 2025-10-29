package model;

import java.util.ArrayList;
import java.util.List;

public class RequestPayload {

    private final List<Content> contents = new ArrayList<>();

    public void addMessage(String role, String text) {
        contents.add(new Content(role, text));
    }

    public List<Content> getContents() {
        return contents;
    }

    public static class Content {

        private final String role;
        private final List<Part> parts;

        public Content(String role, String text) {
            this.role = role;
            this.parts = List.of(new Part(text));
        }

        public String getRole() {
            return role;
        }

        public List<Part> getParts() {
            return parts;
        }
    }
}
