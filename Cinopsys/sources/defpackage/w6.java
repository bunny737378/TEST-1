package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ w6(int[] iArr, int[] iArr2, int i, gt5 gt5Var) {
        this.q = (byte) 1;
        this.u = iArr;
        this.v = iArr2;
        this.t = i;
        this.w = gt5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.w;
        Object obj3 = this.v;
        int i = this.t;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                float[] fArr = (float[]) obj4;
                w81 w81Var = (w81) obj3;
                e4a e4aVar = (e4a) obj2;
                ku1 ku1Var = (ku1) obj;
                ku1Var.getClass();
                return ku1Var.a(new z(e4aVar, fArr != null ? new e17(fArr, i, w81Var) : null, (byte) 2));
            case 1:
                int[] iArr = (int[]) obj4;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.v0(mn7Var, iArr.length, null, new cz2(-1892723869, true, new ut0((int[]) obj3, iArr, i, (gt5) obj2)), 6);
                return woiVar;
            case 2:
                cl6 cl6Var = (cl6) obj4;
                ab9 ab9Var = (ab9) obj3;
                lib libVar = (lib) obj2;
                kib kibVar = (kib) obj;
                int i2 = cl6Var.t;
                r2h r2hVar = cl6Var.q;
                agi agiVar = cl6Var.u;
                v4h v4hVar = (v4h) cl6Var.v.b();
                r2hVar.a(dsa.t, s6e.F(kibVar, i2, agiVar, v4hVar != null ? v4hVar.a : null, ab9Var.getLayoutDirection() == eh7.t, libVar.q), i, libVar.q);
                kib.m(kibVar, libVar, Math.round(-r2hVar.a.h()), 0);
                return woiVar;
            case 3:
                ((p1a) obj4).g((yu1) obj3, ((m1d) obj2).q, i, ((Integer) obj).intValue());
                return woiVar;
            case 4:
                String str = (String) obj3;
                gt5 gt5Var = (gt5) obj2;
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.r(l8eVar, 0);
                j8e.e(l8eVar, (String) obj4, new pf(gt5Var, i, (byte) 12));
                if (i > 1) {
                    j8e.l(l8eVar, bn1.N(new ei3(str, new pf(gt5Var, i, (byte) 13))));
                }
                return woiVar;
            default:
                gt5 gt5Var2 = (gt5) obj3;
                gt5 gt5Var3 = (gt5) obj2;
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : (List) obj4) {
                    if (hashSet.add(Integer.valueOf(((weh) obj5).a))) {
                        arrayList.add(obj5);
                    }
                }
                List listQ1 = ql2.q1(arrayList, i);
                mn7Var2.u0(listQ1.size(), new pyd(new j4h((byte) 22), listQ1, (byte) 21), new jne(listQ1, (byte) 13), new cz2(802480018, true, new lr7(listQ1, gt5Var2, gt5Var3, (byte) 4)));
                return woiVar;
        }
    }

    public /* synthetic */ w6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = i;
    }

    public /* synthetic */ w6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
        this.v = obj2;
        this.w = obj3;
    }
}
