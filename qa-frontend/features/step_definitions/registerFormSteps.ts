import { Given, When, Then, Before, After, setDefaultTimeout } from '@cucumber/cucumber';
import { expect, Browser, Page, chromium, Locator } from '@playwright/test';

setDefaultTimeout(20 * 1000); // Set default timeout to 20 seconds

let browser: Browser;
let page: Page;
const FRONTEND_URL = 'http://localhost:3000'; // Assuming frontend runs on port 3000

Before(async () => {
  browser = await chromium.launch();
  page = await browser.newPage();
});

After(async () => {
  await page.close();
  await browser.close();
});

Given('I am on the register page', async () => {
  await page.goto(FRONTEND_URL);
});

// This is the new helper function to get a specific user list item
const getUserListItem = (name: string, email: string): Locator => {
    // The locator should find the list item that contains both the name and the email
    return page.locator('ul.space-y-4 li').filter({ has: page.locator(`p.font-bold:text("${name}")`) }).filter({ has: page.locator(`p.text-gray-600:text("${email}")`) });
};


Given('I have a registered user with name {string}, email {string}, and password {string}', async (name: string, email: string, password: string) => {
  await page.goto(FRONTEND_URL);
  await page.fill('input#name', name);
  await page.fill('input#email', email);
  await page.fill('input#password', password);
  await page.click('button:has-text("Add Register")');
  // Use the new helper function for a more specific check
  await expect(getUserListItem(name, email)).toBeVisible();
});

When('I fill in {string} with {string}', async (field: string, value: string) => {
  await page.fill(`input#${field}`, value);
});

When('I click the {string} button', async (buttonText: string) => {
  await page.click(`button:has-text("${buttonText}")`);
});

When('I click the {string} button for {string} with email {string}', async (buttonText: string, userName: string, userEmail: string) => {
  // Use the new helper function to get a specific user list item
  await getUserListItem(userName, userEmail).getByRole('button', { name: buttonText }).click();
});

Then('I should see "{string}" with email "{string}" in the list of registered users', async (name: string, email: string) => {
  // Use the new helper function for a more specific check
  await expect(getUserListItem(name, email)).toBeVisible();
});

Then('I should not see "{string}" with email "{string}" in the list of registered users', async (name: string, email: string) => {
  // Use the new helper function for a more specific check
  await expect(getUserListItem(name, email)).toBeHidden();
});

Then('I should see a validation error for {string}', async (field: string) => {
  // This is a generic check. Depending on the actual validation implementation,
  // this might need to be more specific (e.g., checking for specific error messages or styles).
  const inputElement = page.locator(`input#${field}`);
  // Check for HTML5 validation message
  const validationMessage = await inputElement.evaluate((el: HTMLInputElement) => el.validationMessage);
  expect(validationMessage).not.toBe('');
});