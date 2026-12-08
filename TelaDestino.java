



package views;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.bean.Destino;
import model.dao.DestinoDAO;





public class TelaDestino extends javax.swing.JInternalFrame {

    private Destino meuDestino;

    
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

    public TelaDestino() {
        initComponents();
        try {
            preencherTabela();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "A tela foi aberta, mas não foi possível carregar os destinos. Verifique a conexão e as credenciais do MySQL.\n"
                    + ex.getMessage(),
                    "Falha ao carregar destinos", JOptionPane.ERROR_MESSAGE);
        }
        limpar();
    }

    public void limpar() {
        txtNome.setText("");
        txtDescricao.setText("");

        tblCadastrados.clearSelection();
        meuDestino = null;

        btnSalvar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }

    public void preencherTabela() {
        DefaultTableModel dtm = (DefaultTableModel) tblCadastrados.getModel();
        dtm.setRowCount(0);
        DestinoDAO dao = new DestinoDAO();

        for (Destino d : dao.read()) {
            dtm.addRow(new Object[]{
                d.getIdDestino(),
                d.getNome(),
                d.getDescricao()
            });
        }
    }

    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescricao = new javax.swing.JTextArea();
        btnExcluir = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCadastrados = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Gerenciamento de Destinos");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Formulário"));

        jLabel1.setText("Nome");

        jLabel2.setText("Descrição");

        txtDescricao.setColumns(20);
        txtDescricao.setRows(3);
        jScrollPane1.setViewportView(txtDescricao);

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
                            .addComponent(txtNome)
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
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                "ID", "Nome", "Descrição"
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
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }

    
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do destino.");
            return;
        }
        Destino d = new Destino();
        d.setNome(txtNome.getText().trim());
        d.setDescricao(txtDescricao.getText().trim());

        DestinoDAO dao = new DestinoDAO();
        if (executarOperacao("Não foi possível salvar o destino", () -> dao.create(d))) {
            limpar();
            executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
        }
    }                                         

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {                                          
        limpar();
    }                                         

    
    private void tblCadastradosMouseClicked(java.awt.event.MouseEvent evt) {                                            
        int linha = tblCadastrados.getSelectedRow();
        if (linha != -1) {
            String id = tblCadastrados.getValueAt(linha, 0).toString();
            DestinoDAO dao = new DestinoDAO();
            try {
                meuDestino = dao.read(Integer.parseInt(id));
            } catch (RuntimeException ex) {
                mostrarErro("Não foi possível carregar o destino", ex);
                return;
            }

            if (meuDestino != null) {
                txtNome.setText(meuDestino.getNome());
                txtDescricao.setText(meuDestino.getDescricao());

                btnSalvar.setEnabled(false);
                btnEditar.setEnabled(true);
                btnExcluir.setEnabled(true);
            }
        }
    }                                           

    
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        if (meuDestino == null) {
            return;
        }
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do destino.");
            return;
        }
        meuDestino.setNome(txtNome.getText().trim());
        meuDestino.setDescricao(txtDescricao.getText().trim());

        DestinoDAO dao = new DestinoDAO();
        if (executarOperacao("Não foi possível atualizar o destino", () -> dao.update(meuDestino))) {
            limpar();
            executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
        }
    }                                         

    
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {                                           
        if (meuDestino == null) {
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este Destino?");
        if (opcao == JOptionPane.YES_OPTION) {
            DestinoDAO dao = new DestinoDAO();
            if (executarOperacao("Não foi possível excluir o destino", () -> dao.destroy(meuDestino))) {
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
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblCadastrados;
    private javax.swing.JTextArea txtDescricao;
    private javax.swing.JTextField txtNome;
    
}