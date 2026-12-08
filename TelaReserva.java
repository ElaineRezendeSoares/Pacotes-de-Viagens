



package views;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.bean.Cliente;
import model.bean.Pacote;
import model.bean.Pagamento;
import model.bean.Reserva;
import model.dao.ClienteDAO;
import model.dao.PacoteDAO;
import model.dao.PagamentoDAO;
import model.dao.ReservaDAO;





public class TelaReserva extends javax.swing.JInternalFrame {

    private Reserva minhaReserva;

    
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

    public TelaReserva() {
        initComponents();
        try {
            preencherCombos();
            preencherTabela();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "A tela foi aberta, mas não foi possível carregar as reservas e listas. Verifique a conexão e as credenciais do MySQL.\n"
                    + ex.getMessage(),
                    "Falha ao carregar reservas", JOptionPane.ERROR_MESSAGE);
        }
        limpar();
    }

    public void preencherCombos() {
        cmbCliente.removeAllItems();
        for (Cliente c : new ClienteDAO().read()) {
            cmbCliente.addItem(c);
        }

        cmbPacote.removeAllItems();
        for (Pacote p : new PacoteDAO().read()) {
            cmbPacote.addItem(p);
        }

        cmbPagamento.removeAllItems();
        for (Pagamento pag : new PagamentoDAO().read()) {
            cmbPagamento.addItem(pag);
        }
    }

    public void limpar() {
        txtDataReserva.setText("");
        txtDataLimitePagamento.setText("");
        txtValorReserva.setText("");

        if (cmbCliente.getItemCount() > 0) {
            cmbCliente.setSelectedIndex(0);
        }
        if (cmbPacote.getItemCount() > 0) {
            cmbPacote.setSelectedIndex(0);
        }
        if (cmbPagamento.getItemCount() > 0) {
            cmbPagamento.setSelectedIndex(0);
        }

        tblCadastrados.clearSelection();
        minhaReserva = null;

        btnSalvar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }

    public void preencherTabela() {
        DefaultTableModel dtm = (DefaultTableModel) tblCadastrados.getModel();
        dtm.setRowCount(0);
        ReservaDAO dao = new ReservaDAO();

        for (Reserva r : dao.read()) {
            dtm.addRow(new Object[]{
                r.getIdReserva(),
                r.getCliente() != null ? r.getCliente().getNome() : "",
                r.getPacote() != null ? r.getPacote().getTitulo() : "",
                r.getPagamento() != null ? r.getPagamento().getTipo() : "",
                r.getDataReserva(),
                r.getDataLimitePagamento(),
                r.getValorReserva()
            });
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
            JOptionPane.showMessageDialog(this, "Data inválida em " + nomeCampo + ". Use AAAA-MM-DD.");
            throw ex;
        }
    }

    private BigDecimal lerValor(String texto) {
        String limpo = texto.trim().replace(",", ".");
        try {
            BigDecimal valor = new BigDecimal(limpo);
            if (valor.signum() <= 0) {
                JOptionPane.showMessageDialog(this, "O valor da reserva deve ser maior que zero.");
                throw new NumberFormatException();
            }
            return valor;
        } catch (NumberFormatException ex) {
            if (ex.getMessage() != null) {
                JOptionPane.showMessageDialog(this, "Valor da reserva inválido. Digite um número maior que zero.");
            }
            throw ex;
        }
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
        cmbCliente = new javax.swing.JComboBox<>();
        cmbPacote = new javax.swing.JComboBox<>();
        cmbPagamento = new javax.swing.JComboBox<>();
        txtDataReserva = new javax.swing.JTextField();
        txtDataLimitePagamento = new javax.swing.JTextField();
        txtValorReserva = new javax.swing.JTextField();
        btnExcluir = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCadastrados = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Gerenciamento de Reservas");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Formulário"));

        jLabel1.setText("Cliente");

        jLabel2.setText("Pacote");

        jLabel3.setText("Pagamento");

        jLabel4.setText("Data Reserva (AAAA-MM-DD)");

        jLabel5.setText("Data Limite Pag. (AAAA-MM-DD)");

        jLabel6.setText("Valor Reserva");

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
                            .addComponent(cmbCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbPacote, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbPagamento, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtDataReserva)
                            .addComponent(txtDataLimitePagamento)
                            .addComponent(txtValorReserva)))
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
                    .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbPacote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cmbPagamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDataReserva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtDataLimitePagamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtValorReserva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                "ID", "Cliente", "Pacote", "Pagamento", "Data Reserva", "Limite Pag.", "Valor"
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
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }

    
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        try {
            if (cmbCliente.getSelectedItem() == null || cmbPacote.getSelectedItem() == null
                    || cmbPagamento.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this,
                        "Cadastre pelo menos um cliente, um pacote e uma forma de pagamento antes da reserva.");
                return;
            }
            Reserva r = new Reserva();
            r.setCliente((Cliente) cmbCliente.getSelectedItem());
            r.setPacote((Pacote) cmbPacote.getSelectedItem());
            r.setPagamento((Pagamento) cmbPagamento.getSelectedItem());
            r.setDataReserva(lerData(txtDataReserva.getText(), "Data da Reserva"));
            r.setDataLimitePagamento(lerData(txtDataLimitePagamento.getText(), "Data Limite de Pagamento"));
            if (r.getDataReserva() == null || r.getDataLimitePagamento() == null) {
                JOptionPane.showMessageDialog(this, "Informe a data da reserva e a data limite de pagamento.");
                return;
            }
            if (r.getDataLimitePagamento().isBefore(r.getDataReserva())) {
                JOptionPane.showMessageDialog(this,
                        "A data limite de pagamento não pode ser anterior à data da reserva.");
                return;
            }
            r.setValorReserva(lerValor(txtValorReserva.getText()));

            ReservaDAO dao = new ReservaDAO();
            if (executarOperacao("Não foi possível salvar a reserva", () -> dao.create(r))) {
                JOptionPane.showMessageDialog(this, "Reserva salva com sucesso.");
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        } catch (NumberFormatException | DateTimeParseException ignored) {
        }
    }                                         

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {                                          
        limpar();
    }                                         

    
    private void tblCadastradosMouseClicked(java.awt.event.MouseEvent evt) {                                            
        int linha = tblCadastrados.getSelectedRow();
        if (linha != -1) {
            String id = tblCadastrados.getValueAt(linha, 0).toString();
            ReservaDAO dao = new ReservaDAO();
            try {
                minhaReserva = dao.read(Integer.parseInt(id));
            } catch (RuntimeException ex) {
                mostrarErro("Não foi possível carregar a reserva", ex);
                return;
            }

            if (minhaReserva != null) {
                txtDataReserva.setText(minhaReserva.getDataReserva() != null ? minhaReserva.getDataReserva().toString() : "");
                txtDataLimitePagamento.setText(minhaReserva.getDataLimitePagamento() != null ? minhaReserva.getDataLimitePagamento().toString() : "");
                txtValorReserva.setText(minhaReserva.getValorReserva() != null ? minhaReserva.getValorReserva().toString() : "");

                if (minhaReserva.getCliente() != null) {
                    for (int i = 0; i < cmbCliente.getItemCount(); i++) {
                        if (cmbCliente.getItemAt(i).getId() == minhaReserva.getCliente().getId()) {
                            cmbCliente.setSelectedIndex(i);
                            break;
                        }
                    }
                }
                if (minhaReserva.getPacote() != null) {
                    for (int i = 0; i < cmbPacote.getItemCount(); i++) {
                        if (cmbPacote.getItemAt(i).getIdPacote() == minhaReserva.getPacote().getIdPacote()) {
                            cmbPacote.setSelectedIndex(i);
                            break;
                        }
                    }
                }
                if (minhaReserva.getPagamento() != null) {
                    for (int i = 0; i < cmbPagamento.getItemCount(); i++) {
                        if (cmbPagamento.getItemAt(i).getIdPagamento() == minhaReserva.getPagamento().getIdPagamento()) {
                            cmbPagamento.setSelectedIndex(i);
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
        if (minhaReserva == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma reserva na tabela.");
            return;
        }
        try {
            if (cmbCliente.getSelectedItem() == null || cmbPacote.getSelectedItem() == null
                    || cmbPagamento.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this,
                        "Cadastre pelo menos um cliente, um pacote e uma forma de pagamento antes da reserva.");
                return;
            }
            minhaReserva.setCliente((Cliente) cmbCliente.getSelectedItem());
            minhaReserva.setPacote((Pacote) cmbPacote.getSelectedItem());
            minhaReserva.setPagamento((Pagamento) cmbPagamento.getSelectedItem());
            minhaReserva.setDataReserva(lerData(txtDataReserva.getText(), "Data da Reserva"));
            minhaReserva.setDataLimitePagamento(lerData(txtDataLimitePagamento.getText(), "Data Limite de Pagamento"));
            if (minhaReserva.getDataReserva() == null || minhaReserva.getDataLimitePagamento() == null) {
                JOptionPane.showMessageDialog(this, "Informe a data da reserva e a data limite de pagamento.");
                return;
            }
            if (minhaReserva.getDataLimitePagamento().isBefore(minhaReserva.getDataReserva())) {
                JOptionPane.showMessageDialog(this,
                        "A data limite de pagamento não pode ser anterior à data da reserva.");
                return;
            }
            minhaReserva.setValorReserva(lerValor(txtValorReserva.getText()));

            ReservaDAO dao = new ReservaDAO();
            if (executarOperacao("Não foi possível atualizar a reserva", () -> dao.update(minhaReserva))) {
                JOptionPane.showMessageDialog(this, "Reserva atualizada com sucesso.");
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        } catch (NumberFormatException | DateTimeParseException ignored) {
        }
    }                                         

    
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {                                           
        if (minhaReserva == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma reserva na tabela.");
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir esta Reserva?");
        if (opcao == JOptionPane.YES_OPTION) {
            ReservaDAO dao = new ReservaDAO();
            if (executarOperacao("Não foi possível excluir a reserva", () -> dao.destroy(minhaReserva))) {
                JOptionPane.showMessageDialog(this, "Reserva excluída com sucesso.");
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        }
    }                                          

    
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JComboBox<Cliente> cmbCliente;
    private javax.swing.JComboBox<Pagamento> cmbPagamento;
    private javax.swing.JComboBox<Pacote> cmbPacote;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblCadastrados;
    private javax.swing.JTextField txtDataLimitePagamento;
    private javax.swing.JTextField txtDataReserva;
    private javax.swing.JTextField txtValorReserva;
    
}