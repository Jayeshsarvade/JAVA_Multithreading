package multithreadingwaitandnotify;

import java.util.List;

public class Consumer implements Runnable{
    List<Integer> questionList = null;

    public Consumer(List<Integer> questionList) {
        this.questionList = questionList;
    }

    public void answerQuestion() throws InterruptedException {
        synchronized (questionList) {
            while (questionList.isEmpty()) {
                System.out.println("No questions to answer: Waiting for producer to get question");
                questionList.wait();
            }
        }
        synchronized (questionList){
            Thread.sleep(2000);
            System.out.println("Answer question: "+questionList.remove(0));
            questionList.notify();
        }
    }

    @Override
    public void run() {
        while (true)
            try {
                answerQuestion();
            } catch (InterruptedException e) {
            }
    }
}
