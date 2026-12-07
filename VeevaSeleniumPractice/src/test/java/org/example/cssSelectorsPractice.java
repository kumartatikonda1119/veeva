package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSelectorsPractice {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
//        By ID	#id	#login-btn
//        By Class	.class	.submit-button
//        Tag + Attribute	tag[attr='val']	input[type='password']
//        Starts With	tag[attr^='val']	input[id^='user_']
//        Ends With	tag[attr$='val']	input[id$='_field']
//        Contains	tag[attr*='val']	a[href*='dashboard']
//        Direct Child	parent > child	div.form > input
    }
}
