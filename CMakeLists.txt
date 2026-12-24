cmake_minimum_required(VERSION 3.20)
project(algorithms LANGUAGES CXX)

set(CMAKE_CXX_STANDARD 20)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

add_library(algorithms STATIC)

target_sources(algorithms PUBLIC
    src/stack.cpp
)

add_executable(client "${CMAKE_CURRENT_LIST_DIR}/src/main.cpp")

target_link_libraries(client PUBLIC algorithms)

target_include_directories(algorithms PUBLIC "${CMAKE_CURRENT_LIST_DIR}/include")

# Find system-installed GoogleTest / GoogleMock
find_package(GTest REQUIRED)

enable_testing()

add_executable(run_tests tests/sample_test.cpp)
target_link_libraries(run_tests PRIVATE GTest::gtest_main GTest::gmock algorithms)

# Register tests with CTest (and VS Code's Test Explorer)
include(GoogleTest)
gtest_discover_tests(run_tests)
