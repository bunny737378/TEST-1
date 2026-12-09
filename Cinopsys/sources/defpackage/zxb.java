package defpackage;

import j$.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zxb implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ zxb(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0185  */
    @Override // defpackage.et5
    public final Object b() {
        i1f i1fVar;
        int iB;
        Collection collection;
        Collection collection2;
        Collection collection3;
        byte b = this.q;
        tp4 tp4Var = tp4.q;
        boolean z = true;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                pxa pxaVar = (pxa) e4aVar.getValue();
                pxaVar.getClass();
                if (pxaVar.b || pxaVar.W || pxaVar.G0.contains(cyb.u)) {
                    return tp4Var;
                }
                h3j h3jVar = pxaVar.r;
                int i = h3jVar.a;
                fch fchVar = fch.w;
                return (i > 0 || h3jVar.d + h3jVar.g > 0) ? ze0.f1(new fch[]{fchVar, fch.v}) : ual.a0(fchVar);
            case 1:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 2:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 3:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 4:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 5:
                lcc lccVar = (lcc) e4aVar.getValue();
                lccVar.getClass();
                a1a a1aVar = lccVar.o0;
                i1f i1fVar2 = lccVar.p0;
                i1f i1fVar3 = lccVar.q0;
                th9 th9Var = lccVar.m0;
                if (lccVar.e0()) {
                    return tp4Var;
                }
                int iOrdinal = th9Var.ordinal();
                if (iOrdinal != 1) {
                    i1fVar = iOrdinal != 2 ? null : i1fVar3;
                } else {
                    i1fVar = i1fVar2;
                }
                int iOrdinal2 = th9Var.ordinal();
                if (iOrdinal2 == 0) {
                    int iOrdinal3 = a1aVar.ordinal();
                    if (iOrdinal3 == 0) {
                        Collection collection4 = lccVar.c;
                        if (collection4 != null) {
                            iB = ((k0) collection4).b();
                        } else {
                            iB = 0;
                        }
                    } else if (iOrdinal3 != 1 || (collection = lccVar.b) == null) {
                        iB = 0;
                    } else {
                        iB = ((k0) collection).b();
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 == 2) {
                        int iOrdinal4 = i1fVar3.ordinal();
                        if (iOrdinal4 == 0) {
                            Collection collection5 = lccVar.j;
                            if (collection5 != null) {
                                iB = ((k0) collection5).b();
                            }
                        } else if (iOrdinal4 == 1) {
                            Collection collection6 = lccVar.l;
                            if (collection6 != null) {
                                iB = ((k0) collection6).b();
                            }
                        } else if (iOrdinal4 == 2 && (collection3 = lccVar.m) != null) {
                            iB = ((k0) collection3).b();
                        }
                    } else if (iOrdinal2 != 3) {
                        qp3.c();
                        return null;
                    }
                    iB = 0;
                } else {
                    int iOrdinal5 = i1fVar2.ordinal();
                    if (iOrdinal5 == 0) {
                        Collection collection7 = lccVar.d;
                        if (collection7 != null) {
                            iB = ((k0) collection7).b();
                        } else {
                            iB = 0;
                        }
                    } else if (iOrdinal5 == 1) {
                        Collection collection8 = lccVar.f;
                        if (collection8 != null) {
                            iB = ((k0) collection8).b();
                        } else {
                            iB = 0;
                        }
                    } else if (iOrdinal5 != 2 || (collection2 = lccVar.i) == null) {
                        iB = 0;
                    } else {
                        iB = ((k0) collection2).b();
                    }
                }
                if (iB == 0) {
                    return tp4Var;
                }
                Set setM0 = cce.m0(fch.u);
                i1f i1fVar4 = i1f.q;
                i1f i1fVar5 = i1f.t;
                if (i1fVar == i1fVar4 || i1fVar == i1fVar5) {
                    setM0.add(fch.q);
                }
                th9 th9Var2 = th9.q;
                if ((th9Var != th9Var2 || a1aVar != a1a.q) && i1fVar != i1fVar5) {
                    z = false;
                }
                mx6 mx6Var = th9Var == th9Var2 ? lccVar.n1 : lccVar.l1;
                if (!z || mx6Var == null || mx6Var.isEmpty()) {
                    return setM0;
                }
                setM0.add(fch.t);
                return setM0;
            case 6:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 7:
                h9c.x(e4aVar, true);
                return woiVar;
            case 8:
                e4aVar.setValue(null);
                return woiVar;
            case 9:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            case 10:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 11:
                return tl8.B(((lcc) e4aVar.getValue()).o0);
            case 12:
                return tl8.B(((lcc) e4aVar.getValue()).p0);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return tl8.B(((lcc) e4aVar.getValue()).q0);
            case 14:
                return tl8.B(((lcc) e4aVar.getValue()).b0);
            case 15:
                return tl8.B(((lcc) e4aVar.getValue()).o);
            case 16:
                return tl8.B(((lcc) e4aVar.getValue()).t);
            case 17:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 18:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 19:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 20:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 21:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 22:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 23:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 24:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 25:
                e4aVar.setValue(Boolean.FALSE);
                return woiVar;
            case 26:
                return Boolean.valueOf(!((lcc) e4aVar.getValue()).e0());
            case 27:
                x3g x3gVar = mbc.a;
                return Float.valueOf(((Number) e4aVar.getValue()).floatValue());
            case 28:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            default:
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
        }
    }
}
