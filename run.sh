#!/bin/bash

#this script runs my Internship Scraper one time.
#cron runs this script every 30 minutes.

#go to the folder this script is in (the project folder), so the program can find the data folder
#$0 = this script's path, dirname = the folder it's in
cd "$(dirname "$0")"

#print the date and time so I can see when each run happened in the logs
date

#learned how to write cron jobs (including the schedule line) from https://cronitor.io/guides/cron-jobs
#run Main using Java 25
#target/classes = my compiled code
# gson-2.11.0.jar = the Gson library
$(/usr/libexec/java_home -v 25)/bin/java -cp target/classes:$HOME/.m2/repository/com/google/code/gson/gson/2.11.0/gson-2.11.0.jar Main
