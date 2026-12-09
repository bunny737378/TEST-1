package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hhk implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ o1d t;
    public final /* synthetic */ qyc u;
    public final /* synthetic */ o1d v;
    public final /* synthetic */ o1d w;

    public /* synthetic */ hhk(qyc qycVar, o1d o1dVar, o1d o1dVar2, o1d o1dVar3) {
        this.u = qycVar;
        this.t = o1dVar;
        this.v = o1dVar2;
        this.w = o1dVar3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws IOException {
        byte b = this.q;
        woi woiVar = woi.a;
        o1d o1dVar = this.w;
        o1d o1dVar2 = this.v;
        qyc qycVar = this.u;
        o1d o1dVar3 = this.t;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue != 21589) {
                    return woiVar;
                }
                if (jLongValue >= 1) {
                    byte b2 = qycVar.readByte();
                    boolean z = (b2 & 1) == 1;
                    boolean z2 = (b2 & 2) == 2;
                    boolean z3 = (b2 & 4) == 4;
                    long j = z ? 5L : 1L;
                    if (z2) {
                        j += 4;
                    }
                    if (z3) {
                        j += 4;
                    }
                    if (jLongValue >= j) {
                        if (z) {
                            o1dVar3.q = Integer.valueOf(qycVar.m());
                        }
                        if (z2) {
                            o1dVar2.q = Integer.valueOf(qycVar.m());
                        }
                        if (!z3) {
                            return woiVar;
                        }
                        o1dVar.q = Integer.valueOf(qycVar.m());
                        return woiVar;
                    }
                    w46.k("bad zip: extended timestamp extra too short");
                } else {
                    w46.k("bad zip: extended timestamp extra too short");
                }
                return null;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 != 1) {
                    return woiVar;
                }
                if (o1dVar3.q != null) {
                    w46.k("bad zip: NTFS extra attribute tag 0x0001 repeated");
                } else {
                    if (jLongValue2 == 24) {
                        o1dVar3.q = Long.valueOf(qycVar.p());
                        o1dVar2.q = Long.valueOf(qycVar.p());
                        o1dVar.q = Long.valueOf(qycVar.p());
                        return woiVar;
                    }
                    w46.k("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                }
                return null;
        }
    }

    public /* synthetic */ hhk(o1d o1dVar, qyc qycVar, o1d o1dVar2, o1d o1dVar3) {
        this.t = o1dVar;
        this.u = qycVar;
        this.v = o1dVar2;
        this.w = o1dVar3;
    }
}
