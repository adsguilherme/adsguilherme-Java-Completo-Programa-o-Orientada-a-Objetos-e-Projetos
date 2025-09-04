package secao13enumeracoesecomposicao.entities.composition2;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PostComposition2 {

    private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    private Date moment;
    private String title;
    private String content;
    private Integer likes;
    private List<CommentComposition2> comments = new ArrayList<>();

    public PostComposition2() {
    }

    public PostComposition2(Date moment, String title, String content, Integer likes) {
        this.moment = moment;
        this.title = title;
        this.content = content;
        this.likes = likes;
    }

    public Date getMoment() {
        return moment;
    }

    public void setMoment(Date moment) {
        this.moment = moment;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getLikes() {
        return likes;
    }

    public void setLikes(Integer likes) {
        this.likes = likes;
    }

    public List<CommentComposition2> getComments() {
        return comments;
    }

//    public void setComments(List<CommentComposition2> comments) {
//        this.comments = comments;
//    }

    public void addComment(CommentComposition2 comment) {
        comments.add(comment);
    }

    public void removeComment(CommentComposition2 comment) {
        comments.remove(comment);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(title + "\n");
        sb.append(likes);
        sb.append(" Likes - ");
        sb.append(sdf.format(moment) + "\n");
        sb.append(content + "\n");
        sb.append("Comments:" + "\n");

        for (CommentComposition2 c : comments) {
            sb.append(c.getText() + "\n");
        }
        return sb.toString();
    }
}
