



package views;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.bean.Cliente;
import model.dao.ClienteDAO;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;





public class TelaCliente extends javax.swing.JInternalFrame {
    
    private Cliente meuCliente;

    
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

    


    public TelaCliente() {
        initComponents();
        try {
            preencherTabela();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this,
                    "A tela foi aberta, mas não foi possível carregar os clientes. Verifique a conexão e as credenciais do MySQL.\n"
                    + ex.getMessage(),
                    "Falha ao carregar clientes", JOptionPane.ERROR_MESSAGE);
        }
        limpar();
    }
    
    
    public void limpar(){
        txtCpf.setText("");
        txtTelefone.setText("");
        txtNome.setText("");
        txtDataNascimento.setText("");
        tblCadastrados.clearSelection();
        meuCliente = null;
        meuCliente = null;
        
        btnSalvar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
        
    }
    
    public void preencherTabela(){
        DefaultTableModel dtm = (DefaultTableModel) tblCadastrados.getModel();
        dtm.setRowCount(0);
        ClienteDAO dao = new ClienteDAO();
        
        for(Cliente c : dao.read()) {
            dtm.addRow(new Object[] {
                c.getId(),
                c.getCpf(),
                c.getTelefone(),
                c.getNome(),
                c.getDataNascimento()
            });
        }
    }

    private Date lerDataNascimento() {
        String texto = txtDataNascimento.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe a data de nascimento.");
            return null;
        }

        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        formato.setLenient(false);
        try {
            return formato.parse(texto);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Data de nascimento inválida. Use AAAA-MM-DD.");
            return null;
        }
    }

    



    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtCpf = new javax.swing.JTextField();
        txtTelefone = new javax.swing.JTextField();
        txtNome = new javax.swing.JTextField();
        txtDataNascimento = new javax.swing.JTextField();
        btnExcluir = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCadastrados = new javax.swing.JTable();

        setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setTitle("Gerenciamento de Cliente");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Formulário"));

        jLabel1.setText("cpf");

        jLabel2.setText("Telefone");

        jLabel3.setText("Nome");

        jLabel4.setText("Data Nascimento");

        txtDataNascimento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDataNascimentoActionPerformed(evt);
            }
        });

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });

        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLimpar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSalvar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEditar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnExcluir)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtCpf)
                    .addComponent(txtTelefone)
                    .addComponent(txtNome)
                    .addComponent(txtDataNascimento))
                .addGap(6, 6, 6))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDataNascimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExcluir)
                    .addComponent(btnLimpar)
                    .addComponent(btnEditar)
                    .addComponent(btnSalvar))
                .addContainerGap())
        );

        tblCadastrados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "CPF", "Telefone", "Nome", "Data Nascimento"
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
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 381, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }

    
    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtCpf.getText().trim().isEmpty()
                || txtTelefone.getText().trim().isEmpty()
                || txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha CPF, telefone e nome.");
            return;
        }

        Date dataNascimento = lerDataNascimento();
        if (dataNascimento == null) {
            return;
        }

        Cliente novoCliente = new Cliente();
        novoCliente.setCpf(txtCpf.getText().trim());
        novoCliente.setTelefone(txtTelefone.getText().trim());
        novoCliente.setNome(txtNome.getText().trim());
        novoCliente.setDataNascimento(dataNascimento);
        
            
        ClienteDAO dao = new ClienteDAO();
        if (executarOperacao("Não foi possível salvar o cliente", () -> dao.create(novoCliente))) {
            limpar();
            executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
        }
    }

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {
        
        limpar();
    }

    
    private void tblCadastradosMouseClicked(java.awt.event.MouseEvent evt) {
        int linha = tblCadastrados.getSelectedRow();
        
        
        if(linha != -1){
            String id = tblCadastrados.getValueAt(linha, 0).toString();
            ClienteDAO dao = new ClienteDAO();
            try {
                meuCliente = dao.read(Integer.parseInt(id));
            } catch (RuntimeException ex) {
                mostrarErro("Não foi possível carregar o cliente", ex);
                return;
            }
             //Aqui que é configurado par afuncionar
            if (meuCliente != null) {
                txtCpf.setText(meuCliente.getCpf());
                txtTelefone.setText(meuCliente.getTelefone());
                txtNome.setText(meuCliente.getNome());
                txtDataNascimento.setText(meuCliente.getDataNascimento() != null
                        ? new SimpleDateFormat("yyyy-MM-dd").format(meuCliente.getDataNascimento())
                        : "");

                btnSalvar.setEnabled(false);
                btnEditar.setEnabled(true);
                btnExcluir.setEnabled(true);
            }
            
        }
        
    }

    
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {
        if (meuCliente == null) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela.");
            return;
        }
        if (txtCpf.getText().trim().isEmpty() || txtTelefone.getText().trim().isEmpty()
                || txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha CPF, telefone e nome.");
            return;
        }

        Date dataNascimento = lerDataNascimento();
        if (dataNascimento == null) {
            return;
        }

        meuCliente.setNome(txtNome.getText().trim());
        meuCliente.setTelefone(txtTelefone.getText().trim());
        meuCliente.setCpf(txtCpf.getText().trim());
        meuCliente.setDataNascimento(dataNascimento);
        
        ClienteDAO dao = new ClienteDAO();
        
        if (executarOperacao("Não foi possível atualizar o cliente", () -> dao.update(meuCliente))) {
            limpar();
            executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
        }
    }

    
    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {
        if (meuCliente == null) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela.");
            return;
        }

        int opcao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir este Cliente?");
        
        if(opcao == JOptionPane.YES_OPTION){
            ClienteDAO dao = new ClienteDAO();
            if (executarOperacao("Não foi possível excluir o cliente", () -> dao.destroy(meuCliente))) {
                limpar();
                executarOperacao("Não foi possível atualizar a lista", this::preencherTabela);
            }
        }
    }

    private void txtDataNascimentoActionPerformed(java.awt.event.ActionEvent evt) {
        
    }


    
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblCadastrados;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtDataNascimento;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtTelefone;
    
}
