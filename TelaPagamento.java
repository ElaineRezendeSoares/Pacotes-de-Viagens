



package views;

import java.math.BigDecimal;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.bean.Pagamento;
import model.dao.PagamentoDAO;





public class TelaPagamento extends javax.swing.JInternalFrame {

    private Pagamento meuPagamento;

    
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

    public TelaPagamento() {
        initComponents();
        try {
            preencherTabela();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "A tela foi aberta, mas não foi possível carregar os pagamentos. Verifique a conexão e as credenciais do MySQL.\n"
                    + ex.getMessage(),
                    "Falha ao carregar pagamentos", JOptionPane.ERROR_MESSAGE);
        }
        limpar();
    }

    public void limpar() {
        txtTipo.setText("");
        txtJuros.setText("");

        tblCadastrados.clearSelection();
        meuPagamento = null;

        btnSalvar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }

    public void preencherTabela() {
        DefaultTableModel dtm = (DefaultTableModel) tblCadastrados.getModel();
        dtm.setRowCount(0);
        PagamentoDAO dao = new PagamentoDAO();

        for (Pagamento p : dao.read()) {
            dtm.addRow(new Object[]{
                p.getIdPagamento(),
                p.getTipo(),
                p.getJuros()
            });
        }
    }

    private BigDecimal lerJuros(String texto) {
        String limpo = texto.trim().replace(",", ".");
        if (limpo.isEmpty()) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(limpo);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Juros inválido. Digite um número (ex: 0.00 ou 5.5).");
            throw ex;
        }
    }

    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtTipo = new javax.swing.JTextField();
        txtJuros = new javax.swing.JTextField();
        btnExcluir = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCadastrados = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Gerenciamento de Pagamentos");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Formulário"));

        jLabel1.setText("Tipo");

        jLabel2.setText("Juros (%)");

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
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTipo)
                            .addComponent(txtJuros)))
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
                    .addComponent(txtTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtJuros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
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
                "ID", "Tipo", "Juros"
            }
        ));
        tblCadastrados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCadastradosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblCadastrados);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 420, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }

    
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        if (txtTipo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o tipo de pagamento.");
            return;
        }
        try {
            Pagamento p = new Pagamento();
            p.setTipo(txtTipo.getText().trim());
            p.setJuros(lerJuros(txtJuros.getText()));

            PagamentoDAO dao = new PagamentoDAO();
            if (executarOperacao("Não foi possível salvar o pagamento", () -> dao.create(p))) {
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        } catch (NumberFormatException ignored) {
        }
    }                                         

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {                                          
        limpar();
    }                                         

    
    private void tblCadastradosMouseClicked(java.awt.event.MouseEvent evt) {                                            
        int linha = tblCadastrados.getSelectedRow();
        if (linha != -1) {
            String id = tblCadastrados.getValueAt(linha, 0).toString();
            PagamentoDAO dao = new PagamentoDAO();
            try {
                meuPagamento = dao.read(Integer.parseInt(id));
            } catch (RuntimeException ex) {
                mostrarErro("Não foi possível carregar o pagamento", ex);
                return;
            }

            if (meuPagamento != null) {
                txtTipo.setText(meuPagamento.getTipo());
                txtJuros.setText(meuPagamento.getJuros() != null ? meuPagamento.getJuros().toString() : "");
                

                btnSalvar.setEnabled(false);
                btnEditar.setEnabled(true);
                btnExcluir.setEnabled(true);
            }
        }
    }                                           

    
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        if (meuPagamento == null) {
            JOptionPane.showMessageDialog(this, "Selecione um pagamento na tabela.");
            return;
        }
        if (txtTipo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o tipo de pagamento.");
            return;
        }
        try {
            meuPagamento.setTipo(txtTipo.getText().trim());
            meuPagamento.setJuros(lerJuros(txtJuros.getText()));

            PagamentoDAO dao = new PagamentoDAO();
            if (executarOperacao("Não foi possível atualizar o pagamento", () -> dao.update(meuPagamento))) {
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        } catch (NumberFormatException ignored) {
        }
    }                                         

    
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {                                           
        if (meuPagamento == null) {
            JOptionPane.showMessageDialog(this, "Selecione um pagamento na tabela.");
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este Pagamento?");
        if (opcao == JOptionPane.YES_OPTION) {
            PagamentoDAO dao = new PagamentoDAO();
            if (executarOperacao("Não foi possível excluir o pagamento", () -> dao.destroy(meuPagamento))) {
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        }
    }                                          

    
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblCadastrados;
    private javax.swing.JTextField txtJuros;
    private javax.swing.JTextField txtTipo;
    
}