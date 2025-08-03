import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class frontEnd extends JFrame implements ActionListener{
    
    JPanel[] arr;

    Integer i=0;
    
    constants decor=new constants();

    JPanel list;
    
    public frontEnd()
    {
        super("To do List");

        setSize(decor.FRAME_SIZE.width,decor.FRAME_SIZE.height);

        setLocationRelativeTo(null);

        setLayout(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        arr=new JPanel[100];

        components();

        setVisible(true);
    }

    public void components()
    {
        JLabel title=new JLabel("To Do List");
        title.setFont(decor.TITLE_FONT);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBounds(0,2,decor.FRAME_SIZE.width,title.getPreferredSize().height);

        list=new JPanel();
        list.setLayout(new BoxLayout(list,BoxLayout.Y_AXIS));
        list.setBounds(3,title.getY()+title.getPreferredSize().height+7,decor.LIST_SIZE.width,decor.LIST_SIZE.height);    

        JScrollPane list0=new JScrollPane(list);
        list0.setBounds(3,title.getY()+title.getPreferredSize().height+7,decor.LIST_SIZE.width,decor.LIST_SIZE.height);
        list0.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));        

        JButton add=new JButton("ADD TASK");
        add.setFont(new Font("Dialog",Font.BOLD,17));
        add.setHorizontalAlignment(SwingConstants.CENTER);
        add.setBounds(0,list0.getY()+decor.LIST_SIZE.height,decor.FRAME_SIZE.width,70);
        add.addActionListener(this);
        
        add(title);
        add(list0);
        add(add);


    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getActionCommand()=="ADD TASK")
        {
            createTask();
        }
        else
        {
            JButton temp=(JButton)e.getSource();
            list.remove(temp.getParent());

            list.repaint();
            list.revalidate();
        }
    }

    public void createTask()
    {
        JPanel listItem=new JPanel();
        listItem.setLayout(null);
        listItem.setPreferredSize(decor.LISTITEM_SIZE);
        listItem.setMaximumSize(decor.LISTITEM_SIZE);
        listItem.setMinimumSize(decor.LISTITEM_SIZE);
        listItem.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));

        JCheckBox cb = new JCheckBox("", false);
        cb.setPreferredSize(new Dimension(cb.getPreferredSize().width,cb.getPreferredSize().height));
        cb.setBounds(10,(decor.LISTITEM_SIZE.height-cb.getPreferredSize().height)/2,cb.getPreferredSize().width,cb.getPreferredSize().height);
        
        JTextArea content=new JTextArea();
        content.setFont(decor.CONTENT_FONT);
        content.setLineWrap(true);
        
        JScrollPane content0 = new JScrollPane(content,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        content0.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
        content0.setBounds(cb.getX()*2+cb.getPreferredSize().width, 0, decor.LISTITEM_SIZE.width*4/5,decor.LISTITEM_SIZE.height );

        JButton remove=new JButton("X");
        remove.setFont(new Font("Dialog",Font.PLAIN,20));
        remove.setPreferredSize(new Dimension(remove.getPreferredSize().width,remove.getPreferredSize().height));
        remove.setBounds(content0.getX()+content0.getSize().width,0,decor.LISTITEM_SIZE.width-content0.getX()-content0.getSize().width,decor.LISTITEM_SIZE.height);
        remove.addActionListener(this);

        listItem.add(cb);
        listItem.add(content0);
        listItem.add(remove);
        
        list.add(listItem);
        list.repaint();
        list.revalidate();
    }
}