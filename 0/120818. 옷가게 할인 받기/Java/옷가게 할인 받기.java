class Solution {
    public int solution(int price) {
        int answer = price >= 500000 ? (int)(price*0.80):
                     price >= 300000 ? (int)(price*0.90):
                     price >= 100000 ? (int)(price*0.95):
                     price;
        return answer;
    }
}