package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class s7d implements ut5 {
    public final /* synthetic */ l8d A;
    public final /* synthetic */ cyf B;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Enum t;
    public final /* synthetic */ int u;
    public final /* synthetic */ b8d v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ kcc x;
    public final /* synthetic */ hc3 y;
    public final /* synthetic */ String z;

    public /* synthetic */ s7d(Enum r1, int i, b8d b8dVar, e4a e4aVar, kcc kccVar, hc3 hc3Var, String str, l8d l8dVar, cyf cyfVar, byte b) {
        this.q = b;
        this.t = r1;
        this.u = i;
        this.v = b8dVar;
        this.w = e4aVar;
        this.x = kccVar;
        this.y = hc3Var;
        this.z = str;
        this.A = l8dVar;
        this.B = cyfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        jw6 jw6VarE0;
        String strL;
        byte b = this.q;
        woi woiVar = woi.a;
        l8d l8dVar = this.A;
        jy1 jy1Var = a13.a;
        String str = this.z;
        hc3 hc3Var = this.y;
        Enum r10 = this.t;
        int i = this.u;
        switch (b) {
            case 0:
                boolean z = false;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Number) obj2).intValue();
                i1f i1fVar = (i1f) r10;
                if ((iIntValue & 3) != 2) {
                    z = true;
                }
                if (uu5Var.Y(iIntValue & 1, z)) {
                    jw6 jw6VarQ0 = vbb.Q0(i1fVar);
                    String strR0 = vbb.R0(i1fVar, uu5Var);
                    int i2 = i + 1;
                    e4a e4aVar = this.w;
                    boolean z2 = !((w7d) e4aVar.getValue()).f.contains(i1fVar);
                    boolean zG = uu5Var.g(e4aVar);
                    kcc kccVar = this.x;
                    boolean zE = zG | uu5Var.e(kccVar.ordinal()) | uu5Var.i(hc3Var) | uu5Var.g(str);
                    b8d b8dVar = this.v;
                    boolean zI = zE | uu5Var.i(b8dVar) | uu5Var.e(i);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        r7d r7dVar = new r7d(kccVar, this.y, b8dVar, this.u, e4aVar, this.B, this.z, (byte) 1);
                        uu5Var.t0(r7dVar);
                        objT = r7dVar;
                    }
                    vbb.V(jw6VarQ0, strR0, i2, z2, (gt5) objT, f8d.c(l8dVar, uu5Var, 1), uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                boolean z3 = false;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                i1f i1fVar2 = (i1f) r10;
                if ((iIntValue2 & 3) != 2) {
                    z3 = true;
                }
                if (uu5Var2.Y(iIntValue2 & 1, z3)) {
                    jw6 jw6VarQ1 = vbb.Q0(i1fVar2);
                    String strR1 = vbb.R0(i1fVar2, uu5Var2);
                    int i3 = i + 1;
                    e4a e4aVar2 = this.w;
                    boolean z4 = !((w7d) e4aVar2.getValue()).g.contains(i1fVar2);
                    boolean zG2 = uu5Var2.g(e4aVar2);
                    kcc kccVar2 = this.x;
                    boolean zE2 = zG2 | uu5Var2.e(kccVar2.ordinal()) | uu5Var2.i(hc3Var) | uu5Var2.g(str);
                    b8d b8dVar2 = this.v;
                    boolean zI2 = zE2 | uu5Var2.i(b8dVar2) | uu5Var2.e(i);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var) {
                        r7d r7dVar2 = new r7d(kccVar2, this.y, b8dVar2, this.u, e4aVar2, this.B, this.z, (byte) 2);
                        uu5Var2.t0(r7dVar2);
                        objT2 = r7dVar2;
                    }
                    vbb.V(jw6VarQ1, strR1, i3, z4, (gt5) objT2, f8d.c(l8dVar, uu5Var2, 1), uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                a1a a1aVar = (a1a) r10;
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                    return woiVar;
                }
                int iOrdinal = a1aVar.ordinal();
                if (iOrdinal == 0) {
                    jw6VarE0 = o7g.e0();
                } else if (iOrdinal == 1) {
                    jw6VarE0 = s6e.G();
                } else if (iOrdinal == 2) {
                    jw6VarE0 = dtk.n();
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return null;
                    }
                    jw6VarE0 = nsh.j();
                }
                int iOrdinal2 = a1aVar.ordinal();
                if (iOrdinal2 == 0) {
                    strL = cg5.l(uu5Var3, -396224491, R.string.watchlist, uu5Var3, false);
                } else if (iOrdinal2 == 1) {
                    strL = cg5.l(uu5Var3, -396222509, R.string.watched, uu5Var3, false);
                } else if (iOrdinal2 == 2) {
                    strL = cg5.l(uu5Var3, -396220556, R.string.calendar, uu5Var3, false);
                } else {
                    if (iOrdinal2 != 3) {
                        throw q8k.g(-396225702, uu5Var3, false);
                    }
                    strL = cg5.l(uu5Var3, -396218605, R.string.dropped, uu5Var3, false);
                }
                String str2 = strL;
                int i4 = i + 1;
                e4a e4aVar3 = this.w;
                boolean z5 = !((w7d) e4aVar3.getValue()).e.contains(a1aVar);
                boolean zG3 = uu5Var3.g(e4aVar3);
                kcc kccVar3 = this.x;
                boolean zE3 = zG3 | uu5Var3.e(kccVar3.ordinal()) | uu5Var3.i(hc3Var) | uu5Var3.g(str);
                b8d b8dVar3 = this.v;
                boolean zI3 = zE3 | uu5Var3.i(b8dVar3) | uu5Var3.e(i);
                Object objT3 = uu5Var3.T();
                if (zI3 || objT3 == jy1Var) {
                    r7d r7dVar3 = new r7d(kccVar3, this.y, b8dVar3, this.u, e4aVar3, this.B, this.z, (byte) 0);
                    uu5Var3.t0(r7dVar3);
                    objT3 = r7dVar3;
                }
                vbb.V(jw6VarE0, str2, i4, z5, (gt5) objT3, f8d.c(l8dVar, uu5Var3, 1), uu5Var3, 0);
                return woiVar;
        }
    }
}
