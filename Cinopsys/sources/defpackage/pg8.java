package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pg8 extends kib {
    public final /* synthetic */ byte t;
    public final Object u;

    public /* synthetic */ pg8(Object obj, byte b) {
        this.t = b;
        this.u = obj;
    }

    @Override // defpackage.kib
    public final float a(bl6 bl6Var, float f) {
        gt5 gt5Var;
        int iT0;
        v0b snapshotObserver;
        int iT1;
        switch (this.t) {
            case 0:
                ut5 ut5Var = bl6Var.a;
                if (ut5Var != null) {
                    return ((Number) ut5Var.p(this, Float.valueOf(f))).floatValue();
                }
                og8 og8Var = (og8) this.u;
                if (og8Var.G) {
                    return f;
                }
                o1d o1dVar = new o1d();
                o1dVar.q = og8Var;
                while (true) {
                    cid cidVar = ((og8) o1dVar.q).I;
                    float f2 = Float.NaN;
                    float f3 = (cidVar == null || (iT1 = ze0.T0(cidVar.b, bl6Var)) < 0) ? Float.NaN : cidVar.c[iT1];
                    boolean zIsNaN = Float.isNaN(f3);
                    Object obj = o1dVar.q;
                    if (!zIsNaN) {
                        ((og8) obj).A0(og8Var.K0(), bl6Var);
                        return bl6Var.a(f3, ((og8) o1dVar.q).I0(), og8Var.I0());
                    }
                    og8 og8Var2 = (og8) obj;
                    ut5 ut5Var2 = og8Var2.z;
                    if (ut5Var2 != null && (gt5Var = og8Var2.A) != null && ((Boolean) gt5Var.j(bl6Var)).booleanValue()) {
                        og8 og8Var3 = (og8) o1dVar.q;
                        y3a y3aVar = og8Var3.C;
                        if (y3aVar == null) {
                            long[] jArr = cod.a;
                            y3aVar = new y3a();
                            og8Var3.C = y3aVar;
                        }
                        Object objG = y3aVar.g(bl6Var);
                        if (objG == null) {
                            objG = new mib(og8Var3.L0(), og8Var3, bl6Var);
                            y3aVar.m(bl6Var, objG);
                        }
                        mib mibVar = (mib) objG;
                        mibVar.q = og8Var3.L0();
                        gt gtVar = og8Var.K0().G;
                        if (gtVar != null && (snapshotObserver = gtVar.getSnapshotObserver()) != null) {
                            snapshotObserver.a.d(mibVar, og8.L, new u01((Object) ut5Var2, (Object) o1dVar, (Object) bl6Var, (byte) 26));
                        }
                        ((og8) o1dVar.q).A0(og8Var.K0(), bl6Var);
                        cid cidVar2 = ((og8) o1dVar.q).I;
                        if (cidVar2 != null && (iT0 = ze0.T0(cidVar2.b, bl6Var)) >= 0) {
                            f2 = cidVar2.c[iT0];
                        }
                        if (!Float.isNaN(f2)) {
                            return bl6Var.a(f2, ((og8) o1dVar.q).I0(), og8Var.I0());
                        }
                    }
                    og8 og8VarM0 = ((og8) o1dVar.q).M0();
                    if (og8VarM0 == null) {
                        ((og8) o1dVar.q).A0(og8Var.K0(), bl6Var);
                        return f;
                    }
                    o1dVar.q = og8VarM0;
                }
                break;
            default:
                return f;
        }
    }

    @Override // defpackage.w04
    public final float b() {
        byte b = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                return ((og8) obj).b();
            default:
                return ((gt) obj).getDensity().b();
        }
    }

    @Override // defpackage.kib
    public final dh7 c() {
        byte b = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                og8 og8Var = (og8) obj;
                dh7 dh7VarI0 = og8Var.G ? null : og8Var.I0();
                if (dh7VarI0 == null) {
                    og8Var.K0().Z.b();
                }
                return dh7VarI0;
            default:
                return (gca) ((gt) obj).getRoot().Y.e;
        }
    }

    @Override // defpackage.kib
    public final eh7 d() {
        byte b = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                return ((og8) obj).getLayoutDirection();
            default:
                return ((gt) obj).getLayoutDirection();
        }
    }

    @Override // defpackage.kib
    public final int e() {
        byte b = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                return ((og8) obj).i0();
            default:
                return ((gt) obj).getRoot().Z.p.q;
        }
    }

    @Override // defpackage.w04
    public final float r0() {
        byte b = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                return ((og8) obj).r0();
            default:
                return ((gt) obj).getDensity().r0();
        }
    }
}
