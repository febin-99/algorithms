
#ifndef STACK_H
#define STACK_H

#include <cassert>
#include <cstddef>
#include <stdexcept>

namespace array {

template <class T> class Stack {
public:
  Stack(std::size_t size = 1) {
    array_ = new T[size];
    size_ = std::move(size);
  }

  void Push(T const &value) {
    if (count_ == size_) {
      Resize(2 * size_);
    }
    array_[count_++] = value;
  }

  T Pop() {
    if (count_ == 0) {
      throw std::runtime_error("Stack underflow");
    }
    auto item = array_[--count_];
    if(count_ <= size_/4)
    {
      Resize(size_/4);
    }
    return item;
  }

  bool IsEmpty() { return count_ == size_; }

  ~Stack() { delete[] array_; }

private:
  T *array_;
  std::size_t size_;
  std::size_t count_{0};

  void Resize(std::size_t size) {
    auto tmp_array = new T[size];
    for (auto i = 0; i < count_; i++) {
      tmp_array[i] = array_[i];
    }
    size_ = size;
    delete[] array_;
    array_ = tmp_array;
  }
};

} // namespace array

#endif // STACK_H
