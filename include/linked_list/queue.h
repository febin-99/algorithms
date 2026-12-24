#ifndef LINKED_LIST_QUEUE_H
#define LINKED_LIST_QUEUE_H

#include <cstddef>
#include <stdexcept>

namespace linked_list {

template <class T> class Queue {

public:
  Queue() = default;

  void Enqueue(T const &value) {
    auto tmp = last_;
    last_ = new Node(value);
    size_++;
    if (IsEmpty()) {
      first_ = last_;
      return;
    }
    tmp->next = last_;
  }

  T Pop() {
    if (IsEmpty()) {
      throw std::runtime_error("Queue underflow");
    }
    auto item = first_;
    first_ = first_->next;
    size_--;
    auto value = item->data;
    delete item;
    if(IsEmpty())
    {
        last_ = nullptr;
    }
    return value;
  }

  bool IsEmpty() { return first_ == nullptr; }

private:
  struct Node {
    Node(T const &value) : data{value} {}
    T data;
    Node *next;
  };
  Node *first_{nullptr};
  Node *last_{nullptr};
  std::size_t size_{0};
};

} // namespace linked_list

#endif // LINKED_LIST_QUEUE_H