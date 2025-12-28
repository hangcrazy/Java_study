#!/bin/bash


# 编译 HelloJNI.c 文件
gcc -I"D:/Java/jdk-17/include" -I"D:/Java/jdk-17/include/darwin" -shared -o libhello.dylib HelloJNI.c

# 把生成的 libhello.dylib 文件拷贝到当前目录
cp libhello.dylib .