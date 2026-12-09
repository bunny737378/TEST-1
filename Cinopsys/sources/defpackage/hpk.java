package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hpk implements mpk {
    public final ink a;

    public hpk(ink inkVar) {
        this.a = inkVar;
    }

    public static hpk b(ink inkVar) {
        return new hpk(inkVar);
    }

    @Override // defpackage.mpk
    public final gok a() {
        ink inkVar = this.a;
        if (inkVar instanceof gok) {
            return ((gok) inkVar).i();
        }
        eok eokVar = (eok) ((gok) inkVar).s(5);
        boolean zG = eokVar.t.g();
        gok gokVar = eokVar.t;
        if (!zG) {
            return gokVar;
        }
        gokVar.getClass();
        jpk.b.a(gokVar.getClass()).c(gokVar);
        gokVar.h();
        return eokVar.t;
    }

    @Override // defpackage.mpk
    public final void c(Object obj) {
        rpk rpkVar = ((gok) obj).zzc;
        if (rpkVar.e) {
            rpkVar.e = false;
        }
        throw lra.k(obj);
    }

    @Override // defpackage.mpk
    public final int d(gok gokVar) {
        return gokVar.zzc.hashCode();
    }

    @Override // defpackage.mpk
    public final void e(Object obj, Object obj2) {
        rn3.g0(obj, obj2);
    }

    @Override // defpackage.mpk
    public final boolean f(Object obj) {
        throw lra.k(obj);
    }

    @Override // defpackage.mpk
    public final boolean g(gok gokVar, gok gokVar2) {
        return gokVar.zzc.equals(gokVar2.zzc);
    }

    @Override // defpackage.mpk
    public final void h(Object obj, byte[] bArr, int i, int i2, ie0 ie0Var) {
        gok gokVar = (gok) obj;
        if (gokVar.zzc == rpk.f) {
            gokVar.zzc = rpk.a();
        }
        throw lra.k(obj);
    }

    @Override // defpackage.mpk
    public final void i(Object obj, ehd ehdVar) {
        throw lra.k(obj);
    }

    @Override // defpackage.mpk
    public final int j(gok gokVar) {
        rpk rpkVar = gokVar.zzc;
        int i = rpkVar.d;
        if (i != -1) {
            return i;
        }
        int iE = 0;
        for (int i2 = 0; i2 < rpkVar.a; i2++) {
            int i3 = rpkVar.b[i2] >>> 3;
            onk onkVar = (onk) rpkVar.c[i2];
            int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i3) * 9;
            int iD = onkVar.d();
            iE = lra.e(1, (tb2.b(iD, 9, 352) >>> 6) + iD, ((352 - iNumberOfLeadingZeros) >>> 6) + 3, iE);
        }
        rpkVar.d = iE;
        return iE;
    }

    @Override // defpackage.mpk
    public final void k(Object obj, hj2 hj2Var, aok aokVar) {
        xe8.H(obj);
        obj.getClass();
        throw new ClassCastException();
    }
}
