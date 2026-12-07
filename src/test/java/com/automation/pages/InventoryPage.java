package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class InventoryPage extends BasePage {

    private final Locator pageTitle;
    private final Locator inventoryItems;

    public InventoryPage(Page page) {
        super(page);
        this.pageTitle = page.locator("[data-test='title']");
        this.inventoryItems = page.locator("[data-test='inventory-item']");
    }

    public Locator pageTitle() {
        return pageTitle;
    }

    public Locator inventoryItems() {
        return inventoryItems;
    }
}
