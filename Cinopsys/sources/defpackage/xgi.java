package defpackage;

import android.content.ComponentName;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class xgi {
    public final Context a;
    public final int b;
    public final boolean c;
    public final ch7 d;
    public final int e;
    public final boolean f;
    public final AtomicInteger g;
    public final t27 h;
    public final AtomicBoolean i;
    public final long j;
    public final int k;
    public final boolean l;
    public final Integer m;
    public final ComponentName n;
    public final w1 o;

    public xgi(Context context, int i, boolean z, ch7 ch7Var, int i2, boolean z2, AtomicInteger atomicInteger, t27 t27Var, AtomicBoolean atomicBoolean, long j, int i3, boolean z3, Integer num, ComponentName componentName, w1 w1Var) {
        this.a = context;
        this.b = i;
        this.c = z;
        this.d = ch7Var;
        this.e = i2;
        this.f = z2;
        this.g = atomicInteger;
        this.h = t27Var;
        this.i = atomicBoolean;
        this.j = j;
        this.k = i3;
        this.l = z3;
        this.m = num;
        this.n = componentName;
        this.o = w1Var;
    }

    public static xgi a(xgi xgiVar, int i, AtomicInteger atomicInteger, t27 t27Var, AtomicBoolean atomicBoolean, long j, int i2, Integer num, int i3) {
        return new xgi(xgiVar.a, xgiVar.b, xgiVar.c, xgiVar.d, (i3 & 16) != 0 ? xgiVar.e : i, (i3 & 32) != 0 ? xgiVar.f : true, (i3 & 64) != 0 ? xgiVar.g : atomicInteger, (i3 & 128) != 0 ? xgiVar.h : t27Var, (i3 & 256) != 0 ? xgiVar.i : atomicBoolean, (i3 & 512) != 0 ? xgiVar.j : j, (i3 & 1024) != 0 ? xgiVar.k : i2, (i3 & 4096) != 0 ? xgiVar.l : true, (i3 & 8192) != 0 ? xgiVar.m : num, xgiVar.n, xgiVar.o);
    }

    public final xgi b(t27 t27Var, int i) {
        return a(this, i, null, t27Var, null, 0L, 0, null, 65391);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xgi) {
            xgi xgiVar = (xgi) obj;
            return this.a.equals(xgiVar.a) && this.b == xgiVar.b && this.c == xgiVar.c && this.d == xgiVar.d && this.e == xgiVar.e && this.f == xgiVar.f && this.g.equals(xgiVar.g) && this.h.equals(xgiVar.h) && this.i.equals(xgiVar.i) && this.j == xgiVar.j && this.k == xgiVar.k && this.l == xgiVar.l && e77.i(this.m, xgiVar.m) && e77.i(this.n, xgiVar.n) && this.o == xgiVar.o;
        }
        return false;
    }

    public final int hashCode() {
        int iD = tb2.d((((Integer.hashCode(this.k) + bjb.d((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + tb2.d(bjb.b(this.e, (this.d.hashCode() + tb2.d(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c)) * 31, 31), 31, this.f)) * 31)) * 31)) * 31, 31, this.j)) * 31) - 1) * 31, 31, this.l);
        Integer num = this.m;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        ComponentName componentName = this.n;
        return this.o.hashCode() + ((iHashCode + (componentName != null ? componentName.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TranslationContext(context=" + this.a + ", appWidgetId=" + this.b + ", isRtl=" + this.c + ", layoutConfiguration=" + this.d + ", itemPosition=" + this.e + ", isLazyCollectionDescendant=" + this.f + ", lastViewId=" + this.g + ", parentContext=" + this.h + ", isBackgroundSpecified=" + this.i + ", layoutSize=" + ((Object) ff4.c(this.j)) + ", layoutCollectionViewId=" + this.k + ", layoutCollectionItemId=-1, canUseSelectableGroup=" + this.l + ", actionTargetId=" + this.m + ", actionBroadcastReceiver=" + this.n + ", glanceComponents=" + this.o + ')';
    }
}
