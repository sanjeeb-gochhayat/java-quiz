import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];
    String selection[] = new String[5];
    int result = 0;

    //constructor is the place where we typically place the initial state
    public QuestionService(){
        questions[0] = new Question(1, "size of int", "4", "6", "8", "10", "4");
        questions[1] = new Question(2, "size of float", "2", "4", "6", "8", "4");
        questions[2] = new Question(3, "size of double", "4", "6", "8", "10", "8");
        questions[3] = new Question(4, "size of char", "1", "2", "4", "8", "1");
        questions[4] = new Question(5, "size of long", "2", "4", "6", "8", "4");
    }

    public void playQuiz(){
        int i = 0;
        for(Question q : questions){
            System.out.println("Question Number:" + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;
        }

        for (String s:selection){
            System.out.println(s);
        }
    }

    public int getResult(){
        int score = 0;
        for(int i = 0; i < questions.length; i++){
            Question que = questions[i];
            String answer = que.getAnswer();
            String userAnwer = selection[i];
            if(answer.equals(userAnwer)){
                score += 20;
            }
        }
        return score;
    }
}
