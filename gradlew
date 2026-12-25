#!/usr/bin/env sh

#
# Copyright © 2015-2021 the original authors.
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#      http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.
#

if [ -n "$DEBUG" ]; then
    echo "$@"
fi

args=""
while [ $# -gt 0 ]; do
    case "$1" in
        -D*|[a-zA-Z0-9_-]*) args="$args \"$1\"" ;;
        *) args="$args '$1'" ;;
    esac
    shift
done

eval "gradle $args"
