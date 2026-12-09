package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class dik implements koa {
    public final h36 q;
    public final int t;
    public final i60 u;
    public final long v;
    public final long w;

    public dik(h36 h36Var, int i, i60 i60Var, long j, long j2) {
        this.q = h36Var;
        this.t = i;
        this.u = i60Var;
        this.v = j;
        this.w = j2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    public static dik a(h36 h36Var, int i, i60 i60Var) {
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        if (!h36Var.a()) {
            return null;
        }
        fhd fhdVar = (fhd) ehd.w().q;
        boolean z = true;
        if (fhdVar != null) {
            if (!fhdVar.t) {
                return null;
            }
            boolean z2 = fhdVar.u;
            xhk xhkVar = (xhk) h36Var.B.get(i60Var);
            if (xhkVar != null) {
                Object obj = xhkVar.g;
                if (!(obj instanceof nd1)) {
                    return null;
                }
                nd1 nd1Var = (nd1) obj;
                if (nd1Var.N == null || nd1Var.d()) {
                    z = z2;
                } else {
                    c53 c53VarB = b(xhkVar, nd1Var, i);
                    if (c53VarB == null) {
                        return null;
                    }
                    xhkVar.q++;
                    z = c53VarB.u;
                }
            } else {
                z = z2;
            }
        }
        if (z) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jCurrentTimeMillis = 0;
            jElapsedRealtime = 0;
        }
        return new dik(h36Var, i, i60Var, jCurrentTimeMillis, jElapsedRealtime);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x002f A[RETURN] */
    public static c53 b(xhk xhkVar, nd1 nd1Var, int i) {
        e5l e5lVar = nd1Var.N;
        c53 c53Var = e5lVar == null ? null : e5lVar.v;
        if (c53Var != null && c53Var.t) {
            int[] iArr = c53Var.v;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = c53Var.x;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                    if (xhkVar.q < c53Var.w) {
                        return c53Var;
                    }
                } else if (xhkVar.q < c53Var.w) {
                    return c53Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (xhkVar.q < c53Var.w) {
                        return c53Var;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0095 A[PHI: r10
      0x0095: PHI (r10v1 int) = (r10v0 int), (r10v3 int) binds: [B:36:0x0081, B:40:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.koa
    public final void e(nfl nflVar) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        if (this.q.a()) {
            fhd fhdVar = (fhd) ehd.w().q;
            if (fhdVar == null || fhdVar.t) {
                xhk xhkVar = (xhk) this.q.B.get(this.u);
                if (xhkVar != null) {
                    Object obj = xhkVar.g;
                    if (obj instanceof nd1) {
                        nd1 nd1Var = (nd1) obj;
                        int i5 = 0;
                        boolean z = this.v > 0;
                        short s = nd1Var.I;
                        int i6 = 100;
                        if (fhdVar != null) {
                            z &= fhdVar.u;
                            int i7 = fhdVar.v;
                            int i8 = fhdVar.w;
                            i = fhdVar.q;
                            if (nd1Var.N != null && !nd1Var.d()) {
                                c53 c53VarB = b(xhkVar, nd1Var, this.t);
                                if (c53VarB == null) {
                                    return;
                                }
                                boolean z2 = c53VarB.u && this.v > 0;
                                i8 = c53VarB.w;
                                z = z2;
                            }
                            i3 = i7;
                            i2 = i8;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        h36 h36Var = this.q;
                        int iElapsedRealtime = -1;
                        if (nflVar.j()) {
                            i4 = 0;
                        } else if (nflVar.d) {
                            i4 = i6;
                            i5 = -1;
                        } else {
                            Exception excG = nflVar.g();
                            if (excG instanceof h60) {
                                Status status = ((h60) excG).q;
                                i6 = status.q;
                                x43 x43Var = status.v;
                                if (x43Var == null) {
                                    i4 = i6;
                                    i5 = -1;
                                } else {
                                    i5 = x43Var.t;
                                    i4 = i6;
                                }
                            } else {
                                i4 = 101;
                                i5 = -1;
                            }
                        }
                        if (z) {
                            long j3 = this.v;
                            long j4 = this.w;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = jCurrentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        eik eikVar = new eik(new yl9(this.t, i4, i5, j, j2, null, null, s, iElapsedRealtime), i, i3, i2);
                        cjk cjkVar = h36Var.E;
                        cjkVar.sendMessage(cjkVar.obtainMessage(18, eikVar));
                    }
                }
            }
        }
    }
}
