class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        #check rows
        for row in range(len(board)):
            my_set = set()
            for column in range(len(board[row])):
                num = board[row][column]

                if num == ".":
                    continue

                if num in my_set:
                    return False

                my_set.add(num)

        #check columns
        for column in range(len(board[0])):
            my_set = set()
            for row in range(len(board)):
                num = board[row][column]

                if num == ".":
                    continue

                if num in my_set:
                    return False

                my_set.add(num)

        
        #check 3x3
        for box_rows in range(0, len(board), 3):
            for box_columns in range(0, len(board[row]), 3):
                my_set = set()

                for row in range(box_rows, box_rows+3):
                    for column in range(box_columns, box_columns+3):

                        num = board[row][column]

                        if num == ".":
                            continue
                        if num in my_set:
                            return False

                        my_set.add(num)

        return True











        
