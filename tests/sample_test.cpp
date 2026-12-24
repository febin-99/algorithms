#include <gtest/gtest.h>
#include "array/stack.h"
#include <string>

TEST(TestStack, Sanity) {
    array::Stack<std::string> stack;
    stack.Push("5");
    EXPECT_EQ(stack.Pop(), "5");
}