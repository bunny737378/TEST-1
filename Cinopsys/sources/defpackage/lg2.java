package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class lg2 {
    public final String a;
    public List b = mp4.q;
    public final ArrayList c = new ArrayList();
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public lg2(String str) {
        this.a = str;
    }

    public final void a(String str, i9e i9eVar, boolean z) {
        str.getClass();
        i9eVar.getClass();
        if (!this.d.add(str)) {
            StringBuilder sbU = lra.u("Element with name '", str, "' is already registered in ");
            sbU.append(this.a);
            throw new IllegalArgumentException(sbU.toString().toString());
        }
        this.c.add(str);
        this.e.add(i9eVar);
        this.f.add(mp4.q);
        this.g.add(Boolean.valueOf(z));
    }
}
