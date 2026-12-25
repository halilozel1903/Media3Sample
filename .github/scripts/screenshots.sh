#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
sleep 15
shot mp4 "State: ready"
tap "HLS"
sleep 15
shot hls "State: ready"
