function fn() {
  var env = karate.env || 'dev';
  var config = {};

  // read your properties file
  var props = karate.read('classpath:config.properties');

  config.env = env;
  config.baseUrl = props['base.url'];   // <--- notice the quotes
  karate.log('Base URL from properties:', config.baseUrl);

  // Load DB config from Java class
  var dbConfig = Java.type('db.DbUtility').getDbConfig(env);
  config.db = dbConfig;

  // Load constants from Java class
  var constants = Java.type('constants.ReusableConstants');
  config.timeout = constants.DEFAULT_TIMEOUT;

  return config;
}
