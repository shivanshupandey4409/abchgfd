package bank.management;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
public class SignupTwo extends JFrame implements ActionListener{
   
long random;
    JTextField nameTextField,fnameTextField,emailTextField,addressTextField, pincodeTextField,cityTextField,stateTextField;
    JButton next;
    JRadioButton male,female, other, married,unmarried; 
    JDateChooser datechooser;
    SignupTwo(){
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
        setLayout(null);
        setTitle("New Account Application form-Page 2");
        
        
        JLabel additionalDetails=new JLabel("Page-2 Additional Details");
        additionalDetails.setFont( new Font("Railway",Font.BOLD,22));
        additionalDetails.setBounds(290,80,400,30);
        add(additionalDetails);
        //filler
        JLabel name=new JLabel("Religion:");
        name.setFont( new Font("Railway",Font.BOLD,20));
        name.setBounds(100,140,100,30);
        add(name);
         String varReligion={"Hindu","Muslim","Sikh","Chrisitan","Other"};
        JComboxBox religion=new JComboxBox(varReligion);
        religion.setBounds(300,140,400,30);
        add(religion);

       


        JLabel fname=new JLabel("Category:");
        fname.setFont( new Font("Railway",Font.BOLD,20));
        fname.setBounds(100,190,200,30);
        add(fname);

        String valCategory={"General","OBC","Sc","ST","others"},
        JComboxBox Category=new JComboxBox(valCategory);
        Category.setBounds(300,190,400,30);
        add(Category);

          fnameTextField=new JTextField();
        fnameTextField.setFont( new Font("Railway",Font.BOLD,14));
        fnameTextField.setBounds(300,190,400,30);
        add(fnameTextField);


        JLabel dob=new JLabel("Income:");
        dob.setFont( new Font("Railway",Font.BOLD,20));
        dob.setBounds(100,240,200,30);
        add(dob);

        datechooser=new JDateChooser();
        datechooser.setBounds(300,240,400,30);
        datechooser.setForeground(Color.BLACK);
        add(datechooser);

        JLabel gender=new JLabel("Eaducational:");
        gender.setFont( new Font("Railway",Font.BOLD,20));
        gender.setBounds(100,290,200,30);
        add(gender);

         male=new JRadioButton("MALE");
        male.setBounds(300,290,60,30);
        male.setBackground(Color.WHITE);
        add(male);

         female=new JRadioButton("FEMALE");
        female.setBounds(450,290,120,30);
        female.setBackground(Color.WHITE);
        add(female);

        ButtonGroup gendergroup=new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);

        JLabel email=new JLabel("Qualification:");
        email.setFont( new Font("Railway",Font.BOLD,20));
        email.setBounds(100,340,200,30);
        add(email);

         emailTextField=new JTextField();
        emailTextField.setFont( new Font("Railway",Font.BOLD,14));
        emailTextField.setBounds(300,340,400,30);
        add(emailTextField);


        JLabel marital=new JLabel("Occupiation:");
        marital.setFont( new Font("Railway",Font.BOLD,20));
        marital.setBounds(100,390,200,30);
        add(marital);

         married=new JRadioButton("MARRIED");
        married.setBounds(300,390,60,30);
        married.setBackground(Color.WHITE);
        add(married);

         unmarried=new JRadioButton("Unmarried");
        unmarried.setBounds(450,390,100,30);
        unmarried.setBackground(Color.WHITE);
        add(unmarried);
         other=new JRadioButton("other");
        other.setBounds(630,390,120,30);
        other.setBackground(Color.WHITE);
        add(other);
        
        ButtonGroup marialgroup=new ButtonGroup();
        marialgroup.add(married);
        marialgroup.add(unmarried);
        marialgroup.add(other);



        JLabel address=new JLabel("Pan Number:");
        address.setFont( new Font("Railway",Font.BOLD,20));
        address.setBounds(100,440,200,30);
        add(address);

        addressTextField=new JTextField();
        addressTextField.setFont( new Font("Railway",Font.BOLD,14));
        addressTextField.setBounds(300,440,400,30);
        add(addressTextField);


        JLabel city=new JLabel("Adhar Number:");
        city.setFont( new Font("Railway",Font.BOLD,20));
        city.setBounds(100,490,200,30);
        add(city);

         cityTextField=new JTextField();
        cityTextField.setFont( new Font("Railway",Font.BOLD,14));
        cityTextField.setBounds(300,490,400,30);
        add(cityTextField);


        JLabel state=new JLabel("Senior Citizen:");
        state.setFont( new Font("Railway",Font.BOLD,20));
        state.setBounds(100,540,200,30);
        add(state);

         stateTextField=new JTextField();
        stateTextField.setFont( new Font("Railway",Font.BOLD,14));
        stateTextField.setBounds(300,540,400,30);
        add(stateTextField);


        JLabel pincode=new JLabel("Exixting Account:");
        pincode.setFont( new Font("Railway",Font.BOLD,20));
        pincode.setBounds(100,590,200,30);
        add(pincode);

         pincodeTextField=new JTextField();
        pincodeTextField.setFont( new Font("Railway",Font.BOLD,14));
        pincodeTextField.setBounds(300,590,400,30);
        add(pincodeTextField);

         next=new JButton("NEXT");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Railway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);

    
        getContentPane().setBackground(Color.WHITE);

    }
    public void actionPerformed(ActionEvent ae){
        String formno=""+random;
        String name=nameTextField.getText();
        String fname=fnameTextField.getText();
        String dob=((JTextField)datechooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(male.isSelected()){
            gender="male";
        }
        else if(female.isSelected()){
            gender="female";
        }
        String email=emailTextField.getText();
        String marital=null;
        if(married.isSelected()){
            marital="married";
        }
        else if(unmarried.isSelected()){
            marital="unmarried";
        }
        else if(other.isSelected()){
            marital="other";
        }
        String address=addressTextField.getText();
        String city=cityTextField.getText();
        String state=stateTextField.getText();
        String pin=pincodeTextField.getText();
    try{
        if(name.equals("")){
            JOptionPane.showMessageDialog(null,"name is required");
        }
        else{
            Conn c=new Conn();
            String query="insert into signup values('"+name+"','"+fname+"','"+dob+"','"+email+"','"+gender+"','"+marital+"','"+address+"','"+city+"','"+state+"','"+pin+"')";
            c.s.executeUpdate(query);
 
        }
        if(fname.equals("")){
            JOptionPane.showMessageDialog(null," father name is required");
        }
         if(dob.equals("")){
            JOptionPane.showMessageDialog(null," dob is required");
        }
        

    } catch(Exception e){
        System.out.println(e);
    }
    
    
    }
    public static void main(String[] args) {
        new Signupone();
    }
    
}

