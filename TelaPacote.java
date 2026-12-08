



package views;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.bean.Destino;
import model.bean.Pacote;
import model.dao.DestinoDAO;
import model.dao.PacoteDAO;





public class TelaPacote extends javax.swing.JInternalFrame {

    private Pacote meuPacote;

    
    private boolean executarOperacao(String operacao, Runnable acao) {
        try {
            acao.run();
            return true;
        } catch (RuntimeException ex) {
            mostrarErro(operacao, ex);
            return false;
        }
    }

    
    private void mostrarErro(String operacao, RuntimeException ex) {
        JOptionPane.showMessageDialog(this,
                operacao + ":\n" + ex.getMessage(),
                "Não foi possível concluir", JOptionPane.ERROR_MESSAGE);
    }

    public TelaPacote() {
        initComponents();
        try {
            preencherTabela();
            preencherComboDestino();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "A tela foi aberta, mas não foi possível carregar os pacotes e destinos. Verifique a conexão e as credenciais do MySQL.\n"
                    + ex.getMessage(),
                    "Falha ao carregar pacotes", JOptionPane.ERROR_MESSAGE);
        }
        limpar();
    }

    public void limpar() {
        txtTitulo.setText("");
        txtDuracao.setText("");
        txtDataSaida.setText("");
        txtDataChegada.setText("");
        txtRoteiro.setText("");
        if (cmbDestino.getItemCount() > 0) {
            cmbDestino.setSelectedIndex(0);
        }

        tblCadastrados.clearSelection();
        meuPacote = null;

        btnSalvar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }

    public void preencherTabela() {
        DefaultTableModel dtm = (DefaultTableModel) tblCadastrados.getModel();
        PacoteDAO dao = new PacoteDAO();
        dtm.setRowCount(0);

        for (Pacote p : dao.read()) {
            String destinosTexto = "";
            if (p.getDestinos() != null && !p.getDestinos().isEmpty()) {
                List<String> nomes = new ArrayList<>();
                for (Destino d : p.getDestinos()) {
                    nomes.add(d.getNome());
                }
                destinosTexto = String.join(", ", nomes);
            }

            dtm.addRow(new Object[]{
                p.getIdPacote(),
                p.getTitulo(),
                p.getDuracao(),
                p.getDataSaida(),
                p.getDataChegada(),
                destinosTexto
            });
        }
    }

    public void preencherComboDestino() {
        DestinoDAO dao = new DestinoDAO();
        cmbDestino.removeAllItems();
        for (Destino d : dao.read()) {
            cmbDestino.addItem(d);
        }
    }

    private LocalDate lerData(String texto, String nomeCampo) {
        String limpo = texto.trim();
        if (limpo.isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(limpo);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(null, "Data inválida em " + nomeCampo + ". Use AAAA-MM-DD.");
            throw ex;
        }
    }

    private List<Destino> montarListaDestinos() {
        List<Destino> lista = new ArrayList<>();
        Destino selecionado = (Destino) cmbDestino.getSelectedItem();
        if (selecionado != null) {
            lista.add(selecionado);
        }
        return lista;
    }

    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JTextField();
        txtDuracao = new javax.swing.JTextField();
        txtDataSaida = new javax.swing.JTextField();
        txtDataChegada = new javax.swing.JTextField();
        cmbDestino = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtRoteiro = new javax.swing.JTextArea();
        btnExcluir = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCadastrados = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Gerenciamento de Pacotes");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Formulário"));

        jLabel1.setText("Título");

        jLabel2.setText("Duração (dias)");

        jLabel3.setText("Data Saída (AAAA-MM-DD)");

        jLabel4.setText("Data Chegada (AAAA-MM-DD)");

        jLabel5.setText("Destino");

        jLabel6.setText("Roteiro");

        txtRoteiro.setColumns(20);
        txtRoteiro.setRows(3);
        jScrollPane1.setViewportView(txtRoteiro);

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTitulo)
                            .addComponent(txtDuracao)
                            .addComponent(txtDataSaida)
                            .addComponent(txtDataChegada)
                            .addComponent(cmbDestino, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnLimpar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnExcluir)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDuracao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtDataSaida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDataChegada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cmbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExcluir)
                    .addComponent(btnEditar)
                    .addComponent(btnSalvar)
                    .addComponent(btnLimpar))
                .addContainerGap())
        );

        tblCadastrados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Título", "Duração", "Saída", "Chegada", "Destinos"
            }
        ));
        tblCadastrados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCadastradosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblCadastrados);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {                                          
        limpar();
    }                                         

    
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        try {
            Pacote p = new Pacote();
            if (txtTitulo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o título do pacote.");
                return;
            }
            p.setTitulo(txtTitulo.getText().trim());
            p.setDuracao(Integer.parseInt(txtDuracao.getText().trim()));
            if (p.getDuracao() <= 0) {
                JOptionPane.showMessageDialog(this, "A duração deve ser maior que zero.");
                return;
            }
            p.setDataSaida(lerData(txtDataSaida.getText(), "Data de Saída"));
            p.setDataChegada(lerData(txtDataChegada.getText(), "Data de Chegada"));
            if (p.getDataSaida() != null && p.getDataChegada() != null
                    && p.getDataChegada().isBefore(p.getDataSaida())) {
                JOptionPane.showMessageDialog(this, "A data de chegada não pode ser anterior à saída.");
                return;
            }
            p.setRoteiro(txtRoteiro.getText());
            p.setDestinos(montarListaDestinos());

            PacoteDAO dao = new PacoteDAO();
            if (executarOperacao("Não foi possível salvar o pacote", () -> dao.create(p))) {
                JOptionPane.showMessageDialog(this, "Pacote salvo com sucesso.");
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Duração deve ser um número inteiro.");
        } catch (DateTimeParseException ignored) {
        }
    }                                         

    
    private void tblCadastradosMouseClicked(java.awt.event.MouseEvent evt) {                                            
        int linha = tblCadastrados.getSelectedRow();
        if (linha != -1) {
            String id = tblCadastrados.getValueAt(linha, 0).toString();
            PacoteDAO dao = new PacoteDAO();
            try {
                meuPacote = dao.read(Integer.parseInt(id));
            } catch (RuntimeException ex) {
                mostrarErro("Não foi possível carregar o pacote", ex);
                return;
            }

            if (meuPacote != null) {
                txtTitulo.setText(meuPacote.getTitulo());
                txtDuracao.setText(String.valueOf(meuPacote.getDuracao()));
                txtDataSaida.setText(meuPacote.getDataSaida() != null ? meuPacote.getDataSaida().toString() : "");
                txtDataChegada.setText(meuPacote.getDataChegada() != null ? meuPacote.getDataChegada().toString() : "");
                txtRoteiro.setText(meuPacote.getRoteiro());
                cmbDestino.setSelectedIndex(-1);

                if (meuPacote.getDestinos() != null && !meuPacote.getDestinos().isEmpty()) {
                    Destino primeiro = meuPacote.getDestinos().get(0);
                    for (int i = 0; i < cmbDestino.getItemCount(); i++) {
                        if (cmbDestino.getItemAt(i).getIdDestino() == primeiro.getIdDestino()) {
                            cmbDestino.setSelectedIndex(i);
                            break;
                        }
                    }
                }

                btnSalvar.setEnabled(false);
                btnEditar.setEnabled(true);
                btnExcluir.setEnabled(true);
            }
        }
    }                                           

    
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        if (meuPacote == null) {
            JOptionPane.showMessageDialog(this, "Selecione um pacote na tabela.");
            return;
        }
        try {
            if (txtTitulo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o título do pacote.");
                return;
            }
            meuPacote.setTitulo(txtTitulo.getText().trim());
            meuPacote.setDuracao(Integer.parseInt(txtDuracao.getText().trim()));
            if (meuPacote.getDuracao() <= 0) {
                JOptionPane.showMessageDialog(this, "A duração deve ser maior que zero.");
                return;
            }
            meuPacote.setDataSaida(lerData(txtDataSaida.getText(), "Data de Saída"));
            meuPacote.setDataChegada(lerData(txtDataChegada.getText(), "Data de Chegada"));
            if (meuPacote.getDataSaida() != null && meuPacote.getDataChegada() != null
                    && meuPacote.getDataChegada().isBefore(meuPacote.getDataSaida())) {
                JOptionPane.showMessageDialog(this, "A data de chegada não pode ser anterior à saída.");
                return;
            }
            meuPacote.setRoteiro(txtRoteiro.getText());
            meuPacote.setDestinos(montarListaDestinos());

            PacoteDAO dao = new PacoteDAO();
            if (executarOperacao("Não foi possível atualizar o pacote", () -> dao.update(meuPacote))) {
                JOptionPane.showMessageDialog(this, "Pacote atualizado com sucesso.");
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Duração deve ser um número inteiro.");
        } catch (DateTimeParseException ignored) {
        }
    }                                         

    
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {                                           
        if (meuPacote == null) {
            JOptionPane.showMessageDialog(this, "Selecione um pacote na tabela.");
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este Pacote?");
        if (opcao == JOptionPane.YES_OPTION) {
            PacoteDAO dao = new PacoteDAO();
            if (executarOperacao("Não foi possível excluir o pacote", () -> dao.destroy(meuPacote))) {
                JOptionPane.showMessageDialog(this, "Pacote excluído com sucesso.");
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        }
    }                                          

    
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<Destino> cmbDestino;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblCadastrados;
    private javax.swing.JTextField txtDataChegada;
    private javax.swing.JTextField txtDataSaida;
    private javax.swing.JTextField txtDuracao;
    private javax.swing.JTextArea txtRoteiro;
    private javax.swing.JTextField txtTitulo;
    
}