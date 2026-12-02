class Solution {
public:
    bool isValid(char c) {
        bool first = 'A' <= c && c <= 'Z';
        bool second = 'a' <= c && c <= 'z';
        bool third = '0' <= c && c <= '9';
        return first || second || third;
    }
    bool isPalindrome(string s) {
        const int n = (int) (s.size());
        int ptr1 = 0;
        int ptr2 = n - 1;

        while (ptr1 < ptr2) {
            while (ptr1 < n && !isValid(s[ptr1])) {
                ptr1++;
            }
            while (ptr2 >= 0 && !isValid(s[ptr2])) {
                ptr2--;
            }

            if (ptr1 >= ptr2) return true;

            if (tolower(s[ptr1]) != tolower(s[ptr2])) return false;
            ptr1++; ptr2--;
        }
        return true;


    }
};
