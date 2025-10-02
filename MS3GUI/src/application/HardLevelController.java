package application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.awt.Image;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import game.engine.BattlePhase;
import game.engine.Battle;
import game.engine.weapons.*;
import game.engine.weapons.factory.*;
import game.engine.weapons.factory.FactoryResponse;
import game.engine.weapons.factory.WeaponFactory;
import game.engine.weapons.PiercingCannon;
import game.engine.weapons.SniperCannon;
import game.engine.weapons.VolleySpreadCannon;
import game.engine.weapons.WallTrap;
import game.engine.weapons.Weapon;
import game.engine.weapons.WeaponRegistry;
import game.engine.base.Wall;
import game.engine.exceptions.*;
import game.engine.interfaces.*;
import game.engine.lanes.*;
import game.engine.titans.*;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;


public class HardLevelController {
	private Parent root;
	private Stage stage1;
	private Scene scene1;	
	private Stage stage2;
	private Scene scene2;
	private Battle battle;
	private ArrayList<Lane> l= new ArrayList<Lane>();
	private Map<Titan, List<ImageView>> titanImageViewMap = new HashMap<>();

	private ExceptionHandler exceptionHandler = new ExceptionHandler();

	int m1l1index= -110;
	int m1l2index= -110;
	int m1l3index= -110;
	int m1l4index= -110;
	int m1l5index= -110;
	
	int m2l1index= -130;
	int m2l2index= -130;
	int m2l3index= -130;
	int m2l4index= -130;
	int m2l5index= -130;
	
	int m3l1index= -140;
	int m3l2index= -140;
	int m3l3index= -140;
	int m3l4index= -140;
	int m3l5index= -140;
	
	int m4l1index=0;
	int m4l2index=0;
	int m4l3index=0;
	int m4l4index=0;
	int m4l5index=0;
	
	ArrayList<Titan> tmp = new ArrayList<Titan>();
	int u=0;
     
	
	
	
	
    public void initialize() {
    	
    	
        try {
            battle = new Battle(1,0,100,5,125);
            battle.initializeLanes(5);
            
           
           
            initializee();
            
            m.getItems().clear();
            
            m.getItems().add(m1l1);
            m1l1.setOnAction(event -> {
				try {
					m1l1clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////////
            m.getItems().add(m2l1);
            m2l1.setOnAction(event -> {
				try {
					m2l1clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////////
            m.getItems().add(m3l1);
            m3l1.setOnAction(event -> {
				try {
					m3l1clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            m.getItems().add(m4l1);
            m4l1.setOnAction(event -> {
				try {
					m4l1clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            ////////////////////////////
            /////////////////////////////
            m.getItems().add(m1l2);
            m1l2.setOnAction(event -> {
				try {
					m1l2clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////////
            m.getItems().add(m2l2);
            m2l2.setOnAction(event -> {
				try {
					m2l2clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////////
            m.getItems().add(m3l2);
            m3l2.setOnAction(event -> {
				try {
					m3l2clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////
            m.getItems().add(m4l2);
            m4l2.setOnAction(event -> {
				try {
					m4l2clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            ////////////////////////////
            m.getItems().add(m1l3);
            m1l3.setOnAction(event -> {
				try {
					m1l3clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////////
            m.getItems().add(m2l3);
            m2l3.setOnAction(event -> {
				try {
					m2l3clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////////
            m.getItems().add(m3l3);
            m3l3.setOnAction(event -> {
				try {
					m3l3clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////////////////
            m.getItems().add(m4l3);
            m4l3.setOnAction(event -> {
				try {
					m4l3clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            ////////////////////////////
            m.getItems().add(m1l4);
            m1l4.setOnAction(event -> {
				try {
					m1l4clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////////////
            m.getItems().add(m2l4);
            m2l4.setOnAction(event -> {
				try {
					m2l4clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            ///////////////////////////////
            m.getItems().add(m3l4);
            m3l4.setOnAction(event -> {
				try {
					m3l4clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////
            m.getItems().add(m4l4);
            m4l4.setOnAction(event -> {
				try {
					m4l4clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            ////////////////////////////
            m.getItems().add(m1l5);
            m1l5.setOnAction(event -> {
				try {
					m1l5clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////////////
            m.getItems().add(m2l5);
            m2l5.setOnAction(event -> {
				try {
					m2l5clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            ///////////////////////////////
            m.getItems().add(m3l5);
            m3l5.setOnAction(event -> {
				try {
					m3l5clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            /////////////////////////////
            m.getItems().add(m4l5);
            m4l5.setOnAction(event -> {
				try {
					m4l5clicked();
				} catch (InsufficientResourcesException | InvalidLaneException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            ////////////////////////////
            
            updateUI();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        /////////////////////
        l1lr.setVisible(false);
        l2lr.setVisible(false);
        l3lr.setVisible(false);
        l4lr.setVisible(false);
        l5lr.setVisible(false);
      //////////////////
    }
	
	private void updateUI() {
		
		 ObservableList<Node> c = lanesGridPane.getChildren();

			Iterator<Node> it = c.iterator();
		 while (it.hasNext()) {
			    Node node = it.next();
			    Integer rowIndex = GridPane.getRowIndex(node);
			    Integer colIndex= GridPane.getColumnIndex(node);
			    if (colIndex != null && colIndex > 0) {
			        it.remove();
			    }
			}
		
		
	         scoretext.setText(battle.getScore()+"");
	         turntext.setText(Integer.toString(battle.getNumberOfTurns()));
	         phasetext.setText(battle.getBattlePhase().toString());
	         Dll1.setText(battle.getOriginalLanes().get(0).getDangerLevel()+"");
	         Dll2.setText(battle.getOriginalLanes().get(1).getDangerLevel()+"");
	         Dll3.setText(battle.getOriginalLanes().get(2).getDangerLevel()+"");
	         Dll4.setText(battle.getOriginalLanes().get(3).getDangerLevel()+"");
	         Dll5.setText(battle.getOriginalLanes().get(4).getDangerLevel()+"");
	         ///////////////////////////////////////////
	         lane1hptext.setText("HP:"+battle.getOriginalLanes().get(0).getLaneWall().getCurrentHealth()+"");
	         lane2hptext.setText("HP:"+battle.getOriginalLanes().get(1).getLaneWall().getCurrentHealth()+"");
	         lane3hptext.setText("HP:"+battle.getOriginalLanes().get(2).getLaneWall().getCurrentHealth()+"");
	         lane4hptext.setText("HP:"+battle.getOriginalLanes().get(3).getLaneWall().getCurrentHealth()+"");
	         lane5hptext.setText("HP:"+battle.getOriginalLanes().get(4).getLaneWall().getCurrentHealth()+"");
	         /////////////////////////////////////////////////////////
	         laneuprestext.setText(battle.getResourcesGathered()+"");
	         //////////////////////////////////////
	         
	         
	        
	        	 if(battle.getOriginalLanes().get(0).isLaneLost()) {
	        		 LL1.setText("Lost Lane");
	        		 lane1hptext.setText("");
	        		 Dll1.setText(""); 
	        		 WeaponsL1.setText("");
	        		 l1.setTranslateX(1000);
	        		///
	        		 ObservableList<Node> children = lanesGridPane.getChildren();

	        			Iterator<Node> iterator = children.iterator();
	        		 while (iterator.hasNext()) {
	        			    Node node = iterator.next();
	        			    Integer rowIndex = GridPane.getRowIndex(node);
	        			    if (rowIndex != null && rowIndex == 0) {
	        			        iterator.remove();
	        			    }
	        			}
	        		 l1lr.setVisible(true);
	        	 }
	        	 
	        	 
	        	 
	        	 if(battle.getOriginalLanes().get(1).isLaneLost()) {
	        		 LL2.setText("Lost Lane");
	        		 lane2hptext.setText("");
	        		 Dll2.setText("");
	        		 WeaponsL2.setText("");
	        		 l2.setTranslateX(1000);///
	        		 ObservableList<Node> children = lanesGridPane.getChildren();

	        			Iterator<Node> iterator = children.iterator();
	        		 while (iterator.hasNext()) {
	        			    Node node = iterator.next();
	        			    Integer rowIndex = GridPane.getRowIndex(node);
	        			    if (rowIndex != null && rowIndex == 1) {
	        			        iterator.remove();
	        			    }
	        			}
	        		 l2lr.setVisible(true);
	        	 }
	        	 
	        	 if(battle.getOriginalLanes().get(2).isLaneLost()) {
	        		 LL3.setText("Lost Lane");
	        		 lane3hptext.setText("");
	        		 Dll3.setText("");
	        		 WeaponsL3.setText("");
	        		 l3.setTranslateX(1000);
	        		///
	        		 ObservableList<Node> children = lanesGridPane.getChildren();

	        			Iterator<Node> iterator = children.iterator();
	        		 while (iterator.hasNext()) {
	        			    Node node = iterator.next();
	        			    Integer rowIndex = GridPane.getRowIndex(node);
	        			    if (rowIndex != null && rowIndex == 2) {
	        			        iterator.remove();
	        			    }
	        			}
	        		 l3lr.setVisible(true);
	        	 }
	        	 
	        	 if(battle.getOriginalLanes().get(3).isLaneLost()) {
	        		 LL4.setText("Lost Lane");
	        		 lane4hptext.setText("");
	        		 Dll4.setText("");
	        		 WeaponsL4.setText("");
	        		 l4.setTranslateX(1000);
	        		 ///
	        		 ObservableList<Node> children = lanesGridPane.getChildren();

	        			Iterator<Node> iterator = children.iterator();
	        		 while (iterator.hasNext()) {
	        			    Node node = iterator.next();
	        			    Integer rowIndex = GridPane.getRowIndex(node);
	        			    if (rowIndex != null && rowIndex == 3) {
	        			        iterator.remove();
	        			    }
	        			}
	        		 l4lr.setVisible(true);
	        	 }
	        	 
	        	 if(battle.getOriginalLanes().get(4).isLaneLost()) {
	        		 LL5.setText("Lost Lane");
	        		 lane5hptext.setText("");
	        		 Dll5.setText("");
	        		 WeaponsL5.setText("");
	        		 l5.setTranslateX(1000);
	        		///
	        		 ObservableList<Node> children = lanesGridPane.getChildren();

	        			Iterator<Node> iterator = children.iterator();
	        		 while (iterator.hasNext()) {
	        			    Node node = iterator.next();
	        			    Integer rowIndex = GridPane.getRowIndex(node);
	        			    if (rowIndex != null && rowIndex == 4) {
	        			        iterator.remove();
	        			    }
	        			}
	        		 l5lr.setVisible(true);
	        	 }
	        	 
	        	 
	        	 if(battle.getLanes().isEmpty()) {
	        		 System.out.println("Game Over");
	        		 GameOverTxt.setText("Game Over"+"    Score: "+battle.getScore());
	        		 if(u==0) {
	        			 u=1;
	        	
	        			 updateUI();
	        			 updateUI();
	        		 }
	        	 }
	        	 ////////////////////////////////////////////
	        	 for (int i = 0; i < 5; i++) {
	        	        Lane lane = battle.getOriginalLanes().get(i);
	        	       

	        	        
	        	        for (int j = 0; j < lane.getTitans().size(); j++) {
	        	        	
	        	            Titan titan = lane.getTitans().remove();
	        	            if(titan.getCurrentHealth()>0)
	        	            tmp.add(titan);
	        	           
	        	        }
	        	        
	        	        
	        	            for (int j = 0; j < tmp.size(); j++) {
	        	            int row = i; 
	        	           

	        	            if(tmp.get(j).getDangerLevel()==1) {
	        	            ImageView titanImageView = new ImageView("application/pure.gif");
                         titanImageView.setScaleX(0.03);
                         titanImageView.setScaleY(0.05);
                         titanImageView.setTranslateX(-200);
                         StackPane stackPane = new StackPane();
                         Label healthLabel = new Label("PR:"+Integer.toString(tmp.get(j).getCurrentHealth())); 
                         healthLabel.setTranslateX(-210);
                         healthLabel.setTranslateY(-20);
                         healthLabel.setStyle("-fx-background-color: white; -fx-padding: 3px;");
                         stackPane.getChildren().addAll(titanImageView, healthLabel);
                         
                         if(tmp.get(j).getDistance()>90 &&tmp.get(j).getDistance()<=100)
 	        	            lanesGridPane.add(stackPane, 10, row);
 	        	            else if(tmp.get(j).getDistance()>80 &&tmp.get(j).getDistance()<=90)
 		        	            lanesGridPane.add(stackPane, 9, row);
 	        	            else if(tmp.get(j).getDistance()>70 &&tmp.get(j).getDistance()<=80)
 		        	            lanesGridPane.add(stackPane, 8, row);
 	        	            else if(tmp.get(j).getDistance()>60 &&tmp.get(j).getDistance()<=70)
 		        	            lanesGridPane.add(stackPane, 7, row);
 	        	            else  if(tmp.get(j).getDistance()>50 &&tmp.get(j).getDistance()<=60)
 		        	            lanesGridPane.add(stackPane, 6, row);
 	        	            else if(tmp.get(j).getDistance()>40 &&tmp.get(j).getDistance()<=50)
 		        	            lanesGridPane.add(stackPane, 5, row);
 	        	            else  if(tmp.get(j).getDistance()>30 &&tmp.get(j).getDistance()<=40)
 		        	            lanesGridPane.add(stackPane, 4, row);
 	        	            else if(tmp.get(j).getDistance()>20 &&tmp.get(j).getDistance()<=30)
 		        	            lanesGridPane.add(stackPane, 3, row);
 	        	            else if(tmp.get(j).getDistance()>10 &&tmp.get(j).getDistance()<=20)
 		        	            lanesGridPane.add(stackPane, 2, row);
 	        	            else if(tmp.get(j).getDistance()>=0 &&tmp.get(j).getDistance()<=10)
 		        	            lanesGridPane.add(stackPane, 1, row);
	        	            }
	        	            
	        	            ////////////////////////////////
	        	            if(tmp.get(j).getDangerLevel()==2) {
		        	            ImageView titanImageView = new ImageView("application/abnormal.gif");
	                            titanImageView.setScaleX(0.07);
	                            titanImageView.setScaleY(0.07);
	                            StackPane stackPane = new StackPane();
	                            Label healthLabel = new Label("AB:"+Integer.toString(tmp.get(j).getCurrentHealth())); 
	                            healthLabel.setTranslateY(-20);
	                            healthLabel.setStyle("-fx-background-color: white; -fx-padding: 3px;");
	                            stackPane.getChildren().addAll(titanImageView, healthLabel);
	                            
	                            
	                            if(tmp.get(j).getDistance()>90 &&tmp.get(j).getDistance()<=100)
	    	        	            lanesGridPane.add(stackPane, 10, row);
	    	        	            else if(tmp.get(j).getDistance()>80 &&tmp.get(j).getDistance()<=90)
	    		        	            lanesGridPane.add(stackPane, 9, row);
	    	        	            else if(tmp.get(j).getDistance()>70 &&tmp.get(j).getDistance()<=80)
	    		        	            lanesGridPane.add(stackPane, 8, row);
	    	        	            else if(tmp.get(j).getDistance()>60 &&tmp.get(j).getDistance()<=70)
	    		        	            lanesGridPane.add(stackPane, 7, row);
	    	        	            else  if(tmp.get(j).getDistance()>50 &&tmp.get(j).getDistance()<=60)
	    		        	            lanesGridPane.add(stackPane, 6, row);
	    	        	            else if(tmp.get(j).getDistance()>40 &&tmp.get(j).getDistance()<=50)
	    		        	            lanesGridPane.add(stackPane, 5, row);
	    	        	            else  if(tmp.get(j).getDistance()>30 &&tmp.get(j).getDistance()<=40)
	    		        	            lanesGridPane.add(stackPane, 4, row);
	    	        	            else if(tmp.get(j).getDistance()>20 &&tmp.get(j).getDistance()<=30)
	    		        	            lanesGridPane.add(stackPane, 3, row);
	    	        	            else if(tmp.get(j).getDistance()>10 &&tmp.get(j).getDistance()<=20)
	    		        	            lanesGridPane.add(stackPane, 2, row);
	    	        	            else if(tmp.get(j).getDistance()>=0 &&tmp.get(j).getDistance()<=10)
	    		        	            lanesGridPane.add(stackPane, 1, row);
		        	            }
	        	            ///////////////////////
	        	            
	        	            if(tmp.get(j).getDangerLevel()==3) {
		        	            ImageView titanImageView = new ImageView("application/armored.gif");
	                            titanImageView.setScaleX(0.06);
	                            titanImageView.setScaleY(0.1);
	                            
	                            StackPane stackPane = new StackPane();
	                            Label healthLabel = new Label("AR:"+Integer.toString(tmp.get(j).getCurrentHealth())); 
	                            healthLabel.setTranslateY(-30);
	                           
	                            healthLabel.setStyle("-fx-background-color: white; -fx-padding: 3px;");
	                            stackPane.getChildren().addAll(titanImageView, healthLabel);
	                            stackPane.setTranslateX(-100);
	                            
	                            
	                            if(tmp.get(j).getDistance()>90 &&tmp.get(j).getDistance()<=100)
	    	        	            lanesGridPane.add(stackPane, 10, row);
	    	        	            else if(tmp.get(j).getDistance()>80 &&tmp.get(j).getDistance()<=90)
	    		        	            lanesGridPane.add(stackPane, 9, row);
	    	        	            else if(tmp.get(j).getDistance()>70 &&tmp.get(j).getDistance()<=80)
	    		        	            lanesGridPane.add(stackPane, 8, row);
	    	        	            else if(tmp.get(j).getDistance()>60 &&tmp.get(j).getDistance()<=70)
	    		        	            lanesGridPane.add(stackPane, 7, row);
	    	        	            else  if(tmp.get(j).getDistance()>50 &&tmp.get(j).getDistance()<=60)
	    		        	            lanesGridPane.add(stackPane, 6, row);
	    	        	            else if(tmp.get(j).getDistance()>40 &&tmp.get(j).getDistance()<=50)
	    		        	            lanesGridPane.add(stackPane, 5, row);
	    	        	            else  if(tmp.get(j).getDistance()>30 &&tmp.get(j).getDistance()<=40)
	    		        	            lanesGridPane.add(stackPane, 4, row);
	    	        	            else if(tmp.get(j).getDistance()>20 &&tmp.get(j).getDistance()<=30)
	    		        	            lanesGridPane.add(stackPane, 3, row);
	    	        	            else if(tmp.get(j).getDistance()>10 &&tmp.get(j).getDistance()<=20)
	    		        	            lanesGridPane.add(stackPane, 2, row);
	    	        	            else if(tmp.get(j).getDistance()>=0 &&tmp.get(j).getDistance()<=10)
	    		        	            lanesGridPane.add(stackPane, 1, row);
	        	            }
	        	            ////////////////////////////////////////////////

	        	            if(tmp.get(j).getDangerLevel()==4) {
		        	            ImageView titanImageView = new ImageView("application/colossal.gif");
	                            titanImageView.setScaleX(0.08);
	                            titanImageView.setScaleY(0.08);
	                            titanImageView.setTranslateX(-180);
	                            StackPane stackPane = new StackPane();
	                            Label healthLabel = new Label("CL:"+Integer.toString(tmp.get(j).getCurrentHealth())); 
	                            healthLabel.setTranslateX(-180);
	                            healthLabel.setTranslateY(-30);
	                            healthLabel.setStyle("-fx-background-color: white; -fx-padding: 3px;");
	                            stackPane.getChildren().addAll(titanImageView, healthLabel);
	                            
	                            
	                            if(tmp.get(j).getDistance()>90 &&tmp.get(j).getDistance()<=100)
	    	        	            lanesGridPane.add(stackPane, 10, row);
	    	        	            else if(tmp.get(j).getDistance()>80 &&tmp.get(j).getDistance()<=90)
	    		        	            lanesGridPane.add(stackPane, 9, row);
	    	        	            else if(tmp.get(j).getDistance()>70 &&tmp.get(j).getDistance()<=80)
	    		        	            lanesGridPane.add(stackPane, 8, row);
	    	        	            else if(tmp.get(j).getDistance()>60 &&tmp.get(j).getDistance()<=70)
	    		        	            lanesGridPane.add(stackPane, 7, row);
	    	        	            else  if(tmp.get(j).getDistance()>50 &&tmp.get(j).getDistance()<=60)
	    		        	            lanesGridPane.add(stackPane, 6, row);
	    	        	            else if(tmp.get(j).getDistance()>40 &&tmp.get(j).getDistance()<=50)
	    		        	            lanesGridPane.add(stackPane, 5, row);
	    	        	            else  if(tmp.get(j).getDistance()>30 &&tmp.get(j).getDistance()<=40)
	    		        	            lanesGridPane.add(stackPane, 4, row);
	    	        	            else if(tmp.get(j).getDistance()>20 &&tmp.get(j).getDistance()<=30)
	    		        	            lanesGridPane.add(stackPane, 3, row);
	    	        	            else if(tmp.get(j).getDistance()>10 &&tmp.get(j).getDistance()<=20)
	    		        	            lanesGridPane.add(stackPane, 2, row);
	    	        	            else if(tmp.get(j).getDistance()>=0 &&tmp.get(j).getDistance()<=10)
	    		        	            lanesGridPane.add(stackPane, 1, row);
		        	            }
	        	            

	        	        }
	        	            for (int j = 0; j < tmp.size(); j++) {
	        	            	lane.getTitans().add((Titan)tmp.get(j));
	        	            }
	        	            tmp.clear();
	        	    }
	         
	         

	         
	      
	     }
	
	
	@FXML
	private Polygon l1;
	@FXML
	private Polygon l2;
	@FXML
	private Polygon l3;
	@FXML
	private Polygon l4;
	@FXML
	private Polygon l5;
	
	
	
	///////////////////////////----?
	
	@FXML
	private ImageView l1lr;
	@FXML
	private ImageView l2lr;
	@FXML
	private ImageView l3lr;
	@FXML
	private ImageView l4lr;
	@FXML
	private ImageView l5lr;
	
	@FXML
	private Button AIHard;
	
	
	@FXML
	private void AIHardClicked() throws InsufficientResourcesException, InvalidLaneException {
		int max=0;
		int index=0;
		for(int i=0; i<battle.getOriginalLanes().size(); i++) {
			if( battle.getOriginalLanes().get(i).isLaneLost()==false) {
				if(battle.getOriginalLanes().get(i).getDangerLevel()>max) {
					max=battle.getOriginalLanes().get(i).getDangerLevel();
					index=i;
				}
			}
			
		}
		ImageView view = new ImageView("application/sc.gif");
		view.setScaleX(0.06);
		view.setScaleY(0.1);
		//view.setTranslateX(m2l1index);
		
		try {
			if(index==0) {
				view.setTranslateX(-250+m2l1index);
				view.setTranslateY(-5);
		battle.purchaseWeapon(2, battle.getOriginalLanes().get(0));
		//WeaponsL1.setText(WeaponsL1.getText()+ "; SC");
		lanesGridPane.add(view, 0, 0);
		m2l1index+=12;
		updateUI();
		}
			if(index==1) {
				view.setTranslateX(-250+m2l2index);
				view.setTranslateY(-5);
				battle.purchaseWeapon(2, battle.getOriginalLanes().get(1));
				//WeaponsL1.setText(WeaponsL1.getText()+ "; SC");
				lanesGridPane.add(view, 0, 1);
				m2l2index+=12;
				updateUI();
				}
			
			if(index==2) {
				view.setTranslateX(-250+m2l3index);
				view.setTranslateY(-5);
				battle.purchaseWeapon(2, battle.getOriginalLanes().get(2));
				//WeaponsL1.setText(WeaponsL1.getText()+ "; SC");
				lanesGridPane.add(view, 0, 2);
				m2l3index+=12;
				updateUI();
				}
			if(index==3) {
				view.setTranslateX(-250+m2l4index);
				view.setTranslateY(-5);
		battle.purchaseWeapon(2, battle.getOriginalLanes().get(3));
		//WeaponsL1.setText(WeaponsL1.getText()+ "; SC");
		lanesGridPane.add(view, 0, 3);
		m2l4index+=12;
		updateUI();
		}
			if(index==4) {
				view.setTranslateX(-250+m2l5index);
				view.setTranslateY(-5);
		battle.purchaseWeapon(2, battle.getOriginalLanes().get(4));
		//WeaponsL1.setText(WeaponsL1.getText()+ "; SC");
		lanesGridPane.add(view, 0, 4);
		m2l5index+=12;
		updateUI();
		}
			
	} catch (Exception e) {
        exceptionHandler.showPopupInsufficient("Low Resources or Invalid Lane ");
    }
	}
	
	//////////////////////////////////////----?
	
	
	
	@FXML
    MenuButton m = new MenuButton("menuButton");
	
	@FXML
	MenuItem m1l1 = new MenuItem("Lane 1 <Piercing Cannon><Anti-titan Shell>   Dmg: 10    Price:25" );
	
	@FXML
    MenuItem m2l1 = new MenuItem("Lane 1 <Sniper Cannon><Long Range Spear>   Dmg: 35    Price:25 ");
	@FXML
    MenuItem m3l1 = new MenuItem("Lane 1 <Volley Spread Cannon><Wall Spread Cannon>   Dmg: 5    Price:100 ");
	@FXML
    MenuItem m4l1 = new MenuItem("Lane 1 <Wall Trap><Proximity Trap>   Dmg: 100    Price:75");
	//////////////////////////////////
	@FXML
	MenuItem m1l2 = new MenuItem("Lane 2 <Piercing Cannon><Anti-titan Shell>   Dmg: 10    Price:25" );
	
	@FXML
    MenuItem m2l2 = new MenuItem("Lane 2 <Sniper Cannon><Long Range Spear>   Dmg: 35    Price:25 ");
	@FXML
    MenuItem m3l2 = new MenuItem("Lane 2 <Volley Spread Cannon><Wall Spread Cannon>   Dmg: 5    Price:100 ");
	@FXML
    MenuItem m4l2 = new MenuItem("Lane 2 <Wall Trap><Proximity Trap>   Dmg: 100    Price:75");
	///////////////////////////////////////////////////
	@FXML
	MenuItem m1l3 = new MenuItem("Lane 3 <Piercing Cannon><Anti-titan Shell>   Dmg: 10    Price:25" );
	
	@FXML
    MenuItem m2l3 = new MenuItem("Lane 3 <Sniper Cannon><Long Range Spear>   Dmg: 35    Price:25 ");
	@FXML
    MenuItem m3l3 = new MenuItem("Lane 3 <Volley Spread Cannon><Wall Spread Cannon>   Dmg: 5    Price:100 ");
	@FXML
    MenuItem m4l3 = new MenuItem("Lane 3 <Wall Trap><Proximity Trap>   Dmg: 100    Price:75");
	/////////////////////////////
	@FXML
	MenuItem m1l4 = new MenuItem("Lane 4 <Piercing Cannon><Anti-titan Shell>   Dmg: 10    Price:25" );
	
	@FXML
    MenuItem m2l4 = new MenuItem("Lane 4 <Sniper Cannon><Long Range Spear>   Dmg: 35    Price:25 ");
	@FXML
    MenuItem m3l4 = new MenuItem("Lane 4 <Volley Spread Cannon><Wall Spread Cannon>   Dmg: 5    Price:100 ");
	@FXML
    MenuItem m4l4 = new MenuItem("Lane 4 <Wall Trap><Proximity Trap>   Dmg: 100    Price:75");
	///////////////////////////////////////////////////////
	
	@FXML
	MenuItem m1l5 = new MenuItem("Lane 5 <Piercing Cannon><Anti-titan Shell>   Dmg: 10    Price:25" );
	
	@FXML
    MenuItem m2l5 = new MenuItem("Lane 5 <Sniper Cannon><Long Range Spear>   Dmg: 35    Price:25 ");
	@FXML
    MenuItem m3l5 = new MenuItem("Lane 5 <Volley Spread Cannon><Wall Spread Cannon>   Dmg: 5    Price:100 ");
	@FXML
    MenuItem m4l5 = new MenuItem("Lane 5 <Wall Trap><Proximity Trap>   Dmg: 100    Price:75");
	/////////////////////////
	@FXML
    private Button startgamebutton;
	
	@FXML
    private Button pass2;
	@FXML
	private void StartGameClicked() {
		Startdisappear();
		initialize();
		updateUI();
	}
	@FXML
	private void Startdisappear() {
		startgamebutton.relocate(1000, 1000);
	}
	
	@FXML
	private void m1l1clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/pc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(-50+m1l1index);
		view.setTranslateY(-40);
		
		try {
		battle.purchaseWeapon(1, battle.getOriginalLanes().get(0));
	
		//WeaponsL1.setText(WeaponsL1.getText()+ "; PC");
		lanesGridPane.add(view, 0, 0);
		m1l1index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }

		
	}
	
	@FXML
	private void m2l1clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/sc.gif");
		view.setScaleX(0.06);
		view.setScaleY(0.1);
		view.setTranslateY(-5);
		view.setTranslateX(-250+m2l1index);
		try {
		battle.purchaseWeapon(2, battle.getOriginalLanes().get(0));
		
		//WeaponsL1.setText(WeaponsL1.getText()+ "; SC");
		lanesGridPane.add(view, 0, 0);
		m2l1index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	@FXML
	private void m3l1clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/vsc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(50+m3l1index);
		view.setTranslateY(+20);
		try {
		battle.purchaseWeapon(3, battle.getOriginalLanes().get(0));
		
		//WeaponsL1.setText(WeaponsL1.getText()+ "; VSC");
		lanesGridPane.add(view, 0, 0);
		m3l1index+=15;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
	}
	@FXML
	private void m4l1clicked() throws InsufficientResourcesException, InvalidLaneException {
		
		ImageView view = new ImageView("application/wt.gif");
		view.setScaleX(0.04);
		view.setScaleY(0.04);
		view.setTranslateX(-240+m4l1index);
		view.setTranslateY(-20);
		try {
		
		battle.purchaseWeapon(4, battle.getOriginalLanes().get(0));
		//WeaponsL1.setText(WeaponsL1.getText()+ "; PC");
		lanesGridPane.add(view, 0, 0);
		m4l1index+=10;
		updateUI();
		
		
		
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	@FXML
	private void m1l2clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/pc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(-50+m1l2index);
		view.setTranslateY(-40);
		try {
		battle.purchaseWeapon(1, battle.getOriginalLanes().get(1));
		
		//WeaponsL2.setText(WeaponsL2.getText()+ "; PC");
		lanesGridPane.add(view, 0, 1);
		m1l2index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	@FXML
	private void m2l2clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/sc.gif");
		view.setScaleX(0.06);
		view.setScaleY(0.1);
		view.setTranslateY(-5);
		view.setTranslateX(-250+m2l2index);
		try {
		battle.purchaseWeapon(2, battle.getOriginalLanes().get(1));
		
		//WeaponsL2.setText(WeaponsL2.getText()+ "; SC");
		lanesGridPane.add(view, 0, 1);
		m2l2index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	@FXML
	private void m3l2clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/vsc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(50+m3l2index);
		view.setTranslateY(+20);
		try {
		battle.purchaseWeapon(3, battle.getOriginalLanes().get(1));
		
		//WeaponsL2.setText(WeaponsL2.getText()+ "; VSC");
		lanesGridPane.add(view, 0, 1);
		m3l2index+=15;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	@FXML
	private void m4l2clicked() throws InsufficientResourcesException, InvalidLaneException {
		
		ImageView view = new ImageView("application/wt.gif");
		view.setScaleX(0.04);
		view.setScaleY(0.04);
		view.setTranslateX(-240+m4l2index);
		view.setTranslateY(-20);
		try {
		
		battle.purchaseWeapon(4, battle.getOriginalLanes().get(1));
		//WeaponsL1.setText(WeaponsL1.getText()+ "; PC");
		lanesGridPane.add(view, 0, 1);
		m4l2index+=10;
		updateUI();
		
		
		
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	
	@FXML
	private void m1l3clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/pc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(-50+m1l3index);
		view.setTranslateY(-40);
		try {
		battle.purchaseWeapon(1, battle.getOriginalLanes().get(2));
		
		//WeaponsL3.setText(WeaponsL3.getText()+ "; PC");
		lanesGridPane.add(view, 0, 2);
		m1l3index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	@FXML
	private void m2l3clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/sc.gif");
		view.setScaleX(0.06);
		view.setScaleY(0.1);
		view.setTranslateY(-5);
		view.setTranslateX(-250+m2l3index);
		try {
		battle.purchaseWeapon(2, battle.getOriginalLanes().get(2));
		
		//WeaponsL3.setText(WeaponsL3.getText()+ "; SC");
		lanesGridPane.add(view, 0, 2);
		m2l3index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	@FXML
	private void m3l3clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/vsc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(50+m3l3index);
		view.setTranslateY(+20);
		try {
		battle.purchaseWeapon(3, battle.getOriginalLanes().get(2));
		
		//WeaponsL3.setText(WeaponsL3.getText()+ "; VSC");
		lanesGridPane.add(view, 0, 2);
		m3l3index+=15;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	@FXML
	private void m4l3clicked() throws InsufficientResourcesException, InvalidLaneException {
		
		ImageView view = new ImageView("application/wt.gif");
		view.setScaleX(0.04);
		view.setScaleY(0.04);
		view.setTranslateX(-240+m4l3index);
		view.setTranslateY(-20);
		try {
		
		battle.purchaseWeapon(4, battle.getOriginalLanes().get(2));
		//WeaponsL1.setText(WeaponsL1.getText()+ "; PC");
		lanesGridPane.add(view, 0, 2);
		m4l3index+=10;
		updateUI();
		
		
		
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	///////////////////////////////////////////
	@FXML
	private void m1l4clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/pc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(-50+m1l4index);
		view.setTranslateY(-40);
		try {
		battle.purchaseWeapon(1, battle.getOriginalLanes().get(3));
		
		//WeaponsL4.setText(WeaponsL4.getText()+ "; PC");
		lanesGridPane.add(view, 0, 3);
		m1l4index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
	}
	
	@FXML
	private void m2l4clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/sc.gif");
		view.setScaleX(0.06);
		view.setScaleY(0.1);
		view.setTranslateY(-5);
		view.setTranslateX(-250+m2l4index);
		try {
		battle.purchaseWeapon(2, battle.getOriginalLanes().get(3));
	
		//WeaponsL4.setText(WeaponsL4.getText()+ "; SC");
		lanesGridPane.add(view, 0, 3);
		m2l4index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	@FXML
	private void m3l4clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/vsc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(50+m3l4index);
		view.setTranslateY(+20);
		try {
		battle.purchaseWeapon(3, battle.getOriginalLanes().get(3));
		
		//WeaponsL4.setText(WeaponsL4.getText()+ "; VSC");
		lanesGridPane.add(view, 0, 3);
		m3l4index+=15;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	@FXML
	private void m4l4clicked() throws InsufficientResourcesException, InvalidLaneException {
		
		ImageView view = new ImageView("application/wt.gif");
		view.setScaleX(0.04);
		view.setScaleY(0.04);
		view.setTranslateX(-240+m4l4index);
		view.setTranslateY(-20);
		try {
		
		battle.purchaseWeapon(4, battle.getOriginalLanes().get(3));
		//WeaponsL1.setText(WeaponsL1.getText()+ "; PC");
		lanesGridPane.add(view, 0, 3);
		m4l4index+=10;
		updateUI();
		
		
		
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	/////////////////////////////////////
	@FXML
	private void m1l5clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/pc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(-50+m1l5index);
		view.setTranslateY(-40);
		try {
		battle.purchaseWeapon(1, battle.getOriginalLanes().get(4));
		
		//WeaponsL5.setText(WeaponsL5.getText()+ "; PC");
		lanesGridPane.add(view, 0, 4);
		m1l5index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	@FXML
	private void m2l5clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/sc.gif");
		view.setScaleX(0.06);
		view.setScaleY(0.1);
		view.setTranslateY(-5);
		view.setTranslateX(-250+m2l5index);
		try {
		battle.purchaseWeapon(2, battle.getOriginalLanes().get(4));
		
		//WeaponsL5.setText(WeaponsL5.getText()+ "; SC");
		lanesGridPane.add(view, 0, 4);
		m2l5index+=12;
		updateUI();
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	@FXML
	private void m3l5clicked() throws InsufficientResourcesException, InvalidLaneException {
		ImageView view = new ImageView("application/vsc.gif");
		view.setScaleX(0.1);
		view.setScaleY(0.1);
		view.setTranslateX(50+m3l5index);
		view.setTranslateY(+20);
		try {
			
		
		battle.purchaseWeapon(3, battle.getOriginalLanes().get(4));
		//WeaponsL5.setText(WeaponsL5.getText()+ "; VSC");
		lanesGridPane.add(view, 0, 4);
		m3l5index+=15;
		updateUI();
		
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
	}
	
	@FXML
	private void m4l5clicked() throws InsufficientResourcesException, InvalidLaneException {
		
		ImageView view = new ImageView("application/wt.gif");
		view.setScaleX(0.04);
		view.setScaleY(0.04);
		view.setTranslateX(-240+m4l5index);
		view.setTranslateY(-20);
		try {
		
		battle.purchaseWeapon(4, battle.getOriginalLanes().get(4));
		//WeaponsL1.setText(WeaponsL1.getText()+ "; PC");
		lanesGridPane.add(view, 0, 4);
		m4l5index+=10;
		updateUI();
		
		
		
		} catch (InsufficientResourcesException e) {
	        exceptionHandler.showPopupInsufficient("Low Resources");
	    } catch (InvalidLaneException e) {
	        exceptionHandler.showPopupInvalidLane("Invalid Lane");
	    } catch (Exception e) {
	        // This catch block will handle any other exception not caught above
	        exceptionHandler.showPopupInsufficient("An error occurred");
	    }
		
		
	}
	
	/////////////////////////////////////////////////
	 @FXML
	    private Button weaponShopButton;
	    
	    @FXML
	    private Button pauseButton;
	    
	    @FXML
	    private Button passButton;
	    @FXML
	     private void PassButtonClicked() {
	        updateUI();
	    	battle.performTurn();
	         updateUI();
	        
    }
	  
	    
	    @FXML
	    private Label scoreLabel;
	    
	    @FXML
	    private Label turnLabel;
	    
	    @FXML
	    private Label phaseLabel;
	    
	    @FXML
	    private Text Dll1;
	    @FXML
	    private Text Dll2;
	    @FXML
	    private Text Dll3;
	    @FXML
	    private Text Dll4;
	    @FXML
	    private Text Dll5;
	    
	    @FXML
	    private Text LL1;
	    @FXML
	    private Text LL2;
	    @FXML
	    private Text LL3;
	    @FXML
	    private Text LL4;
	    @FXML
	    private Text LL5;
	    @FXML
	    private Text GameOverTxt;
	    @FXML
	    private GridPane lanesGridPane;
	
	    @FXML
	    private Text scoretext;
	    
	    @FXML
	    private Text turntext;
	    
	    @FXML
	    private Text  phasetext;
	
	    @FXML
	    private Text  laneuprestext;
	    @FXML
	    private Label  lane1hptext;
	    
	    
	    @FXML
	    private Label  lane2hptext;
	    
	    @FXML
	    private Label  lane3hptext;
	    
	    @FXML
	    private Label  lane4hptext;
	
	    @FXML
	    private Label  lane5hptext;
	
	
	   @FXML
	   private Button ExitlvlHard;
	   
	   @FXML
	   private Button ExitlvlHardd;
	   
	   @FXML
		public void ExitHard(ActionEvent event) throws IOException {
			// TODO Autogenerated
			 root =  FXMLLoader.load(getClass().getClassLoader().getResource("application/GameStart.fxml"));
			stage2= (Stage)((Node)event.getSource()).getScene().getWindow();
			scene2 = new Scene(root);
			stage2.setScene(scene2);
			stage2.show();
		}
	    
	   
	    
	    @FXML
    	private Text titanImageView;
	    
	    @FXML
    	private Text WeaponsL1;
	    @FXML
    	private Text WeaponsL2;
	    @FXML
    	private Text WeaponsL3;
	    @FXML
    	private Text WeaponsL4;
	    @FXML
    	private Text WeaponsL5;
	

	
	 
	    @FXML
	    private void initializee() {

	    	lane1hptext.setText(battle.getOriginalLanes().get(0).getLaneWall().getBaseHealth()+"");
	    	lane2hptext.setText(battle.getOriginalLanes().get(1).getLaneWall().getBaseHealth()+"");
	    	lane3hptext.setText(battle.getOriginalLanes().get(2).getLaneWall().getBaseHealth()+"");
	    	lane4hptext.setText(battle.getOriginalLanes().get(3).getLaneWall().getBaseHealth()+"");
	    	lane5hptext.setText(battle.getOriginalLanes().get(4).getLaneWall().getBaseHealth()+"");
	    	laneuprestext.setText("625");
	    
	    	
	    }
	
	
	
	   
	    
	   
	
	    
	    
	
	
}
