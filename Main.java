import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Main {
    private static DefaultListModel<String> modeloLista = new DefaultListModel<>();
    private static JList<String> listaTarefas = new JList<>(modeloLista);
    private static JTextField campoTexto = new JTextField(15);

    public static void main(String[] args) {
        // Cores Personalizadas (Tema Lilás / Velary)
        Color corFundo = new Color(248, 245, 252);
        Color corRoxoEscuro = new Color(108, 43, 148);
        Color corRoxoClaro = new Color(155, 89, 182);
        Color corTexto = new Color(40, 40, 40);

        JFrame janela = new JFrame("Velary Tech - Task Manager ");
        janela.setSize(480, 520);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.getContentPane().setBackground(corFundo);
        janela.setLayout(new BorderLayout(15, 15));

        // Painel do Título
        JPanel painelTitulo = new JPanel();
        painelTitulo.setBackground(corFundo);
        JLabel lblTitulo = new JLabel(" Minhas Tarefas Velary ");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setForeground(corRoxoEscuro);
        painelTitulo.add(lblTitulo);

        // Painel Superior (Entrada + Botão Adicionar)
        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelTopo.setBackground(corFundo);

        campoTexto.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campoTexto.setPreferredSize(new Dimension(200, 35));

        JButton btnAdicionar = criarBotaoEstilizado("+ Adicionar", corRoxoEscuro);

        painelTopo.add(campoTexto);
        painelTopo.add(btnAdicionar);

        // Estilizando a Lista
        listaTarefas.setFont(new Font("SansSerif", Font.PLAIN, 15));
        listaTarefas.setSelectionBackground(new Color(220, 198, 235));
        listaTarefas.setSelectionForeground(corTexto);
        listaTarefas.setFixedCellHeight(35);
        
        JScrollPane scrollLista = new JScrollPane(listaTarefas);
        scrollLista.setBorder(BorderFactory.createLineBorder(new Color(210, 190, 225), 2));

        // Painel Inferior (Editar e Remover)
        JPanel painelBaixo = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        painelBaixo.setBackground(corFundo);

        JButton btnEditar = criarBotaoEstilizado(" Editar", corRoxoClaro);
        JButton btnRemover = criarBotaoEstilizado(" Remover", new Color(219, 68, 85));

        painelBaixo.add(btnEditar);
        painelBaixo.add(btnRemover);

        // Estrutura com margens internas
        JPanel painelCentral = new JPanel(new BorderLayout(10, 10));
        painelCentral.setBackground(corFundo);
        painelCentral.setBorder(new EmptyBorder(0, 20, 0, 20));
        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(scrollLista, BorderLayout.CENTER);

        janela.add(painelTitulo, BorderLayout.NORTH);
        janela.add(painelCentral, BorderLayout.CENTER);
        janela.add(painelBaixo, BorderLayout.SOUTH);

        // Ações dos Botões
        btnAdicionar.addActionListener(e -> {
            String texto = campoTexto.getText().trim();
            if (!texto.isEmpty()) {
                modeloLista.addElement("🌸 " + texto);
                campoTexto.setText("");
            } else {
                JOptionPane.showMessageDialog(janela, "Digite uma tarefa antes de adicionar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnEditar.addActionListener(e -> {
            int indice = listaTarefas.getSelectedIndex();
            if (indice != -1) {
                String textoAtual = modeloLista.getElementAt(indice).replace("🌸 ", "");
                String novoTexto = JOptionPane.showInputDialog(janela, "Edite sua tarefa:", textoAtual);
                if (novoTexto != null && !novoTexto.trim().isEmpty()) {
                    modeloLista.set(indice, "🌸 " + novoTexto.trim());
                }
            } else {
                JOptionPane.showMessageDialog(janela, "Selecione uma tarefa na lista para editar!", "Atenção", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnRemover.addActionListener(e -> {
            int indice = listaTarefas.getSelectedIndex();
            if (indice != -1) {
                modeloLista.remove(indice);
            } else {
                JOptionPane.showMessageDialog(janela, "Selecione uma tarefa na lista para remover!", "Atenção", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }

    // Função para criar botões elegantes e padronizados
    private static JButton criarBotaoEstilizado(String texto, Color corFundo) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("SansSerif", Font.BOLD, 13));
        botao.setBackground(corFundo);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        return botao;
    }
}
git add .
git commit -m "feat: adiciona codigo fonte do app java swing"
git push