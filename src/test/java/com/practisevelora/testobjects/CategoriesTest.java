package com.practisevelora.testobjects;

import com.practisevelora.pageobjects.CategoriesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CategoriesTest extends BaseTest {

    @Test
    public void testFilterByAudioCategory() {
        CategoriesPage categoriesPage = new CategoriesPage(driver);
        categoriesPage.visit();

        categoriesPage.selectAudioCategory();

        List<String> displayedCategories = categoriesPage.getDisplayedProductCategories();
        Assert.assertFalse(displayedCategories.isEmpty(), "Expected at least one product in Audio category");
        for (String category : displayedCategories) {
            Assert.assertEquals(category.toLowerCase(), "audio", "Unexpected product category displayed: " + category);
        }
    }
}
