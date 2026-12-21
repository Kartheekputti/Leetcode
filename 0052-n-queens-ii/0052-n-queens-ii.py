class Solution:
    def totalNQueens(self, n):
        count=[0]
        board=[-1]*n

        def isSafe(row, col):
            for i in range(row):
                if board[i]==col or abs(board[i]-col) == abs(i-row):
                    return False
            return True

        def solve(row):
            if row==n:
                count[0]+=1
                return

            for col in range(n):
                if isSafe(row, col):
                    board[row]=col
                    solve(row+1)
                    board[row]=-1

        solve(0)
        return count[0]