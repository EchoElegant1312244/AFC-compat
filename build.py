"""Run with Python 3.10+ and Java 21. No mod binaries are redistributed."""
from hashlib import sha256
import json
import os
from pathlib import Path
import subprocess
from tempfile import TemporaryDirectory
from urllib.request import urlopen
from zipfile import ZipFile, ZIP_DEFLATED

os.chdir(Path(__file__).resolve().parent)
mods = list(Path("libs").glob("create-fire-control-*.jar"))
if len(mods) != 1:
    raise SystemExit("Put exactly one original Fire Control JAR in libs. See BUILD.md.")
with ZipFile(mods[0]) as fc:
    if any("ChairSignal.class" in f for f in fc.namelist()):
        raise SystemExit("Provide the original FC JAR, without the V3 patch.")
cache = Path("build/deps")
cache.mkdir(parents=True, exist_ok=True)
deps = json.loads(Path("dependencies.json").read_text())
for name, spec in deps.items():
    target = cache / name
    if not target.exists():
        print("Downloading", name, flush=True)
        with urlopen(spec["url"], timeout=90) as response:
            data = response.read()
        if sha256(data).hexdigest() != spec["sha256"]:
            raise SystemExit(f"Download checksum mismatch for {name}")
        target.write_bytes(data)
    if sha256(target.read_bytes()).hexdigest() != spec["sha256"]:
        raise SystemExit(f"Checksum mismatch for {target}")
sources = sorted(Path("src/main/java").rglob("*.java"))
stubs = sorted(Path("build-support/stubs").glob("*.java"))
cp = os.pathsep.join([str(cache / n) for n in deps if n != "ecj.jar"] + [str(mods[0])])
out = Path("build/afc-compat-1.0.0.jar")
with TemporaryDirectory() as tmp:
    subprocess.run(["java","-jar",str(cache/"ecj.jar"),"-21","-proc:none","-warn:none",
                    "-cp",cp,"-d",tmp,*map(str,stubs + sources)],check=True)
    resources = Path("src/main/resources")
    classes = sorted((Path(tmp)/"dev/afc/compat").rglob("*.class"))
    if not classes:
        raise SystemExit("No addon classes produced")
    with ZipFile(out, "w", ZIP_DEFLATED) as jar:
        for f in sorted(resources.rglob("*")):
            if f.is_file():
                jar.write(f, f.relative_to(resources))
        for f in classes:
            jar.write(f, f.relative_to(tmp))
print("Built", out)
