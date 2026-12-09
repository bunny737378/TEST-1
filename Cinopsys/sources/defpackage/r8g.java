package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r8g implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ r8g(byte b) {
        this.q = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        r6k r6kVar;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                s8g.d(nal.K(1), (uu5) obj);
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                s8g.c(nal.K(1), (uu5) obj);
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                bbg.c(nal.K(1), (uu5) obj);
                return woiVar;
            case 3:
                ((Integer) obj2).getClass();
                mhg.h(nal.K(1), (uu5) obj);
                return woiVar;
            case 4:
                return ayc.e0(1.0f, 400.0f, null, 4);
            case 5:
                ((Integer) obj2).getClass();
                mhg.b(nal.K(1), (uu5) obj);
                return woiVar;
            case 6:
                return (yjg) ((xjg) obj2).a.g.getValue();
            case 7:
                ((Integer) obj2).getClass();
                jlg.a(nal.K(1), (uu5) obj);
                return woiVar;
            case 8:
                ((Integer) obj2).getClass();
                a7e.s(nal.K(7), (uu5) obj);
                return woiVar;
            case 9:
                return Integer.valueOf(((sa9) obj).d(((Integer) obj2).intValue()));
            case 10:
                return Integer.valueOf(((sa9) obj).e0(((Integer) obj2).intValue()));
            case 11:
                return Integer.valueOf(((sa9) obj).u(((Integer) obj2).intValue()));
            case 12:
                return Integer.valueOf(((sa9) obj).D(((Integer) obj2).intValue()));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                r2h r2hVar = (r2h) obj2;
                return bn1.O(Float.valueOf(r2hVar.a.h()), Boolean.valueOf(((dsa) r2hVar.f.getValue()) == dsa.q));
            case 14:
                ((ao4) obj).a = (String) obj2;
                return woiVar;
            case 15:
                ((ao4) obj).d = (vx5) obj2;
                return woiVar;
            case 16:
                ((ao4) obj).b = (s5h) obj2;
                return woiVar;
            case 17:
                ((ao4) obj).c = ((Integer) obj2).intValue();
                return woiVar;
            case 18:
                u5h u5hVar = (u5h) obj2;
                return bn1.O(Integer.valueOf(u5hVar.b), Integer.valueOf(u5hVar.c), Boolean.valueOf(u5hVar.d), ((ut5) l47.g.t).p((bkd) obj, u5hVar.a));
            case 19:
                rah rahVar = (rah) obj2;
                return bn1.O(Integer.valueOf(rahVar.u.h()), Integer.valueOf(rahVar.v.h()), Boolean.valueOf(rahVar.q), Integer.valueOf(rahVar.f()));
            case 20:
                osh oshVar = (osh) obj2;
                ((bkd) obj).getClass();
                oshVar.getClass();
                return oshVar.a();
            case 21:
                ((Integer) obj2).getClass();
                lri.c(nal.K(1), (uu5) obj);
                return woiVar;
            case 22:
                ((Integer) obj2).getClass();
                qsh.c(nal.K(1), (uu5) obj);
                return woiVar;
            case 23:
                vtg vtgVar = (vtg) obj;
                yvj yvjVar = (yvj) obj2;
                vtgVar.getClass();
                yvjVar.getClass();
                ArrayList arrayList = yvjVar.e;
                boolean zI = e77.i(vtgVar.j, "unknown");
                Integer num = vtgVar.f;
                if (zI) {
                    r6kVar = new r6k(num != null ? num.intValue() : 0, 52, null, null, null);
                } else {
                    r6kVar = new r6k(num != null ? num.intValue() : 0, 56, null, vtgVar.j, null);
                }
                arrayList.add(r6kVar);
                return woiVar;
            case 24:
                vtg vtgVar2 = (vtg) obj;
                yvj yvjVar2 = (yvj) obj2;
                vtgVar2.getClass();
                yvjVar2.getClass();
                if (vtgVar2.c == wh9.v) {
                    yvjVar2.b = "watched";
                } else {
                    ArrayList arrayList2 = yvjVar2.e;
                    Integer num2 = vtgVar2.f;
                    arrayList2.add(new r6k(num2 != null ? num2.intValue() : 0, 60, null, null, null));
                }
                return woiVar;
            default:
                vtg vtgVar3 = (vtg) obj;
                yvj yvjVar3 = (yvj) obj2;
                vtgVar3.getClass();
                yvjVar3.getClass();
                ArrayList arrayList3 = yvjVar3.e;
                Integer num3 = vtgVar3.f;
                int iIntValue = num3 != null ? num3.intValue() : 0;
                zvj zvjVar = zvj.a;
                arrayList3.add(new r6k(iIntValue, 56, null, zvj.r(vtgVar3.j), null));
                return woiVar;
        }
    }

    public /* synthetic */ r8g(int i, byte b) {
        this.q = b;
    }
}
