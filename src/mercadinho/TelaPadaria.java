package mercadinho;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class TelaPadaria extends PainelFundo implements ActionListener{
    private JButton jButtonAdicionar;
    
    public TelaPadaria() {
        super("img/prateleira.png");
        this.setLayout(null);
        adicionarProdutos(); //adiciona os itens da padaria
    }
    
    private void adicionarProdutos() {
        //ADICIONANDO SPRITES
        
        //o código add(pao) falha porque o método add() espera receber um componente
        //setBounds também não funciona para ImageIcon
        //o ImageIcon é apenas um objeto de dados (ele guarda os pixels da imagem), não é um componente visual que pode "viver" sozinho na tela
//        pao = new ImageIcon();
//        add(pao);       

    
        //não é mais preciso verificar o painel, já que estão em classes separadas
        //if(painel == telaPadaria){}
            
        URL urlPao = getClass().getResource("img/pao.png");
        URL urlPretzel = getClass().getResource("img/pretzel.png");
        URL urlMacaron = getClass().getResource("img/macaron.png");
        URL urlCroissant = getClass().getResource("img/croissant.png");

        if(urlPao != null){
            
            //cria as imagens
            ImageIcon pao = new ImageIcon(urlPao); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = pao.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon paoFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelPao = new JLabel(); //cria uma label
            labelPao.setIcon(paoFinal); //coloca a imagem na label 
            labelPao.setBounds(250, 70, 150, 150); //define o tamanho da label
            this.add(labelPao); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Pacote de pão de forma - R$7,98");
        jButtonAdicionar.setBounds(200, 180, 250, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        if(urlPretzel != null){
            
            //cria as imagens
            ImageIcon pretzel = new ImageIcon(urlPretzel); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = pretzel.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon pretzelFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelPretzel = new JLabel(); //cria uma label
            labelPretzel.setIcon(pretzelFinal); //coloca a imagem na label 
            labelPretzel.setBounds(600, 40, 150, 150); //define o tamanho da label
            this.add(labelPretzel); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Pretzel - R$10,50");
        jButtonAdicionar.setBounds(600, 180, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        if(urlMacaron != null){
            
            //cria as imagens
            ImageIcon macaron = new ImageIcon(urlMacaron); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = macaron.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon macaronFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelMacaron = new JLabel(); //cria uma label
            labelMacaron.setIcon(macaronFinal); //coloca a imagem na label 
            labelMacaron.setBounds(150, 220, 150, 150); //define o tamanho da label
            this.add(labelMacaron); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Macaron - R$7,50");
        jButtonAdicionar.setBounds(145, 360, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        if(urlCroissant != null){
            
            //cria as imagens
            ImageIcon croissant = new ImageIcon(urlCroissant); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = croissant.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon croissantFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelCroissant = new JLabel(); //cria uma label
            labelCroissant.setIcon(croissantFinal); //coloca a imagem na label 
            labelCroissant.setBounds(700, 220, 150, 150); //define o tamanho da label
            this.add(labelCroissant); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Croissant - R$3,50");
        jButtonAdicionar.setBounds(685, 360, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getActionCommand().equals("Pacote de pão de forma - R$7,98")){
            getCarrinho().adicionarCarrinho("pao");
        }else if(ae.getActionCommand().equals("Pretzel - R$10,50")){
            getCarrinho().adicionarCarrinho("pretzel");
        }else if(ae.getActionCommand().equals("Macaron - R$7,50")){
            getCarrinho().adicionarCarrinho("macaron");
        }else if(ae.getActionCommand().equals("Croissant - R$3,50")){
            getCarrinho().adicionarCarrinho("croissant");
        }
    }
}
