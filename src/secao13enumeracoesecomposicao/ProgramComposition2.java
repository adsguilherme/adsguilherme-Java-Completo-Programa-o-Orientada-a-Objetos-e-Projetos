package secao13enumeracoesecomposicao;

import secao13enumeracoesecomposicao.entities.composition2.CommentComposition2;
import secao13enumeracoesecomposicao.entities.composition2.PostComposition2;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ProgramComposition2 {

    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        CommentComposition2 c1 = new CommentComposition2("Have a nice trip!");
        CommentComposition2 c2 = new CommentComposition2("Wow that's awesome!");

        PostComposition2 p1 = new PostComposition2(
                sdf.parse("21/06/2018 13:05:44"),
                "Traveling to New Zealand",
                "I'm going to visit this wonderful country!",
                12);

        p1.addComment(c1);
        p1.addComment(c2);

        CommentComposition2 c3 = new CommentComposition2("Good night");
        CommentComposition2 c4 = new CommentComposition2("May the Force be with you");

        PostComposition2 p2 = new PostComposition2(
                sdf.parse("28/07/2018 23:14:19"),
                "Good night guys",
                "See you tomorrow",
                5);
        p2.addComment(c3);
        p2.addComment (c4);

        System.out.println(p1);
        System.out.println(p2);
    }
}
