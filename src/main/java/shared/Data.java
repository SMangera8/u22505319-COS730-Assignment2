package shared;

public record Data(String title, String content) {

    @Override
    public String toString() {
        return "Data: {" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}