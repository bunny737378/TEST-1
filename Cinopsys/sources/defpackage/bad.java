package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class bad {
    public final br6 a;
    public final String b;
    public final pa6 c;
    public final ead d;
    public final xe8 e;
    public iu1 f;

    public bad(bm2 bm2Var) {
        br6 br6Var = (br6) bm2Var.t;
        if (br6Var == null) {
            ds.r("url == null");
            throw null;
        }
        this.a = br6Var;
        this.b = (String) bm2Var.u;
        na6 na6Var = (na6) bm2Var.v;
        na6Var.getClass();
        this.c = i53.k(na6Var);
        this.d = (ead) bm2Var.w;
        this.e = (xe8) bm2Var.x;
    }

    public final bm2 a() {
        bm2 bm2Var = new bm2(false);
        bm2Var.t = this.a;
        bm2Var.u = this.b;
        bm2Var.w = this.d;
        bm2Var.x = this.e;
        bm2Var.v = i53.m(this.c);
        return bm2Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        pa6 pa6Var = this.c;
        if (pa6Var.size() != 0) {
            sb.append(", headers=[");
            Iterator it = pa6Var.iterator();
            int i = 0;
            while (true) {
                g2 g2Var = (g2) it;
                if (!g2Var.hasNext()) {
                    sb.append(']');
                    break;
                }
                Object next = g2Var.next();
                int i2 = i + 1;
                if (i < 0) {
                    bn1.b0();
                    throw null;
                }
                k3b k3bVar = (k3b) next;
                String str = (String) k3bVar.q;
                String str2 = (String) k3bVar.t;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (mhk.m(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i = i2;
            }
        }
        xe8 xe8Var = xe8.N;
        xe8 xe8Var2 = this.e;
        if (!e77.i(xe8Var2, xe8Var)) {
            sb.append(", tags=");
            sb.append(xe8Var2);
        }
        sb.append('}');
        return sb.toString();
    }
}
