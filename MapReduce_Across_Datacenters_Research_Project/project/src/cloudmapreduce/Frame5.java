/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cloudmapreduce;

import java.io.*;
import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FSDataInputStream;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

/**
 *
 * @author etpl22
 */
public class Frame5 extends javax.swing.JFrame {

	/**
	 * Creates new form start
	 */
	File input = Preprocessing3.preprocessedInput;
	FileSystem fs;

	public Frame5() {
		initComponents();
		Configuration conf = new Configuration();
		try {
			fs = FileSystem.get(conf);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@SuppressWarnings("unchecked")
	// <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
	private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Redundant Data Removal");

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.setLayout(null);

        jSeparator1.setBackground(new java.awt.Color(153, 153, 153));
        jSeparator1.setOpaque(true);
        jPanel1.add(jSeparator1);
        jSeparator1.setBounds(0, 0, 690, 10);

        jSeparator2.setBackground(new java.awt.Color(153, 153, 153));
        jSeparator2.setOpaque(true);
        jPanel1.add(jSeparator2);
        jSeparator2.setBounds(0, 50, 690, 10);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("MapReduce Across Datacenters");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(10, 20, 660, 20);

        jSeparator3.setBackground(new java.awt.Color(153, 153, 153));
        jSeparator3.setOpaque(true);
        jPanel1.add(jSeparator3);
        jSeparator3.setBounds(0, 360, 690, 10);

        jSeparator4.setBackground(new java.awt.Color(153, 153, 153));
        jSeparator4.setOpaque(true);
        jPanel1.add(jSeparator4);
        jSeparator4.setBounds(0, 420, 690, 10);

        jButton1.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jButton1.setText("Split Data");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(10, 380, 190, 27);

        jButton2.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jButton2.setText("Proceed");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(550, 380, 120, 27);

        jButton3.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        jButton3.setText("View SplitFile");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3);
        jButton3.setBounds(270, 380, 180, 27);

        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane2.setViewportView(jTextArea2);

        jPanel1.add(jScrollPane2);
        jScrollPane2.setBounds(10, 70, 330, 280);

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(350, 70, 320, 280);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 682, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 430, Short.MAX_VALUE)
        );

        pack();
	}// </editor-fold>//GEN-END:initComponents

	static void printAndExit(String str) {
		System.err.println(str);
		System.exit(1);
	}

	private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

		try {
			
			Path inFile = new Path("/hadoop/mapred/system/workLoadFile.txt");
			if (!fs.exists(inFile))
				printAndExit("Input file not found");
			if (!fs.isFile(inFile))
				printAndExit("Input should be a file");
			FSDataInputStream in = fs.open(inFile);	
			double fileLength = input.length();
			double splitLength = fileLength / 2;
			double rem = fileLength % 2;
			int i = 0;
			double len = 0;
		       try {
		         int bytesRead = in.read();
		         while (bytesRead  != -1) {
		        	 FSDataOutputStream out = fs.create(new Path("/hadoop/mapred/system/workLoadFile"+"." + (i + 1) + ".txt"));
		        	 while (bytesRead != -1 && len < splitLength) {
							out.write(bytesRead);
							bytesRead = in.read();
							len++;
						}
						len = 0;
						out.close();
						i++;
						splitLength += rem;
		         }
		       } catch (IOException e) {
		         System.out.println("Error while copying file");
		       } finally {
		         in.close();		         
		       }
		       JOptionPane.showMessageDialog(null, "File Split completed successfully!");

		} catch (Exception ex) {
			Logger.getLogger(Frame5.class.getName())
					.log(Level.SEVERE, null, ex);
		}

	}//GEN-LAST:event_jButton1ActionPerformed

	private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
		// TODO add your handling code here:
		new Frame6().setVisible(true);
	}//GEN-LAST:event_jButton2ActionPerformed

	private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
		
		try {
			JTextArea[] textDisplay={jTextArea2,jTextArea1};
			for(int i=0;i<2;i++){
				Path inFile = new Path("/hadoop/mapred/system/workLoadFile."+(i+1)+".txt");
				if (!fs.exists(inFile))
					printAndExit("Input file not found");
				if (!fs.isFile(inFile))
					printAndExit("Input should be a file");
				FSDataInputStream in = fs.open(inFile);				
			       try {
			         int bytesRead = 0,ii=0;
			         while ((bytesRead = in.read()) != -1) {			           
			        	 ii++;
			        	 if(ii==100){
			        		 ii=0;
			        		 System.out.print((char)bytesRead);
			        		 textDisplay[i].append((char)bytesRead+"\n");
			        		 System.out.println();
			        		 
			        	 }
			        	 else{
			        		 textDisplay[i].append((char)bytesRead+"\t");
			        		 System.out.print((char)bytesRead);
			        	 }		           
			         }
			       } catch (IOException e) {
			         System.out.println("Error while copying file");
			       } finally {
			         in.close();			         
			       }
			}
		} catch (Exception ex) {
			System.out.println("Exception : " + ex);
		}
	}//GEN-LAST:event_jButton3ActionPerformed

	/**
	 * @param args the command line arguments
	 */
	public static void main(String args[]) {
		/*
		 * Set the Nimbus look and feel
		 */
		//<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
		/*
		 * If Nimbus (introduced in Java SE 6) is not available, stay with the
		 * default look and feel. For details see
		 * http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
		 */
		try {
			for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager
					.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					javax.swing.UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} catch (ClassNotFoundException ex) {
			java.util.logging.Logger.getLogger(Frame5.class.getName()).log(
					java.util.logging.Level.SEVERE, null, ex);
		} catch (InstantiationException ex) {
			java.util.logging.Logger.getLogger(Frame5.class.getName()).log(
					java.util.logging.Level.SEVERE, null, ex);
		} catch (IllegalAccessException ex) {
			java.util.logging.Logger.getLogger(Frame5.class.getName()).log(
					java.util.logging.Level.SEVERE, null, ex);
		} catch (javax.swing.UnsupportedLookAndFeelException ex) {
			java.util.logging.Logger.getLogger(Frame5.class.getName()).log(
					java.util.logging.Level.SEVERE, null, ex);
		}
		//</editor-fold>

		/*
		 * Create and display the form
		 */
		java.awt.EventQueue.invokeLater(new Runnable() {

			public void run() {
				new Frame5().setVisible(true);
			}
		});
	}

	// Variables declaration - do not modify
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    // End of variables declaration
}
