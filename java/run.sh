#!/bin/bash

# usage ./rus.sh 2_AddTwoNumber

rm -rf out

javac -sourcepath . -d out "$1"/Solution.java && java -cp out Solution
