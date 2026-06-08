package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class SearchResultsPage {
    private WebDriver driver;

    @FindBy(css = "h1[class*='search-results-header']")
    private WebElement searchResultsHeader;

    @FindBy(css = "span[@class='result-count']")
    private WebElement resultCount;

    @FindBy(css = "div[class*='search-result-item']")
    private List<WebElement> searchResultItems;

    @FindBy(xpath = "//span[@class='result-title']")
    private List<WebElement> resultTitles;

    @FindBy(xpath = "//span[@class='result-price']")
    private List<WebElement> resultPrices;

    @FindBy(xpath = "//div[@class='no-results-message']")
    private WebElement noResultsMessage;

    @FindBy(xpath = "//input[@id='search-filter']")
    private WebElement searchFilterInput;

    @FindBy(xpath = "//select[@id='sort-results']")
    private WebElement sortDropdown;

    @FindBy(xpath = "//button[contains(text(), 'Refine Search')]")
    private WebElement refineSearchButton;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public int getSearchResultCount() {
        return searchResultItems.size();
    }

    public String getSearchResultHeaderText() {
        return searchResultsHeader.getText();
    }

    public String getTotalResultCount() {
        return resultCount.getText();
    }

    public void clickResultByIndex(int index) {
        if (index < searchResultItems.size()) {
            searchResultItems.get(index).click();
        }
    }

    public String getResultTitleByIndex(int index) {
        if (index < resultTitles.size()) {
            return resultTitles.get(index).getText();
        }
        return "";
    }

    public String getResultPriceByIndex(int index) {
        if (index < resultPrices.size()) {
            return resultPrices.get(index).getText();
        }
        return "";
    }

    public void sortBy(String sortOption) {
        org.openqa.selenium.support.ui.Select select = 
            new org.openqa.selenium.support.ui.Select(sortDropdown);
        select.selectByVisibleText(sortOption);
    }

    public void filterSearch(String filterText) {
        searchFilterInput.clear();
        searchFilterInput.sendKeys(filterText);
    }

    public void clickRefineSearch() {
        refineSearchButton.click();
    }

    public boolean isNoResultsMessageDisplayed() {
        try {
            return noResultsMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getNoResultsMessage() {
        try {
            return noResultsMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean areSearchResultsDisplayed() {
        return searchResultItems.size() > 0;
    }

    public List<String> getAllResultTitles() {
        List<String> titles = new java.util.ArrayList<>();
        for (WebElement title : resultTitles) {
            titles.add(title.getText());
        }
        return titles;
    }
}
