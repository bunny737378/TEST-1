package defpackage;

import android.content.Context;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ezc {
    public final boolean a;
    public final List b;
    public int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ezc(si siVar, vgl vglVar, uyc uycVar, boolean z) {
        List<Proxy> listSelect;
        List listJ;
        vglVar.getClass();
        this.d = siVar;
        this.e = vglVar;
        this.f = uycVar;
        this.a = z;
        this.b = mp4.q;
        this.g = new ArrayList();
        br6 br6Var = siVar.h;
        uycVar.w.getClass();
        URI uriI = br6Var.i();
        if (uriI.getHost() == null) {
            listJ = ohk.j(new Proxy[]{Proxy.NO_PROXY});
        } else {
            try {
                listSelect = siVar.g.select(uriI);
            } catch (IllegalArgumentException unused) {
                listSelect = null;
            }
            listJ = (listSelect == null || listSelect.isEmpty()) ? ohk.j(new Proxy[]{Proxy.NO_PROXY}) : ohk.i(listSelect);
        }
        this.b = listJ;
        this.c = 0;
        dz4 dz4Var = ((uyc) this.f).w;
        List list = this.b;
        dz4Var.getClass();
        list.getClass();
    }

    public static ezc b(ezc ezcVar, int i, kv6 kv6Var, int i2) {
        if ((i2 & 1) != 0) {
            i = ezcVar.c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            kv6Var = (kv6) ezcVar.e;
        }
        wsf wsfVar = (wsf) ezcVar.f;
        return new ezc((kv6) ezcVar.d, ezcVar.b, i3, kv6Var, wsfVar, (pp6) ezcVar.g, ezcVar.a);
    }

    public final void a(kv6 kv6Var, b67 b67Var) {
        Context context = kv6Var.a;
        kv6 kv6Var2 = (kv6) this.d;
        if (context != kv6Var2.a) {
            fn2.e(b67Var, "' cannot modify the request's context.", "Interceptor '");
            return;
        }
        if (kv6Var.b == yja.a) {
            fn2.e(b67Var, "' cannot set the request's data to null.", "Interceptor '");
        } else if (kv6Var.c != kv6Var2.c) {
            fn2.e(b67Var, "' cannot modify the request's target.", "Interceptor '");
        } else {
            if (kv6Var.m == kv6Var2.m) {
                return;
            }
            fn2.e(b67Var, "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.", "Interceptor '");
        }
    }

    public final boolean c() {
        return this.c < this.b.size() || !((ArrayList) this.g).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(la3 la3Var) {
        czc czcVar;
        b67 b67Var;
        int i = this.c;
        if (la3Var instanceof czc) {
            czcVar = (czc) la3Var;
            int i2 = czcVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                czcVar.y = i2 - Integer.MIN_VALUE;
            } else {
                czcVar = new czc(this, la3Var);
            }
        } else {
            czcVar = new czc(this, la3Var);
        }
        Object obj = czcVar.w;
        int i3 = czcVar.y;
        if (i3 == 0) {
            d26.N(obj);
            b67 b67Var2 = (b67) this.b.get(i);
            ezc ezcVarB = b(this, i + 1, null, 6);
            czcVar.v = b67Var2;
            czcVar.y = 1;
            Object objA = b67Var2.a(ezcVarB, czcVar);
            Object obj2 = jc3.q;
            if (objA == obj2) {
                return obj2;
            }
            b67Var = b67Var2;
            obj = objA;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b67Var = czcVar.v;
            d26.N(obj);
        }
        pv6 pv6Var = (pv6) obj;
        a(pv6Var.b(), b67Var);
        return pv6Var;
    }

    public ezc(kv6 kv6Var, List list, int i, kv6 kv6Var2, wsf wsfVar, pp6 pp6Var, boolean z) {
        this.d = kv6Var;
        this.b = list;
        this.c = i;
        this.e = kv6Var2;
        this.f = wsfVar;
        this.g = pp6Var;
        this.a = z;
    }
}
