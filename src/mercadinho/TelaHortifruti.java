package mercadinho;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class TelaHortifruti extends PainelFundo implements ActionListener{
    private JButton jButtonAdicionar;
    
    public TelaHortifruti() {
        super("img/prateleira.png"); //envia a imagem para a superclasse
        this.setLayout(null);
        adicionarProdutos(); //adiciona as carnes
    }
    
    private void adicionarProdutos() {
        //ADICIONANDO SPRITES     
            
        //pega a url do produtos a serem adicionados
        URL urlAbacaxi = getClass().getResource("img/abacaxi.png"); 
        URL urlUva = getClass().getResource("img/uva.png"); 
        URL urlMorango = getClass().getResource("img/morango.png"); 
        URL urlTomate = getClass().getResource("img/tomate.png"); 
        URL urlCenoura = getClass().getResource("img/cenoura.png"); 

        //verifica se a url é diferente de nula
        if(urlTomate!= null){
            
            //cria as imagens
            ImageIcon tomate = new ImageIcon(urlTomate); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = tomate.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon tomateFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelTomate = new JLabel(); //cria uma label
            labelTomate.setIcon(tomateFinal); //coloca a imagem na label 
            labelTomate.setBounds(250, 70, 150, 150); //define o tamanho da label
            this.add(labelTomate); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Tomate (unidade) - R$1,40");
        jButtonAdicionar.setBounds(210, 180, 200, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlCenoura != null){
            
            //cria as imagens
            ImageIcon cenoura = new ImageIcon(urlCenoura); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = cenoura.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon cenouraFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelCenoura = new JLabel(); //cria uma label
            labelCenoura.setIcon(cenouraFinal); //coloca a imagem na label 
            labelCenoura.setBounds(600, 30, 150, 150); //define o tamanho da label
            this.add(labelCenoura); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Cenoura (unidade) - R$1,50");
        jButtonAdicionar.setBounds(580, 180, 200, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlAbacaxi != null){
            
            //cria as imagens
            ImageIcon abacaxi = new ImageIcon(urlAbacaxi); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = abacaxi.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon abacaxiFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelAbacaxi = new JLabel(); //cria uma label
            labelAbacaxi.setIcon(abacaxiFinal); //coloca a imagem na label 
            labelAbacaxi.setBounds(130, 220, 150, 150); //define o tamanho da label
            this.add(labelAbacaxi); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Abacaxi - R$7,99");
        jButtonAdicionar.setBounds(100, 360, 200, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlUva != null){
            
            //cria as imagens
            ImageIcon uva = new ImageIcon(urlUva);
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = uva.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon uvaFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelUva = new JLabel(); //cria uma label
            labelUva.setIcon(uvaFinal); //coloca a imagem na label 
            labelUva.setBounds(420, 220, 150, 150); //define o tamanho da label
            this.add(labelUva); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Caixa de uvas - R$10,90");
        jButtonAdicionar.setBounds(400, 360, 200, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlMorango != null){
            
            //cria as imagens
            ImageIcon morango = new ImageIcon(urlMorango);
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = morango.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon morangoFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelMorango = new JLabel(); //cria uma label
            labelMorango.setIcon(morangoFinal); //coloca a imagem na label 
            labelMorango.setBounds(750, 225, 150, 150); //define o tamanho da label
            this.add(labelMorango); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Caixa de morangos - R$15,00");
        jButtonAdicionar.setBounds(650, 360, 230, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getActionCommand().equals("Tomate (unidade) - R$1,40")){
            getCarrinho().adicionarCarrinho("tomate");
        }else if(ae.getActionCommand().equals("Cenoura (unidade) - R$1,50")){
            getCarrinho().adicionarCarrinho("cenoura");
        }else if(ae.getActionCommand().equals("Caixa de uvas - R$10,90")){
            getCarrinho().adicionarCarrinho("uva");
        }else if(ae.getActionCommand().equals("Caixa de morangos - R$15,00")){
            getCarrinho().adicionarCarrinho("morango");
        }else if(ae.getActionCommand().equals("Abacaxi - R$7,99")){
            getCarrinho().adicionarCarrinho("abacaxi");
        }
    }
}