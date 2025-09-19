/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package flashcardapp;


public class Flashcard {
    private String question;
    private String answer;

    public Flashcard(String q, String a) {
        this.question = q;
        this.answer = a;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setQuestion(String q) {
        this.question = q;
    }

    public void setAnswer(String a) {
        this.answer = a;
    }
}

}
