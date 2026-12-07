#!/bin/bash
if test x$BASH_VERSINFO = x
then
echo $0 should be used as bash $0
exit 1
fi
str='                                                                                   '
datestr=`env LC_NAME=us_EN.UTF-8 date +"%a %b %d %T %Z %Y"`
strlen=${#str}
datelen=${#datestr}
half=6
newdate='/*'"${str:0:$half}$datestr${str:$half+$datelen:$strlen}"'*/'

for inname in $*
do
tmpname=`mktemp  "$inname-tmpXXXXXX"`

mv "$inname" "$tmpname"

(cat<<EOF
/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
$newdate
EOF
cat "$tmpname") >"$inname"
rm "$tmpname"
done