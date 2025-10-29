package model;

import java.util.List;

public class ResponseData {

    private List<Candidate> candidates;

    public String getFirstText() {
        if (candidates == null || candidates.isEmpty()) {
            return "응답 없음";
        }
        Content content = candidates.get(0).getContent();
        if (content == null || content.getParts() == null || content.getParts().isEmpty()) {
            return "응답 없음";
        }
        return content.getParts().get(0).getText();
    }

    public List<Candidate> getCandidates() {
        return candidates;
    }

    public static class Candidate {

        private Content content;

        public Content getContent() {
            return content;
        }
    }

    public static class Content {

        private List<Part> parts;

        public List<Part> getParts() {
            return parts;
        }
    }
}
