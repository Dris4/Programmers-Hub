# [Bronze V] A + B - 32260 

[문제 링크](https://acmicpc.net/problem/32260) 

### 성능 요약

메모리: 2024 KB, 시간: 0 ms, 언어: C++17, 점수: 100점

### 분류

사칙연산, 구현, 수학

### 제출 일자

2026년 04월 26일 23:52:32

### 문제 설명

<p>Given two non-negative integers $A$ and $B$, compute $A + B$.</p>

### 입력 

 Empty

### 출력 

 Empty

### 구현 상세

<p>You should implement the following procedure:</p>

<pre>int sum(int A, int B)</pre>

<ul>
<li>$A$, $B$: two non-negative integers.</li>
<li>The procedure should return $A + B$.</li>
<li>The procedure is called exactly once.</li>
</ul>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>20</td><td class="subtask-body"><p>$A ≤ 10$; $B ≤ 10$</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>30</td><td class="subtask-body"><p>$B = 0$</p>
</td></tr><tr data-subtask-id="3"><td>3</td><td>50</td><td class="subtask-body"><p>No additional constraints.</p>
</td></tr></tbody></table></div>

### 예제 1

<p>Consider the following call:</p>

<pre>sum(1, 1)</pre>

<p>In this case $A = B = 1$. Hence, the procedure should return $1 + 1 = 2$.</p>

### 예제 2

<p>Consider the following call:</p>

<pre>sum(2, 3)</pre>

<p>In this case $A = 2$ and $B = 3$. The correct return value is $5$.</p>

### 샘플 그레이더

<p>Input format:</p>

<pre>A B</pre>

<p>Output format:</p>

<pre>R</pre>

<p>Here, $R$ is the value returned by <code>sum</code>.</p>

### 첨부

<ul>
<li><a href="https://upload.acmicpc.net/bc956e30-56fc-4901-baa2-99b502a6e5b9/">aplusb.zip</a></li>
</ul>

