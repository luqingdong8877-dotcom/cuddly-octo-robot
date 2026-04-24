const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot9b66e2fb/",
            name: "springboot9b66e2fb",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot9b66e2fb/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "青少年素质教育选课系统"
        } 
    }
}
export default base
