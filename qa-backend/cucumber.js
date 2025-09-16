const common = `
  --require-module ts-node/register
  --require features/step_definitions/registerSteps.ts
  --format json:reports/cucumber_report.json
`;

module.exports = {
  default: common + ' --tags "not @skip"',
  wip: common + ' --tags "@wip"',
};