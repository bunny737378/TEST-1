package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class psi implements Serializable {
    public static final osi Companion = new osi();
    public final cvg A;
    public final String q;
    public final int t;
    public final x3b u;
    public final String v;
    public final cvg w;
    public final pli x;
    public final pli y;
    public final cvg z;

    public psi(pli pliVar, String str, int i, ArrayList arrayList, x3b x3bVar, String str2, String str3, String str4, String str5) {
        x3bVar.getClass();
        str2.getClass();
        this.q = str;
        this.t = i;
        this.u = x3bVar;
        this.v = str5;
        if (i < 0 || i >= 65536) {
            ds.g(bjb.C(i, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
            throw null;
        }
        this.w = new cvg(new p5h(arrayList, (byte) 1));
        this.x = pliVar;
        this.y = pliVar == null ? pli.u : pliVar;
        this.z = new cvg(new f6a((Object) arrayList, (Object) this, (byte) 13));
        this.A = new cvg(new p5h(this, (byte) 2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || psi.class != obj.getClass()) {
            return false;
        }
        return this.v.equals(((psi) obj).v);
    }

    public final int hashCode() {
        return this.v.hashCode();
    }

    public final String toString() {
        return this.v;
    }
}
