package mercadinho;

import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class JanelaPrincipal extends JFrame implements ActionListener{
    private JMenuBar jMenuBar; //barra de navegação
    private JMenu geladeira; //itens do menu
    private JMenuItem inicio, frios, carnes, hortifruti, bebidas, padaria, caixa; //itens do menu
    private CardLayout cardLayout; //cada card representa um JPanel diferente
    private JPanel painelPrincipal; //painel principal que contém todas as telas
    
    //telas
    private TelaHortifruti telaHortifruti;
    private TelaCarnes telaCarnes;
    private TelaFrios telaFrios;
    private TelaBebidas telaBebidas;
    private TelaPadaria telaPadaria;
    private TelaCaixa telaCaixa;
     
    
    public JanelaPrincipal(){
        
        //JANELA PRINCIPAL
        //setando a janela
        setTitle("Mercado"); //nome da janela
        setSize(960, 540); //tamanho da janela
        setLayout(null); //tipo de layout (posicionar componentes manualmente ou não)
        setResizable(false); //janela de tamanho fixo
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //quando fechada, encerra o programa
         
        
        cardLayout = new CardLayout(); //criando o objeto de layout
        painelPrincipal = new JPanel(cardLayout); //container que armazena todo o card layout
        //cria o painel principal e especifica a maneira como ele se comporta, mostrando um item por vez (card layout)
      
        //CRIANDO AS TELAS
        
        //poderia utilizar uma nova classe apenas para a TelaMercado
        //definindo o layout da tela inicial
        //essa "tela" é apenas uma imagem de fundo
        PainelFundo telaMercado = new PainelFundo("img/mercado.png"); //define a tela de fundo
        telaMercado.setLayout(null);
        
        //criando objetos das classes de cada tela do layout
        //tela frutas
        telaHortifruti = new TelaHortifruti();
        
        //tela verduras
        telaCarnes = new TelaCarnes();
        
        //tela frios
        telaFrios = new TelaFrios();
        
        //tela bebidas
        telaBebidas = new TelaBebidas();
        
        //tela padaria
        telaPadaria = new TelaPadaria();
        
        //tela caixa
        telaCaixa = new TelaCaixa();

        //adicionando ao painel (card layout)
        //cada nome é utilizado para puxar as telas no futuro
        painelPrincipal.add(telaMercado, "MERCADO");
        painelPrincipal.add(telaHortifruti, "HORTIFRUTI");
        painelPrincipal.add(telaCarnes, "CARNES");
        painelPrincipal.add(telaFrios, "FRIOS");
        painelPrincipal.add(telaBebidas, "BEBIDAS");
        painelPrincipal.add(telaPadaria, "PADARIA");
        painelPrincipal.add(telaCaixa, "CAIXA");

        
        //define o painel principal (o baralho) como conteúdo da janela
        setContentPane(painelPrincipal);
        
        menus();    
        
        setLocationRelativeTo(null); //centraliza
        setVisible(true); //deixa visível
    }
    
    
    
    //SUBMENUS dentro da barra de navegação
    private void menus() {
        
        //menu principal
//        jMenuBar = new JMenuBar();
//        jMenuBar.setBounds(0, 0, 960, 25); //tamanho x da janela
//        add(jMenuBar); //o método add() espera receber um componente (como um botão, um painel ou um rótulo)


        
        ////BARRA DE NAVEGAÇÃO
        jMenuBar = new JMenuBar(); //o menu se adequa automaticamente ao tamanho da tela
        setJMenuBar(jMenuBar); //o método add() espera receber um componente (como um botão, um painel ou um rótulo)

        
        //inicio
        inicio = new JMenuItem("Início"); 
        inicio.addActionListener(this); //adicionando um evento ao clicar (chamando a janela)
        jMenuBar.add(inicio);
        
        
        //GELADEIRA
        geladeira = new JMenu("Geladeira"); //adicionando submenu de hortifruti
        jMenuBar.add(geladeira);

        //opções dentro de geladeira
        frios = new JMenuItem("Frios"); //adicionando submenu de frios
        frios.addActionListener(this); //adicionando um evento ao clicar em frios
        geladeira.add(frios);
        
        carnes = new JMenuItem("Carnes"); 
        carnes.addActionListener(this); //adicionando um evento ao clicar (chamando a janela)
        geladeira.add(carnes);
        
        
        
        //HORTIFRUTI
        hortifruti = new JMenuItem("Hortifruti"); 
        hortifruti.addActionListener(this); //adicionando um evento ao clicar (chamando a janela)
        jMenuBar.add(hortifruti);
        
        
        
        
        //BEBIDAS
        bebidas = new JMenuItem("Bebidas"); //adicionando submenu de bebidas
        bebidas.addActionListener(this);
        jMenuBar.add(bebidas);
        
        
        
        
        //PADARIA
        padaria = new JMenuItem("Padaria"); //adicionando submenu de padaria
        padaria.addActionListener(this);
        jMenuBar.add(padaria);
        
        
        
        
        //CAIXA
        caixa = new JMenuItem("Caixa");
        caixa.addActionListener(this);
        jMenuBar.add(caixa);
    }
    
    
     @Override
    public void actionPerformed(ActionEvent ae){
        //ao clicar no menu, verifica o nome que foi clicado e redireciona o painel a ser mostrado
        if(ae.getActionCommand().equals("Padaria")){
            cardLayout.show(painelPrincipal, "PADARIA");
        }else if(ae.getActionCommand().equals("Frios")){
            cardLayout.show(painelPrincipal, "FRIOS");
        }else if(ae.getActionCommand().equals("Início")){
            cardLayout.show(painelPrincipal, "MERCADO");
        }else if(ae.getActionCommand().equals("Hortifruti")){
            cardLayout.show(painelPrincipal, "HORTIFRUTI");
        }else if(ae.getActionCommand().equals("Carnes")){
            cardLayout.show(painelPrincipal, "CARNES");
        }else if(ae.getActionCommand().equals("Bebidas")){
            cardLayout.show(painelPrincipal, "BEBIDAS");
        }else if(ae.getActionCommand().equals("Caixa")){
            if(telaCaixa instanceof TelaCaixa){ //se o objeto telaCaixa herda de TelaCaixa, então...
                ((TelaCaixa)telaCaixa).atualizarLista(); //chama o método de atualização (que só existe nessa classe)
            }
            cardLayout.show(painelPrincipal, "CAIXA");
        }
    }
}