package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m3l implements x3l {
    public final dzk a;

    public m3l(dyk dykVar, dzk dzkVar) {
        this.a = dzkVar;
    }

    public static m3l j(dyk dykVar, dzk dzkVar) {
        return new m3l(dykVar, dzkVar);
    }

    @Override // defpackage.x3l
    public final void a(Object obj) {
        t4l t4lVar = ((a1l) obj).zzc;
        if (t4lVar.e) {
            t4lVar.e = false;
        }
        throw lra.k(obj);
    }

    @Override // defpackage.x3l
    public final a1l b() {
        dzk dzkVar = this.a;
        if (dzkVar instanceof a1l) {
            return ((a1l) dzkVar).n();
        }
        u0l u0lVar = (u0l) ((a1l) dzkVar).j(5);
        boolean zH = u0lVar.t.h();
        a1l a1lVar = u0lVar.t;
        if (!zH) {
            return a1lVar;
        }
        a1lVar.getClass();
        p3l.b.a(a1lVar.getClass()).a(a1lVar);
        a1lVar.e();
        return u0lVar.t;
    }

    @Override // defpackage.x3l
    public final boolean c(Object obj) {
        throw lra.k(obj);
    }

    @Override // defpackage.x3l
    public final boolean d(a1l a1lVar, a1l a1lVar2) {
        return a1lVar.zzc.equals(a1lVar2.zzc);
    }

    @Override // defpackage.x3l
    public final void e(Object obj, byte[] bArr, int i, int i2, ie0 ie0Var) {
        a1l a1lVar = (a1l) obj;
        if (a1lVar.zzc == t4l.f) {
            a1lVar.zzc = t4l.b();
        }
        throw lra.k(obj);
    }

    @Override // defpackage.x3l
    public final void f(Object obj, Object obj2) {
        z3l.o(obj, obj2);
    }

    @Override // defpackage.x3l
    public final int g(a1l a1lVar) {
        return a1lVar.zzc.hashCode();
    }

    @Override // defpackage.x3l
    public final void h(Object obj, b0l b0lVar) {
        throw lra.k(obj);
    }

    @Override // defpackage.x3l
    public final int i(a1l a1lVar) {
        t4l t4lVar = a1lVar.zzc;
        int i = t4lVar.d;
        if (i != -1) {
            return i;
        }
        int iE = 0;
        for (int i2 = 0; i2 < t4lVar.a; i2++) {
            int i3 = t4lVar.b[i2] >>> 3;
            rzk rzkVar = (rzk) t4lVar.c[i2];
            int iE2 = ij2.E(8) << 1;
            int iE3 = ij2.E(i3) + ij2.E(16);
            int iE4 = ij2.E(24);
            int iE5 = rzkVar.e();
            iE = lra.e(iE2, iE3, q8k.e(iE5, iE5, iE4), iE);
        }
        t4lVar.d = iE;
        return iE;
    }
}
