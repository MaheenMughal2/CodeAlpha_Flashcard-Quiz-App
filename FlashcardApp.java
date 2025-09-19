/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package flashcardapp;


import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FlashcardApp extends JFrame {
    private ArrayList<Flashcard> flashcards;
    private int currentIndex = 0;
    private boolean showingAnswer = false;

    private JLabel cardLabel;
    private JButton showAnswerButton, nextButton, prevButton;
    private JButton addButton, editButton, deleteButton;

    public FlashcardApp() {
        setTitle("Flashcard Quiz App");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        flashcards = new ArrayList<>();
        flashcards.add(new Flashcard("What is the capital of France?", "Paris"));
        flashcards.add(new Flashcard("2 + 2 = ?", "4"));
        flashcards.add(new Flashcard("Who developed Java?", "James Gosling"));

        cardLabel = new JLabel("", SwingConstants.CENTER);
        cardLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(cardLabel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        showAnswerButton = new JButton("Show Answer");
        prevButton = new JButton("Previous");
        nextButton = new JButton("Next");
        addButton = new JButton("Add");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        buttonPanel.add(prevButton);
        buttonPanel.add(showAnswerButton);
        buttonPanel.add(nextButton);
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        showAnswerButton.addActionListener(e -> toggleCard());
        nextButton.addActionListener(e -> showNextCard());
        prevButton.addActionListener(e -> showPreviousCard());
        addButton.addActionListener(e -> addFlashcard());
        editButton.addActionListener(e -> editFlashcard());
        deleteButton.addActionListener(e -> deleteFlashcard());

        updateCard();
        setVisible(true);
    }

    private void toggleCard() {
        if (flashcards.isEmpty()) return;
        showingAnswer = !showingAnswer;
        updateCard();
    }

    private void showNextCard() {
        if (flashcards.isEmpty()) return;
        currentIndex = (currentIndex + 1) % flashcards.size();
        showingAnswer = false;
        updateCard();
    }

    private void showPreviousCard() {
        if (flashcards.isEmpty()) return;
        currentIndex = (currentIndex - 1 + flashcards.size()) % flashcards.size();
        showingAnswer = false;
        updateCard();
    }

    private void addFlashcard() {
        JTextField questionField = new JTextField();
        JTextField answerField = new JTextField();
        Object[] message = {"Question:", questionField, "Answer:", answerField};

        int option = JOptionPane.showConfirmDialog(this, message, "Add Flashcard", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String q = questionField.getText();
            String a = answerField.getText();
            if (!q.isEmpty() && !a.isEmpty()) {
                flashcards.add(new Flashcard(q, a));
                currentIndex = flashcards.size() - 1;
                showingAnswer = false;
                updateCard();
            }
        }
    }

    private void editFlashcard() {
        if (flashcards.isEmpty()) return;
        Flashcard card = flashcards.get(currentIndex);

        JTextField questionField = new JTextField(card.getQuestion());
        JTextField answerField = new JTextField(card.getAnswer());
        Object[] message = {"Question:", questionField, "Answer:", answerField};

        int option = JOptionPane.showConfirmDialog(this, message, "Edit Flashcard", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String q = questionField.getText();
            String a = answerField.getText();
            if (!q.isEmpty() && !a.isEmpty()) {
                card.setQuestion(q);
                card.setAnswer(a);
                showingAnswer = false;
                updateCard();
            }
        }
    }

    private void deleteFlashcard() {
        if (flashcards.isEmpty()) return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this flashcard?",
                "Delete Flashcard", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            flashcards.remove(currentIndex);
            if (currentIndex >= flashcards.size()) {
                currentIndex = flashcards.size() - 1;
            }
            showingAnswer = false;
            updateCard();
        }
    }

    private void updateCard() {
        if (flashcards.isEmpty()) {
            cardLabel.setText("No flashcards available. Please add some!");
        } else {
            Flashcard card = flashcards.get(currentIndex);
            if (showingAnswer) {
                cardLabel.setText("<html><b>Answer:</b> " + card.getAnswer() + "</html>");
            } else {
                cardLabel.setText("<html><b>Question:</b> " + card.getQuestion() + "</html>");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlashcardApp::new);
    }
}

        
    }
    
}
