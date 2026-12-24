#include "array/stack.h"
// #include "linked_list/stack.h"
#include <iostream>
#include <string>

int main() {
  // linked_list::Stack<std::string> stack;
  array::Stack<std::string> stack;
  std::string word;
  while (true) {
    std::cin >> word;
    if (word == "-") {
      std::cout << stack.Pop() << " ";
    } else {
      stack.Push(word);
    }
  }
  return 0;
}