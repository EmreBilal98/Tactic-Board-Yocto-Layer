cmake_minimum_required(VERSION 3.16)

project(myQTApp LANGUAGES CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Qt6 Widgets modülü gerekli
find_package(Qt6 COMPONENTS Widgets REQUIRED)

# Uygulama kaynakları
qt_add_executable(myQTApp
    myQTApp.cpp
)

# Bağlanacak Qt6 modülleri
target_link_libraries(myQTApp PRIVATE
    Qt6::Widgets
)
