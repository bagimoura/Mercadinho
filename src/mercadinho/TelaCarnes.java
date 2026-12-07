package mercadinho;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class TelaCarnes extends PainelFundo implements ActionListener{
    private JButton jButtonAdicionar;
    
    public TelaCarnes() {
        super("img/geladeira.png"); //envia a imagem para a superclasse
        this.setLayout(null);
        adicionarProdutos(); //adiciona as carnes
    }
    
    private void adicionarProdutos() {
        //ADICIONANDO SPRITES     
            
        //pega a url do produtos a serem adicionados
        URL urlLinguica = getClass().getResource("img/linguica.png"); 
        URL urlBacon = getClass().getResource("img/bacon.png"); 
        URL urlSalmao = getClass().getResource("img/salmao.png"); 
        URL urlFrango = getClass().getResource("img/frango.png"); 

        //verifica se a url é diferente de nula
        if(urlLinguica != null){
            
            //cria as imagens
            ImageIcon linguica = new ImageIcon(urlLinguica); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = linguica.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon linguicaFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelLinguica = new JLabel(); //cria uma label
            labelLinguica.setIcon(linguicaFinal); //coloca a imagem na label 
            labelLinguica.setBounds(300, 35, 150, 150); //define o tamanho da label
            this.add(labelLinguica); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Linguiça - R$10,00");
        jButtonAdicionar.setBounds(300, 180, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlBacon != null){
            
            //cria as imagens
            ImageIcon bacon = new ImageIcon(urlBacon); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = bacon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon baconFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelBacon = new JLabel(); //cria uma label
            labelBacon.setIcon(baconFinal); //coloca a imagem na label 
            labelBacon.setBounds(550, 35, 150, 150); //define o tamanho da label
            this.add(labelBacon); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Bacon - R$13,99");
        jButtonAdicionar.setBounds(550, 180, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlSalmao != null){
            
            //cria as imagens
            ImageIcon salmao = new ImageIcon(urlSalmao); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = salmao.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon salmaoFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelSalmao = new JLabel(); //cria uma label
            labelSalmao.setIcon(salmaoFinal); //coloca a imagem na label 
            labelSalmao.setBounds(150, 215, 150, 150); //define o tamanho da label
            this.add(labelSalmao); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Salmão - R$60,00");
        jButtonAdicionar.setBounds(145, 360, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlFrango != null){
            
            //cria as imagens
            ImageIcon frango = new ImageIcon(urlFrango);
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = frango.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon frangoFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelFrango = new JLabel(); //cria uma label
            labelFrango.setIcon(frangoFinal); //coloca a imagem na label 
            labelFrango.setBounds(650, 235, 150, 150); //define o tamanho da label
            this.add(labelFrango); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Frango - R$11,50");
        jButtonAdicionar.setBounds(685, 360, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
    }
    
     @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getActionCommand().equals("Linguiça - R$10,00")){
            getCarrinho().adicionarCarrinho("linguica");
        }else if(ae.getActionCommand().equals("Bacon - R$13,99")){
            getCarrinho().adicionarCarrinho("bacon");
        }else if(ae.getActionCommand().equals("Salmão - R$60,00")){
            getCarrinho().adicionarCarrinho("salmao");
        }else if(ae.getActionCommand().equals("Frango - R$11,50")){
            getCarrinho().adicionarCarrinho("frango");
        }
    }
}
