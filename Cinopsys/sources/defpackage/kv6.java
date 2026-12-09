package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class kv6 {
    public final Context a;
    public final Object b;
    public final pe8 c;
    public final Map d;
    public final mb5 e;
    public final yb3 f;
    public final yb3 g;
    public final yb3 h;
    public final ru1 i;
    public final ru1 j;
    public final ru1 k;
    public final hj9 l;
    public final ytf m;
    public final vnd n;
    public final bpb o;
    public final x25 p;
    public final jv6 q;
    public final iv6 r;

    public kv6(Context context, Object obj, pe8 pe8Var, Map map, mb5 mb5Var, yb3 yb3Var, yb3 yb3Var2, yb3 yb3Var3, ru1 ru1Var, ru1 ru1Var2, ru1 ru1Var3, hj9 hj9Var, ytf ytfVar, vnd vndVar, bpb bpbVar, x25 x25Var, jv6 jv6Var, iv6 iv6Var) {
        this.a = context;
        this.b = obj;
        this.c = pe8Var;
        this.d = map;
        this.e = mb5Var;
        this.f = yb3Var;
        this.g = yb3Var2;
        this.h = yb3Var3;
        this.i = ru1Var;
        this.j = ru1Var2;
        this.k = ru1Var3;
        this.l = hj9Var;
        this.m = ytfVar;
        this.n = vndVar;
        this.o = bpbVar;
        this.p = x25Var;
        this.q = jv6Var;
        this.r = iv6Var;
    }

    public static hv6 a(kv6 kv6Var) {
        Context context = kv6Var.a;
        kv6Var.getClass();
        return new hv6(kv6Var, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kv6)) {
            return false;
        }
        kv6 kv6Var = (kv6) obj;
        return e77.i(this.a, kv6Var.a) && e77.i(this.b, kv6Var.b) && e77.i(this.c, kv6Var.c) && this.d.equals(kv6Var.d) && e77.i(this.e, kv6Var.e) && e77.i(this.f, kv6Var.f) && e77.i(this.g, kv6Var.g) && e77.i(this.h, kv6Var.h) && this.i == kv6Var.i && this.j == kv6Var.j && this.k == kv6Var.k && e77.i(this.l, kv6Var.l) && e77.i(this.m, kv6Var.m) && this.n == kv6Var.n && this.o == kv6Var.o && e77.i(this.p, kv6Var.p) && this.q.equals(kv6Var.q) && e77.i(this.r, kv6Var.r);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        pe8 pe8Var = this.c;
        int iHashCode2 = (this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + bvc.f((iHashCode + (pe8Var == null ? 0 : pe8Var.hashCode())) * 29791, 961, this.d)) * 29791)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        hj9 hj9Var = this.l;
        int iHashCode3 = (iHashCode2 + (hj9Var != null ? hj9Var.hashCode() : 0)) * 31;
        ee2 ee2Var = ee2.P;
        return this.r.hashCode() + ((this.q.hashCode() + bvc.f((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((ee2Var.hashCode() + ((ee2Var.hashCode() + ((ee2Var.hashCode() + iHashCode3) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.p.a)) * 31);
    }

    public final String toString() {
        ee2 ee2Var = ee2.P;
        return "ImageRequest(context=" + this.a + ", data=" + this.b + ", target=" + this.c + ", listener=null, memoryCacheKey=null, memoryCacheKeyExtras=" + this.d + ", diskCacheKey=null, fileSystem=" + this.e + ", fetcherFactory=null, decoderFactory=null, interceptorCoroutineContext=" + this.f + ", fetcherCoroutineContext=" + this.g + ", decoderCoroutineContext=" + this.h + ", memoryCachePolicy=" + this.i + ", diskCachePolicy=" + this.j + ", networkCachePolicy=" + this.k + ", placeholderMemoryCacheKey=" + this.l + ", placeholderFactory=" + ee2Var + ", errorFactory=" + ee2Var + ", fallbackFactory=" + ee2Var + ", sizeResolver=" + this.m + ", scale=" + this.n + ", precision=" + this.o + ", extras=" + this.p + ", defined=" + this.q + ", defaults=" + this.r + ")";
    }
}
