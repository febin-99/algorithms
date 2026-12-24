#ifndef LINKED_LIST_STACK_H
#define LINKED_LIST_STACK_H

#include <cstddef>
#include <stdexcept>

namespace linked_list {

template <class T> class Stack {
public:
  Stack() = default;

  void Push(T const &value) {
    auto *const tmp = head_;
    head_ = new Node(value);
    head_->next = tmp;
  }

  T Pop() {
    if (IsEmpty()) {
      throw std::runtime_error("Stack underflow.");
    }
    auto value = head_->data;
    auto tmp = head_;
    head_ = head_->next;    
    delete tmp;
    return value;
  }

  bool IsEmpty() { return head_ == nullptr; }

private:
  struct Node {
    Node(T value) : data{value} {}
    T data;
    Node *next;
  };
  Node *head_{nullptr};
};

} // namespace linked_list

#endif // LINKED_LIST_STACK_H