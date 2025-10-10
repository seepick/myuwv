function fn() {
    karate.configure('connectTimeout', 5000);
    karate.configure('readTimeout', 5000);

    var config = {
        baseUrl : 'http://localhost:8090',
        globalVal: 'globalValValue'
    };

    return config;
}
