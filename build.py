# -*- coding: utf-8 -*-
import os, zipfile
base = os.path.dirname(os.path.abspath(__file__))
res = os.path.join(base, "res")
classes = os.path.join(base, "classes")
out = os.path.join(base, "finalsword-1.0.0.jar")
if os.path.exists(out):
    os.remove(out)
with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as z:
    for dp, dn, fn in os.walk(res):
        for f in fn:
            p = os.path.join(dp, f)
            z.write(p, os.path.relpath(p, res).replace("\\", "/"))
    for dp, dn, fn in os.walk(classes):
        for f in fn:
            p = os.path.join(dp, f)
            z.write(p, os.path.relpath(p, classes).replace("\\", "/"))
print("jar size", os.path.getsize(out))
