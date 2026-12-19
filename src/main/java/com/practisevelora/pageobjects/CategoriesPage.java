package com.practisevelora.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CategoriesPage extends BasePage {
    private static final String CATALOG_URL = "https://platform-cyan-pi.vercel.app/sandbox/velora";

    private final By categoriesDropdownLocator = By.xpath("//select[@data-testid='category-filter']");
    private final By allCategoriesLocator = By.xpath("//select[@data-testid='category-filter']/option[@value='ALL']");
    private final By techLocator = By.xpath("//select[@data-testid='category-filter']/option[@value='Tech']");
    private final By audioLocator = By.xpath("//select[@data-testid='category-filter']/option[@value='Audio']");
    private final By accessoriesLocator = By.xpath("//select[@data-testid='category-filter']/option[@value='Accessories']");
    private final By productCategoryBadgesLocator = By.xpath("//div[starts-with(@data-testid, 'product-card-')]//a[img]/following-sibling::span[1]");

    public CategoriesPage(WebDriver driver) {
        super(driver);
    }

    public void visit() {
        super.visit(CATALOG_URL);
    }

    public void selectAllCategories() {
        waitForClickable(categoriesDropdownLocator).click();
        waitForClickable(allCategoriesLocator).click();
    }

    public void selectTechCategory() {
        waitForClickable(categoriesDropdownLocator).click();
        waitForClickable(techLocator).click();
    }

    public void selectAudioCategory() {
        waitForClickable(categoriesDropdownLocator).click();
        waitForClickable(audioLocator).click();
    }

    public void selectAccessoriesCategory() {
        waitForClickable(categoriesDropdownLocator).click();
        waitForClickable(accessoriesLocator).click();
    }

    public List<String> getDisplayedProductCategories() {
        waitForElement(productCategoryBadgesLocator);
        return driver.findElements(productCategoryBadgesLocator)
                .stream()
                .map(WebElement::getText)
                .toList();
    }
}
