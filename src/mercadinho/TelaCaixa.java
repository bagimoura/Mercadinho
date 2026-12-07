package mercadinho;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;

public class TelaCaixa extends PainelFundo implements ActionListener{
    private JList mostrarLista; //lista em si
    private DefaultListModel<String> modeloLista; //organizador da lista
    private JLabel labelTotal;
    private JButton jButtonRemover;
    private JButton jButtonEsvaziar;
    
    public TelaCaixa() {
        super("img/computador.png"); //envia a imagem para a superclasse
        this.setLayout(null);
        mostrarCarrinho();
    }
    
    private void mostrarCarrinho(){
        modeloLista = new DefaultListModel<>();//inicializa o organizador
        mostrarLista = new JList<>(modeloLista); //inializa a parte visual com base no organizador
        
        //células são alinhadas verticalmente, até um limite, no qual são criadas outras colunas
        mostrarLista.setLayoutOrientation(JList.VERTICAL_WRAP); //define o layout dos elementos
        mostrarLista.setVisibleRowCount(15); //na vertical, define a quantidade de linhas até quebrar em novas colunas
        mostrarLista.setOpaque(false); //deixa o fundo transparente
        mostrarLista.setBackground(new Color(0,0,0,0));
        
        mostrarLista.setBounds(120, 75, 600, 400); 
        this.add(mostrarLista);
        
        //mostrar total
        labelTotal = new JLabel();
        labelTotal.setBounds(720, 150, 600, 400); 
        labelTotal.setText("Total: R$0,00");
        this.add(labelTotal);
        
        //botão de remover
        jButtonRemover = new JButton();
        jButtonRemover.setText("Remover itens");
        jButtonRemover.setBounds(700, 300, 125, 30);
        jButtonRemover.addActionListener(this);
        add(jButtonRemover);
        
        //botão de esvaziar
        jButtonEsvaziar = new JButton();
        jButtonEsvaziar.setText("Limpar");
        jButtonEsvaziar.setBounds(700, 265, 125, 30);
        jButtonEsvaziar.addActionListener(this);
        add(jButtonEsvaziar);
    }
    
    
    public void atualizarLista() {
        //esse método é chamado ao clicar na tela de caixa, atualizando a label toda vez que entra nessa tela
        //caso fosse apenas no contrutor, a lista seria criada apenas quando inicializa o programa
        //portanto, existe um método específico para atualizar
        
        //mostrarLista.setText(getCarrinho().getLista()); //atualiza a tela
        
        modeloLista.clear(); //limpa o layout anterior
        ArrayList<String> itens = getCarrinho().getLista(); //puxa os dados adicionados ao carrinho
        
        
        //adiciona cada item no organizador
        for(String item : itens){ //para cada item em itens(array de strings), ele adiciona visualmente ao modeloLista
            modeloLista.addElement(item);
        }
    
        //String.format substitui o ponto dos centavos por vírgula
        labelTotal.setText(String.format("Total: %.2f", getCarrinho().getTotal())); //define o texto da labelTotal puxando o método que calcula o total
        
        //redesenha
        this.revalidate();
        this.repaint();
    }
    
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        
        if(ae.getActionCommand().equals("Remover itens")){
            
            //faz uma lista com os itens selecionados
            List<String> itensSelecionados = mostrarLista.getSelectedValuesList(); //faz uma lista com os valores clicados
            
            if(itensSelecionados != null){ //se a lista for diferente de nula
                for(String item : itensSelecionados){ //para cada item dos que foram selecionados:
                    modeloLista.removeElement(item); //remove visualmente da lista
                    getCarrinho().removerCarrinho(item); //remove logicamente da lista
                }
                
                atualizarLista(); //recalcula o total e a interface gráfica após remover
            }  
        }else if(ae.getActionCommand().equals("Limpar")){
            modeloLista.clear(); //limpa a lista visualmente
            getCarrinho().esvaziarCarrinho(); //limpa a lista logicamente
            atualizarLista(); //recalcula o total e a interface gráfica após esvaziar
        }
    }
}
