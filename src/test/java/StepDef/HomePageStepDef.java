package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {
	@Given("utilisateur sur la page d acceuile")
	public void utilisateur_sur_la_page_d_acceuile() throws Exception {
		
		Config.driver=new ChromeDriver();
		   Config.maximiseWindow();
		   Config.driver.get(Utils.getProperty("Mabrouk_link"));
	}
	@When("utilisateur clique sur le menu dans {string} aprés clique sur le sousmenu {string}")
	public void utilisateur_clique_sur_le_menu_dans_aprés_clique_sur_le_sousmenu(String menu, String submenu) {
		HomePage Home = new HomePage();
		  Home.mouseHover(menu, submenu);
	}
	@Then("utilisateur sur  {string}")
	public void utilisateur_sur(String verif) {
		 HomePage Home = new HomePage();
		 Home.verifmenu(verif);	   
			   
	
	
	
	}



}
