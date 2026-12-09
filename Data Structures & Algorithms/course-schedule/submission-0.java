class Solution {

    public boolean dfs(int course, List<List<Integer>> adj, Set <Integer> path){
        if (path.contains(course)) return false;

        if(adj.get(course).isEmpty()) return true;

        path.add(course);
        for(int nextCourse : adj.get(course)){
            if(!dfs(nextCourse, adj, path)){
                return false;
            }
        }
        path.remove(course);
        adj.get(course).clear();
    return true;

    }
   

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for (int[] curr : prerequisites){
            int course = curr[0];
            int pre = curr[1];

            adj.get(pre).add(course);
        }
        
        Set <Integer> path = new HashSet<>();

        for (int course = 0; course < numCourses; course ++){
            if(!dfs(course, adj, path))
                return false;
        }
        
        return true;
    }
}
