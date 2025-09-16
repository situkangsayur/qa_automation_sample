import { Given, When, Then, BeforeAll, AfterAll } from '@cucumber/cucumber';
import { expect } from 'chai';
import * as chai from 'chai';
import axios from 'axios';
import chaiArrays from 'chai-arrays';

chai.use(chaiArrays);

const apiEndpoint = process.env.API_ENDPOINT ?? 'http://localhost:8080/api/registers';

let response: any; // Change type to any for now, will refine later
let createdRegisterId: string;

BeforeAll(async () => {
  // No agent needed with axios, or configure a default axios instance if necessary
});

AfterAll(async () => {
  // No agent to close with axios
});

Given('the API endpoint is {string}', (endpoint: string) => {
  // apiEndpoint is now a constant, so this step might be redundant or need adjustment
  // For now, we'll keep it as is, assuming apiEndpoint is set via env or defaults
});

Given('I have a register with name {string}, email {string}, and password {string}', async function (name: string, email: string, password: string) {
  const res = await axios.post(`${apiEndpoint}`, { name, email, password });
  expect(res.status).to.equal(201);
  createdRegisterId = res.data.id;
});

When('I send a POST request with body:', async function (docString: string) {
  const body = JSON.parse(docString);
  response = await axios.post(`${apiEndpoint}`, body);
});

When('I send a GET request', async function () {
  response = await axios.get(`${apiEndpoint}`);
});

When('I send a GET request to {string} with the created register ID', async function (path: string) {
  const url = path.replace('{id}', createdRegisterId);
  response = await axios.get(`${apiEndpoint}${url}`);
});

When('I send a PUT request to {string} with the created register ID and body:', async function (path: string, docString: string) {
  const body = JSON.parse(docString);
  const url = path.replace('{id}', createdRegisterId);
  response = await axios.put(`${apiEndpoint}${url}`, body);
});

When('I send a DELETE request to {string} with the created register ID', async function (path: string) {
  const url = path.replace('{id}', createdRegisterId);
  response = await axios.delete(`${apiEndpoint}${url}`);
});

When('I send a GET request to {string}', async function (path: string) {
  try {
    response = await axios.get(`${apiEndpoint}${path}`);
  } catch (error: any) {
    response = error.response;
  }
});

When('I send a PUT request to {string} with body:', async function (path: string, docString: string) {
  const body = JSON.parse(docString);
  try {
    response = await axios.put(`${apiEndpoint}${path}`, body);
  } catch (error: any) {
    response = error.response;
  }
});

When('I send a DELETE request to {string}', async function (path: string) {
  try {
    response = await axios.delete(`${apiEndpoint}${path}`);
  } catch (error: any) {
    response = error.response;
  }
});

Then('the response status code should be {int}', (statusCode: number) => {
  expect(response.status).to.equal(statusCode);
});

Then('the response should contain {string}', (key: string) => {
  expect(response.data).to.have.property(key);
});

Then('the response should contain {string} with value {string}', (key: string, value: string) => {
  expect(response.data).to.have.property(key).to.equal(value);
});

Then('the response should be an array', () => {
  expect(response.data).to.be.an('array');
});

Then('the array should contain at least one item with {string} as {string}', (key: string, value: string) => {
  expect(response.data).to.be.an('array').and.satisfy((arr: any[]) => arr.some(item => item[key] === value));
});