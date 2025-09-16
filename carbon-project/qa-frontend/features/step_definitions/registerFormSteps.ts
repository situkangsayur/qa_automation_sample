import { Given, When, Then, Before, After, setDefaultTimeout } from '@cucumber/cucumber';
import { expect, Browser, Page, chromium } from '@playwright/test';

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

Given('I have a registered user with name {string}, email {string}, and password {string}', async (name: string, email: string, password: string) => {
  await page.goto(FRONTEND_URL);
  await page.fill('input#name', name);
  await page.fill('input#email', email);
  await page.fill('input#password', password);
  await page.click('button:has-text("Add Register")');
  await expect(page.getByRole('listitem', { name: `${name} ${email}` })).toBeVisible();
});

When('I fill in {string} with {string}', async (field: string, value: string) => {
  await page.fill(`input#${field}`, value);
});

When('I click the {string} button', async (buttonText: string) => {
  await page.click(`button:has-text("${buttonText}")`);
});

When('I click the {string} button for {string}', async (buttonText: string, userName: string) => {
  await page.getByRole('listitem', { name: userName }).getByRole('button', { name: buttonText }).click();
});

Then('I should see {string} in the list of registered users', async (text: string) => {
  await expect(page.getByRole('listitem', { name: text })).toBeVisible();
});

Then('I should not see {string} in the list of registered users', async (text: string) => {
  await expect(page.getByRole('listitem', { name: text })).toBeHidden();
});

Then('I should see a validation error for {string}', async (field: string) => {
  // This is a generic check. Depending on the actual validation implementation,
  // this might need to be more specific (e.g., checking for specific error messages or styles).
  const inputElement = page.locator(`input#${field}`);
  // Check for HTML5 validation message
  const validationMessage = await inputElement.evaluate((el: HTMLInputElement) => el.validationMessage);
  expect(validationMessage).not.toBe('');
});