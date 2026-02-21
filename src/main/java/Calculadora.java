
import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class Calculadora implements ActionListener, WindowListener
{
	Frame ventana = new Frame("Calculadora");
	TextField rslt = new TextField();

	Button btnCE = new Button("CE");
	Button btnDiv = new Button("/");
	Button btnMult = new Button("*");
	Button btnRest = new Button("-");
	Button btn7 = new Button("7");
	Button btn8 = new Button("8");
	Button btn9 = new Button("9");
	Button btnSum = new Button("+");
	Button btn4 = new Button("4");
	Button btn5 = new Button("5");
	Button btn6 = new Button("6");
	Button btn1 = new Button("1");
	Button btn2 = new Button("2");
	Button btn3 = new Button("3");
	Button btnRslt = new Button("=");
	Button btn0 = new Button("0");
	Button btnDec = new Button(".");

	GridBagLayout gridbag = new GridBagLayout();
	GridBagConstraints gbc = new GridBagConstraints();

	double numero1;
	double numero2;
	double numeroRslt;
	int operacion;

	public Calculadora()
	{

		ventana.setLayout(gridbag);
		gbc.fill = GridBagConstraints.BOTH;
		gbc.weightx = 1;
		gbc.weighty = 1;
		gbc.insets = new Insets( 2, 2, 2, 2 );

		// Campo resultado
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 4;
		gridbag.setConstraints(rslt, gbc);
		rslt.setEditable(false);
		rslt.setFont(new Font("Monospaced", 1, 60));

		ventana.add(rslt);

		// Botón borrar
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.gridwidth = 1;
		btnCE.addActionListener(this);
		gridbag.setConstraints(btnCE, gbc);
		ventana.add(btnCE);

		// Botón dividir
		gbc.gridx = 1;
		btnDiv.addActionListener(this);
		gridbag.setConstraints(btnDiv, gbc);
		ventana.add(btnDiv);

		// Botón multiplicar
		gbc.gridx = 2;
		btnMult.addActionListener(this);
		gridbag.setConstraints(btnMult, gbc);
		ventana.add(btnMult);

		// Botón restar
		gbc.gridx = 3;
		gbc.gridwidth = GridBagConstraints.REMAINDER;
		btnRest.addActionListener(this);
		gridbag.setConstraints(btnRest, gbc);
		ventana.add(btnRest);
		gbc.gridwidth = 1;

		// Botón 7
		gbc.gridx = 0;
		gbc.gridy = 2;
		btn7.addActionListener(this);
		gridbag.setConstraints(btn7, gbc);
		ventana.add(btn7);

		// Botón 8
		gbc.gridx = 1;
		btn8.addActionListener(this);
		gridbag.setConstraints(btn8, gbc);
		ventana.add(btn8);

		// Botón 9
		gbc.gridx = 2;
		btn9.addActionListener(this);
		gridbag.setConstraints(btn9, gbc);
		ventana.add(btn9);

		// Botón sumar
		gbc.gridx = 3;
		gbc.gridwidth = GridBagConstraints.REMAINDER;
		gbc.gridheight = 2;
		btnSum.addActionListener(this);
		gridbag.setConstraints(btnSum, gbc);
		ventana.add(btnSum);
		gbc.gridwidth = 1;
		gbc.gridheight = 1;

		// Botón 4
		gbc.gridx = 0;
		gbc.gridy = 3;
		btn4.addActionListener(this);
		gridbag.setConstraints(btn4, gbc);
		ventana.add(btn4);

		// Botón 5
		gbc.gridx = 1;
		btn5.addActionListener(this);
		gridbag.setConstraints(btn5, gbc);
		ventana.add(btn5);

		// Botón 6
		gbc.gridx = 2;
		btn6.addActionListener(this);
		gridbag.setConstraints(btn6, gbc);
		ventana.add(btn6);

		// Botón 1
		gbc.gridx = 0;
		gbc.gridy = 4;
		btn1.addActionListener(this);
		gridbag.setConstraints(btn1, gbc);
		ventana.add(btn1);

		// Botón 2
		gbc.gridx = 1;
		btn2.addActionListener(this);
		gridbag.setConstraints(btn2, gbc);
		ventana.add(btn2);

		// Botón 3
		gbc.gridx = 2;
		btn3.addActionListener(this);
		gridbag.setConstraints(btn3, gbc);
		ventana.add(btn3);

		// Botón igual
		gbc.gridx = 3;
		gbc.gridwidth = GridBagConstraints.REMAINDER;
		gbc.gridheight = 2;
		btnRslt.addActionListener(this);
		gridbag.setConstraints(btnRslt, gbc);
		ventana.add(btnRslt);
		gbc.gridwidth = 1;
		gbc.gridheight = 1;

		// Botón 0
		gbc.gridx = 0;
		gbc.gridy = 5;
		gbc.gridwidth = 2;
		btn0.addActionListener(this);
		gridbag.setConstraints(btn0, gbc);
		ventana.add(btn0);
		gbc.gridwidth = 1;

		// Botón decimal
		gbc.gridx = 2;
		btnDec.addActionListener(this);
		gridbag.setConstraints(btnDec, gbc);
		ventana.add(btnDec);

		ventana.setSize(400, 370);
		ventana.setBackground(new Color(240, 23, 80));
		ventana.setResizable(false);
		ventana.addWindowListener(this);
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(true);
	}

	public static void main(String[] args)
	{
		new Calculadora();

	}

	@Override
	public void windowOpened(WindowEvent e)
	{
	}

	@Override
	public void windowClosing(WindowEvent e)
	{
		System.exit(0);

	}

	@Override
	public void windowClosed(WindowEvent e)
	{
	}

	@Override
	public void windowIconified(WindowEvent e)
	{
	}

	@Override
	public void windowDeiconified(WindowEvent e)
	{
	}

	@Override
	public void windowActivated(WindowEvent e)
	{
	}

	@Override
	public void windowDeactivated(WindowEvent e)
	{
	}

	@Override
	public void actionPerformed(ActionEvent evento)
	{

		if (evento.getSource().equals(btn1))
		{
			rslt.setText(rslt.getText() + "1");
		}

		else if (evento.getSource().equals(btn2))
		{
			rslt.setText(rslt.getText() + "2");
		}

		else if (evento.getSource().equals(btn3))
		{
			rslt.setText(rslt.getText() + "3");
		}

		else if (evento.getSource().equals(btn4))
		{
			rslt.setText(rslt.getText() + "4");
		}

		else if (evento.getSource().equals(btn5))
		{
			rslt.setText(rslt.getText() + "5");
		}

		else if (evento.getSource().equals(btn6))
		{
			rslt.setText(rslt.getText() + "6");
		}

		else if (evento.getSource().equals(btn7))
		{
			rslt.setText(rslt.getText() + "7");
		}

		else if (evento.getSource().equals(btn8))
		{
			rslt.setText(rslt.getText() + "8");
		}

		else if (evento.getSource().equals(btn9))
		{
			rslt.setText(rslt.getText() + "9");
		}

		else if (evento.getSource().equals(btn0))
		{
			rslt.setText(rslt.getText() + "0");
		}

		else if (evento.getSource().equals(btnDec))
		{
			if (!rslt.getText().contains("."))
			{
				rslt.setText(rslt.getText() + ".");
			}
		}

		else if (evento.getSource().equals(btnSum))
		{
			if (!rslt.getText().isEmpty())
			{
				numero1 = Double.parseDouble(rslt.getText());
				operacion = 1;
				rslt.setText("");
			}
		}

		else if (evento.getSource().equals(btnRest))
		{
			if (!rslt.getText().isEmpty())
			{
				numero1 = Double.parseDouble(rslt.getText());
				operacion = 2;
				rslt.setText("");
				// restar();
				// rslt.setText(restar(numero1, numero2));
			}
		}

		else if (evento.getSource().equals(btnDiv))
		{
			if (!rslt.getText().isEmpty())
			{
				numero1 = Double.parseDouble(rslt.getText());
				operacion = 3;
				rslt.setText("");
				// dividir();
				// rslt.setText(dividir(numero1, numero2));
			}
		}

		else if (evento.getSource().equals(btnMult))
		{
			if (!rslt.getText().isEmpty())
			{
				numero1 = Double.parseDouble(rslt.getText());
				operacion = 4;
				rslt.setText("");
				// multiplicar();
				// rslt.setText(multiplicar(numero1, numero2));
			}
		}

		else if (evento.getSource().equals(btnCE))
		{
			rslt.setText("");
			numeroRslt = 0;
		}

		else if (evento.getSource().equals(btnRslt))
		{
			if (!rslt.getText().isEmpty())
			{
				numero2 = Double.parseDouble(rslt.getText());
				switch (operacion)
				{
				case 1:
					numeroRslt = numero1 + numero2;
					break;
				case 2:
					numeroRslt = numero1 - numero2;
					break;
				case 3:
					if (numero2!=0) {
					numeroRslt = numero1 / numero2;
					}
					break;
				case 4:
					numeroRslt = numero1 * numero2;
					break;
				}
				rslt.setText(numeroRslt + "");
			}
	}
		System.out.println(numero1);
		System.out.println(numero2);
		System.out.println(numeroRslt);
	}

}
