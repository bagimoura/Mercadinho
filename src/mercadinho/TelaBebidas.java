package mercadinho;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class TelaBebidas extends PainelFundo implements ActionListener{
    private JButton jButtonAdicionar;
    
    public TelaBebidas() {
        super("img/prateleira.png"); //envia a imagem para a superclasse
        this.setLayout(null);
        adicionarProdutos(); //adiciona as bebidas
    }
    
    private void adicionarProdutos() {
        //ADICIONANDO SPRITES     
            
        //pega a url do produtos a serem adicionados
        URL urlVinho = getClass().getResource("img/vinho.png"); 
        URL urlCerveja = getClass().getResource("img/cerveja.png"); 
        URL urlRefri = getClass().getResource("img/refri.png"); 
        URL urlSuco = getClass().getResource("img/suco.png"); 

        //verifica se a url é diferente de nula
        if(urlVinho != null){
            
            //cria as imagens
            ImageIcon vinho = new ImageIcon(urlVinho); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = vinho.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon vinhoFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelVinho = new JLabel(); //cria uma label
            labelVinho.setIcon(vinhoFinal); //coloca a imagem na label 
            labelVinho.setBounds(300, 35, 150, 150); //define o tamanho da label
            this.add(labelVinho); //adiciona sobrepondo-se ao painel de fundo
        }
        
        //adicionar ao carrinho de compras
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Vinho - R$50,00");
        jButtonAdicionar.setBounds(300, 180, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        
        //verifica se a url é diferente de nula
        if(urlCerveja != null){
            
            //cria as imagens
            ImageIcon cerveja = new ImageIcon(urlCerveja); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = cerveja.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon cervejaFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelCerveja = new JLabel(); //cria uma label
            labelCerveja.setIcon(cervejaFinal); //coloca a imagem na label 
            labelCerveja.setBounds(550, 35, 150, 150); //define o tamanho da label
            this.add(labelCerveja); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Cerveja - R$5,90");
        jButtonAdicionar.setBounds(550, 180, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlRefri != null){
            
            //cria as imagens
            ImageIcon refri = new ImageIcon(urlRefri); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = refri.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon refriFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelRefri = new JLabel(); //cria uma label
            labelRefri.setIcon(refriFinal); //coloca a imagem na label 
            labelRefri.setBounds(150, 215, 150, 150); //define o tamanho da label
            this.add(labelRefri); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Refri - R$3,99");
        jButtonAdicionar.setBounds(145, 360, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
        
        
        //verifica se a url é diferente de nula
        if(urlSuco != null){
            
            //cria as imagens
            ImageIcon suco = new ImageIcon(urlSuco); 
            
            //redimensiona e cria novos objetos das imagens
            Image imagemRedimensionada = suco.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH); 
            ImageIcon sucoFinal = new ImageIcon(imagemRedimensionada);

            JLabel labelSuco = new JLabel(); //cria uma label
            labelSuco.setIcon(sucoFinal); //coloca a imagem na label 
            labelSuco.setBounds(700, 200, 150, 150); //define o tamanho da label
            this.add(labelSuco); //adiciona sobrepondo-se ao painel de fundo
        }
        
        jButtonAdicionar = new JButton(); //cria o botão
        jButtonAdicionar.setText("Suco - R$2,70");
        jButtonAdicionar.setBounds(685, 360, 150, 30);
        jButtonAdicionar.addActionListener(this); //adiciona evento ao clicar
        add(jButtonAdicionar);
    }
    
    
    
    @Override
    public void actionPerformed(ActionEvent ae) {
         //adiciona os produtos ao carrinho (strings)
        if(ae.getActionCommand().equals("Vinho - R$50,00")){
            getCarrinho().adicionarCarrinho("vinho");
        }else if(ae.getActionCommand().equals("Cerveja - R$5,90")){
            getCarrinho().adicionarCarrinho("cerveja");
        }else if(ae.getActionCommand().equals("Refri - R$3,99")){
            getCarrinho().adicionarCarrinho("refri");
        }else if(ae.getActionCommand().equals("Suco - R$2,70")){
            getCarrinho().adicionarCarrinho("suco");
        }
    }
}
