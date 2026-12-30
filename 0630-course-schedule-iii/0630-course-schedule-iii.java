class Solution {
    public int scheduleCourse(int[][] courses) {
        Arrays.sort(courses,(a,b)-> a[1]-b[1]);
        int totaltime=0,course=0,n=courses.length;
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());

        for(int i=0;i<n;i++){
            if(courses[i][0]>courses[i][1]) continue;
            else{
                if(totaltime+courses[i][0]<=courses[i][1]){
                    totaltime +=courses[i][0];
                    course++;
                    pq.add(courses[i][0]);
                }
                else{
                    if(pq.peek()>courses[i][0]){
                        int val=pq.remove();
                        totaltime -=val;
                        totaltime +=courses[i][0];
                        pq.add(courses[i][0]);
                    }
                }
            }
        }
        return pq.size();
    }
}