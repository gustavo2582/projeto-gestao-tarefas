import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TarefasGUI {

    // Classe Tarefa
    static class Tarefa {
        private String titulo;
        private String descricao;
        private boolean concluida;

        public Tarefa(String titulo, String descricao) {
            this.titulo = titulo;
            this.descricao = descricao;
            this.concluida = false;
        }

        public void concluir() {
            this.concluida = true;
        }

        public boolean isConcluida() {
            return concluida;
        }

        @Override
        public String toString() {
            return titulo + " - " + descricao + (concluida ? " ✅" : " ❌");
        }
    }

    // Classe Usuario
    static class Usuario {
        private String nome;
        private ArrayList<Tarefa> tarefas;

        public Usuario(String nome) {
            this.nome = nome;
            this.tarefas = new ArrayList<>();
        }

        public void adicionarTarefa(Tarefa tarefa) {
            tarefas.add(tarefa);
        }

        public ArrayList<Tarefa> getTarefas() {
            return tarefas;
        }

        public String getNome() {
            return nome;
        }
    }

    // GUI
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Gustavo");
        usuario.adicionarTarefa(new Tarefa("Estudar", "Ler capítulo 1 de Java"));
        usuario.adicionarTarefa(new Tarefa("Atividade", "Fazer tabela no Google Docs"));

        JFrame frame = new JFrame("Tarefas de " + usuario.getNome());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        DefaultListModel<Tarefa> model = new DefaultListModel<>();
        for (Tarefa t : usuario.getTarefas()) {
            model.addElement(t);
        }

        JList<Tarefa> listaTarefas = new JList<>(model);
        listaTarefas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(listaTarefas);
        frame.add(scroll, BorderLayout.CENTER);

        JButton concluirButton = new JButton("Concluir tarefa selecionada");
        frame.add(concluirButton, BorderLayout.SOUTH);

        concluirButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int index = listaTarefas.getSelectedIndex();
                if (index != -1) {
                    Tarefa t = model.getElementAt(index);
                    t.concluir();
                    listaTarefas.repaint();
                }
            }
        });

        frame.setVisible(true);
    }
}
