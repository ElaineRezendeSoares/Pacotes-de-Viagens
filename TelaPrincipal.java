



package views;





public class TelaPrincipal extends javax.swing.JFrame {

    


    public TelaPrincipal() {
        initComponents();
        setMinimumSize(new java.awt.Dimension(900, 600));
        setLocationRelativeTo(null);
        painelPrincipal.setLayout(null);
        

        javax.swing.JLabel boasVindas = new javax.swing.JLabel(
                "<html><div style='text-align:center'>"
                + "<h1>Agência de Viagens</h1>"
                + "</div></html>", javax.swing.SwingConstants.CENTER);
        boasVindas.setBounds(30, 30, Math.max(740, painelPrincipal.getWidth() - 60), 180);
        boasVindas.setForeground(new java.awt.Color(45, 70, 90));
        painelPrincipal.add(boasVindas, javax.swing.JLayeredPane.DEFAULT_LAYER);
        painelPrincipal.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent evt) {
                boasVindas.setBounds(30, 30,
                        Math.max(740, painelPrincipal.getWidth() - 60), 180);
            }
        });
    }

    




    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        painelPrincipal = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuArquivo = new javax.swing.JMenu();
        menuArquivoSair = new javax.swing.JMenuItem();
        menuGerenciar = new javax.swing.JMenu();
        menuGerenciarCliente = new javax.swing.JMenuItem();
        menuGerenciarDestino = new javax.swing.JMenuItem();
        menuGerenciarPacote = new javax.swing.JMenuItem();
        menuGerenciarPagamento = new javax.swing.JMenuItem();
        menuGerenciarReserva = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Agência de Viagens");

        javax.swing.GroupLayout painelPrincipalLayout = new javax.swing.GroupLayout(painelPrincipal);
        painelPrincipal.setLayout(painelPrincipalLayout);
        painelPrincipalLayout.setHorizontalGroup(
            painelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 801, Short.MAX_VALUE)
        );
        painelPrincipalLayout.setVerticalGroup(
            painelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );

        menuArquivo.setText("Arquivo");

        menuArquivoSair.setText("Sair");
        menuArquivoSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuArquivoSairActionPerformed(evt);
            }
        });
        menuArquivo.add(menuArquivoSair);

        jMenuBar1.add(menuArquivo);

        menuGerenciar.setText("Gerenciar");

        menuGerenciarCliente.setText("Cliente");
        menuGerenciarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuGerenciarClienteActionPerformed(evt);
            }
        });
        menuGerenciar.add(menuGerenciarCliente);

        menuGerenciarDestino.setText("Destino");
        menuGerenciarDestino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuGerenciarDestinoActionPerformed(evt);
            }
        });
        menuGerenciar.add(menuGerenciarDestino);

        menuGerenciarPacote.setText("Pacote");
        menuGerenciarPacote.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuGerenciarPacoteActionPerformed(evt);
            }
        });
        menuGerenciar.add(menuGerenciarPacote);

        menuGerenciarPagamento.setText("Pagamento");
        menuGerenciarPagamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuGerenciarPagamentoActionPerformed(evt);
            }
        });
        menuGerenciar.add(menuGerenciarPagamento);

        menuGerenciarReserva.setText("Reserva");
        menuGerenciarReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuGerenciarReservaActionPerformed(evt);
            }
        });
        menuGerenciar.add(menuGerenciarReserva);

        jMenuBar1.add(menuGerenciar);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(painelPrincipal)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(painelPrincipal)
        );

        pack();
    }

    private void menuArquivoSairActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }

    private void menuGerenciarClienteActionPerformed(java.awt.event.ActionEvent evt) {
        abrirTela(TelaCliente.class, TelaCliente::new);
    }

    private void menuGerenciarDestinoActionPerformed(java.awt.event.ActionEvent evt) {
        abrirTela(TelaDestino.class, TelaDestino::new);
    }

    private void menuGerenciarPacoteActionPerformed(java.awt.event.ActionEvent evt) {
        abrirTela(TelaPacote.class, TelaPacote::new);
    }

    private void menuGerenciarPagamentoActionPerformed(java.awt.event.ActionEvent evt) {
        abrirTela(TelaPagamento.class, TelaPagamento::new);
    }

    private void menuGerenciarReservaActionPerformed(java.awt.event.ActionEvent evt) {
        abrirTela(TelaReserva.class, TelaReserva::new);
    }

    private void abrirTela(Class<? extends javax.swing.JInternalFrame> tipo,
            java.util.function.Supplier<? extends javax.swing.JInternalFrame> criarTela) {
        for (javax.swing.JInternalFrame aberta : painelPrincipal.getAllFrames()) {
            if (aberta.getClass().equals(tipo)) {
                try {
                    if (aberta.isClosed()) {
                        aberta.setClosed(false);
                    } else if (aberta.isIcon()) {
                        aberta.setIcon(false);
                    }
                } catch (java.beans.PropertyVetoException ex) {
                    java.util.logging.Logger.getLogger(TelaPrincipal.class.getName())
                            .log(java.util.logging.Level.WARNING, "Não foi possível restaurar a tela interna.", ex);
                }
                aberta.setVisible(true);
                aberta.toFront();
                try {
                    aberta.setSelected(true);
                } catch (java.beans.PropertyVetoException ex) {
                    java.util.logging.Logger.getLogger(TelaPrincipal.class.getName())
                            .log(java.util.logging.Level.WARNING, "Não foi possível selecionar a tela interna.", ex);
                }
                return;
            }
        }
        javax.swing.JInternalFrame tela = criarTela.get();
        painelPrincipal.add(tela);
        tela.setLocation(20, 20);
        tela.setSize(Math.max(tela.getWidth(), painelPrincipal.getWidth() - 40),
                Math.max(tela.getHeight(), painelPrincipal.getHeight() - 40));
        tela.setVisible(true);
        try {
            tela.setMaximum(true);
            tela.setSelected(true);
        } catch (java.beans.PropertyVetoException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName())
                    .log(java.util.logging.Level.WARNING, "Não foi possível maximizar ou selecionar a tela interna.", ex);
        }
    }

    


    public static void main(String args[]) {
        
        
        


        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        

        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                TelaPrincipal tela = new TelaPrincipal();
                tela.setSize(1000, 700);
                tela.setLocationRelativeTo(null);
                tela.setVisible(true);
            }
        });
    }

    
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu menuArquivo;
    private javax.swing.JMenuItem menuArquivoSair;
    private javax.swing.JMenu menuGerenciar;
    private javax.swing.JMenuItem menuGerenciarCliente;
    private javax.swing.JMenuItem menuGerenciarDestino;
    private javax.swing.JMenuItem menuGerenciarPacote;
    private javax.swing.JMenuItem menuGerenciarPagamento;
    private javax.swing.JMenuItem menuGerenciarReserva;
    private javax.swing.JDesktopPane painelPrincipal;
    
}
