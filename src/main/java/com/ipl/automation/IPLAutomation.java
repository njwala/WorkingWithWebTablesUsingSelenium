package com.ipl.automation;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IPLAutomation {

	public static void main(String[] args) {
		ChromeOptions chromeOptions=new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(chromeOptions);
		driver.get("https://www.iplt20.com/points-table/men");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		
		//1. find the web table
        By tableLocator= By.className("ih-pcard-wrap");
        WebElement table= wait.until(ExpectedConditions.visibilityOfElementLocated(tableLocator));
        
        //2. find the tbody
        By tbodyLocator=By.id("pointsdata");
        WebElement tbody= table.findElement(tbodyLocator); // method chaining
        
        
        //3. find the row- tr
        By rowLocator=By.tagName("tr");
        List<WebElement> rows=tbody.findElements(rowLocator);
       // System.out.println(rows.size());
        
        
        //4. find td
        List<Team> teamList= new ArrayList<Team>();
        for(WebElement row:rows) {
        	By tdLocator= By.tagName("td");
        	List<WebElement> tableDataLists=row.findElements(tdLocator);
        	//for(WebElement tableData:tableDataLists) {
        		//System.out.println(tableData.getText());
        	//}
        	double nrr=Double.parseDouble(tableDataLists.get(7).getText());
        	int points= Integer.parseInt(tableDataLists.get(10).getText());
        	Team team=new Team(tableDataLists.get(0).getText(),tableDataLists.get(2).getText(),nrr,points);
        	teamList.add(team);
        	
        }
//        for(Team teamData:teamList) {
//        	System.out.println(teamData);
//        }
        
        //stream
       // teamList.stream().forEach(i->System.out.println(i));
        
       // teamList.stream().map(i->i.getTeamName()).forEach(i->System.out.println(i));
        
        teamList.stream().
        map(i->i.getPoints()); // transformation
        //forEach(i->System.out.println(i));//terminal operation
        
        
       
        
        int maxPoint=teamList.stream().
        mapToInt(i->i.getPoints()).max().orElse(0);
        System.out.println();
        
        teamList.stream().
        filter(i->i.getPoints()==maxPoint).
        map(i->i.getTeamName()).forEach(i->System.out.println(i));
        
        
        /// print max nrr of 2 teams
        Team maxNrr=teamList.stream().filter(i->i.getPoints()==maxPoint).
        		max(Comparator.comparingDouble(i->i.getNrr())).orElse(null);
        
	}

}
