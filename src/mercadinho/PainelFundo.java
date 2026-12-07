package mercadinho;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.*;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.net.URL;

//criando a imagem de fundo - classe de painel
public class PainelFundo extends JPanel{
    //estático, para passar o mesmo objeto para todas as classes, as não final, pois o carrinho é mutável
    private static Carrinho carrinho = new Carrinho(); //o objeto de carrinho é criado aqui pois todas as telas herdam de PainelFundo
    private Image imagemFundo;

    public PainelFundo(String caminhoImagem) { //pega o caminho passado ao criar o objeto
        try { //tenta executar esse trecho de código
            //garante que a imagem seja procurada dentro da pasta
            URL url = getClass().getResource(caminhoImagem); //lê o arquivo de imagem
            if (url != null) { //se a url não é nula, define a imagem de fundo a partir dela
                this.imagemFundo = ImageIO.read(url);
            }else{
                System.err.println("Imagem não encontrada em " + caminhoImagem);
            }
            //caso não, faça isso
        }catch(IOException e) { //objeto de erro
            e.printStackTrace(); //mostra o erro no console
        }
    }
    
    //retorna o carrinho
    public Carrinho getCarrinho(){
        return carrinho;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); //limpa o painel antes de desenhar
        if (imagemFundo != null) { //se a imagem de fundo não é nula
            //desenha a imagem de forma que preencha todo o painel
            g.drawImage(imagemFundo, 0, 0, this.getWidth(), this.getHeight(), this);
        }
    }
}
