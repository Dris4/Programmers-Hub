class Solution {
    public int solution(int num1, int num2) {
        int answer = (int)((double)num1/num2*1000);
        return answer;
    }
}

//<메모>
//int형을 그냥 연산자 /로 나눌시 소수점 없이 몫만 나온다.
//반드시 둘 중 하나를 float 또는 double로 바꿔줘야 한다.