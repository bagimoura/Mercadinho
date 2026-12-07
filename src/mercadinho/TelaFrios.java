package mercadinho;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class TelaFrios extends PainelFundo implements ActionListener{
    private JButton jButtonAdicionar;
    
    public TelaFrios() {
        super("img/geladeira.png"); //envia a imagem para a superclasse
        this.setLayout(null);
        adicionarProdutos(); //adiciona as carnes
    }
    
    private void adicionarProdutos() {
        //ADICIONANDO SPRITES     
            
        //pega a url do produtos a serem adicionados
        URL urlBrie = getClass().getResource("img/brie.png"); 
        URL urlGouda = getClass().getResource("img/gouda.png"); 
        URL urlProvolone = getClass().getResource("img/provolone.png"); 
        URL urlGorgonzola = getClass().getResource("img/gorgonzola.png"); 

        //verifica se a url é diferente de nula
        if(urlBrie != null){
            
            //cria as imagens
            ImageIcon brie = new ImageIcon(urlBrie); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = brie.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon brieFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelBrie = new JLabel(); //cria uma label
            labelBrie.setIcon(brieFinal); //coloca a imagem na label 
            labelBrie.setBounds(300, 70, 150, 150); //define o tamanho da label
            this.add(labelBrie); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Queijo Brie rodela 1Kg - R$90,00");
        jButtonAdicionar.setBounds(250, 180, 240, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlGouda != null){
            
            //cria as imagens
            ImageIcon gouda = new ImageIcon(urlGouda); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = gouda.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon goudaFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelGouda = new JLabel(); //cria uma label
            labelGouda.setIcon(goudaFinal); //coloca a imagem na label 
            labelGouda.setBounds(600, 70, 150, 150); //define o tamanho da label
            this.add(labelGouda); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Queijo Gouda rodela 1Kg - R$88,00");
        jButtonAdicionar.setBounds(550, 180, 240, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlProvolone != null){
            
            //cria as imagens
            ImageIcon provolone = new ImageIcon(urlProvolone); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = provolone.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon provoloneFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelProvolone = new JLabel(); //cria uma label
            labelProvolone.setIcon(provoloneFinal); //coloca a imagem na label 
            labelProvolone.setBounds(150, 250, 150, 150); //define o tamanho da label
            this.add(labelProvolone); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Queijo Provolone rodela 1Kg - R$60,00");
        jButtonAdicionar.setBounds(100, 360, 260, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlGorgonzola != null){
            
            //cria as imagens
            ImageIcon gorgonzola = new ImageIcon(urlGorgonzola);
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = gorgonzola.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon gorgonzolaFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelGorgonzola = new JLabel(); //cria uma label
            labelGorgonzola.setIcon(gorgonzolaFinal); //coloca a imagem na label 
            labelGorgonzola.setBounds(600, 230, 150, 150); //define o tamanho da label
            this.add(labelGorgonzola); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Queijo Gorgonzola fatia 200g - R$30,50");
        jButtonAdicionar.setBounds(550, 360, 280, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getActionCommand().equals("Queijo Brie rodela 1Kg - R$90,00")){
            getCarrinho().adicionarCarrinho("brie");
        }else if(ae.getActionCommand().equals("Queijo Gouda rodela 1Kg - R$88,00")){
            getCarrinho().adicionarCarrinho("gouda");
        }else if(ae.getActionCommand().equals("Queijo Provolone rodela 1Kg - R$60,00")){
            getCarrinho().adicionarCarrinho("provolone");
        }else if(ae.getActionCommand().equals("Queijo Gorgonzola fatia 200g - R$30,50")){
            getCarrinho().adicionarCarrinho("gorgonzola");
        }
    }
}
