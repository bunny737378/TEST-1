package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hv6 {
    public final Context a;
    public iv6 b;
    public Object c;
    public pe8 d;
    public final Map e;
    public yb3 f;
    public yb3 g;
    public yb3 h;
    public hj9 i;
    public ytf j;
    public vnd k;
    public bpb l;
    public Object m;

    public hv6(kv6 kv6Var, Context context) {
        this.a = context;
        this.b = kv6Var.r;
        this.c = kv6Var.b;
        this.d = kv6Var.c;
        this.e = kv6Var.d;
        jv6 jv6Var = kv6Var.q;
        this.f = jv6Var.a;
        this.g = jv6Var.b;
        this.h = jv6Var.c;
        this.i = kv6Var.l;
        this.j = jv6Var.d;
        this.k = jv6Var.e;
        this.l = jv6Var.f;
        this.m = kv6Var.p;
    }

    public final kv6 a() {
        x25 x25Var;
        Object obj = this.c;
        if (obj == null) {
            obj = yja.a;
        }
        Object obj2 = obj;
        pe8 pe8Var = this.d;
        Boolean bool = Boolean.FALSE;
        Map mapQ = this.e;
        if (e77.i(mapQ, bool)) {
            mapQ.getClass();
            mapQ = i53.Q(bki.g(mapQ));
        } else if (mapQ == null) {
            throw new AssertionError();
        }
        Map map = mapQ;
        map.getClass();
        iv6 iv6Var = this.b;
        mb5 mb5Var = iv6Var.a;
        iv6Var.getClass();
        this.b.getClass();
        this.b.getClass();
        yb3 yb3Var = this.f;
        if (yb3Var == null) {
            this.b.getClass();
            yb3Var = ip4.q;
        }
        yb3 yb3Var2 = yb3Var;
        yb3 yb3Var3 = this.g;
        if (yb3Var3 == null) {
            yb3Var3 = this.b.b;
        }
        yb3 yb3Var4 = yb3Var3;
        yb3 yb3Var5 = this.h;
        if (yb3Var5 == null) {
            yb3Var5 = this.b.c;
        }
        yb3 yb3Var6 = yb3Var5;
        hj9 hj9Var = this.i;
        ytf ytfVar = this.j;
        if (ytfVar == null) {
            ytfVar = this.b.d;
        }
        ytf ytfVar2 = ytfVar;
        vnd vndVar = this.k;
        if (vndVar == null) {
            this.b.getClass();
            vndVar = vnd.t;
        }
        vnd vndVar2 = vndVar;
        bpb bpbVar = this.l;
        if (bpbVar == null) {
            this.b.getClass();
            bpbVar = bpb.q;
        }
        bpb bpbVar2 = bpbVar;
        Object obj3 = this.m;
        if (obj3 instanceof v25) {
            x25Var = new x25(i53.Q(((v25) obj3).a));
        } else {
            if (!(obj3 instanceof x25)) {
                throw new AssertionError();
            }
            x25Var = (x25) obj3;
        }
        x25 x25Var2 = x25Var;
        jv6 jv6Var = new jv6(this.f, this.g, this.h, this.j, this.k, this.l);
        iv6 iv6Var2 = this.b;
        Context context = this.a;
        ru1 ru1Var = ru1.u;
        return new kv6(context, obj2, pe8Var, map, mb5Var, yb3Var2, yb3Var4, yb3Var6, ru1Var, ru1Var, ru1Var, hj9Var, ytfVar2, vndVar2, bpbVar2, x25Var2, jv6Var, iv6Var2);
    }

    public final v25 b() {
        Object obj = this.m;
        if (obj instanceof v25) {
            return (v25) obj;
        }
        if (!(obj instanceof x25)) {
            throw new AssertionError();
        }
        v25 v25Var = new v25((x25) obj);
        this.m = v25Var;
        return v25Var;
    }

    public final void c(wsf wsfVar) {
        this.j = new izc(wsfVar);
    }

    public hv6(Context context) {
        this.a = context;
        this.b = iv6.f;
        this.c = null;
        this.d = null;
        this.e = np4.q;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = x25.b;
    }
}
