FROM ubuntu:latest
LABEL authors="mr"

ENTRYPOINT ["top", "-b"]