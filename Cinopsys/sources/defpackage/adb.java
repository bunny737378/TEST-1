package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class adb implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ adb(byte b) {
        this.q = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                bw7 bw7Var = (bw7) obj2;
                bw7Var.getClass();
                return Boolean.valueOf(e77.i(obj, bw7Var.a));
            case 1:
                bw7 bw7Var2 = (bw7) obj2;
                bw7Var2.getClass();
                return Boolean.valueOf(e77.i(obj, bw7Var2.a));
            case 2:
                bw7 bw7Var3 = (bw7) obj;
                bw7 bw7Var4 = (bw7) obj2;
                bw7Var3.getClass();
                bw7Var4.getClass();
                return Boolean.valueOf(e77.i(bw7Var3.a, bw7Var4.a));
            case 3:
                bw7 bw7Var5 = (bw7) obj;
                bw7 bw7Var6 = (bw7) obj2;
                bw7Var5.getClass();
                bw7Var6.getClass();
                return Boolean.valueOf(e77.i(bw7Var5.a, bw7Var6.a));
            case 4:
                bw7 bw7Var7 = (bw7) obj;
                bw7Var7.getClass();
                return Boolean.valueOf(e77.i(bw7Var7.a, obj2));
            case 5:
                bw7 bw7Var8 = (bw7) obj;
                bw7Var8.getClass();
                return Boolean.valueOf(e77.i(bw7Var8.a, obj2));
            case 6:
                ((cw7) obj).getClass();
                ((cw7) obj2).getClass();
                return Boolean.TRUE;
            case 7:
                ((cw7) obj).getClass();
                ((cw7) obj2).getClass();
                return Boolean.TRUE;
            case 8:
                ((Integer) obj2).getClass();
                vbb.n(nal.K(1), (uu5) obj);
                return woiVar;
            case 9:
                ((Boolean) obj2).booleanValue();
                ((String) obj).getClass();
                return woiVar;
            case 10:
                int iIntValue = ((Integer) obj).intValue();
                uv4 uv4Var = (uv4) obj2;
                uv4Var.getClass();
                return uv4Var.a + ":" + iIntValue;
            case 11:
                ((String) obj).getClass();
                return woiVar;
            case 12:
                ((String) obj).getClass();
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                n7b.b(nal.K(1), (uu5) obj);
                return woiVar;
            case 14:
                ((Integer) obj).intValue();
                src srcVar = (src) obj2;
                srcVar.getClass();
                return srcVar.j();
            case 15:
                ((Integer) obj).getClass();
                uc ucVar = (uc) obj2;
                ucVar.getClass();
                return ucVar.q;
            case 16:
                ((Integer) obj).getClass();
                cyb cybVar = (cyb) obj2;
                cybVar.getClass();
                return cybVar.q;
            case 17:
                ((Integer) obj).intValue();
                i1f i1fVar = (i1f) obj2;
                i1fVar.getClass();
                return bjb.p("show_", i1fVar.name());
            case 18:
                ((Integer) obj).intValue();
                i1f i1fVar2 = (i1f) obj2;
                i1fVar2.getClass();
                return bjb.p("anime_", i1fVar2.name());
            case 19:
                ((Integer) obj).intValue();
                a1a a1aVar = (a1a) obj2;
                a1aVar.getClass();
                return bjb.p("movie_", a1aVar.name());
            case 20:
                ((Integer) obj).getClass();
                xtc xtcVar = (xtc) obj2;
                xtcVar.getClass();
                return xtcVar.q;
            case 21:
                uu5 uu5Var = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var.i0(-333154667);
                t5h t5hVar = (t5h) uu5Var.k(ted.a);
                uu5Var.r(false);
                return t5hVar;
            case 22:
                ((xn4) obj).d = (vx5) obj2;
                return woiVar;
            case 23:
                ((xn4) obj).f = ((sm) obj2).a;
                return woiVar;
            case 24:
                ((xn4) obj).e = ((qm) obj2).a;
                return woiVar;
            case 25:
                ((Integer) obj2).getClass();
                aab.t(nal.K(1), (uu5) obj);
                return woiVar;
            case 26:
                pjb pjbVar = (pjb) obj2;
                Boolean boolValueOf = Boolean.valueOf(pjbVar.a);
                pq6 pq6Var = knd.a;
                return bn1.h(boolValueOf, knd.a(new vo4(pjbVar.b), dok.K0, (bkd) obj));
            case 27:
                return Integer.valueOf(((vo4) obj2).a);
            case 28:
                return Integer.valueOf(((ku7) obj2).a);
            default:
                e5h e5hVar = (e5h) obj2;
                return bn1.h(knd.a(new d5h(e5hVar.a), dok.N0, (bkd) obj), Boolean.valueOf(e5hVar.b));
        }
    }

    public /* synthetic */ adb(int i, byte b) {
        this.q = b;
    }
}
